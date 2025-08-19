package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel;

import X.C1098190eZi;
import X.C1898770zOy;
import X.C1FNM;
import X.C756850Tfk;
import android.graphics.Point;
import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.model.VideoMetaDataInfo;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$onPlayProgress$2;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes19.dex */
public /* synthetic */ class GenericTemplateCutComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function3<Point, SurfaceView, Boolean, INLEMediaRuntime> {
    public GenericTemplateCutComponent$sceneActions$1$1(Object obj) {
        super(3, obj, GenericTemplateCutComponent.class, "initNLESession", "initNLESession(Landroid/graphics/Point;Landroid/view/SurfaceView;Z)Lcom/bytedance/ies/nle/editor_jni/INLEMediaRuntime;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ INLEMediaRuntime invoke(Point point, SurfaceView surfaceView, Boolean bool) {
        return invoke(point, surfaceView, bool.booleanValue());
    }

    public final INLEMediaRuntime invoke(Point p0, SurfaceView p1, boolean z) {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        INLEPlayer iNLEPlayerLJIIIIZZ3;
        INLEPlayer iNLEPlayerLJIIIIZZ4;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        final GenericTemplateCutComponent genericTemplateCutComponent = (GenericTemplateCutComponent) this.receiver;
        MediaItem mediaItem = genericTemplateCutComponent.r;
        if (mediaItem == null) {
            return null;
        }
        genericTemplateCutComponent.v = false;
        NLEMediaSessionPublic nLEMediaSessionPublic = genericTemplateCutComponent.f13375m;
        if (nLEMediaSessionPublic == null) {
            NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
            nLEMediaConfig.LJIIZILJ(C1898770zOy.LIZ(C1FNM.LIZIZ.LIZ, false).getAbsolutePath());
            NLEMediaSessionPublic nLEMediaSessionPublicLIZ = C756850Tfk.LIZ(nLEMediaConfig, p1, null);
            genericTemplateCutComponent.f13375m = nLEMediaSessionPublicLIZ;
            INLEPlayer iNLEPlayerLJIIIIZZ5 = nLEMediaSessionPublicLIZ.LJIIIIZZ();
            if (iNLEPlayerLJIIIIZZ5 != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ5).P0(new INLEListenerCommon() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$initNLESession$1

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$initNLESession$1$1", f = "GenericTemplateCutComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$initNLESession$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int label;
                        public final /* synthetic */ GenericTemplateCutComponent this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(GenericTemplateCutComponent genericTemplateCutComponent, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.this$0 = genericTemplateCutComponent;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.this$0, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label == 0) {
                                ResultKt.throwOnFailure(obj);
                                GenericTemplateCutComponent genericTemplateCutComponent = this.this$0;
                                if (!genericTemplateCutComponent.v) {
                                    genericTemplateCutComponent.v = true;
                                    MediaItem mediaItem = genericTemplateCutComponent.r;
                                    if (mediaItem != null) {
                                        genericTemplateCutComponent.z0((int) mediaItem.getSourceStartTime(), true);
                                    }
                                }
                                this.this$0.setState(AFLambdaS371S0000000_16.get$arr$(450));
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }

                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                    public final void LLIIIL(int i, long j, float f, String str) {
                        long j2;
                        long jSlotDuration;
                        if (i != 4098) {
                            if (i == 4116) {
                                ToolsLogUtil.d(C1098190eZi.LIZIZ, "GenericTemplateCutComponent", "initPlayer callback: TE_INFO_VIDEO_PROCESSOR_PREPARED");
                                GenericTemplateCutComponent genericTemplateCutComponent2 = genericTemplateCutComponent;
                                BuildersKt__Builders_commonKt.launch$default(genericTemplateCutComponent2.i, null, null, new AnonymousClass1(genericTemplateCutComponent2, null), 3, null);
                                return;
                            }
                            return;
                        }
                        ToolsLogUtil.d(C1098190eZi.LIZIZ, "GenericTemplateCutComponent", "initPlayer callback: TE_INFO_EOF");
                        GenericTemplateCutComponent genericTemplateCutComponent3 = genericTemplateCutComponent;
                        VideoMetaDataInfo videoMetaDataInfo = genericTemplateCutComponent3.s;
                        if (videoMetaDataInfo != null) {
                            j2 = videoMetaDataInfo.c;
                        } else {
                            j2 = 0;
                        }
                        MediaItem mediaItem2 = genericTemplateCutComponent3.r;
                        if (mediaItem2 != null) {
                            jSlotDuration = mediaItem2.slotDuration();
                        } else {
                            jSlotDuration = j2;
                        }
                        genericTemplateCutComponent3.setState(new ALambdaS21S0000100_16(j2, 24));
                        BuildersKt__Builders_commonKt.launch$default(genericTemplateCutComponent3.i, null, null, new GenericTemplateCutComponent$onPlayProgress$2(j2, genericTemplateCutComponent3, jSlotDuration, null), 3, null);
                    }
                });
            }
            NLEMediaSessionPublic nLEMediaSessionPublic2 = genericTemplateCutComponent.f13375m;
            if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ4 = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ4).X0(new INLEListenerFirstFrame() { // from class: X.0eZg
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
                    public final void LJIILLIIL() {
                        ToolsLogUtil.d(C1098190eZi.LIZIZ, "GenericTemplateCutComponent", "first frame");
                    }
                });
            }
            NLEMediaSessionPublic nLEMediaSessionPublic3 = genericTemplateCutComponent.f13375m;
            if (nLEMediaSessionPublic3 != null && (iNLEPlayerLJIIIIZZ3 = nLEMediaSessionPublic3.LJIIIIZZ()) != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ3).W0(new INLEListenerVideoOutput() { // from class: X.0QVE
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput
                    public final void LLLILZLLLI(int i, long j) {
                        long jSlotDuration;
                        long jLIZ = C724850SOq.LIZ(j);
                        GenericTemplateCutComponent genericTemplateCutComponent2 = genericTemplateCutComponent;
                        MediaItem mediaItem2 = genericTemplateCutComponent2.r;
                        if (mediaItem2 != null) {
                            jSlotDuration = mediaItem2.slotDuration();
                        } else {
                            jSlotDuration = 0;
                        }
                        genericTemplateCutComponent2.setState(new ALambdaS21S0000100_16(jLIZ, 24));
                        BuildersKt__Builders_commonKt.launch$default(genericTemplateCutComponent2.i, null, null, new GenericTemplateCutComponent$onPlayProgress$2(jLIZ, genericTemplateCutComponent2, jSlotDuration, null), 3, null);
                    }
                });
            }
            genericTemplateCutComponent.A0(mediaItem, p0, false);
            NLEMediaSessionPublic nLEMediaSessionPublic4 = genericTemplateCutComponent.f13375m;
            if (nLEMediaSessionPublic4 != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic4.LJIIIIZZ()) != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).prepare();
            }
        } else {
            INLEPlayer iNLEPlayerLJIIIIZZ6 = nLEMediaSessionPublic.LJIIIIZZ();
            if (iNLEPlayerLJIIIIZZ6 != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ6).stop();
            }
            genericTemplateCutComponent.A0(mediaItem, p0, z);
            NLEMediaSessionPublic nLEMediaSessionPublic5 = genericTemplateCutComponent.f13375m;
            if (nLEMediaSessionPublic5 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic5.LJIIIIZZ()) != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).prepare();
            }
        }
        NLEMediaSessionPublic nLEMediaSessionPublic6 = genericTemplateCutComponent.f13375m;
        if (nLEMediaSessionPublic6 == null) {
            return null;
        }
        return nLEMediaSessionPublic6.LJI();
    }
}
