package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.fe;

import X.C1009540cGj;
import X.C979490bUG;
import X.C982230bYg;
import X.C984140bbl;
import X.InterfaceC983050ba0;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public final class LifeGrouponTabRemoveCardJsEventSubscriber implements JsEventSubscriber {
    public final NearbyPageType a;
    public final NearbyContainerViewModel b;
    public NearbyC2CardData c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String string;
        String componentId;
        String componentId2;
        T tLaunch$default;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        this.b.getGuideCustomUiShow().setValue(Boolean.FALSE);
        XReadableMap params = jsEvent.getParams();
        if (params != null) {
            string = params.getString("source");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "close")) {
            InterfaceC983050ba0 cacheGuideTask = this.b.getCacheGuideTask();
            if (cacheGuideTask != null) {
                String strLIZ = cacheGuideTask.LIZ();
                if (strLIZ == null) {
                    strLIZ = "homepage_groupon";
                }
                String strLIZ2 = cacheGuideTask.LIZ();
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                cacheGuideTask.LJFF(new C1009540cGj(strLIZ, 0, strLIZ2, null, this.b.getExtraMap(), 17), PinTopDismissReason.CLOSE);
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getComponentId = ");
            InterfaceC983050ba0 cacheGuideTask2 = this.b.getCacheGuideTask();
            if (cacheGuideTask2 != null) {
                componentId = cacheGuideTask2.getComponentId();
            } else {
                componentId = null;
            }
            sb.append(componentId);
            Log.d("Craig", StringBuilderCache.release(sb));
            Map<String, C984140bbl> frequencyInfoMap = this.b.getFrequencyInfoMap();
            InterfaceC983050ba0 cacheGuideTask3 = this.b.getCacheGuideTask();
            if (cacheGuideTask3 != null) {
                componentId2 = cacheGuideTask3.getComponentId();
            } else {
                componentId2 = null;
            }
            C984140bbl c984140bbl = frequencyInfoMap.get(componentId2);
            if (c984140bbl == null) {
                tLaunch$default = 0;
            } else {
                tLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LifeGrouponTabRemoveCardJsEventSubscriber$onReceiveJsEvent$2$1$1$1(c984140bbl, null), 2, null);
            }
            callResult.value = tLaunch$default;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        this.b.setCacheGuideTask(null);
        NearbyC2CardData nearbyC2CardData = this.c;
        if (nearbyC2CardData == null) {
            return;
        }
        CrashlyticsWrapper.log("RemoveCardJsTabPinTop", "onReceiveJsEvent");
        C979490bUG.LIZ(new C982230bYg(nearbyC2CardData), this.a);
        this.c = null;
    }

    public LifeGrouponTabRemoveCardJsEventSubscriber(NearbyContainerViewModel containerVM, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        this.a = pageType;
        this.b = containerVM;
    }
}
