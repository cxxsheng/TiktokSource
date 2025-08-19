package com.minigame.merge.miniapp.component.game;

import X.C0J9U;
import X.C0JP4;
import X.C1465405hh;
import X.C1465505hi;
import X.C496360JRv;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.minigame.merge.miniapp.component.game.GameBannerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class GameBannerManager extends ContextService<BdpAppContext> {
    public volatile SparseArray<View> a;
    public volatile AtomicInteger b;
    public C1465405hh mParentLayout;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public int generateBannerId() {
        return this.b.addAndGet(1);
    }

    public boolean isRendered() {
        if (this.mParentLayout != null) {
            return true;
        }
        return false;
    }

    public GameBannerManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void set(C1465405hh c1465405hh) {
        this.mParentLayout = c1465405hh;
        this.a = new SparseArray<>();
        this.b = new AtomicInteger(0);
    }

    public synchronized boolean remove(int i) {
        final View view = this.a.get(i);
        if (view == null) {
            return false;
        }
        this.a.remove(i);
        C0J9U.LIZLLL(new Runnable() { // from class: X.0wsK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1465405hh c1465405hh = this.b.mParentLayout;
                if (c1465405hh == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1465405hh, view);
            }
        }, true);
        return true;
    }

    public boolean setVisible(int i, final boolean z) {
        final View view = this.a.get(i);
        if (view == null) {
            return false;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0lBX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                View view2 = view;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                view2.setVisibility(i2);
            }
        }, true);
        return true;
    }

    public static FrameLayout.LayoutParams style2Params(Context context, JSONObject jSONObject) {
        char c;
        char c2;
        C1465505hi c1465505hi = new C1465505hi(-2, -2, 0, 0);
        if (jSONObject == null) {
            return c1465505hi;
        }
        double dLIZIZ = C496360JRv.LIZIZ((float) jSONObject.optDouble("top", 0.0d));
        double dLIZIZ2 = C496360JRv.LIZIZ((float) jSONObject.optDouble("left", 0.0d));
        double dLIZIZ3 = C496360JRv.LIZIZ((float) jSONObject.optDouble("right", 0.0d));
        double dLIZIZ4 = C496360JRv.LIZIZ((float) jSONObject.optDouble("bottom", 0.0d));
        String strOptString = jSONObject.optString("horizontalAlign", "left");
        String strOptString2 = jSONObject.optString("verticalAlign", "top");
        if ("center".equalsIgnoreCase(strOptString)) {
            c = 1;
        } else if ("right".equalsIgnoreCase(strOptString)) {
            c = 2;
        } else {
            c = 0;
        }
        if ("center".equalsIgnoreCase(strOptString2)) {
            c2 = 1;
        } else if ("bottom".equalsIgnoreCase(strOptString2)) {
            c2 = 2;
        } else {
            c2 = 0;
        }
        int iOptInt = jSONObject.optInt("width", -2);
        ((FrameLayout.LayoutParams) c1465505hi).topMargin = (int) dLIZIZ;
        ((FrameLayout.LayoutParams) c1465505hi).leftMargin = (int) dLIZIZ2;
        ((FrameLayout.LayoutParams) c1465505hi).rightMargin = (int) dLIZIZ3;
        ((FrameLayout.LayoutParams) c1465505hi).bottomMargin = (int) dLIZIZ4;
        int i = ((FrameLayout.LayoutParams) c1465505hi).gravity & (-8388616) & (-113);
        ((FrameLayout.LayoutParams) c1465505hi).gravity = i;
        if (1 == c) {
            ((FrameLayout.LayoutParams) c1465505hi).gravity = i | 1;
        } else if (2 == c) {
            ((FrameLayout.LayoutParams) c1465505hi).gravity = 8388613 | i;
        } else {
            ((FrameLayout.LayoutParams) c1465505hi).gravity = 8388611 | i;
        }
        if (2 == c2) {
            ((FrameLayout.LayoutParams) c1465505hi).gravity |= 80;
        } else if (1 == c2) {
            ((FrameLayout.LayoutParams) c1465505hi).gravity |= 16;
        } else {
            ((FrameLayout.LayoutParams) c1465505hi).gravity |= 48;
        }
        ((FrameLayout.LayoutParams) c1465505hi).width = (int) C496360JRv.LIZIZ(iOptInt);
        return c1465505hi;
    }

    public boolean update(final int i, final JSONObject jSONObject, final C0JP4 c0jp4) {
        final View view = this.a.get(i);
        if (view == null) {
            return false;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0wsJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1465405hh c1465405hh = this.e.mParentLayout;
                if (c1465405hh == null) {
                    return;
                }
                FrameLayout.LayoutParams layoutParamsStyle2Params = GameBannerManager.style2Params(c1465405hh.getContext(), jSONObject);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParamsStyle2Params);
                C0JP4 c0jp42 = c0jp4;
                if (c0jp42 == null) {
                    return;
                }
                GameBannerManager.measureView(layoutParamsStyle2Params, i, view, c0jp42);
            }
        }, true);
        return true;
    }

    public static void measureView(FrameLayout.LayoutParams layoutParams, int i, View view, C0JP4 c0jp4) {
        int i2;
        int i3 = layoutParams.width;
        if (i3 < 0) {
            i2 = Integer.MIN_VALUE;
        } else {
            i2 = 1073741824;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, i2), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        c0jp4.onMeasured(i, view);
    }

    public boolean add(int i, View view, JSONObject jSONObject, C0JP4 c0jp4) {
        if (this.mParentLayout == null) {
            return true;
        }
        if (this.a.get(i) != null) {
            return false;
        }
        synchronized (this) {
            this.a.put(i, view);
        }
        view.setVisibility(8);
        FrameLayout.LayoutParams layoutParamsStyle2Params = style2Params(this.mParentLayout.getContext(), jSONObject);
        this.mParentLayout.addView(view, layoutParamsStyle2Params);
        if (c0jp4 != null) {
            measureView(layoutParamsStyle2Params, i, view, c0jp4);
        }
        return true;
    }
}
