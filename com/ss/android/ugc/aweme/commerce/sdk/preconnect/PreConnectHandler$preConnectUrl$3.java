package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C0GBZ;
import X.C415560GBb;
import X.InterfaceC415550GBa;
import X.InterfaceC415570GBc;
import X.InterfaceC415590GBe;
import X.InterfaceC415610GBg;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.preconnect.IPreConnectModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$preConnectUrl$3", f = "PreConnectService.kt", i = {0}, l = {243, 282, 284}, m = "invokeSuspend", n = {"newUrls"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PreConnectHandler$preConnectUrl$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IPreConnectModel $data;
    public Object L$0;
    public int label;
    public final /* synthetic */ PreConnectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectHandler$preConnectUrl$3(PreConnectHandler preConnectHandler, IPreConnectModel iPreConnectModel, Continuation<? super PreConnectHandler$preConnectUrl$3> continuation) {
        super(2, continuation);
        this.this$0 = preConnectHandler;
        this.$data = iPreConnectModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectHandler$preConnectUrl$3(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set linkedHashSet;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            linkedHashSet = (Set) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            PreConnectHandler preConnectHandler = this.this$0;
            IPreConnectModel iPreConnectModel = this.$data;
            preConnectHandler.getClass();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            if (iPreConnectModel instanceof InterfaceC415550GBa) {
                linkedHashSet2.addAll(((InterfaceC415550GBa) iPreConnectModel).getList());
            } else if (iPreConnectModel instanceof InterfaceC415570GBc) {
                linkedHashSet2.add(iPreConnectModel);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof InterfaceC415590GBe) || (next instanceof InterfaceC415610GBg)) {
                    arrayList.add(next);
                }
            }
            linkedHashSet = new LinkedHashSet();
            PreConnectHandler preConnectHandler2 = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(arrayList, preConnectHandler2, linkedHashSet, null);
            this.L$0 = linkedHashSet;
            this.label = 1;
            if (preConnectHandler2.LIZJ(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Job job = this.this$0.c;
        if (job != null && job.isActive() && linkedHashSet.size() > 0) {
            PreConnectHandler preConnectHandler3 = this.this$0;
            this.L$0 = null;
            this.label = 2;
            preConnectHandler3.getClass();
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PreConnectHandler$preConnectUrls$2(linkedHashSet, preConnectHandler3, null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            PreConnectHandler preConnectHandler4 = this.this$0;
            this.L$0 = null;
            this.label = 3;
            preConnectHandler4.getClass();
            Object objWithContext2 = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new PreConnectHandler$runPreConnectTask$2(preConnectHandler4, null), this);
            if (objWithContext2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext2 = Unit.INSTANCE;
            }
            if (objWithContext2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$preConnectUrl$3$1", f = "PreConnectService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$preConnectUrl$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<HashMap<String, C0GBZ>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<InterfaceC415570GBc> $list;
        public final /* synthetic */ Set<String> $newUrls;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ PreConnectHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends InterfaceC415570GBc> list, PreConnectHandler preConnectHandler, Set<String> set, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$list = list;
            this.this$0 = preConnectHandler;
            this.$newUrls = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$list, this.this$0, this.$newUrls, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(HashMap<String, C0GBZ> map, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(map, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HashMap map = (HashMap) this.L$0;
                for (InterfaceC415570GBc interfaceC415570GBc : this.$list) {
                    int iCurrentTimeMillis = (int) System.currentTimeMillis();
                    if (interfaceC415570GBc instanceof InterfaceC415590GBe) {
                        InterfaceC415590GBe interfaceC415590GBe = (InterfaceC415590GBe) interfaceC415570GBc;
                        if (interfaceC415590GBe.getOwner().getCurrentState() != Lifecycle.State.DESTROYED) {
                            iCurrentTimeMillis = interfaceC415590GBe.getOwner().hashCode();
                            C0GBZ c0gbz = (C0GBZ) map.get(interfaceC415570GBc.getHost());
                            if (c0gbz != null && c0gbz.LIZLLL.contains(Integer.valueOf(iCurrentTimeMillis)) && !c0gbz.LJ.contains(Integer.valueOf(iCurrentTimeMillis))) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("preConnectUrl hasRun ");
                                sb.append(interfaceC415570GBc.getHost());
                                PreConnectServiceKt.LIZ(StringBuilderCache.release(sb));
                            } else {
                                C0GBZ c0gbz2 = (C0GBZ) map.get(interfaceC415570GBc.getHost());
                                if (c0gbz2 == null || !c0gbz2.LIZLLL(iCurrentTimeMillis)) {
                                    InterfaceC415590GBe interfaceC415590GBe2 = (InterfaceC415590GBe) interfaceC415570GBc;
                                    interfaceC415590GBe2.getOwner().addObserver(new C415560GBb(this.this$0, interfaceC415590GBe2, iCurrentTimeMillis));
                                }
                            }
                        }
                    }
                    String host = interfaceC415570GBc.getHost();
                    C0GBZ c0gbz3 = (C0GBZ) map.get(host);
                    if (c0gbz3 == null) {
                        c0gbz3 = new C0GBZ();
                        Intrinsics.checkNotNullParameter(host, "<set-?>");
                        c0gbz3.LIZ = host;
                        interfaceC415570GBc.LIZ();
                        map.put(host, c0gbz3);
                        this.$newUrls.add(host);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("connect-create：");
                        sb2.append(c0gbz3.LIZ);
                        sb2.append(",type:");
                        if (interfaceC415570GBc instanceof InterfaceC415610GBg) {
                            str = "time";
                        } else {
                            str = "life";
                        }
                        sb2.append(str);
                        PreConnectServiceKt.LIZ(StringBuilderCache.release(sb2));
                    }
                    if (interfaceC415570GBc instanceof InterfaceC415610GBg) {
                        c0gbz3.LIZIZ = ((InterfaceC415610GBg) interfaceC415570GBc).getDuration();
                    } else if (interfaceC415570GBc instanceof InterfaceC415590GBe) {
                        if (c0gbz3.LJ.contains(Integer.valueOf(iCurrentTimeMillis))) {
                            c0gbz3.LJ.remove(Integer.valueOf(iCurrentTimeMillis));
                        }
                        if (!c0gbz3.LIZLLL.contains(Integer.valueOf(iCurrentTimeMillis))) {
                            c0gbz3.LIZLLL.add(Integer.valueOf(iCurrentTimeMillis));
                        }
                    }
                    if (c0gbz3.LIZIZ <= 0 && c0gbz3.LIZIZ() <= 0 && this.$newUrls.contains(host)) {
                        this.$newUrls.remove(host);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("connect-info duration:");
                    sb3.append(c0gbz3.LIZIZ);
                    sb3.append(",count:");
                    sb3.append(c0gbz3.LIZIZ());
                    PreConnectServiceKt.LIZ(StringBuilderCache.release(sb3));
                    c0gbz3.LIZJ = System.currentTimeMillis();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
