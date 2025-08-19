package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin;

import X.C0UVY;
import X.C781360UeB;
import X.C781370UeC;
import X.InterfaceC983030bZy;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_tab_pin_top_config")
/* loaded from: classes13.dex */
public final class NearbyTabPinTopConfig {

    @Group(isDefault = true)
    public static final C0UVY LIZ = new C0UVY(0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new ArrayList());

    /* loaded from: classes17.dex */
    public static final class CouponInfo {

        @SerializedName("amount")
        public final Integer amount;

        @SerializedName("bar_amount")
        public final Integer barAmount;

        @SerializedName("coupon_desc")
        public final String couponDesc;

        @SerializedName("coupon_id")
        public final String couponId;

        @SerializedName("coupon_type")
        public final String couponType;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String tittle;

        @SerializedName("trans_coupon_data")
        public final String transCouponData;

        public final CouponInfo copy(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2) {
            return new CouponInfo(num, str, str2, str3, str4, str5, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CouponInfo)) {
                return false;
            }
            CouponInfo couponInfo = (CouponInfo) obj;
            return Intrinsics.areEqual(this.amount, couponInfo.amount) && Intrinsics.areEqual(this.couponDesc, couponInfo.couponDesc) && Intrinsics.areEqual(this.transCouponData, couponInfo.transCouponData) && Intrinsics.areEqual(this.tittle, couponInfo.tittle) && Intrinsics.areEqual(this.couponId, couponInfo.couponId) && Intrinsics.areEqual(this.couponType, couponInfo.couponType) && Intrinsics.areEqual(this.barAmount, couponInfo.barAmount);
        }

