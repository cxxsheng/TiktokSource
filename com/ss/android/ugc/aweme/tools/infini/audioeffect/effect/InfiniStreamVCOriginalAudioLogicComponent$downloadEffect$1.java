package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0SFB;
import X.C0SFF;
import X.C0SJ8;
import X.C0SJK;
import X.C1I1D;
import X.C721520SBv;
import X.C722600SFz;
import X.C722920SHf;
import X.InterfaceC741680SwN;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.audio.IAudioParams;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$2;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$3;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$onStreamFinish$1;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$onStreamProgress$1;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1", f = "InfiniStreamVCOriginalAudioLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effectInList;
    public final /* synthetic */ Function1<Effect, Unit> $onDownLoadFailed;
    public final /* synthetic */ Function2<Effect, C0SJ8, Unit> $onDownloadSuccess;
    public int label;
    public final /* synthetic */ InfiniStreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1(InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent, Effect effect, Function1<? super Effect, Unit> function1, Function2<? super Effect, ? super C0SJ8, Unit> function2, Continuation<? super InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniStreamVCOriginalAudioLogicComponent;
        this.$effectInList = effect;
        this.$onDownLoadFailed = function1;
        this.$onDownloadSuccess = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1(this.this$0, this.$effectInList, this.$onDownLoadFailed, this.$onDownloadSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NLEModel nLEModelLJJIZ;
        IAudioParams iAudioParams;
        ?? r12;
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL;
        INLEPlayer iNLEPlayerLIZLLL;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.j.LIZ.LIZ(1, "origin");
            this.this$0.j.LIZ.LIZ(7, "origin");
            InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent = this.this$0;
            infiniStreamVCOriginalAudioLogicComponent.e = this.$effectInList;
            InterfaceC741680SwN interfaceC741680SwNLIZIZ = infiniStreamVCOriginalAudioLogicComponent.b.LIZIZ();
            if (interfaceC741680SwNLIZIZ != null && (nLEModelLJJIZ = interfaceC741680SwNLIZIZ.LJJIZ()) != null) {
                InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent2 = this.this$0;
                infiniStreamVCOriginalAudioLogicComponent2.B0();
                ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "addStreamPlayListener");
                InterfaceC741680SwN interfaceC741680SwNLIZIZ2 = infiniStreamVCOriginalAudioLogicComponent2.b.LIZIZ();
                if (interfaceC741680SwNLIZIZ2 != null && (infiniMultiNLEHelperLJIL = interfaceC741680SwNLIZIZ2.LJIL()) != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
                    iNLEPlayerLIZLLL.LLILLIZIL(infiniStreamVCOriginalAudioLogicComponent2.f13181t);
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                C0SJK c0sjk = InfiniVoiceConversionRequestLogicComponent.f;
                String strLIZIZ = C0SFF.LIZIZ(this.$effectInList);
                c0sjk.getClass();
                String strLIZIZ2 = C0SJK.LIZIZ(C0SJK.LIZJ(strLIZIZ), this.this$0.getCreationData().getEditContextModel().getCreationId(), ".wav");
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJJIZ.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                ArrayList arrayList5 = new ArrayList();
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.VIDEO && nLETrack.LJJLIIIJ()) {
                        arrayList5.add(next);
                    }
                }
                Effect effect = this.$effectInList;
                InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent3 = this.this$0;
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) it2.next()).LJJLIIJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
                    while (it3.hasNext()) {
                        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) it3.next().LJJLIIIJILLIZJL());
                        if (nLESegmentAudioDynamicCast != null) {
                            ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("is path?:");
                            sb.append(nLESegmentAudioDynamicCast.getResource().LJ());
                            ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
                            if (VEUtils.checkAudioFile(nLESegmentAudioDynamicCast.getResource().LJ()) == 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("prepare res1:");
                                sb2.append(nLESegmentAudioDynamicCast.getResource().LJ());
                                ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb2));
                                String strLJ = nLESegmentAudioDynamicCast.getResource().LJ();
                                Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                                arrayList.add(strLJ);
                                C0SJK c0sjk2 = InfiniVoiceConversionRequestLogicComponent.f;
                                StringBuilder sb3 = StringBuilderCache.get();
                                String strLIZIZ3 = C0SFF.LIZIZ(effect);
                                c0sjk2.getClass();
                                sb3.append(C0SJK.LIZJ(strLIZIZ3));
                                sb3.append(arrayList2.size());
                                sb3.append('_');
                                arrayList2.add(C0SJK.LIZIZ(StringBuilderCache.release(sb3), infiniStreamVCOriginalAudioLogicComponent3.getCreationData().getEditContextModel().getCreationId(), ".wav"));
                                long j = 1000;
                                arrayList3.add(Boxing.boxLong(nLESegmentAudioDynamicCast.getTimeClipStart() / j));
                                arrayList4.add(Boxing.boxLong(nLESegmentAudioDynamicCast.getTimeClipEnd() / j));
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModelLJJIZ.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                    ArrayList arrayList6 = new ArrayList();
                    Iterator<NLETrack> it4 = arrayListLJJLIIIJL2.iterator();
                    while (it4.hasNext()) {
                        NLETrack next2 = it4.next();
                        NLETrack nLETrack2 = next2;
                        Intrinsics.checkNotNull(nLETrack2);
                        if (C721520SBv.LJIILLIIL(nLETrack2)) {
                            arrayList6.add(next2);
                        }
                    }
                    Effect effect2 = this.$effectInList;
                    InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent4 = this.this$0;
                    Iterator it5 = arrayList6.iterator();
                    while (it5.hasNext()) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = ((NLETrack) it5.next()).LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
                        Iterator<NLETrackSlot> it6 = arrayListLJJLIIJ2.iterator();
                        while (it6.hasNext()) {
                            NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) it6.next().LJJLIIIJILLIZJL());
                            if (nLESegmentAudioDynamicCast2 != null) {
                                ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion2 = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("prepare res2:");
                                sb4.append(nLESegmentAudioDynamicCast2.getResource().LJ());
                                ToolsLogUtil.d(streamVoiceConversion2, StringBuilderCache.release(sb4));
                                String strLJ2 = nLESegmentAudioDynamicCast2.getResource().LJ();
                                Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
                                arrayList.add(strLJ2);
                                C0SJK c0sjk3 = InfiniVoiceConversionRequestLogicComponent.f;
                                StringBuilder sb5 = StringBuilderCache.get();
                                String strLIZIZ4 = C0SFF.LIZIZ(effect2);
                                c0sjk3.getClass();
                                sb5.append(C0SJK.LIZJ(strLIZIZ4));
                                sb5.append(arrayList2.size());
                                sb5.append('_');
                                arrayList2.add(C0SJK.LIZIZ(StringBuilderCache.release(sb5), infiniStreamVCOriginalAudioLogicComponent4.getCreationData().getEditContextModel().getCreationId(), ".wav"));
                                long j2 = 1000;
                                arrayList3.add(Boxing.boxLong(nLESegmentAudioDynamicCast2.getTimeClipStart() / j2));
                                arrayList4.add(Boxing.boxLong(nLESegmentAudioDynamicCast2.getTimeClipEnd() / j2));
                            }
                        }
                    }
                }
                if (!FileUtils.LIZJ(strLIZIZ2)) {
                    this.$onDownLoadFailed.invoke(this.$effectInList);
                    return Unit.INSTANCE;
                }
                Function1<Effect, Unit> function1 = this.$onDownLoadFailed;
                Effect effect3 = this.$effectInList;
                Iterator it7 = arrayList2.iterator();
                while (it7.hasNext()) {
                    if (!FileUtils.LIZJ((String) it7.next())) {
                        function1.invoke(effect3);
                        return Unit.INSTANCE;
                    }
                }
                if (this.this$0.Yb(this.$effectInList)) {
                    this.this$0.u0();
                }
                if (this.this$0.d) {
                    iAudioParams = null;
                    r12 = 1;
                    ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).cancel();
                } else {
                    iAudioParams = null;
                    r12 = 1;
                }
                this.this$0.d = r12;
                C722600SFz c722600SFz = C722600SFz.LIZ;
                ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, iAudioParams, r12, iAudioParams)).init();
                C0SFB c0sfb = (C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, iAudioParams, r12, iAudioParams);
                final Effect effect4 = this.$effectInList;
                final InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent5 = this.this$0;
                final Function1<Effect, Unit> function12 = this.$onDownLoadFailed;
                final Function2<Effect, C0SJ8, Unit> function2 = this.$onDownloadSuccess;
                c0sfb.LIZLLL(new C1I1D() { // from class: X.0SF8
                    @Override // X.C1I1D
                    public final void LIZ(int i, String filePath, String msg, long j3, long j4, int i2) {
                        String name;
                        Intrinsics.checkNotNullParameter(filePath, "filePath");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion3 = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("StreamVCCallback onResult-->effect:");
                        sb6.append(effect4.getName());
                        sb6.append(" status:");
                        sb6.append(i);
                        sb6.append(" msg:");
                        sb6.append(msg);
                        sb6.append(" clickCloseDialog:");
                        sb6.append(infiniStreamVCOriginalAudioLogicComponent5.h);
                        sb6.append(" waitForVCAudioData:");
                        sb6.append(infiniStreamVCOriginalAudioLogicComponent5.s);
                        sb6.append(" filePath:");
                        sb6.append(filePath);
                        ToolsLogUtil.d(streamVoiceConversion3, StringBuilderCache.release(sb6));
                        InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent6 = infiniStreamVCOriginalAudioLogicComponent5;
                        Effect effect5 = infiniStreamVCOriginalAudioLogicComponent6.e;
                        String name2 = null;
                        if (effect5 != null) {
                            Effect effect6 = effect4;
                            if (filePath.length() > 0 && (!StringsKt__StringsKt.contains$default((CharSequence) filePath, (CharSequence) C0SFF.LIZIZ(effect5), false, 2, (Object) null) || !C0SFF.LIZ(effect5))) {
                                ToolsLogUtil.d(streamVoiceConversion3, "checkToDeleteTmpFile");
                                if (StringsKt__StringsKt.contains$default((CharSequence) filePath, (CharSequence) C0SFF.LIZIZ(effect6), false, 2, (Object) null)) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("checkToDeleteTmpFile-->curEffect:");
                                    Effect effect7 = infiniStreamVCOriginalAudioLogicComponent6.e;
                                    if (effect7 != null) {
                                        name2 = effect7.getName();
                                    }
                                    sb7.append(name2);
                                    sb7.append(" processEffect:");
                                    sb7.append(effect6.getName());
                                    ToolsLogUtil.d(streamVoiceConversion3, StringBuilderCache.release(sb7));
                                    InterfaceC741680SwN interfaceC741680SwNLIZIZ3 = infiniStreamVCOriginalAudioLogicComponent6.b.LIZIZ();
                                    if (interfaceC741680SwNLIZIZ3 != null) {
                                        C0SF5.LIZIZ(C722320SEx.LIZ(interfaceC741680SwNLIZIZ3.getEditor(), effect6));
                                    }
                                }
                                if (!C0SFF.LIZ(effect5)) {
                                    infiniStreamVCOriginalAudioLogicComponent6.t0(true);
                                    infiniStreamVCOriginalAudioLogicComponent6.B0();
                                    return;
                                }
                                return;
                            }
                        }
                        InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent7 = infiniStreamVCOriginalAudioLogicComponent5;
                        if (infiniStreamVCOriginalAudioLogicComponent7.h || infiniStreamVCOriginalAudioLogicComponent7.e == null) {
                            BuildersKt__Builders_commonKt.launch$default(infiniStreamVCOriginalAudioLogicComponent7.c, null, null, new InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$2(infiniStreamVCOriginalAudioLogicComponent7, effect4, null), 3, null);
                            return;
                        }
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i != 5) {
                                            return;
                                        }
                                    } else {
                                        if (ABManager.getInstance().getBooleanValue(true, "voice_conversion_stream_retry", 31744, false)) {
                                            return;
                                        }
                                        infiniStreamVCOriginalAudioLogicComponent5.A0(i2, effect4, function12, msg);
                                        return;
                                    }
                                }
                                if (ABManager.getInstance().getBooleanValue(true, "voice_conversion_stream_retry", 31744, false) && infiniStreamVCOriginalAudioLogicComponent5.p < 2) {
                                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$3(infiniStreamVCOriginalAudioLogicComponent5, effect4, function2, function12, null), 3, null);
                                    return;
                                } else {
                                    infiniStreamVCOriginalAudioLogicComponent5.A0(i2, effect4, function12, msg);
                                    return;
                                }
                            }
                            Effect effect8 = effect4;
                            Function2<Effect, C0SJ8, Unit> function22 = function2;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("onStreamFinish-->effect:");
                            sb8.append(effect8.getName());
                            sb8.append(" preEffect:");
                            Effect effect9 = infiniStreamVCOriginalAudioLogicComponent7.e;
                            if (effect9 != null) {
                                name = effect9.getName();
                            } else {
                                name = null;
                            }
                            sb8.append(name);
                            ToolsLogUtil.d(streamVoiceConversion3, StringBuilderCache.release(sb8));
                            BuildersKt__Builders_commonKt.launch$default(infiniStreamVCOriginalAudioLogicComponent7.c, null, null, new InfiniStreamVCOriginalAudioLogicComponent$onStreamFinish$1(function22, effect8, infiniStreamVCOriginalAudioLogicComponent7, null), 3, null);
                            return;
                        }
                        Effect effect10 = effect4;
                        infiniStreamVCOriginalAudioLogicComponent7.t0(false);
                        InterfaceC741680SwN interfaceC741680SwNLIZIZ4 = infiniStreamVCOriginalAudioLogicComponent7.b.LIZIZ();
                        if (interfaceC741680SwNLIZIZ4 == null || C0SF5.LIZ(C722320SEx.LIZ(interfaceC741680SwNLIZIZ4.getEditor(), effect10))) {
                            return;
                        }
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("onStreamProgress-->effect:");
                        sb9.append(effect10.getName());
                        ToolsLogUtil.d(streamVoiceConversion3, StringBuilderCache.release(sb9));
                        C0SF5.LIZLLL(C722320SEx.LIZ(interfaceC741680SwNLIZIZ4.getEditor(), effect10), filePath);
                        BuildersKt__Builders_commonKt.launch$default(infiniStreamVCOriginalAudioLogicComponent7.c, null, null, new InfiniStreamVCOriginalAudioLogicComponent$onStreamProgress$1(infiniStreamVCOriginalAudioLogicComponent7, effect10, null), 3, null);
                        infiniStreamVCOriginalAudioLogicComponent7.j.LIZ.LIZ(17, "origin");
                    }
                });
                ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, iAudioParams, r12, iAudioParams)).LJIILJJIL(arrayList, C0SFF.LIZIZ(this.$effectInList), arrayList2, strLIZIZ2, arrayList3, arrayList4);
                return Unit.INSTANCE;
            }
            this.$onDownLoadFailed.invoke(this.$effectInList);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
