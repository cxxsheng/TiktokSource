package kotlin.jvm.internal;

import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.facebook.imagepipeline.listener.RequestListener;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.xray.feature.ExtractFeatureEventType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS33S2000000_37 extends Lambda implements Function1 {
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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        RequestListener withEach = (RequestListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onProducerStart(aLambdaS33S2000000_37.s1, aLambdaS33S2000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom(aLambdaS33S2000000_37.s0);
        updateCubeInitConfig.setIdentifierId(aLambdaS33S2000000_37.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom(aLambdaS33S2000000_37.s0);
        updateCubeInitConfig.setIdentifierId(aLambdaS33S2000000_37.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom(aLambdaS33S2000000_37.s0);
        updateCubeInitConfig.setIdentifierId(aLambdaS33S2000000_37.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        com.bytedance.locallife.cube.api.config.CubeInitConfig updateCubeInitConfig = (com.bytedance.locallife.cube.api.config.CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom(aLambdaS33S2000000_37.s0);
        updateCubeInitConfig.setIdentifierId(aLambdaS33S2000000_37.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        com.bytedance.locallife.cube.api.config.CubeInitConfig updateCubeInitConfig = (com.bytedance.locallife.cube.api.config.CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom(aLambdaS33S2000000_37.s0);
        updateCubeInitConfig.setIdentifierId(aLambdaS33S2000000_37.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        com.bytedance.locallife.cube.api.config.CubeInitConfig updateCubeInitConfig = (com.bytedance.locallife.cube.api.config.CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom(aLambdaS33S2000000_37.s0);
        updateCubeInitConfig.setIdentifierId(aLambdaS33S2000000_37.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        com.bytedance.locallife.cube.api.config.CubeInitConfig updateCubeInitConfig = (com.bytedance.locallife.cube.api.config.CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom(aLambdaS33S2000000_37.s0);
        updateCubeInitConfig.setIdentifierId(aLambdaS33S2000000_37.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom(aLambdaS33S2000000_37.s0);
        updateCubeInitConfig.setIdentifierId(aLambdaS33S2000000_37.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom(aLambdaS33S2000000_37.s0);
        updateCubeInitConfig.setIdentifierId(aLambdaS33S2000000_37.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS33S2000000_37.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("delete_msg", str);
        creativeMobEvent.appendParam("code_stack", aLambdaS33S2000000_37.s0);
        creativeMobEvent.appendParam("top_activity", ActivityStack.getTopActivity().getLocalClassName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS33S2000000_37 aLambdaS33S2000000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("album_id", aLambdaS33S2000000_37.s1);
        creativeMobEvent.appendParam("event_type", ExtractFeatureEventType.START.getValue());
        creativeMobEvent.appendParam("asset_type", aLambdaS33S2000000_37.s0);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS33S2000000_37(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 10: goto Lf;
                case 11: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS33S2000000_37.<init>(java.lang.String, java.lang.String, int):void");
    }
}
