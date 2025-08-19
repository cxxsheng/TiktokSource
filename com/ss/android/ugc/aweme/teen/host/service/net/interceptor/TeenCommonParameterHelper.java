package com.ss.android.ugc.aweme.teen.host.service.net.interceptor;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.api.account.ITeenAccountInfoService;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TeenCommonParameterHelper {
    public static final TeenCommonParameterHelper LIZ = new TeenCommonParameterHelper();
    public static int LIZIZ;
    public static int LIZJ;

    public final void setUserAgeScope(Integer num) {
    }

    static {
        Object objLIZ;
        User user;
        int age;
        User user2;
        ITeenAccountInfoService iTeenAccountInfoService = (ITeenAccountInfoService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ITeenAccountInfoService.class));
        Object objLIZ2 = null;
        if (iTeenAccountInfoService != null) {
            objLIZ = iTeenAccountInfoService.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof User) {
            user = (User) objLIZ;
        } else {
            user = null;
        }
        int gender = 0;
        if (user != null) {
            age = user.getAge();
        } else {
            age = 0;
        }
        LIZIZ = age;
        ITeenAccountInfoService iTeenAccountInfoService2 = (ITeenAccountInfoService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ITeenAccountInfoService.class));
        if (iTeenAccountInfoService2 != null) {
            objLIZ2 = iTeenAccountInfoService2.LIZ();
        }
        if ((objLIZ2 instanceof User) && (user2 = (User) objLIZ2) != null) {
            gender = user2.getGender();
        }
        LIZJ = gender;
    }
}
