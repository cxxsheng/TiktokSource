package kotlin.jvm.internal;

import X.C887600Yl9;
import X.C898510Z6o;
import X.InterfaceC891850Ys0;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback.BaseDeleteItemModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS146S1100000_21 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS146S1100000_21 aLambdaS146S1100000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(((BaseDeleteItemModule) aLambdaS146S1100000_21.l1).J0(it), aLambdaS146S1100000_21.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS146S1100000_21 aLambdaS146S1100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL(aLambdaS146S1100000_21.s0, (JSONObject) aLambdaS146S1100000_21.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS146S1100000_21 aLambdaS146S1100000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLoadFailed((AnnieXLynxView) aLambdaS146S1100000_21.l1, aLambdaS146S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS146S1100000_21 aLambdaS146S1100000_21, Object obj) {
        String asString;
        Object data;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        String creativeIdStr;
        JsonObject log;
        JsonElement jsonElement;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        String strLJJ = null;
        if (businessDataItem != null && (log = businessDataItem.getLog()) != null && (jsonElement = log.get("search_result_id")) != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        BusinessDataItem businessDataItem2 = it.getBusinessDataItem();
        if (businessDataItem2 != null) {
            data = businessDataItem2.getData();
        } else {
            data = null;
        }
        if (data instanceof DynamicCardData) {
            dynamicPatch = (DynamicPatch) data;
        } else {
            dynamicPatch = null;
        }
        boolean z = false;
        if (dynamicPatch != null && ((awemeList = dynamicPatch.getAwemeList()) == null || awemeList.isEmpty() || dynamicPatch.getAwemeList().size() <= 1)) {
            AdEventUtil.INSTANCE.getClass();
            AwemeRawAd awemeRawAdLIZIZ = AdEventUtil.LIZIZ(dynamicPatch);
            if (awemeRawAdLIZIZ != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            if (StringExtKt.isNotNullOrEmpty(creativeIdStr)) {
                asString = creativeIdStr;
            }
        }
        if (Intrinsics.areEqual(asString, aLambdaS146S1100000_21.s0)) {
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = ((C887600Yl9) aLambdaS146S1100000_21.l1).e;
            if (interfaceC891850Ys0 != null) {
                strLJJ = interfaceC891850Ys0.LJJ(it);
            }
            if (!Intrinsics.areEqual(strLJJ, "1319040")) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1100000_21(String str, C887600Yl9 c887600Yl9, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c887600Yl9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1100000_21(AnnieXLynxView annieXLynxView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = annieXLynxView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1100000_21(String str, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1100000_21(BaseDeleteItemModule baseDeleteItemModule, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseDeleteItemModule;
        this.s0 = str;
    }
}
