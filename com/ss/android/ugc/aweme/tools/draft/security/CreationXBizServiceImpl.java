package com.ss.android.ugc.aweme.tools.draft.security;

import X.C0T71;
import Y.AConsumerS124S0100000_37;
import com.ss.android.ugc.aweme.property.CreationXBizExpr;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizNewEventExpr;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor;
import com.ss.android.ugc.aweme.tools.draft.security.events.ExtraInfoPackKt;
import com.ss.android.ugc.aweme.tools.draft.security.util.XBizMobKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CreationXBizServiceImpl {
    public static final CreationXBizServiceImpl LIZ = new CreationXBizServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(677));

    public final void LIZ() {
        if (CreationXBizExpr.LIZ()) {
            LIZIZ.getValue();
        }
    }

    public final void LIZIZ(XBizEvent value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!CreationXBizExpr.LIZ()) {
            return;
        }
        new ALambdaS843S0100000_12(value, 337);
        XBizMobKt.LJFF(value);
        value.LIZIZ.LIZ = Long.valueOf(System.currentTimeMillis());
        ((XBizMessageProcessor) LIZIZ.getValue()).LIZ.LIZ(value);
    }

    public final void LIZJ(Function0<? extends C0T71> eventBuilder) {
        Intrinsics.checkNotNullParameter(eventBuilder, "eventBuilder");
        if (!((Boolean) CreationXBizNewEventExpr.LIZ.getValue()).booleanValue()) {
            return;
        }
        C0T71 c0t71Invoke = eventBuilder.invoke();
        new ALambdaS849S0100000_18(c0t71Invoke, 380);
        XBizMobKt.LJFF(c0t71Invoke);
        c0t71Invoke.LIZIZ.LIZ = Long.valueOf(System.currentTimeMillis());
        ((XBizMessageProcessor) LIZIZ.getValue()).LIZ.LIZ(c0t71Invoke);
    }

    public final void LIZLLL(final String creationId, final Function1<? super List<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Single.create(new SingleOnSubscribe() { // from class: X.0zP2
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<List<String>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableXBizLocalCheck()) {
                    CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
                    XBizMessageProcessor xBizMessageProcessor = (XBizMessageProcessor) CreationXBizServiceImpl.LIZIZ.getValue();
                    String creationId2 = creationId;
                    xBizMessageProcessor.getClass();
                    Intrinsics.checkNotNullParameter(creationId2, "creationId");
                    List<AbstractC2383301IBh> listLJFF = xBizMessageProcessor.LIZ().LJFF(creationId2);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                    Iterator<T> it2 = listLJFF.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(GsonUtil.toJson(ExtraInfoPackKt.LIZ((AbstractC2383301IBh) it2.next())));
                    }
                    it.onSuccess(arrayList);
                    return;
                }
                it.onSuccess(CollectionsKt__CollectionsKt.emptyList());
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new Function1<List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl$queryXbizEvents$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
                List<? extends String> list2 = list;
                Function1<List<String>, Unit> function1 = callback;
                Intrinsics.checkNotNull(list2);
                function1.invoke(list2);
                return Unit.INSTANCE;
            }
        }, 44), new AConsumerS124S0100000_37((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl$queryXbizEvents$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                callback.invoke(CollectionsKt__CollectionsKt.emptyList());
                return Unit.INSTANCE;
            }
        }, 44));
    }
}
