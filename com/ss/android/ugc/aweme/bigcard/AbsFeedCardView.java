package com.ss.android.ugc.aweme.bigcard;

import X.C0XNL;
import X.C1163980gHp;
import X.C1259904pe;
import X.C192315105m;
import X.InterfaceC19352610gj;
import X.InterfaceC19364210ib;
import X.InterfaceC19365510io;
import X.InterfaceC19378810kx;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.utils.DuxAccessibilityUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public abstract class AbsFeedCardView extends FrameLayout implements InterfaceC19365510io {
    public final InterfaceC19352610gj a;
    public InterfaceC19364210ib b;
    public C1163980gHp c;

    public abstract void LJIIL();

    public abstract void LJIILIIL();

    public abstract void LJIILJJIL();

    public abstract void LJIILL();

    public abstract boolean LJIILLIIL();

    public abstract View getMCardView();

    public abstract ImageView getMCloseBtn();

    public abstract String getMEnterFrom();

    public abstract View getMNegativeBtn();

    public abstract View getMPositiveBtn();

    public abstract String getMTag();

    public final C1163980gHp getCardContext() {
        return this.c;
    }

    public final InterfaceC19352610gj getMHelper() {
        return this.a;
    }

    public final InterfaceC19364210ib getMUIParam() {
        return this.b;
    }

    public InterfaceC19364210ib LJIIIIZZ() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new UIParam(context, this.a);
    }

    public void LJIIJJI() {
        C1259904pe.LIZ(getMNegativeBtn(), new ALambdaS922S0100000_38(this, 75));
        DuxAccessibilityUtil.INSTANCE.setButtonAccessibilityDelegate(this, "");
    }

    public final void LJII() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        InterfaceC19364210ib interfaceC19364210ibLJIIIIZZ = LJIIIIZZ();
        this.b = interfaceC19364210ibLJIIIIZZ;
        View mCardView = getMCardView();
        ViewGroup.LayoutParams layoutParams = mCardView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = interfaceC19364210ibLJIIIIZZ.LIZ();
        }
        mCardView.getLayoutParams().height = interfaceC19364210ibLJIIIIZZ.getCardHeight();
        mCardView.getLayoutParams().width = interfaceC19364210ibLJIIIIZZ.getCardWidth();
        mCardView.requestLayout();
    }

    public void LJIIIZ() {
        LJIIJ();
        LJIIL();
        LJIIJJI();
        ImageView mCloseBtn = getMCloseBtn();
        if (mCloseBtn != null) {
            InterfaceC19378810kx relationUtils = RelationService.INSTANCE.getRelationUtils();
            Context context = mCloseBtn.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawableLIZIZ = relationUtils.LIZIZ(R.drawable.__res_0x7f082ecd, R.color.__res_0x7f060095, context);
            if (drawableLIZIZ != null) {
                mCloseBtn.setImageDrawable(drawableLIZIZ);
            }
            C1259904pe.LIZ(mCloseBtn, new ALambdaS922S0100000_38(this, 74));
            DuxAccessibilityUtil.INSTANCE.setButtonAccessibilityDelegate(mCloseBtn, "关闭");
        }
    }

    public void LJIIJ() {
        CardView cardView;
        View mCardView = getMCardView();
        if ((mCardView instanceof CardView) && (cardView = (CardView) mCardView) != null) {
            cardView.setCardElevation(0.0f);
        }
        C1259904pe.LIZ(mCardView, new ALambdaS922S0100000_38(this, 73));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(mCardView, new View.OnLongClickListener() { // from class: X.051V
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051V.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051V c051v, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051v.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.AbsFeedCardView$initCardView$1$2", "com_ss_android_ugc_aweme_bigcard_AbsFeedCardView$initCardView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Boolean boolValueOf = Boolean.valueOf(c051v.a.LJIILLIIL());
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    public final void setCardContext(C1163980gHp c1163980gHp) {
        this.c = c1163980gHp;
    }

    public final void setMUIParam(InterfaceC19364210ib interfaceC19364210ib) {
        this.b = interfaceC19364210ib;
    }

    @Override // X.InterfaceC19365510io
    public void setContext(C1163980gHp context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
    }

    @Override // X.InterfaceC19365510io
    public void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C192315105m.LIZLLL("onConfigurationChange");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.10iZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII();
            }
        });
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.AbsFeedCardView", "com_ss_android_ugc_aweme_bigcard_AbsFeedCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsFeedCardView(Context context, InterfaceC19352610gj mHelper) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mHelper, "mHelper");
        this.a = mHelper;
        setImportantForAccessibility(2);
    }
}
