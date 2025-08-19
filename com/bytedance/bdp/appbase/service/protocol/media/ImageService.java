package com.bytedance.bdp.appbase.service.protocol.media;

import android.app.Activity;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpMediaEntity;
import com.bytedance.bdp.appbase.service.protocol.media.entity.ImageInfo;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ImageService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public interface ResultCallback<T> {
        void onFailed(int i, String str);

        void onSucceed(T t2);
    }

    public interface ResultLessCallback {
        void onFailed(int i, String str, ResultType resultType);

        void onSucceed();
    }

    public abstract void base64ToTempFilePath(String str, String str2, ResultCallback<String> resultCallback);

    public abstract void chooseImages(Activity activity, int i, BdpAlbumConfig bdpAlbumConfig, ResultCallback<List<BdpMediaEntity>> resultCallback);

    public abstract void compressImage(List<String> list, int i, ResultCallback<List<String>> resultCallback);

    public abstract Bitmap compressImagePathToBitmap(String str, int i, int i2, int i3, int i4);

    public abstract void getImageInfoAsync(String str, ResultCallback<ImageInfo> resultCallback);

    public abstract ImageInfo getImageInfoSync(String str);

    public abstract void previewImage(String str, List<String> list, Integer num, String str2, boolean z, ResultCallback<List<Integer>> resultCallback);

    public abstract void saveImageToAlbum(String str, ResultLessCallback resultLessCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
