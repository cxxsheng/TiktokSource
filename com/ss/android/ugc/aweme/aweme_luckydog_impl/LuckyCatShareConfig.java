package com.ss.android.ugc.aweme.aweme_luckydog_impl;

import X.C1147990fs2;
import X.C14O9;
import X.C18HA;
import X.InterfaceC1158760g9P;
import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS83S1100000_12;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.basics.BaseCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.utils.LuckyCatUploadVideoToVCManager;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LuckyCatShareConfig implements InterfaceC1158760g9P {
    @Override // X.InterfaceC1158760g9P
    public final void share() {
    }

    @Override // X.InterfaceC1158760g9P
    public final boolean LIZJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1147990fs2.LIZLLL("LuckyCatShareConfig", "content is null");
            return false;
        }
        try {
            C1147990fs2.LIZLLL("LuckyCatShareConfig", "cacheShareTokenContent() 调用分享内部进行执行");
            ShareProxyService.extService().markLocalCommand(AppContextManager.INSTANCE.getApplicationContext(), str);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc16", "cashtokcon2", "java/lang/Throwable", ProfileManager.VERSION);
            C1147990fs2.LIZLLL("LuckyCatShareConfig", th.getMessage());
            return false;
        }
    }

    @Override // X.InterfaceC1158760g9P
    public final void LIZLLL(String str) {
        if (str != null && str.length() != 0) {
            try {
                C1147990fs2.LIZLLL("LuckyCatShareConfig", "cacheSavedAlbumImage() 调用分享内部进行执行");
                C1147990fs2.LIZLLL("LuckyCatShareConfig", "saveImageToAlbum() 调用分享内部执行");
                String str2 = UGFileUtilsKt.getExternalStorageDirectory("/Camera", true) + '/' + new File(str).getName();
                C1147990fs2.LIZLLL("LuckyCatShareConfig", "saveImageToAlbum() dstUri = " + str2);
                String strConvertToAbsPath = UGFileUtilsKt.convertToAbsPath(str2, false, UGPermissionsCert.LIZ.getProviderQrcodeCert());
                C1147990fs2.LIZLLL("LuckyCatShareConfig", "saveImageToAlbum() 传入分享sdk targetUrl = " + strConvertToAbsPath);
                ShareProxyService.shareService().forceIgnoreCheckAfterImgSave(strConvertToAbsPath);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc16", "casav1albim", "java/lang/Throwable", ProfileManager.VERSION);
                C1147990fs2.LIZJ("LuckyCatShareConfig", th.getMessage(), th);
            }
        }
    }

    @Override // X.InterfaceC1158760g9P
    public final void LIZ(final C18HA c18ha, final C14O9 c14o9) {
        String[] strArr;
        int i;
        Lazy lazy = LuckyCatUploadVideoToVCManager.LIZ;
        if (c14o9 != null) {
            if (c18ha == null) {
                C1147990fs2.LIZLLL("LuckyCatUploadVideoToVCManager", "model is null");
                c14o9.LIZIZ(0, "model is null", new LinkedHashMap());
                return;
            }
            final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                C1147990fs2.LIZLLL("LuckyCatUploadVideoToVCManager", "activity is null");
                c14o9.LIZIZ(0, "activity is null", new LinkedHashMap());
                return;
            }
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (applicationContext != null && (i = Build.VERSION.SDK_INT) >= 33 && applicationContext.getApplicationInfo().targetSdkVersion >= 33) {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO"};
                if (i >= 34) {
                    strArr = (String[]) ArraysKt___ArraysJvmKt.plus(strArr, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                }
            } else {
                strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
            }
            if (EzPermission.isAllGranted(currentActivity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
                LuckyCatUploadVideoToVCManager.LIZIZ(currentActivity, c18ha, c14o9);
                return;
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(currentActivity, (BaseCert) LuckyCatUploadVideoToVCManager.LIZ.getValue());
            ezPermissionRequestBuilderWith.permissions(ArraysKt___ArraysKt.toList(strArr));
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.14Qa
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    if (z) {
                        Lazy lazy2 = LuckyCatUploadVideoToVCManager.LIZ;
                        LuckyCatUploadVideoToVCManager.LIZIZ(currentActivity, c18ha, c14o9);
                    } else {
                        c14o9.LIZIZ(-1, "no permission", new LinkedHashMap());
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1158760g9P
    public final void LIZIZ(final Bitmap bitmap, final String str, final ISaveBitmapCallBack iSaveBitmapCallBack) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveBitmapToAlbum() called; bitmap is null ? ");
        if (bitmap == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", imageType = ");
        sb.append(str);
        sb.append(' ');
        C1147990fs2.LIZLLL("saveBitmapToLocal", StringBuilderCache.release(sb));
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        UGPermissionsCert.LIZ.getClass();
        UGFileUtilsKt.doWithStoragePermission(currentActivity, UGPermissionsCert.LJIIIZ, new OnPermissionResult() { // from class: com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyCatShareConfig$cacheBitmapToAlbum$1
            @Override // com.bytedance.android.ug.OnPermissionResult
            public final void onFailed() {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "需要授权相册才能保存图片哦～").show();
                ISaveBitmapCallBack iSaveBitmapCallBack2 = iSaveBitmapCallBack;
                if (iSaveBitmapCallBack2 != null) {
                    iSaveBitmapCallBack2.onNoPermission();
                }
                C1147990fs2.LJ("LuckyCatShareConfig", "save bitmap to local fail, no permission");
            }

            @Override // com.bytedance.android.ug.OnPermissionResult
            public final void onSuccess() {
                Observable.create(new AOSubscribeS83S1100000_12(bitmap, str, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(iSaveBitmapCallBack, 136), 13));
            }
        });
    }
}
