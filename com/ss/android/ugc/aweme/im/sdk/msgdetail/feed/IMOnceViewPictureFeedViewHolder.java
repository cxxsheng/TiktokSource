package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C08ES;
import X.C1707880uR5;
import X.C572140MPh;
import Y.AConsumerS121S0100000_34;
import Y.AObjectS150S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMOnceViewPictureFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.view.VideoProgressBar;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class IMOnceViewPictureFeedViewHolder extends IMStoryImageFeedViewHolder {
    public VideoProgressBar C;
    public Disposable D;
    public final long E;
    public final long F;
    public int G;
    public final CountDownTimer H;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder
    public final boolean LJIJJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIL() {
        this.H.resume();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIJJI() {
        if (!this.H.isPaused()) {
            this.H.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        this.H.resume();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILL() {
        if (!this.H.isPaused()) {
            this.H.pause();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder
    public final void LJJII() {
        super.LJJII();
        this.H.cancel();
        this.H.start();
        Message message = this.c;
        if (message != null) {
            IMOnceViewMsgHelper.LJII(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void onDestroy() {
        super.onDestroy();
        C572140MPh.LIZ = 1;
        Disposable disposable = this.D;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.k_e)).inflate();
        Intrinsics.checkNotNull(viewInflate);
        C1707880uR5.LJFF(viewInflate);
        VideoProgressBar videoProgressBar = (VideoProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4h3_res_0x7f0ac5ee);
        videoProgressBar.setAnimationInterval(this.F);
        this.C = videoProgressBar;
    }

    @Subscribe
    public final void onHalfChatRoomEvent(C08ES event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 0 && i != 1) {
            this.H.resume();
        } else {
            if (this.H.isPaused()) {
                return;
            }
            this.H.pause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMOnceViewPictureFeedViewHolder(View view, VideoViewHolderProducerParams params) {
        long j;
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
        if (ImTextOnceViewShowExperiment.LIZJ) {
            j = 4;
        } else {
            j = 7;
        }
        this.E = timeUnit.toMillis(j);
        this.F = TimeUnit.MILLISECONDS.toMillis(500L);
        this.H = new CountDownTimer(this.E, this.F, new CountDownTimer.CountDownTimerListener() { // from class: X.0va8
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
                VideoProgressBar videoProgressBar = this.a.C;
                if (videoProgressBar != null) {
                    VideoProgressBar.LIZIZ(videoProgressBar, 0.0f);
                }
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                FragmentActivity fragmentActivity;
                Message message = this.a.c;
                if (message != null && message.isSelf()) {
                    IMOnceViewPictureFeedViewHolder iMOnceViewPictureFeedViewHolder = this.a;
                    iMOnceViewPictureFeedViewHolder.H.cancel();
                    iMOnceViewPictureFeedViewHolder.H.start();
                    return;
                }
                IMOnceViewPictureFeedViewHolder iMOnceViewPictureFeedViewHolder2 = this.a;
                int i = iMOnceViewPictureFeedViewHolder2.G + 1;
                iMOnceViewPictureFeedViewHolder2.G = i;
                if (ImTextOnceViewShowExperiment.LIZJ && i < 3) {
                    iMOnceViewPictureFeedViewHolder2.H.cancel();
                    iMOnceViewPictureFeedViewHolder2.H.start();
                    return;
                }
                if (C1733860v6z.LIZIZ(iMOnceViewPictureFeedViewHolder2.d)) {
                    IMOnceViewPictureFeedViewHolder iMOnceViewPictureFeedViewHolder3 = this.a;
                    Context context = iMOnceViewPictureFeedViewHolder3.d;
                    if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
                        return;
                    }
                    ((LiveData) C1733860v6z.LIZ(fragmentActivity).a.getValue()).observe((LifecycleOwner) iMOnceViewPictureFeedViewHolder3.d, new AObjectS150S0100000_12(iMOnceViewPictureFeedViewHolder3, 6));
                    return;
                }
                Context context2 = this.a.d;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context2).finish();
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j2) {
                VideoProgressBar videoProgressBar = this.a.C;
                if (videoProgressBar != null) {
                    VideoProgressBar.LIZIZ(videoProgressBar, 1 - (Math.max(j2 - r1.F, 0.0f) / this.a.E));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LIZ(Message msg, BaseContent baseContent) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C572140MPh.LIZ = 2;
        Observable observableLJI = IMOnceViewMsgHelper.LJI(msg);
        if (observableLJI != null) {
            disposableSubscribe = observableLJI.subscribe(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(this, msg, 114), 103), new AConsumerS121S0100000_34(new ALambdaS896S0100000_12(this, 462), 103));
        } else {
            disposableSubscribe = null;
        }
        this.D = disposableSubscribe;
    }
}
