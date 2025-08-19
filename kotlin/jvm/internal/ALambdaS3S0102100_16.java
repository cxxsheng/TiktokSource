package kotlin.jvm.internal;

import X.C0ROO;
import X.C0TWZ;
import X.InterfaceC705870Rfi;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS3S0102100_16 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public long j3;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0102100_16 aLambdaS3S0102100_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.param("hit_cache", ((C0ROO) aLambdaS3S0102100_16.l0).LIZLLL);
        monitor.param(PushMessageHelper.MESSAGE_TYPE, aLambdaS3S0102100_16.i1);
        int i = aLambdaS3S0102100_16.i2;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    monitor.LIZIZ("apply_failed", "apply");
                }
            } else {
                monitor.LIZIZ("download_failed", "download");
            }
        } else {
            monitor.step("apply_prop_finish", Long.valueOf(aLambdaS3S0102100_16.j3));
            monitor.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0102100_16 aLambdaS3S0102100_16, Object obj) {
        String desc;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        LivePhotoMode livePhotoModeLIZLLL = C0TWZ.LIZLLL(aLambdaS3S0102100_16.i1);
        String desc2 = null;
        if (livePhotoModeLIZLLL != null) {
            desc = livePhotoModeLIZLLL.getDesc();
        } else {
            desc = null;
        }
        creativeMobEvent.appendParam("from_status", desc);
        LivePhotoMode livePhotoModeLIZLLL2 = C0TWZ.LIZLLL(aLambdaS3S0102100_16.i2);
        if (livePhotoModeLIZLLL2 != null) {
            desc2 = livePhotoModeLIZLLL2.getDesc();
        }
        creativeMobEvent.appendParam("to_status", desc2);
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS3S0102100_16.l0).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS3S0102100_16.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_method", ((CreationData) aLambdaS3S0102100_16.l0).getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("shoot_enter_from", ((CreationData) aLambdaS3S0102100_16.l0).getEditReportModel().getShootEnterMethod());
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS3S0102100_16.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("duration", aLambdaS3S0102100_16.j3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0102100_16(C0ROO c0roo, int i, int i2, long j, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = c0roo;
        this.i1 = i;
        this.i2 = i2;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0102100_16(int i, int i2, CreationData creationData, long j, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = creationData;
        this.j3 = j;
    }
}
