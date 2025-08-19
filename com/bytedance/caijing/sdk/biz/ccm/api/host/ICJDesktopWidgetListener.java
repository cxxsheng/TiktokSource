package com.bytedance.caijing.sdk.biz.ccm.api.host;

import com.bytedance.caijing.sdk.biz.ccm.api.data.CJDesktopWidgetStatusInfo;

/* loaded from: classes19.dex */
public interface ICJDesktopWidgetListener {

    public static final class DefaultImpls {
        public static void onDesktopAppGuideClick(ICJDesktopWidgetListener iCJDesktopWidgetListener, CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo) {
        }

        public static void onDesktopAppGuideDismiss(ICJDesktopWidgetListener iCJDesktopWidgetListener, CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo) {
        }

        public static void onDesktopAppGuideInstallRepeat(ICJDesktopWidgetListener iCJDesktopWidgetListener, CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo) {
        }

        public static void onDesktopAppInstallClick(ICJDesktopWidgetListener iCJDesktopWidgetListener, CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo) {
        }

        public static void onDesktopAppInstallDismiss(ICJDesktopWidgetListener iCJDesktopWidgetListener, CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo) {
        }

        public static void onDesktopAppInstallShow(ICJDesktopWidgetListener iCJDesktopWidgetListener, CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo) {
        }

        public static void onDesktopShowFailed(ICJDesktopWidgetListener iCJDesktopWidgetListener, CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo) {
        }
    }

    void onDesktopAppGuideClick(CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo);

    void onDesktopAppGuideDismiss(CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo);

    void onDesktopAppGuideInstallRepeat(CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo);

    void onDesktopAppGuideShow(CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo);

    void onDesktopAppInstallClick(CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo);

    void onDesktopAppInstallDismiss(CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo);

    void onDesktopAppInstallShow(CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo);

    void onDesktopAppStatusChange(CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo);

    void onDesktopShowFailed(CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo);
}
