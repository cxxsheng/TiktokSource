package com.ss.android.ugc.aweme.im.business.chat.feature.audio.logic;

import X.C1726610uvI;
import X.C1726630uvK;
import X.C1726730uvU;
import X.C1727070uw2;
import X.C1746930vS4;
import X.C1751090vYm;
import X.C1751100vYn;
import X.C1751630vZe;
import X.C514370Jzc;
import X.InterfaceC1726660uvN;
import X.InterfaceC1751380vZF;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioKitEarlyReleaseSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNearByEarPlayAudioOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AudioLogic extends BasicRipsLogic<C1746930vS4> implements AudioLogicApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty audioUIApi$delegate;
    public boolean hasChangeLanguage;
    public boolean hasEdit;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final C1751100vYn mAudioHelper;
    public final Lazy mHandler$delegate;
    public final SessionInfo mSessionInfo;
    public final ReadOnlyProperty messageSendLogic$delegate;
    public final ReadOnlyProperty quickReplyApi$delegate;
    public final ReadOnlyProperty refMsgApi$delegate;
    public final Lazy startEventReporter$delegate;

    public final void markEditASRText() {
        this.hasEdit = true;
    }

    public final boolean hasChangeLanguage() {
        return this.hasChangeLanguage;
    }

    public final void stopRecord() {
        this.mAudioHelper.LJIJI();
    }

    private final AudioUiApi getAudioUIApi() {
        return (AudioUiApi) this.audioUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler$delegate.getValue();
    }

    private final SendMsgServiceLogic getMessageSendLogic() {
        return (SendMsgServiceLogic) this.messageSendLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final Runnable getStartEventReporter() {
        return (Runnable) this.startEventReporter$delegate.getValue();
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final QuickReplyApi getQuickReplyApi() {
        return (QuickReplyApi) this.quickReplyApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final Long getRecordingTime() {
        return Long.valueOf(this.mAudioHelper.LJI());
    }

    public final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        this.mAudioHelper.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        if (ImNearByEarPlayAudioOpt.LIZ()) {
            this.mAudioHelper.LJIILIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        this.mAudioHelper.LJIILJJIL("onStop");
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
        if (ImNearByEarPlayAudioOpt.LIZ() || ABIMAudioKitEarlyReleaseSetting.LIZ()) {
            this.mAudioHelper.LJIIL();
        }
    }

    public final void resetRecord() {
        C1751100vYn c1751100vYn = this.mAudioHelper;
        if (c1751100vYn.LJII) {
            InterfaceC1726660uvN interfaceC1726660uvN = c1751100vYn.LJIIIIZZ;
            if (interfaceC1726660uvN != null) {
                interfaceC1726660uvN.LIZIZ();
                return;
            }
            return;
        }
        c1751100vYn.LJI.LIZIZ();
    }

    public final boolean sendVoice() {
        C1751100vYn c1751100vYn = this.mAudioHelper;
        if (c1751100vYn.LJII) {
            InterfaceC1726660uvN interfaceC1726660uvN = c1751100vYn.LJIIIIZZ;
            if (interfaceC1726660uvN != null) {
                return interfaceC1726660uvN.LIZJ();
            }
            return false;
        }
        return c1751100vYn.LJI.LIZJ();
    }

    public final void startASR() {
        C1751100vYn c1751100vYn = this.mAudioHelper;
        if (c1751100vYn.LJII) {
            InterfaceC1726660uvN interfaceC1726660uvN = c1751100vYn.LJIIIIZZ;
            if (interfaceC1726660uvN != null) {
                interfaceC1726660uvN.LJ();
                return;
            }
            return;
        }
        c1751100vYn.LJI.LJ();
    }

    public final void stopASR() {
        C1751100vYn c1751100vYn = this.mAudioHelper;
        if (c1751100vYn.LJII) {
            InterfaceC1726660uvN interfaceC1726660uvN = c1751100vYn.LJIIIIZZ;
            if (interfaceC1726660uvN != null) {
                interfaceC1726660uvN.LIZLLL();
                return;
            }
            return;
        }
        c1751100vYn.LJI.LIZLLL();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AudioLogic.class, "messageSendLogic", "getMessageSendLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/sendmsg/SendMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AudioLogic.class, "audioUIApi", "getAudioUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/audio/api/AudioUiApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AudioLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AudioLogic.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AudioLogic.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        this.mAudioHelper.LJIIIIZZ();
        this.mAudioHelper.LJIIIZ(getAudioUIApi());
        this.mAudioHelper.LIZ(new InterfaceC1751380vZF() { // from class: X.0uvX
            @Override // X.InterfaceC1751380vZF
            public final void LIZJ(AudioPlayStatus status, C1751290vZ6 info) {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // X.InterfaceC1751380vZF
            public final boolean LIZLLL(AudioTextStatus status, String str) {
                Intrinsics.checkNotNullParameter(status, "status");
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:124:0x036f  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x01b9 A[PHI: r1
              0x01b9: PHI (r1v11 X.0ujj) = (r1v10 X.0ujj), (r1v15 X.0ujj) binds: [B:60:0x01a4, B:67:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1751380vZF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus r27, X.C1751630vZe r28) {
                /*
                    Method dump skipped, instructions count: 997
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1726760uvX.LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus, X.0vZe):void");
            }
        });
        getListLogicApi().getListUpdateLiveEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514370Jzc(new ALambdaS918S0100000_34(this, 117)));
        if (ImNearByEarPlayAudioOpt.LIZ()) {
            C1751090vYm c1751090vYm = this.mAudioHelper.LJIILIIL;
            c1751090vYm.getClass();
            c1751090vYm.LJII = new WeakReference<>(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioLogicApi
    public void addCallback(InterfaceC1751380vZF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mAudioHelper.LIZ(callback);
    }

    public final void changeLanguage(String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.hasChangeLanguage = true;
        C1751100vYn c1751100vYn = this.mAudioHelper;
        if (c1751100vYn.LJII) {
            InterfaceC1726660uvN interfaceC1726660uvN = c1751100vYn.LJIIIIZZ;
            if (interfaceC1726660uvN != null) {
                interfaceC1726660uvN.LJFF(language);
                return;
            }
            return;
        }
        c1751100vYn.LJI.LJFF(language);
    }

    public final void starRecord(String bpeaCert) {
        Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
        SendMsgServiceLogic messageSendLogic = getMessageSendLogic();
        if (messageSendLogic != null) {
            messageSendLogic.onChannelClick(5);
        }
        this.hasChangeLanguage = false;
        this.hasEdit = false;
        this.mAudioHelper.LJIJ(bpeaCert);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioLogicApi
    public boolean isAudioMsgInScreen(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getInjectionAware().LIZ(ChatLinearLayoutManager.class, null);
        if (linearLayoutManager == null) {
            return false;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iSwitchPositionInAdapter = getListLogicApi().switchPositionInAdapter(getListLogicApi().getMessagePositionInAdapter(message));
        if (iSwitchPositionInAdapter < iFindFirstVisibleItemPosition || iSwitchPositionInAdapter > iFindLastVisibleItemPosition) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        C1751100vYn c1751100vYn = (C1751100vYn) getInjectionAware().LIZJ(C1751100vYn.class, "AudioHelper");
        c1751100vYn = c1751100vYn == null ? new C1751100vYn() : c1751100vYn;
        this.mAudioHelper = c1751100vYn;
        this.messageSendLogic$delegate = getInjectionAware().LJI(this, SendMsgServiceLogic.class, null);
        this.audioUIApi$delegate = getInjectionAware().LJIIIZ(this, AudioUiApi.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.quickReplyApi$delegate = getInjectionAware().LJIIIZ(this, QuickReplyApi.class, null);
        this.mSessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "audio_helper", c1751100vYn);
        this.mHandler$delegate = LazyKt__LazyJVMKt.lazy((AudioLogic$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.audio.logic.AudioLogic$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AudioLogic$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.startEventReporter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 181));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean sendASRResult(final java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.audio.logic.AudioLogic.sendASRResult(java.lang.String):boolean");
    }

    public final void reportAudioEvent(AudioRecordStatus audioRecordStatus, C1751630vZe c1751630vZe) {
        if (ImAbNewReportV2Experiment.LIZ()) {
            Integer num = c1751630vZe.LIZLLL;
            if (num != null && num.intValue() == -1) {
                new C1726630uvK("click_bottom_voice_bar", this.mSessionInfo).report();
                QmiHandler.removeCallbacks2(getMHandler(), getStartEventReporter());
                return;
            }
            int i = C1726730uvU.LIZ[audioRecordStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            new C1726610uvI("slide_to_text", this.mSessionInfo).report();
                            return;
                        }
                        return;
                    }
                    new C1726610uvI("slide_to_cancel", this.mSessionInfo).report();
                    return;
                }
                new C1726610uvI("release_to_send", this.mSessionInfo).report();
                return;
            }
            getMHandler().postDelayed(getStartEventReporter(), 2000L);
        }
    }
}
