package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike;

import X.AbstractC1359120lMZ;
import X.C1BBU;
import X.C215293197g;
import X.C2204881BBb;
import X.C2205001BBn;
import X.InterfaceC2205381BCz;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.dislike.DislikePresenter$longPressPresenter$2$1;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class C2LPPresenter extends AbstractC1359120lMZ {
    public static final int LJIILJJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final C1BBU LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public C2ActionPanel LJIIIZ;
    public InterfaceC2205381BCz LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public Observer<BreakPointUpdate> LJIILIIL;

    @Override // X.AbstractC1359120lMZ
    public final void LIZIZ() {
    }

    public final Point LIZJ() {
        return (Point) this.LJII.getValue();
    }

    public final void LIZLLL(View itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Aweme aweme = this.LIZLLL;
        if (aweme == null || this.LJFF.LJIIIIZZ()) {
            return;
        }
        itemView.getLocalVisibleRect((Rect) this.LJIIIIZZ.getValue());
        if (((Rect) this.LJIIIIZZ.getValue()).height() < LJIILJJIL) {
            return;
        }
        C2204881BBb c2204881BBb = new C2204881BBb("outer_long_press");
        C2205001BBn c2205001BBn = new C2205001BBn(aweme, (Rect) this.LJI.getValue(), LIZJ(), this.LJ, new ALambdaS571S0200000_46(itemView, this, 29));
        this.LJFF.LIZIZ().invoke(c2205001BBn.LIZIZ);
        Rect rect = c2205001BBn.LIZIZ;
        boolean z = true;
        if (LIZJ().y > rect.bottom) {
            LIZJ().y = rect.bottom - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (LIZJ().y < rect.top) {
            LIZJ().y = rect.top + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (LIZJ().x > rect.right) {
            LIZJ().x = rect.right - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (LIZJ().x < rect.left) {
            LIZJ().x = rect.left + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (aweme.getAwemeType() != 101) {
            z = false;
        }
        if (HotsoonC2ReplaceExp.LIZIZ() && aweme.isAd()) {
            String str = c2204881BBb.LIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.vya);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            InterfaceC2205381BCz interfaceC2205381BCzLJJI = this.LJIIJ;
            if (interfaceC2205381BCzLJJI == null) {
                interfaceC2205381BCzLJJI = C215293197g.LIZIZ.LJJI(this.LIZJ);
            }
            this.LJIIJ = interfaceC2205381BCzLJJI;
            interfaceC2205381BCzLJJI.setDislikeFunction(new ALambdaS571S0200000_46(aweme, this, 30));
            interfaceC2205381BCzLJJI.setEnterMethod(str);
            try {
                DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._4au_res_0x7f0ac4ca);
                if (duxTextView != null) {
                    duxTextView.setText(this.LIZJ.getResources().getString(R.string.__res_0x7f110251));
                }
                DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.dm);
                if (duxTextView2 != null) {
                    duxTextView2.setText(this.LIZJ.getResources().getString(R.string.__res_0x7f110252));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.dis1.c2l", "sadactpan", "java/lang/Exception", ProfileManager.VERSION);
            }
            interfaceC2205381BCzLJJI.LIZ(c2205001BBn.LIZ, c2205001BBn.LIZIZ, c2205001BBn.LIZJ);
            return;
        }
        C2ActionPanel c2ActionPanel = this.LJIIIZ;
        if (c2ActionPanel == null) {
            c2ActionPanel = new C2ActionPanel(this.LJFF, Boolean.valueOf(z), ((Rect) this.LJI.getValue()).width());
            this.LJIIIZ = c2ActionPanel;
        }
        c2ActionPanel.LJ(c2205001BBn, c2204881BBb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2LPPresenter(DislikePresenter$longPressPresenter$2$1 dislikeContext, final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(dislikeContext, "dislikeContext");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LJFF = dislikeContext;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(139));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(140));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(141));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 248));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 249));
        this.LJIIL = lazy;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, (View.OnTouchListener) lazy.getValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.051u
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13287051u.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13287051u viewOnLongClickListenerC13287051u, View view) throws Throwable {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13287051u.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.dis1.C2LPPresenter$1", "com_ss_android_ugc_aweme_c2page_impl_newarchitecture_dislike_C2LPPresenter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.LIZLLL(itemView);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
