package com.ss.android.ugc.aweme.interaction.browserecord.adapter;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordTopFloatHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BrowseRecordAdapterItem implements Serializable {
    public final BrowseRecordTopFloatHolder.Params guaranteedCountParam;
    public final BrowseItem mBrowseItem;
    public final User mRecommendUser;
    public final int type;

    public final BrowseRecordAdapterItem copy(int i, BrowseItem browseItem, User user, BrowseRecordTopFloatHolder.Params params) {
        return new BrowseRecordAdapterItem(i, browseItem, user, params);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrowseRecordAdapterItem)) {
            return false;
        }
        BrowseRecordAdapterItem browseRecordAdapterItem = (BrowseRecordAdapterItem) obj;
        return this.type == browseRecordAdapterItem.type && Intrinsics.areEqual(this.mBrowseItem, browseRecordAdapterItem.mBrowseItem) && Intrinsics.areEqual(this.mRecommendUser, browseRecordAdapterItem.mRecommendUser) && Intrinsics.areEqual(this.guaranteedCountParam, browseRecordAdapterItem.guaranteedCountParam);
    }

    public int hashCode() {
        int i = this.type * 31;
        BrowseItem browseItem = this.mBrowseItem;
        int iHashCode = (i + (browseItem == null ? 0 : browseItem.hashCode())) * 31;
        User user = this.mRecommendUser;
        int iHashCode2 = (iHashCode + (user == null ? 0 : user.hashCode())) * 31;
        BrowseRecordTopFloatHolder.Params params = this.guaranteedCountParam;
        return iHashCode2 + (params != null ? params.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrowseRecordAdapterItem(type=");
        sb.append(this.type);
        sb.append(", mBrowseItem=");
        sb.append(this.mBrowseItem);
        sb.append(", mRecommendUser=");
        sb.append(this.mRecommendUser);
        sb.append(", guaranteedCountParam=");
        sb.append(this.guaranteedCountParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BrowseRecordTopFloatHolder.Params getGuaranteedCountParam() {
        return this.guaranteedCountParam;
    }

    public final BrowseItem getMBrowseItem() {
        return this.mBrowseItem;
    }

    public final User getMRecommendUser() {
        return this.mRecommendUser;
    }

    public final int getType() {
        return this.type;
    }

    public BrowseRecordAdapterItem() {
        this(0, null, null, null);
    }

    public BrowseRecordAdapterItem(int i, BrowseItem browseItem, User user, BrowseRecordTopFloatHolder.Params params) {
        this.type = i;
        this.mBrowseItem = browseItem;
        this.mRecommendUser = user;
        this.guaranteedCountParam = params;
    }
}
