package com.bytedance.ies.ugc.aweme.cube.preload;

import X.C1500250p2C;
import X.C1532150pre;
import X.C537870KwQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.cube.preload.LynxTemplatePreLoader$preload$1", f = "LynxTemplatePreLoader.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LynxTemplatePreLoader$preload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delayTimeMillis;
    public final /* synthetic */ Type $dynamic;
    public final /* synthetic */ boolean $preloadToMemory;
    public final /* synthetic */ List<String> $templates;
    public final /* synthetic */ String $timing;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxTemplatePreLoader$preload$1(long j, List<String> list, Type type, String str, boolean z, Continuation<? super LynxTemplatePreLoader$preload$1> continuation) {
        super(2, continuation);
        this.$delayTimeMillis = j;
        this.$templates = list;
        this.$dynamic = type;
        this.$timing = str;
        this.$preloadToMemory = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LynxTemplatePreLoader$preload$1(this.$delayTimeMillis, this.$templates, this.$dynamic, this.$timing, this.$preloadToMemory, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        List<String> list;
        Type type;
        String str;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    z = this.Z$0;
                    str = (String) this.L$2;
                    type = (Type) this.L$1;
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long j = this.$delayTimeMillis;
                list = this.$templates;
                type = this.$dynamic;
                str = this.$timing;
                z = this.$preloadToMemory;
                if (j > 0) {
                    this.L$0 = list;
                    this.L$1 = type;
                    this.L$2 = str;
                    this.Z$0 = z;
                    this.label = 1;
                    if (DelayKt.delay(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            Map mapLIZJ = LynxTemplatePreLoader.LIZJ(list);
            if (mapLIZJ != null) {
                for (Map.Entry entry : mapLIZJ.entrySet()) {
                    String str2 = (String) entry.getKey();
                    List list2 = (List) entry.getValue();
                    if (type == Type.FromLocal || C1500250p2C.LIZ(str2, str)) {
                        int i2 = C537870KwQ.LIZ[type.ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 3) {
                                    Iterator<T> it = list.iterator();
                                    while (it.hasNext()) {
                                        LynxTemplatePreLoader.LJ((String) it.next());
                                    }
                                }
                            } else if (!GeckoUtils.checkExist(C1532150pre.LJ.LIZ(), str2)) {
                                LynxTemplatePreLoader.LIZIZ(list2, z);
                            } else if (z) {
                                Iterator<T> it2 = list.iterator();
                                while (it2.hasNext()) {
                                    LynxTemplatePreLoader.LJ((String) it2.next());
                                }
                            }
                        } else {
                            LynxTemplatePreLoader.LIZIZ(list2, z);
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.pre1.LynxTemplatePreLoader$preload$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("Cube", "lynx templates " + this.$templates + " preload error: " + thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}
