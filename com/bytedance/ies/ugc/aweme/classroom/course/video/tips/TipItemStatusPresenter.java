package com.bytedance.ies.ugc.aweme.classroom.course.video.tips;

import X.AbstractC374180Eez;
import X.AbstractC843550WwI;
import X.C842180Wu5;
import X.C842500Wub;
import X.C843420Ww5;
import X.C843490WwC;
import X.C843570WwK;
import X.C844740WyD;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import android.util.TypedValue;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.ResolutionChangeViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.ResolutionUtil;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.item.NoteTipItem;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.item.PlayEndTipItem;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.item.PlayStartTipItem;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.LongRange;

/* loaded from: classes14.dex */
public final class TipItemStatusPresenter extends C843420Ww5 implements InterfaceC2362161HRz {
    public long p;
    public final List<AbstractC843550WwI> o = new ArrayList();
    public final ViewModelLazy q = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ResolutionChangeViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 123));

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // X.C843420Ww5, com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C842180Wu5.LJIILL(this, this);
        super.onUnBind();
    }

    @Override // X.C843420Ww5, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        super.s0(qModel);
        ((ArrayList) this.o).add(new PlayStartTipItem(getQContext()));
        ((ArrayList) this.o).add(new PlayEndTipItem(getQContext(), new ALambdaS851S0100000_20(this, 122)));
        ((ArrayList) this.o).add(this.r.getValue());
        ((ArrayList) this.o).add(new NoteTipItem(getQContext()));
        C842180Wu5.LJIILJJIL(this, this);
        AbstractC374180Eez.cl1((AbstractC374180Eez) this.q.getValue(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipItemStatusPresenter$initResolutionChangeObserver$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C842500Wub) obj).LIZ;
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipItemStatusPresenter$initResolutionChangeObserver$1$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C842500Wub) obj).LIZIZ);
            }
        }, false, new TipItemStatusPresenter$initResolutionChangeObserver$1$3(this, null), 124);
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
    public final void onVideoRenderStart(InterfaceC842820Wv7 stateInquirer, String str, FirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(stateInquirer, "stateInquirer");
        Intrinsics.checkNotNullParameter(event, "event");
        C844740WyD.LIZIZ(stateInquirer, event);
        if (Intrinsics.areEqual(p0(), Boolean.TRUE)) {
            return;
        }
        long currentPlayPosition = ((EPVideoStateInquirer) stateInquirer).getCurrentPlayPosition();
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            ((AbstractC843550WwI) it.next()).LJI(Long.valueOf(currentPlayPosition));
        }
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
        if (Intrinsics.areEqual(p0(), Boolean.TRUE) || j2 <= 0 || j < 0 || j == j2 || Math.abs(j - this.p) < 500) {
            return;
        }
        this.p = j;
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            AbstractC843550WwI abstractC843550WwI = (AbstractC843550WwI) it.next();
            LongRange longRangeLJII = abstractC843550WwI.LJII(j2);
            if (longRangeLJII != null) {
                long first = longRangeLJII.getFirst();
                if (j <= longRangeLJII.getLast() && first <= j) {
                    abstractC843550WwI.LJFF(j, j2);
                } else {
                    abstractC843550WwI.LJ();
                }
            }
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (Intrinsics.areEqual(p0(), Boolean.TRUE) || C842180Wu5.LJI(this)) {
            return;
        }
        C843570WwK c843570WwK = (C843570WwK) this.r.getValue();
        if (iEPVideoResolution != null) {
            if (((ResolutionChangeViewModel) c843570WwK.LJ.getValue()).d) {
                ((ResolutionChangeViewModel) c843570WwK.LJ.getValue()).d = false;
                String string = c843570WwK.LIZ.context().getString(R.string.__res_0x7f11144c, ResolutionUtil.LIZIZ(iEPVideoResolution));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c843570WwK.LIZIZ().ml1(string, TipType.CHANGE_RESOLUTION_COMPLETE, 3300L, C843490WwC.LIZ, R.drawable.__res_0x7f081000, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            return;
        }
        c843570WwK.getClass();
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

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (Intrinsics.areEqual(p0(), Boolean.TRUE)) {
            return;
        }
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            ((AbstractC843550WwI) it.next()).LIZLLL(z);
        }
    }
}
