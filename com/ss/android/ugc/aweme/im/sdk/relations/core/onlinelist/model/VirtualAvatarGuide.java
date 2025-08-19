package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C0G0D;
import X.C1748690vUu;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class VirtualAvatarGuide extends RecommendFriendsInfo {
    public final transient String z;

    public VirtualAvatarGuide() {
        List<String> urlList;
        long jLongValue;
        Long longOrNull;
        this.z = "";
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
        LJJIIZI(curUser.getNickname());
        String uid = curUser.getUid();
        if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        LJJIJIL(jLongValue);
        LJJIJ(curUser.getSecUid());
        this.z = null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZIZ(Object obj) {
        if ((obj instanceof VirtualAvatarGuide) && Intrinsics.areEqual(LJIIL(), ((RecommendFriendsInfo) obj).LJIIL())) {
            return true;
        }
        return false;
    }
}
