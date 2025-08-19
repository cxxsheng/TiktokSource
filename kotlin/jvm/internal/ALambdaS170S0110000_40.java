package kotlin.jvm.internal;

import X.C20187213s3;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeUIExt;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes36.dex */
public class ALambdaS170S0110000_40 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S0110000_40(boolean z, OfflineModeUIExt offlineModeUIExt, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = offlineModeUIExt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S0110000_40(boolean z, OfflineModeSettingDialog offlineModeSettingDialog, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = offlineModeSettingDialog;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS170S0110000_40 aLambdaS170S0110000_40, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        if (aLambdaS170S0110000_40.z1) {
            ((OfflineModeSettingDialog) aLambdaS170S0110000_40.l0).flowChangeToPauseView();
        }
        OfflineReportEvent.LJJIIZI = 3;
        OfflineReportEvent.LIZIZ(3);
        OfflineModeCacheVideoManager.LIZ().LJIIIZ(true);
        dialogInterface.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS170S0110000_40 aLambdaS170S0110000_40, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        OfflineReportEvent.LJJIIZI = 4;
        OfflineReportEvent.LIZIZ(4);
        if (!aLambdaS170S0110000_40.z1) {
            ((OfflineModeSettingDialog) aLambdaS170S0110000_40.l0).cacheClickAction2();
        } else {
            OfflineModeCacheVideoManager.LIZ().LJIIJJI();
            OfflineReportEvent.LJI(4);
            ((OfflineModeSettingDialog) aLambdaS170S0110000_40.l0).updateCacheButtonView();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS170S0110000_40 aLambdaS170S0110000_40, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        OfflineModeCacheVideoManager.LIZ().LIZLLL(false);
        if (aLambdaS170S0110000_40.z1) {
            ((OfflineModeUIExt) aLambdaS170S0110000_40.l0).noAgreeLicense();
        }
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        OfflineReportEvent.LIZIZ(3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS170S0110000_40 aLambdaS170S0110000_40, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        if (aLambdaS170S0110000_40.z1) {
            ((OfflineModeUIExt) aLambdaS170S0110000_40.l0).refreshAuto();
        } else {
            OfflineModeCacheVideoManager.LIZ().LJJ();
        }
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        OfflineReportEvent.LIZIZ(4);
        return Unit.INSTANCE;
    }
}
