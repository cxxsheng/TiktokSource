package kotlin.jvm.internal;

import X.C1614780s0v;
import X.C941030aUE;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS15S0101100_32 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0101100_32 aLambdaS15S0101100_32, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("InRoomBannerManager", th);
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) aLambdaS15S0101100_32.l0;
        int i = aLambdaS15S0101100_32.i1;
        long j = aLambdaS15S0101100_32.j2;
        inRoomBannerManager.getClass();
        InRoomBannerManager.LJII(i, j, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S0101100_32 aLambdaS15S0101100_32, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("InRoomBannerManager", th);
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) aLambdaS15S0101100_32.l0;
        int i = aLambdaS15S0101100_32.i1;
        long j = aLambdaS15S0101100_32.j2;
        inRoomBannerManager.getClass();
        InRoomBannerManager.LJII(i, j, th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0101100_32 aLambdaS15S0101100_32, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        BehaviorSubject<C1614780s0v> behaviorSubject = ((InRoomBannerManager) aLambdaS15S0101100_32.l0).c;
        String str = c941030aUE.logId;
        long j = aLambdaS15S0101100_32.j2;
        T data = c941030aUE.data;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        behaviorSubject.onNext(new C1614780s0v(str, j, (BannerInRoomCollection) data, aLambdaS15S0101100_32.i1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0101100_32(InRoomBannerManager inRoomBannerManager, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = inRoomBannerManager;
        this.j2 = j;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0101100_32(InRoomBannerManager inRoomBannerManager, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = inRoomBannerManager;
        this.i1 = i;
        this.j2 = j;
    }
}
