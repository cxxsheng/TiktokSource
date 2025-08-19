package kotlin.jvm.internal;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.data.MiniAppSettings;
import com.tt.miniapp.settings.unisus.UnisusAppSettings;
import com.tt.miniapp.settings.unisus.UnisusMiniGameSettings;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class ALambdaS17S0100200_11 extends Lambda implements Function2 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [C, java.lang.Long] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0100200_11 aLambdaS17S0100200_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Boolean bool = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            bool2 = Boolean.FALSE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                long j = aLambdaS17S0100200_11.j2;
                if (j > 0) {
                    long jElapsedRealtime = j - (SystemClock.elapsedRealtime() - aLambdaS17S0100200_11.j1);
                    if (jElapsedRealtime > 0) {
                        ((Accumulate) aLambdaS17S0100200_11.l0).fold();
                        ((Accumulate) aLambdaS17S0100200_11.l0).acc = Long.valueOf(jElapsedRealtime);
                    }
                } else {
                    ((Accumulate) aLambdaS17S0100200_11.l0).fold();
                    return bool2;
                }
            }
        }
        return bool2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0100200_11 aLambdaS17S0100200_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((MiniAppSettings) aLambdaS17S0100200_11.l0).getMMiniAppSettings().updateCacheSync();
        if (aLambdaS17S0100200_11.j1 - ((MiniAppSettings) aLambdaS17S0100200_11.l0).getSettingsTime() < Math.max(0L, aLambdaS17S0100200_11.j2)) {
            return Boolean.TRUE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load_setting_in_period_");
        sb.append(System.currentTimeMillis() % 10000);
        String strRelease = StringBuilderCache.release(sb);
        PuppetValue puppetValueSuspendChain = map.suspendChain();
        MiniAppSettings miniAppSettings = (MiniAppSettings) aLambdaS17S0100200_11.l0;
        miniAppSettings.loadSuspend = new MiniAppSettings.LoadSettingSuspend(miniAppSettings, strRelease, puppetValueSuspendChain, aLambdaS17S0100200_11.j2);
        ((MiniAppSettings) aLambdaS17S0100200_11.l0).updateSettings(true, strRelease, false, 0L);
        return (Boolean) puppetValueSuspendChain.suspend(5L, TimeUnit.SECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S0100200_11 aLambdaS17S0100200_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((UnisusAppSettings) aLambdaS17S0100200_11.l0).getSettings().updateCacheSync();
        if (aLambdaS17S0100200_11.j1 - ((UnisusAppSettings) aLambdaS17S0100200_11.l0).getSettingsTime() < Math.max(0L, aLambdaS17S0100200_11.j2)) {
            return Boolean.TRUE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load_setting_in_period_");
        sb.append(System.currentTimeMillis() % 10000);
        String strRelease = StringBuilderCache.release(sb);
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        final UnisusAppSettings unisusAppSettings = (UnisusAppSettings) aLambdaS17S0100200_11.l0;
        ((UnisusAppSettings) aLambdaS17S0100200_11.l0).getMainProvider().updateSettings(((UnisusAppSettings) aLambdaS17S0100200_11.l0).id, true, strRelease, false, new IpcBaseCallback<Boolean>() { // from class: com.tt.miniapp.settings.unisus.UnisusAppSettings$loadSettingInPeriod$1$listener$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                boolean zBooleanValue;
                unisusAppSettings.getSettings().updateCacheSync();
                PuppetValue<Boolean> puppetValue = puppetValueSuspendChain;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                puppetValue.resume(Boolean.valueOf(zBooleanValue));
            }
        });
        return (Boolean) puppetValueSuspendChain.suspend(5L, TimeUnit.SECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS17S0100200_11 aLambdaS17S0100200_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((UnisusMiniGameSettings) aLambdaS17S0100200_11.l0).getSettings().updateCacheSync();
        if (aLambdaS17S0100200_11.j1 - ((UnisusMiniGameSettings) aLambdaS17S0100200_11.l0).getSettingsTime() < Math.max(0L, aLambdaS17S0100200_11.j2)) {
            return Boolean.TRUE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load_setting_in_period_");
        sb.append(System.currentTimeMillis() % 10000);
        String strRelease = StringBuilderCache.release(sb);
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        final UnisusMiniGameSettings unisusMiniGameSettings = (UnisusMiniGameSettings) aLambdaS17S0100200_11.l0;
        ((UnisusMiniGameSettings) aLambdaS17S0100200_11.l0).getMainProvider().updateSettings(((UnisusMiniGameSettings) aLambdaS17S0100200_11.l0).id, true, strRelease, false, new IpcBaseCallback<Boolean>() { // from class: com.tt.miniapp.settings.unisus.UnisusMiniGameSettings$loadSettingInPeriod$1$listener$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                boolean zBooleanValue;
                unisusMiniGameSettings.getSettings().updateCacheSync();
                PuppetValue<Boolean> puppetValue = puppetValueSuspendChain;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                puppetValue.resume(Boolean.valueOf(zBooleanValue));
            }
        });
        return (Boolean) puppetValueSuspendChain.suspend(5L, TimeUnit.SECONDS);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0100200_11(UnisusMiniGameSettings unisusMiniGameSettings, long j, long j2, int i) {
        super(2);
        this.$t = i;
        this.l0 = unisusMiniGameSettings;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0100200_11(MiniAppSettings miniAppSettings, long j, long j2, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppSettings;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0100200_11(UnisusAppSettings unisusAppSettings, long j, long j2, int i) {
        super(2);
        this.$t = i;
        this.l0 = unisusAppSettings;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS17S0100200_11) (LINE:67436547) kotlin.jvm.internal.ALambdaS17S0100200_11.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:long), (r1 I:kotlin.jvm.internal.ALambdaS17S0100200_11) (LINE:67436549) kotlin.jvm.internal.ALambdaS17S0100200_11.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0007: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS17S0100200_11) (LINE:67436551) kotlin.jvm.internal.ALambdaS17S0100200_11.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS17S0100200_11, kotlin.jvm.internal.Lambda] */
    public ALambdaS17S0100200_11(long j, long j2, long j3, Accumulate<Long> accumulate) {
        long j4;
        long j5;
        Object obj;
        lambda.$t = accumulate;
        lambda.j2 = j4;
        lambda.j1 = j5;
        lambda.l0 = obj;
        ?? lambda = new Lambda(2);
    }
}
