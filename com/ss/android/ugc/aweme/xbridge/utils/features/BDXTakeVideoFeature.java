package com.ss.android.ugc.aweme.xbridge.utils.features;

import X.C0I88;
import X.C543090LBo;
import X.InterfaceC502160Jfv;
import X.InterfaceC523100KWr;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import bytedance.io.BdFile;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaResults;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.xbridge.utils.BDXFileSelectionMethodHelper;
import com.ss.android.ugc.aweme.xbridge.utils.FileToken;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BDXTakeVideoFeature implements InterfaceC523100KWr {
    public final WeakReference<Activity> LIZ;
    public final InterfaceC502160Jfv LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;

    public final void LIZ(XChooseMediaParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = Intrinsics.areEqual(params.getSaveToPhotoAlbum(), Boolean.TRUE);
        Activity activity = this.LIZ.get();
        if (activity == null) {
            this.LIZIZ.onFailed(0, "Activity obtained a null");
            return;
        }
        final ALambdaS286S0300000_12 aLambdaS286S0300000_12 = new ALambdaS286S0300000_12(this, activity, params, 32);
        Activity activity2 = this.LIZ.get();
        if (activity2 != null) {
            if (EzPermission.isGranted(activity2, "android.permission.CAMERA")) {
                aLambdaS286S0300000_12.invoke();
                return;
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity2, TokenCert.Companion.with("bpea-bdxbridge_upload_video_request_storage_and_camera"));
            ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KWc
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (z) {
                        aLambdaS286S0300000_12.invoke();
                    } else {
                        this.LIZIZ.onFailed(-6, "Camera permission rejected");
                    }
                }
            });
        }
    }

    public BDXTakeVideoFeature(WeakReference activity, BDXFileSelectionMethodHelper onFileSelected) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        this.LIZ = activity;
        this.LIZIZ = onFileSelected;
    }

    public final void LIZIZ(Integer num, String str) {
        Uri uriLIZ;
        Activity activity = this.LIZ.get();
        if (activity == null) {
            this.LIZIZ.onFailed(0, "Activity obtained a null");
            return;
        }
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        intent.putExtra("android.intent.extra.durationLimit", num);
        if (Intrinsics.areEqual(str, "front")) {
            C543090LBo.LIZ(intent);
        }
        String str2 = new SimpleDateFormat("yyyy-MMdd_HHmmss").format(new Date());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Dou_fsm_");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(".mp4");
            uriLIZ = BdMediaFileSystem.LIZJ(activity, StringBuilderCache.release(sb2));
        } else {
            File fileCreateTempFile = File.createTempFile(strRelease, ".mp4", new BdFile(FileToken.CACHE.getToken()));
            this.LIZLLL = fileCreateTempFile.getAbsolutePath();
            uriLIZ = C0I88.LIZ(activity, fileCreateTempFile);
        }
        intent.putExtra("output", uriLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 800);
    }

    @Override // X.InterfaceC523100KWr
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        if (i == 800) {
            if (i2 == 0) {
                this.LIZIZ.onFailed(-7, "Failed to capture video");
                return;
            }
            Activity activity = this.LIZ.get();
            if (activity == null) {
                this.LIZIZ.onFailed(0, "Activity obtained a null");
                return;
            }
            if (intent != null && (data = intent.getData()) != null && !StringUtils.isEmpty(data.toString())) {
                String string = this.LIZLLL;
                if (string == null) {
                    string = data.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                List<XChooseMediaResults.FileInfo> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new XChooseMediaResults.FileInfo(string, BdMediaFileSystem.getLength(activity, data), UGCMonitor.TYPE_VIDEO, null));
                InterfaceC502160Jfv interfaceC502160Jfv = this.LIZIZ;
                XChooseMediaResults xChooseMediaResults = new XChooseMediaResults();
                xChooseMediaResults.setTempFiles(listListOf);
                interfaceC502160Jfv.LIZ(xChooseMediaResults);
                return;
            }
            this.LIZIZ.onFailed(0, "Video doesn't exist");
        }
    }
}
