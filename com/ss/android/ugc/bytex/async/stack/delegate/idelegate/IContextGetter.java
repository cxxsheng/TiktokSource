package com.ss.android.ugc.bytex.async.stack.delegate.idelegate;

import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public interface IContextGetter {

    public static final class DefaultImpls {
        public static AsyncContext testContext(IContextGetter iContextGetter) {
            return null;
        }
    }

    AsyncContext asyncContext();

    AsyncContext testContext();
}
