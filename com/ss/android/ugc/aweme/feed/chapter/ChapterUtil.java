package com.ss.android.ugc.aweme.feed.chapter;

import X.C1365950lXa;
import X.C19UF;
import X.C19UQ;
import X.C412620Fzt;
import X.C817760Vvn;
import Y.AConsumerS131S0100000_44;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.experiment.FeedChapterOptimizeBackupExperiment;
import com.ss.android.ugc.aweme.feed.experiment.ChapterAiRecommendCreativeExperimentV2;
import com.ss.android.ugc.aweme.feed.experiment.ChapterAiRecommendExperimentV2;
import com.ss.android.ugc.aweme.feed.experiment.ChapterListFilterExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoNoteMultiplexingChapterTagExperiment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.ChapterData;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.RecommendChapterInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ChapterUtil {
    public static Disposable LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(357));
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static boolean LJ(Aweme aweme) {
        SearchExtraStruct searchExtraStruct;
        if (!((Boolean) VideoNoteMultiplexingChapterTagExperiment.LIZ.getValue()).booleanValue() || aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || searchExtraStruct.getVideoNotesV2() == null) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(Aweme aweme) {
        String uid;
        User author;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        return iAccountUserServiceUserService.isMe(uid);
    }

    public static boolean LJII(Aweme aweme) {
        if (LJFF(aweme)) {
            return ChapterAiRecommendCreativeExperimentV2.INSTANCE.getEnable();
        }
        return ChapterAiRecommendExperimentV2.LIZ();
    }

    public static List LIZ(Aweme aweme, List list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                ChapterInfo chapterInfo = (ChapterInfo) obj;
                if (chapterInfo.timestamp >= 0 && StringUtilsKt.isNonNullOrEmpty(chapterInfo.desc)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ChapterInfo chapterInfo2 = (ChapterInfo) next;
                C19UQ c19uq = new C19UQ();
                c19uq.LJ = chapterInfo2.desc;
                c19uq.LJFF = chapterInfo2.timestamp;
                c19uq.LIZLLL = chapterInfo2.ecomWord;
                c19uq.LJII = chapterInfo2.url;
                c19uq.LJIIIIZZ = chapterInfo2.detail;
                c19uq.LIZ = aweme;
                c19uq.LJIIIZ = chapterInfo2.points;
                ChapterInfo chapterInfo3 = (ChapterInfo) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i2);
                if (chapterInfo3 != null) {
                    c19uq.LJI = chapterInfo3.timestamp;
                }
                arrayList.add(c19uq);
                i = i2;
            }
        }
        return arrayList;
    }

    public static Aweme LIZJ(Aweme aweme, String str) {
        List<ChapterInfo> moreChapterList;
        List<ChapterInfo> moreChapterList2;
        if (C1365950lXa.LIZ(str)) {
            if (aweme != null) {
                moreChapterList2 = aweme.getMoreChapterList();
            } else {
                moreChapterList2 = null;
            }
            LIZIZ(aweme, moreChapterList2);
        }
        if (aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null && moreChapterList.size() > 0 && moreChapterList.get(0).timestamp != 0) {
            ArrayList arrayList = new ArrayList();
            ChapterInfo chapterInfo = new ChapterInfo();
            if (!((Boolean) FeedChapterOptimizeBackupExperiment.LIZ.getValue()).booleanValue() && (!ChapterListFilterExperiment.LIZ() || !aweme.removedIntroduction)) {
                AhaUtil.Companion.getClass();
                chapterInfo.desc = C817760Vvn.LJFF(R.string.__res_0x7f1119fb);
            }
            chapterInfo.timestamp = 0;
            chapterInfo.addByClient = true;
            arrayList.add(chapterInfo);
            arrayList.addAll(moreChapterList);
            aweme.setMoreChapterList(arrayList);
        }
        return aweme;
    }

    public static void LIZIZ(Aweme aweme, List list) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4 = false;
        if (aweme != null && list != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filterIntroductionAndConclusion >>> Start filtering chapters, !isAuthorLogin(aweme) : ");
            sb.append(!LJFF(aweme));
            sb.append(",aweme.chapterData?.recommendType : ");
            ChapterData chapterData = aweme.chapterData;
            String str3 = null;
            if (chapterData != null) {
                str = chapterData.recommendType;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", aweme.chapterType <= 0: ");
            if (aweme.chapterType <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            sb.append(",chapterList.size >= 4: ");
            if (list.size() >= 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            sb.append(z3);
            C19UF.LIZ(StringBuilderCache.release(sb));
            if (!LJFF(aweme)) {
                ChapterData chapterData2 = aweme.chapterData;
                if (chapterData2 != null) {
                    str2 = chapterData2.recommendType;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, ProfileManager.VERSION) && aweme.chapterType <= 0 && list.size() >= 4) {
                    boolean z5 = ((ChapterInfo) list.get(0)).addByClient;
                    if (Intrinsics.areEqual(((ChapterInfo) list.get(z5 ? 1 : 0)).desc, "引言")) {
                        list.remove(z5 ? 1 : 0);
                        aweme.removedIntroduction = true;
                    }
                    ChapterInfo chapterInfo = (ChapterInfo) CollectionsKt___CollectionsKt.lastOrNull(list);
                    if (chapterInfo != null) {
                        str3 = chapterInfo.desc;
                    }
                    if (Intrinsics.areEqual(str3, "结语")) {
                        CollectionsKt__MutableCollectionsKt.removeLast(list);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("filterIntroductionAndConclusion >>> Meet filter, but filter failed, aweme?: ");
        if (aweme == null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append(", chapterList?: ");
        if (list == null) {
            z4 = true;
        }
        sb2.append(z4);
        C19UF.LIZ(StringBuilderCache.release(sb2));
    }

    public static void LJI(int i, int i2, Aweme aweme) {
        List<ChapterInfo> listEmptyList;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("chapter_recommend_type", String.valueOf(i2));
        RecommendChapterInfo recommendChapterInfo = aweme.recommendChapterInfo;
        if (recommendChapterInfo == null || (listEmptyList = recommendChapterInfo.recommendChapterList) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        pairArr[1] = TuplesKt.to("chapter_recommend_detail", listEmptyList);
        RecommendChapterInfo recommendChapterInfo2 = aweme.recommendChapterInfo;
        if (recommendChapterInfo2 != null && recommendChapterInfo2.chapterRecommendSource == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "4";
        } else if (recommendChapterInfo2 != null && recommendChapterInfo2.chapterRecommendSource == 2) {
            str = "5";
        } else {
            str = "";
        }
        pairArr[2] = TuplesKt.to("chapter_source", str);
        pairArr[3] = TuplesKt.to("create_date", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
        pairArr[4] = TuplesKt.to("is_pc", "0");
        pairArr[5] = TuplesKt.to("is_pre_generated", "0");
        pairArr[6] = TuplesKt.to("is_syn", "0");
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i));
        ChapterRetrofitApi.LIZ.getClass();
        C412620Fzt.LIZ().removeChapterNotice(aweme.getAid(), GsonUtil.toJson(mapMapOf), GsonUtil.toJson(listListOf)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(131), 42), new AConsumerS131S0100000_44((Function1) AFLambdaS383S0000000_25.get$arr$(331), 42));
    }

    public static void LJIIIIZZ(String str, List chapterInfos, String chapterAbstract, Integer num, String localChapterBarColor, final Function2 function2) {
        Intrinsics.checkNotNullParameter(chapterInfos, "chapterInfos");
        Intrinsics.checkNotNullParameter(chapterAbstract, "chapterAbstract");
        Intrinsics.checkNotNullParameter(localChapterBarColor, "localChapterBarColor");
        Disposable disposable = LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        ChapterRetrofitApi.LIZ.getClass();
        LIZ = C412620Fzt.LIZ().updateChapter(str, GsonUtil.toJson(chapterInfos), chapterAbstract, num, localChapterBarColor).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.feed.chapter.ChapterUtil$updateServerChapterInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                int i = baseResponse.status_code;
                if (i == 0) {
                    Function2<Boolean, Integer, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.TRUE, Integer.valueOf(i));
                    }
                } else {
                    Function2<Boolean, Integer, Unit> function23 = function2;
                    if (function23 != null) {
                        function23.invoke(Boolean.FALSE, Integer.valueOf(i));
                    }
                }
                return Unit.INSTANCE;
            }
        }, 42), new AConsumerS131S0100000_44((Function1) new ALambdaS890S0100000_6(function2, (Function2<? super Boolean, ? super String, Unit>) 688), 42));
    }
}
