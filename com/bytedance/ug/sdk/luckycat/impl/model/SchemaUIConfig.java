package com.bytedance.ug.sdk.luckycat.impl.model;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

/* loaded from: classes26.dex */
public class SchemaUIConfig implements Serializable {
    public static final String TAG = "SchemaUIConfig";

    @SchemaUIConfigAnnotation(defaultString = "1.0", keys = {"aspect_ratio"})
    public double aspectRatio;

    @SchemaUIConfigAnnotation(keys = {"back_button_color"})
    public String backBtnColor;

    @SchemaUIConfigAnnotation(keys = {"back_button_icon"})
    public String backBtnIcon;

    @SchemaUIConfigAnnotation(keys = {"back_button_position"})
    public String backBtnPosition;

    @SchemaUIConfigAnnotation(defaultBoolean = false, keys = {"bg_transparent"})
    public boolean bgTransparent;

    @SchemaUIConfigAnnotation(defaultBoolean = false, keys = {"cancel_animation"})
    public boolean cancelAnimation;

    @SchemaUIConfigAnnotation(defaultInt = 0, keys = {"close_by_mask"})
    public boolean closeByMask;

    @SchemaUIConfigAnnotation(defaultString = "#FFFFFF", keys = {"container_bgcolor"})
    public String containerBgColor;

    @SchemaUIConfigAnnotation(keys = {"disableHistory"})
    public boolean disableHistory;

    @SchemaUIConfigAnnotation(defaultBoolean = false, keys = {"disable_swipe"})
    public boolean disableSwipe;

    @SchemaUIConfigAnnotation(defaultInt = 0, keys = {"height"})
    public int height;

    @SchemaUIConfigAnnotation(defaultString = "100", keys = {"height_percent"})
    public int heightPercent;

    @SchemaUIConfigAnnotation(keys = {"hide_back_button", "hide_back_btn"})
    public boolean hideBackBtn;

    @SchemaUIConfigAnnotation(keys = {"hide_bar", "hide_nav_bar"})
    public boolean hideBar;

    @SchemaUIConfigAnnotation(defaultBoolean = false, keys = {"hide_nav_bar"})
    public boolean hideNavBar;

    @SchemaUIConfigAnnotation(keys = {"hide_status_bar"})
    public boolean hideStatusBar;

    @SchemaUIConfigAnnotation(defaultBoolean = false, keys = {"block_back_press"})
    public boolean isBlockBackPress;

    @SchemaUIConfigAnnotation(keys = {"hide_more"})
    public boolean isHideRightBtn;

    @SchemaUIConfigAnnotation(keys = {"page_keep_alive"})
    public boolean isKeepPageAlive;

    @SchemaUIConfigAnnotation(defaultBoolean = true, keys = {"show_loading"})
    public boolean isShowLoading;

    @SchemaUIConfigAnnotation(defaultBoolean = false, keys = {"use_dialog_fullscreen_style"})
    public boolean isUseDialogFullScreenStyle;

    @SchemaUIConfigAnnotation(defaultString = "", keys = {"mask_color"})
    public String maskColor;

    @SchemaUIConfigAnnotation(defaultString = "", keys = {"origin_container_id"})
    public String originContainerID;

    @SchemaUIConfigAnnotation(defaultString = "center", keys = {"popup_enter_type"})
    public String popupEnterType;

    @SchemaUIConfigAnnotation(defaultBoolean = false, keys = {"preload_popup"})
    public boolean preloadPopup;

    @SchemaUIConfigAnnotation(defaultInt = 0, keys = {"radius"})
    public int radius;

    @SchemaUIConfigAnnotation(defaultString = "", keys = {"soft_input_mode"})
    public String softInputMode = "";

    @SchemaUIConfigAnnotation(keys = {"status_bar_background", "status_bar_bg_color"})
    public String statusBarBgColor;

    @SchemaUIConfigAnnotation(keys = {"status_bar_color", "status_bar_text_color"})
    public String statusBarTextColor;

    @SchemaUIConfigAnnotation(keys = {MiPushMessage.KEY_TITLE})
    public String titleText;

