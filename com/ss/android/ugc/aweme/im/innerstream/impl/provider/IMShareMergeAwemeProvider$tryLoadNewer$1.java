package com.ss.android.ugc.aweme.im.innerstream.impl.provider;

import X.C02AA;
import X.C1731580v3J;
import X.C503630JiI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMShareMergeAwemeProvider$tryLoadNewer$1", f = "IMShareMergeAwemeBaseProvider.kt", i = {0}, l = {BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes29.dex */
public final class IMShareMergeAwemeProvider$tryLoadNewer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1731580v3J this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareMergeAwemeProvider$tryLoadNewer$1(C1731580v3J c1731580v3J, Continuation<? super IMShareMergeAwemeProvider$tryLoadNewer$1> continuation) {
        super(2, continuation);
        this.this$0 = c1731580v3J;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IMShareMergeAwemeProvider$tryLoadNewer$1 iMShareMergeAwemeProvider$tryLoadNewer$1 = new IMShareMergeAwemeProvider$tryLoadNewer$1(this.this$0, continuation);
        iMShareMergeAwemeProvider$tryLoadNewer$1.L$0 = obj;
        return iMShareMergeAwemeProvider$tryLoadNewer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Integer numBoxInt;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i == 1) {
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                obj2 = this.L$0;
                C1731580v3J c1731580v3J = this.this$0;
                int i2 = c1731580v3J.p + 1;
                List<ShareMergeItem> listLIZ = C02AA.LIZ(i2, i2 + 15, c1731580v3J.q);
                StringBuilder sb = new StringBuilder();
                sb.append("tryLoadNewer: start: ");
                sb.append(i2);
                sb.append(", itemList:");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                Iterator it = listLIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(Boxing.boxLong(((ShareMergeItem) it.next()).getMsgId()));
                }
                sb.append(arrayList);
                IMLog.i("IMShareMergeAwemeProvider", sb.toString());
                ShareMergeDataManager shareMergeDataManager = this.this$0.r;
                Intrinsics.checkNotNull(shareMergeDataManager);
                this.L$0 = obj2;
                this.label = 1;
                obj = shareMergeDataManager.LJIIIIZZ(i2, listLIZ, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List list = (List) obj;
            C1731580v3J c1731580v3J2 = this.this$0;
            if (c1731580v3J2.g != 3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLoadNewer: !LOAD_STATUS_LOAD_NEWER ");
                if (list != null) {
                    numBoxInt = Boxing.boxInt(list.size());
                } else {
                    numBoxInt = null;
                }
                sb2.append(numBoxInt);
                sb2.append(", ");
                sb2.append(this.this$0.LJIJI().size());
                IMLog.i("IMShareMergeAwemeProvider", StringBuilderCache.release(sb2));
                return Unit.INSTANCE;
            }
            c1731580v3J2.p += list.size();
            C1731580v3J c1731580v3J3 = this.this$0;
            if (c1731580v3J3.p >= ((ArrayList) c1731580v3J3.q).size() - 1) {
                z = false;
            }
            c1731580v3J3.i = z;
            TransmitHandler transmitHandler = C503630JiI.LIZ;
            C503630JiI.LIZJ(obj2, 0L, new ALambdaS559S0200000_34(list, (List<Message>) this.this$0, (C1731580v3J) 73));
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.pro4.IMShareMergeAwemeProvider$tryLoadNewer$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryLoadNewer: e ");
            sb3.append(e);
            IMLog.i(StringBuilderCache.release(sb3));
            return Unit.INSTANCE;
        }
    }
}
