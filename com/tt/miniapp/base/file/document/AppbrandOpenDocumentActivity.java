package com.tt.miniapp.base.file.document;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.MimeTypeUtil;
import com.bytedance.bdp.bdpbase.util.UriUtil;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView;
import com.tt.miniapp.view.swipeback.SwipeBackActivity;
import defpackage.v2;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class AppbrandOpenDocumentActivity extends SwipeBackActivity {
    public static final Companion Companion = new Companion();
    public boolean loadingPageVisibility;
    public BdpDocumentService.IReaderViewWrapper mReaderViewWrapper;
    public boolean notSupportPageVisibility;
    public boolean readerPageVisibility;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String filePath = "";
    public String fileName = "";
    public FileFormat fileType = FileFormat.OTHER;
    public final Lazy moreActionDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 507));
    public final Runnable timeoutRunnable = new Runnable() { // from class: com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity$timeoutRunnable$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.setNotSupportPageVisibility(true);
            BdpLogger.i("OpenDocumentActivity", "open book time out");
        }
    };

    public static final class Companion {
    }

    public boolean com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    /* loaded from: classes43.dex */
    public enum FileFormat {
        PDF("pdf", R.drawable.__res_0x7f0846b7),
        DOC("doc", R.drawable.__res_0x7f0846b6),
        DOCX("docx", R.drawable.__res_0x7f0846b6),
        XLS("xls", R.drawable.__res_0x7f0846ba),
        XLSX("xlsx", R.drawable.__res_0x7f0846ba),
        PPT("ppt", R.drawable.__res_0x7f0846b8),
        PPTX("pptx", R.drawable.__res_0x7f0846b8),
        ZIP("zip", R.drawable.__res_0x7f0846bb),
        OTHER("", R.drawable.__res_0x7f0846b9);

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

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    public final void showMoreActions() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(getMoreActionDialog());
    }

    private final MoreActionDialog getMoreActionDialog() {
        return (MoreActionDialog) this.moreActionDialog$delegate.getValue();
    }

    public void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onStart$___twin___() {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("OpenDocumentActivity", "onDestroy");
        }
        ((NewMiniappRefreshHeaderView) _$_findCachedViewById(R.id.nom)).endAnimationDirectly();
        TimonTransmit.android_view_View_removeCallbacks(_$_findCachedViewById(R.id.nop), this.timeoutRunnable);
        BdpDocumentService.IReaderViewWrapper iReaderViewWrapper = this.mReaderViewWrapper;
        if (iReaderViewWrapper != null) {
            iReaderViewWrapper.release();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) _$_findCachedViewById(R.id.noq), iReaderViewWrapper.getReaderView());
            this.mReaderViewWrapper = null;
        }
        super.onDestroy();
    }

    public final void openByOtherApp() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndTypeAndNormalize(UriUtil.getUri(this, intent, new File(this.filePath), BdpAppInfoUtil.getInstance().getFileProvider()), MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(this.filePath)));
        intent.addFlags(1);
        try {
            ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "openDocument", intent);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.doc.app39", "opbotapp", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            BdpLogger.e("OpenDocumentActivity", " No Activity found to handle Intent. ", e);
        }
    }

    public final void saveToPhone() {
        try {
            Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(MimeTypeUtil.getMimeType(new File(this.filePath)));
            intent.putExtra("android.intent.extra.TITLE", this.fileName);
            new BdpActivityResultRequest(this).startForResult(intent, new BdpActivityResultRequest.Callback() { // from class: com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity.saveToPhone.1
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i, int i2, Intent intent2) {
                    if (i2 == -1 && intent2.getData() != null) {
                        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS536S0200000_11(AppbrandOpenDocumentActivity.this, intent2, 110));
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.doc.app39", "satpho", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("OpenDocumentActivity", "error when save file to phone: ", e);
            ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            String string = getString(R.string.__res_0x7f115a3e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_od_save_failed)");
            globalInstance.showToast(applicationContext, string, 1L);
        }
    }

    private final void initPage() {
        String strSubstringAfterLast;
        FileFormat fileFormat;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.noh), new View.OnClickListener() { // from class: com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity.initPage.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$1__onClick$___twin___(View view) {
                AppbrandOpenDocumentActivity.this.finish();
            }

            public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.doc.AppbrandOpenDocumentActivity$initPage$1", "com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((ImageView) _$_findCachedViewById(R.id.noo)).setColorFilter(-14540254);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.noo), new View.OnClickListener() { // from class: com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity.initPage.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$2__onClick$___twin___(View view) {
                AppbrandOpenDocumentActivity.this.showMoreActions();
            }

            public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.doc.AppbrandOpenDocumentActivity$initPage$2", "com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.noi), new View.OnClickListener() { // from class: com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity.initPage.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$3__onClick$___twin___(View view) {
                AppbrandOpenDocumentActivity.this.openByOtherApp();
            }

            public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.doc.AppbrandOpenDocumentActivity$initPage$3", "com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$initPage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (getIntent() != null && getIntent().hasExtra("filePath")) {
            String stringExtra = getIntent().getStringExtra("filePath");
            String stringExtra2 = getIntent().getStringExtra("fileName");
            String stringExtra3 = getIntent().getStringExtra("fileType");
            if (stringExtra != null) {
                this.filePath = stringExtra;
            }
            if (stringExtra2 != null && !TextUtils.isEmpty(stringExtra2)) {
                setFileName(stringExtra2);
            } else if (stringExtra != null) {
                setFileName(StringsKt__StringsKt.substringAfterLast(stringExtra, "/", stringExtra));
            }
            if (TextUtils.isEmpty(stringExtra3)) {
                strSubstringAfterLast = StringsKt__StringsKt.substringAfterLast(this.fileName, ".", "");
            } else {
                strSubstringAfterLast = stringExtra3;
            }
            if (TextUtils.isEmpty(strSubstringAfterLast)) {
                strSubstringAfterLast = StringsKt__StringsKt.substringAfterLast(this.filePath, ".", "");
            }
            FileFormat[] fileFormatArrValues = FileFormat.values();
            int length = fileFormatArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    fileFormat = fileFormatArrValues[i];
                    if (StringsKt__StringsJVMKt.equals(fileFormat.getSuffix(), strSubstringAfterLast, true)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    fileFormat = FileFormat.OTHER;
                    break;
                }
            }
            setFileType(fileFormat);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("OpenDocumentActivity", "openParamsRaw: filePath: ", stringExtra, ", fileName: ", stringExtra2, ", fileType: ", stringExtra3);
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("OpenDocumentActivity", "openParamsFinal: filePath: ", this.filePath, ", fileName: ", this.fileName, ", fileType: ", this.fileType);
            }
            if (!getIntent().getBooleanExtra("hasOpenDocumentPermission", false)) {
                BdpLogger.i("OpenDocumentActivity", "no openDocument permission, show fake page");
                setNotSupportPageVisibility(true);
                return;
            }
            setLoadingPageVisibility(true);
            BdpDocumentService bdpDocumentService = (BdpDocumentService) BdpManager.getInst().getService(BdpDocumentService.class);
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            bdpDocumentService.createReaderView(applicationContext, new ALambdaS895S0100000_11(this, 104), new ALambdaS895S0100000_11(this, 105));
            return;
        }
        setResult(0);
        finish();
    }

    public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity) {
        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(appbrandOpenDocumentActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appbrandOpenDocumentActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.ba.fil.doc.app39", "com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(appbrandOpenDocumentActivity);
        appbrandOpenDocumentActivity.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(appbrandOpenDocumentActivity);
        appbrandOpenDocumentActivity.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onStart$___twin___();
    }

    private final void setFileName(String str) {
        this.fileName = str;
        ((TextView) _$_findCachedViewById(R.id.nos)).setText(str);
        ((TextView) _$_findCachedViewById(R.id.nok)).setText(str);
    }

    private final void setFileType(FileFormat fileFormat) {
        this.fileType = fileFormat;
        ((ImageView) _$_findCachedViewById(R.id.noj)).setImageResource(fileFormat.getIconResId());
    }

    public void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onCreate$___twin___(Bundle bundle) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("OpenDocumentActivity", "onCreate");
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24b7);
        initPage();
    }

    /* loaded from: classes23.dex */
    public final class MoreActionDialog extends WindowAdapterDialog {
        public final /* synthetic */ AppbrandOpenDocumentActivity this$0;

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            View viewFindViewById = findViewById(R.id.nof);
            final AppbrandOpenDocumentActivity appbrandOpenDocumentActivity = this.this$0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new View.OnClickListener() { // from class: com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1__onClick$___twin___(View view) {
                    appbrandOpenDocumentActivity.openByOtherApp();
                    this.dismiss();
                }

                public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1 appbrandOpenDocumentActivity$MoreActionDialog$onCreate$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(appbrandOpenDocumentActivity$MoreActionDialog$onCreate$1, view);
                    } else {
                        OperateMonitor.onClick(view, appbrandOpenDocumentActivity$MoreActionDialog$onCreate$1.getClass().getName());
                        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(appbrandOpenDocumentActivity$MoreActionDialog$onCreate$1, view);
                    }
                }

                public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1 appbrandOpenDocumentActivity$MoreActionDialog$onCreate$1, View view) {
                    String simpleName;
                    appbrandOpenDocumentActivity$MoreActionDialog$onCreate$1.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(appbrandOpenDocumentActivity$MoreActionDialog$onCreate$1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.doc.AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1", "com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            View viewFindViewById2 = findViewById(R.id.nog);
            final AppbrandOpenDocumentActivity appbrandOpenDocumentActivity2 = this.this$0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2__onClick$___twin___(View view) {
                    appbrandOpenDocumentActivity2.saveToPhone();
                    this.dismiss();
                }

                public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2 appbrandOpenDocumentActivity$MoreActionDialog$onCreate$2, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(appbrandOpenDocumentActivity$MoreActionDialog$onCreate$2, view);
                    } else {
                        OperateMonitor.onClick(view, appbrandOpenDocumentActivity$MoreActionDialog$onCreate$2.getClass().getName());
                        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(appbrandOpenDocumentActivity$MoreActionDialog$onCreate$2, view);
                    }
                }

                public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2 appbrandOpenDocumentActivity$MoreActionDialog$onCreate$2, View view) {
                    String simpleName;
                    appbrandOpenDocumentActivity$MoreActionDialog$onCreate$2.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(appbrandOpenDocumentActivity$MoreActionDialog$onCreate$2.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.doc.AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2", "com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.noe), new View.OnClickListener() { // from class: com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3__onClick$___twin___(View view) {
                    this.this$0.dismiss();
                }

                public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3 appbrandOpenDocumentActivity$MoreActionDialog$onCreate$3, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(appbrandOpenDocumentActivity$MoreActionDialog$onCreate$3, view);
                    } else {
                        OperateMonitor.onClick(view, appbrandOpenDocumentActivity$MoreActionDialog$onCreate$3.getClass().getName());
                        com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(appbrandOpenDocumentActivity$MoreActionDialog$onCreate$3, view);
                    }
                }

                public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3 appbrandOpenDocumentActivity$MoreActionDialog$onCreate$3, View view) {
                    String simpleName;
                    appbrandOpenDocumentActivity$MoreActionDialog$onCreate$3.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(appbrandOpenDocumentActivity$MoreActionDialog$onCreate$3.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.doc.AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3", "com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity$MoreActionDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MoreActionDialog(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity, Activity context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = appbrandOpenDocumentActivity;
            if (getWindow() != null) {
                Window window = getWindow();
                Intrinsics.checkNotNull(window);
                WindowManager.LayoutParams attributes = window.getAttributes();
                Intrinsics.checkNotNullExpressionValue(attributes, "window!!.attributes");
                attributes.gravity = 80;
                attributes.width = WindowAdapterUtil.getScreenAvailableWidth(context);
                Window window2 = getWindow();
                Intrinsics.checkNotNull(window2);
                window2.setAttributes(attributes);
            }
            setContentView(R.layout.__res_0x7f0d24fb);
        }
    }

    public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity) {
        appbrandOpenDocumentActivity.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appbrandOpenDocumentActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.ba.fil.doc.app39", "com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewFindViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void setNotSupportPageVisibility(boolean z) {
        if (z != this.notSupportPageVisibility) {
            this.notSupportPageVisibility = z;
            if (z) {
                _$_findCachedViewById(R.id.nop).setVisibility(0);
                setLoadingPageVisibility(false);
                setReaderPageVisibility(false);
                return;
            }
            _$_findCachedViewById(R.id.nop).setVisibility(8);
        }
    }

    public final void setReaderPageVisibility(boolean z) {
        if (z != this.readerPageVisibility) {
            this.readerPageVisibility = z;
            if (z) {
                TimonTransmit.android_view_View_removeCallbacks(_$_findCachedViewById(R.id.nop), this.timeoutRunnable);
                _$_findCachedViewById(R.id.noq).setVisibility(0);
                setLoadingPageVisibility(false);
                setNotSupportPageVisibility(false);
                return;
            }
            _$_findCachedViewById(R.id.q5z).setVisibility(8);
            _$_findCachedViewById(R.id.noq).setVisibility(8);
        }
    }

    private final void setLoadingPageVisibility(boolean z) {
        if (z != this.loadingPageVisibility) {
            this.loadingPageVisibility = z;
            if (z) {
                _$_findCachedViewById(R.id.non).setVisibility(0);
                ((ImageView) _$_findCachedViewById(R.id.noo)).setVisibility(8);
                ((NewMiniappRefreshHeaderView) _$_findCachedViewById(R.id.nom)).startAnimation(0);
                setReaderPageVisibility(false);
                setNotSupportPageVisibility(false);
                return;
            }
            _$_findCachedViewById(R.id.non).setVisibility(8);
            ((ImageView) _$_findCachedViewById(R.id.noo)).setVisibility(0);
            ((NewMiniappRefreshHeaderView) _$_findCachedViewById(R.id.nom)).pauseAnimation();
        }
    }

    public static void com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity, Bundle bundle) {
        String name = appbrandOpenDocumentActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(appbrandOpenDocumentActivity.getSupportFragmentManager());
        }
        appbrandOpenDocumentActivity.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), appbrandOpenDocumentActivity.getClass().getName(), null);
        }
        return appbrandOpenDocumentActivity.com_tt_miniapp_base_file_document_AppbrandOpenDocumentActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
