package com.minigame.merge.miniapp.document;

import X.C0JHA;
import X.C0JV3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1781630wM2;
import X.C496360JRv;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS24S0200000_11;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.minigame.merge.miniapp.view.loading.NewLoadingView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class AppbrandOpenDocumentActivity extends C0JHA {
    public boolean i;
    public boolean j;
    public boolean k;
    public String f = "";
    public String g = "";
    public FileFormat h = FileFormat.OTHER;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 171));

    /* renamed from: m, reason: collision with root package name */
    public final C0JV3 f8298m = new Runnable() { // from class: X.0JV3
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.setNotSupportPageVisibility(true);
        }
    };
    public Map<Integer, View> n = new LinkedHashMap();

    /* loaded from: classes43.dex */
    public enum FileFormat {
        PDF("pdf", R.drawable.__res_0x7f084859),
        DOC("doc", R.drawable.__res_0x7f084858),
        DOCX("docx", R.drawable.__res_0x7f084858),
        XLS("xls", R.drawable.__res_0x7f08485c),
        XLSX("xlsx", R.drawable.__res_0x7f08485c),
        PPT("ppt", R.drawable.__res_0x7f08485a),
        PPTX("pptx", R.drawable.__res_0x7f08485a),
        ZIP("zip", R.drawable.__res_0x7f08485d),
        OTHER("", R.drawable.__res_0x7f08485b);

        public final int iconResId;
        public final String suffix;

        public final int getIconResId() {
            return this.iconResId;
        }

        public final String getSuffix() {
            return this.suffix;
        }

        FileFormat(String str, int i) {
            this.suffix = str;
            this.iconResId = i;
        }
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ((NewLoadingView) _$_findCachedViewById(R.id.nom)).LIZJ();
        TimonTransmit.android_view_View_removeCallbacks(_$_findCachedViewById(R.id.nop), this.f8298m);
        super.onDestroy();
    }

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void W3() {
        if (this.i) {
            this.i = false;
            _$_findCachedViewById(R.id.non).setVisibility(8);
            ((ImageView) _$_findCachedViewById(R.id.noo)).setVisibility(0);
            ((NewLoadingView) _$_findCachedViewById(R.id.nom)).LIZJ();
        }
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.doc.app39", "com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.doc.app39", "com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void openByOtherApp() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndTypeAndNormalize(C1781630wM2.LIZ(this, intent, new File(this.f)), MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(this.f)));
        intent.addFlags(1);
        intent.addFlags(268435456);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.doc.app39", "opbotapp", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            AppBrandLogger.e("OpenDocumentActivity", " No Activity found to handle Intent. ", e);
        }
    }

    /* loaded from: classes23.dex */
    public final class MoreActionDialog extends Dialog {
        public final /* synthetic */ AppbrandOpenDocumentActivity this$0;

        public void com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog__hide$___twin___() {
            super.hide();
        }

        public void com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog__onStart$___twin___() {
            INVOKESPECIAL_com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        public static void INVOKESPECIAL_com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MoreActionDialog moreActionDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(moreActionDialog, false);
            }
            moreActionDialog.com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog__hide$___twin___();
        }

        public static void com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MoreActionDialog moreActionDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(moreActionDialog, true);
            }
            moreActionDialog.com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog__onStart$___twin___();
        }

        public static void com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MoreActionDialog moreActionDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(moreActionDialog, false);
            }
            moreActionDialog.com_minigame_merge_miniapp_document_AppbrandOpenDocumentActivity$MoreActionDialog__onStop$___twin___();
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            if (getWindow() != null) {
                Window window = getWindow();
                Intrinsics.checkNotNull(window);
                WindowManager.LayoutParams attributes = window.getAttributes();
                Intrinsics.checkNotNullExpressionValue(attributes, "window!!.attributes");
                attributes.gravity = 80;
                attributes.width = C496360JRv.LJII(getContext());
                Window window2 = getWindow();
                Intrinsics.checkNotNull(window2);
                window2.setAttributes(attributes);
            }
            setContentView(R.layout.__res_0x7f0d259c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nof), new ACListenerS16S0200000_2(this.this$0, this, 254));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nog), new ACListenerS24S0200000_11(this, this.this$0, 3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.noe), new ACListenerS40S0100000_2(this, 1205));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MoreActionDialog(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = appbrandOpenDocumentActivity;
        }
    }

    public final void setReaderPageVisibility(boolean z) {
        if (this.j) {
            this.j = false;
            _$_findCachedViewById(R.id.noq).setVisibility(8);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.n == null) {
            this.n = new LinkedHashMap();
        }
        View viewFindViewById = this.n.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.n.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void setNotSupportPageVisibility(boolean z) {
        if (z != this.k) {
            this.k = z;
            if (z) {
                _$_findCachedViewById(R.id.nop).setVisibility(0);
                W3();
                setReaderPageVisibility(false);
                return;
            }
            _$_findCachedViewById(R.id.nop).setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x014c  */
    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.document.AppbrandOpenDocumentActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AppbrandOpenDocumentActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
