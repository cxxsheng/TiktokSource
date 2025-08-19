package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.replay;

import X.C05F3;
import X.C07VV;
import X.C1621630sBy;
import X.C1HTI;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.view.BlurImageView;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.replay.PaidReplayLVideoTheaterMaskView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class PaidReplayLVideoTheaterMaskView extends C07VV {
    public final String k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f6930m;
    public TextView n;
    public TextView o;
    public BlurImageView p;

    @Override // X.C07VV
    public final Integer LIZ() {
        return Integer.valueOf(R.layout.__res_0x7f0d400f);
    }

    @Override // X.C07VV
    public final void LJIIIIZZ() {
        SimpleMediaView simpleMediaView;
        VideoContext videoContext = this.a.getPaidScopeDataProvider().getVideoContext();
        if (videoContext != null && (simpleMediaView = videoContext.getSimpleMediaView()) != null) {
            simpleMediaView.getVideoFrame(new C1HTI() { // from class: X.07Vg
                @Override // X.C1HTI
                public final void LIZ(Bitmap bitmap) {
                    VideoContext videoContext2;
                    PaidReplayLVideoTheaterMaskView paidReplayLVideoTheaterMaskView;
                    BlurImageView blurImageView;
                    if (bitmap != null && (blurImageView = (paidReplayLVideoTheaterMaskView = this.LIZ).p) != null) {
                        TimonTransmit.android_view_View_post(blurImageView, new RunnableC1914607Vd(paidReplayLVideoTheaterMaskView, bitmap, 1));
                    }
                    VideoContext videoContext3 = this.LIZ.a.getPaidScopeDataProvider().getVideoContext();
                    if ((videoContext3 != null && !videoContext3.isPlaying()) || (videoContext2 = this.LIZ.a.getPaidScopeDataProvider().getVideoContext()) == null) {
                        return;
                    }
                    videoContext2.pause();
                }
            });
        }
    }

    public final void LJIIIZ() {
        if (this.a.getPaidSceneViewEntry() == PaidSceneViewEntry.REPLAY_LVIDEO_THEATER && this.a.getSceneContext().x) {
            TextView textView = this.l;
            if (textView != null) {
                textView.setTextSize(2, 15.0f);
            }
            TextView textView2 = this.f6930m;
            if (textView2 != null) {
                textView2.setTextSize(2, 12.0f);
            }
            TextView textView3 = this.o;
            if (textView3 != null) {
                textView3.setTextSize(2, 16.0f);
            }
            TextView textView4 = this.n;
            if (textView4 != null) {
                textView4.setTextSize(2, 14.0f);
            }
        }
    }

    @Override // X.C07VV, X.C07PL
    public final void uM() {
        VideoContext videoContext;
        BlurImageView blurImageView = this.p;
        if (blurImageView != null) {
            blurImageView.setBackground((Drawable) null);
        }
        VideoContext videoContext2 = this.a.getPaidScopeDataProvider().getVideoContext();
        if ((videoContext2 == null || !videoContext2.isPlaying()) && (videoContext = this.a.getPaidScopeDataProvider().getVideoContext()) != null) {
            videoContext.play();
        }
        super.uM();
    }

    @Override // X.C07VV
    public final void LJII() throws Throwable {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        super.LJII();
        ViewGroup viewGroup = this.c;
        BlurImageView blurImageView = null;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.v08);
        } else {
            textView = null;
        }
        this.l = textView;
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.v0__res_0x7f0a9017);
        } else {
            textView2 = null;
        }
        this.f6930m = textView2;
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.v0g);
        } else {
            textView3 = null;
        }
        this.n = textView3;
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 != null) {
            textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.fvr);
        } else {
            textView4 = null;
        }
        this.o = textView4;
        ViewGroup viewGroup5 = this.c;
        if (viewGroup5 != null) {
            blurImageView = (BlurImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.v0d);
        }
        this.p = blurImageView;
        ViewGroup viewGroup6 = this.c;
        if (viewGroup6 != null) {
            viewGroup6.setVisibility(8);
        }
        LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidReplayLVideoTheaterMaskView(IPaidSceneScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayMLVideoMaskView[");
        sb.append(hashCode());
        sb.append(']');
        this.k = StringBuilderCache.release(sb);
    }

    @Override // X.C07PL
    public final void aL0(IRenderView iRenderView, boolean z) {
        ViewGroup viewGroup;
        if (this.i) {
            ViewGroup viewGroup2 = this.c;
            if ((viewGroup2 == null || viewGroup2.getVisibility() != 0) && (viewGroup = this.c) != null) {
                viewGroup.setVisibility(0);
            }
            ALogger.d(this.k, "render has rendered, skip");
            return;
        }
        LJIIIZ();
        LJIIIIZZ();
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup3);
        }
        TextView textView = this.l;
        if (textView != null) {
            String strLJJIII = this.b.LJ;
            if (strLJJIII == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a343);
            }
            textView.setText(strLJJIII);
        }
        TextView textView2 = this.f6930m;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(textView2, this.b.LJI);
        }
        if (this.b.LJIIIIZZ) {
            TextView textView3 = this.n;
            if (textView3 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView3);
            }
            TextView textView4 = this.o;
            if (textView4 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView4);
            }
        } else {
            TextView textView5 = this.n;
            if (textView5 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView5);
            }
            TextView textView6 = this.o;
            if (textView6 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView6);
            }
        }
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 918)));
        }
        logTempMaskShow();
        this.i = true;
    }
}
