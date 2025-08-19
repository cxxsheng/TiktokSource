package com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder;

import X.C1754270vdu;
import X.C555440Ljf;
import X.C577110MdW;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedEnvelopeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ProductDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowV3Content;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OwnerMsgShareCommonViewHolder extends OwnerMsgBaseViewHolder {
    public static final /* synthetic */ int i = 0;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    public final TextView getTitleTv() {
        return (TextView) this.h.getValue();
    }

    public final RemoteImageView k2() {
        return (RemoteImageView) this.g.getValue();
    }

    public final void j2(String str) {
        getTitleTv().setText(str);
        k2().setActualImageResource(R.drawable.im_owner_msg_link_icon);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OwnerMsgShareCommonViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 590));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 589));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 591));
        k2().getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(UIUtils.dip2Px(this.itemView.getContext(), 6.0f)));
    }

    @Override // com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBaseViewHolder
    public final void h2(Message msg) {
        int i2;
        BaseContent baseContent;
        ShareGoodContent shareGoodContent;
        ShareGoodWindowContent shareGoodWindowContent;
        ShareGoodWindowV3Content shareGoodWindowV3Content;
        GroupInviteContent groupInviteContent;
        GroupInviteCardInfo groupInviteCardInfo;
        UrlModel groupIcon;
        String string;
        BaseRedEnvelopeContent baseRedEnvelopeContent;
        String string2;
        BaseRedPacketContent baseRedPacketContent;
        String string3;
        BaseRedPacketContent baseRedPacketContent2;
        String string4;
        ShareCouponContent shareCouponContent;
        boolean z;
        boolean z2;
        String strRelease;
        String couponName;
        String productImg;
        String productImg2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.h2(msg);
        View view = (View) this.f.getValue();
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i2 = R.drawable.im_bg_imbubble_radius_12;
        } else {
            i2 = R.drawable.im_bg_action_bar_younger;
        }
        view.setBackgroundResource(i2);
        Object contentObj = msg.getContentObj();
        if (contentObj == null) {
            contentObj = msg.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(msg, true);
            }
            if (!(contentObj instanceof BaseContent)) {
                contentObj = null;
            }
        }
        if (contentObj instanceof BaseContent) {
            baseContent = (BaseContent) contentObj;
        } else {
            baseContent = null;
        }
        String str = "";
        switch (msg.getMsgType()) {
            case 21:
            case 76:
            case 1021:
                k2().setActualImageResource(R.drawable.im_owner_msg_live_icon);
                getTitleTv().setText(this.itemView.getContext().getString(R.string.__res_0x7f1145fc));
                break;
            case 28:
            case 80:
                int msgType = msg.getMsgType();
                if (msgType != 28) {
                    if (msgType != 80) {
                        getTitleTv().setText(this.itemView.getContext().getString(R.string.__res_0x7f113daf));
                        k2().setActualImageResource(R.drawable.im_owner_msg_coupon_icon);
                        break;
                    } else if (baseContent instanceof ShareFansCouponContent) {
                        ShareFansCouponContent shareFansCouponContent = (ShareFansCouponContent) baseContent;
                        int couponType = shareFansCouponContent.getCouponType();
                        float discount = shareFansCouponContent.getDiscount();
                        int credit = shareFansCouponContent.getCredit();
                        if (couponType != 21 && couponType != 41) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(discount);
                            sb.append(this.itemView.getContext().getString(R.string.__res_0x7f113f1c));
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            if (couponType != 22 && couponType != 42) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(this.itemView.getContext().getString(R.string.__res_0x7f113f26));
                                sb2.append(' ');
                                sb2.append(new BigDecimal(String.valueOf(credit / 100)).stripTrailingZeros().toPlainString());
                                strRelease = StringBuilderCache.release(sb2);
                            } else if (!C577110MdW.LIZIZ(couponType)) {
                                strRelease = "";
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(this.itemView.getContext().getString(R.string.__res_0x7f113f26));
                                sb3.append(' ');
                                sb3.append(new BigDecimal(String.valueOf(credit / 100)).stripTrailingZeros().toPlainString());
                                strRelease = StringBuilderCache.release(sb3);
                            }
                        }
                        TextView titleTv = getTitleTv();
                        if (StringUtilKt.isNotNullOrEmpty(strRelease)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strRelease);
                            sb4.append(' ');
                            sb4.append(shareFansCouponContent.getCouponName());
                            couponName = StringBuilderCache.release(sb4);
                        } else {
                            couponName = shareFansCouponContent.getCouponName();
                        }
                        titleTv.setText(couponName);
                        ProductDetail productDetail = shareFansCouponContent.getProductDetail();
                        if (productDetail != null && (productImg = productDetail.getProductImg()) != null && StringUtilKt.isNotNullOrEmpty(productImg)) {
                            C555440Ljf c555440Ljf = new C555440Ljf(k2());
                            c555440Ljf.LIZ("cause_OwnerMsgShareCommonViewHolder");
                            ProductDetail productDetail2 = shareFansCouponContent.getProductDetail();
                            if (productDetail2 != null && (productImg2 = productDetail2.getProductImg()) != null) {
                                str = productImg2;
                            }
                            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                            frescoLoadParams.LIZLLL = str;
                            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            break;
                        } else {
                            k2().setActualImageResource(R.drawable.im_owner_msg_coupon_icon);
                            break;
                        }
                    } else {
                        getTitleTv().setText(this.itemView.getContext().getString(R.string.__res_0x7f113daf));
                        k2().setActualImageResource(R.drawable.im_owner_msg_coupon_icon);
                        break;
                    }
                } else {
                    TextView titleTv2 = getTitleTv();
                    if (!(baseContent instanceof ShareCouponContent) || (shareCouponContent = (ShareCouponContent) baseContent) == null || (string4 = shareCouponContent.getCouponDesc()) == null) {
                        string4 = this.itemView.getContext().getString(R.string.__res_0x7f113daf);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    }
                    titleTv2.setText(string4);
                    k2().setActualImageResource(R.drawable.im_owner_msg_coupon_icon);
                    break;
                }
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
            case 74:
                k2().setActualImageResource(R.drawable.im_owner_msg_red_packet_icon);
                int msgType2 = msg.getMsgType();
                if (msgType2 != 35 && msgType2 != 36 && msgType2 != 38) {
                    if (msgType2 != 74) {
                        if (msgType2 != 140) {
                            getTitleTv().setText(this.itemView.getContext().getString(R.string.__res_0x7f114821));
                            break;
                        } else {
                            TextView titleTv3 = getTitleTv();
                            if (!(baseContent instanceof BaseRedPacketContent) || (baseRedPacketContent2 = (BaseRedPacketContent) baseContent) == null || (string3 = baseRedPacketContent2.getTitle()) == null) {
                                string3 = this.itemView.getContext().getString(R.string.__res_0x7f114821);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            }
                            titleTv3.setText(string3);
                            break;
                        }
                    } else {
                        TextView titleTv4 = getTitleTv();
                        if (!(baseContent instanceof RedPacketContent) || (baseRedPacketContent = (BaseRedPacketContent) baseContent) == null || (string2 = baseRedPacketContent.getTitle()) == null) {
                            string2 = this.itemView.getContext().getString(R.string.__res_0x7f114821);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        }
                        titleTv4.setText(string2);
                        break;
                    }
                } else {
                    TextView titleTv5 = getTitleTv();
                    if (!(baseContent instanceof BaseRedEnvelopeContent) || (baseRedEnvelopeContent = (BaseRedEnvelopeContent) baseContent) == null || (string = baseRedEnvelopeContent.getRedEnvelopeTitle()) == null) {
                        string = this.itemView.getContext().getString(R.string.__res_0x7f114821);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    titleTv5.setText(string);
                    break;
                }
                break;
            case 58:
                if ((baseContent instanceof GroupInviteContent) && (groupInviteContent = (GroupInviteContent) baseContent) != null && (groupInviteCardInfo = groupInviteContent.getGroupInviteCardInfo()) != null && (groupIcon = groupInviteCardInfo.getGroupIcon()) != null) {
                    ImFrescoHelper.LIZ(k2(), groupIcon, "OwnerMsgShareCommonViewHolder1");
                } else {
                    k2().setActualImageResource(R.drawable.__res_0x7f082898);
                }
                getTitleTv().setText(this.itemView.getContext().getString(R.string.__res_0x7f11412b));
                break;
            case 61:
            case BaseNotice.CREATOR /* 62 */:
            case 64:
                int msgType3 = msg.getMsgType();
                if (msgType3 != 61) {
                    if (msgType3 != 62) {
                        if (msgType3 != 64) {
                            String string5 = this.itemView.getContext().getString(R.string.__res_0x7f1145fd);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            j2(string5);
                            break;
                        } else if ((baseContent instanceof ShareGoodWindowV3Content) && (shareGoodWindowV3Content = (ShareGoodWindowV3Content) baseContent) != null) {
                            Locale locale = Locale.getDefault();
                            String string6 = this.itemView.getContext().getString(R.string.__res_0x7f114065);
                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                            String str2 = String.format(locale, string6, Arrays.copyOf(new Object[]{shareGoodWindowV3Content.getName()}, 1));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                            i2(shareGoodWindowV3Content.getAvatar(), str2);
                            break;
                        } else {
                            String string7 = this.itemView.getContext().getString(R.string.__res_0x7f1145fd);
                            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                            j2(string7);
                            break;
                        }
                    } else if ((baseContent instanceof ShareGoodWindowContent) && (shareGoodWindowContent = (ShareGoodWindowContent) baseContent) != null) {
                        Locale locale2 = Locale.getDefault();
                        String string8 = this.itemView.getContext().getString(R.string.__res_0x7f114065);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        String str3 = String.format(locale2, string8, Arrays.copyOf(new Object[]{shareGoodWindowContent.getName()}, 1));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        i2(shareGoodWindowContent.getAvatar(), str3);
                        break;
                    } else {
                        String string9 = this.itemView.getContext().getString(R.string.__res_0x7f1145fd);
                        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                        j2(string9);
                        break;
                    }
                } else if ((baseContent instanceof ShareGoodContent) && (shareGoodContent = (ShareGoodContent) baseContent) != null) {
                    i2(shareGoodContent.getAvatar(), shareGoodContent.getTitle());
                    break;
                } else {
                    String string10 = this.itemView.getContext().getString(R.string.__res_0x7f1145fd);
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    j2(string10);
                    break;
                }
                break;
            case 88:
            case 110:
                String strLJJI = C1754270vdu.LJI().LJJI(msg.getConversationId(), baseContent, msg);
                if (strLJJI != null) {
                    str = strLJJI;
                }
                j2(str);
                break;
        }
    }

    public final void i2(UrlModel urlModel, String str) {
        TextView titleTv = getTitleTv();
        if (str == null || str.length() <= 0) {
            str = this.itemView.getContext().getString(R.string.__res_0x7f1145fd);
            Intrinsics.checkNotNull(str);
        }
        titleTv.setText(str);
        if (urlModel != null) {
            ImFrescoHelper.LIZ(k2(), urlModel, "OwnerMsgShareCommonViewHolder");
        } else {
            k2().setActualImageResource(R.drawable.im_owner_msg_link_icon);
        }
    }
}
