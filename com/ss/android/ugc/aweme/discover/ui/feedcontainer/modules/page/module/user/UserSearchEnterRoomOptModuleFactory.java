package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.user;

import X.C890240YpP;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class UserSearchEnterRoomOptModuleFactory implements IModule.IFactory {
    public static volatile UserSearchEnterRoomOptModuleFactory LIZ;

    public static UserSearchEnterRoomOptModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (UserSearchEnterRoomOptModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new UserSearchEnterRoomOptModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "user_search_enter_room_opt";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C890240YpP();
    }
}
