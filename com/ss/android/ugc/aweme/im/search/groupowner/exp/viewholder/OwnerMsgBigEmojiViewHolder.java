package com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder;

import X.C1754270vdu;
import X.C2143108La;
import X.C555440Ljf;
import android.graphics.Bitmap;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OwnerMsgBigEmojiViewHolder extends OwnerMsgBaseViewHolder {
    public static final /* synthetic */ int g = 0;
    public final Lazy f;

    public final RemoteImageView i2() {
        return (RemoteImageView) this.f.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OwnerMsgBigEmojiViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 584));
    }

    @Override // com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBaseViewHolder
    public final void h2(Message msg) {
        EmojiContent emojiContent;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.h2(msg);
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
        if ((contentObj instanceof EmojiContent) && (emojiContent = (EmojiContent) contentObj) != null) {
            C2143108La.LIZ(0.0f, i2(), false);
            RemoteImageView remoteImageViewI2 = i2();
            if (remoteImageViewI2 != null && (hierarchy2 = remoteImageViewI2.getHierarchy()) != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(DuxUnitExtensionKt.LIZ(6.0f));
                if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#242424");
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060ee7);
                }
                roundingParams.setOverlayColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                hierarchy2.setRoundingParams(roundingParams);
            }
            RemoteImageView remoteImageViewI22 = i2();
            if (remoteImageViewI22 != null && (hierarchy = remoteImageViewI22.getHierarchy()) != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(i2());
            c555440Ljf.LIZ.LJFF = i2().getLayoutParams().width;
            c555440Ljf.LIZ.LJI = i2().getLayoutParams().height;
            c555440Ljf.LIZ.setUrlModel(emojiContent.getUrl());
            c555440Ljf.LIZ("cause_OwnerMsgBigEmojiViewHolder");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ.setAutoPlayAnimations(true);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
    }
}
