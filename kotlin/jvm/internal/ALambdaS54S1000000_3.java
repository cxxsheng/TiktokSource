package kotlin.jvm.internal;

import X.C06ZD;
import X.C1636206Mb;
import X.C1678306aw;
import X.InterfaceC1927007Zx;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS54S1000000_3 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S1000000_3(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S1000000_3 aLambdaS54S1000000_3, Object obj) {
        C1678306aw it = (C1678306aw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ(aLambdaS54S1000000_3.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS54S1000000_3 aLambdaS54S1000000_3, Object obj) {
        ILiveRoomController controller = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(controller, "controller");
        controller.onSpecificViewAttached(aLambdaS54S1000000_3.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS54S1000000_3 aLambdaS54S1000000_3, Object obj) {
        C06ZD it = (C06ZD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ(aLambdaS54S1000000_3.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS54S1000000_3 aLambdaS54S1000000_3, Object obj) {
        InterfaceC1927007Zx l = (InterfaceC1927007Zx) obj;
        Intrinsics.checkNotNullParameter(l, "l");
        l.LIZJ(aLambdaS54S1000000_3.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S1000000_3 aLambdaS54S1000000_3, Object obj) {
        boolean z;
        IUser iUser = (IUser) obj;
        if (iUser != null && UserIdCompat.Companion.compareEqual(iUser.getIdString(), aLambdaS54S1000000_3.s0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS54S1000000_3 aLambdaS54S1000000_3, Object obj) {
        String itemId = (String) obj;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return Boolean.valueOf(Intrinsics.areEqual(itemId, aLambdaS54S1000000_3.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS54S1000000_3 aLambdaS54S1000000_3, Object obj) {
        ILiveRoomController controller = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(controller, "controller");
        controller.onSpecificWidgetLoadFinished(aLambdaS54S1000000_3.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CMD_SPECIFIC_WIDGET_LOADED ");
        sb.append(C1636206Mb.LIZ(aLambdaS54S1000000_3.s0));
        ALogger.i("【widget】", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
