package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.store;

import X.AbstractC922680a0d;
import X.C0VEC;
import X.C1027390cjW;
import X.C1030330coG;
import X.C1333960khz;
import X.C620150ODy;
import X.C923160a1P;
import Y.AFunctionS452S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.ECUser;
import com.bytedance.android.shopping.api.host.store.IECStoreHostService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.repository.dto.UserResponse;
import com.ss.android.ugc.aweme.commerce.sdk.portfolio.api.PortfolioApi;
import com.ss.android.ugc.aweme.commerce.service.models.CommerceUser;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ECStoreHostService implements IECStoreHostService {
    @Override // com.bytedance.android.shopping.api.host.store.IECStoreHostService
    public final void requestForShoppingAccess(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1333960khz.LJIIIIZZ(context, enterFrom);
    }

    @Override // com.bytedance.android.shopping.api.host.store.IECStoreHostService
    public final Single<ECUser> getUserInfo(String userId, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        PortfolioApi portfolioApi = C0VEC.LIZ;
        Single map = C0VEC.LIZ.userProfile(userId, str).subscribeOn(Schedulers.io()).map(new AFunctionS452S0100000_19((AnonymousClass1) new Function1<UserResponse, ECUser>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.store.ECStoreHostService.getUserInfo.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ECUser invoke(UserResponse userResponse) {
                UserResponse it = userResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                ECUrlModel eCUrlModel = null;
                if (it.getStatusCode() != 0 || it.LIZ() == null) {
                    return null;
                }
                CommerceUser commerceUserLIZLLL = C1030330coG.LIZLLL(it.LIZ());
                Intrinsics.checkNotNullExpressionValue(commerceUserLIZLLL, "toCommerceUser(...)");
                ECUser eCUser = new ECUser();
                UrlModel avatarMedium = commerceUserLIZLLL.getAvatarMedium();
                if (avatarMedium != null) {
                    eCUrlModel = new ECUrlModel();
                    eCUrlModel.setUri(avatarMedium.getUri());
                    eCUrlModel.setUrlList(avatarMedium.getUrlList());
                    Integer width = avatarMedium.getWidth();
                    Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                    eCUrlModel.setWidth(width.intValue());
                    Integer height = avatarMedium.getHeight();
                    Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                    eCUrlModel.setHeight(height.intValue());
                    eCUrlModel.setUrlKey(avatarMedium.getUrlKey());
                    eCUrlModel.setSize(avatarMedium.getSize());
                    eCUrlModel.setFileHash(avatarMedium.getFileHash());
                }
                eCUser.setAvatarMedium(eCUrlModel);
                eCUser.setUid(commerceUserLIZLLL.getUid());
                eCUser.setSecUid(commerceUserLIZLLL.getSecUid());
                eCUser.setNickname(commerceUserLIZLLL.getNickname());
                eCUser.setHasOrders(commerceUserLIZLLL.isHasOrders());
                eCUser.setBindPhone(commerceUserLIZLLL.getBindPhone());
                eCUser.setWithCommerceRights(commerceUserLIZLLL.getWithCommerceRights());
                eCUser.setWithShopEntry(commerceUserLIZLLL.getWithShopEntry());
                eCUser.setWithNewGoods(commerceUserLIZLLL.getWithNewGoods());
                eCUser.setWithCommerceNewbieTask(commerceUserLIZLLL.getWithCommerceNewbieTask());
                eCUser.setWithItemCommerceEntry(commerceUserLIZLLL.getWithItemCommerceEntry());
                eCUser.setShopMicroApp(commerceUserLIZLLL.getShopMicroApp());
                eCUser.setFollowStatus(commerceUserLIZLLL.getFollowStatus());
                return eCUser;
            }
        }, 12));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0104 A[PHI: r1
      0x0104: PHI (r1v31 int) = (r1v30 int), (r1v34 int) binds: [B:20:0x0101, B:16:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x028d A[PHI: r1
      0x028d: PHI (r1v20 int) = (r1v19 int), (r1v22 int) binds: [B:47:0x028a, B:41:0x0260] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0294 A[PHI: r12
      0x0294: PHI (r12v2 int) = (r12v1 int), (r12v7 int) binds: [B:51:0x0290, B:33:0x01a1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.shopping.api.host.store.IECStoreHostService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC602120Ncl createLiveExternalOperator(android.content.Context r16, boolean r17, int r18, java.util.Map<java.lang.String, ? extends X.InterfaceC778480UYx> r19, X.C602140Ncn r20) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.store.ECStoreHostService.createLiveExternalOperator(android.content.Context, boolean, int, java.util.Map, X.0Ncn):X.0Ncl");
    }

    @Override // com.bytedance.android.shopping.api.host.store.IECStoreHostService
    public final void enterLiveRoomWithAnim(Context context, View view, String roomId, String str, String enterFrom, Bundle bundle, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        User user = new User();
        user.roomId = C1027390cjW.LJFF(0L, roomId);
        user.roomData = str;
        C923160a1P c923160a1P = new C923160a1P(context, user);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = enterFrom;
        abstractC922680a0d.LJII = bundle;
        c923160a1P.LIZLLL = view;
        c923160a1P.LIZIZ.LJIIZILJ = str2;
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
    }
}
