package com.bytedance.android.shopping.feed.fullproductinflow.view.sellingpointview;

import X.C0DCA;
import X.C0DDJ;
import X.C0DDK;
import X.C0DDQ;
import X.C0DE8;
import X.C0DU9;
import X.C0XNL;
import X.C1886380z4z;
import X.C321390Cc2;
import X.C337470D4s;
import X.C338980DAn;
import X.C339620DCz;
import X.C357840Dtj;
import Y.ACallableS0S0700000_7;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.SellPointTagType;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.utils.EventPostUtils;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class InflowFullSellingPointView extends LinearLayout implements C0DDQ {
    public Integer a;
    public Integer b;
    public Float c;
    public Integer d;
    public C339620DCz e;
    public List<C0DDJ> f;
    public boolean g;

    private final int getDefaultColor() {
        Integer num = this.b;
        if (num != null) {
            int iIntValue = num.intValue();
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return companion.getColor(context, iIntValue);
        }
        ResourceHelper.Companion companion2 = ResourceHelper.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return companion2.getColor(context2, R.color.__res_0x7f060aff);
    }

    private final View getSeparatorView() {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        float f = 6;
        C0DU9.LJ(view, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        view.setBackgroundColor(getDefaultColor());
        view.setTag("separator");
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v67, types: [T, java.lang.Object, java.lang.String] */
    @Override // X.C0DDQ
    public final void LIZIZ() {
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        AnchorV3Param anchorV3ParamLIZ;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        String eComEntranceForm;
        String promotionId;
        Integer promotionSource;
        String str;
        String string;
        String productId;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        Integer rank;
        String logExtra;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectOrNull2;
        if (this.g) {
            InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C339620DCz c339620DCz = this.e;
            inflowFullProductTracker.getClass();
            if (c339620DCz != null && (productCardViewModel = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJIJI) != null && (anchorV3ParamLIZ = productCardViewModel.LIZ()) != null && (promotionLJFF = c0de8LIZIZ.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                String str2 = "";
                objectRef.element = "";
                String entranceInfo = anchorV3ParamLIZ.getEntranceInfo();
                if (entranceInfo != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                    String strOptString = jSONObjectOrNull2.optString("product_source_page", "");
                    T t2 = strOptString;
                    if (strOptString == null) {
                        t2 = "";
                    }
                    objectRef.element = t2;
                }
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = "";
                PromotionProductExtraStruct extraInfo = promotionInfo.getExtraInfo();
                if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null) {
                    ?? OptString = jSONObjectOrNull.optString("inflow_list_type", "");
                    Intrinsics.checkNotNullExpressionValue(OptString, "optString(...)");
                    objectRef2.element = OptString;
                    ?? OptString2 = jSONObjectOrNull.optString("rank_id", "");
                    Intrinsics.checkNotNullExpressionValue(OptString2, "optString(...)");
                    objectRef3.element = OptString2;
                }
                if (!C0DCA.LJIJJ()) {
                    Single.fromCallable(new ACallableS0S0700000_7(c339620DCz, c0de8LIZIZ, anchorV3ParamLIZ, promotionInfo, objectRef, objectRef2, objectRef3, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                    return;
                }
                Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
                if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                    C0DDK c0ddk = new C0DDK();
                    c0ddk.a = "product_flow_page";
                    if (c0de8LIZIZ.LJIJJLI) {
                        eComEntranceForm = "guess_you_like";
                    } else {
                        ECLogExtraData logExtraData = anchorV3ParamLIZ.getLogExtraData();
                        if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                            eComEntranceForm = "";
                        }
                    }
                    c0ddk.b = eComEntranceForm;
                    c0ddk.c = String.valueOf(c0de8LIZIZ.LJIL);
                    PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                    if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
                        promotionId = "";
                    }
                    c0ddk.d = promotionId;
                    PromotionProductBaseStruct baseInfo2 = promotionInfo.getBaseInfo();
                    if (baseInfo2 != null) {
                        promotionSource = baseInfo2.getPromotionSource();
                    } else {
                        promotionSource = null;
                    }
                    c0ddk.e = String.valueOf(promotionSource);
                    c0ddk.f = (String) objectRef.element;
                    if (!c0de8LIZIZ.LJIJJLI) {
                        str = "";
                    } else {
                        str = "guess_you_like_product";
                    }
                    c0ddk.g = str;
                    c0ddk.h = "product_card";
                    PromotionProductAuthorEntriesStruct entryInfo = promotionInfo.getEntryInfo();
                    if (entryInfo != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null && (rank = leaderBoardEntry.getRank()) != null) {
                        string = rank.toString();
                    } else {
                        string = null;
                    }
                    c0ddk.i = string;
                    c0ddk.j = (String) objectRef2.element;
                    c0ddk.k = (String) objectRef3.element;
                    PromotionProductBaseStruct baseInfo3 = promotionInfo.getBaseInfo();
                    if (baseInfo3 != null && (productId = baseInfo3.getProductId()) != null) {
                        str2 = productId;
                    }
                    c0ddk.l = str2;
                    c0ddk.appendParam("entrance_info", InflowFullProductTracker.LIZIZ(c339620DCz, InflowFullProductTracker.LIZLLL()));
                    c0ddk.appendParam(InflowFullProductTracker.LIZ(c339620DCz.LIZIZ()));
                    EventPostUtils.LIZ(c0ddk, InflowFullProductTracker.LIZIZ.get(activityFindActivity), false, null);
                    return;
                }
                Single.fromCallable(new ACallableS0S0700000_7(c339620DCz, c0de8LIZIZ, anchorV3ParamLIZ, promotionInfo, objectRef, objectRef2, objectRef3, 3)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
            }
        }
    }

    public void setCustomTextColor(int i) {
        this.b = Integer.valueOf(i);
    }

    public void setCustomTextSize(float f) {
        this.c = Float.valueOf(f);
    }

    public void setCustomTextStyle(int i) {
        this.d = Integer.valueOf(i);
    }

    public void setViewMaxWidth(int i) {
        this.a = Integer.valueOf(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.sel15.inf82", "com_bytedance_android_shopping_feed_fullproductinflow_view_sellingpointview_InflowFullSellingPointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final ECDraweeView LIZJ(ECUrlModel eCUrlModel) {
        int height = eCUrlModel.getHeight();
        int width = eCUrlModel.getWidth();
        if (height != 0 && width != 0) {
            float f = (width * 1.0f) / height;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) (eCDraweeView.getDp(11) * f), eCDraweeView.getDp(11));
            layoutParams.gravity = 16;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
            ImageHelper.LIZIZ(eCDraweeView, eCUrlModel, new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, null, null);
            return eCDraweeView;
        }
        return null;
    }

    public final void LIZ(C339620DCz innerFlowProduct) {
        String strLIZ;
        int iIntValue;
        Object objCreateFailure;
        int defaultColor;
        float fFloatValue;
        LinearLayout.LayoutParams layoutParams;
        ECDraweeView eCDraweeViewLIZJ;
        Integer numLIZJ;
        ECDraweeView eCDraweeViewLIZJ2;
        List list;
        Intrinsics.checkNotNullParameter(innerFlowProduct, "innerFlowProduct");
        ProductCardViewModel productCardViewModel = innerFlowProduct.LJIJI;
        if (productCardViewModel != null && (list = (List) productCardViewModel.LIZ.getValue()) != null) {
            list.add(this);
        }
        this.e = innerFlowProduct;
        List<C0DDJ> listLJIILIIL = innerFlowProduct.LJIILIIL();
        this.f = listLJIILIIL;
        if (listLJIILIIL != null) {
            int size = listLJIILIIL.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                C0DDJ c0ddj = listLJIILIIL.get(i);
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setTag(c0ddj.LJ());
                Integer numLJ = c0ddj.LJ();
                int type = SellPointTagType.RANK_BOARD.getType();
                if (numLJ != null && numLJ.intValue() == type) {
                    this.g = true;
                }
                ECUrlModel eCUrlModelLIZIZ = c0ddj.LIZIZ();
                if (eCUrlModelLIZIZ != null && (eCDraweeViewLIZJ2 = LIZJ(eCUrlModelLIZIZ)) != null) {
                    linearLayout.addView(eCDraweeViewLIZJ2);
                }
                C338980DAn c338980DAnLJI = c0ddj.LJI();
                if (c338980DAnLJI != null) {
                    strLIZ = c338980DAnLJI.LIZ();
                } else {
                    strLIZ = null;
                }
                C338980DAn c338980DAnLJI2 = c0ddj.LJI();
                if (c338980DAnLJI2 != null && (numLIZJ = c338980DAnLJI2.LIZJ()) != null) {
                    iIntValue = numLIZJ.intValue();
                } else {
                    iIntValue = LivePhotoEditExperiments.DEFAULT;
                }
                TextView textView = new TextView(getContext());
                textView.setIncludeFontPadding(z);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                if (strLIZ != null) {
                    try {
                        objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.v.sel15.inf82", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Integer num = (Integer) objCreateFailure;
                    if (num != null) {
                        defaultColor = num.intValue();
                    } else {
                        defaultColor = getDefaultColor();
                    }
                } else {
                    defaultColor = getDefaultColor();
                }
                textView.setTextColor(defaultColor);
                Float f = this.c;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 12.0f;
                }
                textView.setTextSize(1, fFloatValue);
                textView.setMaxLines(1);
                TextPaint paint = textView.getPaint();
                Integer num2 = this.d;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                }
                C337470D4s.LJFF(textView, paint, iIntValue);
                String strLJFF = c0ddj.LJFF();
                if (strLJFF == null) {
                    strLJFF = "";
                }
                textView.setText(strLJFF);
                linearLayout.addView(textView);
                ECUrlModel eCUrlModelLIZJ = c0ddj.LIZJ();
                if (eCUrlModelLIZJ != null && (eCDraweeViewLIZJ = LIZJ(eCUrlModelLIZJ)) != null) {
                    linearLayout.addView(eCDraweeViewLIZJ);
                }
                ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams.gravity = 16;
                }
                C321390Cc2.LIZIZ(linearLayout, null, null, new ALambdaS230S0300000_7(linearLayout, c0ddj, this, 17));
                addView(linearLayout);
                if (i != listLJIILIIL.size() - 1) {
                    addView(getSeparatorView());
                }
                i++;
                z = false;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowFullSellingPointView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(16);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int screenWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        int i4;
        super.onMeasure(i, i2);
        Integer num = this.a;
        if (num != null) {
            screenWidth = num.intValue();
        } else {
            screenWidth = ScreenUtils.getScreenWidth(getContext()) - C357840Dtj.LIZ(40);
        }
        int i5 = 0;
        int i6 = 0;
        for (View view : ViewKt.getChildren(this)) {
            int i7 = i5 + 1;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            measureChild(view, i, i2);
            int measuredWidth = view.getMeasuredWidth();
            if (marginLayoutParams != null) {
                i3 = marginLayoutParams.leftMargin;
            } else {
                i3 = 0;
            }
            int i8 = measuredWidth + i3;
            if (marginLayoutParams != null) {
                i4 = marginLayoutParams.rightMargin;
            } else {
                i4 = 0;
            }
            i6 += i8 + i4;
            if (i6 > screenWidth && i5 > 1) {
                view.setVisibility(8);
                if (Intrinsics.areEqual(view.getTag(), Integer.valueOf(SellPointTagType.RANK_BOARD.getType()))) {
                    this.g = false;
                }
                int i9 = i5 - 1;
                if (Intrinsics.areEqual(ViewKt.getChildren(this).get(i9).getTag(), "separator")) {
                    ViewKt.getChildren(this).get(i9).setVisibility(8);
                }
            }
            i5 = i7;
        }
    }
}
