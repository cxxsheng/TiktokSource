package com.ss.android.ugc.aweme.applet.publish;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AppletPublishToast {
    public final Toast LIZ;
    public final View LIZIZ;
    public final ImageView LIZJ;
    public final DmtTextView LIZLLL;
    public final DmtTextView LJ;

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(this.LIZ);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class STYLE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ STYLE[] $VALUES;
        public static final STYLE ICON_TITLE_TOAST;
        public static final STYLE NORMAL_TOAST;

        public static EnumEntries<STYLE> getEntries() {
            return $ENTRIES;
        }

        public static STYLE[] values() {
            return (STYLE[]) $VALUES.clone();
        }

        static {
            STYLE style = new STYLE("ICON_TITLE_TOAST", 0);
            ICON_TITLE_TOAST = style;
            STYLE style2 = new STYLE("NORMAL_TOAST", 1);
            NORMAL_TOAST = style2;
            STYLE[] styleArr = {style, style2};
            $VALUES = styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
        }

        public static STYLE valueOf(String str) {
            return (STYLE) Enum.valueOf(STYLE.class, str);
        }

        public STYLE(String str, int i) {
        }
    }

    public AppletPublishToast(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new Toast(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0266, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZIZ = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r__res_0x7f0aae51);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r__res_0x7f0aae57);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sr_res_0x7f0aae6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
