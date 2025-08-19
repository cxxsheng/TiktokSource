package com.ss.android.ugc.aweme.minigame_impl.merge.feed;

import X.C2236541CYv;
import X.C2319031FjG;
import X.InterfaceC1659530tB6;
import android.os.Message;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardConfigUtil;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResult;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResultKt;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardEventHandler;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStore;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class MglFeedCardEventHandler extends C2236541CYv implements WeakHandler.IHandler {
    public static final MglFeedCardEventHandler a = new MglFeedCardEventHandler();
    public static String b = "other";
    public static long c;
    public static final WeakHandler d;
    public static boolean e;
    public static MglFeedCardResult f;

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onStop() {
        ALog.i("MglFeedCardEventHandler", "onStop");
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onResume() {
        ALog.i("MglFeedCardEventHandler", "onResume");
        b = "other";
    }

    static {
        WeakHandler weakHandler = new WeakHandler(a);
        QmiHandler.setName2(weakHandler, "MglFeedCardEventHandler_<clinit>_handler");
        d = weakHandler;
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onDynamicCardDislike() {
        ALog.i("MglFeedCardEventHandler", "onDynamicCardDislike");
        LIZ(f, "mp_feed_game_card_click", AFLambdaS407S0000000_48.get$arr$(97));
        b = "dislike";
        LIZJ();
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onFeedDynamicRequestStart() {
        ALog.i("MglFeedCardEventHandler", "onFeedDynamicRequestStart");
        LIZ(null, "mp_feed_game_card_request", AFLambdaS407S0000000_48.get$arr$(100));
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onPause() {
        ALog.i("MglFeedCardEventHandler", "onPause");
        d.sendEmptyMessageDelayed(1001, 500L);
    }

    public static void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stay event need report: ");
        sb.append(e);
        ALog.i("MglFeedCardEventHandler", StringBuilderCache.release(sb));
        if (e) {
            LIZ(f, "mp_feed_game_card_stay", AFLambdaS407S0000000_48.get$arr$(96));
        }
        f = null;
        e = false;
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onDynamicCardOpen() {
        ALog.i("MglFeedCardEventHandler", "onDynamicCardOpen");
        LIZ(f, "mp_feed_game_card_click", AFLambdaS407S0000000_48.get$arr$(98));
        LIZ(f, "mp_click", null);
        b = "play";
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 1001) {
            LIZJ();
        }
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onAppEnterBackground(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppEnterBackground: ");
        sb.append(z);
        ALog.i("MglFeedCardEventHandler", StringBuilderCache.release(sb));
        b = "leave";
        QmiHandler.removeMessages2(d, 1001);
        LIZJ();
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onFeedDynamicRequestResult(final MglFeedCardResult cardResult) {
        Intrinsics.checkNotNullParameter(cardResult, "cardResult");
        ALog.i("MglFeedCardEventHandler", "onFeedDynamicRequestResult");
        LIZ(cardResult, "mp_feed_game_card_request_result", new ALambdaS932S0100000_48(cardResult, 266));
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1CZw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                MglFeedCardResult mglFeedCardResult = cardResult;
                jSONObject.put("request_result_code", mglFeedCardResult.getCode());
                jSONObject.put("request_result_sub_code", mglFeedCardResult.getErrNo());
                JSONObject jSONObject2 = new JSONObject();
                MglFeedCardResult mglFeedCardResult2 = cardResult;
                InterfaceC1659530tB6 interfaceC1659530tB6 = MglFeedCardStore.LIZ;
                String string = MglFeedCardStore.LJII.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                jSONObject2.put("feedCardLog", string);
                jSONObject2.put("request_result", mglFeedCardResult2.getErrMsg());
                BdpAppMonitor.event(null, "mp_feed_game_card_request_result", jSONObject, null, jSONObject2);
            }
        });
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onDynamicCardShow(final boolean z) throws NumberFormatException {
        Integer numValueOf;
        JSONArray jSONArray;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme currentItem;
        int iIntValue;
        int iIntValue2;
        ALog.i("MglFeedCardEventHandler", "onDynamicCardShow");
        InterfaceC1659530tB6 interfaceC1659530tB6LIZIZ = MglFeedCardStore.LIZIZ();
        if (interfaceC1659530tB6LIZIZ != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6LIZIZ.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
            f = MglFeedCardResultKt.createMglFeedCardResult(currentItem);
            ConcurrentHashMap<String, Pair<Integer, Integer>> concurrentHashMap = MglFeedCardStore.LJI;
            if (!concurrentHashMap.containsKey(currentItem.getAid())) {
                String aid = currentItem.getAid();
                if (aid == null) {
                    aid = "";
                }
                concurrentHashMap.put(aid, new Pair<>(Integer.valueOf(MglFeedCardStore.LJFF), Integer.valueOf(currentItem.getAwemePosition())));
            }
            MglFeedCardResult mglFeedCardResult = f;
            if (mglFeedCardResult != null) {
                Pair<Integer, Integer> pair = concurrentHashMap.get(currentItem.getAid());
                if (pair != null) {
                    iIntValue2 = pair.getSecond().intValue();
                } else {
                    iIntValue2 = 0;
                }
                mglFeedCardResult.setShowNum(iIntValue2);
            }
            MglFeedCardResult mglFeedCardResult2 = f;
            if (mglFeedCardResult2 != null) {
                Pair<Integer, Integer> pair2 = concurrentHashMap.get(currentItem.getAid());
                if (pair2 != null) {
                    iIntValue = pair2.getFirst().intValue();
                } else {
                    iIntValue = 0;
                }
                mglFeedCardResult2.setFeedCount(iIntValue);
            }
        }
        LIZ(f, "mp_feed_game_card_show", null);
        LIZ(f, "mp_show", null);
        AFLambdaS407S0000000_48 block = AFLambdaS407S0000000_48.get$arr$(99);
        Intrinsics.checkNotNullParameter(block, "block");
        MglFeedCardConfigUtil.getConfig(block);
        e = true;
        c = System.currentTimeMillis();
        b = "other";
        MglFeedCardResult mglFeedCardResult3 = f;
        if (mglFeedCardResult3 != null && (numValueOf = Integer.valueOf(MglFeedCardResultKt.getCardId(mglFeedCardResult3))) != null) {
            String string = MglFeedCardStorage.LIZ.getString("key_show_data", "");
            if (string.length() == 0) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(string);
            }
            JSONArray jSONArray2 = new JSONArray();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jSONArray.length() > 0) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{"_"}, false, 0, 6, (Object) null);
                    int i2 = Integer.parseInt((String) listSplit$default.get(0));
                    long j = Long.parseLong((String) listSplit$default.get(1));
                    if (i2 == numValueOf.intValue()) {
                        if (DateUtils.LJI(j, jCurrentTimeMillis)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(numValueOf);
                            sb.append('_');
                            sb.append(jCurrentTimeMillis);
                            jSONArray2.put(StringBuilderCache.release(sb));
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(numValueOf);
                        sb2.append('_');
                        sb2.append(jCurrentTimeMillis);
                        jSONArray2.put(StringBuilderCache.release(sb2));
                    }
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(numValueOf);
                sb3.append('_');
                sb3.append(jCurrentTimeMillis);
                jSONArray2.put(StringBuilderCache.release(sb3));
            }
            MglFeedCardStorage.LIZ.put("key_show_data", jSONArray2.toString());
        } else {
            ALog.i("MglFeedCardStorageWrapper", "appendShowGameId error game id is null!!!");
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1CZs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String schema;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("resume", z);
                jSONObject.put("leaveType", MglFeedCardEventHandler.b);
                JSONObject jSONObject2 = new JSONObject();
                MglFeedCardEventHandler.a.getClass();
                MglFeedCardResult mglFeedCardResult4 = MglFeedCardEventHandler.f;
                if (mglFeedCardResult4 == null || (schema = mglFeedCardResult4.getSchema()) == null) {
                    schema = "";
                }
                jSONObject2.put("schema", schema);
                BdpAppMonitor.event(null, "mp_feed_game_card_show", jSONObject, null, jSONObject2);
            }
        });
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onDynamicCardDraw(boolean z, boolean z2) {
        if (!z) {
            b = "draw";
            LIZJ();
        }
    }

    public static void LIZ(final MglFeedCardResult mglFeedCardResult, final String str, final Function1 function1) {
        JSONObject cardInfo;
        if (mglFeedCardResult != null && (cardInfo = MglFeedCardResultKt.getCardInfo(mglFeedCardResult)) != null && cardInfo.optBoolean("track_by_fe")) {
            return;
        }
        if (!C2319031FjG.LJ() && !ABManager.getInstance().getBooleanValue(true, "mgl_feed_card_event_async_opt", 31744, false)) {
            LIZIZ(mglFeedCardResult, str, function1);
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1CYx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MglFeedCardEventHandler mglFeedCardEventHandler = MglFeedCardEventHandler.a;
                    MglFeedCardResult mglFeedCardResult2 = mglFeedCardResult;
                    String str2 = str;
                    Function1<BdpAppEvent.Builder, Unit> function12 = function1;
                    mglFeedCardEventHandler.getClass();
                    MglFeedCardEventHandler.LIZIZ(mglFeedCardResult2, str2, function12);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResult r4, java.lang.String r5, kotlin.jvm.functions.Function1 r6) {
        /*
            r2 = 0
            if (r4 == 0) goto La6
            java.lang.String r1 = r4.getSchema()
        L7:
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Companion r0 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.Companion
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r0.parse(r1)
            com.bytedance.bdp.appbase.base.event.BdpAppEvent$Builder r3 = com.bytedance.bdp.appbase.base.event.BdpAppEvent.builder(r5, r0, r2)
            java.lang.String r1 = "_param_for_special"
            java.lang.String r0 = "micro_game"
            r3.kv(r1, r0)
            java.lang.String r1 = "launch_from"
            java.lang.String r0 = "homepage_hot"
            r3.kv(r1, r0)
            java.lang.String r1 = "location"
            java.lang.String r0 = "feed_card"
            r3.kv(r1, r0)
            java.lang.String r1 = "scene"
            java.lang.String r0 = com.ss.android.ugc.aweme.miniapp_api.MicroConstants.Scene.FEED_CARD
            r3.kv(r1, r0)
            if (r4 == 0) goto La4
            java.lang.String r1 = com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResultKt.getCardType(r4)
        L33:
            java.lang.String r0 = "card_type"
            r3.kv(r0, r1)
            if (r4 == 0) goto La2
            int r0 = com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResultKt.getCardId(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L42:
            java.lang.String r0 = "card_id"
            r3.kv(r0, r1)
            X.19cc r0 = X.C21620319cc.LIZIZ
            com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r0 = r0.LIZIZ()
            float r0 = r0.getValue()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "font_size"
            r3.kv(r0, r1)
            if (r4 == 0) goto La0
            int r0 = r4.getFeedCount()
            if (r0 == 0) goto L9b
            int r0 = r4.getFeedCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L6a:
            java.lang.String r0 = "feed_count"
            r3.kv(r0, r1)
            if (r4 == 0) goto L99
            int r0 = r4.getShowNum()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L79:
            java.lang.String r0 = "draw_order"
            r3.kv(r0, r1)
            if (r4 != 0) goto L9b
            r0 = r2
        L81:
            r3.addKVJsonObject(r0)
            if (r4 == 0) goto L8a
            org.json.JSONObject r2 = com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResultKt.getFeedInfo(r4)
        L8a:
            r3.addKVJsonObject(r2)
            if (r6 == 0) goto L95
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r6.invoke(r3)
        L95:
            r3.flush()
            return
        L99:
            r1 = r2
            goto L79
        L9b:
            org.json.JSONObject r0 = com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResultKt.getGameInfo(r4)
            goto L81
        La0:
            r1 = r2
            goto L6a
        La2:
            r1 = r2
            goto L42
        La4:
            r1 = r2
            goto L33
        La6:
            r1 = r2
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardEventHandler.LIZIZ(com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResult, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
