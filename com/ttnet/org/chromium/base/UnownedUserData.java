package com.ttnet.org.chromium.base;

/* loaded from: classes3.dex */
public interface UnownedUserData {

    /* renamed from: com.ttnet.org.chromium.base.UnownedUserData$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$informOnDetachmentFromHost(UnownedUserData unownedUserData) {
            return true;
        }

        public static void $default$onDetachedFromHost(UnownedUserData unownedUserData, UnownedUserDataHost unownedUserDataHost) {
        }
    }

    boolean informOnDetachmentFromHost();

    void onDetachedFromHost(UnownedUserDataHost unownedUserDataHost);
}
