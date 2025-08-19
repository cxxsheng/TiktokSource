package com.ss.android.ugc.aweme.feed.model;

import X.AnonymousClass1164;
import X.C010O;
import X.C1023330ccy;
import X.C1023890cds;
import X.C1024450cem;
import X.C1093580eSH;
import X.C112O;
import X.C1972707hK;
import X.C21629519e6;
import X.C700290RSe;
import X.InterfaceC1020390cYE;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.flowfeed.utils.i;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFIdStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class FamiliarFeedModelUtils {
    public static String forceInsertIds;
    public static final FamiliarFeedModelUtils INSTANCE = new FamiliarFeedModelUtils();
    public static final Set<Integer> unSupportSet = SetsKt__SetsKt.setOf((Object[]) new Integer[]{13, 0, 4, 2, 52, 51, 54, 53, 55, 56, 61, 109, 68, 62, 66, 67, 110, 119, 69});

    public static void LIZIZ(FamiliarFeedList familiarFeedList) {
        if (familiarFeedList != null) {
            familiarFeedList.LJLIIL(AFLambdaS381S0000000_23.get$arr$(201));
        }
    }

    public static boolean LJII(FamiliarFeed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJJLJLI() && C1023890cds.LIZ(it.getAweme())) {
            return true;
        }
        return false;
    }

    public static void LJIIL(FamiliarFeedList familiarFeedList) {
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() && familiarFeedList != null) {
            familiarFeedList.LJLIIL(AFLambdaS381S0000000_23.get$arr$(202));
        }
    }

    public static void LJIILIIL(FamiliarFeedList familiarFeedList) {
        String str;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        if (!C112O.LIZJ.getDisableFamiliarFeedCheck()) {
            AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
            if (familiarFeedList != null && (serverTimeExtra = familiarFeedList.extra) != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            anonymousClass1164.LJJI(familiarFeedList, str, null);
        }
    }

    public static boolean LJI(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        new Object() { // from class: X.0cdU
        }.getClass();
        if (SettingsManager.getInstance().getBooleanValue("familiar_feed_unsupported_aweme_type_switch", true)) {
            int[] iArr = C010O.LIZ;
            return ArraysKt___ArraysKt.contains(C010O.LIZ, aweme.awemeType);
        }
        if (unSupportSet.contains(Integer.valueOf(aweme.awemeType))) {
            return false;
        }
        return true;
    }

    public static void LJIILJJIL(FamiliarFeedList familiarFeedList) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(familiarFeedList, "<this>");
        LogPbBean logPb = familiarFeedList.getLogPb();
        if (logPb != null) {
            SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
            String str = logPb.imprId;
            if (str == null) {
                str = "";
            }
            if (familiarFeedList.LJLI()) {
                jCurrentTimeMillis = TimeUnit.SECONDS.toMillis(familiarFeedList.LJJLJLI());
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            safetyControlManager.getClass();
            SafetyControlManager.LJIIIZ(jCurrentTimeMillis, "homepage_familiar", str);
        }
    }

    public static String LIZJ(boolean z) {
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(forceInsertIds);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            String str = (String) obj;
            if (str != null && str.length() != 0) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        if (z) {
            forceInsertIds = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getForceInsertIdsImpl ids = ");
        sb.append(strJoinToString$default);
        sb.append(" clear = ");
        sb.append(forceInsertIds);
        CrashlyticsWrapper.log(4, "FamiliarFeedModel", StringBuilderCache.release(sb));
        return strJoinToString$default;
    }

    public static boolean LJ(Aweme aweme) {
        Aweme aweme2;
        List<ImageInfo> list;
        if (aweme.isForwardAweme()) {
            aweme2 = aweme.forwardItem;
            if (aweme2 == null) {
                return false;
            }
        } else {
            aweme2 = aweme;
        }
        if (C1093580eSH.LIZIZ.LIZIZ().LIZLLL(aweme, "homepage_familiar") && (aweme2 = aweme2.sharePostOriginItem) == null) {
            return false;
        }
        if (i.LIZIZ(aweme2)) {
            Video video = aweme2.video;
            if (video != null && video.width != 0 && video.height != 0) {
                return false;
            }
            return true;
        }
        if (aweme2.awemeType != 2 || (list = aweme2.imageInfos) == null || !(!list.isEmpty())) {
            return false;
        }
        ImageInfo imageInfo = list.get(0);
        if (imageInfo != null && imageInfo.width != 0 && imageInfo.height != 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(FamiliarFeedModel model, FamiliarFeedList familiarFeedList) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!model.isNewDataEmpty() || familiarFeedList == null || !familiarFeedList.isHasMore()) {
            return false;
        }
        return true;
    }

    public static void LJIILL(String str, String str2) {
        forceInsertIds = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" setForceInsertIdsImpl ids = ");
        sb.append(str);
        sb.append(", from = ");
        sb.append(str2);
        CrashlyticsWrapper.log(4, "FamiliarFeedModel", StringBuilderCache.release(sb));
    }

    public static boolean LJIIJJI(Aweme oldAweme, Aweme newAweme) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(oldAweme, "oldAweme");
        Intrinsics.checkNotNullParameter(newAweme, "newAweme");
        if (C21629519e6.LJJLIIIJLJLI(newAweme) && C21629519e6.LJJLIIIJLJLI(oldAweme)) {
            String str = oldAweme.aid;
            Integer numValueOf2 = null;
            if (str != null) {
                String str2 = newAweme.aid;
                if (str2 == null) {
                    str2 = "";
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
            StoryGroupStruct storyGroupStruct = oldAweme.storyGroup;
            if (storyGroupStruct != null) {
                numValueOf = Integer.valueOf(storyGroupStruct.total);
            } else {
                numValueOf = null;
            }
            StoryGroupStruct storyGroupStruct2 = newAweme.storyGroup;
            if (storyGroupStruct2 != null) {
                numValueOf2 = Integer.valueOf(storyGroupStruct2.total);
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2) && Intrinsics.areEqual(oldAweme.getFolderId(), newAweme.getFolderId()) && Intrinsics.areEqual(oldAweme.getAuthorUid(), newAweme.getAuthorUid())) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJIIJ(Aweme oldAweme, Aweme newAweme) {
        Integer numValueOf;
        Integer numValueOf2;
        CFGroupStruct cFGroupStruct;
        List<CFIdStruct> list;
        CFGroupStruct cFGroupStruct2;
        List<CFIdStruct> list2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(oldAweme, "oldAweme");
        Intrinsics.checkNotNullParameter(newAweme, "newAweme");
        if (C21629519e6.LJIJI(newAweme) && C21629519e6.LJIJI(oldAweme)) {
            String str3 = oldAweme.aid;
            if (str3 != null) {
                String str4 = newAweme.aid;
                if (str4 == null) {
                    str4 = "";
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) str4, false, 2, (Object) null)) {
                    return true;
                }
            }
            CFGroupStruct cFGroupStruct3 = oldAweme.cfGroup;
            if (cFGroupStruct3 != null) {
                numValueOf = Integer.valueOf(cFGroupStruct3.total);
            } else {
                numValueOf = null;
            }
            CFGroupStruct cFGroupStruct4 = newAweme.cfGroup;
            if (cFGroupStruct4 != null) {
                numValueOf2 = Integer.valueOf(cFGroupStruct4.total);
            } else {
                numValueOf2 = null;
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2) && (cFGroupStruct = oldAweme.cfGroup) != null && (list = cFGroupStruct.cfIdList) != null && (cFGroupStruct2 = newAweme.cfGroup) != null && (list2 = cFGroupStruct2.cfIdList) != null && list.size() != 0 && list2.size() != 0 && list.size() == list2.size()) {
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        CFIdStruct cFIdStruct = list.get(i);
                        if (cFIdStruct != null) {
                            str = cFIdStruct.id;
                        } else {
                            str = null;
                        }
                        CFIdStruct cFIdStruct2 = list2.get(i);
                        if (cFIdStruct2 != null) {
                            str2 = cFIdStruct2.id;
                        } else {
                            str2 = null;
                        }
                        if (!Intrinsics.areEqual(str, str2)) {
                            break;
                        }
                        i++;
                    } else if (Intrinsics.areEqual(oldAweme.getAuthorUid(), newAweme.getAuthorUid())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void LJIILLIIL(FamiliarFeedList familiarFeedList, List tempDataList) {
        String str;
        String str2;
        Aweme aweme;
        String str3;
        User user;
        User user2;
        Intrinsics.checkNotNullParameter(tempDataList, "tempDataList");
        if (familiarFeedList == null) {
            return;
        }
        LogPbBean logPb = familiarFeedList.getLogPb();
        if (logPb == null || (str = logPb.imprId) == null) {
            str = "";
        }
        C1972707hK.LIZ.LJII(familiarFeedList.getLogPb(), str);
        int size = tempDataList.size();
        for (int i = 0; i < size; i++) {
            FamiliarFeed familiarFeed = (FamiliarFeed) tempDataList.get(i);
            familiarFeed.setRequestId(str);
            Aweme aweme2 = familiarFeed.getAweme();
            if (aweme2 != null && (user2 = aweme2.author) != null) {
                user2.setRecommendReason(familiarFeed.getRecommendReason());
            }
            Aweme aweme3 = familiarFeed.getAweme();
            if (aweme3 != null) {
                aweme3.setSource(familiarFeed.getSource());
            }
            if (familiarFeed.getFeedType() == 65280) {
                Aweme aweme4 = familiarFeed.getAweme();
                if (aweme4 != null && (user = aweme4.author) != null) {
                    FamiliarFeedModel.Companion.getClass();
                    HashMap<String, String> map = FamiliarFeedModel.RECOMMEND_REASON_MAP;
                    String uid = user.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    map.put(uid, familiarFeed.getRecommendReason());
                }
                Aweme aweme5 = familiarFeed.getAweme();
                if (aweme5 != null) {
                    aweme5.setFromFamiliarCache(0);
                }
                if (!LJI(aweme5)) {
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme5);
                    String str4 = null;
                    if (awemeLLIIIZ != null) {
                        LogPbBean logPb2 = familiarFeedList.getLogPb();
                        if (logPb2 != null) {
                            str3 = logPb2.imprId;
                        } else {
                            str3 = null;
                        }
                        awemeLLIIIZ.setRequestId(str3);
                        awemeLLIIIZ.setSource(familiarFeed.getSource());
                    }
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    if (awemeLLIIIZ != null) {
                        str2 = awemeLLIIIZ.aid;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    sb.append("22");
                    iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), str);
                    familiarFeed.setAweme(awemeLLIIIZ);
                    tempDataList.set(i, familiarFeed);
                    if (awemeLLIIIZ != null && awemeLLIIIZ.awemeType == 13 && (aweme = awemeLLIIIZ.forwardItem) != null) {
                        aweme.setRepostFromGroupId(awemeLLIIIZ.aid);
                        aweme.setRepostFromUserId(awemeLLIIIZ.getAuthorUid());
                        Aweme awemeLLIIIZ2 = AwemeService.LJIJI().LLIIIZ(aweme);
                        IRequestIdService iRequestIdServiceLJ2 = RequestIdService.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        if (awemeLLIIIZ2 != null) {
                            str4 = awemeLLIIIZ2.aid;
                        }
                        sb2.append(str4);
                        sb2.append("22");
                        iRequestIdServiceLJ2.LIZJ(i, StringBuilderCache.release(sb2), str);
                    }
                }
            }
        }
    }

    public static boolean LJIIIZ(Aweme aweme, Aweme aweme2, List list) {
        if (aweme == null || aweme2 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(aweme.aid, aweme2.aid) && !LJIIJJI(aweme, aweme2) && !C1023890cds.LJ(aweme2, list, "homepage_familiar", SetsKt__SetsJVMKt.setOf("homepage_hot")) && !LJIIJ(aweme, aweme2)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(FamiliarFeedList familiarFeedList, FamiliarFeed targetFeed, Function1 doWhenDuplicated) {
        List<FamiliarFeed> items;
        Intrinsics.checkNotNullParameter(targetFeed, "targetFeed");
        Intrinsics.checkNotNullParameter(doWhenDuplicated, "doWhenDuplicated");
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null && (!(items instanceof Collection) || !items.isEmpty())) {
            for (BaseFlowFeed baseFlowFeed : items) {
                if (baseFlowFeed.getFeedType() == targetFeed.getFeedType()) {
                    FamiliarFeedModelUtils familiarFeedModelUtils = INSTANCE;
                    Aweme aweme = baseFlowFeed.getAweme();
                    Aweme aweme2 = targetFeed.getAweme();
                    List<FamiliarFeed> items2 = familiarFeedList.getItems();
                    familiarFeedModelUtils.getClass();
                    if (LJIIIIZZ(aweme, aweme2, items2)) {
                        doWhenDuplicated.invoke(targetFeed);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean LJIIIIZZ(Aweme aweme, Aweme aweme2, List list) {
        ArrayList arrayList;
        if (aweme == null || aweme2 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(aweme.aid, aweme2.aid) && !LJIIJJI(aweme, aweme2)) {
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((BaseFlowFeed) it.next()).getAweme());
                }
            } else {
                arrayList = null;
            }
            if (!C1023890cds.LJ(aweme2, arrayList, "homepage_familiar", SetsKt__SetsJVMKt.setOf("homepage_hot")) && !LJIIJ(aweme, aweme2)) {
                return false;
            }
        }
        return true;
    }

    public static void LIZ(BaseFamiliarModel model, List targetList, Function1 doWhenDuplicated) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(targetList, "targetList");
        Intrinsics.checkNotNullParameter(doWhenDuplicated, "doWhenDuplicated");
        if (model.getListQueryType() == 4) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(targetList, 10));
            Iterator it = targetList.iterator();
            while (true) {
                String str3 = null;
                if (!it.hasNext()) {
                    break;
                }
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    str3 = aweme.aid;
                }
                arrayList.add(str3);
            }
            CollectionsKt__MutableCollectionsKt.removeAll(targetList, (Function1) new ALambdaS496S0200000_23(model, (BaseFamiliarModel<InterfaceC1020390cYE>) doWhenDuplicated, (Function1<? super FamiliarFeed, Unit>) 46));
            StringBuilder sb = new StringBuilder("tempDataList3 = ");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(targetList, 10));
            Iterator it2 = targetList.iterator();
            while (it2.hasNext()) {
                Aweme aweme2 = ((BaseFlowFeed) it2.next()).getAweme();
                if (aweme2 != null) {
                    str2 = aweme2.aid;
                } else {
                    str2 = null;
                }
                arrayList2.add(str2);
            }
            sb.append(arrayList2);
            CrashlyticsWrapper.log("FamiliarFeedDistinct: FamiliarFeedModel ", sb.toString());
            FamiliarFeedFilterMobber.INSTANCE.getClass();
            int size = arrayList.size() - targetList.size();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(targetList, 10));
            Iterator it3 = targetList.iterator();
            while (it3.hasNext()) {
                Aweme aweme3 = ((BaseFlowFeed) it3.next()).getAweme();
                if (aweme3 != null) {
                    str = aweme3.aid;
                } else {
                    str = null;
                }
                arrayList3.add(str);
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                Object next = it4.next();
                if (!arrayList3.contains(next)) {
                    arrayList4.add(next);
                }
            }
            C1023330ccy.LJIIJ = size;
            List<String> list = C1023330ccy.LJIIJJI;
            ((ArrayList) list).addAll(arrayList4);
            C1023330ccy.LJIILJJIL.put("ids_filtered_by_deduplicate", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            if (!C1024450cem.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deduplicateCount = ");
                sb2.append(size);
                C700290RSe.LIZ(StringBuilderCache.release(sb2), "updateDeduplicateCount");
                if (!C1024450cem.LIZ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("deduplicateAwemeCount = ");
                    sb3.append(C1024450cem.LJFF);
                    sb3.append(", count = ");
                    sb3.append(size);
                    C700290RSe.LIZ(StringBuilderCache.release(sb3), "increaseDeduplicateAwemeCount");
                    if (C1024450cem.LJFF == -1) {
                        C1024450cem.LJFF = 0;
                    }
                    C1024450cem.LJFF += size;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("familiar feeds to append after removing duplication: ");
            sb4.append(CollectionsKt___CollectionsKt.joinToString$default(targetList, null, "{", "}", 0, null, AFLambdaS381S0000000_23.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 25, null));
            CrashlyticsWrapper.log(4, "FamiliarFeedModel", StringBuilderCache.release(sb4));
        }
    }
}
