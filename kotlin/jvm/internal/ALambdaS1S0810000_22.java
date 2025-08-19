package kotlin.jvm.internal;

import X.C0HPG;
import X.C15BF;
import X.C780790UdG;
import X.C948440agB;
import X.C949290ahY;
import X.C949300ahZ;
import X.C950330ajE;
import X.C950340ajF;
import X.C950390ajK;
import X.InterfaceC948580agP;
import X.InterfaceC950970akG;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.dynamic.ComponentsVideoCardIndexKt;
import com.bytedance.android.dynamic.LiveDynamicActivity;
import com.bytedance.android.dynamic.LiveDynamicPageActionType;
import com.bytedance.android.dynamic.UtilsOpenKt;
import com.bytedance.android.dynamic.VIDEO_TYPE;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.rts.foundation.Promise;
import com.relax.relaxframework.TapEvent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS1S0810000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public boolean z8;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0810000_22 aLambdaS1S0810000_22, Object obj) {
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData;
        Boolean hasMore;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData;
        Boolean hasMore2;
        Function0 function0 = (Function0) obj;
        if (!((Ref.BooleanRef) aLambdaS1S0810000_22.l3).element && ((!aLambdaS1S0810000_22.z8 || ((hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS1S0810000_22.l0).invoke()) != null && (hasMore2 = hTSLiveLiveDynamicDetailsForAnchorData.getHasMore()) != null && hasMore2.booleanValue())) && (aLambdaS1S0810000_22.z8 || ((hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS1S0810000_22.l2).invoke()) != null && (hasMore = hTSLiveLiveDynamicDetailsForAudienceData.getHasMore()) != null && hasMore.booleanValue())))) {
            ((Promise) ((Function1) aLambdaS1S0810000_22.l5).invoke(LiveDynamicPageActionType.LOAD_MORE)).then(new ALambdaS2S0610000_22(aLambdaS1S0810000_22.z8, (boolean) aLambdaS1S0810000_22.l6, (Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAnchorData, HTSLiveLiveDynamicDetailsForAnchorData>, Unit>) aLambdaS1S0810000_22.l1, (Function0<Double>) aLambdaS1S0810000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS1S0810000_22.l4, (Ref.ObjectRef<Function1<Function0<Unit>, Unit>>) aLambdaS1S0810000_22.l7, (Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAudienceData, HTSLiveLiveDynamicDetailsForAudienceData>, Unit>) aLambdaS1S0810000_22.l2, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) 5), null).m626catch(new ALambdaS888S0100000_4(function0, (Function0<Unit>) 7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0810000_22 aLambdaS1S0810000_22, Object obj) {
        String str;
        int i;
        String strLJIIIIZZ;
        String strInvoke;
        String strInvoke2;
        LiveDynamicActivity context;
        Function0 function0;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        if (!((C948440agB) aLambdaS1S0810000_22.l4).LJFF.invoke().booleanValue()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str2 = "";
            linkedHashMap.put("anchor_id", "");
            linkedHashMap.put("room_id", ((Function0) aLambdaS1S0810000_22.l6).invoke());
            Long l = (Long) ((Function0) aLambdaS1S0810000_22.l7).invoke();
            if (l != null && l.longValue() == 1) {
                str = "highlights";
            } else {
                str = "review";
            }
            linkedHashMap.put("video_type", str);
            boolean z = false;
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", "livesdk_live_history_video_play"), TuplesKt.to("params", linkedHashMap));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C949300ahZ.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS362S0000000_9.get$arr$(2));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("video_type", ComponentsVideoCardIndexKt.LIZ((Long) ((Function0) aLambdaS1S0810000_22.l7).invoke()));
            linkedHashMap2.put("is_published", Integer.valueOf(((Boolean) ((Function0) aLambdaS1S0810000_22.l5).invoke()).booleanValue() ? 1 : 0));
            linkedHashMap2.put("condensed_video_cnt", ((Function0) aLambdaS1S0810000_22.l0).invoke());
            linkedHashMap2.put("room_id", ((Function0) aLambdaS1S0810000_22.l6).invoke());
            linkedHashMap2.put("is_anchor", Integer.valueOf(aLambdaS1S0810000_22.z8 ? 1 : 0));
            Long l2 = (Long) ((Function0) aLambdaS1S0810000_22.l7).invoke();
            VIDEO_TYPE video_type = VIDEO_TYPE.VS_VIDEO;
            long value = video_type.getValue();
            if (l2 != null && l2.longValue() == value) {
                i = 1;
            } else {
                i = 0;
            }
            linkedHashMap2.put("is_vs", Integer.valueOf(i));
            Long l3 = (Long) ((Function0) aLambdaS1S0810000_22.l7).invoke();
            long value2 = video_type.getValue();
            if (l3 == null || l3.longValue() != value2 || (strLJIIIIZZ = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LJIIIIZZ()) == null) {
                strLJIIIIZZ = "";
            }
            linkedHashMap2.put("vs_episode_id", strLJIIIIZZ);
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", "livesdk_live_history_videocard_click"), TuplesKt.to("params", linkedHashMap2));
            Intrinsics.checkNotNull(mapMutableMapOf2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C949300ahZ.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf2), AFLambdaS362S0000000_9.get$arr$(3));
            Long l4 = (Long) ((Function0) aLambdaS1S0810000_22.l7).invoke();
            long value3 = VIDEO_TYPE.ECOM_EXPLAIN_REPLAY.getValue();
            if (l4 != null && l4.longValue() == value3) {
                ((Function0) aLambdaS1S0810000_22.l3).invoke();
            }
            if (aLambdaS1S0810000_22.z8 && (((function0 = (Function0) aLambdaS1S0810000_22.l2) == null || !((Boolean) function0.invoke()).booleanValue()) && !((Boolean) ((Function0) aLambdaS1S0810000_22.l5).invoke()).booleanValue())) {
                ToastUtil.centerToast("没有视频发布权限");
            } else {
                Long l5 = (Long) ((Function0) aLambdaS1S0810000_22.l7).invoke();
                long value4 = VIDEO_TYPE.MOMENT.getValue();
                if (l5 != null && l5.longValue() == value4) {
                    if (((Boolean) ((Function0) aLambdaS1S0810000_22.l5).invoke()).booleanValue()) {
                        ((Function0) aLambdaS1S0810000_22.l3).invoke();
                    } else if (((Number) ((Function0) aLambdaS1S0810000_22.l0).invoke()).intValue() == 1) {
                        Function1<String, Unit> function1 = UtilsOpenKt.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sslocal://webcast_webview?type=fullscreen&status_bar_color=white&hide_nav_bar=1&hide_status_bar=0&forbid_right_back=1&url=");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/highlight_reply_douyin/pages/player/index.html?enter_from=live_trend&room_id=");
                        String strInvoke3 = ((C948440agB) aLambdaS1S0810000_22.l4).LJII.invoke();
                        if (strInvoke3 == null) {
                            strInvoke3 = "";
                        }
                        sb2.append(strInvoke3);
                        sb2.append("&index=");
                        String strLIZLLL = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LIZLLL();
                        if (strLIZLLL != null) {
                            str2 = strLIZLLL;
                        }
                        sb2.append(str2);
                        sb2.append("&highlight_type=0&_pia_=1");
                        sb.append(C0HPG.LIZ(StringBuilderCache.release(sb2)));
                        function1.invoke(StringBuilderCache.release(sb));
                    } else {
                        Function1<String, Unit> function12 = UtilsOpenKt.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("sslocal://webcast_webview?type=fullscreen&status_bar_color=white&hide_nav_bar=1&hide_status_bar=0&url=");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/highlight_reply_douyin/pages/highlight_player/index.html?enter_from=live_trend&room_id=");
                        String strInvoke4 = ((C948440agB) aLambdaS1S0810000_22.l4).LJII.invoke();
                        if (strInvoke4 != null) {
                            str2 = strInvoke4;
                        }
                        sb4.append(str2);
                        sb4.append("&_pia_=1");
                        sb3.append(C0HPG.LIZ(StringBuilderCache.release(sb4)));
                        function12.invoke(StringBuilderCache.release(sb3));
                    }
                } else {
                    Long l6 = (Long) ((Function0) aLambdaS1S0810000_22.l7).invoke();
                    long value5 = VIDEO_TYPE.REPLAY.getValue();
                    if (l6 != null && l6.longValue() == value5) {
                        if (((Boolean) ((Function0) aLambdaS1S0810000_22.l5).invoke()).booleanValue()) {
                            if (((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LJFF() != null) {
                                Integer numLJFF = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LJFF();
                                Intrinsics.checkNotNull(numLJFF);
                                if (numLJFF.intValue() > 0) {
                                    Map mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("id", ((C948440agB) aLambdaS1S0810000_22.l4).LJII.invoke()), TuplesKt.to("id_type", 0), TuplesKt.to("ping_type", 4));
                                    Intrinsics.checkNotNull(mapMutableMapOf3, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                                    C950340ajF.LIZ(new C950390ajK(null, "https://webcast.amemv.com/webcast/room/paid_live_ping/", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf3), null, 8169), AFLambdaS380S0000000_22.get$arr$(14));
                                }
                            }
                            Function1<String, Unit> function13 = UtilsOpenKt.LIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("aweme://aweme/detail/");
                            String strLJ = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LJ();
                            if (strLJ != null) {
                                str2 = strLJ;
                            }
                            sb5.append(str2);
                            sb5.append("?refer=live_trend");
                            function13.invoke(StringBuilderCache.release(sb5));
                        } else {
                            String str3 = (String) ((Function0) aLambdaS1S0810000_22.l6).invoke();
                            String strLIZ = C780790UdG.LIZ(((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LIZ());
                            if (strLIZ == null) {
                                strLIZ = "";
                            }
                            Function0<String> function02 = ((C948440agB) aLambdaS1S0810000_22.l4).LJIIIIZZ;
                            if (function02 == null || (strInvoke2 = function02.invoke()) == null) {
                                strInvoke2 = "";
                            }
                            Long lLIZJ = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LIZJ();
                            String strLIZLLL2 = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LIZLLL();
                            if (strLIZLLL2 != null) {
                                str2 = strLIZLLL2;
                            }
                            C949290ahY c949290ahY = new C949290ahY(5707, lLIZJ, strInvoke2, strLIZ, str3, "live_trend", str2);
                            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS1S0810000_22.l1;
                            if (interfaceC948580agP != null) {
                                context = interfaceC948580agP.getContext();
                            } else {
                                context = null;
                            }
                            Intrinsics.checkNotNull(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (!TextUtils.isEmpty(null) && Intrinsics.areEqual((Object) null, "highlight")) {
                                z = true;
                            }
                            if (z) {
                                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                                if (iHostBusiness != null) {
                                    Intent intent = new Intent();
                                    intent.putExtra("video_id", (String) null);
                                    intent.putExtra("video_url", (String) null);
                                    intent.putExtra("video_thum_url", c949290ahY.LJ);
                                    intent.putExtra(MiPushMessage.KEY_TITLE, c949290ahY.LIZJ);
                                    intent.putExtra("type", "highlight");
                                    intent.putExtra("room_time", (String) null);
                                    intent.putExtra("room_id", c949290ahY.LJFF);
                                    intent.putExtra("start_time", (Serializable) null);
                                    intent.putExtra("end_time", (Serializable) null);
                                    intent.putExtra("shoot_way", c949290ahY.LJII);
                                    intent.putExtra("fragment_id", c949290ahY.LJIIJJI);
                                    intent.putExtra("shopping_extras", "{}");
                                    intent.putExtra("promotion_id", (String) null);
                                    iHostBusiness.startLightPublishActivity(context, intent, new C15BF() { // from class: X.0BUP
                                        @Override // X.C15BF
                                        public final void response(int i2, String str4, String str5) throws JSONException {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("code", i2);
                                                jSONObject.put("type", str4);
                                                jSONObject.put("status", str5);
                                            } catch (JSONException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.dy.ut.LiveBusinessService$publishVideo$1", "response", "org/json/JSONException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                            IService service = ServiceManager.getService(IBrowserService.class);
                                            Intrinsics.checkNotNull(service);
                                            ((IBaseBrowserService) service).sendEventToAllJsBridges("H5_publishVideoStatusChange", jSONObject);
                                        }
                                    });
                                }
                            } else {
                                IHostBusiness iHostBusiness2 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                                if (iHostBusiness2 != null) {
                                    Intent intent2 = new Intent();
                                    intent2.putExtra("live_id", c949290ahY.LJFF);
                                    intent2.putExtra("video_thum_url", c949290ahY.LJ);
                                    intent2.putExtra(MiPushMessage.KEY_TITLE, c949290ahY.LIZJ);
                                    intent2.putExtra("type", "live");
                                    intent2.putExtra("duration", c949290ahY.LJIIIIZZ);
                                    intent2.putExtra("shoot_way", c949290ahY.LJII);
                                    intent2.putExtra("fragment_id", c949290ahY.LJIIJJI);
                                    iHostBusiness2.startLivePublishActivity(context, intent2, new InterfaceC950970akG() { // from class: X.0aha
                                        @Override // X.InterfaceC950970akG
                                        public final void LIZ(JSONObject jSONObject) {
                                            IService service = ServiceManager.getService(IBrowserService.class);
                                            Intrinsics.checkNotNull(service);
                                            ((IBaseBrowserService) service).sendEventToAllJsBridges("H5_publishVideoStatusChange", jSONObject);
                                        }
                                    });
                                }
                            }
                        }
                    } else {
                        Long l7 = (Long) ((Function0) aLambdaS1S0810000_22.l7).invoke();
                        long value6 = VIDEO_TYPE.RECREATION_MOMENT.getValue();
                        if (l7 != null && l7.longValue() == value6) {
                            if (((Boolean) ((Function0) aLambdaS1S0810000_22.l5).invoke()).booleanValue()) {
                                Pair[] pairArr = new Pair[1];
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("aweme://aweme/detaillist/");
                                String strLJ2 = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LJ();
                                if (strLJ2 == null) {
                                    strLJ2 = "";
                                }
                                sb6.append(strLJ2);
                                sb6.append("?ids=");
                                Function0<String> function03 = ((C948440agB) aLambdaS1S0810000_22.l4).LJ;
                                if (function03 != null && (strInvoke = function03.invoke()) != null) {
                                    str2 = strInvoke;
                                }
                                sb6.append(str2);
                                pairArr[0] = TuplesKt.to("schema", StringBuilderCache.release(sb6));
                                Map mapMutableMapOf4 = MapsKt__MapsKt.mutableMapOf(pairArr);
                                Intrinsics.checkNotNull(mapMutableMapOf4, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                                C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf4), AFLambdaS362S0000000_9.get$arr$(4));
                            } else {
                                Pair[] pairArr2 = new Pair[1];
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("sslocal://webcast_webview?type=fullscreen&status_bar_color=white&hide_nav_bar=1&hide_status_bar=0&forbid_right_back=1&url=");
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/highlight_reply_douyin/pages/player/index.html?enter_from=live_trend&room_id=");
                                String strLJ3 = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LJ();
                                if (strLJ3 == null) {
                                    strLJ3 = "";
                                }
                                sb8.append(strLJ3);
                                sb8.append("&index=");
                                String strLIZLLL3 = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LIZLLL();
                                if (strLIZLLL3 != null) {
                                    str2 = strLIZLLL3;
                                }
                                sb8.append(str2);
                                sb8.append("&highlight_type=1&_pia_=1");
                                sb7.append(C0HPG.LIZ(StringBuilderCache.release(sb8)));
                                pairArr2[0] = TuplesKt.to("schema", StringBuilderCache.release(sb7));
                                Map mapMutableMapOf5 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                                Intrinsics.checkNotNull(mapMutableMapOf5, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                                C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf5), AFLambdaS362S0000000_9.get$arr$(5));
                            }
                        } else {
                            Long l8 = (Long) ((Function0) aLambdaS1S0810000_22.l7).invoke();
                            long value7 = video_type.getValue();
                            if (l8 != null && l8.longValue() == value7) {
                                Pair[] pairArr3 = new Pair[1];
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("sslocal://webcast_room?replay_id=");
                                String strLJIIIIZZ2 = ((C948440agB) aLambdaS1S0810000_22.l4).LIZJ.invoke().LJIIIIZZ();
                                if (strLJIIIIZZ2 != null) {
                                    str2 = strLJIIIIZZ2;
                                }
                                sb9.append(str2);
                                sb9.append("&enter_from_merge=live_trend&enter_method=video_head");
                                pairArr3[0] = TuplesKt.to("schema", StringBuilderCache.release(sb9));
                                Map mapMutableMapOf6 = MapsKt__MapsKt.mutableMapOf(pairArr3);
                                Intrinsics.checkNotNull(mapMutableMapOf6, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                                C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf6), AFLambdaS362S0000000_9.get$arr$(6));
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0810000_22(C948440agB c948440agB, C948440agB c948440agB2, Function0<String> function0, Function0<Long> function02, Function0<Boolean> function03, Function0<Integer> function04, boolean z, Function0<Unit> function05, Function0<Boolean> function06, InterfaceC948580agP interfaceC948580agP) {
        super(1);
        this.$t = interfaceC948580agP;
        this.l4 = c948440agB;
        this.l6 = c948440agB2;
        this.l7 = function0;
        this.l5 = function02;
        this.l0 = function03;
        this.z8 = function04;
        this.l3 = z;
        this.l2 = function05;
        this.l1 = function06;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0810000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, boolean z, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function0, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function02, Function1<? super LiveDynamicPageActionType, ? extends Promise<? extends Object>> function1, Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAnchorData, HTSLiveLiveDynamicDetailsForAnchorData>, Unit> function12, Function0<Double> function03, Ref.ObjectRef<Function1<Function0<Unit>, Unit>> objectRef, Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAudienceData, HTSLiveLiveDynamicDetailsForAudienceData>, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l3 = booleanRef;
        this.z8 = booleanRef2;
        this.l0 = z;
        this.l2 = function0;
        this.l5 = function02;
        this.l6 = function1;
        this.l1 = function12;
        this.l4 = function03;
        this.l7 = objectRef;
    }
}
