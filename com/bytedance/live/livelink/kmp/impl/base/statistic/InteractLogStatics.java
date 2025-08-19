package com.bytedance.live.livelink.kmp.impl.base.statistic;

import X.C0P1F;
import X.C0P1K;
import X.C0P1M;
import X.C0P2M;
import X.C0P2N;
import X.C0P35;
import X.C0P3F;
import X.C0P3H;
import X.C0P9S;
import X.InterfaceC642470P1u;
import X.InterfaceC642730P2u;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.RTCEngine;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS10S1101100_15;
import kotlin.jvm.internal.ALambdaS2S1110200_15;
import kotlin.jvm.internal.ALambdaS76S0100100_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes8.dex */
public final class InteractLogStatics implements InterfaceC642730P2u {
    public final InterfaceC642470P1u LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public final ConcurrentHashMap<String, Boolean> LIZLLL;
    public final ConcurrentHashMap<String, Boolean> LJ;
    public boolean LJFF;

    public final C0P3F LJIIJ() {
        return this.LIZ.LJIJI();
    }

    @Override // X.InterfaceC642730P2u
    public final void LIZ() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            final int i = 0;
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics onPublishStream", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.base.statistic.InteractLogStatics$onPublishStream$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C0P1K c0p1k;
                    JsonObject jsonObjectLJIIIZ = this.this$0.LJIIIZ(Long.valueOf(jCurrentTimeMillis), "rtc_publish_stream");
                    if (jsonObjectLJIIIZ != null) {
                        jsonObjectLJIIIZ.addProperty("error_code", Integer.valueOf(i));
                        C0P1M c0p1mLIZ = this.this$0.LIZ.LIZ();
                        if (c0p1mLIZ != null && (c0p1k = c0p1mLIZ.LJJIJL) != null) {
                            jsonObjectLJIIIZ.addProperty("url", c0p1k.LIZLLL());
                            jsonObjectLJIIIZ.addProperty("audio_profile", c0p1k.LJIIL.name());
                            jsonObjectLJIIIZ.addProperty("meta_video_bitrate", Integer.valueOf(c0p1k.LIZJ));
                            jsonObjectLJIIIZ.addProperty("meta_video_framerate", Integer.valueOf(c0p1k.LIZLLL));
                            jsonObjectLJIIIZ.addProperty("width", Integer.valueOf(c0p1k.LIZ));
                            jsonObjectLJIIIZ.addProperty("height", Integer.valueOf(c0p1k.LIZIZ));
                            jsonObjectLJIIIZ.addProperty("video_codec", c0p1k.LJFF.name());
                            jsonObjectLJIIIZ.addProperty("live_stream_session_id", c0p1k.LIZJ());
                        }
                        this.this$0.LJIIJJI(jsonObjectLJIIIZ);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC642730P2u
    public final void LJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics onInteractStatus", new ALambdaS76S0100100_15(this, jCurrentTimeMillis, 1));
        }
    }

    @Override // X.InterfaceC642730P2u
    public final void LIZLLL() {
        final long jCurrentTimeMillis;
        final long j = 0;
        final String str = "";
        final String str2 = "";
        if (this.LIZIZ != 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        } else {
            jCurrentTimeMillis = 0;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics-rtc_leave_channel", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.base.statistic.InteractLogStatics$onLeavingChannel$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    JsonObject jsonObjectLJIIIZ = this.this$0.LJIIIZ(Long.valueOf(jCurrentTimeMillis2), "rtc_leave_channel");
                    if (jsonObjectLJIIIZ != null) {
                        jsonObjectLJIIIZ.addProperty("elapsed", Long.valueOf(jCurrentTimeMillis));
                        jsonObjectLJIIIZ.addProperty("pull_streams_video_duration", Long.valueOf(j));
                        jsonObjectLJIIIZ.addProperty("remote_video_color_range", str);
                        jsonObjectLJIIIZ.addProperty("transform_color_range", str2);
                        this.this$0.LJIIJJI(jsonObjectLJIIIZ);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC642730P2u
    public final void LJI() {
        final long jCurrentTimeMillis = 0;
        if (this.LIZIZ != 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics-rtc_join_channel_success", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.base.statistic.InteractLogStatics$onJoinChannelSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C0P2N c0p2n;
                    JsonObject jsonObjectLJIIIZ = this.this$0.LJIIIZ(Long.valueOf(jCurrentTimeMillis2), "rtc_join_channel_success");
                    C0P35 c0p35LIZJ = this.this$0.LIZ.LIZJ();
                    String str = null;
                    if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null) {
                        if (jsonObjectLJIIIZ != null) {
                            long j = jCurrentTimeMillis;
                            InteractLogStatics interactLogStatics = this.this$0;
                            jsonObjectLJIIIZ.addProperty("elapsed", Long.valueOf(j));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("");
                            C0P2M c0p2m = c0p2n.LIZJ;
                            if (c0p2m != null) {
                                str = c0p2m.LJII;
                            }
                            sb.append(str);
                            jsonObjectLJIIIZ.addProperty("account", StringBuilderCache.release(sb));
                            jsonObjectLJIIIZ.addProperty("first_joined", Boolean.valueOf(interactLogStatics.LIZJ));
                            interactLogStatics.LJIIJJI(jsonObjectLJIIIZ);
                        }
                    } else {
                        C0P9S.LIZIZ("InteractLogStatics", "cannot get LiveRTCExtInfo");
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        this.LIZJ = false;
    }

    public final void LJIIJJI(JsonObject jsonObject) {
        C0P3H c0p3hLJIILIIL = this.LIZ.LJIILIIL();
        if (c0p3hLJIILIIL != null) {
            c0p3hLJIILIIL.LIZ(jsonObject);
        }
    }

    public InteractLogStatics(LiveLinkService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZJ = true;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC642730P2u
    public final void LIZJ(String remoteInteractId) {
        long j;
        Intrinsics.checkNotNullParameter(remoteInteractId, "remoteInteractId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.LIZIZ;
        if (j2 != 0) {
            j = jCurrentTimeMillis - j2;
        } else {
            j = 0;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics-rtc_first_remote_frame", new ALambdaS2S1110200_15(this, false, jCurrentTimeMillis2, remoteInteractId, j, 0));
        }
    }

    @Override // X.InterfaceC642730P2u
    public final void LJFF(int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics onErrorOccurs", new ALambdaS10S1101100_15(this, jCurrentTimeMillis, i, str, 0));
        }
    }

    @Override // X.InterfaceC642730P2u
    public final void LJIIIIZZ(int i, String str) {
        this.LIZIZ = System.currentTimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics-rtc_join_channel", new ALambdaS10S1101100_15(this, jCurrentTimeMillis, i, str, 1));
        }
    }

    @Override // X.InterfaceC642730P2u
    public final void LIZIZ(String remoteInteractId, boolean z) {
        Intrinsics.checkNotNullParameter(remoteInteractId, "remoteInteractId");
        long jCurrentTimeMillis = 0;
        if (this.LIZIZ != 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        }
        if (z) {
            System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics-rtc_remote_user_online_offline", new ALambdaS2S1110200_15(this, z, jCurrentTimeMillis2, remoteInteractId, jCurrentTimeMillis, 1));
        }
        if (z) {
            if (!this.LJ.containsKey(remoteInteractId)) {
                this.LJ.put(remoteInteractId, Boolean.TRUE);
            }
            if (!this.LIZLLL.containsKey(remoteInteractId)) {
                this.LIZLLL.put(remoteInteractId, Boolean.TRUE);
            }
        }
    }

    public final JsonObject LJIIIZ(Number number, String str) {
        long jLIZJ;
        C0P2N c0p2n;
        String str2;
        String str3;
        String str4;
        String str5;
        C0P3H c0p3hLJIILIIL = this.LIZ.LJIILIIL();
        if (c0p3hLJIILIIL != null) {
            jLIZJ = c0p3hLJIILIIL.LIZJ();
        } else {
            jLIZJ = 0;
        }
        Long lValueOf = Long.valueOf(jLIZJ);
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        C0P35 c0p35LIZJ = this.LIZ.LIZJ();
        Integer numValueOf = null;
        if (c0p35LIZJ != null) {
            c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class));
        } else {
            c0p2n = null;
        }
        if (c0p1mLIZ == null) {
            C0P9S.LIZIZ("InteractLogStatics", "can not get interact config");
            return null;
        }
        if (c0p2n == null) {
            C0P9S.LIZIZ("InteractLogStatics", "can not get liveRtcExtInfo");
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("version", "1.0.0");
        jsonObject.addProperty("event_key", str);
        jsonObject.addProperty("mode", "rtc");
        jsonObject.addProperty("timestamp", number);
        jsonObject.addProperty("report_version", (Number) 5);
        jsonObject.addProperty("product_line", "live");
        jsonObject.addProperty("rtc_report_id", lValueOf);
        Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "projectKey");
        if (!(objLIZ instanceof String) || (str2 = (String) objLIZ) == null) {
            str2 = c0p1mLIZ.LJIILL;
        }
        jsonObject.addProperty("project_key", str2);
        jsonObject.addProperty("rtc_type", c0p1mLIZ.LJ().toString());
        jsonObject.addProperty("rtc_interact_type", c0p1mLIZ.LJ().getNameStr());
        jsonObject.addProperty("rtc_role", c0p1mLIZ.LIZIZ().name());
        Object objLIZ2 = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "appChannel");
        if (!(objLIZ2 instanceof String) || (str3 = (String) objLIZ2) == null) {
            str3 = c0p1mLIZ.LJIIZILJ;
        }
        jsonObject.addProperty("rtc_app_channel", str3);
        jsonObject.addProperty("mix_type", c0p1mLIZ.LJI().toString());
        jsonObject.addProperty("stream_name", c0p1mLIZ.LJJIJL.LJIILJJIL);
        jsonObject.addProperty("sdkParams", c0p1mLIZ.LJIIJ());
        C0P2M c0p2m = c0p2n.LIZJ;
        if (c0p2m != null) {
            str4 = c0p2m.LIZIZ;
        } else {
            str4 = null;
        }
        jsonObject.addProperty("rtc_channel_id", str4);
        C0P2M c0p2m2 = c0p2n.LIZJ;
        if (c0p2m2 != null) {
            str5 = c0p2m2.LJ;
        } else {
            str5 = null;
        }
        jsonObject.addProperty("rtc_user_id", str5);
        C0P2M c0p2m3 = c0p2n.LIZJ;
        if (c0p2m3 != null) {
            numValueOf = Integer.valueOf(c0p2m3.LJI);
        }
        jsonObject.addProperty("rtc_vendor", numValueOf);
        String sDKVersion = RTCEngine.getSDKVersion();
        Intrinsics.checkNotNullExpressionValue(sDKVersion, "getSDKVersion()");
        jsonObject.addProperty("rtc_version", sDKVersion);
        String sDKVersion2 = RTCEngine.getSDKVersion();
        Intrinsics.checkNotNullExpressionValue(sDKVersion2, "getSDKVersion()");
        jsonObject.addProperty("rtc_sdk_version", sDKVersion2);
        String version = LiveCore.getVersion();
        Intrinsics.checkNotNullExpressionValue(version, "getVersion()");
        jsonObject.addProperty("live_sdk_version", version);
        return jsonObject;
    }

    @Override // X.InterfaceC642730P2u
    public void onProviderEvent(final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics onProviderEvent", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.base.statistic.InteractLogStatics.onProviderEvent.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    JsonObject jsonObjectLJIIIZ = InteractLogStatics.this.LJIIIZ(Long.valueOf(jCurrentTimeMillis), "rtc_provider_event");
                    if (jsonObjectLJIIIZ != null) {
                        jsonObjectLJIIIZ.addProperty("event_name", str);
                        jsonObjectLJIIIZ.addProperty("direction", str2);
                        jsonObjectLJIIIZ.addProperty("message", str3);
                        InteractLogStatics.this.LJIIJJI(jsonObjectLJIIIZ);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC642730P2u
    public final void LJII(final String apiName, final String parameterInfo, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(parameterInfo, "parameterInfo");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0P3F c0p3fLJIIJ = LJIIJ();
        if (c0p3fLJIIJ != null) {
            c0p3fLJIIJ.LIZ(0L, "InteractLogStatics onEngineAPICall", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.base.statistic.InteractLogStatics$onEngineAPICall$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    JsonObject jsonObjectLJIIIZ = this.this$0.LJIIIZ(Long.valueOf(jCurrentTimeMillis), "rtc_engine_api_call");
                    if (jsonObjectLJIIIZ != null) {
                        jsonObjectLJIIIZ.addProperty("engine_api_name", apiName);
                        jsonObjectLJIIIZ.addProperty("api_parameter_info", parameterInfo);
                        String str3 = str;
                        if (str3 != null) {
                            jsonObjectLJIIIZ.addProperty(MiPushCommandMessage.KEY_REASON, str3);
                        }
                        String str4 = str2;
                        if (str4 != null) {
                            jsonObjectLJIIIZ.addProperty("stack_trace", str4);
                        }
                        this.this$0.LJIIJJI(jsonObjectLJIIIZ);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
