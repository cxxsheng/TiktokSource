package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C1717500ugb;
import X.C1717920uhH;
import X.C1718320uhv;
import X.C1719250ujQ;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C560400Lrf;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AudioWidgetLogic extends BasicRipsLogic<C1718320uhv> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty editApi$delegate;
    public final InputPanelParams mInputPanelParams;
    public final SessionInfo mSessionInfo;
    public final ReadOnlyProperty msgEditServiceLogic$delegate;
    public final ReadOnlyProperty panelApi$delegate;

    public final InputPanelParams getMInputPanelParams() {
        return this.mInputPanelParams;
    }

    public final SessionInfo getMSessionInfo() {
        return this.mSessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
    }

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final EditingMsgApi getEditApi() {
        return (EditingMsgApi) this.editApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final MsgEditServiceLogic getMsgEditServiceLogic() {
        return (MsgEditServiceLogic) this.msgEditServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AudioWidgetLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AudioWidgetLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AudioWidgetLogic.class, "editApi", "getEditApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AudioWidgetLogic.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void onChannelGenerated(C1719250ujQ channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        setState(new ALambdaS918S0100000_34(channel, 278));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioWidgetLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.editApi$delegate = getInjectionAware().LJIIIZ(this, EditingMsgApi.class, null);
        this.msgEditServiceLogic$delegate = getInjectionAware().LJI(this, MsgEditServiceLogic.class, null);
        this.mInputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.mSessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    private final void mobVoiceChannelSwitch(boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        if (ImAbNewReportV2Experiment.LIZ()) {
            if (!z) {
                str3 = "click_inputbox_audio_btn";
            } else {
                str3 = "click_inputbox_text_btn";
            }
            new C1717920uhH(str3, this.mSessionInfo).report();
            return;
        }
        if (z2) {
            str = "ai_role";
        } else if (this.mSessionInfo.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("conversation_id", this.mSessionInfo.getConversationId());
        String str4 = "audio";
        if (z) {
            str2 = "audio";
        } else {
            str2 = "text";
        }
        c1849320y7D.LJJIFFI("status", str2);
        if (z) {
            str4 = "text";
        }
        c1849320y7D.LJJIFFI("to_status", str4);
        if (!this.mSessionInfo.isGroupChat()) {
            c1849320y7D.LJJIFFI("to_user_id", this.mSessionInfo.getSingleChatFromUserId());
        }
        C1866710yZG.LJFF("input_status_switch", c1849320y7D.builder());
    }

    public final void onChannelClick(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        AbstractC1718440ui7 abstractC1718440ui72;
        C1717500ugb value;
        Intrinsics.checkNotNullParameter(view, "view");
        if (abstractC1718440ui7 == null) {
            return;
        }
        if (CommonActionBar.LJIJJLI.contains(Integer.valueOf(abstractC1718440ui7.LIZLLL()))) {
            view.setSelected(!view.isSelected());
            if (view.isSelected()) {
                abstractC1718440ui72 = abstractC1718440ui7;
            } else {
                abstractC1718440ui72 = null;
            }
            LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
            if (exposureState != null && (value = exposureState.getValue()) != null && value.LJ == 5) {
                IMLog2.LJIIJ(IMModuleTag.InputDrawer, "when-AUDIO-curInputType=VOICE-switchInput-IInputView.TEXT", null);
                getDrawerApi().switchInput(4, true, false);
                mobVoiceChannelSwitch(true, ConversationExtKt.LLJJJ(this.mSessionInfo));
            } else {
                IMLog2.LJIIJ(IMModuleTag.InputDrawer, "when-AUDIO-switchInput-IInputView.VOICE", null);
                getDrawerApi().switchInput(5, false, false);
                mobVoiceChannelSwitch(false, ConversationExtKt.LLJJJ(this.mSessionInfo));
                String str = C1848800y6N.LIZ;
                C1848800y6N.LJIJJ(this.mSessionInfo.getConversationId(), this.mSessionInfo.isGroupChat());
                C560400Lrf.LIZ(this.mSessionInfo);
            }
            getDrawerApi().onChannelSelected(abstractC1718440ui72);
        }
        getDrawerApi().onChannelClick(view, abstractC1718440ui7);
    }
}
