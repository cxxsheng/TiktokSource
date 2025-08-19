package com.ss.android.ugc.aweme.search.common.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.LiveInnerWindowInfo;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchLiveTalentWindowView extends ConstraintLayout {
    public static final Integer[] e = {Integer.valueOf(R.drawable.__res_0x7f081990), Integer.valueOf(R.drawable.__res_0x7f081996), Integer.valueOf(R.drawable.__res_0x7f081995), Integer.valueOf(R.drawable.__res_0x7f081997)};
    public static final String[] f = {"#FE2C55", "#FF7629", "#35B569", "#99161823"};
    public static final String[] g = {"高", "中", "低", "暂无"};
    public static final Integer[] h = {Integer.valueOf(R.drawable.__res_0x7f081991), Integer.valueOf(R.drawable.__res_0x7f081993), Integer.valueOf(R.drawable.__res_0x7f081992), Integer.valueOf(R.drawable.__res_0x7f081994)};
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    private final DuxTextView getDescribeTV() {
        return (DuxTextView) this.a.getValue();
    }

    private final DuxTextView getLevelTV() {
        return (DuxTextView) this.d.getValue();
    }

    private final LinearLayout getScoreGroup() {
        return (LinearLayout) this.b.getValue();
    }

    private final DuxTextView getScoreTV() {
        return (DuxTextView) this.c.getValue();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.v.ecs44", "com_ss_android_ugc_aweme_search_common_view_ECSearchLiveTalentWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(LiveInnerWindowInfo liveInnerWindowInfo) {
        boolean z;
        int level;
        getDescribeTV().setText(liveInnerWindowInfo.getText());
        DuxTextView scoreTV = getScoreTV();
        String score = liveInnerWindowInfo.getScore();
        if (score == null) {
            score = "";
        }
        scoreTV.setText(score);
        int level2 = liveInnerWindowInfo.getLevel();
        int i = 0;
        if (1 <= level2 && level2 < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            level = liveInnerWindowInfo.getLevel() - 1;
        } else {
            level = 3;
        }
        DuxTextView scoreTV2 = getScoreTV();
        if (level == 3) {
            i = 8;
        }
        scoreTV2.setVisibility(i);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(f[level]);
        try {
            DuxTextView scoreTV3 = getScoreTV();
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(getContext().getAssets(), "font/DINNextLTPro-BoldItalic.ttf");
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = Typeface.DEFAULT;
            }
            scoreTV3.setTypeface(typefaceCreateFromAsset);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.v.ecs44", "birep8i", "java/lang/Exception", ProfileManager.VERSION);
        }
        getLevelTV().setText(g[level]);
        getScoreGroup().setBackgroundResource(h[level].intValue());
        getScoreTV().setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        getDescribeTV().setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        getLevelTV().setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        setBackgroundResource(e[level].intValue());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECSearchLiveTalentWindowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchLiveTalentWindowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 890));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 892));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 893));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 891));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0e39, this);
    }
}
