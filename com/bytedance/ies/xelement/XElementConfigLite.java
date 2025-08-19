package com.bytedance.ies.xelement;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XElementConfigLite {
    public final Function1<Context, DeclarativeVideoPlayBoxViewDelegate> declarativeVideoPlayBoxViewProvider;

    public final Function1<Context, DeclarativeVideoPlayBoxViewDelegate> getDeclarativeVideoPlayBoxViewProvider() {
        return this.declarativeVideoPlayBoxViewProvider;
    }

    public static final class Builder {
        public Function1<? super Context, ? extends DeclarativeVideoPlayBoxViewDelegate> declarativeVideoPlayBoxViewProvider;

        public final XElementConfigLite build() {
            return new XElementConfigLite(this.declarativeVideoPlayBoxViewProvider);
        }

        public final Builder setDeclarativeVideoPlayBoxViewProvider(Function1<? super Context, ? extends DeclarativeVideoPlayBoxViewDelegate> provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.declarativeVideoPlayBoxViewProvider = provider;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XElementConfigLite(Function1<? super Context, ? extends DeclarativeVideoPlayBoxViewDelegate> function1) {
        this.declarativeVideoPlayBoxViewProvider = function1;
    }
}
