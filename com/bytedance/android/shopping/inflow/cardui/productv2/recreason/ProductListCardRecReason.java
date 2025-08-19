package com.bytedance.android.shopping.inflow.cardui.productv2.recreason;

import X.C0BPH;
import X.C0XNL;
import X.C1053203xP;
import X.C2237208it;
import X.C337620D5h;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ProductListCardRecReason extends LinearLayout {
    public C0BPH<C1053203xP> a;
    public C0BPH<TextView> b;

    public final C0BPH<C1053203xP> getServiceLabelRecycler() {
        return this.a;
    }

    public final C0BPH<TextView> getTextViewRecycler() {
        return this.b;
    }

    public final void setServiceLabelRecycler(C0BPH<C1053203xP> c0bph) {
        this.a = c0bph;
    }

    public final void setTextViewRecycler(C0BPH<TextView> c0bph) {
        this.b = c0bph;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.productv2.recreason.ProductListCardRecReason", "com_bytedance_android_shopping_inflow_cardui_productv2_recreason_ProductListCardRecReason_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C2237208it subTitle) {
        C1053203xP c1053203xP;
        C1053203xP c1053203xP2;
        TextView textView;
        C0BPH<TextView> c0bph;
        C0BPH<C1053203xP> c0bph2;
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ViewKt.getChildren(this).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            if ((view instanceof C1053203xP) && (c0bph2 = this.a) != null) {
                c0bph2.LIZ(view);
            }
            if ((view instanceof TextView) && (c0bph = this.b) != null) {
                c0bph.LIZ(view);
            }
        }
        if (C337620D5h.LIZJ(subTitle.LIZJ)) {
            C0BPH<TextView> c0bph3 = this.b;
            if (c0bph3 == null || (textView = (TextView) c0bph3.LIZIZ()) == null) {
                textView = new TextView(getContext());
            }
            textView.setText(subTitle.LIZJ);
            textView.setTextSize(13.0f);
            textView.setMaxLines(1);
            textView.setGravity(17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
            textView.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f06199c));
            addView(textView);
            return;
        }
        if (C337620D5h.LIZJ(subTitle.LIZ)) {
            C0BPH<C1053203xP> c0bph4 = this.a;
            if (c0bph4 == null || (c1053203xP2 = (C1053203xP) c0bph4.LIZIZ()) == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c1053203xP2 = new C1053203xP(context);
            }
            String labelText = subTitle.LIZ;
            Intrinsics.checkNotNull(labelText);
            Intrinsics.checkNotNullParameter(labelText, "labelText");
            c1053203xP2.a.setText(labelText);
            setGravity(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1053203xP2, new LinearLayout.LayoutParams(-2, -2));
            addView(c1053203xP2);
        }
        if (!C337620D5h.LIZJ(subTitle.LIZIZ)) {
            return;
        }
        C0BPH<C1053203xP> c0bph5 = this.a;
        if (c0bph5 == null || (c1053203xP = (C1053203xP) c0bph5.LIZIZ()) == null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c1053203xP = new C1053203xP(context2);
        }
        String labelText2 = subTitle.LIZIZ;
        Intrinsics.checkNotNull(labelText2);
        Intrinsics.checkNotNullParameter(labelText2, "labelText");
        c1053203xP.a.setText(labelText2);
        setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(c1053203xP.getContext(), 4.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1053203xP, layoutParams);
        addView(c1053203xP);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductListCardRecReason(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(16);
    }
}
