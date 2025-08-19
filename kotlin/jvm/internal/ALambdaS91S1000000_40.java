package kotlin.jvm.internal;

import X.C03QN;
import X.C20138913kG;
import X.C202606149h;
import X.C20277814Fx;
import X.C2200651Axo;
import X.C2309971FNg;
import X.InterfaceC20148213ll;
import Y.ACallableS10S2000000_40;
import bolts.Task;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListResponse;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeListCacheManager;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS91S1000000_40 extends Lambda implements Function1 {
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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1000000_40(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        C202606149h.LIZ.put(aLambdaS91S1000000_40.s0, (ECKolVideoListResponse) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(aLambdaS91S1000000_40.s0, ((C20138913kG) obj).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        CastUtils.LIZ.put(aLambdaS91S1000000_40.s0, (String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        InterfaceC20148213ll it = (InterfaceC20148213ll) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ(aLambdaS91S1000000_40.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        C2200651Axo it = (C2200651Axo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!Intrinsics.areEqual(String.valueOf(it.LJFF()), aLambdaS91S1000000_40.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        Map monitorShow = (Map) obj;
        Intrinsics.checkNotNullParameter(monitorShow, "$this$monitorShow");
        monitorShow.put("show_method", Integer.valueOf(C2309971FNg.LIZLLL(aLambdaS91S1000000_40.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        Map monitorShow = (Map) obj;
        Intrinsics.checkNotNullParameter(monitorShow, "$this$monitorShow");
        monitorShow.put("show_method", Integer.valueOf(C2309971FNg.LIZLLL(aLambdaS91S1000000_40.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        Map monitorShow = (Map) obj;
        Intrinsics.checkNotNullParameter(monitorShow, "$this$monitorShow");
        monitorShow.put("show_method", Integer.valueOf(C2309971FNg.LIZLLL(aLambdaS91S1000000_40.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        Map monitorShow = (Map) obj;
        Intrinsics.checkNotNullParameter(monitorShow, "$this$monitorShow");
        monitorShow.put("show_method", Integer.valueOf(C2309971FNg.LIZLLL(aLambdaS91S1000000_40.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        NoticeResponse rawData = (NoticeResponse) obj;
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        List<BaseNotice> list = rawData.items;
        if (list != null && C03QN.LIZ(list, new ALambdaS79S1000000_28(aLambdaS91S1000000_40.s0, 8))) {
            rawData.total--;
            Lazy lazy = NoticeListCacheManager.LIZ;
            Task.callInBackground(new ACallableS10S2000000_40(aLambdaS91S1000000_40.s0, 1));
        }
        return rawData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS91S1000000_40 aLambdaS91S1000000_40, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C20277814Fx c20277814FxLIZIZ = NoticeListCacheManager.LIZIZ();
        ALambdaS91S1000000_40 aLambdaS91S1000000_402 = new ALambdaS91S1000000_40(aLambdaS91S1000000_40.s0, 5);
        c20277814FxLIZIZ.getClass();
        NoticeResponse noticeResponseLIZIZ = c20277814FxLIZIZ.LIZIZ(iIntValue);
        if (noticeResponseLIZIZ != null) {
            aLambdaS91S1000000_402.invoke(noticeResponseLIZIZ);
            c20277814FxLIZIZ.LIZJ(iIntValue, noticeResponseLIZIZ);
        }
        return Unit.INSTANCE;
    }
}
