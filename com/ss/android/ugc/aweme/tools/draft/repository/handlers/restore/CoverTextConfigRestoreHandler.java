package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0MDS;
import X.C426490GhA;
import X.C744490T2e;
import android.content.Context;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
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

/* loaded from: classes11.dex */
public final class CoverTextConfigRestoreHandler extends EffectTextConfigRestoreHandler {
    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler
    public final boolean LJFF(StickerItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return C744490T2e.LIZ(item);
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler
    public final List<StickerItemModel> LJII(AwemeDraft draft) {
        EffectTextModel effectTextModel;
        StickerItemModel textSticker;
        Intrinsics.checkNotNullParameter(draft, "draft");
        ArrayList arrayList = new ArrayList();
        CoverPublishModel coverPublishModelLJJII = draft.LJJII();
        if (coverPublishModelLJJII != null && (effectTextModel = coverPublishModelLJJII.getEffectTextModel()) != null && (textSticker = effectTextModel.getTextSticker()) != null) {
            arrayList.add(textSticker);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler
    public final boolean LJIIIIZZ(final C426490GhA params, final StickerItemModel item, final TextStickerData textData, final Function1<? super Integer, Unit> progressCallback) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(textData, "textData");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        Object objBlockingGet = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTextConfigRestoreHandler$restoreNormalText$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Boolean> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                BuildersKt__Builders_commonKt.launch$default(C0MDS.LIZ(), null, null, new AnonymousClass1(params, emitter, textData, this, progressCallback, item, null), 3, null);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTextConfigRestoreHandler$restoreNormalText$1$1", f = "EffectTextConfigRestoreHandler.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTextConfigRestoreHandler$restoreNormalText$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ SingleEmitter<Boolean> $emitter;
                public final /* synthetic */ StickerItemModel $item;
                public final /* synthetic */ C426490GhA $params;
                public final /* synthetic */ Function1<Integer, Unit> $progressCallback;
                public final /* synthetic */ TextStickerData $textData;
                public Object L$0;
                public int label;
                public final /* synthetic */ CoverTextConfigRestoreHandler this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass1(C426490GhA c426490GhA, SingleEmitter<Boolean> singleEmitter, TextStickerData textStickerData, CoverTextConfigRestoreHandler coverTextConfigRestoreHandler, Function1<? super Integer, Unit> function1, StickerItemModel stickerItemModel, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$params = c426490GhA;
                    this.$emitter = singleEmitter;
                    this.$textData = textStickerData;
                    this.this$0 = coverTextConfigRestoreHandler;
                    this.$progressCallback = function1;
                    this.$item = stickerItemModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.$params, this.$emitter, this.$textData, this.this$0, this.$progressCallback, this.$item, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    SingleEmitter<Boolean> singleEmitter;
                    String unzipPath;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i != 0) {
                        if (i == 1) {
                            singleEmitter = (SingleEmitter) this.L$0;
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        final Context context = this.$params.LIZJ.get();
                        if (context == null) {
                            DraftMonitorLog.LIZIZ("[RestoreDraftTask] [restoreNormalText] context is null return");
                            this.$emitter.onSuccess(Boxing.boxBoolean(false));
                            return Unit.INSTANCE;
                        }
                        String fontId = this.$textData.getFontId();
                        if (fontId != null && !StringsKt__StringsKt.isBlank(fontId)) {
                            String fontId2 = this.$textData.getFontId();
                            if (fontId2 != null) {
                                CoverTextConfigRestoreHandler coverTextConfigRestoreHandler = this.this$0;
                                Function1<Integer, Unit> function1 = this.$progressCallback;
                                TextStickerData textStickerData = this.$textData;
                                final StickerItemModel stickerItemModel = this.$item;
                                singleEmitter = this.$emitter;
                                C426490GhA c426490GhA = this.$params;
                                Effect effect = BaseEffectDownloadHandlerKt.LIZ(coverTextConfigRestoreHandler.LIZ, CollectionsKt__CollectionsJVMKt.listOf(fontId2), function1).get(fontId2);
                                if (effect != null) {
                                    unzipPath = effect.getUnzipPath();
                                } else {
                                    unzipPath = null;
                                }
                                textStickerData.setFontPath(unzipPath);
                                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0096: INVOKE (r4v1 'listListOf' java.util.List) = 
                                      (wrap:X.0TWC:0x0093: CONSTRUCTOR 
                                      (r9v1 'context' android.content.Context A[DONT_INLINE])
                                      (r3v0 'stickerItemModel' com.ss.android.ugc.aweme.editSticker.model.StickerItemModel A[DONT_INLINE])
                                     A[MD:(android.content.Context, com.ss.android.ugc.aweme.editSticker.model.StickerItemModel):void (m), WRAPPED] (LINE:17170579) call: X.0T1j.<init>(android.content.Context, com.ss.android.ugc.aweme.editSticker.model.StickerItemModel):void type: CONSTRUCTOR)
                                     STATIC call: kotlin.collections.CollectionsKt__CollectionsJVMKt.listOf(java.lang.Object):java.util.List A[DECLARE_VAR, MD:<T>:(T):java.util.List<T> (m)] (LINE:17170582) in method: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTextConfigRestoreHandler$restoreNormalText$1.1.invokeSuspend(java.lang.Object):java.lang.Object, file: classes11.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: X.0T1j, state: NOT_LOADED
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
                                    	... 39 more
                                    */
                                /*
                                    this = this;
                                    java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                    int r0 = r11.label
                                    r6 = 1
                                    if (r0 == 0) goto L35
                                    if (r0 != r6) goto Ld9
                                    java.lang.Object r5 = r11.L$0
                                    io.reactivex.SingleEmitter r5 = (io.reactivex.SingleEmitter) r5
                                    kotlin.ResultKt.throwOnFailure(r12)
                                L12:
                                    java.lang.Boolean r12 = (java.lang.Boolean) r12
                                    boolean r2 = r12.booleanValue()
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "[RestoreDraftTask] [restoreNormalText] isSuc = "
                                    r1.append(r0)
                                    r1.append(r2)
                                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZIZ(r0)
                                    java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                                    r5.onSuccess(r0)
                                L32:
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L35:
                                    kotlin.ResultKt.throwOnFailure(r12)
                                    X.0GhA r0 = r11.$params
                                    java.lang.ref.WeakReference<android.content.Context> r0 = r0.LIZJ
                                    java.lang.Object r9 = r0.get()
                                    android.content.Context r9 = (android.content.Context) r9
                                    r2 = 0
                                    if (r9 != 0) goto L56
                                    java.lang.String r0 = "[RestoreDraftTask] [restoreNormalText] context is null return"
                                    com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZIZ(r0)
                                    io.reactivex.SingleEmitter<java.lang.Boolean> r1 = r11.$emitter
                                    java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                                    r1.onSuccess(r0)
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L56:
                                    com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData r0 = r11.$textData
                                    java.lang.String r0 = r0.getFontId()
                                    if (r0 == 0) goto Le1
                                    boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                                    if (r0 != 0) goto Le1
                                    com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData r0 = r11.$textData
                                    java.lang.String r10 = r0.getFontId()
                                    if (r10 == 0) goto L32
                                    com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTextConfigRestoreHandler r0 = r11.this$0
                                    kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r8 = r11.$progressCallback
                                    com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData r4 = r11.$textData
                                    com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r3 = r11.$item
                                    io.reactivex.SingleEmitter<java.lang.Boolean> r5 = r11.$emitter
                                    X.0GhA r1 = r11.$params
                                    X.0GU1 r2 = r0.LIZ
                                    java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r10)
                                    java.util.Map r0 = com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandlerKt.LIZ(r2, r0, r8)
                                    java.lang.Object r0 = r0.get(r10)
                                    com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
                                    if (r0 == 0) goto Laf
                                    java.lang.String r0 = r0.getUnzipPath()
                                L8e:
                                    r4.setFontPath(r0)
                                    X.0T1j r0 = new X.0T1j
                                    r0.<init>(r9, r3)
                                    java.util.List r4 = kotlin.collections.CollectionsKt.listOf(r0)
                                    boolean r0 = r4.isEmpty()
                                    if (r0 == 0) goto Lb1
                                    java.lang.String r0 = "[RestoreDraftTask] [restoreNormalText] restoreList is empty return"
                                    com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZIZ(r0)
                                    java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
                                    r5.onSuccess(r0)
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                Laf:
                                    r0 = 0
                                    goto L8e
                                Lb1:
                                    com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r1.LIZ
                                    int r3 = r0.LLIIL()
                                    com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r1.LIZ
                                    int r2 = r0.LLIIJLIL()
                                    X.0GlV r1 = r1.LIZIZ
                                    com.ss.android.ugc.aweme.draft.repository.DraftResourceType r0 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.STICKER
                                    java.io.File r0 = r1.LIZLLL(r0)
                                    java.lang.String r1 = r0.getPath()
                                    java.lang.String r0 = "getPath(...)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    r11.L$0 = r5
                                    r11.label = r6
                                    java.lang.Object r12 = com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.viewSticker.ViewStickerRestoreMgr.LIZ(r4, r3, r2, r1, r11)
                                    if (r12 != r7) goto L12
                                    return r7
                                Ld9:
                                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                    r1.<init>(r0)
                                    throw r1
                                Le1:
                                    java.lang.String r0 = "[RestoreDraftTask] [restoreNormalText] textData.fontId is null return"
                                    com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZIZ(r0)
                                    io.reactivex.SingleEmitter<java.lang.Boolean> r1 = r11.$emitter
                                    java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
                                    r1.onSuccess(r0)
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTextConfigRestoreHandler$restoreNormalText$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                            }
                        }
                    }).blockingGet();
                    Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
                    return ((Boolean) objBlockingGet).booleanValue();
                }
            }
