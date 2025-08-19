package kotlin.jvm.internal;

import X.AbstractC1511000pJX;
import X.C1919640zwd;
import X.C20300514Oq;
import X.C2238841CdD;
import X.C2321541FnJ;
import X.C2340181GcH;
import X.C2341551GeU;
import X.C2341741Gen;
import X.C2341761Gep;
import X.C2342271Gfe;
import X.C2343131Gh2;
import X.C2343671Ghu;
import X.C2344681GjX;
import X.C2345431Gkk;
import X.InterfaceC2341641Ged;
import X.InterfaceC2346111Glq;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.base.LivePromotionListBaseSubRepo;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.locallife.live.goodsshelves.manager.PagedCacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.PoiPagerIndicator;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.PoiRecyclerIndicatorAdapter;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsPagerIndicatorAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS95S0201000_51 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS95S0201000_51 aLambdaS95S0201000_51, Object obj) {
        ((Function0) aLambdaS95S0201000_51.l0).invoke();
        ((LivePromotionListRepository) aLambdaS95S0201000_51.l1).N6(new C2344681GjX<>(aLambdaS95S0201000_51.i2, PageListLoadStatus.InitializeError, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS95S0201000_51 aLambdaS95S0201000_51, Object obj) {
        InterfaceC2346111Glq interfaceC2346111Glq;
        C2345431Gkk c2345431Gkk = (C2345431Gkk) obj;
        Integer num = (Integer) aLambdaS95S0201000_51.l0;
        if (num != null) {
            int iIntValue = num.intValue();
            if (c2345431Gkk != null) {
                c2345431Gkk.LJIJJ = iIntValue;
                c2345431Gkk.LJIJ = aLambdaS95S0201000_51.i2;
            }
        } else if (c2345431Gkk != null) {
            c2345431Gkk.LJIJ = aLambdaS95S0201000_51.i2;
        }
        MutableLiveData mutableLiveDataLJFF = ((LivePromotionListBaseSubRepo) aLambdaS95S0201000_51.l1).LIZ.LJFF();
        if (mutableLiveDataLJFF != null && (interfaceC2346111Glq = (InterfaceC2346111Glq) mutableLiveDataLJFF.getValue()) != null) {
            interfaceC2346111Glq.refresh();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS95S0201000_51 aLambdaS95S0201000_51, Object obj) {
        int indicatorColor;
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(((PoiPagerIndicator) aLambdaS95S0201000_51.l0).getIndicatorRadius());
        if (aLambdaS95S0201000_51.i2 == ((PoiRecyclerIndicatorAdapter) aLambdaS95S0201000_51.l1).f) {
            indicatorColor = ((PoiPagerIndicator) aLambdaS95S0201000_51.l0).getIndicatorSelectedColor();
        } else {
            indicatorColor = ((PoiPagerIndicator) aLambdaS95S0201000_51.l0).getIndicatorColor();
        }
        shapeDrawable.setSolidColor(indicatorColor);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS95S0201000_51 aLambdaS95S0201000_51, Object obj) {
        int indicatorColor;
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(((PoiPagerIndicator) aLambdaS95S0201000_51.l0).getIndicatorRadius());
        if (aLambdaS95S0201000_51.i2 == ((AbsPagerIndicatorAdapter) aLambdaS95S0201000_51.l1).f) {
            indicatorColor = ((PoiPagerIndicator) aLambdaS95S0201000_51.l0).getIndicatorSelectedColor();
        } else {
            indicatorColor = ((PoiPagerIndicator) aLambdaS95S0201000_51.l0).getIndicatorColor();
        }
        shapeDrawable.setSolidColor(indicatorColor);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS95S0201000_51 aLambdaS95S0201000_51, Object obj) {
        List<Map<String, Object>> list = (List) obj;
        if (list != null && (!list.isEmpty())) {
            C2341761Gep c2341761Gep = (C2341761Gep) aLambdaS95S0201000_51.l0;
            c2341761Gep.getClass();
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            c2341761Gep.i = list;
            ((C2341761Gep) aLambdaS95S0201000_51.l0).LJIIIIZZ();
            PagedCacheManager pagedCacheManager = (PagedCacheManager) aLambdaS95S0201000_51.l1;
            C2341551GeU c2341551GeU = new C2341551GeU((C2341761Gep) aLambdaS95S0201000_51.l0, 0, C1919640zwd.LIZ().LIZIZ(), -1);
            c2341551GeU.LJFF = aLambdaS95S0201000_51.i2;
            pagedCacheManager.LJIJ = c2341551GeU;
            pagedCacheManager.LJIIIIZZ = SystemClock.elapsedRealtime();
            PagedCacheManager pagedCacheManager2 = (PagedCacheManager) aLambdaS95S0201000_51.l1;
            pagedCacheManager2.LIZJ = true;
            C2321541FnJ c2321541FnJ = pagedCacheManager2.LIZLLL;
            if (c2321541FnJ != null) {
                Object syncJsbMethod = pagedCacheManager2.LJIJI.getValue();
                Intrinsics.checkNotNullParameter(syncJsbMethod, "syncJsbMethod");
                List<AbstractC1511000pJX> list2 = c2321541FnJ.l;
                if (list2 != null) {
                    list2.remove(syncJsbMethod);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS95S0201000_51 aLambdaS95S0201000_51, Object obj) {
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        C2343671Ghu c2343671Ghu;
        C2341741Gen c2341741Gen = (C2341741Gen) obj;
        if (c2341741Gen != null && (liveGoodsShelvesResponse = c2341741Gen.e) != null && liveGoodsShelvesResponse.getStatus_code() == 0) {
            List<LiveGoodsShelvesCard> card_list = liveGoodsShelvesResponse.getCard_list();
            if (card_list != null && !card_list.isEmpty()) {
                if (aLambdaS95S0201000_51.i2 != 1) {
                    ((GoodsShelvesRepository) aLambdaS95S0201000_51.l1).LIZIZ.I.setValue(c2341741Gen);
                }
                InterfaceC2341641Ged interfaceC2341641Ged = (InterfaceC2341641Ged) aLambdaS95S0201000_51.l0;
                if (interfaceC2341641Ged != null) {
                    interfaceC2341641Ged.LIZ(c2341741Gen);
                }
                C2238841CdD.LIZ(new C20300514Oq("live_life_shelf_api_success"));
            } else if (((GoodsShelvesRepository) aLambdaS95S0201000_51.l1).LJIIIZ() && ((c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null)) == null || c2343671Ghu.LJIIJ() == 1)) {
                ((GoodsShelvesRepository) aLambdaS95S0201000_51.l1).LIZIZ.d.setValue(Boolean.FALSE);
                ((GoodsShelvesRepository) aLambdaS95S0201000_51.l1).LIZIZ.e.setValue(Boolean.TRUE);
                GoodsShelvesRepository goodsShelvesRepository = (GoodsShelvesRepository) aLambdaS95S0201000_51.l1;
                goodsShelvesRepository.LIZIZ.f.setValue(Boolean.valueOf(goodsShelvesRepository.LIZJ().LJII.LIZIZ()));
                C2343131Gh2.LJIILJJIL("204");
            } else {
                GoodsShelvesRepository goodsShelvesRepository2 = (GoodsShelvesRepository) aLambdaS95S0201000_51.l1;
                if (goodsShelvesRepository2.LIZJ().LJII.LIZIZ() && goodsShelvesRepository2.LJIIIZ()) {
                    MutableLiveData<Boolean> mutableLiveData = ((GoodsShelvesRepository) aLambdaS95S0201000_51.l1).LIZIZ.e;
                    Boolean bool = Boolean.TRUE;
                    mutableLiveData.setValue(bool);
                    ((GoodsShelvesRepository) aLambdaS95S0201000_51.l1).LIZIZ.f.setValue(bool);
                    C2343131Gh2.LJIILJJIL("204");
                } else {
                    C2343131Gh2.LJIILJJIL("204");
                }
            }
        } else {
            InterfaceC2341641Ged interfaceC2341641Ged2 = (InterfaceC2341641Ged) aLambdaS95S0201000_51.l0;
            if (interfaceC2341641Ged2 != null) {
                interfaceC2341641Ged2.onLoadFailed();
            }
            GoodsShelvesRepository goodsShelvesRepository3 = (GoodsShelvesRepository) aLambdaS95S0201000_51.l1;
            goodsShelvesRepository3.LIZIZ.e.setValue(Boolean.valueOf(goodsShelvesRepository3.LJIIIZ()));
            C2343131Gh2.LJIILJJIL("203");
        }
        ((GoodsShelvesRepository) aLambdaS95S0201000_51.l1).LIZIZ.al1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS95S0201000_51 aLambdaS95S0201000_51, Object obj) {
        int cronetInternalErrorCode;
        String url;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) throwable;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            url = cronetIOException.url;
            Intrinsics.checkNotNullExpressionValue(url, "url");
        } else {
            cronetInternalErrorCode = -1;
            url = "/data/life/live/agg/card/detail/";
        }
        if (throwable instanceof NullPointerException) {
            cronetInternalErrorCode = -2;
        }
        if (cronetInternalErrorCode != -2 && (400 > cronetInternalErrorCode || cronetInternalErrorCode >= 500)) {
            C2340181GcH c2340181GcH = C2340181GcH.LIZ;
            if (!c2340181GcH.LIZJ()) {
                if (cronetInternalErrorCode >= 500 && !c2340181GcH.LIZJ()) {
                    c2340181GcH.LIZ();
                }
                ((Map) aLambdaS95S0201000_51.l0).put("from", ProfileManager.VERSION);
                C2342271Gfe.LIZJ(cronetInternalErrorCode, url, String.valueOf(((GoodsShelvesRepository) aLambdaS95S0201000_51.l1).LIZJ().LJFF), String.valueOf(aLambdaS95S0201000_51.i2), true);
                return Boolean.TRUE;
            }
        }
        C2342271Gfe.LIZJ(cronetInternalErrorCode, url, String.valueOf(((GoodsShelvesRepository) aLambdaS95S0201000_51.l1).LIZJ().LJFF), String.valueOf(aLambdaS95S0201000_51.i2), false);
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0201000_51(PoiPagerIndicator poiPagerIndicator, int i, PoiRecyclerIndicatorAdapter poiRecyclerIndicatorAdapter, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = poiPagerIndicator;
        this.i2 = i;
        this.l1 = poiRecyclerIndicatorAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0201000_51(PoiPagerIndicator poiPagerIndicator, int i, AbsPagerIndicatorAdapter absPagerIndicatorAdapter, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = poiPagerIndicator;
        this.i2 = i;
        this.l1 = absPagerIndicatorAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0201000_51(Integer num, int i, LivePromotionListBaseSubRepo livePromotionListBaseSubRepo, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = num;
        this.i2 = i;
        this.l1 = livePromotionListBaseSubRepo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S0201000_51(Function0 function0, Function0<Unit> function02, LivePromotionListRepository livePromotionListRepository, int i) {
        super(1);
        this.$t = i;
        this.l0 = function0;
        this.l1 = function02;
        this.i2 = livePromotionListRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0201000_51(C2341761Gep c2341761Gep, PagedCacheManager pagedCacheManager, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c2341761Gep;
        this.l1 = pagedCacheManager;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0201000_51(int i, GoodsShelvesRepository goodsShelvesRepository, InterfaceC2341641Ged interfaceC2341641Ged, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = goodsShelvesRepository;
        this.l0 = interfaceC2341641Ged;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S0201000_51(GoodsShelvesRepository goodsShelvesRepository, GoodsShelvesRepository goodsShelvesRepository2, int i, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = goodsShelvesRepository;
        this.i2 = goodsShelvesRepository2;
        this.l0 = i;
    }
}
