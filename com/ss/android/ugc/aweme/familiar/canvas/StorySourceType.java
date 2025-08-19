package com.ss.android.ugc.aweme.familiar.canvas;

import X.C750620TPt;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class StorySourceType implements Serializable {
    public final int type;
    public static final C750620TPt Companion = new Object() { // from class: X.0TPt
    };
    public static final StorySourceType SHARE_MUSIC = new StorySourceType(1);
    public static final StorySourceType SHARE_SELF_VIDEO = new StorySourceType(2);
    public static final StorySourceType SHARE_OTHERS_VIDEO = new StorySourceType(3);
    public static final StorySourceType TRAVEL_STORY = new StorySourceType(4);
    public static final StorySourceType BIRTHDAY_STORY = new StorySourceType(5);
    public static final StorySourceType BACKGROUND_STORY = new StorySourceType(6);
    public static final StorySourceType AVATAR_STORY = new StorySourceType(7);
    public static final StorySourceType SIGNATURE_STORY = new StorySourceType(8);
    public static final StorySourceType NEW_USER_STORY = new StorySourceType(9);
    public static final StorySourceType SHARE_COMMODITY_TYPE = new StorySourceType(10);

    public final int getType() {
        return this.type;
    }

    public StorySourceType(int i) {
        this.type = i;
    }
}
