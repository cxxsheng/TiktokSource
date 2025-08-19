package com.bytedance.jedi.ext.adapter.multitype;

import X.C0DW4;
import android.view.ViewGroup;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class SingleTypeAdapter<T> extends C0DW4<MultiTypeViewHolder<T>> {
    public abstract MultiTypeViewHolder<T> LLLLL(ViewGroup viewGroup);

    @Override // X.C0DW1
    public final void LLLLJI(ViewHolderFactoryRegistry<MultiTypeViewHolder<T>> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, (Function1) null, (Function2) null, new Function1<ViewGroup, MultiTypeViewHolder<T>>(this) { // from class: com.bytedance.jedi.ext.adapter.multitype.SingleTypeAdapter$registerFactories$1
            public final /* synthetic */ SingleTypeAdapter<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                return this.this$0.LLLLL(it);
            }
        }, 3, (Object) null);
    }
}
