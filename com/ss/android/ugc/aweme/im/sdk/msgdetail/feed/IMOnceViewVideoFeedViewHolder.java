package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C08ES;
import X.C1707880uR5;
import X.C1733860v6z;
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
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.view.VideoProgressBar;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class IMOnceViewVideoFeedViewHolder extends IMStoryVideoFeedViewHolder {
    public VideoProgressBar V0;
    public Disposable b1;
    public int g1;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILL() {
        super.LJIILL();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void reset() {
        boolean z = this.T;
        super.reset();
        this.T = z;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, X.InterfaceC2351151Gty
    public final void onRenderStart() {
        super.onRenderStart();
        Message message = this.c;
        if (message != null) {
            IMOnceViewMsgHelper.LJII(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJIL() {
        if (LJJIIZ().LJIIIZ()) {
            DmtToast.makeNeutralToast(this.d, R.string.__res_0x7f1145b0).show();
        } else {
            super.LJIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.b1;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        C572140MPh.LIZ = 1;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.k_e)).inflate();
        Intrinsics.checkNotNull(viewInflate);
        C1707880uR5.LJFF(viewInflate);
        this.V0 = (VideoProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4h3_res_0x7f0ac5ee);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, X.InterfaceC2351151Gty
    public final void onPlayComplete() {
        Message message;
        FragmentActivity fragmentActivity;
        super.onPlayComplete();
        int i = this.g1 + 1;
        this.g1 = i;
        boolean z = ImTextOnceViewShowExperiment.LIZJ;
        if ((!z || i >= 3) && (message = this.c) != null && !message.isSelf()) {
            LJJIIZ().LJIIJ();
        }
        if (C1733860v6z.LIZIZ(this.d)) {
            Context context = this.d;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                ((LiveData) C1733860v6z.LIZ(fragmentActivity).a.getValue()).observe((LifecycleOwner) this.d, new AObjectS150S0100000_12(this, 7));
                return;
            }
            return;
        }
        Message message2 = this.c;
        if (message2 == null || message2.isSelf()) {
            return;
        }
        if (z && this.g1 < 3) {
            return;
        }
        Context context2 = this.d;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context2).finish();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, X.InterfaceC2351151Gty
    public final void LLD(boolean z) {
        super.LLD(z);
        if (z) {
            LJJJI();
        } else {
            LJJ();
        }
    }

    @Subscribe
    public final void onHalfChatRoomEvent(C08ES event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 0 && i != 1) {
            if (!LJJIIZ().LJIIIZ()) {
                LJJIIZ().LJIIJJI();
            }
        } else {
            if (!LJJIIZ().LJIIIZ()) {
                return;
            }
            LJJIIZ().LJIIJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMOnceViewVideoFeedViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, X.InterfaceC2351151Gty
    public final void onProgressUpdate(int i, int i2) {
        super.onProgressUpdate(i, i2);
        VideoProgressBar videoProgressBar = this.V0;
        if (videoProgressBar != null) {
            VideoProgressBar.LIZIZ(videoProgressBar, (i + videoProgressBar.getAnimationInterval()) / i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LIZ(Message msg, BaseContent baseContent) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C572140MPh.LIZ = 2;
        Observable observableLJI = IMOnceViewMsgHelper.LJI(msg);
        if (observableLJI != null) {
            disposableSubscribe = observableLJI.subscribe(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(this, msg, 115), 104), new AConsumerS121S0100000_34(new ALambdaS896S0100000_12(this, 463), 104));
        } else {
            disposableSubscribe = null;
        }
        this.b1 = disposableSubscribe;
    }
}
