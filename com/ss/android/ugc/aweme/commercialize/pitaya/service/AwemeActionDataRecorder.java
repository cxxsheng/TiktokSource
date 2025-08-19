package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C01JJ;
import X.C01RN;
import X.C372901Qe;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.ab.AwemeActionDataRecorderAB;
import com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder;
import com.ss.android.ugc.aweme.feed.experiment.ActionMaskRecordOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AwemeActionDataRecorder implements IAwemeActionDataRecorder {
    public static volatile AwemeActionDataRecorder LJFF;
    public int LIZIZ;
    public final Lazy LIZLLL;
    public final AwemeActionDataRecorder$recordJsonMap$1 LJ;
    public final AwemeActionDataRecorder$interactiveMaskDetailMap$1 LIZ = new AwemeActionDataRecorder$interactiveMaskDetailMap$1(C01JJ.LIZ());
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(208));

    public static AwemeActionDataRecorder LIZIZ() {
        if (LJFF == null) {
            synchronized (AwemeActionDataRecorder.class) {
                if (LJFF == null) {
                    LJFF = new AwemeActionDataRecorder();
                }
            }
        }
        return LJFF;
    }

    public static IAwemeActionDataRecorder LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAwemeActionDataRecorder.class, false);
        if (serviceFromMap != null) {
            return (IAwemeActionDataRecorder) serviceFromMap;
        }
        return LIZIZ();
    }

    public AwemeActionDataRecorder() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((AwemeActionDataRecorder$recordSize$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeActionDataRecorder$recordSize$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                C372901Qe c372901Qe = AwemeActionDataRecorderAB.LIZ;
                return Integer.valueOf(((C372901Qe) AwemeActionDataRecorderAB.LIZIZ.getValue()).LIZIZ());
            }
        });
        this.LIZLLL = lazy;
        this.LJ = new AwemeActionDataRecorder$recordJsonMap$1(this, ((Number) lazy.getValue()).intValue());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder
    public final String LJJJLL() {
        if (C01JJ.LIZ() > 0) {
            int iLIZ = C01JJ.LIZ();
            while (this.LIZ.size() > iLIZ) {
                AwemeActionDataRecorder$interactiveMaskDetailMap$1 awemeActionDataRecorder$interactiveMaskDetailMap$1 = this.LIZ;
                awemeActionDataRecorder$interactiveMaskDetailMap$1.remove((Object) awemeActionDataRecorder$interactiveMaskDetailMap$1.entrySet().iterator().next().getKey());
            }
            AwemeActionDataRecorder$interactiveMaskDetailMap$1 awemeActionDataRecorder$interactiveMaskDetailMap$12 = this.LIZ;
            Intrinsics.checkNotNull(awemeActionDataRecorder$interactiveMaskDetailMap$12, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(awemeActionDataRecorder$interactiveMaskDetailMap$12));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder
    public final String LJJJLZIJ(Aweme aweme) {
        String aid;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder
    public final boolean LJJL(String str) {
        return CollectionsKt___CollectionsKt.contains((List) this.LIZJ.getValue(), str);
    }

    public final JSONObject LIZJ(String str) {
        JSONObject jSONObject = (JSONObject) this.LJ.get((Object) str);
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            this.LJ.put(str, jSONObject2);
            return jSONObject2;
        }
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder
    public final int LJJLIIIJ(String lastAdType) {
        Intrinsics.checkNotNullParameter(lastAdType, "lastAdType");
        if (C01RN.LIZIZ() && Intrinsics.areEqual(lastAdType, "feedad")) {
            return this.LIZIZ;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder
    public final JSONObject LJJJZ(String str) {
        if (str == null) {
            new JSONObject();
        }
        if (this.LJ.get((Object) str) == null) {
            this.LJ.put(str, new JSONObject());
        }
        JSONObject jSONObject = (JSONObject) this.LJ.get((Object) str);
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039 A[PHI: r0
      0x0039: PHI (r0v7 java.lang.String) = (r0v6 java.lang.String), (r0v9 java.lang.String) binds: [B:19:0x0036, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJLIIIIJ(java.lang.String r4, org.json.JSONObject r5) {
        /*
            r3 = this;
            java.lang.String r2 = ""
            if (r5 == 0) goto Lc
            java.lang.String r0 = "group_id"
            java.lang.String r1 = r5.optString(r0)
            if (r1 != 0) goto Ld
        Lc:
            r1 = r2
        Ld:
            int r0 = r1.length()
            if (r0 != 0) goto L3a
            java.lang.String r0 = "livesdk_live_play"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L26
            if (r5 == 0) goto L25
            java.lang.String r0 = "room_id"
            java.lang.String r0 = r5.optString(r0)
            if (r0 != 0) goto L39
        L25:
            return r2
        L26:
            java.lang.String r0 = "realtime_click"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L3a
            if (r5 == 0) goto L25
            java.lang.String r0 = "ext_value"
            java.lang.String r0 = r5.optString(r0)
            if (r0 != 0) goto L39
            return r2
        L39:
            return r0
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeActionDataRecorder.LJJLIIIIJ(java.lang.String, org.json.JSONObject):java.lang.String");
    }

    public final void LIZLLL(int i, String str) throws JSONException {
        JSONObject jSONObject = (JSONObject) this.LJ.get((Object) str);
        if (jSONObject == null) {
            return;
        }
        try {
            int iOptInt = jSONObject.optInt("action_mask", 0);
            if (iOptInt == 0) {
                iOptInt = i;
            }
            JSONObject jSONObject2 = (JSONObject) this.LJ.get((Object) str);
            if (jSONObject2 != null) {
                jSONObject2.put("action_mask", iOptInt | i);
            }
            if (((Boolean) ActionMaskRecordOptExperiment.LIZ.getValue()).booleanValue()) {
                this.LIZIZ |= i;
                if (this.LIZ.get((Object) str) == null) {
                    this.LIZ.put(str, Integer.valueOf(i));
                } else {
                    AwemeActionDataRecorder$interactiveMaskDetailMap$1 awemeActionDataRecorder$interactiveMaskDetailMap$1 = this.LIZ;
                    Object obj = awemeActionDataRecorder$interactiveMaskDetailMap$1.get((Object) str);
                    Intrinsics.checkNotNull(obj);
                    awemeActionDataRecorder$interactiveMaskDetailMap$1.put(str, Integer.valueOf(i | ((Number) obj).intValue()));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.se.awe115", "recint9beh", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder
    public final JSONObject LJJLI(String str, String str2, JSONObject jSONObject) throws JSONException {
        boolean z;
        if (str2 != null && jSONObject != null) {
            if (!Intrinsics.areEqual(str2, "follow_cancel") && !Intrinsics.areEqual(str2, "realtime_click")) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                String strOptString = jSONObject.optString("homepage_hot_scene", "");
                String strOptString2 = jSONObject.optString("home_enter_page", "");
                String strOptString3 = jSONObject.optString("enter_from", "");
                String strOptString4 = jSONObject.optString("enter_from_merge", "");
                if (!Intrinsics.areEqual(strOptString, UGCMonitor.TYPE_VIDEO) && !Intrinsics.areEqual(strOptString4, "homepage_video_hotsoon") && !Intrinsics.areEqual(strOptString2, "homepage_video_hotsoon") && !Intrinsics.areEqual(strOptString3, "homepage_hot") && !Intrinsics.areEqual(strOptString4, "homepage_hot")) {
                    return null;
                }
            }
            if (str == null) {
                str = LJJLIIIIJ(str2, jSONObject);
            }
            if (str.length() == 0) {
                return null;
            }
            switch (str2.hashCode()) {
                case -1642623552:
                    if (str2.equals("post_comment")) {
                        LIZLLL(4, str);
                        break;
                    }
                    break;
                case -1617968008:
                    if (str2.equals("video_play")) {
                        LIZLLL(0, str);
                        break;
                    }
                    break;
                case -1408181836:
                    if (str2.equals("realtime_click")) {
                        LIZJ(str).put("ad_clicked", 1);
                        break;
                    }
                    break;
                case -1330248535:
                    if (str2.equals("click_comment_button")) {
                        LIZLLL(256, str);
                        break;
                    }
                    break;
                case -1268958287:
                    if (str2.equals("follow")) {
                        LIZLLL(16, str);
                        break;
                    }
                    break;
                case -1213756323:
                    if (str2.equals("enter_tag_detail")) {
                        LIZLLL(1024, str);
                        LIZJ(str).put("enter_tag_detail_time", System.currentTimeMillis());
                        break;
                    }
                    break;
                case -1115125979:
                    if (str2.equals("click_more_button")) {
                        LIZLLL(512, str);
                        break;
                    }
                    break;
                case -795864119:
                    if (str2.equals("enter_personal_detail")) {
                        Object objOpt = jSONObject.opt("enter_method");
                        if (Intrinsics.areEqual("click_head", objOpt) || Intrinsics.areEqual("click_name", objOpt) || Intrinsics.areEqual("slide_left", objOpt) || Intrinsics.areEqual("video_at", objOpt)) {
                            LIZLLL(32, str);
                            LIZJ(str).put("enter_personal_detail_time", System.currentTimeMillis());
                        }
                        break;
                    }
                    break;
                case -776299127:
                    if (str2.equals("anchor_entrance_click")) {
                        String strOptString5 = jSONObject.optString("anchor_type", "");
                        Intrinsics.checkNotNull(strOptString5);
                        if (strOptString5.length() > 0) {
                            LIZJ(str).put("anchor_entrance_click", strOptString5);
                        }
                        break;
                    }
                    break;
                case -405326491:
                    if (str2.equals("favourite_video")) {
                        LIZLLL(4096, str);
                        break;
                    }
                    break;
                case -17674694:
                    if (str2.equals("video_play_finish")) {
                        LIZLLL(1, str);
                        break;
                    }
                    break;
                case 3321751:
                    if (str2.equals("like")) {
                        LIZLLL(2, str);
                        break;
                    }
                    break;
                case 313462789:
                    if (str2.equals("real_time_play")) {
                        LIZLLL(2048, str);
                        break;
                    }
                    break;
                case 409478171:
                    if (str2.equals("share_video")) {
                        LIZLLL(8, str);
                        break;
                    }
                    break;
                case 552900296:
                    if (str2.equals("follow_cancel")) {
                        LIZJ(str).put("follow_status", 0);
                        break;
                    }
                    break;
                case 776378383:
                    if (str2.equals("product_entrance_click")) {
                        LIZJ(str).put("anchor_entrance_click", "cart");
                        break;
                    }
                    break;
                case 1418007304:
                    if (str2.equals("live_end")) {
                        LIZJ(str).put("is_live_end", 1);
                        break;
                    }
                    break;
                case 1438590386:
                    if (str2.equals("enter_music_detail")) {
                        LIZLLL(64, str);
                        LIZJ(str).put("enter_music_detail_time", System.currentTimeMillis());
                        break;
                    }
                    break;
                case 1499179894:
                    if (str2.equals("livesdk_live_play")) {
                        String strOptString6 = jSONObject.optString("enter_method", "");
                        Intrinsics.checkNotNull(strOptString6);
                        if (strOptString6.length() > 0) {
                            LIZJ(str).put("enter_live", strOptString6);
                        }
                        break;
                    }
                    break;
                case 1934435656:
                    if (str2.equals("bottom_bar_click")) {
                        String strOptString7 = jSONObject.optString("bar_name", "");
                        Intrinsics.checkNotNull(strOptString7);
                        if (strOptString7.length() > 0) {
                            LIZJ(str).put("bottom_bar_click", strOptString7);
                        }
                        break;
                    }
                    break;
            }
            return null;
        }
        return null;
    }
}
