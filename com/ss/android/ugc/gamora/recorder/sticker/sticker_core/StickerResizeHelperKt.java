package com.ss.android.ugc.gamora.recorder.sticker.sticker_core;

import X.C0MDO;
import X.C542850LAq;
import X.C704590Rde;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.resize.ImageResizeState;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class StickerResizeHelperKt {
    public static void LIZIZ(String str, String newPath) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(newPath, "newPath");
        int[] iArrLJII = C704590Rde.LJII();
        if (iArrLJII == null) {
            iArrLJII = new int[]{162, 162};
        }
        if (TextUtils.isEmpty(str) || !FileUtils.LIZJ(str) || iArrLJII.length < 2) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDO.LIZ, null, new StickerResizeHelperKt$resizePropIconBitmap$1(str, newPath, iArrLJII, null, null), 2, null);
    }

    public static final void LIZ(Long l, String videoPath, String outPath) {
        Bitmap bitmapLJIIL;
        Bitmap bitmapLIZLLL;
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        try {
            int[] iArrLJII = C704590Rde.LJII();
            if (iArrLJII == null) {
                iArrLJII = new int[]{162, 162};
            }
            if (iArrLJII.length >= 2 && FileUtils.LIZJ(videoPath)) {
                if (l == null) {
                    bitmapLJIIL = FileMetaInfoQueryManager.LJIIJJI(videoPath);
                } else {
                    bitmapLJIIL = FileMetaInfoQueryManager.LJIIL(TimeUnit.MILLISECONDS.toMicros(l.longValue()), videoPath);
                }
                if (bitmapLJIIL != null && (bitmapLIZLLL = LIZLLL(bitmapLJIIL, iArrLJII[0], iArrLJII[1])) != null) {
                    Result.m1866constructorimpl(Boolean.valueOf(C542850LAq.LJIIJ(100, Bitmap.CompressFormat.PNG, bitmapLIZLLL, new File(outPath))));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.st.sti26.sti27", "res9pro4icbit", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static Bitmap LIZLLL(Bitmap bitmap, int i, int i2) {
        Bitmap.Config config = Bitmap.Config.RGB_565;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            if (width <= i && height <= i2) {
                return bitmap;
            }
            float f = width;
            float f2 = height;
            float fMin = Math.min((i * 1.0f) / f, (i2 * 1.0f) / f2);
            int i3 = (int) (f * fMin);
            int i4 = (int) (f2 * fMin);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i4, config);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Rect rect = new Rect(0, 0, width, height);
            Rect rect2 = new Rect(0, 0, i3, i4);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            canvas.drawBitmap(bitmap, rect, rect2, paint);
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }

    public static final void LIZJ(List<MediaData> mediaList, int[] compileSize, int i, Function2<? super ImageResizeState, ? super List<Bitmap>, Unit> resultAction) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(compileSize, "compileSize");
        Intrinsics.checkNotNullParameter(resultAction, "resultAction");
        if (mediaList.isEmpty()) {
            resultAction.invoke(ImageResizeState.UNKNOWN, CollectionsKt__CollectionsKt.emptyList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        resultAction.invoke(ImageResizeState.START, arrayList);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new StickerResizeHelperKt$resizePropImagesAsync$1(mediaList, compileSize, i, arrayList, resultAction, null), 2, null);
    }
}
