package com.ss.android.ugc.aweme.fund.redpacket.viewmodel;

import X.C0MRZ;
import X.C1754270vdu;
import X.C1AYO;
import X.C2185271AXq;
import X.C2185381AYb;
import X.C568800MCl;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketOpenStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.DynamicMobTrackInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS68S0100100_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public class RedPacketOverDueViewModel extends RedPacketViewModel<Object> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10308m = 0;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(300));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(301));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(299));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(462));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(463));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 679));

    public final NextLiveData<RedPacketDetailResponse> ql1() {
        return (NextLiveData) this.i.getValue();
    }

    public final NextLiveData<RedPacketInfoResponse> rl1() {
        return (NextLiveData) this.g.getValue();
    }

    public final void tl1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        vl1(ll1(), new ALambdaS68S0100100_46(jCurrentTimeMillis, this, 9), new ALambdaS68S0100100_46(this, jCurrentTimeMillis, 8));
    }

    public final void sl1() {
        Object value = ((LiveData) this.k.getValue()).getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            C0MRZ.LIZIZ("RedPacketOverDueViewModel", "getRedPacketDetail loading");
            return;
        }
        ((LiveData) this.k.getValue()).setValue(bool);
        long jCurrentTimeMillis = System.currentTimeMillis();
        vl1(ll1(), new ALambdaS68S0100100_46(this, jCurrentTimeMillis, 7), new ALambdaS68S0100100_46(this, jCurrentTimeMillis, 6));
    }

    public C1AYO pl1() {
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        C2185271AXq c2185271AXqLJJLIIJ;
        String strLIZJ;
        BaseRedPacketContent baseRedPacketContent;
        boolean zIsFansCreatorRedPacket;
        Integer numValueOf;
        BaseRedPacketContent baseRedPacketContent2;
        Map<String, String> ext;
        String str;
        Object objCreateFailure;
        Map<String, String> customizedCommonInfo;
        String coverType;
        BaseRedPacketContent baseRedPacketContent3;
        RedPacketDetailResponse value = ql1().getValue();
        if (value == null || (redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJZZI()) == null) {
            RedPacketInfoResponse value2 = rl1().getValue();
            if (value2 != null) {
                redPacketInfoLJJLIIIJLLLLLLLZ = value2.LJJLIIIJLLLLLLLZ();
            } else {
                redPacketInfoLJJLIIIJLLLLLLLZ = null;
            }
        }
        RedPacketInfoResponse value3 = rl1().getValue();
        if (value3 != null) {
            c2185271AXqLJJLIIJ = value3.LJJLIIJ();
        } else {
            c2185271AXqLJJLIIJ = null;
        }
        C1AYO c1ayo = new C1AYO(redPacketInfoLJJLIIIJLLLLLLLZ, ll1(), kl1());
        c1ayo.LJIJI = RedPacketOpenStatus.FAIL.getValue();
        if (c2185271AXqLJJLIIJ == null || (strLIZJ = c2185271AXqLJJLIIJ.LIZJ()) == null) {
            strLIZJ = "";
        }
        c1ayo.LJIJ = C568800MCl.LJIIIIZZ(strLIZJ);
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(this.e.LIZLLL, true);
        if (baseContentLJLIL instanceof BaseRedPacketContent) {
            baseRedPacketContent = (BaseRedPacketContent) baseContentLJLIL;
        } else {
            baseRedPacketContent = null;
        }
        int coverType2 = 0;
        if (baseRedPacketContent != null) {
            zIsFansCreatorRedPacket = baseRedPacketContent.isFansCreatorRedPacket();
        } else {
            zIsFansCreatorRedPacket = false;
        }
        c1ayo.LJIIZILJ = zIsFansCreatorRedPacket;
        if (this.e.LIZ.length() > 0) {
            BaseContent baseContentLJLIL2 = C1754270vdu.LIZIZ().LJLIL(this.e.LIZLLL, true);
            if ((baseContentLJLIL2 instanceof BaseRedPacketContent) && (baseRedPacketContent3 = (BaseRedPacketContent) baseContentLJLIL2) != null) {
                coverType = baseRedPacketContent3.getCoverType();
            } else {
                coverType = null;
            }
            coverType2 = DataTransferHelperKt.toIntSafely(coverType);
        } else if (redPacketInfoLJJLIIIJLLLLLLLZ != null) {
            coverType2 = redPacketInfoLJJLIIIJLLLLLLLZ.getCoverType();
        }
        c1ayo.LJII = coverType2;
        Message message = this.e.LIZLLL;
        if (message != null && (ext = message.getExt()) != null && (str = ext.get("a:mob_track_params")) != null && (!StringsKt__StringsKt.isBlank(str))) {
            try {
                objCreateFailure = (DynamicMobTrackInfo) GsonProvider.CC.get().getGson().fromJson(str, DynamicMobTrackInfo.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.vie1.red45", "cld", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ext[a:mob_track_params] parse failure:");
                sb.append(thM1869exceptionOrNullimpl);
                C0MRZ.LIZIZ("RedPacketOverDueViewModel", StringBuilderCache.release(sb));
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
        BaseContent baseContentLJLIL3 = C1754270vdu.LIZIZ().LJLIL(this.e.LIZLLL, true);
        if ((baseContentLJLIL3 instanceof BaseRedPacketContent) && (baseRedPacketContent2 = (BaseRedPacketContent) baseContentLJLIL3) != null) {
            numValueOf = Integer.valueOf(baseRedPacketContent2.getRedPacketChannel());
        } else {
            numValueOf = null;
        }
        c1ayo.LJJIIJZLJL = RedPacketUtils.LJIIJJI(redPacketUtils, null, numValueOf, 1);
        return c1ayo;
    }

    public final void ul1(RedPacketInfoResponse infoResponse, C2185381AYb params) {
        Intrinsics.checkNotNullParameter(infoResponse, "infoResponse");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e = params;
        rl1().setValue(infoResponse);
        ol1(infoResponse.LJJLIIIJLLLLLLLZ());
    }

    public void vl1(String orderNumber, Function1 onSuccess, Function1 onError) {
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        RedPacketApi.LIZ.getClass();
        RedPacketApi.Companion.LIZJ(orderNumber, 0L, onSuccess, onError);
    }
}