    @SchemaUIConfigAnnotation(defaultBoolean = false, keys = {"trans_status_bar"})
    public boolean transStatusBar;

    @SchemaUIConfigAnnotation(keys = {"bundle_user_webview_title"})
    public boolean useWebViewTitle;

    @SchemaUIConfigAnnotation(keys = {"webview_bg_color"})
    public String webViewBgColor;

    @SchemaUIConfigAnnotation(keys = {"webview_text_zoom"})
    public String webViewTextZoom;

    @SchemaUIConfigAnnotation(defaultInt = 0, keys = {"width"})
    public int width;

    @SchemaUIConfigAnnotation(defaultString = "100", keys = {"width_percent"})
    public int widthPercent;

    public @interface SchemaUIConfigAnnotation {
        boolean defaultBoolean() default false;

        double defaultDouble() default 0.0d;

        int defaultInt() default 0;

        String defaultString() default "";

        String[] keys() default {""};
    }

    public double getAspectRatio() {
        return this.aspectRatio;
    }

    public String getBackBtnColor() {
        return this.backBtnColor;
    }

    public String getBackBtnIcon() {
        return this.backBtnIcon;
    }

    public String getBackBtnPosition() {
        return this.backBtnPosition;
    }

    public String getContainerBgColor() {
        return this.containerBgColor;
    }

    public int getHeight() {
        return this.height;
    }

    public int getHeightPercent() {
        return this.heightPercent;
    }

    public String getMaskColor() {
        return this.maskColor;
    }

    public String getOriginContainerID() {
        return this.originContainerID;
    }

    public String getPopupEnterType() {
        return this.popupEnterType;
    }

    public int getRadius() {
        return this.radius;
    }

    public String getSoftInputMode() {
        return this.softInputMode;
    }

    public String getStatusBarBgColor() {
        return this.statusBarBgColor;
    }

    public String getStatusBarTextColor() {
        return this.statusBarTextColor;
    }

    public String getTitleText() {
        return this.titleText;
    }

    public String getWebViewBgColor() {
        return this.webViewBgColor;
    }

    public String getWebViewTextZoom() {
        return this.webViewTextZoom;
    }

    public int getWidth() {
        return this.width;
    }

    public int getWidthPercent() {
        return this.widthPercent;
    }

    public boolean isBgTransparent() {
        return this.bgTransparent;
    }

    public boolean isBlockBackPress() {
        return this.isBlockBackPress;
    }

    public boolean isCancelAnimation() {
        return this.cancelAnimation;
    }

    public boolean isCloseByMask() {
        return this.closeByMask;
    }

    public boolean isDisableHistory() {
        return this.disableHistory;
    }

    public boolean isDisableSwipe() {
        return this.disableSwipe;
    }

    public boolean isHideBackBtn() {
        return this.hideBackBtn;
    }

    public boolean isHideBar() {
        return this.hideBar;
    }

    public boolean isHideNavBar() {
        return this.hideNavBar;
    }

    public boolean isHideRightBtn() {
        return this.isHideRightBtn;
    }

    public boolean isHideStatusBar() {
        return this.hideStatusBar;
    }

    public boolean isKeepPageAlive() {
        return this.isKeepPageAlive;
    }

    public boolean isPreloadPopup() {
        return this.preloadPopup;
    }

    public boolean isShowLoading() {
        return this.isShowLoading;
    }

    public boolean isTransStatusBar() {
        return this.transStatusBar;
    }

    public boolean isUseDialogFullScreenStyle() {
        return this.isUseDialogFullScreenStyle;
    }

