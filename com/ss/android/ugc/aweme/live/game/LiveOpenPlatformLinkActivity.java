package com.ss.android.ugc.aweme.live.game;

import X.ActivityC1302960jtz;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1481805kL;
import X.C915890Zpg;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes23.dex */
public final class LiveOpenPlatformLinkActivity extends ActivityC1302960jtz {
    public Map<Integer, View> d = new LinkedHashMap();
    public C1481805kL e;

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        X3(true);
        C915890Zpg.LIZLLL(_$_findCachedViewById(R.id.content_layout));
        final C1481805kL c1481805kL = this.e;
        if (c1481805kL != null) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(this, "OpenPlatformLinkViewModel", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.05kS
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        c1481805kL.Yk1();
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle) {
                        this.onBackPressed();
                    }
                });
            } else {
                c1481805kL.Yk1();
            }
        }
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        Disposable disposable;
        super.onStop();
        C1481805kL c1481805kL = this.e;
        if (c1481805kL != null && (disposable = c1481805kL.e.LIZ) != null) {
            disposable.dispose();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.gam.LiveOpenPlatformLinkActivity", "com_ss_android_ugc_aweme_live_game_LiveOpenPlatformLinkActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.gam.LiveOpenPlatformLinkActivity", "com_ss_android_ugc_aweme_live_game_LiveOpenPlatformLinkActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(boolean z) {
        if (z) {
            C915890Zpg.LJFF(_$_findCachedViewById(R.id.mub));
            C915890Zpg.LJFF(_$_findCachedViewById(R.id.ga__res_0x7f0a2d33));
            ((DoubleColorBallAnimationView) _$_findCachedViewById(R.id.ga__res_0x7f0a2d33)).LIZIZ();
        } else {
            ((DoubleColorBallAnimationView) _$_findCachedViewById(R.id.ga__res_0x7f0a2d33)).LIZJ();
            C915890Zpg.LIZLLL(_$_findCachedViewById(R.id.ga__res_0x7f0a2d33));
            C915890Zpg.LIZLLL(_$_findCachedViewById(R.id.mub));
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = this.d.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x013a  */
    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.game.LiveOpenPlatformLinkActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LiveOpenPlatformLinkActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
