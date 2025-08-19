package com.bytedance.ttcjpaysdk.code.common.service;

import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.bytedance.ttcjpaysdk.code.common.api.IActivityStackAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IAppAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IGeckoAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IMainAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IMiniAppAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IPluginAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IPolarisAbility;
import com.bytedance.ttcjpaysdk.code.common.api.ISchemeAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IStorageAbility;
import com.bytedance.ttcjpaysdk.code.common.api.ui.IUIHostAbility;

/* loaded from: classes35.dex */
public interface CJCodeCommonHostService extends ICJService {
    void addSplashCustomInterceptor();

    IActivityStackAbility getActivityStackAbility();

    IAppAbility getAppAbility();

    IByteSyncAbility getByteSyncAbility();

    IGeckoAbility getGeckoAbility();

    IMainAbility getMainAbility();

    IMiniAppAbility getMiniAppAbility();

    IPluginAbility getPluginAbility();

    IPolarisAbility getPolarisAbility();

    ISchemeAbility getSchemeAbility();

    IStorageAbility getStorageAbility();

    IUIHostAbility getUIAbility();

    void hostShowPrivacyPolicyDialog(Activity activity, DialogInterface.OnDismissListener onDismissListener);

    boolean isUserAgreePrivacyPolicy();

    void refreshHomeSideBar(String str, String str2);

    void removeSplashCustomInterceptor();
}
