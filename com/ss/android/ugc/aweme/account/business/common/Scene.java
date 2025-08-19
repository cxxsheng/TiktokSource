package com.ss.android.ugc.aweme.account.business.common;

import X.C0V1L;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene BIND_PHONE;
    public static final Scene BIND_SAFE_PHONE;
    public static final Scene BIND_THIRD_PARTY;
    public static final C0V1L Companion;
    public static final Scene LOGIN;
    public static final Scene MODIFY_PASSWORD;
    public static final Scene MODIFY_PHONE;
    public static final Scene SET_PASSWORD;
    public static final Scene SMS_LOGIN_CONTINUE;
    public static final Scene TWO_STEP_AUTHENTICATION;
    public static final Scene UNKNOWN;
    public static final Map<Integer, Scene> VALUES_MAP;
    public static final Scene VERIFY_CREDENTIAL;
    public final int value;

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0V1L] */
    static {
        Scene scene = new Scene("UNKNOWN", 0, -1);
        UNKNOWN = scene;
        Scene scene2 = new Scene("LOGIN", 1, 1);
        LOGIN = scene2;
        Scene scene3 = new Scene("BIND_PHONE", 2, 2);
        BIND_PHONE = scene3;
        Scene scene4 = new Scene("MODIFY_PHONE", 3, 3);
        MODIFY_PHONE = scene4;
        Scene scene5 = new Scene("SET_PASSWORD", 4, 4);
        SET_PASSWORD = scene5;
        Scene scene6 = new Scene("MODIFY_PASSWORD", 5, 5);
        MODIFY_PASSWORD = scene6;
        Scene scene7 = new Scene("BIND_THIRD_PARTY", 6, 6);
        BIND_THIRD_PARTY = scene7;
        Scene scene8 = new Scene("VERIFY_CREDENTIAL", 7, 7);
        VERIFY_CREDENTIAL = scene8;
        Scene scene9 = new Scene("TWO_STEP_AUTHENTICATION", 8, 8);
        TWO_STEP_AUTHENTICATION = scene9;
        Scene scene10 = new Scene("SMS_LOGIN_CONTINUE", 9, 9);
        SMS_LOGIN_CONTINUE = scene10;
        Scene scene11 = new Scene("BIND_SAFE_PHONE", 10, 10);
        BIND_SAFE_PHONE = scene11;
        Scene[] sceneArr = {scene, scene2, scene3, scene4, scene5, scene6, scene7, scene8, scene9, scene10, scene11};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        Companion = new Object() { // from class: X.0V1L
        };
        Scene[] sceneArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(sceneArrValues.length), 16));
        for (Scene scene12 : sceneArrValues) {
            linkedHashMap.put(Integer.valueOf(scene12.value), scene12);
        }
        VALUES_MAP = linkedHashMap;
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }

    public Scene(String str, int i, int i2) {
        this.value = i2;
    }
}
