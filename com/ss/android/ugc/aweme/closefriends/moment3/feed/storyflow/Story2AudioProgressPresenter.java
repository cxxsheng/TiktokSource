package com.ss.android.ugc.aweme.closefriends.moment3.feed.storyflow;

import X.AbstractC1078480e3v;
import X.C034R;
import X.C1078470e3u;
import X.C1398540mO9;
import X.C1399130mP6;
import X.C508050JpQ;
import X.InterfaceC1406630mbC;
import X.InterfaceC987503mo;
import Y.AObjectS166S0100000_29;
import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.service.MomentContinuePlayService;
import com.ss.android.ugc.aweme.familiar.service.StoryFlowService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Story2AudioProgressPresenter extends AbstractC1078480e3v {
    public C1399130mP6 n;
    public ValueAnimator o;
    public InterfaceC1406630mbC p;

    @Override // X.AbstractC1078480e3v, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        String aid;
        Map<String, Long> map;
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        FragmentActivity activity = getQContext().activity();
        Aweme aweme = this.j;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (aid != null && (map = MomentContinuePlayService.LIZ) != null) {
            map.remove(C034R.LIZ(activity, aid));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeRecord: ");
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        sb.append(aid2);
        StringBuilderCache.release(sb);
    }

    public final void Y() {
        Video video;
        int duration;
        int i;
        String aid;
        MutableLiveData mutableLiveDataQk1;
        if (this.o == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 40));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            this.o = valueAnimatorOfFloat;
        }
        Aweme aweme = this.j;
        if (aweme != null && (video = aweme.getVideo()) != null && (duration = video.getDuration()) > 0) {
            ValueAnimator valueAnimator = this.o;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                return;
            }
            InterfaceC1406630mbC interfaceC1406630mbC = this.p;
            if (interfaceC1406630mbC != null && (mutableLiveDataQk1 = interfaceC1406630mbC.qk1()) != null && mutableLiveDataQk1.getValue() != 0) {
                i = (int) 0;
            } else {
                i = 0;
            }
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            int iLIZIZ = (int) C034R.LIZIZ(fragmentActivityActivity, aid, this.h);
            if (1 <= iLIZIZ && iLIZIZ < duration && i >= 0 && i < duration && Math.abs(iLIZIZ - i) < 500) {
                float f = duration;
                float f2 = iLIZIZ / f;
                float f3 = 1;
                long j = (long) ((f * (f3 - (i / f))) / (f3 - f2));
                if (j > 0) {
                    duration = (int) j;
                    i = (int) (duration * f2);
                }
            }
            ValueAnimator valueAnimator2 = this.o;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(duration);
            }
            ValueAnimator valueAnimator3 = this.o;
            if (valueAnimator3 != null) {
                valueAnimator3.setCurrentPlayTime(i);
            }
            ValueAnimator valueAnimator4 = this.o;
            if (valueAnimator4 != null) {
                valueAnimator4.start();
            }
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void X(long j) {
        String aid;
        if (j <= 0 || !hasBind()) {
            return;
        }
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        Aweme aweme = this.j;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C034R.LIZJ(j, fragmentActivityActivity, aid);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markRecord: ");
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        sb.append(aid2);
        sb.append(' ');
        sb.append(j);
        StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveDataQk1;
        MutableLiveData mutableLiveDataCu0;
        MutableLiveData mutableLiveDataE91;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1399130mP6 c1399130mP6LIZ = C1398540mO9.LIZ(fragment);
        this.n = c1399130mP6LIZ;
        if (c1399130mP6LIZ != null) {
            c1399130mP6LIZ.e.observe(fragment, new AObjectS166S0100000_29(this, 66));
        }
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataE91 = interfaceC987503mo.e91()) != null) {
            mutableLiveDataE91.observe(fragment, new C508050JpQ(new ALambdaS913S0100000_29(this, 158)));
        }
        InterfaceC1406630mbC storyFlowVideoItemViewModel = StoryFlowService.INSTANCE.getStoryFlowVideoItemViewModel(fragment);
        this.p = storyFlowVideoItemViewModel;
        if (storyFlowVideoItemViewModel != null && (mutableLiveDataCu0 = storyFlowVideoItemViewModel.cu0()) != null) {
            mutableLiveDataCu0.observe(fragment, new C508050JpQ(new ALambdaS913S0100000_29(this, 159)));
        }
        InterfaceC1406630mbC interfaceC1406630mbC = this.p;
        if (interfaceC1406630mbC != null && (mutableLiveDataQk1 = interfaceC1406630mbC.qk1()) != null) {
            mutableLiveDataQk1.observe(fragment, new C508050JpQ(new ALambdaS913S0100000_29(this, BalanceExecutionNormalLow.ID)));
        }
    }
}
