package com.ss.android.ugc.aweme.homepage.touch;

import X.C1021060cZJ;
import X.C1021350cZm;
import X.C1021970cam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$collectComponentDisplayQueue$2$1", f = "MsgReachHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class MsgReachHandler$collectComponentDisplayQueue$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<C1021350cZm>>, Object> {
    public int label;
    public final /* synthetic */ MsgReachHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandler$collectComponentDisplayQueue$2$1(MsgReachHandler msgReachHandler, Continuation<? super MsgReachHandler$collectComponentDisplayQueue$2$1> continuation) {
        super(2, continuation);
        this.this$0 = msgReachHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgReachHandler$collectComponentDisplayQueue$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<C1021350cZm>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1021060cZJ c1021060cZJLIZ;
        boolean z;
        MsgReachHandler.MsgReachNextSignal second;
        ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            C1021970cam c1021970cam = this.this$0.LJ;
            if (c1021970cam != null && (c1021060cZJLIZ = c1021970cam.LIZ()) != null) {
                MsgReachHandler msgReachHandler = this.this$0;
                C1021970cam c1021970cam2 = msgReachHandler.LJ;
                if (c1021970cam2 != null && c1021970cam2.LIZIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    StringBuilder sb = new StringBuilder("collect showingState component fail because isDismiss: ");
                    C1021970cam c1021970cam3 = msgReachHandler.LJ;
                    if (c1021970cam3 != null && (conflatedEventBus = c1021970cam3.LIZJ) != null) {
                        second = conflatedEventBus.LIZ.getValue().getSecond();
                    } else {
                        second = null;
                    }
                    sb.append(second);
                    ALog.i("MsgReachHandler", sb.toString());
                } else {
                    C1021350cZm c1021350cZm = c1021060cZJLIZ.LJFF;
                    c1021350cZm.LJIL(msgReachHandler.LJIIIZ(c1021060cZJLIZ, true));
                    c1021350cZm.LJIJJLI(1);
                    Boxing.boxBoolean(arrayList.add(c1021350cZm));
                }
            }
            try {
                MsgReachHandler msgReachHandler2 = this.this$0;
                Iterator it = ((ArrayDeque) msgReachHandler2.LJFF).iterator();
                while (it.hasNext()) {
                    C1021060cZJ c1021060cZJ = (C1021060cZJ) it.next();
                    C1021350cZm c1021350cZm2 = c1021060cZJ.LJFF;
                    Intrinsics.checkNotNull(c1021060cZJ);
                    c1021350cZm2.LJIL(msgReachHandler2.LJIIIZ(c1021060cZJ, false));
                    arrayList.add(c1021350cZm2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.MsgReachHandler$collectComponentDisplayQueue$2$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("MsgReachHandler", "collect component display queue for " + this.this$0.LIZ + " error: " + e.getMessage());
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
