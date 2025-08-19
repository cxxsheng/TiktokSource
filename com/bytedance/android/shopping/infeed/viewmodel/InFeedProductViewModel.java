package com.bytedance.android.shopping.infeed.viewmodel;

import X.C20616515f6;
import X.C20617215fD;
import X.C20617715fI;
import X.C20618315fO;
import X.C20620015ff;
import X.C337620D5h;
import X.C342290DNg;
import Y.AConsumerS129S0100000_42;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.shopping.infeed.action.InFeedProductActionHelperV2;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.repo.InFeedProductRepository;
import com.bytedance.android.shopping.inflow.common.base.LoadStatus;
import com.bytedance.android.shopping.inflow.common.viewmodel.UselessJediViewModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class InFeedProductViewModel extends UselessJediViewModel {
    public InFeedQueryParam b;
    public InFeedProductActionHelperV2 c;
    public C20617715fI d;
    public InFeedProductRepository e;
    public long i;
    public long j;
    public int o;
    public final MutableLiveData f = new MutableLiveData(LoadStatus.IDLE);
    public final MutableLiveData g = new MutableLiveData(new ArrayList());
    public final MutableLiveData h = new MutableLiveData();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(25));
    public final AConsumerS129S0100000_42 l = new AConsumerS129S0100000_42(this, 22);

    /* renamed from: m, reason: collision with root package name */
    public final AConsumerS129S0100000_42 f7138m = new AConsumerS129S0100000_42(this, 23);
    public int n = -1;
    public boolean p = true;

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        InFeedProductRepository inFeedProductRepositoryRemove;
        super.onCleared();
        InFeedQueryParam inFeedQueryParam = this.b;
        if (inFeedQueryParam != null && (inFeedProductRepositoryRemove = C20617215fD.LIZ.remove(String.valueOf(inFeedQueryParam.getUid()))) != null) {
            inFeedProductRepositoryRemove.release();
            inFeedProductRepositoryRemove.a.LIZ();
        }
        C20617715fI c20617715fI = this.d;
        if (c20617715fI != null) {
            c20617715fI.doEventAction("ecom_product_inflow_stay_time", TuplesKt.to("duration", Long.valueOf(this.j)));
        }
        ((CompositeDisposable) this.k.getValue()).dispose();
        ((CompositeDisposable) this.k.getValue()).clear();
    }

    public final Integer al1(InFeedProductV2 inFeedProductV2) {
        Integer numValueOf;
        List list = (List) this.g.getValue();
        if (list != null) {
            numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends InFeedProductV2>) list, inFeedProductV2));
        } else {
            numValueOf = null;
        }
        int iLJFF = C337620D5h.LJFF(-1, numValueOf);
        if (iLJFF < 0) {
            return null;
        }
        return Integer.valueOf(iLJFF);
    }

    public final void bl1(boolean z) {
        T value = this.f.getValue();
        if (value != LoadStatus.LOADING && value != LoadStatus.FINISH_NO_MORE) {
            InFeedProductRepository inFeedProductRepository = this.e;
            if (inFeedProductRepository != null) {
                inFeedProductRepository.LJJIFFI();
            }
            C20617715fI c20617715fI = this.d;
            if (c20617715fI != null) {
                c20617715fI.LIZLLL(z);
                return;
            }
            return;
        }
        C20617715fI c20617715fI2 = this.d;
        if (c20617715fI2 != null) {
            c20617715fI2.LIZLLL(z);
        }
    }

    public final void Yk1(final InFeedProductV2 inFeedProductV2, final String str, final C20616515f6 view, final Function1 function1) {
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numAl1 = al1(inFeedProductV2);
        if (numAl1 != null) {
            final int iIntValue = numAl1.intValue();
            InFeedProductActionHelperV2 inFeedProductActionHelperV2 = this.c;
            if (inFeedProductActionHelperV2 != null) {
                inFeedProductActionHelperV2.LIZ(inFeedProductV2, this.b, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.infeed.viewmodel.InFeedProductViewModel$clickCollect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        InFeedProductPackData packData;
                        InFeedProductPackDataElements elements;
                        List<C20618315fO> products;
                        C20618315fO c20618315fO;
                        String strLIZ;
                        String outflowEcomType;
                        InFeedProductPackData packData2;
                        InFeedProductPackDataElements elements2;
                        List<C20618315fO> products2;
                        C20618315fO c20618315fO2;
                        String strLIZ2;
                        String outflowEcomType2;
                        boolean zBooleanValue = bool.booleanValue();
                        Function1<Boolean, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.valueOf(zBooleanValue));
                        }
                        String str2 = "";
                        if (zBooleanValue) {
                            InFeedProductViewModel inFeedProductViewModel = this;
                            C20617715fI c20617715fI = inFeedProductViewModel.d;
                            if (c20617715fI != null) {
                                int i = iIntValue;
                                InFeedProductV2 inFeedProductV22 = inFeedProductV2;
                                String str3 = str;
                                View view2 = view;
                                InFeedQueryParam inFeedQueryParam = inFeedProductViewModel.b;
                                Intrinsics.checkNotNullParameter(view2, "view");
                                if (inFeedProductV22 != null && (packData2 = inFeedProductV22.getPackData()) != null && (elements2 = packData2.getElements()) != null && (products2 = elements2.getProducts()) != null && (c20618315fO2 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products2)) != null) {
                                    Pair[] pairArr = new Pair[3];
                                    pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(i));
                                    C20620015ff c20620015ffLIZ = c20618315fO2.LIZ();
                                    if (c20620015ffLIZ != null) {
                                        strLIZ2 = c20620015ffLIZ.LIZ();
                                    } else {
                                        strLIZ2 = null;
                                    }
                                    pairArr[1] = TuplesKt.to("product_id", strLIZ2);
                                    if (inFeedQueryParam != null && (outflowEcomType2 = inFeedQueryParam.getOutflowEcomType()) != null) {
                                        str2 = outflowEcomType2;
                                    }
                                    pairArr[2] = TuplesKt.to("outflow_ecom_type", str2);
                                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                                    C342290DNg.LIZ(view2, str3, mapMutableMapOf);
                                    c20617715fI.LIZ("click_wish_button", mapMutableMapOf);
                                }
                            }
                        } else {
                            InFeedProductViewModel inFeedProductViewModel2 = this;
                            C20617715fI c20617715fI2 = inFeedProductViewModel2.d;
                            if (c20617715fI2 != null) {
                                int i2 = iIntValue;
                                InFeedProductV2 inFeedProductV23 = inFeedProductV2;
                                String str4 = str;
                                View view3 = view;
                                InFeedQueryParam inFeedQueryParam2 = inFeedProductViewModel2.b;
                                Intrinsics.checkNotNullParameter(view3, "view");
                                if (inFeedProductV23 != null && (packData = inFeedProductV23.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
                                    Pair[] pairArr2 = new Pair[3];
                                    pairArr2[0] = TuplesKt.to("inflow_order", Integer.valueOf(i2));
                                    C20620015ff c20620015ffLIZ2 = c20618315fO.LIZ();
                                    if (c20620015ffLIZ2 != null) {
                                        strLIZ = c20620015ffLIZ2.LIZ();
                                    } else {
                                        strLIZ = null;
                                    }
                                    pairArr2[1] = TuplesKt.to("product_id", strLIZ);
                                    if (inFeedQueryParam2 != null && (outflowEcomType = inFeedQueryParam2.getOutflowEcomType()) != null) {
                                        str2 = outflowEcomType;
                                    }
                                    pairArr2[2] = TuplesKt.to("outflow_ecom_type", str2);
                                    Map<String, ? extends Object> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                                    C342290DNg.LIZ(view3, str4, mapMutableMapOf2);
                                    c20617715fI2.LIZ("cancel_wish_button", mapMutableMapOf2);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    public final void Zk1(InFeedProductV2 inFeedProductV2, String clickArea, String str, View view, List<String> productTagsList) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(productTagsList, "productTagsList");
        Integer numAl1 = al1(inFeedProductV2);
        if (numAl1 != null) {
            int iIntValue = numAl1.intValue();
            String strLJII = C342290DNg.LJII(view, new BcmParams(), str);
            InFeedProductActionHelperV2 inFeedProductActionHelperV2 = this.c;
            if (inFeedProductActionHelperV2 != null) {
                inFeedProductActionHelperV2.LIZJ(inFeedProductV2, iIntValue, this.b, strLJII);
            }
            C20617715fI c20617715fI = this.d;
            if (c20617715fI != null) {
                c20617715fI.LIZJ(iIntValue, inFeedProductV2, clickArea, str, (C20616515f6) view, this.b, productTagsList);
            }
        }
    }
}
