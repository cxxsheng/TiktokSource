package com.ss.android.ugc.aweme.plugin.v2.prepare;

import X.C1281350jL8;
import X.C1281370jLA;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.plugin.common.prepare.LoadStrategy;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MiraPluginLoadPresenter extends C1281370jLA {
    public final LoadStrategy LIZJ;
    public final Lazy LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiraPluginLoadPresenter(LoadStrategy strategy) {
        super(strategy);
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZJ = strategy;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 209));
    }

    @Override // X.InterfaceC1301270jrG
    public final void LIZ(int i) {
        C1281350jL8 c1281350jL8 = (C1281350jL8) this.LIZLLL.getValue();
        if (c1281350jL8.LIZIZ && !c1281350jL8.LIZJ) {
            c1281350jL8.LJ = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProgressUpdate currentProgress:");
            sb.append(c1281350jL8.LJ);
            sb.append(", nameList: ");
            sb.append(c1281350jL8.LJI);
            PluginLogger.LIZLLL("plugin/dialog_record", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(1:4)(8:(0)(1:10)|6|43|11|(1:13)|14|17|(4:19|(1:(2:26|(1:28))(2:29|(1:46)(2:33|34)))|35|(1:48)(2:39|40))(2:41|42))|5|6|43|11|(0)|14|17|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0076, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.s.a.u.aw.plu.com.mon.PluginMonitor", "reportPluginDialog", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[Catch: JSONException -> 0x0075, TryCatch #0 {JSONException -> 0x0075, blocks: (B:11:0x0029, B:13:0x0035, B:14:0x0053), top: B:43:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
    @Override // X.InterfaceC1301270jrG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.v2.prepare.MiraPluginLoadPresenter.LIZIZ(int):void");
    }
}
