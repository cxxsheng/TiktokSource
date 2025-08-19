package com.ss.android.ugc.aweme.fund.redpacket.viewmodel;

import X.C0MRZ;
import X.C1AYN;
import X.C1AYO;
import X.C2185271AXq;
import X.C568800MCl;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS10S2100100_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketChatViewModel extends ViewModel {
    public static final /* synthetic */ int j = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(448));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(446));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(447));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(289));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(445));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(288));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(444));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(290));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(449));

    public final NextLiveData<Boolean> al1() {
        return (NextLiveData) this.b.getValue();
    }

    public final NextLiveData<Boolean> bl1() {
        return (NextLiveData) this.c.getValue();
    }

    public final NextLiveData<Boolean> cl1() {
        return (NextLiveData) this.a.getValue();
    }

    public final boolean isLoading() {
        return Intrinsics.areEqual(al1().getValue(), Boolean.TRUE);
    }

    public final boolean isViewValid() {
        return !Intrinsics.areEqual(cl1().getValue(), Boolean.FALSE);
    }

    public final void Yk1(String str, String str2) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C0MRZ.LIZIZ("RedPacketChatViewModel", "getRedPacketDetail oderNumber invalid");
            ((LiveData) this.g.getValue()).setValue(new IllegalArgumentException("getRedPacketDetail oderNumber invalid"));
            return;
        }
        Boolean value = al1().getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            C0MRZ.LIZIZ("RedPacketChatViewModel", "getRedPacketDetail loading");
            return;
        }
        al1().setValue(bool);
        long jCurrentTimeMillis = System.currentTimeMillis();
        RedPacketApi.Companion companion = RedPacketApi.LIZ;
        ALambdaS10S2100100_46 aLambdaS10S2100100_46 = new ALambdaS10S2100100_46(this, str, jCurrentTimeMillis, str2, 0);
        ALambdaS10S2100100_46 aLambdaS10S2100100_462 = new ALambdaS10S2100100_46(this, str, jCurrentTimeMillis, str2, 1);
        companion.getClass();
        RedPacketApi.Companion.LIZJ(str, 0L, aLambdaS10S2100100_46, aLambdaS10S2100100_462);
    }

    public final void Zk1(String str, String str2) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C0MRZ.LIZIZ("RedPacketChatViewModel", "getRedPacketInfo oderNumber invalid");
            ((LiveData) this.e.getValue()).setValue(new IllegalArgumentException("getRedPacketInfo oderNumber invalid"));
            return;
        }
        Boolean value = al1().getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            C0MRZ.LIZIZ("RedPacketChatViewModel", "getRedPacketInfo loading");
            return;
        }
        al1().setValue(bool);
        long jCurrentTimeMillis = System.currentTimeMillis();
        RedPacketApi.Companion companion = RedPacketApi.LIZ;
        ALambdaS10S2100100_46 aLambdaS10S2100100_46 = new ALambdaS10S2100100_46(this, str, jCurrentTimeMillis, str2, 2);
        ALambdaS10S2100100_46 aLambdaS10S2100100_462 = new ALambdaS10S2100100_46(this, str, jCurrentTimeMillis, str2, 3);
        companion.getClass();
        if (str.length() == 0) {
            aLambdaS10S2100100_462.invoke(new IllegalArgumentException("RedPacketApi order number cannot be empty"));
        } else {
            Single.fromObservable(RedPacketApi.Companion.LIZ().getRedPacketInfo(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS10S2100100_46, 68), new AConsumerS133S0100000_46((Function1) aLambdaS10S2100100_462, 68));
        }
    }

    public final void el1(String str, String str2) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C0MRZ.LIZIZ("RedPacketChatViewModel", "promotionPreConsult oderNumber invalid");
            ((LiveData) this.i.getValue()).setValue(new IllegalArgumentException("promotionPreConsult oderNumber invalid"));
            return;
        }
        Boolean value = al1().getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            C0MRZ.LIZIZ("RedPacketChatViewModel", "promotionPreConsult loading");
            return;
        }
        al1().setValue(bool);
        long jCurrentTimeMillis = System.currentTimeMillis();
        RedPacketApi.Companion companion = RedPacketApi.LIZ;
        ALambdaS10S2100100_46 aLambdaS10S2100100_46 = new ALambdaS10S2100100_46(this, str, jCurrentTimeMillis, str2, 4);
        ALambdaS10S2100100_46 aLambdaS10S2100100_462 = new ALambdaS10S2100100_46(this, str, jCurrentTimeMillis, str2, 5);
        companion.getClass();
        if (str.length() == 0) {
            aLambdaS10S2100100_462.invoke(new IllegalArgumentException("promotionPreConsult order number cannot be empty"));
        } else {
            Single.fromObservable(RedPacketApi.Companion.LIZ().promotionPreConsult(str, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS10S2100100_46, 68), new AConsumerS133S0100000_46((Function1) aLambdaS10S2100100_462, 68));
        }
    }

    public final void dl1(BaseResponse baseResponse, RedPacketInfo redPacketInfo, String str, String str2, long j2, String str3, int i, String str4) {
        C2185271AXq c2185271AXqLJJLIIJ;
        String strLIZJ;
        int i2;
        int i3;
        String str5;
        RedPacketInfoResponse redPacketInfoResponse = (RedPacketInfoResponse) ((LiveData) this.d.getValue()).getValue();
        if (redPacketInfoResponse != null) {
            c2185271AXqLJJLIIJ = redPacketInfoResponse.LJJLIIJ();
        } else {
            c2185271AXqLJJLIIJ = null;
        }
        C1AYO c1ayo = new C1AYO(redPacketInfo, str2, str3);
        if (c2185271AXqLJJLIIJ == null || (strLIZJ = c2185271AXqLJJLIIJ.LIZJ()) == null) {
            strLIZJ = "";
        }
        c1ayo.LJIJ = C568800MCl.LJIIIIZZ(strLIZJ);
        c1ayo.LJIJJ = i;
        int i4 = -1;
        if (baseResponse != null) {
            i2 = baseResponse.status_code;
        } else {
            i2 = -1;
        }
        c1ayo.LJIL = i2;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("url", str);
        pairArr[1] = TuplesKt.to("cost_duration", Long.valueOf(j2));
        if (baseResponse != null) {
            i3 = baseResponse.status_code;
        } else {
            i3 = -1;
        }
        pairArr[2] = TuplesKt.to("status_code", Integer.valueOf(i3));
        if (baseResponse == null || (str5 = baseResponse.status_msg) == null) {
            str5 = "";
        }
        pairArr[3] = TuplesKt.to("status_msg", str5);
        pairArr[4] = TuplesKt.to("biz_code", Integer.valueOf(i));
        if (str4 == null) {
            str4 = "";
        }
        pairArr[5] = TuplesKt.to("biz_msg", str4);
        if (baseResponse != null) {
            i4 = baseResponse.error_code;
        }
        pairArr[6] = TuplesKt.to("error_code", Integer.valueOf(i4));
        pairArr[7] = TuplesKt.to("platform", "android");
        C1AYN.LJIJI("wallet_rd_redpacket_request_result", c1ayo, MapsKt__MapsKt.mapOf(pairArr));
    }
}
