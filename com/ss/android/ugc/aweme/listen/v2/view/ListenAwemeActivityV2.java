package com.ss.android.ugc.aweme.listen.v2.view;

import X.C01VX;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C20138913kG;
import X.C20193813t7;
import X.C20210613vp;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeUseDiskCacheUnfinishItemExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd.LocalAddPlayingListCacheManager;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeActivityV2;
import com.ss.android.ugc.aweme.player.VideoPlayManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenAwemeActivityV2 extends AmeActivity {
    public static final /* synthetic */ int b = 0;
    public int a;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C20210613vp.LIZ(null, "ListenAwemeActivityV2 onDestroy");
        ImmersionBar.with(this).destroy();
        if (!(!C20193813t7.LIZIZ.isEmpty())) {
            C01VX.LIZ().setAutoAudioFocus(true);
            VideoPlayManager.LIZ.getClass();
            VideoPlayManager.LJFF = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C20210613vp.LIZ(null, "ListenAwemeActivityV2 onResume");
        C01VX.LIZ().setAutoAudioFocus(false);
        VideoPlayManager.LIZ.getClass();
        VideoPlayManager.LJFF = true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.v.lis9", "com_ss_android_ugc_aweme_listen_v2_view_ListenAwemeActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lis1.v2.v.lis9", "com_ss_android_ugc_aweme_listen_v2_view_ListenAwemeActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00c4  */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void finish() {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeActivityV2.finish():void");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ListenAwemeActivityV2.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C20210613vp.LIZ(null, "ListenAwemeActivityV2 onCreate");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d21a9);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentBar();
        immersionBarWith.init();
        C01VX.LIZ().setAutoAudioFocus(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.14HJ
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                int systemWindowInsetBottom;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(insets, "insets");
                ListenAwemeActivityV2 listenAwemeActivityV2 = this.LIZ;
                listenAwemeActivityV2.getClass();
                if (Build.VERSION.SDK_INT >= 30) {
                    systemWindowInsetBottom = insets.getInsets(WindowInsets.Type.navigationBars()).bottom;
                } else {
                    systemWindowInsetBottom = insets.getSystemWindowInsetBottom();
                }
                if (systemWindowInsetBottom != listenAwemeActivityV2.a) {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(listenAwemeActivityV2.getWindow());
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
                    if (systemWindowInsetBottom > 0) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, systemWindowInsetBottom);
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(listenAwemeActivityV2.getResources(), R.color.__res_0x7f0603d9));
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.requestLayout();
                    }
                    listenAwemeActivityV2.a = systemWindowInsetBottom;
                }
                return insets;
            }
        });
        if (((Boolean) ListenAwemeUseDiskCacheUnfinishItemExperiment.LIZ.getValue()).booleanValue() && !LocalAddPlayingListCacheManager.LJFF) {
            LocalAddPlayingListCacheManager.LJFF = true;
            Lazy lazy = ListenAwemeKVUtils.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add_playing_list_aweme");
            sb.append(AccountProxyService.get().userService().getCurUser().getUid());
            List<String> list = (List) ListenAwemeKVUtils.LIZIZ(StringBuilderCache.release(sb), CollectionsKt__CollectionsKt.emptyList());
            LocalAddPlayingListCacheManager.LJI = list.size();
            List<C20138913kG> list2 = LocalAddPlayingListCacheManager.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                Intrinsics.checkNotNullParameter(str, "<this>");
                arrayList.add(new C20138913kG(str));
            }
            ((ArrayList) list2).addAll(arrayList);
        }
        if (getSupportFragmentManager().findFragmentByTag("ListenAwemeFragment") == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            ListenAwemeFragment listenAwemeFragment = new ListenAwemeFragment();
            listenAwemeFragment.setArguments(getIntent().getExtras());
            fragmentTransactionBeginTransaction.add(R.id.hkp, listenAwemeFragment, "ListenAwemeFragment");
            fragmentTransactionBeginTransaction.commit();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ListenAwemeActivityV2.class.getName(), null);
        }
        if (i == 4) {
            finish();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