    public boolean isUseWebViewTitle() {
        return this.useWebViewTitle;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaUIConfig{hideBar=");
        sb.append(this.hideBar);
        sb.append(", hideStatusBar=");
        sb.append(this.hideStatusBar);
        sb.append(", statusBarTextColor='");
        sb.append(this.statusBarTextColor);
        sb.append('\'');
        sb.append(", statusBarBgColor='");
        sb.append(this.statusBarBgColor);
        sb.append('\'');
        sb.append(", hideBackBtn=");
        sb.append(this.hideBackBtn);
        sb.append(", backBtnColor='");
        sb.append(this.backBtnColor);
        sb.append('\'');
        sb.append(", backBtnIcon='");
        sb.append(this.backBtnIcon);
        sb.append('\'');
        sb.append(", backBtnPosition='");
        sb.append(this.backBtnPosition);
        sb.append('\'');
        sb.append(", disableHistory=");
        sb.append(this.disableHistory);
        sb.append(", webViewBgColor='");
        sb.append(this.webViewBgColor);
        sb.append('\'');
        sb.append(", isKeepPageAlive=");
        sb.append(this.isKeepPageAlive);
        sb.append(", webViewTextZoom='");
        sb.append(this.webViewTextZoom);
        sb.append('\'');
        sb.append(", titleText='");
        sb.append(this.titleText);
        sb.append('\'');
        sb.append(", useWebViewTitle=");
        sb.append(this.useWebViewTitle);
        sb.append(", isHideRightBtn=");
        sb.append(this.isHideRightBtn);
        sb.append(", hideNavBar=");
        sb.append(this.hideNavBar);
        sb.append(", transStatusBar=");
        sb.append(this.transStatusBar);
        sb.append(", containerBgColor='");
        sb.append(this.containerBgColor);
        sb.append('\'');
        sb.append(", disableSwipe=");
        sb.append(this.disableSwipe);
        sb.append(", cancelAnimation=");
        sb.append(this.cancelAnimation);
        sb.append(", bgTransparent=");
        sb.append(this.bgTransparent);
        sb.append(", isShowLoading=");
        sb.append(this.isShowLoading);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", widthPercent=");
        sb.append(this.widthPercent);
        sb.append(", heightPercent=");
        sb.append(this.heightPercent);
        sb.append(", aspectRatio=");
        sb.append(this.aspectRatio);
        sb.append(", popupEnterType='");
        sb.append(this.popupEnterType);
        sb.append('\'');
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(", maskColor='");
        sb.append(this.maskColor);
        sb.append('\'');
        sb.append(", closeByMask=");
        sb.append(this.closeByMask);
        sb.append(", originContainerID='");
        sb.append(this.originContainerID);
        sb.append('\'');
        sb.append(", preloadPopup=");
        sb.append(this.preloadPopup);
        sb.append(", softInputMode");
        sb.append(this.softInputMode);
        sb.append(", isBlockBackPress");
        sb.append(this.isBlockBackPress);
        sb.append(", isUseDialogFullScreenStyle");
        sb.append(this.isUseDialogFullScreenStyle);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAspectRatio(double d) {
        this.aspectRatio = d;
    }

    public void setBackBtnColor(String str) {
        this.backBtnColor = str;
    }

    public void setBackBtnIcon(String str) {
        this.backBtnIcon = str;
    }

    public void setBackBtnPosition(String str) {
        this.backBtnPosition = str;
    }

    public void setBgTransparent(boolean z) {
        this.bgTransparent = z;
    }

    public void setBlockBackPress(boolean z) {
        this.isBlockBackPress = z;
    }

    public void setCancelAnimation(boolean z) {
        this.cancelAnimation = z;
    }

    public void setCloseByMask(boolean z) {
        this.closeByMask = z;
    }

    public void setContainerBgColor(String str) {
        this.containerBgColor = str;
    }

    public void setDisableHistory(boolean z) {
        this.disableHistory = z;
    }

    public void setDisableSwipe(boolean z) {
        this.disableSwipe = z;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setHeightPercent(int i) {
        this.heightPercent = i;
    }

    public void setHideBackBtn(boolean z) {
        this.hideBackBtn = z;
    }

    public void setHideBar(boolean z) {
        this.hideBar = z;
    }

    public void setHideNavBar(boolean z) {
        this.hideNavBar = z;
    }

    public void setHideRightBtn(boolean z) {
        this.isHideRightBtn = z;
    }

    public void setHideStatusBar(boolean z) {
        this.hideStatusBar = z;
    }

    public void setKeepPageAlive(boolean z) {
        this.isKeepPageAlive = z;
    }

    public void setMaskColor(String str) {
        this.maskColor = str;
    }

    public void setOriginContainerID(String str) {
        this.originContainerID = str;
    }

    public void setPopupEnterType(String str) {
        this.popupEnterType = str;
    }

    public void setPreloadPopup(boolean z) {
        this.preloadPopup = z;
    }

    public void setRadius(int i) {
        this.radius = i;
    }

    public void setShowLoading(boolean z) {
        this.isShowLoading = z;
    }

    public void setSoftInputMode(String str) {
        this.softInputMode = str;
    }

    public void setStatusBarBgColor(String str) {
        this.statusBarBgColor = str;
    }

    public void setStatusBarTextColor(String str) {
        this.statusBarTextColor = str;
    }

    public void setTitleText(String str) {
        this.titleText = str;
    }

    public void setTransStatusBar(boolean z) {
        this.transStatusBar = z;
    }

    public void setUseDialogFullScreenStyle(boolean z) {
        this.isUseDialogFullScreenStyle = z;
    }

    public void setUseWebViewTitle(boolean z) {
        this.useWebViewTitle = z;
    }

    public void setWebViewBgColor(String str) {
        this.webViewBgColor = str;
    }

    public void setWebViewTextZoom(String str) {
        this.webViewTextZoom = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setWidthPercent(int i) {
        this.widthPercent = i;
    }

    public static SchemaUIConfig createConfig(String str) {
        Annotation[] annotations;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema : ");
        sb.append(str);
        StringBuilderCache.release(sb);
        SchemaUIConfig schemaUIConfig = new SchemaUIConfig();
        if (TextUtils.isEmpty(str)) {
            return schemaUIConfig;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            queryParameter = uri.getQueryParameter("surl");
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return schemaUIConfig;
        }
        Uri uri2 = Uri.parse(queryParameter);
        for (Field field : SchemaUIConfig.class.getDeclaredFields()) {
            if (field != null && (annotations = field.getAnnotations()) != null && annotations.length != 0) {
                for (Annotation annotation : annotations) {
                    if (annotation instanceof SchemaUIConfigAnnotation) {
                        SchemaUIConfigAnnotation schemaUIConfigAnnotation = (SchemaUIConfigAnnotation) annotation;
                        String strDefaultString = "";
                        for (String str2 : schemaUIConfigAnnotation.keys()) {
                            if (!TextUtils.isEmpty(str2)) {
                                strDefaultString = uri2.getQueryParameter(str2);
                                if (TextUtils.isEmpty(strDefaultString)) {
                                    strDefaultString = uri.getQueryParameter(str2);
                                }
                                if (!TextUtils.isEmpty(strDefaultString)) {
                                    break;
                                }
                            }
                            try {
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.SchemaUIConfig", "seva", "java/lang/Throwable", ProfileManager.VERSION);
                                th.getMessage();
                            }
                        }
                        if (TextUtils.isEmpty(strDefaultString)) {
                            strDefaultString = schemaUIConfigAnnotation.defaultString();
                        }
                        boolean z = true;
                        field.setAccessible(true);
                        if (field.getGenericType() == Boolean.TYPE) {
                            boolean zDefaultBoolean = schemaUIConfigAnnotation.defaultBoolean();
                            if (!TextUtils.isEmpty(strDefaultString)) {
                                try {
                                    if (Integer.parseInt(strDefaultString) <= 0) {
                                        z = false;
                                    }
                                    zDefaultBoolean = z;
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.mo.SchemaUIConfig", "toBoolean", "java/lang/Throwable", ProfileManager.VERSION);
                                    zDefaultBoolean = Boolean.valueOf(strDefaultString).booleanValue();
                                }
                            }
                            field.set(schemaUIConfig, Boolean.valueOf(zDefaultBoolean));
                        } else if (field.getGenericType() == String.class) {
                            field.set(schemaUIConfig, strDefaultString);
                        } else if (field.getGenericType() == Integer.TYPE) {
                            field.set(schemaUIConfig, Integer.valueOf(strDefaultString));
                        } else if (field.getGenericType() == Double.TYPE) {
                            field.set(schemaUIConfig, Double.valueOf(strDefaultString));
                        }
                    }
                }
            }
        }
        return schemaUIConfig;
    }
}
