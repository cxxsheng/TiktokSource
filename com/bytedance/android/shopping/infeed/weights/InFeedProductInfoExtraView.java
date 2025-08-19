package com.bytedance.android.shopping.infeed.weights;

import X.C0BPD;
import X.C0XNL;
import X.C337620D5h;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InFeedProductInfoExtraView extends LinearLayout {
    public final LinkedList<TextView> a;
    public final Lazy b;

    private final boolean getInfoViewFixDisable() {
        return ((Boolean) this.b.getValue()).booleanValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.wei.InFeedProductInfoExtraView", "com_bytedance_android_shopping_infeed_weights_InFeedProductInfoExtraView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(List infoList) {
        TextView textView;
        int color;
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        for (Object obj : ViewKt.getChildren(this)) {
            if (obj instanceof TextView) {
                this.a.offer(obj);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ArrayList arrayList = (ArrayList) infoList;
        if (arrayList.isEmpty()) {
            setVisibility(8);
            return;
        }
        if (!getInfoViewFixDisable()) {
            setVisibility(0);
        }
        int i = 0;
        for (Object obj2 : infoList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0BPD c0bpd = (C0BPD) obj2;
            if (C337620D5h.LIZJ(c0bpd.LIZ)) {
                if (!(!this.a.isEmpty()) || (textView = this.a.poll()) == null) {
                    textView = new TextView(getContext());
                }
                textView.setIncludeFontPadding(false);
                textView.setGravity(17);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i == 0) {
                    layoutParams.rightMargin = C357840Dtj.LIZIZ(6);
                } else if (i == arrayList.size() - 1) {
                    layoutParams.leftMargin = C357840Dtj.LIZIZ(6);
                } else {
                    layoutParams.leftMargin = C357840Dtj.LIZIZ(6);
                    layoutParams.rightMargin = C357840Dtj.LIZIZ(6);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                textView.setMaxLines(1);
                textView.setTextSize(1, 12.0f);
                int i3 = c0bpd.LIZIZ;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 4) {
                            ResourceHelper.Companion companion = ResourceHelper.Companion;
                            Context context = textView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            color = companion.getColor(context, R.color.__res_0x7f06196e);
                        } else {
                            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                            Context context2 = textView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            color = companion2.getColor(context2, R.color.__res_0x7f0619a1);
                        }
                    } else {
                        ResourceHelper.Companion companion3 = ResourceHelper.Companion;
                        Context context3 = textView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        color = companion3.getColor(context3, R.color.__res_0x7f0619a1);
                    }
                } else {
                    ResourceHelper.Companion companion4 = ResourceHelper.Companion;
                    Context context4 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    color = companion4.getColor(context4, R.color.__res_0x7f061978);
                }
                textView.setTextColor(color);
                textView.setText(c0bpd.LIZ);
                addView(textView);
            }
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InFeedProductInfoExtraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedList<>();
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(402));
        setOrientation(0);
        setShowDividers(2);
        setDividerDrawable(ResourceHelper.Companion.getDrawable(context, R.drawable.__res_0x7f085b51));
        setDividerPadding(C357840Dtj.LIZIZ(6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        int i4;
        int i5;
        int iLIZIZ;
        int i6;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (Object obj : ViewKt.getChildren(this)) {
            int i10 = i8 + 1;
            if (i8 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            view.measure(View.MeasureSpec.makeMeasureSpec(size, 0), i2);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (i8 == 0) {
                int measuredWidth = view.getMeasuredWidth();
                if (marginLayoutParams != null) {
                    i6 = marginLayoutParams.leftMargin;
                } else {
                    i6 = 0;
                }
                i5 = measuredWidth + i6;
                if (marginLayoutParams != null) {
                    iLIZIZ = marginLayoutParams.rightMargin;
                } else {
                    iLIZIZ = 0;
                }
            } else {
                int measuredWidth2 = view.getMeasuredWidth();
                if (marginLayoutParams != null) {
                    i3 = marginLayoutParams.leftMargin;
                } else {
                    i3 = 0;
                }
                int i11 = measuredWidth2 + i3;
                if (marginLayoutParams != null) {
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    i4 = 0;
                }
                i5 = i11 + i4;
                iLIZIZ = C357840Dtj.LIZIZ(9);
            }
            i9 += i5 + iLIZIZ;
            if (i9 > size) {
                view.setVisibility(8);
            } else {
                i7 = i9;
            }
            i8 = i10;
        }
        setMeasuredDimension(i7, getMeasuredHeight());
    }
}
