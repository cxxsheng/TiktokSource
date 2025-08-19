package com.bytedance.photodraweeview;

/* loaded from: classes38.dex */
public interface OnPageSelectedListener {

    /* loaded from: classes45.dex */
    public static final class DefaultImpls {
        public static void onPageSelected(OnPageSelectedListener onPageSelectedListener, int i) {
        }

        public static void onPageSelected(OnPageSelectedListener onPageSelectedListener, int i, boolean z) {
        }

        public static void onPageUnselected(OnPageSelectedListener onPageSelectedListener, int i) {
        }
    }

    void onPageSelected(int i);

    void onPageSelected(int i, boolean z);

    void onPageUnselected(int i);
}
