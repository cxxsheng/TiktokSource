package com.bytedance.android.shopping.deepfeed.viewmodel;

import X.C15ZU;
import X.C20617315fE;
import X.C20617415fF;
import X.C20618315fO;
import X.C20619115fW;
import X.C20620015ff;
import X.C337620D5h;
import X.C338990DAo;
import X.C342290DNg;
import Y.AConsumerS129S0100000_42;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.deepfeed.action.DeepFeedProductActionHelper;
import com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam;
import com.bytedance.android.shopping.deepfeed.data.repo.DeepFeedProductRepository;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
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
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class DeepFeedProductViewModel extends UselessJediViewModel {
    public DeepFeedQueryParam b;
    public DeepFeedProductActionHelper c;
    public C20617415fF d;
    public DeepFeedProductRepository e;
    public long h;
    public long i;
    public final MutableLiveData f = new MutableLiveData(LoadStatus.IDLE);
    public final MutableLiveData g = new MutableLiveData(new ArrayList());
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(23));
    public final AConsumerS129S0100000_42 k = new AConsumerS129S0100000_42(this, 17);
    public int l = -1;

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        DeepFeedProductRepository deepFeedProductRepositoryRemove;
        super.onCleared();
        DeepFeedQueryParam deepFeedQueryParam = this.b;
        if (deepFeedQueryParam != null && (deepFeedProductRepositoryRemove = C20617315fE.LIZ.remove(String.valueOf(deepFeedQueryParam.getUid()))) != null) {
            deepFeedProductRepositoryRemove.release();
            deepFeedProductRepositoryRemove.a.LIZ();
        }
        C20617415fF c20617415fF = this.d;
        if (c20617415fF != null) {
            c20617415fF.doEventAction("ecom_deep_feed_stay_time", TuplesKt.to("duration", Long.valueOf(this.i)));
        }
        ((CompositeDisposable) this.j.getValue()).dispose();
        ((CompositeDisposable) this.j.getValue()).clear();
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
            DeepFeedProductRepository deepFeedProductRepository = this.e;
            if (deepFeedProductRepository != null) {
                deepFeedProductRepository.LJJIFFI();
            }
            C20617415fF c20617415fF = this.d;
            if (c20617415fF != null) {
                c20617415fF.LIZLLL(z);
                return;
            }
            return;
        }
        C20617415fF c20617415fF2 = this.d;
        if (c20617415fF2 != null) {
            c20617415fF2.LIZLLL(z);
        }
    }

    public final void Yk1(final InFeedProductV2 inFeedProductV2, final String str, final C15ZU view, final List productTagsList, final Function1 function1) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(productTagsList, "productTagsList");
        Integer numAl1 = al1(inFeedProductV2);
        if (numAl1 != null) {
            final int iIntValue = numAl1.intValue();
            DeepFeedProductActionHelper deepFeedProductActionHelper = this.c;
            if (deepFeedProductActionHelper != null) {
                deepFeedProductActionHelper.LIZ(inFeedProductV2, this.b, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.deepfeed.viewmodel.DeepFeedProductViewModel$clickCollect$1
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
                        Integer numLIZIZ;
                        InFeedProductPackData packData2;
                        InFeedProductPackDataElements elements2;
                        List<C20618315fO> products2;
                        C20618315fO c20618315fO2;
                        Integer numLIZIZ2;
                        boolean zBooleanValue = bool.booleanValue();
                        Function1<Boolean, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.valueOf(zBooleanValue));
                        }
                        String strLIZ = null;
                        if (zBooleanValue) {
                            C20617415fF c20617415fF = this.d;
                            if (c20617415fF != null) {
                                int i = iIntValue;
                                InFeedProductV2 inFeedProductV22 = inFeedProductV2;
                                String str2 = str;
                                View view2 = view;
                                Intrinsics.checkNotNullParameter(view2, "view");
                                if (inFeedProductV22 != null && (packData2 = inFeedProductV22.getPackData()) != null && (elements2 = packData2.getElements()) != null && (products2 = elements2.getProducts()) != null && (c20618315fO2 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products2)) != null) {
                                    Pair[] pairArr = new Pair[3];
                                    pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(i));
                                    C20619115fW respExtra = inFeedProductV22.getRespExtra();
                                    if (respExtra != null) {
                                        numLIZIZ2 = respExtra.LIZIZ();
                                    } else {
                                        numLIZIZ2 = null;
                                    }
                                    pairArr[1] = TuplesKt.to("inflow_page_number", numLIZIZ2);
                                    C20620015ff c20620015ffLIZ = c20618315fO2.LIZ();
                                    if (c20620015ffLIZ != null) {
                                        strLIZ = c20620015ffLIZ.LIZ();
                                    }
                                    pairArr[2] = TuplesKt.to("product_id", strLIZ);
                                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                                    C342290DNg.LIZ(view2, str2, mapMutableMapOf);
                                    c20617415fF.LIZ("click_wish_button", mapMutableMapOf);
                                }
                            }
                        } else {
                            C20617415fF c20617415fF2 = this.d;
                            if (c20617415fF2 != null) {
                                int i2 = iIntValue;
                                InFeedProductV2 inFeedProductV23 = inFeedProductV2;
                                String str3 = str;
                                View view3 = view;
                                Intrinsics.checkNotNullParameter(view3, "view");
                                if (inFeedProductV23 != null && (packData = inFeedProductV23.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
                                    Pair[] pairArr2 = new Pair[3];
                                    pairArr2[0] = TuplesKt.to("inflow_order", Integer.valueOf(i2));
                                    C20619115fW respExtra2 = inFeedProductV23.getRespExtra();
                                    if (respExtra2 != null) {
                                        numLIZIZ = respExtra2.LIZIZ();
                                    } else {
                                        numLIZIZ = null;
                                    }
                                    pairArr2[1] = TuplesKt.to("inflow_page_number", numLIZIZ);
                                    C20620015ff c20620015ffLIZ2 = c20618315fO.LIZ();
                                    if (c20620015ffLIZ2 != null) {
                                        strLIZ = c20620015ffLIZ2.LIZ();
                                    }
                                    pairArr2[2] = TuplesKt.to("product_id", strLIZ);
                                    Map<String, ? extends Object> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                                    C342290DNg.LIZ(view3, str3, mapMutableMapOf2);
                                    c20617415fF2.LIZ("cancel_wish_button", mapMutableMapOf2);
                                }
                            }
                        }
                        C20617415fF c20617415fF3 = this.d;
                        if (c20617415fF3 != null) {
                            c20617415fF3.LIZJ(iIntValue, inFeedProductV2, "收藏", str, view, productTagsList);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    public final void Zk1(InFeedProductV2 inFeedProductV2, String clickArea, String str, View view, List<String> productTagsList) {
        Map<String, Object> mapLJIJI;
        String string;
        JSONObject jSONObjectOrNull;
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(productTagsList, "productTagsList");
        Integer numAl1 = al1(inFeedProductV2);
        if (numAl1 != null) {
            int iIntValue = numAl1.intValue();
            String strOptString = null;
            if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
                mapLJIJI = c20618315fO.LJIJI();
            } else {
                mapLJIJI = null;
            }
            BcmParams bcmParams = new BcmParams();
            bcmParams.put("bst_group_type", "product");
            if (mapLJIJI != null && (string = mapLJIJI.toString()) != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(string)) != null) {
                strOptString = jSONObjectOrNull.optString("standard_chain_param");
            }
            C338990DAo.LIZ(bcmParams, strOptString);
            String strLJII = C342290DNg.LJII(view, bcmParams, str);
            DeepFeedProductActionHelper deepFeedProductActionHelper = this.c;
            if (deepFeedProductActionHelper != null) {
                deepFeedProductActionHelper.LIZJ(inFeedProductV2, iIntValue, this.b, strLJII);
            }
            C20617415fF c20617415fF = this.d;
            if (c20617415fF != null) {
                c20617415fF.LIZJ(iIntValue, inFeedProductV2, clickArea, str, view, productTagsList);
            }
        }
    }
}
