package com.ss.android.ugc.aweme.im.sdk.core;

import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes54.dex */
public final class UserRequestParam {
    public String LIZ;
    public String LIZIZ;
    public List<String> LIZJ;
    public List<String> LIZLLL;
    public boolean LJFF;
    public boolean LJIIIIZZ;
    public Map<String, String> LJIIJ;
    public String LJ = "";
    public Scene LJI = Scene.CACHE_DB_NET;
    public boolean LJII = true;
    public final long LJIIIZ = System.currentTimeMillis();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes29.dex */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene CACHE;
        public static final Scene CACHE_DB;
        public static final Scene CACHE_DB_NET;
        public static final Scene DB;
        public static final Scene DB_NET;
        public static final Scene NET;
        public final String mobName;
        public final int value;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public final String getMobName() {
            return this.mobName;
        }

        public final int getValue() {
            return this.value;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("CACHE", 0, 1, "cache");
            CACHE = scene;
            Scene scene2 = new Scene("CACHE_DB", 1, 3, "cache_db");
            CACHE_DB = scene2;
            Scene scene3 = new Scene("CACHE_DB_NET", 2, 7, "cache_db_net");
            CACHE_DB_NET = scene3;
            Scene scene4 = new Scene("DB", 3, 2, "db");
            DB = scene4;
            Scene scene5 = new Scene("DB_NET", 4, 6, "db_net");
            DB_NET = scene5;
            Scene scene6 = new Scene("NET", 5, 4, "net");
            NET = scene6;
            Scene[] sceneArr = {scene, scene2, scene3, scene4, scene5, scene6};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i, int i2, String str2) {
            this.value = i2;
            this.mobName = str2;
        }
    }
}
