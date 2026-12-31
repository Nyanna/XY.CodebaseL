package net.xy.codebase.util;

import java.util.function.Consumer;

public class FunctionalConsumer<T> implements Consumer<T>{
	private IAcceptCallback<T> consumer;

	public FunctionalConsumer(final IAcceptCallback<T> consumer) {
		this.consumer = consumer;
	}

	@Override
	public void accept(T t) {
		consumer.accept(t);
	}
}
