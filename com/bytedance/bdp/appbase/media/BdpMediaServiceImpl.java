package com.bytedance.bdp.appbase.media;

import X.C0J12;
import X.C0JUP;
import X.C1781560wLv;
import X.C1781670wM6;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.media.BdpChooseImageCallback;
import com.bytedance.bdp.appbase.media.BdpChooseMediaCallback;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.media.chooser.BdpMediaPickActivity;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.bdp.serviceapi.defaults.image.BdpMediaPickConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class BdpMediaServiceImpl implements BdpMediaService {
    @Override // com.bytedance.bdp.appbase.media.BdpMediaService
    public final C0J12 createChooseFileHandler(Activity activity) {
        return new C1781560wLv(activity);
    }

    @Override // com.bytedance.bdp.appbase.media.BdpMediaService
    public final void openImageCapture(Activity activity, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        C1781670wM6.LIZIZ(activity, new BdpActivityResultRequest.Callback() { // from class: X.0wMH
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) {
                if (i2 == -1) {
                    ArrayList arrayList = new ArrayList();
                    String str = BdpMediaPickConfig.currentCameraPhotoPath;
                    if (!TextUtils.isEmpty(str)) {
                        File file = new File(str);
                        if (file.exists()) {
                            arrayList.add(new BdpMediaEntity(str, file.getName(), file.length(), 1));
                            bdpChooseMediaCallback.onSuccess(arrayList);
                            return;
                        }
                        BdpChooseMediaCallback bdpChooseMediaCallback2 = bdpChooseMediaCallback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file not exist path:");
                        sb.append(str);
                        bdpChooseMediaCallback2.onFail(3, StringBuilderCache.release(sb));
                        return;
                    }
                    bdpChooseMediaCallback.onFail(3, "file path is empty");
                    return;
                }
                bdpChooseMediaCallback.onCancel();
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.media.BdpMediaService
    public final void openVideoCapture(Activity activity, int i, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        C1781670wM6.LIZJ(activity, i, new BdpActivityResultRequest.Callback() { // from class: X.0wMG
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i2, int i3, Intent intent) {
                if (i3 == -1) {
                    ArrayList arrayList = new ArrayList();
                    String str = BdpMediaPickConfig.currentCameraVideoPath;
                    if (!TextUtils.isEmpty(str)) {
                        File file = new File(str);
                        if (file.exists()) {
                            arrayList.add(new BdpMediaEntity(str, file.getName(), file.length(), 2));
                            bdpChooseMediaCallback.onSuccess(arrayList);
                            return;
                        }
                        BdpChooseMediaCallback bdpChooseMediaCallback2 = bdpChooseMediaCallback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file not exist path:");
                        sb.append(str);
                        bdpChooseMediaCallback2.onFail(3, StringBuilderCache.release(sb));
                        return;
                    }
                    bdpChooseMediaCallback.onFail(3, "file path is empty");
                    return;
                }
                bdpChooseMediaCallback.onCancel();
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.media.BdpMediaService
    public void startMediaPickActivity(Activity activity, BdpAlbumConfig bdpAlbumConfig, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        Intent intent = new Intent(activity, (Class<?>) BdpMediaPickActivity.class);
        intent.putExtra("select_mode", bdpAlbumConfig.getPickMediaType());
        intent.putExtra("max_select_duration", bdpAlbumConfig.getMaxDuration());
        intent.putExtra("max_select_size", 2147483647L);
        intent.putExtra("max_select_count", bdpAlbumConfig.getSelectMaxCount());
        ActivityUtil.startActivityWithResultCallback(activity, intent, new BdpActivityResultRequest.Callback() { // from class: X.0wMI
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent2) {
                if (i2 == 19901026 && intent2 != null) {
                    ArrayList parcelableArrayListExtra = intent2.getParcelableArrayListExtra("select_result");
                    if (bdpChooseMediaCallback != null) {
                        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                            bdpChooseMediaCallback.onSuccess(parcelableArrayListExtra);
                            return;
                        } else {
                            bdpChooseMediaCallback.onCancel();
                            return;
                        }
                    }
                    return;
                }
                bdpChooseMediaCallback.onFail(3, "error");
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.media.BdpMediaService
    public void chooseImage(Activity activity, int i, boolean z, boolean z2, final BdpChooseImageCallback bdpChooseImageCallback) {
        if (z2 && !z) {
            C1781670wM6.LIZIZ(activity, new BdpActivityResultRequest.Callback() { // from class: X.0wMJ
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i2, int i3, Intent intent) {
                    if (i3 == -1) {
                        ArrayList arrayList = new ArrayList();
                        String str = BdpMediaPickConfig.currentCameraPhotoPath;
                        if (!TextUtils.isEmpty(str)) {
                            File file = new File(str);
                            if (file.exists()) {
                                arrayList.add(new BdpMediaEntity(str, file.getName(), file.length(), 1));
                                bdpChooseImageCallback.onSuccess(arrayList);
                                return;
                            }
                            BdpChooseImageCallback bdpChooseImageCallback2 = bdpChooseImageCallback;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file not exist path:");
                            sb.append(str);
                            bdpChooseImageCallback2.onFail(StringBuilderCache.release(sb));
                            return;
                        }
                        bdpChooseImageCallback.onFail("file path is empty");
                        return;
                    }
                    bdpChooseImageCallback.onCancel();
                }
            });
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) BdpMediaPickActivity.class);
        intent.putExtra("select_mode", 100);
        intent.putExtra("max_select_size", 2147483647L);
        intent.putExtra("max_select_count", i);
        if (z2 || !z) {
            intent.putExtra("camera_type", 1);
        }
        ActivityUtil.startActivityWithResultCallback(activity, intent, new BdpActivityResultRequest.Callback() { // from class: X.0wMK
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i2, int i3, Intent intent2) {
                if (i3 == 19901026 && intent2 != null) {
                    ArrayList parcelableArrayListExtra = intent2.getParcelableArrayListExtra("select_result");
                    if (bdpChooseImageCallback != null) {
                        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                            bdpChooseImageCallback.onSuccess(parcelableArrayListExtra);
                            return;
                        } else {
                            bdpChooseImageCallback.onCancel();
                            return;
                        }
                    }
                    return;
                }
                bdpChooseImageCallback.onFail("error");
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.media.BdpMediaService
    public final void chooseVideo(Activity activity, int i, boolean z, boolean z2, C0JUP c0jup) {
        if (z2 && !z) {
            C1781670wM6.LIZJ(activity, i, new BdpActivityResultRequest.Callback() { // from class: X.0wMF
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i2, int i3, Intent intent) {
                    if (i3 == -1) {
                        ArrayList arrayList = new ArrayList();
                        String str = BdpMediaPickConfig.currentCameraVideoPath;
                        if (!TextUtils.isEmpty(str)) {
                            File file = new File(str);
                            if (file.exists()) {
                                arrayList.add(new BdpMediaEntity(str, file.getName(), file.length(), 2));
                                throw null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file not exist path:");
                            sb.append(str);
                            StringBuilderCache.release(sb);
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
            });
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) BdpMediaPickActivity.class);
        intent.putExtra("select_mode", 102);
        intent.putExtra("max_select_size", 2147483647L);
        intent.putExtra("max_select_count", 1);
        if (z2 || !z) {
            intent.putExtra("camera_type", 2);
        }
        ActivityUtil.startActivityWithResultCallback(activity, intent, new BdpActivityResultRequest.Callback() { // from class: X.0wML
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i2, int i3, Intent intent2) {
                if (i3 == 19901026 && intent2 != null) {
                    intent2.getParcelableArrayListExtra("select_result");
                    return;
                }
                throw null;
            }
        });
    }
}
