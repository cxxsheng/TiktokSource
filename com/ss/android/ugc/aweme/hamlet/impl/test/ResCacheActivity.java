package com.ss.android.ugc.aweme.hamlet.impl.test;

import X.AbstractC19801112So;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19787312Ng;
import X.C19787612Nj;
import X.InterfaceC19787812Nl;
import Y.ACListenerS37S0300000_39;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS51S0200000_39;
import Y.ACListenerS76S0100000_39;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.test.ResCacheActivity;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.File;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ResCacheActivity extends AmeActivity {
    public ListView b;
    public final String a = "ResCacheActivity";
    public final ArrayList<C19787612Nj> c = new ArrayList<>();
    public final DecimalFormat d = new DecimalFormat("#.##");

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

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.tes.ResCacheActivity", "com_ss_android_ugc_aweme_hamlet_impl_test_ResCacheActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.tes.ResCacheActivity", "com_ss_android_ugc_aweme_hamlet_impl_test_ResCacheActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void initData() {
        ArrayList<C19787612Nj> arrayList = this.c;
        C19787612Nj c19787612Nj = new C19787612Nj();
        c19787612Nj.LIZ = " douyin apk";
        c19787612Nj.LIZIZ = "https://voffline.byted.org/download/tos/schedule/iOSPackageBackUp/job/douyin_release_host_plugin_integrate/297717370/app_local_test_v30.7.0_1d73da7-with-plugins_channel_7zip_aligned-signed.apk";
        c19787612Nj.LIZLLL = "apk";
        arrayList.add(c19787612Nj);
        ArrayList<C19787612Nj> arrayList2 = this.c;
        C19787612Nj c19787612Nj2 = new C19787612Nj();
        c19787612Nj2.LIZ = " douyin apk";
        c19787612Nj2.LIZIZ = "https://voffline.byted.org/download/tos/schedule/iOSPackageBackUp/job/douyin_release_host_plugin_integrate/297717370/app_local_test_v30.7.0_1d73da7-with-plugins_channel_7zip_aligned-signed.apk";
        c19787612Nj2.LIZLLL = "apk";
        arrayList2.add(c19787612Nj2);
        ArrayList<C19787612Nj> arrayList3 = this.c;
        C19787612Nj c19787612Nj3 = new C19787612Nj();
        c19787612Nj3.LIZ = "sar-71487558-0fo0-RD";
        c19787612Nj3.LIZIZ = "https://tosv.byted.org/obj/hamlet-ugc-boe/avt/5/sar-71487558-0fo0-RD.sar?time=0";
        c19787612Nj3.LIZLLL = "sar";
        arrayList3.add(c19787612Nj3);
        ArrayList<C19787612Nj> arrayList4 = this.c;
        C19787612Nj c19787612Nj4 = new C19787612Nj();
        c19787612Nj4.LIZ = "sar-71224969-d4eh-RD";
        c19787612Nj4.LIZIZ = "https://tosv.byted.org/obj/hamlet-ugc-boe/avt/5/sar-71224969-d4eh-RD.sar";
        c19787612Nj4.LIZLLL = "sar";
        arrayList4.add(c19787612Nj4);
        ArrayList<C19787612Nj> arrayList5 = this.c;
        C19787612Nj c19787612Nj5 = new C19787612Nj();
        c19787612Nj5.LIZ = "sc-test";
        c19787612Nj5.LIZIZ = "https://tosv.byted.org/obj/hamlet-douyin-scmcdn/test.apk";
        c19787612Nj5.LIZLLL = "apk";
        arrayList5.add(c19787612Nj5);
        Iterator<C19787612Nj> it = this.c.iterator();
        while (it.hasNext()) {
            C19787612Nj next = it.next();
            Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
            String url = next.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(url, "url");
            File fileLJ = HamletCacheManager.LJ(url, next.LIZLLL, null, HamletCacheManager.ResType.SAR);
            if (fileLJ.exists()) {
                next.LIZJ = fileLJ.getAbsolutePath();
                next.LJFF = 2;
                next.LJ = 100.0f;
            }
        }
    }

    public final void X3(Button button) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearAllCache(");
        sb.append(this.d.format(Float.valueOf(HamletCacheManager.LIZLLL() / 1048576)));
        sb.append("MB)");
        button.setText(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ResCacheActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1500);
        this.d.setRoundingMode(RoundingMode.HALF_UP);
        this.b = (ListView) findViewById(R.id.list);
        final C19787312Ng c19787312Ng = new C19787312Ng(this);
        initData();
        c19787312Ng.d = this.c;
        Lazy lazy = LogUtil.LIZ;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" list size:");
        sb.append(this.c.size());
        LogUtil.LIZ(str, StringBuilderCache.release(sb));
        ListView listView = this.b;
        if (listView != null) {
            listView.setAdapter((ListAdapter) c19787312Ng);
        }
        c19787312Ng.c = new InterfaceC19787812Nl() { // from class: X.12Ni
            @Override // X.InterfaceC19787812Nl
            public final void LIZ(final C19787612Nj c19787612Nj) {
                if (c19787612Nj.LJFF == 1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ, "downloading", 1));
                    return;
                }
                Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
                String url = c19787612Nj.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(url, "url");
                String str2 = c19787612Nj.LIZLLL;
                HamletCacheManager.ResType resType = HamletCacheManager.ResType.SAR;
                File fileLJ = HamletCacheManager.LJ(url, str2, null, resType);
                if (fileLJ.exists()) {
                    c19787612Nj.LJ = 100.0f;
                    c19787612Nj.LJFF = 2;
                    c19787612Nj.LIZJ = fileLJ.getAbsolutePath();
                    c19787312Ng.notifyDataSetChanged();
                    String url2 = c19787612Nj.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(url2, "url");
                    HamletCacheManager.LJIIJ("sar", url2, c19787612Nj.LIZLLL, null, resType);
                    C12TM.LIZIZ(null, c19787612Nj.LIZIZ, true);
                    return;
                }
                String url3 = c19787612Nj.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(url3, "url");
                String str3 = c19787612Nj.LIZLLL;
                final C19787312Ng c19787312Ng2 = c19787312Ng;
                final ResCacheActivity resCacheActivity = this.LIZ;
                C19793812Pt.LIZ(null, null, url3, null, str3, resType, new InterfaceC19793612Pr() { // from class: X.12Nh
                    @Override // X.InterfaceC19793612Pr
                    public final void onCanceled(DownloadInfo downloadInfo) {
                    }

                    @Override // X.InterfaceC19793612Pr
                    public final void onPause(DownloadInfo downloadInfo) {
                    }

                    @Override // X.InterfaceC19793612Pr
                    public final void onPrepare(DownloadInfo downloadInfo) {
                    }

                    @Override // X.InterfaceC19793612Pr
                    public final void onStart(DownloadInfo downloadInfo) {
                    }

                    @Override // X.InterfaceC19793612Pr
                    public final void onFailed(BaseException baseException) {
                        String message;
                        C19787612Nj c19787612Nj2 = c19787612Nj;
                        c19787612Nj2.LJFF = 3;
                        c19787612Nj2.LIZJ = c19787612Nj2.LIZIZ;
                        c19787312Ng2.notifyDataSetChanged();
                        Lazy lazy2 = LogUtil.LIZ;
                        String str4 = resCacheActivity.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(c19787612Nj.LIZ);
                        sb2.append("]onFailed:");
                        if (baseException != null) {
                            message = baseException.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        LogUtil.LIZ(str4, StringBuilderCache.release(sb2));
                    }

                    @Override // X.InterfaceC19793612Pr
                    public final void onProgress(float f) {
                        C19787612Nj c19787612Nj2 = c19787612Nj;
                        c19787612Nj2.LJ = f;
                        c19787612Nj2.LJFF = 1;
                        c19787312Ng2.notifyDataSetChanged();
                        Lazy lazy2 = LogUtil.LIZ;
                        String str4 = resCacheActivity.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(c19787612Nj.LIZ);
                        sb2.append("]onProgress:");
                        sb2.append(f);
                        LogUtil.LIZ(str4, StringBuilderCache.release(sb2));
                    }

                    @Override // X.InterfaceC19793612Pr
                    public final void onSuccess(String localPath) {
                        Intrinsics.checkNotNullParameter(localPath, "localPath");
                        C19787612Nj c19787612Nj2 = c19787612Nj;
                        c19787612Nj2.LJFF = 2;
                        c19787612Nj2.LIZJ = localPath;
                        c19787612Nj2.LJ = 100.0f;
                        c19787312Ng2.notifyDataSetChanged();
                        Lazy lazy2 = LogUtil.LIZ;
                        String str4 = resCacheActivity.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(c19787612Nj.LIZ);
                        sb2.append("]onSuccess:");
                        sb2.append(localPath);
                        LogUtil.LIZ(str4, StringBuilderCache.release(sb2));
                        Button button = (Button) resCacheActivity.findViewById(R.id.cfx);
                        ResCacheActivity resCacheActivity2 = resCacheActivity;
                        Intrinsics.checkNotNull(button);
                        resCacheActivity2.X3(button);
                    }
                }, false, false, 384);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.bj8), new ACListenerS40S0100000_2(this, 2298));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cfy), new ACListenerS51S0200000_39(this, c19787312Ng, 13));
        Button button = (Button) findViewById(R.id.cfx);
        Intrinsics.checkNotNull(button);
        X3(button);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS37S0300000_39(this, button, c19787312Ng, 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.coe), new ACListenerS76S0100000_39(this, 19));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ResCacheActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
