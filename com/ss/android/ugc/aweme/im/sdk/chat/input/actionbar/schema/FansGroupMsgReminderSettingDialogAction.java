package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1838840xqJ;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes6.dex */
public final class FansGroupMsgReminderSettingDialogAction implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String string;
        String string2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the context is ");
        sb.append(context);
        sb.append(" url ");
        sb.append(str);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        FragmentActivity fragmentActivity = (FragmentActivity) C1740710vI2.LJ();
        if (fragmentActivity == null) {
            IMLog.i("the activity is not FragmentActivity");
            return new Object();
        }
        if (bundle != null) {
            string = bundle.getString("cid");
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the conId is ");
            sb2.append(string);
            IMLog.i(StringBuilderCache.release(sb2));
            return new Object();
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(string);
        if (conversationLJII == null) {
            IMLog.LIZJ("the conversation is null");
            return new Object();
        }
        if (C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII)) {
            IMLog.LIZJ("isGroupInvalid true");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, R.string.__res_0x7f114d97, 0));
            return new Object();
        }
        if (bundle == null || (string2 = bundle.getString("enter_from")) == null) {
            string2 = "group_mute_notice";
        }
        C1754270vdu.LJFF().LJJI(fragmentActivity.getSupportFragmentManager(), conversationLJII, true, string2);
        return new Object();
    }
}
