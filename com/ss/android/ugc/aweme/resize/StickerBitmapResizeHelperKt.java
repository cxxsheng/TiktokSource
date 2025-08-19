package com.ss.android.ugc.aweme.resize;

import X.C0MDO;
import X.C2268221DjV;
import X.C384080Eux;
import X.C704590Rde;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class StickerBitmapResizeHelperKt {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ("resize_bitmap_tmp"));
        String str = File.separator;
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZ("pitaya"));
        sb2.append(str);
        LIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("PixelLoopResize.bmp");
        LIZIZ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("PixelLoopResize.png");
        StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease);
        sb5.append("PixelLoopResizeForLive.bmp");
        LIZJ = StringBuilderCache.release(sb5);
    }

    public static final String LIZ(String dirName) {
        Intrinsics.checkNotNullParameter(dirName, "dirName");
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()).getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("pixaloop");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(str);
        sb.append(dirName);
        String strRelease = StringBuilderCache.release(sb);
        if (!new File(strRelease).exists()) {
            new File(strRelease).mkdirs();
        }
        return strRelease;
    }

    public static void LIZLLL(List list, List newPaths, Function1 resultProcessor) {
        int[] iArrLJII = C704590Rde.LJII();
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(newPaths, "newPaths");
        Intrinsics.checkNotNullParameter(resultProcessor, "resultProcessor");
        if (iArrLJII == null) {
            iArrLJII = new int[]{OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
        }
        if (list.isEmpty() || iArrLJII.length < 2) {
            resultProcessor.invoke(list);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDO.LIZ, null, new StickerBitmapResizeHelperKt$resizeStickerBitmaps$1(newPaths, resultProcessor, list, iArrLJII, 4, null), 2, null);
        }
    }

    public static final void LIZIZ(LifecycleCoroutineScope lifecycleScope, List mediaList, C384080Eux c384080Eux, Function2 resultAction) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(resultAction, "resultAction");
        if (mediaList.isEmpty()) {
            resultAction.invoke(ImageResizeState.UNKNOWN, CollectionsKt__CollectionsKt.emptyList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        resultAction.invoke(ImageResizeState.START, arrayList);
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1(c384080Eux, mediaList, resultAction, arrayList, null), 3, null);
    }

    public static final void LIZJ(String str, String newPath, int[] iArr, int i, Function1<? super String, Unit> resultProcessor) {
        int[] iArr2 = iArr;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(newPath, "newPath");
        Intrinsics.checkNotNullParameter(resultProcessor, "resultProcessor");
        if (iArr2 == null) {
            iArr2 = new int[]{OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
        }
        if (TextUtils.isEmpty(str) || !FileUtils.LIZJ(str) || iArr2.length < 2) {
            resultProcessor.invoke(str);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDO.LIZ, null, new StickerBitmapResizeHelperKt$resizeStickerBitmap$1(str, newPath, iArr2, i, resultProcessor, null), 2, null);
        }
    }

    public static final Object LJ(String str, int i, int i2, int i3, String str2, Bitmap.CompressFormat compressFormat, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new StickerBitmapResizeHelperKt$saveBitImgBitmap$2(str, i, i2, i3, str2, compressFormat, null), continuation);
    }
}
