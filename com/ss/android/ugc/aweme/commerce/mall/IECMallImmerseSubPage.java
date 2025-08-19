package com.ss.android.ugc.aweme.commerce.mall;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public interface IECMallImmerseSubPage {

    public static final class DefaultImpls {
        public static void notifyContainerHeightChange(IECMallImmerseSubPage iECMallImmerseSubPage, int i) {
        }

        public static void notifySearchCardHeight(IECMallImmerseSubPage iECMallImmerseSubPage, int i) {
        }

        public static void notifySimpleToolAreaHeight(IECMallImmerseSubPage iECMallImmerseSubPage, int i) {
        }

        public static void onSearchChange(IECMallImmerseSubPage iECMallImmerseSubPage, String deliveryExtraParams, boolean z) {
            Intrinsics.checkNotNullParameter(deliveryExtraParams, "deliveryExtraParams");
        }

        public static void onSearchPageHide(IECMallImmerseSubPage iECMallImmerseSubPage) {
        }

        public static void showMallCommonStyle(IECMallImmerseSubPage iECMallImmerseSubPage) {
        }

        public static void showMallDefaultUI(IECMallImmerseSubPage iECMallImmerseSubPage) {
        }
    }

    void notifyContainerHeightChange(int i);

    void notifySearchCardHeight(int i);

    void notifySimpleToolAreaHeight(int i);

    void onNAStraightOutRenderEnd();

    void onRefresh();

    void onSearchChange(String str, boolean z);

    void onSearchPageHide();

    boolean shouldAnimationGuide();

    void showMallCommonStyle();

    void showMallDefaultUI();
}
