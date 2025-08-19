package com.ss.android.ugc.aweme.tools.infini.bottombar;

import android.view.View;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes5.dex */
public /* synthetic */ class InfiniMomentStyleBottomBarComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function2<View, View, Unit> {
    public InfiniMomentStyleBottomBarComponent$sceneActions$1$8(Object obj) {
        super(2, obj, InfiniMomentStyleBottomBarComponent.class, "updateBottomPermissionType", "updateBottomPermissionType(Landroid/view/View;Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View view, View view2) {
        invoke2(view, view2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View view, View view2) {
        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = (InfiniMomentStyleBottomBarComponent) this.receiver;
        infiniMomentStyleBottomBarComponent.getClass();
        if (view != null && view2 != null) {
            String editBottomText = ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getEditBottomText(infiniMomentStyleBottomBarComponent.getCreationData());
            BrandService brandService = BrandService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{social_brand} · ");
            sb.append(editBottomText);
            ((TextView) view).setText(brandService.getString(StringBuilderCache.release(sb)));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("{social_brand}");
            sb2.append(editBottomText);
            view2.setContentDescription(brandService.getString(StringBuilderCache.release(sb2)));
        }
    }
}
