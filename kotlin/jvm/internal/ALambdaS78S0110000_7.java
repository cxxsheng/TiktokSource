package kotlin.jvm.internal;

import X.C0DBU;
import X.C0DE8;
import X.C0DOY;
import X.C0E5M;
import X.C339100DAz;
import X.C339860DDx;
import X.C342520DOd;
import X.C342580DOj;
import X.C362800E4d;
import X.InterfaceC337280D3z;
import X.InterfaceC338530D8u;
import android.content.Context;
import androidx.lifecycle.Observer;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.shopping.anchorv4.productlist.ProductListManager;
import com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem;
import com.bytedance.android.shopping.anchorv4.productlist.dto.ProductListResponse;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowCardListResponse;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowListItem;
import com.bytedance.android.shopping.new_cart.components.CartLoadMoreComponent;
import com.bytedance.android.shopping.new_cart.container.CartDialogFragment;
import com.bytedance.android.shopping.new_cart.container.CartFragment;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.viewmodel.CartState;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.sameproduct.SameProductListFragment;
import com.bytedance.android.shopping.sameproduct.adapter.SameProductListAdapter;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductState;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.poi.model.feed.TagUiParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS78S0110000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(boolean z, SameProductListFragment sameProductListFragment, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = sameProductListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(boolean z, TagUiParams tagUiParams, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = tagUiParams;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS78S0110000_7 aLambdaS78S0110000_7, Object obj) {
        ThreadUtilKt.LIZIZ(new ALambdaS75S0210000_7((InterfaceC337280D3z) aLambdaS78S0110000_7.l0, (InterfaceC337280D3z) obj, (SsResponse<String>) aLambdaS78S0110000_7.z1, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS78S0110000_7 aLambdaS78S0110000_7, Object obj) {
        CartState it = (CartState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CartLoadMoreComponent cartLoadMoreComponent = ((CartDialogFragment) aLambdaS78S0110000_7.l0).getCartLoadMoreComponent();
        if (cartLoadMoreComponent != null) {
            if (aLambdaS78S0110000_7.z1) {
                cartLoadMoreComponent.LJIILJJIL();
            } else {
                cartLoadMoreComponent.LJIILL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS78S0110000_7 aLambdaS78S0110000_7, Object obj) {
        CartState it = (CartState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CartViewModel) aLambdaS78S0110000_7.l0).setState(new ALambdaS18S0010000_7(aLambdaS78S0110000_7.z1, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS78S0110000_7 aLambdaS78S0110000_7, Object obj) {
        CartState it = (CartState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CartLoadMoreComponent cartLoadMoreComponent = (CartLoadMoreComponent) ((CartFragment) aLambdaS78S0110000_7.l0).g.getValue();
        if (cartLoadMoreComponent != null) {
            if (aLambdaS78S0110000_7.z1) {
                cartLoadMoreComponent.LJIILJJIL();
            } else {
                cartLoadMoreComponent.LJIILL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS78S0110000_7 aLambdaS78S0110000_7, Object obj) {
        CartState it = (CartState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CartLoadMoreComponent cartLoadMoreComponent = (CartLoadMoreComponent) ((NewCartActivity) aLambdaS78S0110000_7.l0).b.getValue();
        if (cartLoadMoreComponent != null) {
            if (aLambdaS78S0110000_7.z1) {
                cartLoadMoreComponent.LJIILJJIL();
            } else {
                cartLoadMoreComponent.LJIILL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS78S0110000_7 aLambdaS78S0110000_7, Object obj) {
        SameProductState it = (SameProductState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!aLambdaS78S0110000_7.z1 && (!it.getSameProductList().isEmpty())) {
            SameProductListAdapter sameProductListAdapter = ((SameProductListFragment) aLambdaS78S0110000_7.l0).sameProductAdapter;
            if (sameProductListAdapter != null) {
                sameProductListAdapter.LLLLIL();
            }
            Context context = ((SameProductListFragment) aLambdaS78S0110000_7.l0).getContext();
            int size = it.getSameProductList().size();
            C0DBU c0dbu = new C0DBU();
            c0dbu.a = size;
            C339100DAz.LIZJ(c0dbu, context);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S0110000_7 aLambdaS78S0110000_7, Object obj) {
        List<ProductItem> productList;
        ProductItem productItem;
        ProductListResponse productListResponse = (ProductListResponse) obj;
        if (productListResponse != null && (productList = productListResponse.getProductList()) != null && (productItem = (ProductItem) CollectionsKt___CollectionsKt.firstOrNull((List) productList)) != null) {
            ProductListManager productListManager = (ProductListManager) aLambdaS78S0110000_7.l0;
            boolean z = aLambdaS78S0110000_7.z1;
            C362800E4d c362800E4d = productListManager.k;
            c362800E4d.getClass();
            int iIndexOf = ((ArrayList) c362800E4d.c).indexOf(productItem);
            if (iIndexOf >= 0) {
                ((ArrayList) c362800E4d.c).set(iIndexOf, productItem);
                c362800E4d.notifyItemChanged(iIndexOf);
            } else {
                ((ArrayList) c362800E4d.c).add(productItem);
                c362800E4d.notifyItemInserted(((ArrayList) c362800E4d.c).size() - 1);
            }
            if (z && productItem.isPopCard()) {
                ProductItem productItem2 = productListManager.f7050m;
                if (productItem2 != null) {
                    productItem2.setPopCard(false);
                }
                productListManager.LJIILL(productItem);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S0110000_7 aLambdaS78S0110000_7, Object obj) {
        List<ProductItem> productList;
        ProductListResponse productListResponse = (ProductListResponse) obj;
        if (!aLambdaS78S0110000_7.z1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (productListResponse != null && (productList = productListResponse.getProductList()) != null) {
                for (ProductItem productItem : productList) {
                    if (productItem.getPromotionId() != null) {
                        linkedHashMap.put(productItem.getPromotionId(), productItem);
                    }
                }
            }
            Iterator it = ((ArrayList) ((ProductListManager) aLambdaS78S0110000_7.l0).k.c).iterator();
            while (it.hasNext()) {
                ProductItem productItem2 = (ProductItem) it.next();
                ProductItem productItem3 = (ProductItem) linkedHashMap.get(productItem2.getPromotionId());
                if (productItem3 != null) {
                    productItem2.setMinPrice(productItem3.getMinPrice());
                    productItem2.setPriceStr(productItem3.getPriceStr());
                }
            }
            ((ProductListManager) aLambdaS78S0110000_7.l0).k.notifyDataSetChanged();
        } else {
            ((ProductListManager) aLambdaS78S0110000_7.l0).x = productListResponse;
            if (ECExperiments.LJJIFFI() == 1) {
                ((ProductListManager) aLambdaS78S0110000_7.l0).LJIILJJIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS78S0110000_7 aLambdaS78S0110000_7, Object obj) {
        List<InflowListItem> listFilterNotNull;
        Object next;
        InflowListItem inflowListItem;
        Map<String, Object> map;
        Integer numLIZ;
        InflowCardListResponse inflowCardListResponse = (InflowCardListResponse) obj;
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(((C0DOY) aLambdaS78S0110000_7.l0).c);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("request_end");
        }
        C342520DOd cursor = inflowCardListResponse.getCursor();
        if (cursor != null && (numLIZ = cursor.LIZ()) != null) {
            ((C0DOY) aLambdaS78S0110000_7.l0).e = numLIZ.intValue();
        }
        ((C0DOY) aLambdaS78S0110000_7.l0).f++;
        List<InflowListItem> items = inflowCardListResponse.getItems();
        if (items != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(items);
        } else {
            listFilterNotNull = null;
        }
        if (listFilterNotNull != null && !listFilterNotNull.isEmpty()) {
            ((C342580DOj) ((C0DOY) aLambdaS78S0110000_7.l0).j.getValue()).LIZ(listFilterNotNull);
            C0DOY c0doy = (C0DOY) aLambdaS78S0110000_7.l0;
            Iterator<T> it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                Map<String, Object> map2 = ((InflowListItem) it.next()).LJ;
                int i = c0doy.g;
                c0doy.g = i + 1;
                map2.put("display_rank", Integer.valueOf(i));
            }
            if (aLambdaS78S0110000_7.z1) {
                C0DOY c0doy2 = (C0DOY) aLambdaS78S0110000_7.l0;
                c0doy2.l = CollectionsKt___CollectionsKt.plus((Collection) c0doy2.l, (Iterable) listFilterNotNull);
            } else {
                C0DOY c0doy3 = (C0DOY) aLambdaS78S0110000_7.l0;
                ArrayList arrayList = new ArrayList();
                C0DE8 c0de8 = ((C0DOY) aLambdaS78S0110000_7.l0).b;
                if (c0de8 != null) {
                    arrayList.add(c0de8);
                }
                arrayList.add(new C339860DDx(false));
                c0doy3.l = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) listFilterNotNull);
                Iterator<T> it2 = ((C0DOY) aLambdaS78S0110000_7.l0).l.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next instanceof InflowListItem) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if ((next instanceof InflowListItem) && (inflowListItem = (InflowListItem) next) != null && (map = inflowListItem.LJ) != null) {
                    map.put("is_first_guess_like", Boolean.TRUE);
                }
                ((C0DOY) aLambdaS78S0110000_7.l0).a.u7(true);
            }
            C0DOY c0doy4 = (C0DOY) aLambdaS78S0110000_7.l0;
            Observer<List<Object>> observer = c0doy4.d;
            if (observer != null) {
                observer.onChanged(c0doy4.l);
            }
            C0DOY c0doy5 = (C0DOY) aLambdaS78S0110000_7.l0;
            c0doy5.h = false;
            C0E5M c0e5m = C0E5M.LIZ;
            InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(c0doy5.c);
            if (interfaceC338530D8u2 != null) {
                interfaceC338530D8u2.LIZ("render_end");
            }
            InterfaceC338530D8u interfaceC338530D8u3 = c0e5m.get(((C0DOY) aLambdaS78S0110000_7.l0).c);
            if (interfaceC338530D8u3 != null) {
                interfaceC338530D8u3.report();
            }
        } else {
            ((C0DOY) aLambdaS78S0110000_7.l0).h = false;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS78S0110000_7 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS78S0110000_7.invoke$9(kotlin.jvm.internal.ALambdaS78S0110000_7, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(NewCartActivity newCartActivity, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = newCartActivity;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(CartViewModel cartViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = cartViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(CartFragment cartFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = cartFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(InterfaceC337280D3z interfaceC337280D3z, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC337280D3z;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(C0DOY c0doy, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0doy;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(ProductListManager productListManager, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = productListManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(CartDialogFragment cartDialogFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = cartDialogFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0110000_7(boolean z, ProductListManager productListManager, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = productListManager;
    }
}
