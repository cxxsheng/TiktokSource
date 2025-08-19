package com.bytedance.ies.popviewmanager;

import X.C112J;
import X.InterfaceC856300Xbl;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;

/* loaded from: classes35.dex */
public interface IPopViewTask<PopView> {
    PopView LIZLLL(C112J c112j);

    View getRootView(PopView popview);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static <PopView> View getRootView(IPopViewTask<PopView> iPopViewTask, PopView popview) {
            Window window;
            if (popview instanceof Dialog) {
                Window window2 = ((Dialog) popview).getWindow();
                if (window2 == null) {
                    return null;
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
            }
            if (popview instanceof DialogFragment) {
                View view = ((Fragment) popview).getView();
                if (view == null) {
                    Dialog dialog = ((DialogFragment) popview).getDialog();
                    if (dialog == null || (window = dialog.getWindow()) == null) {
                        return null;
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                }
                return view;
            }
            if (popview instanceof PopupWindow) {
                return ((PopupWindow) popview).getContentView();
            }
            if (popview instanceof View) {
                return (View) popview;
            }
            if (!(popview instanceof InterfaceC856300Xbl)) {
                return null;
            }
            return ((InterfaceC856300Xbl) popview).getRootView();
        }
    }
}
