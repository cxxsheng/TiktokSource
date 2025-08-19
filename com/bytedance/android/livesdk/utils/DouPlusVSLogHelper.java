package com.bytedance.android.livesdk.utils;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class DouPlusVSLogHelper {
    public static final DouPlusVSLogHelper LIZ = new DouPlusVSLogHelper();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(com.bytedance.ies.sdk.widgets.DataCenter r11) {
        /*
            java.lang.String r10 = "enter_from_merge"
            java.lang.String r2 = "optString(...)"
            java.lang.String r4 = "1"
            if (r11 != 0) goto Le
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        Le:
            java.lang.String r0 = "log_enter_params"
            java.lang.String r5 = ""
            java.lang.Object r0 = r11.get(r0, r5)
            java.lang.String r0 = (java.lang.String) r0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L30
            r1.<init>(r0)     // Catch: org.json.JSONException -> L30
            java.lang.String r0 = "enter_method"
            java.lang.String r9 = r1.optString(r0, r5)     // Catch: org.json.JSONException -> L30
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)     // Catch: org.json.JSONException -> L30
            java.lang.String r8 = r1.optString(r10, r5)     // Catch: org.json.JSONException -> L2e
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)     // Catch: org.json.JSONException -> L2e
            goto L3c
        L2e:
            r3 = move-exception
            goto L32
        L30:
            r3 = move-exception
            r9 = r5
        L32:
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "c.b.a.li.ut.dou36"
            java.lang.String r0 = "gadex"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            r8 = r5
        L3c:
            java.lang.String r1 = "data_vs_episode_data"
            r0 = 0
            java.lang.Object r7 = r11.get(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r7 = (com.bytedance.android.livesdkapi.depend.model.live.episode.Episode) r7
            if (r7 != 0) goto L48
            return r0
        L48:
            long r0 = r7.roomId
            java.lang.String r6 = java.lang.String.valueOf(r0)
            long r0 = r7.getIdExt()
            java.lang.String r2 = java.lang.String.valueOf(r0)
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r7.author()
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.getIdString()
            if (r1 != 0) goto L63
        L62:
            r1 = r5
        L63:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r3.put(r10, r8)
            java.lang.String r0 = "enter_from_method"
            r3.put(r0, r9)
            java.lang.String r0 = "room_id"
            r3.put(r0, r6)
            java.lang.String r0 = "author_id"
            r3.put(r0, r1)
            java.lang.String r0 = "vs_episode_id"
            r3.put(r0, r2)
            com.bytedance.android.livesdk.utils.DouPlusVSLogHelper r2 = com.bytedance.android.livesdk.utils.DouPlusVSLogHelper.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod r0 = r7.episodeMod
            if (r0 == 0) goto La6
            int r1 = r0.episodeStage
        L87:
            r2.getClass()
            r0 = 1
            if (r1 != r0) goto L9a
            java.lang.String r5 = "live"
        L8f:
            java.lang.String r0 = "vs_episode_stage"
            r3.put(r0, r5)
            java.lang.String r0 = "is_ad_event"
            r3.put(r0, r4)
            return r3
        L9a:
            r0 = 3
            if (r1 != r0) goto La0
            java.lang.String r5 = "record"
            goto L8f
        La0:
            r0 = 2
            if (r1 != r0) goto L8f
            java.lang.String r5 = "premiere"
            goto L8f
        La6:
            r1 = -1
            goto L87
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.DouPlusVSLogHelper.LIZ(com.bytedance.ies.sdk.widgets.DataCenter):org.json.JSONObject");
    }

    public static void LIZIZ(long j, DataCenter dataCenter) throws JSONException {
        ILiveDouPlusService iLiveDouPlusService;
        if (dataCenter == null) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter.get("enter_from_dou_plus", (String) bool)).booleanValue() && ((Boolean) dataCenter.get("dou_plus_has_log_vs_show", (String) bool)).booleanValue()) {
            Map<String, String> mapLJ = DouPlusUtil.LJ(dataCenter);
            Intrinsics.checkNotNullExpressionValue(mapLJ, "getDouPlusExtra(...)");
            mapLJ.remove("refer");
            JSONObject jSONObjectLIZ = LIZ(dataCenter);
            if (jSONObjectLIZ != null && (iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)) != null) {
                jSONObjectLIZ.put("duration", String.valueOf(j));
                mapLJ.put("ad_extra_data", String.valueOf(jSONObjectLIZ));
                iLiveDouPlusService.logEvent(true, "vs_ad", "break", mapLJ);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void logShow$default(com.bytedance.android.livesdk.utils.DouPlusVSLogHelper r9, android.os.Bundle r10, com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r11, com.bytedance.ies.sdk.widgets.DataCenter r12, int r13, java.lang.Object r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.DouPlusVSLogHelper.logShow$default(com.bytedance.android.livesdk.utils.DouPlusVSLogHelper, android.os.Bundle, com.bytedance.android.livesdkapi.depend.model.live.episode.Episode, com.bytedance.ies.sdk.widgets.DataCenter, int, java.lang.Object):void");
    }
}
