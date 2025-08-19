package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper$cleanExpiredImages$1", f = "ECMallColdStartResourcePreloadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ECMallColdStartResourcePreloadHelper$cleanExpiredImages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ECMallColdStartResourcePreloadHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallColdStartResourcePreloadHelper$cleanExpiredImages$1(ECMallColdStartResourcePreloadHelper eCMallColdStartResourcePreloadHelper, Continuation<? super ECMallColdStartResourcePreloadHelper$cleanExpiredImages$1> continuation) {
        super(2, continuation);
        this.this$0 = eCMallColdStartResourcePreloadHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECMallColdStartResourcePreloadHelper$cleanExpiredImages$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set<String> stringSet;
        LinkedHashSet linkedHashSet;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ECMallColdStartResourcePreloadHelper eCMallColdStartResourcePreloadHelper = this.this$0;
            try {
                if (eCMallColdStartResourcePreloadHelper.LJJIJ == null) {
                    eCMallColdStartResourcePreloadHelper.LJJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ec_mall_cold_start_resource_preload", 1);
                }
                Keva keva = eCMallColdStartResourcePreloadHelper.LJJIJ;
                if (keva == null) {
                    stringSet = null;
                } else {
                    stringSet = keva.getStringSet("images", new LinkedHashSet());
                }
                linkedHashSet = new LinkedHashSet();
                for (String str : eCMallColdStartResourcePreloadHelper.LJIL) {
                    if (!((ArrayList) eCMallColdStartResourcePreloadHelper.LJJ).contains(str)) {
                        linkedHashSet.add(str);
                    }
                }
                Keva keva2 = eCMallColdStartResourcePreloadHelper.LJJIJ;
                if (keva2 != null) {
                    keva2.storeStringSet("images", linkedHashSet);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.col6.pre1.ECMallColdStartResourcePreloadHelper$cleanExpiredImages$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (stringSet != null && !stringSet.isEmpty()) {
                for (String str2 : stringSet) {
                    if (!linkedHashSet.contains(str2)) {
                        Fresco.getImagePipeline().evictFromCache(Uri.parse(str2));
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
