package com.ss.android.ugc.aweme.album.preview;

import X.AbstractC2201941Azt;
import X.AbstractC677700QbN;
import X.C0MDO;
import X.C0QMR;
import X.C0QOR;
import X.C0QVF;
import X.C0QY6;
import X.C0QYP;
import X.C0QYS;
import X.C1868270ybm;
import X.C2268221DjV;
import X.C692300Qyv;
import X.C838650WoO;
import X.InterfaceC2312111FVm;
import X.InterfaceC676270QXu;
import X.InterpolatorC699070RNm;
import Y.ACListenerS53S0100000_16;
import Y.AObjectS286S0100000_16;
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
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene;
import com.ss.android.ugc.aweme.album.utils.AlbumBitmapProcessors;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.aweme.property.AlbumImportConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarAnimateState;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class AsyncPreviewVideoScene extends AbstractC2201941Azt implements C0QOR, CoroutineScope {
    public boolean A;
    public long B;
    public Boolean D;
    public MyMediaModel d;
    public InterfaceC676270QXu e;
    public TTVideoEngine f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Surface j;
    public ScaleGestureLayout l;
    public LinearLayout p;
    public ToolsCustomizedUISeekBar q;
    public TextView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f8576t;
    public View u;
    public boolean v;
    public int x;
    public boolean y;
    public Activity z;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 195));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 196));
    public DisplayStatus c = DisplayStatus.NONE;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, CameraPositionSearchWaitTime.DEFAULT));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8575m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 201));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 197));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 198));
    public boolean w = true;
    public final CoroutineContext C = C0MDO.LIZ.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.C;
    }

    @Override // X.C0QOR
    public final void onBackPress() {
        LLJJJ();
    }

    public final TextureView LLJZIJLIL() {
        return (TextureView) this.k.getValue();
    }

    public final SimpleDraweeView LLL() {
        return (SimpleDraweeView) this.f8575m.getValue();
    }

    public final boolean c2() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    @Override // X.C0QOR
    public final void LJIJI() {
        TTVideoEngine tTVideoEngine = this.f;
        if (tTVideoEngine == null) {
            return;
        }
        TTVideoEngine tTVideoEngine2 = null;
        if (tTVideoEngine.getPlaybackState() == 1) {
            TTVideoEngine tTVideoEngine3 = this.f;
            if (tTVideoEngine3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            } else {
                tTVideoEngine2 = tTVideoEngine3;
            }
            tTVideoEngine2.pause();
        }
    }

    public final String LLJLIL() {
        String editedFileLocalUriPath;
        MyMediaModel myMediaModel = this.d;
        String fileLocalUriPath = null;
        if (myMediaModel != null) {
            editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath();
        } else {
            editedFileLocalUriPath = null;
        }
        MyMediaModel myMediaModel2 = this.d;
        if (myMediaModel2 != null) {
            fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
        }
        if (!LLLIIL()) {
            return fileLocalUriPath;
        }
        return editedFileLocalUriPath;
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        if (getUserVisibleHint() && this.g) {
            TTVideoEngine tTVideoEngine = this.f;
            if (tTVideoEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                tTVideoEngine = null;
            }
            tTVideoEngine.pause();
        }
    }

    @Override // X.C0QOR
    public final void LJIIL() {
        TTVideoEngine tTVideoEngine = this.f;
        if (tTVideoEngine == null) {
            return;
        }
        TTVideoEngine tTVideoEngine2 = null;
        if (tTVideoEngine.getPlaybackState() == 2) {
            if (c2() && !this.w) {
                TTVideoEngine tTVideoEngine3 = this.f;
                if (tTVideoEngine3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                } else {
                    tTVideoEngine2 = tTVideoEngine3;
                }
                tTVideoEngine2.pause();
                return;
            }
            TTVideoEngine tTVideoEngine4 = this.f;
            if (tTVideoEngine4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            } else {
                tTVideoEngine2 = tTVideoEngine4;
            }
            tTVideoEngine2.play();
        }
    }

    public final void LLJJJ() {
        final View viewX1;
        InterfaceC676270QXu interfaceC676270QXu = this.e;
        if (interfaceC676270QXu != null && (viewX1 = interfaceC676270QXu.X1()) != null) {
            C0QYS c0qys = new C0QYS() { // from class: X.0QYB
                @Override // X.C0QYS
                public final View LIZ() {
                    return viewX1;
                }
            };
            ScaleGestureLayout scaleGestureLayout = this.l;
            if (scaleGestureLayout != null) {
                scaleGestureLayout.LIZLLL(c0qys.LIZIZ(), c0qys.LIZJ(), new C838650WoO(), LLJJIJIIJIL(), new ALambdaS847S0100000_16(this, 199));
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        InterfaceC676270QXu interfaceC676270QXu2 = this.e;
        if (interfaceC676270QXu2 != null) {
            interfaceC676270QXu2.onExit();
        }
    }

    public final Integer LLJJJIL() {
        Integer numValueOf;
        MyMediaModel myMediaModel = this.d;
        Integer numValueOf2 = null;
        if (myMediaModel != null) {
            numValueOf = Integer.valueOf(myMediaModel.getEditedRotateDegree());
        } else {
            numValueOf = null;
        }
        MyMediaModel myMediaModel2 = this.d;
        if (myMediaModel2 != null) {
            numValueOf2 = Integer.valueOf(myMediaModel2.getRotateDegree());
        }
        if (!LLLIIL()) {
            return numValueOf2;
        }
        return numValueOf;
    }

    public final Long LLJJL() {
        Long lValueOf;
        MyMediaModel myMediaModel = this.d;
        Long lValueOf2 = null;
        if (myMediaModel != null) {
            lValueOf = Long.valueOf(myMediaModel.getEditedDuration());
        } else {
            lValueOf = null;
        }
        MyMediaModel myMediaModel2 = this.d;
        if (myMediaModel2 != null) {
            lValueOf2 = Long.valueOf(myMediaModel2.getDuration());
        }
        if (!LLLIIL()) {
            return lValueOf2;
        }
        return lValueOf;
    }

    public final Integer LLJLLIL() {
        Integer numValueOf;
        MyMediaModel myMediaModel = this.d;
        Integer numValueOf2 = null;
        if (myMediaModel != null) {
            numValueOf = Integer.valueOf(myMediaModel.getEditedHeight());
        } else {
            numValueOf = null;
        }
        MyMediaModel myMediaModel2 = this.d;
        if (myMediaModel2 != null) {
            numValueOf2 = Integer.valueOf(myMediaModel2.getHeight());
        }
        if (!LLLIIL()) {
            return numValueOf2;
        }
        return numValueOf;
    }

    public final Integer LLJLLL() {
        Integer numValueOf;
        MyMediaModel myMediaModel = this.d;
        Integer numValueOf2 = null;
        if (myMediaModel != null) {
            numValueOf = Integer.valueOf(myMediaModel.getEditedWidth());
        } else {
            numValueOf = null;
        }
        MyMediaModel myMediaModel2 = this.d;
        if (myMediaModel2 != null) {
            numValueOf2 = Integer.valueOf(myMediaModel2.getWidth());
        }
        if (!LLLIIL()) {
            return numValueOf2;
        }
        return numValueOf;
    }

    public final boolean LLLIIL() {
        String editedFileLocalUriPath;
        if (this.D == null) {
            MyMediaModel myMediaModel = this.d;
            if (myMediaModel != null) {
                editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath();
            } else {
                editedFileLocalUriPath = null;
            }
            this.D = Boolean.valueOf(FileUtils.LIZJ(editedFileLocalUriPath));
        }
        Boolean bool = this.D;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint() && this.g) {
            TTVideoEngine tTVideoEngine = null;
            if (c2() && !this.w) {
                TTVideoEngine tTVideoEngine2 = this.f;
                if (tTVideoEngine2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                } else {
                    tTVideoEngine = tTVideoEngine2;
                }
                tTVideoEngine.pause();
                return;
            }
            TTVideoEngine tTVideoEngine3 = this.f;
            if (tTVideoEngine3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            } else {
                tTVideoEngine = tTVideoEngine3;
            }
            tTVideoEngine.play();
        }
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

    public final void LLLILZLLLI() {
        MyMediaModel myMediaModel = this.d;
        if (myMediaModel == null) {
            return;
        }
        if (LLLIIL()) {
            int editedWidth = myMediaModel.getEditedWidth();
            int editedHeight = myMediaModel.getEditedHeight();
            if (myMediaModel.getEditedRotateDegree() == 90 || myMediaModel.getEditedRotateDegree() == 270) {
                editedWidth = myMediaModel.getEditedHeight();
                editedHeight = myMediaModel.getEditedWidth();
            }
            LLLILZJ(editedWidth, editedHeight, LLL());
            return;
        }
        int width = myMediaModel.getWidth();
        int height = myMediaModel.getHeight();
        if (myMediaModel.getRotateDegree() == 90 || myMediaModel.getRotateDegree() == 270) {
            width = myMediaModel.getHeight();
            height = myMediaModel.getWidth();
        }
        LLLILZJ(width, height, LLL());
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        int i;
        super.onDestroyView();
        TTVideoEngine tTVideoEngine = this.f;
        if (tTVideoEngine != null) {
            tTVideoEngine.release();
            Surface surface = this.j;
            if (surface != null) {
                surface.release();
            }
            if (this.g) {
                boolean z = this.i;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (this.c == DisplayStatus.DISABLE_4K) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("is_4k", i);
                    TTVideoEngine tTVideoEngine2 = this.f;
                    if (tTVideoEngine2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                        tTVideoEngine2 = null;
                    }
                    jSONObject.put("video_watched_duration", Float.valueOf(tTVideoEngine2.getWatchedDuration() / 1000));
                    TerminalMonitor.monitorStatusRate("tool_performance_preview_video_play_status", z ? 1 : 0, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.pre2.asy21", "ovimo", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        JobKt__JobKt.cancel$default(this.C, (CancellationException) null, 1, (Object) null);
    }

    @Override // X.C0QOR
    public final void LLIIIJ() {
        int iIntValue;
        TTVideoEngine tTVideoEngine = null;
        this.D = null;
        if (getUserVisibleHint() && this.g) {
            TTVideoEngine tTVideoEngine2 = this.f;
            if (tTVideoEngine2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                tTVideoEngine2 = null;
            }
            tTVideoEngine2.pause();
        }
        TTVideoEngine tTVideoEngine3 = this.f;
        if (tTVideoEngine3 != null) {
            tTVideoEngine3.setSurface(null);
            TTVideoEngine tTVideoEngine4 = this.f;
            if (tTVideoEngine4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                tTVideoEngine4 = null;
            }
            tTVideoEngine4.release();
        }
        Surface surface = this.j;
        if (surface != null) {
            surface.release();
        }
        this.j = null;
        int iIntValue2 = 0;
        this.g = false;
        this.h = false;
        this.i = false;
        this.w = true;
        this.x = 0;
        LLJZIJLIL().setSurfaceTextureListener(null);
        Surface surface2 = this.j;
        if (surface2 != null) {
            surface2.release();
        }
        this.j = null;
        LLJZIJLIL().setVisibility(4);
        TimonTransmit.android_view_View_post(LLJZIJLIL(), new Runnable() { // from class: X.0QVK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLJZIJLIL().setVisibility(0);
            }
        });
        LLLII();
        ScaleGestureLayout scaleGestureLayout = this.l;
        if (scaleGestureLayout != null) {
            Integer numLLJLLL = LLJLLL();
            if (numLLJLLL != null) {
                iIntValue = numLLJLLL.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numLLJLLIL = LLJLLIL();
            if (numLLJLLIL != null) {
                iIntValue2 = numLLJLLIL.intValue();
            }
            scaleGestureLayout.LJIILIIL(iIntValue, iIntValue2);
        }
        BuildersKt__Builders_commonKt.launch$default(this, C0MDO.LIZ, null, new AsyncPreviewVideoScene$refreshEditedResource$2(this, null), 2, null);
        TTVideoEngine tTVideoEngine5 = this.f;
        if (tTVideoEngine5 != null) {
            tTVideoEngine5.setSurface(this.j);
            if (getUserVisibleHint()) {
                this.h = true;
                TTVideoEngine tTVideoEngine6 = this.f;
                if (tTVideoEngine6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                } else {
                    tTVideoEngine = tTVideoEngine6;
                }
                tTVideoEngine.play();
            }
        }
        this.B = SystemClock.uptimeMillis();
    }

    public final void LLLII() {
        C692300Qyv c692300QyvK2;
        C692300Qyv c692300QyvG2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        int iLongValue;
        final View viewY1;
        if (!c2()) {
            return;
        }
        if (this.d != null) {
            Long lLLJJL = LLJJL();
            Intrinsics.checkNotNull(lLLJJL);
            if (lLLJJL.longValue() > 3600000) {
                this.v = true;
            }
        }
        this.p = (LinearLayout) requireViewById(R.id.ppb);
        this.u = requireViewById(R.id.i4_);
        LinearLayout linearLayout = this.p;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        View view = this.u;
        if (view != null) {
            view.setVisibility(0);
        }
        InterfaceC676270QXu interfaceC676270QXu = this.e;
        if (interfaceC676270QXu != null && (viewY1 = interfaceC676270QXu.Y1()) != null) {
            TimonTransmit.android_view_View_post(viewY1, new Runnable() { // from class: X.0QXz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayout linearLayout2 = this.a.p;
                    if (linearLayout2 != null) {
                        linearLayout2.setTranslationY(-viewY1.getHeight());
                    }
                    View view2 = this.a.u;
                    if (view2 != null) {
                        C1044620dBJ.LJJJLL(view2, viewY1.getHeight());
                    }
                }
            });
        }
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w6h);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ygy);
        this.f8576t = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.iv_play);
        TextView textView = this.s;
        if (textView != null) {
            textView.setText(C0QY6.LIZIZ(0, this.v));
        }
        TextView textView2 = this.r;
        if (textView2 != null) {
            Long lLLJJL2 = LLJJL();
            if (lLLJJL2 != null) {
                iLongValue = (int) lLLJJL2.longValue();
            } else {
                iLongValue = 0;
            }
            textView2.setText(C0QY6.LIZIZ(iLongValue, this.v));
        }
        if (this.v) {
            TextView textView3 = this.r;
            if (textView3 != null && (layoutParams2 = textView3.getLayoutParams()) != null) {
                layoutParams2.width = (int) UIUtils.dip2Px(getActivity(), 51.0f);
            }
            TextView textView4 = this.s;
            if (textView4 != null && (layoutParams = textView4.getLayoutParams()) != null) {
                layoutParams.width = (int) UIUtils.dip2Px(getActivity(), 51.0f);
            }
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
            TextView textView5 = this.r;
            if (textView5 != null) {
                ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
                ViewZoomUtils.LJ(textView5, 1.3f);
                ViewZoomUtils.LIZLLL(1.3f, textView5);
            }
            TextView textView6 = this.s;
            if (textView6 != null) {
                ViewZoomUtils viewZoomUtils2 = ViewZoomUtils.LIZ;
                ViewZoomUtils.LJ(textView6, 1.3f);
                ViewZoomUtils.LIZLLL(1.3f, textView6);
            }
        }
        ImageView imageView = this.f8576t;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS53S0100000_16(this, 33));
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = (ToolsCustomizedUISeekBar) requireViewById(R.id.progress_bar);
        this.q = toolsCustomizedUISeekBar;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.setDefaultAnimateState((ToolsSeekBarAnimateState) this.a.getValue());
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.q;
        if (toolsCustomizedUISeekBar2 != null) {
            toolsCustomizedUISeekBar2.setDraggingAnimateState((ToolsSeekBarAnimateState) this.b.getValue());
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = this.q;
        if (toolsCustomizedUISeekBar3 != null) {
            toolsCustomizedUISeekBar3.setPauseAnimateState((ToolsSeekBarAnimateState) this.a.getValue());
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar4 = this.q;
        if (toolsCustomizedUISeekBar4 != null) {
            toolsCustomizedUISeekBar4.setRestrictDyWhenDrag(false);
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar5 = this.q;
        if (toolsCustomizedUISeekBar5 != null) {
            toolsCustomizedUISeekBar5.setRestrictSlop(false);
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar6 = this.q;
        if (toolsCustomizedUISeekBar6 != null) {
            toolsCustomizedUISeekBar6.setFixTouchConflict(true);
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar7 = this.q;
        if (toolsCustomizedUISeekBar7 != null) {
            toolsCustomizedUISeekBar7.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0QXx
                public boolean a;
                public boolean b;

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    TTVideoEngine tTVideoEngine = this.c.f;
                    TTVideoEngine tTVideoEngine2 = null;
                    if (tTVideoEngine == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                        tTVideoEngine = null;
                    }
                    if (tTVideoEngine.getPlaybackState() == 1) {
                        TTVideoEngine tTVideoEngine3 = this.c.f;
                        if (tTVideoEngine3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                        } else {
                            tTVideoEngine2 = tTVideoEngine3;
                        }
                        tTVideoEngine2.pause();
                        this.b = true;
                    }
                    ToolsCustomizedUISeekBar toolsCustomizedUISeekBar8 = this.c.q;
                    if (toolsCustomizedUISeekBar8 != null) {
                        toolsCustomizedUISeekBar8.LIZLLL(ToolsSeekBarState.Action.DRAG);
                    }
                    this.a = true;
                    AsyncPreviewVideoScene asyncPreviewVideoScene = this.c;
                    asyncPreviewVideoScene.getClass();
                    CreativeMonitorExperiment.LJII("play_bar_move", new ALambdaS900S0100000_16(asyncPreviewVideoScene, 151));
                }

                @Override // X.AbstractC677700QbN
                public final void LIZIZ(SeekBar seekBar, boolean z) {
                    if (this.b) {
                        TTVideoEngine tTVideoEngine = this.c.f;
                        TTVideoEngine tTVideoEngine2 = null;
                        if (tTVideoEngine == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                            tTVideoEngine = null;
                        }
                        if (tTVideoEngine.getPlaybackState() == 2) {
                            TTVideoEngine tTVideoEngine3 = this.c.f;
                            if (tTVideoEngine3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                            } else {
                                tTVideoEngine2 = tTVideoEngine3;
                            }
                            tTVideoEngine2.play();
                        }
                    }
                    ToolsCustomizedUISeekBar toolsCustomizedUISeekBar8 = this.c.q;
                    if (toolsCustomizedUISeekBar8 != null) {
                        toolsCustomizedUISeekBar8.LIZLLL(ToolsSeekBarState.Action.RELEASE);
                    }
                    this.b = false;
                    this.a = false;
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                    if (this.a) {
                        TTVideoEngine tTVideoEngine = this.c.f;
                        if (tTVideoEngine == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                            tTVideoEngine = null;
                        }
                        tTVideoEngine.seekTo(i, null);
                    }
                    AsyncPreviewVideoScene asyncPreviewVideoScene = this.c;
                    asyncPreviewVideoScene.x = i;
                    TextView textView7 = asyncPreviewVideoScene.s;
                    if (textView7 != null) {
                        textView7.setText(C0QY6.LIZIZ(i, asyncPreviewVideoScene.v));
                    }
                }
            });
        }
        InterfaceC676270QXu interfaceC676270QXu2 = this.e;
        if (interfaceC676270QXu2 != null && (c692300QyvG2 = interfaceC676270QXu2.g2()) != null) {
            c692300QyvG2.observe(this, new AObjectS286S0100000_16(this, 25));
        }
        InterfaceC676270QXu interfaceC676270QXu3 = this.e;
        if (interfaceC676270QXu3 != null && (c692300QyvK2 = interfaceC676270QXu3.k2()) != null) {
            c692300QyvK2.observe(this, new AObjectS286S0100000_16(this, 26));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIIIIL() {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene.LLLIIIIL():void");
    }

    public final void LLLILZ() {
        String mimeType;
        Integer numLLJJJIL;
        Integer numLLJJJIL2;
        int iIntValue;
        View viewX1;
        MyMediaModel myMediaModel = this.d;
        if (myMediaModel == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Uri uriLJII = FileAdapterUtils.LJII(LLJLIL());
        LLL().getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        SimpleDraweeView simpleDraweeViewLLL = LLL();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriLJII);
        imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
        imageRequestBuilderNewBuilderWithSource.setLocalThumbnailPreviewsEnabled(true);
        imageRequestBuilderNewBuilderWithSource.setMimeType("video/");
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.MEDIUM);
        InterfaceC676270QXu interfaceC676270QXu = this.e;
        if (interfaceC676270QXu != null && (viewX1 = interfaceC676270QXu.X1()) != null) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(viewX1.getWidth(), viewX1.getHeight()));
        }
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        MyMediaModel myMediaModel2 = this.d;
        String mimeType2 = null;
        if (myMediaModel2 != null) {
            mimeType2 = myMediaModel2.getMimeType();
        }
        int iIntValue2 = 0;
        if (mimeType2 != null && mimeType2.length() != 0 && AlbumImportConfig.LIZ().contains(mimeType2) && (numLLJJJIL2 = LLJJJIL()) != null && numLLJJJIL2.intValue() > 0) {
            imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.forceRotation(0));
            Integer numLLJJJIL3 = LLJJJIL();
            if (numLLJJJIL3 != null) {
                iIntValue = numLLJJJIL3.intValue();
            } else {
                iIntValue = 0;
            }
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(AlbumBitmapProcessors.LIZ(iIntValue));
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setLowResImageRequest(imageRequestBuilderNewBuilderWithSource.build());
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource2 = ImageRequestBuilder.newBuilderWithSource(uriLJII);
        imageRequestBuilderNewBuilderWithSource2.setMimeType("video/");
        imageRequestBuilderNewBuilderWithSource2.setRequestPriority(Priority.IMMEDIATE);
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder2 = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder2.setBitmapConfig(Bitmap.Config.ARGB_8888);
        imageRequestBuilderNewBuilderWithSource2.setImageDecodeOptions(imageDecodeOptionsBuilder2.build());
        MyMediaModel myMediaModel3 = this.d;
        if (myMediaModel3 != null && (mimeType = myMediaModel3.getMimeType()) != null && mimeType.length() != 0 && AlbumImportConfig.LIZ().contains(mimeType) && (numLLJJJIL = LLJJJIL()) != null && numLLJJJIL.intValue() > 0) {
            imageRequestBuilderNewBuilderWithSource2.setRotationOptions(RotationOptions.forceRotation(0));
            Integer numLLJJJIL4 = LLJJJIL();
            if (numLLJJJIL4 != null) {
                iIntValue2 = numLLJJJIL4.intValue();
            }
            imageRequestBuilderNewBuilderWithSource2.setPostprocessor(AlbumBitmapProcessors.LIZ(iIntValue2));
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource2.build());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(LLL().getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QY8
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                String fileLocalUriPath;
                super.onFailure(str, th);
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onFailure] this:");
                MyMediaModel myMediaModel4 = this.LIZ.d;
                if (myMediaModel4 != null) {
                    fileLocalUriPath = myMediaModel4.getFileLocalUriPath();
                } else {
                    fileLocalUriPath = null;
                }
                sb.append(fileLocalUriPath);
                sb.append(" cost:");
                sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb.append("ms. ");
                c1868270ybm.LJFF("AsyncPreviewVideoScene", StringBuilderCache.release(sb));
                c1868270ybm.LJI("AsyncPreviewVideoScene", th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener
            public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
                String fileLocalUriPath;
                super.onFinalImageSet(str, imageInfo, animatable, imageRequest, map);
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onFinalImageSet] this:");
                MyMediaModel myMediaModel4 = this.LIZ.d;
                if (myMediaModel4 != null) {
                    fileLocalUriPath = myMediaModel4.getFileLocalUriPath();
                } else {
                    fileLocalUriPath = null;
                }
                sb.append(fileLocalUriPath);
                sb.append(" cost:");
                sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb.append("ms. ");
                c1868270ybm.LIZIZ("AsyncPreviewVideoScene", StringBuilderCache.release(sb));
            }
        });
        simpleDraweeViewLLL.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showThumbnail media:");
        sb.append(myMediaModel.getFileLocalUriPath());
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("AsyncPreviewVideoScene");
    }

    @Override // X.C0QOR
    public final void LJLLILLLL(MyMediaModel myMediaModel) {
        this.d = myMediaModel;
    }

    public final int LLJJIJIL(int i) {
        return (int) UIUtils.dip2Px(getApplicationContext(), i);
    }

    public static VEUtils.VEVideoFileInfo LLLFF(String str) {
        if (str == null) {
            return null;
        }
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        return VEUtils.getVideoFileInfo(str);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        BuildersKt__Builders_commonKt.launch$default(this, C0MDO.LIZ, null, new AnonymousClass1(null), 2, null);
    }

    public final void LLLIILIL(boolean z) {
        PreviewRootScene previewRootScene;
        if (this.A) {
            this.A = false;
            InterfaceC676270QXu interfaceC676270QXu = this.e;
            Long lValueOf = null;
            if ((interfaceC676270QXu instanceof PreviewRootScene) && (previewRootScene = (PreviewRootScene) interfaceC676270QXu) != null) {
                lValueOf = Long.valueOf(previewRootScene.L);
            }
            C0QMR.LIZJ(true, true, z, lValueOf);
            return;
        }
        C0QMR.LIZJ(true, false, z, Long.valueOf(this.B));
        this.B = 0L;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$onActivityCreated$1", f = "AsyncPreviewVideoScene.kt", i = {}, l = {551, 581, 598}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$onActivityCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AsyncPreviewVideoScene.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$onActivityCreated$1$2", f = "AsyncPreviewVideoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$onActivityCreated$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ AsyncPreviewVideoScene this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AsyncPreviewVideoScene asyncPreviewVideoScene, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = asyncPreviewVideoScene;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String fileLocalUriPath;
                String editedFileLocalUriPath;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.LLLIIL()) {
                        MyMediaModel myMediaModel = this.this$0.d;
                        if (myMediaModel != null) {
                            editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath();
                        } else {
                            editedFileLocalUriPath = null;
                        }
                        VEUtils.VEVideoFileInfo vEVideoFileInfoLLLFF = AsyncPreviewVideoScene.LLLFF(editedFileLocalUriPath);
                        if (vEVideoFileInfoLLLFF == null) {
                            return null;
                        }
                        AsyncPreviewVideoScene asyncPreviewVideoScene = this.this$0;
                        MyMediaModel myMediaModel2 = asyncPreviewVideoScene.d;
                        if (myMediaModel2 != null) {
                            myMediaModel2.setEditedWidth(vEVideoFileInfoLLLFF.width);
                        }
                        MyMediaModel myMediaModel3 = asyncPreviewVideoScene.d;
                        if (myMediaModel3 != null) {
                            myMediaModel3.setEditedHeight(vEVideoFileInfoLLLFF.height);
                        }
                        MyMediaModel myMediaModel4 = asyncPreviewVideoScene.d;
                        if (myMediaModel4 != null) {
                            myMediaModel4.setEditedRotateDegree(vEVideoFileInfoLLLFF.rotation);
                        }
                        return Unit.INSTANCE;
                    }
                    MyMediaModel myMediaModel5 = this.this$0.d;
                    if (myMediaModel5 != null) {
                        fileLocalUriPath = myMediaModel5.getFileLocalUriPath();
                    } else {
                        fileLocalUriPath = null;
                    }
                    VEUtils.VEVideoFileInfo vEVideoFileInfoLLLFF2 = AsyncPreviewVideoScene.LLLFF(fileLocalUriPath);
                    if (vEVideoFileInfoLLLFF2 == null) {
                        return null;
                    }
                    AsyncPreviewVideoScene asyncPreviewVideoScene2 = this.this$0;
                    MyMediaModel myMediaModel6 = asyncPreviewVideoScene2.d;
                    if (myMediaModel6 != null) {
                        myMediaModel6.setWidth(vEVideoFileInfoLLLFF2.width);
                    }
                    MyMediaModel myMediaModel7 = asyncPreviewVideoScene2.d;
                    if (myMediaModel7 != null) {
                        myMediaModel7.setHeight(vEVideoFileInfoLLLFF2.height);
                    }
                    MyMediaModel myMediaModel8 = asyncPreviewVideoScene2.d;
                    if (myMediaModel8 != null) {
                        myMediaModel8.setRotateDegree(vEVideoFileInfoLLLFF2.rotation);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$onActivityCreated$1$1", f = "AsyncPreviewVideoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$onActivityCreated$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            public int label;
            public final /* synthetic */ AsyncPreviewVideoScene this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02191(AsyncPreviewVideoScene asyncPreviewVideoScene, Continuation<? super C02191> continuation) {
                super(2, continuation);
                this.this$0 = asyncPreviewVideoScene;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02191(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String editedFileLocalUriPath;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.LLLIIL()) {
                        MyMediaModel myMediaModel = this.this$0.d;
                        if (myMediaModel != null && (editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath()) != null) {
                            AsyncPreviewVideoScene asyncPreviewVideoScene = this.this$0;
                            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(editedFileLocalUriPath);
                            if (videoFileInfo != null) {
                                MyMediaModel myMediaModel2 = asyncPreviewVideoScene.d;
                                if (myMediaModel2 != null) {
                                    myMediaModel2.setEditedWidth(videoFileInfo.width);
                                }
                                MyMediaModel myMediaModel3 = asyncPreviewVideoScene.d;
                                if (myMediaModel3 != null) {
                                    myMediaModel3.setEditedHeight(videoFileInfo.height);
                                }
                                MyMediaModel myMediaModel4 = asyncPreviewVideoScene.d;
                                if (myMediaModel4 != null) {
                                    myMediaModel4.setEditedRotateDegree(videoFileInfo.rotation);
                                }
                                return Boxing.boxBoolean(videoFileInfo.bHDR);
                            }
                        }
                    } else {
                        MyMediaModel myMediaModel5 = this.this$0.d;
                        if (myMediaModel5 != null) {
                            String fileLocalUriPath = myMediaModel5.getFileLocalUriPath();
                            AsyncPreviewVideoScene asyncPreviewVideoScene2 = this.this$0;
                            VEUtils.VEVideoFileInfo videoFileInfo2 = VEUtils.getVideoFileInfo(fileLocalUriPath);
                            if (videoFileInfo2 != null) {
                                MyMediaModel myMediaModel6 = asyncPreviewVideoScene2.d;
                                if (myMediaModel6 != null) {
                                    myMediaModel6.setWidth(videoFileInfo2.width);
                                }
                                MyMediaModel myMediaModel7 = asyncPreviewVideoScene2.d;
                                if (myMediaModel7 != null) {
                                    myMediaModel7.setHeight(videoFileInfo2.height);
                                }
                                MyMediaModel myMediaModel8 = asyncPreviewVideoScene2.d;
                                if (myMediaModel8 != null) {
                                    myMediaModel8.setRotateDegree(videoFileInfo2.rotation);
                                }
                                return Boxing.boxBoolean(videoFileInfo2.bHDR);
                            }
                        }
                    }
                    return Boxing.boxBoolean(false);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x012e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0147 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instructions count: 336
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // X.AbstractC2201941Azt
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            ScaleGestureLayout scaleGestureLayout = this.l;
            if (scaleGestureLayout != null) {
                scaleGestureLayout.LJIIJ();
            }
        } else {
            this.B = SystemClock.uptimeMillis();
        }
        TTVideoEngine tTVideoEngine = this.f;
        if (tTVideoEngine != null) {
            if (this.g) {
                if (z) {
                    tTVideoEngine.play();
                    return;
                }
                tTVideoEngine.pause();
                TTVideoEngine tTVideoEngine2 = this.f;
                if (tTVideoEngine2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                    tTVideoEngine2 = null;
                }
                tTVideoEngine2.seekTo(0, null);
                TextView textView = this.s;
                if (textView != null) {
                    textView.setText(C0QY6.LIZIZ(0, this.v));
                }
                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.q;
                if (toolsCustomizedUISeekBar != null) {
                    toolsCustomizedUISeekBar.setProgress(0);
                }
                ScaleGestureLayout scaleGestureLayout2 = this.l;
                if (scaleGestureLayout2 == null) {
                    return;
                }
                scaleGestureLayout2.clearAnimation();
                return;
            }
            if (this.h || this.j == null || !z) {
                return;
            }
            tTVideoEngine.play();
        }
    }

    @Override // X.C0QOR
    public final void LJJL(int i, InterfaceC676270QXu controller) {
        boolean z;
        PreviewRootScene previewRootScene;
        PreviewRootScene previewRootScene2;
        PreviewGestureViewPager previewGestureViewPagerLLLFF;
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.e = controller;
        boolean z2 = false;
        if (controller.Z1() && ((z = controller instanceof PreviewRootScene)) && (previewRootScene = (PreviewRootScene) controller) != null && previewRootScene.LLLFF() != null && z && (previewRootScene2 = (PreviewRootScene) controller) != null && (previewGestureViewPagerLLLFF = previewRootScene2.LLLFF()) != null && previewGestureViewPagerLLLFF.getCurrentItem() == i) {
            z2 = true;
        }
        this.A = z2;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC676270QXu interfaceC676270QXu;
        final View viewX1;
        int iIntValue;
        AvAlbumModel avAlbumModel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ScaleGestureLayout scaleGestureLayout = (ScaleGestureLayout) requireViewById(R.id.jx0);
        this.l = scaleGestureLayout;
        if (scaleGestureLayout != null) {
            InterfaceC676270QXu interfaceC676270QXu2 = this.e;
            int iIntValue2 = 0;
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
            Integer numLLJLLL = LLJLLL();
            if (numLLJLLL != null) {
                iIntValue = numLLJLLL.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numLLJLLIL = LLJLLIL();
            if (numLLJLLIL != null) {
                iIntValue2 = numLLJLLIL.intValue();
            }
            scaleGestureLayout.LJIILIIL(iIntValue, iIntValue2);
            if (c2()) {
                scaleGestureLayout.setEnableFixAnimate(true);
            }
            scaleGestureLayout.setZoomListener(new InterfaceC2312111FVm() { // from class: X.0QXv
                @Override // X.InterfaceC2312111FVm
                public final void LJJJLZIJ() {
                }

                @Override // X.InterfaceC2312111FVm
                public final void onLongPress() {
                }

                @Override // X.InterfaceC2312111FVm
                public final void onExit() {
                    this.LIZ.LLJJJ();
                }

                @Override // X.InterfaceC2312111FVm
                public final void LIZIZ() {
                    InterfaceC676270QXu interfaceC676270QXu3 = this.LIZ.e;
                    if (interfaceC676270QXu3 != null) {
                        interfaceC676270QXu3.LIZIZ();
                    }
                }

                @Override // X.InterfaceC2312111FVm
                public final void onClick() {
                    InterfaceC676270QXu interfaceC676270QXu3 = this.LIZ.e;
                    if (interfaceC676270QXu3 != null) {
                        interfaceC676270QXu3.LLLIIII();
                    }
                }

                @Override // X.InterfaceC2312111FVm
                public final void onScaleEnd(float f3) {
                    InterfaceC676270QXu interfaceC676270QXu3 = this.LIZ.e;
                    if (interfaceC676270QXu3 != null) {
                        interfaceC676270QXu3.W1(f3, true);
                    }
                }

                @Override // X.InterfaceC2312111FVm
                public final void LIZ(float f3) {
                    InterfaceC676270QXu interfaceC676270QXu3 = this.LIZ.e;
                    if (interfaceC676270QXu3 != null) {
                        interfaceC676270QXu3.LLZLL(f3);
                    }
                    TTVideoEngine tTVideoEngine = this.LIZ.f;
                    if (tTVideoEngine != null) {
                        if (f3 < 1.0f) {
                            tTVideoEngine.pause();
                        } else {
                            if (f3 != 1.0f) {
                                return;
                            }
                            tTVideoEngine.play();
                        }
                    }
                }
            });
        }
        if (getUserVisibleHint() && (interfaceC676270QXu = this.e) != null && (viewX1 = interfaceC676270QXu.X1()) != null) {
            C0QYS c0qys = new C0QYS() { // from class: X.0QYE
                @Override // X.C0QYS
                public final View LIZ() {
                    return viewX1;
                }
            };
            ScaleGestureLayout scaleGestureLayout2 = this.l;
            if (scaleGestureLayout2 != null) {
                scaleGestureLayout2.LIZJ(c0qys.LIZIZ(), c0qys.LIZJ(), new C838650WoO(), LLJJIJIIJIL());
            }
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (c2()) {
            i = R.layout.__res_0x7f0d2e69;
        } else {
            i = R.layout.__res_0x7f0d2e68;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static final void LLLIZZ(final AsyncPreviewVideoScene asyncPreviewVideoScene, final Ref.IntRef intRef, final int i) {
        if (asyncPreviewVideoScene.LLJZIJLIL().isAvailable() && asyncPreviewVideoScene.LLJZIJLIL().getSurfaceTexture() != null) {
            Surface surface = asyncPreviewVideoScene.j;
            if (surface != null) {
                surface.release();
            }
            SurfaceTexture surfaceTexture = asyncPreviewVideoScene.LLJZIJLIL().getSurfaceTexture();
            Intrinsics.checkNotNull(surfaceTexture);
            asyncPreviewVideoScene.j = new Surface(surfaceTexture);
            asyncPreviewVideoScene.LLLIIIIL();
            return;
        }
        int i2 = intRef.element;
        if (i2 >= i) {
            return;
        }
        intRef.element = i2 + 1;
        TimonTransmit.android_view_View_postDelayed(asyncPreviewVideoScene.LLJZIJLIL(), new Runnable() { // from class: X.0QY7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AsyncPreviewVideoScene.LLLIZZ(this.a, intRef, i);
            }
        }, 100L);
    }

    public final void LLLILZJ(int i, int i2, View view) {
        if (i > 0 && i2 > 0) {
            Activity activity = this.z;
            Activity activity2 = null;
            if (activity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                activity = null;
            }
            if (!activity.isFinishing()) {
                if (this.z == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                }
                Activity activity3 = this.z;
                if (activity3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    activity3 = null;
                }
                int screenHeight = UIUtils.getScreenHeight(activity3);
                Activity activity4 = this.z;
                if (activity4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    activity4 = null;
                }
                int screenWidth = UIUtils.getScreenWidth(activity4);
                Activity activity5 = this.z;
                if (activity5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                } else {
                    activity2 = activity5;
                }
                float f = i2;
                float screenWidth2 = UIUtils.getScreenWidth(activity2) * f;
                float f2 = i;
                float f3 = screenWidth2 / f2;
                float f4 = screenHeight;
                if (f3 >= f4) {
                    screenWidth = (int) ((f4 * f2) / f);
                } else {
                    screenHeight = (int) f3;
                }
                UIUtils.updateLayout(view, screenWidth, screenHeight);
            }
        }
    }
}
