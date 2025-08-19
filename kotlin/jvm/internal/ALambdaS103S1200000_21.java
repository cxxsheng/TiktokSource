package kotlin.jvm.internal;

import X.C0YNF;
import X.C0ZHL;
import X.C615610NyW;
import X.C877190YMo;
import X.C893940YvN;
import X.C894060YvZ;
import X.C897930Z4i;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityFeedBoxBannerViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize.SearchAiOptimizeModule;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS103S1200000_21 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS103S1200000_21 aLambdaS103S1200000_21, Object obj) {
        FragmentActivity fragmentActivity;
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(it.provideBytes());
        if (templateBundleFromTemplate != null) {
            C0ZHL c0zhlB0 = ((SearchOptimizeModule) aLambdaS103S1200000_21.l2).B0();
            String strLJIIJ = null;
            if (c0zhlB0 != null) {
                fragmentActivity = c0zhlB0.LIZJ;
            } else {
                fragmentActivity = null;
            }
            C893940YvN c893940YvNLIZ = C894060YvZ.LIZ(fragmentActivity);
            if (c893940YvNLIZ != null) {
                String str = aLambdaS103S1200000_21.s0;
                C0ZHL c0zhlB02 = ((SearchOptimizeModule) aLambdaS103S1200000_21.l2).B0();
                if (c0zhlB02 != null) {
                    strLJIIJ = C897930Z4i.LJIIJ(c0zhlB02);
                }
                c893940YvNLIZ.Zk1(templateBundleFromTemplate, str, strLJIIJ);
            }
        }
        ((Function0) aLambdaS103S1200000_21.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS103S1200000_21 aLambdaS103S1200000_21, Object obj) {
        FragmentActivity fragmentActivity;
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(it.provideBytes());
        if (templateBundleFromTemplate != null) {
            C0ZHL c0zhlB0 = ((SearchAiOptimizeModule) aLambdaS103S1200000_21.l2).B0();
            String strLJIIJ = null;
            if (c0zhlB0 != null) {
                fragmentActivity = c0zhlB0.LIZJ;
            } else {
                fragmentActivity = null;
            }
            C893940YvN c893940YvNLIZ = C894060YvZ.LIZ(fragmentActivity);
            if (c893940YvNLIZ != null) {
                String str = aLambdaS103S1200000_21.s0;
                C0ZHL c0zhlB02 = ((SearchAiOptimizeModule) aLambdaS103S1200000_21.l2).B0();
                if (c0zhlB02 != null) {
                    strLJIIJ = C897930Z4i.LJIIJ(c0zhlB02);
                }
                c893940YvNLIZ.Zk1(templateBundleFromTemplate, str, strLJIIJ);
            }
        }
        ((Function0) aLambdaS103S1200000_21.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS103S1200000_21 aLambdaS103S1200000_21, Object obj) {
        Object obj2;
        C877190YMo onClick = (C877190YMo) obj;
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c6098.d2157_i");
        sb.append(((SearchCommodityFeedBoxBannerViewHolder) aLambdaS103S1200000_21.l2).r + 1);
        String strRelease = StringBuilderCache.release(sb);
        PageFinder pageFinderVia = PageFinder.via(((SearchCommodityFeedBoxBannerViewHolder) aLambdaS103S1200000_21.l2).itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String string = null;
        ((SearchCommodityFeedBoxBannerViewHolder) aLambdaS103S1200000_21.l2).mobClick(aLambdaS103S1200000_21.s0, null, btmSDK.createReportParams(strRelease, pageFinderVia));
        SearchCommodityFeedBoxBannerViewHolder searchCommodityFeedBoxBannerViewHolder = (SearchCommodityFeedBoxBannerViewHolder) aLambdaS103S1200000_21.l2;
        View view = searchCommodityFeedBoxBannerViewHolder.itemView;
        JSONObject jSONObject = onClick.LIZ;
        String strLIZLLL = C0YNF.LIZLLL(searchCommodityFeedBoxBannerViewHolder.getContext());
        String str = onClick.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("c6098.d2157_i");
        sb2.append(((SearchCommodityFeedBoxBannerViewHolder) aLambdaS103S1200000_21.l2).r + 1);
        String strRelease2 = StringBuilderCache.release(sb2);
        Map<String, Object> logInfo = ((SearchAggregateCommodity) aLambdaS103S1200000_21.l1).getLogInfo();
        if (logInfo != null && (obj2 = logInfo.get("bst_group_type")) != null) {
            string = obj2.toString();
        }
        C615610NyW.LIZIZ(view, jSONObject, strLIZLLL, str, null, null, null, null, strRelease2, string, null, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S1200000_21(SearchCommodityFeedBoxBannerViewHolder searchCommodityFeedBoxBannerViewHolder, String str, SearchAggregateCommodity searchAggregateCommodity, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchCommodityFeedBoxBannerViewHolder;
        this.s0 = str;
        this.l1 = searchAggregateCommodity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S1200000_21(SearchAiOptimizeModule searchAiOptimizeModule, SearchAiOptimizeModule searchAiOptimizeModule2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = searchAiOptimizeModule;
        this.s0 = searchAiOptimizeModule2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS103S1200000_21(SearchOptimizeModule searchOptimizeModule, SearchOptimizeModule searchOptimizeModule2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = searchOptimizeModule;
        this.s0 = searchOptimizeModule2;
        this.l1 = str;
    }
}
