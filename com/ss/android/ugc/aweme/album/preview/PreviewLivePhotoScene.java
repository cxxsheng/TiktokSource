package com.ss.android.ugc.aweme.album.preview;

import X.AbstractC2201941Azt;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C0QMR;
import X.C0QOR;
import X.C0QVF;
import X.C0QYP;
import X.C0QYS;
import X.C1868270ybm;
import X.C2268221DjV;
import X.C427150GiE;
import X.C838650WoO;
import X.InterfaceC2312111FVm;
import X.InterfaceC676270QXu;
import X.InterpolatorC699070RNm;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.settings.AlbumLivePhotoPreviewPlayAll;
import com.ss.android.ugc.aweme.album.utils.AlbumBitmapProcessors;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.AlbumImportConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes9.dex */
public final class PreviewLivePhotoScene extends AbstractC2201941Azt implements C0QOR {
    public MyMediaModel b;
    public InterfaceC676270QXu c;
    public boolean e;
    public boolean f;
    public Surface g;
    public View h;
    public ScaleGestureLayout k;
    public Function0<Unit> p;
    public volatile boolean q;
    public Activity r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f8578t;
    public volatile boolean u;
    public boolean v;
    public boolean w;
    public Boolean x;
    public DisplayStatus a = DisplayStatus.NONE;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(98));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 211));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 213));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 214));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8577m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 205));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 212));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 208));

    @Override // X.C0QOR
    public final void LJIJI() {
    }

    @Override // X.C0QOR
    public final void onBackPress() {
        LLJLIL();
    }

    public final View LLJLLIL() {
        return (View) this.n.getValue();
    }

    public final TextureView LLLII() {
        return (TextureView) this.j.getValue();
    }

    public final SimpleDraweeView LLLIIIIL() {
        return (SimpleDraweeView) this.l.getValue();
    }

    public final TTVideoEngine LLLIIL() {
        return (TTVideoEngine) this.d.getValue();
    }

    public final String LLJLLL() {
        String editedFileLocalUriPath;
        MyMediaModel myMediaModel = this.b;
        String fileLocalUriPath = null;
        if (myMediaModel != null) {
            editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath();
        } else {
            editedFileLocalUriPath = null;
        }
        MyMediaModel myMediaModel2 = this.b;
        if (myMediaModel2 != null) {
            fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
        }
        return (String) LLL(editedFileLocalUriPath, fileLocalUriPath);
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        if (getUserVisibleHint() && this.e) {
            LLJJJIL("onPause");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    @Override // X.C0QOR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            r2 = this;
            boolean r0 = r2.isPlaying()
            if (r0 != 0) goto L21
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r2.b
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r0.y
        L12:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
            if (r1 == r0) goto L1c
        L16:
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 != 0) goto L21
        L1c:
            java.lang.String r0 = "onPageIdle"
            r2.LLJJL(r0)
        L21:
            return
        L22:
            r1 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene.LJIIL():void");
    }

    @Override // X.C0QOR
    public final void LLIIIJ() {
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getMain().getImmediate(), null, new PreviewLivePhotoScene$refreshEditedResource$1(this, null), 2, null);
    }

    public final void LLJLIL() {
        final View viewX1;
        InterfaceC676270QXu interfaceC676270QXu = this.c;
        if (interfaceC676270QXu != null && (viewX1 = interfaceC676270QXu.X1()) != null) {
            C0QYS c0qys = new C0QYS() { // from class: X.0QYD
                @Override // X.C0QYS
                public final View LIZ() {
                    return viewX1;
                }
            };
            ScaleGestureLayout scaleGestureLayout = this.k;
            if (scaleGestureLayout != null) {
                scaleGestureLayout.LIZLLL(c0qys.LIZIZ(), c0qys.LIZJ(), new C838650WoO(), LLJJJ(), new ALambdaS847S0100000_16(this, 206));
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        InterfaceC676270QXu interfaceC676270QXu2 = this.c;
        if (interfaceC676270QXu2 != null) {
            interfaceC676270QXu2.onExit();
        }
    }

    public final Integer LLJZIJLIL() {
        Integer numValueOf;
        MyMediaModel myMediaModel = this.b;
        Integer numValueOf2 = null;
        if (myMediaModel != null) {
            numValueOf = Integer.valueOf(myMediaModel.getEditedHeight());
        } else {
            numValueOf = null;
        }
        MyMediaModel myMediaModel2 = this.b;
        if (myMediaModel2 != null) {
            numValueOf2 = Integer.valueOf(myMediaModel2.getHeight());
        }
        return (Integer) LLL(numValueOf, numValueOf2);
    }

    public final Integer LLLFF() {
        Integer numValueOf;
        MyMediaModel myMediaModel = this.b;
        Integer numValueOf2 = null;
        if (myMediaModel != null) {
            numValueOf = Integer.valueOf(myMediaModel.getEditedWidth());
        } else {
            numValueOf = null;
        }
        MyMediaModel myMediaModel2 = this.b;
        if (myMediaModel2 != null) {
            numValueOf2 = Integer.valueOf(myMediaModel2.getWidth());
        }
        return (Integer) LLL(numValueOf, numValueOf2);
    }

    public final String LLLIILIL() {
        String fileLocalUriPath;
        String fileLocalUriPath2;
        LivePhotoExportModel livePhotoExportModel;
        MediaModel videoModel;
        MyMediaModel myMediaModel = this.b;
        if (myMediaModel == null || (livePhotoExportModel = myMediaModel.x) == null || (videoModel = livePhotoExportModel.getVideoModel()) == null || (fileLocalUriPath = videoModel.getFileLocalUriPath()) == null) {
            fileLocalUriPath = "";
        }
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getVideoUri]: ");
        sb.append(fileLocalUriPath);
        sb.append(" this:");
        MyMediaModel myMediaModel2 = this.b;
        if (myMediaModel2 != null) {
            fileLocalUriPath2 = myMediaModel2.getFileLocalUriPath();
        } else {
            fileLocalUriPath2 = null;
        }
        sb.append(fileLocalUriPath2);
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("PreviewLivePhotoScene");
        return fileLocalUriPath;
    }

    public final boolean isPlaying() {
        String fileLocalUriPath;
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isPlaying] curState:");
        sb.append(LLLIIL().getPlaybackState());
        sb.append(" this:");
        MyMediaModel myMediaModel = this.b;
        if (myMediaModel != null) {
            fileLocalUriPath = myMediaModel.getFileLocalUriPath();
        } else {
            fileLocalUriPath = null;
        }
        sb.append(fileLocalUriPath);
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("PreviewLivePhotoScene");
        if (LLLIIL().getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        String fileLocalUriPath;
        super.onDestroyView();
        LLLIIL().release();
        Surface surface = this.g;
        if (surface != null) {
            surface.release();
        }
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDestroyView] this:");
        MyMediaModel myMediaModel = this.b;
        if (myMediaModel != null) {
            fileLocalUriPath = myMediaModel.getFileLocalUriPath();
        } else {
            fileLocalUriPath = null;
        }
        sb.append(fileLocalUriPath);
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("PreviewLivePhotoScene");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r2 = this;
            super.onResume()
            boolean r0 = r2.getUserVisibleHint()
            if (r0 == 0) goto L28
            boolean r0 = r2.e
            if (r0 == 0) goto L28
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r2.b
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r0.y
        L19:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
            if (r1 == r0) goto L23
        L1d:
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 != 0) goto L28
        L23:
            java.lang.String r0 = "resume"
            r2.LLJJL(r0)
        L28:
            return
        L29:
            r1 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene.onResume():void");
    }

    public final C0QYP LLJJJ() {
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

    public final void LLLILZJ() {
        int paddingStart;
        int paddingTop;
        int measuredHeight;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        if (LLJLLIL() != null && this.h != null) {
            int[] iArr = new int[2];
            View viewLLJLLIL = LLJLLIL();
            if (viewLLJLLIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLLJLLIL, iArr);
            }
            int paddingTop2 = 0;
            int i2 = iArr[0];
            View viewLLJLLIL2 = LLJLLIL();
            if (viewLLJLLIL2 != null) {
                paddingStart = viewLLJLLIL2.getPaddingStart();
            } else {
                paddingStart = 0;
            }
            iArr[0] = i2 + paddingStart;
            int i3 = iArr[1];
            View viewLLJLLIL3 = LLJLLIL();
            if (viewLLJLLIL3 != null) {
                paddingTop = viewLLJLLIL3.getPaddingTop();
            } else {
                paddingTop = 0;
            }
            iArr[1] = i3 + paddingTop;
            View view = (View) this.o.getValue();
            if (view != null) {
                view.measure(0, 0);
            }
            View view2 = (View) this.o.getValue();
            if (view2 != null) {
                measuredHeight = view2.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            int i4 = iArr[1] + measuredHeight;
            int[] iArr2 = new int[2];
            View view3 = this.h;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr2);
            }
            View view4 = this.h;
            if (view4 != null && (layoutParams = view4.getLayoutParams()) != null) {
                i = layoutParams.height;
            } else {
                i = 0;
            }
            int i5 = iArr2[1] + i;
            if (iArr[1] - i5 < C427150GiE.LIZ(12.0d)) {
                View viewLLJLLIL4 = LLJLLIL();
                ViewGroup.LayoutParams layoutParams2 = null;
                if (viewLLJLLIL4 != null) {
                    layoutParams2 = viewLLJLLIL4.getLayoutParams();
                }
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    int i6 = (i5 - i4) + measuredHeight;
                    View viewLLJLLIL5 = LLJLLIL();
                    if (viewLLJLLIL5 != null) {
                        paddingTop2 = viewLLJLLIL5.getPaddingTop();
                    }
                    marginLayoutParams.topMargin = i6 + paddingTop2;
                    View viewLLJLLIL6 = LLJLLIL();
                    if (viewLLJLLIL6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLLJLLIL6, marginLayoutParams);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZLLLI() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.album.model.MyMediaModel r3 = r9.b
            if (r3 != 0) goto L5
            return
        L5:
            X.0QXu r0 = r9.c
            if (r0 == 0) goto L13
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r0.getAvAlbumModel()
            if (r0 == 0) goto L13
            java.lang.String r8 = r0.i
            if (r8 != 0) goto L20
        L13:
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r8 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
        L20:
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r9.b
            r6 = 0
            if (r0 == 0) goto Lcb
            java.lang.String r0 = r0.getEditedFileLocalUriPath()
        L29:
            boolean r7 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r0)
            if (r7 == 0) goto Lc5
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r9.b
            if (r0 == 0) goto Lc2
            java.lang.String r4 = r0.getEditedFileLocalUriPath()
        L37:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
        L3a:
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r2 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.INFINI_PREVIEW
            java.lang.String r1 = r2.getNameSpace()
            if (r7 == 0) goto Lbf
            java.lang.String r0 = "edited_live.mp4"
        L44:
            java.lang.String r5 = X.C1893310zGA.LIZIZ(r8, r4, r1, r0)
            java.lang.String r1 = r2.getNameSpace()
            if (r7 == 0) goto Lbc
            java.lang.String r0 = "edited_live.jpg"
        L50:
            java.lang.String r4 = X.C1893310zGA.LIZIZ(r8, r4, r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.album.utils.AvAlbumUtilsKt.LIZJ(r5)
            if (r0 == 0) goto L75
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r0 = r3.x
            if (r0 == 0) goto Lce
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = r0.getVideoModel()
            r0.setFileLocalUriPath(r5)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r0 = r3.x
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = r0.getImageModel()
            r0.setFileLocalUriPath(r4)
        L74:
            return
        L75:
            X.0JX0 r1 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZ()
            r2 = 0
            if (r1 == 0) goto L89
            java.lang.String r0 = r9.LLJLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r0 = r1.decodeLivePhoto(r0, r5, r4, r2)
            if (r0 != 0) goto Lb9
        L89:
            X.0JX0 r1 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZ()
            if (r1 == 0) goto L9e
            java.lang.String r0 = r9.LLJLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r1.isMotionPhoto(r0)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
        L9e:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L74
            X.0JX0 r1 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZ()
            if (r1 == 0) goto L74
            java.lang.String r0 = r9.LLJLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r0 = r1.decodeMotionPhoto(r0, r5, r4, r2)
            if (r0 == 0) goto L74
        Lb9:
            r3.x = r0
            return
        Lbc:
            java.lang.String r0 = "live.jpg"
            goto L50
        Lbf:
            java.lang.String r0 = "live.mp4"
            goto L44
        Lc2:
            r4 = r6
            goto L37
        Lc5:
            java.lang.String r4 = com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt.LJIIIZ(r3)
            goto L3a
        Lcb:
            r0 = r6
            goto L29
        Lce:
            com.ss.android.ugc.aweme.album.model.MyMediaModel r6 = new com.ss.android.ugc.aweme.album.model.MyMediaModel
            r0 = -1
            r6.<init>(r0)
            r6.setFileLocalUriPath(r4)
            com.ss.android.ugc.aweme.album.model.MyMediaModel r4 = new com.ss.android.ugc.aweme.album.model.MyMediaModel
            r4.<init>(r0)
            r4.setFileLocalUriPath(r5)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r2 = new java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel
            r0 = 0
            r2.<init>(r6, r4, r0)
            r3.x = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene.LLLILZLLLI():void");
    }

    public final void LLLJIL() {
        SmartImageView smartImageView;
        View viewLLJLLIL;
        MyMediaModel myMediaModel = this.b;
        if (myMediaModel != null && LLJLLIL() != null && myMediaModel.isLivePhotoType()) {
            View viewLLJLLIL2 = LLJLLIL();
            TextView textView = null;
            if (viewLLJLLIL2 != null) {
                smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJLLIL2, R.id.nda);
            } else {
                smartImageView = null;
            }
            View viewLLJLLIL3 = LLJLLIL();
            if (viewLLJLLIL3 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJLLIL3, R.id._2zq_res_0x7f0abc19);
            }
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && (viewLLJLLIL = LLJLLIL()) != null) {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(viewLLJLLIL, true);
            }
            if (myMediaModel.y == LivePhotoMode.LIVE) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0803f7);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                if (textView != null) {
                    textView.setText(R.string.__res_0x7f1152cf);
                    return;
                }
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0803f6);
            lightenImageRequestBuilderLoad2.into(smartImageView);
            lightenImageRequestBuilderLoad2.display();
            if (textView == null) {
                return;
            }
            textView.setText(R.string.__res_0x7f1152d0);
        }
    }

    public final void LLLJL() {
        String fileLocalUriPath;
        String mimeType;
        MyMediaModel myMediaModel;
        MyMediaModel myMediaModel2;
        int rotateDegree;
        View viewX1;
        LivePhotoExportModel livePhotoExportModel;
        MediaModel imageModel;
        View view;
        MyMediaModel myMediaModel3 = this.b;
        if (myMediaModel3 == null) {
            return;
        }
        Integer numLLLFF = LLLFF();
        Intrinsics.checkNotNull(numLLLFF);
        int iIntValue = numLLLFF.intValue();
        Integer numLLJZIJLIL = LLJZIJLIL();
        Intrinsics.checkNotNull(numLLJZIJLIL);
        int iIntValue2 = numLLJZIJLIL.intValue();
        if (myMediaModel3.getRotateDegree() == 90 || myMediaModel3.getRotateDegree() == 270) {
            Integer numLLJZIJLIL2 = LLJZIJLIL();
            Intrinsics.checkNotNull(numLLJZIJLIL2);
            iIntValue = numLLJZIJLIL2.intValue();
            Integer numLLLFF2 = LLLFF();
            Intrinsics.checkNotNull(numLLLFF2);
            iIntValue2 = numLLLFF2.intValue();
        }
        LLLIIIIL().getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        LLLL(iIntValue, iIntValue2, LLLIIIIL());
        if (AlbumChangeLivePhotoState.LIZ() && (view = (View) this.i.getValue()) != null) {
            LLLL(iIntValue, iIntValue2, view);
        }
        MyMediaModel myMediaModel4 = this.b;
        if (myMediaModel4 == null || (livePhotoExportModel = myMediaModel4.x) == null || (imageModel = livePhotoExportModel.getImageModel()) == null || (fileLocalUriPath = imageModel.getFileLocalUriPath()) == null) {
            MyMediaModel myMediaModel5 = this.b;
            if (myMediaModel5 != null) {
                fileLocalUriPath = myMediaModel5.getFileLocalUriPath();
            } else {
                fileLocalUriPath = "";
            }
        }
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getImageUri]: ");
        sb.append(fileLocalUriPath);
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("PreviewLivePhotoScene");
        Uri uriLJII = FileAdapterUtils.LJII(fileLocalUriPath);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        String mimeType2 = null;
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PreviewLivePhotoScene$showThumbnail$2(myMediaModel3, this, null), 2, null);
        SimpleDraweeView simpleDraweeViewLLLIIIIL = LLLIIIIL();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriLJII);
        imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
        imageRequestBuilderNewBuilderWithSource.setLocalThumbnailPreviewsEnabled(true);
        imageRequestBuilderNewBuilderWithSource.setMimeType("image/");
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.MEDIUM);
        InterfaceC676270QXu interfaceC676270QXu = this.c;
        if (interfaceC676270QXu != null && (viewX1 = interfaceC676270QXu.X1()) != null) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(viewX1.getWidth(), viewX1.getHeight()));
        }
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        MyMediaModel myMediaModel6 = this.b;
        if (myMediaModel6 != null) {
            mimeType2 = myMediaModel6.getMimeType();
        }
        int rotateDegree2 = 0;
        if (mimeType2 != null && mimeType2.length() != 0 && AlbumImportConfig.LIZ().contains(mimeType2) && (myMediaModel2 = this.b) != null && myMediaModel2.getRotateDegree() > 0) {
            imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.forceRotation(0));
            MyMediaModel myMediaModel7 = this.b;
            if (myMediaModel7 != null) {
                rotateDegree = myMediaModel7.getRotateDegree();
            } else {
                rotateDegree = 0;
            }
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(AlbumBitmapProcessors.LIZ(rotateDegree));
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setLowResImageRequest(imageRequestBuilderNewBuilderWithSource.build());
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource2 = ImageRequestBuilder.newBuilderWithSource(uriLJII);
        imageRequestBuilderNewBuilderWithSource2.setMimeType("image/");
        imageRequestBuilderNewBuilderWithSource2.setRequestPriority(Priority.IMMEDIATE);
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder2 = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder2.setBitmapConfig(Bitmap.Config.ARGB_8888);
        imageRequestBuilderNewBuilderWithSource2.setImageDecodeOptions(imageDecodeOptionsBuilder2.build());
        MyMediaModel myMediaModel8 = this.b;
        if (myMediaModel8 != null && (mimeType = myMediaModel8.getMimeType()) != null && mimeType.length() != 0 && AlbumImportConfig.LIZ().contains(mimeType) && (myMediaModel = this.b) != null && myMediaModel.getRotateDegree() > 0) {
            imageRequestBuilderNewBuilderWithSource2.setRotationOptions(RotationOptions.forceRotation(0));
            MyMediaModel myMediaModel9 = this.b;
            if (myMediaModel9 != null) {
                rotateDegree2 = myMediaModel9.getRotateDegree();
            }
            imageRequestBuilderNewBuilderWithSource2.setPostprocessor(AlbumBitmapProcessors.LIZ(rotateDegree2));
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource2.build());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(LLLIIIIL().getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QY9
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                String fileLocalUriPath2;
                super.onFailure(str, th);
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onFailure] `this`:");
                MyMediaModel myMediaModel10 = this.LIZ.b;
                if (myMediaModel10 != null) {
                    fileLocalUriPath2 = myMediaModel10.getFileLocalUriPath();
                } else {
                    fileLocalUriPath2 = null;
                }
                sb2.append(fileLocalUriPath2);
                sb2.append(" cost:");
                sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb2.append("ms. ");
                c1868270ybm2.LJFF("PreviewLivePhotoScene", StringBuilderCache.release(sb2));
                c1868270ybm2.LJI("PreviewLivePhotoScene", th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener
            public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
                String fileLocalUriPath2;
                super.onFinalImageSet(str, imageInfo, animatable, imageRequest, map);
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onFinalImageSet] this:");
                MyMediaModel myMediaModel10 = this.LIZ.b;
                if (myMediaModel10 != null) {
                    fileLocalUriPath2 = myMediaModel10.getFileLocalUriPath();
                } else {
                    fileLocalUriPath2 = null;
                }
                sb2.append(fileLocalUriPath2);
                sb2.append(" cost:");
                sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb2.append("ms. ");
                c1868270ybm2.LIZIZ("PreviewLivePhotoScene", StringBuilderCache.release(sb2));
            }
        });
        simpleDraweeViewLLLIIIIL.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    @Override // X.C0QOR
    public final void LJLLILLLL(MyMediaModel myMediaModel) {
        this.b = myMediaModel;
    }

    public static void LLLIZZ(PreviewLivePhotoScene previewLivePhotoScene) {
        previewLivePhotoScene.LLLIIL().seekTo(0, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$onActivityCreated$1", f = "PreviewLivePhotoScene.kt", i = {0}, l = {268}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$onActivityCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PreviewLivePhotoScene.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$onActivityCreated$1$1", f = "PreviewLivePhotoScene.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$onActivityCreated$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C02201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ PreviewLivePhotoScene this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02201(PreviewLivePhotoScene previewLivePhotoScene, Continuation<? super C02201> continuation) {
                super(2, continuation);
                this.this$0 = previewLivePhotoScene;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02201(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.LLLILZLLLI();
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C02211 c02211 = new C02211(this.this$0, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, c02211, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$onActivityCreated$1$1$1", f = "PreviewLivePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$onActivityCreated$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C02211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public int label;
                public final /* synthetic */ PreviewLivePhotoScene this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02211(PreviewLivePhotoScene previewLivePhotoScene, Continuation<? super C02211> continuation) {
                    super(2, continuation);
                    this.this$0 = previewLivePhotoScene;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C02211(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Long lValueOf;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.LLLII().setVisibility(0);
                        final PreviewLivePhotoScene previewLivePhotoScene = this.this$0;
                        TTVideoEngine tTVideoEngineLLLIIL = previewLivePhotoScene.LLLIIL();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PreviewLivePhotoScene_");
                        MyMediaModel myMediaModel = previewLivePhotoScene.b;
                        if (myMediaModel != null) {
                            lValueOf = Long.valueOf(myMediaModel.getId());
                        } else {
                            lValueOf = null;
                        }
                        sb.append(lValueOf);
                        tTVideoEngineLLLIIL.setSubTag(StringBuilderCache.release(sb));
                        previewLivePhotoScene.LLLIIL().setLooping(false);
                        previewLivePhotoScene.LLLIIL().setLocalURL(previewLivePhotoScene.LLLIILIL());
                        previewLivePhotoScene.LLLIIL().setIsMute(true);
                        previewLivePhotoScene.LLLIIL().setIntOption(602, 300);
                        if (AlbumChangeLivePhotoState.LIZ()) {
                            previewLivePhotoScene.LLLIIL().setIntOption(20, 0);
                            previewLivePhotoScene.LLLIIL().setIntOption(515, 1);
                        }
                        previewLivePhotoScene.LLLIIL().addVideoEngineCallback(new VideoEngineCallback() { // from class: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$initVideo$1
                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ String getEncryptedLocalTime() {
                                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
                                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onAVBadInterlaced(Map map) {
                                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onBufferEnd(int i) {
                                VideoEngineCallback.CC.$default$onBufferEnd(this, i);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
                                VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                                VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
                                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onFrameDraw(int i, Map map) {
                                VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onInfoIdChanged(int i) {
                                VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                                VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onSARChanged(int i, int i2) {
                                VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                                VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                                VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onVideoStatusException(int i) {
                                VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
                                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final void onCompletion(TTVideoEngine tTVideoEngine) {
                                String subTag;
                                String fileLocalUriPath;
                                LivePhotoExportModel livePhotoExportModel;
                                MediaModel videoModel;
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[onCompletion] engine:");
                                if (tTVideoEngine != null) {
                                    subTag = tTVideoEngine.getSubTag();
                                } else {
                                    subTag = null;
                                }
                                sb2.append(subTag);
                                sb2.append(" this:");
                                sb2.append(previewLivePhotoScene.b);
                                sb2.append(" videoPath:");
                                MyMediaModel myMediaModel2 = previewLivePhotoScene.b;
                                if (myMediaModel2 != null && (livePhotoExportModel = myMediaModel2.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
                                    fileLocalUriPath = videoModel.getFileLocalUriPath();
                                } else {
                                    fileLocalUriPath = null;
                                }
                                sb2.append(fileLocalUriPath);
                                StringBuilderCache.release(sb2);
                                c1868270ybm.LIZLLL("PreviewLivePhotoScene");
                                if (!previewLivePhotoScene.q && ((Boolean) AlbumLivePhotoPreviewPlayAll.LIZ.getValue()).booleanValue()) {
                                    previewLivePhotoScene.LLJJIJIL(null);
                                    previewLivePhotoScene.LLJJJIL("onCompletion");
                                    PreviewLivePhotoScene.LLLIZZ(previewLivePhotoScene);
                                    previewLivePhotoScene.LLLIIL().setIsMute(true);
                                }
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final void onError(Error error) {
                                String fileLocalUriPath;
                                LivePhotoExportModel livePhotoExportModel;
                                MediaModel videoModel;
                                previewLivePhotoScene.getClass();
                                previewLivePhotoScene.LLLILZ(false);
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[onError] ");
                                sb2.append(error);
                                sb2.append(" this:");
                                MyMediaModel myMediaModel2 = previewLivePhotoScene.b;
                                String fileLocalUriPath2 = null;
                                if (myMediaModel2 != null) {
                                    fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
                                } else {
                                    fileLocalUriPath = null;
                                }
                                sb2.append(fileLocalUriPath);
                                sb2.append(" videoPath:");
                                MyMediaModel myMediaModel3 = previewLivePhotoScene.b;
                                if (myMediaModel3 != null && (livePhotoExportModel = myMediaModel3.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
                                    fileLocalUriPath2 = videoModel.getFileLocalUriPath();
                                }
                                sb2.append(fileLocalUriPath2);
                                c1868270ybm.LJFF("PreviewLivePhotoScene", StringBuilderCache.release(sb2));
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                                String subTag;
                                String fileLocalUriPath;
                                LivePhotoExportModel livePhotoExportModel;
                                MediaModel videoModel;
                                PreviewLivePhotoScene previewLivePhotoScene2 = previewLivePhotoScene;
                                previewLivePhotoScene2.e = true;
                                if (!previewLivePhotoScene2.getUserVisibleHint()) {
                                    previewLivePhotoScene.LLJJJIL("onPrepared");
                                }
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[onPrepared] engine:");
                                String fileLocalUriPath2 = null;
                                if (tTVideoEngine != null) {
                                    subTag = tTVideoEngine.getSubTag();
                                } else {
                                    subTag = null;
                                }
                                sb2.append(subTag);
                                sb2.append(" this:");
                                MyMediaModel myMediaModel2 = previewLivePhotoScene.b;
                                if (myMediaModel2 != null) {
                                    fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
                                } else {
                                    fileLocalUriPath = null;
                                }
                                sb2.append(fileLocalUriPath);
                                sb2.append(" videoPath:");
                                MyMediaModel myMediaModel3 = previewLivePhotoScene.b;
                                if (myMediaModel3 != null && (livePhotoExportModel = myMediaModel3.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
                                    fileLocalUriPath2 = videoModel.getFileLocalUriPath();
                                }
                                sb2.append(fileLocalUriPath2);
                                StringBuilderCache.release(sb2);
                                c1868270ybm.LIZLLL("PreviewLivePhotoScene");
                                PreviewLivePhotoScene previewLivePhotoScene3 = previewLivePhotoScene;
                                previewLivePhotoScene3.LLLL(previewLivePhotoScene.LLLIIL().getVideoWidth(), previewLivePhotoScene.LLLIIL().getVideoHeight(), previewLivePhotoScene3.LLLII());
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                                String subTag;
                                String fileLocalUriPath;
                                LivePhotoExportModel livePhotoExportModel;
                                MediaModel videoModel;
                                final PreviewLivePhotoScene previewLivePhotoScene2 = previewLivePhotoScene;
                                SceneExtensionsKt.LIZJ(previewLivePhotoScene2, new Runnable() { // from class: X.0QYA
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PreviewLivePhotoScene.LLJJIJIIJIL(previewLivePhotoScene2);
                                    }
                                });
                                previewLivePhotoScene.LLLILZ(true);
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[onRenderStart] engine:");
                                String fileLocalUriPath2 = null;
                                if (tTVideoEngine != null) {
                                    subTag = tTVideoEngine.getSubTag();
                                } else {
                                    subTag = null;
                                }
                                sb2.append(subTag);
                                sb2.append(" this:");
                                MyMediaModel myMediaModel2 = previewLivePhotoScene.b;
                                if (myMediaModel2 != null) {
                                    fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
                                } else {
                                    fileLocalUriPath = null;
                                }
                                sb2.append(fileLocalUriPath);
                                sb2.append(" videoPath:");
                                MyMediaModel myMediaModel3 = previewLivePhotoScene.b;
                                if (myMediaModel3 != null && (livePhotoExportModel = myMediaModel3.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
                                    fileLocalUriPath2 = videoModel.getFileLocalUriPath();
                                }
                                sb2.append(fileLocalUriPath2);
                                StringBuilderCache.release(sb2);
                                c1868270ybm.LIZLLL("PreviewLivePhotoScene");
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                                String subTag;
                                String fileLocalUriPath;
                                String fileLocalUriPath2;
                                LivePhotoExportModel livePhotoExportModel;
                                MediaModel videoModel;
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[onPlaybackStateChanged] state:");
                                sb2.append(i);
                                sb2.append(" engine:");
                                if (tTVideoEngine != null) {
                                    subTag = tTVideoEngine.getSubTag();
                                } else {
                                    subTag = null;
                                }
                                sb2.append(subTag);
                                sb2.append(" this:");
                                MyMediaModel myMediaModel2 = previewLivePhotoScene.b;
                                if (myMediaModel2 != null) {
                                    fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
                                } else {
                                    fileLocalUriPath = null;
                                }
                                sb2.append(fileLocalUriPath);
                                sb2.append(" videoPath:");
                                MyMediaModel myMediaModel3 = previewLivePhotoScene.b;
                                if (myMediaModel3 != null && (livePhotoExportModel = myMediaModel3.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
                                    fileLocalUriPath2 = videoModel.getFileLocalUriPath();
                                } else {
                                    fileLocalUriPath2 = null;
                                }
                                sb2.append(fileLocalUriPath2);
                                StringBuilderCache.release(sb2);
                                c1868270ybm.LIZLLL("PreviewLivePhotoScene");
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PreviewLivePhotoScene$initVideo$1$onPlaybackStateChanged$1(previewLivePhotoScene, i, tTVideoEngine, null), 3, null);
                            }

                            @Override // com.ss.ttvideoengine.VideoEngineCallback
                            public final void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                                String subTag;
                                String fileLocalUriPath;
                                LivePhotoExportModel livePhotoExportModel;
                                MediaModel videoModel;
                                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[onCurrentPlaybackTimeUpdate] current:");
                                sb2.append(i);
                                sb2.append(" engine:");
                                String fileLocalUriPath2 = null;
                                if (tTVideoEngine != null) {
                                    subTag = tTVideoEngine.getSubTag();
                                } else {
                                    subTag = null;
                                }
                                sb2.append(subTag);
                                sb2.append(" this:");
                                MyMediaModel myMediaModel2 = previewLivePhotoScene.b;
                                if (myMediaModel2 != null) {
                                    fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
                                } else {
                                    fileLocalUriPath = null;
                                }
                                sb2.append(fileLocalUriPath);
                                sb2.append(" videoPath:");
                                MyMediaModel myMediaModel3 = previewLivePhotoScene.b;
                                if (myMediaModel3 != null && (livePhotoExportModel = myMediaModel3.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
                                    fileLocalUriPath2 = videoModel.getFileLocalUriPath();
                                }
                                sb2.append(fileLocalUriPath2);
                                StringBuilderCache.release(sb2);
                                c1868270ybm.LIZLLL("PreviewLivePhotoScene");
                                if (!((Boolean) AlbumLivePhotoPreviewPlayAll.LIZ.getValue()).booleanValue()) {
                                    if (((previewLivePhotoScene.q || !previewLivePhotoScene.isPlaying() || i < 1000) && (previewLivePhotoScene.q || previewLivePhotoScene.isPlaying() || i <= 100)) || previewLivePhotoScene.u) {
                                        return;
                                    }
                                    previewLivePhotoScene.LLJJJIL("onCurrentPlaybackTimeUpdate");
                                    final PreviewLivePhotoScene previewLivePhotoScene2 = previewLivePhotoScene;
                                    SceneExtensionsKt.LIZJ(previewLivePhotoScene2, new Runnable() { // from class: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$initVideo$1$onCurrentPlaybackTimeUpdate$1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            PreviewLivePhotoScene previewLivePhotoScene3 = previewLivePhotoScene2;
                                            previewLivePhotoScene3.LLJJIJIL(new ALambdaS847S0100000_16(previewLivePhotoScene3, 207));
                                        }
                                    });
                                    previewLivePhotoScene.LLLIIL().setIsMute(true);
                                    previewLivePhotoScene.u = true;
                                }
                            }
                        });
                        previewLivePhotoScene.LLLII().setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0QVh
                            @Override // android.view.TextureView.SurfaceTextureListener
                            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                                Intrinsics.checkNotNullParameter(surface, "surface");
                            }

                            @Override // android.view.TextureView.SurfaceTextureListener
                            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                                String fileLocalUriPath;
                                Intrinsics.checkNotNullParameter(surface, "surface");
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[onSurfaceTextureDestroyed] this:");
                                MyMediaModel myMediaModel2 = previewLivePhotoScene.b;
                                if (myMediaModel2 != null) {
                                    fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
                                } else {
                                    fileLocalUriPath = null;
                                }
                                sb2.append(fileLocalUriPath);
                                StringBuilderCache.release(sb2);
                                c1868270ybm.LIZLLL("PreviewLivePhotoScene");
                                return true;
                            }

                            @Override // android.view.TextureView.SurfaceTextureListener
                            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                                String fileLocalUriPath;
                                Intrinsics.checkNotNullParameter(surface, "surface");
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[onSurfaceTextureSizeChanged] this:");
                                MyMediaModel myMediaModel2 = previewLivePhotoScene.b;
                                if (myMediaModel2 != null) {
                                    fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
                                } else {
                                    fileLocalUriPath = null;
                                }
                                sb2.append(fileLocalUriPath);
                                StringBuilderCache.release(sb2);
                                c1868270ybm.LIZLLL("PreviewLivePhotoScene");
                            }

                            /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
                            @Override // android.view.TextureView.SurfaceTextureListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r3, int r4, int r5) {
                                /*
                                    r2 = this;
                                    java.lang.String r0 = "surface"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r1 = r1
                                    android.view.Surface r0 = r1.g
                                    if (r0 != 0) goto L4d
                                    android.view.Surface r0 = new android.view.Surface
                                    r0.<init>(r3)
                                    r1.g = r0
                                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r1
                                    com.ss.ttvideoengine.TTVideoEngine r1 = r0.LLLIIL()
                                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r1
                                    android.view.Surface r0 = r0.g
                                    r1.setSurface(r0)
                                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r1
                                    boolean r0 = r0.getUserVisibleHint()
                                    if (r0 == 0) goto L4d
                                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r1 = r1
                                    r0 = 1
                                    r1.f = r0
                                    boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
                                    if (r0 == 0) goto L3e
                                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r1
                                    com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.b
                                    if (r0 == 0) goto L4e
                                    com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r0.y
                                L3a:
                                    com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
                                    if (r1 == r0) goto L50
                                L3e:
                                    boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
                                    if (r0 == 0) goto L50
                                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r1
                                    com.ss.ttvideoengine.TTVideoEngine r0 = r0.LLLIIL()
                                    r0.prepare()
                                L4d:
                                    return
                                L4e:
                                    r1 = 0
                                    goto L3a
                                L50:
                                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r1 = r1
                                    java.lang.String r0 = "onSurfaceTextureAvailable"
                                    r1.LLJJL(r0)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.TextureViewSurfaceTextureListenerC675620QVh.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
                            }
                        });
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                PreviewLivePhotoScene previewLivePhotoScene = PreviewLivePhotoScene.this;
                Activity activityRequireActivity = previewLivePhotoScene.requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                previewLivePhotoScene.r = activityRequireActivity;
                PreviewLivePhotoScene.this.LLLII().setVisibility(8);
                PreviewLivePhotoScene.this.LLLIIIIL().setVisibility(8);
                View viewLLJLLIL = PreviewLivePhotoScene.this.LLJLLIL();
                if (viewLLJLLIL != null) {
                    viewLLJLLIL.setVisibility(8);
                }
                ((ImageView) PreviewLivePhotoScene.this.f8577m.getValue()).setVisibility(8);
                long jCurrentTimeMillis = System.currentTimeMillis();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                PreviewLivePhotoScene$onActivityCreated$1$fileExists$1 previewLivePhotoScene$onActivityCreated$1$fileExists$1 = new PreviewLivePhotoScene$onActivityCreated$1$fileExists$1(PreviewLivePhotoScene.this, jCurrentTimeMillis, null);
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, previewLivePhotoScene$onActivityCreated$1$fileExists$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!((Boolean) obj).booleanValue()) {
                PreviewLivePhotoScene previewLivePhotoScene2 = PreviewLivePhotoScene.this;
                previewLivePhotoScene2.a = DisplayStatus.FILE_DELETED;
                ((ImageView) previewLivePhotoScene2.f8577m.getValue()).setVisibility(0);
            } else {
                PreviewLivePhotoScene previewLivePhotoScene3 = PreviewLivePhotoScene.this;
                previewLivePhotoScene3.a = DisplayStatus.NORMAL_VIDEO_PLAY;
                previewLivePhotoScene3.LLLIIIIL().setVisibility(0);
                if (AlbumChangeLivePhotoState.LIZ()) {
                    PreviewLivePhotoScene.this.LLLILZJ();
                    View viewLLJLLIL2 = PreviewLivePhotoScene.this.LLJLLIL();
                    if (viewLLJLLIL2 != null) {
                        viewLLJLLIL2.setVisibility(0);
                    }
                }
                BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C02201(PreviewLivePhotoScene.this, null), 2, null);
            }
            Lifecycle userVisibleHintLifecycle = PreviewLivePhotoScene.this.getUserVisibleHintLifecycle();
            final PreviewLivePhotoScene previewLivePhotoScene4 = PreviewLivePhotoScene.this;
            userVisibleHintLifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0QVJ
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    InterfaceC676270QXu interfaceC676270QXu;
                    InterfaceC676270QXu interfaceC676270QXu2;
                    InterfaceC676270QXu interfaceC676270QXu3 = previewLivePhotoScene4.c;
                    if (interfaceC676270QXu3 != null && interfaceC676270QXu3.Z1() && (interfaceC676270QXu2 = previewLivePhotoScene4.c) != null) {
                        interfaceC676270QXu2.setFirstEnter(false);
                    }
                    if (C0QVI.LIZ[previewLivePhotoScene4.a.ordinal()] == 1 && (interfaceC676270QXu = previewLivePhotoScene4.c) != null) {
                        interfaceC676270QXu.i2(R.string.__res_0x7f116712);
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }

    public final void LLLILZ(boolean z) {
        PreviewRootScene previewRootScene;
        if (this.s) {
            this.s = false;
            InterfaceC676270QXu interfaceC676270QXu = this.c;
            Long lValueOf = null;
            if ((interfaceC676270QXu instanceof PreviewRootScene) && (previewRootScene = (PreviewRootScene) interfaceC676270QXu) != null) {
                lValueOf = Long.valueOf(previewRootScene.L);
            }
            C0QMR.LIZJ(true, true, z, lValueOf);
            return;
        }
        C0QMR.LIZJ(true, false, z, Long.valueOf(this.f8578t));
        this.f8578t = 0L;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
    }

    public static void LLJJIJIIJIL(final PreviewLivePhotoScene previewLivePhotoScene) {
        String fileLocalUriPath;
        previewLivePhotoScene.getClass();
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[animateHideCover] call from: ");
        sb.append(new RuntimeException("").getStackTrace()[2]);
        sb.append(" this:");
        MyMediaModel myMediaModel = previewLivePhotoScene.b;
        final Function0 function0 = null;
        if (myMediaModel != null) {
            fileLocalUriPath = myMediaModel.getFileLocalUriPath();
        } else {
            fileLocalUriPath = null;
        }
        sb.append(fileLocalUriPath);
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("PreviewLivePhotoScene");
        if (!previewLivePhotoScene.w) {
            previewLivePhotoScene.w = true;
            previewLivePhotoScene.v = false;
            previewLivePhotoScene.LLLIIIIL().animate().cancel();
            previewLivePhotoScene.LLLIIIIL().animate().alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.0L53
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.a.w = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.LLLIIIIL().setVisibility(8);
                    C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[animateHideCover] onAnimationEnd visibility:");
                    sb2.append(this.a.LLLIIIIL().getVisibility());
                    StringBuilderCache.release(sb2);
                    c1868270ybm2.LIZLLL("PreviewLivePhotoScene");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    this.a.w = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[animateHideCover] onAnimationStart visibility:");
                    sb2.append(this.a.LLLIIIIL().getVisibility());
                    StringBuilderCache.release(sb2);
                    c1868270ybm2.LIZLLL("PreviewLivePhotoScene");
                }
            }).start();
        }
    }

    public final void LLJJIJIL(final Function0<Unit> function0) {
        String fileLocalUriPath;
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[animateShowCover] call from: ");
        sb.append(new RuntimeException("").getStackTrace()[2]);
        sb.append(" this:");
        MyMediaModel myMediaModel = this.b;
        if (myMediaModel != null) {
            fileLocalUriPath = myMediaModel.getFileLocalUriPath();
        } else {
            fileLocalUriPath = null;
        }
        sb.append(fileLocalUriPath);
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("PreviewLivePhotoScene");
        if (this.v) {
            return;
        }
        this.v = true;
        this.w = false;
        LLLIIIIL().animate().cancel();
        LLLIIIIL().setVisibility(0);
        LLLIIIIL().animate().alpha(1.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.0L52
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.v = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[animateShowCover] onAnimationEnd visibility:");
                sb2.append(this.a.LLLIIIIL().getVisibility());
                StringBuilderCache.release(sb2);
                c1868270ybm2.LIZLLL("PreviewLivePhotoScene");
                this.a.LLLIIIIL().setVisibility(0);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                this.a.v = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[animateShowCover] onAnimationStart visibility:");
                sb2.append(this.a.LLLIIIIL().getVisibility());
                StringBuilderCache.release(sb2);
                c1868270ybm2.LIZLLL("PreviewLivePhotoScene");
            }
        }).start();
    }

    public final void LLJJJIL(String str) {
        String fileLocalUriPath;
        LivePhotoExportModel livePhotoExportModel;
        MediaModel videoModel;
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[doPause] call from: ");
        sb.append(str);
        sb.append(' ');
        sb.append(new RuntimeException("").getStackTrace()[1]);
        sb.append(" this:");
        MyMediaModel myMediaModel = this.b;
        String fileLocalUriPath2 = null;
        if (myMediaModel != null) {
            fileLocalUriPath = myMediaModel.getFileLocalUriPath();
        } else {
            fileLocalUriPath = null;
        }
        sb.append(fileLocalUriPath);
        sb.append(" videoPath:");
        MyMediaModel myMediaModel2 = this.b;
        if (myMediaModel2 != null && (livePhotoExportModel = myMediaModel2.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
            fileLocalUriPath2 = videoModel.getFileLocalUriPath();
        }
        sb.append(fileLocalUriPath2);
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("PreviewLivePhotoScene");
        LLLIIL().pause();
    }

    public final void LLJJL(String str) {
        String fileLocalUriPath;
        LivePhotoExportModel livePhotoExportModel;
        MediaModel videoModel;
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[doPlay] call from: ");
        sb.append(str);
        sb.append(' ');
        sb.append(new RuntimeException("").getStackTrace()[1]);
        sb.append(" this:");
        MyMediaModel myMediaModel = this.b;
        String fileLocalUriPath2 = null;
        if (myMediaModel != null) {
            fileLocalUriPath = myMediaModel.getFileLocalUriPath();
        } else {
            fileLocalUriPath = null;
        }
        sb.append(fileLocalUriPath);
        sb.append(" videoPath:");
        MyMediaModel myMediaModel2 = this.b;
        if (myMediaModel2 != null && (livePhotoExportModel = myMediaModel2.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
            fileLocalUriPath2 = videoModel.getFileLocalUriPath();
        }
        sb.append(fileLocalUriPath2);
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("PreviewLivePhotoScene");
        LLLIIL().play();
        this.u = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        if (com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ() == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005c  */
    @Override // X.AbstractC2201941Azt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r4) {
        /*
            r3 = this;
            super.setUserVisibleHint(r4)
            if (r4 != 0) goto L66
            com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout r0 = r3.k
            if (r0 == 0) goto Lc
            r0.LJIIJ()
        Lc:
            boolean r0 = r3.e
            java.lang.String r2 = "visibleToUser"
            r1 = 0
            if (r0 == 0) goto L42
            if (r4 == 0) goto L32
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r3.b
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r0.y
        L21:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
            if (r1 == r0) goto L2b
        L25:
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 != 0) goto L32
        L2b:
            r3.LLJJL(r2)
            LLJJIJIIJIL(r3)
        L31:
            return
        L32:
            java.lang.String r0 = "unVisibleToUser"
            r3.LLJJJIL(r0)
            LLLIZZ(r3)
            com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout r0 = r3.k
            if (r0 == 0) goto L31
            r0.clearAnimation()
            return
        L42:
            boolean r0 = r3.f
            if (r0 != 0) goto L31
            android.view.Surface r0 = r3.g
            if (r0 == 0) goto L31
            if (r4 == 0) goto L31
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r3.b
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r0.y
        L58:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
            if (r1 == r0) goto L62
        L5c:
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 != 0) goto L31
        L62:
            r3.LLJJL(r2)
            return
        L66:
            long r0 = android.os.SystemClock.uptimeMillis()
            r3.f8578t = r0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene.setUserVisibleHint(boolean):void");
    }

    @Override // X.C0QOR
    public final void LJJL(int i, InterfaceC676270QXu controller) {
        boolean z;
        PreviewRootScene previewRootScene;
        PreviewRootScene previewRootScene2;
        PreviewGestureViewPager previewGestureViewPagerLLLFF;
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.c = controller;
        boolean z2 = false;
        if (controller.Z1() && ((z = controller instanceof PreviewRootScene)) && (previewRootScene = (PreviewRootScene) controller) != null && previewRootScene.LLLFF() != null && z && (previewRootScene2 = (PreviewRootScene) controller) != null && (previewGestureViewPagerLLLFF = previewRootScene2.LLLFF()) != null && previewGestureViewPagerLLLFF.getCurrentItem() == i) {
            z2 = true;
        }
        this.s = z2;
    }

    public final <T> T LLL(T t2, T t3) {
        String editedFileLocalUriPath;
        if (this.x == null) {
            MyMediaModel myMediaModel = this.b;
            if (myMediaModel != null) {
                editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath();
            } else {
                editedFileLocalUriPath = null;
            }
            this.x = Boolean.valueOf(FileUtils.LIZJ(editedFileLocalUriPath));
        }
        Boolean bool = this.x;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            return t3;
        }
        return t2;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC676270QXu interfaceC676270QXu;
        final View viewX1;
        int width;
        AvAlbumModel avAlbumModel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ScaleGestureLayout scaleGestureLayout = (ScaleGestureLayout) requireViewById(R.id.jx0);
        this.k = scaleGestureLayout;
        if (scaleGestureLayout != null) {
            InterfaceC676270QXu interfaceC676270QXu2 = this.c;
            int height = 0;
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
            if (myMediaModel != null) {
                width = myMediaModel.getWidth();
            } else {
                width = 0;
            }
            MyMediaModel myMediaModel2 = this.b;
            if (myMediaModel2 != null) {
                height = myMediaModel2.getHeight();
            }
            scaleGestureLayout.LJIILIIL(width, height);
            scaleGestureLayout.setZoomListener(new InterfaceC2312111FVm() { // from class: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$onViewCreated$1$2
                @Override // X.InterfaceC2312111FVm
                public final void onExit() {
                    this.LIZ.LLJLIL();
                }

                @Override // X.InterfaceC2312111FVm
                public final void onClick() {
                    InterfaceC676270QXu interfaceC676270QXu3 = this.LIZ.c;
                    if (interfaceC676270QXu3 != null) {
                        interfaceC676270QXu3.LLLIIII();
                    }
                }

                @Override // X.InterfaceC2312111FVm
                public final void LIZIZ() {
                    View viewLLJLLIL;
                    if (AlbumChangeLivePhotoState.LIZ() && (viewLLJLLIL = this.LIZ.LLJLLIL()) != null) {
                        viewLLJLLIL.setVisibility(8);
                    }
                    InterfaceC676270QXu interfaceC676270QXu3 = this.LIZ.c;
                    if (interfaceC676270QXu3 != null) {
                        interfaceC676270QXu3.LIZIZ();
                    }
                }

                @Override // X.InterfaceC2312111FVm
                public final void LJJJLZIJ() {
                    String fileLocalUriPath;
                    LivePhotoExportModel livePhotoExportModel;
                    MediaModel videoModel;
                    C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onUp] inLongPress:");
                    sb.append(this.LIZ.q);
                    sb.append(" this:");
                    MyMediaModel myMediaModel3 = this.LIZ.b;
                    String fileLocalUriPath2 = null;
                    if (myMediaModel3 != null) {
                        fileLocalUriPath = myMediaModel3.getFileLocalUriPath();
                    } else {
                        fileLocalUriPath = null;
                    }
                    sb.append(fileLocalUriPath);
                    sb.append(" video:");
                    MyMediaModel myMediaModel4 = this.LIZ.b;
                    if (myMediaModel4 != null && (livePhotoExportModel = myMediaModel4.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
                        fileLocalUriPath2 = videoModel.getFileLocalUriPath();
                    }
                    sb.append(fileLocalUriPath2);
                    StringBuilderCache.release(sb);
                    c1868270ybm.LIZLLL("PreviewLivePhotoScene");
                    boolean z = this.LIZ.q;
                    this.LIZ.q = false;
                    if (z && !this.LIZ.isPlaying()) {
                        this.LIZ.LLJJJIL("up");
                        this.LIZ.LLLIIL().setIsMute(true);
                        PreviewLivePhotoScene previewLivePhotoScene = this.LIZ;
                        previewLivePhotoScene.LLJJIJIL(new ALambdaS847S0100000_16(previewLivePhotoScene, 210));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
                @Override // X.InterfaceC2312111FVm
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onLongPress() {
                    /*
                        r2 = this;
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.LIZ
                        boolean r0 = r0.q
                        if (r0 != 0) goto L57
                        boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
                        if (r0 == 0) goto L18
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.LIZ
                        com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.b
                        if (r0 == 0) goto L58
                        com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r0.y
                    L14:
                        com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
                        if (r1 == r0) goto L1e
                    L18:
                        boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
                        if (r0 != 0) goto L57
                    L1e:
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r1 = r2.LIZ
                        r0 = 1
                        r1.q = r0
                        r0 = 100
                        X.C559490LqC.LIZIZ(r0)
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r1 = r2.LIZ
                        boolean r0 = r1.e
                        if (r0 == 0) goto L57
                        boolean r0 = r1.getUserVisibleHint()
                        if (r0 == 0) goto L57
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.LIZ
                        boolean r0 = r0.isPlaying()
                        if (r0 != 0) goto L57
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.LIZ
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene.LLLIZZ(r0)
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.LIZ
                        com.ss.ttvideoengine.TTVideoEngine r1 = r0.LLLIIL()
                        r0 = 0
                        r1.setIsMute(r0)
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r1 = r2.LIZ
                        java.lang.String r0 = "longPress"
                        r1.LLJJL(r0)
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.LIZ
                        com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene.LLJJIJIIJIL(r0)
                    L57:
                        return
                    L58:
                        r1 = 0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$onViewCreated$1$2.onLongPress():void");
                }

                @Override // X.InterfaceC2312111FVm
                public final void LIZ(float f3) {
                    InterfaceC676270QXu interfaceC676270QXu3 = this.LIZ.c;
                    if (interfaceC676270QXu3 != null) {
                        interfaceC676270QXu3.LLZLL(f3);
                    }
                }

                @Override // X.InterfaceC2312111FVm
                public final void onScaleEnd(float f3) {
                    View viewLLJLLIL;
                    if (AlbumChangeLivePhotoState.LIZ() && f3 <= 1.0f && (viewLLJLLIL = this.LIZ.LLJLLIL()) != null) {
                        viewLLJLLIL.setVisibility(0);
                    }
                    InterfaceC676270QXu interfaceC676270QXu3 = this.LIZ.c;
                    if (interfaceC676270QXu3 != null) {
                        interfaceC676270QXu3.W1(f3, true);
                    }
                }
            });
        }
        LLLJL();
        if (AlbumChangeLivePhotoState.LIZ()) {
            LLLJIL();
            final View viewLLJLLIL = LLJLLIL();
            if (viewLLJLLIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLJLLIL, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0QXr
                    @Override // X.AbstractViewOnClickListenerC693200R0x
                    public final void LIZ(View v) {
                        PreviewLivePhotoScene previewLivePhotoScene;
                        MyMediaModel myMediaModel3;
                        LivePhotoMode livePhotoMode;
                        Intrinsics.checkNotNullParameter(v, "v");
                        if (!C13384055n.LIZIZ(viewLLJLLIL, 300L) && (myMediaModel3 = (previewLivePhotoScene = this).b) != null && myMediaModel3.isLivePhotoType()) {
                            int i = C0QMG.LIZ[myMediaModel3.y.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    livePhotoMode = LivePhotoMode.UNKNOWN;
                                } else {
                                    livePhotoMode = LivePhotoMode.LIVE;
                                }
                            } else {
                                livePhotoMode = LivePhotoMode.STATIC;
                            }
                            if (livePhotoMode == LivePhotoMode.LIVE) {
                                if (previewLivePhotoScene.getUserVisibleHint() && previewLivePhotoScene.e && !previewLivePhotoScene.isPlaying()) {
                                    PreviewLivePhotoScene.LLLIZZ(previewLivePhotoScene);
                                    previewLivePhotoScene.LLJJL("changeState to live photo");
                                    PreviewLivePhotoScene.LLJJIJIIJIL(previewLivePhotoScene);
                                }
                            } else if (livePhotoMode == LivePhotoMode.STATIC && previewLivePhotoScene.getUserVisibleHint() && previewLivePhotoScene.isPlaying()) {
                                previewLivePhotoScene.LLJJJIL("changeState to static photo");
                                previewLivePhotoScene.LLJJIJIL(new ALambdaS847S0100000_16(previewLivePhotoScene, 209));
                            }
                            Function0<Unit> function0 = previewLivePhotoScene.p;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    }
                });
            }
        }
        if (getUserVisibleHint() && (interfaceC676270QXu = this.c) != null && (viewX1 = interfaceC676270QXu.X1()) != null) {
            C0QYS c0qys = new C0QYS() { // from class: X.0QYG
                @Override // X.C0QYS
                public final View LIZ() {
                    return viewX1;
                }
            };
            ScaleGestureLayout scaleGestureLayout2 = this.k;
            if (scaleGestureLayout2 != null) {
                scaleGestureLayout2.LIZJ(c0qys.LIZIZ(), c0qys.LIZJ(), new C838650WoO(), LLJJJ());
            }
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e68, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLLL(int i, int i2, View view) {
        String fileLocalUriPath;
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateRenderSize] width:");
        sb.append(i);
        sb.append(" height:");
        sb.append(i2);
        sb.append(" target:");
        sb.append(view);
        sb.append(" this:");
        MyMediaModel myMediaModel = this.b;
        if (myMediaModel != null) {
            fileLocalUriPath = myMediaModel.getFileLocalUriPath();
        } else {
            fileLocalUriPath = null;
        }
        sb.append(fileLocalUriPath);
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("PreviewLivePhotoScene");
        if (i > 0 && i2 > 0) {
            Activity activity = this.r;
            if (activity != null) {
                if (!activity.isFinishing()) {
                    if (this.r == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    }
                } else {
                    return;
                }
            }
            int screenHeight = UIUtils.getScreenHeight(C2268221DjV.LIZIZ());
            int screenWidth = UIUtils.getScreenWidth(C2268221DjV.LIZIZ());
            float f = i2;
            float f2 = i;
            float screenWidth2 = (UIUtils.getScreenWidth(C2268221DjV.LIZIZ()) * f) / f2;
            float f3 = screenHeight;
            if (screenWidth2 >= f3) {
                screenWidth = (int) ((f3 * f2) / f);
            } else {
                screenHeight = (int) screenWidth2;
            }
            UIUtils.updateLayout(view, screenWidth, screenHeight);
        }
    }
}
