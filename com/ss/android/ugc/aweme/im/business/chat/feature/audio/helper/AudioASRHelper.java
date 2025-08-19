package com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper;

import X.C1IIV;
import X.C2279341E3l;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS21S0202000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class AudioASRHelper {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C1IIV LIZ;
    public int LIZIZ;
    public final AudioASRHelper$asrListener$1 LIZJ;

    public final void LIZJ() {
        Integer numValueOf;
        SpeechEngine speechEngine = C2279341E3l.LIZ;
        AudioASRHelper$asrListener$1 audioASRHelper$asrListener$1 = this.LIZJ;
        if (!C2279341E3l.LIZIZ) {
            C2279341E3l.LIZIZ();
        }
        SpeechEngine speechEngine2 = C2279341E3l.LIZ;
        if (speechEngine2 != null) {
            speechEngine2.setListener(audioASRHelper$asrListener$1);
        }
        IMLog.i("startEngine");
        SpeechEngine speechEngine3 = C2279341E3l.LIZ;
        if (speechEngine3 != null) {
            speechEngine3.sendDirective(2001, "");
        }
        SpeechEngine speechEngine4 = C2279341E3l.LIZ;
        if (speechEngine4 != null) {
            numValueOf = Integer.valueOf(speechEngine4.sendDirective(1000, ""));
            if (numValueOf != null) {
                if (numValueOf.intValue() == -700) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ERR_REC_CHECK_ENVIRONMENT_FAILED, ");
                    sb.append(numValueOf);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    return;
                }
                if (numValueOf.intValue() == 0) {
                    return;
                }
            }
        } else {
            numValueOf = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ERR_NO_ERROR, ");
        sb2.append(numValueOf);
        IMLog.LIZJ(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioASRHelper$asrListener$1] */
    public AudioASRHelper(C1IIV recordListener) {
        Intrinsics.checkNotNullParameter(recordListener, "recordListener");
        this.LIZ = recordListener;
        this.LIZJ = new SpeechEngine.SpeechListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioASRHelper$asrListener$1
            @Override // com.bytedance.speech.speechengine.SpeechEngine.SpeechListener
            public final void onSpeechMessage(int i, byte[] bArr, int i2) {
                AudioASRHelper audioASRHelper = this.LIZ;
                NoticeSessionUtilsKt.runOnMain(audioASRHelper, new ALambdaS21S0202000_49(bArr, audioASRHelper, i, i2, 1));
            }
        };
    }

    public final void LIZIZ(String str) {
        Object objCreateFailure;
        int iIntValue = 0;
        if (str.length() != 0) {
            try {
                objCreateFailure = Integer.valueOf(JSONObjectProtectorUtils.getInt(new JSONObject(str), "err_code"));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud29", "gercod", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            iIntValue = ((Number) objCreateFailure).intValue();
        }
        this.LIZIZ = iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEngineError： ");
        sb.append(str);
        sb.append(", errorCode: ");
        sb.append(this.LIZIZ);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        this.LIZ.onSpeechRecognize("", true, this.LIZIZ);
    }

    public static String LIZ(String str) {
        boolean z;
        Object objCreateFailure;
        int i;
        boolean z2;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Object obj = "";
        if (z) {
            IMLog.i("no info");
            return "";
        }
        try {
            String string = JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONArray(new JSONObject(str), "result"), 0), "text");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int length = string.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length) {
                if (!z3) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) string.charAt(i), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z2) {
                        break;
                    }
                    length--;
                }
            }
            objCreateFailure = string.subSequence(i2, length + 1).toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud29", "gtefj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}
