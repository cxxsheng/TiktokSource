package com.ss.android.ugc.aweme.familiar.pitaya;

import X.C1024180ceL;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes17.dex */
public final class FamiliarPitayaSnackBar {
    public static final FamiliarPitayaSnackBar LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1024180ceL LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static final int LJFF;
    public static final String LJI;
    public static String LJII;
    public static int LJIIIIZZ;

    public static boolean LIZ() {
        if (LJFF != 0 || LJII.length() <= 0 || !Intrinsics.areEqual(LJII, LJI)) {
            return false;
        }
        return true;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FamiliarPitayaSnackBar.class, "lastPitayaShowMillis", "getLastPitayaShowMillis()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new FamiliarPitayaSnackBar();
        LIZJ = new C1024180ceL(10, "familiar_snack_bar_show_time_pitaya", true);
        LJFF = 1;
        LJI = "";
        LJII = "";
    }

    public static void LIZIZ(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("number_cnt", LJ);
        eventMapBuilderNewBuilder.appendParam("landing_vv", LJIIIIZZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_landing_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar", "com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar", "mobSnackBarEvent", "(Ljava/lang/String;)V", "0");
    }

    public static final class FamiliarSnackBarMessageHandler implements PTYMessageHandler {
        public static final FamiliarSnackBarMessageHandler INSTANCE = new FamiliarSnackBarMessageHandler();

        /* JADX WARN: Removed duplicated region for block: B:27:0x00cf  */
        @Override // com.bytedance.pitaya.api.PTYMessageHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public org.json.JSONObject onMessage(org.json.JSONObject r14) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar.FamiliarSnackBarMessageHandler.onMessage(org.json.JSONObject):org.json.JSONObject");
        }
    }
}
