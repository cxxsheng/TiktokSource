package com.bytedance.ies.ugc.aweme.evil.pipeline;

import X.C1868250ybk;
import X.C1868370ybw;
import X.C1868390yby;
import X.C1868540ycD;
import X.C1868560ycF;
import X.C501300JeX;
import X.InterfaceC1868380ybx;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.cache.CacheController;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherNew;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class DefaultPipeLineController {
    public static final DefaultPipeLineController LIZ = new DefaultPipeLineController();

    static {
        int i = C1868250ybk.LIZ;
    }

    public static void LIZIZ(byte[] bytes, EvilEngine engine) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(engine, "engine");
        C1868540ycD c1868540ycDLIZ = C1868560ycF.LIZ(C1868540ycD.LJIL, engine, null, null, null, null, false, false, false, false, null, false, false, 65534);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, engine.LJII.plus(new C501300JeX(CoroutineExceptionHandler.Key)), null, new DefaultPipeLineController$preloadToTemplateParsed$1(c1868540ycDLIZ, bytes, engine, null), 2, null);
    }

    public static void LIZJ(EvilView rootView, Map map, Function0 function0) {
        Card card;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (rootView.getViewLoadConfig$evil_core_release() == null || (card = rootView.getCard()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new DefaultPipeLineController$update$1(card, map, rootView.getContext(), rootView, card.LJIIJ, function0, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.bytedance.ies.ugc.aweme.evil.Card] */
    public static void LIZ(String str, EvilView rootView, Map data, C1868370ybw viewLoadConfig, Function1 function1, byte[] bArr) {
        ?? r0;
        InterfaceC1868380ybx serialTaskDispatcherOld;
        CoroutineStart coroutineStart;
        String str2;
        EvilStretchTree evilStretchTreeLJ;
        String rootId;
        NodeHolder nodeHolder;
        View viewLJIL;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewLoadConfig, "viewLoadConfig");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        EvilEngine evilEngine = rootView.getEvilEngine();
        Context context = rootView.getContext();
        Card card = rootView.getCard();
        ConcurrentHashMap<String, NodeHolder> nodeHolderMap = rootView.getNodeHolderMap();
        if (viewLoadConfig.LJ && card != null && (evilStretchTreeLJ = card.LJ()) != null && (rootId = evilStretchTreeLJ.getRootId()) != null && (nodeHolder = nodeHolderMap.get(rootId)) != null && (viewLJIL = nodeHolder.LJIL()) != null) {
            viewLJIL.setVisibility(4);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (evilEngine != null && (str2 = viewLoadConfig.LIZLLL) != null) {
            CacheController cacheController = evilEngine.LIZ;
            cacheController.getClass();
            r0 = cacheController.LIZ.get(str2);
        } else {
            r0 = 0;
        }
        objectRef.element = r0;
        if (r0 == 0 || (serialTaskDispatcherOld = r0.LJIILIIL) == null) {
            C1868390yby c1868390yby = InterfaceC1868380ybx.LIZ;
            boolean z = viewLoadConfig.LJIIJJI;
            boolean z2 = viewLoadConfig.LJIIL;
            boolean z3 = viewLoadConfig.LJIIIZ;
            c1868390yby.getClass();
            if (z2) {
                serialTaskDispatcherOld = new SerialTaskDispatcherNew(z);
            } else if (z3) {
                serialTaskDispatcherOld = new SerialTaskDispatcherOld();
            } else {
                serialTaskDispatcherOld = null;
            }
        }
        DefaultPipeLineController$load$launch$1 defaultPipeLineController$load$launch$1 = new DefaultPipeLineController$load$launch$1(objectRef, evilEngine, viewLoadConfig, jElapsedRealtime, bArr, str, nodeHolderMap, context, data, serialTaskDispatcherOld, rootView, card, function1, null);
        if (viewLoadConfig.LJIIL) {
            if (serialTaskDispatcherOld != null) {
                serialTaskDispatcherOld.LIZ(defaultPipeLineController$load$launch$1, viewLoadConfig.LJ);
            }
        } else {
            GlobalScope globalScope = GlobalScope.INSTANCE;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
            if (viewLoadConfig.LJ) {
                coroutineStart = CoroutineStart.DEFAULT;
            } else {
                coroutineStart = CoroutineStart.UNDISPATCHED;
            }
            BuildersKt.launch(globalScope, coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, coroutineStart, new DefaultPipeLineController$load$1(defaultPipeLineController$load$launch$1, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(com.bytedance.ies.ugc.aweme.evil.Card r17, java.util.Map r18, android.content.Context r19, com.bytedance.ies.ugc.aweme.evil.EvilView r20, X.C1868540ycD r21, kotlin.jvm.functions.Function0 r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController.LIZLLL(com.bytedance.ies.ugc.aweme.evil.Card, java.util.Map, android.content.Context, com.bytedance.ies.ugc.aweme.evil.EvilView, X.0ycD, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
