package com.ss.android.ugc.aweme.im.format.rips.audio;

import X.C0K1N;
import X.C1726610uvI;
import X.C1726630uvK;
import X.C1726670uvO;
import X.C1726680uvP;
import X.C1726720uvT;
import X.C1727070uw2;
import X.C1746930vS4;
import X.C1751090vYm;
import X.C1751100vYn;
import X.C1751630vZe;
import X.InterfaceC1726660uvN;
import X.InterfaceC1751380vZF;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.ABFormatComponentReduceExp;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioKitEarlyReleaseSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatTechLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.rips.voice.FormatVoiceMobServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNearByEarPlayAudioOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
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
public final class FormatAudioLogic extends BasicRipsLogic<C1746930vS4> implements AudioLogicApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1726680uvP Companion;
    public final ReadOnlyProperty audioUIApi$delegate;
    public final ReadOnlyProperty formatInterruptChatServiceLogic$delegate;
    public final ReadOnlyProperty formatLoggerServiceLogic$delegate;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;
    public final ReadOnlyProperty formatVoiceMobServiceLogic$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final C1751100vYn mAudioHelper;
    public final Lazy mHandler$delegate;
    public final ReadOnlyProperty messageSendLogic$delegate;
    public final Lazy startEventReporter$delegate;
    public long startRecordTime;
    public final ReadOnlyProperty techLoggerService$delegate;

    public final void stopRecord() {
        this.mAudioHelper.LJIJI();
    }

    private final AudioUiApi getAudioUIApi() {
        return (AudioUiApi) this.audioUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final FormatLoggerServiceLogic getFormatLoggerServiceLogic() {
        return (FormatLoggerServiceLogic) this.formatLoggerServiceLogic$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final FormatVoiceMobServiceLogic getFormatVoiceMobServiceLogic() {
        return (FormatVoiceMobServiceLogic) this.formatVoiceMobServiceLogic$delegate.getValue(this, $$delegatedProperties[7]);
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler$delegate.getValue();
    }

    private final SendMsgServiceLogic getMessageSendLogic() {
        return (SendMsgServiceLogic) this.messageSendLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final Runnable getStartEventReporter() {
        return (Runnable) this.startEventReporter$delegate.getValue();
    }

    private final FormatTechLoggerServiceLogic getTechLoggerService() {
        return (FormatTechLoggerServiceLogic) this.techLoggerService$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final FormatInterruptChatServiceLogic getFormatInterruptChatServiceLogic() {
        return (FormatInterruptChatServiceLogic) this.formatInterruptChatServiceLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final Long getRecordingTime() {
        return Long.valueOf(this.mAudioHelper.LJI());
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

    private final C1751100vYn createAudioHelper() {
        Lazy lazy = ABFormatComponentReduceExp.LIZ;
        if (((Boolean) ABFormatComponentReduceExp.LIZJ.getValue()).booleanValue()) {
            C1751100vYn c1751100vYn = (C1751100vYn) getInjectionAware().LIZJ(C1751100vYn.class, "AudioHelper");
            if (c1751100vYn == null) {
                return new C1751100vYn();
            }
            return c1751100vYn;
        }
        C1751100vYn c1751100vYn2 = (C1751100vYn) getInjectionAware().LIZ(C1726670uvO.class, "FormatAudioHelper");
        if (c1751100vYn2 != null) {
            return c1751100vYn2;
        }
        return new C1751100vYn() { // from class: X.0uvO
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        this.mAudioHelper.LJIIIIZZ();
        this.mAudioHelper.LJIIIZ(getAudioUIApi());
        this.mAudioHelper.LIZ(new InterfaceC1751380vZF() { // from class: X.0uvS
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

            @Override // X.InterfaceC1751380vZF
            public final void LIZIZ(AudioRecordStatus status, C1751630vZe info) {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
                if (status == AudioRecordStatus.RECORD_COMPLETE) {
                    File file = info.LIZ;
                    if (file != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("oAHC onRecordComplete, exists: ");
                        sb.append(file.exists());
                        sb.append(", isFile: ");
                        sb.append(file.isFile());
                        sb.append(", len: ");
                        sb.append(file.length());
                        IMLog.i(StringBuilderCache.release(sb));
                    } else {
                        IMLog.i("oAHC onRecordComplete file is null");
                    }
                } else if (status == AudioRecordStatus.RECORD_START) {
                    this.LIZ.startASR();
                }
                this.LIZ.reportAudioEvent(status, info);
            }
        });
        getListLogicApi().getListUpdateLiveEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1N(new ALambdaS918S0100000_34(this, 724)));
        if (ImNearByEarPlayAudioOpt.LIZ()) {
            C1751090vYm c1751090vYm = this.mAudioHelper.LJIILIIL;
            c1751090vYm.getClass();
            c1751090vYm.LJII = new WeakReference<>(this);
        }
        FormatVoiceMobServiceLogic formatVoiceMobServiceLogic = getFormatVoiceMobServiceLogic();
        C1751100vYn c1751100vYn = (C1751100vYn) formatVoiceMobServiceLogic.d.getValue();
        if (c1751100vYn != null) {
            c1751100vYn.LIZ(formatVoiceMobServiceLogic.h);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0uvP] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatAudioLogic.class, "audioUIApi", "getAudioUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/audio/api/AudioUiApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatAudioLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatAudioLogic.class, "messageSendLogic", "getMessageSendLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/sendmsg/SendMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatAudioLogic.class, "techLoggerService", "getTechLoggerService()Lcom/ss/android/ugc/aweme/im/format/log/FormatTechLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatAudioLogic.class, "formatInterruptChatServiceLogic", "getFormatInterruptChatServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatInterruptChatServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatAudioLogic.class, "formatLoggerServiceLogic", "getFormatLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FormatAudioLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(FormatAudioLogic.class, "formatVoiceMobServiceLogic", "getFormatVoiceMobServiceLogic()Lcom/ss/android/ugc/aweme/im/format/rips/voice/FormatVoiceMobServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl8);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        Companion = new Object() { // from class: X.0uvP
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioLogicApi
    public void addCallback(InterfaceC1751380vZF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mAudioHelper.LIZ(callback);
    }

    public final void stopAudioPlay(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C1751090vYm c1751090vYm = this.mAudioHelper.LJIILIIL;
        if (c1751090vYm != null) {
            c1751090vYm.LJI(source, false);
        }
    }

    public final void starRecord(String bpeaCert) {
        Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
        SendMsgServiceLogic messageSendLogic = getMessageSendLogic();
        if (messageSendLogic != null) {
            messageSendLogic.onChannelClick(5);
        }
        this.mAudioHelper.LJIJ(bpeaCert);
        this.startRecordTime = System.currentTimeMillis();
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
    public FormatAudioLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        C1751100vYn c1751100vYnCreateAudioHelper = createAudioHelper();
        this.mAudioHelper = c1751100vYnCreateAudioHelper;
        this.audioUIApi$delegate = getInjectionAware().LJIIIZ(this, AudioUiApi.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.messageSendLogic$delegate = getInjectionAware().LJI(this, SendMsgServiceLogic.class, null);
        this.techLoggerService$delegate = getInjectionAware().LJIIIZ(this, FormatTechLoggerServiceLogic.class, null);
        this.formatInterruptChatServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatInterruptChatServiceLogic.class, null);
        this.formatLoggerServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.formatVoiceMobServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatVoiceMobServiceLogic.class, null);
        C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "audio_helper", c1751100vYnCreateAudioHelper);
        this.mHandler$delegate = LazyKt__LazyJVMKt.lazy((FormatAudioLogic$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioLogic$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FormatAudioLogic$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.startEventReporter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 761));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017d A[PHI: r0
      0x017d: PHI (r0v32 X.0ujj) = (r0v31 X.0ujj), (r0v35 X.0ujj) binds: [B:38:0x0167, B:45:0x017b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean sendASRResult(java.lang.String r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioLogic.sendASRResult(java.lang.String):boolean");
    }

    public final void reportAudioEvent(AudioRecordStatus audioRecordStatus, C1751630vZe c1751630vZe) {
        if (ImAbNewReportV2Experiment.LIZ()) {
            Integer num = c1751630vZe.LIZLLL;
            if (num != null && num.intValue() == -1) {
                new C1726630uvK("click_bottom_voice_bar", (SessionInfo) getInjectionAware().get(SessionInfo.class, null)).report();
                QmiHandler.removeCallbacks2(getMHandler(), getStartEventReporter());
            }
            int i = C1726720uvT.LIZ[audioRecordStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            new C1726610uvI("release_to_send", (SessionInfo) getInjectionAware().get(SessionInfo.class, null)).report();
                            return;
                        }
                        return;
                    }
                    new C1726610uvI("slide_to_cancel", (SessionInfo) getInjectionAware().get(SessionInfo.class, null)).report();
                    return;
                }
                new C1726610uvI("release_to_send", (SessionInfo) getInjectionAware().get(SessionInfo.class, null)).report();
                return;
            }
            getMHandler().postDelayed(getStartEventReporter(), 2000L);
        }
    }
}
