package com.ss.android.ugc.aweme.c2page.impl.dislike;

import X.AbstractC1359120lMZ;
import X.C215293197g;
import X.C2204871BBa;
import X.C2204991BBm;
import X.InterfaceC2205051BBs;
import X.InterfaceC2205381BCz;
import Y.ATListenerS459S0200000_46;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard$onHolderCreated$presenter$1;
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
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class LPPresenter extends AbstractC1359120lMZ {
    public static final int LJIILL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final InterfaceC2205051BBs LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public ActionPanel LJIIIZ;
    public InterfaceC2205381BCz LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final GestureDetector LJIILIIL;
    public Observer<BreakPointUpdate> LJIILJJIL;

    @Override // X.AbstractC1359120lMZ
    public final void LIZIZ() {
    }

    public final void LIZJ(View itemView) {
        boolean z;
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Aweme aweme = this.LIZLLL;
        if (aweme == null) {
            return;
        }
        itemView.getLocalVisibleRect((Rect) this.LJIIIIZZ.getValue());
        if (((Rect) this.LJIIIIZZ.getValue()).height() < LJIILL) {
            return;
        }
        C2204871BBa c2204871BBa = new C2204871BBa("outer_long_press");
        C2204991BBm c2204991BBm = new C2204991BBm(aweme, (Rect) this.LJI.getValue(), (Point) this.LJII.getValue(), this.LJ, new ALambdaS571S0200000_46(itemView, this, 26));
        this.LJFF.LIZIZ().invoke(c2204991BBm.LIZIZ);
        if (aweme.getAwemeType() == 101) {
            z = true;
        } else {
            z = false;
        }
        if (HotsoonC2ReplaceExp.LIZIZ() && aweme.isAd()) {
            String str = c2204871BBa.LIZ;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.cxd) == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.cxe)) != null) {
                viewStub.inflate();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.vya).setVisibility(8);
            InterfaceC2205381BCz interfaceC2205381BCzLJJI = this.LJIIJ;
            if (interfaceC2205381BCzLJJI == null) {
                interfaceC2205381BCzLJJI = C215293197g.LIZIZ.LJJI(this.LIZJ);
            }
            this.LJIIJ = interfaceC2205381BCzLJJI;
            interfaceC2205381BCzLJJI.setDislikeFunction(new ALambdaS571S0200000_46(aweme, this, 27));
            interfaceC2205381BCzLJJI.setEnterMethod(str);
            try {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._4au_res_0x7f0ac4ca)).setText(this.LIZJ.getResources().getString(R.string.__res_0x7f110251));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.dm)).setText(this.LIZJ.getResources().getString(R.string.__res_0x7f110252));
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.dis1.lpp7", "sadactpan", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            }
            interfaceC2205381BCzLJJI.LIZ(c2204991BBm.LIZ, c2204991BBm.LIZIZ, c2204991BBm.LIZJ);
            return;
        }
        ActionPanel actionPanel = this.LJIIIZ;
        if (actionPanel == null) {
            actionPanel = new ActionPanel(this.LJFF, Boolean.valueOf(z), ((Rect) this.LJI.getValue()).width());
            this.LJIIIZ = actionPanel;
        }
        actionPanel.LIZIZ(c2204991BBm, c2204871BBa);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPPresenter(C2RecBaseCard$onHolderCreated$presenter$1 dislikeContext, final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(dislikeContext, "dislikeContext");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LJFF = dislikeContext;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(114));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(115));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(116));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 176));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 71));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS459S0200000_46(itemView, this, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.051s
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13285051s.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13285051s viewOnLongClickListenerC13285051s, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13285051s.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.dis1.LPPresenter$2", "com_ss_android_ugc_aweme_c2page_impl_dislike_LPPresenter$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.LIZJ(itemView);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        this.LJIILIIL = new GestureDetector(itemView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1BCw
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLongPress(e);
                this.a.LIZ.performLongClick();
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZ.performClick();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                ((Point) this.a.LJII.getValue()).x = NullableExtensionsKt.atLeastZeroInt(Integer.valueOf((int) event.getRawX()));
                ((Point) this.a.LJII.getValue()).y = NullableExtensionsKt.atLeastZeroInt(Integer.valueOf((int) event.getRawY()));
                return true;
            }
        });
    }
}
