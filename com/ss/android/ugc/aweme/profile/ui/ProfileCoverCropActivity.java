package com.ss.android.ugc.aweme.profile.ui;

import O.O;
import X.C029J;
import X.C029L;
import X.C08LW;
import X.C0L2T;
import X.C0L4L;
import X.C108Q;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19427610sp;
import X.C3101012a;
import X.C537270KvS;
import X.C537300KvV;
import X.C539880Kzf;
import X.C819590Vyk;
import X.InterfaceC537280KvT;
import X.RunnableC539890Kzg;
import Y.ACListenerS49S0100000_12;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePrimaryColorReplaceOpt;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.ProfileCoverCropActivityTwiceCheck;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;
import com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView;
import com.ss.android.ugc.aweme.profile.ui.widget.SwitchModeFrameLayout;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ProfileCoverCropActivity extends AmeSSActivity implements C108Q, InterfaceC537280KvT, WeakHandler.IHandler {
    public static final Mutex x = MutexKt.Mutex$default(false, 1, null);
    public View a;
    public SwitchModeFrameLayout b;
    public PinchImageView c;
    public PreviewBoxView d;
    public ImageView e;
    public View f;
    public SmartImageView g;
    public DmtTextView h;
    public DmtStatusView i;
    public Bitmap j;
    public Rect k;
    public boolean l;
    public C537270KvS o;
    public UserPresenter p;
    public int q;
    public int r;
    public float s;
    public RectF u;
    public ProfileCoverCropActivityTwiceCheck v;
    public C029J w;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC539890Kzg f11898m = new Runnable() { // from class: X.0Kzg
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            PreviewBoxView previewBoxView = this.a.d;
            if (previewBoxView != null) {
                previewBoxView.LIZIZ();
            }
        }
    };
    public boolean n = true;

    /* renamed from: t, reason: collision with root package name */
    public final C539880Kzf f11899t = new C08LW() { // from class: X.0Kzf
        @Override // X.C08LW, X.C08LV
        public void onInterceptTouchEvent(MotionEvent ev) {
            Rect visibleRect;
            Intrinsics.checkNotNullParameter(ev, "ev");
            if (ev.getAction() == 0) {
                PreviewBoxView previewBoxView = this.LIZ.d;
                if (previewBoxView != null) {
                    previewBoxView.LIZ();
                }
                ProfileCoverCropActivity profileCoverCropActivity = this.LIZ;
                if (profileCoverCropActivity.n) {
                    PreviewBoxView previewBoxView2 = profileCoverCropActivity.d;
                    if (previewBoxView2 != null) {
                        TimonTransmit.android_view_View_removeCallbacks(previewBoxView2, profileCoverCropActivity.f11898m);
                    }
                    this.LIZ.n = false;
                    return;
                }
                return;
            }
            if (ev.getAction() != 1) {
                return;
            }
            ProfileCoverCropActivity profileCoverCropActivity2 = this.LIZ;
            if (profileCoverCropActivity2.k == null) {
                PreviewBoxView previewBoxView3 = profileCoverCropActivity2.d;
                if (previewBoxView3 != null) {
                    visibleRect = previewBoxView3.getVisibleRect();
                } else {
                    visibleRect = null;
                }
                profileCoverCropActivity2.k = visibleRect;
            }
            PreviewBoxView previewBoxView4 = this.LIZ.d;
            if (previewBoxView4 == null) {
                return;
            }
            previewBoxView4.LIZIZ();
        }
    };

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.pro79", "com_ss_android_ugc_aweme_profile_ui_ProfileCoverCropActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.pro79", "com_ss_android_ugc_aweme_profile_ui_ProfileCoverCropActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
        C029J c029j = this.w;
        if (c029j != null) {
            c029j.LIZ("commit_user");
        }
        C029J c029j2 = this.w;
        if (c029j2 != null) {
            c029j2.LIZ("page_load");
        }
        C029J c029j3 = this.w;
        if (c029j3 != null) {
            c029j3.LIZIZ();
        }
    }

    @Override // X.InterfaceC537280KvT
    public final void LJJIJLIJ(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C029J c029j = this.w;
        if (c029j != null) {
            c029j.LIZ("upload_image");
        }
        C029J c029j2 = this.w;
        if (c029j2 != null) {
            c029j2.LIZ("page_load");
        }
        C029J c029j3 = this.w;
        if (c029j3 != null) {
            c029j3.LIZIZ();
        }
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        C819590Vyk.LJFF(this, e, R.string.__res_0x7f1170f9);
        CrashlyticsWrapper.logException(e);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            C819590Vyk.LJFF(this, (Throwable) obj, R.string.__res_0x7f1170f7);
        } else {
            if (!(obj instanceof User)) {
                return;
            }
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Object obj2 = msg.obj;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            Object obj3 = msg.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            iAccountUserServiceUserService.updateCurUser((User) obj2, ((User) obj3).getUpdateUserFrom());
            setResult(-1);
            finish();
        }
    }

    @Override // X.InterfaceC537280KvT
    public final void LJJIIZI(AvatarUri urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        C029J c029j = this.w;
        if (c029j != null) {
            c029j.LIZ("upload_image");
        }
        if (this.p == null) {
            DmtStatusView dmtStatusView = this.i;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
            DmtToast.makeNegativeToast(this, R.string.__res_0x7f1170f9).show();
            return;
        }
        C029J c029j2 = this.w;
        if (c029j2 != null) {
            c029j2.LIZJ("commit_user");
        }
        UserPresenter userPresenter = this.p;
        if (userPresenter != null) {
            userPresenter.updateCover(urlModel.getUri(), this.r);
        }
        urlModel.getUri();
        ProfileCoverCropActivityTwiceCheck profileCoverCropActivityTwiceCheck = this.v;
        if (profileCoverCropActivityTwiceCheck != null) {
            profileCoverCropActivityTwiceCheck.LIZIZ(urlModel);
        }
    }

    public final void onViewClicked(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PinchImageView pinchImageView = this.c;
        if (pinchImageView != null && pinchImageView.getPinchMode() == 0) {
            int id = view.getId();
            if (id == R.id.tv_cancel) {
                finish();
                return;
            }
            if (id != R.id.tv_confirm) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            Intrinsics.checkNotNullParameter(eventMapBuilderNewBuilder, "<this>");
            String strLIZLLL = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager().LIZLLL();
            if (strLIZLLL.length() > 0) {
                eventMapBuilderNewBuilder.appendParam("event_type", strLIZLLL);
            }
            int i = this.r;
            if (i == 2) {
                eventMapBuilderNewBuilder.appendParam("enter_method", "sys_album");
                eventMapBuilderNewBuilder.appendParam("enter_from", getIntent().getStringExtra("enter_from"));
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C0L4L.LIZ(eventMapBuilderNewBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_cover_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity", "com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity", "onViewClicked", "(Landroid/view/View;)V", "0");
            } else if (i == 1) {
                eventMapBuilderNewBuilder.appendParam("enter_method", "camera");
                eventMapBuilderNewBuilder.appendParam("enter_from", getIntent().getStringExtra("enter_from"));
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C0L4L.LIZ(eventMapBuilderNewBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_cover_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity", "com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity", "onViewClicked", "(Landroid/view/View;)V", "0");
            }
            DmtStatusView dmtStatusView = this.i;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
            C029J c029j = this.w;
            if (c029j != null) {
                c029j.LIZJ("page_load");
            }
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getMain().plus(new C537300KvV(CoroutineExceptionHandler.Key, this)), null, new ProfileCoverCropActivity$doUploadOpt$2(this, null), 2, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        int intExtra;
        Object objCreateFailure;
        int iIntValue;
        Bitmap bitmapFromSD;
        DmtTextView dmtTextView;
        PreviewBoxView previewBoxView;
        ImageView imageView;
        String stringExtra3;
        String stringExtra4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a13);
        new ProfileCoverCropActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        this.o = new C537270KvS();
        View viewFindViewById = findViewById(R.id.root_layout);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.ConstBGInverse));
        }
        Intent intent = getIntent();
        ViewGroup.LayoutParams layoutParams = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("cover_url");
        } else {
            stringExtra = null;
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra2 = intent2.getStringExtra("cover_uri");
        } else {
            stringExtra2 = null;
        }
        Intent intent3 = getIntent();
        if (intent3 != null) {
            intExtra = intent3.getIntExtra("cover_source", 0);
        } else {
            intExtra = 0;
        }
        this.r = intExtra;
        if (TextUtils.isEmpty(stringExtra) && TextUtils.isEmpty(stringExtra2)) {
            finish();
        } else {
            this.q = (int) (UIUtils.getScreenHeight(this) * 0.3f);
            try {
                objCreateFailure = Integer.valueOf(BitmapUtils.readPictureDegree(stringExtra));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.pro79", "inv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            try {
                bitmapFromSD = BitmapUtils.decodeBitmap(getContentResolver(), Uri.parse(stringExtra2), 1080, 1080);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.pro79", "lobit", "java/lang/Throwable", ProfileManager.VERSION);
                PandaLog.LIZIZ(FunctoolsKt.LIZIZ(this), O.C("decodeBitmap from uri error:", th2.getMessage()));
            }
            if (bitmapFromSD == null) {
                bitmapFromSD = BitmapUtils.getBitmapFromSD(stringExtra, 1080, 1080);
                if (bitmapFromSD == null) {
                    CrashlyticsWrapper.log(FunctoolsKt.LIZIZ(this), O.C("ProfileCoverCropActivity#loadBitmap failed, bitmap is null, path:", stringExtra));
                    finish();
                }
            }
            Bitmap bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapFromSD, iIntValue);
            this.j = bitmapRotateBitmap;
            PinchImageView pinchImageView = this.c;
            if (pinchImageView != null) {
                pinchImageView.setImageBitmap(bitmapRotateBitmap);
            }
            PinchImageView pinchImageView2 = this.c;
            if (pinchImageView2 != null) {
                pinchImageView2.setNeedScaleToMin(true);
            }
            boolean z = C3101012a.LIZ;
            if (!z && (imageView = this.e) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0850b0);
            }
            this.f.setVisibility(0);
            PreviewBoxView previewBoxView2 = this.d;
            if (previewBoxView2 != null) {
                previewBoxView2.setTopOffset(this.q);
            }
            if (z && (previewBoxView = this.d) != null) {
                previewBoxView.c = 0;
                previewBoxView.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E1E1E");
                previewBoxView.j = 0.8f;
            }
            PreviewBoxView previewBoxView3 = this.d;
            if (previewBoxView3 != null) {
                previewBoxView3.l = new C0L2T() { // from class: X.0Kzh
                    @Override // X.C0L2T
                    public final void LIZ() {
                        ImageView imageView2 = this.LIZ.e;
                        if (imageView2 != null) {
                            imageView2.setAlpha(0.0f);
                        }
                        View view = this.LIZ.f;
                        if (view != null) {
                            view.setAlpha(0.0f);
                        }
                    }

                    @Override // X.C0L2T
                    public final void LIZIZ(float f) {
                        boolean z2;
                        ProfileCoverCropActivity profileCoverCropActivity;
                        ImageView imageView2;
                        ViewGroup.LayoutParams layoutParams2;
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        ViewGroup.LayoutParams layoutParams3;
                        ViewGroup.MarginLayoutParams marginLayoutParams3;
                        Context context;
                        int iWidth;
                        int iLJIILIIL;
                        ProfileCoverCropActivity profileCoverCropActivity2 = this.LIZ;
                        if (profileCoverCropActivity2.s == 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            AppContextManager appContextManager = AppContextManager.INSTANCE;
                            int screenWidth = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
                            if (screenWidth * 2 <= UIUtils.getScreenHeight(appContextManager.getApplicationContext())) {
                                iLJIILIIL = C14HE.LJIILIIL(appContextManager.getApplicationContext());
                            } else {
                                iLJIILIIL = 0;
                            }
                            profileCoverCropActivity2.s = ((UIUtils.getScreenWidth(appContextManager.getApplicationContext()) / 3.0f) + (iLJIILIIL / 2.0f)) / screenWidth;
                        }
                        Context context2 = null;
                        if (!profileCoverCropActivity2.l && profileCoverCropActivity2.k != null && !C3101012a.LIZ) {
                            ImageView imageView3 = profileCoverCropActivity2.e;
                            if (imageView3 != null) {
                                layoutParams3 = imageView3.getLayoutParams();
                            } else {
                                layoutParams3 = null;
                            }
                            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                            } else {
                                marginLayoutParams3 = null;
                            }
                            PreviewBoxView previewBoxView4 = profileCoverCropActivity2.d;
                            if (previewBoxView4 != null) {
                                context = previewBoxView4.getContext();
                            } else {
                                context = null;
                            }
                            int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
                            float f2 = profileCoverCropActivity2.q;
                            Rect rect = profileCoverCropActivity2.k;
                            if (rect != null) {
                                iWidth = rect.width();
                            } else {
                                iWidth = 0;
                            }
                            float fDip2Px = (f2 + (iWidth * profileCoverCropActivity2.s)) - UIUtils.dip2Px(profileCoverCropActivity2, 16.0f);
                            Rect rect2 = profileCoverCropActivity2.k;
                            float fHeight = fDip2Px + ((rect2.height() - (rect2.width() * profileCoverCropActivity2.s)) / 2.0f);
                            if (marginLayoutParams3 != null) {
                                marginLayoutParams3.setMargins(iDip2Px, (int) fHeight, iDip2Px, 0);
                            }
                            ImageView imageView4 = profileCoverCropActivity2.e;
                            if (imageView4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, marginLayoutParams3);
                            }
                            ImageView imageView5 = profileCoverCropActivity2.e;
                            if (imageView5 != null) {
                                imageView5.requestLayout();
                            }
                            profileCoverCropActivity2.l = true;
                        }
                        if (profileCoverCropActivity2.k != null && !C3101012a.LIZ) {
                            View view = profileCoverCropActivity2.f;
                            if (view != null) {
                                layoutParams2 = view.getLayoutParams();
                            } else {
                                layoutParams2 = null;
                            }
                            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                            } else {
                                marginLayoutParams2 = null;
                            }
                            PreviewBoxView previewBoxView5 = profileCoverCropActivity2.d;
                            if (previewBoxView5 != null) {
                                context2 = previewBoxView5.getContext();
                            }
                            int iDip2Px2 = (int) UIUtils.dip2Px(context2, 16.0f);
                            if (marginLayoutParams2 != null) {
                                marginLayoutParams2.height = (int) ((r1.height() - (r1.width() * profileCoverCropActivity2.s)) / 2.0f);
                                marginLayoutParams2.setMargins(iDip2Px2, profileCoverCropActivity2.q, iDip2Px2, 0);
                            }
                            View view2 = profileCoverCropActivity2.f;
                            if (view2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
                            }
                            View view3 = profileCoverCropActivity2.f;
                            if (view3 != null) {
                                view3.requestLayout();
                            }
                            profileCoverCropActivity2.l = true;
                        }
                        if (!C3101012a.LIZ && (imageView2 = (profileCoverCropActivity = this.LIZ).e) != null && profileCoverCropActivity.f != null) {
                            imageView2.setAlpha(f);
                            View view4 = this.LIZ.f;
                            if (view4 != null) {
                                view4.setAlpha(f / 2.0f);
                            }
                        }
                    }
                };
            }
            SwitchModeFrameLayout switchModeFrameLayout = this.b;
            if (switchModeFrameLayout != null) {
                switchModeFrameLayout.setIntercepter(this.f11899t);
            }
            PreviewBoxView previewBoxView4 = this.d;
            if (previewBoxView4 != null) {
                previewBoxView4.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Kze
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        Rect visibleRect;
                        ProfileCoverCropActivity profileCoverCropActivity = this.a;
                        if (profileCoverCropActivity.k == null) {
                            PreviewBoxView previewBoxView5 = profileCoverCropActivity.d;
                            if (previewBoxView5 != null) {
                                visibleRect = previewBoxView5.getVisibleRect();
                            } else {
                                visibleRect = null;
                            }
                            profileCoverCropActivity.k = visibleRect;
                        }
                        ProfileCoverCropActivity profileCoverCropActivity2 = this.a;
                        PinchImageView pinchImageView3 = profileCoverCropActivity2.c;
                        if (pinchImageView3 != null) {
                            pinchImageView3.setDisplayWindowRect(profileCoverCropActivity2.k);
                        }
                    }
                });
            }
            DmtStatusView dmtStatusView = this.i;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
            }
            PreviewBoxView previewBoxView5 = this.d;
            if (previewBoxView5 != null) {
                TimonTransmit.android_view_View_postDelayed(previewBoxView5, this.f11898m, 1000L);
            }
            C19427610sp.LIZJ(this.g, "profile", "profile_icon_edit_bg_reset.png");
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f116e75);
            }
            SmartImageView smartImageView = this.g;
            if (smartImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS49S0100000_12(this, 50));
            }
            if (((Boolean) ProfilePrimaryColorReplaceOpt.LIZ.getValue()).booleanValue() && (dmtTextView = this.h) != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f0601fc));
            }
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Intent intent4 = getIntent();
        if (intent4 != null) {
            stringExtra3 = intent4.getStringExtra("enter_from");
        } else {
            stringExtra3 = null;
        }
        eventMapBuilder.appendParam("enter_from", stringExtra3);
        Intent intent5 = getIntent();
        if (intent5 != null) {
            stringExtra4 = intent5.getStringExtra("photo_from");
        } else {
            stringExtra4 = null;
        }
        eventMapBuilder.appendParam("enter_method", stringExtra4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_cover_edit_page", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity", "com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileCoverCropActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
        C537270KvS c537270KvS = this.o;
        if (c537270KvS != null) {
            c537270KvS.b = this;
        }
        UserPresenter userPresenter = new UserPresenter();
        this.p = userPresenter;
        userPresenter.bindView(this);
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(this);
        View view = this.a;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = statusBarHeight;
        }
        View view2 = this.a;
        if (view2 != null) {
            view2.requestLayout();
        }
        this.v = new ProfileCoverCropActivityTwiceCheck(this);
        this.w = C029L.LIZ(0, "profile_setting_cover_event", "profile_cover_crop_activity");
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String toast, boolean z) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (TextUtils.isEmpty(toast)) {
            return;
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), toast).show();
        if (z) {
            setResult(-1);
            finish();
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

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception e, int i) {
        UserPresenter userPresenter;
        Intrinsics.checkNotNullParameter(e, "e");
        if (isViewValid() && this.p != null) {
            if (!TwiceVerifyManager.LIZIZ().LIZ(this, e, new SingleObserver<String>() { // from class: X.0Kzi
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e2) {
                    Intrinsics.checkNotNullParameter(e2, "e");
                    UserPresenter userPresenter2 = this.a.p;
                    if (userPresenter2 != null) {
                        userPresenter2.showUpdateCoverToast(false, e2);
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(String s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    ProfileCoverCropActivityTwiceCheck profileCoverCropActivityTwiceCheck = this.a.v;
                    if (profileCoverCropActivityTwiceCheck != null) {
                        profileCoverCropActivityTwiceCheck.LIZ();
                    }
                }
            }) && (userPresenter = this.p) != null) {
                userPresenter.showUpdateCoverToast(false, e);
            }
            DmtStatusView dmtStatusView = this.i;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
        }
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User data, String toast, boolean z, int i2) {
        UserPresenter userPresenter;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        if (!isViewValid()) {
            return;
        }
        if (i == 0 && (userPresenter = this.p) != null) {
            userPresenter.showUpdateCoverToast(true, null);
        }
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ProfileCoverCropActivity_onUserInfoReviewResult");
        iAccountUserServiceUserService.queryUser(weakHandler, "ProfileCoverCropActivity_onUserUpdateSuccess");
    }
}
