package com.ss.android.ugc.aweme.material.ui.videocut;

import X.C01VX;
import X.C1119810f8a;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1324910kTO;
import X.C1324940kTR;
import X.C1325190kTq;
import X.C1325430kUE;
import X.C1325610kUW;
import X.C1675980tbd;
import X.C20078413aV;
import X.C897603Vz;
import X.InterfaceC20056613Sv;
import X.InterfaceC20091213cZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.VideoCutPageSettingData;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.net.URLEncoder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.RandomKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class VideoCutDetailPageActivity extends AmeSSActivity {
    public String a;
    public String b;
    public String c;

    /* renamed from: t, reason: collision with root package name */
    public C20078413aV f11195t;
    public C1325190kTq w;
    public boolean x;
    public boolean y;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 389));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 401));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 404));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 392));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 403));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 402));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 399));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 398));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 390));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11194m = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 393));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 391));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 397));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 396));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 400));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 394));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 395));
    public final C1324940kTR u = new InterfaceC20091213cZ() { // from class: X.0kTR
        @Override // X.InterfaceC20091213cZ
        public final /* synthetic */ Surface getSurface() {
            return null;
        }

        @Override // X.InterfaceC20091213cZ
        public final /* synthetic */ boolean isUseTextureViewDirectly() {
            return false;
        }

        @Override // X.InterfaceC20091213cZ
        public final /* synthetic */ boolean useForSharePlayer() {
            return false;
        }

        @Override // X.InterfaceC20091213cZ
        public final FrameLayout getPlayViewContainer() {
            return (FrameLayout) this.a.l.getValue();
        }
    };
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 405));
    public boolean z = true;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivityInOutAnimation() {
        return true;
    }

    public final boolean a4() {
        return ToolUtils.isInstalledApp(this, "com.lemon.lv");
    }

    public final boolean Z3() {
        boolean z;
        String str = this.a;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final DmtStatusView c4() {
        return (DmtStatusView) this.o.getValue();
    }

    public final DmtTextView d4() {
        return (DmtTextView) this.q.getValue();
    }

    public final DmtTextView h4() {
        return (DmtTextView) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C20078413aV c20078413aV = this.f11195t;
        if (c20078413aV != null) {
            c20078413aV.pause();
        }
    }

    public final void n4() {
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS912S0100000_28(this, 198));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C20078413aV c20078413aV = this.f11195t;
        if (c20078413aV != null) {
            c20078413aV.stop();
            c20078413aV.release();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C20078413aV c20078413aV = this.f11195t;
        if (c20078413aV != null) {
            c20078413aV.resume();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final String Y3() {
        String string;
        if (!a4()) {
            Resources resources = getResources();
            if (resources == null || (string = resources.getString(R.string.__res_0x7f112db4)) == null) {
                return "";
            }
            return string;
        }
        if (j4(this.w)) {
            return "一键剪同款";
        }
        return "去剪映学做同款";
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.vid45.vid246", "com_ss_android_ugc_aweme_material_ui_videocut_VideoCutDetailPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mat.ui.vid45.vid246", "com_ss_android_ugc_aweme_material_ui_videocut_VideoCutDetailPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void r4() {
        String string;
        C1325190kTq c1325190kTq;
        Video videoLJIL;
        VideoUrlModel playAddr;
        String uri;
        C1325190kTq c1325190kTq2;
        Video videoLJIL2;
        VideoUrlModel playAddr2;
        List<String> urlList;
        C1325190kTq c1325190kTq3 = this.w;
        if (c1325190kTq3 != null && (string = Long.valueOf(c1325190kTq3.LJIIIZ()).toString()) != null && (c1325190kTq = this.w) != null && (videoLJIL = c1325190kTq.LJIL()) != null && (playAddr = videoLJIL.getPlayAddr()) != null && (uri = playAddr.getUri()) != null && (c1325190kTq2 = this.w) != null && (videoLJIL2 = c1325190kTq2.LJIL()) != null && (playAddr2 = videoLJIL2.getPlayAddr()) != null && (urlList = playAddr2.getUrlList()) != null) {
            C1325430kUE c1325430kUE = new C1325430kUE(string, CollectionsKt__CollectionsKt.mutableListOf(new C1119810f8a(string, uri, urlList)), "video_cut_detail");
            C20078413aV c20078413aV = this.f11195t;
            if (c20078413aV != null) {
                c20078413aV.LIZ(c1325430kUE);
            }
        }
    }

    public final void initData() {
        List list;
        String[] ids;
        DmtStatusView dmtStatusViewC4 = c4();
        if (dmtStatusViewC4 != null) {
            dmtStatusViewC4.showLoading();
        }
        if (!NetworkUtils.isNetworkAvailable(this)) {
            DmtStatusView dmtStatusViewC42 = c4();
            if (dmtStatusViewC42 != null) {
                dmtStatusViewC42.showError();
                return;
            }
            return;
        }
        if (!a4()) {
            ((VideoCutDetailPageViewModel) this.v.getValue()).al1();
        } else {
            this.y = true;
        }
        if (Z3()) {
            String str = this.a;
            if (str != null) {
                ((VideoCutDetailPageViewModel) this.v.getValue()).bl1(CollectionsKt__CollectionsJVMKt.listOf(new C897603Vz(Long.parseLong(str), 1)));
                return;
            }
            return;
        }
        VideoCutDetailPageViewModel videoCutDetailPageViewModel = (VideoCutDetailPageViewModel) this.v.getValue();
        videoCutDetailPageViewModel.getClass();
        VideoCutPageSettingData videoCutPageSettingDataLIZ = C1324910kTO.LIZ();
        if (videoCutPageSettingDataLIZ == null || (ids = videoCutPageSettingDataLIZ.getIds()) == null || (list = ArraysKt___ArraysKt.toList(ids)) == null) {
            list = ArraysKt___ArraysKt.toList(C1324910kTO.LIZ);
        }
        videoCutDetailPageViewModel.bl1(CollectionsKt__CollectionsJVMKt.listOf(new C897603Vz(Long.parseLong((String) list.get(RandomKt.Random(System.currentTimeMillis()).nextInt(0, list.size()))), 1)));
    }

    public static boolean j4(C1325190kTq c1325190kTq) {
        if (c1325190kTq != null && c1325190kTq.LJIIJ() == 1) {
            return true;
        }
        return false;
    }

    public final void k4(String str) {
        l4("app_info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://webview/?url=");
        sb.append(URLEncoder.encode(str, "UTF-8"));
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, StringBuilderCache.release(sb));
        smartRouteBuildRoute.withParam("show_load_dialog", true);
        smartRouteBuildRoute.withParam("hide_nav_bar", false);
        smartRouteBuildRoute.withParam("use_webview_title", true);
        smartRouteBuildRoute.open();
    }

    public final void l4(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        X3(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_transfer_start_create", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageActivity", "com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageActivity", "mobClickTransferStartCreate", "(Ljava/lang/String;)V", "0");
    }

    public final void o4(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        X3(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("status", str);
        eventMapBuilderNewBuilder.appendParam("template_method", "anchor");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_transfer_install_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageActivity", "com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageActivity", "mobShowTransferInstallStatus", "(Ljava/lang/String;)V", "0");
    }

    public final void q4(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        X3(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_transfer_video_material", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageActivity", "com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageActivity", "mobShowTransferVideoMaterial", "(Ljava/lang/String;)V", "0");
    }

    public final void X3(EventMapBuilder eventMapBuilder) {
        String uid;
        User userLIZ;
        eventMapBuilder.appendParam("app_name", "lv");
        eventMapBuilder.appendParam("is_install_lv", a4() ? 1 : 0);
        eventMapBuilder.appendParam("video_type_id", !j4(this.w) ? 1 : 0);
        eventMapBuilder.appendParam("template_id", this.a);
        C1325190kTq c1325190kTq = this.w;
        if (c1325190kTq != null && (userLIZ = c1325190kTq.LIZ()) != null) {
            uid = userLIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("author_id", uid);
        eventMapBuilder.appendParam("group_id", this.b);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String topicId;
        String name = VideoCutDetailPageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0fe8);
        Intent intent = getIntent();
        int i = 0;
        if (intent != null) {
            this.a = intent.getStringExtra("template_id");
            String stringExtra = intent.getStringExtra("topic_id");
            this.c = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                VideoCutPageSettingData videoCutPageSettingDataLIZ = C1324910kTO.LIZ();
                if (videoCutPageSettingDataLIZ == null || (topicId = videoCutPageSettingDataLIZ.getTopicId()) == null) {
                    topicId = "6904959288876322056";
                }
                this.c = topicId;
            }
            String str = this.a;
            if (str == null || str.length() == 0) {
                this.a = this.c;
            }
            this.b = intent.getStringExtra("aweme_item_id");
        }
        DmtTextView dmtTextViewH4 = h4();
        if (dmtTextViewH4 != null) {
            if (a4()) {
                i = 8;
            }
            dmtTextViewH4.setVisibility(i);
        }
        ImageView imageView = (ImageView) this.f11194m.getValue();
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        Resources resources = getResources();
        if (resources == null || (string = resources.getString(R.string.__res_0x7f112edb)) == null) {
            string = "";
        }
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, "×", 0, false, 6, (Object) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060097)), iIndexOf$default, iIndexOf$default + 1, 33);
        TextView textView = (TextView) this.e.getValue();
        if (textView != null) {
            textView.setText(spannableString);
        }
        InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
        interfaceC20056613SvLIZ.init(this, new SimKitConfigImpl());
        interfaceC20056613SvLIZ.createSimKit().getClass();
        C20078413aV c20078413aV = new C20078413aV(new C1675980tbd());
        this.f11195t = c20078413aV;
        c20078413aV.LIZLLL(this.u);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3111));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusViewC4 = c4();
        if (dmtStatusViewC4 != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            dmtStatusViewC4.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusViewC42 = c4();
        if (dmtStatusViewC42 != null) {
            dmtStatusViewC42.setForceDarkTheme(Boolean.TRUE);
        }
        View view = (View) this.d.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 780));
        }
        SmartImageView smartImageView = (SmartImageView) this.g.getValue();
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS18S0200000_4(smartImageView, this, 262));
        }
        C20078413aV c20078413aV2 = this.f11195t;
        if (c20078413aV2 != null) {
            c20078413aV2.LJIIIZ(new IPlayListener() { // from class: X.0kKN
                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBufferedPercent(String str2, long j, int i2) {
                    IPlayListener.CC.$default$onBufferedPercent(this, str2, j, i2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBufferedTimeMs(String str2, long j) {
                    IPlayListener.CC.$default$onBufferedTimeMs(this, str2, j);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBuffering(String str2, boolean z) {
                    IPlayListener.CC.$default$onBuffering(this, str2, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBuffering(boolean z) {
                    IPlayListener.CC.$default$onBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onCompleteLoaded(String str2, boolean z) {
                    IPlayListener.CC.$default$onCompleteLoaded(this, str2, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str2, boolean z) {
                    IPlayListener.CC.$default$onDecoderBuffering(this, str2, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onDecoderBuffering(boolean z) {
                    IPlayListener.CC.$default$onDecoderBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPausePlay(String str2) {
                    IPlayListener.CC.$default$onPausePlay(this, str2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayCompleted(String str2) {
                    IPlayListener.CC.$default$onPlayCompleted(this, str2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayCompleted(String str2, int i2) {
                    IPlayListener.CC.$default$onPlayCompleted(this, str2, i2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                    IPlayListener.CC.$default$onPlayFailed(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError) {
                    IPlayListener.CC.$default$onPlayFailed(this, str2, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayPrepare(String str2) {
                    IPlayListener.CC.$default$onPlayPrepare(this, str2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayProgressChange(float f) {
                    IPlayListener.CC.$default$onPlayProgressChange(this, f);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2) {
                    IPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayRelease(String str2) {
                    IPlayListener.CC.$default$onPlayRelease(this, str2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayStop(String str2) {
                    IPlayListener.CC.$default$onPlayStop(this, str2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject) {
                    IPlayListener.CC.$default$onPlayStop(this, str2, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str2, int i2, JSONObject jSONObject) {
                    IPlayListener.CC.$default$onPlayerInternalEvent(this, str2, i2, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
                public final /* synthetic */ void onPreRenderReady(String str2) {
                    OnPreRenderListener.CC.$default$onPreRenderReady(this, str2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPreparePlay(String str2) {
                    IPlayListener.CC.$default$onPreparePlay(this, str2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderFirstFrameFromResume(String str2) {
                    IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                    IPlayListener.CC.$default$onRenderReady(this, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onResumePlay(String str2) {
                    IPlayListener.CC.$default$onResumePlay(this, str2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                    IPlayListener.CC.$default$onRetryOnError(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError) {
                    IPlayListener.CC.$default$onRetryOnError(this, str2, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onSeekEnd(String str2, boolean z) {
                    IPlayListener.CC.$default$onSeekEnd(this, str2, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onSeekStart(String str2, int i2, float f) {
                    IPlayListener.CC.$default$onSeekStart(this, str2, i2, f);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str2, IResolution iResolution, int i2) {
                    IPlayListener.CC.$default$onVideoBitrateChanged(this, str2, iResolution, i2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str2, int i2, int i3) {
                    IPlayListener.CC.$default$onVideoSizeChanged(this, str2, i2, i3);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayCompletedFirstTime(String str2) {
                    this.a.q4("finish");
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayPause(String str2) {
                    ImageView imageView2 = (ImageView) this.a.f11194m.getValue();
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlaying(String str2) {
                    ImageView imageView2 = (ImageView) this.a.f11194m.getValue();
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    ImageView imageView3 = (ImageView) this.a.r.getValue();
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    this.a.q4("start");
                }
            });
        }
        View view2 = (View) this.l.getValue();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS65S0100000_28(this, 55));
        }
        View view3 = (View) this.p.getValue();
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS65S0100000_28(this, 56));
        }
        ((VideoCutDetailPageViewModel) this.v.getValue()).e.observe(this, new AObjectS165S0100000_28(this, 88));
        ((VideoCutDetailPageViewModel) this.v.getValue()).c.observe(this, new AObjectS165S0100000_28(this, 89));
        initData();
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onVideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent event) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoCutDownloadStatusChangeEvent, ");
        sb.append(event);
        CrashlyticsWrapper.log("VideoCutDetailPageActivity", StringBuilderCache.release(sb));
        int i = C1325610kUW.LIZ[event.LIZ.ordinal()];
        if (i != 1) {
            String string = null;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = (View) this.p.getValue();
                            if (view != null) {
                                view.setBackground(ContextCompat.getDrawable(this, R.drawable.__res_0x7f081d23));
                            }
                            DmtTextView dmtTextViewD4 = d4();
                            if (dmtTextViewD4 != null) {
                                dmtTextViewD4.setText(Y3());
                            }
                            ImageView imageView = (ImageView) this.s.getValue();
                            if (imageView != null) {
                                imageView.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        DmtTextView dmtTextViewH4 = h4();
                        if (dmtTextViewH4 != null) {
                            dmtTextViewH4.setVisibility(8);
                        }
                        DmtTextView dmtTextViewD42 = d4();
                        if (dmtTextViewD42 != null) {
                            dmtTextViewD42.setText(Y3());
                        }
                        ImageView imageView2 = (ImageView) this.s.getValue();
                        if (imageView2 == null) {
                            return;
                        }
                        imageView2.setVisibility(0);
                        return;
                    }
                    ProgressLinearLayout progressLinearLayout = (ProgressLinearLayout) this.p.getValue();
                    if (progressLinearLayout != null) {
                        progressLinearLayout.setProgress(100);
                    }
                    DmtTextView dmtTextViewD43 = d4();
                    if (dmtTextViewD43 != null) {
                        dmtTextViewD43.setText(Y3());
                    }
                    ImageView imageView3 = (ImageView) this.s.getValue();
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    o4("download_finish");
                    return;
                }
                ProgressLinearLayout progressLinearLayout2 = (ProgressLinearLayout) this.p.getValue();
                if (progressLinearLayout2 != null) {
                    progressLinearLayout2.setProgress(event.LIZJ);
                }
                DmtTextView dmtTextViewD44 = d4();
                if (dmtTextViewD44 != null) {
                    Resources resources = getResources();
                    if (resources != null) {
                        string = resources.getString(R.string.__res_0x7f112db3, Integer.valueOf(event.LIZJ));
                    }
                    dmtTextViewD44.setText(string);
                }
                ImageView imageView4 = (ImageView) this.s.getValue();
                if (imageView4 == null) {
                    return;
                }
                imageView4.setVisibility(8);
                return;
            }
            ProgressLinearLayout progressLinearLayout3 = (ProgressLinearLayout) this.p.getValue();
            if (progressLinearLayout3 != null) {
                progressLinearLayout3.setProgress(event.LIZJ);
            }
            DmtTextView dmtTextViewD45 = d4();
            if (dmtTextViewD45 != null) {
                Resources resources2 = getResources();
                if (resources2 != null) {
                    string = resources2.getString(R.string.__res_0x7f112db5, Integer.valueOf(event.LIZJ));
                }
                dmtTextViewD45.setText(string);
            }
            ImageView imageView5 = (ImageView) this.s.getValue();
            if (imageView5 == null) {
                return;
            }
            imageView5.setVisibility(8);
            return;
        }
        o4("download_start");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VideoCutDetailPageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
