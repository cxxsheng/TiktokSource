package com.ss.android.ugc.aweme.profile.edit;

import X.C0XNL;
import android.content.Context;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileEditItemView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public View getView() {
        return this;
    }

    public TextView getTvwRight() {
        return getTvContent();
    }

    private final ImageView getArrowView() {
        return (ImageView) this.d.getValue();
    }

    private final DuxBadgeView getVBadge() {
        return (DuxBadgeView) this.c.getValue();
    }

    public final void LIZ() {
        DuxBadgeView vBadge = getVBadge();
        if (vBadge != null) {
            vBadge.setVisibility(8);
        }
    }

    public final void LIZIZ() {
        DuxBadgeView vBadge = getVBadge();
        if (vBadge != null) {
            vBadge.setVisibility(0);
        }
    }

    public CharSequence getTextRight() {
        CharSequence text = getTvContent().getText();
        if (text == null) {
            return "";
        }
        return text;
    }

    public final TextView getTvContent() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView getTvTitle() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void setContentMaxLines(int i) {
        getTvContent().setMaxLines(i);
    }

    public void setHintText(CharSequence charSequence) {
        getTvContent().setHint(charSequence);
    }

    public void setLeftText(CharSequence charSequence) {
        getTvTitle().setText(charSequence);
    }

    public final void setHintText(String str) {
        TextView tvContent = getTvContent();
        if (str == null) {
            str = "";
        }
        tvContent.setHint(str);
    }

    public void setOnClick(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ViewExtensionFunctionsKt.onDebounceClick(900L, this, new ALambdaS903S0100000_19(listener, 557));
    }

    public void setRightText(CharSequence charSequence) {
        boolean z;
        getTvContent().setText(charSequence);
        TextPaint paint = getTvContent().getPaint();
        if (charSequence != null && charSequence.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        paint.setFakeBoldText(!z);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.ProfileEditItemView", "com_ss_android_ugc_aweme_profile_edit_ProfileEditItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileEditItemView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 538));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 537));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 539));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 536));
        View.inflate(context, R.layout.__res_0x7f0d2a72, this);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.107v
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                CharSequence text = this.a.getTvContent().getText();
                CharSequence hint = this.a.getTvContent().getHint();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) this.a.getTvTitle().getText());
                sb.append(", ");
                if (text == null || text.length() == 0) {
                    text = hint;
                }
                sb.append((Object) text);
                this.a.setContentDescription(StringBuilderCache.release(sb));
            }
        });
        TextView tvTitle = getTvTitle();
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.getClass();
        tvTitle.setTextSize(0, ProfileLargeFontModeUtil.LJIIL(16));
        getTvContent().setTextSize(0, ProfileLargeFontModeUtil.LJIIL(16));
        profileLargeFontModeUtil.LIZLLL(20, getArrowView());
    }
}
