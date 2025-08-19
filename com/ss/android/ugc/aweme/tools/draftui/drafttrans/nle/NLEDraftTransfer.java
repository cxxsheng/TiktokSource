package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import X.C0TR0;
import X.C2268221DjV;
import X.C715230Ruo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.AwemeDraftModel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes11.dex */
public final class NLEDraftTransfer {
    public static final NLEDraftTransfer LIZ = new NLEDraftTransfer();

    /* JADX WARN: Removed duplicated region for block: B:108:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r28, boolean r29, kotlin.coroutines.Continuation<? super java.lang.String> r30) {
        /*
            Method dump skipped, instructions count: 2134
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEDraftTransfer.LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static {
        NLE.LIZ.LIZIZ(false);
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        NLE.LJ(new NLELoggerListener() { // from class: X.0lye
            @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
            public final void onLog(LogLevel logLevel, String str) {
                int i;
                if (logLevel == null) {
                    i = -1;
                } else {
                    i = C1097810eZ6.LIZ[logLevel.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("NLENative: ");
                                    sb.append(str);
                                    interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
                                    return;
                                }
                                InterfaceC1382700lyb interfaceC1382700lybLIZJ2 = C765970TuS.LIZJ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("NLENative: ");
                                sb2.append(str);
                                interfaceC1382700lybLIZJ2.e(StringBuilderCache.release(sb2));
                                return;
                            }
                            InterfaceC1382700lyb interfaceC1382700lybLIZJ3 = C765970TuS.LIZJ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("NLENative: ");
                            sb3.append(str);
                            interfaceC1382700lybLIZJ3.w(StringBuilderCache.release(sb3));
                            return;
                        }
                        InterfaceC1382700lyb interfaceC1382700lybLIZJ4 = C765970TuS.LIZJ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("NLENative: ");
                        sb4.append(str);
                        interfaceC1382700lybLIZJ4.i(StringBuilderCache.release(sb4));
                        return;
                    }
                    InterfaceC1382700lyb interfaceC1382700lybLIZJ5 = C765970TuS.LIZJ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("NLENative: ");
                    sb5.append(str);
                    interfaceC1382700lybLIZJ5.d(StringBuilderCache.release(sb5));
                    return;
                }
                InterfaceC1382700lyb interfaceC1382700lybLIZJ6 = C765970TuS.LIZJ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("NLENative: ");
                sb6.append(str);
                interfaceC1382700lybLIZJ6.d(StringBuilderCache.release(sb6));
            }
        });
        NLE.LJFF(C715230Ruo.LIZ);
    }

    public static String LIZ(AwemeDraft awemeDraft, boolean z) {
        AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
        Intrinsics.checkNotNullExpressionValue(awemeDraftModelLJJIJ, "getDraftModel(...)");
        C0TR0.LIZ(awemeDraftModelLJJIJ, awemeDraft, z);
        try {
            String json = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(awemeDraftModelLJJIJ);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.nl.nle17", "con1exi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static Object LIZJ(AwemeDraft awemeDraft, boolean z, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new NLEDraftTransfer$transferDraft$2(awemeDraft, z, null), continuation);
    }
}
