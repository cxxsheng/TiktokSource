package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.model.api.GroupInfo;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class ALambdaS1S1100200_5 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1100200_5 aLambdaS1S1100200_5, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS1S1100200_5.s0;
        long j = aLambdaS1S1100200_5.j3;
        long j2 = aLambdaS1S1100200_5.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIJJ(str, true, j, j2, th);
        Function1 function1 = (Function1) aLambdaS1S1100200_5.l1;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11b0ca);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1100200_5 aLambdaS1S1100200_5, Object obj) {
        Observable<AbstractC19783912Ly> observableInviteGuestToKtvGroup;
        GroupInfo groupInfo = (GroupInfo) obj;
        if (groupInfo != null && (observableInviteGuestToKtvGroup = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).inviteGuestToKtvGroup(aLambdaS1S1100200_5.j2, KtExtFunsKt.parseLong(aLambdaS1S1100200_5.s0), aLambdaS1S1100200_5.s0, groupInfo.getId())) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableInviteGuestToKtvGroup.compose(new C945080aal());
            if (observableCompose != 0) {
                observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS9S1100100_5(aLambdaS1S1100200_5.j3, (KtvGroupViewModel) aLambdaS1S1100200_5.l1, aLambdaS1S1100200_5.s0, 1), 41), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5((KtvGroupViewModel) aLambdaS1S1100200_5.l1, aLambdaS1S1100200_5.j3, 88), 41));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:long), (r1 I:kotlin.jvm.internal.ALambdaS1S1100200_5) (LINE:84017159) kotlin.jvm.internal.ALambdaS1S1100200_5.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0009: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS1S1100200_5) (LINE:84017161) kotlin.jvm.internal.ALambdaS1S1100200_5.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS1S1100200_5(String str, String str2, long j, long j2, Function1<? super Boolean, Unit> function1) {
        long j3;
        Object obj;
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.j3 = str2;
        this.j2 = j3;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1100200_5(long j, String str, long j2, KtvGroupViewModel ktvGroupViewModel, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.j3 = j2;
        this.l1 = ktvGroupViewModel;
    }
}
