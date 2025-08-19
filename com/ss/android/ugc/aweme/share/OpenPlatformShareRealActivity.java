package com.ss.android.ugc.aweme.share;

import X.C0LEE;
import X.C0LFF;
import X.C0LGZ;
import X.C0LH3;
import X.C0LHO;
import X.C535900KtF;
import X.C544260LGb;
import X.C544440LGt;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.model.Share$Request;
import com.ss.android.ugc.aweme.openplatform.settings.ShareConfigBean;
import com.ss.android.ugc.aweme.openplatform.share.ShareCheck;
import com.ss.android.ugc.aweme.openplatform.share.ShareRespHelper;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class OpenPlatformShareRealActivity extends AmeSSActivity {
    public Dialog d;
    public boolean f;
    public final Lazy g;
    public Long h;
    public final Lazy i;
    public SharePipeline j;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 304));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 300));
    public String c = "publish";
    public final CompositeDisposable e = new CompositeDisposable();

    public final C0LFF getShareData() {
        return (C0LFF) this.i.getValue();
    }

    public final long getShareLaunchTime() {
        return ((Number) this.g.getValue()).longValue();
    }

    public final DmtStatusView getStatusView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtStatusView) value;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (!this.e.isDisposed()) {
            C535900KtF.LJ("SHARE_SystemShareActivity", "finish compositeDisposable.isDisposed=false");
            this.e.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        if (!this.e.isDisposed()) {
            this.e.dispose();
        }
        this.j = null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.ope75", "com_ss_android_ugc_aweme_share_OpenPlatformShareRealActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("icon_type", this.c);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("system_share_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity", "com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity", "onStart", "()V", "0");
    }

    public OpenPlatformShareRealActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(899));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 303));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C535900KtF.LIZ("SHARE_SystemShareActivity", "onBackPressed");
        ShareConfigBean shareConfigBean = C0LEE.LIZ;
        int iLIZIZ = getShareData().LIZIZ();
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean2 = C0LEE.LIZ;
        ShareConfigBean shareConfigBean3 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean2);
        if (shareConfigBean3 != null) {
            shareConfigBean2 = shareConfigBean3;
        }
        if (iLIZIZ != 4096) {
            if (iLIZIZ != 8192) {
                if (iLIZIZ == 12288 && shareConfigBean2.getBackConfig().LIZ() != 1) {
                    return;
                }
            } else if (shareConfigBean2.getBackConfig().LIZJ() != 1) {
                return;
            }
        } else if (shareConfigBean2.getBackConfig().LIZLLL() != 1) {
            return;
        }
        SharePipeline sharePipeline = this.j;
        if (sharePipeline != null) {
            sharePipeline.LJ(this, getShareData());
        }
        getShareData().LJIIIIZZ().LIZJ(getShareData());
    }

    public void Y3() {
        long jCurrentTimeMillis;
        String str;
        C0LFF shareData = getShareData();
        ALog.i("launch_log", "run: OpenPlatformShareRealActivity");
        String str2 = shareData.LJ;
        if (str2 != null && str2.length() != 0) {
            List<String> list = Utils.LIZ;
            Utils.LJIIJJI(this, shareData.LJ, "aweme://openplatform/share", "click_open_share");
            Share$Request share$RequestLIZ = C544440LGt.LIZ(getIntent().getExtras());
            if (share$RequestLIZ != null) {
                String str3 = shareData.LJ;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                if (share$RequestLIZ.sdkLaunchTime == 0) {
                    jCurrentTimeMillis = 0;
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis() - share$RequestLIZ.sdkLaunchTime;
                }
                String callerVersion = share$RequestLIZ.getCallerVersion();
                if (callerVersion != null) {
                    str4 = callerVersion;
                }
                if (C0LHO.LIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                C0LHO.LIZLLL(jCurrentTimeMillis, str3, "share_to_tools", str4, str);
            }
        }
        C0LGZ c0lgz = new C0LGZ() { // from class: X.0LGr
            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJII(C0LFF shareData2) {
                Intrinsics.checkNotNullParameter(shareData2, "shareData");
                this.LIZ.finish();
            }

            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJIIIIZZ(C0LFF shareData2) {
                Intrinsics.checkNotNullParameter(shareData2, "shareData");
                this.LIZ.X3(shareData2);
            }

            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJ(Activity activity, OpenShareResult result) {
                boolean z;
                Intrinsics.checkNotNullParameter(result, "result");
                int shareMobType = result.LIZLLL.getShareMobType() & 61440;
                ShareRespHelper shareRespHelper = new ShareRespHelper(activity);
                if (shareMobType == 8192 && !Intrinsics.areEqual(result.LJFF, Boolean.TRUE)) {
                    z = true;
                } else {
                    z = false;
                }
                shareRespHelper.LIZIZ(result, z);
                try {
                    this.LIZ.finish();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.OpenPlatformShareRealActivity$shareToTools$callback$1", "onShareResult", "java/lang/Exception", ProfileManager.VERSION);
                    C535900KtF.LIZLLL("SHARE_SystemShareActivity", e);
                }
            }
        };
        SharePipeline sharePipeline = new SharePipeline();
        sharePipeline.LIZLLL(new C544260LGb());
        sharePipeline.LIZLLL(new C0LH3());
        sharePipeline.LIZLLL(c0lgz);
        this.e.add(sharePipeline.LJIIJJI(this, getShareData(), true, null));
        this.j = sharePipeline;
    }

    public void X3(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        getStatusView().showLoading();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onNewIntent(intent);
        setIntent(intent);
        if (!this.f && !AccountProxyService.userService().isLogin()) {
            List<String> list = ShareCheck.LIZ;
            this.d = ShareCheck.LIZ(this, this.d, new ALambdaS843S0100000_12(this, 302));
        }
        this.f = false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z;
        String str;
        String host;
        String host2;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (PreinstallUtils.LIZIZ(this)) {
            super.onCreate(bundle);
            PreinstallUtils.LIZJ(this);
            finish();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            return;
        }
        super.onCreate(bundle);
        this.h = Long.valueOf(System.currentTimeMillis());
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2748);
        C535900KtF.LJ("SHARE_SystemShareActivity", "onCreate");
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        List<String> list = ShareCheck.LIZ;
        Intent intent = getIntent();
        if (intent != null) {
            if (TextUtils.equals(intent.getAction(), "android.intent.action.SEND")) {
                Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
                if (uri == null) {
                    uri = null;
                }
                List<String> list2 = ShareCheck.LIZ;
                if (uri != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                if (CollectionsKt___CollectionsKt.contains(list2, host)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invalidChannel=");
                    if (uri != null) {
                        host2 = uri.getHost();
                    } else {
                        host2 = null;
                    }
                    sb.append(host2);
                    C535900KtF.LIZ("SHARE_ShareCheck", StringBuilderCache.release(sb));
                }
            }
            List<String> list3 = Utils.LIZ;
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            if (getIntent().getIntExtra("_aweme_open_sdk_params_share_to_type", 0) == 1) {
                str = UGCMonitor.TYPE_REPOST;
            } else {
                str = "shoot";
            }
            String stringExtra = getIntent().getStringExtra("_aweme_open_sdk_params_client_key");
            if (stringExtra == null) {
                stringExtra = "";
            }
            Utils.LIZ(intent2, str, stringExtra);
            this.d = ShareCheck.LIZ(this, this.d, new ALambdaS843S0100000_12(this, 301));
            return;
        }
        C535900KtF.LIZJ("SHARE_SystemShareActivity", "invalid channel", null);
        finish();
    }
}
