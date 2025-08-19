package com.bytedance.ies.popviewmanager.persistence;

import X.C19527511Li;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.ShowMobType;
import com.bytedance.ies.popviewmanager.StopMobType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Iterator;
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
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.persistence.PopViewMobRepoHelper$mobLastLaunchMsg$1", f = "PopViewMobRepoHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PopViewMobRepoHelper$mobLastLaunchMsg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, ?> $mobMses;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopViewMobRepoHelper$mobLastLaunchMsg$1(Map<String, ?> map, Continuation<? super PopViewMobRepoHelper$mobLastLaunchMsg$1> continuation) {
        super(2, continuation);
        this.$mobMses = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PopViewMobRepoHelper$mobLastLaunchMsg$1 popViewMobRepoHelper$mobLastLaunchMsg$1 = new PopViewMobRepoHelper$mobLastLaunchMsg$1(this.$mobMses, continuation);
        popViewMobRepoHelper$mobLastLaunchMsg$1.L$0 = obj;
        return popViewMobRepoHelper$mobLastLaunchMsg$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Iterator<T> it = this.$mobMses.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        str = (String) value;
                    } else {
                        str = null;
                    }
                    C19527511Li.LIZ(new ALambdaS837S0100000_6(entry, (Map.Entry<String, ? extends Object>) 247));
                    if (str != null) {
                        HashMap<String, String> map = (HashMap) PopViewMobRepoHelper.LIZJ.fromJson(str, new TypeToken<HashMap<String, String>>() { // from class: X.089e
                        }.getType());
                        if (StringsKt__StringsJVMKt.startsWith$default((String) entry.getKey(), "show", false, 2, null)) {
                            Intrinsics.checkNotNull(map);
                            map.put("type", ShowMobType.KILL_APP.getValue());
                            PopViewManager.LIZ.getClass();
                            Function2<String, HashMap<String, String>, Unit> function2 = PopViewManager.LIZIZ().LJIILIIL;
                            if (function2 != null) {
                                function2.invoke("popview_show", map);
                            }
                        } else if (StringsKt__StringsJVMKt.startsWith$default((String) entry.getKey(), "stop", false, 2, null)) {
                            Intrinsics.checkNotNull(map);
                            map.put("type", StopMobType.KILL_APP.getValue());
                            PopViewManager.LIZ.getClass();
                            Function2<String, HashMap<String, String>, Unit> function22 = PopViewManager.LIZIZ().LJIILIIL;
                            if (function22 != null) {
                                function22.invoke("popview_stop", map);
                            }
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.per2.PopViewMobRepoHelper$mobLastLaunchMsg$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
