package com.example.ug.explore.api.util;

import X.C0I3S;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import java.util.Map;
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

@DebugMetadata(c = "com.example.ug.explore.api.util.AppWidgetMobUtil$notifyWidgetStatusChanged$1", f = "AppWidgetMobUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AppWidgetMobUtil$notifyWidgetStatusChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ AppWidgetKey $key;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWidgetMobUtil$notifyWidgetStatusChanged$1(String str, AppWidgetKey appWidgetKey, Continuation<? super AppWidgetMobUtil$notifyWidgetStatusChanged$1> continuation) {
        super(2, continuation);
        this.$eventType = str;
        this.$key = appWidgetKey;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWidgetMobUtil$notifyWidgetStatusChanged$1(this.$eventType, this.$key, continuation);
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
            C0I3S c0i3s = C0I3S.LIZ;
            String str = this.$eventType;
            AppWidgetKey appWidgetKey = this.$key;
            synchronized (c0i3s) {
                Map<String, Integer> mapLIZLLL = c0i3s.LIZLLL();
                int iIntValue = 0;
                if (mapLIZLLL != null && !mapLIZLLL.isEmpty()) {
                    if (Intrinsics.areEqual(str, "show")) {
                        String value = appWidgetKey.getValue();
                        Integer num = mapLIZLLL.get(appWidgetKey.getValue());
                        if (num != null) {
                            iIntValue = num.intValue() + 1;
                        }
                        mapLIZLLL.put(value, Boxing.boxInt(iIntValue));
                        c0i3s.LJJ(mapLIZLLL);
                    } else if (Intrinsics.areEqual(str, "remove")) {
                        String value2 = appWidgetKey.getValue();
                        Integer num2 = mapLIZLLL.get(appWidgetKey.getValue());
                        if (num2 != null) {
                            iIntValue = num2.intValue() - 1;
                        }
                        mapLIZLLL.put(value2, Boxing.boxInt(iIntValue));
                        c0i3s.LJJ(mapLIZLLL);
                    }
                    return Unit.INSTANCE;
                }
                AppWidgetUtils.LIZ.getClass();
                AppWidgetUtils.LIZIZ().getClass();
                c0i3s.LJJ(InstallStatusUtil.LJII());
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
