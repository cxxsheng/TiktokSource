package com.bytedance.android.livesdk.schema;

import X.C0B2E;
import X.C1486070ofK;
import X.C1621630sBy;
import X.C1713006gX;
import X.C2359291HGy;
import X.C274900AjF;
import X.C277990AoE;
import X.C278840Apb;
import X.C279370AqS;
import X.C279770Ar6;
import X.C905203Yx;
import X.C936910aNa;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.LIVE_FEED_DRAWER_INTER_KEY;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class RoomDrawUtils {
    public static boolean LIZ;

    public static void LIZJ(FeedItem feedItem) {
        Room room;
        User owner;
        if (feedItem != null) {
            int i = feedItem.type;
            if (i == 1 || i == 2) {
                C0B2E c0b2e = feedItem.item;
                if (!(c0b2e instanceof Room) || (room = (Room) c0b2e) == null) {
                    return;
                }
                room.setLog_pb(feedItem.logPb);
                if (room.getOwner() != null && (owner = room.getOwner()) != null) {
                    owner.setLogPb(feedItem.logPb);
                }
                room.setRequestId(feedItem.resId);
            }
        }
    }

    public static void LIZLLL(List list) {
        if (Lists.isEmpty(list)) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            FeedItem feedItem = (FeedItem) it.next();
            if (feedItem != null && feedItem.item == null && feedItem != null) {
                try {
                    feedItem.item = feedItem.getRoom();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo19", "paro", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public static Bundle LJFF(FeedItem feedItem, FeedExtra feedExtra) {
        C0B2E c0b2e;
        Room room;
        JSONObject jSONObject;
        String str = null;
        if (feedItem != null) {
            c0b2e = feedItem.item;
        } else {
            c0b2e = null;
        }
        if (c0b2e != null) {
            C0B2E c0b2e2 = feedItem.item;
            if (!(c0b2e2 instanceof Room) || (room = (Room) c0b2e2) == null) {
                return null;
            }
            Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room);
            if (feedExtra != null) {
                try {
                    bundleLIZJ.putString("live.intent.extra.LOG_PB", feedExtra.LIZ().toString());
                    bundleLIZJ.putString("log_pb", feedExtra.LIZ().toString());
                    if (TextUtils.isEmpty(feedExtra.i) && !TextUtils.isEmpty(feedExtra.LIZ().toString())) {
                        JsonObject jsonObjectLIZ = feedExtra.LIZ();
                        if (jsonObjectLIZ == null || (jSONObject = FastJSONObject.LIZIZ(jsonObjectLIZ)) == null) {
                            jSONObject = new JSONObject(feedExtra.LIZ().toString());
                        }
                        feedExtra.i = JSONObjectProtectorUtils.getString(jSONObject, "impr_id");
                    }
                    bundleLIZJ.putString("live.intent.extra.REQUEST_ID", feedExtra.i);
                    bundleLIZJ.putString("request_id", feedExtra.i);
                    if (feedItem.isRecommendCard) {
                        str = "pop_card";
                    }
                    bundleLIZJ.putString("enter_from_merge_recommend", str);
                    if (!TextUtils.isEmpty(feedItem.liveReason)) {
                        bundleLIZJ.putString("live_reason", feedItem.liveReason);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo19", "rotbun", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("NewFeedStyleEntranceUtils", e);
                    return bundleLIZJ;
                }
            }
            C279770Ar6.LIZ(bundleLIZJ, feedItem);
            return bundleLIZJ;
        }
        return null;
    }

    public static void LJ(long j, String str, String str2, Bundle bundle) {
        HashMap map = new HashMap();
        if (j > 0) {
            map.put("duration", String.valueOf(SystemClock.elapsedRealtime() - j));
            map.put("enter_from_merge", str);
            map.put("enter_method", str2);
            map.put("anchor_id", UserIdCompat.Companion.readUidStrFromBundle(bundle, "anchor_id", "0"));
            map.put("room_id", String.valueOf(bundle.getLong("live.intent.extra.ROOM_ID", 0L)));
            map.put("request_id", bundle.getString("live.intent.extra.REQUEST_ID", ""));
            map.put("action_type", "click");
            map.put("live_window_mode", "full_screen");
            map.put("log_pb", bundle.getString("live.intent.extra.LOG_PB", ""));
            C2359291HGy.LIZLLL().sendLog("livesdk_new_style_feed_duration", map, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v23, types: [T, java.lang.String] */
    public static void LIZ(final Context context, final String enterFromMerge, final String enterMethod, final Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        List<? extends String> value = LIVE_FEED_DRAWER_INTER_KEY.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String strLIZ = C274900AjF.LIZ(enterFromMerge, enterMethod, value, null);
        if (TextUtils.isEmpty(strLIZ)) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(enterFromMerge);
        sb.append('-');
        sb.append(enterMethod);
        String strRelease = StringBuilderCache.release(sb);
        HashMap map = new HashMap();
        map.put("action_type", "enter_auto_%s_refresh");
        UrlBuilder urlBuilder = new UrlBuilder("/webcast/feed/");
        urlBuilder.addParam("source_key", strLIZ);
        urlBuilder.addParam("need_map", 1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = urlBuilder.build();
        if (bundle != null && (string = bundle.getString("live.intent.extra.RELEVANT_LIVE_REQ_PARAMS")) != null && !TextUtils.isEmpty(string)) {
            HashMap map2 = new HashMap();
            map2.put("req_param", string);
            String strLIZ2 = C277990AoE.LIZ((String) objectRef.element, map2);
            if (!StringUtils.isEmpty(strLIZ2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) objectRef.element);
                sb2.append(strLIZ2);
                objectRef.element = StringBuilderCache.release(sb2);
            }
        }
        if (C278840Apb.LIZ.getValue().intValue() > 0) {
            map.put("viewed_history", C905203Yx.LIZ());
        }
        final C279370AqS c279370AqS = new C279370AqS(BaseFeedMonitor.Scene.SERVICE_SCENE_ROOM_DRAW_SCHEMA);
        c279370AqS.LJIIZILJ();
        C1713006gX.LIZLLL().getClass();
        FeedApi feedApi = (FeedApi) LiveClient.get().getService(FeedApi.class);
        String str = (String) objectRef.element;
        long j = -1;
        if (bundle != null) {
            j = bundle.getLong("draw_room_id", -1L);
        }
        feedApi.feed(str, 0L, "", 1L, j, "0", strRelease, "", map).map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(255), 39)).doOnNext(new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(123), 409)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<Pair<List<? extends FeedItem>, FeedExtra>, Unit>() { // from class: com.bytedance.android.livesdk.schema.RoomDrawUtils$enterDrawerFeed$disposable$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<List<? extends FeedItem>, FeedExtra> pair) throws JSONException {
                int i;
                Pair<List<? extends FeedItem>, FeedExtra> pair2 = pair;
                c279370AqS.LJIJJLI(BaseFeedMonitor.RequestType.SERVICE_REQUEST_TYPE_REFRESH);
                JSONObject jSONObject = new JSONObject();
                if (pair2 != null && !Lists.isEmpty((List) pair2.first) && ((List) pair2.first).get(0) != null) {
                    C936910aNa.LJIIIIZZ("ttlive_feed_enter_all", 0, jSONObject);
                    Object first = pair2.first;
                    Intrinsics.checkNotNullExpressionValue(first, "first");
                    FeedExtra feedExtra = (FeedExtra) pair2.second;
                    String element = objectRef.element;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    Bundle bundleLIZIZ = RoomDrawUtils.LIZIZ((List) first, feedExtra, jElapsedRealtime, enterFromMerge, enterMethod, null, null);
                    bundleLIZIZ.putString("live.intent.extra.FEED_URL", objectRef.element);
                    RoomDrawUtils.LJ(jElapsedRealtime, enterFromMerge, enterMethod, bundleLIZIZ);
                    Bundle bundle2 = bundle;
                    if (bundle2 != null) {
                        bundleLIZIZ.putAll(bundle2);
                    }
                    IHostAction iHostActionLIZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ();
                    Context context2 = context;
                    Object obj = ((List) pair2.first).get(0);
                    Intrinsics.checkNotNull(obj);
                    iHostActionLIZ.startLive(context2, ((FeedItem) obj).item.getId(), bundleLIZIZ);
                } else {
                    if (NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
                        i = R.string.__res_0x7f119642;
                    } else {
                        i = R.string.__res_0x7f11a110;
                    }
                    ToastUtil.centerToast(i);
                    C936910aNa.LJIIIIZZ("ttlive_feed_enter_all", 2, jSONObject);
                }
                return Unit.INSTANCE;
            }
        }, 409), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c279370AqS, 639), 409));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LIZIZ(java.util.List r8, com.bytedance.android.live.base.model.feed.FeedExtra r9, long r10, java.lang.String r12, java.lang.String r13, java.lang.String r14, com.bytedance.android.livesdk.schema.model.RoomDrawSchemaModel r15) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.RoomDrawUtils.LIZIZ(java.util.List, com.bytedance.android.live.base.model.feed.FeedExtra, long, java.lang.String, java.lang.String, java.lang.String, com.bytedance.android.livesdk.schema.model.RoomDrawSchemaModel):android.os.Bundle");
    }
}
