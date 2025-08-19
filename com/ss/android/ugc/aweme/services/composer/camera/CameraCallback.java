package com.ss.android.ugc.aweme.services.composer.camera;

import android.content.Intent;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface CameraCallback extends Serializable {

    public static final class DefaultImpls {
        public static List<Pair<Integer, Integer>> editRequestResultCodeForCloseRecord(CameraCallback cameraCallback) {
            return null;
        }

        public static boolean isCloseActivityAfterEdit(CameraCallback cameraCallback) {
            return false;
        }

        public static void onIntentAction(CameraCallback cameraCallback, Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
        }

        public static Function0<Unit> onNavCameraAction(CameraCallback cameraCallback) {
            return null;
        }
    }

    List<Pair<Integer, Integer>> editRequestResultCodeForCloseRecord();

    boolean isCloseActivityAfterEdit();

    void onIntentAction(Intent intent);

    Function0<Unit> onNavCameraAction();
}
