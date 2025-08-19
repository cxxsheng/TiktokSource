package com.bytedance.android.xr.fusion.view;

import X.C0OA2;
import X.C1814110xCQ;
import X.C1819650xLM;
import X.C1822360xPj;
import X.InterfaceC1823720xRv;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.business.floatwindow.VideoWindowLayout;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FeedShareTopInviteWidget implements InterfaceC1823720xRv {
    public final VideoWindowLayout LIZ;
    public boolean LIZIZ;
    public final Function0<Boolean> LIZJ;
    public boolean LIZLLL;
    public C0OA2 LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC1823720xRv
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC1823720xRv
    public final void LIZIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1823720xRv
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1823720xRv
    public final void LJ(Float f) {
    }

    @Override // X.InterfaceC1823720xRv
    public final void LJI(int i, int i2) {
    }

    public final View LJIIIZ() {
        return (View) this.LJFF.getValue();
    }

    public final RoundKornerFrameLayout LJIIJ() {
        return (RoundKornerFrameLayout) this.LJII.getValue();
    }

    public final void LJII() {
        if (!this.LIZLLL) {
            return;
        }
        float scaleX = 1.0f / this.LIZ.getScaleX();
        float scaleY = 1.0f / this.LIZ.getScaleY();
        if (scaleX != 0.0f && !Float.isNaN(scaleX) && scaleY != 0.0f && !Float.isNaN(scaleY)) {
            ((View) this.LJI.getValue()).setScaleX(scaleX);
            ((View) this.LJI.getValue()).setScaleY(scaleY);
        }
    }

    @Override // X.InterfaceC1823720xRv
    public final void LIZLLL(float f) {
        LJII();
    }

    @Override // X.InterfaceC1823720xRv
    public final void LJFF(Function0<Unit> function0) {
        LJII();
    }

    public final void LJIIIIZZ(LinearLayout.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        LJIIIZ().setScaleX(1.0f);
        LJIIIZ().setScaleY(1.0f);
        View viewLJIIIZ = LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(viewLJIIIZ, "<get-feedShareInviteTopView>(...)");
        C1822360xPj.LIZ(viewLJIIIZ);
        LJIIIZ().setTag("FeedShareTopInviteWidget");
        LJIIIZ().setContentDescription(UGFileUtilsKt.getContext().getString(R.string.__res_0x7f11ba5c));
        try {
            this.LIZ.addView(LJIIIZ(), lp);
            this.LIZLLL = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.v.fee346", "attfeshcon4", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" context = ");
            sb.append(UGFileUtilsKt.getContext());
            sb.append(" containerView = ");
            sb.append(this.LIZ);
            sb.append("  exception = ");
            sb.append(e);
            C1819650xLM.LIZ("FeedShareTopInviteWidget", StringBuilderCache.release(sb), true);
        }
    }

    public final void LJIIJJI(boolean z) {
        if (this.LIZIZ != z) {
            this.LIZIZ = z;
        }
        if (this.LIZIZ) {
            VideoWindowLayout videoWindowLayout = this.LIZ;
            videoWindowLayout.getClass();
            if (videoWindowLayout.k.contains(this)) {
                videoWindowLayout.k.remove(this);
            }
            LJIIJ().setCornerRadius(C1814110xCQ.LIZIZ(44));
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJJIIJ()) {
                LJIIJ().setBackgroundResource(R.drawable.__res_0x7f081f12);
                return;
            } else {
                LJIIJ().setBackgroundResource(R.drawable.__res_0x7f087546);
                return;
            }
        }
        LJIIJ().setCornerRadius(0.0f);
        this.LIZ.LIZJ(this);
        LJIIJ().setBackgroundResource(R.drawable.__res_0x7f087545);
    }

    public FeedShareTopInviteWidget(final Context context, VideoWindowLayout containerView, boolean z, Function0<Boolean> isAllParticipantsCameraOff) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(isAllParticipantsCameraOff, "isAllParticipantsCameraOff");
        this.LIZ = containerView;
        this.LIZIZ = z;
        this.LIZJ = isAllParticipantsCameraOff;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.xr.fusion.view.FeedShareTopInviteWidget$feedShareInviteTopView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                int i;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                XrFeedShareSceneManager.a.getClass();
                if (XrFeedShareSceneManager.LJJIIJ() && this.LIZIZ) {
                    i = R.layout.__res_0x7f0d454a;
                } else {
                    i = R.layout.__res_0x7f0d4549;
                }
                return layoutInflaterFrom.inflate(i, (ViewGroup) null);
            }
        });
        this.LJI = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.xr.fusion.view.FeedShareTopInviteWidget$invitePlusView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.LJIIIZ(), R.id.l7z);
            }
        });
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 139));
        if (this.LIZIZ) {
            LJIIJ().setCornerRadius(C1814110xCQ.LIZIZ(44));
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJJIIJ()) {
                LJIIJ().setBackgroundResource(R.drawable.__res_0x7f081f12);
                return;
            } else {
                LJIIJ().setBackgroundResource(R.drawable.__res_0x7f087546);
                return;
            }
        }
        containerView.LIZJ(this);
        LJIIJ().setBackgroundResource(R.drawable.__res_0x7f087545);
    }
}
