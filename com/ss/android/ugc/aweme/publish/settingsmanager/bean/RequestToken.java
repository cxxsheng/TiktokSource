package com.ss.android.ugc.aweme.publish.settingsmanager.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class RequestToken {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestToken[] $VALUES;
    public static final RequestToken CO_CREATE;
    public static final RequestToken IMAGE_GROUP_ADD_MEDIAS;
    public static final RequestToken IMAGE_GROUP_CHANGE_COVER;
    public static final RequestToken IMAGE_GROUP_CHOOSE_COVER;
    public static final RequestToken IMAGE_GROUP_EDIT;
    public static final RequestToken IMAGE_GROUP_PREVIEW_MEDIA;
    public static final RequestToken MIDDLE_VIDEO_CHOOSE_COVER;
    public static final RequestToken MIDDLE_VIDEO_CHOOSE_COVER_NEW;
    public static final RequestToken PAYMENT_SETTING_PAGE;
    public static final RequestToken SELECTOR_OPERATION_CHOOSE_COVER;
    public static final RequestToken SINGLE_VIDEO_CHOOSE_COVER;
    public static final RequestToken SINGLE_VIDEO_PREVIEW;
    public static final RequestToken VIDEO_CHAPTER;
    public final int uniqueCode;

    public static EnumEntries<RequestToken> getEntries() {
        return $ENTRIES;
    }

    public final int getUniqueCode() {
        return this.uniqueCode;
    }

    public static RequestToken[] values() {
        return (RequestToken[]) $VALUES.clone();
    }

    static {
        RequestToken requestToken = new RequestToken("IMAGE_GROUP_ADD_MEDIAS", 0, 0);
        IMAGE_GROUP_ADD_MEDIAS = requestToken;
        RequestToken requestToken2 = new RequestToken("IMAGE_GROUP_PREVIEW_MEDIA", 1, 1);
        IMAGE_GROUP_PREVIEW_MEDIA = requestToken2;
        RequestToken requestToken3 = new RequestToken("IMAGE_GROUP_CHOOSE_COVER", 2, 2);
        IMAGE_GROUP_CHOOSE_COVER = requestToken3;
        RequestToken requestToken4 = new RequestToken("CO_CREATE", 3, 3);
        CO_CREATE = requestToken4;
        RequestToken requestToken5 = new RequestToken("SINGLE_VIDEO_PREVIEW", 4, 4);
        SINGLE_VIDEO_PREVIEW = requestToken5;
        RequestToken requestToken6 = new RequestToken("MIDDLE_VIDEO_CHOOSE_COVER", 5, 5);
        MIDDLE_VIDEO_CHOOSE_COVER = requestToken6;
        RequestToken requestToken7 = new RequestToken("SINGLE_VIDEO_CHOOSE_COVER", 6, 6);
        SINGLE_VIDEO_CHOOSE_COVER = requestToken7;
        RequestToken requestToken8 = new RequestToken("VIDEO_CHAPTER", 7, 7);
        VIDEO_CHAPTER = requestToken8;
        RequestToken requestToken9 = new RequestToken("IMAGE_GROUP_EDIT", 8, 8);
        IMAGE_GROUP_EDIT = requestToken9;
        RequestToken requestToken10 = new RequestToken("IMAGE_GROUP_CHANGE_COVER", 9, 9);
        IMAGE_GROUP_CHANGE_COVER = requestToken10;
        RequestToken requestToken11 = new RequestToken("MIDDLE_VIDEO_CHOOSE_COVER_NEW", 10, 10);
        MIDDLE_VIDEO_CHOOSE_COVER_NEW = requestToken11;
        RequestToken requestToken12 = new RequestToken("PAYMENT_SETTING_PAGE", 11, 100);
        PAYMENT_SETTING_PAGE = requestToken12;
        RequestToken requestToken13 = new RequestToken("SELECTOR_OPERATION_CHOOSE_COVER", 12, 11);
        SELECTOR_OPERATION_CHOOSE_COVER = requestToken13;
        RequestToken[] requestTokenArr = {requestToken, requestToken2, requestToken3, requestToken4, requestToken5, requestToken6, requestToken7, requestToken8, requestToken9, requestToken10, requestToken11, requestToken12, requestToken13};
        $VALUES = requestTokenArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestTokenArr);
    }

    public static RequestToken valueOf(String str) {
        return (RequestToken) Enum.valueOf(RequestToken.class, str);
    }

    public RequestToken(String str, int i, int i2) {
        this.uniqueCode = i2 + 1234567000;
    }
}
