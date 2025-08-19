package com.ss.android.ugc.aweme.familiar.friends_story.pop;

import X.InterfaceC21314718Ms;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class StoryFlowPublishPopNotice {
    public static final StoryFlowPublishPopNotice LIZ = new StoryFlowPublishPopNotice();

    public static DuxPopupNotice LIZ(Context context, Aweme aweme) {
        Activity activity;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || aweme == null) {
            return null;
        }
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.10Jd
            {
                BrandService.INSTANCE.getString("社交mate{social_brand}发布成功，去看看");
            }
        });
        DuxAvatar duxAvatar = new DuxAvatar(activity, null, 14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxAvatar, new ViewGroup.LayoutParams(-2, -2));
        duxAvatar.setAvatarSize(DuxAvatar.AvatarSize.DP_20);
        duxAvatar.setAvatarInset(0);
        Drawable drawable = ContextCompat.getDrawable(activity, R.drawable.__res_0x7f082b96);
        if (drawable != null) {
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        }
        duxAvatar.setAvatar(drawable);
        builder.setLeftView(duxAvatar);
        builder.setLeftTitle("发布成功");
        builder.setLeftTextAttrs(AFLambdaS358S0000000_6.get$arr$(276));
        builder.setRightTextAttrs(new ALambdaS225S0300000_2(context, builder, aweme, 5));
        builder.setRightIconAttrs(new ALambdaS885S0100000_1(context, 122));
        builder.setOutsideTouchable(true);
        builder.setEnableAutoDismiss(true);
        builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.10Jc
            @Override // X.InterfaceC21314718Ms
            public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // X.InterfaceC21314718Ms
            public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                C1460505gu.LIZ(duxPopupNotice, hideReason);
            }
        });
        return builder.build();
    }
}
