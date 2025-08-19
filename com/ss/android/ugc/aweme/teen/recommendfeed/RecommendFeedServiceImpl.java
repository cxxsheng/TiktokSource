package com.ss.android.ugc.aweme.teen.recommendfeed;

import O.O;
import X.C02HC;
import X.C1305620jyH;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.guide.TeenModeEnterOptService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.common.settings.TeenC2RecommendExp;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenAgeScopeInfo;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi;
import com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenCacheHelper;
import com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenRecommendPreCacheDataCheckSettings;
import com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenRecommendPreCacheDataUseSettings;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendContainerFragment;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenSubscribeFeedFragment;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS108S1000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class RecommendFeedServiceImpl implements IRecommendFeedService {
    public static boolean LIZIZ;
    public static volatile RecommendFeedServiceImpl LIZJ;
    public List<Aweme> LIZ;

    public static RecommendFeedServiceImpl LJFF() {
        if (LIZJ == null) {
            synchronized (RecommendFeedServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new RecommendFeedServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService
    public final boolean LIZLLL() {
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService
    public final VideoUrlHook preCacheVideoHook() {
        return new VideoUrlHook() { // from class: X.0kDL
            public static String b;

            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final /* synthetic */ boolean LIZIZ() {
                return VideoUrlHook.CC.$default$isEnableOnRetry(this);
            }

            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final String getName() {
                return "TeenLaunchCacheHook";
            }

            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final /* synthetic */ boolean hookBeforeSelect() {
                return VideoUrlHook.CC.$default$hookBeforeSelect(this);
            }

            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final boolean isValid() {
                return true;
            }

            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final Output process(VideoUrlHook.Chain chain) {
                String sourceId;
                Input input;
                SimVideoUrlModel urlModel;
                if (chain == null || (input = chain.input()) == null || (urlModel = input.getUrlModel()) == null || (sourceId = urlModel.getSourceId()) == null) {
                    sourceId = "";
                }
                Input input2 = null;
                if (!TextUtils.isEmpty(b) && !Intrinsics.areEqual(sourceId, b)) {
                    if (chain == null) {
                        return null;
                    }
                    return chain.proceed(chain.input());
                }
                String strLIZIZ = TeenCacheHelper.LIZIZ(sourceId);
                if (strLIZIZ != null && new File(strLIZIZ).exists()) {
                    TeenLaunchTaskUtils.LIZIZ(new ALambdaS108S1000000_10(sourceId, 1), AFLambdaS326S0000000_28.get$arr$(607));
                    b = sourceId;
                    if (chain != null) {
                        input2 = chain.input();
                    }
                    return new Output(strLIZIZ, this, input2);
                }
                b = "TeenCacheHelperUnWork";
                if (chain == null) {
                    return null;
                }
                return chain.proceed(chain.input());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService
    public final TeenRecommendContainerFragment LIZJ() {
        return new TeenRecommendContainerFragment();
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService
    public final TeenSubscribeFeedFragment LJ() {
        return new TeenSubscribeFeedFragment();
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService
    public final void addNitaView() {
        Nita.INSTANCE.addNitaView(new AbsGlobalNitaView() { // from class: X.0jxe
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return 0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "TeenRecommendFeedNitaView";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaViewFactory viewFactory() {
                return NitaFullInflaterFactory.INSTANCE;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d364b));
                Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d3648);
                arrayList.add(numValueOf);
                arrayList.add(numValueOf);
                if (!TeenColdLaunchPreloadExp.LIZ().LIZ()) {
                    arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3649));
                }
                return CollectionsKt___CollectionsKt.toIntArray(arrayList);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService
    public final void preloadNitaView() {
        Nita.INSTANCE.preCreateView("TeenRecommendFeedNitaView", 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService
    public final List<Aweme> LIZIZ() {
        int iIntValue;
        ?? arrayList;
        String[] stringArray;
        FileInputStream fileInputStream;
        if (this.LIZ == null) {
            Lazy lazy = TeenRecommendPreCacheManager.LIZ;
            List<Aweme> list = null;
            if (!TeenRecommendPreCacheManager.LIZJ) {
                long j = TeenRecommendPreCacheManager.LIZIZ().getLong("teen_feed_pre_cache_date", -1L);
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                if (TeenColdLaunchPreloadExp.LIZIZ("TeenRecommendPreCacheManager_delaySevenDays")) {
                    Lazy lazy2 = TeenRecommendPreCacheDataCheckSettings.LIZ;
                    iIntValue = 168;
                    if (((Number) lazy2.getValue()).intValue() > 168) {
                        iIntValue = ((Number) lazy2.getValue()).intValue();
                    }
                } else {
                    iIntValue = ((Number) TeenRecommendPreCacheDataCheckSettings.LIZ.getValue()).intValue();
                }
                if (j >= 0 && jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= iIntValue * 3600000) {
                    if (TeenColdLaunchPreloadExp.LIZIZ("TeenCacheHelper_PBFetch")) {
                        String strLIZ = TeenCacheHelper.LIZ(false);
                        if (strLIZ == null || (stringArray = ((Keva) TeenCacheHelper.LIZ.getValue()).getStringArray("aweme_ids", null)) == null) {
                            arrayList = new ArrayList();
                        } else {
                            arrayList = new ArrayList();
                            for (String str : stringArray) {
                                new StringBuilder();
                                File file = new File(O.C(strLIZ, File.separator, str, ".pb"));
                                if (file.exists()) {
                                    try {
                                        fileInputStream = new FileInputStream(file);
                                        try {
                                            Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                                            if (awemeDecode != null) {
                                                arrayList.add(awemeDecode);
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            try {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.rec6.pre9.tee4", "obtfed", "java/lang/Throwable", ProfileManager.VERSION);
                                                String message = th.getMessage();
                                                if (message == null) {
                                                    message = "obtainFeedData";
                                                }
                                                CrashlyticsWrapper.log("teen_cache_helper", message);
                                            } finally {
                                                FileUtils.LIZIZ(fileInputStream);
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileInputStream = null;
                                    }
                                }
                            }
                        }
                    } else {
                        try {
                            arrayList = JsonParseUtils.LIZIZ(TeenRecommendPreCacheManager.LIZIZ().getString("teen_feed_pre_cache_data", ""), Aweme.class);
                            Intrinsics.checkNotNull(arrayList);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.tee36", "usepre1cad", "java/lang/Exception", ProfileManager.VERSION);
                            arrayList = new ArrayList();
                        }
                    }
                    int iIntValue2 = ((Number) TeenRecommendPreCacheDataUseSettings.LIZ.getValue()).intValue();
                    if (!arrayList.isEmpty()) {
                        TeenRecommendPreCacheManager.LIZ();
                        int size = arrayList.size();
                        List<Aweme> mutableList = arrayList;
                        if (size > iIntValue2) {
                            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(arrayList, iIntValue2));
                        }
                        list = mutableList;
                        C02HC.LIZ(mutableList);
                    } else {
                        CrashlyticsWrapper.log(3, "TeenRecommendPreCacheManager", "usePreCacheData error, data is empty");
                    }
                } else {
                    TeenRecommendPreCacheManager.LIZ();
                }
            }
            this.LIZ = list;
        }
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService
    public final Object LIZ(Continuation<? super Unit> continuation) {
        Integer numBoxInt;
        TeenAgeScopeInfo ageScopeInfo;
        boolean z;
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        Pair<Integer, String> genderAndBirthday = c1305620jyH.getGenderAndBirthday();
        int currentAgeScope = TeenModeEnterOptService.INSTANCE.getCurrentAgeScope();
        if (currentAgeScope > 0) {
            numBoxInt = Boxing.boxInt(currentAgeScope);
        } else {
            TeenUserSelf curUser = c1305620jyH.getCurUser();
            if (curUser != null && (ageScopeInfo = curUser.getAgeScopeInfo()) != null) {
                numBoxInt = Boxing.boxInt(ageScopeInfo.getAgeScope());
            } else {
                numBoxInt = null;
            }
        }
        HomePageTabActivityVM.Companion companion = HomePageTabActivityVM.Companion;
        if (Intrinsics.areEqual(companion.getLatestRecommendIsC2(), Boxing.boxBoolean(true)) || (companion.getLatestRecommendIsC2() == null && TeenC2RecommendExp.INSTANCE.getLandingC2())) {
            z = true;
        } else {
            z = false;
        }
        Object objLIZIZ = TeenFeedApi.LIZ.LIZIZ(genderAndBirthday.getFirst().intValue(), genderAndBirthday.getSecond(), "", numBoxInt, null, z, continuation);
        if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZIZ;
        }
        return Unit.INSTANCE;
    }
}
