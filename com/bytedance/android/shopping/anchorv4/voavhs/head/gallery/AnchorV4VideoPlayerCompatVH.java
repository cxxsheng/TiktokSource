package com.bytedance.android.shopping.anchorv4.voavhs.head.gallery;

import X.AbstractC333320CvH;
import X.C0DU9;
import X.C2276708pG;
import X.C332840CuV;
import X.C333400CvP;
import X.C333420CvR;
import X.C347140DcT;
import X.InterfaceC333300CvF;
import X.InterfaceC333440CvT;
import X.InterfaceC333500CvZ;
import Y.ACListenerS42S0100000_4;
import Y.ATListenerS617S0100000_7;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4VideoPlayerCompatVH extends TransitionViewHolder implements InterfaceC333500CvZ, InterfaceC333300CvF {
    public final boolean a;
    public final boolean b;
    public final Function1<Integer, InterfaceC333440CvT> c;
    public final TextView d;
    public final TextView e;
    public final SeekBar f;
    public final ImageView g;
    public PlayerBlock h;
    public final View i;
    public final FrameLayout j;
    public ViewGroup k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7063m;
    public final Lazy n;
    public final C333420CvR o;
    public final C333400CvP p;

    @Override // X.InterfaceC333300CvF
    public final void LLLZIL() {
    }

    @Override // X.InterfaceC333300CvF
    public final void P() {
    }

    @Override // X.InterfaceC333300CvF
    public final void onPageSelected(int i) {
    }

    @Override // X.InterfaceC333300CvF
    public final void onViewDetachedFromWindow() {
    }

    @Override // X.InterfaceC333500CvZ
    public final C332840CuV e2() {
        return (C332840CuV) this.n.getValue();
    }

    @Override // X.InterfaceC333500CvZ
    public final void LLIIIJ() {
        View view;
        View view2;
        AbstractC333320CvH abstractC333320CvH = (AbstractC333320CvH) this.n.getValue();
        if (abstractC333320CvH != null && (view2 = abstractC333320CvH.LIZ) != null) {
            view2.setAlpha(1.0f);
        }
        AbstractC333320CvH abstractC333320CvH2 = (AbstractC333320CvH) this.n.getValue();
        if (abstractC333320CvH2 != null && (view = abstractC333320CvH2.LIZ) != null) {
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC333300CvF
    public final void r0() {
        int i;
        if (this.l) {
            PlayerBlock playerBlock = this.h;
            if (playerBlock != null) {
                C333400CvP reporter = this.p;
                Intrinsics.checkNotNullParameter(reporter, "reporter");
                playerBlock.w.remove(reporter);
                playerBlock.LJIIL(false);
                if (!this.a) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playerBlock, R.id.tkc);
                    PlayerBlock playerBlock2 = this.h;
                    if (playerBlock2 != null && playerBlock2.isPlaying()) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.j, this.h);
            if (!this.a) {
                PlayerBlock playerBlock3 = this.h;
                if (playerBlock3 != null) {
                    C0DU9.LIZ(playerBlock3);
                }
                ViewGroup viewGroup = this.k;
                if (viewGroup != null) {
                    viewGroup.addView(this.h, 0);
                }
            }
            this.l = false;
        }
    }

    public final void h2(InterfaceC333440CvT interfaceC333440CvT) {
        PlayerBlock player;
        boolean z;
        ViewGroup viewGroup = null;
        if (interfaceC333440CvT != null) {
            player = interfaceC333440CvT.getPlayer();
        } else {
            player = null;
        }
        this.h = player;
        if (!this.l && player != null) {
            player.LJFF(this.p);
            player.LJJIII();
            ViewParent parent = player.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            }
            this.k = viewGroup;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, player);
            }
            this.j.addView(player);
            player.LJIIL(true);
            this.l = true;
            TextView textView = this.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" / ");
            sb.append(C347140DcT.LIZJ(player.LJIILL() / 1000));
            textView.setText(StringBuilderCache.release(sb));
            this.d.setText("00:00");
            if (!this.a) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(player, R.id.tkc).setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS42S0100000_4(this, 38));
        ImageView imageView = this.g;
        PlayerBlock playerBlock = this.h;
        if (playerBlock != null && playerBlock.v) {
            z = true;
        } else {
            z = false;
        }
        imageView.setSelected(!z);
        this.f.setOnSeekBarChangeListener(this.o);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, new ATListenerS617S0100000_7(this, 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    @Override // X.InterfaceC333300CvF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a2(int r9, X.InterfaceC331340Cs5 r10) {
        /*
            r8 = this;
            if (r10 != 0) goto L12
            kotlin.jvm.functions.Function1<java.lang.Integer, X.0CvT> r1 = r8.c
            int r0 = r8.getAdapterPosition()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r10 = r1.invoke(r0)
            X.0CvT r10 = (X.InterfaceC333440CvT) r10
        L12:
            com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionLayout r1 = r8.getTransitionLayout()
            X.0CvQ r0 = new X.0CvQ
            r0.<init>(r8)
            r1.addTransitionListener(r0)
            int r0 = r8.getAdapterPosition()
            if (r0 <= 0) goto L62
            X.0CbY r0 = X.C321090CbY.LIZ
            r0.getClass()
            boolean r0 = com.bytedance.android.ec.core.opt.ab.BusinessSample.getIESEC_HEAD_COMPONENT_OPT()
            if (r0 == 0) goto L62
            com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionLayout r3 = r8.getTransitionLayout()
            X.0CvS r2 = new X.0CvS
            r2.<init>()
            r0 = 50
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
        L3d:
            boolean r0 = r8.b
            if (r0 == 0) goto L61
            boolean r0 = X.C333150Cv0.LIZ()
            if (r0 != 0) goto L61
            android.widget.TextView r2 = r8.e
            r4 = 0
            r1 = 62
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            int r6 = X.C357840Dtj.LIZIZ(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            int r7 = X.C357840Dtj.LIZIZ(r0)
            r3 = 1
            r5 = r4
            X.C0DU9.LJ(r2, r3, r4, r5, r6, r7)
        L61:
            return
        L62:
            r8.h2(r10)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4VideoPlayerCompatVH.a2(int, X.0Cs5):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0CvR] */
    public AnchorV4VideoPlayerCompatVH(View itemView, boolean z, boolean z2, GalleryContext galleryContext, Function1<? super Integer, ? extends InterfaceC333440CvT> videoProvider) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(videoProvider, "videoProvider");
        this.a = z;
        this.b = z2;
        this.c = videoProvider;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2om_res_0x7f0aba5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ol_res_0x7f0aba59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s9g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mk__res_0x7f0a54ef);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ojq);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 448));
        this.o = new SeekBar.OnSeekBarChangeListener() { // from class: X.0CvR
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                this.a.f7063m = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                float progress;
                PlayerBlock playerBlock = this.a.h;
                if (playerBlock != null) {
                    if (seekBar != null) {
                        progress = seekBar.getProgress();
                    } else {
                        progress = 0.0f;
                    }
                    playerBlock.LJJIIZ(progress);
                }
                this.a.f7063m = false;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z3) {
                if (z3) {
                    this.a.p.onPlayProgressChange(i);
                }
            }
        };
        this.p = new C333400CvP(this);
        if (galleryContext != null) {
            galleryContext.LJ.b.observe(galleryContext.LIZLLL, new C2276708pG(new ALambdaS891S0100000_7(this, 235)));
        }
    }
}
