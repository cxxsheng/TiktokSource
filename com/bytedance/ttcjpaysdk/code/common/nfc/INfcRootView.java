package com.bytedance.ttcjpaysdk.code.common.nfc;

/* loaded from: classes.dex */
public interface INfcRootView {
    void addView(NfcRootViewItem nfcRootViewItem, boolean z);

    void clear();

    NfcRootViewItem getTopView();

    void removeView(String str);

    public static final class DefaultImpls {
        public static /* synthetic */ void addView$default(INfcRootView iNfcRootView, NfcRootViewItem nfcRootViewItem, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = true;
                }
                iNfcRootView.addView(nfcRootViewItem, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addView");
        }
    }
}
