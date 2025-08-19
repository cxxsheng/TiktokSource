package com.ss.android.ugc.aweme.im.sdk.chat.model;

/* loaded from: classes29.dex */
public interface ContentWithAwemeState {

    public static final class DefaultImpls {
        public static boolean getNeedMobError(ContentWithAwemeState contentWithAwemeState) {
            return false;
        }
    }

    String getAuthorNickName();

    String getAuthorUid();

    boolean getNeedMobError();
}
