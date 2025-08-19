package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc;

import X.C0SJA;
import X.C0SJJ;
import X.C1382910lyw;
import X.C680150QfK;
import X.C680170QfM;
import X.C722290SEu;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC722240SEp;
import X.InterfaceC722280SEt;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes32.dex */
public final class VoiceConversionRequestLogicComponent extends LogicComponent<InterfaceC722240SEp> implements InterfaceC722240SEp, InterfaceC680210QfQ {
    public static final C0SJJ e;
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final List<InterfaceC722280SEt> b;
    public final C680150QfK c;
    public final C680150QfK d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((ArrayList) this.b).clear();
    }

    public final VideoPublishEditModel u0() {
        return (VideoPublishEditModel) this.c.getValue(this, f[0]);
    }

    @Override // X.InterfaceC722240SEp
    public final void Ao0() {
        ToolsLogUtil.d(C0SJA.LIZIZ, "start preUploadOrigin");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new VoiceConversionRequestLogicComponent$preUploadOrigin$1(this, System.currentTimeMillis(), null), 3, null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VoiceConversionRequestLogicComponent.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VoiceConversionRequestLogicComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        e = new C0SJJ();
    }

    @Override // X.InterfaceC722240SEp
    public final void Pu0(InterfaceC722280SEt callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((ArrayList) this.b).contains(callback)) {
            ((ArrayList) this.b).add(callback);
        }
    }

    public VoiceConversionRequestLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new ArrayList();
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
    }

    @Override // X.InterfaceC722240SEp
    public final void x70(List<String> speakIds) {
        Intrinsics.checkNotNullParameter(speakIds, "speakIds");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ToolsLogUtil.d(C0SJA.LIZIZ, "start fetchVoiceConversionForOrigin");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new VoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1(this, speakIds, jCurrentTimeMillis, null), 3, null);
    }

    public final void x0(C722290SEu<?> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C0SJA c0sja = C0SJA.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyData: ");
        sb.append(result.LIZ);
        sb.append(' ');
        sb.append(FormatExtensionKtKt.toJSONString(result.LIZLLL));
        ToolsLogUtil.d(c0sja, StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC722280SEt) it.next()).LIZ(result);
        }
    }

    public final Object t0(String str, List<String> list, Continuation<? super UploadAuthKeyConfig> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        x0(new C722290SEu<>(2, str, "", list));
        C0SJA c0sja = C0SJA.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchAuthKey ");
        sb.append(str);
        ToolsLogUtil.d(c0sja, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1382910lyw.LJI(new ALambdaS2S1300100_8(this, (VoiceConversionRequestLogicComponent) str, (String) list, (List<String>) jCurrentTimeMillis, (long) cancellableContinuationImpl, (CancellableContinuation<? super UploadAuthKeyConfig>) 0), new ALambdaS2S1300100_8(this, (VoiceConversionRequestLogicComponent) str, (String) list, (List<String>) jCurrentTimeMillis, (long) cancellableContinuationImpl, (CancellableContinuation<? super UploadAuthKeyConfig>) 1), false);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x031c A[Catch: Exception -> 0x0375, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x0375, blocks: (B:104:0x0313, B:109:0x031c), top: B:158:0x02df }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s0(java.lang.String r28, java.util.List<java.lang.String> r29, kotlin.coroutines.Continuation<? super java.lang.String> r30) {
        /*
            Method dump skipped, instructions count: 965
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionRequestLogicComponent.s0(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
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
    public final java.lang.Object z0(java.lang.String r20, final com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig r21, final java.lang.String r22, final java.util.List<java.lang.String> r23, kotlin.coroutines.Continuation<? super java.lang.String> r24) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionRequestLogicComponent.z0(java.lang.String, com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
