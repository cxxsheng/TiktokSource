package com.ss.android.ugc.aweme.shortvideo.ui.creationflow;

import X.C0RQX;
import X.C0RXB;
import X.C2268221DjV;
import X.C418540GMn;
import X.C545370LKi;
import X.C701330RWe;
import X.InterfaceC418260GLl;
import android.app.Activity;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.CompositeDisposable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class InfiniComposerRecordVideoBuilder {
    public final long LIZ;
    public final int LIZIZ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();

    public InfiniComposerRecordVideoBuilder(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }

    public final void LIZLLL(Activity ctx, Intent intent, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new InfiniComposerRecordVideoBuilder$openVideoEditActivityForResult$1(shortVideoContext, this, ctx, intent, null), 2, null);
    }

    public static CreationData LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
        String stringExtra;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CreationData creationData = new CreationData();
        creationData.setRestoreType(shortVideoContext.b.a);
        InfiniProjectData editorData = creationData.getEditorData();
        if (intent == null || (stringExtra = intent.getStringExtra("extra_perf_pre_page")) == null) {
            stringExtra = "camera_record_video";
        }
        editorData.setEditorPrePage(stringExtra);
        Iterator<T> it = C2268221DjV.LIZ().LJJIIJ().LJJIIJ(creationData).iterator();
        while (it.hasNext()) {
            ((InterfaceC418260GLl) it.next()).LIZ(intent, infiniComposer, shortVideoContext);
        }
        C545370LKi.LIZ(creationData, shortVideoContext.U6);
        creationData.getEditorData().getTimeStamp().recordLaunchTime(infiniComposer.getFirstFrameStartTime(), jCurrentTimeMillis, System.currentTimeMillis());
        return creationData;
    }

    public static void LIZJ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
        Serializable serializable;
        Effect effect;
        AICreationModel aICreationModelLJI = C701330RWe.LJI(shortVideoContext);
        if (aICreationModelLJI != null || (intent != null && (aICreationModelLJI = (AICreationModel) intent.getParcelableExtra("extra_ai_creation_model")) != null)) {
            ((PackComposer) CollectionsKt___CollectionsKt.first((List) infiniComposer.getPacks())).aiCreationComposer(new ALambdaS893S0100000_9(aICreationModelLJI, 575));
            if (!aICreationModelLJI.isAICreationProp() && (effect = aICreationModelLJI.getEffect()) != null && C418540GMn.LJJIL(effect) && C0RQX.LJJIJLIJ(aICreationModelLJI.getEffect())) {
                infiniComposer.audio(AFLambdaS371S0000000_16.get$arr$(318));
            }
            Effect effect2 = aICreationModelLJI.getEffect();
            if (effect2 != null) {
                if (Intrinsics.areEqual(C0RXB.LIZJ(shortVideoContext, effect2), Boolean.TRUE)) {
                    serializable = ProfileManager.VERSION;
                } else {
                    serializable = 0;
                }
                intent.putExtra("is_default_prop", serializable);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(android.content.Intent r16, android.app.Activity r17, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r18, com.ss.android.ugc.aweme.services.composer.common.Creation r19, java.lang.String r20, com.ss.ugc.aweme.creation.DataConfig r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            r15 = this;
            r4 = r22
            r8 = r16
            r3 = r19
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder$buildComposerModel$1
            if (r0 == 0) goto Lca
            r14 = r4
            com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder$buildComposerModel$1 r14 = (com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder$buildComposerModel$1) r14
            int r2 = r14.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lca
            int r2 = r2 - r1
            r14.label = r2
        L18:
            java.lang.Object r1 = r14.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r4 = 1
            if (r0 == 0) goto L3e
            if (r0 != r4) goto Ld1
            java.lang.Object r3 = r14.L$1
            com.ss.android.ugc.aweme.services.composer.common.Creation r3 = (com.ss.android.ugc.aweme.services.composer.common.Creation) r3
            java.lang.Object r8 = r14.L$0
            android.content.Intent r8 = (android.content.Intent) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L30:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0KOt r0 = r0.LJJIIJZLJL()
            r0.LIZJ(r8, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r3 == 0) goto Ld9
            com.ss.ugc.aweme.EditorComposer r10 = r3.getInfiniEditor()
            if (r10 == 0) goto Ld9
            java.util.List r0 = r10.getInstances()
            java.util.Iterator r7 = r0.iterator()
        L51:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r7.next()
            com.ss.ugc.aweme.EditorInstance r0 = (com.ss.ugc.aweme.EditorInstance) r0
            com.ss.ugc.aweme.sticker.StickersConfig r0 = r0.getStickerConfig()
            if (r0 == 0) goto L51
            java.util.List r0 = r0.getInfoSticker()
            if (r0 == 0) goto L51
            java.util.Iterator r6 = r0.iterator()
        L6d:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r5 = r6.next()
            com.ss.ugc.aweme.sticker.InfoStickerConfig r5 = (com.ss.ugc.aweme.sticker.InfoStickerConfig) r5
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat
            r1 = 0
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat r5 = (com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat) r5
            if (r5 == 0) goto L86
            java.lang.String r1 = r5.getEffectIdentifer()
        L86:
            com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompatPoll r0 = com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompatPoll.INSTANCE
            java.util.Map r0 = r0.getCompatEffectMap()
            java.lang.Object r1 = r0.get(r1)
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto L6d
            if (r5 == 0) goto L6d
            java.lang.Object r0 = r1.getFirst()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            r5.setEffect(r0)
            java.lang.Object r0 = r1.getSecond()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            r5.setAnimEffect(r0)
            goto L6d
        La9:
            r5 = r1
            goto L86
        Lab:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0KOt r6 = r0.LJJIIJZLJL()
            io.reactivex.disposables.CompositeDisposable r12 = r15.LIZJ
            r14.L$0 = r8
            r14.L$1 = r3
            r14.label = r4
            r11 = r21
            r13 = r20
            r9 = r18
            r7 = r17
            java.lang.Object r0 = r6.LJ(r7, r8, r9, r10, r11, r12, r13, r14)
            if (r0 != r2) goto L30
            return r2
        Lca:
            com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder$buildComposerModel$1 r14 = new com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder$buildComposerModel$1
            r14.<init>(r15, r4)
            goto L18
        Ld1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Ld9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder.LIZ(android.content.Intent, android.app.Activity, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.android.ugc.aweme.services.composer.common.Creation, java.lang.String, com.ss.ugc.aweme.creation.DataConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
