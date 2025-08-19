package kotlin.jvm.internal;

import X.C0FV4;
import X.C389800F9z;
import X.InterfaceC390170FBk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean.SubscribeManageResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ALambdaS25S0200100_8 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0200100_8 aLambdaS25S0200100_8, Object obj) {
        Throwable th = (Throwable) obj;
        String message = null;
        if (((Ref.BooleanRef) aLambdaS25S0200100_8.l1).element) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeManage: calledResponse, throwable: [");
            if (th != null) {
                message = th.getMessage();
            }
            sb.append(message);
            sb.append(']');
            C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
        } else {
            C389800F9z.LIZJ(aLambdaS25S0200100_8.j2, "/aweme/v1/common/subscribe/manage/", th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("subscribeManage: throwable: [");
            if (th != null) {
                message = th.getMessage();
            }
            sb2.append(message);
            sb2.append(']');
            C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb2));
            InterfaceC390170FBk interfaceC390170FBk = (InterfaceC390170FBk) aLambdaS25S0200100_8.l0;
            if (interfaceC390170FBk != null) {
                interfaceC390170FBk.onFailure(th);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S0200100_8 aLambdaS25S0200100_8, Object obj) {
        Integer numValueOf;
        String str;
        String str2;
        Integer numValueOf2;
        List<ServiceAccount> listLJJLIIIJLLLLLLLZ;
        List<ServiceAccount> listLJJLIIIJLJLI;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        SubscribeManageResponse subscribeManageResponse = (SubscribeManageResponse) obj;
        ((Ref.BooleanRef) aLambdaS25S0200100_8.l1).element = true;
        C389800F9z.LIZLLL("/aweme/v1/common/subscribe/manage/", subscribeManageResponse, aLambdaS25S0200100_8.j2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeManage: response: [code: ");
        Integer numValueOf3 = null;
        if (subscribeManageResponse != null) {
            numValueOf = Integer.valueOf(subscribeManageResponse.status_code);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", msg: ");
        if (subscribeManageResponse != null) {
            str = subscribeManageResponse.status_msg;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", logId: ");
        if (subscribeManageResponse != null && (serverTimeExtra = subscribeManageResponse.extra) != null) {
            str2 = serverTimeExtra.logid;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", size: ");
        if (subscribeManageResponse != null && (listLJJLIIIJLJLI = subscribeManageResponse.LJJLIIIJLJLI()) != null) {
            numValueOf2 = Integer.valueOf(listLJJLIIIJLJLI.size());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", thirdPartySize: ");
        if (subscribeManageResponse != null && (listLJJLIIIJLLLLLLLZ = subscribeManageResponse.LJJLIIIJLLLLLLLZ()) != null) {
            numValueOf3 = Integer.valueOf(listLJJLIIIJLLLLLLLZ.size());
        }
        sb.append(numValueOf3);
        sb.append(']');
        C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
        InterfaceC390170FBk interfaceC390170FBk = (InterfaceC390170FBk) aLambdaS25S0200100_8.l0;
        if (interfaceC390170FBk != null) {
            interfaceC390170FBk.onSuccess(subscribeManageResponse);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS25S0200100_8) (LINE:67239943) kotlin.jvm.internal.ALambdaS25S0200100_8.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS25S0200100_8(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, long j, InterfaceC390170FBk<SubscribeManageResponse> interfaceC390170FBk) {
        Object obj;
        super(1);
        this.$t = interfaceC390170FBk;
        this.l1 = booleanRef;
        this.j2 = booleanRef2;
        this.l0 = obj;
    }
}
