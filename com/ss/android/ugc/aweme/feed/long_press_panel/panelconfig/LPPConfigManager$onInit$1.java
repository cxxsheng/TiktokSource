package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig;

import X.C01K4;
import X.C1091280eOZ;
import X.C1091350eOg;
import X.C1146850fqC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager$onInit$1", f = "LPPConfigManager.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class LPPConfigManager$onInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public LPPConfigManager$onInit$1(Continuation<? super LPPConfigManager$onInit$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LPPConfigManager$onInit$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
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
            C1091350eOg c1091350eOg = (C1091350eOg) LPPConfigManager.LIZJ.getValue();
            this.label = 1;
            if (c1091350eOg.LIZIZ) {
                unit = Unit.INSTANCE;
            } else {
                c1091350eOg.LJIILIIL().clear();
                ConcurrentHashMap<String, Integer> concurrentHashMapLJIILIIL = c1091350eOg.LJIILIIL();
                Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
                try {
                    linkedHashMap = ((C01K4) C1146850fqC.LIZ.fromJson(c1091350eOg.LJIIIZ().getString("lpp_config_hash_all_v2", "{}"), C01K4.class)).LIZ();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.rep3.LPPConfigModuleV2Repo", "gcaccomhasal", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                concurrentHashMapLJIILIIL.putAll(linkedHashMap);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("v2 preloadLocalConfig llpCachedALLSceneHashValues = ");
                sb.append(c1091350eOg.LJIILIIL());
                C1091280eOZ.LIZ(StringBuilderCache.release(sb));
                String strLJIIJJI = c1091350eOg.LJIIJJI("homepage_hot");
                String str = null;
                if (strLJIIJJI != null) {
                    if (!LoaderUtil.INSTANCE.isNotNullOrEmpty(strLJIIJJI)) {
                        strLJIIJJI = null;
                    }
                    if (strLJIIJJI != null) {
                        c1091350eOg.LJIILJJIL().put("homepage_hot", strLJIIJJI);
                        c1091350eOg.LJIILL().put(strLJIIJJI, c1091350eOg.LJIIL(strLJIIJJI));
                    }
                }
                String strLJIIJJI2 = c1091350eOg.LJIIJJI("common");
                if (strLJIIJJI2 != null) {
                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strLJIIJJI2)) {
                        str = strLJIIJJI2;
                    }
                    if (str != null) {
                        c1091350eOg.LJIILJJIL().put("common", str);
                        c1091350eOg.LJIILL().put(str, c1091350eOg.LJIIL(str));
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("v2 preloadLocalConfig llpCachedEnterFromToHashMap = ");
                sb2.append(c1091350eOg.LJIILJJIL());
                sb2.append(',');
                C1091280eOZ.LIZ(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("v2 preloadLocalConfig llpCachedHashToConfigListMap = ");
                sb3.append(c1091350eOg.LJIILL());
                C1091280eOZ.LIZ(StringBuilderCache.release(sb3));
                c1091350eOg.LIZIZ = true;
                unit = Unit.INSTANCE;
            }
            if (unit == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
