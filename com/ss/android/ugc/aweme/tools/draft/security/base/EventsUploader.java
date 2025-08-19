package com.ss.android.ugc.aweme.tools.draft.security.base;

import X.AbstractC2383301IBh;
import Y.AConsumerS137S0100000_50;
import com.GlobalProxyLancet;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizConfig;
import com.ss.android.ugc.aweme.tools.draft.security.api.XBizAPIs;
import com.ss.android.ugc.aweme.tools.draft.security.api.XBizRsp;
import com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBService;
import com.ss.android.ugc.aweme.tools.draft.security.events.ExtraInfoPackKt;
import com.ss.android.ugc.aweme.tools.draft.security.util.XBizMobKt;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes47.dex */
public final class EventsUploader {
    public static final EventsUploader LIZ = new EventsUploader();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(562));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(561));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.1FRI] */
    public final synchronized void LIZ(final boolean z) {
        XBizMobKt.LJII();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final List<AbstractC2383301IBh> listLJ = ((XBizDBService) LIZJ.getValue()).LJ(CreationXBizConfig.LIZ().LJIIIZ());
        if (!listLJ.isEmpty()) {
            XBizAPIs xBizAPIs = (XBizAPIs) LIZIZ.getValue();
            ?? r5 = new Object() { // from class: X.1FRI

                @SerializedName("aweme_event_info")
                public List<C2383401IBr> LIZ;

                public final void LIZ(List<C2383401IBr> list) {
                    this.LIZ = list;
                }
            };
            LinkedList linkedList = new LinkedList();
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                linkedList.add(ExtraInfoPackKt.LIZ((AbstractC2383301IBh) it.next()));
            }
            r5.LIZ(linkedList);
            xBizAPIs.sendMsg(r5).subscribeOn(Schedulers.io()).subscribe(new AConsumerS137S0100000_50((Function1) new Function1<XBizRsp, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.security.base.EventsUploader$uploadEvents$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(XBizRsp xBizRsp) {
                    long jLongValue;
                    Long failIndex = xBizRsp.getFailIndex();
                    if (failIndex != null) {
                        jLongValue = failIndex.longValue();
                    } else {
                        jLongValue = Long.MAX_VALUE;
                    }
                    int i = 0;
                    for (Object obj : listLJ) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        AbstractC2383301IBh abstractC2383301IBh = (AbstractC2383301IBh) obj;
                        if (i < jLongValue) {
                            EventsUploader eventsUploader = EventsUploader.LIZ;
                            EventsUploader.LIZJ.getValue().getClass();
                            XBizDBService.LIZJ(abstractC2383301IBh);
                        }
                        i = i2;
                    }
                    XBizMobKt.LJI(listLJ.size(), System.currentTimeMillis() - jCurrentTimeMillis, (int) jLongValue, null, true);
                    if (z) {
                        EventsUploader.LIZ.LIZ(true);
                    }
                    return Unit.INSTANCE;
                }
            }, 52), new AConsumerS137S0100000_50((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.security.base.EventsUploader$uploadEvents$2$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.base.EventsUploader$uploadEvents$2$3$1", f = "EventsUploader.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.tools.draft.security.base.EventsUploader$uploadEvents$2$3$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ boolean $loop;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$loop = z;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$loop, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            long jLJIIJ = CreationXBizConfig.LIZ().LJIIJ();
                            this.label = 1;
                            if (DelayKt.delay(jLJIIJ, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (this.$loop) {
                            EventsUploader.LIZ.LIZ(true);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    XBizMobKt.LJI(listLJ.size(), System.currentTimeMillis() - jCurrentTimeMillis, 0, th.getMessage(), false);
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(z, null), 2, null);
                    return Unit.INSTANCE;
                }
            }, 52));
        }
    }
}
