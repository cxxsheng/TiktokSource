package com.ss.android.ugc.aweme.im.group.impl.business.create.publc.routeaction;

import X.C1833430xha;
import X.C1839270xr0;
import X.C522410KUa;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.config.ActiveGroupOpenSchemaList;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.OpenGroupSchemaAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes31.dex */
public final class OtherPublicGroupListRouteAction implements IRouteAction {
    public static final C1833430xha Companion = new Object() { // from class: X.0xha
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        Float floatOrNull;
        Float floatOrNull2;
        if (context == null) {
            IMLog2.LIZJ(IMModuleTag.PUBLIC_GROUP_LIST, "context is null");
            return null;
        }
        if (bundle == null) {
            IMLog2.LIZJ(IMModuleTag.PUBLIC_GROUP_LIST, "extra is null");
            return null;
        }
        IMLog2.LJIIJ(IMModuleTag.PUBLIC_GROUP_LIST, "//im/FansGroup/GuestStatePage open by OtherPublicGroupListRouteAction", null);
        float fFloatValue = 1.0f;
        if (ActiveGroupOpenSchemaList.LIZ("other_public_group_list")) {
            bundle.putString("target", "other_public_group_list");
            if (!bundle.containsKey("biz_line")) {
                bundle.putInt("biz_line", 0);
                bundle.putString("biz_scene", "default_biz_scene");
            }
            if (!bundle.containsKey("enter_from")) {
                bundle.putString("enter_from", "default_enter_from");
            }
            if (!bundle.containsKey("enter_method")) {
                bundle.putString("enter_method", "default_enter_method");
            }
            if (bundle.containsKey("need_float_mode")) {
                bundle.putInt("float_mode", C522410KUa.LIZIZ(-1, bundle.getString("need_float_mode")));
            }
            if (bundle.containsKey("panel_height_bias")) {
                String string = bundle.getString("panel_height_bias");
                if (string != null && (floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string)) != null) {
                    fFloatValue = floatOrNull2.floatValue();
                }
                bundle.putFloat("height_bias", fFloatValue);
            }
            new OpenGroupSchemaAction().open(context, str, bundle);
            return Boolean.TRUE;
        }
        String string2 = bundle.getString("enter_from");
        String string3 = bundle.getString("from_user_id");
        String string4 = bundle.getString("from_user_sec_uid");
        int iLIZIZ = C522410KUa.LIZIZ(0, bundle.getString("follow_status"));
        int iLIZIZ2 = C522410KUa.LIZIZ(0, bundle.getString("need_float_mode"));
        String string5 = bundle.getString("panel_height_bias");
        if (string5 != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string5)) != null) {
            fFloatValue = floatOrNull.floatValue();
        }
        String string6 = bundle.getString("enter_method");
        int iLIZIZ3 = C522410KUa.LIZIZ(0, bundle.getString("dark_mode"));
        String string7 = bundle.getString("enter_position");
        String string8 = bundle.getString("previous_page");
        if (TextUtils.isEmpty(string3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the enterFrom ");
            sb.append(string2);
            sb.append(" targetUserId  ");
            sb.append(string3);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return Boolean.FALSE;
        }
        Intent intent = new Intent();
        intent.putExtra("need_float_mode", iLIZIZ2);
        intent.putExtra("panel_height_bias", fFloatValue);
        intent.putExtra("from_user_id", string3);
        intent.putExtra("from_user_sec_uid", string4);
        intent.putExtra("follow_status", iLIZIZ);
        intent.putExtra("enter_from", string2);
        intent.putExtra("enter_method", string6);
        intent.putExtra("dark_mode", iLIZIZ3);
        intent.putExtra("enter_position", string7);
        intent.putExtra("previous_page", string8);
        C1839270xr0.LIZIZ.LJIJI(context, intent);
        return Boolean.TRUE;
    }
}
