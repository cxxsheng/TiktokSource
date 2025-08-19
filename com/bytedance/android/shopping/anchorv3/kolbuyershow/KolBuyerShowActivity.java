package com.bytedance.android.shopping.anchorv3.kolbuyershow;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C346430DbK;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.Window;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.tabs.TabLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes53.dex */
public final class KolBuyerShowActivity extends AbsActivity {
    public static final /* synthetic */ int h = 0;
    public ViewPager a;
    public TabLayout b;
    public ImageView c;
    public String d;
    public String e;
    public String f;
    public ImmersionBar g;

    static {
        BtmSDK.INSTANCE.registerPageClass(KolBuyerShowActivity.class, "a1.b183244.c0.d0", true);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.g;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.kol2.kol3", "com_bytedance_android_shopping_anchorv3_kolbuyershow_KolBuyerShowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc.kol2.kol3", "com_bytedance_android_shopping_anchorv3_kolbuyershow_KolBuyerShowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1()) {
            C346430DbK c346430DbK = C346430DbK.LIZ;
            Window window = getWindow();
            c346430DbK.getClass();
            C346430DbK.LIZ(window);
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            this.g = immersionBarWith;
            if (immersionBarWith != null) {
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[PHI: r1
      0x0054: PHI (r1v18 com.bytedance.android.shopping.anchorv3.kolbuyershow.KolBuyerShowParams) = 
      (r1v5 com.bytedance.android.shopping.anchorv3.kolbuyershow.KolBuyerShowParams)
      (r1v19 com.bytedance.android.shopping.anchorv3.kolbuyershow.KolBuyerShowParams)
     binds: [B:19:0x0052, B:15:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.kolbuyershow.KolBuyerShowActivity.onCreate(android.os.Bundle):void");
    }

    public static void W3(TabLayout.Tab tab, int i) {
        CharSequence text = tab.getText();
        if (text != null && text.length() != 0) {
            String strValueOf = String.valueOf(tab.getText());
            SpannableString spannableString = new SpannableString(strValueOf);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(i), 0, strValueOf.length(), 17);
            tab.setText(spannableString);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), KolBuyerShowActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
