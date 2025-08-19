package com.bytedance.android.shopping.commentv3.uitree.list.rvkit.viewholder;

import X.C0E4D;
import X.C15SV;
import X.C20559515Qg;
import X.C20562015Rf;
import X.C363000E4x;
import android.view.View;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.common.utility.NetworkUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommentMediaViewHolder extends C20562015Rf<C15SV> {
    public static final List<CommentMediaViewHolder> j = new ArrayList();

    public final C0E4D p2() {
        View viewLIZ;
        SliceCardView slicecardview = this.b;
        if (slicecardview != 0) {
            viewLIZ = C363000E4x.LIZ(slicecardview, AFLambdaS399S0000000_41.get$arr$(10));
        } else {
            viewLIZ = null;
        }
        if (!(viewLIZ instanceof C0E4D)) {
            return null;
        }
        return (C0E4D) viewLIZ;
    }

    public final void o2() {
        C0E4D c0e4dP2 = p2();
        if (c0e4dP2 != null && NetworkUtils.isWifi(c0e4dP2.getContext())) {
            ECVideoPlayerView eCVideoPlayerView = c0e4dP2.g;
            if (eCVideoPlayerView != null && eCVideoPlayerView.isPlaying()) {
                return;
            }
            final WeakReference weakReference = new WeakReference(c0e4dP2);
            IECPlayListener iECPlayListener = new IECPlayListener(weakReference) { // from class: X.15VO
                public final WeakReference<C0E4D> a;

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onBuffering(boolean z) {
                    IECPlayListener.DefaultImpls.onBuffering(this, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onDecoderBuffering(boolean z) {
                    IECPlayListener.DefaultImpls.onDecoderBuffering(this, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPausePlay(String str) {
                    IECPlayListener.DefaultImpls.onPausePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompletedFirstTime(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayFailed(Integer num) {
                    IECPlayListener.DefaultImpls.onPlayFailed(this, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPause(String str) {
                    IECPlayListener.DefaultImpls.onPlayPause(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPrepare(String str) {
                    IECPlayListener.DefaultImpls.onPlayPrepare(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayProgressChange(float f) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayRelease(String str) {
                    IECPlayListener.DefaultImpls.onPlayRelease(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlaying(String str) {
                    IECPlayListener.DefaultImpls.onPlaying(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderFirstFrameFromResume(String str) {
                    IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderReady(String str) {
                    IECPlayListener.DefaultImpls.onRenderReady(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onResumePlay(String str) {
                    IECPlayListener.DefaultImpls.onResumePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRetryOnError(Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, num);
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "viewWeakRef");
                    this.a = weakReference;
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPreparePlay(String str) {
                    C0E4D c0e4d = this.a.get();
                    if (c0e4d != null) {
                        c0e4d.LIZJ(true);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str) {
                    SimpleDraweeView simpleDraweeView;
                    SimpleDraweeView simpleDraweeView2;
                    IECPlayListener.DefaultImpls.onPlayStop(this, str);
                    C0E4D c0e4d = this.a.get();
                    if (c0e4d != null && (simpleDraweeView2 = c0e4d.e) != null) {
                        simpleDraweeView2.setVisibility(0);
                    }
                    C0E4D c0e4d2 = this.a.get();
                    if (c0e4d2 != null && (simpleDraweeView = c0e4d2.f) != null) {
                        simpleDraweeView.setVisibility(0);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRenderFirstFrame(String str) {
                    SimpleDraweeView simpleDraweeView;
                    SimpleDraweeView simpleDraweeView2;
                    C0E4D c0e4d = this.a.get();
                    if (c0e4d != null && (simpleDraweeView2 = c0e4d.f) != null) {
                        simpleDraweeView2.setVisibility(8);
                    }
                    C0E4D c0e4d2 = this.a.get();
                    if (c0e4d2 != null && (simpleDraweeView = c0e4d2.e) != null) {
                        simpleDraweeView.setVisibility(8);
                    }
                    C0E4D c0e4d3 = this.a.get();
                    if (c0e4d3 != null) {
                        c0e4d3.LIZJ(false);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedTimeMs(String str, long j2) {
                    IECPlayListener.DefaultImpls.onBufferedTimeMs(this, str, j2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onCompleteLoaded(String str, boolean z) {
                    IECPlayListener.DefaultImpls.onCompleteLoaded(this, str, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayStop(this, str, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekEnd(String str, boolean z) {
                    IECPlayListener.DefaultImpls.onSeekEnd(this, str, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str, int i) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str, i);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRetryOnError(String str, Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBuffering(String str, boolean z) {
                    C0E4D c0e4d = this.a.get();
                    if (c0e4d != null) {
                        c0e4d.LIZJ(z);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onDecoderBuffering(String str, boolean z) {
                    C0E4D c0e4d = this.a.get();
                    if (c0e4d != null) {
                        c0e4d.LIZJ(z);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayFailed(String str, Integer num) {
                    C0E4D c0e4d = this.a.get();
                    if (c0e4d != null) {
                        c0e4d.LIZJ(false);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedPercent(String str, long j2, int i) {
                    IECPlayListener.DefaultImpls.onBufferedPercent(this, str, j2, i);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayerInternalEvent(this, str, i, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekStart(String str, int i, float f) {
                    IECPlayListener.DefaultImpls.onSeekStart(this, str, i, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoBitrateChanged(String str, String str2, int i) {
                    IECPlayListener.DefaultImpls.onVideoBitrateChanged(this, str, str2, i);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoSizeChanged(String str, int i, int i2) {
                    IECPlayListener.DefaultImpls.onVideoSizeChanged(this, str, i, i2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayProgressChange(String str, long j2, long j3) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, str, j2, j3);
                }
            };
            ECVideoPlayerView eCVideoPlayerView2 = c0e4dP2.g;
            if (eCVideoPlayerView2 != null) {
                eCVideoPlayerView2.registerPlayerListener(iECPlayListener);
            }
            ECVideoPlayerView eCVideoPlayerView3 = c0e4dP2.g;
            if (eCVideoPlayerView3 == null) {
                return;
            }
            eCVideoPlayerView3.play();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentMediaViewHolder(C15SV itemView, C20559515Qg c20559515Qg) {
        super(itemView, c20559515Qg);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
