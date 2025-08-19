package com.ss.android.ugc.aweme.shortvideo.widget;

import X.AbstractC678180Qc9;
import X.C0R63;
import X.C0R66;
import X.C0XNL;
import X.C14RO;
import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.C423810Gcq;
import X.C427150GiE;
import X.C678910QdK;
import X.C678940QdN;
import X.C678950QdO;
import X.C679090Qdc;
import X.C683960QlT;
import X.C692320Qyx;
import X.C739390Ssg;
import X.InterfaceC678110Qc2;
import Y.ACallableS399S0100000_12;
import Y.AObserverS246S0100000_16;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.EnableAlbumIconShowAll;
import com.ss.android.ugc.aweme.property.RecordAlbumIconLoadOpti;
import com.ss.android.ugc.aweme.property.RecordDockerBarFixFontScale;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.widget.AnimatedImageView;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class UploadButton extends FrameLayout implements InterfaceC678110Qc2 {
    public static boolean p = true;
    public static boolean q = true;
    public ShortVideoContext a;
    public TextView b;
    public AnimatedImageView c;
    public ViewGroup d;
    public AnimatedImageView e;
    public ImageView f;
    public ViewGroup g;
    public Context h;
    public boolean i;
    public String j;
    public int k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f12646m;
    public boolean n;
    public boolean o;

    public TextView getTvUpload() {
        return this.b;
    }

    public static String getCachedIconPath() {
        String[] stringArray = Keva.getRepo("repo_album_cover_cache").getStringArray("key_album_cover_cache", null);
        if (stringArray != null) {
            for (String str : stringArray) {
                if (FileUtils.LIZJ(str)) {
                    return str;
                }
            }
        }
        return null;
    }

    public final void LIZJ() {
        this.c.getHierarchy().setPlaceholderImage(R.drawable.img_album_normal);
        AVFrescoHelper.bindDrawableResource(this.c, R.drawable.img_album_normal);
        this.i = false;
    }

    public final void LIZLLL() {
        if (RecordAlbumIconLoadOpti.LIZLLL) {
            return;
        }
        if (RecordDockerBarFixFontScale.LIZ()) {
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && !this.n) {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(this.d, false);
                View view = this.f12646m;
                if (view != null && view.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams = this.f12646m.getLayoutParams();
                    layoutParams.height = C739390Ssg.LIZ(120.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f12646m, layoutParams);
                    return;
                }
                return;
            }
            return;
        }
        float fViewZoomRatio = 54.0f;
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && !this.n) {
            fViewZoomRatio = 54.0f * C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio();
            View view2 = this.f12646m;
            if (view2 != null && view2.getLayoutParams() != null) {
                this.f12646m.getLayoutParams().height = C739390Ssg.LIZ(120.0f);
            }
        }
        C679090Qdc.LIZ(fViewZoomRatio, fViewZoomRatio, this.d);
        this.b.setTextSize(2, 13.0f);
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(C427150GiE.LIZIZ(this.h, 12.0d));
        this.c.getHierarchy().setRoundingParams(roundingParams);
        C679090Qdc.LIZJ(this.b, 0, Integer.valueOf(C427150GiE.LIZIZ(this.h, 2.0d)), 0, 0);
        this.c.getHierarchy().setPlaceholderImage(R.drawable.img_album_normal);
        C679090Qdc.LIZ(44.0f, 44.0f, this.g);
        this.e.setBackgroundResource(R.drawable.__res_0x7f084144);
        this.f.setImageResource(R.drawable.__res_0x7f080e0a);
        this.f.setVisibility(8);
    }

    public void setShortVideoContext(ShortVideoContext shortVideoContext) {
        this.a = shortVideoContext;
    }

    public void setText(int i) {
        this.b.setText(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.UploadButton", "com_ss_android_ugc_aweme_shortvideo_widget_UploadButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        int iLIZ;
        int i;
        if (C692320Qyx.LIZ()) {
            return;
        }
        if (this.i && RecordAlbumIconLoadOpti.LJFF) {
            return;
        }
        this.i = true;
        if (CreativePermissionManager.LJIIJJI(17, this.h)) {
            if (!RecordComponentsPerfExperiment.LIZ()) {
                AVPerformance.a.step("tool_performance_record_album_cover_loaded_time", "loadImage");
            }
            if (q && !RecordAlbumIconLoadOpti.LJ) {
                if (RecordAlbumIconLoadOpti.LIZLLL || RecordDockerBarFixFontScale.LIZ()) {
                    LIZJ();
                }
            } else {
                LIZLLL();
                String cachedIconPath = getCachedIconPath();
                if (cachedIconPath != null) {
                    this.j = cachedIconPath;
                    if (RecordAlbumIconLoadOpti.LIZJ) {
                        if (!Fresco.hasBeenInitialized()) {
                            Fresco.initialize(getContext().getApplicationContext(), null, null);
                        }
                        int iLIZ2 = C423810Gcq.LIZ(50.0d);
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(cachedIconPath));
                        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(iLIZ2, iLIZ2));
                        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
                        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
                        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
                        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                        this.k = -1;
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                        pipelineDraweeControllerBuilder.setImageOriginListener(new ImageOriginListener() { // from class: X.0QdP
                            @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                            public final void onImageLoaded(String str, int i2, boolean z2) {
                                this.LIZ.k = i2;
                            }
                        });
                        pipelineDraweeControllerBuilder.setControllerListener(new C678910QdK(this));
                        this.c.setController(pipelineDraweeControllerBuilder.build());
                    } else {
                        AnimatedImageView animatedImageView = this.c;
                        if (animatedImageView != null && animatedImageView.getMeasuredWidth() > 0) {
                            iLIZ = this.c.getMeasuredWidth();
                        } else {
                            iLIZ = C423810Gcq.LIZ(32.0d);
                        }
                        if (!Fresco.hasBeenInitialized()) {
                            Fresco.initialize(getContext().getApplicationContext(), null, null);
                        }
                        AVFrescoHelper.bindImage(this.c, FileAdapterUtils.LJII(cachedIconPath).toString(), iLIZ, iLIZ, (Bitmap.Config) null, (RequestListener) null, new BaseControllerListener() { // from class: X.0QdM
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                                this.LIZ.LIZIZ(-1, true);
                                AVPerformance.a.step("tool_performance_record_album_cover_loaded_time", "showCache");
                            }
                        });
                    }
                } else {
                    LIZJ();
                }
            }
            if (z) {
                C2268221DjV.LIZ().LIZJ().LJIIIZ(4, this);
                return;
            }
            if (EnableAlbumIconShowAll.LIZ()) {
                i = 0;
            } else {
                i = 3;
            }
            C2268221DjV.LIZ().LIZJ().LJIIIZ(i, this);
            return;
        }
        if (RecordAlbumIconLoadOpti.LIZLLL || RecordDockerBarFixFontScale.LIZ()) {
            LIZJ();
        }
        Context context = getContext();
        if (context instanceof C14RO) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        ((C678950QdO) C0R63.LIZ(this, fragmentActivity, null).get(C678950QdO.class)).a.observe(C0R66.LIZLLL(this, fragmentActivity), new AObserverS246S0100000_16(this, 4));
    }

    public final void LIZIZ(final int i, final boolean z) {
        if (this.o) {
            return;
        }
        this.o = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        long j = C683960QlT.LIZLLL;
        final long j2 = 0;
        if (j > 0) {
            j2 = jCurrentTimeMillis - j;
        }
        CreativeMonitorExperiment.LJII("tool_performance_operation_cost_time", new Function1() { // from class: X.0Qcn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j3 = j2;
                boolean z2 = z;
                int i2 = i;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                eventMapBuilder.appendParam("type", "tool_performance_show_album_icon");
                eventMapBuilder.appendParam("totaltime", j3);
                eventMapBuilder.appendParam("use_cache", z2 ? 1 : 0);
                eventMapBuilder.appendParam("cold_start", UploadButton.p ? 1 : 0);
                eventMapBuilder.appendParam("show_image_origin", i2);
                return null;
            }
        });
        if (RecordAlbumIconLoadOpti.LJIIIIZZ) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_icon_first_frame", new Function1() { // from class: X.0Qcf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    UploadButton uploadButton = this.a;
                    boolean z2 = z;
                    int i2 = i;
                    long j3 = jCurrentTimeMillis;
                    IPerfStepMonitor.IBuilder iBuilder = (IPerfStepMonitor.IBuilder) obj;
                    uploadButton.getClass();
                    iBuilder.param("use_cache", z2);
                    iBuilder.param("show_image_origin", i2);
                    PerfStepMonitorAddParamHelperKt.LIZIZ(iBuilder, uploadButton.a);
                    iBuilder.step("icon_show", Long.valueOf(j3));
                    iBuilder.pathEndWait("first_do_frame_end");
                    return null;
                }
            });
        }
        p = false;
    }

    public UploadButton(Context context, AttributeSet attributeSet) throws Throwable {
        int i;
        super(context, attributeSet, 0);
        this.j = "";
        this.k = -1;
        this.h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        boolean z = RecordAlbumIconLoadOpti.LIZLLL;
        if (!z && !RecordDockerBarFixFontScale.LIZ()) {
            i = R.layout.__res_0x7f0d44c8;
        } else {
            i = R.layout.__res_0x7f0d44c9;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, this, true);
        this.f12646m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.c = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nsz);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f12646m, R.id._3ia_res_0x7f0abfa7);
        if (!z) {
            this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f12646m, R.id.gdn);
            if (!RecordDockerBarFixFontScale.LIZ()) {
                this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f12646m, R.id.whd);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f12646m, R.id.ns4);
                this.e = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f12646m, R.id.ns0);
                this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f12646m, R.id.ns1);
                this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f12646m, R.id.i0k);
            }
        }
        LIZLLL();
    }

    @Override // X.InterfaceC678110Qc2
    public final void LJJZZIII(boolean z, int i, List<MediaModel> list, AbstractC678180Qc9 abstractC678180Qc9) {
        final int iLIZ;
        MediaModel mediaModel;
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("tool_performance_record_album_cover_loaded_time", "bindImage");
        }
        if (z && (i == 1 || i == 5 || i == 3 || i == 4 || (i == 0 && EnableAlbumIconShowAll.LIZ()))) {
            if (list != null && !list.isEmpty()) {
                Task.callInBackground(new ACallableS399S0100000_12(list, (List<? extends MediaModel>) 37));
            }
            LIZLLL();
            AnimatedImageView animatedImageView = this.c;
            if (animatedImageView != null && animatedImageView.getMeasuredWidth() > 0) {
                iLIZ = this.c.getMeasuredWidth();
            } else {
                iLIZ = C423810Gcq.LIZ(32.0d);
            }
            if (list != null && list.size() > 0 && (mediaModel = list.get(0)) != null) {
                final String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AlbumIconPreload onMediaPageLoaded currentIconPath:");
                sb.append(this.j);
                sb.append(" uploadIconPath:");
                sb.append(fileLocalUriPath);
                C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
                if (RecordAlbumIconLoadOpti.LJI) {
                    if (TextUtils.equals(fileLocalUriPath, this.j)) {
                        return;
                    } else {
                        this.j = fileLocalUriPath;
                    }
                }
                if (this.i && RecordAlbumIconLoadOpti.LJII) {
                    TimonTransmit.android_view_View_postDelayed(this.c, new Runnable() { // from class: X.0QdL
                        @Override // java.lang.Runnable
                        public final void run() {
                            UploadButton uploadButton = this.a;
                            String str = fileLocalUriPath;
                            int i2 = iLIZ;
                            AVFrescoHelper.bindImage(uploadButton.c, FileAdapterUtils.LJII(str).toString(), i2, i2, (Bitmap.Config) null, (RequestListener) null, new C678940QdN(uploadButton));
                        }
                    }, 500L);
                    return;
                } else {
                    AVFrescoHelper.bindImage(this.c, FileAdapterUtils.LJII(fileLocalUriPath).toString(), iLIZ, iLIZ, (Bitmap.Config) null, (RequestListener) null, new C678940QdN(this));
                    return;
                }
            }
            LIZJ();
            return;
        }
        C1G59.LJI(C418110GKw.LIZIZ, "UploadButton onMediaPageLoaded failed");
    }
}
