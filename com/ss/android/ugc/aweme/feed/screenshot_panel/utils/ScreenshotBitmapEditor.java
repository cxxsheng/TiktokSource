package com.ss.android.ugc.aweme.feed.screenshot_panel.utils;

import X.C3260018d;
import X.C464000I1j;
import X.RunnableC1223930hqW;
import Y.AConsumerS113S0100000_26;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS7S2201000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ScreenshotBitmapEditor {
    public static BehaviorSubject<Pair<Bitmap, Bitmap>> LIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final long LJ;
    public static final ScreenshotBitmapEditor INSTANCE = new ScreenshotBitmapEditor();
    public static final List<Disposable> LIZIZ = new ArrayList();

    static {
        long j;
        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        int fixedScreenWidth = ScreenUtils.getFixedScreenWidth(currentActivity);
        int fullScreenHeight = ScreenUtils.getFullScreenHeight(currentActivity);
        int iLIZ = C464000I1j.LIZ(currentActivity);
        if (iLIZ != 2) {
            if (iLIZ != 3) {
                j = 1500;
            } else {
                j = 500;
            }
        } else {
            j = 1000;
        }
        LJ = j;
        LIZLLL = fullScreenHeight;
        LIZJ = fixedScreenWidth;
    }

    public final void release() {
        Bitmap second;
        Bitmap first;
        for (Disposable disposable : LIZIZ) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        ((ArrayList) LIZIZ).clear();
        BehaviorSubject<Pair<Bitmap, Bitmap>> behaviorSubject = LIZ;
        if (behaviorSubject != null) {
            Pair<Bitmap, Bitmap> value = behaviorSubject.getValue();
            if (value != null && (first = value.getFirst()) != null) {
                first.recycle();
            }
            Pair<Bitmap, Bitmap> value2 = behaviorSubject.getValue();
            if (value2 != null && (second = value2.getSecond()) != null) {
                second.recycle();
            }
        }
        LIZ = null;
    }

    public static void LIZJ(long j, Function0 function0) {
        if (j == 0) {
            QExecutor.INSTANCE.LIZIZ().post(new RunnableC1223930hqW(function0));
        } else {
            QExecutor.INSTANCE.LIZIZ().postDelayed(new RunnableC1223930hqW(function0), j);
        }
    }

    public final void getCroppedBitmap(Context context, String ssKey, String ssPath, Consumer<Pair<Bitmap, Bitmap>> consumer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ssKey, "ssKey");
        Intrinsics.checkNotNullParameter(ssPath, "ssPath");
        BehaviorSubject<Pair<Bitmap, Bitmap>> behaviorSubject = LIZ;
        if (behaviorSubject != null) {
            if (consumer != null) {
                List<Disposable> list = LIZIZ;
                Disposable disposableSubscribe = behaviorSubject.subscribe(consumer, new AConsumerS113S0100000_26(AFLambdaS383S0000000_25.get$arr$(341), 21));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                ((ArrayList) list).add(disposableSubscribe);
                return;
            }
            return;
        }
        LIZ(context, ssKey, ssPath, consumer, 0);
    }

    public static Bitmap LIZIZ(int i, int i2, String absolutePath, boolean z) throws Throwable {
        int iCheckExternalStoragePermission;
        Bitmap bitmap;
        FileInputStream fileInputStream;
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (C3260018d.LIZ) {
            iCheckExternalStoragePermission = PermissionUtils.LIZ(applicationContext);
        } else {
            iCheckExternalStoragePermission = PermissionUtils.checkExternalStoragePermission(applicationContext);
        }
        FileInputStream fileInputStream2 = null;
        Throwable th = null;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        fileInputStream2 = null;
        if (iCheckExternalStoragePermission != 0) {
            return null;
        }
        File file = new File(absolutePath);
        if (!file.exists()) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        int i3 = 1;
        if (z) {
            options.inJustDecodeBounds = true;
            FileInputStream fileInputStream3 = new FileInputStream(absolutePath);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream3, null, options);
                int i4 = options.outWidth;
                int i5 = options.outHeight;
                if (i4 == 0 || i5 == 0) {
                    i3 = 2;
                }
                if (i4 > i || i5 > i2) {
                    int i6 = i4 / 2;
                    int i7 = i5 / 2;
                    while (i6 / i3 >= i && i7 / i3 >= i2) {
                        i3 *= 2;
                    }
                }
                CloseableKt.closeFinally(fileInputStream3, null);
                options.inSampleSize = i3;
                options.inJustDecodeBounds = false;
            } finally {
            }
        }
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
            }
        } catch (Exception e) {
            e = e;
            bitmap = null;
        }
        try {
            try {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                    try {
                        ALog.e("SSPanelEditor", "getDesireBitmapByFile: decode err: " + fileInputStream + ", " + bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                    } catch (Exception e2) {
                        e = e2;
                        bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                        fileInputStream2 = fileInputStream;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.scr7.ut.scr11", "gdes6bitbfi", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("SSPanelEditor", "getDesireBitmapByFile: fis err: " + e);
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.scr7.ut.scr11", "gdes6bitbfi", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = bitmap;
                        ALog.d("SSPanelEditor", "getDesireBitmapByFile: bitmap: " + bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream + ", inSampleSize: " + i3);
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                    }
                }
                try {
                    fileInputStream.close();
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.scr7.ut.scr11", "gdes6bitbfi", "java/lang/Exception", ProfileManager.VERSION);
                }
            } catch (Exception e5) {
                e = e5;
            }
            ALog.d("SSPanelEditor", "getDesireBitmapByFile: bitmap: " + bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream + ", inSampleSize: " + i3);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        } catch (Throwable th3) {
            th = th3;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.f.scr7.ut.scr11", "gdes6bitbfi", "java/lang/Exception", ProfileManager.VERSION);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static void LIZ(Context context, String str, String str2, Consumer consumer, int i) {
        if (LIZ == null) {
            BehaviorSubject<Pair<Bitmap, Bitmap>> behaviorSubjectCreate = BehaviorSubject.create();
            if (consumer != null) {
                List<Disposable> list = LIZIZ;
                Disposable disposableSubscribe = behaviorSubjectCreate.subscribe(consumer, new AConsumerS113S0100000_26(AFLambdaS383S0000000_25.get$arr$(340), 21));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                ((ArrayList) list).add(disposableSubscribe);
            }
            LIZ = behaviorSubjectCreate;
        }
        LIZJ(0L, new ALambdaS7S2201000_26(str2, (String) i, (int) context, (Context) str, (String) consumer, (Consumer<Pair<Bitmap, Bitmap>>) 1));
    }
}
