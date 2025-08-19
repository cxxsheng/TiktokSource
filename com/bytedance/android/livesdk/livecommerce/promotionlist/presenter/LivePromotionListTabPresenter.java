package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2345521Gkt;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C2344941Gjx;
import X.C2345151GkI;
import X.C2345211GkO;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryRecyclerView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.tab.CategoryExpandView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes48.dex */
public final class LivePromotionListTabPresenter extends AbstractC2345521Gkt {
    public CategoryRecyclerView e;
    public View f;
    public CategoryExpandView g;
    public boolean h;

    @Override // X.AbstractC2345521Gkt
    public final void LLJL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c7__res_0x7f0a18e9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (CategoryRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4mx_res_0x7f0ac6b0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = (CategoryExpandView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c77);
        C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListTabPresenter$init$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2345151GkI) obj).LIZIZ;
            }
        }, new LivePromotionListTabPresenter$init$2(this));
        C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListTabPresenter$init$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2345151GkI) obj).LIZ;
            }
        }, new ALambdaS935S0100000_51(this, 86));
        C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListTabPresenter$init$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2345151GkI) obj).LJIIJ);
            }
        }, new ALambdaS933S0100000_49(this, 126));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2345211GkO.class), new LivePromotionListTabPresenter$init$7(this));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344941Gjx.class), new ALambdaS935S0100000_51(this, 88));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListTabPresenter(Fragment fragment, String str) {
        super(fragment, str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
