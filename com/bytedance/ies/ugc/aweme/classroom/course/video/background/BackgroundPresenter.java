package com.bytedance.ies.ugc.aweme.classroom.course.video.background;

import X.AbstractC374180Eez;
import X.C0X0O;
import X.C1275970jCS;
import X.C1HS4;
import X.C842130Wu0;
import X.C842180Wu5;
import X.C843420Ww5;
import X.C843660WwT;
import X.C844740WyD;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioManager;
import com.bytedance.ies.ugc.aweme.classroom.bean.ImageInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.ImageUrl;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.course.ClassroomVideoManagerExtension;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.player.EPVideoView;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class BackgroundPresenter extends C843420Ww5 implements ImageLoadListener, InterfaceC2362161HRz, C1HS4 {
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 70));

    @Override // X.C1HS4
    public final void LJZL(EPVideoView ePVideoView, String str, boolean z) {
    }

    @Override // X.C1HS4
    public final void LLLZZ(EPVideoView ePVideoView, String str, boolean z) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onCanceled() {
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onFailed(Throwable th) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onProgress(float f) {
    }

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // X.C843420Ww5, com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        v0().destroy();
        C842180Wu5.LJIILL(this, this);
    }

    public final BackgroundAudioManager v0() {
        return (BackgroundAudioManager) this.o.getValue();
    }

    public final FragmentActivity w0() {
        FragmentActivity fragmentActivity;
        Activity activityLJI = C842130Wu0.LJI(QPresenterKt.getContext(this));
        if ((activityLJI instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJI) != null) {
            return fragmentActivity;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" not attached to an activity.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // X.C1HS4
    public final void LLJL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void LLZLLLL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void l(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onCompleted(Bitmap bitmap) {
        C1275970jCS.LIZ(bitmap);
        BackgroundAudioManager.updateMediaMetadata$default(v0(), null, null, null, bitmap, 7, null);
    }

    public final void x0(boolean z) {
        LessonState lessonStateLIZLLL;
        ClassroomVideoManagerExtension classroomVideoManagerExtension;
        if (z) {
            ClassroomVideoManagerExtension classroomVideoManagerExtension2 = this.n;
            if (classroomVideoManagerExtension2 != null) {
                lessonStateLIZLLL = classroomVideoManagerExtension2.LIZIZ(SwitchLessonType.INITIATIVE_CLICK_NEXT);
            } else {
                return;
            }
        } else {
            ClassroomVideoManagerExtension classroomVideoManagerExtension3 = this.n;
            if (classroomVideoManagerExtension3 == null) {
                return;
            } else {
                lessonStateLIZLLL = classroomVideoManagerExtension3.LIZLLL(SwitchLessonType.INITIATIVE_CLICK_NEXT);
            }
        }
        if (lessonStateLIZLLL != null && (classroomVideoManagerExtension = this.n) != null) {
            classroomVideoManagerExtension.LJ(SwitchLessonType.INITIATIVE_CLICK_NEXT, lessonStateLIZLLL, false);
        }
    }

    @Override // X.C843420Ww5, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        super.s0(qModel);
        v0().init();
        v0().setMediaCallback(new MediaSessionCompat.Callback() { // from class: X.0Wwj
            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onStop() {
                super.onStop();
                InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this.LJ);
                if (interfaceC843780WwfLIZIZ != null) {
                    interfaceC843780WwfLIZIZ.pause(true);
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onSkipToNext() {
                super.onSkipToNext();
                this.LJ.x0(true);
                C844120WxD.LIZ(this.LJ.o0().Zk1(), true);
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onSkipToPrevious() {
                super.onSkipToPrevious();
                this.LJ.x0(false);
                C844120WxD.LIZ(this.LJ.o0().Zk1(), false);
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onPause() {
                Long lValueOf;
                super.onPause();
                InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this.LJ);
                if (interfaceC843780WwfLIZIZ != null) {
                    interfaceC843780WwfLIZIZ.pause(true);
                }
                InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this.LJ);
                if (interfaceC843780WwfLIZIZ2 != null) {
                    lValueOf = Long.valueOf(interfaceC843780WwfLIZIZ2.getCurrentPlayPosition());
                } else {
                    lValueOf = null;
                }
                C844120WxD.LJIILL(lValueOf, this.LJ.o0().Zk1(), "single");
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onPlay() {
                Long lValueOf;
                super.onPlay();
                InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this.LJ);
                if (interfaceC843780WwfLIZIZ != null) {
                    interfaceC843780WwfLIZIZ.resume();
                }
                InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this.LJ);
                if (interfaceC843780WwfLIZIZ2 != null) {
                    lValueOf = Long.valueOf(interfaceC843780WwfLIZIZ2.getCurrentPlayPosition());
                } else {
                    lValueOf = null;
                }
                C844120WxD.LJIILLIIL(lValueOf, this.LJ.o0().Zk1(), "single");
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onSeekTo(long j) {
                long durationMs;
                InterfaceC842820Wv7 videoStateInquirer;
                super.onSeekTo(j);
                InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this.LJ);
                if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null) {
                    durationMs = videoStateInquirer.getDurationMs();
                    if (durationMs < 0) {
                        return;
                    }
                } else {
                    durationMs = 0;
                }
                float f = ((j * 1.0f) / durationMs) * 100;
                InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this.LJ);
                if (interfaceC843780WwfLIZIZ2 != null) {
                    interfaceC843780WwfLIZIZ2.seek(f);
                    InterfaceC842820Wv7 videoStateInquirer2 = interfaceC843780WwfLIZIZ2.getVideoStateInquirer();
                    if (videoStateInquirer2 != null && !videoStateInquirer2.isPlaying()) {
                        interfaceC843780WwfLIZIZ2.resume();
                    }
                }
            }
        }, f0());
        Unit unit = null;
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.background.BackgroundPresenter$observerLessonSwitch$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new BackgroundPresenter$observerLessonSwitch$1$2(this, null), 62);
        try {
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
            if (interfaceC843780WwfLIZIZ != null) {
                interfaceC843780WwfLIZIZ.LIZIZ();
            }
            C842180Wu5.LJIILJJIL(this, this);
            InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this);
            if (interfaceC843780WwfLIZIZ2 != null) {
                Lifecycle lifecycle = w0().getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                interfaceC843780WwfLIZIZ2.LIZJ(lifecycle, this);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.cou6.vi.bac2.BackgroundPresenter", "initComponent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C843420Ww5, X.AbstractC843410Ww4
    public final void u0(QModel qModel) {
        LessonState lessonStateLIZIZ;
        boolean z;
        String vid;
        String uniqueId;
        String title;
        ImageInfo coverImage;
        List<ImageUrl> urlList;
        ImageUrl imageUrl;
        super.u0(qModel);
        if (!(qModel instanceof C843660WwT)) {
            return;
        }
        ClassroomVideoManagerExtension classroomVideoManagerExtension = this.n;
        String url = null;
        if (classroomVideoManagerExtension != null) {
            lessonStateLIZIZ = classroomVideoManagerExtension.LIZIZ(SwitchLessonType.INITIATIVE_CLICK_NEXT);
        } else {
            lessonStateLIZIZ = null;
        }
        boolean z2 = true;
        if (lessonStateLIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        ClassroomVideoManagerExtension classroomVideoManagerExtension2 = this.n;
        if (classroomVideoManagerExtension2 == null || classroomVideoManagerExtension2.LIZLLL(SwitchLessonType.INITIATIVE_CLICK_NEXT) == null) {
            z2 = false;
        }
        BackgroundAudioManager backgroundAudioManagerV0 = v0();
        C843660WwT c843660WwT = (C843660WwT) qModel;
        c843660WwT.getClass();
        StringBuilder sb = StringBuilderCache.get();
        VideoInfo videoInfoLIZJ = c843660WwT.LIZJ();
        if (videoInfoLIZJ != null) {
            vid = videoInfoLIZJ.getVid();
        } else {
            vid = null;
        }
        sb.append(vid);
        LessonState lessonState = c843660WwT.a;
        if (lessonState != null) {
            uniqueId = lessonState.getUniqueId();
        } else {
            uniqueId = null;
        }
        sb.append(uniqueId);
        String strRelease = StringBuilderCache.release(sb);
        LessonState lessonState2 = c843660WwT.a;
        if (lessonState2 == null || (title = lessonState2.getTitle()) == null) {
            title = "";
        }
        Long lValueOf = Long.valueOf(c843660WwT.duration());
        Boolean bool = Boolean.TRUE;
        BackgroundAudioManager.updateNotificationState$default(backgroundAudioManagerV0, strRelease, title, null, null, 0L, lValueOf, null, bool, Boolean.valueOf(z2), Boolean.valueOf(z), bool, 76, null);
        VideoInfo videoInfoLIZJ2 = c843660WwT.LIZJ();
        if (videoInfoLIZJ2 != null && (coverImage = videoInfoLIZJ2.getCoverImage()) != null && (urlList = coverImage.getUrlList()) != null && (imageUrl = (ImageUrl) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
            url = imageUrl.getUrl();
        }
        Lighten.load((Object) url).loadBitmap(this);
    }

    @Override // X.C1HS4
    public final void LLLLLLJ(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void LLLZLL(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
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

    @Override // X.C1HS4
    public final void w(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        BackgroundAudioManager.updatePlayState$default(v0(), 2, null, null, null, null, null, null, 126, null);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        BackgroundAudioManager.updatePlayState$default(v0(), 3, null, null, null, null, null, Boolean.TRUE, 62, null);
    }

    @Override // X.C1HS4
    public final void LLLLLLLLL(EPVideoView ePVideoView, boolean z) {
        InterfaceC842820Wv7 videoStateInquirer;
        Context context = QPresenterKt.getContext(this);
        IBaseHostApp iBaseHostApp = (IBaseHostApp) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostApp.class));
        if (iBaseHostApp != null && context == iBaseHostApp.getTopActivity()) {
            if (z && ePVideoView != null && (videoStateInquirer = ePVideoView.getVideoStateInquirer()) != null && videoStateInquirer.LJI()) {
                v0().showNotification();
            } else {
                v0().dismissNotification();
            }
        }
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
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        BackgroundAudioManager.updatePlayState$default(v0(), 3, Long.valueOf(j), Float.valueOf(videoStateInquirer.LIZLLL.LJI), null, null, null, null, 120, null);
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
