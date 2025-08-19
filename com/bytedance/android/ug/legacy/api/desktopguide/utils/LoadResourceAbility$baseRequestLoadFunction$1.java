package com.bytedance.android.ug.legacy.api.desktopguide.utils;

import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility$baseRequestLoadFunction$1", f = "LoadResourceAbility.kt", i = {0}, l = {270}, m = "invokeSuspend", n = {"preloadKey"}, s = {"L$0"})
/* loaded from: classes19.dex */
public final class LoadResourceAbility$baseRequestLoadFunction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, SceneStrategyData, Unit> $callback;
    public final /* synthetic */ DesktopRequestData $desktopRequestData;
    public final /* synthetic */ Function2<String, SceneStrategyData, Unit> $doCache;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ String $guideStyleType;
    public final /* synthetic */ Function1<String, SceneStrategyData> $preCheckIsExist;
    public final /* synthetic */ String $sceneName;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LoadResourceAbility$baseRequestLoadFunction$1(String str, String str2, String str3, Function1<? super String, SceneStrategyData> function1, DesktopRequestData desktopRequestData, Function2<? super Boolean, ? super SceneStrategyData, Unit> function2, Function2<? super String, ? super SceneStrategyData, Unit> function22, Continuation<? super LoadResourceAbility$baseRequestLoadFunction$1> continuation) {
        super(2, continuation);
        this.$sceneName = str;
        this.$enterFrom = str2;
        this.$guideStyleType = str3;
        this.$preCheckIsExist = function1;
        this.$desktopRequestData = desktopRequestData;
        this.$callback = function2;
        this.$doCache = function22;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadResourceAbility$baseRequestLoadFunction$1(this.$sceneName, this.$enterFrom, this.$guideStyleType, this.$preCheckIsExist, this.$desktopRequestData, this.$callback, this.$doCache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility$baseRequestLoadFunction$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
