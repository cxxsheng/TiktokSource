package com.ss.android.ugc.aweme.emoji.xemoji.generate;

import X.AbstractActivityC1297010jkO;
import X.C0HQ8;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1741630vJW;
import X.C1849320y7D;
import X.C1DDK;
import X.C1DDM;
import X.C1DDN;
import X.C1DDP;
import X.C1DDQ;
import X.C1DDS;
import X.InterfaceC1866720yZH;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS84S0100000_48;
import Y.AObjectS183S0100000_48;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiSetting;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class XEmojiComposeActivity extends AbstractActivityC1297010jkO {
    public static final /* synthetic */ int x = 0;
    public int e;
    public String f;
    public int g;
    public int h;
    public int k;
    public int l;

    /* renamed from: t, reason: collision with root package name */
    public int f9705t;
    public boolean u;
    public final long a = EmojiXEmojiSetting.LIZ().LIZ() * 1000;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 143));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 263));
    public final int d = 300;
    public int i = -1;
    public int j = -1;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9704m = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 92));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 89));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 91));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 90));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 87));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 88));
    public final CompositeDisposable s = new CompositeDisposable();
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(367));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 86));

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    public final MutableLiveData<C1DDK> Z3() {
        return (MutableLiveData) this.v.getValue();
    }

    public final XEmojiComposeActivity$handler$2$1 a4() {
        return (XEmojiComposeActivity$handler$2$1) this.w.getValue();
    }

    public final TextView c4() {
        return (TextView) this.o.getValue();
    }

    public final TextView d4() {
        return (TextView) this.f9704m.getValue();
    }

    public final ProgressBar getProgressBar() {
        return (ProgressBar) this.p.getValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (Intrinsics.areEqual(Z3().getValue(), C1DDN.LIZ)) {
            UIUtils.displayToast(this, R.string.__res_0x7f11b98f);
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.s.clear();
        QmiHandler.removeMessages2(a4(), 1);
        QmiHandler.removeMessages2(a4(), 2);
        QmiHandler.removeMessages2(a4(), 3);
        super.onDestroy();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.xem.gen24.xem1", "com_ss_android_ugc_aweme_emoji_xemoji_generate_XEmojiComposeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.xem.gen24.xem1", "com_ss_android_ugc_aweme_emoji_xemoji_generate_XEmojiComposeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        Bundle bundle = new Bundle();
        bundle.putAll(getIntent().getExtras());
        bundle.remove("xmoji_photo_path");
        bundle.remove("xmoji_photo_width");
        bundle.remove("xmoji_photo_height");
        bundle.remove("xmoji_surface_width");
        bundle.remove("xmoji_surface_height");
        bundle.remove("xmoji_surface_top_margin");
        bundle.remove("xmoji_surface_left_margin");
        bundle.remove("skip_record");
        bundle.putBoolean("xmoji_retake", true);
        PlatformAbility.LIZIZ.getEmoji().LJ(this, bundle);
        finish();
    }

    public final void k4() {
        this.f9705t += this.d;
        if (!Intrinsics.areEqual(Z3().getValue(), C1DDN.LIZ) && !Intrinsics.areEqual(Z3().getValue(), C1DDQ.LIZ)) {
            if (Intrinsics.areEqual(Z3().getValue(), C1DDS.LIZ)) {
                if (this.f9705t >= ((Number) this.b.getValue()).intValue()) {
                    QmiHandler.removeMessages2(a4(), 3);
                    l4(C1DDP.LIZ);
                    return;
                } else {
                    getProgressBar().setProgress(this.f9705t);
                    a4().sendEmptyMessageDelayed(3, this.d);
                    return;
                }
            }
            return;
        }
        a4().sendEmptyMessageDelayed(3, this.d);
        if (this.f9705t >= ((Number) this.c.getValue()).intValue()) {
            return;
        }
        getProgressBar().setProgress(this.f9705t);
    }

    public final void l4(C1DDK state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Z3().setValue(state);
    }

    public static void h4(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("action_type", actionType);
        mobEvent.onEventV3("xmoji_shoot", c1849320y7DLJI.builder());
    }

    public static void j4(boolean z) {
        String str;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_success", str);
        mobEvent.onEventV3("xmoji_generate", c1849320y7DLJI.builder());
    }

    public final Bitmap Y3(File file) throws IOException {
        if (this.h == 0 || this.g == 0) {
            this.g = OpenOptimizeTakePhotoMaxW.OPTION_W;
            this.h = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            if (!file.isFile()) {
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.outHeight = this.h;
            options.outWidth = this.g;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
        } finally {
            fileInputStream.close();
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String name = XEmojiComposeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (ToolUtils.isFlyme()) {
            StatusBarUtils.setTranslucent(this);
        } else {
            StatusBarUtils.setTransparentSystemUI(this);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f65);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        String stringExtra = intent.getStringExtra("xmoji_photo_path");
        Bitmap bitmapY3 = null;
        if (stringExtra != null) {
            this.f = stringExtra;
            this.h = intent.getIntExtra("xmoji_photo_height", 0);
            this.g = intent.getIntExtra("xmoji_photo_width", 0);
            Integer numValueOf = Integer.valueOf(intent.getIntExtra("xmoji_surface_width", -3));
            if (numValueOf.intValue() != -3) {
                this.i = numValueOf.intValue();
            }
            Integer numValueOf2 = Integer.valueOf(intent.getIntExtra("xmoji_surface_height", -3));
            if (numValueOf2.intValue() != -3) {
                this.j = numValueOf2.intValue();
            }
            Integer numValueOf3 = Integer.valueOf(intent.getIntExtra("xmoji_surface_top_margin", 0));
            if (numValueOf3.intValue() != 0) {
                this.k = numValueOf3.intValue();
            }
            Integer numValueOf4 = Integer.valueOf(intent.getIntExtra("xmoji_surface_left_margin", 0));
            if (numValueOf4.intValue() != 0) {
                this.l = numValueOf4.intValue();
            }
            this.u = intent.getBooleanExtra("skip_record", false);
        }
        String str = this.f;
        if (str != null && C0HQ8.LJIILL(str)) {
            if (!this.u) {
                ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
                String str2 = this.f;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPath");
                    str2 = null;
                }
                C1741630vJW.LJI(this.i, this.j, str2, false);
            } else {
                overridePendingTransition(0, 0);
            }
            View view = (View) this.n.getValue();
            ViewGroup.LayoutParams layoutParams2 = ((View) this.n.getValue()).getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = this.i;
                layoutParams.height = this.j;
                layoutParams.topMargin = this.k;
                layoutParams.leftMargin = this.l;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            ((ImageView) this.n.getValue()).setScaleType(ImageView.ScaleType.CENTER_CROP);
            String str3 = this.f;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPath");
                str3 = null;
            }
            try {
                File file = new File(str3);
                if (file.isFile()) {
                    bitmapY3 = Y3(file);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.xem.gen24.xem1", "gbit", "java/lang/Exception", ProfileManager.VERSION);
            }
            ((ImageView) this.n.getValue()).setImageBitmap(bitmapY3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(d4(), new ACListenerS84S0100000_48(this, 3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c4(), new ACListenerS42S0100000_4(this, 244));
            View view2 = (View) this.q.getValue();
            ViewGroup.LayoutParams layoutParams3 = ((View) this.q.getValue()).getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.topMargin = ScreenUtils.getStatusBarHeight();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.q.getValue(), new ACListenerS42S0100000_4(this, 245));
            getProgressBar().setMax(((Number) this.b.getValue()).intValue());
            if (C1741630vJW.LIZLLL) {
                l4(C1DDN.LIZ);
            } else {
                l4(C1DDM.LIZ);
            }
            Z3().observe(this, new AObjectS183S0100000_48(this, 18));
            return;
        }
        CrashlyticsWrapper.log("XEmojiGenerateActivity", "img_path is null or not exist");
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), XEmojiComposeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
