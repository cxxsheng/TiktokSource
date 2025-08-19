package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C123Q;
import X.C12CK;
import X.C197347123a;
import X.C787500Uo5;
import X.InterfaceC197421125w;
import X.RunnableC777720UVz;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi;
import com.bytedance.gamecp.cloudgame_impl.api.SidebarHistoryFilterEvent;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameSidebarHelper extends AbstractC197420125v {
    public long c;
    public String d;
    public final Lazy e;
    public final RunnableC777720UVz f;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), this.f);
        LJIIL(SidebarHistoryFilterEvent.GAME_PLAY_FINISHED);
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        LJIIL(SidebarHistoryFilterEvent.FIRST_FRAME);
    }

    public final boolean LJIIJ() {
        Integer numLIZIZ = ((C123Q) this.e.getValue()).LIZIZ();
        if (numLIZIZ != null) {
            if (numLIZIZ.intValue() == 1) {
                if (!this.a.LJFF.i || !LJIIJJI()) {
                    return false;
                }
            } else {
                if (numLIZIZ.intValue() == 2) {
                    return LJIIJJI();
                }
                if (numLIZIZ.intValue() == 3) {
                    return this.a.LJFF.i;
                }
            }
        }
        return true;
    }

    public final boolean LJIIJJI() {
        Long lValueOf;
        Long lValueOf2 = null;
        if (this.c != -1) {
            lValueOf2 = Long.valueOf(System.currentTimeMillis() - this.c);
        }
        Integer numLIZ = ((C123Q) this.e.getValue()).LIZ();
        if (numLIZ != null && numLIZ.intValue() >= 0 && (lValueOf = Long.valueOf(numLIZ.intValue() * 1000)) != null && lValueOf.longValue() >= 0) {
            if (lValueOf2 == null) {
                return false;
            }
            lValueOf2.longValue();
            if (lValueOf2.longValue() >= lValueOf.longValue()) {
                return true;
            }
            return false;
        }
        C197347123a.LIZLLL("CloudGameSidebarHelper", "hasReachMinLaunchValidDuration, param error");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0UVz] */
    public CloudGameSidebarHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = -1L;
        this.d = "";
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(239));
        this.f = new Runnable() { // from class: X.0UVz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIL(SidebarHistoryFilterEvent.X_SECOND_REACH);
            }
        };
    }

    @Override // X.AbstractC197420125v
    public final void LIZIZ(boolean z) {
        if (z) {
            LJIIL(SidebarHistoryFilterEvent.GAME_PLAY_FINISHED);
        }
        this.c = System.currentTimeMillis();
        this.d = "";
        QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), this.f);
        Integer numLIZ = ((C123Q) this.e.getValue()).LIZ();
        if (numLIZ != null && numLIZ.intValue() >= 0) {
            ThreadUtils.LIZ().postDelayed(this.f, numLIZ.intValue() * 1000);
        }
    }

    public final void LJIIL(SidebarHistoryFilterEvent sidebarHistoryFilterEvent) {
        String str;
        long jLongValue;
        String str2;
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.ut.net58", "xplser1hos", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!HostProxy.getHostService().getHostContext().isBoe()) {
            str = "https://cgp.snssdk.com";
        } else {
            str = "https://boe.i.snssdk.com";
        }
        sb.append(str);
        sb.append("/open/user/history_filter");
        String strRelease = StringBuilderCache.release(sb);
        CloudGameInternalDataProvider.U.getClass();
        String str3 = CloudGameInternalDataProvider.W;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (this.c != -1 && (lValueOf = Long.valueOf(System.currentTimeMillis() - this.c)) != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        Map<Pair<CloudGameContext.CloudScene, CloudGameContext.DownLoadPage>, String> map = CloudGameContext.LIZ;
        String strLIZLLL = CloudGameContext.LIZLLL(this.a.LJJII);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportSidebarFilter start, actionId=");
        sb2.append(str3);
        sb2.append(", filter=");
        sb2.append(sidebarHistoryFilterEvent.getValue());
        sb2.append(", launchInterval=");
        sb2.append(jLongValue);
        sb2.append(", gameid=");
        sb2.append(this.a.LJJII);
        C197347123a.LIZLLL("CloudGameSidebarHelper", StringBuilderCache.release(sb2));
        LiveCloudGameApi liveCloudGameApi = (LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class);
        int value = sidebarHistoryFilterEvent.getValue();
        CloudGameStartParam cloudGameStartParam = this.a.LJJJJ;
        if (cloudGameStartParam != null && (str2 = cloudGameStartParam.LJI) != null) {
            str4 = str2;
        }
        liveCloudGameApi.sidebarFilterReport(strRelease, str3, value, jLongValue, strLIZLLL, str4, this.d).subscribeOn(Schedulers.io()).subscribe(new Consumer<C787500Uo5>() { // from class: X.0Uo4
            @Override // io.reactivex.functions.Consumer
            public final void accept(C787500Uo5 c787500Uo5) {
                Integer num;
                C787500Uo5 c787500Uo52 = c787500Uo5;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("reportSidebarFilter success, code=");
                String str5 = null;
                if (c787500Uo52 != null) {
                    num = c787500Uo52.LIZ;
                } else {
                    num = null;
                }
                sb3.append(num);
                sb3.append(", message=");
                if (c787500Uo52 != null) {
                    str5 = c787500Uo52.LIZIZ;
                }
                sb3.append(str5);
                C197347123a.LIZLLL("CloudGameSidebarHelper", StringBuilderCache.release(sb3));
            }
        }, new Consumer<Throwable>() { // from class: X.0Uo2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Throwable th) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("reportSidebarFilter error, cause: ");
                sb3.append(th);
                C197347123a.LIZ("CloudGameSidebarHelper", StringBuilderCache.release(sb3));
            }
        });
    }

    @Override // X.AbstractC197420125v
    public final void LJII(Integer num, String str, boolean z) {
        String str2;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        IXPlayApiForLive.CloudGameState cloudGameState;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w == null || (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) == null || (cloudGameState = iXPlayApiForLiveLJFF.getCloudGameState()) == null || (str2 = cloudGameState.LIZLLL) == null) {
            str2 = "";
        }
        this.d = str2;
    }
}
