package com.ss.android.ugc.aweme.c2page.common.mob.dispatcher;

import X.C1B8Y;
import X.C1BBI;
import X.C1BC6;
import X.C1BCY;
import X.C2204891BBc;
import X.InterfaceC2205021BBp;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class C2MobEventName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2MobEventName[] $VALUES;
    public static final C2MobEventName DISLIKE;

    @Deprecated(message = "不感兴趣撤销功能已经下线")
    public static final C2MobEventName DISLIKE_CANCEL;
    public static final C2MobEventName DUAL_SCENE_SLIDE;
    public static final C2MobEventName ENTER_DUAL_SCENE;
    public static final C2MobEventName EXIT_DUAL_SCENE;
    public static final C2MobEventName FEED_CLIENT_CLICK;
    public static final C2MobEventName FEED_CLIENT_SHOW;
    public static final C2MobEventName FEED_CLIENT_SHOW_V2;
    public static final C2MobEventName FEED_CLIENT_STAY_TIME;
    public static final C2MobEventName LIKE_ACTION;
    public static final C2MobEventName LIVE_SDK_COMPLAIN;

    @Deprecated(message = "举报撤销功能已经下线")
    public static final C2MobEventName LIVE_SDK_COMPLAIN_CANCEL;
    public static final C2MobEventName LIVE_SDK_DISLIKE;

    @Deprecated(message = "不感兴趣撤销功能已经下线")
    public static final C2MobEventName LIVE_SDK_DISLIKE_CANCEL;
    public static final C2MobEventName LIVE_SDK_LIVE_SHOW;
    public static final C2MobEventName LIVE_SDK_LIVE_WINDOW_DURATION_V2;
    public static final C2MobEventName STAY_TIME;
    public final Class<?> contextClass;
    public final Class<?> extraClass;
    public final Level level;

    public static EnumEntries<C2MobEventName> getEntries() {
        return $ENTRIES;
    }

    public final Class<?> getContextClass() {
        return this.contextClass;
    }

    public final Class<?> getExtraClass() {
        return this.extraClass;
    }

    public final Level getLevel() {
        return this.level;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes40.dex */
    public static final class Level {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Level[] $VALUES;
        public static final Level CARD;
        public static final Level FRAGMENT;

        public static EnumEntries<Level> getEntries() {
            return $ENTRIES;
        }

        public static Level[] values() {
            return (Level[]) $VALUES.clone();
        }

        static {
            Level level = new Level("FRAGMENT", 0);
            FRAGMENT = level;
            Level level2 = new Level("CARD", 1);
            CARD = level2;
            Level[] levelArr = {level, level2};
            $VALUES = levelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(levelArr);
        }

        public static Level valueOf(String str) {
            return (Level) Enum.valueOf(Level.class, str);
        }

        public Level(String str, int i) {
        }
    }

    public static C2MobEventName[] values() {
        return (C2MobEventName[]) $VALUES.clone();
    }

    static {
        Level level = Level.FRAGMENT;
        C2MobEventName c2MobEventName = new C2MobEventName("ENTER_DUAL_SCENE", 0, level, InterfaceC2205021BBp.class, Unit.class);
        ENTER_DUAL_SCENE = c2MobEventName;
        C2MobEventName c2MobEventName2 = new C2MobEventName("EXIT_DUAL_SCENE", 1, level, InterfaceC2205021BBp.class, Unit.class);
        EXIT_DUAL_SCENE = c2MobEventName2;
        C2MobEventName c2MobEventName3 = new C2MobEventName("STAY_TIME", 2, level, InterfaceC2205021BBp.class, C2204891BBc.class);
        STAY_TIME = c2MobEventName3;
        Level level2 = Level.CARD;
        C2MobEventName c2MobEventName4 = new C2MobEventName("FEED_CLIENT_SHOW", 3, level2, C1BCY.class, C1BBI.class);
        FEED_CLIENT_SHOW = c2MobEventName4;
        C2MobEventName c2MobEventName5 = new C2MobEventName("FEED_CLIENT_SHOW_V2", 4, level2, C1BCY.class, Unit.class);
        FEED_CLIENT_SHOW_V2 = c2MobEventName5;
        C2MobEventName c2MobEventName6 = new C2MobEventName("FEED_CLIENT_CLICK", 5, level2, C1BCY.class, C1BBI.class);
        FEED_CLIENT_CLICK = c2MobEventName6;
        C2MobEventName c2MobEventName7 = new C2MobEventName("FEED_CLIENT_STAY_TIME", 6, level2, C1BCY.class, Unit.class);
        FEED_CLIENT_STAY_TIME = c2MobEventName7;
        C2MobEventName c2MobEventName8 = new C2MobEventName("DUAL_SCENE_SLIDE", 7, level, InterfaceC2205021BBp.class, C1B8Y.class);
        DUAL_SCENE_SLIDE = c2MobEventName8;
        C2MobEventName c2MobEventName9 = new C2MobEventName("LIVE_SDK_DISLIKE", 8, level2, C1BCY.class, Unit.class);
        LIVE_SDK_DISLIKE = c2MobEventName9;
        C2MobEventName c2MobEventName10 = new C2MobEventName("LIVE_SDK_COMPLAIN", 9, level2, C1BCY.class, Unit.class);
        LIVE_SDK_COMPLAIN = c2MobEventName10;
        C2MobEventName c2MobEventName11 = new C2MobEventName("LIVE_SDK_DISLIKE_CANCEL", 10, level2, C1BCY.class, Unit.class);
        LIVE_SDK_DISLIKE_CANCEL = c2MobEventName11;
        C2MobEventName c2MobEventName12 = new C2MobEventName("LIVE_SDK_COMPLAIN_CANCEL", 11, level2, C1BCY.class, Unit.class);
        LIVE_SDK_COMPLAIN_CANCEL = c2MobEventName12;
        C2MobEventName c2MobEventName13 = new C2MobEventName("DISLIKE", 12, level2, C1BCY.class, FeedDislikeParam.class);
        DISLIKE = c2MobEventName13;
        C2MobEventName c2MobEventName14 = new C2MobEventName("DISLIKE_CANCEL", 13, level2, C1BCY.class, Unit.class);
        DISLIKE_CANCEL = c2MobEventName14;
        C2MobEventName c2MobEventName15 = new C2MobEventName("LIVE_SDK_LIVE_WINDOW_DURATION_V2", 14, level2, C1BCY.class, Unit.class);
        LIVE_SDK_LIVE_WINDOW_DURATION_V2 = c2MobEventName15;
        C2MobEventName c2MobEventName16 = new C2MobEventName("LIKE_ACTION", 15, level2, C1BCY.class, C1BC6.class);
        LIKE_ACTION = c2MobEventName16;
        C2MobEventName c2MobEventName17 = new C2MobEventName("LIVE_SDK_LIVE_SHOW", 16, level2, C1BCY.class, Unit.class);
        LIVE_SDK_LIVE_SHOW = c2MobEventName17;
        C2MobEventName[] c2MobEventNameArr = {c2MobEventName, c2MobEventName2, c2MobEventName3, c2MobEventName4, c2MobEventName5, c2MobEventName6, c2MobEventName7, c2MobEventName8, c2MobEventName9, c2MobEventName10, c2MobEventName11, c2MobEventName12, c2MobEventName13, c2MobEventName14, c2MobEventName15, c2MobEventName16, c2MobEventName17};
        $VALUES = c2MobEventNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2MobEventNameArr);
    }

    public static C2MobEventName valueOf(String str) {
        return (C2MobEventName) Enum.valueOf(C2MobEventName.class, str);
    }

    public C2MobEventName(String str, int i, Level level, Class cls, Class cls2) {
        this.level = level;
        this.contextClass = cls;
        this.extraClass = cls2;
    }
}
