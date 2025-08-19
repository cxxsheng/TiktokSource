package com.bytedance.minigame.merge.appbase.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.io.IOException;

/* loaded from: classes30.dex */
public class BdpFileChooseHandlerImpl implements BdpFileChooseHandler {
    public Activity mActivity;
    public boolean mActivityNotFound;
    public String mCameraFilePath;
    public ValueCallback<Uri[]> mUploadCallback;

    private Intent createSoundRecorderIntent() {
        return new Intent("android.provider.MediaStore.RECORD_SOUND");
    }

    public Intent createCamcorderIntent() {
        return new Intent("android.media.action.VIDEO_CAPTURE");
    }

    private Intent createDefaultOpenableIntent() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        Intent intentCreateChooserIntent = createChooserIntent(createCameraIntent(), createCamcorderIntent(), createSoundRecorderIntent());
        intentCreateChooserIntent.putExtra("android.intent.extra.INTENT", intent);
        return intentCreateChooserIntent;
    }

    private Intent createCameraIntent() throws IOException {
        Uri uriFromFile;
        Application application = BdpBaseApp.getApplication();
        File ctxCacheDir = MglStorageUtils.getCtxCacheDir(application, "tmp-images");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        File file = new File(ctxCacheDir, StringBuilderCache.release(sb));
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.bdp125", "ccamint2", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BdpFileChooseHandlerImp", e);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = FileProvider.getUriForFile(application, HostAppInfoUtil.getHostInfo().getFileProvider(), file);
        } else {
            uriFromFile = Uri.fromFile(file);
        }
        this.mCameraFilePath = file.getAbsolutePath();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriFromFile);
        return intent;
    }

    public BdpFileChooseHandlerImpl(Activity activity) {
        this.mActivity = activity;
    }

    private Intent createOpenableIntent(String str) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(str);
        return intent;
    }

    private Intent createChooserIntent(Intent... intentArr) {
        Intent intent = new Intent("android.intent.action.CHOOSER");
        intent.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        intent.putExtra("android.intent.extra.TITLE", UIUtils.getString(this.mActivity, R.string.__res_0x7f115c86));
        return intent;
    }

    public void setResult(Uri uri) {
        if (this.mUploadCallback != null) {
            if (uri != null && uri.getPath() != null && !uri.getPath().isEmpty()) {
                if ("file".equalsIgnoreCase(uri.getScheme()) && isFileInAppSandbox(uri.getPath(), BdpBaseApp.getApplication()).booleanValue()) {
                    this.mUploadCallback.onReceiveValue(new Uri[0]);
                } else {
                    this.mUploadCallback.onReceiveValue(new Uri[]{uri});
                }
            } else {
                this.mUploadCallback.onReceiveValue(new Uri[0]);
            }
        }
        this.mUploadCallback = null;
        this.mActivityNotFound = false;
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpFileChooseHandler
    public void openFileChooser(ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        openFileChooser(valueCallback, fileChooserParams.getAcceptTypes());
    }

    private void startActivity(Intent intent, int i) {
        new BdpActivityResultRequest(this.mActivity).startForResult(intent, i, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpFileChooseHandlerImpl.2
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i2, int i3, Intent intent2) {
                if (i3 == Integer.MIN_VALUE) {
                    BdpFileChooseHandlerImpl bdpFileChooseHandlerImpl = BdpFileChooseHandlerImpl.this;
                    bdpFileChooseHandlerImpl.mActivityNotFound = true;
                    new BdpActivityResultRequest(bdpFileChooseHandlerImpl.mActivity).startForResult(BdpFileChooseHandlerImpl.this.createCamcorderIntent(), i2, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpFileChooseHandlerImpl.2.1
                        @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                        public void onActivityResult(int i4, int i5, Intent intent3) {
                            BdpFileChooseHandlerImpl.this.onResult(i5, intent3);
                        }
                    });
                    return;
                }
                BdpFileChooseHandlerImpl.this.onResult(i3, intent2);
            }
        });
    }

    private Boolean isFileInAppSandbox(String str, Context context) {
        boolean z;
        try {
            String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null).getParent()).getAbsolutePath();
            String absolutePath2 = new File(context.getApplicationInfo().dataDir).getAbsolutePath();
            if (!str.startsWith(absolutePath) && !str.startsWith(absolutePath2)) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.bdp125", "isFileInAppSandbox", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFileInAppSandbox is exception ");
            sb.append(e);
            BdpLogger.e("BdpFileChooseHandlerImp", StringBuilderCache.release(sb));
            return Boolean.FALSE;
        }
    }

    private void openFileChooser(ValueCallback<Uri[]> valueCallback, String[] strArr) {
        if (this.mUploadCallback != null) {
            return;
        }
        this.mUploadCallback = valueCallback;
        String str = strArr[0];
        this.mCameraFilePath = null;
        if (str.equals("image/*")) {
            Intent intentCreateChooserIntent = createChooserIntent(createCameraIntent());
            intentCreateChooserIntent.putExtra("android.intent.extra.INTENT", createOpenableIntent("image/*"));
            startActivity(intentCreateChooserIntent, 11);
        } else if (str.equals("video/*")) {
            Intent intentCreateChooserIntent2 = createChooserIntent(createCamcorderIntent());
            intentCreateChooserIntent2.putExtra("android.intent.extra.INTENT", createOpenableIntent("video/*"));
            startActivity(intentCreateChooserIntent2, 11);
        } else {
            if (str.equals("audio/*")) {
                Intent intentCreateChooserIntent3 = createChooserIntent(createSoundRecorderIntent());
                intentCreateChooserIntent3.putExtra("android.intent.extra.INTENT", createOpenableIntent("audio/*"));
                startActivity(intentCreateChooserIntent3, 11);
                return;
            }
            startActivity(createDefaultOpenableIntent(), 11);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResult(int r7, android.content.Intent r8) {
        /*
            r6 = this;
            r5 = 0
            r3 = 0
            if (r7 != 0) goto Le
            boolean r0 = r6.mActivityNotFound
            if (r0 == 0) goto Le
            r6.mActivityNotFound = r5
            r6.setResult(r3)
            return
        Le:
            r0 = -1
            if (r8 == 0) goto L19
            if (r7 != r0) goto L19
            android.net.Uri r3 = r8.getData()
            if (r3 != 0) goto L38
        L19:
            if (r7 != r0) goto L38
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r6.mCameraFilePath
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L38
            android.net.Uri r3 = android.net.Uri.fromFile(r1)
            android.app.Activity r2 = r6.mActivity
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.MEDIA_SCANNER_SCAN_FILE"
            r1.<init>(r0, r3)
            r2.sendBroadcast(r1)
        L38:
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            int r2 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r2 < r1) goto Lc8
            android.app.Application r0 = com.bytedance.bdp.appbase.BdpBaseApp.getApplication()
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()
            int r0 = r0.targetSdkVersion
            if (r0 < r1) goto Lc8
            r0 = 34
            if (r2 < r0) goto L58
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            r4.add(r0)
        L58:
            java.lang.String r0 = "android.intent.extra.INTENT"
            java.lang.String r1 = r8.getStringExtra(r0)
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case -661257167: goto Laa;
                case 452781974: goto Lb3;
                case 1911932022: goto Lbe;
                default: goto L68;
            }
        L68:
            r5 = -1
        L69:
            java.lang.String r2 = "android.permission.READ_MEDIA_AUDIO"
            java.lang.String r1 = "android.permission.READ_MEDIA_VIDEO"
            java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
            switch(r5) {
                case 0: goto L9e;
                case 1: goto La2;
                case 2: goto La6;
                default: goto L72;
            }
        L72:
            r4.add(r0)
            r4.add(r1)
            r4.add(r2)
        L7b:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.byted.mgl.merge.service.api.privacy.IMglPrivacyService> r0 = com.byted.mgl.merge.service.api.privacy.IMglPrivacyService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.byted.mgl.merge.service.api.privacy.IMglPrivacyService r0 = (com.byted.mgl.merge.service.api.privacy.IMglPrivacyService) r0
            com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission r5 = r0.getPermissionDelegate()
            android.app.Activity r2 = r6.mActivity
            com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil r1 = com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil.INSTANCE
            java.lang.String r0 = "pe.c_s.chooser"
            java.lang.String r1 = r1.getPermitToken(r0)
            com.bytedance.minigame.merge.appbase.media.BdpFileChooseHandlerImpl$1 r0 = new com.bytedance.minigame.merge.appbase.media.BdpFileChooseHandlerImpl$1
            r0.<init>()
            r5.requestPermissions(r2, r1, r4, r0)
            return
        L9e:
            r4.add(r2)
            goto L7b
        La2:
            r4.add(r1)
            goto L7b
        La6:
            r4.add(r0)
            goto L7b
        Laa:
            java.lang.String r0 = "audio/*"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L69
            goto L68
        Lb3:
            java.lang.String r0 = "video/*"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L68
            r5 = 1
            goto L69
        Lbe:
            java.lang.String r0 = "image/*"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L68
            r5 = 2
            goto L69
        Lc8:
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            r4.add(r0)
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.media.BdpFileChooseHandlerImpl.onResult(int, android.content.Intent):void");
    }
}
