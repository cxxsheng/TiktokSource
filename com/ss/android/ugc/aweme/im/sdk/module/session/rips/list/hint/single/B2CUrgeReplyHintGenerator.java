package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.hint.single;

import X.C0FQE;
import X.C1862060yRl;
import X.C1862780ySv;
import X.C1863030yTK;
import X.C1863050yTM;
import X.InterfaceC1862950yTC;
import X.InterfaceC1863000yTH;
import Y.AConsumerS123S0100000_36;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMB2CUrgeReplyOptimizeEnable;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.hint.HintGeneratorChain;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class B2CUrgeReplyHintGenerator implements InterfaceC1863000yTH {
    public C1863030yTK LIZ;
    public String LIZIZ;

    @Override // X.InterfaceC1863000yTH
    public final int LIZLLL() {
        return 51;
    }

    @Override // X.InterfaceC1863000yTH
    public final List<Integer> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(10);
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZIZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
    }

    @Override // X.InterfaceC1863000yTH
    public final boolean LJ(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        Map<String, String> ext;
        final String str;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        if (!IMB2CUrgeReplyOptimizeEnable.LIZ()) {
            return true;
        }
        Conversation conversation = hintContext.getConversation();
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:hint_info")) == null || str.length() == 0) {
            return true;
        }
        if (this.LIZ != null && Intrinsics.areEqual(this.LIZIZ, str)) {
            C1863030yTK c1863030yTK = this.LIZ;
            if (c1863030yTK == null) {
                return true;
            }
            Integer numLIZLLL = c1863030yTK.LIZLLL();
            if (numLIZLLL != null && numLIZLLL.intValue() == 51) {
                String strLIZJ = c1863030yTK.LIZJ();
                String strLIZ = c1863030yTK.LIZ();
                if ((strLIZJ == null || strLIZJ.length() == 0) && (strLIZ == null || strLIZ.length() == 0)) {
                    IMLog iMLog = IMLog.LIZ;
                    return true;
                }
                if (c1863030yTK.LIZIZ() != null && System.currentTimeMillis() > c1863030yTK.LIZIZ().longValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ignore for timeout, endTime:");
                    sb.append(c1863030yTK.LIZIZ());
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    return true;
                }
                List<String> listLJFF = c1863030yTK.LJFF();
                if (listLJFF != null && listLJFF.contains(C0FQE.LIZ())) {
                    IMLog iMLog2 = IMLog.LIZ;
                    return true;
                }
                List<Integer> listLJ = c1863030yTK.LJ();
                if (listLJ != null) {
                    Member member = hintContext.getConversation().getMember();
                    if (member != null) {
                        numValueOf = Integer.valueOf(member.getRole());
                    } else {
                        numValueOf = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(listLJ, numValueOf)) {
                        IMLog iMLog3 = IMLog.LIZ;
                        return true;
                    }
                }
                Conversation conversation2 = hintContext.getConversation();
                Intrinsics.checkNotNullParameter(conversation2, "<this>");
                if (Intrinsics.areEqual(str, conversation2.getLocalKV().get("a:s_last_consumed_hint_info"))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ignore for already consumed, endTime:");
                    sb2.append(c1863030yTK.LIZIZ());
                    IMLog.LIZ(StringBuilderCache.release(sb2));
                    return true;
                }
                if (strLIZJ == null || strLIZJ.length() == 0) {
                    strLIZJ = null;
                }
                if (strLIZJ != null) {
                    int i = HintGeneratorChain.LIZIZ;
                    int length = outResult.LIZ.length();
                    int length2 = strLIZJ.length() + length;
                    outResult.LIZ.append((CharSequence) strLIZJ);
                    outResult.LIZIZ.add(new C1863050yTM(length, length2, HintGeneratorChain.LIZIZ));
                }
                if (strLIZ != null && strLIZ.length() != 0 && strLIZ != null) {
                    outResult.LIZ.append((CharSequence) strLIZ);
                }
                return false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ignore for hintType is not ");
            sb3.append(51);
            IMLog.LIZ(StringBuilderCache.release(sb3));
            return true;
        }
        IMLog iMLog4 = IMLog.LIZ;
        this.LIZIZ = str;
        Intrinsics.checkNotNullExpressionValue(Single.create(new SingleOnSubscribe() { // from class: X.0LLd
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C1863030yTK> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    C1863030yTK c1863030yTK2 = (C1863030yTK) GsonUtil.LJ(C1863030yTK.class, str);
                    if (c1863030yTK2 != null) {
                        it.onSuccess(c1863030yTK2);
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.lis.hin.sin.B2CUrgeReplyHintGenerator$buildHint$single$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                }
                it.onError(new Throwable());
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36(this, hintContext, 52), 52), new AConsumerS123S0100000_36((Function1) AFLambdaS385S0000000_27.get$arr$(72), 52)), "subscribe(...)");
        return true;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZJ(InterfaceC1862950yTC interfaceC1862950yTC, InterfaceC1863000yTH interfaceC1863000yTH, C1862060yRl c1862060yRl) {
        C1862780ySv.LIZIZ(interfaceC1862950yTC, c1862060yRl, interfaceC1863000yTH);
    }
}
