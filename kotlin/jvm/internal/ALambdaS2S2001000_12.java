package kotlin.jvm.internal;

import X.C0KKP;
import X.C0M6J;
import com.ss.android.ugc.aweme.services.composer.common.ActivityDsl;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImEditFlowResult;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.creation.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS2S2001000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2001000_12 aLambdaS2S2001000_12, Object obj) {
        Activity activity = (Activity) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        activity.setActivityExtraJson(aLambdaS2S2001000_12.s0);
        activity.setActivityVideoType(String.valueOf(aLambdaS2S2001000_12.i2));
        activity.setActivityMobJson(aLambdaS2S2001000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S2001000_12 aLambdaS2S2001000_12, Object obj) {
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        activity.setActivityExtraJson(aLambdaS2S2001000_12.s0);
        activity.setActivityVideoType(String.valueOf(aLambdaS2S2001000_12.i2));
        activity.setActivityMobJson(aLambdaS2S2001000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2001000_12 aLambdaS2S2001000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.m963import(new ALambdaS63S1000000_12(aLambdaS2S2001000_12.s1, 128));
        videoComposer.customSticker(new ALambdaS13S1001000_12(aLambdaS2S2001000_12.s0, aLambdaS2S2001000_12.i2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S2001000_12 aLambdaS2S2001000_12, Object obj) {
        ImEditFlowResult it = (ImEditFlowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = aLambdaS2S2001000_12.i2;
        if (i == 2) {
            String str = aLambdaS2S2001000_12.s0;
            if (str == null) {
                str = "";
            }
            EventBusWrapper.post(new C0KKP(it.getImEditOutData(), str, aLambdaS2S2001000_12.s1));
        } else {
            if (i == 1) {
                String str2 = aLambdaS2S2001000_12.s0;
                if (str2 == null) {
                    str2 = "";
                }
                EventBusWrapper.post(new C0M6J(str2, it.getImEditOutData(), it.getFromBackClick(), aLambdaS2S2001000_12.s1));
                return "";
            }
            if (it.getImEditOutData() != null) {
                EventBusWrapper.post(it.getImEditOutData());
                return "";
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S2001000_12 aLambdaS2S2001000_12, Object obj) {
        ImEditFlowResult it = (ImEditFlowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = aLambdaS2S2001000_12.i2;
        if (i == 2) {
            String str = aLambdaS2S2001000_12.s0;
            if (str == null) {
                str = "";
            }
            EventBusWrapper.post(new C0KKP(it.getImEditOutData(), str, aLambdaS2S2001000_12.s1));
        } else {
            if (i == 1) {
                String str2 = aLambdaS2S2001000_12.s0;
                if (str2 == null) {
                    str2 = "";
                }
                EventBusWrapper.post(new C0M6J(str2, it.getImEditOutData(), it.getFromBackClick(), aLambdaS2S2001000_12.s1));
                return "";
            }
            if (it.getImEditOutData() != null) {
                EventBusWrapper.post(it.getImEditOutData());
                return "";
            }
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2001000_12(String str, int i, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2001000_12(String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s1 = str;
        this.s0 = str2;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2001000_12(int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
