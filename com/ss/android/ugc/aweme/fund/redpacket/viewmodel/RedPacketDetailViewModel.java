package com.ss.android.ugc.aweme.fund.redpacket.viewmodel;

import X.C0MRZ;
import X.C1754270vdu;
import X.C1AY4;
import X.C1AYD;
import X.C1AYO;
import X.C2185261AXp;
import X.C2185271AXq;
import X.C2185381AYb;
import X.C568800MCl;
import X.InterfaceC1829040xaV;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.DynamicMobTrackInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS3S1210100_46;
import kotlin.jvm.internal.ALambdaS68S0100100_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public class RedPacketDetailViewModel extends RedPacketViewModel<InterfaceC1829040xaV> {
    public static final /* synthetic */ int u = 0;
    public long h;
    public boolean i;
    public boolean s;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(293));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(295));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(457));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(453));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10306m = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(455));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(451));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(294));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(454));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(456));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(452));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10307t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 678));

    public final NextLiveData<RedPacketDetailResponse> ql1() {
        return (NextLiveData) this.g.getValue();
    }

    public final void tl1() {
        if (isLoading()) {
            C0MRZ.LIZIZ("RedPacketDetailViewModel", "loadMoreDetailInfo loading now");
            return;
        }
        fl1();
        long jCurrentTimeMillis = System.currentTimeMillis();
        xl1(ll1(), new ALambdaS68S0100100_46(this, jCurrentTimeMillis, 5), new ALambdaS68S0100100_46(this, jCurrentTimeMillis, 4));
    }

    public final void yl1() {
        RedPacketDetailResponse value = ql1().getValue();
        if (value == null) {
            C0MRZ.LIZIZ("RedPacketDetailViewModel", "refreshDetailInfo detail response null");
            return;
        }
        if (isLoading()) {
            C0MRZ.LIZIZ("RedPacketDetailViewModel", "refreshDetailInfo loading now");
            return;
        }
        il1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshDetailInfo: response=");
        sb.append(value);
        C0MRZ.LIZJ("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        this.h = value.LJJLJLI();
        this.i = value.getHasMore();
        jl1(wl1(value, false), this.i);
    }

    public final void rl1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLynxComponentInfo, orderNumber:");
        sb.append(str);
        C0MRZ.LIZJ("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        if (str == null || str.length() == 0) {
            C0MRZ.LIZIZ("RedPacketDetailViewModel", "invalid orderNumber");
            ((LiveData) this.p.getValue()).setValue(new IllegalArgumentException("getLynxComponentInfo: order number cannot be empty"));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        RedPacketApi.Companion companion = RedPacketApi.LIZ;
        ALambdaS68S0100100_46 aLambdaS68S0100100_46 = new ALambdaS68S0100100_46(this, jCurrentTimeMillis, 2);
        ALambdaS68S0100100_46 aLambdaS68S0100100_462 = new ALambdaS68S0100100_46(this, jCurrentTimeMillis, 3);
        companion.getClass();
        if (str != null && str.length() != 0) {
            Single.fromObservable(RedPacketApi.Companion.LIZ().getComponentsInfo(str, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS68S0100100_46, 68), new AConsumerS133S0100000_46((Function1) aLambdaS68S0100100_462, 68));
        } else {
            aLambdaS68S0100100_462.invoke(new IllegalArgumentException("getComponentsInfo: order number cannot be empty"));
        }
    }

    public C1AYO pl1(RedPacketInfo redPacketInfo) {
        C2185271AXq c2185271AXqLJJZZIII;
        String strLIZJ;
        BaseRedPacketContent baseRedPacketContent;
        boolean zIsFansCreatorRedPacket;
        Integer numValueOf;
        BaseRedPacketContent baseRedPacketContent2;
        Map<String, String> ext;
        String str;
        Object objCreateFailure;
        Map<String, String> customizedCommonInfo;
        if (redPacketInfo == null) {
            RedPacketDetailResponse value = ql1().getValue();
            if (value != null) {
                redPacketInfo = value.LJJZZI();
            } else {
                redPacketInfo = null;
            }
        }
        RedPacketDetailResponse value2 = ql1().getValue();
        if (value2 != null) {
            c2185271AXqLJJZZIII = value2.LJJZZIII();
        } else {
            c2185271AXqLJJZZIII = null;
        }
        C1AYO c1ayo = new C1AYO(redPacketInfo, ll1(), kl1());
        if (c2185271AXqLJJZZIII != null) {
            strLIZJ = c2185271AXqLJJZZIII.LIZJ();
        } else {
            strLIZJ = null;
        }
        c1ayo.LJIJ = C568800MCl.LJIIIIZZ(strLIZJ);
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(this.e.LIZLLL, true);
        if (baseContentLJLIL instanceof BaseRedPacketContent) {
            baseRedPacketContent = (BaseRedPacketContent) baseContentLJLIL;
        } else {
            baseRedPacketContent = null;
        }
        if (baseRedPacketContent != null) {
            zIsFansCreatorRedPacket = baseRedPacketContent.isFansCreatorRedPacket();
        } else {
            zIsFansCreatorRedPacket = false;
        }
        c1ayo.LJIIZILJ = zIsFansCreatorRedPacket;
        if (redPacketInfo != null) {
            redPacketInfo.isWordCommandType();
        }
        Message message = this.e.LIZLLL;
        if (message != null && (ext = message.getExt()) != null && (str = ext.get("a:mob_track_params")) != null && (!StringsKt__StringsKt.isBlank(str))) {
            try {
                objCreateFailure = (DynamicMobTrackInfo) GsonProvider.CC.get().getGson().fromJson(str, DynamicMobTrackInfo.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.vie1.RedPacketDetailViewModel", "cld", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ext[a:mob_track_params] parse failure:");
                sb.append(thM1869exceptionOrNullimpl);
                C0MRZ.LIZIZ("RedPacketDetailViewModel", StringBuilderCache.release(sb));
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            DynamicMobTrackInfo dynamicMobTrackInfo = (DynamicMobTrackInfo) objCreateFailure;
            if (dynamicMobTrackInfo == null) {
                customizedCommonInfo = null;
            } else {
                customizedCommonInfo = dynamicMobTrackInfo.getCustomizedCommonInfo();
            }
            c1ayo.LJJIIJ = customizedCommonInfo;
        }
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        BaseContent baseContentLJLIL2 = C1754270vdu.LIZIZ().LJLIL(this.e.LIZLLL, true);
        if ((baseContentLJLIL2 instanceof BaseRedPacketContent) && (baseRedPacketContent2 = (BaseRedPacketContent) baseContentLJLIL2) != null) {
            numValueOf = Integer.valueOf(baseRedPacketContent2.getRedPacketChannel());
        } else {
            numValueOf = null;
        }
        c1ayo.LJJIIJZLJL = RedPacketUtils.LJIIJJI(redPacketUtils, null, numValueOf, 1);
        return c1ayo;
    }

    public final List<InterfaceC1829040xaV> wl1(RedPacketDetailResponse response, boolean z) {
        String debugString;
        ArrayList arrayList = new ArrayList();
        if (!z) {
            Boolean bool = (Boolean) ((LiveData) this.f10306m.getValue()).getValue();
            Intrinsics.checkNotNullParameter(response, "response");
            arrayList.add(new C1AY4(response.LJJZZI(), response.LJJZZIII(), response.LJJZ(), bool));
        }
        RedPacketInfo redPacketInfoLJJZZI = response.LJJZZI();
        C2185271AXq c2185271AXqLJJZZIII = response.LJJZZIII();
        if (redPacketInfoLJJZZI != null && c2185271AXqLJJZZIII != null) {
            Conversation conversation = (Conversation) this.f10307t.getValue();
            if (conversation != null && conversation.isSingleChat() && !C568800MCl.LJIIIIZZ(c2185271AXqLJJZZIII.LIZJ())) {
                return arrayList;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("packDetailModel invalid: ");
            if (redPacketInfoLJJZZI != null) {
                debugString = redPacketInfoLJJZZI.toDebugString();
            } else {
                debugString = null;
            }
            sb.append(debugString);
            sb.append(", ");
            sb.append(c2185271AXqLJJZZIII);
            C0MRZ.LIZIZ("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        }
        List<C2185261AXp> listLJJZ = response.LJJZ();
        if (listLJJZ != null) {
            arrayList.addAll(listLJJZ);
        }
        return arrayList;
    }

    public void xl1(String orderNumber, Function1 onSuccess, Function1 onError) {
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        RedPacketApi.Companion companion = RedPacketApi.LIZ;
        long j = this.h;
        companion.getClass();
        RedPacketApi.Companion.LIZJ(orderNumber, j, onSuccess, onError);
    }

    public final void sl1(RedPacketDetailResponse detailResponse, C2185381AYb params, boolean z) {
        Intrinsics.checkNotNullParameter(detailResponse, "detailResponse");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e = params;
        ql1().setValue(detailResponse);
        ((LiveData) this.f10306m.getValue()).setValue(Boolean.valueOf(z));
        ol1(detailResponse.LJJZZI());
    }

    public void vl1(String orderNumber, Function1 onSuccess, Function1 onError) {
        long msgId;
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        C1AYD c1ayd = new C1AYD(orderNumber);
        Message message = this.e.LIZLLL;
        if (message != null) {
            msgId = message.getMsgId();
        } else {
            msgId = 0;
        }
        c1ayd.LIZLLL = msgId;
        RedPacketApi.LIZ.getClass();
        RedPacketApi.Companion.LJFF(c1ayd, onSuccess, onError);
    }

    public final void ul1(String str, Function1 onResult, boolean z) {
        RedPacketInfo redPacketInfoLJJZZI;
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Object value = ((LiveData) this.l.getValue()).getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            C0MRZ.LIZIZ("RedPacketDetailViewModel", "openRedPacket isOpening");
            return;
        }
        ((LiveData) this.l.getValue()).setValue(bool);
        RedPacketDetailResponse value2 = ql1().getValue();
        C2185271AXq c2185271AXqLJJZZIII = null;
        if (value2 != null) {
            redPacketInfoLJJZZI = value2.LJJZZI();
        } else {
            redPacketInfoLJJZZI = null;
        }
        RedPacketDetailResponse value3 = ql1().getValue();
        if (value3 != null) {
            c2185271AXqLJJZZIII = value3.LJJZZIII();
        }
        if (redPacketInfoLJJZZI != null && c2185271AXqLJJZZIII != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            vl1(ll1(), new ALambdaS3S1210100_46(this, (RedPacketDetailViewModel) onResult, (Function1<? super Boolean, Unit>) z, (boolean) str, (String) jCurrentTimeMillis, 1L), new ALambdaS3S1210100_46(onResult, (Function1<? super Boolean, Unit>) z, (boolean) this, (RedPacketDetailViewModel) str, (String) jCurrentTimeMillis, 0L));
            return;
        }
        C0MRZ.LIZIZ("RedPacketDetailViewModel", "invalid init data");
    }
}
