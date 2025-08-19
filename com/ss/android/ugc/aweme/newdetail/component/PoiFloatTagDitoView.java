package com.ss.android.ugc.aweme.newdetail.component;

import X.C0W7D;
import X.C0XNL;
import X.C1909070zfa;
import X.C1909850zgq;
import X.C1911990zkI;
import X.C1914530zoO;
import X.C1915920zqd;
import X.C1IWJ;
import X.C2226408h9;
import X.C510370JtA;
import X.InterfaceC1914640zoZ;
import Y.AObjectS174S0100000_37;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpression;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcTag;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiUgcHorizontalTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS51S2100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class PoiFloatTagDitoView extends BaseDitoView<C1909070zfa> {
    public PoiBundle A;
    public C2226408h9 B;
    public boolean C;
    public final AObjectS174S0100000_37 D;
    public PoiUgcHorizontalTag v;
    public ValueAnimator w;
    public boolean x;
    public String y;
    public PoiDetail z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        getDataCenter().LJJJJZ(1, "live_data_comment_header").removeObserver(this.D);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        PoiUgcFeedHead poiUgcFeedHeadLIZJ;
        final List<PoiUgcTag> tags;
        PoiUgcFeedHead poiUgcFeedHeadLIZJ2;
        String strLIZ;
        C1IWJ c1iwj;
        C1IWJ c1iwj2;
        super.LJJJJI();
        C1909070zfa model = getModel();
        String strLIZ2 = null;
        if (model != null && (poiUgcFeedHeadLIZJ = model.LIZJ()) != null && (tags = poiUgcFeedHeadLIZJ.getTags()) != null) {
            getDataCenter().LJJJJZ(1, "live_data_comment_header").observe(this, this.D);
            PoiUgcHorizontalTag poiUgcHorizontalTag = this.v;
            if (poiUgcHorizontalTag != null) {
                C1909070zfa model2 = getModel();
                if (model2 != null) {
                    poiUgcFeedHeadLIZJ2 = model2.LIZJ();
                } else {
                    poiUgcFeedHeadLIZJ2 = null;
                }
                InterfaceC1914640zoZ interfaceC1914640zoZ = new InterfaceC1914640zoZ() { // from class: com.ss.android.ugc.aweme.newdetail.component.PoiFloatTagDitoView$onBindData$1
                    @Override // X.InterfaceC1914640zoZ
                    public final void LIZ(int i) throws JSONException {
                        PoiUgcSearchOption poiUgcSearchOption;
                        Integer numValueOf;
                        C1909070zfa model3;
                        PoiUgcFeedHead poiUgcFeedHeadLIZJ3;
                        List<PoiUgcTag> tags2;
                        PoiUgcFeedHead poiUgcFeedHeadLIZJ4;
                        List<PoiUgcTag> tags3;
                        PoiUgcFeedHead poiUgcFeedHeadLIZJ5;
                        List<PoiUgcImpression> impressions;
                        int i2 = i;
                        Pair<String, Integer> value = this.LIZ.getDataCenter().LJZ().getValue();
                        int height = 0;
                        if (value != null && value.getSecond().intValue() == 0) {
                            return;
                        }
                        PoiUgcTag poiUgcTag = tags.get(i2);
                        String element = MD5Utils.getMD5String(poiUgcTag.toString());
                        String str = "";
                        if (Intrinsics.areEqual(this.LIZ.y, "")) {
                            PoiFloatTagDitoView poiFloatTagDitoView = this.LIZ;
                            PoiBundle poiBundle = poiFloatTagDitoView.A;
                            if (poiBundle != null && poiBundle.optionType == 0) {
                                poiFloatTagDitoView.getDataCenter().LJJJJZ(1, "poi_ugc_cache_key").setValue(new JSONObject().put("last_cache_key", MD5Utils.getMD5String(String.valueOf(CollectionsKt___CollectionsKt.getOrNull(tags, 0)))));
                            } else {
                                Object obj = null;
                                if (poiBundle != null) {
                                    numValueOf = Integer.valueOf(poiBundle.optionType);
                                } else {
                                    numValueOf = null;
                                }
                                int value2 = PoiUgcSearchOptionType.IMPRESSION.getValue();
                                if (numValueOf != null && numValueOf.intValue() == value2) {
                                    C1909070zfa model4 = this.LIZ.getModel();
                                    if (model4 != null && (poiUgcFeedHeadLIZJ5 = model4.LIZJ()) != null && (impressions = poiUgcFeedHeadLIZJ5.getImpressions()) != null) {
                                        PoiFloatTagDitoView poiFloatTagDitoView2 = this.LIZ;
                                        Iterator<T> it = impressions.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Object next = it.next();
                                            PoiUgcImpression poiUgcImpression = (PoiUgcImpression) next;
                                            PoiBundle poiBundle2 = poiFloatTagDitoView2.A;
                                            if (poiBundle2 != null && poiUgcImpression.getId() == poiBundle2.impressionId) {
                                                obj = next;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    int value3 = PoiUgcSearchOptionType.SORT_BY.getValue();
                                    if (numValueOf != null && numValueOf.intValue() == value3) {
                                        C1909070zfa model5 = this.LIZ.getModel();
                                        if (model5 != null && (poiUgcFeedHeadLIZJ4 = model5.LIZJ()) != null && (tags3 = poiUgcFeedHeadLIZJ4.getTags()) != null) {
                                            PoiFloatTagDitoView poiFloatTagDitoView3 = this.LIZ;
                                            Iterator<T> it2 = tags3.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    break;
                                                }
                                                Object next2 = it2.next();
                                                PoiUgcTag poiUgcTag2 = (PoiUgcTag) next2;
                                                PoiBundle poiBundle3 = poiFloatTagDitoView3.A;
                                                if (poiBundle3 != null && poiUgcTag2.getSortBy() == poiBundle3.sortBy) {
                                                    obj = next2;
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        int value4 = PoiUgcSearchOptionType.FILTER_BY.getValue();
                                        if (numValueOf != null && numValueOf.intValue() == value4 && (model3 = this.LIZ.getModel()) != null && (poiUgcFeedHeadLIZJ3 = model3.LIZJ()) != null && (tags2 = poiUgcFeedHeadLIZJ3.getTags()) != null) {
                                            PoiFloatTagDitoView poiFloatTagDitoView4 = this.LIZ;
                                            Iterator<T> it3 = tags2.iterator();
                                            while (true) {
                                                if (!it3.hasNext()) {
                                                    break;
                                                }
                                                Object next3 = it3.next();
                                                PoiUgcTag poiUgcTag3 = (PoiUgcTag) next3;
                                                PoiBundle poiBundle4 = poiFloatTagDitoView4.A;
                                                if (poiBundle4 != null && poiUgcTag3.getFilterBy() == poiBundle4.filterBy) {
                                                    obj = next3;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                                this.LIZ.getDataCenter().LJJJJZ(1, "poi_ugc_cache_key").setValue(new JSONObject().put("last_cache_key", MD5Utils.getMD5String(String.valueOf(obj))));
                            }
                            PoiBundle poiBundle5 = this.LIZ.A;
                            if (poiBundle5 != null && poiBundle5.ugcSceneType == UgcSceneType.POI.getValue() && i2 == 0) {
                                return;
                            }
                        }
                        if (Intrinsics.areEqual(this.LIZ.y, element)) {
                            PoiUgcTag poiUgcTag4 = (PoiUgcTag) CollectionsKt___CollectionsKt.getOrNull(tags, 0);
                            element = MD5Utils.getMD5String(String.valueOf(poiUgcTag4));
                            Intrinsics.checkNotNull(poiUgcTag4);
                            poiUgcSearchOption = new PoiUgcSearchOption(poiUgcTag4.getOptionType(), poiUgcTag4.getSortBy(), poiUgcTag4.getFilterBy(), 0L);
                            i2 = 0;
                        } else {
                            poiUgcSearchOption = new PoiUgcSearchOption(poiUgcTag.getOptionType(), poiUgcTag.getSortBy(), poiUgcTag.getFilterBy(), 0L);
                        }
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.disableHtmlEscaping();
                        String json = GsonProtectorUtils.toJson(gsonBuilder.create(), new PoiUgcSearchOption[]{poiUgcSearchOption});
                        String strLIZ3 = C1911990zkI.LIZ(this.LIZ.getModel());
                        if (strLIZ3 != null) {
                            str = strLIZ3;
                        }
                        C1915920zqd<C1909850zgq> c1915920zqdLJJIJLIJ = this.LIZ.getDataCenter().LJJIJLIJ();
                        Intrinsics.checkNotNullExpressionValue(element, "element");
                        c1915920zqdLJJIJLIJ.setValue(new C1909850zgq(element, new ALambdaS51S2100000_37(this.LIZ, str, json, 4)));
                        this.LIZ.getDataCenter().LJJJJZ(1, "poi_ugc_cache_key").setValue(new JSONObject().put("last_cache_key", element));
                        MutableLiveData mutableLiveDataLJJJJZ = this.LIZ.getDataCenter().LJJJJZ(1, "top_ugc_recommend_view");
                        JSONObject jSONObject = new JSONObject();
                        PoiUgcHorizontalTag poiUgcHorizontalTag2 = this.LIZ.v;
                        if (poiUgcHorizontalTag2 != null) {
                            height = poiUgcHorizontalTag2.getHeight();
                        }
                        mutableLiveDataLJJJJZ.setValue(jSONObject.put("float_tag_view_height", height));
                        MutableLiveData mutableLiveDataLJJJJZ2 = this.LIZ.getDataCenter().LJJJJZ(1, "MEMORY_UGC_TAG");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("MEMORY_UGC_TAG_TYPE", element);
                        mutableLiveDataLJJJJZ2.setValue(jSONObject2);
                        MutableLiveData mutableLiveDataLJJJJZ3 = this.LIZ.getDataCenter().LJJJJZ(1, "on_select_ugc_tag");
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("data", i2);
                        mutableLiveDataLJJJJZ3.setValue(jSONObject3);
                        MutableLiveData mutableLiveDataLJJJJZ4 = this.LIZ.getDataCenter().LJJJJZ(1, "reset_ugc_impressions_state");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("data", "floatTagClick");
                        mutableLiveDataLJJJJZ4.setValue(jSONObject4);
                        this.LIZ.getDitoViewModel().z.put("current_search_option", poiUgcSearchOption);
                    }
                };
                C2226408h9 c2226408h9 = this.B;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(poiUgcHorizontalTag);
                C1914530zoO c1914530zoO = poiUgcHorizontalTag.b;
                if (c1914530zoO != null) {
                    c1914530zoO.b = tags;
                }
                C1914530zoO c1914530zoO2 = poiUgcHorizontalTag.b;
                if (c1914530zoO2 != null) {
                    c1914530zoO2.d = interfaceC1914640zoZ;
                }
                poiUgcHorizontalTag.addView(poiUgcHorizontalTag.a, new FrameLayout.LayoutParams(-1, -2));
                C1914530zoO c1914530zoO3 = poiUgcHorizontalTag.b;
                if (c1914530zoO3 != null) {
                    c1914530zoO3.f = c2226408h9;
                    c1914530zoO3.g = poiUgcFeedHeadLIZJ2;
                }
                if (c2226408h9 != null && (c1iwj2 = c2226408h9.LIZJ) != null) {
                    strLIZ = c1iwj2.LIZ();
                } else {
                    strLIZ = null;
                }
                if (!TextUtils.isEmpty(strLIZ)) {
                    RecyclerView recyclerView = poiUgcHorizontalTag.a;
                    if (c2226408h9 != null && (c1iwj = c2226408h9.LIZJ) != null) {
                        strLIZ2 = c1iwj.LIZ();
                    }
                    recyclerView.setBackgroundColor(C0W7D.LIZ(strLIZ2));
                } else {
                    poiUgcHorizontalTag.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(poiUgcHorizontalTag.getContext(), R.color.__res_0x7f060226));
                }
            }
            if (!this.C) {
                getDataCenter().LJJJJZ(1, "init_select_tag").observe(this, new C510370JtA(new ALambdaS921S0100000_37(this, 383)));
                this.C = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0190  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiFloatTagDitoView.onCreate():void");
    }

    public final ValueAnimator LJJJJZI(boolean z) {
        final int height;
        PoiUgcHorizontalTag poiUgcHorizontalTag = this.v;
        if (poiUgcHorizontalTag != null) {
            height = poiUgcHorizontalTag.getHeight();
        } else {
            height = 0;
        }
        if (z || (this.w == null && height > 0)) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0zoQ
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    int iFloatValue = (int) (height * (1.0f - ((Float) animatedValue).floatValue()));
                    PoiUgcHorizontalTag poiUgcHorizontalTag2 = this.v;
                    if (poiUgcHorizontalTag2 != null) {
                        poiUgcHorizontalTag2.scrollTo(0, iFloatValue);
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0zoR
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z2) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (z2) {
                        PoiUgcHorizontalTag poiUgcHorizontalTag2 = this.v;
                        if (poiUgcHorizontalTag2 != null) {
                            poiUgcHorizontalTag2.scrollTo(0, height);
                        }
                        PoiUgcHorizontalTag poiUgcHorizontalTag3 = this.v;
                        if (poiUgcHorizontalTag3 != null) {
                            poiUgcHorizontalTag3.setVisibility(4);
                        }
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z2) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (!z2) {
                        PoiUgcHorizontalTag poiUgcHorizontalTag2 = this.v;
                        if (poiUgcHorizontalTag2 != null) {
                            poiUgcHorizontalTag2.scrollTo(0, height);
                        }
                        PoiUgcHorizontalTag poiUgcHorizontalTag3 = this.v;
                        if (poiUgcHorizontalTag3 != null) {
                            poiUgcHorizontalTag3.setVisibility(0);
                        }
                    }
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            this.w = valueAnimatorOfFloat;
        }
        return this.w;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiFloatTagDitoView", "com_ss_android_ugc_aweme_newdetail_component_PoiFloatTagDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFloatTagDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = "";
        this.D = new AObjectS174S0100000_37(this, 68);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LJJJJZI(true);
    }
}
