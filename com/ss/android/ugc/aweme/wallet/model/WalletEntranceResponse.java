package com.ss.android.ugc.aweme.wallet.model;

import X.C0DXY;
import X.C0DXZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes53.dex */
public class WalletEntranceResponse extends BaseResponse {

    @SerializedName("banner")
    public C0DXY banner;

    @SerializedName("can_enter_banner")
    public boolean canEnterBanner;

    @SerializedName("cells")
    public List<Object> cells;

    @SerializedName("my_wallet")
    public C0DXZ myWallet;

    @SerializedName("show_banner")
    public boolean showBanner;

    public C0DXY getBanner() {
        return this.banner;
    }

    public List<Object> getCells() {
        return this.cells;
    }

    public C0DXZ getMyWallet() {
        return this.myWallet;
    }

    public boolean isCanEnterBanner() {
        return this.canEnterBanner;
    }

    public boolean isShowBanner() {
        return this.showBanner;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WalletEntranceResponse{showBanner=");
        sb.append(this.showBanner);
        sb.append(", canEnterBanner=");
        sb.append(this.canEnterBanner);
        sb.append(", banner=");
        sb.append(this.banner);
        sb.append(", myWallet=");
        sb.append(this.myWallet);
        sb.append(", cells=");
        sb.append(this.cells);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBanner(C0DXY c0dxy) {
        this.banner = c0dxy;
    }

    public void setCanEnterBanner(boolean z) {
        this.canEnterBanner = z;
    }

    public void setCells(List<Object> list) {
        this.cells = list;
    }

    public void setMyWallet(C0DXZ c0dxz) {
        this.myWallet = c0dxz;
    }

    public void setShowBanner(boolean z) {
        this.showBanner = z;
    }
}
