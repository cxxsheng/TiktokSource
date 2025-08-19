package com.bytedance.dux.dialog.alert;

import X.C1111104Gc;
import X.C1456305gE;
import X.C1C2T;
import X.C1CMK;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class ButtonStyleController implements StyleController {
    public final int LIZ;
    public final boolean LIZIZ;
    public DuxButton LIZJ;
    public DuxButton LIZLLL;
    public DuxButton LJ;
    public View LJFF;
    public View LJI;
    public DuxAlertDialog LJII;
    public C1C2T LJIIIIZZ;
    public FrameLayout LJIIIZ;
    public LinearLayout LJIIJ;
    public final C1CMK LJIIJJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TextColorType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TextColorType[] $VALUES;
        public static final TextColorType Negative;
        public static final TextColorType TextReverse;
        public static final TextColorType TextReverse2;

        public static EnumEntries<TextColorType> getEntries() {
            return $ENTRIES;
        }

        public static TextColorType[] values() {
            return (TextColorType[]) $VALUES.clone();
        }

        static {
            TextColorType textColorType = new TextColorType("TextReverse", 0);
            TextReverse = textColorType;
            TextColorType textColorType2 = new TextColorType("TextReverse2", 1);
            TextReverse2 = textColorType2;
            TextColorType textColorType3 = new TextColorType("Negative", 2);
            Negative = textColorType3;
            TextColorType[] textColorTypeArr = {textColorType, textColorType2, textColorType3};
            $VALUES = textColorTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(textColorTypeArr);
        }

        public static TextColorType valueOf(String str) {
            return (TextColorType) Enum.valueOf(TextColorType.class, str);
        }

        public TextColorType(String str, int i) {
        }
    }

    public final void LIZLLL() {
        DuxAlertDialog duxAlertDialog;
        DuxAlertDialog duxAlertDialog2 = this.LJII;
        if ((duxAlertDialog2 == null || duxAlertDialog2.isAutoDismiss()) && (duxAlertDialog = this.LJII) != null) {
            duxAlertDialog.dismiss();
        }
    }

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToDialog(DuxAlertDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LJII = dialog;
    }

    public static void LIZJ(DuxButton duxButton, TextColorType textColorType) {
        int i;
        if (textColorType != null) {
            int i2 = C1456305gE.LIZ[textColorType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        i = R.color.TextReverse2;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i = R.color.TextReverse;
                }
            } else {
                i = R.color.__res_0x7f0601e7;
            }
            duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton.getContext(), i));
        }
    }

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToParent(Context context, FrameLayout parent) throws Throwable {
        int i;
        DuxButton duxButton;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        int i2 = this.LIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                i = R.layout.__res_0x7f0d0bf3;
            } else {
                i = R.layout.__res_0x7f0d0bf5;
            }
        } else {
            i = R.layout.__res_0x7f0d0bf1;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, parent, false);
        parent.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        this.LIZJ = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sl);
        this.LIZLLL = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.si);
        this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f_o_res_0x7f0a2ccb);
        this.LJ = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sj);
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f_p_res_0x7f0a2ccc);
        this.LJIIIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fhs);
        this.LJIIJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b6q);
        C1CMK c1cmk = this.LJIIJJI;
        if (c1cmk != null) {
            Float fLIZJ = c1cmk.LIZJ();
            if (fLIZJ != null) {
                float fFloatValue = fLIZJ.floatValue();
                DuxButton duxButton2 = this.LIZJ;
                if (duxButton2 != null) {
                    duxButton2.setTextSize(1, fFloatValue);
                }
                DuxButton duxButton3 = this.LIZLLL;
                if (duxButton3 != null) {
                    duxButton3.setTextSize(1, fFloatValue);
                }
                DuxButton duxButton4 = this.LJ;
                if (duxButton4 != null) {
                    duxButton4.setTextSize(1, fFloatValue);
                }
            }
            if (this.LIZ == 2 && (duxButton = this.LIZJ) != null) {
                float f = 12;
                duxButton.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                return;
            }
            return;
        }
        if (!this.LIZIZ) {
            return;
        }
        DuxButton duxButton5 = this.LIZLLL;
        if (duxButton5 != null) {
            C1111104Gc.LIZJ(duxButton5, 15.0f);
        }
        DuxButton duxButton6 = this.LIZJ;
        if (duxButton6 != null) {
            C1111104Gc.LIZJ(duxButton6, 15.0f);
        }
        DuxButton duxButton7 = this.LJ;
        if (duxButton7 == null) {
            return;
        }
        C1111104Gc.LIZJ(duxButton7, 15.0f);
    }

    public ButtonStyleController(Context context, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LJIIJJI = C1CMK.LJIIIIZZ.LIZ(z);
    }

    public final void LIZIZ(CharSequence text, DialogInterface.OnClickListener onClickListener, TextColorType textColorType) {
        Intrinsics.checkNotNullParameter(text, "text");
        DuxButton duxButton = this.LIZJ;
        if (duxButton != null) {
            duxButton.setText(text);
            LIZJ(duxButton, textColorType);
            duxButton.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(onClickListener, this, 195));
        }
    }

    public final void LIZ(CharSequence text, DialogInterface.OnClickListener onClickListener, TextColorType textColorType) {
        Intrinsics.checkNotNullParameter(text, "text");
        DuxButton duxButton = this.LJ;
        if (duxButton != null) {
            duxButton.setText(text);
            LIZJ(duxButton, textColorType);
            View view = this.LJFF;
            if (view != null) {
                view.setVisibility(0);
            }
            duxButton.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(onClickListener, this, 194));
        }
    }

    public final void setNegativeButton(CharSequence text, DialogInterface.OnClickListener onClickListener, TextColorType textColorType) {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(text, "text");
        DuxButton duxButton = this.LIZLLL;
        if (duxButton != null) {
            duxButton.setText(text);
            LIZJ(duxButton, textColorType);
            View view = this.LJI;
            if (view != null) {
                view.setVisibility(0);
            }
            if (this.LIZ == 2 && (linearLayout = this.LJIIJ) != null) {
                linearLayout.setVisibility(0);
            }
            duxButton.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(onClickListener, this, 193));
        }
    }
}
