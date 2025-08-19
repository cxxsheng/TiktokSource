package kotlin.jvm.internal;

import X.C1FTA;
import X.C1FTD;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.JsEventSubscriberDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomTrackEvent;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes47.dex */
public class ALambdaS49S2200000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S2200000_50 aLambdaS49S2200000_50) {
        String str = aLambdaS49S2200000_50.s1;
        Map mapEmptyMap = (Map) aLambdaS49S2200000_50.l2;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        EcomTrackEvent ecomTrackEvent = new EcomTrackEvent(str, mapEmptyMap, null);
        JsEventSubscriberDelegate jsEventSubscriberDelegate = (JsEventSubscriberDelegate) aLambdaS49S2200000_50.l3;
        ecomTrackEvent.LIZJ(jsEventSubscriberDelegate.c, BtmSDK.INSTANCE.getPageId(PageFinder.via(jsEventSubscriberDelegate.a)), aLambdaS49S2200000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S2200000_50 aLambdaS49S2200000_50) {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("creationId: ");
        sb.append(((C1FTD) aLambdaS49S2200000_50.l3).LIZIZ);
        sb.append(", time: ");
        sb.append(aLambdaS49S2200000_50.s1);
        sb.append(", allRoutes: ");
        sb.append(aLambdaS49S2200000_50.s0);
        sb.append(", \n recentRecords: ");
        List list = (List) aLambdaS49S2200000_50.l2;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS410S0000000_50.get$arr$(80), 31, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        ALog.i("privacy_draft_save", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S2200000_50(String str, String str2, Map<String, ? extends Object> map, JsEventSubscriberDelegate jsEventSubscriberDelegate, String str3) {
        super(0);
        this.$t = str3;
        this.s1 = str;
        this.l2 = str2;
        this.l3 = map;
        this.s0 = jsEventSubscriberDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S2200000_50(C1FTD c1ftd, C1FTD c1ftd2, String str, String str2, List<C1FTA> list) {
        super(0);
        this.$t = list;
        this.l3 = c1ftd;
        this.s1 = c1ftd2;
        this.s0 = str;
        this.l2 = str2;
    }
}
