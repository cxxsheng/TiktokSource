package com.ss.android.ugc.aweme.im.incentive_chat.impl.group.datasource;

import X.C1723450uqC;
import X.C1750190vXK;
import X.C1855150yGc;
import X.C1855400yH1;
import X.C1855460yH7;
import X.C1855560yHH;
import X.C503630JiI;
import X.InterfaceC1855470yH8;
import X.InterfaceC785870UlS;
import Y.ACallableS32S0201000_36;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.DataSourcePriority;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS180S0101000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NetCircleGroupDataDataSource implements InterfaceC785870UlS {
    public static boolean LIZJ;
    public static int LIZLLL;
    public static final NetCircleGroupDataDataSource LIZ = new NetCircleGroupDataDataSource();
    public static final CopyOnWriteArrayList<InterfaceC1855470yH8> LIZIZ = new CopyOnWriteArrayList<>();
    public static final C1855150yGc LJ = C1855150yGc.a;

    @Override // X.InterfaceC785870UlS
    public final boolean Q0() {
        return LIZJ;
    }

    @Override // X.InterfaceC785870UlS
    public final int getPriority() {
        return DataSourcePriority.NET_DATA_SOURCE.getPriority();
    }

    @Override // X.InterfaceC785870UlS
    public final void LJJIIJZLJL() {
        LIZJ = true;
        TransmitHandler transmitHandler = C503630JiI.LIZ;
        C503630JiI.LIZJ(this, 0L, AFLambdaS334S0000000_36.get$arr$(390));
    }

    @Override // X.InterfaceC785870UlS
    public final boolean LIZ(boolean z) {
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getIncentiveChatNetCircleGroupTimestamp() <= 0) {
            return true;
        }
        return false;
    }

    public static void LIZJ(int i, Set set) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetCircleGroupDataDataSource handleResult, source: ");
        sb.append(i);
        C1855560yHH.LIZ(StringBuilderCache.release(sb));
        LIZIZ(i, CollectionsKt___CollectionsKt.toList(set), new ALambdaS180S0101000_36(set, (Set<String>) i, 5));
        ((LiveData) C1855400yH1.LIZ.LJIIJ.getValue()).removeObserver(LJ);
    }

    public static void LIZIZ(int i, List list, Function0 function0) {
        if (list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("makeSureHasGroupConvInDB list is empty, source: ");
            sb.append(i);
            C1855560yHH.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1723450uqC.LIZ().LJIJJLI(list, new C1855460yH7(i, list, function0));
        } else {
            ImTask.callInBackground("IMThreadExt_runOnWorkerThread", new ACallableS32S0201000_36(i, list, function0, 0));
        }
    }
}
