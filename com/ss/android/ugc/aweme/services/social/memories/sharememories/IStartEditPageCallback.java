package com.ss.android.ugc.aweme.services.social.memories.sharememories;

/* loaded from: classes5.dex */
public interface IStartEditPageCallback {

    public static final class DefaultImpls {
        public static void onFinish(IStartEditPageCallback iStartEditPageCallback) {
        }

        public static void onOutPermission(IStartEditPageCallback iStartEditPageCallback, boolean z) {
        }
    }

    void onFinish();

    void onOutPermission(boolean z);
}
