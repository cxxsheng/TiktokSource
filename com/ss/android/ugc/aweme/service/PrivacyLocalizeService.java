package com.ss.android.ugc.aweme.service;

import X.C114H;
import X.C114J;
import X.C199900j4;
import X.C200000j5;
import X.C381670Er4;
import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.privacy.localize.PrivacyStatus;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class PrivacyLocalizeService implements IPrivacyLocalizeService {
    public static volatile PrivacyLocalizeService LIZ;

    public static PrivacyLocalizeService LJII() {
        if (LIZ == null) {
            synchronized (PrivacyLocalizeService.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyLocalizeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final boolean LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        List<String> list = C200000j5.LIZIZ;
        if (list == null) {
            list = C200000j5.LIZ;
        }
        return list.contains(scene);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final boolean LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        List<String> list = C199900j4.LIZIZ;
        if (list == null) {
            list = C199900j4.LIZ;
        }
        return list.contains(scene);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final void LIZJ(C114H struct) throws JSONException {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(struct, "struct");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("awemeID", struct.LIZLLL);
        jSONObject.put("userID", struct.LIZJ);
        jSONObject.put("curremtUserID", AccountProxyService.userService().getCurUserId());
        jSONObject.put("originResult", struct.LJ ? 1 : 0);
        jSONObject.put("illegalType", struct.LJFF ? 1 : 0);
        jSONObject.put(Scene.SCENE_SERVICE, struct.LIZ);
        List<String> list = struct.LJI;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObject.put("filterReason", strJoinToString$default);
        List<String> list2 = C199900j4.LIZIZ;
        if (list2 == null) {
            list2 = C199900j4.LIZ;
        }
        jSONObject.put("hitWhiteList", CollectionsKt___CollectionsKt.contains(list2, struct.LIZ) ? 1 : 0);
        ApmAgent.monitorEvent("awe_local_data_privacy_check_play", jSONObject, null, null);
        if (struct.LJFF) {
            ApmAgent.monitorEvent("privacy_check_play_intercept", jSONObject, null, null);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("privacy_check_play_intercept", jSONObject, "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "monitorVideoCheck", "(Lcom/ss/android/ugc/aweme/privacy/model/PrivacyMonitorStruct;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final void LJ(C114H struct) throws JSONException {
        String uid;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(struct, "struct");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("awemeID", struct.LIZLLL);
        User user = struct.LIZIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        jSONObject.put("userID", uid);
        jSONObject.put("curremtUserID", AccountProxyService.userService().getCurUserId());
        jSONObject.put("originResult", struct.LJ ? 1 : 0);
        jSONObject.put("illegalType", struct.LJFF ? 1 : 0);
        List<String> list = struct.LJI;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObject.put("filterReason", strJoinToString$default);
        List<String> list2 = C200000j5.LIZIZ;
        if (list2 == null) {
            list2 = C200000j5.LIZ;
        }
        jSONObject.put("hitWhiteList", CollectionsKt___CollectionsKt.contains(list2, struct.LIZ) ? 1 : 0);
        if (Intrinsics.areEqual(struct.LIZ, "homepage_hot")) {
            ApmAgent.monitorEvent("awe_local_data_privacy_check_hot_feed", jSONObject, null, null);
            if (struct.LJFF) {
                ApmAgent.monitorEvent("privacy_check_hot_feed_intercept", jSONObject, null, null);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("privacy_check_hot_feed_intercept", jSONObject, "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "monitorFeedPrivacy", "(Lcom/ss/android/ugc/aweme/privacy/model/PrivacyMonitorStruct;)V", "0");
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(struct.LIZ, "homepage_familiar")) {
            return;
        }
        ApmAgent.monitorEvent("awe_local_data_privacy_check_familiar_feed", jSONObject, null, null);
        if (!struct.LJFF) {
            return;
        }
        ApmAgent.monitorEvent("privacy_check_familiar_feed_intercept", jSONObject, null, null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("privacy_check_familiar_feed_intercept", jSONObject, "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "monitorFeedPrivacy", "(Lcom/ss/android/ugc/aweme/privacy/model/PrivacyMonitorStruct;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final void LJFF(C114H struct) throws JSONException {
        String uid;
        String requestId;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(struct, "struct");
        JSONObject jSONObject = new JSONObject();
        User user = struct.LIZIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        jSONObject.put("userID", uid);
        jSONObject.put("curremtUserID", AccountProxyService.userService().getCurUserId());
        User user2 = struct.LIZIZ;
        if (user2 != null) {
            requestId = user2.getRequestId();
        } else {
            requestId = null;
        }
        jSONObject.put("requestID", requestId);
        jSONObject.put("originResult", struct.LJ ? 1 : 0);
        jSONObject.put("illegalType", struct.LJFF ? 1 : 0);
        List<String> list = struct.LJI;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObject.put("filterReason", strJoinToString$default);
        List<String> list2 = C200000j5.LIZIZ;
        if (list2 == null) {
            list2 = C200000j5.LIZ;
        }
        jSONObject.put("hitWhiteList", CollectionsKt___CollectionsKt.contains(list2, struct.LIZ) ? 1 : 0);
        ApmAgent.monitorEvent("awe_local_data_privacy_check_recommend_list", jSONObject, null, null);
        if (struct.LJFF) {
            ApmAgent.monitorEvent("privacy_check_recommend_list_intercept", jSONObject, null, null);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("privacy_check_recommend_list_intercept", jSONObject, "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "monitorRecommendPrivacy", "(Lcom/ss/android/ugc/aweme/privacy/model/PrivacyMonitorStruct;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final void LJI(C114H struct) throws JSONException {
        String uid;
        String requestId;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(struct, "struct");
        JSONObject jSONObject = new JSONObject();
        User user = struct.LIZIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        jSONObject.put("userID", uid);
        jSONObject.put("curremtUserID", AccountProxyService.userService().getCurUserId());
        User user2 = struct.LIZIZ;
        if (user2 != null) {
            requestId = user2.getRequestId();
        } else {
            requestId = null;
        }
        jSONObject.put("requestID", requestId);
        jSONObject.put("originResult", struct.LJ ? 1 : 0);
        jSONObject.put("illegalType", struct.LJFF ? 1 : 0);
        jSONObject.put(Scene.SCENE_SERVICE, struct.LIZ);
        List<String> list = struct.LJI;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObject.put("filterReason", strJoinToString$default);
        List<String> list2 = C200000j5.LIZIZ;
        if (list2 == null) {
            list2 = C200000j5.LIZ;
        }
        jSONObject.put("hitWhiteList", CollectionsKt___CollectionsKt.contains(list2, struct.LIZ) ? 1 : 0);
        ApmAgent.monitorEvent("awe_local_data_privacy_check_user_list", jSONObject, null, null);
        if (struct.LJFF) {
            ApmAgent.monitorEvent("privacy_check_user_list_intercept", jSONObject, null, null);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("privacy_check_user_list_intercept", jSONObject, "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "com.ss.android.ugc.aweme.service.PrivacyLocalizeService", "monitorUserPrivacy", "(Lcom/ss/android/ugc/aweme/privacy/model/PrivacyMonitorStruct;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final Map<String, List<String>> LIZ(List<String> uidList, C114J params) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (params.LIZ) {
            for (Object obj : C381670Er4.LIZ(uidList, PrivacyStatus.Block)) {
                List list = (List) linkedHashMap.get(obj);
                if (list != null) {
                    if (!list.contains("block")) {
                        list.add("block");
                    }
                } else {
                    linkedHashMap.put(obj, CollectionsKt__CollectionsKt.mutableListOf("block"));
                }
            }
        }
        if (params.LIZIZ) {
            for (Object obj2 : C381670Er4.LIZ(uidList, PrivacyStatus.ReverseBlock)) {
                List list2 = (List) linkedHashMap.get(obj2);
                if (list2 != null) {
                    if (!list2.contains("reverse_block")) {
                        list2.add("reverse_block");
                    }
                } else {
                    linkedHashMap.put(obj2, CollectionsKt__CollectionsKt.mutableListOf("reverse_block"));
                }
            }
        }
        if (params.LIZJ) {
            for (Object obj3 : C381670Er4.LIZ(uidList, PrivacyStatus.NotShow)) {
                List list3 = (List) linkedHashMap.get(obj3);
                if (list3 != null) {
                    if (!list3.contains("not_show")) {
                        list3.add("not_show");
                    }
                } else {
                    linkedHashMap.put(obj3, CollectionsKt__CollectionsKt.mutableListOf("not_show"));
                }
            }
        }
        if (params.LIZLLL) {
            for (Object obj4 : C381670Er4.LIZ(uidList, PrivacyStatus.NotOtherShow)) {
                List list4 = (List) linkedHashMap.get(obj4);
                if (list4 != null) {
                    if (!list4.contains("not_other_show")) {
                        list4.add("not_other_show");
                    }
                } else {
                    linkedHashMap.put(obj4, CollectionsKt__CollectionsKt.mutableListOf("not_other_show"));
                }
            }
        }
        if (params.LJ) {
            for (Object obj5 : C381670Er4.LIZ(uidList, PrivacyStatus.ReverseNotOtherShow)) {
                List list5 = (List) linkedHashMap.get(obj5);
                if (list5 != null) {
                    if (!list5.contains("reverse_not_other_show")) {
                        list5.add("reverse_not_other_show");
                    }
                } else {
                    linkedHashMap.put(obj5, CollectionsKt__CollectionsKt.mutableListOf("reverse_not_other_show"));
                }
            }
        }
        return linkedHashMap;
    }
}
