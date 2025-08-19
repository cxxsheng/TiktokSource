package com.ss.android.ugc.aweme.im.filescan;

import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS533S0100000_4;
import Y.ACListenerS540S0100000_12;
import android.app.Dialog;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bd.im.model.IReaderViewProxy;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.exview.ExTextView;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FileDownloadAndScanActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int u = 0;
    public FileDownloadAndScanViewModel e;
    public IReaderViewProxy j;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<Dialog> f10589t;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 141));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 137));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 138));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 134));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 132));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 135));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10588m = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 139));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 140));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 133));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 131));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 128));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 136));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "FileDownloadAndScanActivity";
    }

    public final ExTextView Z3() {
        return (ExTextView) this.q.getValue();
    }

    public final ExTextView a4() {
        return (ExTextView) this.r.getValue();
    }

    public final DmtTextView c4() {
        return (DmtTextView) this.n.getValue();
    }

    public final ImTextTitleBar d4() {
        return (ImTextTitleBar) this.f.getValue();
    }

    public final FileDownloadAndScanViewModel h4() {
        FileDownloadAndScanViewModel fileDownloadAndScanViewModel = this.e;
        if (fileDownloadAndScanViewModel != null) {
            return fileDownloadAndScanViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (j4()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        IReaderViewProxy iReaderViewProxy = this.j;
        if (iReaderViewProxy != null) {
            this.j = null;
            iReaderViewProxy.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
        reset();
        View rightIconView = d4().getRightIconView();
        if (rightIconView != null) {
            rightIconView.setVisibility(0);
        }
        a4().setVisibility(0);
        a4().setText(R.string.__res_0x7f1145ec);
        ((View) this.o.getValue()).setVisibility(0);
    }

    public final void Y3() {
        reset();
        d4().y.setVisibility(0);
        View rightIconView = d4().getRightIconView();
        if (rightIconView != null) {
            rightIconView.setVisibility(0);
        }
        ((View) this.g.getValue()).setVisibility(0);
        ((View) this.i.getValue()).setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (this.e != null) {
            FileDownloadAndScanViewModel fileDownloadAndScanViewModelH4 = h4();
            if (fileDownloadAndScanViewModelH4.e != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancel taskId=");
                sb.append(fileDownloadAndScanViewModelH4.e);
                IMLog.i(StringBuilderCache.release(sb));
                PlatformAbility.LIZIZ.getDownload().cancel(fileDownloadAndScanViewModelH4.e);
                fileDownloadAndScanViewModelH4.e = 0;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.fil45.FileDownloadAndScanActivity", "com_ss_android_ugc_aweme_im_filescan_FileDownloadAndScanActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.fil45.FileDownloadAndScanActivity", "com_ss_android_ugc_aweme_im_filescan_FileDownloadAndScanActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final boolean j4() {
        Dialog dialog;
        Integer value = h4().f.getValue();
        if (value != null && value.intValue() == 2) {
            WeakReference<Dialog> weakReference = this.f10589t;
            if (weakReference != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
                return true;
            }
            h4().bl1();
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
            duxAlertDialogBuilder.title(R.string.__res_0x7f113e7a);
            duxAlertDialogBuilder.message(R.string.__res_0x7f113e77);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f113e78, new ACListenerS540S0100000_12(this, 10), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f113e79, new ACListenerS533S0100000_4(this, 5), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            this.f10589t = new WeakReference<>(duxAlertDialogBuild);
            return true;
        }
        finish();
        return false;
    }

    public final void reset() {
        d4().y.setVisibility(8);
        View rightIconView = d4().getRightIconView();
        if (rightIconView != null) {
            rightIconView.setVisibility(8);
        }
        ((View) this.f10588m.getValue()).setVisibility(8);
        c4().setVisibility(8);
        ((View) this.o.getValue()).setVisibility(8);
        ((View) this.p.getValue()).setVisibility(8);
        Z3().setVisibility(8);
        a4().setVisibility(8);
        ((View) this.g.getValue()).setVisibility(8);
        ((View) this.i.getValue()).setVisibility(0);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e0  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.filescan.FileDownloadAndScanActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
