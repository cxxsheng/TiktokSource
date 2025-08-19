package com.ss.android.ugc.aweme.mate;

import X.C104F;
import X.C11B7;
import X.C19357210hT;
import X.InterfaceC1291470jbS;
import X.InterfaceC19311610a7;
import X.InterfaceC19357410hV;
import X.InterfaceC19379810l7;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.service.MateRelationBtn;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.io.File;
import java.util.List;

/* loaded from: classes33.dex */
public interface IMateService {
    boolean LIZ();

    boolean LIZIZ();

    List<MateRelationBtn> LIZJ(User user);

    File LIZLLL();

    void LJ();

    boolean LJFF();

    InterfaceC19311610a7 LJI();

    boolean LJII();

    boolean LJIIIIZZ();

    void LJIIIZ(int i);

    boolean LJIIJ();

    int LJIIJJI();

    File LJIIL(String str);

    boolean LJIILIIL();

    boolean LJIILJJIL();

    C104F LJIILL();

    void LJIILLIIL(Context context, C19357210hT c19357210hT, String str, boolean z);

    BaseComponent<ViewModel> LJIIZILJ();

    C11B7 LJIJ();

    void LJIJI(LottieAnimationView lottieAnimationView, AnimatorSet animatorSet);

    boolean LJIJJ(Aweme aweme, String str, String str2);

    boolean LJIJJLI(Activity activity);

    boolean LJIL(Aweme aweme);

    InterfaceC19379810l7 LJJ();

    InterfaceC1291470jbS LJJI();

    InterfaceC19357410hV LJJIFFI();

    boolean LJJII();
}
