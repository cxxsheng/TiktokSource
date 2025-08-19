package com.bytedance.minigame.merge.appbase.media.chooser.adapter;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.util.LruCache;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;

/* loaded from: classes30.dex */
public class VideoThumbLoader {
    public static LruCache<String, Bitmap> lruCache;

    public static class BobAsyncTask extends PthreadAsyncTask<String, Void, Bitmap> {
        public WeakReference<ImageView> imgViewRef;
        public String path;

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            ImageView imageView = this.imgViewRef.get();
            if (imageView != null) {
                imageView.setImageBitmap(null);
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap bitmap) {
            ImageView imageView = this.imgViewRef.get();
            if (imageView != null && this.path.equals(imageView.getTag(R.id.ax_))) {
                imageView.setImageBitmap(bitmap);
            }
        }

        @Override // android.os.AsyncTask
        public Bitmap doInBackground(String... strArr) {
            Bitmap bitmap = null;
            try {
                Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strArr[0], 1);
                try {
                    ThumbnailUtils.extractThumbnail(bitmapCreateVideoThumbnail, 192, 192);
                    if (bitmapCreateVideoThumbnail == null) {
                        return null;
                    }
                    if (VideoThumbLoader.getVideoThumbToCache(strArr[0]) == null) {
                        VideoThumbLoader.addVideoThumbToCache(this.path, bitmapCreateVideoThumbnail);
                        return bitmapCreateVideoThumbnail;
                    }
                    return bitmapCreateVideoThumbnail;
                } catch (Exception e) {
                    e = e;
                    bitmap = bitmapCreateVideoThumbnail;
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.ada.vid92", "doinba", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.stacktrace(6, "VideoThumbLoader", e.getStackTrace());
                    return bitmap;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }

        public BobAsyncTask(ImageView imageView, String str) {
            this.imgViewRef = new WeakReference<>(imageView);
            this.path = str;
        }
    }

    public VideoThumbLoader() {
        int iMaxMemory = ((int) Runtime.getRuntime().maxMemory()) / 4;
        if (lruCache == null) {
            lruCache = new LruCache<String, Bitmap>(iMaxMemory) { // from class: com.bytedance.minigame.merge.appbase.media.chooser.adapter.VideoThumbLoader.1
                @Override // android.util.LruCache
                public int sizeOf(String str, Bitmap bitmap) {
                    return bitmap.getByteCount();
                }
            };
        }
    }

    public static Bitmap getVideoThumbToCache(String str) {
        return lruCache.get(str);
    }

    public static void addVideoThumbToCache(String str, Bitmap bitmap) {
        if (getVideoThumbToCache(str) == null) {
            lruCache.put(str, bitmap);
        }
    }

    public void showThumb(String str, ImageView imageView) {
        if (getVideoThumbToCache(str) == null) {
            imageView.setTag(R.id.ax_, str);
            AsyncTaskHook.execute(new BobAsyncTask(imageView, str), str);
        } else {
            imageView.setImageBitmap(getVideoThumbToCache(str));
        }
    }
}
