package com.bytedance.bdp.bdpplatform.service.ui.dialog;

import X.C828530WVk;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes14.dex */
public class AlertDialog extends WindowAdapterDialog implements DialogInterface {
    public C828530WVk mAlert;

    public ListView getListView() {
        return this.mAlert.LJFF;
    }

    private void initView() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = WindowAdapterUtil.getScreenAvailableWidth(getContext());
            window.setAttributes(attributes);
        }
    }

    public AlertDialog(Activity activity) {
        this(activity, 0);
        initView();
    }

    public void setCustomTitle(View view) {
        this.mAlert.LJJIIJ = view;
    }

    public void setInverseBackgroundForced(boolean z) {
        this.mAlert.getClass();
    }

    public void setMessage(CharSequence charSequence) {
        C828530WVk c828530WVk = this.mAlert;
        c828530WVk.LJ = charSequence;
        TextView textView = c828530WVk.LJJIII;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C828530WVk c828530WVk = this.mAlert;
        c828530WVk.LIZLLL = charSequence;
        TextView textView = c828530WVk.LJJII;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setView(View view) {
        C828530WVk c828530WVk = this.mAlert;
        c828530WVk.LJI = view;
        c828530WVk.LJII = 0;
        c828530WVk.LJIIL = false;
    }

    public Button getButton(int i) {
        C828530WVk c828530WVk = this.mAlert;
        if (i != -3) {
            if (i != -2) {
                if (i != -1) {
                    c828530WVk.getClass();
                    return null;
                }
                return c828530WVk.LJIILIIL;
            }
            return c828530WVk.LJIILLIIL;
        }
        return c828530WVk.LJIJI;
    }

    public void setIcon(int i) {
        C828530WVk c828530WVk = this.mAlert;
        c828530WVk.LJJI = null;
        c828530WVk.LJJ = i;
        ImageView imageView = c828530WVk.LJJIFFI;
        if (imageView != null) {
            if (i != 0) {
                imageView.setImageResource(i);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        C828530WVk c828530WVk = this.mAlert;
        c828530WVk.LJJI = drawable;
        c828530WVk.LJJ = 0;
        ImageView imageView = c828530WVk.LJJIFFI;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIconAttribute(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        C828530WVk c828530WVk = this.mAlert;
        int i2 = typedValue.resourceId;
        c828530WVk.LJJI = null;
        c828530WVk.LJJ = i2;
        ImageView imageView = c828530WVk.LJJIFFI;
        if (imageView != null) {
            if (i2 != 0) {
                imageView.setImageResource(i2);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014d A[PHI: r10
      0x014d: PHI (r10v2 android.view.View) = (r10v1 android.view.View), (r10v8 android.view.View) binds: [B:38:0x0139, B:42:0x014b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ce A[PHI: r10 r12
      0x01ce: PHI (r10v3 android.view.View) = (r10v2 android.view.View), (r10v5 android.view.View) binds: [B:44:0x0152, B:46:0x015b] A[DONT_GENERATE, DONT_INLINE]
      0x01ce: PHI (r12v1 boolean) = (r12v0 boolean), (r12v3 boolean) binds: [B:44:0x0152, B:46:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpplatform.service.ui.dialog.AlertDialog.onCreate(android.os.Bundle):void");
    }

    public void setButton2(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        setButton(-2, charSequence, onClickListener);
    }

    public void setButton3(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        setButton(-3, charSequence, onClickListener);
    }

    public void setButton2(CharSequence charSequence, Message message) {
        setButton(-2, charSequence, message);
    }

    public void setButton3(CharSequence charSequence, Message message) {
        setButton(-3, charSequence, message);
    }

    public AlertDialog(Activity activity, int i) {
        super(activity, R.style.microapp_i_dialog_support_rtl);
        this.mAlert = new C828530WVk(getContext(), this, getWindow());
        initView();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.mAlert.LJIL;
        if (scrollView != null && scrollView.executeKeyEvent(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.mAlert.LJIL;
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

    public void setButton(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.mAlert.LIZJ(i, charSequence, onClickListener, null);
    }

    public void setButton(int i, CharSequence charSequence, Message message) {
        this.mAlert.LIZJ(i, charSequence, null, message);
    }

    public void setView(View view, int i, int i2, int i3, int i4) {
        C828530WVk c828530WVk = this.mAlert;
        c828530WVk.LJI = view;
        c828530WVk.LJII = 0;
        c828530WVk.LJIIL = true;
        c828530WVk.LJIIIIZZ = i;
        c828530WVk.LJIIIZ = i2;
        c828530WVk.LJIIJ = i3;
        c828530WVk.LJIIJJI = i4;
    }
}
