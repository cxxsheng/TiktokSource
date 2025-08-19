package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.C0GU1;
import X.C1877040ypv;
import X.C2316521FfD;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS12S1000100_48;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class VoiceCloneHelper {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    public VoiceCloneHelper(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((Activity) activity, 1151));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(675));
    }

    public final void LIZIZ(String str, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((VoiceCloneApiRx) this.LIZIZ.getValue()).requestVoiceClone(new VoiceCloneRequestBody(null, null, null, 1, str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS12S1000100_48(jCurrentTimeMillis, scene, 0), 105), new AConsumerS135S0100000_48((Function1) new ALambdaS12S1000100_48(jCurrentTimeMillis, scene, 1), 105));
    }

    public final void LIZ(List<String> effectIds, Function1<? super Long, Unit> onSuccess, Function3<? super Long, ? super String, ? super Integer, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (effectIds.isEmpty()) {
            onFailed.invoke(Long.valueOf(jCurrentTimeMillis), "effectIds is empty", -1);
            return;
        }
        C0GU1 c0gu1 = (C0GU1) this.LIZ.getValue();
        String strLJJLIIIJJIZ = C2316521FfD.LJJLIIIJJIZ();
        Intrinsics.checkNotNullExpressionValue(strLJJLIIIJJIZ, "getAppId(...)");
        c0gu1.LJJIJIL(Long.parseLong(strLJJLIIIJJIZ), effectIds, new C1877040ypv(jCurrentTimeMillis, onSuccess, onFailed));
    }
}
