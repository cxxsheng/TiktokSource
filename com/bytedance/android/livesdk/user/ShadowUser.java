package com.bytedance.android.livesdk.user;

import X.C0AGV;
import X.C0AGW;
import X.C0AXZ;
import X.C2384411IFo;
import X.C263780AFh;
import X.InterfaceC1703006ev;
import X.InterfaceC266610AQe;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserHonor;
import com.bytedance.android.live.base.model.user.api.IUserHonor;
import java.util.List;

/* loaded from: classes49.dex */
public class ShadowUser extends User {
    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean canJumpToLiveRoom() {
        return true;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean childrenManagerForbidCreateLiveRoom() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean childrenManagerForbidWalletFunctions() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getAgeRange() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public C263780AFh getAnchorInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public C2384411IFo getAnchorLevel() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getAvatarLarge() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getAvatarMedium() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getAvatarThumb() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getAvatarUrl() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getBackgroundImgUrl() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getBadgeImageList() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public long getBirthday() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public C0AXZ getBorder() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getCity() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IBaseUser
    public IAnchorCommonVipInfo getCommonVipInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public long getCreateTime() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getDisplayId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public int getExperience() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getFanTicketCount() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public FollowInfo getFollowInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getGender() {
        return 0;
    }

    public long getId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public int getIncomeSharePercent() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getLevel() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getLinkMicStats() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getLiveRoomId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getLocationCity() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getLogPb() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public ImageModel getMedal() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public long getModifyTime() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getNewUserBadges() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getNickName() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getPayScores() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getRequestId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUserBase
    public String getSecUid() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public int getSecret() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public String getShareQrcodeUri() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public long getShortId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getSignature() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getSpecialId() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public int getStatus() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IBaseUser
    public String getTelephone() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<User> getTopFans() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public int getTopVipNo() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public UserAttr getUserAttr() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public List<ImageModel> getUserBadges() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public UserHonor getUserHonor() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public String getVerifiedReason() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isEnableShowCommerceSale() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isFollowing() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isVerified() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public void setBadgeImageList(List<ImageModel> list) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IBaseUser
    public void setCommonVipInfo(IAnchorCommonVipInfo iAnchorCommonVipInfo) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public void setExperience(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setFollowStatus(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public void setIncomeSharePercent(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setLogPb(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public void setModifyTime(long j) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setRequestId(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public void setSecret(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public void setShareQrcodeUri(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser
    public void setStatus(int i) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IBaseUser
    public void setTelephone(String str) {
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ InterfaceC266610AQe getAnchorLevel() {
        return getAnchorLevel();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ IImageModel getAvatarLarge() {
        return getAvatarLarge();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ IImageModel getAvatarMedium() {
        return getAvatarMedium();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ IImageModel getAvatarThumb() {
        return getAvatarThumb();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ InterfaceC1703006ev getBorder() {
        return getBorder();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ IFollowInfo getFollowInfo() {
        return getFollowInfo();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ IImageModel getMedal() {
        return getMedal();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ C0AGW getOwnRoom() {
        return getOwnRoom();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ IUserAttr getUserAttr() {
        return getUserAttr();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ IUserHonor getUserHonor() {
        return getUserHonor();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public boolean isWithCommercePermission() {
        return isEnableShowCommerceSale();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public C0AGV getOwnRoom() {
        return new C0AGV();
    }

    @Override // com.bytedance.android.live.base.model.user.User, com.bytedance.android.live.base.model.user.IUser, com.bytedance.android.live.base.model.user.IBaseUser
    public /* bridge */ /* synthetic */ IBaseUseHonor getUserHonor() {
        return getUserHonor();
    }
}
