package com.ss.android.ugc.aweme.setting.adapter;

import X.AbstractC19301010Wf;
import X.C08CP;
import X.C192188100p;
import X.C19294910Tw;
import X.C556160Lkp;
import Y.AObjectS175S0100000_38;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NotShowDailyViewHolder extends AbstractC19301010Wf {
    @Override // X.AbstractC19301010Wf
    public final void displayBlockStatus() {
        User user = this.mUser;
        if (user != null && C192188100p.LIZ(1, user) == 1) {
            this.mBlackBtn.setText(R.string.__res_0x7f117d88);
            this.mBlackBtn.setBackgroundResource(getUnBlockBackgroundResId());
            this.mBlackBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.TextPrimary));
        } else {
            this.mBlackBtn.setText(getActivity().getString(R.string.__res_0x7f116d3a, C19294910Tw.LIZJ(this.mUser, true, true)));
            this.mBlackBtn.setBackgroundResource(getBlockBackgroundResId());
            this.mBlackBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060095));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotShowDailyViewHolder(View itemView, Activity activity) {
        super(itemView, activity);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        C556160Lkp.LIZ.LJIIJ(C08CP.LIZ(new ALambdaS897S0100000_13(activity, 639)), new AObjectS175S0100000_38(this, 208));
    }
}
