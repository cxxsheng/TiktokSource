package com.ss.android.ugc.aweme.im.commonresource;

import X.C1736990vC2;
import X.C1748690vUu;
import Y.ACallableS6S1100000_12;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS46S2200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CommonResourceManager {
    public static final C1736990vC2 LIZ = new C1736990vC2();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SceneFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SceneFrom[] $VALUES;
        public static final SceneFrom SCENE_STRATEGY;
        public final String value = "scene_strategy";

        public static EnumEntries<SceneFrom> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static SceneFrom[] values() {
            return (SceneFrom[]) $VALUES.clone();
        }

        static {
            SceneFrom sceneFrom = new SceneFrom();
            SCENE_STRATEGY = sceneFrom;
            SceneFrom[] sceneFromArr = {sceneFrom};
            $VALUES = sceneFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneFromArr);
        }

        public static SceneFrom valueOf(String str) {
            return (SceneFrom) Enum.valueOf(SceneFrom.class, str);
        }
    }

    public static String LIZ(String str, String scene) {
        Object next;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        C1736990vC2 c1736990vC2 = LIZ;
        c1736990vC2.getClass();
        List list = (List) ((LinkedHashMap) c1736990vC2.LIZIZ).get(scene);
        if (list == null && (list = (List) ((LinkedHashMap) c1736990vC2.LIZ).get(scene)) == null) {
            return "";
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((CommonResources) next).getName(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CommonResources commonResources = (CommonResources) next;
        if (commonResources == null) {
            return "";
        }
        return C1736990vC2.LJFF(commonResources, scene);
    }

    public static void LIZIZ(String str, String scene, Function2 function2) {
        Object next;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (TextUtils.isEmpty(str)) {
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, "no name");
                return;
            }
            return;
        }
        C1736990vC2 c1736990vC2 = LIZ;
        c1736990vC2.getClass();
        List list = (List) ((LinkedHashMap) c1736990vC2.LIZIZ).get(scene);
        if (list != null || (list = (List) ((LinkedHashMap) c1736990vC2.LIZ).get(scene)) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((CommonResources) next).getName(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            CommonResources commonResources = (CommonResources) next;
            if (commonResources != null) {
                c1736990vC2.LIZJ(commonResources, scene, function2);
                return;
            }
        }
        if (function2 == null) {
            return;
        }
        function2.invoke(Boolean.FALSE, "no name");
    }

    public static void LIZJ(String scene, List resources, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (z) {
            if (resources != null && C1748690vUu.LIZIZ(resources)) {
                C1736990vC2 c1736990vC2 = LIZ;
                c1736990vC2.getClass();
                Intrinsics.checkNotNullParameter(resources, "resources");
                c1736990vC2.LIZIZ.put(scene, resources);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadRemoteResources, isColdStartRequest ");
                sb.append(z2);
                sb.append(" ,size ");
                sb.append(resources.size());
                IMLog.i(StringBuilderCache.release(sb));
                final ALambdaS46S2200000_34 aLambdaS46S2200000_34 = new ALambdaS46S2200000_34(c1736990vC2, (C1736990vC2) resources, (List<CommonResources>) scene, "cold_launch", (String) 0);
                if (c1736990vC2.LIZJ) {
                    aLambdaS46S2200000_34.invoke();
                    return;
                } else {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    ImTask.callInBackground("CommonResourceLoader_handleSpecialResourceTask", new ACallableS6S1100000_12(c1736990vC2, scene, 5)).continueWith(new Continuation() { // from class: X.02dy
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handleCommonResourceTask finish,cost ");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            IMLog.i(StringBuilderCache.release(sb2));
                            aLambdaS46S2200000_34.invoke();
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    return;
                }
            }
            return;
        }
        if (resources == null || !C1748690vUu.LIZIZ(resources)) {
            return;
        }
        C1736990vC2 c1736990vC22 = LIZ;
        c1736990vC22.getClass();
        Intrinsics.checkNotNullParameter(resources, "resources");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadLocalResource, size ");
        sb2.append(resources.size());
        IMLog.i(StringBuilderCache.release(sb2));
        c1736990vC22.LIZ.put(scene, resources);
    }
}
