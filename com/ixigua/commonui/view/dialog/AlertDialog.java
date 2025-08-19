package com.ixigua.commonui.view.dialog;

import X.C0WVB;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes14.dex */
public class AlertDialog extends SSDialog implements DialogInterface {
    public C0WVB mAlert;

    public static int resolveDialogTheme(Context context, int i) {
        return R.style.__res_0x7f120308;
    }

    public ListView getListView() {
        this.mAlert.getClass();
        return null;
    }

    public AlertDialog(Context context) {
        this(context, 0);
    }

    public void setCustomTitle(View view) {
        this.mAlert.LJJIII = view;
    }

    public void setInverseBackgroundForced(boolean z) {
        this.mAlert.getClass();
    }

    public void setMessage(CharSequence charSequence) {
        C0WVB c0wvb = this.mAlert;
        c0wvb.LJ = charSequence;
        TextView textView = c0wvb.LJJII;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C0WVB c0wvb = this.mAlert;
        c0wvb.LIZLLL = charSequence;
        TextView textView = c0wvb.LJJIFFI;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setView(View view) {
        C0WVB c0wvb = this.mAlert;
        c0wvb.LJFF = view;
        c0wvb.LJI = 0;
        c0wvb.LJIIJJI = false;
    }

    public Button getButton(int i) {
        C0WVB c0wvb = this.mAlert;
        if (i != -3) {
            if (i != -2) {
                if (i != -1) {
                    c0wvb.getClass();
                    return null;
                }
                return c0wvb.LJIIL;
            }
            return c0wvb.LJIILL;
        }
        return c0wvb.LJIJ;
    }

    public void setIcon(Drawable drawable) {
        C0WVB c0wvb = this.mAlert;
        c0wvb.LJJ = drawable;
        c0wvb.LJIL = 0;
        ImageView imageView = c0wvb.LJJI;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIcon(int i) {
        C0WVB c0wvb = this.mAlert;
        c0wvb.LJJ = null;
        c0wvb.LJIL = i;
        ImageView imageView = c0wvb.LJJI;
        if (imageView != null) {
            if (i != 0) {
                imageView.setImageResource(i);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIconAttribute(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        C0WVB c0wvb = this.mAlert;
        int i2 = typedValue.resourceId;
        c0wvb.LJJ = null;
        c0wvb.LJIL = i2;
        ImageView imageView = c0wvb.LJJI;
        if (imageView != null) {
            if (i2 != 0) {
                imageView.setImageResource(i2);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0137 A[PHI: r10
      0x0137: PHI (r10v2 android.view.View) = (r10v1 android.view.View), (r10v8 android.view.View) binds: [B:37:0x0123, B:41:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ae A[PHI: r8 r10
      0x01ae: PHI (r8v1 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:43:0x013b, B:45:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x01ae: PHI (r10v3 android.view.View) = (r10v2 android.view.View), (r10v5 android.view.View) binds: [B:43:0x013b, B:45:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ixigua.commonui.view.dialog.SSDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.commonui.view.dialog.AlertDialog.onCreate(android.os.Bundle):void");
    }

    public void setButton2(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        setButton(-2, charSequence, onClickListener);
    }

    public void setButton3(CharSequence charSequence, Message message) {
        setButton(-3, charSequence, message);
    }

    public void setButton2(CharSequence charSequence, Message message) {
        setButton(-2, charSequence, message);
    }

    public void setButton3(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        setButton(-3, charSequence, onClickListener);
    }

    public AlertDialog(Context context, int i) {
        super(context, resolveDialogTheme(context, i));
        this.mAlert = new C0WVB(getContext(), this, getWindow());
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.mAlert.LJIJJLI;
        if (scrollView != null && scrollView.executeKeyEvent(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.mAlert.LJIJJLI;
        if (scrollView != null && scrollView.executeKeyEvent(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    public void setButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        setButton(-1, charSequence, onClickListener);
    }

    public void setButton(CharSequence charSequence, Message message) {
        setButton(-1, charSequence, message);
    }

    public void setButton(int i, CharSequence charSequence, Message message) {
        this.mAlert.LIZJ(i, charSequence, null, message);
    }

    public void setButton(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.mAlert.LIZJ(i, charSequence, onClickListener, null);
    }

    public void setView(View view, int i, int i2, int i3, int i4) {
        C0WVB c0wvb = this.mAlert;
        c0wvb.LJFF = view;
        c0wvb.LJI = 0;
        c0wvb.LJIIJJI = true;
        c0wvb.LJII = i;
        c0wvb.LJIIIIZZ = i2;
        c0wvb.LJIIIZ = i3;
        c0wvb.LJIIJ = i4;
    }
}
