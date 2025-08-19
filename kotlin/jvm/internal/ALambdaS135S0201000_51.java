package kotlin.jvm.internal;

import X.C0OP6;
import X.C21453918qs;
import X.C2344681GjX;
import X.C2344691GjY;
import X.C2351041Gtn;
import X.C623230OPu;
import X.InterfaceC2345491Gkq;
import X.InterfaceC2345611Gl2;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListRefreshRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS135S0201000_51 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        ((LivePromotionListRefreshRepository) aLambdaS135S0201000_51.l1).LJIIIZ(aLambdaS135S0201000_51.i2, null);
        Function0 function0 = (Function0) aLambdaS135S0201000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        ((LivePromotionListRefreshRepository) aLambdaS135S0201000_51.l1).LJIIIZ(aLambdaS135S0201000_51.i2, null);
        Function0 function0 = (Function0) aLambdaS135S0201000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS135S0201000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onVideoStreamBitrateChanged((Resolution) aLambdaS135S0201000_51.l0, aLambdaS135S0201000_51.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        ((LivePromotionListRepository) aLambdaS135S0201000_51.l1).LJJ(aLambdaS135S0201000_51.i2, null);
        Function0 function0 = (Function0) aLambdaS135S0201000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        ((LivePromotionListRepository) aLambdaS135S0201000_51.l1).LJJ(aLambdaS135S0201000_51.i2, null);
        Function0 function0 = (Function0) aLambdaS135S0201000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS135S0201000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onBufferingUpdate((TTVideoEngine) aLambdaS135S0201000_51.l0, aLambdaS135S0201000_51.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS135S0201000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onFrameDraw(aLambdaS135S0201000_51.i2, (Map) aLambdaS135S0201000_51.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS135S0201000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onLoadStateChanged((TTVideoEngine) aLambdaS135S0201000_51.l0, aLambdaS135S0201000_51.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS135S0201000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onPlaybackStateChanged((TTVideoEngine) aLambdaS135S0201000_51.l0, aLambdaS135S0201000_51.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS135S0201000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onStreamChanged((TTVideoEngine) aLambdaS135S0201000_51.l0, aLambdaS135S0201000_51.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS135S0201000_51 aLambdaS135S0201000_51) {
        LivePromotionListPagingDataSource livePromotionListPagingDataSource = (LivePromotionListPagingDataSource) aLambdaS135S0201000_51.l1;
        InterfaceC2345491Gkq interfaceC2345491Gkq = livePromotionListPagingDataSource.LIZLLL;
        String str = livePromotionListPagingDataSource.LIZJ.LJIJI;
        if (str == null) {
            str = "";
        }
        C623230OPu c623230OPuLIZLLL = interfaceC2345491Gkq.LIZLLL(str);
        if (c623230OPuLIZLLL != null) {
            LivePromotionListPagingDataSource livePromotionListPagingDataSource2 = (LivePromotionListPagingDataSource) aLambdaS135S0201000_51.l1;
            livePromotionListPagingDataSource2.LJIJJ((PositionalDataSource.LoadInitialCallback) aLambdaS135S0201000_51.l0, c623230OPuLIZLLL, aLambdaS135S0201000_51.i2, livePromotionListPagingDataSource2.LIZJ.LJIJ);
        } else {
            LivePromotionListPagingDataSource livePromotionListPagingDataSource3 = (LivePromotionListPagingDataSource) aLambdaS135S0201000_51.l1;
            PositionalDataSource.LoadInitialCallback loadInitialCallback = (PositionalDataSource.LoadInitialCallback) aLambdaS135S0201000_51.l0;
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C2344691GjY((C0OP6) it.next()));
            }
            int i = ((LivePromotionListPagingDataSource) aLambdaS135S0201000_51.l1).LIZJ.LJIJJ;
            livePromotionListPagingDataSource3.getClass();
            LivePromotionListPagingDataSource.LJIILLIIL(loadInitialCallback, arrayList, i);
            InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke = ((LivePromotionListPagingDataSource) aLambdaS135S0201000_51.l1).LJII.invoke();
            if (interfaceC2345611Gl2Invoke != null) {
                interfaceC2345611Gl2Invoke.N6(new C2344681GjX<>(((LivePromotionListPagingDataSource) aLambdaS135S0201000_51.l1).LIZJ.LJIJ, PageListLoadStatus.InitializeEmpty, false));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0201000_51(C21453918qs c21453918qs, Resolution resolution, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c21453918qs;
        this.l0 = resolution;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S0201000_51(LivePromotionListRepository livePromotionListRepository, LivePromotionListRepository livePromotionListRepository2, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = livePromotionListRepository;
        this.i2 = livePromotionListRepository2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S0201000_51(LivePromotionListPagingDataSource livePromotionListPagingDataSource, LivePromotionListPagingDataSource livePromotionListPagingDataSource2, PositionalDataSource.LoadInitialCallback<C2344691GjY> loadInitialCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePromotionListPagingDataSource;
        this.l0 = livePromotionListPagingDataSource2;
        this.i2 = loadInitialCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S0201000_51(C21453918qs c21453918qs, C21453918qs c21453918qs2, int i, Map<Object, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = c21453918qs;
        this.i2 = c21453918qs2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S0201000_51(LivePromotionListRefreshRepository livePromotionListRefreshRepository, LivePromotionListRefreshRepository livePromotionListRefreshRepository2, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = livePromotionListRefreshRepository;
        this.i2 = livePromotionListRefreshRepository2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S0201000_51(C21453918qs c21453918qs, TTVideoEngine tTVideoEngine, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c21453918qs;
        this.l0 = tTVideoEngine;
        this.i2 = i;
    }
}
