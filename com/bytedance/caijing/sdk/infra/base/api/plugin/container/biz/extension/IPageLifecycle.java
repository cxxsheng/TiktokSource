package com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension;

/* loaded from: classes26.dex */
public interface IPageLifecycle {

    public static final class DefaultImpls {
        public static boolean isInterceptorBackPress(IPageLifecycle iPageLifecycle) {
            return false;
        }

        public static void onBackPressClick(IPageLifecycle iPageLifecycle) {
        }

        public static void onInterceptorBackPress(IPageLifecycle iPageLifecycle) {
        }

        public static void onPageCreate(IPageLifecycle iPageLifecycle) {
        }

        public static void onPageDestroy(IPageLifecycle iPageLifecycle) {
        }

        public static void onPageResume(IPageLifecycle iPageLifecycle) {
        }
    }

    boolean isInterceptorBackPress();

    void onBackPressClick();

    void onInterceptorBackPress();

    void onPageCreate();

    void onPageDestroy();

    void onPageResume();
}
