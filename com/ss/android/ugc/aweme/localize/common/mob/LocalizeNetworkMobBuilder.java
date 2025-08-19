package com.ss.android.ugc.aweme.localize.common.mob;

import android.os.SystemClock;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.localize.core.sync.SyncQuantityMode;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeNetworkMobBuilder {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public SyncMode LIZIZ;
    public String LIZJ;
    public final long LIZLLL;
    public SyncQuantityMode LJ;

    public LocalizeNetworkMobBuilder(String requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.LIZ = requestType;
        this.LIZJ = "";
        this.LIZLLL = SystemClock.elapsedRealtime();
        this.LJ = SyncQuantityMode.UNKNOWN;
    }

    public final void LIZIZ(List<String> tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        if (tables.isEmpty()) {
            return;
        }
        if (tables.size() == 1) {
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) tables);
            if (str == null) {
                str = "";
            }
            this.LIZJ = str;
            return;
        }
        this.LIZJ = CollectionsKt___CollectionsKt.joinToString$default(tables, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(ReportExperiment.MASK_REPORT), 30, null);
    }

    public final void LIZ(Object obj) {
        int i;
        String str;
        if (this.LIZIZ == SyncMode.Single) {
            i = 1;
        } else {
            i = 2;
        }
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request", this.LIZ), TuplesKt.to("duration", Long.valueOf(SystemClock.elapsedRealtime() - this.LIZLLL)));
        mapMutableMapOf.put("success", Integer.valueOf(Result.m1873isSuccessimpl(obj) ? 1 : 0));
        if (this.LIZIZ != null || Intrinsics.areEqual(this.LIZ, SyncSampleEntry.TYPE)) {
            mapMutableMapOf.put("sync_mode", Integer.valueOf(i));
        }
        SyncQuantityMode syncQuantityMode = this.LJ;
        if (syncQuantityMode != SyncQuantityMode.UNKNOWN) {
            if (syncQuantityMode == SyncQuantityMode.FULL) {
                str = "full";
            } else {
                str = "increase";
            }
            mapMutableMapOf.put("sub_type", str);
        }
        if (this.LIZJ.length() > 0) {
            mapMutableMapOf.put("table", this.LIZJ);
        }
        OutAbilityKt.LIZ().LIZJ("uc_net_report", mapMutableMapOf);
    }
}
