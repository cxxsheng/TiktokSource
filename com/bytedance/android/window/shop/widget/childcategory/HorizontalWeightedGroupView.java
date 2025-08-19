package com.bytedance.android.window.shop.widget.childcategory;

import X.C041F;
import X.C0XNL;
import X.C321390Cc2;
import X.C608280Nmh;
import X.InterfaceC606600Njz;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.repository.tab.entity.WindowChildCategoryVO;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HorizontalWeightedGroupView extends ConstraintLayout {
    public final int a;
    public InterfaceC606600Njz b;
    public final Map<WindowChildCategoryVO.ChildCategoryVO, C608280Nmh> c;

    public final InterfaceC606600Njz getOnSelectionChangedListener() {
        return this.b;
    }

    public final void setOnSelectionChangedListener(InterfaceC606600Njz interfaceC606600Njz) {
        this.b = interfaceC606600Njz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalWeightedGroupView(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackgroundColor(-1);
        this.a = ECDensityUtil.INSTANCE.getDp(7);
        this.c = new LinkedHashMap();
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.childcategory.HorizontalWeightedGroupView", "com_bytedance_android_window_shop_widget_childcategory_HorizontalWeightedGroupView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setConstraintChild(List<? extends View> list) {
        if (list.size() > 1) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(obj);
                if (i != list.size() - 1) {
                    final Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    TextView textView = new TextView(context) { // from class: X.041F
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // android.widget.TextView, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.childcategory.HorizontalWeightedGroupView$GapView", "com_bytedance_android_window_shop_widget_childcategory_HorizontalWeightedGroupView$GapView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                    textView.setId(ViewCompat.generateViewId());
                    SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.window.shop.widget.childcategory.HorizontalWeightedGroupView.fillGapViews()");
                    arrayList.add(textView);
                }
                i = i2;
            }
            list = arrayList;
        }
        int i3 = 0;
        for (Object obj2 : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj2;
            View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(list, i3 - 1);
            View view3 = (View) CollectionsKt___CollectionsKt.getOrNull(list, i4);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -1);
            if (view2 == null) {
                layoutParams.leftToLeft = 0;
            } else {
                layoutParams.leftToRight = view2.getId();
            }
            if (view3 == null) {
                layoutParams.rightToRight = 0;
            } else {
                layoutParams.rightToLeft = view3.getId();
            }
            layoutParams.topToTop = 0;
            layoutParams.bottomToBottom = 0;
            if (view instanceof C041F) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = this.a;
            } else {
                layoutParams.horizontalWeight = 1.0f;
            }
            addView(view, layoutParams);
            i3 = i4;
        }
    }

    public final void D1(List<WindowChildCategoryVO.ChildCategoryVO> subCategoryVOList) {
        C608280Nmh c608280Nmh;
        Intrinsics.checkNotNullParameter(subCategoryVOList, "subCategoryVOList");
        List<View> children = ViewKt.getChildren(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (obj instanceof C608280Nmh) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ((LinkedHashMap) this.c).clear();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(subCategoryVOList, 10));
        for (WindowChildCategoryVO.ChildCategoryVO vo : subCategoryVOList) {
            if (mutableList.isEmpty()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c608280Nmh = new C608280Nmh(context);
            } else {
                c608280Nmh = (C608280Nmh) mutableList.remove(0);
            }
            HorizontalWeightedGroupView$bindData$1$1$1 horizontalWeightedGroupView$bindData$1$1$1 = new HorizontalWeightedGroupView$bindData$1$1$1(this);
            c608280Nmh.getClass();
            Intrinsics.checkNotNullParameter(vo, "vo");
            c608280Nmh.LIZ(vo);
            C321390Cc2.LIZIZ(c608280Nmh, 1000L, "window_child_category", new ALambdaS237S0300000_14(vo, (WindowChildCategoryVO.ChildCategoryVO) horizontalWeightedGroupView$bindData$1$1$1, (Function2<? super WindowChildCategoryVO.ChildCategoryVO, ? super Boolean, Unit>) c608280Nmh, (C608280Nmh) 50));
            c608280Nmh.setId(ViewCompat.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(c608280Nmh, "com.bytedance.android.window.shop.widget.childcategory.HorizontalWeightedGroupView.bindData()");
            this.c.put(vo, c608280Nmh);
            arrayList2.add(c608280Nmh);
        }
        setConstraintChild(arrayList2);
    }
}
