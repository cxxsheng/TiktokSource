package com.ss.android.ugc.aweme.im.sdk.share.utils;

import X.C2060507vU;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.share.utils.IMSharePanelRemoveApi;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.RemoveFromSharePanelResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$recoverSharePanelRemoved$1", f = "ImSharePanelPopoverHelper.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ImSharePanelPopoverHelper$recoverSharePanelRemoved$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMContact> $contactList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImSharePanelPopoverHelper$recoverSharePanelRemoved$1(List<? extends IMContact> list, Continuation<? super ImSharePanelPopoverHelper$recoverSharePanelRemoved$1> continuation) {
        super(2, continuation);
        this.$contactList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImSharePanelPopoverHelper$recoverSharePanelRemoved$1(this.$contactList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$recoverSharePanelRemoved$1$2", f = "ImSharePanelPopoverHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$recoverSharePanelRemoved$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super RemoveFromSharePanelResponse>, Throwable, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super RemoveFromSharePanelResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.cancellable(FlowKt.flow(new AnonymousClass1(this.$contactList, null))), new AnonymousClass2(null));
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08x9
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    RemoveFromSharePanelResponse removeFromSharePanelResponse = (RemoveFromSharePanelResponse) obj2;
                    if (removeFromSharePanelResponse != null && removeFromSharePanelResponse.status_code == 0) {
                        C2325808xB.LIZIZ.LIZ(removeFromSharePanelResponse.LJJLIIIJLJLI());
                        ImSharePanelPopoverHelper imSharePanelPopoverHelper = ImSharePanelPopoverHelper.LIZ;
                        List<C1082780eAr> listLJJLIIIJLJLI = removeFromSharePanelResponse.LJJLIIIJLJLI();
                        imSharePanelPopoverHelper.getClass();
                        ImSharePanelPopoverHelper.LJI(listLJJLIIIJLJLI);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$recoverSharePanelRemoved$1$1", f = "ImSharePanelPopoverHelper.kt", i = {}, l = {172, 172}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$recoverSharePanelRemoved$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super RemoveFromSharePanelResponse>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<IMContact> $contactList;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends IMContact> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$contactList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$contactList, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super RemoveFromSharePanelResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            ArrayList arrayList;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                Lazy lazy = IMSharePanelRemoveApi.LIZ;
                C2060507vU c2060507vU = new C2060507vU(null);
                List<IMContact> list = this.$contactList;
                if (list != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (IMContact iMContact : list) {
                        ImSharePanelPopoverHelper.LIZ.getClass();
                        arrayList.add(ImSharePanelPopoverHelper.LIZIZ(iMContact));
                    }
                } else {
                    arrayList = null;
                }
                c2060507vU.LIZIZ(arrayList);
                ImSharePanelPopoverHelper imSharePanelPopoverHelper = ImSharePanelPopoverHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flow request recover list=");
                sb.append(c2060507vU.LIZ());
                String strRelease = StringBuilderCache.release(sb);
                imSharePanelPopoverHelper.getClass();
                ImSharePanelPopoverHelper.LJFF(null, strRelease);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = ((IMSharePanelRemoveApi.RealApi) IMSharePanelRemoveApi.LIZ.getValue()).spotlightSharePanelRecover(c2060507vU, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }
}
