package com.ss.android.ugc.aweme.fund.redpacket.model;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class CommonInfo implements Serializable {

    @SerializedName("font_size")
    public final float fontSize;

    @SerializedName("height")
    public final int height;

    @SerializedName("relative_position")
    public final List<Integer> relativePosition;

    @SerializedName("width")
    public final int width;

    @SerializedName("font")
    public final String font = "PingFang SC";

    @SerializedName("font_weight")
    public final int fontWeight = 400;

    @SerializedName("font_color")
    public final String fontColor = "";

    public final String getFont() {
        return this.font;
    }

    /* renamed from: getFontColor, reason: collision with other method in class */
    public final String m851getFontColor() {
        return this.fontColor;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final int getFontWeight() {
        return this.fontWeight;
    }

    public final int getHeight() {
        return this.height;
    }

    public final List<Integer> getRelativePosition() {
        return this.relativePosition;
    }

    public final int getWidth() {
        return this.width;
    }

    public int getFontColor() {
        String str = this.fontColor;
        if (StringsKt__StringsKt.isBlank(str)) {
            str = "#424242";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
    }

    public final int getLeftMargin() {
        List<Integer> list = this.relativePosition;
        int iAbs = 0;
        if (list != null && list.size() >= 3) {
            iAbs = Math.abs(list.get(0).intValue());
        }
        return UnitUtils.dp2px(iAbs);
    }

    public final int getRightMargin() {
        List<Integer> list = this.relativePosition;
        int iAbs = 0;
        if (list != null && list.size() >= 3) {
            iAbs = Math.abs(list.get(2).intValue());
        }
        return UnitUtils.dp2px(iAbs);
    }

    public final int getTopMargin() {
        List<Integer> list = this.relativePosition;
        int iAbs = 0;
        if (list != null && list.size() >= 3) {
            iAbs = Math.abs(list.get(1).intValue());
        }
        return UnitUtils.dp2px(iAbs);
    }

    public final void setFontWeight(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        int i = this.fontWeight;
        if (i != 500) {
            if (i == 700) {
                ViewExtensionFunctionsKt.setBold(textView, true, true);
                return;
            }
            return;
        }
        textView.getPaint().setFakeBoldText(true);
    }

    public final void setFont(Context context, final TextView textView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (StringsKt__StringsKt.isBlank(this.font)) {
            return;
        }
        DuxFontHelper.INSTANCE.getFont(context, this.font, new DuxFontHelper.Callback() { // from class: X.0QMr
            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onFailed(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onSuccess(final Typeface result) {
                Intrinsics.checkNotNullParameter(result, "result");
                final TextView textView2 = textView;
                if (textView2 != null) {
                    TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.0QMq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            textView2.setTypeface(result);
                        }
                    });
                }
            }
        }, "dux_typeface", 6000L);
    }
}
