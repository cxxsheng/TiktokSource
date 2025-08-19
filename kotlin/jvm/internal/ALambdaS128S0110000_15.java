package kotlin.jvm.internal;

import X.C0P1F;
import X.C0P1H;
import X.C0P1K;
import X.C0P1M;
import X.C0P1O;
import X.C0P1Y;
import X.C0P3N;
import X.C0P9S;
import X.C642490P1w;
import X.C642850P3g;
import X.C642860P3h;
import X.C642880P3j;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import com.GlobalProxyLancet;
import com.bytedance.android.live.soloktv.fragment.PracticeSongFragment;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.SwitchItemType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusEntranceView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonStreamMixManager;
import com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.AndroidClient;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS128S0110000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0110000_15(KSongSettingDialog kSongSettingDialog, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = kSongSettingDialog;
        this.z1 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        ((KtvComponentUIWidget) aLambdaS128S0110000_15.l0).Uh(aLambdaS128S0110000_15.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        ((VideoChorusEntranceView) aLambdaS128S0110000_15.l0).I1(aLambdaS128S0110000_15.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        ((VideoChorusEntranceView) aLambdaS128S0110000_15.l0).I1(aLambdaS128S0110000_15.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        if (aLambdaS128S0110000_15.z1) {
            PracticeSongViewModel practiceSongViewModel = ((PracticeSongFragment) aLambdaS128S0110000_15.l0).g;
            if (practiceSongViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                practiceSongViewModel = null;
            }
            practiceSongViewModel.onPageResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        ((KSongSettingDialog) aLambdaS128S0110000_15.l0).cancelCallback.invoke(SwitchItemType.AUDIENCE_SING, Boolean.valueOf(aLambdaS128S0110000_15.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        C0P3N c0p3nLIZIZ;
        C0P1Y c0p1yLJIJJ = ((AndroidClient) aLambdaS128S0110000_15.l0).LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null) {
            c0p3nLIZIZ.LJIIIIZZ(aLambdaS128S0110000_15.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        AudioScenarioType audioScenarioType;
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF((ChorusManager) aLambdaS128S0110000_15.l0);
        if (interfaceC642410P1oLJFF != null) {
            if (aLambdaS128S0110000_15.z1) {
                audioScenarioType = AudioScenarioType.CHORUS;
            } else {
                audioScenarioType = AudioScenarioType.GAMESTREAMING;
            }
            interfaceC642410P1oLJFF.LJIIJJI(audioScenarioType);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        ((KSongSettingDialog) aLambdaS128S0110000_15.l0).cancelCallback.invoke(SwitchItemType.AUDIENCE_SING, Boolean.valueOf(aLambdaS128S0110000_15.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        ((KSongSettingDialog) aLambdaS128S0110000_15.l0).cancelCallback.invoke(SwitchItemType.MULTI_CHORUS, Boolean.valueOf(aLambdaS128S0110000_15.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        C0P3N c0p3nLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteLocalVideo mute=");
        sb.append(aLambdaS128S0110000_15.z1);
        sb.append(", call muteLocalVideo mute=");
        sb.append(aLambdaS128S0110000_15.z1);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P1Y c0p1yLJIJJ = ((AndroidClient) aLambdaS128S0110000_15.l0).LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null) {
            c0p3nLIZIZ.LJFF(aLambdaS128S0110000_15.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        C0P1O c0p1oLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOnlyConsumeAllRemoteSei onlyConsumeSei=");
        sb.append(aLambdaS128S0110000_15.z1);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P1Y c0p1yLJIJJ = ((AndroidClient) aLambdaS128S0110000_15.l0).LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null) {
            c0p1oLJFF.LJIILIIL(aLambdaS128S0110000_15.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS128S0110000_15 aLambdaS128S0110000_15) throws JSONException {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = ((CommonAudioManager) aLambdaS128S0110000_15.l0).LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            boolean z = aLambdaS128S0110000_15.z1;
            CommonAudioManager commonAudioManager = (CommonAudioManager) aLambdaS128S0110000_15.l0;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rtc.enable_audio_original_level_report", z);
                interfaceC642410P1oLIZ.LIZ(jSONObject);
                commonAudioManager.LJIIJ = z;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.au.CommonAudioManager$enableAudioOriginalLevelReport$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        C0P1O c0p1oLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteAllRemoteVideoStreams mute=");
        sb.append(aLambdaS128S0110000_15.z1);
        sb.append(", call muteAllRemoteVideoStreams mute=");
        sb.append(aLambdaS128S0110000_15.z1);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P1Y c0p1yLJIJJ = ((AndroidClient) aLambdaS128S0110000_15.l0).LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null) {
            c0p1oLJFF.LJIIIZ(aLambdaS128S0110000_15.z1, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        Object objCreateFailure;
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF((ChorusManager) aLambdaS128S0110000_15.l0);
        if (interfaceC642410P1oLJFF != null) {
            ChorusManager chorusManager = (ChorusManager) aLambdaS128S0110000_15.l0;
            try {
                if (aLambdaS128S0110000_15.z1) {
                    if (!Intrinsics.areEqual(chorusManager.LJIILL, C642850P3g.LIZIZ) && !Intrinsics.areEqual(chorusManager.LJIILL, C642880P3j.LIZIZ) && !Intrinsics.areEqual(chorusManager.LJIILL, C642860P3h.LIZIZ)) {
                        objCreateFailure = new JSONObject("{\"rtc.net_config\":{\"scenario\":1,\"audio\":{\"jitterbuffer\":{\"delay_mode\":\"normal\",\"target_delay_ms_min\":300,\"target_delay_ms_max\":4000}}}}");
                    } else {
                        objCreateFailure = new JSONObject("{\"rtc.net_config\":{\"scenario\":2,\"audio\":{\"jitterbuffer\":{\"delay_mode\":\"extreme_low_delay\",\"target_delay_ms_min\":30,\"target_delay_ms_max\":60}}}}");
                    }
                } else {
                    objCreateFailure = new JSONObject("{\"rtc.net_config\":{\"scenario\":0}}");
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.l.liv92.km.im.ext4.chorus.ChorusManager$updateSDKConfigParams$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject != null) {
                interfaceC642410P1oLJFF.LIZ(jSONObject);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS128S0110000_15 aLambdaS128S0110000_15) {
        Character characterLIZIZ;
        MixStreamType mixStreamTypeLJI;
        C0P1M c0p1mLJIILJJIL;
        MixStreamType mixStreamTypeLJI2;
        C0P1M c0p1mLJIILJJIL2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restartServerMix isLiveStreamUrlChanged ");
        sb.append(aLambdaS128S0110000_15.z1);
        C0P9S.LIZJ("CommonStreamMixManager", StringBuilderCache.release(sb));
        C0P1K c0p1k = null;
        if (aLambdaS128S0110000_15.z1 && (c0p1mLJIILJJIL2 = ((CommonStreamMixManager) aLambdaS128S0110000_15.l0).LJIILJJIL()) != null) {
            c0p1mLJIILJJIL2.LJ = null;
            C0P1F.LIZIZ(c0p1mLJIILJJIL2, c0p1mLJIILJJIL2.LIZ, "mixStreamRtmpUrl", null);
        }
        C0P1M c0p1mLJIILJJIL3 = ((CommonStreamMixManager) aLambdaS128S0110000_15.l0).LJIILJJIL();
        if (c0p1mLJIILJJIL3 != null) {
            characterLIZIZ = c0p1mLJIILJJIL3.LIZIZ();
        } else {
            characterLIZIZ = null;
        }
        if (characterLIZIZ == Character.ANCHOR) {
            C0P1M c0p1mLJIILJJIL4 = ((CommonStreamMixManager) aLambdaS128S0110000_15.l0).LJIILJJIL();
            if (c0p1mLJIILJJIL4 != null) {
                mixStreamTypeLJI = c0p1mLJIILJJIL4.LJI();
            } else {
                mixStreamTypeLJI = null;
            }
            if (mixStreamTypeLJI != MixStreamType.NONE && (c0p1mLJIILJJIL = ((CommonStreamMixManager) aLambdaS128S0110000_15.l0).LJIILJJIL()) != null && c0p1mLJIILJJIL.LJIIL() != null) {
                C0P1M c0p1mLIZ = ((CommonStreamMixManager) aLambdaS128S0110000_15.l0).LIZ.LIZ();
                if (c0p1mLIZ != null) {
                    mixStreamTypeLJI2 = c0p1mLIZ.LJI();
                } else {
                    mixStreamTypeLJI2 = null;
                }
                if (mixStreamTypeLJI2 == MixStreamType.SERVER_MIX) {
                    CommonStreamMixManager commonStreamMixManager = (CommonStreamMixManager) aLambdaS128S0110000_15.l0;
                    commonStreamMixManager.LIZ(commonStreamMixManager.LJFF);
                    C0P1H.LIZ(commonStreamMixManager.LIZ);
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null);
                    TaskMixerConfig taskMixerConfig = commonStreamMixManager.LIZIZ.get(commonStreamMixManager.LJFF);
                    if (taskMixerConfig != null) {
                        Intrinsics.checkNotNullParameter(strReplace$default, "<set-?>");
                        taskMixerConfig.LIZJ = strReplace$default;
                        C0P1M c0p1mLIZ2 = commonStreamMixManager.LIZ.LIZ();
                        if (c0p1mLIZ2 != null) {
                            c0p1k = c0p1mLIZ2.LJJIJL;
                        }
                        taskMixerConfig.LJFF = c0p1k;
                        commonStreamMixManager.LJIIL(taskMixerConfig);
                        commonStreamMixManager.LIZIZ(strReplace$default);
                    }
                    if (commonStreamMixManager.LIZLLL() != null) {
                        commonStreamMixManager.LIZLLL().LJJLIIIJLLLLLLLZ();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0110000_15(boolean z, PracticeSongFragment practiceSongFragment, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = practiceSongFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0110000_15(boolean z, AndroidClient androidClient, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = androidClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0110000_15(boolean z, CommonStreamMixManager commonStreamMixManager, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = commonStreamMixManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0110000_15(CommonAudioManager commonAudioManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = commonAudioManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0110000_15(VideoChorusEntranceView videoChorusEntranceView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoChorusEntranceView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0110000_15(AndroidClient androidClient, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = androidClient;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0110000_15(KtvComponentUIWidget ktvComponentUIWidget, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = ktvComponentUIWidget;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0110000_15(ChorusManager chorusManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = chorusManager;
        this.z1 = z;
    }
}
