package com.ss.android.ugc.aweme.tools.infini.forward.publish.silent;

import X.C0SZZ;
import X.C2268221DjV;
import X.C527200KfD;
import X.C542700LAb;
import X.C727620SZh;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS7S0200001_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class LiveShareSilentPublishProcessor extends C542700LAb {
    public final Context LIZIZ;
    public final BaseShortVideoContext LIZJ;
    public final Intent LIZLLL;

    @Override // X.C542700LAb, X.C0L87
    public final BaseShortVideoContext getData() {
        return this.LIZJ;
    }

    @Override // X.C542700LAb, X.C0L86
    public final List<InteractStickerStruct> LIZ(DynamicLayout dynamicLayout) throws Throwable {
        VideoPublishEditModel videoPublishEditModel;
        float scaleFactor;
        List<InteractStickerStruct> mutableList;
        TextView textView;
        List<CanvasFilterParam> transformInfo;
        CanvasFilterParam canvasFilterParam;
        if (dynamicLayout == null) {
            return null;
        }
        BaseShortVideoContext baseShortVideoContext = this.LIZJ;
        if (!(baseShortVideoContext instanceof VideoPublishEditModel) || (videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext) == null) {
            return null;
        }
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData != null && (transformInfo = canvasVideoData.getTransformInfo()) != null && (canvasFilterParam = (CanvasFilterParam) CollectionsKt___CollectionsKt.firstOrNull((List) transformInfo)) != null) {
            scaleFactor = canvasFilterParam.getScaleFactor();
        } else {
            scaleFactor = 0.0f;
        }
        List<InteractStickerStruct> listLIZ = super.LIZ(dynamicLayout);
        if (listLIZ != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
        } else {
            mutableList = null;
        }
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        Intent intent = this.LIZLLL;
        if (intent != null) {
            long longExtra = intent.getLongExtra("key_room_id", -1001L);
            boolean booleanExtra = this.LIZLLL.getBooleanExtra("is_first_living", false);
            if (longExtra != -1001) {
                interactStickerStruct.setType(25);
                LiveShareInfoStruct liveShareInfoStruct = new LiveShareInfoStruct();
                liveShareInfoStruct.roomId = longExtra;
                if (booleanExtra) {
                    liveShareInfoStruct.status = 1000;
                }
                interactStickerStruct.liveShareInfo = liveShareInfoStruct;
                if (mutableList != null) {
                    mutableList.add(interactStickerStruct);
                }
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(this.LIZLLL.getStringExtra("creation_id"), DraftResourceType.STICKER);
                new File(strLIZIZ).mkdirs();
                Context context = this.LIZIZ;
                ALambdaS7S0200001_17 aLambdaS7S0200001_17 = new ALambdaS7S0200001_17(dynamicLayout, scaleFactor, interactStickerStruct, 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append(System.currentTimeMillis());
                sb.append(".png");
                String strRelease = StringBuilderCache.release(sb);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d02f8, null, false);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_v_res_0x7f0a660a);
                } else {
                    textView = null;
                }
                LiveShareInfoStruct liveShareInfoStruct2 = interactStickerStruct.liveShareInfo;
                if (liveShareInfoStruct2 != null && liveShareInfoStruct2.status == 1000) {
                    if (textView != null) {
                        textView.setText(context.getString(R.string.__res_0x7f1107b2));
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C727620SZh.LIZ(context));
                } else {
                    if (textView != null) {
                        textView.setText(context.getString(R.string.__res_0x7f1107d8));
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C727620SZh.LIZIZ(context));
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setDrawingCacheEnabled(true);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredHeight());
                Bitmap drawingCache = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getDrawingCache();
                C0SZZ c0szz = new C0SZZ(strRelease);
                if (drawingCache != null) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    c0szz.LIZIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                    c0szz.LIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.destroyDrawingCache();
                    if (C527200KfD.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease)) {
                        aLambdaS7S0200001_17.invoke(c0szz);
                    }
                }
                aLambdaS7S0200001_17.invoke(null);
                return mutableList;
            }
        }
        return mutableList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveShareSilentPublishProcessor(Context context, VideoPublishEditModel data, Intent intent) {
        super(context, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ = context;
        this.LIZJ = data;
        this.LIZLLL = intent;
    }
}
