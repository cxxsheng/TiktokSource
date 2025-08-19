package kotlin.jvm.internal;

import X.C0FV4;
import X.C389800F9z;
import X.InterfaceC390170FBk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeGetResponse;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean.SubscribeManageDetailResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean.SubscribePopResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ALambdaS4S1200100_8 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1200100_8 aLambdaS4S1200100_8, Object obj) {
        Throwable th = (Throwable) obj;
        String message = null;
        if (((Ref.BooleanRef) aLambdaS4S1200100_8.l2).element) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeGet: calledResponse, request: [serviceAccountId: ");
            sb.append(aLambdaS4S1200100_8.s0);
            sb.append("], throwable: [");
            if (th != null) {
                message = th.getMessage();
            }
            sb.append(message);
            sb.append(']');
            C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
        } else {
            C389800F9z.LIZJ(aLambdaS4S1200100_8.j3, "/aweme/v1/common/subscribe/get/", th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("subscribeGet: request: [serviceAccountId: ");
            sb2.append(aLambdaS4S1200100_8.s0);
            sb2.append("], throwable: [");
            if (th != null) {
                message = th.getMessage();
            }
            sb2.append(message);
            sb2.append(']');
            C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb2));
            InterfaceC390170FBk interfaceC390170FBk = (InterfaceC390170FBk) aLambdaS4S1200100_8.l1;
            if (interfaceC390170FBk != null) {
                interfaceC390170FBk.onFailure(th);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S1200100_8 aLambdaS4S1200100_8, Object obj) {
        Integer numValueOf;
        String str;
        String str2;
        ServiceAccount serviceAccountLJJLIIIJLJLI;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        SubscribeManageDetailResponse subscribeManageDetailResponse = (SubscribeManageDetailResponse) obj;
        ((Ref.BooleanRef) aLambdaS4S1200100_8.l2).element = true;
        C389800F9z.LIZLLL("/aweme/v1/common/subscribe/manage/detail/", subscribeManageDetailResponse, aLambdaS4S1200100_8.j3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeManageDetail: request: [serviceAccountId: ");
        sb.append(aLambdaS4S1200100_8.s0);
        sb.append("], response: [code: ");
        String id = null;
        if (subscribeManageDetailResponse != null) {
            numValueOf = Integer.valueOf(subscribeManageDetailResponse.status_code);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", msg: ");
        if (subscribeManageDetailResponse != null) {
            str = subscribeManageDetailResponse.status_msg;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", logId: ");
        if (subscribeManageDetailResponse != null && (serverTimeExtra = subscribeManageDetailResponse.extra) != null) {
            str2 = serverTimeExtra.logid;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", serviceAccountId: ");
        if (subscribeManageDetailResponse != null && (serviceAccountLJJLIIIJLJLI = subscribeManageDetailResponse.LJJLIIIJLJLI()) != null) {
            id = serviceAccountLJJLIIIJLJLI.getId();
        }
        sb.append(id);
        sb.append(']');
        C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
        InterfaceC390170FBk interfaceC390170FBk = (InterfaceC390170FBk) aLambdaS4S1200100_8.l1;
        if (interfaceC390170FBk != null) {
            interfaceC390170FBk.onSuccess(subscribeManageDetailResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S1200100_8 aLambdaS4S1200100_8, Object obj) {
        Throwable th = (Throwable) obj;
        String message = null;
        if (((Ref.BooleanRef) aLambdaS4S1200100_8.l2).element) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeManageDetail: calledResponse, request: [serviceAccountId: ");
            sb.append(aLambdaS4S1200100_8.s0);
            sb.append("], throwable: [");
            if (th != null) {
                message = th.getMessage();
            }
            sb.append(message);
            sb.append(']');
            C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
        } else {
            C389800F9z.LIZJ(aLambdaS4S1200100_8.j3, "/aweme/v1/common/subscribe/manage/detail/", th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("subscribeManageDetail: request: [serviceAccountId: ");
            sb2.append(aLambdaS4S1200100_8.s0);
            sb2.append("], throwable: [");
            if (th != null) {
                message = th.getMessage();
            }
            sb2.append(message);
            sb2.append(']');
            C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb2));
            InterfaceC390170FBk interfaceC390170FBk = (InterfaceC390170FBk) aLambdaS4S1200100_8.l1;
            if (interfaceC390170FBk != null) {
                interfaceC390170FBk.onFailure(th);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS4S1200100_8 aLambdaS4S1200100_8, Object obj) {
        Throwable th = (Throwable) obj;
        String message = null;
        if (((Ref.BooleanRef) aLambdaS4S1200100_8.l2).element) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribePopGet: calledResponse, request: [popId: ");
            sb.append(aLambdaS4S1200100_8.s0);
            sb.append("], throwable: [");
            if (th != null) {
                message = th.getMessage();
            }
            sb.append(message);
            sb.append(']');
            C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
        } else {
            C389800F9z.LIZJ(aLambdaS4S1200100_8.j3, "/aweme/v1/common/subscribe/pop/get/", th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("subscribePopGet: request: [popId: ");
            sb2.append(aLambdaS4S1200100_8.s0);
            sb2.append("], throwable: [");
            if (th != null) {
                message = th.getMessage();
            }
            sb2.append(message);
            sb2.append(']');
            C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb2));
            InterfaceC390170FBk interfaceC390170FBk = (InterfaceC390170FBk) aLambdaS4S1200100_8.l1;
            if (interfaceC390170FBk != null) {
                interfaceC390170FBk.onFailure(th);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1200100_8 aLambdaS4S1200100_8, Object obj) {
        Integer numValueOf;
        String str;
        String str2;
        List<ServiceAccount> listLJJLIIIJLJLI;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        SubscribeGetResponse subscribeGetResponse = (SubscribeGetResponse) obj;
        ((Ref.BooleanRef) aLambdaS4S1200100_8.l2).element = true;
        C389800F9z.LIZLLL("/aweme/v1/common/subscribe/get/", subscribeGetResponse, aLambdaS4S1200100_8.j3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeGet: request: [serviceAccountId: ");
        sb.append(aLambdaS4S1200100_8.s0);
        sb.append("], response: [code: ");
        Integer numValueOf2 = null;
        if (subscribeGetResponse != null) {
            numValueOf = Integer.valueOf(subscribeGetResponse.status_code);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", msg: ");
        if (subscribeGetResponse != null) {
            str = subscribeGetResponse.status_msg;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", logId: ");
        if (subscribeGetResponse != null && (serverTimeExtra = subscribeGetResponse.extra) != null) {
            str2 = serverTimeExtra.logid;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", size: ");
        if (subscribeGetResponse != null && (listLJJLIIIJLJLI = subscribeGetResponse.LJJLIIIJLJLI()) != null) {
            numValueOf2 = Integer.valueOf(listLJJLIIIJLJLI.size());
        }
        sb.append(numValueOf2);
        sb.append(']');
        C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
        InterfaceC390170FBk interfaceC390170FBk = (InterfaceC390170FBk) aLambdaS4S1200100_8.l1;
        if (interfaceC390170FBk != null) {
            interfaceC390170FBk.onSuccess(subscribeGetResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS4S1200100_8 aLambdaS4S1200100_8, Object obj) {
        Integer numValueOf;
        String str;
        String str2;
        String id;
        SubscribePop subscribePopLJJLIIIJLJLI;
        SubscribePop subscribePopLJJLIIIJLJLI2;
        ServiceAccount serviceAccount;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        SubscribePopResponse subscribePopResponse = (SubscribePopResponse) obj;
        ((Ref.BooleanRef) aLambdaS4S1200100_8.l2).element = true;
        C389800F9z.LIZLLL("/aweme/v1/common/subscribe/pop/get/", subscribePopResponse, aLambdaS4S1200100_8.j3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribePopGet: request: [popId: ");
        sb.append(aLambdaS4S1200100_8.s0);
        sb.append("], response: [code: ");
        Integer numValueOf2 = null;
        if (subscribePopResponse != null) {
            numValueOf = Integer.valueOf(subscribePopResponse.status_code);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", msg: ");
        if (subscribePopResponse != null) {
            str = subscribePopResponse.status_msg;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", logId: ");
        if (subscribePopResponse != null && (serverTimeExtra = subscribePopResponse.extra) != null) {
            str2 = serverTimeExtra.logid;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", serviceAccountId: ");
        if (subscribePopResponse != null && (subscribePopLJJLIIIJLJLI2 = subscribePopResponse.LJJLIIIJLJLI()) != null && (serviceAccount = subscribePopLJJLIIIJLJLI2.getServiceAccount()) != null) {
            id = serviceAccount.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append(", popType: ");
        if (subscribePopResponse != null && (subscribePopLJJLIIIJLJLI = subscribePopResponse.LJJLIIIJLJLI()) != null) {
            numValueOf2 = Integer.valueOf(subscribePopLJJLIIIJLJLI.getPopType());
        }
        sb.append(numValueOf2);
        sb.append(']');
        C0FV4.LIZIZ("CommonSubscribeApi", StringBuilderCache.release(sb));
        InterfaceC390170FBk interfaceC390170FBk = (InterfaceC390170FBk) aLambdaS4S1200100_8.l1;
        if (interfaceC390170FBk != null) {
            interfaceC390170FBk.onSuccess(subscribePopResponse);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS4S1200100_8) (LINE:84017161) kotlin.jvm.internal.ALambdaS4S1200100_8.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS4S1200100_8(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, String str, long j, InterfaceC390170FBk<SubscribeGetResponse> interfaceC390170FBk) {
        Object obj;
        super(1);
        this.$t = interfaceC390170FBk;
        this.l2 = booleanRef;
        this.s0 = booleanRef2;
        this.j3 = str;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS4S1200100_8) (LINE:84082695) kotlin.jvm.internal.ALambdaS4S1200100_8.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS4S1200100_8(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, long j, String str, InterfaceC390170FBk<SubscribeGetResponse> interfaceC390170FBk) {
        String str2;
        super(1);
        this.$t = interfaceC390170FBk;
        this.l2 = booleanRef;
        this.j3 = booleanRef2;
        this.s0 = str2;
        this.l1 = str;
    }
}
