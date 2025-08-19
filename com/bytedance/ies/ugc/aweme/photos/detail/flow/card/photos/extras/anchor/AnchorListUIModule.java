package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor;

import X.C1071500dsf;
import X.C1071570dsm;
import X.InterfaceC1071520dsh;
import android.util.TypedValue;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class AnchorListUIModule extends ResIdUIModule implements InterfaceC1071520dsh {
    public static final int c = Math.min(ScreenUtils.getScreenWidth(), ScreenUtils.getScreenHeight()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 260, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final /* synthetic */ C1071500dsf a;
    public final C1071570dsm b;

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27e2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AnchorListUIModule";
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return PhotosExtrasItem.ANCHOR_LIST.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AnchorListPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicAnchorUIModule());
        arrayList.add(new GoodsAnchorUIModule(this.b));
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, this.a.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorListUIModule(C1071570dsm cardConfig) {
        super((ConstraintLayout.LayoutParams) null, 3);
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        this.a = new C1071500dsf();
        this.b = cardConfig;
    }
}
