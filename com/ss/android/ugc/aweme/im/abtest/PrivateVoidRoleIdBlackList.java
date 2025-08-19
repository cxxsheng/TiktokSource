package com.ss.android.ugc.aweme.im.abtest;

import X.C0FQE;
import X.C1740710vI2;
import android.text.TextUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_disable_use_voip_roleid_list")
/* loaded from: classes29.dex */
public final class PrivateVoidRoleIdBlackList {
    public static final PrivateVoidRoleIdBlackList LIZ = new PrivateVoidRoleIdBlackList();

    @Group(isDefault = true)
    public static final String[] LIZIZ = {"60", "61"};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(664));

    public static boolean LIZIZ(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((HashSet) LIZJ.getValue()).contains(String.valueOf(((Number) it.next()).longValue()))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(SessionInfo sessionInfo) {
        List<Long> singleChatFromRoleIds;
        List<Long> roleIds = null;
        if (sessionInfo != null) {
            singleChatFromRoleIds = sessionInfo.getSingleChatFromRoleIds();
        } else {
            singleChatFromRoleIds = null;
        }
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null) {
            roleIds = userLIZIZ.getRoleIds();
        }
        if (!LIZIZ(singleChatFromRoleIds) && !LIZIZ(roleIds)) {
            return false;
        }
        Lazy lazy = PrivateVoidRoleIdToast.LIZ;
        if (!TextUtils.isEmpty((String) lazy.getValue())) {
            DuxToast.showToast(C1740710vI2.LIZJ().getApplicationContext(), (String) lazy.getValue(), 0);
            return true;
        }
        return true;
    }
}
