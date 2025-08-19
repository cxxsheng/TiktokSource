package kotlin.jvm.internal;

import X.C0BP6;
import X.C281570Au0;
import X.C289910BHu;
import X.C309330Bxg;
import android.content.Context;
import com.bytedance.android.ec.core.debug.ECLiveABDebug;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarOpenPlatformBehavior;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.voicechat.toolbar.ToolbarMultiSceneGamePlayBehavior;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.mix.UnityPluginLoadingService;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public class ALambdaS182S1100000_6 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    public final T invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        Object liveSettingValue;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveSettingValue = liveService.getLiveSettingValue(aLambdaS182S1100000_6.s0, aLambdaS182S1100000_6.l1)) == null) {
            return aLambdaS182S1100000_6.l1;
        }
        return liveSettingValue;
    }

    public static final Object invoke$1(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        ECLiveABDebug eCLiveABDebug = ECLiveABDebug.INSTANCE;
        String str = aLambdaS182S1100000_6.s0;
        Object obj = aLambdaS182S1100000_6.l1;
        return eCLiveABDebug.getLiveSettingsValue(str, obj, new ALambdaS182S1100000_6(str, (String) obj, 0));
    }

    public static final Object invoke$2(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        ECLiveABDebug eCLiveABDebug = ECLiveABDebug.INSTANCE;
        String str = aLambdaS182S1100000_6.s0;
        Object obj = aLambdaS182S1100000_6.l1;
        return eCLiveABDebug.getLiveSettingsValue(str, obj, new ALambdaS178S1100000_1(str, (String) obj, (Object) 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        if (Intrinsics.areEqual(aLambdaS182S1100000_6.s0, "room_battle")) {
            C0BP6.LJ(((ToolbarOpenPlatformBehavior) aLambdaS182S1100000_6.l1).c);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        Context context;
        if (Intrinsics.areEqual(aLambdaS182S1100000_6.s0, "room_battle") && (context = ((ToolbarMultiSceneGamePlayBehavior) aLambdaS182S1100000_6.l1).b) != null) {
            C0BP6.LJ(context);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get mock feature: ");
        sb.append(aLambdaS182S1100000_6.s0);
        sb.append('=');
        sb.append(aLambdaS182S1100000_6.l1);
        sb.append(", isStringType=");
        sb.append(aLambdaS182S1100000_6.l1 instanceof String);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get reacquire feature: ");
        sb.append(aLambdaS182S1100000_6.s0);
        sb.append('=');
        sb.append(aLambdaS182S1100000_6.l1);
        sb.append(", isStringType=");
        sb.append(aLambdaS182S1100000_6.l1 instanceof String);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get reacquire feature: ");
        sb.append(aLambdaS182S1100000_6.s0);
        sb.append('=');
        sb.append(aLambdaS182S1100000_6.l1);
        sb.append(", isStringType=");
        sb.append(aLambdaS182S1100000_6.l1 instanceof String);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        if (Intrinsics.areEqual(aLambdaS182S1100000_6.s0, "room_battle") && ((C309330Bxg) aLambdaS182S1100000_6.l1).b != null) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "match_bubble")));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS182S1100000_6 aLambdaS182S1100000_6) {
        PluginProperty pluginProperty = (PluginProperty) aLambdaS182S1100000_6.l1;
        C281570Au0 c281570Au0 = (C281570Au0) pluginProperty.LIZ();
        String str = aLambdaS182S1100000_6.s0;
        C289910BHu.LJ(pluginProperty, C281570Au0.LIZ(c281570Au0, false, false, str, MapsKt__MapsKt.hashMapOf(TuplesKt.to(str, 1)), false, 19));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d A[PHI: r4
      0x001d: PHI (r4v2 android.app.Activity) = (r4v1 android.app.Activity), (r4v5 android.app.Activity) binds: [B:9:0x0013, B:13:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS182S1100000_6 r5) {
        /*
            X.0Wbc r2 = X.C830730Wbc.LIZ
            monitor-enter(r2)
            java.util.LinkedList<android.app.Activity> r1 = X.C830730Wbc.LIZIZ     // Catch: java.lang.Throwable -> L7d
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto Lc
            goto L16
        Lc:
            java.lang.Object r4 = r1.getLast()     // Catch: java.lang.Throwable -> L7d
            android.app.Activity r4 = (android.app.Activity) r4     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r2)
            if (r4 != 0) goto L1d
            goto L17
        L16:
            monitor-exit(r2)
        L17:
            android.app.Activity r4 = r2.LIZ()
            if (r4 == 0) goto L7a
        L1d:
            java.lang.Object r1 = r5.l1
            com.minigame.merge.miniapp.mix.UnityPluginLoadingService r1 = (com.minigame.merge.miniapp.mix.UnityPluginLoadingService) r1
            java.lang.String r3 = r5.s0
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L7a
            com.minigame.merge.miniapp.mix.loading.CustomLoadFailedDialog r2 = new com.minigame.merge.miniapp.mix.loading.CustomLoadFailedDialog     // Catch: java.lang.Throwable -> L42
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r1.getAppContext()     // Catch: java.lang.Throwable -> L42
            r0 = 2
            r2.<init>(r1, r3, r0)     // Catch: java.lang.Throwable -> L42
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4     // Catch: java.lang.Throwable -> L42
            androidx.fragment.app.FragmentManager r1 = r4.getSupportFragmentManager()     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = "load_failed_dialog"
            r2.show(r1, r0)     // Catch: java.lang.Throwable -> L42
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L42
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L42
            goto L55
        L42:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.mi.me.m.mix1.UnityPluginLoadingService$onLoadFailed$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L55:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r3 == 0) goto L7a
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Failed to show load failed dialog: "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "UnityPluginLoadingService"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
        L7a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7d:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS182S1100000_6.invoke$10(kotlin.jvm.internal.ALambdaS182S1100000_6):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS182S1100000_6(String str, C309330Bxg c309330Bxg, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c309330Bxg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS182S1100000_6(String str, ToolbarOpenPlatformBehavior toolbarOpenPlatformBehavior, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = toolbarOpenPlatformBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS182S1100000_6(String str, String str2, T t2) {
        super(0);
        this.$t = t2;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS182S1100000_6(String str, ToolbarMultiSceneGamePlayBehavior toolbarMultiSceneGamePlayBehavior, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = toolbarMultiSceneGamePlayBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS182S1100000_6(PluginProperty pluginProperty, PluginProperty<C281570Au0> pluginProperty2, String str) {
        super(0);
        this.$t = str;
        this.l1 = pluginProperty;
        this.s0 = pluginProperty2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS182S1100000_6(UnityPluginLoadingService unityPluginLoadingService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = unityPluginLoadingService;
        this.s0 = str;
    }
}
