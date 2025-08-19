package com.bytedance.gamecp.cloudgame_impl.utils;

import X.AnonymousClass1225;
import X.AnonymousClass1258;
import X.C122S;
import X.C124M;
import X.C124W;
import X.C197348123b;
import X.C197349123c;
import X.C1EWE;
import X.InterfaceC197421125w;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class CloudGameContext {
    public static final Map<Pair<CloudScene, DownLoadPage>, String> LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DownLoadPage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DownLoadPage[] $VALUES;
        public static final AnonymousClass1225 Companion;
        public static final DownLoadPage FLOAT_WINDOW;
        public static final DownLoadPage LIMIT_TIME;
        public static final DownLoadPage OUT_SUSPENDED_WINDOW;
        public static final DownLoadPage QUIT_END;
        public final String value;

        public static EnumEntries<DownLoadPage> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static DownLoadPage[] values() {
            return (DownLoadPage[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [X.1225] */
        static {
            DownLoadPage downLoadPage = new DownLoadPage("FLOAT_WINDOW", 0, "floating_window");
            FLOAT_WINDOW = downLoadPage;
            DownLoadPage downLoadPage2 = new DownLoadPage("LIMIT_TIME", 1, "time_limit_window");
            LIMIT_TIME = downLoadPage2;
            DownLoadPage downLoadPage3 = new DownLoadPage("OUT_SUSPENDED_WINDOW", 2, "out_suspended_window");
            OUT_SUSPENDED_WINDOW = downLoadPage3;
            DownLoadPage downLoadPage4 = new DownLoadPage("QUIT_END", 3, "quit_end");
            QUIT_END = downLoadPage4;
            DownLoadPage[] downLoadPageArr = {downLoadPage, downLoadPage2, downLoadPage3, downLoadPage4};
            $VALUES = downLoadPageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(downLoadPageArr);
            Companion = new Object() { // from class: X.1225
            };
        }

        public static DownLoadPage valueOf(String str) {
            return (DownLoadPage) Enum.valueOf(DownLoadPage.class, str);
        }

        public DownLoadPage(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class CloudScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloudScene[] $VALUES;
        public static final CloudScene BASICS;
        public static final CloudScene TEAM_PLAY;

        public static EnumEntries<CloudScene> getEntries() {
            return $ENTRIES;
        }

        public static CloudScene[] values() {
            return (CloudScene[]) $VALUES.clone();
        }

        static {
            CloudScene cloudScene = new CloudScene("BASICS", 0);
            BASICS = cloudScene;
            CloudScene cloudScene2 = new CloudScene("TEAM_PLAY", 1);
            TEAM_PLAY = cloudScene2;
            CloudScene[] cloudSceneArr = {cloudScene, cloudScene2};
            $VALUES = cloudSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cloudSceneArr);
        }

        public static CloudScene valueOf(String str) {
            return (CloudScene) Enum.valueOf(CloudScene.class, str);
        }

        public CloudScene(String str, int i) {
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CloudScene cloudScene = CloudScene.BASICS;
        DownLoadPage downLoadPage = DownLoadPage.FLOAT_WINDOW;
        linkedHashMap.put(TuplesKt.to(cloudScene, downLoadPage), "cloud_game_play_float");
        DownLoadPage downLoadPage2 = DownLoadPage.LIMIT_TIME;
        linkedHashMap.put(TuplesKt.to(cloudScene, downLoadPage2), "cloud_game_play_over");
        CloudScene cloudScene2 = CloudScene.TEAM_PLAY;
        linkedHashMap.put(TuplesKt.to(cloudScene2, downLoadPage), "cloud_game_team_float");
        linkedHashMap.put(TuplesKt.to(cloudScene2, downLoadPage2), "cloud_game_team_over");
        linkedHashMap.put(TuplesKt.to(cloudScene, DownLoadPage.OUT_SUSPENDED_WINDOW), "cloud_game_play_ball");
        linkedHashMap.put(TuplesKt.to(cloudScene, DownLoadPage.QUIT_END), "cloud_game_play_over");
        LIZ = linkedHashMap;
    }

    public static String LIZLLL(String str) {
        String strSubstringBefore$default;
        if (str == null || (strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(str, "###", (String) null, 2, (Object) null)) == null) {
            return "";
        }
        return strSubstringBefore$default;
    }

    public static String LIZIZ(String str) {
        String strLIZLLL = LIZLLL(str);
        if (strLIZLLL.length() == 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZLLL);
        sb.append("###");
        sb.append(C122S.LIZ);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(CloudScene type, DownLoadPage page) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(page, "page");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDownloadRefer type ");
        sb.append(type);
        sb.append(" page ");
        sb.append(page);
        C1EWE.LIZIZ(4, "CloudGameContext", StringBuilderCache.release(sb));
        return (String) ((LinkedHashMap) LIZ).get(TuplesKt.to(type, page));
    }

    public static void LIZ(AnonymousClass1258 anonymousClass1258, String key, Object value) {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (anonymousClass1258 == null) {
            return;
        }
        C124W c124wLIZ = C197349123c.LIZ(anonymousClass1258.LJJII);
        if (c124wLIZ != null) {
            c124wLIZ.LJJLIIIJLLLLLLLZ(key, value.toString());
        }
        C124M c124mLIZJ = C197348123b.LIZJ(anonymousClass1258.LJJII);
        if (c124mLIZJ != null) {
            c124mLIZJ.LJJJJJL(value.toString(), key);
        }
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
            iXPlayApiForLiveLJFF.addMonitorCommonParams(key, value);
        }
        anonymousClass1258.LJIJJ.LJIIL(key, value.toString(), IFeatureService.FeatureType.DYNAMIC_MONITOR);
    }
}
