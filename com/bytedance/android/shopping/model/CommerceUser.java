package com.bytedance.android.shopping.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.common.utility.StringUtils;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommerceUser implements Serializable {
    public ECUrlModel avatarMedium;
    public String bindPhone;
    public Integer followStatus;
    public boolean isHasOrders;
    public String nickname;
    public String secUid;
    public String shopMicroApp;
    public String uid;
    public boolean withCommerceNewbieTask;
    public boolean withCommerceRights;
    public boolean withItemCommerceEntry;
    public boolean withNewGoods;
    public boolean withShopEntry;

    public final CommerceUser copy(ECUrlModel eCUrlModel, String uid, String secUid, String str, boolean z, String str2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str3, Integer num) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        return new CommerceUser(eCUrlModel, uid, secUid, str, z, str2, z2, z3, z4, z5, z6, str3, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceUser)) {
            return false;
        }
        CommerceUser commerceUser = (CommerceUser) obj;
        return Intrinsics.areEqual(this.avatarMedium, commerceUser.avatarMedium) && Intrinsics.areEqual(this.uid, commerceUser.uid) && Intrinsics.areEqual(this.secUid, commerceUser.secUid) && Intrinsics.areEqual(this.nickname, commerceUser.nickname) && this.isHasOrders == commerceUser.isHasOrders && Intrinsics.areEqual(this.bindPhone, commerceUser.bindPhone) && this.withCommerceRights == commerceUser.withCommerceRights && this.withShopEntry == commerceUser.withShopEntry && this.withNewGoods == commerceUser.withNewGoods && this.withCommerceNewbieTask == commerceUser.withCommerceNewbieTask && this.withItemCommerceEntry == commerceUser.withItemCommerceEntry && Intrinsics.areEqual(this.shopMicroApp, commerceUser.shopMicroApp) && Intrinsics.areEqual(this.followStatus, commerceUser.followStatus);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.avatarMedium;
        int iHashCode = (((((eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31) + this.uid.hashCode()) * 31) + this.secUid.hashCode()) * 31;
        String str = this.nickname;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.isHasOrders ? 1231 : 1237)) * 31;
        String str2 = this.bindPhone;
        int iHashCode3 = (((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.withCommerceRights ? 1231 : 1237)) * 31) + (this.withShopEntry ? 1231 : 1237)) * 31) + (this.withNewGoods ? 1231 : 1237)) * 31) + (this.withCommerceNewbieTask ? 1231 : 1237)) * 31) + (this.withItemCommerceEntry ? 1231 : 1237)) * 31;
        String str3 = this.shopMicroApp;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.followStatus;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "CommerceUser(avatarMedium=" + this.avatarMedium + ", uid=" + this.uid + ", secUid=" + this.secUid + ", nickname=" + this.nickname + ", isHasOrders=" + this.isHasOrders + ", bindPhone=" + this.bindPhone + ", withCommerceRights=" + this.withCommerceRights + ", withShopEntry=" + this.withShopEntry + ", withNewGoods=" + this.withNewGoods + ", withCommerceNewbieTask=" + this.withCommerceNewbieTask + ", withItemCommerceEntry=" + this.withItemCommerceEntry + ", shopMicroApp=" + this.shopMicroApp + ", followStatus=" + this.followStatus + ')';
    }

    public final ECUrlModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public final String getBindPhone() {
        return this.bindPhone;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getShopMicroApp() {
        return this.shopMicroApp;
    }

    public final String getUid() {
        return this.uid;
    }

    public final boolean getWithCommerceNewbieTask() {
        return this.withCommerceNewbieTask;
    }

    public final boolean getWithCommerceRights() {
        return this.withCommerceRights;
    }

    public final boolean getWithItemCommerceEntry() {
        return this.withItemCommerceEntry;
    }

    public final boolean getWithNewGoods() {
        return this.withNewGoods;
    }

    public final boolean getWithShopEntry() {
        return this.withShopEntry;
    }

    public final boolean isHasOrders() {
        return this.isHasOrders;
    }

    public final boolean isMe() {
        return StringUtils.equal(this.uid, ECUserService.INSTANCE.getCurrentUserId());
    }

    public CommerceUser() {
        this(null, "", "", "", false, "", false, false, false, false, false, "", -1);
    }

    public final void setAvatarMedium(ECUrlModel eCUrlModel) {
        this.avatarMedium = eCUrlModel;
    }

    public final void setBindPhone(String str) {
        this.bindPhone = str;
    }

    public final void setFollowStatus(Integer num) {
        this.followStatus = num;
    }

    public final void setHasOrders(boolean z) {
        this.isHasOrders = z;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final void setShopMicroApp(String str) {
        this.shopMicroApp = str;
    }

    public final void setWithCommerceNewbieTask(boolean z) {
        this.withCommerceNewbieTask = z;
    }

    public final void setWithCommerceRights(boolean z) {
        this.withCommerceRights = z;
    }

    public final void setWithItemCommerceEntry(boolean z) {
        this.withItemCommerceEntry = z;
    }

    public final void setWithNewGoods(boolean z) {
        this.withNewGoods = z;
    }

    public final void setWithShopEntry(boolean z) {
        this.withShopEntry = z;
    }

    public final void setSecUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secUid = str;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    public CommerceUser(ECUrlModel eCUrlModel, String uid, String secUid, String str, boolean z, String str2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str3, Integer num) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.avatarMedium = eCUrlModel;
        this.uid = uid;
        this.secUid = secUid;
        this.nickname = str;
        this.isHasOrders = z;
        this.bindPhone = str2;
        this.withCommerceRights = z2;
        this.withShopEntry = z3;
        this.withNewGoods = z4;
        this.withCommerceNewbieTask = z5;
        this.withItemCommerceEntry = z6;
        this.shopMicroApp = str3;
        this.followStatus = num;
    }
}
