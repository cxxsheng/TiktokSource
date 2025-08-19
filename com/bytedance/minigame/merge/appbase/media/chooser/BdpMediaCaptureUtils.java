package com.bytedance.minigame.merge.appbase.media.chooser;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes30.dex */
public class BdpMediaCaptureUtils {
    public static final String[] PATH_PROJECTION = {"_data"};

    public static String getVideoThumbPath(Context context, int i) throws Throwable {
        Cursor cursor = null;
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, PATH_PROJECTION, "kind = 1 AND video_id = ?", new String[]{String.valueOf(i)}, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(0);
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void openImageCapture(final Activity activity, final BdpActivityResultRequest.Callback callback) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("android.permission.CAMERA");
        if (Build.VERSION.SDK_INT < 33 || BdpBaseApp.getApplication().getApplicationInfo().targetSdkVersion < 33) {
            linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(activity, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.c_s.chooser"), linkedHashSet, new AbsPermitListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaCaptureUtils.1
            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onDenied(List<PermitResult> list) {
            }

            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onGranted() {
                Uri uriFromFile;
                File extCacheDir = MglStorageUtils.getExtCacheDir(activity.getApplicationContext(), "image");
                if (extCacheDir.exists() || extCacheDir.mkdirs()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(System.currentTimeMillis());
                    sb.append("-tmp.jpg");
                    File file = new File(extCacheDir, StringBuilderCache.release(sb));
                    BdpMediaPickConfig.currentCameraPhotoPath = file.getAbsolutePath();
                    Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                    if (Build.VERSION.SDK_INT >= 24) {
                        uriFromFile = FileProvider.getUriForFile(activity, HostAppInfoUtil.getHostInfo().getFileProvider(), file);
                    } else {
                        uriFromFile = Uri.fromFile(file);
                    }
                    intent.putExtra("output", uriFromFile);
                    new BdpActivityResultRequest(activity).startForResult(intent, 107, callback);
                }
            }
        });
    }

    public static void openVideoCapture(final Activity activity, final int i, final BdpActivityResultRequest.Callback callback) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("android.permission.CAMERA");
        if (Build.VERSION.SDK_INT < 33 || BdpBaseApp.getApplication().getApplicationInfo().targetSdkVersion < 33) {
            linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(activity, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.c_s.chooser"), linkedHashSet, new AbsPermitListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaCaptureUtils.2
            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onDenied(List<PermitResult> list) {
            }

            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onGranted() {
                Uri uriFromFile;
                File extCacheDir = MglStorageUtils.getExtCacheDir(activity.getApplicationContext(), UGCMonitor.TYPE_VIDEO);
                if (extCacheDir.exists() || extCacheDir.mkdirs()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(System.currentTimeMillis());
                    sb.append(".3pg");
                    File file = new File(extCacheDir, StringBuilderCache.release(sb));
                    BdpMediaPickConfig.currentCameraVideoPath = file.getAbsolutePath();
                    if (Build.VERSION.SDK_INT >= 24) {
                        uriFromFile = FileProvider.getUriForFile(activity, HostAppInfoUtil.getHostInfo().getFileProvider(), file);
                    } else {
                        uriFromFile = Uri.fromFile(file);
                    }
                    Intent intent = new Intent();
                    intent.setAction("android.media.action.VIDEO_CAPTURE");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.putExtra("output", uriFromFile);
                    intent.putExtra("android.intent.extra.durationLimit", i);
                    new BdpActivityResultRequest(activity).startForResult(intent, 106, callback);
                }
            }
        });
    }
}
