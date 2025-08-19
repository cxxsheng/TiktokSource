package kotlin.jvm.internal;

import X.C0WXH;
import X.C1844500xzR;
import X.C1844510xzS;
import X.C1855070yGU;
import X.C1855210yGi;
import X.C1855790yHe;
import X.C1855880yHn;
import X.InterfaceC1743910vNC;
import X.InterfaceC1842370xw0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* loaded from: classes31.dex */
public class ALambdaS9S2100100_36 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S2100100_36 aLambdaS9S2100100_36, Object obj) {
        final Throwable th = (Throwable) obj;
        IncentiveChatColdStartManager incentiveChatColdStartManager = IncentiveChatColdStartManager.LIZ;
        final String str = aLambdaS9S2100100_36.s0;
        final Function4 function4 = (Function4) aLambdaS9S2100100_36.l2;
        final long j = aLambdaS9S2100100_36.j3;
        final String str2 = aLambdaS9S2100100_36.s1;
        NoticeSessionUtilsKt.runOnMain(incentiveChatColdStartManager, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager$sendRequest$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Integer numValueOf;
                CronetIOException cronetIOException;
                IncentiveChatColdStartManager incentiveChatColdStartManager2 = IncentiveChatColdStartManager.LIZ;
                IncentiveChatColdStartManager.LJ = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UG cold start request fail, enterFrom=");
                sb.append(str);
                sb.append(", err=");
                Throwable th2 = th;
                if ((th2 instanceof CronetIOException) && (cronetIOException = (CronetIOException) th2) != null) {
                    numValueOf = Integer.valueOf(cronetIOException.getStatusCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                IMLog.e("UGColdStartManager", StringBuilderCache.release(sb));
                Function4<Boolean, C1855210yGi, Integer, String, Unit> function42 = function4;
                if (function42 != null) {
                    function42.invoke(Boolean.FALSE, null, -1, str);
                }
                C1855070yGU.LIZIZ.LJIIIIZZ().LJJIFFI(null, -1, str, j, null);
                C1855790yHe.LIZIZ.LIZJ(null, false);
                InterfaceC1842370xw0 gold = PlatformAbility.LIZIZ.getGold();
                String str3 = str2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("request error: ");
                sb2.append(th.getMessage());
                gold.LIZIZ(-1, System.currentTimeMillis() - j, str3, StringBuilderCache.release(sb2));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S2100100_36 aLambdaS9S2100100_36, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseTopWindow) aLambdaS9S2100100_36.l2).LJIILJJIL(aLambdaS9S2100100_36.j3, aLambdaS9S2100100_36.s1, aLambdaS9S2100100_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S2100100_36 aLambdaS9S2100100_36, Object obj) {
        final JsonObject jsonObject = (JsonObject) obj;
        IncentiveChatColdStartManager incentiveChatColdStartManager = IncentiveChatColdStartManager.LIZ;
        IncentiveChatColdStartManager.LJ = true;
        IncentiveChatColdStartManager incentiveChatColdStartManager2 = IncentiveChatColdStartManager.LIZ;
        final String str = aLambdaS9S2100100_36.s0;
        String str2 = aLambdaS9S2100100_36.s1;
        final long j = aLambdaS9S2100100_36.j3;
        final Function4 function4 = (Function4) aLambdaS9S2100100_36.l2;
        try {
            Object objFromJson = GsonProtectorUtils.fromJson(C0WXH.LIZIZ(), jsonObject.toString(), new TypeToken<C1844510xzS<C1844500xzR>>() { // from class: X.0y2U
            }.getType());
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.incentive_chat.api.model.IncentiveChatGeneralResponse<com.ss.android.ugc.aweme.im.incentive_chat.api.model.IncentiveData>");
            final C1844510xzS c1844510xzS = (C1844510xzS) objFromJson;
            NoticeSessionUtilsKt.runOnMain(incentiveChatColdStartManager2, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager$sendRequest$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1855210yGi c1855210yGiLIZ;
                    JsonElement jsonElement;
                    JsonObject jsonObject2;
                    C1855210yGi c1855210yGiLIZ2;
                    C1855880yHn c1855880yHnLIZIZ = null;
                    if (c1844510xzS.LIZLLL()) {
                        Function4<Boolean, C1855210yGi, Integer, String, Unit> function42 = function4;
                        if (function42 != null) {
                            Boolean bool = Boolean.TRUE;
                            C1844500xzR c1844500xzRLIZ = c1844510xzS.LIZ();
                            if (c1844500xzRLIZ != null) {
                                c1855210yGiLIZ2 = c1844500xzRLIZ.LIZ();
                            } else {
                                c1855210yGiLIZ2 = null;
                            }
                            function42.invoke(bool, c1855210yGiLIZ2, null, str);
                        }
                        InterfaceC1743910vNC interfaceC1743910vNCLJIIIIZZ = C1855070yGU.LIZIZ.LJIIIIZZ();
                        C1844500xzR c1844500xzRLIZ2 = c1844510xzS.LIZ();
                        if (c1844500xzRLIZ2 != null) {
                            c1855210yGiLIZ = c1844500xzRLIZ2.LIZ();
                        } else {
                            c1855210yGiLIZ = null;
                        }
                        String str3 = str;
                        long j2 = j;
                        JsonElement jsonElement2 = jsonObject.get("data");
                        if ((jsonElement2 instanceof JsonObject) && (jsonObject2 = (JsonObject) jsonElement2) != null) {
                            jsonElement = jsonObject2.get("incentive_chat_info");
                        } else {
                            jsonElement = null;
                        }
                        interfaceC1743910vNCLJIIIIZZ.LJJIFFI(c1855210yGiLIZ, null, str3, j2, String.valueOf(jsonElement));
                        C1855790yHe c1855790yHe = C1855790yHe.LIZIZ;
                        C1844500xzR c1844500xzRLIZ3 = c1844510xzS.LIZ();
                        if (c1844500xzRLIZ3 != null) {
                            c1855880yHnLIZIZ = c1844500xzRLIZ3.LIZIZ();
                        }
                        c1855790yHe.LIZJ(c1855880yHnLIZIZ, true);
                    } else {
                        Function4<Boolean, C1855210yGi, Integer, String, Unit> function43 = function4;
                        if (function43 != null) {
                            function43.invoke(Boolean.FALSE, null, Integer.valueOf(c1844510xzS.LIZJ()), str);
                        }
                        C1855070yGU.LIZIZ.LJIIIIZZ().LJJIFFI(null, Integer.valueOf(c1844510xzS.LIZJ()), str, j, null);
                        C1855790yHe.LIZIZ.LIZJ(null, false);
                    }
                    return Unit.INSTANCE;
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UG cold start request success, enterFrom=");
            sb.append(str);
            sb.append(", statusCode=");
            sb.append(c1844510xzS.LIZJ());
            IMLog.i("UGColdStartManager", StringBuilderCache.release(sb));
            PlatformAbility.LIZIZ.getGold().LIZIZ(c1844510xzS.LIZJ(), System.currentTimeMillis() - j, str2, "");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.n.IncentiveChatColdStartManager$sendRequest$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S2100100_36(BaseTopWindow baseTopWindow, String str, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = baseTopWindow;
        this.s1 = str;
        this.j3 = j;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS9S2100100_36) (LINE:84082697) kotlin.jvm.internal.ALambdaS9S2100100_36.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS9S2100100_36(String str, String str2, String str3, long j, Function4<? super Boolean, ? super C1855210yGi, ? super Integer, ? super String, Unit> function4) {
        Object obj;
        super(1);
        this.$t = function4;
        this.s0 = str;
        this.s1 = str2;
        this.j3 = str3;
        this.l2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS9S2100100_36) (LINE:84148233) kotlin.jvm.internal.ALambdaS9S2100100_36.s1 java.lang.String, block:B:2:0x0000 */
    public ALambdaS9S2100100_36(String str, String str2, Function4<? super Boolean, ? super C1855210yGi, ? super Integer, ? super String, Unit> function4, long j, String str3) {
        String str4;
        super(1);
        this.$t = str3;
        this.s0 = str;
        this.l2 = str2;
        this.j3 = function4;
        this.s1 = str4;
    }
}
