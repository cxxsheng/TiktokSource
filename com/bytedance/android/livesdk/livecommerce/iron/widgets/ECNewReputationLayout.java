package com.bytedance.android.livesdk.livecommerce.iron.widgets;

import X.C0OIM;
import X.C0OIQ;
import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECNewReputationLayout extends LinearLayout {
    public static final Integer[] e = {Integer.valueOf(R.drawable.__res_0x7f0818af), Integer.valueOf(R.drawable.__res_0x7f0818bb), Integer.valueOf(R.drawable.__res_0x7f0818ba), Integer.valueOf(R.drawable.__res_0x7f0818bc)};
    public static final Integer[] f = {Integer.valueOf(R.color.__res_0x7f060aac), Integer.valueOf(R.color.__res_0x7f060a63), Integer.valueOf(R.color.__res_0x7f060a32), Integer.valueOf(R.color.__res_0x7f06196d)};
    public static final Integer[] g = {Integer.valueOf(R.string.__res_0x7f11273e), Integer.valueOf(R.string.__res_0x7f112740), Integer.valueOf(R.string.__res_0x7f11273f), Integer.valueOf(R.string.__res_0x7f112741)};
    public static final Integer[] h = {Integer.valueOf(R.drawable.__res_0x7f080a4e), Integer.valueOf(R.drawable.__res_0x7f080a50), Integer.valueOf(R.drawable.__res_0x7f080a4f), Integer.valueOf(R.drawable.__res_0x7f080a51)};
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    private final TextView getDescribeTV() {
        return (TextView) this.a.getValue();
    }

    private final TextView getLevelTV() {
        return (TextView) this.d.getValue();
    }

    private final LinearLayout getScoreGroup() {
        return (LinearLayout) this.b.getValue();
    }

    private final TextView getScoreTV() {
        return (TextView) this.c.getValue();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ir.wid.ECNewReputationLayout", "com_bytedance_android_livesdk_livecommerce_iron_widgets_ECNewReputationLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setReputationInfo(C0OIQ c0oiq) throws Resources.NotFoundException {
        boolean z;
        int i;
        if (c0oiq != null) {
            StringBuilder sb = new StringBuilder();
            getDescribeTV().setText(c0oiq.LIZ);
            sb.append(c0oiq.LIZ);
            int i2 = 0;
            String str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(c0oiq.LIZIZ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            getScoreTV().setText(str);
            int i3 = c0oiq.LIZJ;
            if (1 <= i3 && i3 < 4) {
                z = true;
            } else {
                z = false;
            }
            if (z && c0oiq.LIZIZ > 0.0d) {
                i = i3 - 1;
            } else {
                i = 3;
            }
            TextView scoreTV = getScoreTV();
            if (i == 3) {
                i2 = 8;
            } else {
                sb.append(str);
            }
            scoreTV.setVisibility(i2);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iColor = PluginResourcesKt.color(context, f[i].intValue());
            ECFontHelper eCFontHelper = ECFontHelper.LIZ;
            Typeface typefaceLIZIZ = ECFontHelper.LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, true);
            if (typefaceLIZIZ != null) {
                getScoreTV().setTypeface(typefaceLIZIZ);
            }
            String string = getResources().getString(g[i].intValue());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            sb.append(string);
            getLevelTV().setText(string);
            getScoreGroup().setBackgroundResource(h[i].intValue());
            getScoreTV().setTextColor(iColor);
            getDescribeTV().setTextColor(iColor);
            getLevelTV().setTextColor(iColor);
            setBackgroundResource(e[i].intValue());
            setContentDescription(sb.toString());
            new C0OIM().LJII();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECNewReputationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 125));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, NitaOptAB.OPEN_ALL));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 128));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 126));
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0c62, this, true);
    }
}
