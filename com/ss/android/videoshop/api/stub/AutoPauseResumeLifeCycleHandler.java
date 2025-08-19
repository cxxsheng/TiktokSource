package com.ss.android.videoshop.api.stub;

import X.C1HSU;
import X.C1HT2;
import X.C2351461GuT;
import X.C2353391Gxa;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.mediaview.VideoPatchLayout;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes48.dex */
public class AutoPauseResumeLifeCycleHandler extends C2353391Gxa implements C1HT2, WeakHandler.IHandler {
    public C1HSU autoPauseResumeCoordinator;
    public int autoPauseStatus;
    public Lifecycle lifecycle;
    public WeakHandler mWeakHandler;
    public VideoContext videoContext;

    public boolean enableClearScreenOffFlagOnResume() {
        return false;
    }

    public long getClearScreenOffFlagInterval() {
        return 500L;
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onLifeCycleOnCreate(LifecycleOwner lifecycleOwner, VideoContext videoContext) {
    }

    public void onViewPaused() {
        this.autoPauseResumeCoordinator.LIZIZ();
    }

    @Override // X.C1HT2
    public boolean onTryAutoPause() {
        VideoContext videoContext = this.videoContext;
        if (videoContext == null) {
            return false;
        }
        if (this.lifecycle == null || videoContext.getCurrentLifecycle() == this.lifecycle) {
            this.autoPauseStatus = 0;
            if (!this.videoContext.isPlayCompleted() && !this.videoContext.isPaused() && ((this.videoContext.isShouldPlay() || this.videoContext.isPlaying()) && !this.videoContext.isReleased())) {
                this.videoContext.pause();
                this.autoPauseStatus = 1;
            }
            if (this.videoContext.isVideoPatchPlaying()) {
                this.videoContext.pauseVideoPatch();
                if (this.autoPauseStatus == 1) {
                    this.autoPauseStatus = 3;
                } else {
                    this.autoPauseStatus = 2;
                }
            }
            if (this.autoPauseStatus > 0) {
                return true;
            }
        }
        return false;
    }

    public void setAutoResumeTimeOut(long j) {
        C1HSU c1hsu = this.autoPauseResumeCoordinator;
        if (c1hsu != null) {
            c1hsu.LIZ = j;
        }
    }

    public void setEnableAutoAudioFocusLoss(boolean z) {
        this.autoPauseResumeCoordinator.LJII = z;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message.what == 1001) {
            onScreenUserPresent(this.videoContext);
        }
    }

    public AutoPauseResumeLifeCycleHandler(VideoContext videoContext) {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "AutoPauseResumeLifeCycleHandler_<init>_mWeakHandler");
        this.mWeakHandler = weakHandler;
        this.autoPauseStatus = 0;
        C1HSU c1hsu = new C1HSU(videoContext);
        this.autoPauseResumeCoordinator = c1hsu;
        c1hsu.LJFF = this;
        this.videoContext = videoContext;
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public boolean onBackPressedWhenFullScreen(VideoContext videoContext) {
        if (this.lifecycle != null && videoContext.getCurrentLifecycle() != this.lifecycle) {
            return false;
        }
        videoContext.exitFullScreen(true);
        return true;
    }

