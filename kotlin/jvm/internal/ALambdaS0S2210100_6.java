package kotlin.jvm.internal;

import X.C0CB2;
import X.C0CB7;
import X.C12M5;
import X.C1417120ms7;
import X.C1637570sbg;
import X.C300290Bj6;
import X.C309430Bxq;
import X.C945080aal;
import X.InterfaceC300310Bj8;
import X.InterfaceC313970CCi;
import Y.AConsumerS94S0100000_6;
import android.content.res.Resources;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS0S2210100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2210100_6 aLambdaS0S2210100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C309430Bxq.LJJIZ(((VoiceChatMuteManager) aLambdaS0S2210100_6.l3).i, th);
        InteractLinkFullLinkMonitor.LJJJJJ(System.currentTimeMillis() - aLambdaS0S2210100_6.j5, aLambdaS0S2210100_6.s1, th);
        C0CB7.LJLL(aLambdaS0S2210100_6.s1, aLambdaS0S2210100_6.s0, th);
        VoiceChatMuteManager voiceChatMuteManager = (VoiceChatMuteManager) aLambdaS0S2210100_6.l3;
        voiceChatMuteManager.g = false;
        if (!aLambdaS0S2210100_6.z4) {
            Iterator<InterfaceC313970CCi> it = voiceChatMuteManager.j.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().onMuteFailed(aLambdaS0S2210100_6.s1, th);
            }
            C0CB2 c0cb2 = (C0CB2) aLambdaS0S2210100_6.l2;
            if (c0cb2 != null) {
                c0cb2.onError(th);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2210100_6 aLambdaS0S2210100_6, Object obj) throws JSONException, Resources.NotFoundException {
        Throwable th = (Throwable) obj;
        new C1417120ms7(1, new ALambdaS74S0210000_6((C300290Bj6) aLambdaS0S2210100_6.l3, aLambdaS0S2210100_6.z4, (InterfaceC300310Bj8) null, 1), AFLambdaS302S0000000_6.get$arr$(154)).LIZJ(th);
        ((C300290Bj6) aLambdaS0S2210100_6.l3).LJII = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS0S2210100_6.j5;
        C0CB7.LJLLI(jCurrentTimeMillis, th);
        InteractLinkFullLinkMonitor.LJIIIZ(0, jCurrentTimeMillis, aLambdaS0S2210100_6.s1, aLambdaS0S2210100_6.s0, th);
        C300290Bj6 c300290Bj6 = (C300290Bj6) aLambdaS0S2210100_6.l3;
        c300290Bj6.getClass();
        if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 31011) {
            Single<C12M5<ILatestBanRecord>> latestBanRecord = ((LinkApi) LiveClient.get().getService(LinkApi.class)).getLatestBanRecord(13L);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            latestBanRecord.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c300290Bj6, 415), 199), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(135), 199));
        } else {
            ExceptionUtils.handleException(c300290Bj6.LIZIZ, th, R.string.__res_0x7f11a29d);
        }
        ((C300290Bj6) aLambdaS0S2210100_6.l3).LJI = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2210100_6(VoiceChatMuteManager voiceChatMuteManager, String str, long j, String str2, boolean z, C0CB2 c0cb2, int i) {
        super(1);
        this.$t = i;
        this.l3 = voiceChatMuteManager;
        this.s1 = str;
        this.j5 = j;
        this.s0 = str2;
        this.z4 = z;
        this.l2 = c0cb2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2210100_6(C300290Bj6 c300290Bj6, long j, String str, String str2, InterfaceC300310Bj8 interfaceC300310Bj8, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l3 = c300290Bj6;
        this.j5 = j;
        this.s1 = str;
        this.s0 = str2;
        this.z4 = z;
    }
}
