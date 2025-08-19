package com.bytedance.gamecp.cloudgame_impl.view;

import X.C0XNL;
import X.C1420105aO;
import X.C1420205aP;
import X.C1618880s7X;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes23.dex */
public final class PackageItemView extends LinearLayout {
    public final Lazy a;
    public final Lazy b;

    private final ImageView getMask() {
        return (ImageView) this.b.getValue();
    }

    private final LinearLayout getRrLayout() {
        return (LinearLayout) this.a.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.g.cl.v.PackageItemView", "com_bytedance_gamecp_cloudgame_impl_view_PackageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout.inflate(context, R.layout.__res_0x7f0d1367, this);
        setOrientation(1);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 154));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 153));
    }

    public final void LIZ(List<C1420205aP> propItems, boolean z) {
        List<C1420205aP> listSlice;
        Intrinsics.checkNotNullParameter(propItems, "propItems");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getRrLayout());
        int i = 0;
        if (propItems.size() > 5) {
            listSlice = CollectionsKt___CollectionsKt.slice((List) propItems, new IntRange(0, 4));
        } else {
            listSlice = propItems;
        }
        for (C1420205aP data : listSlice) {
            LinearLayout rrLayout = getRrLayout();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1420105aO c1420105aO = new C1420105aO(context);
            Intrinsics.checkNotNullParameter(data, "data");
            ImageModel imageModel = new ImageModel();
            imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(data.LIZJ));
            C1618880s7X.LIZIZ(c1420105aO.a, imageModel);
            c1420105aO.b.setText(String.valueOf(data.LIZLLL));
            c1420105aO.c.setText(data.LIZIZ);
            rrLayout.addView(c1420105aO, new LinearLayout.LayoutParams(-2, -1));
        }
        if (propItems.size() > 5) {
            LinearLayout rrLayout2 = getRrLayout();
            final Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            rrLayout2.addView(new FrameLayout(context2) { // from class: X.03wP
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context2, null, 0);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    FrameLayout.inflate(context2, R.layout.__res_0x7f0d1369, this);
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
                            CatcherTrace.reportThrowable(e, "c.b.g.cl.v.PackageItemDetailMoreView", "com_bytedance_gamecp_cloudgame_impl_view_PackageItemDetailMoreView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        ImageView mask = getMask();
        if (!z) {
            i = 8;
        }
        mask.setVisibility(i);
    }
}
