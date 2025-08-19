package com.ss.android.ugc.aweme.openplatform.helper;

import X.C0LJ9;
import X.C0LJF;
import X.C0LJH;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.network.AuthApi;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import com.ss.bduploader.BDMediaDataReader;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.InterruptedIOException;
import java.util.zip.CRC32;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImageXUploadHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Function1 onSuccess, final Function2 onFail) throws Throwable {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        AuthApi.LIZ.getClass();
        C0LJ9.LIZ().getImageUploadToken().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C0LJH>() { // from class: X.0L1F
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                C535900KtF.LIZJ("AUTH_ImageXUploadHelper", String.valueOf(d), null);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C0LJH t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                onSuccess.invoke(t2);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                onFail.invoke(-1, e.getMessage());
                C535900KtF.LIZJ("AUTH_ImageXUploadHelper", String.valueOf(e), null);
            }
        });
    }

    public static void LIZJ(UploadImageConfig uploadImageConfig, String imageUrl, C0LJF listener) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (uploadImageConfig != null) {
            LIZIZ(uploadImageConfig, imageUrl, listener);
        } else {
            LIZ(new ALambdaS137S1100000_12(imageUrl, listener, 61), new ALambdaS949S0100000_12(listener, 36));
        }
    }

    public static void LIZIZ(UploadImageConfig uploadImageConfig, String str, final C0LJF c0ljf) {
        final BDImageXUploader bDImageXUploader = new BDImageXUploader();
        if (uploadImageConfig != null) {
            bDImageXUploader.setTopAccessKey(uploadImageConfig.j.getAccessKeyId());
            bDImageXUploader.setTopSecretKey(uploadImageConfig.j.getSecretAccessKey());
            bDImageXUploader.setTopSessionToken(uploadImageConfig.j.getSessionToken());
            bDImageXUploader.setServiceID(uploadImageConfig.j.getSpaceName());
            bDImageXUploader.setUploadDomain(uploadImageConfig.c);
        }
        bDImageXUploader.setNetworkType(403, 0);
        bDImageXUploader.setNetworkType(404, 1);
        bDImageXUploader.setMediaDataReader(new BDMediaDataReader() { // from class: X.19rz
            public long LIZ;

            @Override // com.ss.bduploader.BDMediaDataReader
            public final int close(int i) {
                return 0;
            }

            @Override // com.ss.bduploader.BDMediaDataReader
            public final int read(int i, long j, byte[] bArr, int i2) {
                return -1;
            }

            @Override // com.ss.bduploader.BDMediaDataReader
            public final int open(int i) {
                if (this.LIZ > 0) {
                    return 1;
                }
                try {
                    this.LIZ = Os.lseek(null, 0L, OsConstants.SEEK_END);
                    return 1;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.h.bdm", "op", "java/lang/Throwable", ProfileManager.VERSION);
                    return -1;
                }
            }

            @Override // com.ss.bduploader.BDMediaDataReader
            public final long getValue(int i, int i2) throws ErrnoException, InterruptedIOException {
                if (this.LIZ <= 0) {
                    open(i);
                }
                if (i2 == 0) {
                    return this.LIZ;
                }
                if (i2 != 1) {
                    return 0L;
                }
                long j = this.LIZ;
                CRC32 crc32 = new CRC32();
                try {
                    Os.lseek(null, 0L, OsConstants.SEEK_SET);
                    byte[] bArr = new byte[2048];
                    long j2 = 0;
                    while (j2 < j) {
                        Os.read(null, bArr, 0, 2048);
                        j2 += 2048;
                        crc32.update(bArr, 0, 2048 - ((int) Math.max(0L, j2 - j)));
                    }
                    return crc32.getValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.h.bdm", "rea1gcrcboff1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return -1L;
                }
            }
        }, 1);
        if (BoeUtils.inst().isEnableBoe()) {
            bDImageXUploader.setOpenBoe(true);
        }
        bDImageXUploader.setFilePath(1, new String[]{str});
        bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.0LJE
            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final int imageXUploadCheckNetState(int i, int i2) {
                return i;
            }

            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final void onLog(int i, int i2, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("what: ");
                sb.append(i);
                sb.append(", code: ");
                sb.append(i2);
                sb.append(", info: ");
                sb.append(str2);
                C535900KtF.LIZ("AUTH_ImageXUploadHelper", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
                if (i != 0) {
                    String str2 = null;
                    Long lValueOf = null;
                    if (i != 6) {
                        if (i == 7) {
                            C0LJF c0ljf2 = c0ljf;
                            if (bDImageXInfo != null) {
                                lValueOf = Long.valueOf(bDImageXInfo.mErrorCode);
                            }
                            c0ljf2.LIZ(lValueOf, "");
                            return;
                        }
                        return;
                    }
                    C0LJF c0ljf3 = c0ljf;
                    if (bDImageXInfo != null) {
                        str2 = bDImageXInfo.mImageTosKey;
                    }
                    c0ljf3.LIZIZ(str2);
                    return;
                }
                bDImageXUploader.close();
            }
        });
        bDImageXUploader.start();
    }
}
