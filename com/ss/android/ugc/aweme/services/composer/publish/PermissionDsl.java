package com.ss.android.ugc.aweme.services.composer.publish;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.common.UserDsl;
import com.ss.ugc.aweme.creation.base.User;
import com.ss.ugc.aweme.creation.publish.Permission;
import com.ss.ugc.aweme.creation.publish.PermissionType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PermissionDsl extends Permission implements Slab {

    public static final class UsersDsl {
        public final List<User> users = new ArrayList();

        public final List<User> getUsers$tools_service_release() {
            return this.users;
        }

        public final User user(Function1<? super UserDsl, Unit> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            UserDsl userDsl = new UserDsl();
            init.invoke(userDsl);
            this.users.add(userDsl);
            return userDsl;
        }
    }

    public PermissionDsl() {
        super(PermissionType.Public, new ArrayList(), new ArrayList(), null);
    }

    public final List<User> exclude(Function1<? super UsersDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        List<User> excludeUserList = getExcludeUserList();
        UsersDsl usersDsl = new UsersDsl();
        init.invoke(usersDsl);
        excludeUserList.addAll(usersDsl.getUsers$tools_service_release());
        return excludeUserList;
    }

    public final List<User> include(Function1<? super UsersDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        List<User> partSeeUserList = getPartSeeUserList();
        UsersDsl usersDsl = new UsersDsl();
        init.invoke(usersDsl);
        partSeeUserList.addAll(usersDsl.getUsers$tools_service_release());
        return partSeeUserList;
    }
}
