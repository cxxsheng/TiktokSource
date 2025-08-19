package com.ss.android.ugc.aweme.feed.playlettab.pintop;

import X.AbstractC2210941BYj;
import X.C1BYR;
import X.InterfaceC1013930cNo;
import Y.AConsumerS110S0100000_23;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopTriggerType;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS101S0400000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PlayletTabPinTopTracker implements InterfaceC1013930cNo {
    @Override // X.InterfaceC1013930cNo
    public final String LIZ() {
        return "homepage_playlet_stream";
    }

    @Override // X.InterfaceC1013930cNo
    public final void LIZIZ(String componentId, PinTopDismissReason dismissReason, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
    }

    @Override // X.InterfaceC1013930cNo
    public final void LIZJ(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
    }

    @Override // X.InterfaceC1013930cNo
    public final void LIZLLL(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
    }

    @Override // X.InterfaceC1013930cNo
    public final void LJII(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
    }

    public static boolean LJIIIIZZ(Map map) {
        if (map != null && map.containsKey("playlet_tab_params") && map.get("playlet_tab_params") != null && (map.get("playlet_tab_params") instanceof Map)) {
            Object obj = map.get("playlet_tab_params");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            Map map2 = (Map) obj;
            if (map2.containsKey("pin_style")) {
                if ((map2.get("pin_style") instanceof Integer) && Intrinsics.areEqual(map2.get("pin_style"), (Object) 2)) {
                    return true;
                }
                if ((map2.get("pin_style") instanceof Double) && Intrinsics.areEqual(map2.get("pin_style"), Double.valueOf(2.0d))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static C1BYR LJIIIZ(AbstractC2210941BYj abstractC2210941BYj, Map map) {
        if (map != null && map.containsKey("playlet_tab_params") && map.get("playlet_tab_params") != null && (map.get("playlet_tab_params") instanceof Map)) {
            Object obj = map.get("playlet_tab_params");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            Map map2 = (Map) obj;
            if (map2.containsKey("text") && map2.get("text") != null && map2.containsKey("pic_url") && map2.get("pic_url") != null && (abstractC2210941BYj instanceof C1BYR)) {
                String strValueOf = String.valueOf(map2.get("text"));
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(String.valueOf(map2.get("pic_url"))));
                return C1BYR.LIZIZ((C1BYR) abstractC2210941BYj, null, strValueOf, urlModel, null, null, 25);
            }
        }
        return null;
    }

    @Override // X.InterfaceC1013930cNo
    public final void LJ(String componentId, Map<String, ? extends Object> map) {
        Observable<PlayletTabPopupResponse> observableLJI;
        Observable<PlayletTabPopupResponse> observableSubscribeOn;
        Observable<PlayletTabPopupResponse> observableObserveOn;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (LJIIIIZZ(map) && (observableLJI = PlayletTabService.LJJIJIIJI().LJI("homepage_playlet_stream", "pre_sort")) != null && (observableSubscribeOn = observableLJI.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 381), 54), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 382), 54));
        }
    }

    @Override // X.InterfaceC1013930cNo
    public final void LJFF(String componentId, AbstractC2210941BYj style, PinTopTriggerType triggerType, Function1 isIntercept) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(isIntercept, "isIntercept");
        isIntercept.invoke(Boolean.FALSE);
    }

    @Override // X.InterfaceC1013930cNo
    public final void LJI(String componentId, AbstractC2210941BYj style, Map<String, ? extends Object> map, Function3<? super Boolean, ? super AbstractC2210941BYj, ? super Function1<? super Boolean, Unit>, Unit> modifyResult) {
        Observable<PlayletTabPopupResponse> observableSubscribeOn;
        Observable<PlayletTabPopupResponse> observableObserveOn;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(modifyResult, "modifyResult");
        if (!LJIIIIZZ(map)) {
            modifyResult.invoke(Boolean.FALSE, style, AFLambdaS381S0000000_23.get$arr$(204));
            return;
        }
        Observable<PlayletTabPopupResponse> observableLJI = PlayletTabService.LJJIJIIJI().LJI("series_tab_pre_sort", "");
        if (observableLJI != null && (observableSubscribeOn = observableLJI.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS101S0400000_23((Function3) modifyResult, (Function3<? super Boolean, ? super AbstractC2210941BYj, ? super Function1<? super Boolean, Unit>, Unit>) style, (AbstractC2210941BYj) this, (PlayletTabPinTopTracker) map, (Map<String, ? extends Object>) 10), 54), new AConsumerS110S0100000_23((Function1) new ALambdaS101S0400000_23(this, (PlayletTabPinTopTracker) style, (AbstractC2210941BYj) map, (Map<String, ? extends Object>) modifyResult, (Function3<? super Boolean, ? super AbstractC2210941BYj, ? super Function1<? super Boolean, Unit>, Unit>) 11), 54));
        }
    }
}
