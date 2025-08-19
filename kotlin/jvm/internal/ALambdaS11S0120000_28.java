package kotlin.jvm.internal;

import X.C01NW;
import X.C02HC;
import X.C1304540jwX;
import X.C1340870kt8;
import X.C19512111Fk;
import X.C821360W3v;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.TeenRecommendPreCacheManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenRecommendFeedPresenter;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenFeedItemList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes22.dex */
public class ALambdaS11S0120000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0120000_28 aLambdaS11S0120000_28, Object obj) {
        C1340870kt8 c1340870kt8LJJLIIIJLLLLLLLZ;
        List<FavoritesFolderInfo> listLIZ;
        CollectsResponse collectsResponse = (CollectsResponse) obj;
        if (aLambdaS11S0120000_28.z2 && (c1340870kt8LJJLIIIJLLLLLLLZ = collectsResponse.LJJLIIIJLLLLLLLZ()) != null && (listLIZ = c1340870kt8LJJLIIIJLLLLLLLZ.LIZ()) != null) {
            C19512111Fk.LIZIZ.updateLocalCollectFolderCache(listLIZ);
        }
        Function2 function2 = (Function2) aLambdaS11S0120000_28.l0;
        if (function2 != null) {
            Boolean boolValueOf = Boolean.valueOf(aLambdaS11S0120000_28.z1);
            Intrinsics.checkNotNull(collectsResponse);
            function2.invoke(boolValueOf, collectsResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0120000_28 aLambdaS11S0120000_28, Object obj) {
        Integer statusCode;
        boolean z;
        MainPageDataViewModel mainPageDataViewModelLJFF;
        MainPageDataViewModel mainPageDataViewModelLJFF2;
        MutableLiveData<Aweme> feedConsumeContent;
        MutableLiveData<Aweme> currentAweme;
        TeenFeedItemList teenFeedItemList = (TeenFeedItemList) obj;
        ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJIIIZ(false);
        if (teenFeedItemList != null && (statusCode = teenFeedItemList.getStatusCode()) != null && statusCode.intValue() == 0) {
            List<Aweme> listLIZ = C01NW.LIZ(teenFeedItemList.getItems(), false);
            if (!TypeIntrinsics.isMutableList(listLIZ)) {
                listLIZ = null;
            }
            if (listLIZ != null && !listLIZ.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJII().d.setValue(-1);
                C821360W3v.LIZIZ(1, "feed_empty");
            } else {
                C821360W3v.LIZIZ(0, "feed_empty");
                LogPbBean logPb = teenFeedItemList.getLogPb();
                if (logPb != null && !TextUtils.isEmpty(logPb.getImprId())) {
                    teenFeedItemList.setRequestId(logPb.getImprId());
                }
                C821360W3v.LIZ("homepage_hot", listLIZ);
                C02HC.LIZ(listLIZ);
                if (listLIZ.isEmpty()) {
                    ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJII().d.setValue(-1);
                    C821360W3v.LIZIZ(2, "feed_empty");
                } else {
                    C1304540jwX c1304540jwXLJI = ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJI();
                    if (c1304540jwXLJI != null && c1304540jwXLJI.a != null) {
                        TeenRecommendFeedPresenter teenRecommendFeedPresenter = (TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0;
                        C1304540jwX c1304540jwXLJI2 = teenRecommendFeedPresenter.LJI();
                        if (c1304540jwXLJI2 != null) {
                            c1304540jwXLJI2.Yk1("TEEN_TAB_HOME_RECOMMEND", listLIZ);
                        }
                        C1304540jwX c1304540jwXLJI3 = teenRecommendFeedPresenter.LJI();
                        if (c1304540jwXLJI3 != null) {
                            c1304540jwXLJI3.Zk1("TEEN_TAB_HOME_RECOMMEND");
                        }
                    }
                    ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LIZLLL(listLIZ, true);
                    ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJII().a.setValue(listLIZ);
                    ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJII().d.setValue(0);
                    if (!TeenLaunchSessionManager.LIZ.isChangeEnterTeenMode() || TeenColdLaunchPreloadExp.LIZIZ("TeenRecommendFeedPresenter_getPreCacheDataFromServer")) {
                        Lazy lazy = TeenRecommendPreCacheManager.LIZ;
                        TeenRecommendPreCacheManager.LIZJ(aLambdaS11S0120000_28.z2);
                    }
                    MainPageDataViewModel mainPageDataViewModelLJFF3 = ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJFF();
                    if ((mainPageDataViewModelLJFF3 == null || (currentAweme = mainPageDataViewModelLJFF3.getCurrentAweme()) == null || currentAweme.getValue() == null) && (mainPageDataViewModelLJFF = ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJFF()) != null) {
                        mainPageDataViewModelLJFF.setCurrentAweme(listLIZ.get(0));
                    }
                    if (!aLambdaS11S0120000_28.z1 && (mainPageDataViewModelLJFF2 = ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJFF()) != null && (feedConsumeContent = mainPageDataViewModelLJFF2.getFeedConsumeContent()) != null) {
                        feedConsumeContent.setValue(listLIZ.get(0));
                    }
                }
            }
        } else {
            ((TeenRecommendFeedPresenter) aLambdaS11S0120000_28.l0).LJII().d.setValue(-2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0120000_28(TeenRecommendFeedPresenter teenRecommendFeedPresenter, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = teenRecommendFeedPresenter;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS11S0120000_28(boolean z, boolean z2, Function2<? super Boolean, ? super CollectsResponse, Unit> function2, boolean z3) {
        super(1);
        this.$t = z3 ? 1 : 0;
        this.z2 = z;
        this.l0 = z2;
        this.z1 = function2;
    }
}
