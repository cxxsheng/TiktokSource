package com.bytedance.android.livesdk.player.game;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class MultiRenderSeiFrame$multiViewDataStr$2 extends FunctionReferenceImpl implements Function0<String> {
    public MultiRenderSeiFrame$multiViewDataStr$2(Object obj) {
        super(0, obj, MultiRenderSeiFrame.class, "parseMultiStr", "parseMultiStr()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int i;
        MultiRenderSeiFrame multiRenderSeiFrame = (MultiRenderSeiFrame) this.receiver;
        multiRenderSeiFrame.getClass();
        Object obj = null;
        try {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) multiRenderSeiFrame.LIZ, "multi_view_data", 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                return null;
            }
            int length = multiRenderSeiFrame.LIZ.length();
            while (iIndexOf$default < length && multiRenderSeiFrame.LIZ.charAt(iIndexOf$default) != '{') {
                iIndexOf$default++;
            }
            if (iIndexOf$default < length && multiRenderSeiFrame.LIZ.charAt(iIndexOf$default) == '{') {
                i = iIndexOf$default;
            } else {
                i = -1;
            }
            if (i == -1) {
                return null;
            }
            int i2 = 0;
            while (iIndexOf$default < length) {
                if (multiRenderSeiFrame.LIZ.charAt(iIndexOf$default) == '{') {
                    i2++;
                } else if (multiRenderSeiFrame.LIZ.charAt(iIndexOf$default) == '}') {
                    i2--;
                }
                if (i2 == 0) {
                    break;
                }
                iIndexOf$default++;
            }
            if (i2 != 0) {
                return null;
            }
            String strSubstring = multiRenderSeiFrame.LIZ.substring(i, iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.gam.MultiRenderSeiFrame", "parseMultiStr", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (String) obj;
        }
    }
}
