package com.bytedance.android.livesdk.popup;

import X.C1FXX;
import X.ViewTreeObserverOnGlobalLayoutListenerC2284121ELv;
import Y.ATListenerS653S0100000_49;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.popup.LiveBasePopup;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindow;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public abstract class LiveBasePopup<T extends LiveBasePopup> implements PopupWindow.OnDismissListener {
    public LivePopupWindow a;
    public C1FXX b;
    public Context c;
    public View d;
    public int e;
    public int j;
    public PopupWindow.OnDismissListener k;

    /* renamed from: m, reason: collision with root package name */
    public long f6901m;
    public boolean n;
    public View p;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6902t;
    public boolean v;
    public boolean w;
    public boolean f = true;
    public boolean g = true;
    public int h = -2;
    public int i = -2;
    public boolean l = true;
    public int o = 1;
    public int q = 2;
    public int r = 1;
    public int u = 1;

    public abstract void LJFF();

    public abstract void LJI(View view, T t2);

    public void LIZLLL() {
        LivePopupWindow livePopupWindow = this.a;
        if (livePopupWindow != null && livePopupWindow.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
        }
    }

    public final View LJ() {
        LivePopupWindow livePopupWindow = this.a;
        if (livePopupWindow != null) {
            return livePopupWindow.getContentView();
        }
        return null;
    }

    public final boolean LJII() {
        LivePopupWindow livePopupWindow = this.a;
        if (livePopupWindow != null && livePopupWindow.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        LivePopupWindow livePopupWindow = this.a;
        if (livePopupWindow != null && livePopupWindow.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
        }
    }

    public final void LIZ() {
        Context context;
        if (this.a == null) {
            this.a = new LivePopupWindow();
        }
        LJFF();
        if (this.d == null) {
            if (this.e != 0 && (context = this.c) != null) {
                this.d = LayoutInflater.from(context).inflate(this.e, (ViewGroup) null);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The content view is null,the layoutId=");
                sb.append(this.e);
                sb.append(",appContext=");
                sb.append(this.c);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        this.a.setContentView(this.d);
        int i = this.h;
        if (i <= 0 && i != -2 && i != -1) {
            this.a.setWidth(-2);
        } else {
            this.a.setWidth(i);
        }
        int i2 = this.i;
        if (i2 <= 0 && i2 != -2 && i2 != -1) {
            this.a.setHeight(-2);
        } else {
            this.a.setHeight(i2);
        }
        View viewLJ = LJ();
        if (this.h <= 0 || this.i <= 0) {
            viewLJ.measure(0, 0);
            if (this.h <= 0) {
                this.h = viewLJ.getMeasuredWidth();
            }
            if (this.i <= 0) {
                this.i = viewLJ.getMeasuredHeight();
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(LJ().getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC2284121ELv(this));
        this.a.setInputMethodMode(0);
        this.a.setSoftInputMode(this.u);
        LJI(this.d, this);
        int i3 = this.j;
        if (i3 != 0) {
            this.a.setAnimationStyle(i3);
        }
        LivePopupWindow livePopupWindow = this.a;
        livePopupWindow.LIZLLL = this.f6901m;
        livePopupWindow.LIZJ = this.n;
        livePopupWindow.setPriorityLevel(this.o);
        C1FXX c1fxx = this.b;
        if (c1fxx != null) {
            this.a.LJ = c1fxx;
        }
        if (!this.l) {
            this.a.setFocusable(true);
            this.a.setOutsideTouchable(false);
            this.a.setBackgroundDrawable(null);
            this.a.getContentView().setFocusable(true);
            this.a.getContentView().setFocusableInTouchMode(true);
            this.a.getContentView().setOnKeyListener(new View.OnKeyListener() { // from class: X.1ELw
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                    if (i4 == 4) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a.a);
                        return true;
                    }
                    return false;
                }
            });
            this.a.setTouchInterceptor(new ATListenerS653S0100000_49(this, 18));
        } else {
            this.a.setFocusable(this.f);
            this.a.setOutsideTouchable(this.g);
            this.a.setBackgroundDrawable(new ColorDrawable(0));
        }
        this.a.setOnDismissListener(this);
    }

    public T setNeedReMeasureWH(boolean z) {
        this.v = z;
        return this;
    }

    public static int LIZIZ(int i, int i2, int i3, View view) {
        int width;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 4) {
                        i2 -= view.getWidth();
                    } else {
                        return i3;
                    }
                } else {
                    width = view.getWidth();
                }
            }
            return i3 - i2;
        }
        width = (view.getWidth() / 2) - (i2 / 2);
        return i3 + width;
    }

    public static int LIZJ(int i, int i2, int i3, View view) {
        int height;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        return i3;
                    }
                } else {
                    height = view.getHeight();
                }
            } else {
                i2 += view.getHeight();
            }
            return i3 - i2;
        }
        height = (view.getHeight() / 2) + (i2 / 2);
        return i3 - height;
    }

    public final void LJIIIIZZ(View view, int i, int i2, int i3, int i4) {
        if (!this.w) {
            this.w = true;
        }
        if (this.a == null) {
            LIZ();
        }
        this.p = view;
        this.s = i3;
        this.f6902t = i4;
        this.q = i;
        this.r = i2;
        int iLIZIZ = LIZIZ(i2, this.h, i3, view);
        int iLIZJ = LIZJ(i, this.i, this.f6902t, view);
        if (this.v) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(LJ().getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC2284121ELv(this));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this.a, view, iLIZIZ, iLIZJ, 0);
    }
}
