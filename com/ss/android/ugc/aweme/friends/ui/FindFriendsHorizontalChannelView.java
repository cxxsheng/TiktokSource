package com.ss.android.ugc.aweme.friends.ui;

import X.C0XNL;
import X.C19381010lJ;
import X.C19407310pY;
import X.C553640Lgl;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.friends.utils.LargeFontUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FindFriendsHorizontalChannelView extends LinearLayout {
    public final int a;
    public C19381010lJ b;
    public final boolean c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public Function1<? super String, Unit> g;

    public final int getTheme() {
        return this.a;
    }

    private final View getContainer() {
        return (View) this.d.getValue();
    }

    private final DuxImageView getIcon() {
        return (DuxImageView) this.e.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.f.getValue();
    }

    public final void setChannelClickListener(Function1<? super String, Unit> function1) {
        this.g = function1;
        View container = getContainer();
        if (container != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, container, new ALambdaS922S0100000_38(this, 494));
        }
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.FindFriendsHorizontalChannelView", "com_ss_android_ugc_aweme_friends_ui_FindFriendsHorizontalChannelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindFriendsHorizontalChannelView(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 0;
        this.c = true;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 362));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 363));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 364));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1327, this, true);
        setOrientation(1);
        setGravity(17);
    }

    public final void LIZ(C19381010lJ channel, int i) {
        float f;
        Pair pair;
        boolean zIsNightMode;
        View container;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.b = channel;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) channel.LIZ());
        lightenImageRequestBuilderLoad.intoImageView(getIcon());
        lightenImageRequestBuilderLoad.display();
        TextView title = getTitle();
        if (title != null) {
            title.setText(channel.LIZJ());
        }
        StringBuilder sb = StringBuilderCache.get();
        String strLIZJ = channel.LIZJ();
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        sb.append(strLIZJ);
        sb.append((char) 65292);
        String strLIZIZ = channel.LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        sb.append(str);
        setContentDescription(StringBuilderCache.release(sb));
        int iLIZ = (int) DuxUnitExtensionKt.LIZ(90.0f);
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        float fLIZIZ = C553640Lgl.LIZIZ(r1) - (DuxUnitExtensionKt.LIZ(16.0f) * 2);
        if (i == 3) {
            pair = new Pair(Integer.valueOf((int) (fLIZIZ / 3)), Integer.valueOf(iLIZ));
        } else {
            if (i > 0) {
                f = i;
            } else {
                f = 4.5f;
            }
            int iMax = Math.max(Math.min((int) (fLIZIZ / f), (int) (iLIZ * 1.2f)), iLIZ);
            pair = new Pair(Integer.valueOf(iMax), Integer.valueOf(iMax));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.MarginLayoutParams(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue()));
        if (((Boolean) LargeFontUtils.LIZ.getValue()).booleanValue() && this.c) {
            DuxImageView icon = getIcon();
            if (icon != null && (layoutParams2 = icon.getLayoutParams()) != null) {
                layoutParams2.height = C19407310pY.LIZ(layoutParams2.height);
                layoutParams2.width = C19407310pY.LIZ(layoutParams2.width);
            }
            if (LargeFontUtils.LIZ() >= 1.3f && (container = getContainer()) != null && (layoutParams = container.getLayoutParams()) != null) {
                layoutParams.height = (int) (layoutParams.height * LargeFontUtils.LIZ());
            }
        }
        int i2 = this.a;
        if (i2 == 0) {
            zIsNightMode = TiktokSkinHelper.isNightMode();
        } else if (i2 == 2) {
            zIsNightMode = true;
        } else {
            zIsNightMode = false;
        }
        if (zIsNightMode) {
            TextView title2 = getTitle();
            if (title2 != null) {
                title2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(getContext(), R.color.TextPrimary));
            }
            View container2 = getContainer();
            if (container2 != null) {
                container2.setBackgroundResource(R.drawable.__res_0x7f0820e2);
                return;
            }
            return;
        }
        TextView title3 = getTitle();
        if (title3 != null) {
            title3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(getContext(), R.color.TextPrimary));
        }
        View container3 = getContainer();
        if (container3 == null) {
            return;
        }
        container3.setBackgroundResource(R.drawable.__res_0x7f0820db);
    }
}
