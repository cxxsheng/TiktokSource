package com.ss.android.ugc.aweme.im.group.impl.business.setting.route;

import X.C1723450uqC;
import X.C1745020vOz;
import X.C1833230xhG;
import X.C395710FWs;
import X.C817760Vvn;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.config.ActiveGroupOpenSchemaList;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.OpenGroupSchemaAction;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.StringExtKt;

/* loaded from: classes31.dex */
public final class GroupManagementRouteAction implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        int i;
        String str2;
        Bundle bundle2;
        String string;
        String string2;
        String string3;
        int i2 = 0;
        if (ActiveGroupOpenSchemaList.LIZ("group_management")) {
            if (bundle == null) {
                bundle2 = new Bundle();
            } else {
                bundle2 = bundle;
            }
            bundle2.putString("target", "group_management");
            if (bundle != null) {
                i2 = bundle.getInt("biz_line");
            }
            bundle2.putInt("biz_line", i2);
            if (bundle == null || (string = bundle.getString("biz_scene")) == null) {
                string = "default_biz_scene";
            }
            bundle2.putString("biz_scene", string);
            if (bundle == null || (string2 = bundle.getString("enter_from")) == null) {
                string2 = "default_enter_from";
            }
            bundle2.putString("enter_from", string2);
            if (bundle == null || (string3 = bundle.getString("enter_method")) == null) {
                string3 = "default_enter_method";
            }
            bundle2.putString("enter_method", string3);
            new OpenGroupSchemaAction().open(context, str, bundle2);
            return Boolean.TRUE;
        }
        if (context == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "open schema //im/group_management, but context is null");
            return Boolean.FALSE;
        }
        if (bundle == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "open schema //im/group_management, but extra is null");
            return Boolean.FALSE;
        }
        C1833230xhG.LIZ(bundle, "biz_line");
        if (bundle.getInt("biz_line") > 0 && StringExtKt.isNotNullOrEmpty(bundle.getString("biz_scene")) && StringExtKt.isNotNullOrEmpty(bundle.getString("conversation_id")) && StringExtKt.isNotNullOrEmpty(bundle.getString("enter_from"))) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = bundle.getInt("biz_line");
        String string4 = bundle.getString("biz_scene");
        if (i != 0) {
            str2 = null;
        } else {
            str2 = "params is invalid";
        }
        C1833230xhG.LJ(i3, i, "open_group_management_page", string4, str2);
        if (i == 0) {
            C1745020vOz.LJIIIIZZ(context, C817760Vvn.LJFF(R.string.__res_0x7f1141b4), 0, 12);
            return Boolean.FALSE;
        }
        String string5 = bundle.getString("conversation_id");
        String str3 = "";
        if (string5 == null) {
            string5 = "";
        }
        String string6 = bundle.getString("enter_from");
        if (string6 != null) {
            str3 = string6;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(string5);
        if (conversationLJII == null) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get conversation returns null, conversation id is ");
            sb.append(string5);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return Boolean.FALSE;
        }
        if (!GroupConfigsManager.LJIIIZ(conversationLJII)) {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "operator is neither the group owner nor an administrator");
            C1745020vOz.LJIIIIZZ(context, C817760Vvn.LJFF(R.string.__res_0x7f11413b), 0, 12);
            return Boolean.FALSE;
        }
        C395710FWs.LIZ(conversationLJII, context, str3);
        return Boolean.TRUE;
    }
}
