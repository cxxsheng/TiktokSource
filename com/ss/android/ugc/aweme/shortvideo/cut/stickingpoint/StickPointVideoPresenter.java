package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.C0S1H;
import X.C0S6S;
import X.C1900810zSG;
import X.C1G59;
import X.C2181981AKz;
import X.C429380Glp;
import X.C676810QZw;
import X.C712410RqG;
import X.C715310Ruw;
import X.C720120S6l;
import X.C720140S6n;
import X.InterfaceC546680LPj;
import X.InterfaceC720030S6c;
import X.InterfaceC720200S6t;
import Y.ACallableS26S0110000_17;
import Y.AContinuationS664S0100000_13;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.model.StickPointVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import dmt.av.video.editorfactory.NLECreativeExperiment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes10.dex */
public class StickPointVideoPresenter {
    public C0S1H LIZ;
    public AVMusic LIZIZ;
    public InterfaceC720030S6c LIZLLL;
    public int LJFF;
    public final StickPointAlgorithmHandler LJI;
    public final HashMap<String, List<StickPointVideoSegment>> LIZJ = new HashMap<>();
    public int LJ = -1;

    public final void LIZLLL() {
        C0S1H c0s1h;
        if (!LIZJ() && (c0s1h = this.LIZ) != null) {
            c0s1h.play();
        }
    }

