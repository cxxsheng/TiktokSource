package com.ss.android.ugc.aweme.challenge.api;

import X.AbstractC1023460cdB;
import X.C1345590l0k;
import X.C1346970l2y;
import X.C2360681HMh;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailServiceImpl;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public interface IChallengeDetailService {
    public static final C1346970l2y LIZ = C1346970l2y.LIZ;

    @Deprecated(message = "")
    void LIZIZ();

    @Deprecated(message = "")
    void LIZJ(List<? extends Aweme> list);

    @Deprecated(message = "")
    void LIZLLL(List<? extends Aweme> list);

    @Deprecated(message = "")
    void LJ(View view);

    ChallengeDetailParam LJFF(Challenge challenge);

    AmeBaseFragment LJI(Challenge challenge);

    DialogFragment LJII(FragmentActivity fragmentActivity, ChallengeDetailParam challengeDetailParam, LiveHashTagCallbackAdapter liveHashTagCallbackAdapter);

    void LJIIIIZZ(Activity activity, String str, String str2);

    Dialog LJIIIZ(Context context, ChallengeSelectParams challengeSelectParams, C2360681HMh c2360681HMh);

    AbstractC1023460cdB<Aweme, ChallengeAwemeList> LJIIJ();

    void LJIIJJI(FragmentActivity fragmentActivity, ChallengeDetailParam challengeDetailParam);

    ChallengeAwemeList LJIIL(String str, String str2, int i, long j);

    Observable<String> LJIILIIL(ChallengeSelectParams challengeSelectParams);

    void LJIILJJIL(String str, String str2, Music music, C1345590l0k c1345590l0k);

    ChallengeDetail LJIILL(String str);

    void LJIILLIIL(Aweme aweme);

    SearchSugChallengeList searchSugChallenge(String str, String str2);

    /* renamed from: com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static IChallengeDetailService getInstance() {
            IChallengeDetailService.LIZ.getClass();
            IChallengeDetailService iChallengeDetailServiceLIZ = ChallengeDetailServiceImpl.LIZ();
            Intrinsics.checkNotNull(iChallengeDetailServiceLIZ);
            return iChallengeDetailServiceLIZ;
        }
    }
}
