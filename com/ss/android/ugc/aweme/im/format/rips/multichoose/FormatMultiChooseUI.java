package com.ss.android.ugc.aweme.im.format.rips.multichoose;

import X.C1709430uTa;
import X.C1711390uWk;
import X.InterfaceC1709380uTV;
import X.InterfaceC1728110uxi;
import Y.ACListenerS46S0200000_34;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatMultiChooseUI extends MultiChooseFuncUI {
    public final C1709430uTa actionParam;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI
    public C1709430uTa getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI
    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        return getActionParam();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI, com.ss.android.ugc.aweme.rips.RipsUI
    public FormatMultiChooseLogic provideLogic() {
        return new FormatMultiChooseLogic(getInjectionAware(), getActionParam());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI
    public void setupMsgPublishButton() {
        Function1<SessionInfo, Boolean> function1;
        String formatEnterFrom;
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        int i;
        Function1<SessionInfo, Boolean> function12;
        DmtButton msgPublishBtn;
        String strLJIILLIIL = IMMsgPublishConfigSetting.LIZJ().LJIILLIIL();
        if (strLJIILLIIL != null && strLJIILLIIL.length() > 0 && (msgPublishBtn = getMsgPublishBtn()) != null) {
            msgPublishBtn.setText(strLJIILLIIL);
        }
        DmtButton msgPublishBtn2 = getMsgPublishBtn();
        if (msgPublishBtn2 != null) {
            C1709430uTa actionParam = getActionParam();
            if (actionParam != null && (function12 = actionParam.f) != null && function12.invoke(getSessionInfo()).booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            msgPublishBtn2.setVisibility(i);
        }
        C1709430uTa actionParam2 = getActionParam();
        if (actionParam2 != null && (function1 = actionParam2.f) != null && function1.invoke(getSessionInfo()).booleanValue() && getSessionInfo().isFormatChat()) {
            SessionInfo sessionInfo = getSessionInfo();
            SessionInfo sessionInfo2 = getSessionInfo();
            if (!(sessionInfo2 instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfo2) == null || (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) == null || (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) == null) {
                formatEnterFrom = "chat";
            }
            new C1711390uWk(sessionInfo, "show", formatEnterFrom, "bottom_tool_bar").report();
        }
        DmtButton msgPublishBtn3 = getMsgPublishBtn();
        if (msgPublishBtn3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(msgPublishBtn3, new ACListenerS46S0200000_34(msgPublishBtn3, this, 12));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatMultiChooseUI(InterfaceC1728110uxi ripsContext, C1709430uTa c1709430uTa) {
        super(ripsContext, c1709430uTa);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.actionParam = c1709430uTa;
    }
}
