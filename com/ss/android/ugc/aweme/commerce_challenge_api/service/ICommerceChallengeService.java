package com.ss.android.ugc.aweme.commerce_challenge_api.service;

import X.C1035780cx3;
import X.C1328840kZj;
import X.C1328930kZs;
import X.C678340QcP;
import X.C941670aVG;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.discover.model.TaskDetailLiteStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public interface ICommerceChallengeService {
    void LIZ(Context context);

    void LIZIZ(Uri uri, String str);

    void LIZJ(Aweme aweme);

    void LIZLLL(String str, String str2, String str3);

    void LJ();

    void LJFF(Boolean bool, List<? extends Aweme> list, String str, String str2, String str3, String str4, String str5, Challenge challenge, NationalTask nationalTask, JSONObject jSONObject);

    void LJI(Fragment fragment);

    void LJII(Boolean bool, List<? extends Aweme> list, String str, String str2, String str3, String str4, String str5, Challenge challenge, NationalTask nationalTask);

    C678340QcP LJIIIIZZ(ViewStub viewStub, int i);

    C941670aVG LJIIIZ(Challenge challenge);

    boolean LJIIJ(String str);

    String LJIIJJI(String str);

    void LJIIL(Activity activity);

    boolean LJIILIIL(Challenge challenge);

    void LJIILJJIL();

    void LJIILL(Activity activity, Challenge challenge, String str, List<? extends Aweme> list);

    C1035780cx3 LJIILLIIL(ViewStub viewStub, int i);

    C1328930kZs LJIIZILJ(FragmentActivity fragmentActivity, ViewStub viewStub, TaskDetailLiteStruct taskDetailLiteStruct, Challenge challenge, String str, List list);

    void LJIJ(Activity activity, TaskDetailLiteStruct taskDetailLiteStruct);

    void LJIJI(TextExtraStruct textExtraStruct);

    void LJIJJ(Challenge challenge);

    void LJIJJLI();

    void LJIL(String str);

    C1328840kZj createCommerceHeaderDelegate();
}
