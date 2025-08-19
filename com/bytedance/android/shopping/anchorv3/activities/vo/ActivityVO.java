package com.bytedance.android.shopping.anchorv3.activities.vo;

import X.AbstractC339490DCm;
import X.C02YH;
import X.C341500DKf;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.CommonGirdleStruct;
import com.bytedance.android.ec.model.response.anchorv3.GroupInfo;
import com.bytedance.android.ec.model.response.anchorv3.MFPromotionEvent;
import com.bytedance.android.ec.model.response.anchorv3.PromotionIPActivity;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSubsidizedActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ActivityVO {
    public static final C341500DKf Companion = new Object() { // from class: X.0DKf
    };
    public String activityName;
    public final String activityText;
    public int activityType;
    public AbstractC339490DCm auctionState;
    public final String buttonPrefix;
    public boolean canShowActivityBarStyle;
    public final CommonGirdleStruct commonGirdleStruct;
    public long curTime;
    public final PromotionDepositPresaleActivity depositPresaleActivity;
    public final Long depositPrice;
    public PromotionDiscountPrice discountPrice;
    public final long endTime;
    public final PromotionDiscountPrice groupDiscountPrice;
    public GroupInfo groupInfo;
    public final PromotionIPActivity ipActivityInfo;
    public boolean isAppoint;
    public boolean isOnActivity;
    public Long marketPrice;
    public Long maxPrice;
    public MFPromotionEvent mfPromotionEvent;
    public Long minPrice;
    public boolean needShowActivityBarStyle;
    public Long originMaxPrice;
    public Long originMinPrice;
    public int sales;
    public final long serverTime;
    public final long startTime;
    public final int stickSales;
    public final PromotionSubsidizedActivity subsidizedActivity;
    public final String title;

    public final ActivityVO copy(String str, long j, long j2, long j3, Long l, Long l2, PromotionDiscountPrice discountPrice, String str2, boolean z, int i, String str3, int i2, boolean z2, Long l3, Long l4, Long l5, GroupInfo groupInfo, PromotionDiscountPrice groupDiscountPrice, PromotionIPActivity promotionIPActivity, Long l6, int i3, MFPromotionEvent mFPromotionEvent, AbstractC339490DCm abstractC339490DCm, PromotionSubsidizedActivity promotionSubsidizedActivity, CommonGirdleStruct commonGirdleStruct, PromotionDepositPresaleActivity promotionDepositPresaleActivity) {
        Intrinsics.checkNotNullParameter(discountPrice, "discountPrice");
        Intrinsics.checkNotNullParameter(groupDiscountPrice, "groupDiscountPrice");
        return new ActivityVO(str, j, j2, j3, l, l2, discountPrice, str2, z, i, str3, i2, z2, l3, l4, l5, groupInfo, groupDiscountPrice, promotionIPActivity, l6, i3, mFPromotionEvent, abstractC339490DCm, promotionSubsidizedActivity, commonGirdleStruct, promotionDepositPresaleActivity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityVO)) {
            return false;
        }
        ActivityVO activityVO = (ActivityVO) obj;
        return Intrinsics.areEqual(this.title, activityVO.title) && this.startTime == activityVO.startTime && this.endTime == activityVO.endTime && this.serverTime == activityVO.serverTime && Intrinsics.areEqual(this.minPrice, activityVO.minPrice) && Intrinsics.areEqual(this.maxPrice, activityVO.maxPrice) && Intrinsics.areEqual(this.discountPrice, activityVO.discountPrice) && Intrinsics.areEqual(this.activityText, activityVO.activityText) && this.isAppoint == activityVO.isAppoint && this.sales == activityVO.sales && Intrinsics.areEqual(this.buttonPrefix, activityVO.buttonPrefix) && this.activityType == activityVO.activityType && this.isOnActivity == activityVO.isOnActivity && Intrinsics.areEqual(this.marketPrice, activityVO.marketPrice) && Intrinsics.areEqual(this.originMaxPrice, activityVO.originMaxPrice) && Intrinsics.areEqual(this.originMinPrice, activityVO.originMinPrice) && Intrinsics.areEqual(this.groupInfo, activityVO.groupInfo) && Intrinsics.areEqual(this.groupDiscountPrice, activityVO.groupDiscountPrice) && Intrinsics.areEqual(this.ipActivityInfo, activityVO.ipActivityInfo) && Intrinsics.areEqual(this.depositPrice, activityVO.depositPrice) && this.stickSales == activityVO.stickSales && Intrinsics.areEqual(this.mfPromotionEvent, activityVO.mfPromotionEvent) && Intrinsics.areEqual(this.auctionState, activityVO.auctionState) && Intrinsics.areEqual(this.subsidizedActivity, activityVO.subsidizedActivity) && Intrinsics.areEqual(this.commonGirdleStruct, activityVO.commonGirdleStruct) && Intrinsics.areEqual(this.depositPresaleActivity, activityVO.depositPresaleActivity);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.startTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.endTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.serverTime;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Long l = this.minPrice;
        int iHashCode2 = (i3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.maxPrice;
        int iHashCode3 = (((iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31) + this.discountPrice.hashCode()) * 31;
        String str2 = this.activityText;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isAppoint ? 1231 : 1237)) * 31) + this.sales) * 31;
        String str3 = this.buttonPrefix;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.activityType) * 31) + (this.isOnActivity ? 1231 : 1237)) * 31;
        Long l3 = this.marketPrice;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.originMaxPrice;
        int iHashCode7 = (iHashCode6 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.originMinPrice;
        int iHashCode8 = (iHashCode7 + (l5 == null ? 0 : l5.hashCode())) * 31;
        GroupInfo groupInfo = this.groupInfo;
        int iHashCode9 = (((iHashCode8 + (groupInfo == null ? 0 : groupInfo.hashCode())) * 31) + this.groupDiscountPrice.hashCode()) * 31;
        PromotionIPActivity promotionIPActivity = this.ipActivityInfo;
        int iHashCode10 = (iHashCode9 + (promotionIPActivity == null ? 0 : promotionIPActivity.hashCode())) * 31;
        Long l6 = this.depositPrice;
        int iHashCode11 = (((iHashCode10 + (l6 == null ? 0 : l6.hashCode())) * 31) + this.stickSales) * 31;
        MFPromotionEvent mFPromotionEvent = this.mfPromotionEvent;
        int iHashCode12 = (iHashCode11 + (mFPromotionEvent == null ? 0 : mFPromotionEvent.hashCode())) * 31;
        AbstractC339490DCm abstractC339490DCm = this.auctionState;
        int iHashCode13 = (iHashCode12 + (abstractC339490DCm == null ? 0 : abstractC339490DCm.hashCode())) * 31;
        PromotionSubsidizedActivity promotionSubsidizedActivity = this.subsidizedActivity;
        int iHashCode14 = (iHashCode13 + (promotionSubsidizedActivity == null ? 0 : promotionSubsidizedActivity.hashCode())) * 31;
        CommonGirdleStruct commonGirdleStruct = this.commonGirdleStruct;
        int iHashCode15 = (iHashCode14 + (commonGirdleStruct == null ? 0 : commonGirdleStruct.hashCode())) * 31;
        PromotionDepositPresaleActivity promotionDepositPresaleActivity = this.depositPresaleActivity;
        return iHashCode15 + (promotionDepositPresaleActivity != null ? promotionDepositPresaleActivity.hashCode() : 0);
    }

    public String toString() {
        return "ActivityVO(title=" + this.title + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", serverTime=" + this.serverTime + ", minPrice=" + this.minPrice + ", maxPrice=" + this.maxPrice + ", discountPrice=" + this.discountPrice + ", activityText=" + this.activityText + ", isAppoint=" + this.isAppoint + ", sales=" + this.sales + ", buttonPrefix=" + this.buttonPrefix + ", activityType=" + this.activityType + ", isOnActivity=" + this.isOnActivity + ", marketPrice=" + this.marketPrice + ", originMaxPrice=" + this.originMaxPrice + ", originMinPrice=" + this.originMinPrice + ", groupInfo=" + this.groupInfo + ", groupDiscountPrice=" + this.groupDiscountPrice + ", ipActivityInfo=" + this.ipActivityInfo + ", depositPrice=" + this.depositPrice + ", stickSales=" + this.stickSales + ", mfPromotionEvent=" + this.mfPromotionEvent + ", auctionState=" + this.auctionState + ", subsidizedActivity=" + this.subsidizedActivity + ", commonGirdleStruct=" + this.commonGirdleStruct + ", depositPresaleActivity=" + this.depositPresaleActivity + ')';
    }

    public final String getActivityText() {
        return this.activityText;
    }

    public final int getActivityType() {
        return this.activityType;
    }

    public final AbstractC339490DCm getAuctionState() {
        return this.auctionState;
    }

    public final String getButtonPrefix() {
        return this.buttonPrefix;
    }

    public final CommonGirdleStruct getCommonGirdleStruct() {
        return this.commonGirdleStruct;
    }

    public final PromotionDepositPresaleActivity getDepositPresaleActivity() {
        return this.depositPresaleActivity;
    }

    public final Long getDepositPrice() {
        return this.depositPrice;
    }

    public final PromotionDiscountPrice getDiscountPrice() {
        return this.discountPrice;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final PromotionDiscountPrice getGroupDiscountPrice() {
        return this.groupDiscountPrice;
    }

    public final GroupInfo getGroupInfo() {
        return this.groupInfo;
    }

    public final PromotionIPActivity getIpActivityInfo() {
        return this.ipActivityInfo;
    }

    public final Long getMarketPrice() {
        return this.marketPrice;
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final MFPromotionEvent getMfPromotionEvent() {
        return this.mfPromotionEvent;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final boolean getNeedShowActivityBarStyle() {
        return this.needShowActivityBarStyle;
    }

    public final Long getOriginMaxPrice() {
        return this.originMaxPrice;
    }

    public final Long getOriginMinPrice() {
        return this.originMinPrice;
    }

    public final int getSales() {
        return this.sales;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getStickSales() {
        return this.stickSales;
    }

    public final PromotionSubsidizedActivity getSubsidizedActivity() {
        return this.subsidizedActivity;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isAppoint() {
        return this.isAppoint;
    }

    public final boolean isOnActivity() {
        return this.isOnActivity;
    }

    public final long getCurTime() {
        return System.currentTimeMillis() / 1000;
    }

    public final boolean isDepositActivity() {
        int i = this.activityType;
        if (i != 8 && i != 13) {
            return false;
        }
        return true;
    }

    public final boolean isPreSeckillActivity() {
        if (this.activityType == 1 && !this.isOnActivity && this.ipActivityInfo == null) {
            return true;
        }
        return false;
    }

    public final boolean isSubsidizedActivity() {
        if (this.activityType == 12) {
            return true;
        }
        return false;
    }

    public final boolean getCanShowActivityBarStyle() {
        int i = this.activityType;
        if (i == 1) {
            if (this.isOnActivity || this.ipActivityInfo != null) {
                return true;
            }
        } else {
            if (i == 2 || i == 3) {
                return true;
            }
            if (i == 6) {
                if (this.isOnActivity) {
                    return true;
                }
            } else if (i == 7) {
                if (this.isOnActivity) {
                    return true;
                }
            } else if (i == 12 || i == 14) {
                return true;
            }
        }
        return false;
    }

    public ActivityVO() {
        this("", 0L, 0L, 0L, null, null, new PromotionDiscountPrice(null, null, "", ""), null, false, 0, null, 0, false, null, null, null, null, new PromotionDiscountPrice(null, null, "", ""), null, null, 0, null, null, null, null, null);
    }

    public final String getActivityName() {
        Long lValueOf;
        int i = this.activityType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 6) {
                        if (i != 8) {
                            if (i != 14) {
                                return "";
                            }
                            CommonGirdleStruct commonGirdleStruct = this.commonGirdleStruct;
                            if (commonGirdleStruct != null && (lValueOf = Long.valueOf(commonGirdleStruct.getType())) != null) {
                                if (lValueOf.longValue() == 150) {
                                    return "new_gift";
                                }
                                if (lValueOf.longValue() == 160) {
                                    return "reduce";
                                }
                                return "common_girdle";
                            }
                            return "common_girdle";
                        }
                        return "deposit_presale";
                    }
                    return "group";
                }
                return "appointment";
            }
            return "preseale";
        }
        if (this.isOnActivity) {
            return "seckill";
        }
        return "seckill_appointment";
    }

    public final void checkOnActivity$ec_core_release() {
        boolean z = true;
        switch (this.activityType) {
            case 1:
                long curTime = getCurTime();
                long j = this.endTime;
                if (curTime >= j) {
                    this.activityType = 0;
                    this.isOnActivity = false;
                    break;
                } else {
                    long j2 = this.startTime;
                    long curTime2 = getCurTime();
                    if (j2 <= curTime2 && curTime2 <= j) {
                        this.isOnActivity = true;
                        break;
                    } else {
                        this.isOnActivity = false;
                        break;
                    }
                }
            case 2:
                if (getCurTime() >= this.endTime) {
                    this.activityType = 4;
                    this.isOnActivity = false;
                    break;
                } else {
                    this.isOnActivity = true;
                    break;
                }
            case 3:
            case 9:
            case 13:
            default:
                if (getCurTime() >= this.endTime) {
                    this.activityType = 0;
                    this.isOnActivity = false;
                    break;
                } else {
                    this.isOnActivity = true;
                    break;
                }
            case 4:
            case 5:
                if (getCurTime() >= this.endTime) {
                    z = false;
                }
                this.isOnActivity = z;
                break;
            case 6:
                long curTime3 = getCurTime();
                long j3 = this.endTime;
                if (curTime3 >= j3) {
                    this.activityType = 0;
                    this.isOnActivity = false;
                    break;
                } else {
                    long j4 = this.startTime;
                    long curTime4 = getCurTime();
                    if (j4 <= curTime4 && curTime4 <= j3) {
                        this.isOnActivity = true;
                        break;
                    } else {
                        this.isOnActivity = false;
                        break;
                    }
                }
                break;
            case 7:
                if (getCurTime() >= this.endTime) {
                    this.activityType = 4;
                    this.isOnActivity = false;
                    break;
                } else {
                    this.isOnActivity = true;
                    break;
                }
            case 8:
                if (C02YH.LIZ() == 1) {
                    long j5 = this.serverTime;
                    long j6 = this.endTime;
                    if (j5 >= j6) {
                        this.activityType = 9;
                        this.isOnActivity = false;
                        break;
                    } else if (this.startTime <= j5 && j5 <= j6) {
                        this.isOnActivity = true;
                        break;
                    } else {
                        this.activityType = 13;
                        this.isOnActivity = false;
                        break;
                    }
                } else {
                    long curTime5 = getCurTime();
                    long j7 = this.endTime;
                    if (curTime5 >= j7) {
                        this.activityType = 9;
                        this.isOnActivity = false;
                        break;
                    } else {
                        long j8 = this.startTime;
                        long curTime6 = getCurTime();
                        if (j8 <= curTime6 && curTime6 <= j7) {
                            this.isOnActivity = true;
                            break;
                        } else {
                            this.activityType = 13;
                            this.isOnActivity = false;
                            break;
                        }
                    }
                }
                break;
            case 10:
            case 12:
            case 14:
                break;
            case 11:
                this.isOnActivity = false;
                break;
        }
    }

    public final void setActivityType(int i) {
        this.activityType = i;
    }

    public final void setAppoint(boolean z) {
        this.isAppoint = z;
    }

    public final void setAuctionState(AbstractC339490DCm abstractC339490DCm) {
        this.auctionState = abstractC339490DCm;
    }

    public final void setCanShowActivityBarStyle(boolean z) {
        this.canShowActivityBarStyle = z;
    }

    public final void setCurTime(long j) {
        this.curTime = j;
    }

    public final void setGroupInfo(GroupInfo groupInfo) {
        this.groupInfo = groupInfo;
    }

    public final void setMarketPrice(Long l) {
        this.marketPrice = l;
    }

    public final void setMaxPrice(Long l) {
        this.maxPrice = l;
    }

    public final void setMfPromotionEvent(MFPromotionEvent mFPromotionEvent) {
        this.mfPromotionEvent = mFPromotionEvent;
    }

    public final void setMinPrice(Long l) {
        this.minPrice = l;
    }

    public final void setNeedShowActivityBarStyle(boolean z) {
        this.needShowActivityBarStyle = z;
    }

    public final void setOnActivity(boolean z) {
        this.isOnActivity = z;
    }

    public final void setOriginMaxPrice(Long l) {
        this.originMaxPrice = l;
    }

    public final void setOriginMinPrice(Long l) {
        this.originMinPrice = l;
    }

    public final void setSales(int i) {
        this.sales = i;
    }

    public final void setActivityName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.activityName = str;
    }

    public final void setDiscountPrice(PromotionDiscountPrice promotionDiscountPrice) {
        Intrinsics.checkNotNullParameter(promotionDiscountPrice, "<set-?>");
        this.discountPrice = promotionDiscountPrice;
    }

    public ActivityVO(String str, long j, long j2, long j3, Long l, Long l2, PromotionDiscountPrice discountPrice, String str2, boolean z, int i, String str3, int i2, boolean z2, Long l3, Long l4, Long l5, GroupInfo groupInfo, PromotionDiscountPrice groupDiscountPrice, PromotionIPActivity promotionIPActivity, Long l6, int i3, MFPromotionEvent mFPromotionEvent, AbstractC339490DCm abstractC339490DCm, PromotionSubsidizedActivity promotionSubsidizedActivity, CommonGirdleStruct commonGirdleStruct, PromotionDepositPresaleActivity promotionDepositPresaleActivity) {
        Intrinsics.checkNotNullParameter(discountPrice, "discountPrice");
        Intrinsics.checkNotNullParameter(groupDiscountPrice, "groupDiscountPrice");
        this.title = str;
        this.startTime = j;
        this.endTime = j2;
        this.serverTime = j3;
        this.minPrice = l;
        this.maxPrice = l2;
        this.discountPrice = discountPrice;
        this.activityText = str2;
        this.isAppoint = z;
        this.sales = i;
        this.buttonPrefix = str3;
        this.activityType = i2;
        this.isOnActivity = z2;
        this.marketPrice = l3;
        this.originMaxPrice = l4;
        this.originMinPrice = l5;
        this.groupInfo = groupInfo;
        this.groupDiscountPrice = groupDiscountPrice;
        this.ipActivityInfo = promotionIPActivity;
        this.depositPrice = l6;
        this.stickSales = i3;
        this.mfPromotionEvent = mFPromotionEvent;
        this.auctionState = abstractC339490DCm;
        this.subsidizedActivity = promotionSubsidizedActivity;
        this.commonGirdleStruct = commonGirdleStruct;
        this.depositPresaleActivity = promotionDepositPresaleActivity;
        this.activityName = "";
        this.needShowActivityBarStyle = true;
    }
}