    public StickPointVideoPresenter() {
        StickPointAlgorithmHandler stickPointAlgorithmHandler = new StickPointAlgorithmHandler();
        this.LJI = stickPointAlgorithmHandler;
        stickPointAlgorithmHandler.LIZ = new InterfaceC720200S6t() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter.1
            @Override // X.InterfaceC720200S6t
            public final int LIZIZ(final String audioPath, final int i, final int i2, final VEAlgorithmPath veAlgorithmPath, String str) {
                Intrinsics.checkNotNullParameter(audioPath, "audioPath");
                Intrinsics.checkNotNullParameter(veAlgorithmPath, "veAlgorithmPath");
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = -1;
                final StickPointVideoPresenter stickPointVideoPresenter = StickPointVideoPresenter.this;
                C0S1H c0s1h = stickPointVideoPresenter.LIZ;
                if (c0s1h != null) {
                    C715310Ruw.LIZLLL("setMusicAndResult", c0s1h, new Function1<C712410RqG, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$1$setMusicAndResult$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C712410RqG c712410RqG) {
                            C712410RqG it = c712410RqG;
                            Intrinsics.checkNotNullParameter(it, "it");
                            intRef.element = it.LJFF().LIZ().LIZIZ(audioPath, i, i2, veAlgorithmPath);
                            C0S6S c0s6s = C0S6S.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setMusicAndResult NLE ");
                            sb.append(intRef.element);
                            C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
                            MusicBgmParams musicBgmParamsLJJLI = it.LJFF().LJJLI();
                            if (musicBgmParamsLJJLI != null) {
                                musicBgmParamsLJJLI.LJII = 0.5f;
                            }
                            NLECreativeExperiment.LIZ.getClass();
                            if (NLECreativeExperiment.LJFF) {
                                C1G59.LJIILIIL(c0s6s, "AdvancedEditorOpen NLE restoreAllVideoSound");
                                C0S1H c0s1h2 = stickPointVideoPresenter.LIZ;
                                if (c0s1h2 != null) {
                                    c0s1h2.LJFF();
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                return intRef.element;
            }

            @Override // X.InterfaceC720200S6t
            public final Object LIZ(final String str, final int i, final int i2, final VEAlgorithmPath vEAlgorithmPath, Continuation<? super Integer> continuation) {
                final StickPointVideoPresenter stickPointVideoPresenter = StickPointVideoPresenter.this;
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = -1;
                C0S1H c0s1h = stickPointVideoPresenter.LIZ;
                if (c0s1h == null) {
                    Integer numBoxInt = Boxing.boxInt(-1);
                    Result.m1866constructorimpl(numBoxInt);
                    safeContinuation.resumeWith(numBoxInt);
                } else {
                    Intrinsics.checkNotNull(c0s1h);
                    C715310Ruw.LIZLLL("setMusicAndResult", c0s1h, new Function1<C712410RqG, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$1$setMusicAndResultSuspend$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C712410RqG c712410RqG) {
                            C712410RqG editorPro = c712410RqG;
                            Intrinsics.checkNotNullParameter(editorPro, "editorPro");
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(intRef, stickPointVideoPresenter, editorPro, str, i, i2, vEAlgorithmPath, safeContinuation, null), 3, null);
                            return Unit.INSTANCE;
                        }

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$1$setMusicAndResultSuspend$2$1$1", f = "StickPointVideoPresenter.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$1$setMusicAndResultSuspend$2$1$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public final /* synthetic */ String $audioPath;
                            public final /* synthetic */ C712410RqG $editorPro;
                            public final /* synthetic */ Continuation<Integer> $it;
                            public final /* synthetic */ Ref.IntRef $result;
                            public final /* synthetic */ int $trimIn;
                            public final /* synthetic */ int $trimOut;
                            public final /* synthetic */ VEAlgorithmPath $veAlgorithmPath;
                            public Object L$0;
                            public int label;
                            public final /* synthetic */ StickPointVideoPresenter this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            public AnonymousClass1(Ref.IntRef intRef, StickPointVideoPresenter stickPointVideoPresenter, C712410RqG c712410RqG, String str, int i, int i2, VEAlgorithmPath vEAlgorithmPath, Continuation<? super Integer> continuation, Continuation<? super AnonymousClass1> continuation2) {
                                super(2, continuation2);
                                this.$result = intRef;
                                this.this$0 = stickPointVideoPresenter;
                                this.$editorPro = c712410RqG;
                                this.$audioPath = str;
                                this.$trimIn = i;
                                this.$trimOut = i2;
                                this.$veAlgorithmPath = vEAlgorithmPath;
                                this.$it = continuation;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$result, this.this$0, this.$editorPro, this.$audioPath, this.$trimIn, this.$trimOut, this.$veAlgorithmPath, this.$it, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r10v0, types: [X.0S6R] */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Ref.IntRef intRef;
                                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i != 0) {
                                    if (i == 1) {
                                        intRef = (Ref.IntRef) this.L$0;
                                        ResultKt.throwOnFailure(obj);
                                    } else {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                } else {
                                    ResultKt.throwOnFailure(obj);
                                    intRef = this.$result;
                                    StickPointVideoPresenter stickPointVideoPresenter = this.this$0;
                                    C712410RqG c712410RqG = this.$editorPro;
                                    String str = this.$audioPath;
                                    int i2 = this.$trimIn;
                                    int i3 = this.$trimOut;
                                    VEAlgorithmPath vEAlgorithmPath = this.$veAlgorithmPath;
                                    this.L$0 = intRef;
                                    this.label = 1;
                                    stickPointVideoPresenter.getClass();
                                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                                    c712410RqG.LJFF().LIZ().LIZ(str, i2, i3, vEAlgorithmPath, 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x009c: INVOKE 
                                          (wrap:X.0S09:0x0093: INVOKE 
                                          (wrap:X.0Rru:0x008f: INVOKE (r2v0 'c712410RqG' X.0RqG) VIRTUAL call: X.0RqG.LJFF():X.0Rru A[MD:():X.0Rru (m), WRAPPED] (LINE:17170575))
                                         INTERFACE call: X.0Rru.LIZ():X.0S09 A[MD:():X.0S09 (m), WRAPPED] (LINE:17170579))
                                          (r6v0 'str' java.lang.String)
                                          (r7v0 'i2' int)
                                          (r8v0 'i3' int)
                                          (r9v0 'vEAlgorithmPath' com.ss.android.vesdk.clipparam.VEAlgorithmPath)
                                          (wrap:??:0x0099: CONSTRUCTOR (r1v1 'safeContinuation' kotlin.coroutines.SafeContinuation A[DONT_INLINE]) A[MD:(kotlin.coroutines.SafeContinuation):void (m), WRAPPED] (LINE:17170585) call: X.0S6R.<init>(kotlin.coroutines.SafeContinuation):void type: CONSTRUCTOR)
                                         INTERFACE call: X.0S09.LIZ(java.lang.String, int, int, com.ss.android.vesdk.clipparam.VEAlgorithmPath, X.0S6R):void A[MD:(java.lang.String, int, int, com.ss.android.vesdk.clipparam.VEAlgorithmPath, X.0S6R):void (m)] (LINE:17170588) in method: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$1$setMusicAndResultSuspend$2$1.1.invokeSuspend(java.lang.Object):java.lang.Object, file: classes10.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: X.0S6R, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 21 more
                                        */
                                    /*
                                        this = this;
                                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                        int r0 = r11.label
                                        r1 = 1
                                        if (r0 == 0) goto L6e
                                        if (r0 != r1) goto Laf
                                        java.lang.Object r3 = r11.L$0
                                        kotlin.jvm.internal.Ref$IntRef r3 = (kotlin.jvm.internal.Ref.IntRef) r3
                                        kotlin.ResultKt.throwOnFailure(r12)
                                    L12:
                                        java.lang.Number r12 = (java.lang.Number) r12
                                        int r0 = r12.intValue()
                                        r3.element = r0
                                        X.0S6S r2 = X.C0S6S.LIZIZ
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        java.lang.String r0 = "setMusicAndResult NLE "
                                        r1.append(r0)
                                        kotlin.jvm.internal.Ref$IntRef r0 = r11.$result
                                        int r0 = r0.element
                                        r1.append(r0)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                        X.C1G59.LJIILIIL(r2, r0)
                                        X.0RqG r0 = r11.$editorPro
                                        X.0Rru r0 = r0.LJFF()
                                        com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r1 = r0.LJJLI()
                                        if (r1 == 0) goto L43
                                        r0 = 1056964608(0x3f000000, float:0.5)
                                        r1.LJII = r0
                                    L43:
                                        dmt.av.video.editorfactory.NLECreativeExperiment r0 = dmt.av.video.editorfactory.NLECreativeExperiment.LIZ
                                        r0.getClass()
                                        boolean r0 = dmt.av.video.editorfactory.NLECreativeExperiment.LJFF
                                        if (r0 == 0) goto L5b
                                        java.lang.String r0 = "AdvancedEditorOpen NLE restoreAllVideoSound"
                                        X.C1G59.LJIILIIL(r2, r0)
                                        com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter r0 = r11.this$0
                                        X.0S1H r0 = r0.LIZ
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                                        r0.LJFF()
                                    L5b:
                                        kotlin.coroutines.Continuation<java.lang.Integer> r1 = r11.$it
                                        kotlin.jvm.internal.Ref$IntRef r0 = r11.$result
                                        int r0 = r0.element
                                        java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
                                        kotlin.Result.m1866constructorimpl(r0)
                                        r1.resumeWith(r0)
                                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                        return r0
                                    L6e:
                                        kotlin.ResultKt.throwOnFailure(r12)
                                        kotlin.jvm.internal.Ref$IntRef r3 = r11.$result
                                        com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter r0 = r11.this$0
                                        X.0RqG r2 = r11.$editorPro
                                        java.lang.String r6 = r11.$audioPath
                                        int r7 = r11.$trimIn
                                        int r8 = r11.$trimOut
                                        com.ss.android.vesdk.clipparam.VEAlgorithmPath r9 = r11.$veAlgorithmPath
                                        r11.L$0 = r3
                                        r11.label = r1
                                        r0.getClass()
                                        kotlin.coroutines.SafeContinuation r1 = new kotlin.coroutines.SafeContinuation
                                        kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r11)
                                        r1.<init>(r0)
                                        X.0Rru r0 = r2.LJFF()
                                        X.0S09 r5 = r0.LIZ()
                                        X.0S6R r10 = new X.0S6R
                                        r10.<init>(r1)
                                        r5.LIZ(r6, r7, r8, r9, r10)
                                        java.lang.Object r12 = r1.getOrThrow()
                                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                        if (r12 != r0) goto Lac
                                        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r11)
                                    Lac:
                                        if (r12 != r4) goto L12
                                        return r4
                                    Laf:
                                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                        r1.<init>(r0)
                                        throw r1
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$1$setMusicAndResultSuspend$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                }
                            }
                        });
                    }
                    Object orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                    return orThrow;
                }
            };
        }

        public final boolean LIZJ() {
            C0S1H c0s1h = this.LIZ;
            if (c0s1h == null) {
                return false;
            }
            try {
                Intrinsics.checkNotNull(c0s1h);
                if (c0s1h.getState() != VEEditor.VEState.STARTED) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.sti20", "ispla2", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }

        public final void LJII() {
            Ref.IntRef intRef = new Ref.IntRef();
            C0S1H c0s1h = this.LIZ;
            Intrinsics.checkNotNull(c0s1h);
            C715310Ruw.LIZLLL("restoreVideoOriginVoice", c0s1h, new ALambdaS490S0200000_17(intRef, this, 67));
        }

        public final void LJFF() {
            List<VideoSegment> listLIZJ;
            String str = C1900810zSG.LIZ;
            InterfaceC720030S6c interfaceC720030S6c = this.LIZLLL;
            if (interfaceC720030S6c != null && (listLIZJ = interfaceC720030S6c.LIZJ()) != null) {
                for (VideoSegment videoSegment : listLIZJ) {
                    if (C429380Glp.LIZIZ(C429380Glp.LIZ, videoSegment.LJI(false))) {
                        videoSegment.c = PageSessionHandleDelay.DEFAULT;
                    }
                }
            }
        }

        public final void LJIIJ() {
            C0S1H c0s1h = this.LIZ;
            if (c0s1h == null || this.LJ < 0 || c0s1h.LJIIIIZZ() != 0) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new StickPointVideoPresenter$startSmartCut$1(this, null), 3, null);
        }

        public final void LJIIIIZZ(long j) {
            C0S1H c0s1h = this.LIZ;
            if (c0s1h != null) {
                c0s1h.LJJJJZ((int) j, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
            }
        }

        public final long LIZIZ(int i) {
            InterfaceC720030S6c interfaceC720030S6c = this.LIZLLL;
            long jLJ = 0;
            if (interfaceC720030S6c != null) {
                Intrinsics.checkNotNull(interfaceC720030S6c);
                List<VideoSegment> listLIZJ = interfaceC720030S6c.LIZJ();
                if (C676810QZw.LIZ(listLIZJ)) {
                    return 0L;
                }
                if (i >= 0 && i < listLIZJ.size()) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (!listLIZJ.get(i2).j) {
                            jLJ += listLIZJ.get(i2).LJ() - listLIZJ.get(i2).LJIIIIZZ();
                        }
                    }
                }
            }
            return jLJ;
        }

        public static void LJI(VEClipAlgorithmParam vEClipAlgorithmParam, VideoSegment videoSegment) {
            int i;
            String str = C1900810zSG.LIZ;
            if (C429380Glp.LIZIZ(C429380Glp.LIZ, videoSegment.LJI(false)) && (i = vEClipAlgorithmParam.range) > 3000) {
                videoSegment.c = i;
            }
        }

        public final void LJIIL(InterfaceC546680LPj interfaceC546680LPj, boolean z) {
            Task.callInBackground(new ACallableS26S0110000_17(this, z, 1)).continueWith(new AContinuationS664S0100000_13(interfaceC546680LPj, 1), Task.UI_THREAD_EXECUTOR);
        }

        public final void LIZ(List list, int i, C720140S6n c720140S6n) {
            if (this.LIZ == null || C676810QZw.LIZ(list)) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StickPointVideoPresenter$addVideoList$1(i, list, this, c720140S6n, null), 3, null);
        }

        public final void LJIIJJI(int i, int i2, C2181981AKz c2181981AKz) {
            if (i == i2) {
                c2181981AKz.onFailed();
            } else {
                if (this.LIZ == null || this.LJ < 0) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StickPointVideoPresenter$swapVideo$1(this, i, i2, c2181981AKz, null), 3, null);
            }
        }

        public void LJ(int i, List videoSegments, List veClipAlgorithmParams) {
            boolean zLIZ;
            Intrinsics.checkNotNullParameter(videoSegments, "videoSegments");
            Intrinsics.checkNotNullParameter(veClipAlgorithmParams, "veClipAlgorithmParams");
            Iterator it = videoSegments.iterator();
            while (it.hasNext()) {
                VideoSegment videoSegment = (VideoSegment) it.next();
                Iterator it2 = veClipAlgorithmParams.iterator();
                while (it2.hasNext()) {
                    VEClipAlgorithmParam vEClipAlgorithmParam = (VEClipAlgorithmParam) it2.next();
                    if (vEClipAlgorithmParam.index == videoSegment.a) {
                        LJI(vEClipAlgorithmParam, videoSegment);
                        StickPointVideoSegment stickPointVideoSegment = videoSegment.p;
                        long j = 0;
                        if (stickPointVideoSegment == null) {
                            if (i == 5) {
                                j = vEClipAlgorithmParam.trimIn;
                            }
                            videoSegment.p = new StickPointVideoSegment(videoSegment.a, j, vEClipAlgorithmParam.range, videoSegment.c);
                            InterfaceC720030S6c interfaceC720030S6c = this.LIZLLL;
                            if (interfaceC720030S6c == null) {
                                zLIZ = false;
                            } else {
                                Intrinsics.checkNotNull(interfaceC720030S6c);
                                zLIZ = interfaceC720030S6c.LIZ();
                            }
                            videoSegment.q = zLIZ;
                        } else if (i == 5) {
                            stickPointVideoSegment.resetVideoStartTime(vEClipAlgorithmParam.trimIn, vEClipAlgorithmParam.range);
                        } else if (i != 2 && i != 6) {
                            if (i == 1 || i == 4 || i == 3) {
                                stickPointVideoSegment.updateVideoStartTime(vEClipAlgorithmParam.range);
                            }
                        } else {
                            HashMap<String, List<StickPointVideoSegment>> map = this.LIZJ;
                            AVMusic aVMusic = this.LIZIZ;
                            Intrinsics.checkNotNull(aVMusic);
                            List<StickPointVideoSegment> list = map.get(aVMusic.getMusicId());
                            if (C676810QZw.LIZ(list)) {
                                videoSegment.p.updateVideoStartTime(vEClipAlgorithmParam.range);
                            } else {
                                Intrinsics.checkNotNull(list);
                                StickPointVideoSegment stickPointVideoSegment2 = null;
                                for (StickPointVideoSegment stickPointVideoSegment3 : list) {
                                    if (stickPointVideoSegment3.getVideoIndex() == videoSegment.a) {
                                        stickPointVideoSegment2 = stickPointVideoSegment3;
                                    }
                                }
                                if (stickPointVideoSegment2 != null) {
                                    videoSegment.p.resetVideoStartTime(stickPointVideoSegment2.getVideoStart(), stickPointVideoSegment2.getVideoRange());
                                } else {
                                    videoSegment.p.resetVideoStartTime(0L, vEClipAlgorithmParam.range);
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJIILIIL(int r8, int r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            /*
                r7 = this;
                boolean r0 = r10 instanceof com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$updateVideoSegmentStickPointRangeInfoSuspend$1
                if (r0 == 0) goto La9
                r5 = r10
                com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$updateVideoSegmentStickPointRangeInfoSuspend$1 r5 = (com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$updateVideoSegmentStickPointRangeInfoSuspend$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto La9
                int r2 = r2 - r1
                r5.label = r2
            L12:
                java.lang.Object r1 = r5.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r6 = 1
                if (r0 == 0) goto L36
                if (r0 != r6) goto Lb0
                int r9 = r5.I$0
                java.lang.Object r2 = r5.L$1
                X.0S6c r2 = (X.InterfaceC720030S6c) r2
                java.lang.Object r0 = r5.L$0
                com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter r0 = (com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter) r0
                kotlin.ResultKt.throwOnFailure(r1)
            L2c:
                long r0 = r0.LIZIZ(r9)
                r2.LIZIZ(r0)
            L33:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L36:
                kotlin.ResultKt.throwOnFailure(r1)
                int r0 = r7.LJ
                if (r0 < 0) goto Lc0
                X.0S6c r0 = r7.LIZLLL
                if (r0 == 0) goto Lb8
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                java.util.List r3 = r0.LIZJ()
                boolean r0 = X.C676810QZw.LIZ(r3)
                if (r0 == 0) goto L51
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L51:
                X.0S1H r1 = r7.LIZ
                if (r1 == 0) goto L6e
                int r0 = r7.LJ
                if (r0 < 0) goto L6e
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                java.util.List r2 = r1.LJI()
            L60:
                boolean r0 = X.C676810QZw.LIZ(r2)
                if (r0 == 0) goto L70
                r0 = 0
                r7.LJIIIIZZ(r0)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L6e:
                r2 = 0
                goto L60
            L70:
                if (r2 == 0) goto L80
                java.util.Iterator r1 = r2.iterator()
            L76:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L80
                r1.next()
                goto L76
            L80:
                java.util.Iterator r1 = r3.iterator()
            L84:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L8e
                r1.next()
                goto L84
            L8e:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                r7.LJ(r8, r3, r2)
                X.0S6c r2 = r7.LIZLLL
                if (r2 == 0) goto L33
                r5.L$0 = r7
                r5.L$1 = r2
                r5.I$0 = r9
                r5.label = r6
                java.lang.Object r0 = r2.LIZLLL(r8, r3, r5)
                if (r0 != r4) goto La7
                return r4
            La7:
                r0 = r7
                goto L2c
            La9:
                com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$updateVideoSegmentStickPointRangeInfoSuspend$1 r5 = new com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$updateVideoSegmentStickPointRangeInfoSuspend$1
                r5.<init>(r7, r10)
                goto L12
            Lb0:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            Lb8:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "stickpoint listener not init"
                r1.<init>(r0)
                throw r1
            Lc0:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter.LJIILIIL(int, int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void LJIIIZ(AVMusic aVMusic, int i, int i2, boolean z, InterfaceC546680LPj interfaceC546680LPj) {
            C0S6S c0s6s = C0S6S.LIZIZ;
            C1G59.LJIILIIL(c0s6s, "startDefaultStickPoint start 5");
            this.LIZIZ = aVMusic;
            this.LJI.LIZIZ = aVMusic;
            if (this.LIZ != null) {
                if (aVMusic != null && aVMusic.getStickPointMusicAlg() != null) {
                    String strLJFF = C1900810zSG.LJFF(aVMusic);
                    if (!C720120S6l.LIZ(strLJFF) && !FileUtils.LIZJ(strLJFF)) {
                        C1G59.LJI(c0s6s, "startDefaultStickPoint error file not exist");
                        return;
                    }
                    this.LJI.getClass();
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new StickPointVideoPresenter$startDefaultStickPoint$3(this, aVMusic, i, StickPointAlgorithmHandler.LIZIZ(aVMusic), i2, z, interfaceC546680LPj, null), 3, null);
                    return;
                }
                C1G59.LJI(c0s6s, "startDefaultStickPoint error musicModel.stickPointMusicAlg is null");
                return;
            }
            C1G59.LJI(c0s6s, "startDefaultStickPoint error isValidEditor false");
        }
    }
