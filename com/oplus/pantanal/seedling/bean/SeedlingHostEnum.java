package com.oplus.pantanal.seedling.bean;

import kotlin.jvm.JvmStatic;

/* loaded from: classes43.dex */
public enum SeedlingHostEnum {
    Unknown(-1, "未知的，无效的入口"),
    Assistant(1, "负一屏"),
    Launcher(2, "桌面"),
    AOD(4, "息屏显示"),
    StatusBar(8, "状态栏"),
    Notification(16, "通知中心"),
    LockScreen(64, "锁屏"),
    Voice(128, "语音播报"),
    SecondaryLockScreen(256, "副屏-锁屏"),
    SecondaryNotification(512, "副屏-通知中心"),
    SecondaryLauncher(1024, "副屏-桌面"),
    Watch(2048, "手表"),
    CarLauncher(4096, "车机桌面"),
    Calendar(8192, "日历"),
    SpeechAssistant(16384, "小布助手"),
    FullSearch(32768, "全局搜索"),
    SeedlingHostAPP(Integer.MIN_VALUE, "模拟入口");

    public static final Companion Companion = new Companion();
    public final String desc;
    public final int hostId;

    public static final class Companion {
        @JvmStatic
        public final SeedlingHostEnum create(int i) {
            SeedlingHostEnum seedlingHostEnum = SeedlingHostEnum.Assistant;
            if (i == seedlingHostEnum.getHostId()) {
                return seedlingHostEnum;
            }
            SeedlingHostEnum seedlingHostEnum2 = SeedlingHostEnum.Launcher;
            if (i == seedlingHostEnum2.getHostId()) {
                return seedlingHostEnum2;
            }
            SeedlingHostEnum seedlingHostEnum3 = SeedlingHostEnum.AOD;
            if (i == seedlingHostEnum3.getHostId()) {
                return seedlingHostEnum3;
            }
            SeedlingHostEnum seedlingHostEnum4 = SeedlingHostEnum.Notification;
            if (i == seedlingHostEnum4.getHostId()) {
                return seedlingHostEnum4;
            }
            SeedlingHostEnum seedlingHostEnum5 = SeedlingHostEnum.StatusBar;
            if (i == seedlingHostEnum5.getHostId()) {
                return seedlingHostEnum5;
            }
            SeedlingHostEnum seedlingHostEnum6 = SeedlingHostEnum.LockScreen;
            if (i == seedlingHostEnum6.getHostId()) {
                return seedlingHostEnum6;
            }
            SeedlingHostEnum seedlingHostEnum7 = SeedlingHostEnum.Voice;
            if (i == seedlingHostEnum7.getHostId()) {
                return seedlingHostEnum7;
            }
            SeedlingHostEnum seedlingHostEnum8 = SeedlingHostEnum.SecondaryLockScreen;
            if (i == seedlingHostEnum8.getHostId()) {
                return seedlingHostEnum8;
            }
            SeedlingHostEnum seedlingHostEnum9 = SeedlingHostEnum.SecondaryNotification;
            if (i == seedlingHostEnum9.getHostId()) {
                return seedlingHostEnum9;
            }
            SeedlingHostEnum seedlingHostEnum10 = SeedlingHostEnum.SecondaryLauncher;
            if (i == seedlingHostEnum10.getHostId()) {
                return seedlingHostEnum10;
            }
            SeedlingHostEnum seedlingHostEnum11 = SeedlingHostEnum.Watch;
            if (i == seedlingHostEnum11.getHostId()) {
                return seedlingHostEnum11;
            }
            SeedlingHostEnum seedlingHostEnum12 = SeedlingHostEnum.CarLauncher;
            if (i == seedlingHostEnum12.getHostId()) {
                return seedlingHostEnum12;
            }
            SeedlingHostEnum seedlingHostEnum13 = SeedlingHostEnum.Calendar;
            if (i == seedlingHostEnum13.getHostId()) {
                return seedlingHostEnum13;
            }
            SeedlingHostEnum seedlingHostEnum14 = SeedlingHostEnum.SpeechAssistant;
            if (i == seedlingHostEnum14.getHostId()) {
                return seedlingHostEnum14;
            }
            SeedlingHostEnum seedlingHostEnum15 = SeedlingHostEnum.FullSearch;
            if (i == seedlingHostEnum15.getHostId()) {
                return seedlingHostEnum15;
            }
            SeedlingHostEnum seedlingHostEnum16 = SeedlingHostEnum.SeedlingHostAPP;
            return i != seedlingHostEnum16.getHostId() ? SeedlingHostEnum.Unknown : seedlingHostEnum16;
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[SeedlingHostEnum.values().length];
            iArr[SeedlingHostEnum.AOD.ordinal()] = 1;
            iArr[SeedlingHostEnum.StatusBar.ordinal()] = 2;
            iArr[SeedlingHostEnum.Notification.ordinal()] = 3;
            iArr[SeedlingHostEnum.LockScreen.ordinal()] = 4;
            iArr[SeedlingHostEnum.Assistant.ordinal()] = 5;
            iArr[SeedlingHostEnum.Launcher.ordinal()] = 6;
            iArr[SeedlingHostEnum.SecondaryLockScreen.ordinal()] = 7;
            iArr[SeedlingHostEnum.SecondaryNotification.ordinal()] = 8;
            iArr[SeedlingHostEnum.FullSearch.ordinal()] = 9;
            iArr[SeedlingHostEnum.SeedlingHostAPP.ordinal()] = 10;
            LIZ = iArr;
        }
    }

    SeedlingHostEnum(int i, String str) {
        this.hostId = i;
        this.desc = str;
    }

    @JvmStatic
    public static final SeedlingHostEnum create(int i) {
        return Companion.create(i);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getHostId() {
        return this.hostId;
    }

    public final String getHostPkgName$seedling_support_liteRelease() {
        switch (a.LIZ[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
                return "com.android.systemui";
            case 5:
                return "com.coloros.assistantscreen";
            case 7:
            case 8:
                return "com.oplus.card.server.secondaryhome.provider";
            case 9:
                return "com.heytap.quicksearchbox";
            case 10:
                return "com.oplus.seedling.hostapp";
            default:
                return "";
        }
    }

    public final String getProviderAuthority$seedling_support_liteRelease() {
        switch (a.LIZ[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return "com.oplus.card.server.systemui.provider";
            case 5:
                return "com.oplus.card.server.provider";
            case 6:
                return "com.oplus.card.server.launcher.provider";
            case 7:
            case 8:
                return "com.oplus.card.server.secondaryhome.provider";
            case 9:
                return "com.oplus.card.server.full.search.provider";
            case 10:
                return "com.oplus.card.server.seedlinghost.provider";
            default:
                return "";
        }
    }

    public final boolean isSupportHost() {
        return Unknown != this;
    }
}
