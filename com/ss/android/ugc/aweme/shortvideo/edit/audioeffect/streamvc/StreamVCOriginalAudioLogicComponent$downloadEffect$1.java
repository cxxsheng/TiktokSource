package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc;

import X.C0S1H;
import X.C0SFB;
import X.C0SFF;
import X.C0SJ8;
import X.C0SJJ;
import X.C1114490f00;
import X.C1I1D;
import X.C712410RqG;
import X.C721520SBv;
import X.C722600SFz;
import X.C722920SHf;
import X.InterfaceC716520Rwt;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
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
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$2;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent$onStreamFailed$1;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent$onStreamFinish$1;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent$onStreamProgress$1;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionRequestLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import dmt.av.video.editorfactory.VEVideoEditor;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent$downloadEffect$1", f = "StreamVCOriginalAudioLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StreamVCOriginalAudioLogicComponent$downloadEffect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effectInList;
    public final /* synthetic */ Function1<Effect, Unit> $onDownLoadFailed;
    public final /* synthetic */ Function2<Effect, C0SJ8, Unit> $onDownloadSuccess;
    public int label;
    public final /* synthetic */ StreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StreamVCOriginalAudioLogicComponent$downloadEffect$1(StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent, Effect effect, Function1<? super Effect, Unit> function1, Function2<? super Effect, ? super C0SJ8, Unit> function2, Continuation<? super StreamVCOriginalAudioLogicComponent$downloadEffect$1> continuation) {
        super(2, continuation);
        this.this$0 = streamVCOriginalAudioLogicComponent;
        this.$effectInList = effect;
        this.$onDownLoadFailed = function1;
        this.$onDownloadSuccess = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamVCOriginalAudioLogicComponent$downloadEffect$1(this.this$0, this.$effectInList, this.$onDownLoadFailed, this.$onDownloadSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0S1H c0s1hLJJ;
        NLEModel nLEModelLLJJIII;
        C0S1H c0s1hLJJ2;
        ?? r13;
        IAudioParams iAudioParams;
        C1114490f00 c1114490f00;
        C712410RqG c712410RqGLLJJIJI;
        INLEMediaSession iNLEMediaSession;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        C1114490f00 c1114490f002;
        VEVideoEditor vEVideoEditorSA;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.k.LIZ.LIZ(1, "origin");
            this.this$0.k.LIZ.LIZ(7, "origin");
            StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent = this.this$0;
            streamVCOriginalAudioLogicComponent.f = this.$effectInList;
            InterfaceC716520Rwt interfaceC716520RwtA0 = streamVCOriginalAudioLogicComponent.A0();
            if (interfaceC716520RwtA0 != null && (vEVideoEditorSA = interfaceC716520RwtA0.sA()) != null) {
                c0s1hLJJ = vEVideoEditorSA.LJJ();
            } else {
                c0s1hLJJ = null;
            }
            if ((c0s1hLJJ instanceof C1114490f00) && (c1114490f002 = (C1114490f00) c0s1hLJJ) != null) {
                nLEModelLLJJIII = c1114490f002.LLJJIII();
            } else {
                nLEModelLLJJIII = null;
            }
            VideoPublishEditModel videoPublishEditModelB0 = this.this$0.B0();
            if (nLEModelLLJJIII != null && videoPublishEditModelB0 != null) {
                StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent2 = this.this$0;
                streamVCOriginalAudioLogicComponent2.D0();
                ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "addStreamPlayListener");
                VEVideoEditor vEVideoEditorSA2 = streamVCOriginalAudioLogicComponent2.A0().sA();
                if (vEVideoEditorSA2 != null) {
                    c0s1hLJJ2 = vEVideoEditorSA2.LJJ();
                } else {
                    c0s1hLJJ2 = null;
                }
                if ((c0s1hLJJ2 instanceof C1114490f00) && (c1114490f00 = (C1114490f00) c0s1hLJJ2) != null && (c712410RqGLLJJIJI = c1114490f00.LLJJIJI()) != null && (iNLEMediaSession = c712410RqGLLJJIJI.LIZIZ) != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) != null) {
                    iNLEPlayerLJIIIIZZ.LLILLIZIL(streamVCOriginalAudioLogicComponent2.r);
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                C0SJJ c0sjj = VoiceConversionRequestLogicComponent.e;
                String strLIZIZ = C0SFF.LIZIZ(this.$effectInList);
                c0sjj.getClass();
                String strLIZIZ2 = C0SJJ.LIZIZ(videoPublishEditModelB0, C0SJJ.LIZJ(strLIZIZ), ".wav");
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLLJJIII.LJJLIIIJL();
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
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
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
                                C0SJJ c0sjj2 = VoiceConversionRequestLogicComponent.e;
                                StringBuilder sb3 = StringBuilderCache.get();
                                String strLIZIZ3 = C0SFF.LIZIZ(effect);
                                c0sjj2.getClass();
                                sb3.append(C0SJJ.LIZJ(strLIZIZ3));
                                sb3.append(arrayList2.size());
                                sb3.append('_');
                                arrayList2.add(C0SJJ.LIZIZ(videoPublishEditModelB0, StringBuilderCache.release(sb3), ".wav"));
                                long j = 1000;
                                arrayList3.add(Boxing.boxLong(nLESegmentAudioDynamicCast.getTimeClipStart() / j));
                                arrayList4.add(Boxing.boxLong(nLESegmentAudioDynamicCast.getTimeClipEnd() / j));
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModelLLJJIII.LJJLIIIJL();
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
                    Iterator it5 = arrayList6.iterator();
                    while (it5.hasNext()) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = ((NLETrack) it5.next()).LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                        Iterator<NLETrackSlot> it6 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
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
                                C0SJJ c0sjj3 = VoiceConversionRequestLogicComponent.e;
                                StringBuilder sb5 = StringBuilderCache.get();
                                String strLIZIZ4 = C0SFF.LIZIZ(effect2);
                                c0sjj3.getClass();
                                sb5.append(C0SJJ.LIZJ(strLIZIZ4));
                                sb5.append(arrayList2.size());
                                sb5.append('_');
                                arrayList2.add(C0SJJ.LIZIZ(videoPublishEditModelB0, StringBuilderCache.release(sb5), ".wav"));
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
                if (this.this$0.e) {
                    r13 = 1;
                    iAudioParams = null;
                    ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).cancel();
                } else {
                    r13 = 1;
                    iAudioParams = null;
                }
                this.this$0.e = r13;
                C722600SFz c722600SFz = C722600SFz.LIZ;
                ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, iAudioParams, r13, iAudioParams)).init();
                C0SFB c0sfb = (C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, iAudioParams, r13, iAudioParams);
                final Effect effect4 = this.$effectInList;
                final StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent3 = this.this$0;
                final Function1<Effect, Unit> function12 = this.$onDownLoadFailed;
                final Function2<Effect, C0SJ8, Unit> function2 = this.$onDownloadSuccess;
                c0sfb.LIZLLL(new C1I1D() { // from class: X.0SF7
                    @Override // X.C1I1D
                    public final void LIZ(int i, String filePath, String msg, long j3, long j4, int i2) {
                        String name;
                        String name2;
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
                        sb6.append(streamVCOriginalAudioLogicComponent3.i);
                        sb6.append(" waitForVCAudioData:");
                        sb6.append(streamVCOriginalAudioLogicComponent3.q);
                        sb6.append(" curEffect:");
                        Effect effect5 = streamVCOriginalAudioLogicComponent3.f;
                        String name3 = null;
                        if (effect5 != null) {
                            name = effect5.getName();
                        } else {
                            name = null;
                        }
                        sb6.append(name);
                        sb6.append(" filePath:");
                        sb6.append(filePath);
                        sb6.append(" network:");
                        sb6.append(NetworkUtils.isNetworkAvailable(C765500Tth.LIZIZ()));
                        ToolsLogUtil.d(streamVoiceConversion3, StringBuilderCache.release(sb6));
                        StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent4 = streamVCOriginalAudioLogicComponent3;
                        Effect effect6 = streamVCOriginalAudioLogicComponent4.f;
                        if (effect6 != null) {
                            Effect effect7 = effect4;
                            if (filePath.length() > 0 && (!StringsKt__StringsKt.contains$default((CharSequence) filePath, (CharSequence) C0SFF.LIZIZ(effect6), false, 2, (Object) null) || !C0SFF.LIZ(effect6))) {
                                ToolsLogUtil.d(streamVoiceConversion3, "checkToDeleteTmpFile");
                                if (StringsKt__StringsKt.contains$default((CharSequence) filePath, (CharSequence) C0SFF.LIZIZ(effect7), false, 2, (Object) null)) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("checkToDeleteTmpFile-->curEffect:");
                                    Effect effect8 = streamVCOriginalAudioLogicComponent4.f;
                                    if (effect8 != null) {
                                        name3 = effect8.getName();
                                    }
                                    sb7.append(name3);
                                    sb7.append(" processEffect:");
                                    sb7.append(effect7.getName());
                                    ToolsLogUtil.d(streamVoiceConversion3, StringBuilderCache.release(sb7));
                                    C0SF5.LIZIZ(streamVCOriginalAudioLogicComponent4.z0(effect7));
                                }
                                if (!C0SFF.LIZ(effect6)) {
                                    streamVCOriginalAudioLogicComponent4.t0(true);
                                    streamVCOriginalAudioLogicComponent4.D0();
                                    return;
                                }
                                return;
                            }
                        }
                        StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent5 = streamVCOriginalAudioLogicComponent3;
                        if (streamVCOriginalAudioLogicComponent5.i || streamVCOriginalAudioLogicComponent5.f == null) {
                            BuildersKt__Builders_commonKt.launch$default(streamVCOriginalAudioLogicComponent5.d, null, null, new StreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$2(streamVCOriginalAudioLogicComponent5, effect4, null), 3, null);
                            return;
                        }
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3 && i != 4 && i != 5) {
                                    return;
                                }
                                Effect effect9 = effect4;
                                Function1<Effect, Unit> function13 = function12;
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("onStreamFailed-->statusCode:");
                                sb8.append(i2);
                                sb8.append(" effect:");
                                sb8.append(effect9.getName());
                                sb8.append(" preEffect:");
                                Effect effect10 = streamVCOriginalAudioLogicComponent5.f;
                                if (effect10 != null) {
                                    name3 = effect10.getName();
                                }
                                sb8.append(name3);
                                ToolsLogUtil.d(streamVoiceConversion3, StringBuilderCache.release(sb8));
                                BuildersKt__Builders_commonKt.launch$default(streamVCOriginalAudioLogicComponent5.d, null, null, new StreamVCOriginalAudioLogicComponent$onStreamFailed$1(streamVCOriginalAudioLogicComponent5, effect9, function13, i2, msg, null), 3, null);
                                return;
                            }
                            Effect effect11 = effect4;
                            Function2<Effect, C0SJ8, Unit> function22 = function2;
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("onStreamFinish-->effect:");
                            sb9.append(effect11.getName());
                            sb9.append(" preEffect:");
                            Effect effect12 = streamVCOriginalAudioLogicComponent5.f;
                            if (effect12 != null) {
                                name2 = effect12.getName();
                            } else {
                                name2 = null;
                            }
                            sb9.append(name2);
                            ToolsLogUtil.d(streamVoiceConversion3, StringBuilderCache.release(sb9));
                            BuildersKt__Builders_commonKt.launch$default(streamVCOriginalAudioLogicComponent5.d, null, null, new StreamVCOriginalAudioLogicComponent$onStreamFinish$1(function22, effect11, streamVCOriginalAudioLogicComponent5, null), 3, null);
                            return;
                        }
                        Effect effect13 = effect4;
                        streamVCOriginalAudioLogicComponent5.t0(false);
                        if (C0SF5.LIZ(streamVCOriginalAudioLogicComponent5.z0(effect13))) {
                            return;
                        }
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("onStreamProgress-->effect:");
                        sb10.append(effect13.getName());
                        ToolsLogUtil.d(streamVoiceConversion3, StringBuilderCache.release(sb10));
                        C0SF5.LIZLLL(streamVCOriginalAudioLogicComponent5.z0(effect13), filePath);
                        BuildersKt__Builders_commonKt.launch$default(streamVCOriginalAudioLogicComponent5.d, null, null, new StreamVCOriginalAudioLogicComponent$onStreamProgress$1(streamVCOriginalAudioLogicComponent5, effect13, null), 3, null);
                        streamVCOriginalAudioLogicComponent5.k.LIZ.LIZ(17, "origin");
                    }
                });
                ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, iAudioParams, r13, iAudioParams)).LJIILJJIL(arrayList, C0SFF.LIZIZ(this.$effectInList), arrayList2, strLIZIZ2, arrayList3, arrayList4);
                return Unit.INSTANCE;
            }
            this.$onDownLoadFailed.invoke(this.$effectInList);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
