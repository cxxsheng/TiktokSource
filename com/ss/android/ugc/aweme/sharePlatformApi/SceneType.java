package com.ss.android.ugc.aweme.sharePlatformApi;

import X.InterfaceC1082590eAY;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class SceneType implements InterfaceC1082590eAY {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SceneType[] $VALUES;
    public static final SceneType actionAbility;
    public static final SceneType aiSearchOriginal;
    public static final SceneType all;
    public static final SceneType article;
    public static final SceneType challenge;
    public static final SceneType commonLandscape;
    public static final SceneType dspMusic;
    public static final SceneType feedShareLive;
    public static final SceneType forward;
    public static final SceneType friendVisible;
    public static final SceneType hotsoon;
    public static final SceneType initial;
    public static final SceneType isprivate;
    public static final SceneType knowledge;
    public static final SceneType landscape;
    public static final SceneType longVideo;
    public static final SceneType meteor;
    public static final SceneType midLongVideoLandscape;
    public static final SceneType miniLuna;
    public static final SceneType momnet;
    public static final SceneType multiImage;
    public static final SceneType music;
    public static final SceneType musicVideo;
    public static final SceneType others;
    public static final SceneType outWeakable;
    public static final SceneType pastMemory;
    public static final SceneType playable;
    public static final SceneType privacyAwemeOrAuthor;
    public static final SceneType strangerStory;
    public static final SceneType timerAweme;
    public static final SceneType xiGua;

    public static EnumEntries<SceneType> getEntries() {
        return $ENTRIES;
    }

    public static SceneType[] values() {
        return (SceneType[]) $VALUES.clone();
    }

    static {
        SceneType sceneType = new SceneType("all", 0);
        all = sceneType;
        SceneType sceneType2 = new SceneType("isprivate", 1);
        isprivate = sceneType2;
        SceneType sceneType3 = new SceneType("knowledge", 2);
        knowledge = sceneType3;
        SceneType sceneType4 = new SceneType("landscape", 3);
        landscape = sceneType4;
        SceneType sceneType5 = new SceneType("friendVisible", 4);
        friendVisible = sceneType5;
        SceneType sceneType6 = new SceneType("forward", 5);
        forward = sceneType6;
        SceneType sceneType7 = new SceneType("longVideo", 6);
        longVideo = sceneType7;
        SceneType sceneType8 = new SceneType("privacyAwemeOrAuthor", 7);
        privacyAwemeOrAuthor = sceneType8;
        SceneType sceneType9 = new SceneType("xiGua", 8);
        xiGua = sceneType9;
        SceneType sceneType10 = new SceneType("timerAweme", 9);
        timerAweme = sceneType10;
        SceneType sceneType11 = new SceneType("others", 10);
        others = sceneType11;
        SceneType sceneType12 = new SceneType("initial", 11);
        initial = sceneType12;
        SceneType sceneType13 = new SceneType("multiImage", 12);
        multiImage = sceneType13;
        SceneType sceneType14 = new SceneType("meteor", 13);
        meteor = sceneType14;
        SceneType sceneType15 = new SceneType("feedShareLive", 14);
        feedShareLive = sceneType15;
        SceneType sceneType16 = new SceneType("dspMusic", 15);
        dspMusic = sceneType16;
        SceneType sceneType17 = new SceneType("musicVideo", 16);
        musicVideo = sceneType17;
        SceneType sceneType18 = new SceneType("actionAbility", 17);
        actionAbility = sceneType18;
        SceneType sceneType19 = new SceneType("music", 18);
        music = sceneType19;
        SceneType sceneType20 = new SceneType("challenge", 19);
        challenge = sceneType20;
        SceneType sceneType21 = new SceneType("pastMemory", 20);
        pastMemory = sceneType21;
        SceneType sceneType22 = new SceneType("hotsoon", 21);
        hotsoon = sceneType22;
        SceneType sceneType23 = new SceneType("playable", 22);
        playable = sceneType23;
        SceneType sceneType24 = new SceneType("momnet", 23);
        momnet = sceneType24;
        SceneType sceneType25 = new SceneType("outWeakable", 24);
        outWeakable = sceneType25;
        SceneType sceneType26 = new SceneType("midLongVideoLandscape", 25);
        midLongVideoLandscape = sceneType26;
        SceneType sceneType27 = new SceneType("commonLandscape", 26);
        commonLandscape = sceneType27;
        SceneType sceneType28 = new SceneType(UGCMonitor.TYPE_ARTICLE, 27);
        article = sceneType28;
        SceneType sceneType29 = new SceneType("miniLuna", 28);
        miniLuna = sceneType29;
        SceneType sceneType30 = new SceneType("strangerStory", 29);
        strangerStory = sceneType30;
        SceneType sceneType31 = new SceneType("aiSearchOriginal", 30);
        aiSearchOriginal = sceneType31;
        SceneType[] sceneTypeArr = {sceneType, sceneType2, sceneType3, sceneType4, sceneType5, sceneType6, sceneType7, sceneType8, sceneType9, sceneType10, sceneType11, sceneType12, sceneType13, sceneType14, sceneType15, sceneType16, sceneType17, sceneType18, sceneType19, sceneType20, sceneType21, sceneType22, sceneType23, sceneType24, sceneType25, sceneType26, sceneType27, sceneType28, sceneType29, sceneType30, sceneType31};
        $VALUES = sceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneTypeArr);
    }

    public static SceneType valueOf(String str) {
        return (SceneType) Enum.valueOf(SceneType.class, str);
    }

    public SceneType(String str, int i) {
    }
}