    public void setEnableAudioFocus(boolean z) {
        C1HSU c1hsu = this.autoPauseResumeCoordinator;
        c1hsu.LJIIIIZZ = z;
        if (z) {
            c1hsu.LIZLLL |= 1;
            return;
        }
        int i = c1hsu.LIZLLL;
        if ((i & 1) == 0) {
            return;
        }
        c1hsu.LIZLLL = i & (-2);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onScreenOff(VideoContext videoContext) {
        C1HSU c1hsu = this.autoPauseResumeCoordinator;
        c1hsu.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScreenOff ");
        sb.append(Integer.toHexString(c1hsu.hashCode()));
        StringBuilderCache.release(sb);
        c1hsu.LIZJ(4);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onScreenUserPresent(VideoContext videoContext) {
        C1HSU c1hsu = this.autoPauseResumeCoordinator;
        c1hsu.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScreenOn ");
        sb.append(Integer.toHexString(c1hsu.hashCode()));
        StringBuilderCache.release(sb);
        c1hsu.LIZ(4);
    }

    @Override // X.C1HT2
    public boolean onTryAutoResume(boolean z) {
        VideoContext videoContext = this.videoContext;
        if (videoContext == null) {
            return false;
        }
        if (this.lifecycle == null || videoContext.getCurrentLifecycle() == this.lifecycle) {
            int i = this.autoPauseStatus;
            if (i != 1 && i != 3) {
                if (i == 2) {
                    List<VideoPatchLayout> videoPatchLayouts = this.videoContext.getVideoPatchLayouts();
                    if (videoPatchLayouts != null) {
                        Iterator<VideoPatchLayout> it = videoPatchLayouts.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            VideoPatchLayout next = it.next();
                            if (next.isPaused()) {
                                next.play();
                                break;
                            }
                        }
                    }
                    return true;
                }
            } else if (!z && this.videoContext.isPaused()) {
                this.videoContext.play();
                return true;
            }
        }
        return false;
    }

    public AutoPauseResumeLifeCycleHandler(VideoContext videoContext, Lifecycle lifecycle) {
        this(videoContext);
        this.lifecycle = lifecycle;
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onLifeCycleOnPause(LifecycleOwner lifecycleOwner, VideoContext videoContext) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnPause:");
        sb.append(lifecycleOwner.toString());
        StringBuilderCache.release(sb);
        this.autoPauseResumeCoordinator.LIZIZ();
        QmiHandler.removeMessages2(this.mWeakHandler, 1001);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onLifeCycleOnStart(LifecycleOwner lifecycleOwner, VideoContext videoContext) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnStart:");
        sb.append(lifecycleOwner.toString());
        StringBuilderCache.release(sb);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onLifeCycleOnStop(LifecycleOwner lifecycleOwner, VideoContext videoContext) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnStop:");
        sb.append(lifecycleOwner.toString());
        StringBuilderCache.release(sb);
        this.autoPauseResumeCoordinator.LIZIZ();
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onAudioFocusGain(VideoContext videoContext, boolean z) {
        C1HSU c1hsu = this.autoPauseResumeCoordinator;
        if (c1hsu.LJIIIIZZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAudioFocusGain ");
            sb.append(z);
            sb.append(" ");
            sb.append(Integer.toHexString(c1hsu.hashCode()));
            StringBuilderCache.release(sb);
            c1hsu.LIZ(1);
        }
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onAudioFocusLoss(VideoContext videoContext, boolean z) {
        C1HSU c1hsu = this.autoPauseResumeCoordinator;
        if (c1hsu.LJIIIIZZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAudioFocusLoss ");
            sb.append(z);
            sb.append(" ");
            sb.append(Integer.toHexString(c1hsu.hashCode()));
            sb.append(" enableAutoAudioFocusLoss:");
            sb.append(c1hsu.LJII);
            StringBuilderCache.release(sb);
            if (c1hsu.LJII) {
                c1hsu.LIZJ(1);
            } else {
                if (z) {
                    return;
                }
                c1hsu.LIZJ(1);
            }
        }
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onLifeCycleOnDestroy(LifecycleOwner lifecycleOwner, VideoContext videoContext) {
        if (this.lifecycle == null || videoContext.getCurrentLifecycle() == lifecycleOwner.getLifecycle()) {
            videoContext.release();
            videoContext.releaseVideoPatch();
        }
        C1HSU c1hsu = this.autoPauseResumeCoordinator;
        if (c1hsu.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop ");
            sb.append(Integer.toHexString(c1hsu.hashCode()));
            StringBuilderCache.release(sb);
            c1hsu.LJ = false;
            c1hsu.LIZJ = false;
        }
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public void onLifeCycleOnResume(LifecycleOwner lifecycleOwner, VideoContext videoContext) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnResume:");
        sb.append(lifecycleOwner.toString());
        StringBuilderCache.release(sb);
        C1HSU c1hsu = this.autoPauseResumeCoordinator;
        if (!c1hsu.LJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start ");
            sb2.append(Integer.toHexString(c1hsu.hashCode()));
            StringBuilderCache.release(sb2);
            c1hsu.LIZJ = false;
            if (c1hsu.LJIIIIZZ) {
                c1hsu.LIZLLL = 1;
            } else {
                c1hsu.LIZLLL = 0;
            }
            c1hsu.LJ = true;
        }
        C2351461GuT videoAudioFocusController = VideoContext.Keeper.KEEPER.getVideoAudioFocusController();
        if (videoAudioFocusController != null) {
            C1HSU c1hsu2 = this.autoPauseResumeCoordinator;
            if (videoAudioFocusController.f) {
                c1hsu2.LIZLLL &= -2;
            } else {
                c1hsu2.LIZLLL |= 1;
            }
        }
        C1HSU c1hsu3 = this.autoPauseResumeCoordinator;
        c1hsu3.getClass();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onViewResumed ");
        sb3.append(Integer.toHexString(c1hsu3.hashCode()));
        StringBuilderCache.release(sb3);
        c1hsu3.LIZ(2);
        if (c1hsu3.LJIIIIZZ && c1hsu3.LIZJ) {
            int i = c1hsu3.LIZLLL;
            if ((i & 1) != 0 && (i & 4) == 0 && c1hsu3.LJI.getVideoAudioFocusController() != null) {
                C2351461GuT videoAudioFocusController2 = c1hsu3.LJI.getVideoAudioFocusController();
                videoAudioFocusController2.LIZIZ(videoAudioFocusController2.e);
            }
        }
        if ((this.autoPauseResumeCoordinator.LIZLLL & 4) != 0 && enableClearScreenOffFlagOnResume()) {
            this.mWeakHandler.sendEmptyMessageDelayed(1001, getClearScreenOffFlagInterval());
        }
    }

    public AutoPauseResumeLifeCycleHandler(VideoContext videoContext, Lifecycle lifecycle, boolean z) {
        this(videoContext, lifecycle);
        this.autoPauseResumeCoordinator.LJII = z;
    }
}
