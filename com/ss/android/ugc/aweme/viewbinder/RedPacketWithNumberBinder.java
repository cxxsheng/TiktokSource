package com.ss.android.ugc.aweme.viewbinder;

import X.AbstractC1141970fiK;
import X.C1141870fiA;
import X.C1142530fjE;
import android.app.Dialog;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ViewType;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RedPacketWithNumberBinder extends AbstractC1141970fiK<C1141870fiA> {
    public final CloseStyle LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class CloseStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloseStyle[] $VALUES;
        public static final CloseStyle CLOSE_ON_BOTTOM;
        public static final CloseStyle CLOSE_ON_TOP_RIGHT;

        public static EnumEntries<CloseStyle> getEntries() {
            return $ENTRIES;
        }

        public static CloseStyle[] values() {
            return (CloseStyle[]) $VALUES.clone();
        }

        static {
            CloseStyle closeStyle = new CloseStyle("CLOSE_ON_TOP_RIGHT", 0);
            CLOSE_ON_TOP_RIGHT = closeStyle;
            CloseStyle closeStyle2 = new CloseStyle("CLOSE_ON_BOTTOM", 1);
            CLOSE_ON_BOTTOM = closeStyle2;
            CloseStyle[] closeStyleArr = {closeStyle, closeStyle2};
            $VALUES = closeStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeStyleArr);
        }

        public static CloseStyle valueOf(String str) {
            return (CloseStyle) Enum.valueOf(CloseStyle.class, str);
        }

        public CloseStyle(String str, int i) {
        }
    }

    @Override // X.AbstractC1141970fiK
    public final void LJFF() {
        this.LIZ.setContentView(R.layout.__res_0x7f0d14bf);
    }

    @Override // X.AbstractC1141970fiK
    public final View LIZJ(ViewType type) {
        View viewLIZIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == C1142530fjE.LJ) {
            View viewLIZIZ2 = LIZIZ();
            if (viewLIZIZ2 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.root);
        }
        if (type == C1142530fjE.LIZLLL) {
            View viewLIZIZ3 = LIZIZ();
            if (viewLIZIZ3 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.b1);
        }
        if (type == C1142530fjE.LIZ) {
            View viewLIZIZ4 = LIZIZ();
            if (viewLIZIZ4 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.oft);
        }
        if (type == C1142530fjE.LIZJ) {
            if (this.LIZIZ == CloseStyle.CLOSE_ON_TOP_RIGHT) {
                View viewLIZIZ5 = LIZIZ();
                if (viewLIZIZ5 == null) {
                    return null;
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f3w);
            }
            View viewLIZIZ6 = LIZIZ();
            if (viewLIZIZ6 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ6, R.id.f3v);
        }
        if (type != C1142530fjE.LIZIZ || (viewLIZIZ = LIZIZ()) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.oft);
    }

    @Override // X.AbstractC1141970fiK
    public final void LIZ(C1141870fiA c1141870fiA) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        String string;
        int iLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        C1141870fiA c1141870fiA2 = c1141870fiA;
        if (c1141870fiA2 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
            if (this.LIZIZ == CloseStyle.CLOSE_ON_TOP_RIGHT) {
                View viewLIZIZ = LIZIZ();
                if (viewLIZIZ != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f3v);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                }
                ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                View viewLIZIZ2 = LIZIZ();
                if (viewLIZIZ2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.f3w);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
                }
                ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            } else {
                View viewLIZIZ3 = LIZIZ();
                if (viewLIZIZ3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.f3v);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                ImageView imageView3 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                View viewLIZIZ4 = LIZIZ();
                if (viewLIZIZ4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.f3w);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                ImageView imageView4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
            }
            View viewLIZIZ5 = LIZIZ();
            if (viewLIZIZ5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f31);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (textView != null) {
                textView.setText(c1141870fiA2.LJJIFFI());
            }
            if (TextUtils.equals(c1141870fiA2.LIZIZ(), "gold")) {
                string = this.LIZ.getContext().getString(R.string.__res_0x7f113738);
            } else {
                string = this.LIZ.getContext().getString(R.string.__res_0x7f113754);
            }
            Intrinsics.checkNotNull(string);
            if (c1141870fiA2.LIZ() <= 0) {
                iLIZ = 3800;
            } else {
                iLIZ = c1141870fiA2.LIZ();
            }
            String formatPrice = RedPacketModel.getFormatPrice(iLIZ);
            int iDip2Px = (int) UIUtils.dip2Px(this.LIZ.getContext(), 15.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) formatPrice);
            SpannableString spannableString = new SpannableString(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(iDip2Px, false), 0, string.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            View viewLIZIZ6 = LIZIZ();
            if (viewLIZIZ6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ6, R.id.f3y);
            }
            TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            if (textView2 != null) {
                textView2.setText(spannableStringBuilder);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketWithNumberBinder(Dialog dialog, CloseStyle closeStyle) {
        super(dialog);
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(closeStyle, "closeStyle");
        this.LIZIZ = closeStyle;
    }
}
