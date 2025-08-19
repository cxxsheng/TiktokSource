package com.ss.android.ugc.aweme.arsc;

import O.O;
import X.C21734519v2;
import X.C21734819v5;
import X.C21734919v6;
import X.C635602Tf;
import X.InterfaceC21734419v1;
import X.InterfaceC21735419vB;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mira.Mira;
import com.bytedance.mira.plugin.trip.zootopia.Zootopia;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.arsc.ArscCompressValidateTask$run$1$1", f = "ArscCompressValidateTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes41.dex */
public final class ArscCompressValidateTask$run$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ ArscCompressValidateTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArscCompressValidateTask$run$1$1(ArscCompressValidateTask arscCompressValidateTask, Context context, Continuation<? super ArscCompressValidateTask$run$1$1> continuation) {
        super(2, continuation);
        this.this$0 = arscCompressValidateTask;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArscCompressValidateTask$run$1$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArscCompressValidateTask arscCompressValidateTask = this.this$0;
            final Context context = this.$context;
            if (C21734919v6.LIZ().LIZIZ) {
                C21734519v2.LIZ("loadSplitArsc start");
                String strConcat = null;
                try {
                    Mira.LIZ = context;
                    C21734819v5 c21734819v5 = new C21734819v5();
                    new StringBuilder();
                    String strC = O.C(context.getApplicationInfo().nativeLibraryDir, File.separator, "libresources.so");
                    c21734819v5.LIZ = context;
                    c21734819v5.LIZIZ = context.getApplicationInfo().sourceDir;
                    c21734819v5.LIZJ = strC;
                    c21734819v5.LIZLLL = 0;
                    c21734819v5.LJFF = new InterfaceC21735419vB() { // from class: X.0HLi
                        /* JADX WARN: Finally extract failed */
                        /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
                        @Override // X.InterfaceC21735419vB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.String LIZ() throws java.security.NoSuchAlgorithmException, java.io.IOException {
                            /*
                                Method dump skipped, instructions count: 266
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C443710HLi.LIZ():java.lang.String");
                        }
                    };
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("zootopia");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ars.ars1", "verifyHook", "java/lang/Throwable", ProfileManager.VERSION);
                        C21734519v2.LIZ(O.C("System.loadLibrary(\"zootopia\") failed. ", C635602Tf.LIZ(th)));
                    }
                    c21734819v5.LJ = new InterfaceC21734419v1() { // from class: X.19v3
                        public static final /* synthetic */ int LIZIZ = 0;
                        public final String LIZ = "v1";

                        @Override // X.InterfaceC21734419v1
                        public final void LIZ(String str2, Throwable th2) throws JSONException {
                            C21734519v2.LIZJ(str2, this.LIZ, th2);
                        }
                    };
                    C21734519v2.LIZIZ(context);
                    Zootopia.init(true, c21734819v5.LIZ());
                    if (Zootopia.startHook(true)) {
                        if (Zootopia.disableScheduleApplicationInfoChangedUsed()) {
                            C21734519v2.LIZ("disableScheduleApplicationInfoChangedUsed in work");
                        } else {
                            C21734519v2.LIZ("disableScheduleApplicationInfoChangedUsed not in work");
                            strConcat = "disableScheduleApplicationInfoChangedUsed failed\n";
                        }
                        if (Zootopia.disableUpdateApplicationInfoUsed()) {
                            C21734519v2.LIZ("disableUpdateApplicationInfoUsed in work");
                        } else {
                            C21734519v2.LIZ("disableUpdateApplicationInfoUsed not in work");
                            if (strConcat != null) {
                                str = strConcat;
                            } else {
                                str = "";
                            }
                            strConcat = str.concat("disableUpdateApplicationInfoUsed failed\n");
                        }
                    } else {
                        C21734519v2.LIZ("hook failed");
                        strConcat = "hook failed\n";
                    }
                    context.getString(2131822205);
                    if (strConcat != null) {
                        throw new RuntimeException(strConcat);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ars.ars1", "verifyHook", "java/lang/Throwable", ProfileManager.VERSION);
                    arscCompressValidateTask.LIZJ(context, O.C("ArscCompressValidateTask modified error context(group: ", "default", "): "));
                    if (strConcat == null) {
                        strConcat = "ArscCompressValidateTask";
                    }
                    C21734519v2.LIZJ(strConcat, "default", th2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
