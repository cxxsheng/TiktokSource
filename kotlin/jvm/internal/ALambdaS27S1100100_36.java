package kotlin.jvm.internal;

import X.C0FQE;
import X.C1833720xi3;
import X.C1844500xzR;
import X.C1844510xzS;
import X.C1855030yGQ;
import X.C561310Lt8;
import Y.ACallableS423S0100000_36;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatTaskServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABGsonParseAsyncExp;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMGroupChatConf;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ALambdaS27S1100100_36 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S1100100_36 aLambdaS27S1100100_36, Object obj) {
        String strLIZJ;
        String strLJ;
        C1844510xzS c1844510xzS = (C1844510xzS) obj;
        if (c1844510xzS.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send group in_site invite success, convShortId=");
            sb.append(aLambdaS27S1100100_36.s0);
            IMLog.i(StringBuilderCache.release(sb));
            IMIncentiveChatTaskServiceImpl.LIZ.LIZJ((PitayaTaskInfo) aLambdaS27S1100100_36.l1);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("send group in_site invite fail, convShortId=");
            sb2.append(aLambdaS27S1100100_36.s0);
            sb2.append(" error=");
            C1844500xzR c1844500xzR = (C1844500xzR) c1844510xzS.LIZ();
            if (c1844500xzR != null) {
                strLIZJ = c1844500xzR.LIZJ();
            } else {
                strLIZJ = null;
            }
            sb2.append(strLIZJ);
            IMLog.i(StringBuilderCache.release(sb2));
            C1844500xzR c1844500xzR2 = (C1844500xzR) c1844510xzS.LIZ();
            if (c1844500xzR2 != null && (strLJ = c1844500xzR2.LJ()) != null) {
                DuxToast.showText(PlatformAbility.LIZIZ.getApplication().getApplicationContext(), strLJ);
            }
        }
        C1855030yGQ.LIZ.LIZ("group_invite_send", null, new ALambdaS60S0100100_36(c1844510xzS, (C1844510xzS<C1844500xzR>) aLambdaS27S1100100_36.j2, 11), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S1100100_36 aLambdaS27S1100100_36, Object obj) {
        IMGroupChatConf iMGroupChatConf = (IMGroupChatConf) obj;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestGroupDynamicConfig success:");
        sb.append(iMGroupChatConf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1833720xi3 c1833720xi3 = C1833720xi3.LIZ;
        Intrinsics.checkNotNull(iMGroupChatConf);
        synchronized (c1833720xi3) {
            C1833720xi3.LJIIJ(iMGroupChatConf);
            if (ABGsonParseAsyncExp.LIZ()) {
                Single.fromCallable(new ACallableS423S0100000_36(iMGroupChatConf, 8)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<String>() { // from class: X.0xhj
                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(String str) {
                        String t2 = str;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("asyncExt 组 time:");
                        sb2.append(jCurrentTimeMillis);
                        sb2.append(", recordLocal:");
                        sb2.append(t2);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        Keva repo = Keva.getRepo("im_group_chat_conf");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(C0FQE.LIZ());
                        sb3.append("group_chat_conf");
                        repo.storeString(StringBuilderCache.release(sb3), t2);
                        C1833720xi3.LJIIIIZZ(jCurrentTimeMillis);
                    }
                });
            } else {
                String strLJIIJJI = GsonUtil.LJIIJJI(iMGroupChatConf);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Keva repo = Keva.getRepo("im_group_chat_conf");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C0FQE.LIZ());
                sb2.append("group_chat_conf");
                repo.storeString(StringBuilderCache.release(sb2), strLJIIJJI);
                C1833720xi3.LJIIIIZZ(jCurrentTimeMillis);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("syncExt 组 time:");
                sb3.append(jCurrentTimeMillis);
                sb3.append(", recordLocal:");
                sb3.append(strLJIIJJI);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            }
        }
        C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
        String str = aLambdaS27S1100100_36.s0;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() - aLambdaS27S1100100_36.j2);
        c561310Lt8.getClass();
        C561310Lt8.LIZIZ(str, lValueOf, true);
        Function0 function0 = (Function0) aLambdaS27S1100100_36.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S1100100_36(String str, PitayaTaskInfo pitayaTaskInfo, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = pitayaTaskInfo;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS27S1100100_36) (LINE:67305479) kotlin.jvm.internal.ALambdaS27S1100100_36.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS27S1100100_36(String str, String str2, long j, Function0<Unit> function0) {
        Object obj;
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.j2 = str2;
        this.l1 = obj;
    }
}
