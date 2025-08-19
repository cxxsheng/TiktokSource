package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C0L56;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.network.FileExtension;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieCacheManager$preloadToLocal$1", f = "TabLottieCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class TabLottieCacheManager$preloadToLocal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, List<String>> $lottieRes;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TabLottieCacheManager$preloadToLocal$1(Map<String, ? extends List<String>> map, Continuation<? super TabLottieCacheManager$preloadToLocal$1> continuation) {
        super(2, continuation);
        this.$lottieRes = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLottieCacheManager$preloadToLocal$1(this.$lottieRes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, List<String>> entry : this.$lottieRes.entrySet()) {
                String key = entry.getKey();
                Iterator<T> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(TuplesKt.to(key, it.next()));
                }
            }
            Map<String, ?> all = C0L56.LIZ.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            for (Map.Entry<String, ?> entry2 : all.entrySet()) {
                String key2 = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) key2, new String[]{"___"}, false, 0, 6, (Object) null);
                Pair pair = TuplesKt.to(listSplit$default.get(0), listSplit$default.get(1));
                String str = (String) pair.getSecond();
                if (!arrayList.contains(pair)) {
                    C0L56.LIZ.erase(entry2.getKey());
                    Lazy lazy = TabLottieScope.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deleteLocalCache: ");
                    sb.append(str);
                    TabLottieScope.LIZ(StringBuilderCache.release(sb));
                    File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C0L56.LIZIZ()), C0L56.LIZ(str, FileExtension.Json));
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    } else {
                        File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C0L56.LIZIZ()), C0L56.LIZ(str, FileExtension.Zip));
                        if (file2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                Keva keva = C0L56.LIZ;
                String str2 = (String) pair2.getFirst();
                String str3 = (String) pair2.getSecond();
                Keva keva2 = C0L56.LIZ;
                int i2 = keva2.getInt(C0L56.LJ(str2, str3), 0);
                int i3 = i2 >> 1;
                if ((i2 & 1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (i3 < 3 && !z) {
                    Lazy lazy2 = TabLottieScope.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preloadToLocal start: ");
                    sb2.append(str3);
                    TabLottieScope.LIZ(StringBuilderCache.release(sb2));
                    LottieComposition lottieCompositionLIZLLL = C0L56.LIZLLL(str3);
                    if (lottieCompositionLIZLLL == null) {
                        lottieCompositionLIZLLL = LottieCompositionFactory.fromUrlSync(C0L56.LIZIZ(), str3).getValue();
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("preloadToLocal end: ");
                    sb3.append(str3);
                    sb3.append(", result: ");
                    sb3.append(lottieCompositionLIZLLL);
                    TabLottieScope.LIZ(StringBuilderCache.release(sb3));
                    if (lottieCompositionLIZLLL != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int i4 = (keva2.getInt(C0L56.LJ(str2, str3), 0) >> 1) + 1;
                    if (i4 < 3 && !z2) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    keva2.storeInt(C0L56.LJ(str2, str3), (i4 << 1) | i);
                } else {
                    Lazy lazy3 = TabLottieScope.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("preloadToLocal failed: hasPreloaded: ");
                    sb4.append(str3);
                    TabLottieScope.LIZ(StringBuilderCache.release(sb4));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
