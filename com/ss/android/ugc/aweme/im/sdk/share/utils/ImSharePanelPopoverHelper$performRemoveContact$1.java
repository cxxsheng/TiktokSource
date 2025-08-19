package com.ss.android.ugc.aweme.im.sdk.share.utils;

import X.C2060507vU;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.share.utils.IMSharePanelRemoveApi;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.RemoveFromSharePanelResponse;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$performRemoveContact$1", f = "ImSharePanelPopoverHelper.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ImSharePanelPopoverHelper$performRemoveContact$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IMContact $contact;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function2<IMContact, Integer, Unit> $onConfirmRemove;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImSharePanelPopoverHelper$performRemoveContact$1(IMContact iMContact, Context context, Function2<? super IMContact, ? super Integer, Unit> function2, Continuation<? super ImSharePanelPopoverHelper$performRemoveContact$1> continuation) {
        super(2, continuation);
        this.$contact = iMContact;
        this.$context = context;
        this.$onConfirmRemove = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImSharePanelPopoverHelper$performRemoveContact$1(this.$contact, this.$context, this.$onConfirmRemove, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$performRemoveContact$1$2", f = "ImSharePanelPopoverHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$performRemoveContact$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super RemoveFromSharePanelResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super RemoveFromSharePanelResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(this.$context, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context context = this.$context;
                DuxToastV2.makeShowSystemToast$default(duxToastV2, context, context.getString(R.string.__res_0x7f114a55), null, null, 0, false, null, false, 252, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$performRemoveContact$1$1", f = "ImSharePanelPopoverHelper.kt", i = {}, l = {317, 317}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$performRemoveContact$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super RemoveFromSharePanelResponse>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IMContact $contact;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IMContact iMContact, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$contact = iMContact;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$contact, continuation);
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
                IMContact iMContact = this.$contact;
                ImSharePanelPopoverHelper.LIZ.getClass();
                c2060507vU.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(ImSharePanelPopoverHelper.LIZIZ(iMContact)));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flow request remove list=");
                sb.append(c2060507vU.LIZ());
                ImSharePanelPopoverHelper.LJFF(null, StringBuilderCache.release(sb));
                this.L$0 = flowCollector;
                this.label = 1;
                obj = ((IMSharePanelRemoveApi.RealApi) IMSharePanelRemoveApi.LIZ.getValue()).spotlightSharePanelRemove(c2060507vU, this);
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
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.cancellable(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(this.$contact, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO())), new AnonymousClass2(this.$context, null));
            final Function2<IMContact, Integer, Unit> function2 = this.$onConfirmRemove;
            final IMContact iMContact = this.$contact;
            final Context context = this.$context;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08xA
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean z;
                    String string;
                    RemoveFromSharePanelResponse removeFromSharePanelResponse = (RemoveFromSharePanelResponse) obj2;
                    if (removeFromSharePanelResponse != null && removeFromSharePanelResponse.status_code == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        C2325808xB.LIZIZ.LIZ(removeFromSharePanelResponse.LJJLIIIJLJLI());
                        ImSharePanelPopoverHelper imSharePanelPopoverHelper = ImSharePanelPopoverHelper.LIZ;
                        List<C1082780eAr> listLJJLIIIJLJLI = removeFromSharePanelResponse.LJJLIIIJLJLI();
                        imSharePanelPopoverHelper.getClass();
                        ImSharePanelPopoverHelper.LJI(listLJJLIIIJLJLI);
                        Function2<IMContact, Integer, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(iMContact, Boxing.boxInt(ImSharePanelPopoverHelper.LIZLLL));
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remove success, response=");
                        sb.append(removeFromSharePanelResponse);
                        ImSharePanelPopoverHelper.LJFF(null, StringBuilderCache.release(sb));
                    } else {
                        ImSharePanelPopoverHelper imSharePanelPopoverHelper2 = ImSharePanelPopoverHelper.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("remove fail, response=");
                        sb2.append(removeFromSharePanelResponse);
                        String strRelease = StringBuilderCache.release(sb2);
                        imSharePanelPopoverHelper2.getClass();
                        ImSharePanelPopoverHelper.LJFF(null, strRelease);
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        Context context2 = context;
                        if (removeFromSharePanelResponse == null || (string = removeFromSharePanelResponse.prompts) == null) {
                            string = context2.getString(R.string.__res_0x7f114a55);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, context2, string, null, null, 0, false, null, false, 252, null);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        DuxPopover duxPopover = ImSharePanelPopoverHelper.LIZJ;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        return Unit.INSTANCE;
    }
}
