package com.ss.android.ugc.aweme.friends.ui;

import X.C0XNL;
import X.C19381010lJ;
import X.C19407310pY;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.friends.utils.LargeFontUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FindFriendsChannelView extends FrameLayout {
    public final int a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public C19381010lJ i;

    public final int getTheme() {
        return this.a;
    }

    private final DuxImageView getArrowView() {
        return (DuxImageView) this.h.getValue();
    }

    private final View getBottomDivider() {
        return (View) this.g.getValue();
    }

    private final ConstraintLayout getContainer() {
        return (ConstraintLayout) this.b.getValue();
    }

    private final ImageView getIcon() {
        return (ImageView) this.d.getValue();
    }

    private final TextView getSubTitle() {
        return (TextView) this.f.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.e.getValue();
    }

    private final View getTopDivider() {
        return (View) this.c.getValue();
    }

    public final void setChannelClickListener(Function1<? super String, Unit> function1) {
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS511S0200000_38((Function1) function1, (Function1<? super String, Unit>) this, (FindFriendsChannelView) 70));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.FindFriendsChannelView", "com_ss_android_ugc_aweme_friends_ui_FindFriendsChannelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindFriendsChannelView(Context context, int i) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1173, this, true);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        setBackgroundResource(typedValue.resourceId);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 357));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 361));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 358));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 360));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 359));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 356));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 355));
    }

    public final void LIZ(C19381010lJ channel, boolean z) {
        ConstraintLayout container;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.i = channel;
        View topDivider = getTopDivider();
        if (topDivider != null) {
            ViewExtentionKt.LIZIZ(topDivider, true);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) channel.LIZ());
        lightenImageRequestBuilderLoad.intoImageView(getIcon());
        lightenImageRequestBuilderLoad.display();
        TextView title = getTitle();
        if (title != null) {
            title.setText(channel.LIZJ());
        }
        TextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(channel.LIZIZ());
        }
        View bottomDivider = getBottomDivider();
        if (bottomDivider != null) {
            ViewExtentionKt.LIZIZ(bottomDivider, z);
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
        if (((Boolean) LargeFontUtils.LIZ.getValue()).booleanValue()) {
            ImageView icon = getIcon();
            if (icon != null && (layoutParams2 = icon.getLayoutParams()) != null) {
                layoutParams2.height = C19407310pY.LIZ(layoutParams2.height);
                layoutParams2.width = C19407310pY.LIZ(layoutParams2.width);
            }
            if (LargeFontUtils.LIZ() == FontMode.LargeFont130.getFontScale() && (container = getContainer()) != null && (layoutParams = container.getLayoutParams()) != null) {
                layoutParams.height = (int) (layoutParams.height * LargeFontUtils.LIZ());
            }
        }
        if (this.a == 2 && getContext() != null) {
            TextView title2 = getTitle();
            if (title2 != null) {
                title2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(getContext(), R.color.__res_0x7f060c0a));
            }
            TextView subTitle2 = getSubTitle();
            if (subTitle2 != null) {
                subTitle2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(getContext(), R.color.__res_0x7f060c09));
            }
            DuxImageView arrowView = getArrowView();
            if (arrowView != null) {
                arrowView.setImageResource(R.drawable.__res_0x7f08209f);
            }
            View topDivider2 = getTopDivider();
            if (topDivider2 != null) {
                topDivider2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(getContext(), R.color.__res_0x7f060c08));
            }
            View bottomDivider2 = getBottomDivider();
            if (bottomDivider2 != null) {
                bottomDivider2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(getContext(), R.color.__res_0x7f060c08));
            }
        }
    }
}
