package com.bytedance.android.push.permission.boot.service.impl;

import X.C0HAY;
import X.C0HTK;
import X.C0HZA;
import X.C440770HAa;
import X.C450750HfC;
import X.C451000Hfb;
import X.C451010Hfc;
import X.C451020Hfd;
import X.C451040Hff;
import X.C451060Hfh;
import X.C451150Hfq;
import X.C451170Hfs;
import X.C452390Hhq;
import X.InterfaceC449170Hce;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GifPermissionBootActivity;
import com.bytedance.android.push.permission.boot.component.GifPermissionDynamicActivity;
import com.bytedance.android.push.permission.boot.component.HwBackHelperActivity;
import com.bytedance.android.push.permission.boot.dialog.PopUpPermissionDialog;
import com.bytedance.android.push.permission.boot.model.DialogType;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.IPermissionBootDialog;
import com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback;
import com.bytedance.android.service.manager.permission.boot.LottieAnimatorModel;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import com.bytedance.android.service.manager.permission.boot.PushPermissionBootShowResult;
import com.bytedance.android.service.manager.push.settings.ISettingsUpdateListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Iterator;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class PermissionBootServiceImpl implements InterfaceC449170Hce, ISettingsUpdateListener {
    public static final PermissionBootServiceImpl INSTANCE = new PermissionBootServiceImpl();
    public static boolean busy;

    @Override // X.InterfaceC449170Hce
    public void release() {
        C0HZA.LIZIZ("PermissionBootServiceImpl", "[release]");
        busy = false;
    }

    @Override // X.InterfaceC449170Hce
    public boolean sdkNeedRequestSettings() {
        PermissionBootStorageServiceImpl.LJ.getClass();
        return PermissionBootStorageServiceImpl.LIZ().LJJJJJL();
    }

    @Override // X.InterfaceC449170Hce
    public void initOnApplication() {
        C0HZA.LIZIZ("PermissionBootServiceImpl", "initOnApplication");
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hdp
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:44:0x01e7  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 571
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC449900Hdp.run():void");
            }
        });
    }

    @Override // com.bytedance.android.service.manager.push.settings.ISettingsUpdateListener
    public void onSettingsUpdate() {
        LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(C0HAY.LIZ, LocalSettings.class);
        PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class);
        boolean zLJJJJJL = pushOnlineSettings.LJJJJJL();
        boolean zLLLF = localSettings.LLLF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onSettingsUpdate]find settings update,onLineSettingsEnableGifPermissionPage:");
        sb.append(zLJJJJJL);
        sb.append(",localSettingsEnableGifPermissionPage:");
        sb.append(zLLLF);
        C0HZA.LIZIZ("PermissionBootServiceImpl", StringBuilderCache.release(sb));
        if (zLJJJJJL && !zLLLF) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onSettingsUpdate]trigger settings force request because localSettings#lastEnableGifPermissionPage is false and onlineSettings#enableGifPermissionPage is true,gifSysPermissionPageSettingsModel.enableGifPermissionPage:");
            sb2.append(pushOnlineSettings.LJJII().LIZ);
            C0HZA.LIZIZ("PermissionBootServiceImpl", StringBuilderCache.release(sb2));
            PushServiceManager pushServiceManager = PushServiceManager.get();
            Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
            pushServiceManager.getPushExternalService().unRegisterSettingsUpdateListener(this);
            if (pushOnlineSettings.LJJII().LIZ == 0) {
                PushServiceManager pushServiceManager2 = PushServiceManager.get();
                Intrinsics.checkExpressionValueIsNotNull(pushServiceManager2, "PushServiceManager.get()");
                pushServiceManager2.getPushExternalService().requestSettings(CollectionsKt__CollectionsJVMKt.listOf("PushSDK"), true);
            }
            localSettings.LLL();
        }
    }

    @Override // X.InterfaceC449170Hce
    public boolean shouldOpenSysPushSettingsByPushSdk(Context context) {
        PermissionBootStorageServiceImpl.LJ.getClass();
        return PermissionBootStorageServiceImpl.LIZ().LJJJJJL();
    }

    @Override // X.InterfaceC449170Hce
    public synchronized PushPermissionBootShowResult tryShowPushPermissionBoot(PermissionBootRequestParam permissionBootRequestParam) {
        C451000Hfb c451000HfbLIZLLL;
        PushPermissionBootShowResult pushPermissionBootShowResult;
        DialogType dialogType;
        PushPermissionBootShowResult pushPermissionBootShowResult2;
        DialogType dialogType2;
        if (busy) {
            PushPermissionBootShowResult pushPermissionBootShowResult3 = new PushPermissionBootShowResult();
            pushPermissionBootShowResult3.resultCode = 1;
            return pushPermissionBootShowResult3;
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            PushPermissionBootShowResult pushPermissionBootShowResult4 = new PushPermissionBootShowResult();
            pushPermissionBootShowResult4.resultCode = 6;
            pushPermissionBootShowResult4.resultMsg = "Disable calls from the main thread!";
            return pushPermissionBootShowResult4;
        }
        if (TextUtils.isEmpty(permissionBootRequestParam.getScenes())) {
            PushPermissionBootShowResult pushPermissionBootShowResult5 = new PushPermissionBootShowResult();
            pushPermissionBootShowResult5.resultCode = 6;
            pushPermissionBootShowResult5.resultMsg = "please ensure scenes is not null!";
            return pushPermissionBootShowResult5;
        }
        Application context = C0HAY.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ToolUtils.LJIIL(context));
        sb.append('-');
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        String scenes = permissionBootRequestParam.getScenes();
        Intrinsics.checkExpressionValueIsNotNull(scenes, "param.scenes");
        String sceneCategory = permissionBootRequestParam.getSceneCategory();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        String strLIZ = C450750HfC.LIZ(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ActivityLifecycleObserver ins = ActivityLifecycleObserver.getIns();
        Intrinsics.checkExpressionValueIsNotNull(ins, "ActivityLifecycleObserver.getIns()");
        C451060Hfh c451060Hfh = new C451060Hfh(strRelease, scenes, sceneCategory, strLIZ, (jCurrentTimeMillis - ins.getLastForeGroundTime()) / 1000);
        C451150Hfq c451150Hfq = PopUpPermissionDialog.Companion;
        IPermissionBootDialog permissionBootDialogAbility = permissionBootRequestParam.getPermissionBootDialogAbility();
        c451150Hfq.getClass();
        PopUpPermissionDialog.hostDialog = permissionBootDialogAbility;
        C451040Hff c451040HffLIZ = C451010Hfc.LIZ.LIZ(permissionBootRequestParam, c451060Hfh);
        PushPermissionBootShowResult pushPermissionBootShowResult6 = c451040HffLIZ.LJ;
        if (pushPermissionBootShowResult6 != null) {
            return pushPermissionBootShowResult6;
        }
        if (c451040HffLIZ.LIZ() == 0 && TextUtils.equals(c451040HffLIZ.LIZIZ(), "success") && (c451000HfbLIZLLL = c451040HffLIZ.LIZLLL()) != null) {
            c451060Hfh.LJFF = c451040HffLIZ.LJ();
            if (c451040HffLIZ.LJ() == 0) {
                if (c451000HfbLIZLLL.LIZJ() >= c451000HfbLIZLLL.LJFF()) {
                    C0HZA.LIZIZ("PermissionBootServiceImpl", "show dialog v0");
                    C451020Hfd c451020Hfd = C451020Hfd.LIZIZ;
                    C451170Hfs c451170Hfs = DialogType.Companion;
                    String strLJ = c451000HfbLIZLLL.LJ();
                    c451170Hfs.getClass();
                    DialogType[] dialogTypeArrValues = DialogType.values();
                    int length = dialogTypeArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            dialogType2 = dialogTypeArrValues[i];
                            if (Intrinsics.areEqual(dialogType2.getTypeName(), strLJ)) {
                                break;
                            }
                            i++;
                        } else {
                            dialogType2 = DialogType.UNKNOWN;
                            break;
                        }
                    }
                    boolean zLIZ = c451020Hfd.LIZ(permissionBootRequestParam, dialogType2, c451060Hfh);
                    busy = zLIZ;
                    if (zLIZ) {
                        pushPermissionBootShowResult2 = new PushPermissionBootShowResult();
                        pushPermissionBootShowResult2.resultCode = 0;
                    } else {
                        pushPermissionBootShowResult2 = new PushPermissionBootShowResult();
                        pushPermissionBootShowResult2.resultCode = 6;
                        pushPermissionBootShowResult2.resultMsg = "dialog show failed";
                    }
                } else {
                    C0HZA.LIZIZ("PermissionBootServiceImpl", "needn't show dialog v0");
                    pushPermissionBootShowResult2 = new PushPermissionBootShowResult();
                    pushPermissionBootShowResult2.resultCode = 5;
                }
                return pushPermissionBootShowResult2;
            }
            if (c451040HffLIZ.LJ() == 1) {
                JSONObject jSONObjectLIZ = c451000HfbLIZLLL.LIZ();
                if (jSONObjectLIZ != null) {
                    C0HZA.LIZIZ("PermissionBootServiceImpl", "show dialog v1");
                    int iOptInt = jSONObjectLIZ.optInt("layout_type");
                    DialogType.Companion.getClass();
                    DialogType[] dialogTypeArrValues2 = DialogType.values();
                    int length2 = dialogTypeArrValues2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length2) {
                            dialogType = dialogTypeArrValues2[i2];
                            if (dialogType.getTypeIndex() == iOptInt) {
                                break;
                            }
                            i2++;
                        } else {
                            dialogType = DialogType.UNKNOWN;
                            break;
                        }
                    }
                    if (dialogType == DialogType.UNKNOWN) {
                        C0HZA.LIZIZ("PermissionBootServiceImpl", "empty form data so return RESULT_CODE_NOT_SHOW_MODEL_NEED_NOT_SHOW");
                        PushPermissionBootShowResult pushPermissionBootShowResult7 = new PushPermissionBootShowResult();
                        pushPermissionBootShowResult7.resultCode = 5;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("layout type is invalid:");
                        sb2.append(iOptInt);
                        pushPermissionBootShowResult7.resultMsg = StringBuilderCache.release(sb2);
                        return pushPermissionBootShowResult7;
                    }
                    permissionBootRequestParam.setDialogFormData(jSONObjectLIZ);
                    boolean zLIZ2 = C451020Hfd.LIZIZ.LIZ(permissionBootRequestParam, dialogType, c451060Hfh);
                    busy = zLIZ2;
                    if (zLIZ2) {
                        pushPermissionBootShowResult = new PushPermissionBootShowResult();
                        pushPermissionBootShowResult.resultCode = 0;
                    } else {
                        pushPermissionBootShowResult = new PushPermissionBootShowResult();
                        pushPermissionBootShowResult.resultCode = 6;
                        pushPermissionBootShowResult.resultMsg = "dialog show failed";
                    }
                } else {
                    C0HZA.LIZIZ("PermissionBootServiceImpl", "needn't show dialog v1");
                    pushPermissionBootShowResult = new PushPermissionBootShowResult();
                    pushPermissionBootShowResult.resultCode = 5;
                    pushPermissionBootShowResult.resultMsg = "form data is null";
                }
                return pushPermissionBootShowResult;
            }
        }
        PushPermissionBootShowResult pushPermissionBootShowResult8 = new PushPermissionBootShowResult();
        pushPermissionBootShowResult8.resultCode = 6;
        pushPermissionBootShowResult8.resultMsg = "invalid response";
        return pushPermissionBootShowResult8;
    }

    @Override // X.InterfaceC449170Hce
    public boolean openSysPushSettingsPageWithGif(String str, final Activity activity, ISysPermissionPageCallback iSysPermissionPageCallback) {
        boolean z;
        Intent uri;
        C0HZA.LIZIZ("PermissionBootServiceImpl", "[openSysPushSettingsPage]");
        PermissionBootStorageServiceImpl.LJ.getClass();
        PushOnlineSettings pushOnlineSettingsLIZ = PermissionBootStorageServiceImpl.LIZ();
        if (!pushOnlineSettingsLIZ.LJJJJJL()) {
            C0HZA.LIZIZ("PermissionBootServiceImpl", "[openSysPushSettingsPage]do nothing because pushOnlineSettings#enableGifPermissionPage is false");
            PermissionBootEventServiceImpl.LIZ.LJIIJ("settings is invalid", "enableGifPermissionPage is false", false);
            return false;
        }
        C452390Hhq c452390HhqLJJII = pushOnlineSettingsLIZ.LJJII();
        if (!c452390HhqLJJII.LIZ(activity)) {
            C0HZA.LIZIZ("PermissionBootServiceImpl", "[openSysPushSettingsPage]do nothing because GifSysPermissionPageSettingsModel#isValid is false");
            PermissionBootEventServiceImpl.LIZ.LJIIJ("settings is invalid", "gifSysPermissionPageSettingsModel is invalid", false);
            return false;
        }
        if (ToolUtils.LIZLLL(activity) == 1) {
            C0HZA.LIZIZ("PermissionBootServiceImpl", "[openSysPushSettingsPage]do nothing because cur notification switch status already open");
            PermissionBootEventServiceImpl.LIZ.LJIIJ("switch status already open", "notification switch status already open", false);
            return false;
        }
        C0HZA.LIZIZ("GifPermissionBootActivity", "[openSysPushSettingsPageWithGif]");
        try {
            GifPermissionBootActivity.c = c452390HhqLJJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[openSysPushSettingsPageWithGif]notificationSettingsPageOpenMode:");
            sb.append(GifPermissionBootActivity.c.LJIILJJIL);
            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb));
            int i = GifPermissionBootActivity.c.LJIILJJIL;
            if (i == 1) {
                Intent intent = new Intent();
                intent.putExtra("enable_show_gif", 1);
                intent.putExtra("scenes", str);
                List<String> list = GifPermissionBootActivity.c.LJIIL;
                if (list != null && list.size() > 0) {
                    Iterator<String> it = GifPermissionBootActivity.c.LJIIL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String next = it.next();
                            try {
                                uri = Intent.parseUri(next, 0);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GifPermissionBootActivity", "openSysPushSettingsPageWithGif", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[openSysPushSettingsPageWithGif]error when parse uri:");
                                sb2.append(next);
                                sb2.append(" exception:");
                                sb2.append(th.getLocalizedMessage());
                                C0HZA.LJ("GifPermissionBootActivity", StringBuilderCache.release(sb2));
                            }
                            if (uri.resolveActivity(activity.getPackageManager()) == null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[openSysPushSettingsPageWithGif]");
                                sb3.append(next);
                                sb3.append(" is not exist");
                                C0HZA.LJIIIZ("GifPermissionBootActivity", StringBuilderCache.release(sb3));
                            } else {
                                intent = uri;
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[openSysPushSettingsPageWithGif]isAllUriInvalid:");
                    sb4.append(z);
                    C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb4));
                    if (!z) {
                        C0HZA.LJ("GifPermissionBootActivity", "[openSysPushSettingsPageWithGif]show gif failed because isAllUriInvalid is false");
                        return false;
                    }
                } else {
                    C0HZA.LIZIZ("GifPermissionBootActivity", "[openSysPushSettingsPageWithGif]use default notificationSettingsUri");
                    intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                }
                Intent intent2 = new Intent();
                intent2.setPackage(activity.getPackageName());
                intent2.setClass(activity, GifPermissionBootActivity.class);
                Intent intent3 = new Intent();
                intent3.setPackage(activity.getPackageName());
                intent3.setClass(activity, HwBackHelperActivity.class);
                HwBackHelperActivity.a = iSysPermissionPageCallback;
                activity.startActivities(new Intent[]{intent3, intent, intent2});
                PermissionBootEventServiceImpl.LIZ.LJIIJ("success", "success", true);
                return true;
            }
            if (i == 2) {
                C0HZA.LIZIZ("GifPermissionBootActivity", "[openSysPushSettingsPageWithGif]open notification settings page");
                Intent intent4 = new Intent();
                intent4.putExtra("enable_show_gif", 1);
                intent4.putExtra("scenes", str);
                intent4.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent4.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                Intent intent5 = new Intent();
                intent5.setPackage(activity.getPackageName());
                intent5.setClass(activity, HwBackHelperActivity.class);
                HwBackHelperActivity.a = iSysPermissionPageCallback;
                activity.startActivities(new Intent[]{intent5, intent4});
                ActivityLifecycleObserver.getIns().addObserver(new Observer() { // from class: X.0HTy
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            C0HZA.LIZIZ("GifPermissionBootActivity", "[openSysPushSettingsPageWithGif]app from foreground to background");
                            ActivityLifecycleObserver.getIns().deleteObserver(this);
                            Intent intent6 = new Intent();
                            intent6.setPackage(activity.getPackageName());
                            intent6.setClass(activity, GifPermissionBootActivity.class);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ActivityLifecycleObserver.getIns().getTopActivity(), intent6);
                        }
                    }
                });
                PermissionBootEventServiceImpl.LIZ.LJIIJ("success", "success", true);
                return true;
            }
            return true;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.GifPermissionBootActivity", "openSysPushSettingsPageWithGif", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[openSysPushSettingsPageWithGif]exception:");
            sb5.append(th2.getLocalizedMessage());
            C0HZA.LJ("GifPermissionBootActivity", StringBuilderCache.release(sb5));
            PermissionBootEventServiceImpl.LIZ.LJIIJ(BgAudioManagerClient.API_CALLBACK_EXCEPTION, String.valueOf(th2.getLocalizedMessage()), false);
            return false;
        }
    }

    @Override // X.InterfaceC449170Hce
    public boolean openSysPushSettingsPageWithGif(String str, final Activity activity, LottieAnimatorModel lottieAnimatorModel, ISysPermissionPageCallback iSysPermissionPageCallback) {
        boolean z;
        Intent uri;
        C0HZA.LIZIZ("PermissionBootServiceImpl", "[openSysPushSettingsPage]");
        PermissionBootStorageServiceImpl.LJ.getClass();
        PushOnlineSettings pushOnlineSettingsLIZ = PermissionBootStorageServiceImpl.LIZ();
        int i = 0;
        if (!pushOnlineSettingsLIZ.LJJJJJL()) {
            C0HZA.LIZIZ("PermissionBootServiceImpl", "[openSysPushSettingsPage]do nothing because pushOnlineSettings#enableGifPermissionPage is false");
            PermissionBootEventServiceImpl.LIZ.LJIIJ("settings is invalid", "enableGifPermissionPage is false", false);
            return false;
        }
        C452390Hhq c452390HhqLJJII = pushOnlineSettingsLIZ.LJJII();
        if (!c452390HhqLJJII.LIZ(activity)) {
            C0HZA.LIZIZ("PermissionBootServiceImpl", "[openSysPushSettingsPage]do nothing because GifSysPermissionPageSettingsModel#isValid is false");
            PermissionBootEventServiceImpl.LIZ.LJIIJ("settings is invalid", "gifSysPermissionPageSettingsModel is invalid", false);
            return false;
        }
        if (ToolUtils.LIZLLL(activity) == 1) {
            C0HZA.LIZIZ("PermissionBootServiceImpl", "[openSysPushSettingsPage]do nothing because cur notification switch status already open");
            PermissionBootEventServiceImpl.LIZ.LJIIJ("switch status already open", "notification switch status already open", false);
            return false;
        }
        GifPermissionDynamicActivity.c = lottieAnimatorModel;
        C0HZA.LIZIZ("GifPermissionDynamicActivity", "[openSysPushSettingsPageWithGif]");
        try {
            GifPermissionDynamicActivity.b = c452390HhqLJJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[openSysPushSettingsPageWithGif]notificationSettingsPageOpenMode:");
            sb.append(GifPermissionDynamicActivity.b.LJIILJJIL);
            C0HZA.LIZIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb));
            int i2 = GifPermissionDynamicActivity.b.LJIILJJIL;
            if (i2 == 1) {
                Intent intent = new Intent();
                List<String> list = GifPermissionDynamicActivity.b.LJIIL;
                if (list != null && list.size() > 0) {
                    Iterator<String> it = GifPermissionDynamicActivity.b.LJIIL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String next = it.next();
                            try {
                                uri = Intent.parseUri(next, i);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GifPermissionDynamicActivity", "openSysPushSettingsPageWithGif", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[openSysPushSettingsPageWithGif]error when parse uri:");
                                sb2.append(next);
                                sb2.append(" exception:");
                                sb2.append(th.getLocalizedMessage());
                                C0HZA.LJ("GifPermissionDynamicActivity", StringBuilderCache.release(sb2));
                            }
                            if (uri.resolveActivity(activity.getPackageManager()) == null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[openSysPushSettingsPageWithGif]");
                                sb3.append(next);
                                sb3.append(" is not exist");
                                C0HZA.LJIIIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb3));
                                i = 0;
                            } else {
                                intent = uri;
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[openSysPushSettingsPageWithGif]isAllUriInvalid:");
                    sb4.append(z);
                    C0HZA.LIZIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb4));
                    if (!z) {
                        C0HZA.LJ("GifPermissionDynamicActivity", "[openSysPushSettingsPageWithGif]show gif failed because isAllUriInvalid is false");
                        return false;
                    }
                } else {
                    C0HZA.LIZIZ("GifPermissionDynamicActivity", "[openSysPushSettingsPageWithGif]use default notificationSettingsUri");
                    intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                }
                intent.putExtra("enable_show_gif", 1);
                intent.putExtra("scenes", str);
                Intent intent2 = new Intent();
                intent2.setPackage(activity.getPackageName());
                intent2.setClass(activity, GifPermissionDynamicActivity.class);
                Intent intent3 = new Intent();
                intent3.setPackage(activity.getPackageName());
                intent3.setClass(activity, HwBackHelperActivity.class);
                HwBackHelperActivity.a = iSysPermissionPageCallback;
                activity.startActivities(new Intent[]{intent3, intent, intent2});
                PermissionBootEventServiceImpl.LIZ.LJIIJ("success", "success", true);
                return true;
            }
            if (i2 == 2) {
                C0HZA.LIZIZ("GifPermissionDynamicActivity", "[openSysPushSettingsPageWithGif]open notification settings page");
                Intent intent4 = new Intent();
                intent4.putExtra("enable_show_gif", 1);
                intent4.putExtra("scenes", str);
                intent4.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent4.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                Intent intent5 = new Intent();
                intent5.setPackage(activity.getPackageName());
                intent5.setClass(activity, HwBackHelperActivity.class);
                HwBackHelperActivity.a = iSysPermissionPageCallback;
                activity.startActivities(new Intent[]{intent5, intent4});
                ActivityLifecycleObserver.getIns().addObserver(new Observer() { // from class: X.0HTz
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            C0HZA.LIZIZ("GifPermissionDynamicActivity", "[openSysPushSettingsPageWithGif]app from foreground to background");
                            ActivityLifecycleObserver.getIns().deleteObserver(this);
                            Intent intent6 = new Intent();
                            intent6.setPackage(activity.getPackageName());
                            intent6.setClass(activity, GifPermissionDynamicActivity.class);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ActivityLifecycleObserver.getIns().getTopActivity(), intent6);
                        }
                    }
                });
                PermissionBootEventServiceImpl.LIZ.LJIIJ("success", "success", true);
                return true;
            }
            return true;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.GifPermissionDynamicActivity", "openSysPushSettingsPageWithGif", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[openSysPushSettingsPageWithGif]exception:");
            sb5.append(th2.getLocalizedMessage());
            C0HZA.LJ("GifPermissionDynamicActivity", StringBuilderCache.release(sb5));
            PermissionBootEventServiceImpl.LIZ.LJIIJ(BgAudioManagerClient.API_CALLBACK_EXCEPTION, String.valueOf(th2.getLocalizedMessage()), false);
            return false;
        }
    }
}
