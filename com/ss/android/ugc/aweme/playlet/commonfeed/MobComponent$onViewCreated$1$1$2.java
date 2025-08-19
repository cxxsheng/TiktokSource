package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1697090u9g;
import X.C403101ak;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public /* synthetic */ class MobComponent$onViewCreated$1$1$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public MobComponent$onViewCreated$1$1$2(Object obj) {
        super(1, obj, MobComponent.class, "mobCeAdPageSuccess", "mobCeAdPageSuccess(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        String previousPage;
        String logExtra;
        long jLongValue;
        Long longOrNull;
        Long creativeId;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MobComponent mobComponent = (MobComponent) this.receiver;
        Aweme currentAweme = mobComponent.getCurrentAweme();
        if (currentAweme != null && Intrinsics.areEqual(currentAweme.getAid(), p0) && currentAweme.isAd()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashMap<String, String> mobParams = currentAweme.getMobParams();
            if (mobParams != null) {
                MobComponent.LJZ(linkedHashMap, true, mobParams);
            }
            mobComponent.LJJZ(currentAweme, linkedHashMap);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", mobComponent.getEventType());
            FeedParam paramP = mobComponent.a.getParamP();
            if (paramP != null) {
                previousPage = paramP.getPreviousPage();
            } else {
                previousPage = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            C1697090u9g.LJIILJJIL(mobComponent.getEventType(), "ce_adpage_success", mapBuilder, currentAweme, null);
            Map<String, String> mapLJII = C1697090u9g.LJII(mobComponent.getEventType(), "ce_adpage_success", mapBuilder, currentAweme, null, Boolean.FALSE);
            JSONObject jSONObject = new JSONObject();
            C403101ak.LIZ(jSONObject, "is_ad_event", 1);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme);
            if (awemeRawAdLIZIZ != null) {
                logExtra = awemeRawAdLIZIZ.getLogExtra();
            } else {
                logExtra = null;
            }
            C403101ak.LIZ(jSONObject, "log_extra", logExtra);
            C403101ak.LIZ(jSONObject, "ad_extra_data", mapLJII);
            IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
            if (iAdEventDepend != null) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(currentAweme);
                long jLongValue2 = 0;
                if (awemeRawAdLIZIZ2 != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
                    jLongValue = creativeId.longValue();
                } else {
                    jLongValue = 0;
                }
                String aid = currentAweme.getAid();
                if (aid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid)) != null) {
                    jLongValue2 = longOrNull.longValue();
                }
                iAdEventDepend.onAdEvent("playlet", "ce_adpage_success", jLongValue, jLongValue2, jSONObject, "umeng");
            }
        }
    }
}
