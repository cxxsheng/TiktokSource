package kotlin.jvm.internal;

import X.C0T70;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S5100000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S5100000_16 aLambdaS0S5100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", aLambdaS0S5100000_16.s2);
        creativeMobEvent.appendParam("ai_style", aLambdaS0S5100000_16.s0);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S5100000_16.s1);
        String str = aLambdaS0S5100000_16.s3;
        if (str != null) {
            creativeMobEvent.appendParam("is_retake", str);
        }
        String str2 = aLambdaS0S5100000_16.s4;
        if (str2 != null) {
            creativeMobEvent.appendParam("status", str2);
        }
        Integer num = (Integer) aLambdaS0S5100000_16.l5;
        if (num != null) {
            creativeMobEvent.appendParam("emoji_cnt", num.toString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S5100000_16 aLambdaS0S5100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("apply_type", aLambdaS0S5100000_16.s4);
        creativeMobEvent.appendParam("creation_id", aLambdaS0S5100000_16.s0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S5100000_16.s3);
        String str = aLambdaS0S5100000_16.s1;
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        C0T70.LIZIZ(creativeMobEvent, "effect_id", str, loaderUtil.isNotNullOrEmpty(str));
        String str2 = aLambdaS0S5100000_16.s2;
        C0T70.LIZIZ(creativeMobEvent, "music_id", str2, loaderUtil.isNotNullOrEmpty(str2));
        ReuseMobParamModel reuseMobParamModel = (ReuseMobParamModel) aLambdaS0S5100000_16.l5;
        if (reuseMobParamModel != null) {
            creativeMobEvent.appendParam("effect_preload_duration", reuseMobParamModel.getDownloadEffectDuration());
            creativeMobEvent.appendParam("preload_algorithm_duration", reuseMobParamModel.getFetchAlgorithmDuration());
            creativeMobEvent.appendParam("music_preload_duration", reuseMobParamModel.getDownloadMusicDuration());
            creativeMobEvent.appendParam("stay_time", reuseMobParamModel.getStayTime());
            creativeMobEvent.appendParam("music_status", reuseMobParamModel.getMusicStatus());
            creativeMobEvent.appendParam("effect_status", reuseMobParamModel.getEffectStatus());
            creativeMobEvent.appendParam("is_effect_ready", reuseMobParamModel.getEffectReadyStatus());
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_effect_record_first_frame", new ALambdaS900S0100000_16(reuseMobParamModel, 849));
        } else {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(376));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5100000_16(String str, String str2, String str3, String str4, String str5, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.s3 = str4;
        this.s4 = str5;
        this.l5 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5100000_16(String str, String str2, String str3, String str4, String str5, ReuseMobParamModel reuseMobParamModel, int i) {
        super(1);
        this.$t = i;
        this.s4 = str;
        this.s0 = str2;
        this.s3 = str3;
        this.s1 = str4;
        this.s2 = str5;
        this.l5 = reuseMobParamModel;
    }
}
