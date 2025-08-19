package com.ss.android.ugc.pendant_base.presenter.active;

import X.C1138670fd0;
import X.C1143870flO;
import X.C779860Ubl;
import X.InterfaceC1123930fFE;
import X.InterfaceC1131710fRm;
import Y.AConsumerS106S0100000_19;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class FloatViewActiveStatusManager implements InterfaceC1123930fFE {
    public static final FloatViewActiveStatusManager a = new FloatViewActiveStatusManager();
    public static Status b;
    public static String c;
    public static InterfaceC1131710fRm d;
    public static int e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status ACTIVATED;
        public static final Status NON_ACTIVATED;
        public static final Status UNKNOWN;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("UNKNOWN", 0);
            UNKNOWN = status;
            Status status2 = new Status("ACTIVATED", 1);
            ACTIVATED = status2;
            Status status3 = new Status("NON_ACTIVATED", 2);
            NON_ACTIVATED = status3;
            Status[] statusArr = {status, status2, status3};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    public final boolean LJJIJL() {
        IComplianceBusinessService iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iComplianceBusinessServiceLIZ, "getService(...)");
        if (b != Status.ACTIVATED || iComplianceBusinessServiceLIZ.isGuestMode()) {
            return false;
        }
        return true;
    }

    static {
        Status status = Status.UNKNOWN;
        b = status;
        c = "";
        e = 20000;
        if (AccountProxyService.userService().isLogin()) {
            b = Status.ACTIVATED;
            c = C1143870flO.LIZ().LIZ.getString("float_pendat_active_status_UID", "");
        } else {
            b = status;
            c = "";
        }
    }

    @Override // X.InterfaceC1123930fFE
    public final void LLFF() throws JSONException {
        if (LJJIJL()) {
            C779860Ubl.LIZJ("FloatViewActiveStatusManager", "activatePendant isActivated");
            return;
        }
        LIZLLL(true, false);
        C1138670fd0 c1138670fd0 = C1138670fd0.LIZ;
        String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams("/luckycat/aweme/v1/widget/activation/process_bar", true);
        Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
        c1138670fd0.activeProgressBar(strAddCommonParams).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(647), 229), new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(648), 229));
    }

    public static void LJJJZ(int i) {
        e = i * 1000;
        IPendant iPendantLIZ = PendantFactoryImpl.LJII().LIZ("watchVideo");
        if (iPendantLIZ != null) {
            iPendantLIZ.updateTotalCount(e);
        }
    }

    public static void LIZLLL(boolean z, boolean z2) {
        if (z) {
            Status status = Status.ACTIVATED;
            if (status != b || z2) {
                b = status;
                InterfaceC1131710fRm interfaceC1131710fRm = d;
                if (interfaceC1131710fRm != null) {
                    interfaceC1131710fRm.LLZ();
                    return;
                }
                return;
            }
            return;
        }
        Status status2 = Status.NON_ACTIVATED;
        if (status2 == b && !z2) {
            return;
        }
        b = status2;
        InterfaceC1131710fRm interfaceC1131710fRm2 = d;
        if (interfaceC1131710fRm2 == null) {
            return;
        }
        interfaceC1131710fRm2.LLZ();
    }
}
