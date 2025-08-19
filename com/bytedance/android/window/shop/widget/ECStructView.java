package com.bytedance.android.window.shop.widget;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.widget.ECStructView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public abstract class ECStructView extends LinearLayout {
    public static final int b = C357840Dtj.LIZIZ(12);
    public static final int c = C357840Dtj.LIZIZ(9);
    public static final int d = C357840Dtj.LIZIZ(9);
    public int a;

    public abstract StructType[][] LIZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StructType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StructType[] $VALUES;
        public static final StructType A;
        public static final StructType B;
        public static final StructType C;
        public static final StructType D;
        public static final StructType E;
        public static final StructType INNER_FLOW_PRODUCT_CARD;
        public static final StructType INNER_FLOW_VIDEO_CARD;
        public final int drawableRes;

        public static EnumEntries<StructType> getEntries() {
            return $ENTRIES;
        }

        public final int getDrawableRes() {
            return this.drawableRes;
        }

        public static StructType[] values() {
            return (StructType[]) $VALUES.clone();
        }

        static {
            StructType structType = new StructType("A", 0, R.drawable.__res_0x7f081ae0);
            A = structType;
            StructType structType2 = new StructType("B", 1, R.drawable.__res_0x7f081ade);
            B = structType2;
            StructType structType3 = new StructType("C", 2, R.drawable.__res_0x7f081adf);
            C = structType3;
            StructType structType4 = new StructType("D", 3, R.drawable.__res_0x7f081ae1);
            D = structType4;
            StructType structType5 = new StructType("E", 4, R.drawable.__res_0x7f081b46);
            E = structType5;
            StructType structType6 = new StructType("INNER_FLOW_PRODUCT_CARD", 5, R.drawable.__res_0x7f081ac9);
            INNER_FLOW_PRODUCT_CARD = structType6;
            StructType structType7 = new StructType("INNER_FLOW_VIDEO_CARD", 6, R.drawable.__res_0x7f081aca);
            INNER_FLOW_VIDEO_CARD = structType7;
            StructType[] structTypeArr = {structType, structType2, structType3, structType4, structType5, structType6, structType7};
            $VALUES = structTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(structTypeArr);
        }

        public static StructType valueOf(String str) {
            return (StructType) Enum.valueOf(StructType.class, str);
        }

        public StructType(String str, int i, int i2) {
            this.drawableRes = i2;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (getVisibility() == 0) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.ECStructView", "com_bytedance_android_window_shop_widget_ECStructView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStructView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08Sv
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int i;
                int i2;
                if (this.a.getWidth() > 0) {
                    ECStructView eCStructView = this.a;
                    if (eCStructView.a != eCStructView.getWidth()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
                        ECStructView eCStructView2 = this.a;
                        int width = eCStructView2.getWidth();
                        ECStructView.StructType[][] structTypeArrLIZ = eCStructView2.LIZ();
                        if (structTypeArrLIZ != null && structTypeArrLIZ.length != 0) {
                            int length = width / structTypeArrLIZ.length;
                            int length2 = structTypeArrLIZ.length;
                            for (int i3 = 0; i3 < length2; i3++) {
                                ECStructView.StructType[] structTypeArr = structTypeArrLIZ[i3];
                                Context context2 = eCStructView2.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                LinearLayout linearLayout = new LinearLayout(context2, i3, structTypeArrLIZ.length) { // from class: X.08K6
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
                                                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.ECStructView$StructSideView", "com_bytedance_android_window_shop_widget_ECStructView$StructSideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                            return zBooleanValue;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(context2);
                                        Intrinsics.checkNotNullParameter(context2, "context");
                                        setOrientation(1);
                                        if (i == 1) {
                                            int i4 = ECStructView.b;
                                            setPadding(i4, 0, i4, 0);
                                        } else if (i3 == 0) {
                                            setPadding(ECStructView.b, 0, ECStructView.c / 2, 0);
                                        } else {
                                            setPadding(ECStructView.c / 2, 0, ECStructView.b, 0);
                                        }
                                    }
                                };
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(length, -1));
                                for (ECStructView.StructType type : structTypeArr) {
                                    int length3 = structTypeArrLIZ.length;
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    ImageView imageView = new ImageView(linearLayout.getContext());
                                    Drawable drawable = ResourcesCompat.getDrawable(imageView.getResources(), type.getDrawableRes(), null);
                                    if (drawable != null) {
                                        imageView.setImageDrawable(drawable);
                                        if (length3 == 2) {
                                            i2 = length - ECStructView.b;
                                            i = ECStructView.c / 2;
                                        } else {
                                            i = ECStructView.b * 2;
                                            i2 = length;
                                        }
                                        int i4 = i2 - i;
                                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, (drawable.getIntrinsicHeight() * i4) / drawable.getIntrinsicWidth());
                                        layoutParams.setMargins(0, 0, 0, ECStructView.d);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                                    }
                                    linearLayout.addView(imageView);
                                }
                                eCStructView2.addView(linearLayout);
                            }
                        }
                        ECStructView eCStructView3 = this.a;
                        eCStructView3.a = eCStructView3.getWidth();
                    }
                }
            }
        });
    }
}
