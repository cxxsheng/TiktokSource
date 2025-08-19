package com.ss.android.socialbase.appdownloader.notification;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes35.dex */
public class NotificationIconCache {
    public static int MAX_CACHE_ICON_COUNT = 8;
    public static volatile NotificationIconCache sInstance;
    public IconLRUCache<Integer, Bitmap> mIconCache;

    public NotificationIconCache() {
        int i = MAX_CACHE_ICON_COUNT;
        this.mIconCache = new IconLRUCache<>(i, i / 2);
    }

    public static NotificationIconCache inst() {
        if (sInstance == null) {
            synchronized (NotificationIconCache.class) {
                if (sInstance == null) {
                    sInstance = new NotificationIconCache();
                }
            }
        }
        return sInstance;
    }

    /* loaded from: classes27.dex */
    public static class IconLRUCache<K, T> extends LinkedHashMap<K, T> {
        public final int mMaxSize;

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, T> entry) {
            if (size() > this.mMaxSize) {
                return true;
            }
            return false;
        }

        public IconLRUCache(int i, int i2) {
            super(i2, 0.75f, true);
            this.mMaxSize = i;
        }
    }

    public Bitmap getAppIconByInfoId(int i) {
        return this.mIconCache.get(Integer.valueOf(i));
    }

    public static ByteArrayOutputStream cloneInputStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i > -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream;
            }
        }
    }

    public void putAppIcon(int i, Bitmap bitmap) {
        this.mIconCache.put(Integer.valueOf(i), bitmap);
    }

    public void parseAndCacheIcon(final int i, final String str) {
        if (!TextUtils.isEmpty(str) && getAppIconByInfoId(i) == null) {
            DownloadComponentManager.getIOThreadExecutor().submit(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.notification.NotificationIconCache.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    ByteArrayOutputStream byteArrayOutputStreamCloneInputStream;
                    ByteArrayInputStream byteArrayInputStream;
                    Closeable closeable;
                    InputStream inputStream;
                    ByteArrayInputStream byteArrayInputStream2;
                    try {
                        try {
                            IDownloadHttpConnection iDownloadHttpConnectionDownloadWithConnection = DownloadComponentManager.downloadWithConnection(true, 0, str, null);
                            if (iDownloadHttpConnectionDownloadWithConnection == null) {
                                DownloadUtils.safeClose(null, null, null, null);
                                return;
                            }
                            inputStream = iDownloadHttpConnectionDownloadWithConnection.getInputStream();
                            try {
                                byteArrayOutputStreamCloneInputStream = NotificationIconCache.cloneInputStream(inputStream);
                                try {
                                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStreamCloneInputStream.toByteArray());
                                    try {
                                        byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStreamCloneInputStream.toByteArray());
                                        try {
                                            BitmapFactory.Options options = new BitmapFactory.Options();
                                            options.inJustDecodeBounds = true;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(byteArrayInputStream, null, options);
                                            int iDp2px = AppDownloadUtils.dp2px(DownloadComponentManager.getAppContext(), 44.0f);
                                            options.inSampleSize = NotificationIconCache.getFitInSampleSize(iDp2px, iDp2px, options);
                                            options.inJustDecodeBounds = false;
                                            NotificationIconCache.this.mIconCache.put(Integer.valueOf(i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(byteArrayInputStream2, null, options));
                                            DownloadUtils.safeClose(inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream, byteArrayInputStream2);
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.no.NotificationIconCache$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            DownloadUtils.safeClose(inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream, byteArrayInputStream2);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        byteArrayInputStream2 = null;
                                    } catch (Throwable th) {
                                        th = th;
                                        closeable = null;
                                        DownloadUtils.safeClose(inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream, closeable);
                                        throw th;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    byteArrayInputStream2 = null;
                                    byteArrayInputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    closeable = null;
                                    byteArrayInputStream = null;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                byteArrayInputStream = null;
                                byteArrayInputStream2 = null;
                                byteArrayOutputStreamCloneInputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                byteArrayInputStream = null;
                                closeable = null;
                                byteArrayOutputStreamCloneInputStream = null;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        byteArrayOutputStreamCloneInputStream = null;
                        byteArrayInputStream = null;
                        byteArrayInputStream2 = null;
                        inputStream = null;
                    } catch (Throwable th5) {
                        th = th5;
                        byteArrayOutputStreamCloneInputStream = null;
                        byteArrayInputStream = null;
                        closeable = null;
                        inputStream = null;
                    }
                }
            });
        }
    }

    public static int getFitInSampleSize(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        if (i3 <= i && options.outHeight <= i2) {
            return 1;
        }
        return Math.min(Math.round(i3 / i), Math.round(options.outHeight / i2));
    }
}
