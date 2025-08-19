package com.bytedance.ies.hunter.ability;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HunterLocalLogAbility implements IHunterAbility {
    public HunterContext a;

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IAnnieXLifeCycle getAnnieXLifecycle() {
        return null;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadFail(Throwable th) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onDestroy() {
        IHunterAbility.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onJSRuntimeReady() {
        IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final String getAbilityId() {
        return IHunterAbility.DefaultImpls.getAbilityId(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IBulletLifeCycle getBulletLifecycle() {
        return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IBulletPerfClient getBulletPerfClient() {
        return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final List<View> getChildViews() {
        return IHunterAbility.DefaultImpls.getChildViews(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBind(HunterContext hunterContext) {
        this.a = hunterContext;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
        IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
        IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessUri(IHunterUri iHunterUri) {
        IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadSuccess(String str) {
        IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final void processRawSchema(IHunterUri iHunterUri) {
        IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void LLIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final boolean matchRules(HunterContext hunterContext) {
        return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindEnd(HunterBindParams params) {
        String url;
        IHunterUri iHunterUri;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onHunterBindEnd】\n- url:");
        HunterContext hunterContext = this.a;
        if (hunterContext != null && (iHunterUri = hunterContext.LJIIL) != null) {
            url = iHunterUri.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewEnd(HunterCreateViewParams params) {
        String url;
        IHunterUri iHunterUri;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onHunterCreateViewEnd】\n- url:");
        HunterContext hunterContext = this.a;
        if (hunterContext != null && (iHunterUri = hunterContext.LJIIL) != null) {
            url = iHunterUri.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewStart(HunterCreateViewParams params) {
        String url;
        IHunterUri iHunterUri;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onHunterCreateViewStart】\n- url:");
        HunterContext hunterContext = this.a;
        if (hunterContext != null && (iHunterUri = hunterContext.LJIIL) != null) {
            url = iHunterUri.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadEnd(HunterLoadParams params) {
        String url;
        IHunterUri iHunterUri;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onHunterLoadEnd】\n- status: ");
        sb.append(params.LIZIZ);
        sb.append(" \n- url:");
        HunterContext hunterContext = this.a;
        if (hunterContext != null && (iHunterUri = hunterContext.LJIIL) != null) {
            url = iHunterUri.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadStart(HunterLoadParams params) {
        String url;
        IHunterUri iHunterUri;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onHunterLoadStart】\n- fromType: ");
        sb.append(params.LIZ.getType());
        sb.append("\n- url:");
        HunterContext hunterContext = this.a;
        if (hunterContext != null && (iHunterUri = hunterContext.LJIIL) != null) {
            url = iHunterUri.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessEnd(HunterProcessParams params) {
        String url;
        IHunterUri iHunterUri;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onHunterProcessEnd】\n- url:");
        HunterContext hunterContext = this.a;
        if (hunterContext != null && (iHunterUri = hunterContext.LJIIL) != null) {
            url = iHunterUri.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessStart(HunterProcessParams params) {
        String url;
        IHunterUri iHunterUri;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onHunterProcessStart】\n- url:");
        HunterContext hunterContext = this.a;
        if (hunterContext != null && (iHunterUri = hunterContext.LJIIL) != null) {
            url = iHunterUri.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindStart(HunterBindParams params) {
        HunterContainerView hunterContainerView;
        IHunterView iHunterView;
        IHunterUri iHunterUri;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onHunterBindStart】\n- containerViewRef: ");
        HunterContext hunterContext = this.a;
        String url = null;
        if (hunterContext != null) {
            hunterContainerView = hunterContext.LJIILJJIL;
        } else {
            hunterContainerView = null;
        }
        sb.append(hunterContainerView);
        sb.append("\n- renderDelegateRef: ");
        HunterContext hunterContext2 = this.a;
        if (hunterContext2 != null) {
            iHunterView = hunterContext2.LJIILL;
        } else {
            iHunterView = null;
        }
        sb.append(iHunterView);
        sb.append("\n- isFirstLoad: ");
        sb.append(params.LIZ);
        sb.append(" \n- url:");
        HunterContext hunterContext3 = this.a;
        if (hunterContext3 != null && (iHunterUri = hunterContext3.LJIIL) != null) {
            url = iHunterUri.getUrl();
        }
        sb.append(url);
        StringBuilderCache.release(sb);
    }
}
