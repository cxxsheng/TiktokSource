package com.bytedance.android.livesdk.widget;

import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EnterpriseVerifyTagHelper {
    public static final EnterpriseVerifyTagHelper INSTANCE = new EnterpriseVerifyTagHelper();

    public final boolean showTag() {
        Boolean bool;
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext == null || (bool = (Boolean) iMiddleWareHostContext.getHostABValue("douyin_enterprise_verify_setting", "enterprise_verify_tag", Boolean.TRUE, Boolean.FALSE)) == null || !bool.booleanValue() || !new SSettingKey<Boolean>() { // from class: X.0Omh
            {
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean handleVerifyTag(HSImageView hSImageView, IBaseUser iBaseUser) {
        IAuthenticationInfo authenticationInfo;
        if (!showTag()) {
            return false;
        }
        if (iBaseUser != null && iBaseUser.isEnterpriseVerify() && (authenticationInfo = iBaseUser.getAuthenticationInfo()) != null && authenticationInfo.getAuthenticationBadge() != null) {
            UIUtils.setViewVisibility(hSImageView, 0);
            ImageUtil.LJ(hSImageView, iBaseUser.getAuthenticationInfo().getAuthenticationBadge(), 0);
            return true;
        }
        UIUtils.setViewVisibility(hSImageView, 8);
        return false;
    }

    public final boolean handleVerifyTag(HSImageView hSImageView, IBaseUser iBaseUser, IImageModel image) {
        Intrinsics.checkNotNullParameter(image, "image");
        if (!showTag()) {
            return false;
        }
        if (image.isValid()) {
            UIUtils.setViewVisibility(hSImageView, 0);
            ImageUtil.LJ(hSImageView, image, 0);
            return true;
        }
        UIUtils.setViewVisibility(hSImageView, 8);
        return false;
    }
}
