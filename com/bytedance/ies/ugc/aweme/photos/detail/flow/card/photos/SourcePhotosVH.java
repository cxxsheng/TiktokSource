package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos;

import X.C1068860doP;
import X.C1070920drj;
import X.C1071660dsv;
import X.C1072130dtg;
import X.C1075010dyK;
import X.C1075030dyM;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.FocusTrigger;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.PhotosExtrasUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.layer.PhotosFLayerUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PhotosPlayerUIModule;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public class SourcePhotosVH extends BasePhotosVH {
    public final OwnerViewModelLazy p;
    public final OwnerViewModelLazy q;

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.BasePhotosVH
    public int getCardType() {
        return 1;
    }

    @Override // X.InterfaceC1071550dsk
    public final QIPresenter uN() {
        return new NestedFocusPresenter();
    }

    @Override // X.AbstractC1078560e43
    public final void onAttach() {
        int i;
        C1071660dsv c1071660dsv = (C1071660dsv) this.p.getValue();
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c1071660dsv.getClass();
        if (c1071660dsv.e <= 0 && (i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tbe).getLayoutParams().height) > 0) {
            c1071660dsv.e = i;
        }
        c1071660dsv.d = new SoftReference<>(itemView);
        c1071660dsv.c.LJIIIIZZ(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1071550dsk
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PhotosPlayerUIModule(LLLLLLLLLL()));
        arrayList.add(new PhotosExtrasUIModule(LLLLLLLLLL()));
        arrayList.add(new PhotosFLayerUIModule());
        return arrayList;
    }

    @Override // X.AbstractC1078560e43
    public final void onDetach() {
        C1075030dyM c1075030dyM = (C1075030dyM) this.j.getValue();
        Pair<Boolean, FocusTrigger> value = c1075030dyM.a.getValue();
        if (value != null && value.getFirst().booleanValue()) {
            c1075030dyM.a.setValue(TuplesKt.to(Boolean.FALSE, FocusTrigger.VH_DETACH));
        }
        C1072130dtg<Boolean> c1072130dtg = c1075030dyM.b;
        Boolean bool = Boolean.FALSE;
        c1072130dtg.LJIIIIZZ(bool);
        Pair<Boolean, FocusTrigger> value2 = c1075030dyM.c.getValue();
        if (value2 != null && value2.getFirst().booleanValue()) {
            c1075030dyM.c.setValue(TuplesKt.to(bool, FocusTrigger.VH_DETACH));
        }
        ((C1070920drj) this.q.getValue()).a.LJIIIIZZ(bool);
        C1071660dsv c1071660dsv = (C1071660dsv) this.p.getValue();
        SoftReference<View> softReference = c1071660dsv.d;
        if (softReference != null) {
            softReference.clear();
            c1071660dsv.d = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SourcePhotosVH(View itemView, C1075010dyK<C1068860doP> vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.p = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 31), null);
        this.q = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1070920drj.class), new ALambdaS855S0100000_24(this, 32), null);
        ViewExKt.LJ(LargeFontStyleHelper.Attr.LJJII(getContext()), itemView);
    }
}
