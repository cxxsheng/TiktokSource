package com.ss.android.ugc.aweme.fund.redpacket.viewmodel;

import X.C0MRZ;
import android.util.LruCache;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageRequest;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS143S0101000_46;
import kotlin.jvm.internal.ALambdaS31S1101000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class RedPacketCoverManageViewModel extends ViewModel {
    public static final Lazy<LruCache<String, RedPacketCoverManageResponse>> d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(291));
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(342));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(292));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(450));

    public final NextLiveData<RedPacketCoverManageResponse> Yk1() {
        return (NextLiveData) this.b.getValue();
    }

    public final void al1(final String str, final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (StringsKt__StringsKt.isBlank(str)) {
            return;
        }
        RedPacketCoverManageResponse redPacketCoverManageResponse = d.getValue().get(str);
        if (redPacketCoverManageResponse != null && redPacketCoverManageResponse.LJJLIIIJLJLI() != null) {
            Yk1().setValue(redPacketCoverManageResponse);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final int status = RedPacketCoverManageRequest.OptType.DETAILS.getStatus();
        RedPacketCoverManageRequest redPacketCoverManageRequest = new RedPacketCoverManageRequest(str, status);
        RedPacketApi.Companion companion = RedPacketApi.LIZ;
        Function1<RedPacketCoverManageResponse, Unit> function1 = new Function1<RedPacketCoverManageResponse, Unit>() { // from class: com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel$getRedPacketCoverManage$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RedPacketCoverManageResponse redPacketCoverManageResponse2) {
                String videoAddr;
                RedPacketCoverManageResponse it = redPacketCoverManageResponse2;
                Intrinsics.checkNotNullParameter(it, "it");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRedPacketCoverManage response=");
                sb.append(it);
                sb.append(", &cost time =");
                sb.append(jCurrentTimeMillis2);
                C0MRZ.LIZJ("RedPacketCoverManageViewModel", StringBuilderCache.release(sb));
                it.LJJLL(Integer.valueOf(status));
                this.Yk1().setValue(it);
                Function1<String, Unit> function12 = callback;
                RedPacketCoverInfo redPacketCoverInfoLJJLIIIJLJLI = it.LJJLIIIJLJLI();
                if (redPacketCoverInfoLJJLIIIJLJLI != null) {
                    videoAddr = redPacketCoverInfoLJJLIIIJLJLI.getVideoAddr();
                } else {
                    videoAddr = null;
                }
                function12.invoke(videoAddr);
                if (it.LJJLIIIJLJLI() != null) {
                    RedPacketCoverManageViewModel.d.getValue().put(str, it);
                }
                return Unit.INSTANCE;
            }
        };
        ALambdaS143S0101000_46 aLambdaS143S0101000_46 = new ALambdaS143S0101000_46(this, status, 5);
        companion.getClass();
        RedPacketApi.Companion.LIZIZ(redPacketCoverManageRequest, function1, aLambdaS143S0101000_46);
    }

    public final void Zk1(int i, String str, boolean z) {
        RedPacketCoverManageResponse redPacketCoverManageResponse;
        if (str == null) {
            return;
        }
        if (i == RedPacketCoverManageRequest.OptType.DETAILS.getStatus() && z && (redPacketCoverManageResponse = d.getValue().get(str)) != null && redPacketCoverManageResponse.LJJLIIIJLJLI() != null) {
            Yk1().setValue(redPacketCoverManageResponse);
            return;
        }
        RedPacketCoverManageRequest redPacketCoverManageRequest = new RedPacketCoverManageRequest(str, i);
        ((LiveData) this.a.getValue()).setValue(redPacketCoverManageRequest);
        RedPacketApi.Companion companion = RedPacketApi.LIZ;
        ALambdaS31S1101000_46 aLambdaS31S1101000_46 = new ALambdaS31S1101000_46(i, this, str, 1);
        ALambdaS143S0101000_46 aLambdaS143S0101000_46 = new ALambdaS143S0101000_46(this, i, 4);
        companion.getClass();
        RedPacketApi.Companion.LIZIZ(redPacketCoverManageRequest, aLambdaS31S1101000_46, aLambdaS143S0101000_46);
    }
}
