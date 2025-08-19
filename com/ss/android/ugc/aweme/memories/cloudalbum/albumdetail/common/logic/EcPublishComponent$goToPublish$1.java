package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C0MDO;
import X.C501180JeL;
import X.C527610Kfs;
import X.C528780Khl;
import X.C528800Khn;
import X.InterfaceC527650Kfw;
import X.InterfaceC527700Kg1;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent$goToPublish$1", f = "EcPublishComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcPublishComponent$goToPublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ Function1<Boolean, Unit> $onDone;
    public final /* synthetic */ List<C528800Khn> $originAssets;
    public int label;
    public final /* synthetic */ EcPublishComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcPublishComponent$goToPublish$1(EcPublishComponent ecPublishComponent, List<C528800Khn> list, Function1<? super Boolean, Unit> function1, String str, Continuation<? super EcPublishComponent$goToPublish$1> continuation) {
        super(2, continuation);
        this.this$0 = ecPublishComponent;
        this.$originAssets = list;
        this.$onDone = function1;
        this.$enterFrom = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcPublishComponent$goToPublish$1(this.this$0, this.$originAssets, this.$onDone, this.$enterFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EcPublishComponent ecPublishComponent = this.this$0;
            ecPublishComponent.getClass();
            BuildersKt__Builders_commonKt.launch$default(ecPublishComponent, C0MDO.LIZ, null, new EcPublishComponent$showDialog$1(ecPublishComponent, null), 2, null);
            List<C528800Khn> list = this.$originAssets;
            if (list != null && !list.isEmpty()) {
                List<C528800Khn> list2 = this.$originAssets;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (((C528800Khn) it.next()).LIZ == null) {
                        }
                    }
                }
                List<C528800Khn> list3 = this.$originAssets;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
                this.this$0.getClass();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    C528800Khn c528800Khn = (C528800Khn) it3.next();
                    C528780Khl c528780Khl = c528800Khn.LIZ;
                    Intrinsics.checkNotNull(c528780Khl);
                    if (c528780Khl.LJI()) {
                        c528800Khn.LJFF = c528780Khl.LIZJ();
                        c528800Khn.LJI = true;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EcPublishComponent getAllValidAsset hasLocal ");
                        sb.append(c528780Khl.LIZJ());
                        C501180JeL.LIZ(StringBuilderCache.release(sb));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    Object next = it4.next();
                    C528800Khn c528800Khn2 = (C528800Khn) next;
                    C528780Khl c528780Khl2 = c528800Khn2.LIZ;
                    Intrinsics.checkNotNull(c528780Khl2);
                    boolean zLJFF = c528780Khl2.LJFF();
                    if (c528800Khn2.LJI || zLJFF) {
                        arrayList2.add(next);
                    }
                }
                final List<C528800Khn> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                if (mutableList != null && !mutableList.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : mutableList) {
                        if (!((C528800Khn) obj2).LJI) {
                            arrayList3.add(obj2);
                        }
                    }
                    final List<C528800Khn> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                    if (mutableList2 != null && !mutableList2.isEmpty()) {
                        EcPublishComponent ecPublishComponent2 = this.this$0;
                        InterfaceC527700Kg1 interfaceC527700Kg1 = (InterfaceC527700Kg1) ecPublishComponent2.e.getValue(ecPublishComponent2, EcPublishComponent.f11200m[0]);
                        C527610Kfs c527610Kfs = new C527610Kfs(this.$enterFrom, false, false, true, false, false, new File(EcFileUtils.LIZJ(EcFileUtils.WorkspaceDir.PREVIEW)));
                        final EcPublishComponent ecPublishComponent3 = this.this$0;
                        final List<C528800Khn> list4 = this.$originAssets;
                        final Function1<Boolean, Unit> function1 = this.$onDone;
                        interfaceC527700Kg1.s70(mutableList2, c527610Kfs, new InterfaceC527650Kfw() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent$goToPublish$1.2
                            @Override // X.InterfaceC527650Kfw
                            public final void onSuccess() {
                                ecPublishComponent3.x0(list4, mutableList, mutableList2, function1);
                            }

                            @Override // X.InterfaceC527650Kfw
                            public final void LIZ(int i, String errorMsg, List<String> failedList) {
                                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                Intrinsics.checkNotNullParameter(failedList, "failedList");
                                CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new ALambdaS896S0100000_12((List) failedList, (List<String>) 530));
                                if (i == 20113) {
                                    Function1<Boolean, Unit> function12 = function1;
                                    if (function12 != null) {
                                        function12.invoke(Boolean.FALSE);
                                    }
                                    EcPublishComponent ecPublishComponent4 = ecPublishComponent3;
                                    KProperty<Object>[] kPropertyArr = EcPublishComponent.f11200m;
                                    ecPublishComponent4.t0(1, true);
                                    return;
                                }
                                List<C528800Khn> list5 = mutableList;
                                if (list5 != null && !list5.isEmpty()) {
                                    ecPublishComponent3.x0(list4, mutableList, mutableList2, function1);
                                    return;
                                }
                                Function1<Boolean, Unit> function13 = function1;
                                if (function13 != null) {
                                    function13.invoke(Boolean.FALSE);
                                }
                                EcPublishComponent ecPublishComponent5 = ecPublishComponent3;
                                KProperty<Object>[] kPropertyArr2 = EcPublishComponent.f11200m;
                                ecPublishComponent5.t0(0, true);
                            }
                        });
                    } else {
                        this.this$0.x0(this.$originAssets, mutableList, null, this.$onDone);
                    }
                    return Unit.INSTANCE;
                }
                C501180JeL.LIZ("EcPublishComponent all assets are invalid cause validList is empty, return");
                Function1<Boolean, Unit> function12 = this.$onDone;
                if (function12 != null) {
                    function12.invoke(Boxing.boxBoolean(false));
                }
                this.this$0.t0(0, true);
                return Unit.INSTANCE;
            }
            C501180JeL.LIZ("EcPublishComponent assets are invalid! return");
            Function1<Boolean, Unit> function13 = this.$onDone;
            if (function13 != null) {
                function13.invoke(Boxing.boxBoolean(false));
            }
            this.this$0.t0(0, true);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
