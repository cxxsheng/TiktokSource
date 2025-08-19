package com.bytedance.android.shopping.deepfeed.weights;

import X.C0N46;
import X.C0XNL;
import X.C1108004Ex;
import X.C20618315fO;
import X.C20620115fg;
import X.C20620415fj;
import X.C20620815fn;
import X.C20620915fo;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DeepFeedProductAbilityView extends ConstraintLayout {
    public final DeepFeedAbilityComment a;
    public final DeepFeedAbilityCollect b;
    public final DeepFeedProductAbilityBuyAndCart c;
    public final C1108004Ex d;

    public final DeepFeedProductAbilityBuyAndCart getAbilityBuyAndCart() {
        return this.c;
    }

    public final DeepFeedAbilityCollect getAbilityCollect() {
        return this.b;
    }

    public final DeepFeedAbilityComment getAbilityComment() {
        return this.a;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.DeepFeedProductAbilityView", "com_bytedance_android_shopping_deepfeed_weights_DeepFeedProductAbilityView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeepFeedProductAbilityView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(InFeedProductV2 inFeedProductV2, boolean z) {
        int iLIZIZ;
        int iLIZIZ2;
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        long jLongValue;
        long jLongValue2;
        int iAreEqual;
        long jLongValue3;
        long jLongValue4;
        boolean zAreEqual;
        String strLIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZIZ3;
        C20620415fj c20620415fjLIZ;
        Long lLIZIZ;
        Long lLIZ;
        Long lLIZ2;
        Long lLIZIZ2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int iLIZIZ4;
        if (z) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            C1108004Ex c1108004Ex = this.d;
            if (c1108004Ex != null) {
                iLIZIZ4 = c1108004Ex.LIZIZ(60);
            } else {
                iLIZIZ4 = C357840Dtj.LIZIZ(60);
            }
            layoutParams.height = iLIZIZ4;
            setBackgroundResource(R.drawable.__res_0x7f085a5b);
        } else {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            C1108004Ex c1108004Ex2 = this.d;
            if (c1108004Ex2 != null) {
                iLIZIZ = c1108004Ex2.LIZIZ(70);
            } else {
                iLIZIZ = C357840Dtj.LIZIZ(70);
            }
            layoutParams2.height = iLIZIZ;
            setBackgroundResource(R.drawable.__res_0x7f085a5a);
        }
        C1108004Ex c1108004Ex3 = this.d;
        if (c1108004Ex3 != null) {
            iLIZIZ2 = c1108004Ex3.LIZIZ(12);
        } else {
            iLIZIZ2 = C357840Dtj.LIZIZ(12);
        }
        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams2.bottomMargin = iLIZIZ2;
        }
        setPadding(iLIZIZ2, 0, iLIZIZ2, 0);
        if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
            DeepFeedAbilityComment deepFeedAbilityComment = this.a;
            deepFeedAbilityComment.getClass();
            C20620915fo c20620915foLJFF = c20618315fO.LJFF();
            if (c20620915foLJFF != null && (lLIZIZ2 = c20620915foLJFF.LIZIZ()) != null) {
                jLongValue = lLIZIZ2.longValue();
            } else {
                jLongValue = 0;
            }
            C20620115fg c20620115fgLJ = c20618315fO.LJ();
            if (c20620115fgLJ != null && (lLIZ2 = c20620115fgLJ.LIZ()) != null) {
                jLongValue2 = lLIZ2.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (jLongValue >= ImSdkSlowDbOpCostLimitSettings.DEFAULT && jLongValue2 >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                deepFeedAbilityComment.b.setTextSize(1, 9.0f);
            } else {
                deepFeedAbilityComment.b.setTextSize(1, 10.0f);
            }
            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f085b3b);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0N46.LIZIZ(jLongValue));
            sb.append("评价");
            String strRelease = StringBuilderCache.release(sb);
            if (numValueOf != null) {
                deepFeedAbilityComment.a.setImageResource(numValueOf.intValue());
            }
            if (strRelease != null) {
                deepFeedAbilityComment.b.setText(strRelease);
            }
            DeepFeedAbilityCollect deepFeedAbilityCollect = this.b;
            deepFeedAbilityCollect.getClass();
            C20620115fg c20620115fgLJ2 = c20618315fO.LJ();
            if (c20620115fgLJ2 != null) {
                iAreEqual = Intrinsics.areEqual(c20620115fgLJ2.LIZIZ(), Boolean.TRUE);
            } else {
                iAreEqual = 0;
            }
            C20620115fg c20620115fgLJ3 = c20618315fO.LJ();
            if (c20620115fgLJ3 != null && (lLIZ = c20620115fgLJ3.LIZ()) != null) {
                jLongValue3 = lLIZ.longValue();
            } else {
                jLongValue3 = 0;
            }
            deepFeedAbilityCollect.c = jLongValue3;
            C20620915fo c20620915foLJFF2 = c20618315fO.LJFF();
            if (c20620915foLJFF2 != null && (lLIZIZ = c20620915foLJFF2.LIZIZ()) != null) {
                jLongValue4 = lLIZIZ.longValue();
            } else {
                jLongValue4 = 0;
            }
            if (deepFeedAbilityCollect.c >= ImSdkSlowDbOpCostLimitSettings.DEFAULT && jLongValue4 >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                deepFeedAbilityCollect.b.setTextSize(1, 9.0f);
            } else {
                deepFeedAbilityCollect.b.setTextSize(1, 10.0f);
            }
            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(deepFeedAbilityCollect.e, iAreEqual);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C0N46.LIZIZ(deepFeedAbilityCollect.c));
            sb2.append("收藏");
            String strRelease2 = StringBuilderCache.release(sb2);
            if (num != null) {
                deepFeedAbilityCollect.a.setImageResource(num.intValue());
            }
            if (strRelease2 != null) {
                deepFeedAbilityCollect.b.setText(strRelease2);
            }
            DeepFeedProductAbilityBuyAndCart deepFeedProductAbilityBuyAndCart = this.c;
            deepFeedProductAbilityBuyAndCart.getClass();
            C20620815fn c20620815fnLIZJ = c20618315fO.LIZJ();
            if (c20620815fnLIZJ != null) {
                zAreEqual = Intrinsics.areEqual(c20620815fnLIZJ.LIZIZ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            C20620815fn c20620815fnLIZJ2 = c20618315fO.LIZJ();
            if (c20620815fnLIZJ2 != null && (c20620415fjLIZ = c20620815fnLIZJ2.LIZ()) != null) {
                strLIZ = c20620415fjLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            ViewGroup.LayoutParams layoutParams4 = deepFeedProductAbilityBuyAndCart.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                C1108004Ex c1108004Ex4 = deepFeedProductAbilityBuyAndCart.c;
                if (c1108004Ex4 != null) {
                    iLIZIZ3 = c1108004Ex4.LIZIZ(13);
                } else {
                    iLIZIZ3 = C357840Dtj.LIZIZ(13);
                }
                marginLayoutParams.topMargin = iLIZIZ3;
            }
            if (zAreEqual && strLIZ != null && strLIZ.length() != 0) {
                deepFeedProductAbilityBuyAndCart.b.setVisibility(0);
                deepFeedProductAbilityBuyAndCart.a.setBackgroundResource(R.drawable.__res_0x7f085a58);
                deepFeedProductAbilityBuyAndCart.a.getLayoutParams().width = C357840Dtj.LIZIZ(108);
            } else {
                deepFeedProductAbilityBuyAndCart.b.setVisibility(8);
                deepFeedProductAbilityBuyAndCart.a.setBackgroundResource(R.drawable.__res_0x7f085a59);
                deepFeedProductAbilityBuyAndCart.a.getLayoutParams().width = C357840Dtj.LIZIZ(225);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepFeedProductAbilityView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = C1108004Ex.LIZJ;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3414, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lq9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DeepFeedAbilityComment) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lq8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DeepFeedAbilityCollect) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lq6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (DeepFeedProductAbilityBuyAndCart) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
