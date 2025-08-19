package com.ss.ugc.aweme.large_font_mode_api.service;

import X.C0W5X;
import X.C1IQR;
import X.InterfaceC20643615jT;
import X.InterfaceC955550are;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.TextView;
import androidx.lifecycle.ViewModel;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import java.util.List;

/* loaded from: classes38.dex */
public interface ILargeFontModeService {
    boolean enableLargeFontCommentHotSwitch();

    boolean feedCacheNeedAvoidElderMode();

    boolean fontHotSwitchEnable();

    float getCurrentFontScale();

    int getDefaultBitmapDensity();

    List<C1IQR> getFontDebugInfo();

    FontMode getFontMode();

    int getHomepageZoomType();

    BaseComponent<? extends ViewModel> getMAHotSwitchComponent();

    BaseComponent<? extends ViewModel> getMPFHotSwitchComponent();

    IInterceptor getRouterInterceptor();

    C0W5X getSettingCallback();

    float getSpecialDipSize(float f);

    float getSpecialDipSize(float f, String str);

    float getSpecialFontScale();

    float getSpecialFontScale(String str);

    float getSpecialPxSize(float f);

    float getSpecialPxSize(float f, String str);

    float getSystemFontScale();

    float getSystemFontScaleLimited();

    LegoTask getSystemFontScaleTask();

    float getSystemViewZoom();

    float getViewZoomForFontMode();

    InterfaceC955550are getViewZoomImpl();

    boolean hotSwitchFontMode(Activity activity, Bundle bundle);

    boolean inFeatureListExperimentGroup2();

    boolean inFeatureListExperimentGroups();

    boolean isElderModeEnable();

    boolean isFollowSystemFontScale();

    boolean isLargeFontMode();

    boolean isViewZoomEnable();

    boolean needLimitFontScale();

    void registerFontModeChangeListener(InterfaceC20643615jT interfaceC20643615jT);

    void restartApp(Context context);

    void setBitmapDensity(Bitmap bitmap);

    void setFontMode(FontMode fontMode);

    void startElderModeActivity(Context context, Bundle bundle);

    void startSwitchFontModeSettingActivity(Context context, Bundle bundle);

    void textSpecialDipSize(TextView textView, float f);

    void textSpecialPxSize(TextView textView, float f);

    void unregisterFontModeChangeListener(InterfaceC20643615jT interfaceC20643615jT);

    void updateResourceFontScale(Resources resources, Context context);

    void updateUserSettingFontConfig(FontMode fontMode);
}
