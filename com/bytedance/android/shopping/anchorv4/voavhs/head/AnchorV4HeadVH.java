package com.bytedance.android.shopping.anchorv4.voavhs.head;

import X.C0D60;
import X.C320660Car;
import X.C321160Cbf;
import X.C321700CcX;
import X.C321940Ccv;
import X.C322320CdX;
import X.C322970Cea;
import X.C329450Cp2;
import X.C333640Cvn;
import X.C337620D5h;
import X.C357840Dtj;
import X.InterfaceC319430CXi;
import X.InterfaceC327120ClH;
import X.InterfaceC328310CnC;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType;
import com.bytedance.android.shopping.anchorv4.voavhs.head.smallmode.AnchorV4SmallTransition;
import com.bytedance.android.shopping.anchorv4.voavhs.head.smallmode.TransSmallComponent;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4HeadVH extends C0D60<AnchorV4HeadVO> implements InterfaceC327120ClH, InterfaceC328310CnC, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final AnchorV4VM d;
    public AnchorV4HeadVO e;
    public final Lazy f;

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.InterfaceC328310CnC
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LJJIJL(int i) {
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onCreate() {
        super.onCreate();
        this.d.vm1(this);
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ExtensionsKt.LIZIZ((ViewGroup) view, this);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onStart() {
        super.onStart();
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        if (((AnchorV4HeadView) view).getSlidesAndIndicatorComponent().C) {
            System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onStop() {
        super.onStop();
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        ((AnchorV4HeadView) view).getSlidesAndIndicatorComponent().getClass();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        HeadViewHolderBuilder headViewHolderBuilder;
        HeadViewHolderBuilder headViewHolderBuilder2;
        super.onDestroy();
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        C321940Ccv slidesAndIndicatorComponent = ((AnchorV4HeadView) view).getSlidesAndIndicatorComponent();
        C321700CcX c321700CcX = slidesAndIndicatorComponent.r;
        if (c321700CcX != null && (headViewHolderBuilder2 = c321700CcX.j) != null) {
            headViewHolderBuilder2.LIZLLL();
        }
        TransSmallComponent transSmallComponent = slidesAndIndicatorComponent.D;
        if (transSmallComponent != null && (headViewHolderBuilder = transSmallComponent.LJII) != null) {
            headViewHolderBuilder.LIZLLL();
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onPause() {
        HeadViewHolderBuilder headViewHolderBuilder;
        HeadViewHolderBuilder headViewHolderBuilder2;
        super.onPause();
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        C321940Ccv slidesAndIndicatorComponent = ((AnchorV4HeadView) view).getSlidesAndIndicatorComponent();
        C321700CcX c321700CcX = slidesAndIndicatorComponent.r;
        if (c321700CcX != null && (headViewHolderBuilder2 = c321700CcX.j) != null) {
            headViewHolderBuilder2.LJ();
        }
        TransSmallComponent transSmallComponent = slidesAndIndicatorComponent.D;
        if (transSmallComponent != null && (headViewHolderBuilder = transSmallComponent.LJII) != null) {
            headViewHolderBuilder.LJ();
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onResume() {
        HeadViewHolderBuilder headViewHolderBuilder;
        HeadViewHolderBuilder headViewHolderBuilder2;
        super.onResume();
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        C321940Ccv slidesAndIndicatorComponent = ((AnchorV4HeadView) view).getSlidesAndIndicatorComponent();
        C321700CcX c321700CcX = slidesAndIndicatorComponent.r;
        if (c321700CcX != null && (headViewHolderBuilder2 = c321700CcX.j) != null) {
            headViewHolderBuilder2.LJFF();
        }
        TransSmallComponent transSmallComponent = slidesAndIndicatorComponent.D;
        if (transSmallComponent != null && (headViewHolderBuilder = transSmallComponent.LJII) != null) {
            headViewHolderBuilder.LJFF();
        }
    }

    @Override // X.InterfaceC328310CnC
    public final void onOffset(float f) {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        ((AnchorV4HeadView) view).LIZIZ(f);
    }

    @Override // X.InterfaceC328310CnC
    public final void g1(boolean z) {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        C321700CcX c321700CcX = ((AnchorV4HeadView) view).getSlidesAndIndicatorComponent().r;
        if (c321700CcX != null) {
            c321700CcX.LJIIJ(z);
        }
    }

    @Override // X.InterfaceC328310CnC
    public final void LLLLILI(boolean z) throws Resources.NotFoundException {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        TransSmallComponent transSmallComponent = ((AnchorV4HeadView) view).getSlidesAndIndicatorComponent().D;
        if (transSmallComponent != null) {
            transSmallComponent.LJI.LIZJ(z);
            if (!transSmallComponent.LIZLLL) {
                AnchorV4SmallTransition anchorV4SmallTransition = transSmallComponent.LJI;
                int scrollX = anchorV4SmallTransition.LIZ.LJJLIIIJJIZ().getScrollX();
                Iterator<T> it = anchorV4SmallTransition.LIZ().iterator();
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        int i3 = i + 1;
                        View view2 = (View) it.next();
                        if (view2.getX() <= 0.0f) {
                            i2++;
                        }
                        if (scrollX <= view2.getX()) {
                            break;
                        } else {
                            i = i3;
                        }
                    } else {
                        i = 0;
                        break;
                    }
                }
                transSmallComponent.LIZIZ.setCurrentItem(i - i2, false);
            }
        }
    }

    public final void h2(List<C321160Cbf> list) throws Resources.NotFoundException {
        LinkedTreeMap<String, Object> trackMeta;
        HeadBusinessMeta businessMeta;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        AnchorV4HeadView anchorV4HeadView = (AnchorV4HeadView) view;
        TagsScrollBoxComponent floatButtonElements = ((AnchorV4HeadVO) getItem()).getFloatButtonElements();
        AnchorV4VM anchorV4VM = this.d;
        C322320CdX c322320CdXSl1 = anchorV4VM.sl1();
        C329450Cp2 c329450Cp2 = (C329450Cp2) this.d.Z.getValue();
        AnchorV4HeadMeta headMeta = ((AnchorV4HeadVO) getItem()).getHeadMeta();
        if (headMeta != null) {
            trackMeta = headMeta.getTrackMeta();
        } else {
            trackMeta = null;
        }
        AnchorV4HeadMeta headMeta2 = ((AnchorV4HeadVO) getItem()).getHeadMeta();
        if (headMeta2 != null) {
            businessMeta = headMeta2.getBusinessMeta();
        } else {
            businessMeta = null;
        }
        anchorV4HeadView.LIZ(null, list, floatButtonElements, anchorV4VM, c322320CdXSl1, c329450Cp2, trackMeta, businessMeta);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) throws Resources.NotFoundException {
        String productId;
        LinkedTreeMap<String, Object> trackMeta;
        AnchorV4HeadVO item = (AnchorV4HeadVO) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView");
        AnchorV4HeadView anchorV4HeadView = (AnchorV4HeadView) view;
        CommonMeta commonMetaBl1 = this.d.bl1();
        HeadBusinessMeta businessMeta = null;
        if (commonMetaBl1 != null) {
            productId = commonMetaBl1.getProductId();
        } else {
            productId = null;
        }
        List<C321160Cbf> listExtractHeadViewNodeGroupList = item.extractHeadViewNodeGroupList(productId);
        TagsScrollBoxComponent floatButtonElements = item.getFloatButtonElements();
        AnchorV4VM anchorV4VM = this.d;
        C322320CdX c322320CdXSl1 = anchorV4VM.sl1();
        C329450Cp2 c329450Cp2 = (C329450Cp2) this.d.Z.getValue();
        AnchorV4HeadMeta headMeta = item.getHeadMeta();
        if (headMeta != null) {
            trackMeta = headMeta.getTrackMeta();
        } else {
            trackMeta = null;
        }
        AnchorV4HeadMeta headMeta2 = item.getHeadMeta();
        if (headMeta2 != null) {
            businessMeta = headMeta2.getBusinessMeta();
        }
        anchorV4HeadView.LIZ(item, listExtractHeadViewNodeGroupList, floatButtonElements, anchorV4VM, c322320CdXSl1, c329450Cp2, trackMeta, businessMeta);
        this.e = item;
        View view2 = this.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ExtensionsKt.LJ((ViewGroup) view2, this);
        VisibleLogManager.LIZ(this.c, this, item);
        this.d.bm1(new Function1<SkuProductDetailInfo, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVH$listenDetailInfoChange$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SkuProductDetailInfo skuProductDetailInfo) throws Resources.NotFoundException {
                SkuProductDetailInfo skuProductDetailInfo2 = skuProductDetailInfo;
                String productId2 = null;
                if (skuProductDetailInfo2 != null) {
                    String skuBigImageUrl = skuProductDetailInfo2.getSkuBigImageUrl();
                    if (skuBigImageUrl != null && C337620D5h.LIZJ(skuBigImageUrl)) {
                        AnchorV4VM anchorV4VM2 = this.this$0.d;
                        if (!anchorV4VM2.p1) {
                            CommonMeta commonMetaBl12 = anchorV4VM2.bl1();
                            if (commonMetaBl12 != null) {
                                productId2 = commonMetaBl12.getChoosePanelText();
                            }
                            if (C337620D5h.LIZJ(productId2)) {
                                AnchorV4HeadVH anchorV4HeadVH = this.this$0;
                                String strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f113795);
                                String type = HeadViewType.PICTURE.getType();
                                ECUrlModel eCUrlModel = new ECUrlModel();
                                eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(skuBigImageUrl));
                                eCUrlModel.setUri(skuBigImageUrl);
                                anchorV4HeadVH.h2(CollectionsKt__CollectionsJVMKt.listOf(new C321160Cbf(strLIZJ, "0", null, CollectionsKt__CollectionsJVMKt.listOf(new C320660Car(type, eCUrlModel, null, null, null, null, null, null, null, null, "0", null, null, null, null, null, null, null, null, null, null, false, null, -4100, 7)), false, 24)));
                            }
                        }
                    }
                } else {
                    AnchorV4HeadVH anchorV4HeadVH2 = this.this$0;
                    AnchorV4HeadVO anchorV4HeadVO = (AnchorV4HeadVO) anchorV4HeadVH2.getItem();
                    CommonMeta commonMetaBl13 = this.this$0.d.bl1();
                    if (commonMetaBl13 != null) {
                        productId2 = commonMetaBl13.getProductId();
                    }
                    anchorV4HeadVH2.h2(anchorV4HeadVO.extractHeadViewNodeGroupList(productId2));
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
        ((C322970Cea) this.f.getValue()).G(action, obj);
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        ((C322970Cea) this.f.getValue()).h0(view, action, obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnchorV4HeadVH(ViewGroup viewGroup, VisibleLogManager logManager, AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new AnchorV4HeadView(context), false);
        this.b = viewGroup;
        this.c = logManager;
        this.d = anchorV4VM;
        this.f = LazyKt__LazyJVMKt.lazy(new Function0<C322970Cea>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVH$actionHandler$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C322970Cea invoke() {
                AnchorV4HeadMeta headMeta;
                Context context2 = this.this$0.b.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                AnchorV4HeadVH anchorV4HeadVH = this.this$0;
                AnchorV4VM anchorV4VM2 = anchorV4HeadVH.d;
                AnchorV4HeadVO anchorV4HeadVO = anchorV4HeadVH.e;
                if (anchorV4HeadVO != null) {
                    headMeta = anchorV4HeadVO.getHeadMeta();
                } else {
                    headMeta = null;
                }
                return new C322970Cea(context2, anchorV4VM2, headMeta);
            }
        });
    }
}
