package com.ss.android.ugc.aweme.fund.redpacket.viewmodel;

import X.C0MRZ;
import X.C1754270vdu;
import X.C1AYD;
import X.C1AYO;
import X.C2185271AXq;
import X.C2185381AYb;
import X.C568800MCl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS4S0210100_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public class RedPacketOpenViewModel extends RedPacketViewModel<Object> {
    public static final /* synthetic */ int k = 0;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(297));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(298));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(461));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(460));

    public final NextLiveData<RedPacketInfoResponse> sl1() {
        return (NextLiveData) this.g.getValue();
    }

    public final NextLiveData<RedPacketOpenResponse> tl1() {
        return (NextLiveData) this.h.getValue();
    }

    public final NextLiveData<Boolean> vl1() {
        return (NextLiveData) this.j.getValue();
    }

    public final String rl1() {
        BaseRedPacketContent baseRedPacketContent;
        String coverType;
        String str;
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(this.e.LIZLLL, true);
        if ((baseContentLJLIL instanceof BaseRedPacketContent) && (baseRedPacketContent = (BaseRedPacketContent) baseContentLJLIL) != null && (coverType = baseRedPacketContent.getCoverType()) != null) {
            int iHashCode = coverType.hashCode();
            if (iHashCode != 55) {
                if (iHashCode != 56) {
                    if (iHashCode != 1507424) {
                        switch (iHashCode) {
                            case 48:
                                str = "0";
                                break;
                            case 49:
                                if (!coverType.equals(ProfileManager.VERSION)) {
                                    return "fixed";
                                }
                                return "effect";
                            case 50:
                                if (!coverType.equals("2")) {
                                    return "fixed";
                                }
                                return "effect";
                            default:
                                return "fixed";
                        }
                    } else {
                        if (!coverType.equals("1001")) {
                            return "fixed";
                        }
                        return "spark";
                    }
                } else {
                    str = "8";
                }
            } else {
                str = "7";
            }
            coverType.equals(str);
            return "fixed";
        }
        return "fixed";
    }

    public final void ul1(RedPacketInfoResponse infoResponse, C2185381AYb params) {
        Intrinsics.checkNotNullParameter(infoResponse, "infoResponse");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e = params;
        sl1().setValue(infoResponse);
        ol1(infoResponse.LJJLIIIJLLLLLLLZ());
    }

    public C1AYO pl1(int i, int i2) {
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
        RedPacketOpenResponse value = tl1().getValue();
        if (value == null || (redPacketInfoLJJLIIIJLLLLLLLZ = value.LJLIL()) == null) {
            RedPacketInfoResponse value2 = sl1().getValue();
            if (value2 != null) {
                redPacketInfoLJJLIIIJLLLLLLLZ = value2.LJJLIIIJLLLLLLLZ();
            } else {
                redPacketInfoLJJLIIIJLLLLLLLZ = null;
            }
        }
        RedPacketInfoResponse value3 = sl1().getValue();
        if (value3 != null) {
            c2185271AXqLJJLIIJ = value3.LJJLIIJ();
        } else {
            c2185271AXqLJJLIIJ = null;
        }
        C1AYO c1ayo = new C1AYO(redPacketInfoLJJLIIIJLLLLLLLZ, ll1(), kl1());
        if (c2185271AXqLJJLIIJ == null || (strLIZJ = c2185271AXqLJJLIIJ.LIZJ()) == null) {
            strLIZJ = "";
        }
        c1ayo.LJIJ = C568800MCl.LJIIIIZZ(strLIZJ);
        c1ayo.LJIJJ = i2;
        c1ayo.LJIL = i;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.vie1.RedPacketOpenViewModel", "cld", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ext[a:mob_track_params] parse failure:");
                sb.append(thM1869exceptionOrNullimpl);
                C0MRZ.LIZIZ("RedPacketOpenViewModel", StringBuilderCache.release(sb));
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

    public void xl1(C1AYD request, Function1<? super RedPacketOpenResponse, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        RedPacketApi.LIZ.getClass();
        RedPacketApi.Companion.LJFF(request, onSuccess, onError);
    }

    public static void wl1(RedPacketOpenViewModel redPacketOpenViewModel, boolean z, long j, RedPacketCoverInfo redPacketCoverInfo, int i) {
        RedPacketCoverInfo redPacketCoverInfo2 = redPacketCoverInfo;
        long msgId = 0;
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 4) != 0) {
            redPacketCoverInfo2 = null;
        }
        Boolean value = redPacketOpenViewModel.vl1().getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            C0MRZ.LIZIZ("RedPacketOpenViewModel", "openRedPacket isOpening");
            return;
        }
        redPacketOpenViewModel.vl1().setValue(bool);
        C1AYD c1ayd = new C1AYD(redPacketOpenViewModel.ll1());
        String strValueOf = String.valueOf(j);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c1ayd.LIZJ = strValueOf;
        Message message = redPacketOpenViewModel.e.LIZLLL;
        if (message != null) {
            msgId = message.getMsgId();
        }
        c1ayd.LIZLLL = msgId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        redPacketOpenViewModel.xl1(c1ayd, new ALambdaS4S0210100_46(redPacketOpenViewModel, z, jCurrentTimeMillis, redPacketCoverInfo2, 1), new ALambdaS4S0210100_46(redPacketOpenViewModel, z, jCurrentTimeMillis, redPacketCoverInfo2, 0));
    }
}
