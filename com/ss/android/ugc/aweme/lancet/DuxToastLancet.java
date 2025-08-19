package com.ss.android.ugc.aweme.lancet;

import X.C1920870zyc;
import X.C1EI8;
import X.C2337151GTu;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.android.ug.expore.LowMauUserOptServiceImpl;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastShape;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.experiment.ToastOptConfigAb;
import me.ele.lancet.base.Origin;

/* loaded from: classes46.dex */
public class DuxToastLancet {
    public static int getToastStyle(boolean z) {
        return z ? 1 : 0;
    }

    public final IDuxToastOperation makeShowCustomToast(Activity activity, DuxToastContent duxToastContent, DuxToastShape duxToastShape, DuxToastLocation duxToastLocation, int i, boolean z, boolean z2, boolean z3) {
        String str;
        boolean z4;
        if (duxToastContent instanceof DuxToastContent.DuxToastTextContent) {
            str = ((DuxToastContent.DuxToastTextContent) duxToastContent).LIZ;
        } else if (duxToastContent instanceof DuxToastContent.DuxToastTextAndTopImageContent) {
            str = ((DuxToastContent.DuxToastTextAndTopImageContent) duxToastContent).LIZ;
        } else if (duxToastContent instanceof DuxToastContent.DuxToastTextAndLeftImageContent) {
            str = ((DuxToastContent.DuxToastTextAndLeftImageContent) duxToastContent).LIZ;
        } else if (duxToastContent instanceof DuxToastContent.DuxToastTextAndTopLeftImageContent) {
            str = ((DuxToastContent.DuxToastTextAndTopLeftImageContent) duxToastContent).LIZ;
        } else {
            str = "";
        }
        C2337151GTu.LIZIZ(i, "custom", str);
        if (!(duxToastContent instanceof DuxToastContent.DuxToastTextAndTopLeftImageContent) && !(duxToastContent instanceof DuxToastContent.DuxToastTextAndTopImageContent)) {
            z4 = false;
        } else {
            z4 = true;
        }
        C1920870zyc c1920870zycLIZ = ToastOptConfigAb.LIZ(duxToastLocation.getGravity(), activity, z4);
        if (duxToastLocation.getGravity() == 17 && c1920870zycLIZ.LIZIZ) {
            return C1EI8.LIZJ(activity, duxToastContent, duxToastShape, i, z, z2, z3);
        }
        LowMauUserOptServiceImpl.LJIIIIZZ().LIZLLL(getToastStyle(z4), duxToastLocation.getGravity(), i, str, c1920870zycLIZ.LIZ);
        return (IDuxToastOperation) Origin.call();
    }

    public final IDuxToastOperation makeShowSystemToast(Context context, CharSequence charSequence, Drawable drawable, Drawable drawable2, int i, boolean z, DuxToastLocation duxToastLocation, boolean z2) {
        boolean z3;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (charSequence != null) {
            C2337151GTu.LIZIZ(i, "system", charSequence);
        }
        if (drawable != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1920870zyc c1920870zycLIZ = ToastOptConfigAb.LIZ(duxToastLocation.getGravity(), currentActivity, z3);
        if (c1920870zycLIZ.LIZIZ) {
            if (currentActivity != null) {
                return C1EI8.LIZLLL(currentActivity, charSequence, drawable, drawable2, i, Boolean.valueOf(z));
            }
        } else if (currentActivity != null) {
            LowMauUserOptServiceImpl.LJIIIIZZ().LIZLLL(getToastStyle(z3), duxToastLocation.getGravity(), i, charSequence, c1920870zycLIZ.LIZ);
        }
        return (IDuxToastOperation) Origin.call();
    }

    public static void showSystemToast(Context context, int i, Drawable drawable, int i2, CharSequence charSequence, int i3, Drawable drawable2, int i4, int i5, int i6, int i7, int i8) {
        CharSequence string;
        boolean z;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (i2 != 0) {
            string = context.getText(i2).toString();
        } else {
            string = charSequence;
        }
        if (string != null) {
            C2337151GTu.LIZIZ(i8, "system", string);
        }
        if (i == 0 && drawable == null) {
            z = false;
        } else {
            z = true;
        }
        C1920870zyc c1920870zycLIZ = ToastOptConfigAb.LIZ(i4, currentActivity, z);
        if (c1920870zycLIZ.LIZIZ) {
            if (currentActivity != null) {
                C1EI8.LIZ(currentActivity, i, drawable, i2, charSequence, i3, drawable2, i8);
                return;
            }
        } else if (currentActivity != null) {
            LowMauUserOptServiceImpl.LJIIIIZZ().LIZLLL(getToastStyle(z), i4, i8, string, c1920870zycLIZ.LIZ);
        }
        Origin.callVoid();
    }
}
