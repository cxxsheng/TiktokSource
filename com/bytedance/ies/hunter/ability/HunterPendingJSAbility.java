package com.bytedance.ies.hunter.ability;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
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
import com.lynx.tasm.LynxView;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HunterPendingJSAbility implements IHunterAbility {
    public HunterContext a;

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IAnnieXLifeCycle getAnnieXLifecycle() {
        return null;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessEnd(HunterProcessParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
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
        return new IBulletLifeCycle.Base(this) { // from class: X.1FpR
            public ILynxClientDelegate a;

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final ILynxClientDelegate getLynxClient() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
                this.a = iLynxClientDelegate;
            }

            {
                this.a = new ILynxClientDelegate.Base() { // from class: X.1FpQ
                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onPageStart(IKitViewService iKitViewService, String str) {
                        String strLIZJ;
                        HunterContext hunterContext;
                        HunterContainerView hunterContainerView;
                        LynxView lynxView;
                        IHunterUri iHunterUri;
                        HunterContext hunterContext2 = this.a;
                        if (hunterContext2 != null && (iHunterUri = hunterContext2.LJIIL) != null) {
                            strLIZJ = iHunterUri.LIZJ("enable_pending_js_task");
                        } else {
                            strLIZJ = null;
                        }
                        if (Intrinsics.areEqual(strLIZJ, "true") && (hunterContext = this.a) != null && (hunterContainerView = hunterContext.LJIILJJIL) != null && (lynxView = hunterContainerView.getLynxView()) != null) {
                            lynxView.startLynxRuntime();
                        }
                    }
                };
            }
        };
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
    public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
        IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindStart(HunterBindParams hunterBindParams) {
        IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
        IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
        IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
        IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
        IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
        IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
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
    public final void onHunterLoadStart(HunterLoadParams params) {
        String strLIZJ;
        HunterContext hunterContext;
        HunterContainerView hunterContainerView;
        LynxView lynxView;
        IHunterUri iHunterUri;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ != IHunterView.LoadType.LOAD_URI) {
            HunterContext hunterContext2 = this.a;
            if (hunterContext2 != null && (iHunterUri = hunterContext2.LJIIL) != null) {
                strLIZJ = iHunterUri.LIZJ("enable_pending_js_task");
            } else {
                strLIZJ = null;
            }
            if (Intrinsics.areEqual(strLIZJ, "true") && (hunterContext = this.a) != null && (hunterContainerView = hunterContext.LJIILJJIL) != null && (lynxView = hunterContainerView.getLynxView()) != null) {
                lynxView.startLynxRuntime();
            }
        }
    }
}
