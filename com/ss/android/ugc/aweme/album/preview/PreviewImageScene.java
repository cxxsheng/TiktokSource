package com.ss.android.ugc.aweme.album.preview;

import X.AbstractC2201941Azt;
import X.C0QMR;
import X.C0QOR;
import X.C0QVF;
import X.C0QYP;
import X.C0QYS;
import X.C1898770zOy;
import X.C706770RhA;
import X.C838650WoO;
import X.InterfaceC2312111FVm;
import X.InterfaceC676270QXu;
import X.InterpolatorC699070RNm;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.preview.PreviewImageScene;
import com.ss.android.ugc.aweme.album.utils.AlbumBitmapProcessors;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.property.AlbumImportConfig;
import com.ss.android.ugc.aweme.property.AlbumPreviewImportConfig;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class PreviewImageScene extends AbstractC2201941Azt implements C0QOR {
    public InterfaceC676270QXu a;
    public MyMediaModel b;
    public ScaleGestureLayout d;
    public boolean f;
    public long g;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 203));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 202));

    @Override // X.C0QOR
    public final void LJIIL() {
    }

    @Override // X.C0QOR
    public final void LJIJI() {
    }

    @Override // X.C0QOR
    public final void onBackPress() {
        LLJJIJIL();
    }

    public final SimpleDraweeView LLJJJ() {
        return (SimpleDraweeView) this.c.getValue();
    }

    public final void LLJJIJIL() {
        final View viewX1;
        InterfaceC676270QXu interfaceC676270QXu = this.a;
        if (interfaceC676270QXu != null && (viewX1 = interfaceC676270QXu.X1()) != null) {
            C0QYS c0qys = new C0QYS() { // from class: X.0QYC
                @Override // X.C0QYS
                public final View LIZ() {
                    return viewX1;
                }
            };
            ScaleGestureLayout scaleGestureLayout = this.d;
            if (scaleGestureLayout != null) {
                scaleGestureLayout.LIZLLL(c0qys.LIZIZ(), c0qys.LIZJ(), new C838650WoO(), LLJJIJIIJIL(), new ALambdaS847S0100000_16(this, 204));
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        InterfaceC676270QXu interfaceC676270QXu2 = this.a;
        if (interfaceC676270QXu2 != null) {
            interfaceC676270QXu2.onExit();
        }
    }

    @Override // X.C0QOR
    public final void LLIIIJ() {
        String editedFileLocalUriPath;
        String fileLocalUriPath;
        Uri uriLJII;
        String editedFileLocalUriPath2;
        MyMediaModel myMediaModel = this.b;
        String fileLocalUriPath2 = null;
        if (myMediaModel != null) {
            editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath();
        } else {
            editedFileLocalUriPath = null;
        }
        if (FileUtils.LIZJ(editedFileLocalUriPath)) {
            MyMediaModel myMediaModel2 = this.b;
            if (myMediaModel2 == null || (editedFileLocalUriPath2 = myMediaModel2.getEditedFileLocalUriPath()) == null) {
                editedFileLocalUriPath2 = "";
            }
            uriLJII = Uri.fromFile(C1898770zOy.LIZ(editedFileLocalUriPath2, false));
        } else {
            MyMediaModel myMediaModel3 = this.b;
            if (myMediaModel3 != null) {
                fileLocalUriPath = myMediaModel3.getFileLocalUriPath();
            } else {
                fileLocalUriPath = null;
            }
            uriLJII = FileAdapterUtils.LJII(fileLocalUriPath);
        }
        MyMediaModel myMediaModel4 = this.b;
        if (myMediaModel4 != null) {
            fileLocalUriPath2 = myMediaModel4.getFileLocalUriPath();
        }
        LLJLIL(uriLJII, fileLocalUriPath2);
    }

    public final C0QYP LLJJIJIIJIL() {
        C0QYP c0qyp = new C0QYP();
        c0qyp.LJ = 220L;
        c0qyp.LJFF = 220L;
        c0qyp.LJI = 220L;
        c0qyp.LJII = 220L;
        Pair<PointF, PointF> pair = C0QVF.LIZ;
        c0qyp.LIZ = new InterpolatorC699070RNm(pair.getFirst(), pair.getSecond());
        c0qyp.LIZIZ = new InterpolatorC699070RNm(pair.getFirst(), pair.getSecond());
        c0qyp.LIZJ = new InterpolatorC699070RNm(pair.getFirst(), pair.getSecond());
        c0qyp.LIZLLL = new InterpolatorC699070RNm(pair.getFirst(), pair.getSecond());
        return c0qyp;
    }

    @Override // X.C0QOR
    public final void LJLLILLLL(MyMediaModel myMediaModel) {
        this.b = myMediaModel;
    }

    @Override // X.AbstractC2201941Azt
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            ScaleGestureLayout scaleGestureLayout = this.d;
            if (scaleGestureLayout != null) {
                scaleGestureLayout.LJIIJ();
                return;
            }
            return;
        }
        this.g = SystemClock.uptimeMillis();
    }

    public final void LLJJJIL(boolean z) {
        PreviewRootScene previewRootScene;
        if (this.f) {
            this.f = false;
            InterfaceC676270QXu interfaceC676270QXu = this.a;
            Long lValueOf = null;
            if ((interfaceC676270QXu instanceof PreviewRootScene) && (previewRootScene = (PreviewRootScene) interfaceC676270QXu) != null) {
                lValueOf = Long.valueOf(previewRootScene.L);
            }
            C0QMR.LIZJ(false, true, z, lValueOf);
            return;
        }
        C0QMR.LIZJ(false, false, z, Long.valueOf(this.g));
        this.g = 0L;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        InterfaceC676270QXu interfaceC676270QXu;
        super.onActivityCreated(bundle);
        InterfaceC676270QXu interfaceC676270QXu2 = this.a;
        if (interfaceC676270QXu2 != null && interfaceC676270QXu2.Z1() && (interfaceC676270QXu = this.a) != null) {
            interfaceC676270QXu.setFirstEnter(false);
        }
        getUserVisibleHintLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0QVL
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                InterfaceC676270QXu interfaceC676270QXu3;
                if (((View) this.a.e.getValue()).getVisibility() == 0 && (interfaceC676270QXu3 = this.a.a) != null) {
                    interfaceC676270QXu3.i2(R.string.__res_0x7f116712);
                }
            }
        });
    }

    public static void LLJJL(long j, boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put("time_elapse", j);
            }
            TerminalMonitor.monitorStatusRate("tool_performance_preview_image_render_time", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.pre2.pre134", "morenti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C0QOR
    public final void LJJL(int i, InterfaceC676270QXu controller) {
        boolean z;
        PreviewRootScene previewRootScene;
        PreviewRootScene previewRootScene2;
        PreviewGestureViewPager previewGestureViewPagerLLLFF;
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = controller;
        boolean z2 = false;
        if (controller.Z1() && ((z = controller instanceof PreviewRootScene)) && (previewRootScene = (PreviewRootScene) controller) != null && previewRootScene.LLLFF() != null && z && (previewRootScene2 = (PreviewRootScene) controller) != null && (previewGestureViewPagerLLLFF = previewRootScene2.LLLFF()) != null && previewGestureViewPagerLLLFF.getCurrentItem() == i) {
            z2 = true;
        }
        this.f = z2;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        String editedFileLocalUriPath;
        String fileLocalUriPath;
        Uri uriLJII;
        InterfaceC676270QXu interfaceC676270QXu;
        final View viewX1;
        String editedFileLocalUriPath2;
        int width;
        int height;
        int rotateDegree;
        int height2;
        int width2;
        AvAlbumModel avAlbumModel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ScaleGestureLayout scaleGestureLayout = (ScaleGestureLayout) requireViewById(R.id.jx0);
        this.d = scaleGestureLayout;
        InterfaceC2312111FVm interfaceC2312111FVm = new InterfaceC2312111FVm() { // from class: X.0QY1
            @Override // X.InterfaceC2312111FVm
            public final void LJJJLZIJ() {
            }

            @Override // X.InterfaceC2312111FVm
            public final void onLongPress() {
            }

            @Override // X.InterfaceC2312111FVm
            public final void onExit() {
                this.LIZ.LLJJIJIL();
            }

            @Override // X.InterfaceC2312111FVm
            public final void LIZIZ() {
                InterfaceC676270QXu interfaceC676270QXu2 = this.LIZ.a;
                if (interfaceC676270QXu2 != null) {
                    interfaceC676270QXu2.LIZIZ();
                }
            }

            @Override // X.InterfaceC2312111FVm
            public final void onClick() {
                InterfaceC676270QXu interfaceC676270QXu2 = this.LIZ.a;
                if (interfaceC676270QXu2 != null) {
                    interfaceC676270QXu2.LLLIIII();
                }
            }

            @Override // X.InterfaceC2312111FVm
            public final void LIZ(float f) {
                InterfaceC676270QXu interfaceC676270QXu2 = this.LIZ.a;
                if (interfaceC676270QXu2 != null) {
                    interfaceC676270QXu2.LLZLL(f);
                }
            }

            @Override // X.InterfaceC2312111FVm
            public final void onScaleEnd(float f) {
                InterfaceC676270QXu interfaceC676270QXu2 = this.LIZ.a;
                if (interfaceC676270QXu2 != null) {
                    interfaceC676270QXu2.W1(f, false);
                }
            }
        };
        if (scaleGestureLayout != null) {
            InterfaceC676270QXu interfaceC676270QXu2 = this.a;
            if (interfaceC676270QXu2 != null && (avAlbumModel = interfaceC676270QXu2.getAvAlbumModel()) != null) {
                float f = avAlbumModel.o3;
                if (f != -1.0f) {
                    scaleGestureLayout.setMaxScaleValue(f);
                }
                if (avAlbumModel.C3 != -1.0f) {
                    scaleGestureLayout.setMinScaleValue(avAlbumModel.o3);
                }
                float f2 = avAlbumModel.G3;
                if (f2 != -1.0f) {
                    scaleGestureLayout.setDoubleClickScaleValue(f2);
                }
            }
            MyMediaModel myMediaModel = this.b;
            if (myMediaModel == null || ((rotateDegree = myMediaModel.getRotateDegree()) != 90 && rotateDegree != 270)) {
                MyMediaModel myMediaModel2 = this.b;
                if (myMediaModel2 != null) {
                    width = myMediaModel2.getWidth();
                } else {
                    width = 0;
                }
                MyMediaModel myMediaModel3 = this.b;
                if (myMediaModel3 != null) {
                    height = myMediaModel3.getHeight();
                } else {
                    height = 0;
                }
                scaleGestureLayout.LJIILIIL(width, height);
            } else {
                MyMediaModel myMediaModel4 = this.b;
                if (myMediaModel4 != null) {
                    height2 = myMediaModel4.getHeight();
                } else {
                    height2 = 0;
                }
                MyMediaModel myMediaModel5 = this.b;
                if (myMediaModel5 != null) {
                    width2 = myMediaModel5.getWidth();
                } else {
                    width2 = 0;
                }
                scaleGestureLayout.LJIILIIL(height2, width2);
            }
            scaleGestureLayout.setZoomListener(interfaceC2312111FVm);
        }
        MyMediaModel myMediaModel6 = this.b;
        String fileLocalUriPath2 = null;
        if (myMediaModel6 != null) {
            editedFileLocalUriPath = myMediaModel6.getEditedFileLocalUriPath();
        } else {
            editedFileLocalUriPath = null;
        }
        if (FileUtils.LIZJ(editedFileLocalUriPath)) {
            MyMediaModel myMediaModel7 = this.b;
            if (myMediaModel7 == null || (editedFileLocalUriPath2 = myMediaModel7.getEditedFileLocalUriPath()) == null) {
                editedFileLocalUriPath2 = "";
            }
            uriLJII = Uri.fromFile(C1898770zOy.LIZ(editedFileLocalUriPath2, false));
        } else {
            MyMediaModel myMediaModel8 = this.b;
            if (myMediaModel8 != null) {
                fileLocalUriPath = myMediaModel8.getFileLocalUriPath();
            } else {
                fileLocalUriPath = null;
            }
            uriLJII = FileAdapterUtils.LJII(fileLocalUriPath);
        }
        MyMediaModel myMediaModel9 = this.b;
        if (myMediaModel9 != null) {
            fileLocalUriPath2 = myMediaModel9.getFileLocalUriPath();
        }
        LLJLIL(uriLJII, fileLocalUriPath2);
        if (getUserVisibleHint() && (interfaceC676270QXu = this.a) != null && (viewX1 = interfaceC676270QXu.X1()) != null) {
            C0QYS c0qys = new C0QYS() { // from class: X.0QYF
                @Override // X.C0QYS
                public final View LIZ() {
                    return viewX1;
                }
            };
            ScaleGestureLayout scaleGestureLayout2 = this.d;
            if (scaleGestureLayout2 != null) {
                scaleGestureLayout2.LIZJ(c0qys.LIZIZ(), c0qys.LIZJ(), new C838650WoO(), LLJJIJIIJIL());
            }
        }
    }

    public final void LLJLIL(Uri uri, String str) {
        int iLJIIIZ;
        int iLJI;
        boolean z;
        Bitmap.Config config;
        String mimeType;
        MyMediaModel myMediaModel;
        String mimeType2;
        MyMediaModel myMediaModel2;
        int rotateDegree;
        View viewX1;
        LLJJJ().setVisibility(8);
        ((ImageView) this.e.getValue()).setVisibility(8);
        int rotateDegree2 = 0;
        if (str != null && str.length() != 0 && uri != null) {
            LLJJJ().setVisibility(0);
            LLJJJ().setFocusable(true);
            LLJJJ().setFocusableInTouchMode(true);
            LLJJJ().requestFocus();
            LLJJJ().requestFocusFromTouch();
            int iLJIIIZ2 = C706770RhA.LJIIIZ(getActivity());
            int iLJI2 = C706770RhA.LJI(getActivity());
            MyMediaModel myMediaModel3 = this.b;
            if (myMediaModel3 != null && (myMediaModel3.getWidth() > iLJIIIZ2 || myMediaModel3.getHeight() > iLJI2)) {
                iLJIIIZ = C706770RhA.LJIIIZ(getActivity());
                iLJI = C706770RhA.LJI(getActivity());
                z = true;
            } else {
                iLJIIIZ = -1;
                iLJI = -1;
                z = false;
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0QY0
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str2, Throwable th) {
                    super.onFailure(str2, th);
                    this.LIZ.LLJJJIL(false);
                    this.LIZ.getClass();
                    PreviewImageScene.LLJJL(0L, false);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    super.onFinalImageSet(str2, obj, animatable);
                    this.LIZ.LLJJJIL(true);
                    PreviewImageScene previewImageScene = this.LIZ;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    previewImageScene.getClass();
                    PreviewImageScene.LLJJL(jElapsedRealtime2, true);
                }
            };
            SimpleDraweeView simpleDraweeViewLLJJJ = LLJJJ();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            InterfaceC676270QXu interfaceC676270QXu = this.a;
            ResizeOptions resizeOptions = null;
            if (interfaceC676270QXu != null && (viewX1 = interfaceC676270QXu.X1()) != null) {
                resizeOptions = new ResizeOptions(viewX1.getWidth(), viewX1.getHeight());
            }
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
            MyMediaModel myMediaModel4 = this.b;
            if (myMediaModel4 != null && (mimeType2 = myMediaModel4.getMimeType()) != null && mimeType2.length() != 0 && ((AlbumImportConfig.LIZ().contains(mimeType2) || ((Set) AlbumPreviewImportConfig.LIZJ.getValue()).contains(mimeType2)) && (myMediaModel2 = this.b) != null && myMediaModel2.getRotateDegree() > 0)) {
                imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.forceRotation(0));
                MyMediaModel myMediaModel5 = this.b;
                if (myMediaModel5 != null) {
                    rotateDegree = myMediaModel5.getRotateDegree();
                } else {
                    rotateDegree = 0;
                }
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(AlbumBitmapProcessors.LIZ(rotateDegree));
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setLowResImageRequest(imageRequestBuilderNewBuilderWithSource.build());
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource2 = ImageRequestBuilder.newBuilderWithSource(uri);
            if (iLJIIIZ > 0 && iLJI > 0) {
                imageRequestBuilderNewBuilderWithSource2.setResizeOptions(new ResizeOptions(iLJIIIZ, iLJI));
            }
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder2 = new ImageDecodeOptionsBuilder();
            if (z) {
                config = Bitmap.Config.RGB_565;
            } else {
                config = Bitmap.Config.ARGB_8888;
            }
            imageDecodeOptionsBuilder2.setBitmapConfig(config);
            imageRequestBuilderNewBuilderWithSource2.setImageDecodeOptions(imageDecodeOptionsBuilder2.build());
            MyMediaModel myMediaModel6 = this.b;
            if (myMediaModel6 != null && (mimeType = myMediaModel6.getMimeType()) != null && mimeType.length() != 0 && ((AlbumImportConfig.LIZ().contains(mimeType) || ((Set) AlbumPreviewImportConfig.LIZJ.getValue()).contains(mimeType)) && (myMediaModel = this.b) != null && myMediaModel.getRotateDegree() > 0)) {
                imageRequestBuilderNewBuilderWithSource2.setRotationOptions(RotationOptions.forceRotation(0));
                MyMediaModel myMediaModel7 = this.b;
                if (myMediaModel7 != null) {
                    rotateDegree2 = myMediaModel7.getRotateDegree();
                }
                imageRequestBuilderNewBuilderWithSource2.setPostprocessor(AlbumBitmapProcessors.LIZ(rotateDegree2));
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource2.build());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(LLJJJ().getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
            simpleDraweeViewLLJJJ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            return;
        }
        ((ImageView) this.e.getValue()).setVisibility(0);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e66, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
