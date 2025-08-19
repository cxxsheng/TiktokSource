package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect;

import X.C1776250wDM;
import X.C417520GIp;
import X.C533270Kp0;
import X.C714710Rty;
import X.C714730Ru0;
import X.InterfaceC418140GKz;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.INLEEffectRuntime;
import com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg;
import com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg2;
import com.bytedance.ies.nlemedia.NLEMessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLEEffectEditorImplRuntime$runtimeApi$2$1 implements InterfaceC418140GKz {
    public final /* synthetic */ NLEEffectEditorImplRuntime LIZ;

    public final MutableLiveData LIZ() {
        if (!this.LIZ.LJII) {
            LIZLLL();
        }
        return this.LIZ.LJI;
    }

    public final void LIZJ() {
        NLEEffectEditorImplRuntime nLEEffectEditorImplRuntime = this.LIZ;
        if (nLEEffectEditorImplRuntime.LJII) {
            return;
        }
        nLEEffectEditorImplRuntime.LJII = false;
        nLEEffectEditorImplRuntime.LJ.invoke().LIZIZ().LJLJL();
        this.LIZ.LJ.invoke().LIZIZ().LJJJJZ();
    }

    public final void LIZLLL() {
        NLEEffectEditorImplRuntime nLEEffectEditorImplRuntime = this.LIZ;
        if (nLEEffectEditorImplRuntime.LJII) {
            return;
        }
        nLEEffectEditorImplRuntime.LJII = true;
        INLEEffectRuntime iNLEEffectRuntimeLIZIZ = nLEEffectEditorImplRuntime.LJ.invoke().LIZIZ();
        final NLEEffectEditorImplRuntime nLEEffectEditorImplRuntime2 = this.LIZ;
        iNLEEffectRuntimeLIZIZ.LJLJJLL(new INLEListenerEffectMsg2() { // from class: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.NLEEffectEditorImplRuntime$runtimeApi$2$1$setEffectCallback$1
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg2
            public final void LIZ(final int i, final int i2, final int i3, final String arg3, final boolean z) {
                Intrinsics.checkNotNullParameter(arg3, "arg3");
                final NLEEffectEditorImplRuntime nLEEffectEditorImplRuntime3 = nLEEffectEditorImplRuntime2;
                C417520GIp.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.NLEEffectEditorImplRuntime$runtimeApi$2$1$setEffectCallback$1$onMessageReceived$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ToolsLogger toolsLogger = ToolsLogger.LIZ;
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EffectCallback: ");
                        sb.append(new Pair(Integer.valueOf(i), arg3));
                        toolsLogger.LJFF(c1776250wDM, "NLEEffectEditorRuntime2", StringBuilderCache.release(sb));
                        if (!((C714710Rty) nLEEffectEditorImplRuntime3.LIZLLL.getValue()).LIZIZ(new C533270Kp0(i, i2, i3, arg3, z))) {
                            if (nLEEffectEditorImplRuntime3.LJFF.get(Integer.valueOf(i)) == null) {
                                nLEEffectEditorImplRuntime3.LJFF.put(Integer.valueOf(i), new MutableLiveData<>());
                            }
                            MutableLiveData<C714730Ru0> mutableLiveData = nLEEffectEditorImplRuntime3.LJFF.get(Integer.valueOf(i));
                            if (mutableLiveData != null) {
                                mutableLiveData.setValue(new C714730Ru0(i, Integer.valueOf(i2), Integer.valueOf(i3), arg3, Boolean.valueOf(z)));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }, NLEMessageType.VE_MESSAGE_TYPE_EDITOR);
        INLEEffectRuntime iNLEEffectRuntimeLIZIZ2 = this.LIZ.LJ.invoke().LIZIZ();
        final NLEEffectEditorImplRuntime nLEEffectEditorImplRuntime3 = this.LIZ;
        iNLEEffectRuntimeLIZIZ2.LJJJIL(new INLEListenerEffectMsg() { // from class: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.NLEEffectEditorImplRuntime$runtimeApi$2$1$setEffectCallback$2
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg
            public final void onMessageReceived(final int i, final int i2, final int i3, final String str) {
                final NLEEffectEditorImplRuntime nLEEffectEditorImplRuntime4 = nLEEffectEditorImplRuntime3;
                C417520GIp.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.NLEEffectEditorImplRuntime$runtimeApi$2$1$setEffectCallback$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        if (nLEEffectEditorImplRuntime4.LJFF.get(Integer.valueOf(i)) == null) {
                            nLEEffectEditorImplRuntime4.LJFF.put(Integer.valueOf(i), new MutableLiveData<>());
                        }
                        MutableLiveData<C714730Ru0> mutableLiveData = nLEEffectEditorImplRuntime4.LJFF.get(Integer.valueOf(i));
                        if (mutableLiveData != null) {
                            mutableLiveData.setValue(new C714730Ru0(i, Integer.valueOf(i2), Integer.valueOf(i3), str));
                        }
                        nLEEffectEditorImplRuntime4.LJI.setValue(new C714730Ru0(i, Integer.valueOf(i2), Integer.valueOf(i3), str));
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        ToolsLogger.LIZ.LIZJ(C1776250wDM.LIZIZ, "setEffectCallback");
    }

    public NLEEffectEditorImplRuntime$runtimeApi$2$1(NLEEffectEditorImplRuntime nLEEffectEditorImplRuntime) {
        this.LIZ = nLEEffectEditorImplRuntime;
    }

    public final LiveData<C714730Ru0> LIZIZ(int i) {
        if (this.LIZ.LJFF.get(Integer.valueOf(i)) == null) {
            this.LIZ.LJFF.put(Integer.valueOf(i), new MutableLiveData<>());
        }
        return this.LIZ.LJFF.get(Integer.valueOf(i));
    }

    @Override // X.InterfaceC418140GKz
    public final void LJJIIZI(int i, String arg3, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(arg3, "arg3");
        this.LIZ.LJ.invoke().LJ().LJJIIZI(i, arg3, j, j2, z);
    }
}
