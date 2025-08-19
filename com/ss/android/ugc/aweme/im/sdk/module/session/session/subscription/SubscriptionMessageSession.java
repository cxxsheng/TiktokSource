package com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription;

import X.AbstractC1859050yMu;
import X.C1496605mj;
import X.C1866560yZ1;
import X.C1866710yZG;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS872S0100000_41;

/* loaded from: classes31.dex */
public final class SubscriptionMessageSession extends AbstractC1859050yMu {
    public static final int q = -1;

    @Override // X.AbstractC1859050yMu
    public final String LJIIZILJ() {
        return "subscription_message";
    }

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return q;
    }

    @Override // X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageSession$createAction$1
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                int i3;
                String str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("action:");
                sb.append(i);
                sb.append(",pos:");
                sb.append(i2);
                IMLog.i("SubscriptionMessage", StringBuilderCache.release(sb));
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        return;
                    }
                    HashMap<String, String> mapLJIIIIZZ = abstractC1859050yMu.LJIIIIZZ();
                    if (mapLJIIIIZZ != null) {
                        C1866710yZG.LJFF("subscription_box_click", mapLJIIIIZZ);
                    }
                    C1496605mj.LIZ(context);
                    return;
                }
                if (context == null || abstractC1859050yMu == null) {
                    return;
                }
                C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                if (this.LIZ.LJJIJIIJIL()) {
                    i3 = R.drawable.__res_0x7f082859;
                } else {
                    i3 = R.drawable.__res_0x7f082853;
                }
                if (this.LIZ.LJJIJIIJIL()) {
                    str = "接收提醒";
                } else {
                    str = "不再接收";
                }
                ALambdaS872S0100000_41 aLambdaS872S0100000_41 = new ALambdaS872S0100000_41(this.LIZ, 181);
                c1866560yZ1.getClass();
                C1866560yZ1.LIZ(i3, str, false, aLambdaS872S0100000_41);
                C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, context.getString(R.string.__res_0x7f113e57), true, new ALambdaS561S0200000_36(context, this.LIZ, 137));
                C1866560yZ1.LJI(ActivityStack.getTopActivity());
            }
        };
    }

    @Override // X.AbstractC1859050yMu
    public final void LJJIIZ() {
        LJJJJI("订阅消息");
        LJJIL(AppImageUri.parse(R.drawable.im_ic_im_subscription_message_box));
    }
}
