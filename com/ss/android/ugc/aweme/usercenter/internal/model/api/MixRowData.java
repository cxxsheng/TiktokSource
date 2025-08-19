package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2IdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarConfidenceIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.MateIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MixRowData implements Serializable {

    @SerializedName("user_v2")
    public BasicUserV2IdlModel basicUserV2;

    @SerializedName("block")
    public PrivacyIdlModel block;

    @SerializedName("familiar_confidence")
    public FamiliarConfidenceIdlModel familiarConfidence;

    @SerializedName("mate")
    public MateIdlModel mate;

    @SerializedName("not_other_show")
    public PrivacyIdlModel notOtherShow;

    @SerializedName("not_show")
    public PrivacyIdlModel notShow;

    @SerializedName("reverse_block")
    public PrivacyIdlModel reverseBlock;

    @SerializedName("reverse_not_other_show")
    public PrivacyIdlModel reverseNotOtherShow;

    @SerializedName("row_op")
    public int rowOp;

    public final MixRowData copy(int i, PrivacyIdlModel privacyIdlModel, PrivacyIdlModel privacyIdlModel2, PrivacyIdlModel privacyIdlModel3, PrivacyIdlModel privacyIdlModel4, PrivacyIdlModel privacyIdlModel5) {
        return new MixRowData(i, privacyIdlModel, privacyIdlModel2, privacyIdlModel3, privacyIdlModel4, privacyIdlModel5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MixRowData)) {
            return false;
        }
        MixRowData mixRowData = (MixRowData) obj;
        return this.rowOp == mixRowData.rowOp && Intrinsics.areEqual(this.block, mixRowData.block) && Intrinsics.areEqual(this.reverseBlock, mixRowData.reverseBlock) && Intrinsics.areEqual(this.notShow, mixRowData.notShow) && Intrinsics.areEqual(this.notOtherShow, mixRowData.notOtherShow) && Intrinsics.areEqual(this.reverseNotOtherShow, mixRowData.reverseNotOtherShow);
    }

    public int hashCode() {
        int i = this.rowOp * 31;
        PrivacyIdlModel privacyIdlModel = this.block;
        int iHashCode = (i + (privacyIdlModel == null ? 0 : privacyIdlModel.hashCode())) * 31;
        PrivacyIdlModel privacyIdlModel2 = this.reverseBlock;
        int iHashCode2 = (iHashCode + (privacyIdlModel2 == null ? 0 : privacyIdlModel2.hashCode())) * 31;
        PrivacyIdlModel privacyIdlModel3 = this.notShow;
        int iHashCode3 = (iHashCode2 + (privacyIdlModel3 == null ? 0 : privacyIdlModel3.hashCode())) * 31;
        PrivacyIdlModel privacyIdlModel4 = this.notOtherShow;
        int iHashCode4 = (iHashCode3 + (privacyIdlModel4 == null ? 0 : privacyIdlModel4.hashCode())) * 31;
        PrivacyIdlModel privacyIdlModel5 = this.reverseNotOtherShow;
        return iHashCode4 + (privacyIdlModel5 != null ? privacyIdlModel5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixRowData(rowOp=");
        sb.append(this.rowOp);
        sb.append(", block=");
        sb.append(this.block);
        sb.append(", reverseBlock=");
        sb.append(this.reverseBlock);
        sb.append(", notShow=");
        sb.append(this.notShow);
        sb.append(", notOtherShow=");
        sb.append(this.notOtherShow);
        sb.append(", reverseNotOtherShow=");
        sb.append(this.reverseNotOtherShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BasicUserV2IdlModel getBasicUserV2() {
        return this.basicUserV2;
    }

    public final PrivacyIdlModel getBlock() {
        return this.block;
    }

    public final FamiliarConfidenceIdlModel getFamiliarConfidence() {
        return this.familiarConfidence;
    }

    public final MateIdlModel getMate() {
        return this.mate;
    }

    public final PrivacyIdlModel getNotOtherShow() {
        return this.notOtherShow;
    }

    public final PrivacyIdlModel getNotShow() {
        return this.notShow;
    }

    public final PrivacyIdlModel getReverseBlock() {
        return this.reverseBlock;
    }

    public final PrivacyIdlModel getReverseNotOtherShow() {
        return this.reverseNotOtherShow;
    }

    public final int getRowOp() {
        return this.rowOp;
    }

    public MixRowData() {
        this(0, null, null, null, null, null);
    }

    public final void setBasicUserV2(BasicUserV2IdlModel basicUserV2IdlModel) {
        this.basicUserV2 = basicUserV2IdlModel;
    }

    public final void setBlock(PrivacyIdlModel privacyIdlModel) {
        this.block = privacyIdlModel;
    }

    public final void setFamiliarConfidence(FamiliarConfidenceIdlModel familiarConfidenceIdlModel) {
        this.familiarConfidence = familiarConfidenceIdlModel;
    }

    public final void setMate(MateIdlModel mateIdlModel) {
        this.mate = mateIdlModel;
    }

    public final void setNotOtherShow(PrivacyIdlModel privacyIdlModel) {
        this.notOtherShow = privacyIdlModel;
    }

    public final void setNotShow(PrivacyIdlModel privacyIdlModel) {
        this.notShow = privacyIdlModel;
    }

    public final void setReverseBlock(PrivacyIdlModel privacyIdlModel) {
        this.reverseBlock = privacyIdlModel;
    }

    public final void setReverseNotOtherShow(PrivacyIdlModel privacyIdlModel) {
        this.reverseNotOtherShow = privacyIdlModel;
    }

    public final void setRowOp(int i) {
        this.rowOp = i;
    }

    public MixRowData(int i, PrivacyIdlModel privacyIdlModel, PrivacyIdlModel privacyIdlModel2, PrivacyIdlModel privacyIdlModel3, PrivacyIdlModel privacyIdlModel4, PrivacyIdlModel privacyIdlModel5) {
        this.rowOp = i;
        this.block = privacyIdlModel;
        this.reverseBlock = privacyIdlModel2;
        this.notShow = privacyIdlModel3;
        this.notOtherShow = privacyIdlModel4;
        this.reverseNotOtherShow = privacyIdlModel5;
    }
}
