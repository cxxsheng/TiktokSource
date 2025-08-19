package com.ss.android.ugc.aweme.profile.util;

import X.C1920070zxK;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CardEntriesMob {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene CLICK;
        public static final Scene DURATION;
        public static final Scene SHOW;
        public final String value;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("SHOW", 0, "homepage_function_show");
            SHOW = scene;
            Scene scene2 = new Scene("CLICK", 1, "homepage_function_click");
            CLICK = scene2;
            Scene scene3 = new Scene("DURATION", 2, "profile_expand_service_function_stay_duration");
            DURATION = scene3;
            Scene[] sceneArr = {scene, scene2, scene3};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static String LIZIZ(List list) {
        String strJoinToString$default;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(429), 30, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public static String LIZJ(List list) {
        String strJoinToString$default;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(430), 30, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public static C1920070zxK LIZ(List newList, List oldList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : newList) {
            if (!oldList.contains(obj)) {
                arrayList.add(obj);
            }
        }
        for (Object obj2 : oldList) {
            if (!newList.contains(obj2)) {
                arrayList2.add(obj2);
            }
        }
        return new C1920070zxK(arrayList, arrayList2);
    }
}
