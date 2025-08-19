package kotlin.jvm.internal;

import X.C0TLS;
import X.C1219100hij;
import X.C1289670jYY;
import X.C135L;
import X.C20844016ah;
import com.bytedance.wave.core.WaveNet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionMob;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS25S2000000_18 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S2000000_18 aLambdaS25S2000000_18, Object obj) {
        WaveNet it = (WaveNet) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WaveNet.LJFF(it, new C0TLS(null, aLambdaS25S2000000_18.s0, aLambdaS25S2000000_18.s1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S2000000_18 aLambdaS25S2000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS25S2000000_18.s0);
        creativeMobEvent.appendParam("zip_url", aLambdaS25S2000000_18.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS25S2000000_18 aLambdaS25S2000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("click_type", aLambdaS25S2000000_18.s1);
        creativeMobEvent.appendParam("user_declaration_select_from", aLambdaS25S2000000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS25S2000000_18 aLambdaS25S2000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("business", aLambdaS25S2000000_18.s0);
        creativeMobEvent.appendParam("shootWay", aLambdaS25S2000000_18.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S2000000_18 aLambdaS25S2000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = RecordPermissionMob.LIZ;
        creativeMobEvent.appendParam("landing_type", RecordPermissionMob.LIZ(aLambdaS25S2000000_18.s1));
        creativeMobEvent.appendParam("permission_type", aLambdaS25S2000000_18.s1);
        creativeMobEvent.appendParam("click_type", aLambdaS25S2000000_18.s0);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S2000000_18 aLambdaS25S2000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = RecordPermissionMob.LIZ;
        creativeMobEvent.appendParam("landing_type", RecordPermissionMob.LIZ(aLambdaS25S2000000_18.s1));
        creativeMobEvent.appendParam("permission_type", aLambdaS25S2000000_18.s1);
        creativeMobEvent.appendParam("permission_result", aLambdaS25S2000000_18.s0);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS25S2000000_18 aLambdaS25S2000000_18, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVMobService iAVMobServiceProvideMobService = execute.monitorService().provideMobService();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", aLambdaS25S2000000_18.s0);
        eventMapBuilderNewBuilder.appendParam("shoot_way", "direct_shoot_long_press");
        eventMapBuilderNewBuilder.appendParam("draft_id", "0");
        eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("last_group_id", ((C20844016ah) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getPublishService()).LIZIZ());
        eventMapBuilderNewBuilder.appendParam("enter_from", aLambdaS25S2000000_18.s1);
        eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
        eventMapBuilderNewBuilder.appendParam(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().getRecommendMobParams());
        C1219100hij c1219100hij = SmartHARService.Companion;
        c1219100hij.getClass();
        ISmartHARService iSmartHARService = C135L.LIZ;
        if (iSmartHARService.enable()) {
            c1219100hij.getClass();
            iSmartHARService.triggerSmartHarPredict("tools");
            c1219100hij.getClass();
            eventMapBuilderNewBuilder.appendParam("har_record", String.valueOf(iSmartHARService.getLastStatus()));
        }
        iAVMobServiceProvideMobService.onEventV3("click_upload_entrance", eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS25S2000000_18(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto L5;
                case 3: goto L5;
                case 4: goto L5;
                case 5: goto Lf;
                case 6: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS25S2000000_18.<init>(java.lang.String, java.lang.String, int):void");
    }
}
