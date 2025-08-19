package com.ss.android.downloadlib.addownload.compliance;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.Chain;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.LruCache;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BitmapCache extends LruCache<Long, Bitmap> {
    public final Map<Long, SoftReference<Callback>> callbackMap;

    public interface Callback {
        void loadFinish(Bitmap bitmap);
    }

    public static class SingleTonHolder {
        public static BitmapCache INSTANCE = new BitmapCache();
    }

    public static BitmapCache getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public BitmapCache() {
        super(8, 8);
        this.callbackMap = new HashMap();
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

    public void setCallback(long j, Callback callback) {
        if (get(Long.valueOf(j)) != null) {
            callback.loadFinish(get(Long.valueOf(j)));
        } else {
            this.callbackMap.put(Long.valueOf(j), new SoftReference<>(callback));
        }
    }

    public static int getFitInSampleSize(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        if (i3 <= i && options.outHeight <= i2) {
            return 1;
        }
        return Math.min(Math.round(i3 / i), Math.round(options.outHeight / i2));
    }

    public void loadBitmap(final long j, final long j2, final String str) {
        if (get(Long.valueOf(j)) != null) {
            SoftReference<Callback> softReferenceRemove = this.callbackMap.remove(Long.valueOf(j));
            if (softReferenceRemove != null && softReferenceRemove.get() != null) {
                softReferenceRemove.get().loadFinish(get(Long.valueOf(j)));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            EventSender.sendErrorEvent(108, j2);
        } else {
            Chain.createOnIo(new Chain.IRun<Object, Object>() { // from class: com.ss.android.downloadlib.addownload.compliance.BitmapCache.2
                @Override // com.ss.android.downloadlib.utils.Chain.IRun
                /* renamed from: run */
                public Object mo769run(Object obj) throws Throwable {
                    int i;
                    InputStream inputStream;
                    ByteArrayOutputStream byteArrayOutputStreamCloneInputStream;
                    ByteArrayInputStream byteArrayInputStream;
                    ByteArrayInputStream byteArrayInputStream2;
                    BitmapFactory.Options options;
                    int i2;
                    int i3;
                    int byteCount;
                    InputStream inputStream2 = null;
                    try {
                        IDownloadHttpConnection iDownloadHttpConnectionDownloadWithConnection = DownloadComponentManager.downloadWithConnection(true, 0, str, null);
                        if (iDownloadHttpConnectionDownloadWithConnection == null) {
                            DownloadUtils.safeClose(null, null, null, null);
                            return null;
                        }
                        inputStream = iDownloadHttpConnectionDownloadWithConnection.getInputStream();
                        try {
                            byteArrayOutputStreamCloneInputStream = BitmapCache.cloneInputStream(inputStream);
                            try {
                                byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStreamCloneInputStream.toByteArray());
                                try {
                                    byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStreamCloneInputStream.toByteArray());
                                    try {
                                        try {
                                            options = new BitmapFactory.Options();
                                            options.inJustDecodeBounds = true;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(byteArrayInputStream, null, options);
                                            i2 = options.outWidth;
                                            i3 = options.outHeight;
                                        } catch (Throwable th) {
                                            th = th;
                                            i = 4;
                                            inputStream2 = inputStream;
                                            Closeable[] closeableArr = new Closeable[i];
                                            closeableArr[0] = inputStream2;
                                            closeableArr[1] = byteArrayOutputStreamCloneInputStream;
                                            closeableArr[2] = byteArrayInputStream;
                                            closeableArr[3] = byteArrayInputStream2;
                                            DownloadUtils.safeClose(closeableArr);
                                            throw th;
                                        }
                                        try {
                                            int iDp2px = ToolUtils.dp2px(GlobalInfo.getContext(), 60.0f);
                                            options.inSampleSize = BitmapCache.getFitInSampleSize(iDp2px, iDp2px, options);
                                            options.inJustDecodeBounds = false;
                                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(byteArrayInputStream2, null, options);
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.putOpt("ttdownloader_type", "load_bitmap");
                                                jSONObject.putOpt("bm_original_w", Integer.valueOf(i2));
                                                jSONObject.putOpt("bm_original_h", Integer.valueOf(i3));
                                                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                                                    byteCount = -1;
                                                } else {
                                                    byteCount = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getByteCount();
                                                }
                                                jSONObject.putOpt("bm_bytes", Integer.valueOf(byteCount));
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                            try {
                                                AdEventHandler.getInstance().sendUnityEvent("ttd_pref_monitor", jSONObject, j2);
                                                BitmapCache.this.put(Long.valueOf(j), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                                                DownloadUtils.safeClose(inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream, byteArrayInputStream2);
                                                return null;
                                            } catch (Exception e2) {
                                                e = e2;
                                                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                TTDownloaderMonitor.inst().monitorException(e, "BitmapCache loadBitmap");
                                                DownloadUtils.safeClose(inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream, byteArrayInputStream2);
                                                return null;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            inputStream2 = inputStream;
                                            i = 4;
                                            Closeable[] closeableArr2 = new Closeable[i];
                                            closeableArr2[0] = inputStream2;
                                            closeableArr2[1] = byteArrayOutputStreamCloneInputStream;
                                            closeableArr2[2] = byteArrayInputStream;
                                            closeableArr2[3] = byteArrayInputStream2;
                                            DownloadUtils.safeClose(closeableArr2);
                                            throw th;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    byteArrayInputStream2 = null;
                                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    TTDownloaderMonitor.inst().monitorException(e, "BitmapCache loadBitmap");
                                    DownloadUtils.safeClose(inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream, byteArrayInputStream2);
                                    return null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    i = 4;
                                    inputStream2 = inputStream;
                                    byteArrayInputStream2 = null;
                                    Closeable[] closeableArr22 = new Closeable[i];
                                    closeableArr22[0] = inputStream2;
                                    closeableArr22[1] = byteArrayOutputStreamCloneInputStream;
                                    closeableArr22[2] = byteArrayInputStream;
                                    closeableArr22[3] = byteArrayInputStream2;
                                    DownloadUtils.safeClose(closeableArr22);
                                    throw th;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                byteArrayInputStream = null;
                                byteArrayInputStream2 = null;
                                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                TTDownloaderMonitor.inst().monitorException(e, "BitmapCache loadBitmap");
                                DownloadUtils.safeClose(inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream, byteArrayInputStream2);
                                return null;
                            } catch (Throwable th4) {
                                th = th4;
                                i = 4;
                                inputStream2 = inputStream;
                                byteArrayInputStream = null;
                                byteArrayInputStream2 = null;
                                Closeable[] closeableArr222 = new Closeable[i];
                                closeableArr222[0] = inputStream2;
                                closeableArr222[1] = byteArrayOutputStreamCloneInputStream;
                                closeableArr222[2] = byteArrayInputStream;
                                closeableArr222[3] = byteArrayInputStream2;
                                DownloadUtils.safeClose(closeableArr222);
                                throw th;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            byteArrayOutputStreamCloneInputStream = null;
                            byteArrayInputStream = null;
                            byteArrayInputStream2 = null;
                            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.BitmapCache$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            TTDownloaderMonitor.inst().monitorException(e, "BitmapCache loadBitmap");
                            DownloadUtils.safeClose(inputStream, byteArrayOutputStreamCloneInputStream, byteArrayInputStream, byteArrayInputStream2);
                            return null;
                        } catch (Throwable th5) {
                            th = th5;
                            i = 4;
                            inputStream2 = inputStream;
                            byteArrayOutputStreamCloneInputStream = null;
                            byteArrayInputStream = null;
                            byteArrayInputStream2 = null;
                            Closeable[] closeableArr2222 = new Closeable[i];
                            closeableArr2222[0] = inputStream2;
                            closeableArr2222[1] = byteArrayOutputStreamCloneInputStream;
                            closeableArr2222[2] = byteArrayInputStream;
                            closeableArr2222[3] = byteArrayInputStream2;
                            DownloadUtils.safeClose(closeableArr2222);
                            throw th;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        inputStream = null;
                    } catch (Throwable th6) {
                        th = th6;
                        i = 4;
                    }
                }
            }, null).nextOnMain(new Chain.IRun<Object, Object>() { // from class: com.ss.android.downloadlib.addownload.compliance.BitmapCache.1
                @Override // com.ss.android.downloadlib.utils.Chain.IRun
                /* renamed from: run */
                public Object mo769run(Object obj) {
                    SoftReference<Callback> softReferenceRemove2 = BitmapCache.this.callbackMap.remove(Long.valueOf(j));
                    if (softReferenceRemove2 != null && softReferenceRemove2.get() != null) {
                        softReferenceRemove2.get().loadFinish(BitmapCache.this.get(Long.valueOf(j)));
                        return null;
                    }
                    return null;
                }
            }).start();
        }
    }
}
