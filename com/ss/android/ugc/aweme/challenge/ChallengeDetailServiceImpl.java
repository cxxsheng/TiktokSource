package com.ss.android.ugc.aweme.challenge;

import X.AbstractC1023460cdB;
import X.C1330470kcM;
import X.C1345590l0k;
import X.C2360681HMh;
import X.C414130G5o;
import X.C415140G9l;
import X.C562600LvD;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.api.ChallengeApi;
import com.ss.android.ugc.aweme.challenge.api.ChallengeApiUtils;
import com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeHostDialogFragment;
import com.ss.android.ugc.aweme.challenge.ui.SimilarChallengeFragment;
import com.ss.android.ugc.aweme.challenge.ui.select.ChallengeSelectPanel;
import com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendGetter;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ChallengeDetailServiceImpl implements IChallengeDetailService {
    public static volatile ChallengeDetailServiceImpl LIZJ;
    public List<Aweme> LIZIZ;

    public static ChallengeDetailServiceImpl LJIIZILJ() {
        if (LIZJ == null) {
            synchronized (ChallengeDetailServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new ChallengeDetailServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LJ(View view) {
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final AbstractC1023460cdB<Aweme, ChallengeAwemeList> LJIIJ() {
        return new C414130G5o();
    }

    public static IChallengeDetailService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IChallengeDetailService.class, false);
        if (serviceFromMap != null) {
            return (IChallengeDetailService) serviceFromMap;
        }
        return LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final Observable<String> LJIILIIL(ChallengeSelectParams challengeSelectParams) {
        return ChallengeRecommendGetter.LIZ(challengeSelectParams);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LIZJ(List<? extends Aweme> list) {
        if (list == null) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = new ArrayList(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LIZLLL(List<? extends Aweme> list) {
        if (list == null) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = new ArrayList(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final ChallengeDetail LJIILL(String str) {
        String str2 = ChallengeApi.LIZ;
        return ChallengeApiUtils.LIZIZ(ChallengeApiUtils.LIZ(0, str, null, false));
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final ChallengeDetailParam LJFF(Challenge challenge) {
        ChallengeDetailParam challengeDetailParam = new ChallengeDetailParam();
        if (challenge != null) {
            challengeDetailParam.setCid(challenge.getCid());
            challengeDetailParam.setChallengeType(challenge.getSubType());
        }
        return challengeDetailParam;
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final AmeBaseFragment LJI(Challenge challenge) {
        SimilarChallengeFragment similarChallengeFragment = new SimilarChallengeFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("challenge", challenge);
        similarChallengeFragment.setArguments(bundle);
        return similarChallengeFragment;
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LJIILLIIL(Aweme aweme) {
        if (this.LIZIZ != null) {
            C414130G5o c414130G5o = new C414130G5o();
            List<Aweme> list = this.LIZIZ;
            if (!CollectionUtils.isEmpty(list)) {
                ((ArrayList) c414130G5o.n).clear();
                ((ArrayList) c414130G5o.n).addAll(list);
            }
            C562600LvD.LIZ = c414130G5o;
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LJIIJJI(FragmentActivity activity, ChallengeDetailParam param) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        C1330470kcM c1330470kcM = ChallengeHostDialogFragment.Companion;
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        c1330470kcM.getClass();
        C1330470kcM.LIZ(activity, param, supportFragmentManager);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final SearchSugChallengeList searchSugChallenge(String str, String str2) throws ExecutionException, InterruptedException {
        SearchSugChallengeList searchSugChallengeList = ChallengeApi.LJI.searchSugChallenge(str, str2).get();
        searchSugChallengeList.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        searchSugChallengeList.b = str;
        return searchSugChallengeList;
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LJIIIIZZ(Activity activity, String str, String str2) {
        C415140G9l.LIZ(activity, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final DialogFragment LJII(FragmentActivity fragmentActivity, ChallengeDetailParam challengeDetailParam, LiveHashTagCallbackAdapter liveHashTagCallbackAdapter) {
        ChallengeHostDialogFragment challengeHostDialogFragmentShow = ChallengeHostDialogFragment.show(fragmentActivity, challengeDetailParam);
        challengeHostDialogFragmentShow.setLiveCallBack(liveHashTagCallbackAdapter);
        return challengeHostDialogFragmentShow;
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final Dialog LJIIIZ(Context context, ChallengeSelectParams challengeSelectParams, C2360681HMh c2360681HMh) {
        return new ChallengeSelectPanel(context, challengeSelectParams, c2360681HMh);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final ChallengeAwemeList LJIIL(String str, String str2, int i, long j) {
        return ChallengeApi.LIZ(str, str2, j, i, 2, false, "test", "", 0, "", "", 0L, false, false);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LJIILJJIL(final String str, final String str2, final Music music, final C1345590l0k c1345590l0k) {
        Task<ChallengeDetail> taskFetchChallengeDetail;
        final boolean z = false;
        if (CommerceChallengeServiceImpl.LJJ().LJIIJ(str)) {
            taskFetchChallengeDetail = ChallengeApi.LJI.fetchCommerceChallengeDetail(str, null, 0, 0);
        } else {
            taskFetchChallengeDetail = ChallengeApi.LJI.fetchChallengeDetail(str, null, 0, 0);
            z = true;
        }
        taskFetchChallengeDetail.continueWithTask(new Continuation() { // from class: X.0kda
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Challenge challenge;
                boolean z2 = z;
                String str3 = str;
                if (!task.isCancelled() && !task.isFaulted() && task.getResult() != null) {
                    if (z2 && (challenge = ((ChallengeDetail) task.getResult()).getChallenge()) != null && CommerceChallengeServiceImpl.LJJ().LJIILIIL(challenge)) {
                        CommerceChallengeServiceImpl.LJJ().LJIJJ(challenge);
                        return ChallengeApi.LJI.fetchCommerceChallengeDetail(str3, str3, 0, 0);
                    }
                    return task;
                }
                return null;
            }
        }, Task.BACKGROUND_EXECUTOR).continueWith((Continuation<TContinuationResult, TContinuationResult>) new Continuation<ChallengeDetail, Object>(str2, music, c1345590l0k) { // from class: X.0kdZ
            public final InterfaceC1331240kdb a;

            @Override // bolts.Continuation
            public final Object then(Task<ChallengeDetail> task) {
                ChallengeDetail result;
                Intrinsics.checkNotNullParameter(task, "task");
                if (!task.isCancelled() && !task.isFaulted() && (result = task.getResult()) != null) {
                    Challenge challengeSafe = result.getChallengeSafe();
                    List<Music> connectMusics = challengeSafe.getConnectMusics();
                    if (connectMusics != null && connectMusics.size() > 0) {
                        this.a.LIZIZ(challengeSafe);
                    }
                    if (result.getChallenge() != null && result.getChallengeSafe().isCommerce()) {
                        CollectionUtils.isEmpty(result.getChallengeSafe().getConnectMusics());
                    }
                }
                this.a.LIZ();
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(c1345590l0k, "onFetchCallback");
                this.a = c1345590l0k;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
