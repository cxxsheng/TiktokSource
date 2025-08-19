package com.ss.android.ugc.aweme.view;

import X.C08W1;
import X.C0XNL;
import X.C1210710hVC;
import X.C2171308Vw;
import X.C2171608Vz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.view.JsonRecyclerView;
import defpackage.v2;

/* loaded from: classes20.dex */
public class JsonRecyclerView extends RecyclerView {
    public static float e = 12.0f;
    public C08W1 a;
    public int b;
    public float c;
    public final C1210710hVC d;

    public JsonRecyclerView() {
        throw null;
    }

    public static float getTextSizeDp() {
        return e;
    }

    public final void LJIJJLI(String str) {
        this.a = null;
        C2171608Vz c2171608Vz = new C2171608Vz(str);
        this.a = c2171608Vz;
        setAdapter(c2171608Vz);
    }

    public void setScaleEnable(boolean z) {
        if (z) {
            addOnItemTouchListener(this.d);
        } else {
            removeOnItemTouchListener(this.d);
        }
    }

    public static float LJJI(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.v.JsonRecyclerView", "com_ss_android_ugc_aweme_view_JsonRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c A[PHI: r1
      0x000c: PHI (r1v1 float) = (r1v0 float), (r1v5 float) binds: [B:3:0x0004, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTextSize(float r5) {
        /*
            r4 = this;
            r1 = 1092616192(0x41200000, float:10.0)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto Lc
            r1 = 1106247680(0x41f00000, float:30.0)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto Ld
        Lc:
            r5 = r1
        Ld:
            float r0 = com.ss.android.ugc.aweme.view.JsonRecyclerView.e
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.view.JsonRecyclerView.e = r5
            X.08W1 r0 = r4.a
            if (r0 == 0) goto L2e
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r4.getLayoutManager()
            int r2 = r3.getChildCount()
            r1 = 0
        L22:
            if (r1 >= r2) goto L2e
            android.view.View r0 = r3.getChildAt(r1)
            LJJ(r5, r0)
            int r1 = r1 + 1
            goto L22
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.JsonRecyclerView.setTextSize(float):void");
    }

    public JsonRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void LJJ(float f, View view) {
        if (view instanceof C2171308Vw) {
            C2171308Vw c2171308Vw = (C2171308Vw) view;
            c2171308Vw.setTextSize(f);
            int childCount = c2171308Vw.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LJJ(f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c2171308Vw, i));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hVC] */
    public JsonRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.d = new RecyclerView.OnItemTouchListener() { // from class: X.0hVC
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                int action = motionEvent.getAction() & motionEvent.getActionMasked();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action != 5) {
                                if (action == 6) {
                                    this.a.b--;
                                }
                            } else {
                                JsonRecyclerView jsonRecyclerView = this.a;
                                jsonRecyclerView.getClass();
                                jsonRecyclerView.c = JsonRecyclerView.LJJI(motionEvent);
                                this.a.b++;
                                return false;
                            }
                        } else if (this.a.b >= 2) {
                            float fLJJI = JsonRecyclerView.LJJI(motionEvent);
                            if (Math.abs(fLJJI - this.a.c) > 0.5f) {
                                JsonRecyclerView jsonRecyclerView2 = this.a;
                                jsonRecyclerView2.setTextSize(JsonRecyclerView.e * (fLJJI / jsonRecyclerView2.c));
                                this.a.c = fLJJI;
                                return false;
                            }
                        }
                        return false;
                    }
                    this.a.b = 0;
                    return false;
                }
                this.a.b = 1;
                return false;
            }
        };
        setLayoutManager(new LinearLayoutManager(getContext()));
    }
}
