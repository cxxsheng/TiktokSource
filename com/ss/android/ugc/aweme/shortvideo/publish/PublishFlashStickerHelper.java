package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C0GHI;
import X.C0L8U;
import X.C0T04;
import X.C1G59;
import X.C2268221DjV;
import X.C739250SsS;
import X.C739390Ssg;
import X.C743850Szs;
import X.C748050TFw;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PublishFlashStickerHelper {
    public static AVChallenge LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static final PublishFlashStickerHelper LIZ = new PublishFlashStickerHelper();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(540));

    public static FlashMobInteractStickerViewNew LJFF() {
        return (FlashMobInteractStickerViewNew) LJ.getValue();
    }

    public static void LIZ() {
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flash stickers enable: ");
        sb.append(LIZJ);
        sb.append(' ');
        AVChallenge aVChallenge = LIZIZ;
        if (aVChallenge == null || (str = aVChallenge.challengeName) == null) {
            str = "";
        }
        sb.append(str);
        LJI(StringBuilderCache.release(sb));
        AVChallenge aVChallenge2 = LIZIZ;
        if (aVChallenge2 != null) {
            str2 = aVChallenge2.challengeName;
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            C748050TFw.LIZIZ.storeBoolean("PUBLISH_FLASH_STICKERS_BTN_STATUS", LIZJ);
        }
    }

    @JvmStatic
    public static final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishFlashStickerHelper ==> ");
        sb.append(msg);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJII(BaseShortVideoContext publishData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("flash_mob_switch_click", new ALambdaS901S0100000_17(publishData, 162));
    }

    @JvmStatic
    public static final void LJIIIIZZ(BaseShortVideoContext publishData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("flash_mob_switch_show", new ALambdaS901S0100000_17(publishData, 163));
    }

    public static InteractStickerStruct LJ(BaseShortVideoContext shortVideoContext) {
        AVChallenge aVChallenge;
        String str;
        Pair pair;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFlashStickersStruct enableFlashStickerBtn: ");
        sb.append(LIZJ);
        LJI(StringBuilderCache.release(sb));
        if (!LIZJ || (aVChallenge = LIZIZ) == null || (str = aVChallenge.challengeName) == null) {
            return null;
        }
        FlashMobInfoStruct flashMobInfoStruct = new FlashMobInfoStruct();
        flashMobInfoStruct.text = str;
        PublishFlashStickerHelper publishFlashStickerHelper = LIZ;
        publishFlashStickerHelper.getClass();
        UrlModel avatarThumb = C2268221DjV.LIZ().getAccountService().getCurUser().getAvatarThumb();
        ArrayList arrayList = new ArrayList();
        if (avatarThumb != null) {
            arrayList.add(0, avatarThumb);
        }
        flashMobInfoStruct.userAvatarList = arrayList;
        publishFlashStickerHelper.getClass();
        if (shortVideoContext instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) shortVideoContext;
            if (videoPublishEditModel.videoWidth() > 0 && videoPublishEditModel.videoHeight() > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = AVScreenAdaptPresenter.LIZ.LJIIJJI(videoPublishEditModel.videoWidth(), videoPublishEditModel.videoHeight(), null, null, true);
                pair = TuplesKt.to(Integer.valueOf(marginLayoutParamsLJIIJJI.width), Integer.valueOf(marginLayoutParamsLJIIJJI.height));
            } else {
                pair = TuplesKt.to(-1, -1);
            }
        } else if (shortVideoContext instanceof CreationData) {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) ((CreationData) shortVideoContext).getEditorData().getPackData());
            if (infiniPackData.getSyntheticData().getCanvasWidthOnSurface() > 0 && infiniPackData.getSyntheticData().getCanvasHeightOnSurface() > 0) {
                pair = TuplesKt.to(Integer.valueOf(infiniPackData.getSyntheticData().getCanvasWidthOnSurface()), Integer.valueOf(infiniPackData.getSyntheticData().getCanvasHeightOnSurface()));
            } else {
                pair = TuplesKt.to(-1, -1);
            }
        } else {
            pair = TuplesKt.to(-1, -1);
        }
        Pair pairLIZIZ = LIZIZ(flashMobInfoStruct, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        InteractStickerStruct interactStickerStructLIZ = C739250SsS.LIZ(24, 0.0f, 0.8f, new PointF(((Number) pairLIZIZ.getFirst()).floatValue(), ((Number) pairLIZIZ.getSecond()).floatValue()), new PointF(0.0f, 0.0f), 0.0f, 0.0f, null, 24, null, null, null);
        interactStickerStructLIZ.setTextStruct(str);
        HashMap<String, String> params = interactStickerStructLIZ.getParams();
        Intrinsics.checkNotNullExpressionValue(params, "getParams(...)");
        params.put("flash_mob_title_from", "post_page_join");
        interactStickerStructLIZ.flashMobInfo = flashMobInfoStruct;
        return interactStickerStructLIZ;
    }

    public static boolean LIZJ(BaseShortVideoContext data, String str) {
        boolean zLJJJZ;
        boolean z;
        int length;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof CreationData) {
            zLJJJZ = CreationReviewerExtKt.LLI((CreationData) data, 24);
        } else if (data instanceof VideoPublishEditModel) {
            zLJJJZ = VideoPublishEditModelExtKt.LJJJZ(24, (VideoPublishEditModel) data);
        } else {
            zLJJJZ = false;
        }
        if (C0T04.LIZ() && C0L8U.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("abEnable: ");
        sb.append(z);
        sb.append(" hasFlashStickers: ");
        sb.append(zLJJJZ);
        sb.append(" length: ");
        sb.append(length);
        LJI(StringBuilderCache.release(sb));
        if (!z || zLJJJZ || length <= 0 || length > 20) {
            return false;
        }
        return true;
    }

    public static InteractStickerStruct LIZLLL(FlashMobInfoStruct flashMobInfo, int i, int i2) {
        Intrinsics.checkNotNullParameter(flashMobInfo, "flashMobInfo");
        Pair pairLIZIZ = LIZIZ(flashMobInfo, i, i2);
        InteractStickerStruct interactStickerStructLIZ = C739250SsS.LIZ(24, 0.0f, 0.8f, new PointF(((Number) pairLIZIZ.getFirst()).floatValue(), ((Number) pairLIZIZ.getSecond()).floatValue()), new PointF(0.0f, 0.0f), 0.0f, 0.0f, null, 24, null, null, null);
        interactStickerStructLIZ.setTextStruct(flashMobInfo.text);
        interactStickerStructLIZ.flashMobInfo = flashMobInfo;
        return interactStickerStructLIZ;
    }

    public static Pair LIZIZ(FlashMobInfoStruct struct, int i, int i2) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canvasWidth:");
        sb.append(i);
        sb.append(" canvasHeight:");
        sb.append(i2);
        c743850Szs.LJIILIIL("PublishFlashmob", "calculateDefaultPosition", StringBuilderCache.release(sb));
        if (i > 0 && i2 > 0) {
            LJFF().D1(struct);
            LJFF().measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("measuredWidth: ");
            sb2.append(LJFF().getMeasuredWidth());
            sb2.append(" measuredHeight:");
            sb2.append(LJFF().getMeasuredHeight());
            c743850Szs.LJIILIIL("PublishFlashmob", "calculateDefaultPosition", StringBuilderCache.release(sb2));
            int measuredWidth = LJFF().getMeasuredWidth();
            int measuredHeight = LJFF().getMeasuredHeight();
            float f = measuredWidth;
            FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
            float actualDefaultScale = f * companion.getActualDefaultScale();
            float actualDefaultScale2 = measuredHeight * companion.getActualDefaultScale();
            float fLIZ = ((actualDefaultScale * 0.5f) + C739390Ssg.LIZ(24.0f)) / i;
            float fLIZ2 = (((0.5f * actualDefaultScale2) + C739390Ssg.LIZ(86.0f)) + 30.0f) / i2;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" stickerWidth:");
            sb3.append(actualDefaultScale);
            sb3.append(" stickerHeight:");
            sb3.append(actualDefaultScale2);
            sb3.append(" centerX:");
            sb3.append(fLIZ);
            sb3.append(" centerY:");
            sb3.append(fLIZ2);
            c743850Szs.LJIILIIL("PublishFlashmob", "calculateTargetPosition", StringBuilderCache.release(sb3));
            return TuplesKt.to(Float.valueOf(fLIZ), Float.valueOf(fLIZ2));
        }
        return TuplesKt.to(Float.valueOf(0.29f), Float.valueOf(0.22f));
    }
}
