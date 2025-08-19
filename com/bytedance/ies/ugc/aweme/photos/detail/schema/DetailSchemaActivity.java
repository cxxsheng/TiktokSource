package com.bytedance.ies.ugc.aweme.photos.detail.schema;

import X.C0G80;
import X.C1079290e5E;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1673290tXI;
import X.C1673320tXL;
import X.C2244551CmQ;
import X.C2258008mF;
import X.C2264671Ddm;
import X.C410340FwD;
import X.C819590Vyk;
import X.C846220X1l;
import X.InterfaceC1067450dm8;
import X.InterfaceC2264711Ddq;
import X.RunnableC1241504mg;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACallableS7S1000000_19;
import Y.AObjectS164S0100000_26;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.category.utils.NavigationBarHelper;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.consumption.ConsumptionIllegalArgumentException;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class DetailSchemaActivity extends AmeSSActivity implements InterfaceC2264711Ddq {
    public ImageView a;
    public DmtStatusView b;
    public ViewGroup c;
    public SlidesDetailParams d;
    public String e;
    public String f = "";
    public C2264671Ddm g;
    public RunnableC1241504mg h;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        RunnableC1241504mg runnableC1241504mg = this.h;
        if (runnableC1241504mg != null) {
            ThreadUtils.LIZ(runnableC1241504mg);
            this.h = null;
        }
    }

    @Override // X.InterfaceC2264711Ddq, X.C0XH9
    public final void showLoading() {
        DmtStatusView dmtStatusView = this.b;
        if (dmtStatusView != null && !dmtStatusView.isLoading()) {
            dmtStatusView.showLoading();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C2264671Ddm c2264671Ddm = this.g;
        if (c2264671Ddm != null) {
            c2264671Ddm.unBindView();
            c2264671Ddm.unBindModel();
        }
        RunnableC1241504mg runnableC1241504mg = this.h;
        if (runnableC1241504mg != null) {
            ThreadUtils.LIZ(runnableC1241504mg);
            this.h = null;
        }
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
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.sc.DetailSchemaActivity", "com_bytedance_ies_ugc_aweme_photos_detail_schema_DetailSchemaActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.ph.de.sc.DetailSchemaActivity", "com_bytedance_ies_ugc_aweme_photos_detail_schema_DetailSchemaActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("is_recreate", true);
    }

    @Override // X.InterfaceC2264711Ddq
    public final void onDetailFailed(Exception exc) {
        if (isFinishing()) {
            return;
        }
        C819590Vyk.LJFF(this, exc, R.string.__res_0x7f11540b);
        DmtStatusView dmtStatusView = this.b;
        if (dmtStatusView != null) {
            dmtStatusView.showError(false);
        }
        PerfServiceImpl.LIZ().getRoutePageReportHelper("detail", this).addDataFailedStage(this, 1, "dataFailed");
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.1CmQ, X.1Ddm] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = DetailSchemaActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (bundle != null && bundle.getBoolean("is_recreate")) {
            finish();
            return;
        }
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_right);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d27dd);
        ImageView imageView = (ImageView) findViewById(R.id.tbh);
        Bundle extras = null;
        if (imageView != null) {
            ViewExKt.LIZJ(StatusBarUtil.getStatusBarHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageView);
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0602a8));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4542));
        } else {
            imageView = null;
        }
        this.a = imageView;
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.tbj);
        this.b = dmtStatusView;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
            builderCreateDefaultBuilder.setErrorViewStatus(C2258008mF.LIZIZ(this, new ACListenerS43S0100000_6(this, 627)));
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        this.c = (ViewGroup) findViewById(R.id.tbi);
        StatusBarUtils.setTransparentSystemUI(this);
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
        NavigationBarHelper navigationBarHelperLIZ = C846220X1l.LIZ(this);
        navigationBarHelperLIZ.Zk1(new NavigationBarHelper.ColorInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060004)));
        navigationBarHelperLIZ.Yk1(this, new AObjectS164S0100000_26(this, 216));
        Intent intent = getIntent();
        if (intent != null) {
            extras = intent.getExtras();
        }
        Intrinsics.checkNotNullParameter(SlidesDetailParams.Companion, "<this>");
        SlidesDetailParamsProxy.Companion.getClass();
        SlidesDetailParams slidesDetailParams = new SlidesDetailParams();
        slidesDetailParams.bindData(extras);
        this.d = slidesDetailParams;
        if (extras != null) {
            this.e = extras.getString("back_to");
            String string = "";
            if (Intrinsics.areEqual("homepage_fresh", slidesDetailParams.getEventType())) {
                string = extras.getString("nearby_track_params", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            this.f = string;
        }
        C0G80<Aweme> c0g80 = new C0G80<Aweme>() { // from class: X.0FwD
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return !z;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... params) {
                String str;
                Intrinsics.checkNotNullParameter(params, "params");
                if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
                    return false;
                }
                Object obj = params[0];
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS7S1000000_19(str, 2), 0);
                return true;
            }
        };
        ?? r2 = new C2244551CmQ<C410340FwD, InterfaceC2264711Ddq>(slidesDetailParams.getEventType()) { // from class: X.1Ddm
            public final String a;

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                String aid;
                T t2;
                K k = this.mView;
                if (k != 0 && (t2 = this.mModel) != 0) {
                    ((InterfaceC2264711Ddq) k).onDetailSuccess((Aweme) t2.getData());
                }
                T t3 = this.mModel;
                if (t3 != 0) {
                    int iLIZIZ = C1699250uDA.LIZIZ((Aweme) t3.getData(), false);
                    if (iLIZIZ != 0) {
                        if (this.mModel.getData() != null && ((Aweme) this.mModel.getData()).getAid() != null) {
                            aid = ((Aweme) this.mModel.getData()).getAid();
                        } else {
                            aid = "";
                        }
                        Intrinsics.checkNotNull(aid);
                        C2178271A6s.LJ("aweme_detail_api_monitor", new ConsumptionIllegalArgumentException(iLIZIZ, aid), null, this.a, 0, null, null, 112);
                        return;
                    }
                    C2178271A6s.LJ("aweme_detail_api_monitor", null, null, this.a, 0, null, null, 112);
                }
            }

            {
                this.a = str;
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                K k = this.mView;
                if (k != 0) {
                    ((InterfaceC2264711Ddq) k).onDetailFailed(exc);
                }
                C2178271A6s.LJ("aweme_detail_api_monitor", exc, C2178271A6s.LIZ(exc), this.a, 0, null, null, 112);
            }
        };
        this.g = r2;
        r2.LJJ(this);
        r2.bindModel(c0g80);
        r2.sendRequest(slidesDetailParams.getAwemeId());
        showLoading();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.04mg, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.04mg, java.lang.Runnable] */
    @Override // X.InterfaceC2264711Ddq
    public final void onDetailSuccess(Aweme aweme) {
        Bundle bundle;
        Drawable drawable;
        AwemeStatus status;
        if (isFinishing()) {
            return;
        }
        final Bundle extras = null;
        if (aweme == null || (aweme.getStatus() != null && (status = aweme.getStatus()) != null && status.isDelete())) {
            DmtToast.makeNegativeToast(getApplicationContext(), R.string.__res_0x7f113041).show();
            RunnableC1241504mg runnableC1241504mg = this.h;
            if (runnableC1241504mg != null) {
                ThreadUtils.LIZ(runnableC1241504mg);
                this.h = null;
            }
            ?? r2 = new Runnable() { // from class: X.04mg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.isFinishing()) {
                        this.a.finish();
                    }
                }
            };
            this.h = r2;
            ThreadUtils.LIZJ(600L, r2);
            return;
        }
        if (aweme.filterDetail != null) {
            DmtStatusView dmtStatusView = this.b;
            if (dmtStatusView != null) {
                dmtStatusView.reset(false);
            }
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                ViewExtensionsKt.LJIIIIZZ(viewGroup);
            }
            ImageView imageView = this.a;
            if (imageView != null && (drawable = imageView.getDrawable()) != null) {
                DrawableCompat.setTint(drawable, -1);
            }
            StatusBarUtil.LJ(this, false);
            C846220X1l.LIZ(this).Zk1(new NavigationBarHelper.ColorInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextReverse), Boolean.FALSE));
            DetailFeedServiceImpl.LIZ().handleFilterAwemeInDetail(this.c, aweme);
            return;
        }
        if (aweme.isForwardAweme() && aweme.getForwardItem() == null) {
            DmtToast.makeNegativeToast(getApplicationContext(), R.string.__res_0x7f1132ff).show();
            RunnableC1241504mg runnableC1241504mg2 = this.h;
            if (runnableC1241504mg2 != null) {
                ThreadUtils.LIZ(runnableC1241504mg2);
                this.h = null;
            }
            ?? r22 = new Runnable() { // from class: X.04mg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.isFinishing()) {
                        this.a.finish();
                    }
                }
            };
            this.h = r22;
            ThreadUtils.LIZJ(600L, r22);
            return;
        }
        AwemeService.LJIJI().LLIIIZ(aweme);
        PerfServiceImpl.LIZ().getRoutePageReportHelper("detail", this).addDataArrivedStage(this);
        final SlidesDetailParams slidesDetailParams = this.d;
        if (slidesDetailParams != null) {
            if (C1079290e5E.LIZIZ.LIZIZ(aweme)) {
                String eventType = slidesDetailParams.getEventType();
                String str = "";
                if (eventType == null) {
                    eventType = "";
                }
                SlidesDetailParamsProxy.Companion.getClass();
                Bundle bundle2 = new Bundle();
                slidesDetailParams.updateToBundle(bundle2);
                SlidesDetailParamsProxy.Builder builder = new SlidesDetailParamsProxy.Builder(bundle2);
                builder.LJIILJJIL(3);
                Intent intent = getIntent();
                if (intent != null) {
                    extras = intent.getExtras();
                }
                builder.LJIILIIL(new InterfaceC1067450dm8(extras, slidesDetailParams) { // from class: X.0tVj
                    public final String a;
                    public final String b;

                    @Override // X.InterfaceC1067450dm8
                    public final ITrackContext mh() {
                        return null;
                    }

                    @Override // X.InterfaceC1067450dm8
                    public final InterfaceC1067450dm8 parentTrackNode() {
                        return null;
                    }

                    @Override // X.InterfaceC1067450dm8
                    public final InterfaceC1067450dm8 referrerTrackNode() {
                        return null;
                    }

                    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
                    public final void w9(C03B7 params) {
                        JSONObject jSONObjectLIZ;
                        Intrinsics.checkNotNullParameter(params, "params");
                        C1068800doJ.LIZJ(params, "is_l_push", this.a, "push");
                        if (this.b.length() > 0 && (jSONObjectLIZ = C1014680cP1.LIZ(this.b)) != null) {
                            Iterator<String> itKeys = jSONObjectLIZ.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Intrinsics.checkNotNull(next);
                                C1068800doJ.LIZJ(params, next, jSONObjectLIZ.optString(next), "default");
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(slidesDetailParams, "params");
                        String string = "";
                        this.b = "";
                        if (extras != null) {
                            this.a = extras.getString("is_l_push");
                            if (Intrinsics.areEqual("homepage_fresh", slidesDetailParams.getEventType())) {
                                string = extras.getString("nearby_track_params", "");
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                            this.b = string;
                        }
                    }
                });
                Bundle bundle3 = new Bundle();
                String str2 = this.e;
                if (str2 != null && (true ^ StringsKt__StringsKt.isBlank(str2))) {
                    bundle3.putString("back_to", str2);
                }
                bundle3.putString("nearby_track_params", this.f);
                builder.setOptExtraBundle(bundle3);
                String eventType2 = slidesDetailParams.getEventType();
                if (eventType2 != null) {
                    str = eventType2;
                }
                C1673290tXI.LIZ(builder, str);
                C1673320tXL.LIZ(new SlidesStartContext(this, aweme, eventType, builder));
            } else {
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(this);
                DetailFeedParam detailFeedParam = new DetailFeedParam();
                detailFeedParam.setAid(aweme.getAid());
                detailFeedParam.setEnterFrom(slidesDetailParams.getEventType());
                detailFeedParam.setFromAwemeType(aweme.getAwemeType());
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, CollectionsKt__CollectionsJVMKt.listOf(aweme));
                Intent intent2 = getIntent();
                if (intent2 != null && (bundle = intent2.getExtras()) != null) {
                    bundle.remove("back_to");
                } else {
                    bundle = new Bundle();
                }
                detailFeedRouterBuildRoute.withParam(bundle);
                detailFeedRouterBuildRoute.open();
            }
            finish();
            overridePendingTransition(0, 0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DetailSchemaActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
