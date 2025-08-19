package com.bytedance.android.shopping.new_cart.hybrid;

import X.C2186791AbS;
import X.C357840Dtj;
import X.C361370DzQ;
import X.C362280E2d;
import X.C362460E2v;
import X.InterfaceC361150Dz4;
import X.InterfaceC362450E2u;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.InflateException;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.yata.biz.popup.PopupLayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CartHybridDialogFragment extends DialogFragment implements DialogInterface.OnShowListener, SceneInterface {
    public static final C361370DzQ Companion = new Object() { // from class: X.0DzQ
    };
    public ViewTreeObserver.OnPreDrawListener onPreDrawListener;
    public final Lazy params$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 719));
    public PopupLayer popupLayer;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/new_cart/hybrid/CartHybridDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CartHybridDialogFragment";
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
    }

    public final PopupLayer getPopupLayer() {
        return this.popupLayer;
    }

    private final CartHybridDialogPrams getParams() {
        return (CartHybridDialogPrams) this.params$delegate.getValue();
    }

    private final void setStatusBarTransparent() {
        final Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            this.onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.05Mw
                /* JADX WARN: Type inference failed for: r0v16, types: [T, android.view.View] */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    Drawable background;
                    View view;
                    Ref.ObjectRef<View> objectRef2 = objectRef;
                    if (objectRef2.element == null) {
                        objectRef2.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.statusBarBackground);
                    }
                    View view2 = objectRef.element;
                    Drawable background2 = null;
                    if (view2 != null) {
                        background = view2.getBackground();
                    } else {
                        background = null;
                    }
                    if (!(background instanceof ColorDrawable) && (view = objectRef.element) != null) {
                        view.setBackground(new ColorDrawable(0));
                    }
                    View view3 = objectRef.element;
                    if (view3 != null) {
                        background2 = view3.getBackground();
                    }
                    ColorDrawable colorDrawable = (ColorDrawable) background2;
                    if (colorDrawable != null) {
                        colorDrawable.setColor(0);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), this.onPreDrawListener);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        C362460E2v c362460E2v;
        InterfaceC361150Dz4 interfaceC361150Dz4LIZ;
        super.onResume();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("visible", Boolean.TRUE);
            jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
            PopupLayer popupLayer = this.popupLayer;
            InterfaceC362450E2u interfaceC362450E2uLJIIIZ = null;
            if (popupLayer != null) {
                interfaceC362450E2uLJIIIZ = popupLayer.LJIIIZ();
            }
            if ((interfaceC362450E2uLJIIIZ instanceof C362460E2v) && (c362460E2v = (C362460E2v) interfaceC362450E2uLJIIIZ) != null && (interfaceC361150Dz4LIZ = c362460E2v.LIZ()) != null) {
                interfaceC361150Dz4LIZ.LIZIZ(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.hy.CartHybridDialogFragment", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public final void setPopupLayer(PopupLayer popupLayer) {
        this.popupLayer = popupLayer;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, com.ss.android.ugc.aweme.R.style.__res_0x7f1202fa);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Dialog dialog2;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.onPreDrawListener;
        if (onPreDrawListener != null && (dialog2 = getDialog()) != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, onPreDrawListener);
        }
        this.onPreDrawListener = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008d A[PHI: r2
      0x008d: PHI (r2v9 java.lang.String) = (r2v6 java.lang.String), (r2v11 java.lang.String) binds: [B:21:0x008b, B:19:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(final android.view.View r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.hybrid.CartHybridDialogFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        int iLIZIZ;
        Window window;
        Window window2;
        Window window3;
        Window window4;
        Window window5;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window6;
        Context context;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        WindowManager.LayoutParams attributes = null;
        try {
            context = getContext();
        } catch (InflateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.hy.CartHybridDialogFragment", "ocv", "android/view/InflateException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        if (context != null) {
            viewInflate = PluginResourcesKt.inflate(context, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d061e, viewGroup, false);
        } else {
            viewInflate = null;
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window6 = dialog.getWindow()) != null) {
            window6.setBackgroundDrawableResource(com.ss.android.ugc.aweme.R.color.transparent);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window5 = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window5)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog3, this);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null) {
            dialog4.setOnShowListener(this);
        }
        Dialog dialog5 = getDialog();
        if (dialog5 != null) {
            dialog5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0DzP
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4 && keyEvent.getAction() == 1) {
                        this.a.dismissAllowingStateLoss();
                        return false;
                    }
                    return false;
                }
            });
        }
        setStatusBarTransparent();
        Dialog dialog6 = getDialog();
        if (dialog6 != null && (window4 = dialog6.getWindow()) != null) {
            C2186791AbS.LIZ(window4, true);
        }
        Dialog dialog7 = getDialog();
        if (dialog7 != null && (window3 = dialog7.getWindow()) != null) {
            attributes = window3.getAttributes();
        }
        if (attributes != null) {
            attributes.gravity = 48;
        }
        if (attributes != null) {
            attributes.width = -1;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int i = C362280E2d.LIZ(contextRequireContext).LIZIZ;
        CartHybridDialogPrams params = getParams();
        if (params != null) {
            iLIZIZ = params.getBottomOffset();
        } else {
            iLIZIZ = C357840Dtj.LIZIZ(75);
        }
        int i2 = i - iLIZIZ;
        if (attributes != null) {
            attributes.height = i2;
        }
        Dialog dialog8 = getDialog();
        if (dialog8 != null && (window2 = dialog8.getWindow()) != null) {
            window2.setAttributes(attributes);
        }
        Dialog dialog9 = getDialog();
        if (dialog9 != null && (window = dialog9.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
        }
        Dialog dialog10 = getDialog();
        if (dialog10 != null) {
            dialog10.setCancelable(false);
        }
        Dialog dialog11 = getDialog();
        if (dialog11 != null) {
            dialog11.setCanceledOnTouchOutside(false);
        }
        return viewInflate;
    }
}
