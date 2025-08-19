package com.bytedance.android.window.shop.widget.childcategory;

import X.C608280Nmh;
import X.InterfaceC606600Njz;
import com.bytedance.android.window.shop.repository.tab.entity.WindowChildCategoryVO;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class HorizontalWeightedGroupView$bindData$1$1$1 extends FunctionReferenceImpl implements Function2<WindowChildCategoryVO.ChildCategoryVO, Boolean, Unit> {
    public HorizontalWeightedGroupView$bindData$1$1$1(Object obj) {
        super(2, obj, HorizontalWeightedGroupView.class, "onSelectionChanged", "onSelectionChanged(Lcom/bytedance/android/window/shop/repository/tab/entity/WindowChildCategoryVO$ChildCategoryVO;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(WindowChildCategoryVO.ChildCategoryVO childCategoryVO, Boolean bool) {
        invoke(childCategoryVO, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(WindowChildCategoryVO.ChildCategoryVO childCategoryVO, boolean z) {
        HorizontalWeightedGroupView horizontalWeightedGroupView = (HorizontalWeightedGroupView) this.receiver;
        if (!z) {
            InterfaceC606600Njz interfaceC606600Njz = horizontalWeightedGroupView.b;
            if (interfaceC606600Njz != null) {
                interfaceC606600Njz.LIZ(null);
                return;
            }
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) horizontalWeightedGroupView.c).entrySet()) {
            WindowChildCategoryVO.ChildCategoryVO childCategoryVO2 = (WindowChildCategoryVO.ChildCategoryVO) entry.getKey();
            C608280Nmh c608280Nmh = (C608280Nmh) entry.getValue();
            if (!Intrinsics.areEqual(childCategoryVO2, childCategoryVO)) {
                childCategoryVO2.setSelected(false);
                c608280Nmh.LIZ(childCategoryVO2);
            }
        }
        InterfaceC606600Njz interfaceC606600Njz2 = horizontalWeightedGroupView.b;
        if (interfaceC606600Njz2 == null) {
            return;
        }
        interfaceC606600Njz2.LIZ(childCategoryVO);
    }
}
