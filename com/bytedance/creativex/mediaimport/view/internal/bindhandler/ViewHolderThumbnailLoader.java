package com.bytedance.creativex.mediaimport.view.internal.bindhandler;

import X.C0M9E;
import X.C1FV6;
import X.C1FVH;
import X.C1FVM;
import X.C1FVV;
import X.C846050X0u;
import X.InterfaceC547080LQx;
import X.InterfaceC568000M9j;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes47.dex */
public abstract class ViewHolderThumbnailLoader<DATA, STATE, VIEW extends View> implements C1FV6<DATA, STATE>, InterfaceC547080LQx<DATA> {
    public final View a;
    public final C1FVV b;
    public final Lazy c;
    public DATA d;

    public ViewHolderThumbnailLoader(View itemView, C1FVV viewConfigure) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewConfigure, "viewConfigure");
        this.a = itemView;
        this.b = viewConfigure;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((ViewHolderThumbnailLoader) this, 81));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1FV6
    public final void LIZ(int i, InterfaceC568000M9j data, Object obj) throws Resources.NotFoundException {
        String strN71;
        String string;
        String strRelease;
        ScalingUtils.ScaleType FIT_XY;
        int i2;
        String str;
        C1FVM state = (C1FVM) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!state.LIZ()) {
            DATA data2 = this.d;
            if (data2 != null) {
                strN71 = ((C1FVH) this).n71(data2);
            } else {
                strN71 = null;
            }
            C1FVH c1fvh = (C1FVH) this;
            if (!Intrinsics.areEqual(strN71, c1fvh.n71(data))) {
                Intrinsics.checkNotNullParameter(data, "data");
                View target = (View) c1fvh.c.getValue();
                Intrinsics.checkNotNullParameter(target, "target");
                Context context = target.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (C0M9E.LIZLLL(data)) {
                    string = context.getResources().getString(R.string.__res_0x7f11b77b);
                } else {
                    string = context.getResources().getString(R.string.__res_0x7f114dd8);
                }
                Intrinsics.checkNotNull(string);
                if (C0M9E.LIZLLL(data)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(context.getResources().getString(R.string.__res_0x7f1123ae));
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt((data.getDuration() * 1.0f) / 1000);
                    int i3 = iRoundToInt % 60;
                    int i4 = iRoundToInt / 60;
                    int i5 = i4 / 60;
                    int i6 = i4 % 60;
                    if (i6 == 0) {
                        Locale locale = Locale.CHINA;
                        String string2 = context.getResources().getString(R.string.__res_0x7f112399);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        str = String.format(locale, string2, Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else if (i5 == 0) {
                        Locale locale2 = Locale.CHINA;
                        String string3 = context.getResources().getString(R.string.__res_0x7f112384);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        str = String.format(locale2, string3, Arrays.copyOf(new Object[]{Integer.valueOf(i6), Integer.valueOf(i3)}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        Locale locale3 = Locale.CHINA;
                        String string4 = context.getResources().getString(R.string.__res_0x7f112380);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        str = String.format(locale3, string4, Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i3)}, 3));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    }
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(context.getResources().getString(R.string.__res_0x7f1123a7));
                long jLIZJ = data.LIZJ() * 1000;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(jLIZJ);
                String str2 = new SimpleDateFormat("yyyy年MM月dd日HH时mm分", Locale.CHINA).format(calendar.getTime());
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb2.append(str2);
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(string);
                sb3.append(", ");
                sb3.append(strRelease);
                sb3.append(", ");
                sb3.append(strRelease2);
                target.setContentDescription(StringBuilderCache.release(sb3));
                Uri uri = data.getUri();
                GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) ((View) c1fvh.c.getValue())).getHierarchy();
                genericDraweeHierarchy.setPlaceholderImage(c1fvh.b.LIZJ);
                ImageView.ScaleType scaleType = c1fvh.b.LJ;
                Intrinsics.checkNotNullParameter(scaleType, "scaleType");
                switch (C846050X0u.LIZ[scaleType.ordinal()]) {
                    case 1:
                        FIT_XY = ScalingUtils.ScaleType.FIT_BOTTOM_START;
                        Intrinsics.checkNotNullExpressionValue(FIT_XY, "FIT_BOTTOM_START");
                        break;
                    case 2:
                        FIT_XY = ScalingUtils.ScaleType.CENTER;
                        Intrinsics.checkNotNullExpressionValue(FIT_XY, "CENTER");
                        break;
                    case 3:
                        FIT_XY = ScalingUtils.ScaleType.CENTER_CROP;
                        Intrinsics.checkNotNullExpressionValue(FIT_XY, "CENTER_CROP");
                        break;
                    case 4:
                        FIT_XY = ScalingUtils.ScaleType.CENTER_INSIDE;
                        Intrinsics.checkNotNullExpressionValue(FIT_XY, "CENTER_INSIDE");
                        break;
                    case 5:
                        FIT_XY = ScalingUtils.ScaleType.FIT_CENTER;
                        Intrinsics.checkNotNullExpressionValue(FIT_XY, "FIT_CENTER");
                        break;
                    case 6:
                        FIT_XY = ScalingUtils.ScaleType.FIT_END;
                        Intrinsics.checkNotNullExpressionValue(FIT_XY, "FIT_END");
                        break;
                    case 7:
                        FIT_XY = ScalingUtils.ScaleType.FIT_START;
                        Intrinsics.checkNotNullExpressionValue(FIT_XY, "FIT_START");
                        break;
                    case 8:
                        FIT_XY = ScalingUtils.ScaleType.FIT_XY;
                        Intrinsics.checkNotNullExpressionValue(FIT_XY, "FIT_XY");
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                genericDraweeHierarchy.setActualImageScaleType(FIT_XY);
                genericDraweeHierarchy.setFadeDuration(c1fvh.b.LIZLLL);
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
                ViewGroup.LayoutParams layoutParams = c1fvh.a.getLayoutParams();
                if (layoutParams != null) {
                    i2 = layoutParams.width;
                } else {
                    i2 = -1;
                }
                Pair<Integer, Integer> pairInvoke = c1fvh.b.LJI.invoke(Integer.valueOf(i2), Integer.valueOf(i2));
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(pairInvoke.getFirst().intValue(), pairInvoke.getSecond().intValue()));
                ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                imageDecodeOptionsBuilder.setBitmapConfig(c1fvh.b.LIZIZ);
                imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
                if (c1fvh.b.LJFF) {
                    imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
                }
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(((DraweeView) ((View) c1fvh.c.getValue())).getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(c1fvh.b.LIZ);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                ((DraweeView) ((View) c1fvh.c.getValue())).setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
        this.d = data;
    }
}
