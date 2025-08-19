package com.ss.android.ugc.aweme.mate.obd.service;

import X.C118V;
import X.C1292780jdZ;
import X.C1353730lDs;
import X.C19390610mr;
import X.C19390810mt;
import X.C850503Dw;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.friends.service.MateObdCardInsertState;
import com.ss.android.ugc.aweme.mate.feedcard.MateObdFeedAddMateCardManager;
import com.ss.android.ugc.aweme.mate.obd.ui.MateObdFirstFragment;
import com.ss.android.ugc.aweme.mate.obd.ui.MateObdOnePageFragment;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateObdServiceImpl implements IMateObdService {
    public static volatile MateObdServiceImpl LIZ;

    public static MateObdServiceImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (MateObdServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MateObdServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJ() {
        RelationLog.i("Social_Friends_MateObdServiceImpl", "isObdBlockPageShowing");
        if (MateObdPagingVM.i > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJI() {
        RelationLog.i("Social_Friends_MateObdServiceImpl", "isObdHalfStyleShowing");
        if (MateObdPagingVM.h > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJIIJ() {
        RelationLog.i("Social_Friends_MateObdServiceImpl", "needShowObdAfterPublishStory24");
        return MateObdStateUtils.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJFF() {
        RelationLog.i("Social_Friends_MateObdServiceImpl", "isObdDone");
        if (MateObdStateUtils.LIZIZ().getInt("key_obd_state", 3) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJII() {
        RelationLog.i("Social_Friends_MateObdServiceImpl", "needShowEnterMomentObd");
        if (MateObdStateUtils.LIZLLL || !C1292780jdZ.LIZ() || !MateObdStateUtils.LIZIZ().getBoolean("key_obd_show_moment", false)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final Observable<Boolean> LJIIIZ() {
        RelationLog.i("Social_Friends_MateObdServiceImpl", "observeObdStateChange");
        return RxExtKt.LIZ((Observable) MateObdStateUtils.LIZ.getValue());
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final void LIZIZ() {
        RelationLog.i("Social_Friends_MateObdServiceImpl", "fetchObdCardData");
        if (C19390810mt.LIZJ()) {
            RelationLog.i("MateObdCardInserter", "mayFetchData 实验频控不允许请求数据");
            return;
        }
        RelationLog.i("MateObdCardInserter", "mayFetchData 请求数据");
        C19390610mr.LIZLLL = "";
        C19390810mt.LIZ = MateObdCardInsertState.DECISION_MAKING_WAIT_FEED;
        MateObdFeedAddMateCardManager.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean isObdRunningInFamiliarTab() {
        String strFH0;
        IHomeBottomTabAbility bottomTabAbility;
        String strCurrentShowTab;
        RelationLog.i("Social_Friends_MateObdServiceImpl", "isObdRunningInFamiliarTab");
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        Fragment currentFragment = null;
        FragmentActivity fragmentActivity = null;
        currentFragment = null;
        currentFragment = null;
        if (bottomTabAbility2 != null) {
            strFH0 = bottomTabAbility2.fH0();
        } else {
            strFH0 = null;
        }
        if (Intrinsics.areEqual(strFH0, "HOME")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab(true);
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_familiar")) {
                IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
                Activity mainActivity = ActivityStack.getMainActivity();
                if (mainActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) mainActivity;
                }
                companion.getClass();
                currentFragment = IMFPageAbility.Companion.LIZ(fragmentActivity);
            }
        } else if (Intrinsics.areEqual(strFH0, "FAMILIAR") && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
            currentFragment = bottomTabAbility.getCurrentFragment();
        }
        if (currentFragment == null) {
            RelationLog.i("Social_Friends_MateObdServiceImpl", "isObdRunningInFamiliarTab: fragment is null, returning false");
            return false;
        }
        if (!currentFragment.isRemoving() && !currentFragment.isDetached() && currentFragment.getActivity() != null) {
            boolean zBl1 = ((MateObdPagingVM) ViewModelProviders.of(currentFragment).get(MateObdPagingVM.class)).bl1();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isObdRunningInFamiliarTab: isRunning=");
            sb.append(zBl1);
            RelationLog.i("Social_Friends_MateObdServiceImpl", StringBuilderCache.release(sb));
            return zBl1;
        }
        RelationLog.i("Social_Friends_MateObdServiceImpl", "isObdRunningInFamiliarTab: fragment is removing or detached or activity is null, returning false");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final void LIZ(Context context, C118V config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterMateObdSingleSecondPage: context=");
        sb.append(context);
        sb.append(", config=");
        sb.append(config);
        RelationLog.i("Social_Friends_MateObdServiceImpl", StringBuilderCache.release(sb));
        C1353730lDs.LIZ(context, config.LIZ, "");
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        if (fragmentActivityTryAsFragmentActivity != null) {
            fragmentActivityTryAsFragmentActivity.overridePendingTransition(R.anim.__res_0x7f010453, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJIIIIZZ(Fragment fragment, Function0 doOnDone) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(doOnDone, "doOnDone");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showEnterFamiliarTabObdIfNeeded: fragment=");
        sb.append(fragment);
        sb.append(", containerLayoutId=");
        sb.append(R.id.i11);
        RelationLog.i("Social_Friends_MateObdServiceImpl", StringBuilderCache.release(sb));
        if (!MateObdStateUtils.LIZJ()) {
            RelationLog.i("Social_Friends_MateObdServiceImpl", "showEnterFamiliarTabObdIfNeeded: not showing, needShowFamiliarTabObd is false");
            return false;
        }
        FamiliarTabService.INSTANCE.resetFeedDrawStatistics();
        View view = fragment.getView();
        if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i11)) != null) {
            viewGroup.setVisibility(0);
            Fragment fragmentFindFragmentByTag = fragment.getChildFragmentManager().findFragmentByTag("MateObdNormalFragment");
            if (fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = new MateObdOnePageFragment();
            }
            ((MateObdPagingVM) ViewModelProviders.of(fragment).get(MateObdPagingVM.class)).al1().observe(fragment, new C850503Dw(new ALambdaS90S0400000_12(fragment, fragmentFindFragmentByTag, (Fragment) viewGroup, (ViewGroup) doOnDone, (Function0<Unit>) 6)));
            FragmentTransaction fragmentTransactionBeginTransaction = fragment.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.i11, fragmentFindFragmentByTag, "MateObdNormalFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            RelationLog.i("Social_Friends_MateObdServiceImpl", "showEnterFamiliarTabObdIfNeeded: showing OBD fragment");
            return true;
        }
        RelationLog.LIZ("Social_Friends_MateObdServiceImpl", "showEnterFamiliarTabObdIfNeeded: container is null");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final DialogFragment LIZLLL(Fragment fragment, Function0<Unit> doOnShow, Function0<Unit> doOnDone) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(doOnShow, "doOnShow");
        Intrinsics.checkNotNullParameter(doOnDone, "doOnDone");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showEnterMomentObd: fragment=");
        sb.append(fragment);
        RelationLog.i("Social_Friends_MateObdServiceImpl", StringBuilderCache.release(sb));
        MateObdFirstFragment mateObdFirstFragment = new MateObdFirstFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_mate_obd_scene", 2);
        bundle.putString("enter_from", "moment_camera_page");
        mateObdFirstFragment.setArguments(bundle);
        ((LiveData) ((MateObdPagingVM) ViewModelProviders.of(fragment).get(MateObdPagingVM.class)).f.getValue()).observe(fragment, new C850503Dw(new ALambdaS485S0200000_12(doOnShow, doOnDone, (Function0<Unit>) 152)));
        mateObdFirstFragment.show(fragment.getChildFragmentManager(), "MateObdFirstFragment");
        RelationLog.i("Social_Friends_MateObdServiceImpl", "showEnterMomentObd: showing dialog");
        return mateObdFirstFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(androidx.fragment.app.FragmentManager r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.obd.service.MateObdServiceImpl.LIZJ(androidx.fragment.app.FragmentManager, java.lang.String, java.lang.String):boolean");
    }
}
