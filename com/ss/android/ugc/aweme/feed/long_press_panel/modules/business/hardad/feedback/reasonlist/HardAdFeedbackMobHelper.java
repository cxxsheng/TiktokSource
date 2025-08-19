package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist;

import X.C19818012Zb;
import X.C19818112Zc;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HardAdFeedbackMobHelper {
    public static final HardAdFeedbackMobHelper LIZ = new HardAdFeedbackMobHelper();
    public static final String LIZIZ;

    static {
        String str = AppContextManager.getApiHost().API_HOST_I_SNSSDK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("/api/ad/v1/dislike/?feedback_type=2");
        LIZIZ = StringBuilderCache.release(sb2);
    }

    public static String LIZ(String str) {
        if (str.length() == 0) {
            return "long_press";
        }
        if (!Intrinsics.areEqual(str, "more_button")) {
            return str;
        }
        return "share_sign";
    }

    public static String LIZIZ(String str, boolean z) {
        if (str.length() != 0 && !Intrinsics.areEqual(str, "long_press")) {
            if (z) {
                return "feelgood_sharesign";
            }
            return "dislike_sharesign";
        }
        if (z) {
            return "feelgood_longpress";
        }
        return "dislike_longpress";
    }

    @JvmStatic
    public static final void LIZJ(boolean z, LongPressPanelParams params, AwemeRawAd awemeRawAd, boolean z2) {
        String string;
        String uid;
        String str;
        User author;
        Intrinsics.checkNotNullParameter(params, "params");
        HardAdFeedbackMobHelper hardAdFeedbackMobHelper = LIZ;
        String strLIZJ = params.LIZJ();
        hardAdFeedbackMobHelper.getClass();
        String strLIZIZ = LIZIZ(strLIZJ, z);
        Bundle extras = params.getExtras();
        if (extras == null || (string = extras.getString("tag")) == null) {
            string = "draw_ad";
        }
        HashMap map = new HashMap();
        map.put("enter_method", LIZ(params.LIZJ()));
        Aweme aweme = params.getAweme();
        if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        map.put("author_id", uid);
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ(string, "otherclick", awemeRawAd, null, Boolean.FALSE, null);
        c19818112ZcLIZIZ.LIZLLL(strLIZIZ, "refer");
        c19818112ZcLIZIZ.LIZLLL(GsonProtectorUtils.toJson(new Gson(), map), "ad_extra_data");
        c19818112ZcLIZIZ.LJIIIZ();
        if (z2) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("tag", string);
            if (z) {
                str = "feelgood_longpress_card";
            } else {
                str = "dislike_longpress_card";
            }
            eventMapBuilder.appendParam("refer", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("otherclick", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper", "mobAdFeedbackClickEvent", "(ZLcom/ss/android/ugc/aweme/feed/long_press_panel/model/LongPressPanelParams;Lcom/ss/android/ugc/aweme/feed/model/AwemeRawAd;Z)V", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(java.lang.String r9, java.lang.String r10, boolean r11, com.ss.android.ugc.aweme.feed.model.AwemeRawAd r12, java.lang.String r13, java.lang.String r14, java.lang.Integer r15) {
        /*
            java.lang.String r4 = "id"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r4)
            java.lang.String r2 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "tag"
            r5 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper r0 = com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper.LIZ
            r0.getClass()
            java.lang.String r1 = LIZ(r13)
            java.lang.String r0 = "enter_method"
            r3.put(r0, r1)
            r3.put(r4, r9)
            r3.put(r2, r10)
            if (r11 != 0) goto L46
            if (r15 == 0) goto L3f
            int r1 = r15.intValue()
            r0 = -1
            if (r1 == r0) goto L46
            java.lang.String r1 = r15.toString()
            if (r1 != 0) goto L41
        L3f:
            java.lang.String r1 = ""
        L41:
            java.lang.String r0 = "dislike_reason_pos"
            r3.put(r0, r1)
        L46:
            java.lang.String r6 = "otherclick"
            r8 = 0
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r7 = r12
            r10 = r8
            X.12Zc r2 = X.C19818012Zb.LIZIZ(r5, r6, r7, r8, r9, r10)
            java.lang.String r1 = LIZIZ(r13, r11)
            java.lang.String r0 = "refer"
            r2.LIZLLL(r1, r0)
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r3)
            java.lang.String r0 = "ad_extra_data"
            r2.LIZLLL(r1, r0)
            r2.LJIIIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper.LIZLLL(java.lang.String, java.lang.String, boolean, com.ss.android.ugc.aweme.feed.model.AwemeRawAd, java.lang.String, java.lang.String, java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String requestAdFeedback$default(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r14, boolean r15, java.util.List r16, com.ss.android.ugc.aweme.feed.model.Aweme r17, java.lang.String r18, java.lang.String r19, boolean r20, int r21, java.lang.Object r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper.requestAdFeedback$default(com.ss.android.ugc.aweme.feed.model.AwemeRawAd, boolean, java.util.List, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, boolean, int, java.lang.Object):java.lang.String");
    }
}
