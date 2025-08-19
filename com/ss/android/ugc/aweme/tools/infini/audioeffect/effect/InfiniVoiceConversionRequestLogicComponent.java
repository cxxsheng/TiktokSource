package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0S03;
import X.C0SF0;
import X.C0SF1;
import X.C0SJD;
import X.C0SJK;
import X.C1382910lyw;
import X.C680150QfK;
import X.C680170QfM;
import X.C722290SEu;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS2S1300100_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes32.dex */
public final class InfiniVoiceConversionRequestLogicComponent extends LogicComponent<C0SJD> implements C0SJD, InterfaceC680210QfQ {
    public static final C0SJK f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C0S03 b;
    public final InfiniVoiceConversionRequestLogicComponent c;
    public final List<C0SF1> d;
    public final C680150QfK e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((ArrayList) this.d).clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniVoiceConversionRequestLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
        f = new C0SJK();
    }

    public final void u0(C722290SEu<?> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C0SF0 c0sf0 = C0SF0.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyData: ");
        sb.append(result.LIZ);
        sb.append(' ');
        sb.append(FormatExtensionKtKt.toJSONString(result.LIZLLL));
        c0sf0.LIZ(StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((C0SF1) it.next()).LIZ(result);
        }
    }

    public InfiniVoiceConversionRequestLogicComponent(ObjectContainer diContainer, C0S03 infiniAudioEffectDataApi) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(infiniAudioEffectDataApi, "infiniAudioEffectDataApi");
        this.a = diContainer;
        this.b = infiniAudioEffectDataApi;
        this.c = this;
        this.d = new ArrayList();
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    public final Object t0(String str, List<String> list, Continuation<? super UploadAuthKeyConfig> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        u0(new C722290SEu<>(2, str, "", list));
        C0SF0 c0sf0 = C0SF0.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchAuthKey ");
        sb.append(str);
        c0sf0.LIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1382910lyw.LJI(new ALambdaS2S1300100_8(this, (InfiniVoiceConversionRequestLogicComponent) str, (String) list, (List<String>) jCurrentTimeMillis, (long) cancellableContinuationImpl, (CancellableContinuation<? super UploadAuthKeyConfig>) 2), new ALambdaS2S1300100_8(this, (InfiniVoiceConversionRequestLogicComponent) str, (String) list, (List<String>) jCurrentTimeMillis, (long) cancellableContinuationImpl, (CancellableContinuation<? super UploadAuthKeyConfig>) 3), false);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s0(java.lang.String r21, java.util.List<java.lang.String> r22, kotlin.coroutines.Continuation<? super java.lang.String> r23) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent.s0(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a8 A[Catch: Exception -> 0x01dc, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x01dc, blocks: (B:41:0x0122, B:43:0x0132, B:44:0x0134, B:46:0x013d, B:47:0x0141, B:49:0x014a, B:50:0x014e, B:52:0x0157, B:53:0x015b, B:55:0x0164, B:56:0x0168, B:58:0x0175, B:59:0x0177, B:61:0x018b, B:62:0x018d, B:71:0x01a8), top: B:99:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0242  */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, com.ss.bduploader.BDVideoUploader] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x0(java.lang.String r20, final com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig r21, final java.lang.String r22, final java.util.List<java.lang.String> r23, kotlin.coroutines.Continuation<? super java.lang.String> r24) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent.x0(java.lang.String, com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
