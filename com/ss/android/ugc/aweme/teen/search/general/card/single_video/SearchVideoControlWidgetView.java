package com.ss.android.ugc.aweme.teen.search.general.card.single_video;

import X.AbstractC1309630k4k;
import X.C09BC;
import X.C1309640k4l;
import X.C1318760kJT;
import X.C2203208dP;
import Y.ACListenerS42S0100000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SearchVideoControlWidgetView extends AbstractC1309630k4k implements Observer<C09BC> {
    public ImageView j;
    public final Lazy k;
    public int l;

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public final void LJIILIIL() {
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.clearAnimation();
            imageView.setImageResource(R.drawable.__res_0x7f085e92);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 561));
            C2203208dP.LIZ(imageView, C2203208dP.LIZJ(AFLambdaS386S0000000_28.get$arr$(197)));
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        super.LJII(c1309640k4l);
        LJIILIIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVideoControlWidgetView(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(446));
        this.l = -1;
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        ViewGroup viewGroup;
        ImageView imageView = null;
        if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
            UiExtKt.LJJIFFI(this.c, true);
            View viewInflate = LayoutInflater.from(this.b).inflate(R.layout.__res_0x7f0d36e4, (ViewGroup) null);
            if (viewInflate instanceof ImageView) {
                imageView = (ImageView) viewInflate;
            }
            this.j = imageView;
            viewGroup.addView(imageView);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("on_first_frame_render", this, false);
        c1318760kJT.al1("on_play_failed", this, false);
        c1318760kJT.al1("on_play_prepare", this, false);
        c1318760kJT.al1("on_video_resume", this, false);
        c1318760kJT.al1("on_video_pause", this, false);
        c1318760kJT.al1("general_search_on_try_pause", this, false);
        c1318760kJT.al1("general_search_on_try_play", this, false);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r6) {
        /*
            r5 = this;
            X.09BC r6 = (X.C09BC) r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onChanged, t?.key:"
            r1.append(r0)
            r2 = 0
            if (r6 == 0) goto Ld9
            java.lang.String r0 = r6.LIZ
        L10:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "SearchVideoView"
            X.C1310040k5P.LIZ(r4, r0)
            if (r6 == 0) goto L2a
            java.lang.String r1 = r6.LIZ
            if (r1 == 0) goto L2a
            int r0 = r1.hashCode()
            r3 = 1
            switch(r0) {
                case -2083594543: goto L5a;
                case -771430052: goto L51;
                case -659563465: goto L48;
                case -507004360: goto L3f;
                case -80275134: goto L65;
                case 365975880: goto L34;
                case 1462425458: goto L2b;
                default: goto L2a;
            }
        L2a:
            return
        L2b:
            java.lang.String r0 = "general_search_on_try_pause"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3d
            return
        L34:
            java.lang.String r0 = "on_play_failed"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3d
            return
        L3d:
            r2 = 2
            goto L7b
        L3f:
            java.lang.String r0 = "general_search_on_try_play"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7a
            return
        L48:
            java.lang.String r0 = "on_first_frame_render"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L63
            return
        L51:
            java.lang.String r0 = "on_play_prepare"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7a
            return
        L5a:
            java.lang.String r0 = "on_video_resume"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L63
            return
        L63:
            r2 = 0
            goto L7b
        L65:
            java.lang.String r0 = "on_buffering"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r6.LIZIZ
            if (r0 == 0) goto L72
            r2 = r0
        L72:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L63
        L7a:
            r2 = 1
        L7b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updatePlayStatusView, status:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1310040k5P.LIZ(r4, r0)
            int r0 = r5.l
            if (r0 == r2) goto L2a
            r5.l = r2
            if (r2 == 0) goto Lb2
            if (r2 == r3) goto L9c
            r5.LJIILIIL()
            return
        L9c:
            android.widget.ImageView r1 = r5.j
            if (r1 == 0) goto L2a
            r0 = 2131254928(0x7f085e90, float:1.81266E38)
            r1.setImageResource(r0)
            kotlin.Lazy r0 = r5.k
            java.lang.Object r0 = r0.getValue()
            android.view.animation.Animation r0 = (android.view.animation.Animation) r0
            r1.startAnimation(r0)
            return
        Lb2:
            android.widget.ImageView r2 = r5.j
            if (r2 == 0) goto L2a
            r0 = 2131254929(0x7f085e91, float:1.8126602E38)
            r2.setImageResource(r0)
            r2.clearAnimation()
            Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4
            r0 = 562(0x232, float:7.88E-43)
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            r0 = 198(0xc6, float:2.77E-43)
            kotlin.jvm.internal.AFLambdaS386S0000000_28 r0 = kotlin.jvm.internal.AFLambdaS386S0000000_28.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS386S0000000_28 r0 = (kotlin.jvm.internal.AFLambdaS386S0000000_28) r0
            X.08dQ r0 = X.C2203208dP.LIZJ(r0)
            X.C2203208dP.LIZ(r2, r0)
            return
        Ld9:
            r0 = r2
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.general.card.single_video.SearchVideoControlWidgetView.onChanged(java.lang.Object):void");
    }
}
