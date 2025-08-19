package com.ss.android.ugc.aweme.goldbooster.popup;

import X.AbstractC1022380cbR;
import X.C0WJ2;
import X.C1025060cfl;
import X.C112J;
import X.C1147290fqu;
import X.C549160LYx;
import X.C856600XcF;
import Y.AConsumerS112S0100000_25;
import android.R;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.api.ShortVideoTaskApi;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.CustomPopup;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS52S0100100_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ChallengeTaskPublishTask extends AbstractC1022380cbR {
    public C1147290fqu a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(294));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(293));

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public final C0WJ2 LJFF() {
        return (C0WJ2) this.c.getValue();
    }

    public final IGoldBoosterDialog LJI() {
        return (IGoldBoosterDialog) this.b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, String> map = C1025060cfl.LIZ;
        if (map != null && Intrinsics.areEqual(map.get("challenge_task_key"), "creation_new_challenge_task")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = ShortVideoTaskApi.LIZ;
            ShortVideoTaskApi.LIZ().queryInspireAfterCreationPublish(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS52S0100100_25(this, jCurrentTimeMillis, 3), 65), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 111), 65));
            return;
        }
        boolean z = false;
        C549160LYx.LIZ(this, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is params null ? ");
        if (map == null) {
            z = true;
        }
        sb.append(z);
        sb.append(", challenge_task_key = ");
        if (map == null || (str = map.get("challenge_task_key")) == null) {
            str = "null";
        }
        sb.append(str);
        ALog.i("ChallengeTaskPublishTask", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        PopupStruct popupStructLJI;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        C1147290fqu c1147290fqu = this.a;
        String strLJIIJJI = null;
        if (c1147290fqu != null) {
            popupStructLJI = c1147290fqu.LJI();
        } else {
            popupStructLJI = null;
        }
        C1147290fqu c1147290fqu2 = this.a;
        if (c1147290fqu2 != null) {
            strLJIIJJI = c1147290fqu2.LJIIJJI();
        }
        if (popupStructLJI != null && fragmentActivityLIZJ != null && strLJIIJJI != null && Intrinsics.areEqual(strLJIIJJI, "creation_new_challenge_task")) {
            ALog.i("ChallengeTaskPublishTask", "showPopView is called");
            new PopupV2Processor(fragmentActivityLIZJ, popupStructLJI, new CustomPopup(fragmentActivityLIZJ, R.style.Theme.Translucent.NoTitleBar), new ALambdaS550S0200000_25(this, wrapper, 30), new ALambdaS856S0100000_25(wrapper, 191)).LIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is data null ? ");
        boolean z2 = true;
        if (popupStructLJI == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", is activity null ? ");
        if (fragmentActivityLIZJ != null) {
            z2 = false;
        }
        sb.append(z2);
        String strRelease = StringBuilderCache.release(sb);
        LJI().mobShowFailureEvent(strRelease, LJFF(), false);
        wrapper.LIZIZ();
        ALog.i("ChallengeTaskPublishTask", strRelease);
    }
}
