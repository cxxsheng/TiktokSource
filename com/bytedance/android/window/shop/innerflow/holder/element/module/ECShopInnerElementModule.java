package com.bytedance.android.window.shop.innerflow.holder.element.module;

import X.C609280NoJ;
import X.InterfaceC609260NoH;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class ECShopInnerElementModule extends QUIModule {
    public final View a;
    public final C609280NoJ<?> b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if ((qModel instanceof InterfaceC609260NoH) && ((InterfaceC609260NoH) qModel).LIZ(this.b) == null) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopInnerElementModule(View root, C609280NoJ<?> elementKey) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(elementKey, "elementKey");
        this.a = root;
        this.b = elementKey;
    }
}
