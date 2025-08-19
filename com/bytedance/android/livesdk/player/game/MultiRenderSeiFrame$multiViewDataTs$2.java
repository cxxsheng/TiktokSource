package com.bytedance.android.livesdk.player.game;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class MultiRenderSeiFrame$multiViewDataTs$2 extends FunctionReferenceImpl implements Function0<Long> {
    public MultiRenderSeiFrame$multiViewDataTs$2(Object obj) {
        super(0, obj, MultiRenderSeiFrame.class, "parseTs", "parseTs()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        int iIndexOf$default;
        MultiRenderSeiFrame multiRenderSeiFrame = (MultiRenderSeiFrame) this.receiver;
        multiRenderSeiFrame.getClass();
        long jLongValue = 0;
        try {
            String str = (String) multiRenderSeiFrame.LIZLLL.getValue();
            if (str != null && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "timestamp", 0, false, 6, (Object) null)) >= 0) {
                int length = str.length();
                while (iIndexOf$default < length && !Character.isDigit(str.charAt(iIndexOf$default))) {
                    iIndexOf$default++;
                }
                long jCharAt = 0;
                while (iIndexOf$default < length) {
                    if (!Character.isDigit(str.charAt(iIndexOf$default))) {
                        break;
                    }
                    jCharAt = (jCharAt * 10) + (str.charAt(iIndexOf$default) - '0');
                    iIndexOf$default++;
                }
                jLongValue = jCharAt;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.gam.MultiRenderSeiFrame", "parseTs", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0L;
            }
            jLongValue = ((Number) objCreateFailure).longValue();
        }
        return Long.valueOf(jLongValue);
    }
}
