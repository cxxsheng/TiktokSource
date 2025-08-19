package com.bytedance.ies.ugc.aweme.hangout.cache;

import X.C1341360ktv;
import X.C1632680sTn;
import X.C20291614Lf;
import android.os.SystemClock;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.CardRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.CardListResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class HangoutCardDataManager {
    public static final HangoutCardDataManager LIZ = new HangoutCardDataManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(37));
    public static final AtomicBoolean LIZJ = new AtomicBoolean(true);
    public static final AtomicReference<C1632680sTn<CardListResponse>> LIZLLL = new AtomicReference<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(38));

    public static CardListResponse LIZ(C1632680sTn c1632680sTn) {
        Object objCreateFailure;
        Object obj = null;
        if (c1632680sTn == null) {
            return null;
        }
        try {
            objCreateFailure = (CardListResponse) c1632680sTn.LIZ();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.ca.han7", "car3res1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LIZLLL(c1632680sTn, thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (CardListResponse) obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        if ((r7.LJ + r7.LIZJ.size()) >= 20) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.ies.ugc.aweme.hangout.feed.api.CardRequestParam.PullTrigger r11) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.cache.HangoutCardDataManager.LIZIZ(com.bytedance.ies.ugc.aweme.hangout.feed.api.CardRequestParam$PullTrigger):void");
    }

    public static void LIZLLL(C1632680sTn c1632680sTn, Throwable th) {
        c1632680sTn.dispose();
        AtomicReference<C1632680sTn<CardListResponse>> atomicReference = LIZLLL;
        while (!atomicReference.compareAndSet(c1632680sTn, null) && atomicReference.get() == c1632680sTn) {
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request cards error: ");
        sb.append(th);
        Intrinsics.checkNotNullParameter(StringBuilderCache.release(sb), "<this>");
    }

    public static void LIZJ(CardRequestParam.PullTrigger trigger, long j, CardListResponse cardListResponse, Throwable th) {
        boolean z;
        int i;
        int i2;
        int size;
        List<Aweme> cardList;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        int i3 = 1;
        int iIntValue = 0;
        if (th == null) {
            z = true;
            i = 0;
        } else {
            z = false;
            i = 1;
        }
        try {
            int[] iArr = C20291614Lf.LIZIZ;
            int i4 = iArr[trigger.ordinal()];
            if (i4 != 1 && i4 != 2) {
                if (i4 == 3) {
                    i2 = 1;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i2 = 0;
            }
            if (iArr[trigger.ordinal()] != 1) {
                i3 = 0;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            jSONObject.put("pull_type", i2);
            jSONObject.put("first_refresh", i3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", jElapsedRealtime);
            if (z) {
                if (cardListResponse != null && (cardList = cardListResponse.getCardList()) != null) {
                    size = cardList.size();
                } else {
                    size = 0;
                }
                jSONObject2.put("response_count", size);
            }
            JSONObject jSONObject3 = new JSONObject();
            if (!z) {
                Integer numLIZ = C1341360ktv.LIZ(th);
                if (numLIZ != null) {
                    iIntValue = numLIZ.intValue();
                }
                String strLIZIZ = C1341360ktv.LIZIZ(th);
                jSONObject3.put("error_code", iIntValue);
                jSONObject3.put("error_msg", strLIZIZ);
            }
            ApmAgent.monitorStatusAndEvent("hangout_card_response_result", i, jSONObject, jSONObject2, jSONObject3);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.han.ut.han12", "mocarres1res20bwljw6a", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
