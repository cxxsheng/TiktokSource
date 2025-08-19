package com.bytedance.android.shopping.base.event;

import X.C325090Ci0;
import X.C334600CxL;
import X.C451301iW;
import X.InterfaceC328930CoC;
import Y.AActionS70S1200000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.util.BcmExtKt;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.event.eventdumper.ECEventDumper;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Completable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class EventActionImpl implements InterfaceC328930CoC {
    public final IECHostLogService a = new IECHostLogService() { // from class: com.bytedance.android.shopping.injector.Injector$provideIECHostLogService$1
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(414));

        @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
        public final void uploadExceptionInfo(long j, long j2, String scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
        }

        @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
        public final void setAbSDKVersion(String str) {
            IECHostLogService.DefaultImpls.setAbSDKVersion(this, str);
        }

        @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
        public final void monitorALog(Exception exc) {
            ((ECEventService) this.LIZ.getValue()).monitorALog(exc);
        }

        @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
        public final String addCommonParams(String str, boolean z) {
            return IECHostLogService.DefaultImpls.addCommonParams(this, str, z);
        }

        @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
        public final void logV3(String eventName, JSONObject params) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(params, "params");
            ((ECEventService) this.LIZ.getValue()).logV3(eventName, params);
        }

        @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
        public final void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
            ((ECEventService) this.LIZ.getValue()).monitorCommonLog(str, str2, jSONObject);
        }

        @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
        public final void logAdTrack(String str, List<String> list, Long l, String str2) {
            IECHostLogService.DefaultImpls.logAdTrack(this, str, list, l, str2);
        }

        @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
        public final void logV1(Context context, String eventName, String labelName, String value, long j, JSONObject ext_json) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(labelName, "labelName");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(ext_json, "ext_json");
            ((ECEventService) this.LIZ.getValue()).logV1(context, eventName, labelName, value, j, ext_json);
        }
    };
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(336));

    @Override // X.InterfaceC328930CoC
    public final Map<String, Object> getEventParams() {
        return LIZLLL();
    }

    public final Map<String, Object> LIZLLL() {
        return (Map) this.b.getValue();
    }

    public final void LIZIZ(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        MapsKt__MapsKt.putAll(LIZLLL(), SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(ArraysKt___ArraysKt.asSequence(params), (EventActionImpl$appendEventParams$1) new Function1<Pair<? extends String, ? extends Object>, Boolean>() { // from class: com.bytedance.android.shopping.base.event.EventActionImpl$appendEventParams$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends Object> pair) {
                boolean z;
                Pair<? extends String, ? extends Object> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getSecond() != null) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }), AFLambdaS359S0000000_7.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
    }

    @Override // X.InterfaceC328930CoC
    public final void X91(String value) {
        String str;
        Intrinsics.checkNotNullParameter(value, "value");
        Object obj = LIZLLL().get("entrance_info");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        LIZLLL().put("entrance_info", C451301iW.LIZ(str, value));
    }

    @Override // X.InterfaceC328930CoC
    public final void initEventContext(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        MapsKt__MapsKt.putAll(LIZLLL(), SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(ArraysKt___ArraysKt.asSequence(params), (AnonymousClass3) new Function1<Pair<? extends String, ? extends Object>, Boolean>() { // from class: com.bytedance.android.shopping.base.event.EventActionImpl.initEventContext.3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends Object> pair) {
                boolean z;
                Pair<? extends String, ? extends Object> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getSecond() != null) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }), AFLambdaS359S0000000_7.get$arr$(148)));
    }

    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Map<String, Object> mapLIZLLL = LIZLLL();
        Set<Map.Entry<String, ? extends Object>> setEntrySet = paramsMap.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (((Map.Entry) obj).getValue() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList2.add(TuplesKt.to(entry.getKey(), C334600CxL.LIZ(entry.getValue())));
        }
        MapsKt__MapsKt.putAll(mapLIZLLL, arrayList2);
    }

    public final void LJ(Map<String, ? extends Object> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Map<String, Object> mapLIZLLL = LIZLLL();
        Set<Map.Entry<String, ? extends Object>> setEntrySet = paramsMap.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (((Map.Entry) obj).getValue() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList2.add(TuplesKt.to(entry.getKey(), C334600CxL.LIZ(entry.getValue())));
        }
        MapsKt__MapsKt.putAll(mapLIZLLL, arrayList2);
    }

    public final void LIZJ(String actionName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        nk0(null, actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final void doEventAction(String actionName, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        nk0(null, actionName, MapsKt__MapsKt.toMap(params));
    }

    @Override // X.InterfaceC328930CoC
    public final void nk0(PageFinder pageFinder, String actionName, Map params) {
        String str;
        Map<String, ? extends Object> map;
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZLLL());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : params.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            arrayList.add(TuplesKt.to(entry2.getKey(), C334600CxL.LIZ(entry2.getValue())));
        }
        MapsKt__MapsKt.putAll(linkedHashMap, arrayList);
        Object obj = linkedHashMap.get("btm");
        if ((obj instanceof String) && (str = (String) obj) != null && !StringsKt__StringsKt.isBlank(str) && pageFinder != null) {
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, null);
            btmItemBuilder.withPageFinder(pageFinder);
            Object obj2 = linkedHashMap.get("bcm_description");
            if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                BcmExtKt.setDescription(btmItemBuilder, BcmParams.Companion.fromMap(map));
            }
            linkedHashMap.put("btm_id", btmItemBuilder.obtainEventBtmParams());
        }
        Completable completableFromAction = Completable.fromAction(new AActionS70S1200000_7(this, actionName, linkedHashMap, 3));
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "fromAction(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(completableFromAction).subscribe(new Action() { // from class: X.0D1W
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS95S0100000_7((Function1) new ALambdaS58S1000000_7(actionName, 7), 49));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZIZ(disposableSubscribe);
        ECEventDumper.Companion.hookHere(actionName, linkedHashMap, 5);
    }
}
