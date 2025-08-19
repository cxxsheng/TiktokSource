package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base;

import X.AbstractC1510410pIa;
import android.os.Bundle;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IPageLifecycle;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BizPageLifecycle extends AbstractC1510410pIa implements ITTPayAnnieService, ICJTag {
    public final ContextProviderFactory a;
    public final IContainer b;
    public final IBizExtension c;
    public final Lazy d;

    public final IPageLifecycle LJJZ() {
        return (IPageLifecycle) this.d.getValue();
    }

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageLifecycle_");
        sb.append(this.c.getBizName());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLIIJ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        ICJTagKt.i(this, "[onInterceptorBackPress]");
        IPageLifecycle iPageLifecycleLJJZ = LJJZ();
        if (iPageLifecycleLJJZ != null) {
            iPageLifecycleLJJZ.onInterceptorBackPress();
        }
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLJ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        ICJTagKt.i(this, "[onPageDestroy]");
        IPageLifecycle iPageLifecycleLJJZ = LJJZ();
        if (iPageLifecycleLJJZ != null) {
            iPageLifecycleLJJZ.onPageDestroy();
        }
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLJLI(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        ICJTagKt.i(this, "[onPageResume]");
        IPageLifecycle iPageLifecycleLJJZ = LJJZ();
        if (iPageLifecycleLJJZ != null) {
            iPageLifecycleLJJZ.onPageResume();
        }
    }

    @Override // X.AbstractC1510410pIa
    public final boolean LJJLIIIJLLLLLLLZ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        Boolean boolValueOf;
        ICJTagKt.i(this, "[isInterceptorBackPress ｜ onBackPressClick]");
        IPageLifecycle iPageLifecycleLJJZ = LJJZ();
        if (iPageLifecycleLJJZ != null) {
            iPageLifecycleLJJZ.onBackPressClick();
        }
        IPageLifecycle iPageLifecycleLJJZ2 = LJJZ();
        if (iPageLifecycleLJJZ2 != null && (boolValueOf = Boolean.valueOf(iPageLifecycleLJJZ2.isInterceptorBackPress())) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLIL(ContextProviderFactory contextProviderFactory, IContainer iContainer, Bundle bundle) {
        ICJTagKt.i(this, "[onPageCreate]");
        IPageLifecycle iPageLifecycleLJJZ = LJJZ();
        if (iPageLifecycleLJJZ != null) {
            iPageLifecycleLJJZ.onPageCreate();
        }
    }

    public BizPageLifecycle(ContextProviderFactory contextProviderFactory, IContainer iContainer, IBizExtension bizExtension) {
        Intrinsics.checkNotNullParameter(bizExtension, "bizExtension");
        this.a = contextProviderFactory;
        this.b = iContainer;
        this.c = bizExtension;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 84));
    }
}
