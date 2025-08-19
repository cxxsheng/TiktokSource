package com.ixigua.videomanage.entity;

/* loaded from: classes48.dex */
public final class InspireEarningItem extends CreateVideoItem {
    public int earningText;
    public boolean mIsInspireAuthor;

    public final int getEarningText() {
        return this.earningText;
    }

    public final boolean getMIsInspireAuthor() {
        return this.mIsInspireAuthor;
    }

    @Override // com.ixigua.videomanage.entity.CreateVideoItem, X.InterfaceC851620XMf
    public /* bridge */ /* synthetic */ Integer getDataType() {
        return getDataType();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ixigua.videomanage.entity.CreateVideoItem, X.InterfaceC851620XMf
    public Integer getDataType() {
        return Integer.valueOf(this.mCellType);
    }

    public InspireEarningItem() {
        this.mIsInspireAuthor = true;
        this.mCellType = 6;
    }

    public final void updateData(int i, boolean z) {
        this.earningText = i;
        this.mIsInspireAuthor = z;
    }

    public InspireEarningItem(int i, boolean z) {
        this.mCellType = 6;
        this.earningText = i;
        this.mIsInspireAuthor = z;
    }
}
