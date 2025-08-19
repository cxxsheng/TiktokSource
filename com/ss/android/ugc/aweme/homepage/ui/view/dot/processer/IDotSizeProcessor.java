package com.ss.android.ugc.aweme.homepage.ui.view.dot.processer;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.ui.lottie.HomeLottieView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public interface IDotSizeProcessor {
    public static final Companion LIZ = Companion.LIZ;

    boolean LIZ(Context context, String str, View view, DuxImageView duxImageView, DuxBadgeView duxBadgeView, DuxBadgeView duxBadgeView2, DuxBadgeView duxBadgeView3, DuxTextView duxTextView, LottieAnimationView lottieAnimationView, HomeLottieView homeLottieView);

    int t3();

    void u3(DuxTextView duxTextView);

    void v3(DuxTextView duxTextView);

    int w3(DuxBadgeView duxBadgeView);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public static IDotSizeProcessor LIZ() {
            return HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJIILIIL(AFLambdaS346S0000000_48.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        }
    }
}
