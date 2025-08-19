package com.bytedance.android.livesdkapi.view;

/* loaded from: classes16.dex */
public interface IVideoFloatManager {

    public interface AutoFloatEnable {
        void finish();

        String getRequestPage();

        boolean isAutoFloatEnable();
    }

    public interface VideoFloatManagerListener {

        /* loaded from: classes45.dex */
        public static final class DefaultImpls {
            public static void onShow(VideoFloatManagerListener videoFloatManagerListener, int i, int i2, int i3, int i4) {
            }

            public static void onViewPositionChanged(VideoFloatManagerListener videoFloatManagerListener, int i, int i2, int i3, int i4) {
            }

            public static void onViewReleased(VideoFloatManagerListener videoFloatManagerListener) {
            }
        }

        void LIZIZ(int i, int i2, int i3, int i4);

        void LJI();

        void LJJIJLIJ(int i, int i2, int i3, int i4);

        void onClick();

        void onClose(boolean z);

        void onMuteButtonClick(boolean z);

        void onReturnClick();

        void onShow();
    }
}
