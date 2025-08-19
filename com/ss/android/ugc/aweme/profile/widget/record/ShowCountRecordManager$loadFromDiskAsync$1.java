package com.ss.android.ugc.aweme.profile.widget.record;

import X.C083400Cv;
import X.C0GEO;
import X.C0GEQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.widget.record.ShowCountRecordManager$loadFromDiskAsync$1", f = "ShowCountRecordManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ShowCountRecordManager$loadFromDiskAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public ShowCountRecordManager$loadFromDiskAsync$1(Continuation<? super ShowCountRecordManager$loadFromDiskAsync$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShowCountRecordManager$loadFromDiskAsync$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        C0GEO c0geoLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                HashSet hashSet = new HashSet();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = C083400Cv.LIZ * 24 * 60 * 60 * 1000;
                Iterator<T> it = ShowCountRecordManager.LIZIZ().getAll().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object value = entry.getValue();
                    if ((value instanceof String) && (str = (String) value) != null && (c0geoLIZ = C0GEQ.LIZ(str)) != null) {
                        if (jCurrentTimeMillis - c0geoLIZ.LIZJ <= j && j >= 0) {
                            ShowCountRecordManager.LIZIZ.put(entry.getKey(), c0geoLIZ);
                        } else {
                            Boxing.boxBoolean(hashSet.add(entry.getKey()));
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ShowCountRecordManager.LIZIZ().erase((String) it2.next());
                }
                Lazy lazy = ShowCountRecordManager.LIZ;
                ShowCountRecordManager.LIZJ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.w.rec.ShowCountRecordManager$loadFromDiskAsync$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy2 = ShowCountRecordManager.LIZ;
                ShowCountRecordManager.LIZJ = false;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
