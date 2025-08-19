package com.ss.android.ugc.tools.utils;

import X.InterfaceC1372650liO;
import X.ViewOnLayoutChangeListenerC1372860lij;
import X.ViewOnLayoutChangeListenerC1372880lil;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.KeyboardMonitor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class KeyboardMonitor {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final WeakReference<Activity> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Rect LIZLLL = new Rect();
    public final Rect LJ = new Rect();
    public final ViewOnLayoutChangeListenerC1372860lij LJFF = new View.OnLayoutChangeListener() { // from class: X.0lij
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.a.LIZLLL().getContentView().removeOnLayoutChangeListener(this);
            this.a.LIZLLL().getContentView().getGlobalVisibleRect(this.a.LJ);
            this.a.LIZIZ().getContentView().getGlobalVisibleRect(this.a.LIZLLL);
            KeyboardMonitor keyboardMonitor = this.a;
            int i9 = keyboardMonitor.LJ.bottom - keyboardMonitor.LIZLLL.bottom;
            if (!keyboardMonitor.LJII.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.a.LJII);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1372650liO) it.next()).onKeyboardHeightChanged(i9);
                }
                arrayList.clear();
            }
        }
    };
    public final ViewOnLayoutChangeListenerC1372880lil LJI = new View.OnLayoutChangeListener() { // from class: X.0lil
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.a.LIZLLL().isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.a.LIZLLL());
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.a.LIZLLL(), this.a.LIZJ(), 8388693, 0, 0);
                this.a.LIZLLL().getContentView().addOnLayoutChangeListener(this.a.LJFF);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.KeyboardMonitor$cursorLayoutChangeListener$1", "onLayoutChange", "java/lang/Exception", ProfileManager.VERSION);
                CukaieManifest.LJFF().e("KeyBoardMonitor, rulerPopWin showAtLocation error!");
            }
        }
    };
    public final List<InterfaceC1372650liO> LJII = new ArrayList();

    public final PopupWindow LIZIZ() {
        return (PopupWindow) this.LIZIZ.getValue();
    }

    public final PopupWindow LIZLLL() {
        return (PopupWindow) this.LIZJ.getValue();
    }

    public final void LJI() {
        View viewLIZJ = LIZJ();
        if (viewLIZJ != null) {
            TimonTransmit.android_view_View_post(viewLIZJ, new Runnable() { // from class: X.0lik
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.LIZIZ().isShowing()) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.a.LIZIZ(), this.a.LIZJ(), 8388693, 0, 0);
                            this.a.LIZIZ().getContentView().addOnLayoutChangeListener(this.a.LJI);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.KeyboardMonitor$watch$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            CukaieManifest.LJFF().e("KeyBoardMonitor, cursorPopWin showAtLocation error!");
                        }
                    }
                }
            });
        }
    }

    public final View LIZJ() {
        Window window;
        Activity activity = this.LIZ.get();
        if (activity != null && (window = activity.getWindow()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    public final void LJFF() {
        LIZIZ().getContentView().removeOnLayoutChangeListener(this.LJI);
        if (LIZIZ().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(LIZIZ());
        }
        LIZLLL().getContentView().removeOnLayoutChangeListener(this.LJFF);
        if (LIZLLL().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(LIZLLL());
        }
    }

    public final void LJ(InterfaceC1372650liO callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LJII).remove(callback);
    }

    public final void LIZ(InterfaceC1372650liO callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((ArrayList) this.LJII).contains(callback)) {
            return;
        }
        ((ArrayList) this.LJII).add(callback);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0lij] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0lil] */
    public KeyboardMonitor(Activity activity) {
        this.LIZ = new WeakReference<>(activity);
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(this, activity, 68));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(this, activity, 69));
    }
}
