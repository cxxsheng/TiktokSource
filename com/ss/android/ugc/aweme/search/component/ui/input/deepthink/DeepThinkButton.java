package com.ss.android.ugc.aweme.search.component.ui.input.deepthink;

import X.C08RM;
import X.C09AJ;
import X.C0XNL;
import X.C1111104Gc;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiViewUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DeepThinkButton extends FrameLayout {
    public final Lazy a;
    public final LinearLayout b;
    public final TextView c;
    public final SmartImageView d;
    public final ImageView e;

    public final ImageView getDeepThinkArrow() {
        return this.e;
    }

    public final SmartImageView getDeepThinkIv() {
        return this.d;
    }

    public final TextView getDeepThinkTitle() {
        return this.c;
    }

    public final LinearLayout getRoot() {
        return this.b;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ButtonStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ButtonStyle[] $VALUES;
        public static final ButtonStyle SELECTED_STYLE;
        public static final ButtonStyle UNSELECTED_STYLE;

        public static EnumEntries<ButtonStyle> getEntries() {
            return $ENTRIES;
        }

        public static ButtonStyle[] values() {
            return (ButtonStyle[]) $VALUES.clone();
        }

        static {
            ButtonStyle buttonStyle = new ButtonStyle("SELECTED_STYLE", 0);
            SELECTED_STYLE = buttonStyle;
            ButtonStyle buttonStyle2 = new ButtonStyle("UNSELECTED_STYLE", 1);
            UNSELECTED_STYLE = buttonStyle2;
            ButtonStyle[] buttonStyleArr = {buttonStyle, buttonStyle2};
            $VALUES = buttonStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(buttonStyleArr);
        }

        public static ButtonStyle valueOf(String str) {
            return (ButtonStyle) Enum.valueOf(ButtonStyle.class, str);
        }

        public ButtonStyle(String str, int i) {
        }
    }

    private final Boolean getDeepThinkBtnNewStyle() {
        return (Boolean) this.a.getValue();
    }

    public final void LIZ() {
        if (!C08RM.LIZ() && !C08RM.LIZIZ()) {
            Lazy lazy = SearchAiViewUtils.LIZ;
            SearchAiViewUtils.LIZJ(this.c);
        }
        C1111104Gc.LIZ(16, 16, this.d);
        C1111104Gc.LIZ(12, 12, this.e);
    }

    public final void setTitle(String str) {
        this.c.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.deepthink.DeepThinkButton", "com_ss_android_ugc_aweme_search_component_ui_input_deepthink_DeepThinkButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIconUrl(String str) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
        lightenImageRequestBuilderLoad.callerId("SearchAiDeepThinkModule");
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.into(this.d);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0WnE
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchAiDeepThinkModule image load failed: ");
                sb.append(uri);
                String strRelease = StringBuilderCache.release(sb);
                if (strRelease == null) {
                    strRelease = "";
                }
                C1181120gjT.LIZJ("SearchAiLog", strRelease, th);
            }
        });
    }

    public final void setStyle(ButtonStyle buttonStyle) {
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        int i = C09AJ.LIZ[buttonStyle.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
                if (Intrinsics.areEqual(getDeepThinkBtnNewStyle(), Boolean.TRUE)) {
                    this.b.setBackgroundResource(R.drawable.__res_0x7f085364);
                    return;
                } else {
                    this.b.setBackgroundResource(R.drawable.__res_0x7f085363);
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0617eb));
        if (Intrinsics.areEqual(getDeepThinkBtnNewStyle(), Boolean.TRUE)) {
            this.b.setBackgroundResource(R.drawable.__res_0x7f085362);
        } else {
            this.b.setBackgroundResource(R.drawable.__res_0x7f085361);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepThinkButton(Context context, AttributeSet attributeSet) throws Throwable {
        int i;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(699));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2eee, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ftg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fti);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ftc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = imageView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040c32, R.attr.__res_0x7f040c41});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getBoolean(1, true)) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        smartImageView.setVisibility(typedArrayObtainStyledAttributes.getBoolean(2, true) ? 0 : 8);
        String string = typedArrayObtainStyledAttributes.getString(0);
        if (string != null) {
            textView.setText(string);
        }
        typedArrayObtainStyledAttributes.recycle();
        setStyle(ButtonStyle.SELECTED_STYLE);
    }
}
