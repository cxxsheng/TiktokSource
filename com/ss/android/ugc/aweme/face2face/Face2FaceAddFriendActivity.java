package com.ss.android.ugc.aweme.face2face;

import X.C1220520hl1;
import X.C1235940i9t;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1352040lB9;
import X.C1352050lBA;
import X.C1361130lPo;
import X.C1361530lQS;
import X.C1361610lQa;
import X.C1376890lpE;
import X.C1377120lpb;
import X.C1377150lpe;
import X.C1377270lpq;
import X.C1381380lwT;
import X.C1381390lwU;
import X.C1381410lwW;
import X.C1381420lwX;
import X.C1381430lwY;
import X.C1381760lx5;
import X.C1383170lzM;
import X.C1465205hf;
import X.C2044107sq;
import X.C459680Htb;
import X.C690330Qvk;
import X.C821840W5r;
import X.InterfaceC821830W5q;
import Y.AObjectS197S0200000_29;
import Y.AObjectS320S0100000_29;
import Y.AObjectS37S0000000_29;
import Y.AObjectS508S0100000_29;
import Y.AObserverS238S0100000_4;
import Y.AObserverS259S0100000_29;
import Y.ARunnableS162S0200000_29;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity;
import com.ss.android.ugc.aweme.face2face.event.Face2FaceAdvertisementActivityInfo;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceApi;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceInviteUser;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceNotice;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceResponse;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.viewmodel.F2fGoSettingPermissionViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class Face2FaceAddFriendActivity extends AmeSSActivity implements Observer<Face2FaceResponse> {
    public static final /* synthetic */ int h = 0;
    public C1377120lpb a;
    public C1381430lwY b;
    public C1381420lwX c;
    public boolean d;
    public List<C1361530lQS> f;
    public final String e = AccountProxyService.userService().getCurUserId();
    public final ActivityStack.OnAppBackGroundListener g = new ActivityStack.OnAppBackGroundListener() { // from class: X.0lwV
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            this.a.X3();
        }
    };

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        this.d = C1465205hf.LIZLLL.LIZ(this.e);
        X3();
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (C1381410lwW.LJFF()) {
            C821840W5r.LIZ(new InterfaceC821830W5q() { // from class: X.0lqH
                @Override // X.InterfaceC821830W5q
                public final void LIZ() {
                    this.LIZ.finish();
                }
            }, this);
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ActivityStack.removeAppBackGroundListener(this.g);
        ImmersionBar.with(this).destroy();
        EventBusWrapper.unregister(this);
        C1381410lwW.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void X3() {
        C1381430lwY c1381430lwY;
        LocationResult value;
        C1381420lwX c1381420lwX;
        if (C1381380lwT.LIZ() && (c1381430lwY = this.b) != null && (value = c1381430lwY.d.getValue()) != null && SimpleLocationHelper.isLocationEnabled() && (c1381420lwX = this.c) != null && c1381420lwX.r) {
            C1381420lwX c1381420lwX2 = this.c;
            if (c1381420lwX2 != null) {
                c1381420lwX2.r = false;
            }
            C1381410lwW.LIZLLL(true);
            ((C1220520hl1) ViewModelProviders.of(this).get(C1220520hl1.class)).Yk1(Face2FaceApi.LIZ(value.getLongitude(), value.getLatitude(), this.d ? 1 : 0)).observe(this, new AObserverS259S0100000_29(this, 74));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        C1381420lwX c1381420lwX;
        super.onStop();
        if (((ArrayList) this.f).size() > 0 && (c1381420lwX = this.c) != null) {
            c1381420lwX.o = true;
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fac1.Face2FaceAddFriendActivity", "com_ss_android_ugc_aweme_face2face_Face2FaceAddFriendActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fac1.Face2FaceAddFriendActivity", "com_ss_android_ugc_aweme_face2face_Face2FaceAddFriendActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        if (this.b != null) {
            return;
        }
        this.b = new C1381430lwY(this, new AObjectS37S0000000_29(0), new AObjectS37S0000000_29(1));
        TokenCert.with("bpea-bpea_familiar_face_to_face_startScanTask");
        C1381430lwY c1381430lwY = this.b;
        TokenCert.with("bpea-familiar_face_to_face_startShakeUpload");
        c1381430lwY.getClass();
        this.b.e = SettingsManager.getInstance().getLongValue("f2f_location_interval", 10L);
        C1381430lwY c1381430lwY2 = this.b;
        c1381430lwY2.getClass();
        c1381430lwY2.a.getLifecycle().addObserver(c1381430lwY2);
        C1381420lwX c1381420lwX = new C1381420lwX(this, new AObjectS508S0100000_29(this, 3));
        this.c = c1381420lwX;
        c1381420lwX.h.observe(this, this);
        this.c.i.observe(this, new AObserverS238S0100000_4(this, 18));
        this.c.j.observe(this, new AObserverS259S0100000_29(this, 77));
        C1381420lwX c1381420lwX2 = this.c;
        c1381420lwX2.a.getLifecycle().addObserver(c1381420lwX2);
        c1381420lwX2.f3291m = new C1376890lpE(c1381420lwX2.a);
    }

    @Subscribe
    public void onNetStateChangeEvent(C459680Htb c459680Htb) {
        ((C2044107sq) ViewModelProviders.of(this).get(C2044107sq.class)).a.postValue(Boolean.valueOf(NetworkStateManager.getInstance().LIZ()));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Intent intent;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (!C1381380lwT.LIZ()) {
            super.onCreate(bundle);
            finish();
            return;
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00fa);
        this.f = new ArrayList();
        ImmersionBar.with(this).init();
        EventBusWrapper.register(this);
        ((C1361610lQa) ViewModelProviders.of(this).get(C1361610lQa.class)).a.setValue(Integer.valueOf(getIntent().getIntExtra("face_two_face_type", 65281)));
        ((C1377270lpq) ViewModelProviders.of(this).get(C1377270lpq.class)).a.observe(this, new AObserverS259S0100000_29(this, 73));
        String stringExtra = getIntent().getStringExtra("face_to_face_enter_from");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = "others";
        }
        ((C1381390lwU) ViewModelProviders.of(this).get(C1381390lwU.class)).a.put("enter_from", stringExtra);
        C1352050lBA c1352050lBALIZ = C1352040lB9.LIZ(this);
        c1352050lBALIZ.getClass();
        Intrinsics.checkNotNullParameter(stringExtra, "<set-?>");
        c1352050lBALIZ.a = stringExtra;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C1377120lpb c1377120lpb = (C1377120lpb) supportFragmentManager.findFragmentById(R.id.h6b);
        this.a = c1377120lpb;
        if (c1377120lpb == null) {
            Bundle bundle2 = new Bundle();
            C1377120lpb c1377120lpb2 = new C1377120lpb();
            c1377120lpb2.setArguments(bundle2);
            this.a = c1377120lpb2;
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.h6b, this.a);
            fragmentTransactionBeginTransaction.commit();
        }
        boolean z = false;
        boolean z2 = true;
        if (bundle == null && ((intent = getIntent()) == null || !intent.getBooleanExtra("restart_for_permission", false))) {
            z2 = false;
        }
        boolean zIsLocationEnabled = SimpleLocationHelper.isLocationEnabled();
        C1361130lPo.LIZ(this).a.observe(this, new AObserverS259S0100000_29(this, 75));
        F2fGoSettingPermissionViewModel f2fGoSettingPermissionViewModel = (F2fGoSettingPermissionViewModel) ViewModelProviders.of(this).get(F2fGoSettingPermissionViewModel.class);
        if (f2fGoSettingPermissionViewModel != null) {
            f2fGoSettingPermissionViewModel.Yk1(findViewById(R.id.h6b), this);
            f2fGoSettingPermissionViewModel.a.observe(this, new AObserverS259S0100000_29(this, 76));
        }
        if (!z2 && !zIsLocationEnabled) {
            new C1383170lzM(this, z).LIZIZ();
        }
        ActivityStack.addAppBackGroundListener(this.g);
        if (zIsLocationEnabled) {
            Y3();
        }
        if (!C1381760lx5.LIZIZ()) {
            return;
        }
        Futures.addCallback(((Face2FaceApi.RealApi) Face2FaceApi.LIZ.create(Face2FaceApi.RealApi.class)).getAdvertisementActivityInfo(), new FutureCallback<Face2FaceAdvertisementActivityInfo>() { // from class: X.0lRS
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable th) {
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo) {
                View view;
                Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo2 = face2FaceAdvertisementActivityInfo;
                if (face2FaceAdvertisementActivityInfo2 != null) {
                    C679360Qe3.LIZ = face2FaceAdvertisementActivityInfo2;
                    if (!this.LIZ.isFinishing() && !TextUtils.isEmpty(face2FaceAdvertisementActivityInfo2.LJJLIIIJLLLLLLLZ())) {
                        Face2FaceAddFriendActivity activity = this.LIZ;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        ((C2044607sv) ViewModelProviders.of(activity).get(C2044607sv.class)).a.postValue(Arrays.asList(face2FaceAdvertisementActivityInfo2.LJJLIIIJLLLLLLLZ()));
                    }
                    final C1377120lpb c1377120lpb3 = this.LIZ.a;
                    c1377120lpb3.getClass();
                    if (face2FaceAdvertisementActivityInfo2.LJJLJ() != null && c1377120lpb3.getView() != null) {
                        SmartImageView smartImageView = (SmartImageView) ViewCompat.requireViewById(c1377120lpb3.getView(), R.id._83_res_0x7f0a05ce);
                        TextView textView = (TextView) ViewCompat.requireViewById(c1377120lpb3.getView(), R.id._89_res_0x7f0a05d4);
                        TextView textView2 = (TextView) ViewCompat.requireViewById(c1377120lpb3.getView(), R.id._88_res_0x7f0a05d3);
                        final RelativeLayout relativeLayout = (RelativeLayout) ViewCompat.requireViewById(c1377120lpb3.getView(), R.id._85_res_0x7f0a05d0);
                        View viewRequireViewById = ViewCompat.requireViewById(c1377120lpb3.getView(), R.id._87_res_0x7f0a05d2);
                        C1362160lRT c1362160lRTLJJLJ = face2FaceAdvertisementActivityInfo2.LJJLJ();
                        if (c1362160lRTLJJLJ.LIZLLL() != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c1362160lRTLJJLJ.LIZLLL().getUri());
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                        textView.setText(c1362160lRTLJJLJ.LJFF());
                        textView2.setText(c1362160lRTLJJLJ.LIZJ());
                        if (c1362160lRTLJJLJ.LIZIZ() != null && c1362160lRTLJJLJ.LIZ() != null) {
                            c1377120lpb3.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1362160lRTLJJLJ.LIZIZ());
                            c1377120lpb3.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1362160lRTLJJLJ.LIZ());
                        }
                        c1377120lpb3.getView().setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c1377120lpb3.h, c1377120lpb3.j}));
                        ViewExtensionFunctionsKt.onDebounceClick(relativeLayout, new AObjectS197S0200000_29(c1377120lpb3, face2FaceAdvertisementActivityInfo2, 0));
                        View view2 = c1377120lpb3.getView();
                        if (view2 != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dhd);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._84_res_0x7f0a05cf);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                ViewExtensionFunctionsKt.onDebounceClick(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AObjectS197S0200000_29(c1377120lpb3, face2FaceAdvertisementActivityInfo2, 0));
                                ViewExtensionFunctionsKt.onDebounceClick(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new AObjectS320S0100000_29(relativeLayout, 4));
                                int iDip2Px = (int) UIUtils.dip2Px(c1377120lpb3.getContext(), 12.0f);
                                int i = -iDip2Px;
                                UIUtils.expandClickRegion(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, i, i, iDip2Px, iDip2Px);
                            } else {
                                C1212670hYM.LIZIZ("checkBtn or close is null!");
                            }
                        }
                        C1362160lRT c1362160lRTLJJLJ2 = face2FaceAdvertisementActivityInfo2.LJJLJ();
                        if (!SettingsManager.getInstance().getBooleanValue("f2f_activity_banner_blur_switch", true)) {
                            c1377120lpb3.uV(relativeLayout);
                        } else {
                            UrlStruct urlStructLIZLLL = c1362160lRTLJJLJ2.LIZLLL();
                            if (urlStructLIZLLL != null && !CollectionUtils.isEmpty(urlStructLIZLLL.getUrlList())) {
                                String str = urlStructLIZLLL.getUrlList().get(0);
                                if (!TextUtils.isEmpty(str)) {
                                    Lighten.load(str).loadBitmap(new ImageLoadListener() { // from class: X.091w
                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCanceled() {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onFailed(Throwable th) {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onProgress(float f) {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCompleted(Bitmap bitmap) {
                                            C1275970jCS.LIZ(bitmap);
                                            if (bitmap != null) {
                                                try {
                                                    Matrix matrix = new Matrix();
                                                    matrix.postScale(11.0f, 11.0f);
                                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
                                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                                                        int iDip2Px2 = (int) UIUtils.dip2Px(c1377120lpb3.getContext(), 375.0f);
                                                        int iDip2Px3 = (int) UIUtils.dip2Px(c1377120lpb3.getContext(), 120.0f);
                                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Math.max((bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() - iDip2Px2) / 2, 0), Math.max((bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() - iDip2Px3) / 2, 0), Math.min(iDip2Px2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth()), Math.min(iDip2Px3, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()));
                                                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 != null) {
                                                            c1377120lpb3.getContext();
                                                            Bitmap bitmapLIZIZ = C2293841Ejj.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, SettingsManager.getInstance().getIntValue("f2f_activity_banner_blur_setting", 100));
                                                            if (bitmapLIZIZ != null) {
                                                                relativeLayout.setBackground(new BitmapDrawable(c1377120lpb3.getResources(), bitmapLIZIZ));
                                                                c1377120lpb3.uV(relativeLayout);
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.Face2FaceAddFriendFragment$2", "com_ss_android_ugc_aweme_face2face_Face2FaceAddFriendFragment$2__onCompleted$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                                    CrashlyticsWrapper.log("set banner background exception!");
                                                }
                                            }
                                        }
                                    });
                                }
                            }
                        }
                        relativeLayout.setVisibility(0);
                        if (face2FaceAdvertisementActivityInfo2.LJJLIIIJLJLI() != null) {
                            String activityId = face2FaceAdvertisementActivityInfo2.LJJLIIIJLJLI();
                            Keva keva = C1381410lwW.LIZ;
                            Intrinsics.checkNotNullParameter(activityId, "activityId");
                            Keva keva2 = C1381410lwW.LIZ;
                            if (keva2.getBoolean(activityId, true)) {
                                String activityId2 = face2FaceAdvertisementActivityInfo2.LJJLIIIJLJLI();
                                Intrinsics.checkNotNullParameter(activityId2, "activityId");
                                keva2.storeBoolean(activityId2, false);
                                viewRequireViewById.setVisibility(0);
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "translationY", 0.0f, -20.0f);
                                objectAnimatorOfFloat.setDuration(300L);
                                objectAnimatorOfFloat.setRepeatCount(0);
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relativeLayout, "translationY", -20.0f, 0.0f);
                                objectAnimatorOfFloat2.setDuration(300L);
                                objectAnimatorOfFloat2.setRepeatCount(0);
                                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewRequireViewById, "alpha", 0.0f, 1.0f);
                                objectAnimatorOfFloat3.setDuration(300L);
                                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewRequireViewById, "alpha", 1.0f, 0.0f);
                                objectAnimatorOfFloat4.setDuration(300L);
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat3);
                                animatorSet.play(objectAnimatorOfFloat2).after(objectAnimatorOfFloat).after(800L);
                                animatorSet.play(objectAnimatorOfFloat4).after(objectAnimatorOfFloat2).after(3300L);
                                animatorSet.start();
                            }
                        }
                        ((ViewGroup.MarginLayoutParams) c1377120lpb3.k.getLayoutParams()).bottomMargin = (int) UIUtils.dip2Px(c1377120lpb3.getActivity(), 75.0f);
                        c1377120lpb3.getView().requestLayout();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "face_to_face");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("douyidou_activity_banner_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendFragment", "com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendFragment", "refreshView", "(Lcom/ss/android/ugc/aweme/face2face/event/Face2FaceAdvertisementActivityInfo;)V", "0");
                    }
                    if (c1377120lpb3.g != null && (view = c1377120lpb3.getView()) != null) {
                        TimonTransmit.android_view_View_post(view, new ARunnableS162S0200000_29(c1377120lpb3, view, 2));
                    }
                    C1361130lPo.LIZ(this.LIZ).e.onNext(face2FaceAdvertisementActivityInfo2);
                }
            }
        }, MainThreadExecutor.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable, java.util.Collection] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        ?? EmptyList;
        Object next;
        Face2FaceUser face2FaceUserLIZ;
        String uid;
        String uid2;
        User user;
        String str;
        Face2FaceResponse face2FaceResponse = (Face2FaceResponse) obj;
        if (face2FaceResponse != null) {
            Intrinsics.checkNotNullParameter(this, "activity");
            C1235940i9t c1235940i9t = (C1235940i9t) ViewModelProviders.of(this).get(C1235940i9t.class);
            List<Face2FaceNotice> list = face2FaceResponse.d;
            c1235940i9t.getClass();
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    Face2FaceNotice face2FaceNotice = (Face2FaceNotice) obj2;
                    Intrinsics.checkNotNullParameter(face2FaceNotice, "<this>");
                    if (face2FaceNotice.couponStatus == 0) {
                        arrayList2.add(obj2);
                    }
                }
                HashSet hashSet = new HashSet();
                EmptyList = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    Face2FaceInviteUser froInviteUser = ((Face2FaceNotice) next2).getFroInviteUser();
                    if (froInviteUser != null) {
                        str = froInviteUser.uId;
                    } else {
                        str = null;
                    }
                    if (hashSet.add(str)) {
                        EmptyList.add(next2);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!EmptyList.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(EmptyList, 10));
                Iterator it2 = EmptyList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(TuplesKt.to(it2.next(), Long.valueOf(jCurrentTimeMillis)));
                }
                arrayList.addAll(arrayList3);
            }
            List<Pair<Face2FaceNotice, Long>> list2 = c1235940i9t.a;
            if (list2 != null && !list2.isEmpty()) {
                synchronized (c1235940i9t.c) {
                    List<Pair<Face2FaceNotice, Long>> list3 = c1235940i9t.a;
                    if (list3 != null) {
                        list3.clear();
                    }
                }
            }
            c1235940i9t.a = arrayList;
            ((CopyOnWriteArrayList) c1235940i9t.b).addAll(arrayList);
            C690330Qvk c690330QvkYk1 = C690330Qvk.Yk1(this);
            ArrayList arrayList4 = new ArrayList();
            List<C1361530lQS> list4 = face2FaceResponse.b;
            if (list4 != null && list4.size() > 0) {
                arrayList4.addAll(face2FaceResponse.b);
            }
            List<C1361530lQS> list5 = face2FaceResponse.c;
            if ((list5 == null || list5.size() <= 0 || ((((ArrayList) this.f).size() != 0 || face2FaceResponse.b != null) && ((ArrayList) this.f).size() <= 0)) && face2FaceResponse.c == null) {
                if (face2FaceResponse.h) {
                    ((ArrayList) this.f).clear();
                } else if (((ArrayList) this.f).size() > 0) {
                    List<C1361530lQS> list6 = face2FaceResponse.b;
                    List<C1361530lQS> oldList = this.f;
                    Intrinsics.checkNotNullParameter(oldList, "oldList");
                    if (list6 != null && !list6.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it3 = ((ArrayList) oldList).iterator();
                        while (it3.hasNext()) {
                            Face2FaceUser face2FaceUserLIZ2 = ((C1361530lQS) it3.next()).LIZ();
                            if (face2FaceUserLIZ2 != null) {
                                arrayList5.add(face2FaceUserLIZ2);
                            }
                        }
                        Iterator it4 = arrayList5.iterator();
                        while (it4.hasNext()) {
                            Face2FaceUser face2FaceUser = (Face2FaceUser) it4.next();
                            Iterator it5 = list6.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    next = it5.next();
                                    Face2FaceUser face2FaceUserLIZ3 = ((C1361530lQS) next).LIZ();
                                    if (face2FaceUserLIZ3 != null && (user = face2FaceUserLIZ3.user) != null) {
                                        uid = user.getUid();
                                    } else {
                                        uid = null;
                                    }
                                    User user2 = face2FaceUser.user;
                                    if (user2 != null) {
                                        uid2 = user2.getUid();
                                    } else {
                                        uid2 = null;
                                    }
                                    if (Intrinsics.areEqual(uid, uid2)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C1361530lQS c1361530lQS = (C1361530lQS) next;
                            if (c1361530lQS != null && (face2FaceUserLIZ = c1361530lQS.LIZ()) != null) {
                                User user3 = face2FaceUserLIZ.user;
                                if (user3 != null) {
                                    int followStatus = user3.getFollowStatus();
                                    User user4 = face2FaceUser.user;
                                    if (user4 != null) {
                                        user4.setFollowStatus(followStatus);
                                    }
                                }
                                User user5 = face2FaceUserLIZ.user;
                                if (user5 != null) {
                                    int followerStatus = user5.getFollowerStatus();
                                    User user6 = face2FaceUser.user;
                                    if (user6 != null) {
                                        user6.setFollowerStatus(followerStatus);
                                    }
                                }
                                User user7 = face2FaceUserLIZ.user;
                                if (user7 != null) {
                                    int followerReqStatus = user7.getFollowerReqStatus();
                                    User user8 = face2FaceUser.user;
                                    if (user8 != null) {
                                        user8.setFollowerReqStatus(followerReqStatus);
                                    }
                                }
                                face2FaceUser.face2FaceInviteStatus = face2FaceUserLIZ.face2FaceInviteStatus;
                                String str2 = face2FaceUserLIZ.labelText;
                                if (str2 != null) {
                                    face2FaceUser.labelText = str2;
                                }
                                String str3 = face2FaceUserLIZ.userType24hDesc;
                                if (str3 != null) {
                                    face2FaceUser.userType24hDesc = str3;
                                }
                            }
                        }
                    }
                    arrayList4.addAll(oldList);
                }
            } else {
                arrayList4.addAll(face2FaceResponse.c);
                ((ArrayList) this.f).clear();
                ((ArrayList) this.f).addAll(face2FaceResponse.c);
            }
            C1381420lwX c1381420lwX = this.c;
            if (c1381420lwX != null) {
                if (((ArrayList) this.f).size() > 0) {
                    z = true;
                }
                c1381420lwX.q = z;
            }
            c690330QvkYk1.getClass();
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                c690330QvkYk1.a.setValue(arrayList4);
            } else {
                c690330QvkYk1.a.postValue(arrayList4);
            }
            C1377150lpe c1377150lpe = (C1377150lpe) ViewModelProviders.of(this).get(C1377150lpe.class);
            c1377150lpe.getClass();
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                c1377150lpe.b.setValue(face2FaceResponse);
            } else {
                c1377150lpe.b.postValue(face2FaceResponse);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
