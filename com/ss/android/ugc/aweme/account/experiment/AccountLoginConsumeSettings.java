package com.ss.android.ugc.aweme.account.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("account_login_consume_settings")
/* loaded from: classes13.dex */
public final class AccountLoginConsumeSettings {
    public static final AccountLoginConsumeSettings LIZ = new AccountLoginConsumeSettings();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(280));

    @JvmStatic
    public static final boolean LJFF() {
        if (((Number) LIZIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void LIZJ(long j, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        getClass();
        LIZLLL(j, scene, "", "");
    }

    public final void LIZ(String scene, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(block, "block");
        long jCurrentTimeMillis = System.currentTimeMillis();
        block.invoke();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        getClass();
        LIZLLL(jCurrentTimeMillis2, scene, "", "");
    }

    public static void LIZIZ(String scene, String tag, String workType, Function0 block) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(workType, "workType");
        Intrinsics.checkNotNullParameter(block, "block");
        long jCurrentTimeMillis = System.currentTimeMillis();
        block.invoke();
        LIZLLL(System.currentTimeMillis() - jCurrentTimeMillis, scene, tag, workType);
    }

    public static void LIZLLL(long j, String scene, String tag, String workType) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(workType, "workType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("tag", tag);
        eventMapBuilderNewBuilder.appendParam("work_type", workType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("account_login_consume", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings", "com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings", "mob", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