        public int hashCode() {
            Integer num = this.amount;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.couponDesc;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.transCouponData;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.tittle;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.couponId;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.couponType;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Integer num2 = this.barAmount;
            return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CouponInfo(amount=");
            sb.append(this.amount);
            sb.append(", couponDesc=");
            sb.append(this.couponDesc);
            sb.append(", transCouponData=");
            sb.append(this.transCouponData);
            sb.append(", tittle=");
            sb.append(this.tittle);
            sb.append(", couponId=");
            sb.append(this.couponId);
            sb.append(", couponType=");
            sb.append(this.couponType);
            sb.append(", barAmount=");
            sb.append(this.barAmount);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getAmount() {
            return this.amount;
        }

        public final Integer getBarAmount() {
            return this.barAmount;
        }

        public final String getCouponDesc() {
            return this.couponDesc;
        }

        public final String getCouponId() {
            return this.couponId;
        }

        public final String getCouponType() {
            return this.couponType;
        }

        public final String getTittle() {
            return this.tittle;
        }

        public final String getTransCouponData() {
            return this.transCouponData;
        }

        public CouponInfo() {
            this(null, null, null, null, null, null, null);
        }

        public CouponInfo(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2) {
            this.amount = num;
            this.couponDesc = str;
            this.transCouponData = str2;
            this.tittle = str3;
            this.couponId = str4;
            this.couponType = str5;
            this.barAmount = num2;
        }
    }

    /* loaded from: classes17.dex */
    public static final class PinTopCouponInfo implements InterfaceC983030bZy {

        @SerializedName("action_text")
        public final String actionText;
        public String actionType;

        @SerializedName("close_action_text")
        public final String closeActionText;

        @SerializedName("coupon_info")
        public final CouponInfo couponInfo;

        @SerializedName("highlight_text")
        public final String highLightText;

        @SerializedName("component_id")
        public final String id;

        @SerializedName("image_url")
        public final UrlModel imageUrl;

        @SerializedName("pintop_text")
        public final String pinTopText;

        @SerializedName("show_time")
        public final Integer showTime;
        public TopGuideType type;

        public final PinTopCouponInfo copy(UrlModel urlModel, String str, String str2, CouponInfo couponInfo, String str3, Integer num, String str4, String str5) {
            return new PinTopCouponInfo(urlModel, str, str2, couponInfo, str3, num, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PinTopCouponInfo)) {
                return false;
            }
            PinTopCouponInfo pinTopCouponInfo = (PinTopCouponInfo) obj;
            return Intrinsics.areEqual(this.imageUrl, pinTopCouponInfo.imageUrl) && Intrinsics.areEqual(this.pinTopText, pinTopCouponInfo.pinTopText) && Intrinsics.areEqual(this.highLightText, pinTopCouponInfo.highLightText) && Intrinsics.areEqual(this.couponInfo, pinTopCouponInfo.couponInfo) && Intrinsics.areEqual(this.actionText, pinTopCouponInfo.actionText) && Intrinsics.areEqual(this.showTime, pinTopCouponInfo.showTime) && Intrinsics.areEqual(this.id, pinTopCouponInfo.id) && Intrinsics.areEqual(this.closeActionText, pinTopCouponInfo.closeActionText);
        }

        @Override // X.InterfaceC983030bZy
        public int getPriority() {
            return 5;
        }

        @Override // X.InterfaceC983030bZy
        public String getScene() {
            return "pintop_dialog";
        }

        public int hashCode() {
            UrlModel urlModel = this.imageUrl;
            int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
            String str = this.pinTopText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.highLightText;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            CouponInfo couponInfo = this.couponInfo;
            int iHashCode4 = (iHashCode3 + (couponInfo == null ? 0 : couponInfo.hashCode())) * 31;
            String str3 = this.actionText;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.showTime;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            String str4 = this.id;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.closeActionText;
            return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PinTopCouponInfo(imageUrl=");
            sb.append(this.imageUrl);
            sb.append(", pinTopText=");
            sb.append(this.pinTopText);
            sb.append(", highLightText=");
            sb.append(this.highLightText);
            sb.append(", couponInfo=");
            sb.append(this.couponInfo);
            sb.append(", actionText=");
            sb.append(this.actionText);
            sb.append(", showTime=");
            sb.append(this.showTime);
            sb.append(", id=");
            sb.append(this.id);
            sb.append(", closeActionText=");
            sb.append(this.closeActionText);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getActionText() {
            return this.actionText;
        }

        public final String getActionType() {
            return this.actionType;
        }

        public final String getCloseActionText() {
            return this.closeActionText;
        }

        public final CouponInfo getCouponInfo() {
            return this.couponInfo;
        }

        @Override // X.InterfaceC983030bZy
        public TopGuideType getGuideType() {
            return this.type;
        }

        public final String getHighLightText() {
            return this.highLightText;
        }

        public final String getId() {
            return this.id;
        }

        public final UrlModel getImageUrl() {
            return this.imageUrl;
        }

        public final String getPinTopText() {
            return this.pinTopText;
        }

        public final Integer getShowTime() {
            return this.showTime;
        }

        public final TopGuideType getType() {
            return this.type;
        }

        @Override // X.InterfaceC983030bZy
        public String getComponentId() {
            String str = this.id;
            if (str == null) {
                return "";
            }
            return str;
        }

        @Override // X.InterfaceC983030bZy
        public String getText() {
            String str = this.pinTopText;
            if (str == null) {
                return "";
            }
            return str;
        }

        public PinTopCouponInfo() {
            this(null, null, null, null, null, null, null, null);
        }

        public final void setActionType(String str) {
            this.actionType = str;
        }

        public final void setType(TopGuideType topGuideType) {
            this.type = topGuideType;
        }

        public PinTopCouponInfo(UrlModel urlModel, String str, String str2, CouponInfo couponInfo, String str3, Integer num, String str4, String str5) {
            this.imageUrl = urlModel;
            this.pinTopText = str;
            this.highLightText = str2;
            this.couponInfo = couponInfo;
            this.actionText = str3;
            this.showTime = num;
            this.id = str4;
            this.closeActionText = str5;
        }
    }

    public static C0UVY LIZ() {
        return (C0UVY) ABManager.getInstance().getValueSafely(true, "nearby_tab_pin_top_config", 31744, C0UVY.class, LIZ);
    }

    public static C781360UeB LIZJ(int i) {
        List<C781360UeB> listLIZIZ;
        C0UVY c0uvyLIZ = LIZ();
        Object obj = null;
        if (c0uvyLIZ == null || (listLIZIZ = c0uvyLIZ.LIZIZ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C781360UeB c781360UeB = (C781360UeB) next;
            if (Intrinsics.areEqual(c781360UeB.getScene(), "enter_nearby") && c781360UeB.LIZIZ() == i) {
                obj = next;
                break;
            }
        }
        return (C781360UeB) obj;
    }

    public static C781370UeC LIZIZ(int i, String scene) {
        List<C781370UeC> listLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0UVY c0uvyLIZ = LIZ();
        Object obj = null;
        if (c0uvyLIZ == null || (listLIZ = c0uvyLIZ.LIZ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C781370UeC c781370UeC = (C781370UeC) next;
            if (Intrinsics.areEqual(c781370UeC.getScene(), scene) && c781370UeC.LIZIZ() == i) {
                obj = next;
                break;
            }
        }
        return (C781370UeC) obj;
    }
}
