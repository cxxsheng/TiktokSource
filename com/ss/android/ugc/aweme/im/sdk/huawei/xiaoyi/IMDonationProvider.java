package com.ss.android.ugc.aweme.im.sdk.huawei.xiaoyi;

import X.AbstractC1860600yPP;
import X.C084T;
import X.C0LTI;
import X.C0LTJ;
import X.C135E;
import X.C439140H3t;
import X.C892003Tv;
import X.InterfaceC20018113Ea;
import X.InterfaceC463880I0x;
import Y.AComparatorS72S0000000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.model.DonationTiming;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.xiaoyi.DonationInfoStore;
import com.ss.android.ugc.aweme.xiaoyi.FACardType;
import com.ss.android.ugc.aweme.xiaoyi.FeatureType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class IMDonationProvider implements C0LTI {
    public static final IMDonationProvider LIZ = new IMDonationProvider();
    public static boolean LIZIZ = true;
    public static JSONArray LIZJ = new JSONArray();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(577));
    public static final FeatureType LJ = FeatureType.NEW_MESSAGE;

    @Override // X.C0LTI
    public final FeatureType LIZLLL() {
        return LJ;
    }

    @Override // X.C0LTI
    public final JSONArray LIZ() throws JSONException {
        JSONArray jSONArrayLJFF = LJFF();
        if (jSONArrayLJFF.length() <= 0) {
            return null;
        }
        return jSONArrayLJFF;
    }

    public static JSONArray LJFF() throws JSONException {
        AppImageUri appImageUriLIZLLL;
        Object objLIZJ;
        UrlModel urlModelLIZLLL;
        List<String> urlList;
        boolean z;
        boolean z2;
        if (!LIZIZ) {
            return new JSONArray();
        }
        BaseSessionListLogic.Companion.getClass();
        Collection<AbstractC1860600yPP> collectionValues = BaseSessionListLogic.parsedSessionMapGlobal.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Keva kevaLIZ = DonationStatusStore.LIZ();
        long j = DonationStatusStore.LIZ;
        long j2 = kevaLIZ.getLong("last_browse_time", j);
        if (j2 < j) {
            DonationStatusStore.LIZ().storeLong("last_browse_time", j);
        } else {
            j = j2;
        }
        long j3 = DonationStatusStore.LIZ().getLong("last_donation_time", 0L);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            Conversation conversation = ((AbstractC1860600yPP) obj).LIZ;
            if ((conversation.isSingleChat() || conversation.isGroupChat()) && !conversation.isStranger()) {
                z = true;
            } else {
                z = false;
            }
            if (conversation.getLastMessageCreateTime() > j && conversation.getLastMessageCreateTime() > j3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && z2 && !conversation.isMute() && conversation.getUnreadCount() > 0) {
                arrayList.add(obj);
            }
        }
        List<AbstractC1860600yPP> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS72S0000000_19(44));
        if (!listSortedWith.isEmpty()) {
            Lazy lazy = DonationStatusStore.LIZIZ;
            DonationStatusStore.LIZ().storeLong("last_donation_time", ((AbstractC1860600yPP) CollectionsKt___CollectionsKt.first(listSortedWith)).LIZ.getLastMessageCreateTime());
        }
        JSONArray jSONArray = new JSONArray();
        for (AbstractC1860600yPP abstractC1860600yPP : listSortedWith) {
            Intrinsics.checkNotNull(abstractC1860600yPP);
            JSONObject jSONObject = new JSONObject();
            AppImageUri appImageUriLIZLLL2 = abstractC1860600yPP.LIZLLL();
            if ((appImageUriLIZLLL2 != null && (urlModelLIZLLL = appImageUriLIZLLL2.LIZLLL()) != null && (urlList = urlModelLIZLLL.getUrlList()) != null && (objLIZJ = CollectionsKt___CollectionsKt.first((List<? extends Object>) urlList)) != null) || ((appImageUriLIZLLL = abstractC1860600yPP.LIZLLL()) != null && (objLIZJ = appImageUriLIZLLL.LIZJ()) != null)) {
                if (abstractC1860600yPP.LJIIIZ().length() != 0) {
                    jSONObject.put("name", abstractC1860600yPP.LJIIIZ());
                    jSONObject.put("avatar", objLIZJ);
                    jSONArray.put(jSONObject);
                }
            }
        }
        C439140H3t.LIZ(new ALambdaS842S0100000_11(jSONArray, 477));
        return jSONArray;
    }

    @Override // X.C0LTI
    public final C084T getRequestParams() {
        boolean z;
        AppImageUri appImageUriLIZLLL;
        String strLIZJ;
        UrlModel urlModelLIZLLL;
        List<String> urlList;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (DonationStatusStore.LIZ().getBoolean("is_donation_expire", false)) {
            DonationStatusStore.LIZ().storeBoolean("is_donation_expire", false);
            z = true;
        } else {
            z = false;
        }
        long j = DonationStatusStore.LIZ().getLong("last_donation_time", 0L);
        BaseSessionListLogic.Companion.getClass();
        Collection<AbstractC1860600yPP> collectionValues = BaseSessionListLogic.parsedSessionMapGlobal.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Keva kevaLIZ = DonationStatusStore.LIZ();
        long j2 = DonationStatusStore.LIZ;
        long j3 = kevaLIZ.getLong("last_browse_time", j2);
        if (j3 < j2) {
            DonationStatusStore.LIZ().storeLong("last_browse_time", j2);
        } else {
            j2 = j3;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            Conversation conversation = ((AbstractC1860600yPP) obj).LIZ;
            if ((conversation.isSingleChat() || conversation.isGroupChat()) && !conversation.isStranger()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (conversation.getLastMessageCreateTime() > j2 && conversation.getLastMessageCreateTime() > j) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2 && z3 && !conversation.isMute() && conversation.getUnreadCount() > 0) {
                arrayList.add(obj);
            }
        }
        List<AbstractC1860600yPP> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS72S0000000_19(45));
        if (!listSortedWith.isEmpty()) {
            Lazy lazy = DonationStatusStore.LIZIZ;
            DonationStatusStore.LIZ().storeLong("last_donation_time", ((AbstractC1860600yPP) CollectionsKt___CollectionsKt.first(listSortedWith)).LIZ.getLastMessageCreateTime());
        }
        final ArrayList arrayList2 = new ArrayList();
        for (AbstractC1860600yPP abstractC1860600yPP : listSortedWith) {
            AppImageUri appImageUriLIZLLL2 = abstractC1860600yPP.LIZLLL();
            if ((appImageUriLIZLLL2 != null && (urlModelLIZLLL = appImageUriLIZLLL2.LIZLLL()) != null && (urlList = urlModelLIZLLL.getUrlList()) != null && (strLIZJ = (String) CollectionsKt___CollectionsKt.first((List) urlList)) != null) || ((appImageUriLIZLLL = abstractC1860600yPP.LIZLLL()) != null && (strLIZJ = appImageUriLIZLLL.LIZJ()) != null)) {
                if (abstractC1860600yPP.LJIIIZ().length() != 0) {
                    arrayList2.add(new C892003Tv(strLIZJ, abstractC1860600yPP.LJIIIZ()));
                }
            }
        }
        if (z || arrayList2.size() > 0) {
            z4 = true;
        }
        Long lValueOf = Long.valueOf(j);
        Lazy lazy2 = DonationInfoStore.LIZ;
        C084T c084t = new C084T(lValueOf, Integer.valueOf(DonationInfoStore.LIZIZ(LJ)), null, Boolean.valueOf(z4), arrayList2, "v0");
        C439140H3t.LIZ(new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.sdk.huawei.xiaoyi.IMDonationProvider.getRequestParams.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPayload: ");
                sb.append(arrayList2);
                return StringBuilderCache.release(sb);
            }
        });
        return c084t;
    }

    @Override // X.C0LTI
    public final boolean LIZJ(InterfaceC463880I0x trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        LIZJ = LJFF();
        if (DonationStatusStore.LIZ().getBoolean("is_donation_expire", false)) {
            DonationStatusStore.LIZ().storeBoolean("is_donation_expire", false);
            return true;
        }
        if (LIZJ.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.C0LTI
    public final C0LTJ LJ(InterfaceC463880I0x trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        final JSONArray jSONArray = LIZJ;
        if (jSONArray.length() <= 0) {
            return null;
        }
        if (((Boolean) LIZLLL.getValue()).booleanValue()) {
            ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
            C135E.LJ = jSONArray;
        }
        final DonationTiming donationTimingLIZ = trigger.LIZ();
        return new C0LTJ(jSONArray, donationTimingLIZ) { // from class: X.13In
            public final JSONArray LIZ;
            public final DonationTiming LIZIZ;

            @Override // X.C0LTJ
            public final DonationTiming LIZ() {
                return this.LIZIZ;
            }

            @Override // X.C0LTJ
            public final JSONArray LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0LTJ
            public final FACardType getCardType() {
                return FACardType.ONE_MULTI_TWO;
            }

            {
                Intrinsics.checkNotNullParameter(jSONArray, "payload");
                Intrinsics.checkNotNullParameter(donationTimingLIZ, "donationTiming");
                this.LIZ = jSONArray;
                this.LIZIZ = donationTimingLIZ;
            }
        };
    }

    @Override // X.C0LTI
    public final JSONArray LIZIZ(JSONArray jSONArray) throws JSONException {
        if (jSONArray.length() <= 0) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObjectOptJSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i).optJSONObject("publisher_info");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", jSONObjectOptJSONObject.optString("name"));
                jSONObject.put("avatar", jSONObjectOptJSONObject.optString("avatar_url"));
                jSONArray2.put(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.hua4.xia.imd25", "recdonti", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (jSONArray2.length() > 0 && ((Boolean) LIZLLL.getValue()).booleanValue()) {
            ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
            C135E.LJ = jSONArray2;
        }
        return jSONArray2;
    }
}
