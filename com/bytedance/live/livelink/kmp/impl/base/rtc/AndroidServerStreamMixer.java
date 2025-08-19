package com.bytedance.live.livelink.kmp.impl.base.rtc;

import X.C0P1K;
import X.C0P1M;
import X.C0P22;
import X.C0P26;
import X.C0P27;
import X.C0P2L;
import X.C0P30;
import X.C0P3A;
import X.C0P3C;
import X.C0P45;
import X.C0P46;
import X.C0P4P;
import X.C0P9S;
import X.C642430P1q;
import X.C642590P2g;
import X.C643020P3x;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion;
import com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetType;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AndroidServerStreamMixer extends C0P3A {
    public final Lazy LIZJ;
    public final MixedStreamPushTargetConfig LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidServerStreamMixer(InterfaceC642470P1u liveLinkService) {
        super(liveLinkService);
        Intrinsics.checkNotNullParameter(liveLinkService, "liveLinkService");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(liveLinkService, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.LIZLLL = new MixedStreamPushTargetConfig();
    }

    @Override // X.C0P2R
    public final void LIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopMixStream call taskId= ");
        sb.append(taskId);
        C0P9S.LIZJ("AndroidServerStreamMixer", StringBuilderCache.release(sb));
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C0P4P.LIZIZ));
        }
        InterfaceC642410P1o interfaceC642410P1o = (InterfaceC642410P1o) this.LIZJ.getValue();
        if (interfaceC642410P1o != null) {
            interfaceC642410P1o.LJIIL(taskId, MixedStreamPushTargetType.PUSH_TO_CDN);
        }
    }

    @Override // X.C0P2R
    public final void LJ(MixedStreamConfig liveTranscoding, String taskId, String streamUrl) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(liveTranscoding, "liveTranscoding");
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        this.LIZ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startMixStream call taskId= ");
        sb.append(taskId);
        sb.append(" streamUrl=");
        sb.append(streamUrl);
        sb.append(" liveTranscoding=");
        sb.append(liveTranscoding.getTranscodeMessage());
        C0P9S.LIZJ("AndroidServerStreamMixer", StringBuilderCache.release(sb));
        this.LIZLLL.pushCDNURL = streamUrl;
        HashMap map = new HashMap();
        map.put("taskId", taskId);
        map.put("pushTargetConfig", this.LIZLLL);
        map.put("mixedConfig", liveTranscoding);
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C643020P3x.LIZIZ));
        }
        C642590P2g c642590P2g = new C642590P2g(InterceptModule.SERVER_STREAM_MIX, C0P45.LIZIZ, map);
        C0P30 c0p30LIZLLL = this.LIZIZ.LIZLLL();
        if (c0p30LIZLLL != null) {
            c0p30LIZLLL.LIZIZ(c642590P2g);
        }
        InterfaceC642410P1o interfaceC642410P1o = (InterfaceC642410P1o) this.LIZJ.getValue();
        if (interfaceC642410P1o != null) {
            interfaceC642410P1o.LJIILIIL(taskId, this.LIZLLL, liveTranscoding);
        }
    }

    @Override // X.C0P2R
    public final void LIZIZ(String taskId, TaskMixerConfig taskMixerConfig, List<C642430P1q> regions, String str, boolean z, boolean z2, HashMap<String, RTCWaterMarkRegion> map) throws JSONException {
        String strLIZLLL;
        boolean z3;
        JSONObject jSONObject;
        C0P27 c0p27LIZIZ;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskMixerConfig, "taskMixerConfig");
        Intrinsics.checkNotNullParameter(regions, "regions");
        C0P1K c0p1k = taskMixerConfig.LJFF;
        if (c0p1k == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateMixStream mixConfig is null taskId=");
            sb.append(taskId);
            C0P3C.LIZIZ("AndroidServerStreamMixer", StringBuilderCache.release(sb));
            return;
        }
        TaskMixerConfig.TaskType taskType = taskMixerConfig.LIZIZ;
        TaskMixerConfig.TaskType taskType2 = TaskMixerConfig.TaskType.MAIN;
        if (taskType == taskType2) {
            strLIZLLL = c0p1k.LIZLLL();
        } else {
            strLIZLLL = taskMixerConfig.LJI;
        }
        if (strLIZLLL == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateMixStream streamUrl is null taskId=");
            sb2.append(taskId);
            sb2.append(" mixType=");
            sb2.append(taskMixerConfig.LIZIZ);
            C0P3C.LIZIZ("AndroidServerStreamMixer", StringBuilderCache.release(sb2));
            return;
        }
        C0P1M c0p1mLIZ = this.LIZIZ.LIZ();
        Intrinsics.checkNotNull(c0p1mLIZ, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.config.Config");
        Character characterLIZIZ = c0p1mLIZ.LIZIZ();
        Character character = Character.ANCHOR;
        boolean z4 = false;
        if (characterLIZIZ == character) {
            C0P1M c0p1mLIZ2 = this.LIZIZ.LIZ();
            Intrinsics.checkNotNull(c0p1mLIZ2, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.config.Config");
            if (c0p1mLIZ2.LJI() == MixStreamType.SERVER_MIX && !TextUtils.isEmpty(strLIZLLL)) {
                C0P22 c0p22LJIJ = this.LIZIZ.LJIJ();
                Intrinsics.checkNotNull(c0p22LJIJ, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidStreamMixerManager");
                AndroidStreamMixerManager androidStreamMixerManager = (AndroidStreamMixerManager) c0p22LJIJ;
                MixedStreamConfig mixedStreamConfigLJIJI = androidStreamMixerManager.LJIJI(taskId, false);
                if (mixedStreamConfigLJIJI == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateMixStream createMixedStreamConfig return null taskId=");
                    sb3.append(taskId);
                    C0P3C.LIZIZ("AndroidServerStreamMixer", StringBuilderCache.release(sb3));
                    return;
                }
                androidStreamMixerManager.LJIJ(regions, taskId, mixedStreamConfigLJIJI);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("taskId=");
                sb4.append(taskId);
                sb4.append(" regions=");
                sb4.append(regions);
                sb4.append(", sei=");
                sb4.append(str);
                C0P9S.LIZJ("AndroidServerStreamMixer", StringBuilderCache.release(sb4));
                mixedStreamConfigLJIJI.userConfigExtraInfo = str;
                if (taskMixerConfig.LIZIZ == taskType2) {
                    jSONObject = androidStreamMixerManager.LIZJ;
                } else {
                    jSONObject = taskMixerConfig.LJII;
                }
                if (jSONObject != null && !TextUtils.isEmpty(strLIZLLL)) {
                    try {
                        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("stream-[0-9]+([0-9]{5})").matcher(strLIZLLL);
                        if (matcher.find()) {
                            jSONObject.put("streamName", matcher.group());
                            mixedStreamConfigLJIJI.authInfo = jSONObject;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.rt.AndroidServerStreamMixer", "updateMixStream", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (taskMixerConfig.LIZIZ == TaskMixerConfig.TaskType.MAIN) {
                        androidStreamMixerManager.LIZJ = null;
                    } else {
                        taskMixerConfig.LJII = null;
                    }
                }
                if (map != null) {
                    androidStreamMixerManager.LJIIZILJ(taskId, z2, map, mixedStreamConfigLJIJI);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("updateMixStream call taskId= ");
                sb5.append(taskId);
                sb5.append(" liveTranscoding=");
                sb5.append(mixedStreamConfigLJIJI.getTranscodeMessage());
                C0P9S.LIZJ("AndroidServerStreamMixer", StringBuilderCache.release(sb5));
                HashMap map2 = new HashMap();
                map2.put("taskId", taskId);
                map2.put("pushTargetConfig", this.LIZLLL);
                map2.put("mixedConfig", mixedStreamConfigLJIJI);
                C642590P2g c642590P2g = new C642590P2g(InterceptModule.SERVER_STREAM_MIX, C0P46.LIZIZ, map2);
                C0P30 c0p30LIZLLL = this.LIZIZ.LIZLLL();
                if (c0p30LIZLLL != null && (c0p27LIZIZ = c0p30LIZLLL.LIZIZ(c642590P2g)) != null && c0p27LIZIZ.LIZ) {
                    return;
                }
                InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZIZ.LJIILL();
                if (interfaceC642540P2bLJIILL != null) {
                    interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, new C0P26() { // from class: X.0P3z
                    }));
                }
                InterfaceC642410P1o interfaceC642410P1o = (InterfaceC642410P1o) this.LIZJ.getValue();
                if (interfaceC642410P1o == null) {
                    return;
                }
                interfaceC642410P1o.LJIIIZ(taskId, this.LIZLLL, mixedStreamConfigLJIJI);
                return;
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("updateMixStream taskId=");
        sb6.append(taskId);
        sb6.append(" notAnchor(");
        C0P1M c0p1mLIZ3 = this.LIZIZ.LIZ();
        Intrinsics.checkNotNull(c0p1mLIZ3, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.config.Config");
        if (c0p1mLIZ3.LIZIZ() != character) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb6.append(z3);
        sb6.append(") or notServerMix(");
        C0P1M c0p1mLIZ4 = this.LIZIZ.LIZ();
        Intrinsics.checkNotNull(c0p1mLIZ4, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.config.Config");
        if (c0p1mLIZ4.LJI() != MixStreamType.SERVER_MIX) {
            z4 = true;
        }
        sb6.append(z4);
        sb6.append(") or streamUrlIsEmpty(");
        sb6.append(strLIZLLL);
        sb6.append(')');
        C0P9S.LIZJ("AndroidServerStreamMixer", StringBuilderCache.release(sb6));
    }
}
