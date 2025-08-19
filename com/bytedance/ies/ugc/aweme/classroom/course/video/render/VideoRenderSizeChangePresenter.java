package com.bytedance.ies.ugc.aweme.classroom.course.video.render;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C2327308xQ;
import X.C842180Wu5;
import X.C844080Wx9;
import X.C844740WyD;
import X.C844830WyM;
import X.C844860WyP;
import X.C845590Wza;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.tools.utils.ActivityConfigChangeListener;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.course.video.render.VideoRenderSizeChangePresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.stikcy.ClassroomStickyNestedScrollLayout;
import com.bytedance.ies.ugc.aweme.classroom.utils.VideoSizeUtil;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class VideoRenderSizeChangePresenter extends AbstractC843410Ww4 implements InterfaceC2362161HRz {
    public static final /* synthetic */ int u = 0;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f7619m;
    public View n;
    public View o;
    public ClassroomStickyNestedScrollLayout p;
    public View q;
    public C844860WyP r;
    public final ViewModelLazy s = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C2327308xQ.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), AFLambdaS318S0000000_20.get$arr$(82), 0);

    /* renamed from: t, reason: collision with root package name */
    public C844830WyM f7620t;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C844830WyM c844830WyM = this.f7620t;
        if (c844830WyM != null) {
            ActivityConfigChangeListener.INSTANCE.removeListener(c844830WyM);
        }
    }

    public VideoRenderSizeChangePresenter(boolean z) {
        this.f7619m = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0WyM] */
    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        ViewGroup renderViewContainer;
        ClassroomStickyNestedScrollLayout classroomStickyNestedScrollLayout;
        Activity activity;
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dug);
        Context context = QPresenterKt.getContext(this);
        final View view = getView();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), false);
            ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: X.0hhQ
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat insets) {
                    Intrinsics.checkNotNullParameter(view2, "<unused var>");
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    View view3 = view;
                    VideoRenderSizeChangePresenter videoRenderSizeChangePresenter = this;
                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                    if (layoutParams != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (C842180Wu5.LIZJ(videoRenderSizeChangePresenter)) {
                            marginLayoutParams.topMargin = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top;
                            marginLayoutParams.bottomMargin = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
                        } else {
                            marginLayoutParams.topMargin = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.statusBars()).top;
                            marginLayoutParams.bottomMargin = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.navigationBars()).bottom;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                        return insets;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            });
        }
        this.p = (ClassroomStickyNestedScrollLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dua);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dt6);
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ != null) {
            renderViewContainer = interfaceC843780WwfLIZIZ.getRenderViewContainer();
        } else {
            renderViewContainer = null;
        }
        this.o = renderViewContainer;
        ClassroomStickyNestedScrollLayout classroomStickyNestedScrollLayout2 = this.p;
        if (classroomStickyNestedScrollLayout2 != null && this.n != null && this.q != null && renderViewContainer != null) {
            Intrinsics.checkNotNull(classroomStickyNestedScrollLayout2);
            View view2 = this.n;
            Intrinsics.checkNotNull(view2);
            View view3 = this.q;
            Intrinsics.checkNotNull(view3);
            C844860WyP c844860WyP = new C844860WyP(classroomStickyNestedScrollLayout2, view2, view3);
            this.r = c844860WyP;
            c844860WyP.LIZ.b.LJ();
            C844860WyP c844860WyP2 = this.r;
            if (c844860WyP2 != null) {
                Lazy lazy = VideoSizeUtil.LIZ;
                c844860WyP2.LIZJ(VideoSizeUtil.LIZIZ(QPresenterKt.getContext(this)));
            }
            C844860WyP c844860WyP3 = this.r;
            if (c844860WyP3 != null) {
                Lazy lazy2 = VideoSizeUtil.LIZ;
                c844860WyP3.LIZLLL(VideoSizeUtil.LIZIZ(QPresenterKt.getContext(this)));
            }
            final View view4 = this.q;
            if (view4 != null && (classroomStickyNestedScrollLayout = this.p) != null) {
                classroomStickyNestedScrollLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Wwk
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view5, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        VideoRenderSizeChangePresenter videoRenderSizeChangePresenter = this;
                        if (videoRenderSizeChangePresenter.f7619m) {
                            VideoSizeUtil.LIZ();
                        } else {
                            Lazy lazy3 = VideoSizeUtil.LIZ;
                            VideoSizeUtil.LIZIZ(QPresenterKt.getContext(videoRenderSizeChangePresenter));
                        }
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt((i4 - i2) - VideoSizeUtil.LIZIZ(QPresenterKt.getContext(this)));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("newBodyViewHeight ");
                        sb.append(iRoundToInt);
                        sb.append(" bodyHeight ");
                        sb.append(view4.getLayoutParams().height);
                        C844080Wx9.LIZ("PageScrollHelper", StringBuilderCache.release(sb));
                        if (iRoundToInt != view4.getLayoutParams().height) {
                            View view6 = view4;
                            ViewGroup.LayoutParams layoutParams = view6.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = iRoundToInt;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    }
                });
            }
            if (this.f7619m) {
                return;
            }
            final C844860WyP c844860WyP4 = this.r;
            if (c844860WyP4 != null) {
                c844860WyP4.LIZ.setOnChangedListener(new NestedScrollView.OnScrollChangeListener() { // from class: X.0WyN
                    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                    public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                        Intrinsics.checkNotNullParameter(nestedScrollView, "<unused var>");
                        C844860WyP c844860WyP5 = c844860WyP4;
                        float f = c844860WyP5.LJFF;
                        float f2 = f - i2;
                        if (f2 >= f) {
                            float f3 = c844860WyP5.LJ;
                            if (f2 <= c844860WyP5.LJI && f3 <= f2) {
                                c844860WyP5.LIZLLL(f2);
                                c844860WyP4.LIZJ(f2);
                                return;
                            }
                            return;
                        }
                        View viewLIZ = c844860WyP5.LIZ();
                        if (viewLIZ != null) {
                            int i5 = viewLIZ.getLayoutParams().height;
                            C844860WyP c844860WyP6 = c844860WyP4;
                            float f4 = c844860WyP6.LJFF;
                            if (i5 != ((int) f4)) {
                                c844860WyP6.LIZLLL(f4);
                            }
                        }
                        C844860WyP c844860WyP7 = c844860WyP4;
                        float f5 = c844860WyP7.LJ;
                        if (f2 <= c844860WyP7.LJI && f5 <= f2) {
                            c844860WyP7.LIZJ(f2);
                        } else {
                            if (f2 > f5 || c844860WyP7.LJII <= f5) {
                                return;
                            }
                            c844860WyP7.LIZJ(f5);
                        }
                    }
                });
            }
            ClassroomLessonOperationViewModel classroomLessonOperationViewModelI0 = i0();
            AbstractC374180Eez.dl1(classroomLessonOperationViewModelI0, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.render.VideoRenderSizeChangePresenter$initComponent$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonOperationState) obj).getChangeVideoHeight();
                }
            }, false, false, null, new VideoRenderSizeChangePresenter$initComponent$1$2(this, null), 60);
            AbstractC374180Eez.dl1(classroomLessonOperationViewModelI0, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.render.VideoRenderSizeChangePresenter$initComponent$1$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonOperationState) obj).getUpdatePlayerRender();
                }
            }, false, false, null, new VideoRenderSizeChangePresenter$initComponent$1$4(this, null), 62);
            C844830WyM c844830WyM = this.f7620t;
            C844830WyM c844830WyM2 = c844830WyM;
            if (c844830WyM == null) {
                c844830WyM2 = new ActivityConfigChangeListener.OnConfigChangedListener() { // from class: X.0WyM
                    public int LIZ;

                    @Override // com.bytedance.classroom.classroom_base.tools.utils.ActivityConfigChangeListener.OnConfigChangedListener
                    public final void onConfigChange(Configuration configuration) {
                        Integer numValueOf;
                        C844860WyP c844860WyP5;
                        ActivityConfigChangeListener.OnConfigChangedListener.DefaultImpls.onConfigChange(this, configuration);
                        VideoInfo video = null;
                        if (configuration != null && (numValueOf = Integer.valueOf(configuration.orientation)) != null) {
                            if (numValueOf.intValue() != this.LIZ) {
                                VideoRenderSizeChangePresenter videoRenderSizeChangePresenter = this.LIZIZ;
                                LessonState lessonStateE0 = videoRenderSizeChangePresenter.e0();
                                if (lessonStateE0 != null) {
                                    video = lessonStateE0.getVideo();
                                }
                                videoRenderSizeChangePresenter.v0(video, true);
                                this.LIZ = numValueOf.intValue();
                                if (C842180Wu5.LJI(this.LIZIZ) && (c844860WyP5 = this.LIZIZ.r) != null) {
                                    c844860WyP5.LIZIZ();
                                }
                            }
                        }
                    }
                };
            }
            ActivityConfigChangeListener.INSTANCE.addListener(c844830WyM2);
            this.f7620t = c844830WyM2;
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    public final void v0(VideoInfo videoInfo, boolean z) {
        long width;
        float f;
        C844860WyP c844860WyP = this.r;
        if (c844860WyP != null) {
            long height = 1;
            if (videoInfo != null) {
                width = videoInfo.getWidth();
            } else {
                width = 1;
            }
            float f2 = width * 1.0f;
            if (videoInfo != null) {
                height = videoInfo.getHeight();
            }
            c844860WyP.LJIIIIZZ = f2 / height;
            Lazy lazy = VideoSizeUtil.LIZ;
            c844860WyP.LJ = VideoSizeUtil.LIZIZ(c844860WyP.LIZLLL);
            Context context = c844860WyP.LIZLLL;
            Intrinsics.checkNotNullParameter(context, "context");
            float fLIZIZ = VideoSizeUtil.LIZIZ(context);
            if (videoInfo != null && videoInfo.getWidth() > 0 && videoInfo.getHeight() > 0) {
                long height2 = videoInfo.getHeight();
                long width2 = videoInfo.getWidth();
                float fLIZIZ2 = C845590Wza.LIZIZ(context);
                float fLIZ = C845590Wza.LIZ(context);
                if (!PadUtils.LIZJ()) {
                    f = (fLIZIZ2 * height2) / width2;
                } else {
                    f = fLIZ * 0.68f;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getMaxVideoContainerHeight screenHeight =  ");
                sb.append(fLIZ);
                sb.append("  maxHeight = ");
                sb.append(f);
                sb.append("  isPad ");
                sb.append(PadUtils.LIZJ());
                C844080Wx9.LIZ("VideoSizeUtils", StringBuilderCache.release(sb));
                fLIZIZ = Math.min(Math.max(f, fLIZIZ), fLIZ);
            }
            c844860WyP.LJI = fLIZIZ;
            Context context2 = c844860WyP.LIZLLL;
            Intrinsics.checkNotNullParameter(context2, "context");
            float fLIZIZ3 = VideoSizeUtil.LIZIZ(context2);
            if (videoInfo != null && videoInfo.getWidth() > 0 && videoInfo.getHeight() > 0) {
                long height3 = videoInfo.getHeight();
                long width3 = videoInfo.getWidth();
                if (PadUtils.LIZJ()) {
                    fLIZIZ3 = RangesKt___RangesKt.coerceIn(((C845590Wza.LIZIZ(context2) * 0.6f) * height3) / width3, fLIZIZ3, C845590Wza.LIZ(context2) * 0.68f);
                } else {
                    float fLIZIZ4 = C845590Wza.LIZIZ(context2);
                    fLIZIZ3 = RangesKt___RangesKt.coerceIn((height3 * fLIZIZ4) / width3, fLIZIZ3, Math.max(fLIZIZ4, 1 + fLIZIZ3));
                }
            }
            c844860WyP.LJFF = fLIZIZ3;
            if (!z) {
                fLIZIZ3 = Math.min(c844860WyP.LJII, fLIZIZ3);
            }
            c844860WyP.LIZJ(fLIZIZ3);
            c844860WyP.LIZLLL(c844860WyP.LJFF);
            final float f3 = c844860WyP.LJFF - fLIZIZ3;
            c844860WyP.LIZ.getScrollView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0WyV
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    view.removeOnLayoutChangeListener(this);
                    view.scrollTo(0, (int) f3);
                }
            });
            ClassroomStickyNestedScrollLayout classroomStickyNestedScrollLayout = c844860WyP.LIZ;
            classroomStickyNestedScrollLayout.g = classroomStickyNestedScrollLayout.h;
            classroomStickyNestedScrollLayout.requestLayout();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("forceCalc ");
            sb2.append(z);
            sb2.append(" mOriginHeight ");
            sb2.append(c844860WyP.LJFF);
            sb2.append(" targetHeight ");
            sb2.append(fLIZIZ3);
            C844080Wx9.LIZ("VideoSizeChange", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("videoRadio =  ");
            sb3.append(c844860WyP.LJIIIIZZ);
            sb3.append("  mMinHeight = ");
            sb3.append(c844860WyP.LJ);
            sb3.append(" mOriginHeight = ");
            sb3.append(c844860WyP.LJFF);
            sb3.append(" mMaxHeight = ");
            sb3.append(c844860WyP.LJI);
            C844080Wx9.LIZ("PageScrollHelper", StringBuilderCache.release(sb3));
        }
        ((BaseStateViewModel) this.s.getValue()).il1(new ALambdaS904S0100000_20(this, 59));
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 interfaceC842820Wv7, String str, FirstFrameEvent firstFrameEvent) {
        C844740WyD.LIZIZ(interfaceC842820Wv7, firstFrameEvent);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }
}
