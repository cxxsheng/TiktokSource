package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C08E3;
import X.C0ME3;
import X.C14MU;
import X.C1B8J;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PadEarlyPrepareCacheExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class LoadCacheComponent extends C1B8J {
    public boolean b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(465));
    public final DataFilterManager d = new DataFilterManager("0", true);
    public final HashMap<String, Integer> e = new HashMap<>();
    public Deferred<C08E3> f;

    @Override // X.C1B8J
    public final void LJIILJJIL(C2FeedArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (!((Boolean) PadEarlyPrepareCacheExperiment.LIZ.getValue()).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LoadCacheComponent$loadAndEmitCacheForPad$1(this, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:25:0x005a, B:26:0x005d, B:28:0x0061, B:30:0x0067, B:31:0x0075, B:33:0x007b, B:35:0x0087, B:37:0x0091, B:39:0x009f, B:41:0x00ad, B:42:0x00b1, B:44:0x00be, B:47:0x00c5, B:48:0x00cd), top: B:56:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIJZLJL(kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.LoadCacheComponent.LJJIIJZLJL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r3 == null) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Type inference failed for: r0v60, types: [T, kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIZI(kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r20) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.LoadCacheComponent.LJJIIZI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C14MU.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS924S0100000_40(this, 185));
        if (((Boolean) PadEarlyPrepareCacheExperiment.LIZ.getValue()).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LoadCacheComponent$onViewCreated$2(this, null), 2, null);
    }
}
