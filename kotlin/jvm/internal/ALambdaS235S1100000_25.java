package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes19.dex */
public class ALambdaS235S1100000_25 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S1100000_25(String str, BdpHostSupportService.PluginCallback pluginCallback, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = pluginCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S1100000_25(String str, String str2, IpcBaseCallback<Boolean> ipcBaseCallback) {
        super(2);
        this.$t = ipcBaseCallback;
        this.s0 = str;
        this.l1 = str2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS235S1100000_25 aLambdaS235S1100000_25, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("install ");
        sb.append(aLambdaS235S1100000_25.s0);
        sb.append(" in main process failed: ");
        sb.append(iIntValue);
        String strRelease = StringBuilderCache.release(sb);
        BdpLogger.e("BdpCustomHostSupportServiceImpl", strRelease);
        ((BdpHostSupportService.PluginCallback) aLambdaS235S1100000_25.l1).onResult(strRelease, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS235S1100000_25 aLambdaS235S1100000_25, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("install ");
        sb.append(aLambdaS235S1100000_25.s0);
        sb.append(" in main process failed: ");
        sb.append(iIntValue);
        sb.append(", calling back child");
        String strRelease = StringBuilderCache.release(sb);
        BdpLogger.e("MiniappPluginIpcProviderImpl", strRelease);
        IpcBaseCallback ipcBaseCallback = (IpcBaseCallback) aLambdaS235S1100000_25.l1;
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(103, strRelease, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }
}
