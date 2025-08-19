package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C039G;
import X.C0GE0;
import X.C0JX2;
import X.C0O4K;
import X.InterfaceC1277160jEN;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aicreation.AICreationQueryTaskFilterMainPage;
import com.ss.android.ugc.aweme.aicreation.AICreationQueryTaskHotStartSwitch;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business_api.common.ComplianceProtectionBusinessServiceProvider;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFAIGCStickerComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class MPFAIGCStickerComponent extends BaseComponent<ViewModel> implements InterfaceC1277160jEN {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(3);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, State.ON_STOP, false, "onStop"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFAIGCStickerComponent";
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        Fragment fragment;
        View view;
        ToolsLogUtil.i(C0GE0.LIZIZ, "MPFAIGCStickerComponent onAppEnterForeground");
        Lazy lazy = AICreationQueryTaskHotStartSwitch.LIZ;
        if (((Boolean) AICreationQueryTaskHotStartSwitch.LIZ.getValue()).booleanValue() && (fragment = getFragment()) != null && (view = fragment.getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.19XU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
                    InterfaceC417670GJe pushManager;
                    if (!AppMonitor.INSTANCE.isAppBackground()) {
                        MPFAIGCStickerComponent mPFAIGCStickerComponent = this.a;
                        if (mPFAIGCStickerComponent.getActivity().isFinishing()) {
                            ToolsLogUtil.i(C0GE0.LIZIZ, "queryTaskWhenAppForeground activity isFinishing");
                            return;
                        }
                        if (!(mPFAIGCStickerComponent.getActivity() instanceof IMainActivity) && ((Boolean) AICreationQueryTaskFilterMainPage.LIZ.getValue()).booleanValue()) {
                            ToolsLogUtil.i(C0GE0.LIZIZ, "queryTaskWhenAppForeground not main page");
                            return;
                        }
                        if (!AccountProxyService.userService().isLogin()) {
                            ToolsLogUtil.i(C0GE0.LIZIZ, "queryTaskWhenAppForeground not login");
                            return;
                        }
                        if (ComplianceProtectionBusinessServiceProvider.LIZ.getTeenModeBusinessService().isTeenModeOn()) {
                            ToolsLogUtil.i(C0GE0.LIZIZ, "queryTaskWhenAppForeground teen mode");
                            return;
                        }
                        if (ComplianceServiceProvider.businessService().isGuestMode() || CommonAdDataBaseUtils.LJJJ(C2002107m4.al1(mPFAIGCStickerComponent.getActivity()))) {
                            return;
                        }
                        EnterHomeTrigger enterHomeTrigger = EnterHomeTrigger.LIZ;
                        if (!PopViewManager.LJI(enterHomeTrigger).isEmpty() || PopViewManager.LJIIIZ(enterHomeTrigger)) {
                            return;
                        }
                        ToolsLogUtil.i(C0GE0.LIZIZ, "queryTaskWhenAppForeground query");
                        IExternalService orNull = IExternalService.Companion.getOrNull();
                        if (orNull == null || (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) == null || (pushManager = iAICreationQueueServiceAiCreationQueueService.getPushManager()) == null) {
                            return;
                        }
                        pushManager.LIZIZ(1, mPFAIGCStickerComponent.getActivity());
                    }
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        IExternalService orNull;
        C0JX2 c0jx2AigcStickerService;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            BusinessComponentServiceUtils.getAppStateReporter().LIZJ(this);
            return;
        }
        if (i == 102) {
            BusinessComponentServiceUtils.getAppStateReporter().LIZ(this);
        } else if (i == 103 && AvOutsideServiceImpl.LIZ().abTestService().abAsyncAIGCSticker() && (orNull = IExternalService.Companion.getOrNull()) != null && (c0jx2AigcStickerService = orNull.aigcStickerService()) != null) {
            c0jx2AigcStickerService.dispose();
        }
    }
}
