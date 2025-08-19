package com.bytedance.android.shopping.data.api;

/* loaded from: classes53.dex */
public interface AddCartListener {

    public static final class DefaultImpls {
        public static boolean needToast(AddCartListener addCartListener) {
            return false;
        }
    }

    boolean needToast();

    void onSuccess(int i);
}
