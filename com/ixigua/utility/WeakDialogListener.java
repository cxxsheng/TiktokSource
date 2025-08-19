package com.ixigua.utility;

import X.C06AU;
import X.C0WGT;
import X.C0WGU;
import X.C0WGV;
import X.C0WGW;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.bytedance.common.utility.Logger;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class WeakDialogListener implements DialogInterface.OnShowListener, DialogInterface.OnDismissListener, DialogInterface.OnCancelListener, DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        throw null;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        throw null;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        throw null;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        throw null;
    }

    public static DialogInterface.OnDismissListener wrap(Object obj, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener instanceof C0WGU) {
            return onDismissListener;
        }
        if (obj instanceof IStrongRefContainer) {
            ((IStrongRefContainer) obj).putToStrongRefContainer(onDismissListener);
            final DialogInterface.OnDismissListener onDismissListener2 = onDismissListener;
            return new DialogInterface.OnDismissListener(onDismissListener2) { // from class: X.0WGU
                public final WeakReference<DialogInterface.OnDismissListener> a;

                {
                    this.a = new WeakReference<>(onDismissListener2);
                }

                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    DialogInterface.OnDismissListener onDismissListener3 = this.a.get();
                    if (onDismissListener3 != null) {
                        onDismissListener3.onDismiss(dialogInterface);
                    }
                }
            };
        }
        if (Logger.debug()) {
            Logger.throwException(new IllegalArgumentException("Please use IStrongRefContainer to wrap Dialog Listener."));
        }
        return onDismissListener;
    }

    public static DialogInterface.OnShowListener wrap(Object obj, DialogInterface.OnShowListener onShowListener) {
        if (onShowListener instanceof C0WGV) {
            return onShowListener;
        }
        if (obj instanceof IStrongRefContainer) {
            ((IStrongRefContainer) obj).putToStrongRefContainer(onShowListener);
            final DialogInterface.OnShowListener onShowListener2 = onShowListener;
            return new DialogInterface.OnShowListener(onShowListener2) { // from class: X.0WGV
                public final WeakReference<DialogInterface.OnShowListener> a;

                {
                    this.a = new WeakReference<>(onShowListener2);
                }

                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    DialogInterface.OnShowListener onShowListener3 = this.a.get();
                    if (onShowListener3 != null) {
                        onShowListener3.onShow(dialogInterface);
                    }
                }
            };
        }
        if (Logger.debug()) {
            Logger.throwException(new IllegalArgumentException("Please use IStrongRefContainer to wrap Dialog Listener."));
        }
        return onShowListener;
    }

    public static DialogInterface.OnCancelListener wrap(Object obj, DialogInterface.OnCancelListener onCancelListener) {
        if (onCancelListener instanceof C0WGT) {
            return onCancelListener;
        }
        if (obj instanceof IStrongRefContainer) {
            ((IStrongRefContainer) obj).putToStrongRefContainer(onCancelListener);
            final DialogInterface.OnCancelListener onCancelListener2 = onCancelListener;
            return new DialogInterface.OnCancelListener(onCancelListener2) { // from class: X.0WGT
                public final WeakReference<DialogInterface.OnCancelListener> a;

                {
                    this.a = new WeakReference<>(onCancelListener2);
                }

                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    DialogInterface.OnCancelListener onCancelListener3 = this.a.get();
                    if (onCancelListener3 != null) {
                        onCancelListener3.onCancel(dialogInterface);
                    }
                }
            };
        }
        if (Logger.debug()) {
            Logger.throwException(new IllegalArgumentException("Please use IStrongRefContainer to wrap Dialog Listener."));
        }
        return onCancelListener;
    }

    public static DialogInterface.OnClickListener wrap(Object obj, DialogInterface.OnClickListener onClickListener) {
        if (onClickListener instanceof C0WGW) {
            return onClickListener;
        }
        if (obj instanceof IStrongRefContainer) {
            ((IStrongRefContainer) obj).putToStrongRefContainer(onClickListener);
            final DialogInterface.OnClickListener onClickListener2 = onClickListener;
            return new DialogInterface.OnClickListener(onClickListener2) { // from class: X.0WGW
                public final WeakReference<DialogInterface.OnClickListener> a;

                {
                    this.a = new WeakReference<>(onClickListener2);
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogInterface.OnClickListener onClickListener3 = this.a.get();
                    if (onClickListener3 != null) {
                        onClickListener3.onClick(dialogInterface, i);
                    }
                }
            };
        }
        if (Logger.debug()) {
            Logger.throwException(new IllegalArgumentException("Please use IStrongRefContainer to wrap Dialog Listener."));
        }
        return onClickListener;
    }

    public static DialogInterface.OnKeyListener wrap(Object obj, DialogInterface.OnKeyListener onKeyListener) {
        if (onKeyListener instanceof C06AU) {
            return onKeyListener;
        }
        if (obj instanceof IStrongRefContainer) {
            ((IStrongRefContainer) obj).putToStrongRefContainer(onKeyListener);
            final DialogInterface.OnKeyListener onKeyListener2 = onKeyListener;
            return new DialogInterface.OnKeyListener(onKeyListener2) { // from class: X.06AU
                public final WeakReference<DialogInterface.OnKeyListener> a;

                {
                    this.a = new WeakReference<>(onKeyListener2);
                }

                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    DialogInterface.OnKeyListener onKeyListener3 = this.a.get();
                    if (onKeyListener3 != null) {
                        return onKeyListener3.onKey(dialogInterface, i, keyEvent);
                    }
                    return false;
                }
            };
        }
        if (Logger.debug()) {
            Logger.throwException(new IllegalArgumentException("Please use IStrongRefContainer to wrap Dialog Listener."));
        }
        return onKeyListener;
    }
}
