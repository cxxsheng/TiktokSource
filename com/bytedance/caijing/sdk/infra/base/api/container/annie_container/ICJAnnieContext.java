package com.bytedance.caijing.sdk.infra.base.api.container.annie_container;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface ICJAnnieContext {
    Context getContext();

    public static final class Base implements ICJAnnieContext {
        public final Context context;

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annie_container.ICJAnnieContext
        public Context getContext() {
            return this.context;
        }

        public Base(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }
    }
}
