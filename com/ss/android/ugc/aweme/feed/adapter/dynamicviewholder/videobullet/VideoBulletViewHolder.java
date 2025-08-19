package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet;

import X.C1690660tzJ;
import X.C934700aK1;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class VideoBulletViewHolder extends VideoDynamicViewHolder {
    public InterfaceC1653600t1X n4;
    public InterfaceC1653600t1X o4;
    public C934700aK1 p4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onRecycle() {
        super.onRecycle();
        C934700aK1 c934700aK1 = this.p4;
        if (c934700aK1 != null) {
            c934700aK1.LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet.VideoDynamicViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        InterfaceC1653600t1X interfaceC1653600t1X = this.n4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.LIZIZ(this.k4.LIZLLL);
        }
        C934700aK1 c934700aK1 = this.p4;
        if (c934700aK1 != null) {
            c934700aK1.LJIIIZ(this.k4.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet.VideoDynamicViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        super.unBind();
        InterfaceC1653600t1X interfaceC1653600t1X = this.o4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.unBind();
        }
        InterfaceC1653600t1X interfaceC1653600t1X2 = this.n4;
        if (interfaceC1653600t1X2 != null) {
            interfaceC1653600t1X2.unBind();
        }
        C934700aK1 c934700aK1 = this.p4;
        if (c934700aK1 != null) {
            c934700aK1.LJIILL();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0aK1] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet.VideoDynamicViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIZ() {
        super.LJJIZ();
        if (this.p4 == null) {
            final Context context = this.I;
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.p4 = new BulletHolderContainerView(context) { // from class: X.0aK1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 4, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.dyn12.videobullet.VideoBulletHolderContainerView", "com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_videobullet_VideoBulletHolderContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
                public final void LIZ(InterfaceC1659530tB6 feedContext, Aweme aweme, InterfaceC1653600t1X interfaceC1653600t1X, IBulletHolderProviderFactory iBulletHolderProviderFactory, VideoItemParams params, View view) {
                    Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                    Intrinsics.checkNotNullParameter(params, "params");
                    super.LIZ(feedContext, aweme, interfaceC1653600t1X, iBulletHolderProviderFactory, params, view);
                    ViewUtils.LJIILIIL(this, 8);
                    ViewUtils.LJIILIIL(view, 0);
                    if (view != null) {
                        view.setAlpha(1.0f);
                    }
                }
            };
        }
        FrameLayout frameLayout = this.l4;
        if (frameLayout != null) {
            if (frameLayout.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            frameLayout.addView(this.p4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoBulletViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet.VideoDynamicViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) throws JSONException {
        super.handlePauseP(c1690660tzJ);
        InterfaceC1653600t1X interfaceC1653600t1X = this.n4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.LIZJ(this.k4.LIZLLL);
        }
        C934700aK1 c934700aK1 = this.p4;
        if (c934700aK1 != null) {
            c934700aK1.LJFF(this.k4.LIZLLL, c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet.VideoDynamicViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) throws JSONException {
        super.handleResumeP(c1690660tzJ);
        InterfaceC1653600t1X interfaceC1653600t1X = this.n4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.LJFF(this.k4.LIZLLL);
        }
        C934700aK1 c934700aK1 = this.p4;
        if (c934700aK1 != null) {
            c934700aK1.LJI(this.k4.LIZLLL, c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet.VideoDynamicViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) throws JSONException {
        super.onViewHolderSelected(i);
        InterfaceC1653600t1X interfaceC1653600t1X = this.n4;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.LIZ(this.k4.LIZLLL);
        }
        C934700aK1 c934700aK1 = this.p4;
        if (c934700aK1 != null) {
            c934700aK1.LJIIIIZZ(this.k4.LIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet.VideoDynamicViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        InterfaceC1653600t1X callback;
        super.bind(aweme);
        IBulletHolderProviderFactory iBulletHolderProviderFactoryLJI = BulletHolderManager.LJI(aweme);
        this.o4 = this.n4;
        if (iBulletHolderProviderFactoryLJI != null) {
            callback = iBulletHolderProviderFactoryLJI.getCallback();
        } else {
            callback = null;
        }
        this.n4 = callback;
        if (callback != null) {
            callback.LJ(aweme, this.k4.LIZLLL);
        }
        C934700aK1 c934700aK1 = this.p4;
        if (c934700aK1 != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.k4.LIZLLL;
            InterfaceC1653600t1X interfaceC1653600t1X = this.n4;
            VideoItemParams videoItemParams = getVideoItemParams();
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "getVideoItemParams(...)");
            c934700aK1.LIZ(interfaceC1659530tB6, aweme, interfaceC1653600t1X, iBulletHolderProviderFactoryLJI, videoItemParams, this.x);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void isCleanMode(View view, boolean z) {
        if (ViewUtils.LJI(this.p4)) {
            return;
        }
        super.isCleanMode(view, z);
    }
}
