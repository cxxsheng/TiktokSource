package com.bytedance.kmp.live.bean.live_tab.skylight;

import X.C371870EbG;
import X.C373430Edm;
import X.C373860EeT;
import X.C373870EeU;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.ReferenceArraySerializer;

@Serializable
/* loaded from: classes54.dex */
public final class LiveTabComponentData {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, new ArrayListSerializer(C371870EbG.LIZ), new ArrayListSerializer(C373860EeT.LIZ), new ReferenceArraySerializer(Reflection.getOrCreateKotlinClass(LiveTabTabData.class), C373430Edm.LIZ), null, null};
    public final LiveTabFeedResponse LIZ;
    public final List<LiveTabPasterData> LIZIZ;
    public final List<LiveTabOperationModuleData> LIZJ;
    public final LiveTabTabData[] LIZLLL;
    public final AppointmentData LJ;
    public final HistoryData LJFF;

    public static final class Companion {
        public final KSerializer<LiveTabComponentData> serializer() {
            return C373870EeU.LIZ;
        }
    }

    public LiveTabComponentData() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveTabComponentData(int i, LiveTabFeedResponse liveTabFeedResponse, List list, List list2, LiveTabTabData[] liveTabTabDataArr, AppointmentData appointmentData, HistoryData historyData) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C373870EeU.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = liveTabFeedResponse;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = liveTabTabDataArr;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = appointmentData;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = historyData;
        }
    }
}
