package com.ss.android.ugc.aweme.album.ui.mixed.api;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C04AB;
import X.C0QO0;
import X.C1775860wCj;
import X.C1776430wDe;
import X.C1898770zOy;
import X.C2268221DjV;
import X.C23659098s;
import X.C673190QLy;
import X.C673410QMu;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes9.dex */
public abstract class VideoImageMixedBaseAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public C0QO0 c;
    public boolean d;
    public int a = -1;
    public int b = -1;
    public final ArrayList<MyMediaModel> e = new ArrayList<>();
    public final String f = "tools_fresco_disk_cache";

    public void LLLLJI(MyMediaModel mediaModel, int i) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
    }

    public abstract void LLLLL(boolean z, boolean z2);

    public abstract boolean LLLLLILLIL(MyMediaModel myMediaModel);

    public abstract boolean LLLLLJIL(MyMediaModel myMediaModel);

    public abstract void LLLLLJLJLL(int i);

    public abstract int LLLLLLJ();

    public abstract CutSameVideoImageExtraData LLLLLLL();

    public abstract void LLLLLLLZIL(ArrayList<CutSameVideoImageExtraData> arrayList);

    public abstract Integer LLLLLLZZ(MyMediaModel myMediaModel);

    public void LLLLLZ(int i) {
    }

    public final List<MyMediaModel> LLLLLLLLL() {
        return new ArrayList(this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    public class VideoImageMixedBaseViewHolder extends RecyclerView.ViewHolder {
        public final SmartImageView a;
        public final TextView b;
        public final View c;
        public final TextView d;
        public final StyleImageView e;
        public final View f;
        public final View g;
        public final View h;
        public final RelativeLayout i;
        public final Lazy j;
        public final Lazy k;
        public final Lazy l;

        /* renamed from: m, reason: collision with root package name */
        public final Lazy f8596m;
        public MyMediaModel n;
        public final int o;
        public final /* synthetic */ VideoImageMixedBaseAdapter p;

        public final ImageView i2() {
            return (ImageView) this.j.getValue();
        }

        public void k2(boolean z) {
            int i;
            ImageView imageViewI2 = i2();
            if (imageViewI2 != null) {
                if (z) {
                    imageViewI2.setVisibility(0);
                    MyMediaModel myMediaModel = this.n;
                    if (myMediaModel != null && i2() != null && myMediaModel.isLivePhotoType()) {
                        if (C673190QLy.LIZ[myMediaModel.y.ordinal()] != 1) {
                            i = R.drawable.__res_0x7f0803f7;
                        } else {
                            i = R.drawable.__res_0x7f0803f6;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
                        ImageView imageViewI22 = i2();
                        Intrinsics.checkNotNull(imageViewI22, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
                        lightenImageRequestBuilderLoad.into((SmartImageView) imageViewI22);
                        lightenImageRequestBuilderLoad.display();
                        return;
                    }
                    return;
                }
                imageViewI2.setVisibility(8);
            }
        }

        public void j2(final MyMediaModel myMediaModel, int i) {
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                final VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.p;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0QOi
                    @Override // X.AbstractViewOnClickListenerC693200R0x
                    public final void LIZ(View view) {
                        C0QO0 c0qo0;
                        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter2 = videoImageMixedBaseAdapter;
                        MyMediaModel myMediaModel2 = myMediaModel;
                        videoImageMixedBaseAdapter2.getClass();
                        if (!VideoImageMixedBaseAdapter.LLLLLLLLLL(myMediaModel2) && (c0qo0 = videoImageMixedBaseAdapter.c) != null) {
                            c0qo0.LIZIZ(myMediaModel, view);
                        }
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoImageMixedBaseViewHolder(VideoImageMixedBaseAdapter videoImageMixedBaseAdapter, ViewGroup parent) {
            float f;
            int i;
            super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ea4, parent, false));
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.p = videoImageMixedBaseAdapter;
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zd_);
            this.a = smartImageView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.goj);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.b = textView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mask_view);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.h5y);
            StyleImageView styleImageView = (StyleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fu_);
            this.e = styleImageView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fva);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xn8);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ugz);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            this.i = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lga);
            this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 237));
            this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 234));
            this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 236));
            this.f8596m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 235));
            Context context = this.itemView.getContext();
            if (CameraUIUnifyV1.LIZ()) {
                f = 9.0f;
            } else {
                f = 4.0f;
            }
            float fLIZ = C04AB.LIZ(context, f);
            this.o = (int) C04AB.LIZ(context, 56.0f);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(fLIZ);
            if (videoImageMixedBaseAdapter.d) {
                i = R.color.__res_0x7f061be8;
            } else {
                i = R.color.__res_0x7f061bf4;
            }
            builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
            builderNewBuilder.LIZIZ = C04AB.LIZ(context, 0.5f);
            CircleOptions circleOptionsBuild = builderNewBuilder.build();
            if (smartImageView != null) {
                smartImageView.setCircleOptions(circleOptionsBuild);
            }
            if (CameraUIUnifyV1.LIZ()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f080511);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackgroundResource(R.drawable.__res_0x7f080511);
                if (styleImageView != null) {
                    styleImageView.setBackgroundResource(R.drawable.__res_0x7f080c3d);
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(C04AB.LIZ(context, 8.0f));
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060752));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(gradientDrawable);
            }
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
                ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
                ViewZoomUtils.LJ(textView, 1.15f);
            }
        }

        public final void h2(int i, final MyMediaModel myMediaModel, VideoImageMixedBaseViewHolder holder) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            int i2 = 8;
            if (myMediaModel != null) {
                if (AlbumChangeLivePhotoState.LIZ()) {
                    this.n = myMediaModel;
                }
                this.p.LLLLLIL(this.o, myMediaModel, holder);
                if (myMediaModel.isVideoType()) {
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt((myMediaModel.getDuration() * 1.0f) / 1000);
                    TextView textView = this.b;
                    this.p.getClass();
                    int i3 = iRoundToInt % 60;
                    int i4 = iRoundToInt / 60;
                    int i5 = i4 / 60;
                    int i6 = i4 % 60;
                    if (i5 == 0) {
                        str = String.format(Locale.CHINA, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i6), Integer.valueOf(i3)}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = String.format(Locale.CHINA, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i3)}, 3));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    }
                    textView.setText(str);
                    this.b.setVisibility(0);
                    SmartImageView smartImageView = this.a;
                    if (smartImageView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(smartImageView.getContext().getString(R.string.__res_0x7f1123aa));
                        if (i6 == 0) {
                            str2 = String.format(Locale.CHINA, "%d秒", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        } else if (i5 == 0) {
                            str2 = String.format(Locale.CHINA, "%d分%d秒", Arrays.copyOf(new Object[]{Integer.valueOf(i6), Integer.valueOf(i3)}, 2));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        } else {
                            str2 = String.format(Locale.CHINA, "%d时%d分%d秒", Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i3)}, 3));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        }
                        sb.append(str2);
                        smartImageView.setContentDescription(StringBuilderCache.release(sb));
                    }
                } else {
                    this.b.setVisibility(8);
                    SmartImageView smartImageView2 = this.a;
                    if (smartImageView2 != null) {
                        smartImageView2.setContentDescription(smartImageView2.getContext().getString(R.string.__res_0x7f11238c));
                    }
                }
            }
            View view = this.f;
            final VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.p;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0QO6
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view2) {
                    C0QO0 c0qo0 = videoImageMixedBaseAdapter.c;
                    if (c0qo0 != null) {
                        c0qo0.LIZJ(myMediaModel);
                    }
                }
            });
            j2(myMediaModel, i);
            View view2 = this.h;
            if (i == this.p.b) {
                i2 = 0;
            }
            view2.setVisibility(i2);
            if (!AlbumChangeLivePhotoState.LIZ()) {
                this.n = myMediaModel;
            }
        }
    }

    public static boolean LLLLLLLLLL(MyMediaModel myMediaModel) {
        if (myMediaModel == null) {
            return true;
        }
        if (TextUtils.isEmpty(myMediaModel.getFileLocalUriPath()) && TextUtils.isEmpty(myMediaModel.getThumbnail())) {
            return true;
        }
        return false;
    }

    public void LLLLIL(MyMediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        try {
            notifyItemInserted(getItemCount());
            this.e.add(mediaModel);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ui.mix7.api.vid191", "amedd", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void LLLLLLZ(ArrayList<MyMediaModel> mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        this.e.clear();
        this.e.addAll(mediaList);
        notifyDataSetChanged();
    }

    public void LLLLLL(MyMediaModel myMediaModel) {
        if (myMediaModel == null) {
            return;
        }
        int size = this.e.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (Intrinsics.areEqual(this.e.get(i).getFileLocalUriPath(), myMediaModel.getFileLocalUriPath()) && TextUtils.equals(this.e.get(i).LIZIZ(), myMediaModel.LIZIZ())) {
                    notifyItemRemoved(i);
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        this.e.remove(myMediaModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new VideoImageMixedBaseViewHolder(this, viewGroup);
    }

    public void LJJLIIIJJI(RecyclerView.ViewHolder sourceHolder, RecyclerView.ViewHolder targetHolder) {
        Intrinsics.checkNotNullParameter(sourceHolder, "sourceHolder");
        Intrinsics.checkNotNullParameter(targetHolder, "targetHolder");
        LLLLLZIL(sourceHolder.getAdapterPosition(), targetHolder.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        VideoImageMixedBaseViewHolder videoImageMixedBaseViewHolder = (VideoImageMixedBaseViewHolder) holder;
        videoImageMixedBaseViewHolder.h2(i, this.e.get(i), videoImageMixedBaseViewHolder);
    }

    public final void LLLLLZIL(int i, int i2) {
        if (i >= 0 && i < this.e.size() && i2 >= 0 && i2 < this.e.size()) {
            notifyItemMoved(i, i2);
            MyMediaModel myMediaModelRemove = this.e.remove(i);
            Intrinsics.checkNotNullExpressionValue(myMediaModelRemove, "removeAt(...)");
            this.e.add(i2, myMediaModelRemove);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            VideoImageMixedBaseViewHolder videoImageMixedBaseViewHolder = (VideoImageMixedBaseViewHolder) holder;
            videoImageMixedBaseViewHolder.h2(i, this.e.get(i), videoImageMixedBaseViewHolder);
            return;
        }
        View view = ((VideoImageMixedBaseViewHolder) holder).h;
        if (i == this.b) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
    }

    public void LLLLLIL(int i, MyMediaModel mediaModel, VideoImageMixedBaseViewHolder holder) {
        String str;
        Uri uriLJII;
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        if (mediaModel.isVideoType()) {
            str = "video/";
        } else {
            str = "image/";
        }
        ResizeOptions resizeOptionsLIZIZ = C673410QMu.LIZIZ(mediaModel.getWidth(), mediaModel.getHeight(), mediaModel.isVideoType());
        if (FileUtils.LIZ(mediaModel.getEditedFileLocalUriPath())) {
            String editedFileLocalUriPath = mediaModel.getEditedFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(editedFileLocalUriPath, "getEditedFileLocalUriPath(...)");
            uriLJII = Uri.fromFile(C1898770zOy.LIZ(editedFileLocalUriPath, false));
        } else {
            uriLJII = FileAdapterUtils.LJII(mediaModel.getFileLocalUriPath());
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriLJII);
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptionsLIZIZ);
        imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
        imageRequestBuilderNewBuilderWithSource.setCustomCacheName(this.f);
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
        DraweeController controller = null;
        imageRequestBuilderNewBuilderWithSource.setPostprocessor(new C1776430wDe(new C1775860wCj(null)));
        imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
        imageRequestBuilderNewBuilderWithSource.setLocalThumbnailPreviewsEnabled(true);
        imageRequestBuilderNewBuilderWithSource.setMimeType(str);
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        SmartImageView smartImageView = holder.a;
        if (smartImageView != null) {
            controller = smartImageView.getController();
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        SmartImageView smartImageView2 = holder.a;
        if (smartImageView2 != null) {
            if (this.d) {
                i2 = R.drawable.__res_0x7f0848c0;
            } else {
                i2 = R.drawable.__res_0x7f0848be;
            }
            smartImageView2.setPlaceholderImage(i2);
        }
        SmartImageView smartImageView3 = holder.a;
        if (smartImageView3 != null) {
            smartImageView3.setActualImageScaleType(ScaleType.CENTER_CROP);
        }
        SmartImageView smartImageView4 = holder.a;
        if (smartImageView4 != null) {
            smartImageView4.setController(abstractDraweeControllerBuild);
        }
        if (AlbumChangeLivePhotoState.LIZ()) {
            holder.k2(mediaModel.isLivePhotoType());
            return;
        }
        ImageView imageViewI2 = holder.i2();
        if (imageViewI2 == null) {
            return;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(mediaModel.isLivePhotoType()), 0);
        if (objLIZ == null) {
            objLIZ = 8;
        }
        imageViewI2.setVisibility(((Number) objLIZ).intValue());
    }
}
