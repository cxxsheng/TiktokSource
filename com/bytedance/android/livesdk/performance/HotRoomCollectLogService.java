package com.bytedance.android.livesdk.performance;

import X.C929660aBt;
import X.C929670aBu;
import X.C936250aMW;
import X.C936260aMX;
import X.C936270aMY;
import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdkapi.performance.IHotRoomLogCollectService;
import com.bytedance.android.livesdkapi.performance.Performance;
import com.bytedance.crash.util.DateUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS70S2100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class HotRoomCollectLogService implements IHotRoomLogCollectService {
    public static final C936270aMY Companion = new Object() { // from class: X.0aMY
    };
    public C936250aMW currentRoomInfo;
    public final List<C936250aMW> roomInfoLogList = new ArrayList();

    public HotRoomCollectLogService() {
        ServiceManager.registerService(IHotRoomLogCollectService.class, this);
        ALogger.i("HotRoomCollectLogService", "service registered");
    }

    public final String getTime() {
        String str = DateUtils.getDateInstance().format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final JSONArray getExtra() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (C936250aMW c936250aMW : this.roomInfoLogList) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_id", c936250aMW.LJII());
            jSONObject.put("room_name", c936250aMW.LJIIIIZZ());
            jSONObject.put("anchor_id", c936250aMW.LIZ());
            jSONObject.put("anchor_name", c936250aMW.LIZIZ());
            jSONObject.put("enter_room_time", c936250aMW.LIZJ());
            jSONObject.put("exit_room_time", c936250aMW.LJ());
            jSONObject.put("exit_reason", c936250aMW.LIZLLL());
            JSONArray jSONArray2 = new JSONArray();
            for (C936260aMX c936260aMX : c936250aMW.LJI()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("time", c936260aMX.LJI());
                jSONObject2.put("stall_ui_serious_rate", Float.valueOf(c936260aMX.LIZLLL()));
                jSONObject2.put("stall_ui_moderate_rate", Float.valueOf(c936260aMX.LIZJ()));
                jSONObject2.put("stall_ui_slight_rate", Float.valueOf(c936260aMX.LJ()));
                jSONObject2.put("fps", Float.valueOf(c936260aMX.LIZ()));
                jSONObject2.put("stall_video_rate", Float.valueOf(c936260aMX.LJFF()));
                jSONArray2.put(jSONObject2);
            }
            jSONObject.put("performance", jSONArray2);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    @Override // com.bytedance.android.livesdkapi.performance.IHotRoomLogCollectService
    public void collectPerformance(Performance performance) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS547S0200000_22(this, performance, 100));
    }

    @Override // com.bytedance.android.livesdkapi.performance.IHotRoomLogCollectService
    public void exitRoom(String roomId, String exitReason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS70S2100000_22(this, roomId, exitReason, 1));
    }

    @Override // com.bytedance.android.livesdkapi.performance.IHotRoomLogCollectService
    public void enterRoom(final String roomId, final String roomName, final String anchorId, final String anchorName) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomName, "roomName");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorName, "anchorName");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.performance.HotRoomCollectLogService.enterRoom.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int iIntValue;
                String str;
                String str2;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<String> list = LiveInitSettingKeys.get_LIVE_HOT_ROOM_PERFORMANCE_SETTING().LIZJ;
                if (list != null) {
                    String str3 = anchorId;
                    String str4 = roomId;
                    String str5 = roomName;
                    String str6 = anchorName;
                    HotRoomCollectLogService hotRoomCollectLogService = HotRoomCollectLogService.this;
                    for (String str7 : list) {
                        if (!Intrinsics.areEqual(str3, str7) && !Intrinsics.areEqual("all", str7)) {
                            str = str3;
                            str2 = str4;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("add room:");
                            sb.append(str4);
                            sb.append(" to list ,config: ");
                            sb.append(str7);
                            ALogger.i("HotRoomCollectLogService", StringBuilderCache.release(sb));
                            str = str3;
                            str2 = str4;
                            C936250aMW c936250aMW = new C936250aMW(str4, str5, str3, str6, hotRoomCollectLogService.getTime(), jElapsedRealtime);
                            hotRoomCollectLogService.currentRoomInfo = c936250aMW;
                            hotRoomCollectLogService.roomInfoLogList.add(c936250aMW);
                        }
                        str3 = str;
                        str4 = str2;
                    }
                }
                Integer numValueOf = Integer.valueOf(LiveInitSettingKeys.get_LIVE_HOT_ROOM_PERFORMANCE_SETTING().LJFF);
                int iIntValue2 = numValueOf.intValue();
                if (iIntValue2 <= 6000 && iIntValue2 >= 60) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 300;
                }
                Iterator<C936250aMW> it = HotRoomCollectLogService.this.roomInfoLogList.iterator();
                if (it.hasNext()) {
                    C936250aMW next = it.next();
                    if (next.LJFF + (iIntValue * 1000) < jElapsedRealtime) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("delete room:");
                        sb2.append(next.LJII());
                        sb2.append(" from list");
                        ALogger.i("HotRoomCollectLogService", StringBuilderCache.release(sb2));
                        it.remove();
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.performance.IHotRoomLogCollectService
    public void sendComment(final String content, final String roomId, final String roomName, final String anchorId, final String anchorName) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomName, "roomName");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorName, "anchorName");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.performance.HotRoomCollectLogService.sendComment.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    r13 = this;
                    X.0aM1 r0 = com.bytedance.android.livesdk.config.LiveInitSettingKeys.get_LIVE_HOT_ROOM_PERFORMANCE_SETTING()
                    java.util.List<java.lang.String> r0 = r0.LJI
                    r4 = 0
                    if (r0 == 0) goto L51
                    java.lang.String r5 = r2
                    java.util.Iterator r3 = r0.iterator()
                    r2 = 0
                L10:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L2a
                    java.lang.Object r1 = r3.next()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
                    if (r0 != 0) goto L28
                    java.lang.String r0 = "all"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 == 0) goto L10
                L28:
                    r2 = 1
                    goto L10
                L2a:
                    if (r2 == 0) goto L51
                    X.0aM1 r0 = com.bytedance.android.livesdk.config.LiveInitSettingKeys.get_LIVE_HOT_ROOM_PERFORMANCE_SETTING()
                    java.util.List<java.lang.String> r0 = r0.LJ
                    r3 = 0
                    r2 = 2
                    if (r0 == 0) goto L54
                    java.lang.String r5 = r3
                    java.util.Iterator r1 = r0.iterator()
                L3c:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L54
                    java.lang.Object r0 = r1.next()
                    java.lang.String r0 = (java.lang.String) r0
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    boolean r0 = kotlin.text.StringsKt.contains$default(r5, r0, r4, r2, r3)
                    if (r0 == 0) goto L3c
                L51:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L54:
                    X.0aM1 r0 = com.bytedance.android.livesdk.config.LiveInitSettingKeys.get_LIVE_HOT_ROOM_PERFORMANCE_SETTING()
                    java.util.List<java.lang.String> r0 = r0.LIZLLL
                    if (r0 == 0) goto L51
                    java.lang.String r12 = r3
                    com.bytedance.android.livesdk.performance.HotRoomCollectLogService r5 = r4
                    java.lang.String r7 = r5
                    java.lang.String r8 = r6
                    java.lang.String r9 = r2
                    java.lang.String r10 = r7
                    java.util.Iterator r1 = r0.iterator()
                L6c:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L51
                    java.lang.Object r6 = r1.next()
                    java.lang.String r6 = (java.lang.String) r6
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                    boolean r0 = kotlin.text.StringsKt.contains$default(r12, r6, r4, r2, r3)
                    if (r0 == 0) goto L6c
                    java.lang.String r11 = "comment"
                    r5.uploadLog(r6, r7, r8, r9, r10, r11, r12)
                    goto L51
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.performance.HotRoomCollectLogService.C2428081.invoke():java.lang.Object");
            }
        });
    }

    public final void uploadLog(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ("hot_room_performance_log", "hot_room_performance_log");
        c929660aBtLIZ.LJ = "webcast_client_tech";
        c929660aBtLIZ.LJII = str4;
        c929660aBtLIZ.LJI = str2;
        c929660aBtLIZ.LIZIZ(str6, "trigger");
        c929660aBtLIZ.LIZIZ(str, "keyword");
        c929660aBtLIZ.LIZIZ(str3, "room_name");
        c929660aBtLIZ.LIZIZ(str5, "anchor_name");
        c929660aBtLIZ.LIZIZ(str7, UGCMonitor.EVENT_COMMENT);
        c929660aBtLIZ.LIZIZ(JsonUtil.toJSONString(getExtra()), "data");
        TraceMonitor.monitorEvent(c929660aBtLIZ.LIZ(), null);
    }
}
