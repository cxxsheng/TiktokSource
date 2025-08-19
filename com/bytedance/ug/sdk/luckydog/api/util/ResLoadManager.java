package com.bytedance.ug.sdk.luckydog.api.util;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager;
import java.io.File;
import org.json.JSONException;

/* loaded from: classes37.dex */
public class ResLoadManager {
    public static Bitmap getBitmapByGeckoUrl(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strLIZ = LIZ(str);
        if (TextUtils.isEmpty(strLIZ)) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLIZ);
    }

    public static String getGeckoResPath(String str) throws JSONException {
        String geckoOfflinePath;
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LuckyDogApiConfigManager.INSTANCE.getClass();
        ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
        if (iLuckyDogAppConfig != null && (geckoOfflinePath = iLuckyDogAppConfig.getGeckoOfflinePath(str)) != null) {
            str2 = geckoOfflinePath;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGeckoResPath() 从端上的获取gecko路径：");
        sb.append(str);
        sb.append(", geckoPath: ");
        sb.append(str2);
        LuckyDogLogger.i("ResLoadManager", StringBuilderCache.release(sb));
        LuckyDogEventHelper.onFetchGeckoEvent(!TextUtils.isEmpty(str2), str);
        return str2;
    }

    public static String LIZ(String str) throws JSONException {
        String path;
        String geckoResPath = getGeckoResPath(str);
        if (!TextUtils.isEmpty(geckoResPath)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gecko预下载了图片，path：");
            sb.append(geckoResPath);
            sb.append(", imageUrl: ");
            sb.append(str);
            LuckyDogLogger.i("ResLoadManager", StringBuilderCache.release(sb));
            return geckoResPath;
        }
        Uri uriTryGetConvertedUri = ImagePreloadManager.getInstance().tryGetConvertedUri(str);
        if (uriTryGetConvertedUri != null && (path = uriTryGetConvertedUri.getPath()) != null && new File(path).exists()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("预下载了图片，path：");
            sb2.append(path);
            sb2.append(", imageUrl: ");
            sb2.append(str);
            LuckyDogLogger.i("ResLoadManager", StringBuilderCache.release(sb2));
            return path;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("图片本地不存在！！！imageUrl: ");
        sb3.append(str);
        LuckyDogLogger.i("ResLoadManager", StringBuilderCache.release(sb3));
        return null;
    }

    public static void showImageWhenUrlLoaded(final ImageView imageView, String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("imageUrl: ");
        sb.append(str);
        LuckyDogLogger.d("ResLoadManager", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strLIZ = LIZ(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("imagePath: ");
        sb2.append(strLIZ);
        LuckyDogLogger.d("ResLoadManager", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(strLIZ)) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLIZ);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled()) {
                imageView.setVisibility(0);
                imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                return;
            }
            return;
        }
        ImagePreloadManager.getInstance().downloadImage(str, new ImagePreloadManager.Callback() { // from class: X.0gES
            @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
            public final void onError() {
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
            public final void onSuccess(String str2) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2;
                if (!TextUtils.isEmpty(str2) && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str2)) != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2.isRecycled()) {
                    imageView.setVisibility(0);
                    imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2);
                }
            }
        });
    }
}
