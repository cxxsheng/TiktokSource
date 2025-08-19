package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory;

import X.C05I4;
import X.C1710770uVk;
import X.C1710830uVq;
import X.InterfaceC1710670uVa;
import X.InterfaceC1710680uVb;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderThreadCountExp;
import com.ss.android.ugc.aweme.im.abtest.ImNewContextSettings;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS83S0201000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayout$layoutHolder$cellHolderMapData$1", f = "CellLayout.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class CellLayout$layoutHolder$cellHolderMapData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1710770uVk>, Object> {
    public final /* synthetic */ List<InterfaceC1710670uVa<? extends C05I4>> $cellUIS;
    public final /* synthetic */ List<InterfaceC1710680uVb> $containerHolders;
    public final /* synthetic */ InterfaceC581950MlK $holderContext;
    public final /* synthetic */ ViewGroup $parent;
    public final /* synthetic */ Ref.ObjectRef<ConstraintLayout> $rootView;
    public final /* synthetic */ int $rootViewType;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CellLayout$layoutHolder$cellHolderMapData$1(List<? extends InterfaceC1710670uVa<? extends C05I4>> list, List<? extends InterfaceC1710680uVb> list2, InterfaceC581950MlK interfaceC581950MlK, ViewGroup viewGroup, Ref.ObjectRef<ConstraintLayout> objectRef, int i, Continuation<? super CellLayout$layoutHolder$cellHolderMapData$1> continuation) {
        super(2, continuation);
        this.$cellUIS = list;
        this.$containerHolders = list2;
        this.$holderContext = interfaceC581950MlK;
        this.$parent = viewGroup;
        this.$rootView = objectRef;
        this.$rootViewType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CellLayout$layoutHolder$cellHolderMapData$1(this.$cellUIS, this.$containerHolders, this.$holderContext, this.$parent, this.$rootView, this.$rootViewType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1710770uVk> continuation) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$cellUIS, this.$containerHolders, this.$holderContext, this.$parent, this.$rootView, this.$rootViewType, null);
            this.label = 1;
            obj = CoroutineScopeKt.coroutineScope(anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayout$layoutHolder$cellHolderMapData$1$1", f = "CellLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayout$layoutHolder$cellHolderMapData$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1710770uVk>, Object> {
        public final /* synthetic */ List<InterfaceC1710670uVa<? extends C05I4>> $cellUIS;
        public final /* synthetic */ List<InterfaceC1710680uVb> $containerHolders;
        public final /* synthetic */ InterfaceC581950MlK $holderContext;
        public final /* synthetic */ ViewGroup $parent;
        public final /* synthetic */ Ref.ObjectRef<ConstraintLayout> $rootView;
        public final /* synthetic */ int $rootViewType;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends InterfaceC1710670uVa<? extends C05I4>> list, List<? extends InterfaceC1710680uVb> list2, InterfaceC581950MlK interfaceC581950MlK, ViewGroup viewGroup, Ref.ObjectRef<ConstraintLayout> objectRef, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cellUIS = list;
            this.$containerHolders = list2;
            this.$holderContext = interfaceC581950MlK;
            this.$parent = viewGroup;
            this.$rootView = objectRef;
            this.$rootViewType = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$cellUIS, this.$containerHolders, this.$holderContext, this.$parent, this.$rootView, this.$rootViewType, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1710770uVk> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Context contextLIZIZ;
            int i;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ALambdaS83S0201000_34 aLambdaS83S0201000_34 = new ALambdaS83S0201000_34((Ref.ObjectRef) this.$rootView, (Ref.ObjectRef<ConstraintLayout>) this.$rootViewType, (int) this.$parent, (ViewGroup) 6);
                List<InterfaceC1710670uVa<? extends C05I4>> list = this.$cellUIS;
                List<InterfaceC1710680uVb> containerHolders = this.$containerHolders;
                InterfaceC581950MlK holderContext = this.$holderContext;
                ViewGroup parent = this.$parent;
                Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
                Intrinsics.checkNotNullParameter(containerHolders, "containerHolders");
                Intrinsics.checkNotNullParameter(holderContext, "holderContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 100;
                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                if (!((Boolean) ImNewContextSettings.LIZ.getValue()).booleanValue()) {
                    C1710830uVq c1710830uVq = C1710830uVq.LIZ;
                    int i2 = intRef.element;
                    int iIntValue = ((Number) ABCellViewHolderThreadCountExp.LIZ.getValue()).intValue();
                    if (iIntValue >= 0) {
                        int i3 = 0;
                        while (true) {
                            Context context = parent.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            i = i2 + 1;
                            linkedBlockingQueue.add(C1710830uVq.LIZ(i2, context));
                            if (i3 == iIntValue) {
                                break;
                            }
                            i3++;
                            i2 = i;
                        }
                        i2 = i;
                    }
                    intRef.element = i2;
                }
                C1710770uVk c1710770uVk = new C1710770uVk(new ConcurrentHashMap(), new ConcurrentHashMap(), new ConcurrentHashMap(), new LinkedBlockingQueue(), new LinkedBlockingQueue());
                CellLayoutKt.LIZ(list, containerHolders, holderContext, parent, c1710770uVk);
                int iIntValue2 = ((Number) ABCellViewHolderThreadCountExp.LIZ.getValue()).intValue() - 1;
                while (true) {
                    int i4 = iIntValue2 - 1;
                    if (iIntValue2 <= 0) {
                        break;
                    }
                    BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new CellLayoutKt$toMapAsync$1(parent, linkedBlockingQueue, intRef, c1710770uVk, null), 2, null);
                    iIntValue2 = i4;
                }
                if (((Boolean) ImNewContextSettings.LIZ.getValue()).booleanValue()) {
                    C1710830uVq c1710830uVq2 = C1710830uVq.LIZ;
                    Context context2 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    contextLIZIZ = c1710830uVq2.LIZJ(context2);
                } else {
                    int i5 = intRef.element;
                    intRef.element = i5 + 1;
                    contextLIZIZ = CellLayoutKt.LIZIZ(i5, parent, linkedBlockingQueue);
                }
                aLambdaS83S0201000_34.invoke(contextLIZIZ);
                CellLayoutKt.LIZJ(contextLIZIZ, c1710770uVk.LIZLLL, c1710770uVk.LJ);
                return c1710770uVk;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
