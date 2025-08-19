package com.ss.android.ugc.luckybird.pendant.core.view;

import X.C1135970fYe;
import X.C1137170faa;
import X.C1137200fad;
import X.C1137210fae;
import X.C790710UtG;
import X.C968300bCD;
import X.InterfaceC1136370fZI;
import X.InterfaceC1345240l0B;
import X.InterfaceC1965107g6;
import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug.guide.ISwipeUpGuideService;
import com.ss.android.ugc.aweme.ug.guide.LottieGuide;
import com.ss.android.ugc.aweme.ug.guide.SwipeUpGuideServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import com.ss.android.ugc.pendant_base.playlet_incentive.GoldFlameDialog;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantRelatedViewHolder {
    public InterfaceC1345240l0B LIZ;
    public boolean LIZIZ;
    public GoldFlameDialog LIZJ;

    public final void LIZ(C1135970fYe localLottie) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(localLottie, "localLottie");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
            GoldFlameDialog.Companion.getClass();
            GoldFlameDialog goldFlameDialog = new GoldFlameDialog();
            String strLIZ = localLottie.LIZ();
            if (strLIZ == null) {
                strLIZ = "ad_coins_guide/";
            }
            String strLIZIZ = localLottie.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "ad_coins_guide.json";
            }
            goldFlameDialog.updateLottieData(strLIZ, strLIZIZ, new ALambdaS856S0100000_25(this, 441));
            this.LIZJ = goldFlameDialog;
            fragmentTransactionBeginTransaction.add(goldFlameDialog, "dialog_tag");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        C1137170faa.LIZ(6, "PendantRelatedViewHolder", "nullableActivity is null or supportFragmentManager is null");
    }

    public final void LIZIZ(C968300bCD mask) {
        Activity activity;
        FragmentActivity fragmentActivity;
        InterfaceC1965107g6 interfaceC1965107g6;
        InterfaceC1136370fZI interfaceC1136370fZILIZJ;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Fragment fragment;
        FragmentManager childFragmentManager;
        List<Fragment> fragments2;
        Fragment fragment2;
        FragmentManager childFragmentManager2;
        List<Fragment> fragments3;
        Fragment fragment3;
        FragmentManager childFragmentManager3;
        List<Fragment> fragments4;
        Fragment fragment4;
        FragmentManager childFragmentManager4;
        List<Fragment> fragments5;
        Fragment fragment5;
        View view;
        WeakReference<Activity> weakReference;
        Intrinsics.checkNotNullParameter(mask, "mask");
        if (this.LIZIZ) {
            C1137170faa.LIZ(5, "PendantRelatedViewHolder", "hasSwipeGuideShown failed. has shown");
            return;
        }
        LuckyPageSceneServiceImpl.LIZ.getClass();
        C790710UtG c790710UtG = LuckyPageSceneServiceImpl.LIZJ;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (c790710UtG != null && (weakReference = c790710UtG.LIZIZ) != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null && (fragment = fragments.get(0)) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null && (fragments2 = childFragmentManager.getFragments()) != null && (fragment2 = fragments2.get(0)) != null && (childFragmentManager2 = fragment2.getChildFragmentManager()) != null && (fragments3 = childFragmentManager2.getFragments()) != null && (fragment3 = fragments3.get(0)) != null && (childFragmentManager3 = fragment3.getChildFragmentManager()) != null && (fragments4 = childFragmentManager3.getFragments()) != null && (fragment4 = fragments4.get(0)) != null && (childFragmentManager4 = fragment4.getChildFragmentManager()) != null && (fragments5 = childFragmentManager4.getFragments()) != null && (fragment5 = fragments5.get(0)) != null && (view = fragment5.getView()) != null) {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        }
        if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1965107g6) && (interfaceC1965107g6 = (InterfaceC1965107g6) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            ISwipeUpGuideService iSwipeUpGuideServiceLJ = SwipeUpGuideServiceImpl.LJ();
            View viewFindViewById = activity.findViewById(android.R.id.content);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            LottieGuide lottieGuideLIZIZ = iSwipeUpGuideServiceLJ.LIZIZ((ViewGroup) viewFindViewById, interfaceC1965107g6, "home_swipe_up_lottie_android.json", false, true, 12, mask.LIZIZ(), mask.LIZ());
            this.LIZ = lottieGuideLIZIZ;
            if (lottieGuideLIZIZ != null) {
                lottieGuideLIZIZ.show();
            }
            this.LIZIZ = true;
            C1137200fad c1137200fad = C1137210fae.LIZIZ;
            if (c1137200fad != null && (interfaceC1136370fZILIZJ = c1137200fad.LIZJ()) != null) {
                interfaceC1136370fZILIZJ.LJFF(new ALambdaS909S0100000_25(this, 275));
            }
        }
    }
}
