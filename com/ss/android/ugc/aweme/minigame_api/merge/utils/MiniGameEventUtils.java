package com.ss.android.ugc.aweme.minigame_api.merge.utils;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniGameEventUtils {
    public static final MiniGameEventUtils INSTANCE = new MiniGameEventUtils();

    @JvmStatic
    public static final String getAppId(Aweme aweme) {
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(getSchemaFromAweme(aweme));
        if (schemaInfo != null) {
            return schemaInfo.getAppId();
        }
        return null;
    }

    private final String getOriginalName(Aweme aweme) {
        String name;
        AnchorInfo anchorInfo;
        String extra;
        MicroAppInfo microAppInfo;
        if (aweme != null && (microAppInfo = aweme.getMicroAppInfo()) != null) {
            name = microAppInfo.getName();
        } else {
            name = null;
        }
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                String strOptString = new JSONObject(extra).optString("original_name");
                if (!TextUtils.isEmpty(strOptString)) {
                    return strOptString;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min14.me.ut.min92", "gori1na", "org/json/JSONException", ProfileManager.VERSION);
                return name;
            }
        }
        return name;
    }

    @JvmStatic
    public static final String getSchemaFromAweme(Aweme aweme) {
        String openUrl;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
            openUrl = anchorInfo2.getOpenUrl();
        } else {
            openUrl = null;
        }
        if (TextUtils.isEmpty(openUrl)) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null) {
                return null;
            }
            return awemeRawAdLIZIZ.getMicroAppUrl();
        }
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null) {
            return null;
        }
        return anchorInfo.getOpenUrl();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad A[PHI: r5
      0x00ad: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:49:0x00aa, B:22:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> getMiniGameAdParams(com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            r11 = this;
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            boolean r10 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJJL(r12)
            int r1 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJIIIZ(r12)
            r0 = 2
            r6 = 1
            if (r1 != r0) goto Lcb
            r9 = 1
        L12:
            r3 = 0
            if (r12 == 0) goto Lc7
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r8 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r12)
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r12.getAnchorInfo()
            if (r0 == 0) goto Lc8
            java.lang.String r0 = r0.getOpenUrl()
        L23:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lb1
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Companion r1 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.Companion
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r12)
            if (r0 == 0) goto Laf
            java.lang.String r0 = r0.getMicroAppUrl()
        L35:
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r7 = r1.parse(r0)
        L39:
            java.lang.String r4 = ""
            if (r7 == 0) goto La9
            org.json.JSONObject r1 = r7.getQuery()
            if (r1 == 0) goto La9
            java.lang.String r0 = "projectid"
            java.lang.String r5 = r1.optString(r0, r4)
        L49:
            org.json.JSONObject r1 = r7.getQuery()
            if (r1 == 0) goto Lad
            java.lang.String r0 = "promotionid"
            java.lang.String r4 = r1.optString(r0, r4)
        L55:
            if (r10 == 0) goto La1
            java.lang.String r1 = "dou_plus"
        L59:
            java.lang.String r0 = "is_ad_channel"
            r2.put(r0, r1)
            if (r8 == 0) goto L9e
            boolean r0 = r8.isHardAd()
            r0 = r0 ^ 1
            if (r0 != r6) goto L9e
            java.lang.String r1 = "1"
        L6a:
            java.lang.String r0 = "is_soft_ad"
            r2.put(r0, r1)
            if (r8 == 0) goto L9c
            java.lang.Long r0 = r8.getAdId()
            if (r0 == 0) goto L9c
            java.lang.String r1 = r0.toString()
        L7b:
            java.lang.String r0 = "ad_id"
            r2.put(r0, r1)
            if (r8 == 0) goto L8c
            java.lang.Long r0 = r8.getCreativeId()
            if (r0 == 0) goto L8c
            java.lang.String r3 = r0.toString()
        L8c:
            java.lang.String r0 = "cid"
            r2.put(r0, r3)
            java.lang.String r0 = "project_id"
            r2.put(r0, r5)
            java.lang.String r0 = "promotion_id"
            r2.put(r0, r4)
            return r2
        L9c:
            r1 = r3
            goto L7b
        L9e:
            java.lang.String r1 = "0"
            goto L6a
        La1:
            if (r9 == 0) goto La6
            java.lang.String r1 = "effective_ad"
            goto L59
        La6:
            java.lang.String r1 = "natural"
            goto L59
        La9:
            r5 = r3
            if (r7 == 0) goto Lad
            goto L49
        Lad:
            r4 = r3
            goto L55
        Laf:
            r0 = r3
            goto L35
        Lb1:
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Companion r1 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.Companion
            if (r12 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r12.getAnchorInfo()
            if (r0 == 0) goto Lc5
            java.lang.String r0 = r0.getOpenUrl()
        Lbf:
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r7 = r1.parse(r0)
            goto L39
        Lc5:
            r0 = r3
            goto Lbf
        Lc7:
            r8 = r3
        Lc8:
            r0 = r3
            goto L23
        Lcb:
            r9 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_api.merge.utils.MiniGameEventUtils.getMiniGameAdParams(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.HashMap");
    }

    public final String getMiniGameLaunchFrom(Aweme aweme, String str) {
        return getMiniGameEnterFrom(aweme, str);
    }

    public final String getMiniGameEnterFrom(Aweme aweme, String str) {
        boolean z;
        boolean zLJJJJL = CommonAdDataBaseUtils.LJJJJL(aweme);
        if (CommonAdDataBaseUtils.LJIIIZ(aweme) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!zLJJJJL && !z) {
            if (str == null) {
                return "";
            }
            return str;
        }
        return "ad";
    }

    public final String getMiniGameScene(Aweme aweme, String defaultScene) {
        boolean z;
        Intrinsics.checkNotNullParameter(defaultScene, "defaultScene");
        boolean zLJJJJL = CommonAdDataBaseUtils.LJJJJL(aweme);
        if (CommonAdDataBaseUtils.LJIIIZ(aweme) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (zLJJJJL) {
            String str = MicroConstants.Scene.AD;
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (!z) {
            return defaultScene;
        }
        String str2 = MicroConstants.Scene.AD;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public final String getMiniGameLocation(Aweme aweme, String str, String str2, String defaultPosition) {
        Intrinsics.checkNotNullParameter(defaultPosition, "defaultPosition");
        return getMiniGamePosition(aweme, str, str2, defaultPosition);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMiniGamePosition(Aweme aweme, String str, String str2, String defaultPosition) {
        boolean z;
        T t2;
        Intrinsics.checkNotNullParameter(defaultPosition, "defaultPosition");
        boolean zLJJJJL = CommonAdDataBaseUtils.LJJJJL(aweme);
        if (CommonAdDataBaseUtils.LJIIIZ(aweme) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (TextUtils.isEmpty(str)) {
            if (zLJJJJL) {
                return "ad_40001_dou+";
            }
            if (z) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    if (Intrinsics.areEqual(str2, "general_search")) {
                        t2 = "ad_40016";
                    } else {
                        t2 = "ad_40001";
                    }
                    callResult.value = t2;
                }
                return (String) callScope.getCallResult().value;
            }
            return defaultPosition;
        }
        if (str != null) {
            return str;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0124 A[PHI: r1
      0x0124: PHI (r1v25 java.lang.String) = (r1v19 java.lang.String), (r1v26 java.lang.String) binds: [B:76:0x0122, B:74:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> getEventParamMap(com.ss.android.ugc.aweme.feed.model.Aweme r10, boolean r11, boolean r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_api.merge.utils.MiniGameEventUtils.getEventParamMap(com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean, java.lang.String, java.lang.String):java.util.Map");
    }
}
