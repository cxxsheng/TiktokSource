package com.ss.android.ugc.aweme.memories.publish;

import X.C0L89;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PublishConfig;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MemoriesBizKt {
    public static final Pair<Float, Float> LIZLLL(PublishConfig publishConfig) {
        Intrinsics.checkNotNullParameter(publishConfig, "<this>");
        Pair pair = new Pair(publishConfig.getStickerXOffset(), publishConfig.getStickerYOffset());
        Float f = (Float) pair.getFirst();
        Float f2 = (Float) pair.getSecond();
        if (f != null && f2 != null && f.floatValue() >= 0.0f && f.floatValue() <= 1.0f && f2.floatValue() >= 0.0f && f2.floatValue() <= 1.0f) {
            return new Pair<>(f, f2);
        }
        return new Pair<>(Float.valueOf(0.2f), Float.valueOf(0.8f));
    }

    public static final void LIZ(VideoComposer videoComposer, LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(videoComposer, "<this>");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        videoComposer.bizData(new ALambdaS896S0100000_12(launchConfig, 541));
    }

    public static final void LIZJ(VideoComposer videoComposer, LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(videoComposer, "<this>");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        PublishConfig publishConfig = launchConfig.getPublishConfig();
        if (publishConfig != null) {
            videoComposer.publishConfig(new ALambdaS896S0100000_12(publishConfig, 543));
        } else {
            videoComposer.publishConfig(AFLambdaS365S0000000_12.get$arr$(499));
        }
    }

    public static final void LIZIZ(BizDataCompat bizDataCompat, LaunchConfig launchConfig) {
        String enterFrom;
        String shootWay;
        String shootEnterFrom;
        Mob mob;
        Mob mob2;
        Mob mob3;
        Mob mob4;
        Intrinsics.checkNotNullParameter(bizDataCompat, "<this>");
        bizDataCompat.setPassThrough(MapsKt__MapsKt.mutableMapOf(new Pair("today_in_past", ProfileManager.VERSION)));
        String enterMethod = null;
        if (launchConfig != null && (mob4 = launchConfig.getMob()) != null) {
            enterFrom = mob4.getEnterFrom();
        } else {
            enterFrom = null;
        }
        String strLJ = C0L89.LJ(enterFrom);
        if (strLJ == null) {
            strLJ = "share_memories";
        }
        bizDataCompat.setEnterFrom(strLJ);
        if (launchConfig != null && (mob3 = launchConfig.getMob()) != null) {
            shootWay = mob3.getShootWay();
        } else {
            shootWay = null;
        }
        String strLJ2 = C0L89.LJ(shootWay);
        if (strLJ2 == null) {
            strLJ2 = "self_share";
        }
        bizDataCompat.setShootWay(strLJ2);
        if (launchConfig != null && (mob2 = launchConfig.getMob()) != null) {
            shootEnterFrom = mob2.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        String strLJ3 = C0L89.LJ(shootEnterFrom);
        String str = "";
        if (strLJ3 == null) {
            strLJ3 = "";
        }
        bizDataCompat.setShootEnterFrom(strLJ3);
        if (launchConfig != null && (mob = launchConfig.getMob()) != null) {
            enterMethod = mob.getEnterMethod();
        }
        String strLJ4 = C0L89.LJ(enterMethod);
        if (strLJ4 != null) {
            str = strLJ4;
        }
        bizDataCompat.setEnterMethod(str);
    }
}
