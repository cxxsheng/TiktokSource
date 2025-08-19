package kotlin.jvm.internal;

import X.C15AA;
import X.InterfaceC20350714dK;
import android.util.SparseArray;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageRepo;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class ALambdaS107S0110000_41 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS107S0110000_41 aLambdaS107S0110000_41, Object obj) {
        ((GeneralNoticeCacheManager) aLambdaS107S0110000_41.l0).LIZ((List) obj, aLambdaS107S0110000_41.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS107S0110000_41 aLambdaS107S0110000_41, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (aLambdaS107S0110000_41.z1 && baseResponse != null && baseResponse.error_code == 0) {
            SubscriptionMessageRepo subscriptionMessageRepo = (SubscriptionMessageRepo) aLambdaS107S0110000_41.l0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva = subscriptionMessageRepo.LIZ;
            if (keva != null) {
                keva.storeLong("key_set_mute_time", jCurrentTimeMillis);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS107S0110000_41 aLambdaS107S0110000_41, Object obj) {
        C15AA setState = (C15AA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AA.LIZ(setState, (SparseArray) aLambdaS107S0110000_41.l0, null, null, null, null, null, false, 0, aLambdaS107S0110000_41.z1, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS107S0110000_41 aLambdaS107S0110000_41, Object obj) {
        int i;
        int i2;
        String str;
        if (((Boolean) obj).booleanValue()) {
            if (aLambdaS107S0110000_41.z1) {
                i2 = 12;
                str = "open elder mode and try to reboot";
            } else {
                i2 = 22;
                str = "close elder mode and try to reboot";
            }
            ((InterfaceC20350714dK) aLambdaS107S0110000_41.l0).LIZIZ(i2, str);
        } else {
            if (aLambdaS107S0110000_41.z1) {
                i = 11;
            } else {
                i = 21;
            }
            ((InterfaceC20350714dK) aLambdaS107S0110000_41.l0).LIZ(-7, i, "user click cancel button of native dialog");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0110000_41(SparseArray sparseArray, SparseArray<NoticeSubscribeStruct> sparseArray2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = sparseArray;
        this.z1 = sparseArray2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0110000_41(GeneralNoticeCacheManager generalNoticeCacheManager, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeCacheManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0110000_41(boolean z, InterfaceC20350714dK interfaceC20350714dK, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = interfaceC20350714dK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0110000_41(boolean z, SubscriptionMessageRepo subscriptionMessageRepo, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = subscriptionMessageRepo;
    }
}
