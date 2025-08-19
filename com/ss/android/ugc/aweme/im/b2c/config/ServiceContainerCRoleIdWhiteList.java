package com.ss.android.ugc.aweme.im.b2c.config;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("service_container_c_role_id_white_list")
/* loaded from: classes12.dex */
public final class ServiceContainerCRoleIdWhiteList {
    public static final ServiceContainerCRoleIdWhiteList LIZ = new ServiceContainerCRoleIdWhiteList();

    @Group(isDefault = true)
    public static final String[] LIZIZ = {"101"};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(581));

    public static boolean LIZ(List list) {
        if (list != null) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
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
}
