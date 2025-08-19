package com.ss.android.ugc.aweme.album.als.search.holder;

import X.C0QRW;
import X.C0QU6;
import X.C0QUG;
import X.C0QUX;
import X.C0QX2;
import X.C1775860wCj;
import X.C1776430wDe;
import X.C2268221DjV;
import X.C673410QMu;
import X.C736230Sna;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchRecDataAdapter;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import defpackage.v2;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS36S0301000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumSearchRecDataAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int a;
    public final C0QRW b;
    public final Function0<C0QU6> c;
    public C0QUG d;
    public final boolean e;
    public final ImageDecodeOptions f;
    public final C1776430wDe g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.LIZIZ.size();
    }

    public final void LLLLIL(AlbumSearchRecItemViewHolder albumSearchRecItemViewHolder, MyMediaModel myMediaModel) {
        String str;
        if (myMediaModel.isVideoType()) {
            str = "video/";
        } else {
            str = "image/";
        }
        ImagePipelineFactory.getInstance().setNewLocalVideoThumbnailOptEnabled(true);
        ResizeOptions resizeOptionsLIZ = C673410QMu.LIZ(myMediaModel.getWidth(), myMediaModel.getHeight(), AlbumSearchRecItemViewHolder.d, myMediaModel.isVideoType());
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(myMediaModel.getFileLocalUriPath()));
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptionsLIZ);
        imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
        imageRequestBuilderNewBuilderWithSource.setCustomCacheName("tools_fresco_disk_cache");
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(this.f);
        imageRequestBuilderNewBuilderWithSource.setPostprocessor(this.g);
        imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
        imageRequestBuilderNewBuilderWithSource.setLocalThumbnailPreviewsEnabled(true);
        imageRequestBuilderNewBuilderWithSource.setLoadThumbnailOnly(true);
        imageRequestBuilderNewBuilderWithSource.setMimeType(str);
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(albumSearchRecItemViewHolder.h2().getController());
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        albumSearchRecItemViewHolder.h2().setActualImageScaleType(ScaleType.CENTER_CROP);
        albumSearchRecItemViewHolder.h2().setController(abstractDraweeControllerBuild);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        MyMediaModel myMediaModel;
        Object orNull;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof AlbumSearchRecItemViewHolder) || (myMediaModel = (MyMediaModel) CollectionsKt___CollectionsKt.getOrNull(this.d.LIZIZ, i)) == null) {
            return;
        }
        final MyMediaModel myMediaModel2 = (MyMediaModel) CollectionsKt___CollectionsKt.getOrNull(this.d.LJFF, i);
        if (myMediaModel2 == null) {
            myMediaModel2 = myMediaModel;
        }
        final String str = (String) CollectionsKt___CollectionsKt.getOrNull(this.d.LJ, i);
        if (str == null) {
            str = "";
        }
        TextView textView = (TextView) ((AlbumSearchRecItemViewHolder) holder).c.getValue();
        if (textView != null) {
            textView.setText(str);
        }
        if (this.a != 1) {
            holder.itemView.setContentDescription(str);
        } else {
            holder.itemView.setContentDescription(myMediaModel.n);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.0QU9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0QU9.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static void LIZ(C0QU9 c0qu9, View view) {
                String str2;
                String simpleName;
                AlbumSearchRecDataAdapter albumSearchRecDataAdapter = c0qu9.a;
                int i2 = albumSearchRecDataAdapter.a;
                if (i2 == 2) {
                    albumSearchRecDataAdapter.c.invoke().LJIIJJI.invoke(str, c0qu9.a.d, Integer.valueOf(i));
                    AvAlbumMobUtilsKt.LJIILIIL(c0qu9.a.b.LIZ.invoke(), c0qu9.a.d.LIZ, str, i + 1);
                } else {
                    if (i2 == 1) {
                        str2 = "人物";
                    } else {
                        str2 = str;
                    }
                    c0qu9.a.c.invoke().LIZJ.invoke(myMediaModel2, str, Integer.valueOf(c0qu9.a.a), str2, CollectionsKt___CollectionsKt.getOrNull(albumSearchRecDataAdapter.d.LIZLLL, i), c0qu9.a.d);
                    AvAlbumMobUtilsKt.LJIILIIL(c0qu9.a.b.LIZ.invoke(), c0qu9.a.d.LIZ, str, i + 1);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0qu9.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.als.sea.hol.AlbumSearchRecDataAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_album_als_search_holder_AlbumSearchRecDataAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (this.a == 1 && (orNull = CollectionsKt___CollectionsKt.getOrNull(this.d.LIZLLL, i)) != null) {
            this.c.invoke().LIZLLL.invoke(orNull, new ALambdaS36S0301000_16(holder, this, myMediaModel2, i, 0));
        } else {
            LLLLIL((AlbumSearchRecItemViewHolder) holder, myMediaModel2);
            AvAlbumMobUtilsKt.LJIILL(this.b.LIZ.invoke(), this.d.LIZ, str, i + 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = AlbumSearchRecItemViewHolder.d;
        int i3 = this.a;
        FrameLayout frameLayout = new FrameLayout(parent.getContext());
        int i4 = AlbumSearchRecItemViewHolder.d;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(i4, -1));
        frameLayout.setImportantForAccessibility(1);
        SmartImageView smartImageView = new SmartImageView(parent.getContext());
        smartImageView.setId(R.id.qne);
        SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchRecItemViewHolder$Companion.create()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(i4, i4));
        GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
        if (hierarchy != null) {
            hierarchy.setFadeDuration(0);
        }
        smartImageView.setFocusable(true);
        RoundingParams roundingParams = new RoundingParams();
        if (i3 == 1) {
            roundingParams.setRoundAsCircle(true);
        } else {
            roundingParams.setCornersRadius(AlbumSearchRecItemViewHolder.f);
        }
        GenericDraweeHierarchy hierarchy2 = smartImageView.getHierarchy();
        if (hierarchy2 != null) {
            hierarchy2.setRoundingParams(roundingParams);
        }
        smartImageView.setImportantForAccessibility(2);
        frameLayout.addView(smartImageView);
        if (i3 == 0 || i3 == 2) {
            DmtTextView dmtTextView = new DmtTextView(parent.getContext());
            dmtTextView.setId(R.id.qnf);
            SceneContextHookUtil.setViewInvokePoint(dmtTextView, "com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchRecItemViewHolder$Companion.create()");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 81;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
            dmtTextView.setTextSize(1, AlbumSearchRecItemViewHolder.e);
            dmtTextView.setLineSpacing(C736230Sna.LIZ(2.0f), 1.0f);
            dmtTextView.setGravity(17);
            dmtTextView.setMaxLines(1);
            dmtTextView.setSingleLine(true);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f061c13));
            dmtTextView.setImportantForAccessibility(2);
            dmtTextView.setText("");
            frameLayout.addView(dmtTextView);
        }
        AlbumSearchRecItemViewHolder albumSearchRecItemViewHolder = new AlbumSearchRecItemViewHolder(frameLayout);
        TextView textView = (TextView) albumSearchRecItemViewHolder.c.getValue();
        if (this.e && textView != null) {
            C0QX2.LIZIZ(textView, Float.valueOf(1.15f));
        }
        return albumSearchRecItemViewHolder;
    }

    public AlbumSearchRecDataAdapter(int i, C0QRW albumSearchDependency, Function0<C0QU6> albumSearchAction) {
        Intrinsics.checkNotNullParameter(albumSearchDependency, "albumSearchDependency");
        Intrinsics.checkNotNullParameter(albumSearchAction, "albumSearchAction");
        this.a = i;
        this.b = albumSearchDependency;
        this.c = albumSearchAction;
        this.d = C0QUX.LIZ;
        this.e = C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode();
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        this.f = imageDecodeOptionsBuilderNewBuilder.build();
        this.g = new C1776430wDe(new C1775860wCj(null));
    }
}
