package com.ss.android.ugc.aweme.im.sdk.chat.model;

/* loaded from: classes37.dex */
public interface ILiveContent {

    public static final class DefaultImpls {
        public static boolean isGroupLive(ILiveContent iLiveContent) {
            return false;
        }

        public static boolean isShowBottomCardFix(ILiveContent iLiveContent) {
            return false;
        }
    }

    String getRoomOwnerId();

    String getRoomSecOwnerId();

    boolean isGroupLive();

    boolean isShowBottomCardFix();
}
