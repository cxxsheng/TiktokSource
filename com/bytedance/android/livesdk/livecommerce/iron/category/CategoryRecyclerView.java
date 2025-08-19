package com.bytedance.android.livesdk.livecommerce.iron.category;

import X.C05TS;
import X.C0XNL;
import X.C2345571Gky;
import X.C2345581Gkz;
import Y.ASListenerS4S0000000_14;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class CategoryRecyclerView extends RecyclerView {
    public C2345581Gkz a;
    public int b;

    public final void LJJ() {
        if (getItemDecorationCount() > 0) {
            try {
                for (int itemDecorationCount = getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                    removeItemDecoration(getItemDecorationAt(itemDecorationCount));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.cat.cat6", "cledec9", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    public final long getCurrentVisibleWidth() {
        LinearLayoutManager linearLayoutManager;
        int iFindLastVisibleItemPosition;
        int width;
        try {
            if (getLayoutManager() instanceof LinearLayoutManager) {
                RecyclerView.LayoutManager layoutManager = getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    linearLayoutManager = (LinearLayoutManager) layoutManager;
                } else {
                    linearLayoutManager = null;
                }
                int i = 0;
                if (linearLayoutManager != null) {
                    iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    if (iFindLastVisibleItemPosition >= 0) {
                    }
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                long j = 0;
                while (true) {
                    View childAt = getChildAt(i);
                    if (childAt != null) {
                        if (this.b == 2) {
                            width = childAt.getWidth();
                        } else {
                            width = childAt.getWidth() + UtilityKotlinExtentionsKt.LIZJ(8);
                        }
                        j += width;
                    }
                    if (i != iFindLastVisibleItemPosition) {
                        i++;
                    } else {
                        return j;
                    }
                }
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.cat.cat6", "gcuviswid1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return 0L;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() throws JSONException {
        List<String> list;
        super.onDetachedFromWindow();
        C2345581Gkz c2345581Gkz = this.a;
        if (c2345581Gkz != null && (list = CollectionsKt___CollectionsKt.toList(c2345581Gkz.k)) != null) {
            for (String str : list) {
                if (str != null) {
                    ECSPService eCSPService = ECSPService.INSTANCE;
                    JSONObject jSONObjectOrNull = ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull(eCSPService.getString("ec_live_tab_enhance_control_show", ""));
                    if (jSONObjectOrNull == null) {
                        jSONObjectOrNull = new JSONObject();
                    }
                    jSONObjectOrNull.put(str, 1);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    eCSPService.putString("ec_live_tab_enhance_control_show", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        }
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.cat.cat6", "com_bytedance_android_livesdk_livecommerce_iron_category_CategoryRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJLI(Function1<? super PromotionCategory, Unit> tabChangedCallback) {
        PromotionCategory promotionCategoryLLLLJI;
        PromotionCategory promotionCategoryLLLLJI2;
        C2345581Gkz c2345581Gkz;
        Intrinsics.checkNotNullParameter(tabChangedCallback, "tabChangedCallback");
        scrollToPosition(0);
        C2345581Gkz c2345581Gkz2 = this.a;
        if (c2345581Gkz2 != null && (promotionCategoryLLLLJI2 = c2345581Gkz2.LLLLJI()) != null) {
            C2345571Gky c2345571Gky = PromotionCategory.Companion;
            String uniqueIndex = promotionCategoryLLLLJI2.getUniqueIndex();
            c2345571Gky.getClass();
            if ((!C2345571Gky.LIZIZ(uniqueIndex)) && (c2345581Gkz = this.a) != null) {
                PromotionCategory promotionCategory = (PromotionCategory) CollectionsKt___CollectionsKt.getOrNull(c2345581Gkz.f, c2345581Gkz.h);
                if (promotionCategory != null) {
                    promotionCategory.setSelected(false);
                }
                c2345581Gkz.notifyItemChanged(c2345581Gkz.h);
                Iterator<PromotionCategory> it = c2345581Gkz.f.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        PromotionCategory next = it.next();
                        C2345571Gky c2345571Gky2 = PromotionCategory.Companion;
                        String uniqueIndex2 = next.getUniqueIndex();
                        c2345571Gky2.getClass();
                        if (C2345571Gky.LIZIZ(uniqueIndex2)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() >= 0) {
                    int iIntValue = numValueOf.intValue();
                    c2345581Gkz.f.get(iIntValue).setSelected(true);
                    c2345581Gkz.notifyItemChanged(iIntValue);
                }
            }
        }
        C2345581Gkz c2345581Gkz3 = this.a;
        if (c2345581Gkz3 != null && (promotionCategoryLLLLJI = c2345581Gkz3.LLLLJI()) != null) {
            tabChangedCallback.invoke(promotionCategoryLLLLJI);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        addItemDecoration(new C05TS(UtilityKotlinExtentionsKt.LIZJ(8), 0, null, null, null, null, null, null, 252));
        setFocusableInTouchMode(false);
        setHasFixedSize(true);
        addOnScrollListener(new ASListenerS4S0000000_14(0));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CategoryLineaLayoutManager categoryLineaLayoutManager = new CategoryLineaLayoutManager(context2);
        categoryLineaLayoutManager.setOrientation(0);
        setLayoutManager(categoryLineaLayoutManager);
    }
}
