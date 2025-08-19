package com.ss.android.ugc.aweme.interaction.clonex.compose;

import X.C10W6;
import X.C1AVY;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.ugc.aweme.UserVirtualAnimAvatarStruct;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ComposeUserModel {
    public static final Lazy<IIMService> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(364));
    public final User LIZ;
    public final TopRecommendUserModel LIZIZ;
    public final boolean LIZJ;
    public final User LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final UserVirtualCharacterStruct LJI;

    public final String LIZJ() {
        String name;
        User user = this.LIZ;
        if (user != null) {
            return UserNameUtils.LIZIZ(user, "");
        }
        TopRecommendUserModel topRecommendUserModel = this.LIZIZ;
        if (topRecommendUserModel == null || (name = topRecommendUserModel.getName()) == null) {
            return "";
        }
        return name;
    }

    public final String LIZLLL() {
        String uid;
        User user = this.LIZ;
        if (user == null || (uid = user.getUid()) == null) {
            String str = this.LJ;
            if (str == null) {
                return "";
            }
            return str;
        }
        return uid;
    }

    public final boolean LJFF() {
        UserVirtualCharacterStruct userVirtualCharacterStruct;
        UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct;
        if (this.LJFF || (userVirtualCharacterStruct = this.LJI) == null || (userVirtualAnimAvatarStruct = userVirtualCharacterStruct.virtualAnimAvatar) == null) {
            return false;
        }
        if (userVirtualAnimAvatarStruct.largeVirtualAvatar == null && userVirtualAnimAvatarStruct.smallVirtualAvatar == null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        User user = this.LIZ;
        if (user != null) {
            String uid = user.getUid();
            if (uid == null) {
                return 0;
            }
            return uid.hashCode();
        }
        String str = this.LJ;
        if (str != null) {
            return str.hashCode();
        }
        return super.hashCode();
    }

    public final UrlModel LIZ() {
        UserVirtualCharacterStruct userVirtualCharacterStruct = this.LJI;
        if (userVirtualCharacterStruct == null) {
            return new UrlModel();
        }
        if (LJFF()) {
            UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct = userVirtualCharacterStruct.virtualAnimAvatar;
            if (userVirtualAnimAvatarStruct != null) {
                UrlModel urlModel = userVirtualAnimAvatarStruct.largeVirtualAvatar;
                if (urlModel == null) {
                    UrlModel urlModel2 = userVirtualAnimAvatarStruct.smallVirtualAvatar;
                    if (urlModel2 != null) {
                        return urlModel2;
                    }
                } else {
                    return urlModel;
                }
            }
            return new UrlModel();
        }
        return new UrlModel();
    }

    public final UrlModel LIZIZ() {
        User user = this.LIZ;
        if (user != null) {
            UrlModel urlModelLIZ = C10W6.LIZ(user);
            if (urlModelLIZ == null) {
                return new UrlModel();
            }
            return urlModelLIZ;
        }
        if (this.LIZIZ != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(this.LIZIZ.getUrl()));
            return urlModel;
        }
        return new UrlModel();
    }

    public final User LJ() {
        String secUid;
        String name;
        UserVirtualCharacterStruct virtualAvatar;
        User user = this.LIZ;
        if (user == null) {
            user = new User();
            user.setUid(this.LJ);
            TopRecommendUserModel topRecommendUserModel = this.LIZIZ;
            UserVirtualEmotionStruct virtualEmotion = null;
            if (topRecommendUserModel != null) {
                secUid = topRecommendUserModel.getSecUid();
            } else {
                secUid = null;
            }
            user.setSecUid(secUid);
            TopRecommendUserModel topRecommendUserModel2 = this.LIZIZ;
            if (topRecommendUserModel2 != null) {
                name = topRecommendUserModel2.getName();
            } else {
                name = null;
            }
            user.setNickname(name);
            TopRecommendUserModel topRecommendUserModel3 = this.LIZIZ;
            if (topRecommendUserModel3 != null) {
                virtualAvatar = topRecommendUserModel3.getVirtualAvatar();
            } else {
                virtualAvatar = null;
            }
            user.userVirtualCharacter = virtualAvatar;
            TopRecommendUserModel topRecommendUserModel4 = this.LIZIZ;
            if (topRecommendUserModel4 != null) {
                virtualEmotion = topRecommendUserModel4.getVirtualEmotion();
            }
            user.userVirtualEmotion = virtualEmotion;
        }
        return user;
    }

    public final boolean LJI() {
        UserVirtualCharacterStruct virtualAvatar;
        User user = this.LIZ;
        if (user != null) {
            return C1AVY.b.LJIILL(user).LJ();
        }
        TopRecommendUserModel topRecommendUserModel = this.LIZIZ;
        if (topRecommendUserModel == null || topRecommendUserModel.getVirtualAvatar() == null || (virtualAvatar = this.LIZIZ.getVirtualAvatar()) == null || virtualAvatar.virtualAnimAvatar == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ComposeUserModel(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        boolean zLJIL = C10W6.LJIL(user);
        this(user, null, zLJIL);
        if (zLJIL) {
            this.LJFF = C1AVY.b.LJIIIZ().LJFF();
            this.LJI = user.userVirtualCharacter;
        } else {
            this.LJI = user.userVirtualCharacter;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComposeUserModel(TopRecommendUserModel topRecommendUserModel) {
        this(null, topRecommendUserModel, false);
        Intrinsics.checkNotNullParameter(topRecommendUserModel, "topRecommendUserModel");
        Lazy<IIMService> lazy = LJII;
        String strLJIJJLI = lazy.getValue().getConversationService().LJIJJLI(topRecommendUserModel.getConversationId());
        this.LJ = strLJIJJLI;
        this.LIZJ = C10W6.LJJ(strLJIJJLI);
        IMUser user = lazy.getValue().getContactService().getUser(strLJIJJLI, topRecommendUserModel.getSecUid(), "", true);
        if (user != null) {
            IMUser.Companion.getClass();
            this.LIZLLL = IMUser.Companion.LIZLLL(user);
        }
        this.LJI = topRecommendUserModel.getVirtualAvatar();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        User user;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ComposeUserModel.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel");
        ComposeUserModel composeUserModel = (ComposeUserModel) obj;
        User user2 = this.LIZ;
        if (user2 != null && composeUserModel.LIZ != null) {
            return Intrinsics.areEqual(user2.getUid(), composeUserModel.LIZ.getUid());
        }
        TopRecommendUserModel topRecommendUserModel = this.LIZIZ;
        if (topRecommendUserModel != null && composeUserModel.LIZIZ != null) {
            return Intrinsics.areEqual(this.LJ, composeUserModel.LJ);
        }
        if (user2 != null && composeUserModel.LIZIZ != null) {
            return Intrinsics.areEqual(user2.getUid(), composeUserModel.LJ);
        }
        if (topRecommendUserModel == null || (user = composeUserModel.LIZ) == null) {
            return false;
        }
        return Intrinsics.areEqual(this.LJ, user.getUid());
    }

    public ComposeUserModel(User user, TopRecommendUserModel topRecommendUserModel, boolean z) {
        this.LIZ = user;
        this.LIZIZ = topRecommendUserModel;
        this.LIZJ = z;
    }
}
