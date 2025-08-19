package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic;

import X.C1114420ezt;
import X.C1114520f03;
import X.C1IBC;
import X.InterfaceC757740ThB;
import android.app.Activity;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter;
import com.ss.android.ugc.cut_ui.CutResultData;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter$startCompile$1", f = "SingleLogicPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class SingleLogicPresenter$startCompile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public int label;
    public final /* synthetic */ SingleLogicPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleLogicPresenter$startCompile$1(SingleLogicPresenter singleLogicPresenter, Activity activity, Continuation<? super SingleLogicPresenter$startCompile$1> continuation) {
        super(2, continuation);
        this.this$0 = singleLogicPresenter;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleLogicPresenter$startCompile$1(this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        INLEExporter iNLEExporterLJIIJ;
        int iIntValue;
        int iIntValue2;
        INLEMediaRuntime iNLEMediaRuntimeLJI;
        Pair<Integer, Integer> pairLJII;
        Integer second;
        INLEMediaRuntime iNLEMediaRuntimeLJI2;
        Pair<Integer, Integer> pairLJII2;
        Integer first;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            NLEMediaSessionPublic nLEMediaSessionPublic = this.this$0.b;
            if (nLEMediaSessionPublic != null) {
                iNLEExporterLJIIJ = nLEMediaSessionPublic.LJIIJ();
            } else {
                iNLEExporterLJIIJ = null;
            }
            if (iNLEExporterLJIIJ == null) {
                InterfaceC757740ThB interfaceC757740ThB = this.this$0.f;
                if (interfaceC757740ThB != null) {
                    interfaceC757740ThB.onError(-2003, "");
                }
                return Unit.INSTANCE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("compile_");
            sb.append(new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()));
            sb.append(".mp4");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(TemplateFilesManager.LIZIZ(this.$activity, TemplateFilesManager.Directory.OUTPUT));
            sb2.append('/');
            sb2.append(strRelease);
            final String strRelease2 = StringBuilderCache.release(sb2);
            NLEMediaSessionPublic nLEMediaSessionPublic2 = this.this$0.b;
            if (nLEMediaSessionPublic2 != null && (iNLEMediaRuntimeLJI2 = nLEMediaSessionPublic2.LJI()) != null && (pairLJII2 = ((C1114520f03) iNLEMediaRuntimeLJI2).LJII()) != null && (first = pairLJII2.getFirst()) != null) {
                iIntValue = first.intValue();
            } else {
                iIntValue = OpenOptimizeTakePhotoMaxW.OPTION_W;
            }
            NLEMediaSessionPublic nLEMediaSessionPublic3 = this.this$0.b;
            if (nLEMediaSessionPublic3 != null && (iNLEMediaRuntimeLJI = nLEMediaSessionPublic3.LJI()) != null && (pairLJII = ((C1114520f03) iNLEMediaRuntimeLJI).LJII()) != null && (second = pairLJII.getSecond()) != null) {
                iIntValue2 = second.intValue();
            } else {
                iIntValue2 = 1920;
            }
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
            builder.setVideoRes(iIntValue, iIntValue2);
            builder.setFps(30);
            builder.setBps(ViewCompat.MEASURED_STATE_TOO_SMALL);
            builder.setSupportHwEnc(false);
            builder.setGopSize(35);
            builder.setExternalSettings("");
            builder.setResizeMode(4);
            builder.setSWCRF(15);
            VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
            Intrinsics.checkNotNull(vEVideoEncodeSettingsBuild);
            NLEVideoEncodeSettings nLEVideoEncodeSettingsLJFF = C1IBC.LJFF(vEVideoEncodeSettingsBuild);
            final SingleLogicPresenter singleLogicPresenter = this.this$0;
            ((C1114420ezt) iNLEExporterLJIIJ).LJJLIIIJLJLI(strRelease2, nLEVideoEncodeSettingsLJFF, new INLEListenerCompile() { // from class: X.0Th6
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileDone() {
                    ToolsLogUtil.i(C0RK7.LIZIZ, "SingleLogicPresenter", "compile onCompileDone");
                    InterfaceC757740ThB interfaceC757740ThB2 = singleLogicPresenter.f;
                    if (interfaceC757740ThB2 != null) {
                        interfaceC757740ThB2.LIZ(new CutResultData(strRelease2, null));
                    }
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileProgress(float f) {
                    SingleLogicPresenter singleLogicPresenter2 = singleLogicPresenter;
                    int i = singleLogicPresenter2.j + singleLogicPresenter2.k + ((int) (f * ((100 - r0) - r2)));
                    singleLogicPresenter2.i = i;
                    InterfaceC757740ThB interfaceC757740ThB2 = singleLogicPresenter2.f;
                    if (interfaceC757740ThB2 != null) {
                        interfaceC757740ThB2.onProgress(i);
                    }
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileError(int i, int i2, float f, String str) {
                    C0RK7 c0rk7 = C0RK7.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("compile onCompileError ");
                    sb3.append(i);
                    sb3.append(' ');
                    sb3.append(i2);
                    sb3.append(' ');
                    sb3.append(f);
                    sb3.append(' ');
                    sb3.append(str);
                    ToolsLogUtil.i(c0rk7, "SingleLogicPresenter", StringBuilderCache.release(sb3));
                    InterfaceC757740ThB interfaceC757740ThB2 = singleLogicPresenter.f;
                    if (interfaceC757740ThB2 != null) {
                        interfaceC757740ThB2.onError(-2003, str);
                    }
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
