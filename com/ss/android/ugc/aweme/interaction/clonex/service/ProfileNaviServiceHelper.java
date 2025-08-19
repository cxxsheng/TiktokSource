package com.ss.android.ugc.aweme.interaction.clonex.service;

import X.C01ZN;
import X.C0L4M;
import X.C1AVS;
import X.C1AVY;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.clonex.PublishMentionUser;
import com.ss.android.ugc.aweme.services.clonex.ResultData;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS5S1211000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ProfileNaviServiceHelper {
    public static NaviPublishMediaInfo LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(285));

    public static List LIZIZ(NaviPublishMediaInfo naviPublishMediaInfo) {
        ArrayList arrayList = new ArrayList();
        String actionName = naviPublishMediaInfo.getActionName();
        if (actionName == null) {
            actionName = "";
        }
        arrayList.add(actionName);
        arrayList.addAll(naviPublishMediaInfo.getHashtags());
        return arrayList;
    }

    public static void LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS896S0100000_12(context, 497));
    }

    public static List LIZJ(NaviPublishMediaInfo naviPublishMediaInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PublishMentionUser(naviPublishMediaInfo.getOtherUserId(), naviPublishMediaInfo.getOtherUserSecId(), naviPublishMediaInfo.getOtherUserNickname()));
        arrayList.addAll(naviPublishMediaInfo.getMentionUsers());
        return arrayList;
    }

    public static C0L4M LJ(String str) {
        try {
            if (str == null) {
                str = "";
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C0L4M(jSONObject.optString("mission_id"), jSONObject.optString("mission_name"), jSONObject.optString("mission_type"), jSONObject.optString("mission_extra_json"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.se.pro78", "gmisi", "java/lang/Exception", ProfileManager.VERSION);
            return new C0L4M(null, null, null, null);
        }
    }

    public static void LJIIIZ(ResultData resultData) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        C1AVS c1avs = new C1AVS(resultData.getAvatarPicPath(), resultData.getAvatarId(), resultData.getAvatarVersion());
        c1avs.LJ = resultData.isFirstCreate();
        Long submitReturnTime = resultData.getSubmitReturnTime();
        if (submitReturnTime != null) {
            jLongValue = submitReturnTime.longValue();
        } else {
            jLongValue = -1;
        }
        c1avs.LJFF = jLongValue;
        if (!TextUtils.isEmpty(resultData.getEmotionIcon())) {
            String emotionText = resultData.getEmotionText();
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(resultData.getEmotionIcon());
            c1avs.LIZLLL = new UserVirtualEmotionStruct(emotionText, urlModel);
        }
        C1AVY.b.LJIILLIIL(c1avs, true);
    }

    public static String LIZ(NaviPublishMediaInfo naviPublishMediaInfo) {
        boolean z;
        LinkedHashMap linkedHashMap;
        String strLIZIZ;
        String activityExtraJson = naviPublishMediaInfo.getActivityExtraJson();
        String activityVideoType = naviPublishMediaInfo.getActivityVideoType();
        boolean z2 = false;
        if (activityVideoType != null && !StringsKt__StringsKt.isBlank(activityVideoType)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return activityExtraJson;
        }
        try {
            Map mapLIZ = C01ZN.LIZ(activityExtraJson);
            if (mapLIZ == null) {
                mapLIZ = new LinkedHashMap();
            }
            Map<String, Effect> selectedEffectMap = naviPublishMediaInfo.getSelectedEffectMap();
            if (selectedEffectMap != null) {
                linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(selectedEffectMap.size()));
                for (Object obj : selectedEffectMap.entrySet()) {
                    linkedHashMap.put(((Map.Entry) obj).getKey(), ((Effect) ((Map.Entry) obj).getValue()).getName());
                }
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap == null || linkedHashMap.isEmpty()) {
                z2 = true;
            }
            if (!z2 && (strLIZIZ = C01ZN.LIZIZ(linkedHashMap)) != null) {
                mapLIZ.put("navi_effects", strLIZIZ);
            }
            String actionPoseApplyKey = naviPublishMediaInfo.getActionPoseApplyKey();
            if (actionPoseApplyKey != null) {
                mapLIZ.put("clonex_action_pose_apply_key", actionPoseApplyKey);
            }
            return C01ZN.LIZIZ(mapLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.se.pro78", "com9acexj", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            return activityExtraJson;
        }
    }

    public static String LJFF(NaviPublishMediaInfo naviPublishMediaInfo) {
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) LIZJ(naviPublishMediaInfo)).iterator();
        while (it.hasNext()) {
            PublishMentionUser publishMentionUser = (PublishMentionUser) it.next();
            if (publishMentionUser.getOtherUserNickname() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('@');
                sb2.append(publishMentionUser.getOtherUserNickname());
                sb2.append(' ');
                sb.append(StringBuilderCache.release(sb2));
            }
        }
        Iterator it2 = ((ArrayList) LIZIZ(naviPublishMediaInfo)).iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (!StringsKt__StringsKt.isBlank(str)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" #");
                sb3.append(str);
                sb.append(StringBuilderCache.release(sb3));
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0123 A[PHI: r6
      0x0123: PHI (r6v4 java.lang.String) = (r6v2 java.lang.String), (r6v5 java.lang.String) binds: [B:35:0x0063, B:33:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013c A[PHI: r4
      0x013c: PHI (r4v1 int) = (r4v0 int), (r4v3 int), (r4v3 int) binds: [B:77:0x0138, B:20:0x002c, B:22:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl LIZLLL(com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo r12) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper.LIZLLL(com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo):com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl");
    }

    public static VideoComposer LJI(boolean z, NaviPublishMediaInfo naviPublishMediaInfo) {
        int i;
        AnchorDsl anchorDslLIZLLL = LIZLLL(naviPublishMediaInfo);
        String strLJFF = LJFF(naviPublishMediaInfo);
        if (naviPublishMediaInfo.getType() == 1) {
            i = 2;
        } else {
            String emotionText = naviPublishMediaInfo.getEmotionText();
            if (emotionText != null && emotionText.length() > 0) {
                i = 4;
            } else {
                i = 10;
            }
        }
        return VideoComposerDslKt.videoComposer(new ALambdaS5S1211000_12(naviPublishMediaInfo, z, i, strLJFF, anchorDslLIZLLL, 0));
    }

    public static void LJIIIIZZ(TextDsl textDsl, NaviPublishMediaInfo naviPublishMediaInfo) {
        Ref.IntRef intRef = new Ref.IntRef();
        Iterator it = ((ArrayList) LIZJ(naviPublishMediaInfo)).iterator();
        while (it.hasNext()) {
            PublishMentionUser publishMentionUser = (PublishMentionUser) it.next();
            if (publishMentionUser.getOtherUserNickname() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                textDsl.mentionMarker(new ALambdaS485S0200000_12(intRef, publishMentionUser, 150));
                int i = intRef.element;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(publishMentionUser.getOtherUserNickname());
                sb.append(' ');
                intRef.element = i + StringBuilderCache.release(sb).length();
            }
        }
        Iterator it2 = ((ArrayList) LIZIZ(naviPublishMediaInfo)).iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (!StringsKt__StringsKt.isBlank(str)) {
                textDsl.hashtagMarker(new ALambdaS137S1100000_12(intRef, str, 41));
                int i2 = intRef.element;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                sb2.append(str);
                intRef.element = i2 + StringBuilderCache.release(sb2).length();
            }
        }
    }
}
