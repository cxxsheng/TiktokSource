package kotlin.jvm.internal;

import X.C2345081GkB;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListListingPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS147S0101000_51 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS147S0101000_51 aLambdaS147S0101000_51, Object obj) {
        String str = (String) obj;
        HashMap map = new HashMap();
        if (str != null) {
            map.put("preload_degrade_reason", str);
        }
        ((LazyMiniAppService) aLambdaS147S0101000_51.l0).getService().preloadAppProcess(aLambdaS147S0101000_51.i1, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS147S0101000_51 aLambdaS147S0101000_51, Object obj) {
        List<ECCustomizedElement> list;
        int i;
        String content = (String) obj;
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            ECPromotionListHintBannerView eCPromotionListHintBannerView = (ECPromotionListHintBannerView) aLambdaS147S0101000_51.l0;
            C2345081GkB c2345081GkB = eCPromotionListHintBannerView.b;
            if (c2345081GkB != null && (list = c2345081GkB.LJFF) != null && (i = aLambdaS147S0101000_51.i1) > -1 && i < list.size()) {
                list.get(i).setText(content);
                eCPromotionListHintBannerView.f.LIZ(list, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.ECPromotionListHintBannerView$registerMissionCallback$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS147S0101000_51 aLambdaS147S0101000_51, Object obj) {
        int i = aLambdaS147S0101000_51.i1;
        if (i != 7 && i != 9) {
            if (i == 2 || i == 6) {
                LivePromotionListPageAdapter livePromotionListPageAdapter = ((LivePromotionListListingPresenter) aLambdaS147S0101000_51.l0).h;
                if (livePromotionListPageAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    livePromotionListPageAdapter = null;
                }
                livePromotionListPageAdapter.notifyDataSetChanged();
            }
        } else {
            ((LivePromotionListListingPresenter) aLambdaS147S0101000_51.l0).LLJZIJLIL(0, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS147S0101000_51 aLambdaS147S0101000_51, Object obj) {
        CronetIOException cronetIOException;
        Throwable th = (Throwable) obj;
        if (EComABUtils.isArsEnable()) {
            if ((th instanceof CronetIOException) && (cronetIOException = (CronetIOException) th) != null) {
                LivePromotionListPagingDataSource livePromotionListPagingDataSource = (LivePromotionListPagingDataSource) aLambdaS147S0101000_51.l0;
                String str = cronetIOException.traceCode;
                Integer numValueOf = Integer.valueOf(cronetIOException.getStatusCode());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RequestPageData CornetIOException, ");
                sb.append(th);
                livePromotionListPagingDataSource.LJIJJLI(numValueOf, str, StringBuilderCache.release(sb));
            } else {
                LivePromotionListPagingDataSource livePromotionListPagingDataSource2 = (LivePromotionListPagingDataSource) aLambdaS147S0101000_51.l0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RequestPageData Exception, ");
                sb2.append(th);
                livePromotionListPagingDataSource2.LJIJJLI(null, null, StringBuilderCache.release(sb2));
            }
        }
        ((LivePromotionListPagingDataSource) aLambdaS147S0101000_51.l0).LJIILL(aLambdaS147S0101000_51.i1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0101000_51(LivePromotionListPagingDataSource livePromotionListPagingDataSource, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = livePromotionListPagingDataSource;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0101000_51(LazyMiniAppService lazyMiniAppService, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = lazyMiniAppService;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0101000_51(ECPromotionListHintBannerView eCPromotionListHintBannerView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = eCPromotionListHintBannerView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0101000_51(int i, LivePromotionListListingPresenter livePromotionListListingPresenter, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = livePromotionListListingPresenter;
    }
}
