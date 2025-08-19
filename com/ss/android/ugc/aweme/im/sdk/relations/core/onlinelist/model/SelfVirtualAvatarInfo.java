package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C0G0D;
import X.C1748690vUu;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class SelfVirtualAvatarInfo extends RecommendFriendsInfo {
    public final transient boolean z;

    public SelfVirtualAvatarInfo() {
        this(null, false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZIZ(Object obj) {
        if ((obj instanceof SelfVirtualAvatarInfo) && super.LIZIZ(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZ(Object obj) {
        if ((obj instanceof SelfVirtualAvatarInfo) && this.z == ((SelfVirtualAvatarInfo) obj).z && super.LIZ(obj)) {
            return true;
        }
        return false;
    }

    public SelfVirtualAvatarInfo(VirtualAvatarHost virtualAvatarHost, boolean z) {
        List<String> urlList;
        long jLongValue;
        UserVirtualCharacterStruct userVirtualCharacterStructLIZIZ;
        Long longOrNull;
        this.z = z;
        User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
        UrlModel avatarThumb = curUser.getAvatarThumb();
        if (avatarThumb != null) {
            urlList = avatarThumb.getUrlList();
        } else {
            urlList = null;
        }
        List listLIZ = C0G0D.LIZ(urlList);
        if (C1748690vUu.LIZIZ(listLIZ)) {
            LJJIJL((String) CollectionsKt___CollectionsKt.first(listLIZ));
        }
        String uid = curUser.getUid();
        if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        LJJIJIL(jLongValue);
        LJJIJ(curUser.getSecUid());
        VirtualAvatarGuest virtualAvatarGuest = new VirtualAvatarGuest();
        if (virtualAvatarHost != null) {
            userVirtualCharacterStructLIZIZ = virtualAvatarHost.LIZIZ();
        } else {
            userVirtualCharacterStructLIZIZ = null;
        }
        virtualAvatarGuest.LIZJ(userVirtualCharacterStructLIZIZ);
        virtualAvatarGuest.LIZLLL(virtualAvatarHost != null ? virtualAvatarHost.LIZJ() : null);
        LJJIJLIJ(virtualAvatarGuest);
    }
}
