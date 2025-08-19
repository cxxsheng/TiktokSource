package com.bytedance.android.shopping.anchorv4.voavhs.detailhead;

import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DetailSkuPropertiesFragmentParams implements Serializable {
    public final int tabPosition;
    public final AnchorV4VM viewModel;
    public final AnchorV4DetailSkuVO vo;

    public final DetailSkuPropertiesFragmentParams copy(int i, AnchorV4DetailSkuVO anchorV4DetailSkuVO, AnchorV4VM anchorV4VM) {
        return new DetailSkuPropertiesFragmentParams(i, anchorV4DetailSkuVO, anchorV4VM);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailSkuPropertiesFragmentParams)) {
            return false;
        }
        DetailSkuPropertiesFragmentParams detailSkuPropertiesFragmentParams = (DetailSkuPropertiesFragmentParams) obj;
        return this.tabPosition == detailSkuPropertiesFragmentParams.tabPosition && Intrinsics.areEqual(this.vo, detailSkuPropertiesFragmentParams.vo) && Intrinsics.areEqual(this.viewModel, detailSkuPropertiesFragmentParams.viewModel);
    }

    public int hashCode() {
        int i = this.tabPosition * 31;
        AnchorV4DetailSkuVO anchorV4DetailSkuVO = this.vo;
        int iHashCode = (i + (anchorV4DetailSkuVO == null ? 0 : anchorV4DetailSkuVO.hashCode())) * 31;
        AnchorV4VM anchorV4VM = this.viewModel;
        return iHashCode + (anchorV4VM != null ? anchorV4VM.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailSkuPropertiesFragmentParams(tabPosition=");
        sb.append(this.tabPosition);
        sb.append(", vo=");
        sb.append(this.vo);
        sb.append(", viewModel=");
        sb.append(this.viewModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getTabPosition() {
        return this.tabPosition;
    }

    public final AnchorV4VM getViewModel() {
        return this.viewModel;
    }

    public final AnchorV4DetailSkuVO getVo() {
        return this.vo;
    }

    public DetailSkuPropertiesFragmentParams() {
        this(0, null, null);
    }

    public DetailSkuPropertiesFragmentParams(int i, AnchorV4DetailSkuVO anchorV4DetailSkuVO, AnchorV4VM anchorV4VM) {
        this.tabPosition = i;
        this.vo = anchorV4DetailSkuVO;
        this.viewModel = anchorV4VM;
    }
}
