package com.ss.android.ugc.aweme.notification.session;

import X.AbstractC1861480yQp;
import X.AbstractC1863140yTV;
import X.AbstractC1867550yac;
import X.C0UKW;
import X.C1857550yKU;
import X.C20461114v8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeSessionProcessor {
    public static final /* synthetic */ int LIZJ = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(532));
    public final ConcurrentHashMap<Integer, C20461114v8> LIZIZ;

    public final GeneralNoticeCacheManager LIZIZ() {
        return (GeneralNoticeCacheManager) this.LIZ.getValue();
    }

    public NoticeSessionProcessor() {
        if (C1857550yKU.LIZJ()) {
            if (C1857550yKU.LIZIZ().length() == 0) {
                throw new IllegalStateException("curUserId is empty ,shouldn't be inst");
            }
            this.LIZIZ = new ConcurrentHashMap<>(10);
            return;
        }
        throw new IllegalStateException("not login,shouldn't be inst");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public static void LIZ(int i) {
        String strLJJJLL = AbstractC1867550yac.LJJJLL(i);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            IMInternalProxy.get().getNoticeService().LIZ(strLJJJLL);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void LIZJ(AbstractC1861480yQp abstractC1861480yQp, NoticeOp noticeOp) {
        C20461114v8 c20461114v8;
        Integer numValueOf;
        if (abstractC1861480yQp == null) {
            return;
        }
        try {
            int i = C0UKW.LIZ[noticeOp.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (platformAbility.getSocialNotice().LJJJJLI(abstractC1861480yQp)) {
                        numValueOf = Integer.valueOf(platformAbility.getSocialNotice().LJJLIIIJ(abstractC1861480yQp));
                    } else if (abstractC1861480yQp instanceof AbstractC1863140yTV) {
                        numValueOf = Integer.valueOf(((AbstractC1863140yTV) abstractC1861480yQp).l);
                    } else {
                        return;
                    }
                    if (numValueOf != null) {
                        numValueOf.intValue();
                        this.LIZIZ.remove(numValueOf);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
            if (platformAbility2.getSocialNotice().LJJJJLI(abstractC1861480yQp)) {
                c20461114v8 = platformAbility2.getSocialNotice().LJJZZI(abstractC1861480yQp);
                Intrinsics.checkNotNull(c20461114v8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notification.session.CoreNoticeInfo");
            } else if (abstractC1861480yQp instanceof AbstractC1863140yTV) {
                c20461114v8 = new C20461114v8(((AbstractC1863140yTV) abstractC1861480yQp).l, ((AbstractC1863140yTV) abstractC1861480yQp).f3839m.getNid(), Long.valueOf(((AbstractC1863140yTV) abstractC1861480yQp).f3839m.getCreateTime()));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptSession error: session:");
                sb.append(abstractC1861480yQp);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            this.LIZIZ.put(Integer.valueOf(c20461114v8.LIZ), c20461114v8);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.not11", "intsesrip", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r12, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r13, X.C20461114v8 r14, final int r15, boolean r16, java.lang.String r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor.LIZLLL(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, X.14v8, int, boolean, java.lang.String):void");
    }
}
