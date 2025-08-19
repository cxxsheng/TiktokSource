package kotlin.jvm.internal;

import X.C0MRZ;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketPreConsultResponse;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS10S2100100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S2100100_46 aLambdaS10S2100100_46, Object obj) {
        RedPacketDetailResponse it = (RedPacketDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketDetail: response=");
        sb.append(it);
        C0MRZ.LIZJ("RedPacketChatViewModel", StringBuilderCache.release(sb));
        ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).al1().setValue(Boolean.FALSE);
        ((LiveData) ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).f.getValue()).setValue(it);
        RedPacketChatViewModel redPacketChatViewModel = (RedPacketChatViewModel) aLambdaS10S2100100_46.l2;
        RedPacketInfo redPacketInfoLJJZZI = it.LJJZZI();
        String str = aLambdaS10S2100100_46.s1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S2100100_46.j3;
        String str2 = aLambdaS10S2100100_46.s0;
        if (str2 == null) {
            str2 = "";
        }
        redPacketChatViewModel.dl1(it, redPacketInfoLJJZZI, "/aweme/v1/im/redpacket/detail/", str, jCurrentTimeMillis, str2, it.LJJLIIIJLJLI(), it.getBizMsg());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S2100100_46 aLambdaS10S2100100_46, Object obj) {
        ApiServerException apiServerException;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketDetail: error=");
        sb.append(it.getMessage());
        sb.append(", response=");
        String response = null;
        if ((it instanceof ApiServerException) && (apiServerException = (ApiServerException) it) != null) {
            response = apiServerException.getResponse();
        }
        sb.append(response);
        C0MRZ.LIZIZ("RedPacketChatViewModel", StringBuilderCache.release(sb));
        ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).al1().setValue(Boolean.FALSE);
        ((LiveData) ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).g.getValue()).setValue(it);
        RedPacketChatViewModel redPacketChatViewModel = (RedPacketChatViewModel) aLambdaS10S2100100_46.l2;
        String str = aLambdaS10S2100100_46.s1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S2100100_46.j3;
        String str2 = aLambdaS10S2100100_46.s0;
        if (str2 == null) {
            str2 = "";
        }
        redPacketChatViewModel.dl1(null, null, "/aweme/v1/im/redpacket/detail/", str, jCurrentTimeMillis, str2, -1, it.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S2100100_46 aLambdaS10S2100100_46, Object obj) {
        RedPacketInfoResponse it = (RedPacketInfoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketInfo: response=");
        sb.append(it);
        C0MRZ.LIZJ("RedPacketChatViewModel", StringBuilderCache.release(sb));
        ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).al1().setValue(Boolean.FALSE);
        ((LiveData) ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).d.getValue()).setValue(it);
        RedPacketChatViewModel redPacketChatViewModel = (RedPacketChatViewModel) aLambdaS10S2100100_46.l2;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ = it.LJJLIIIJLLLLLLLZ();
        String str = aLambdaS10S2100100_46.s1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S2100100_46.j3;
        String str2 = aLambdaS10S2100100_46.s0;
        if (str2 == null) {
            str2 = "";
        }
        redPacketChatViewModel.dl1(it, redPacketInfoLJJLIIIJLLLLLLLZ, "/aweme/v1/im/redpacket/info/", str, jCurrentTimeMillis, str2, it.LJJLIIIJLJLI(), it.getBizMsg());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS10S2100100_46 aLambdaS10S2100100_46, Object obj) {
        ApiServerException apiServerException;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketInfo: error=");
        sb.append(it.getMessage());
        sb.append(", response=");
        String response = null;
        if ((it instanceof ApiServerException) && (apiServerException = (ApiServerException) it) != null) {
            response = apiServerException.getResponse();
        }
        sb.append(response);
        C0MRZ.LIZIZ("RedPacketChatViewModel", StringBuilderCache.release(sb));
        ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).al1().setValue(Boolean.FALSE);
        ((LiveData) ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).e.getValue()).setValue(it);
        RedPacketChatViewModel redPacketChatViewModel = (RedPacketChatViewModel) aLambdaS10S2100100_46.l2;
        String str = aLambdaS10S2100100_46.s1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S2100100_46.j3;
        String str2 = aLambdaS10S2100100_46.s0;
        if (str2 == null) {
            str2 = "";
        }
        redPacketChatViewModel.dl1(null, null, "/aweme/v1/im/redpacket/info/", str, jCurrentTimeMillis, str2, -1, it.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS10S2100100_46 aLambdaS10S2100100_46, Object obj) {
        RedPacketPreConsultResponse it = (RedPacketPreConsultResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("promotionPreConsult: response=");
        sb.append(it);
        C0MRZ.LIZJ("RedPacketChatViewModel", StringBuilderCache.release(sb));
        ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).al1().setValue(Boolean.FALSE);
        ((LiveData) ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).h.getValue()).setValue(it);
        RedPacketChatViewModel redPacketChatViewModel = (RedPacketChatViewModel) aLambdaS10S2100100_46.l2;
        String str = aLambdaS10S2100100_46.s1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S2100100_46.j3;
        String str2 = aLambdaS10S2100100_46.s0;
        if (str2 == null) {
            str2 = "";
        }
        redPacketChatViewModel.dl1(it, null, "/aweme/v1/assets/promotion/pre_consult", str, jCurrentTimeMillis, str2, it.LJJLIIIJLJLI(), it.getBizMsg());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS10S2100100_46 aLambdaS10S2100100_46, Object obj) {
        ApiServerException apiServerException;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("promotionPreConsult: error=");
        sb.append(it.getMessage());
        sb.append(", response=");
        String response = null;
        if ((it instanceof ApiServerException) && (apiServerException = (ApiServerException) it) != null) {
            response = apiServerException.getResponse();
        }
        sb.append(response);
        C0MRZ.LIZIZ("RedPacketChatViewModel", StringBuilderCache.release(sb));
        ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).al1().setValue(Boolean.FALSE);
        ((LiveData) ((RedPacketChatViewModel) aLambdaS10S2100100_46.l2).i.getValue()).setValue(it);
        RedPacketChatViewModel redPacketChatViewModel = (RedPacketChatViewModel) aLambdaS10S2100100_46.l2;
        String str = aLambdaS10S2100100_46.s1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S2100100_46.j3;
        String str2 = aLambdaS10S2100100_46.s0;
        if (str2 == null) {
            str2 = "";
        }
        redPacketChatViewModel.dl1(null, null, "/aweme/v1/assets/promotion/pre_consult", str, jCurrentTimeMillis, str2, -1, it.getMessage());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S2100100_46(RedPacketChatViewModel redPacketChatViewModel, String str, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = redPacketChatViewModel;
        this.s1 = str;
        this.j3 = j;
        this.s0 = str2;
    }
}
