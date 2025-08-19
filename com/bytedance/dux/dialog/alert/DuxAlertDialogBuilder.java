package com.bytedance.dux.dialog.alert;

import X.C1C2T;
import X.InterfaceC857550Xdm;
import Y.ACListenerS531S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.base.AbstractDialogBuilder;
import com.bytedance.dux.image.IDuxImageLoadDelegate;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class DuxAlertDialogBuilder extends AbstractDialogBuilder<DuxAlertDialog> {
    public final Context LJIIIZ;
    public CharSequence LJIIJ;
    public CharSequence LJIIJJI;
    public Drawable LJIIL;
    public String LJIILIIL;
    public IDuxImageLoadDelegate LJIILJJIL;
    public InterfaceC857550Xdm LJIILL;
    public Integer LJIILLIIL;
    public Integer LJIIZILJ;
    public boolean LJIJ;
    public int LJIJI;
    public CharSequence LJIJJ;
    public DialogInterface.OnClickListener LJIJJLI;
    public ButtonStyleController.TextColorType LJIL;
    public CharSequence LJJ;
    public DialogInterface.OnClickListener LJJI;
    public ButtonStyleController.TextColorType LJJIFFI;
    public CharSequence LJJII;
    public DialogInterface.OnClickListener LJJIII;
    public ButtonStyleController.TextColorType LJJIIJ;
    public boolean LJJIIJZLJL;
    public StyleController LJJIIZ;
    public StyleController LJJIIZI;
    public boolean LJJIJ;
    public C1C2T LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public int LJJIJL;
    public Integer LJJIJLIJ;
    public boolean LJJIL;
    public Float LJJIZ;

    public final DuxAlertDialogBuilder LJIIIZ(CharSequence text, DialogInterface.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        negativeButton$default(this, text, onClickListener, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        return this;
    }

    public final DuxAlertDialogBuilder LJIIJJI(int i, DialogInterface.OnClickListener onClickListener) {
        positiveButton$default(this, i, onClickListener, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        return this;
    }

    public final DuxAlertDialogBuilder LJIILJJIL(CharSequence text, DialogInterface.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        positiveButton$default(this, text, onClickListener, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        return this;
    }

    public final DuxAlertDialogBuilder horizontalButton() {
        this.LJIJI = 0;
        return this;
    }

    public final DuxAlertDialogBuilder primaryButton() {
        this.LJIJI = 2;
        return this;
    }

    public final DuxAlertDialogBuilder verticalButton() {
        this.LJIJI = 1;
        return this;
    }

    @Override // com.bytedance.dux.dialog.base.AbstractDialogBuilder
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final DuxAlertDialog LIZ() {
        boolean z;
        Integer num;
        int iIntValue;
        int iIntValue2;
        DuxAlertDialog duxAlertDialog = new DuxAlertDialog(this.LJIIIZ, this.LJJIJ, this.LJJIL);
        LJIILLIIL(this.LJIIJ, new ALambdaS931S0100000_47(duxAlertDialog, 48));
        LJIILLIIL(this.LJIIJJI, new ALambdaS519S0200000_47(duxAlertDialog, this, 11));
        boolean z2 = true;
        if (this.LJIILIIL.length() > 0 && this.LJIILJJIL != null) {
            z = true;
        } else {
            z = false;
        }
        Drawable drawable = this.LJIIL;
        if (drawable != null || z || this.LJIILL != null) {
            ImageStyleController imageStyleController = new ImageStyleController(this.LJIIIZ, this.LJIJ ? 1 : 0);
            InterfaceC857550Xdm interfaceC857550Xdm = this.LJIILL;
            if (interfaceC857550Xdm != null) {
                Intrinsics.checkNotNull(interfaceC857550Xdm);
                imageStyleController.LJFF = interfaceC857550Xdm;
            } else if (drawable != null) {
                imageStyleController.LIZJ = drawable;
                Integer num2 = this.LJIILLIIL;
                Integer num3 = this.LJIIZILJ;
                Integer num4 = this.LJJIJLIJ;
                imageStyleController.LJII = num2;
                imageStyleController.LJI = num3;
                if (num4 != null) {
                    iIntValue2 = num4.intValue();
                } else {
                    iIntValue2 = 0;
                }
                imageStyleController.LJIIIIZZ = iIntValue2;
                imageStyleController.LJIIIZ = true;
            } else {
                String url = this.LJIILIIL;
                Intrinsics.checkNotNullParameter(url, "url");
                imageStyleController.LIZLLL = url;
                IDuxImageLoadDelegate iDuxImageLoadDelegate = this.LJIILJJIL;
                if (iDuxImageLoadDelegate != null) {
                    imageStyleController.LJ = iDuxImageLoadDelegate;
                }
                Integer num5 = this.LJIILLIIL;
                if (num5 != null && (num = this.LJIIZILJ) != null) {
                    Integer num6 = this.LJJIJLIJ;
                    imageStyleController.LJII = num5;
                    imageStyleController.LJI = num;
                    if (num6 != null) {
                        iIntValue = num6.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    imageStyleController.LJIIIIZZ = iIntValue;
                    imageStyleController.LJIIIZ = true;
                }
            }
            Float f = this.LJJIZ;
            if (f != null) {
                float fFloatValue = f.floatValue();
                if (this.LJIJ) {
                    imageStyleController.LJIIJ = fFloatValue;
                }
            }
            duxAlertDialog.setTopImageStyleController(imageStyleController);
        }
        duxAlertDialog.setAutoDismiss(this.LJJIIJZLJL);
        StyleController styleController = this.LJJIIZ;
        if (styleController != null) {
            duxAlertDialog.setBodyStyleController(styleController);
        }
        if (!this.LJI) {
            if (this.LJIJI != 2) {
                z2 = false;
            }
            this.LJI = z2;
            this.LIZJ = null;
        }
        if (this.LJJIJIIJIL) {
            this.LJI = false;
            this.LIZJ = null;
        }
        duxAlertDialog.setOnShowListener(this.LIZIZ);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialog, this.LIZ);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(duxAlertDialog, this.LIZLLL);
        StyleController buttonStyleController = this.LJJIIZI;
        if (buttonStyleController == null) {
            buttonStyleController = new ButtonStyleController(this.LJIIIZ, this.LJIJI, this.LJJIL);
        }
        duxAlertDialog.setButtonStyleController(buttonStyleController);
        if (buttonStyleController instanceof ButtonStyleController) {
            LJIILLIIL(this.LJJ, new ALambdaS519S0200000_47(buttonStyleController, this, 12));
            LJIILLIIL(this.LJIJJ, new ALambdaS519S0200000_47(buttonStyleController, this, 13));
            LJIILLIIL(this.LJJII, new ALambdaS519S0200000_47(buttonStyleController, this, 14));
            C1C2T c1c2t = this.LJJIJIIJI;
            if (c1c2t != null) {
                Intrinsics.checkNotNull(c1c2t);
                ((ButtonStyleController) buttonStyleController).LJIIIIZZ = c1c2t;
            }
        }
        return duxAlertDialog;
    }

    public final DuxAlertDialogBuilder autoDismiss(boolean z) {
        this.LJJIIJZLJL = z;
        return this;
    }

    public final DuxAlertDialogBuilder forceHideCloseIcon(boolean z) {
        this.LJJIJIIJIL = z;
        return this;
    }

    public final DuxAlertDialogBuilder message(CharSequence charSequence) {
        this.LJIIJJI = charSequence;
        return this;
    }

    public final DuxAlertDialogBuilder title(CharSequence charSequence) {
        this.LJIIJ = charSequence;
        return this;
    }

    public final void LJI(CharSequence charSequence) {
        message(charSequence);
        this.LJJIJIL = true;
    }

    public final DuxAlertDialogBuilder body(StyleController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LJJIIZ = controller;
        return this;
    }

    public final DuxAlertDialogBuilder customButton(StyleController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LJJIIZI = controller;
        return this;
    }

    public final void LJ(int i) {
        Drawable drawable = AppCompatResources.getDrawable(this.LJIIIZ, i);
        Intrinsics.checkNotNull(drawable);
        LJFF(drawable);
    }

    public final void LJFF(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.LJIIL = drawable;
        this.LJIJ = false;
    }

    public final DuxAlertDialogBuilder banner(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.LJIIL = drawable;
        this.LJIJ = true;
        return this;
    }

    public final DuxAlertDialogBuilder message(int i) {
        message(this.LJIIIZ.getString(i));
        return this;
    }

    public final DuxAlertDialogBuilder title(int i) {
        title(this.LJIIIZ.getString(i));
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxAlertDialogBuilder(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIIZ = context;
        this.LJIILIIL = "";
        this.LJJIIJZLJL = true;
        this.LJJIJL = UserPublishActiveness.INVALID_VALUE;
        super.cancelable(false);
    }

    public static void LJIILLIIL(CharSequence charSequence, Function1 function1) {
        if (!TextUtils.isEmpty(charSequence)) {
            Intrinsics.checkNotNull(charSequence);
            function1.invoke(charSequence);
        }
    }

    public final void LJIILL(InterfaceC857550Xdm loader, int i) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.LJIJ = z;
        this.LJIILL = loader;
    }

    public final DuxAlertDialogBuilder LJII(int i, DialogInterface.OnClickListener onClickListener) {
        String string = this.LJIIIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        negativeButton$default(this, string, onClickListener, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        return this;
    }

    public final DuxAlertDialogBuilder LJIIIIZZ(int i, Function2<? super DialogInterface, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String string = this.LJIIIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        negativeButton(string, listener);
        return this;
    }

    public final DuxAlertDialogBuilder LJIILIIL(int i, Function2<? super DialogInterface, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String string = this.LJIIIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        positiveButton(string, listener);
        return this;
    }

    public final DuxAlertDialogBuilder banner(String imageUrl, IDuxImageLoadDelegate imageLoadDelegate) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imageLoadDelegate, "imageLoadDelegate");
        this.LJIILIIL = imageUrl;
        this.LJIILJJIL = imageLoadDelegate;
        this.LJIJ = true;
        return this;
    }

    public final DuxAlertDialogBuilder imageSize(int i, int i2) {
        this.LJIILLIIL = Integer.valueOf(i);
        this.LJIIZILJ = Integer.valueOf(i2);
        this.LJJIJLIJ = 0;
        return this;
    }

    public final DuxAlertDialogBuilder negativeButton(CharSequence text, Function2<? super DialogInterface, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIJJ = text;
        this.LJIJJLI = new ACListenerS531S0100000_2(listener, 10);
        return this;
    }

    public final DuxAlertDialogBuilder neutralButton(CharSequence text, Function2<? super DialogInterface, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJJII = text;
        this.LJJIII = new ACListenerS531S0100000_2(listener, 11);
        return this;
    }

    public final DuxAlertDialogBuilder positiveButton(CharSequence text, Function2<? super DialogInterface, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJJ = text;
        this.LJJI = new ACListenerS531S0100000_2(listener, 12);
        return this;
    }

    public final void LJIIJ(CharSequence text, DialogInterface.OnClickListener onClickListener, ButtonStyleController.TextColorType textColorType) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LJIJJ = text;
        this.LJIJJLI = onClickListener;
        this.LJIL = textColorType;
    }

    public final DuxAlertDialogBuilder LJIIL(int i, DialogInterface.OnClickListener onClickListener, ButtonStyleController.TextColorType textColorType) {
        String string = this.LJIIIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        positiveButton(string, onClickListener, textColorType);
        return this;
    }

    public final DuxAlertDialogBuilder positiveButton(CharSequence text, DialogInterface.OnClickListener onClickListener, ButtonStyleController.TextColorType textColorType) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LJJ = text;
        this.LJJI = onClickListener;
        this.LJJIFFI = textColorType;
        return this;
    }

    public static /* synthetic */ DuxAlertDialogBuilder negativeButton$default(DuxAlertDialogBuilder duxAlertDialogBuilder, int i, DialogInterface.OnClickListener onClickListener, ButtonStyleController.TextColorType textColorType, int i2, Object obj) {
        if (obj == null) {
            duxAlertDialogBuilder.LJII(i, onClickListener);
            return duxAlertDialogBuilder;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: negativeButton");
    }

    public static /* synthetic */ DuxAlertDialogBuilder negativeButton$default(DuxAlertDialogBuilder duxAlertDialogBuilder, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, ButtonStyleController.TextColorType textColorType, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                textColorType = null;
            }
            duxAlertDialogBuilder.LJIIJ(charSequence, onClickListener, textColorType);
            return duxAlertDialogBuilder;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: negativeButton");
    }

    public static /* synthetic */ DuxAlertDialogBuilder positiveButton$default(DuxAlertDialogBuilder duxAlertDialogBuilder, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, ButtonStyleController.TextColorType textColorType, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                textColorType = null;
            }
            duxAlertDialogBuilder.positiveButton(charSequence, onClickListener, textColorType);
            return duxAlertDialogBuilder;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: positiveButton");
    }

    public static /* synthetic */ DuxAlertDialogBuilder positiveButton$default(DuxAlertDialogBuilder duxAlertDialogBuilder, int i, DialogInterface.OnClickListener onClickListener, ButtonStyleController.TextColorType textColorType, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                textColorType = null;
            }
            duxAlertDialogBuilder.LJIIL(i, onClickListener, textColorType);
            return duxAlertDialogBuilder;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: positiveButton");
    }
}
