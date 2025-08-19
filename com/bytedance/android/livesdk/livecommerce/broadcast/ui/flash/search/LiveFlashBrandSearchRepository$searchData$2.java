package com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search;

import X.C0OY9;
import X.C15YX;
import X.C1880850yw4;
import X.C1880860yw5;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search.LiveFlashBrandSearchRepository$searchData$2", f = "LiveFlashBrandSearchRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class LiveFlashBrandSearchRepository$searchData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<Pair<? extends String, ? extends String>>>, Object> {
    public final /* synthetic */ String $prefix;
    public int label;
    public final /* synthetic */ LiveFlashBrandSearchRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFlashBrandSearchRepository$searchData$2(LiveFlashBrandSearchRepository liveFlashBrandSearchRepository, String str, Continuation<? super LiveFlashBrandSearchRepository$searchData$2> continuation) {
        super(2, continuation);
        this.this$0 = liveFlashBrandSearchRepository;
        this.$prefix = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveFlashBrandSearchRepository$searchData$2(this.this$0, this.$prefix, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<Pair<? extends String, ? extends String>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Pair<String, String>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Pair<String, String>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String strLIZIZ;
        List<String> listEmptyList;
        List<String> listLIZLLL;
        String str;
        Integer numBoxInt;
        String str2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                LiveFlashBrandSearchRepository liveFlashBrandSearchRepository = this.this$0;
                C1880850yw4 c1880850yw4LJIIL = C0OY9.LJIIL(liveFlashBrandSearchRepository.LIZIZ, liveFlashBrandSearchRepository.LIZJ, this.$prefix);
                if (c1880850yw4LJIIL != null && c1880850yw4LJIIL.statusCode == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveFlashBrandSearchRepository");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error code:");
                    if (c1880850yw4LJIIL == null) {
                        numBoxInt = null;
                    } else {
                        numBoxInt = Boxing.boxInt(c1880850yw4LJIIL.statusCode);
                    }
                    sb.append(numBoxInt);
                    sb.append(",error message:");
                    if (c1880850yw4LJIIL == null) {
                        str2 = null;
                    } else {
                        str2 = c1880850yw4LJIIL.statusMessage;
                    }
                    sb.append(str2);
                    ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                LiveFlashBrandSearchRepository liveFlashBrandSearchRepository2 = this.this$0;
                C15YX c15yxLIZ = c1880850yw4LJIIL.LIZ();
                if (c15yxLIZ == null || (strLIZIZ = c15yxLIZ.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                liveFlashBrandSearchRepository2.getClass();
                C1880860yw5 c1880860yw5LJFF = LiveFlashBrandSearchRepository.LJFF(strLIZIZ);
                if (c1880860yw5LJFF == null || (listEmptyList = c1880860yw5LJFF.LIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C15YX c15yxLIZ2 = c1880850yw4LJIIL.LIZ();
                if (c15yxLIZ2 != null && (listLIZLLL = c15yxLIZ2.LIZLLL()) != null) {
                    Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(listLIZLLL).iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((IntIterator) it).nextInt();
                        if (listEmptyList.size() <= iNextInt) {
                            str = "";
                        } else {
                            str = listEmptyList.get(iNextInt);
                        }
                        arrayList.add(TuplesKt.to(listLIZLLL.get(iNextInt), str));
                    }
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.sea.LiveFlashBrandSearchRepository$searchData$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(String.valueOf(e.getMessage()));
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
