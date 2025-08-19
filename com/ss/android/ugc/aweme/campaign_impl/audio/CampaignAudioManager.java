package com.ss.android.ugc.aweme.campaign_impl.audio;

import X.AbstractC1751480vZP;
import X.C1746320vR5;
import X.C1751270vZ4;
import X.C1751550vZW;
import X.C1833610xhs;
import X.InterfaceC1746370vRA;
import X.InterfaceC1751530vZU;
import Y.AConsumerS121S0100000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class CampaignAudioManager {
    public static C1833610xhs LIZ;
    public static final C1751550vZW LIZIZ = new InterfaceC1751530vZU() { // from class: X.0vZW
        @Override // X.InterfaceC1751530vZU
        public final void LIZ(C1751290vZ6 c1751290vZ6) {
            AudioPlayStatus audioPlayStatus;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayNotify:");
            if (c1751290vZ6 != null) {
                audioPlayStatus = c1751290vZ6.LIZJ;
            } else {
                audioPlayStatus = null;
            }
            sb.append(audioPlayStatus);
            ALog.i("CampaignAudioManager", StringBuilderCache.release(sb));
        }
    };
    public static Disposable LIZJ;

    public static void LIZ(String str) {
        if (str != null && str.length() != 0) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final ALambdaS150S1100000_25 aLambdaS150S1100000_25 = new ALambdaS150S1100000_25(objectRef, (Ref.ObjectRef<File>) str, (String) 0);
            if (str != null) {
                C1746320vR5.LIZJ().LIZIZ(str, new InterfaceC1746370vRA() { // from class: X.0vZV
                    @Override // X.InterfaceC1746370vRA
                    public final void LIZIZ(double d) {
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void LIZJ(C558620Lon c558620Lon) {
                        String str2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("downloadSound onError：");
                        if (c558620Lon != null) {
                            str2 = c558620Lon.LIZJ;
                        } else {
                            str2 = null;
                        }
                        sb.append(str2);
                        ALog.i("CampaignAudioManager", StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void onSuccess(String str2, UrlModel urlModel) {
                        aLambdaS150S1100000_25.invoke(str2);
                        ALog.i("CampaignAudioManager", "downloadSound success");
                    }
                });
            }
            ALambdaS201S1100000_25 aLambdaS201S1100000_25 = new ALambdaS201S1100000_25(objectRef, (Ref.ObjectRef<File>) str, (String) 2);
            Disposable disposable = LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZJ = Observable.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS888S0100000_4(aLambdaS201S1100000_25, (Function0<Unit>) 150), 2), new AConsumerS121S0100000_34(AFLambdaS383S0000000_25.get$arr$(266), 2));
            return;
        }
        ALog.i("CampaignAudioManager", "playAudioSound audioUrl is empty");
        LIZJ(" audioUrl is empty", str, false);
    }

    public static void LIZIZ(File file, String str) {
        if (MuteModeService.LIZIZ.LIZIZ()) {
            ALog.i("CampaignAudioManager", "isGlobalMute");
            LIZJ("isGlobalMute", str, false);
            return;
        }
        C1833610xhs c1833610xhs = LIZ;
        if (c1833610xhs != null && c1833610xhs.LIZLLL()) {
            ALog.i("CampaignAudioManager", "isPlaying");
            LIZJ("other isPlaying", str, false);
            return;
        }
        try {
            C1833610xhs c1833610xhs2 = LIZ;
            if (c1833610xhs2 != null) {
                C1751270vZ4 c1751270vZ4 = new C1751270vZ4(new AbstractC1751480vZP() { // from class: X.0vZT
                }, str);
                c1751270vZ4.LIZJ().LIZ = file;
                c1751270vZ4.LIZJ().LIZLLL = 0.0f;
                c1751270vZ4.LIZIZ("");
                c1833610xhs2.LJIIIIZZ(c1751270vZ4.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.au.cam54", "rea1plausou", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZJ("success", str, true);
    }

    public static void LIZJ(String str, String str2, boolean z) {
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("play_success", str3);
        eventMapBuilderNewBuilder.appendParam("fail_reason", str);
        eventMapBuilderNewBuilder.appendParam("sound_url", String.valueOf(str2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_campaign_sound_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.campaign_impl.audio.CampaignAudioManager", "com.ss.android.ugc.aweme.campaign_impl.audio.CampaignAudioManager", "sendSoundPlayEvent", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
