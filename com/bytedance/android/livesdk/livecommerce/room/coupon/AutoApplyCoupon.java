package com.bytedance.android.livesdk.livecommerce.room.coupon;

import X.C0G8C;
import X.C0OV6;
import X.C2346451GmO;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.model.ECIUser;
import com.bytedance.android.ec.adapter.api.model.ECLoginParams;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS225S1100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AutoApplyCoupon {
    public final ECRoomState LIZ;
    public final Context LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;
    public final C0OV6 LIZLLL;

    public final void LIZ(String str) {
        final ALambdaS225S1100000_51 aLambdaS225S1100000_51 = new ALambdaS225S1100000_51(this, str, 1);
        if (!this.LIZLLL.LJJJZ()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("source", "live");
            Context context = this.LIZIZ;
            ECLoginParams.Builder builder = ECLoginParams.Companion.builder();
            builder.setMsg(PluginResourcesKt.string(this.LIZIZ, R.string.__res_0x7f112870));
            builder.setEnterFrom("live_detail");
            builder.setSource("live");
            C2346451GmO.LIZ(context, builder.build(), new C0G8C<ECIUser>() { // from class: X.1Glw
                @Override // X.C0G8C, io.reactivex.Observer
                public final void onNext(Object iUser) {
                    Intrinsics.checkNotNullParameter(iUser, "iUser");
                    aLambdaS225S1100000_51.invoke();
                }
            });
            return;
        }
        aLambdaS225S1100000_51.invoke();
    }

    public AutoApplyCoupon(ECRoomState roomState, Context context, MutableLiveData<Boolean> playStatus) {
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playStatus, "playStatus");
        this.LIZ = roomState;
        this.LIZIZ = context;
        this.LIZJ = playStatus;
        this.LIZLLL = ControllerCenter.LIZLLL(roomState.getRoomId(), roomState.getRoomUniqueKey());
    }
}
