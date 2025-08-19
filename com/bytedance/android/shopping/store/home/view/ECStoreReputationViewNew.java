package com.bytedance.android.shopping.store.home.view;

import X.C0XNL;
import X.C357840Dtj;
import X.C600740NaX;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.entity.ECShopSellingPointDTO;
import com.bytedance.android.shopping.store.home.entity.WelfareCorpLabelDTO;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ECStoreReputationViewNew extends LinearLayout {
    public ECDraweeView a;
    public TextView b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public LinearLayout f;
    public ECStoreXzgLevelView g;
    public ECStoreExperienceScoreView h;
    public TextView i;
    public ECTagListView j;
    public ECTagListView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7248m;
    public View n;
    public TextView o;
    public View p;
    public final List<TextView> q;
    public final Map<String, String> r;
    public float s;

    public final float getCollapse() {
        return this.s;
    }

    public final void setXzgViewCollapse(float f) {
        ECStoreXzgLevelView eCStoreXzgLevelView = this.g;
        if (eCStoreXzgLevelView != null) {
            eCStoreXzgLevelView.setCollapse(f);
        }
    }

    public final void setCollapse(float f) {
        if (this.s != f && this.f7248m) {
            this.s = f;
            int iBlendARGB = ColorUtils.blendARGB(1946157055, 1930827811, f);
            TextView textView = this.i;
            if (textView != null) {
                textView.setTextColor(iBlendARGB);
            }
        }
    }

    public final void setCommonEventParams(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((LinkedHashMap) this.r).clear();
        this.r.putAll(params);
    }

    public final void LIZIZ(List list) {
        ECUrlModel eCUrlModel;
        if (list != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            ECDraweeView eCDraweeView = this.a;
            if (eCDraweeView != null) {
                eCDraweeView.setVisibility(0);
            }
            ECDraweeView eCDraweeView2 = this.a;
            if (eCDraweeView2 != null) {
                ExtensionsKt.LJ(ImageHelper.INSTANCE, eCDraweeView2, eCUrlModel);
                return;
            }
            return;
        }
        ECDraweeView eCDraweeView3 = this.a;
        if (eCDraweeView3 == null) {
            return;
        }
        eCDraweeView3.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ECStoreReputationViewNew", "com_bytedance_android_shopping_store_home_view_ECStoreReputationViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreReputationViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(16);
        setDividerDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f0819a2));
        setShowDividers(2);
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ebc, this, true);
        this.q = new ArrayList();
        this.r = new LinkedHashMap();
    }

    public final void LIZ(WelfareCorpLabelDTO welfareCorpLabelDTO, boolean z) {
        boolean hasReportShow;
        if (welfareCorpLabelDTO == null) {
            return;
        }
        ECTagListDTO welfareCorpLabelReal = welfareCorpLabelDTO.getWelfareCorpLabelReal();
        if (welfareCorpLabelReal != null) {
            hasReportShow = welfareCorpLabelReal.getHasReportShow();
        } else {
            hasReportShow = false;
        }
        if (z) {
            welfareCorpLabelDTO.setWelfareCorpLabelReal(welfareCorpLabelDTO.getWelfareCorpLabelLiving());
        } else {
            welfareCorpLabelDTO.setWelfareCorpLabelReal(welfareCorpLabelDTO.getWelfareCorpLabelNormal());
        }
        ECTagListDTO welfareCorpLabelReal2 = welfareCorpLabelDTO.getWelfareCorpLabelReal();
        if (welfareCorpLabelReal2 != null) {
            welfareCorpLabelReal2.setHasReportShow(hasReportShow);
        }
        ECTagListDTO welfareCorpLabelReal3 = welfareCorpLabelDTO.getWelfareCorpLabelReal();
        if (welfareCorpLabelReal3 != null) {
            ECTagListView eCTagListView = this.k;
            if (eCTagListView != null) {
                eCTagListView.setVisibility(0);
            }
            ECTagListView eCTagListView2 = this.k;
            if (eCTagListView2 != null) {
                eCTagListView2.LIZ(welfareCorpLabelReal3, null, this.r, null, null, null);
            }
        }
    }

    public final void LIZJ(List<ECShopSellingPointDTO> pointTagList, C600740NaX c600740NaX) {
        String strLIZJ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(pointTagList, "pointTagList");
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(pointTagList.size(), 2);
        for (int i = 0; i < iCoerceAtMost; i++) {
            ECShopSellingPointDTO eCShopSellingPointDTO = pointTagList.get(i);
            TextView textView = (TextView) ((ArrayList) this.q).get(i);
            textView.setVisibility(0);
            textView.setPadding(C357840Dtj.LIZIZ(4), 0, C357840Dtj.LIZIZ(4), 0);
            textView.setText(eCShopSellingPointDTO.getText());
            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
            String strLIZIZ = null;
            if (c600740NaX != null) {
                strLIZJ = c600740NaX.LIZJ();
            } else {
                strLIZJ = null;
            }
            eCColorUtils.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(strLIZJ);
            if (numLIZIZ != null) {
                textView.setTextColor(numLIZIZ.intValue());
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (c600740NaX != null) {
                strLIZ = c600740NaX.LIZ();
            } else {
                strLIZ = null;
            }
            Integer numLIZIZ2 = ECColorUtils.LIZIZ(strLIZ);
            if (numLIZIZ2 != null) {
                gradientDrawable.setColor(numLIZIZ2.intValue());
            }
            if (c600740NaX != null) {
                strLIZIZ = c600740NaX.LIZIZ();
            }
            Integer numLIZIZ3 = ECColorUtils.LIZIZ(strLIZIZ);
            if (numLIZIZ3 != null) {
                gradientDrawable.setStroke(C357840Dtj.LIZIZ(Double.valueOf(0.5d)), numLIZIZ3.intValue());
            }
            gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(3));
            ViewCompat.setBackground(textView, gradientDrawable);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        int iCoerceAtLeast = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 0) {
                measureChild(childAt, i, i2);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                if (i4 > 0) {
                    measuredWidth += C357840Dtj.LIZIZ(4);
                }
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i6 = measuredWidth + i3;
                if (i6 > (size - getPaddingLeft()) - getPaddingRight()) {
                    childAt.setVisibility(8);
                } else {
                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, measuredHeight);
                    i4++;
                    i3 = i6;
                }
            }
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + i3 + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            size2 = iCoerceAtLeast + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextPaint paint;
        int width;
        TextView textView;
        float fMeasureText;
        super.onLayout(z, i, i2, i3, i4);
        float fMeasureText2 = 0.0f;
        if (((ArrayList) this.q).size() >= 2) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ECUIExtensionsKt.screenSize(context) != null) {
                TextPaint paint2 = ((TextView) ((ArrayList) this.q).get(1)).getPaint();
                String string = ((TextView) ((ArrayList) this.q).get(1)).getText().toString();
                if (paint2 != null) {
                    fMeasureText = paint2.measureText(string);
                } else {
                    fMeasureText = 0.0f;
                }
                if (fMeasureText > ((View) ((ArrayList) this.q).get(1)).getWidth()) {
                    ((View) ((ArrayList) this.q).get(1)).setVisibility(8);
                }
            }
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (ECUIExtensionsKt.screenSize(context2) != null) {
            TextView textView2 = this.e;
            CharSequence text = null;
            if (textView2 != null) {
                paint = textView2.getPaint();
            } else {
                paint = null;
            }
            TextView textView3 = this.e;
            if (textView3 != null) {
                text = textView3.getText();
            }
            String strValueOf = String.valueOf(text);
            if (paint != null) {
                fMeasureText2 = paint.measureText(strValueOf);
            }
            TextView textView4 = this.e;
            if (textView4 != null) {
                width = textView4.getWidth();
            } else {
                width = 0;
            }
            if (fMeasureText2 > width && (textView = this.e) != null) {
                textView.setVisibility(8);
            }
        }
    }
}
