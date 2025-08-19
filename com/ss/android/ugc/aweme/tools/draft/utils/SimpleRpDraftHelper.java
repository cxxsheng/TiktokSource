package com.ss.android.ugc.aweme.tools.draft.utils;

import X.C1DRD;
import X.C426770Ghc;
import Y.ACListenerS239S0200000_3;
import Y.ACListenerS244S0200000_9;
import Y.AConsumerS97S0100000_9;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetMVListResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketApi;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS26S0200100_9;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.ALambdaS942S0100000_5;
import kotlin.jvm.internal.ALambdaS9S0300100_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SimpleRpDraftHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, AwemeDraft draft, Function2 onContinue, Function1 onCancel) {
        String couponId;
        String redPacketOrderId;
        RedPacketApi value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        RedPacketInfo redPacketInfoLJLLILLLL = draft.LJLLILLLL();
        if (redPacketInfoLJLLILLLL != null && (couponId = redPacketInfoLJLLILLLL.getCouponId()) != null && couponId.length() != 0) {
            String redPacketId = redPacketInfoLJLLILLLL.getRedPacketId();
            if ((redPacketId == null || redPacketId.length() == 0) && (redPacketOrderId = redPacketInfoLJLLILLLL.getRedPacketOrderId()) != null && redPacketOrderId.length() != 0) {
                ALambdaS889S0100000_5 aLambdaS889S0100000_5 = new ALambdaS889S0100000_5(onContinue, (Function2<? super GetMVListResponse, ? super Boolean, Unit>) 218);
                final ALambdaS89S0400000_9 aLambdaS89S0400000_9 = new ALambdaS89S0400000_9(context, (Context) redPacketInfoLJLLILLLL, (RedPacketInfo) onContinue, (Function2<? super String, ? super Boolean, Unit>) onCancel, (Function1<? super Throwable, Unit>) 18);
                long jCurrentTimeMillis = System.currentTimeMillis();
                RedPacketApi.Companion companion = RedPacketApi.LIZ;
                boolean zIsMicroGameSwitchOn = redPacketInfoLJLLILLLL.isMicroGameSwitchOn();
                final String couponId2 = redPacketInfoLJLLILLLL.getCouponId();
                final String redPacketOrderId2 = redPacketInfoLJLLILLLL.getRedPacketOrderId();
                new Object(couponId2, redPacketOrderId2) { // from class: X.0CV7
                    public final String LIZ;
                    public final String LIZIZ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0CV7)) {
                            return false;
                        }
                        C0CV7 c0cv7 = (C0CV7) obj;
                        return Intrinsics.areEqual(this.LIZ, c0cv7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cv7.LIZIZ);
                    }

                    public final int hashCode() {
                        String str = this.LIZ;
                        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                        String str2 = this.LIZIZ;
                        return iHashCode + (str2 != null ? str2.hashCode() : 0);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("QueryCouponStatusRequest(couponId=");
                        sb.append(this.LIZ);
                        sb.append(", redPacketOrderId=");
                        sb.append(this.LIZIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = couponId2;
                        this.LIZIZ = redPacketOrderId2;
                    }
                };
                ALambdaS26S0200100_9 aLambdaS26S0200100_9 = new ALambdaS26S0200100_9(redPacketInfoLJLLILLLL, (RedPacketInfo) aLambdaS889S0100000_5, (Function1<? super String, Unit>) jCurrentTimeMillis, 9L);
                Function1<Throwable, Unit> function1 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.utils.SimpleRpDraftHelper$queryCoupon$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable throwable = th;
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        aLambdaS89S0400000_9.invoke(throwable);
                        RedPacketMonitorHelper.LIZJ(10001, throwable.getMessage());
                        return Unit.INSTANCE;
                    }
                };
                companion.getClass();
                if (couponId2 != null && couponId2.length() != 0 && redPacketOrderId2 != null && redPacketOrderId2.length() != 0) {
                    if (zIsMicroGameSwitchOn) {
                        value = RedPacketApi.Companion.LIZJ.getValue();
                    } else {
                        value = RedPacketApi.Companion.LIZIZ.getValue();
                    }
                    Single.fromObservable(value.queryCouponStatus(couponId2, redPacketOrderId2, !zIsMicroGameSwitchOn ? 1 : 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) aLambdaS26S0200100_9, 57), new AConsumerS97S0100000_9((Function1) function1, 57));
                    return;
                }
                function1.invoke(new Throwable("params invalid"));
                return;
            }
            String redPacketId2 = redPacketInfoLJLLILLLL.getRedPacketId();
            if (redPacketId2 != null && redPacketId2.length() != 0) {
                ALambdaS942S0100000_5 aLambdaS942S0100000_5 = new ALambdaS942S0100000_5(onContinue, (Function2<? super String, ? super Boolean, Unit>) 5);
                final ALambdaS89S0400000_9 aLambdaS89S0400000_92 = new ALambdaS89S0400000_9(context, (Context) redPacketInfoLJLLILLLL, (RedPacketInfo) onContinue, (Function2<? super String, ? super Boolean, Unit>) onCancel, (Function1<? super Throwable, Unit>) 19);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                RedPacketApi.Companion companion2 = RedPacketApi.LIZ;
                boolean zIsMicroGameSwitchOn2 = redPacketInfoLJLLILLLL.isMicroGameSwitchOn();
                String redPacketId3 = redPacketInfoLJLLILLLL.getRedPacketId();
                ALambdaS9S0300100_9 aLambdaS9S0300100_9 = new ALambdaS9S0300100_9((Function1) aLambdaS89S0400000_92, (Function1<? super Throwable, Unit>) aLambdaS942S0100000_5, (Function2<? super String, ? super Boolean, Unit>) redPacketInfoLJLLILLLL, (RedPacketInfo) jCurrentTimeMillis2, 1L);
                Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.utils.SimpleRpDraftHelper$queryRp$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable throwable = th;
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        aLambdaS89S0400000_92.invoke(throwable);
                        RedPacketMonitorHelper.LIZ(2, 10001, throwable.getMessage());
                        return Unit.INSTANCE;
                    }
                };
                companion2.getClass();
                RedPacketApi.Companion.LIZ(redPacketId3, 2, zIsMicroGameSwitchOn2, aLambdaS9S0300100_9, function12);
                return;
            }
            onContinue.invoke(null, Boolean.FALSE);
        }
    }

    public static final void LIZIZ(Context context, RedPacketInfo redPacketInfo, Function2<? super String, ? super Boolean, Unit> function2, final Function1<? super Throwable, Unit> function1, final Throwable th) {
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = C426770Ghc.LIZ(R.string.__res_0x7f1138c6);
        c1drd.LIZIZ("继续", new ACListenerS244S0200000_9(redPacketInfo, function2, 4));
        c1drd.LIZ("取消", new ACListenerS239S0200000_3(function1, th, 10));
        c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.05y1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                function1.invoke(th);
            }
        };
        CreativeStyleDialogFactory.LIZ(context, 1502, c1drd).show();
    }
}
