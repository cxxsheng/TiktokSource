package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C01G4;
import X.C0IFE;
import X.C1720520ulT;
import X.C1866040yYB;
import X.C1866710yZG;
import android.os.Bundle;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public abstract class BaseImSlideActivity extends BackPressOwnerActivity {
    public long b = -1;
    public boolean c = true;

    public void com_ss_android_ugc_aweme_im_sdk_chat_BaseImSlideActivity__onStop$___twin___() {
        super.onStop();
    }

    public abstract String pageTag();

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public boolean useNewActivityInOutAnimation() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public boolean useNewActivitySlideStyle() {
        return false;
    }

    public final boolean getReportsStayTime() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    public void modifyStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        String str = C1720520ulT.LIZ;
        immersionBarWith.statusBarColor(C1720520ulT.LIZ);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.b = System.currentTimeMillis();
        C1866040yYB.LIZ(pageTag());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_im_sdk_chat_BaseImSlideActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.bas146", "com_ss_android_ugc_aweme_im_sdk_chat_BaseImSlideActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.c) {
            C1866040yYB.LIZIZ(pageTag());
            if (this.b != -1) {
                final long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
                if (jCurrentTimeMillis > 0) {
                    Task.call(new Callable() { // from class: X.0Fd5
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            C1866710yZG.LJI("stay_time", new JSONObject().put("page_type", "im").put("enter_from", this.a.pageTag()).put("duration", (int) jCurrentTimeMillis));
                            return Unit.INSTANCE;
                        }
                    }, C1866710yZG.LIZ());
                }
                this.b = -1L;
            }
        }
    }

    public void modifyStatusBarColor(ImmersionBar immersionBar) {
        if (immersionBar != null) {
            String str = C1720520ulT.LIZ;
            immersionBar.statusBarColor(C1720520ulT.LIZ);
        }
    }

    public void com_ss_android_ugc_aweme_im_sdk_chat_BaseImSlideActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        if (useNewActivitySlideStyle()) {
            getWindow().setSoftInputMode(48);
        }
        if (C01G4.LIZ(8)) {
            C0IFE.LIZ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        com_ss_android_ugc_aweme_im_sdk_chat_BaseImSlideActivity__onCreate$___twin___(bundle);
    }

    public final void setReportsStayTime(boolean z) {
        this.c = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" reportsStayTime set to ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
    }
}
