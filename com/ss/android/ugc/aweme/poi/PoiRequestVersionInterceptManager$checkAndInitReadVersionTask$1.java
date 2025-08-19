package com.ss.android.ugc.aweme.poi;

import O.O;
import X.C087H;
import X.C087I;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.PoiRequestVersionInterceptManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.PoiRequestVersionInterceptManager$checkAndInitReadVersionTask$1", f = "PoiRequestVersionInterceptManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PoiRequestVersionInterceptManager$checkAndInitReadVersionTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public PoiRequestVersionInterceptManager$checkAndInitReadVersionTask$1(Continuation<? super PoiRequestVersionInterceptManager$checkAndInitReadVersionTask$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiRequestVersionInterceptManager$checkAndInitReadVersionTask$1(continuation);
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
            try {
                ALog.i("PoiVersionIntercept", "checkAndInitReadVersionTask   run");
                final ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) C087H.LIZIZ()).iterator();
                while (it.hasNext()) {
                    C087I c087i = (C087I) it.next();
                    if (c087i != null && c087i.LIZ() != null && c087i.LIZ().length != 0) {
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList, c087i.LIZ());
                    }
                }
                GeckoGlobalManager.registerGeckoUpdateListener(new GeckoUpdateListener() { // from class: X.02i1
                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                        String channel;
                        super.onLocalNewestVersion(localPackageModel);
                        if (localPackageModel == null || (channel = localPackageModel.getChannel()) == null) {
                            channel = "";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkAndInitReadVersionTask onLocalNewestVersion ");
                        sb.append(channel);
                        ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb));
                        if (arrayList.contains(channel)) {
                            PoiRequestVersionInterceptManager.LJFF(channel);
                        }
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                        String channel;
                        super.onUpdateSuccess(updatePackage, j);
                        if (updatePackage == null || (channel = updatePackage.getChannel()) == null) {
                            channel = "";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkAndInitReadVersionTask onUpdateSuccess ");
                        sb.append(channel);
                        ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb));
                        if (arrayList.contains(channel)) {
                            PoiRequestVersionInterceptManager.LJFF(channel);
                        }
                    }
                });
                new StringBuilder();
                ALog.i("PoiVersionIntercept", O.C("checkAndInitReadVersionTask   channels :", FormatExtensionKtKt.toJSONString(arrayList)));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    PoiRequestVersionInterceptManager.LJFF((String) it2.next());
                }
                PoiRequestVersionInterceptManager.LJ();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.PoiRequestVersionInterceptManager$checkAndInitReadVersionTask$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
