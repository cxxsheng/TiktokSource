package com.ss.android.ugc.aweme.sticker.perf;

import X.C0RPH;
import X.C0RPJ;
import X.C0RU3;
import X.C0RU5;
import X.C0RU8;
import X.C0RU9;
import X.C1DWT;
import X.InterfaceC687550QrG;
import X.InterfaceC700130RRo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEPreloadNodeParam;
import com.ss.android.vesdk.VEPreloadNodesResult;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes9.dex */
public final class EffectMemoryPreloader {
    public static final /* synthetic */ int LJII = 0;
    public final InterfaceC687550QrG LIZ;
    public final IEffectController LIZIZ;
    public final ShortVideoContext LIZJ;
    public final InterfaceC700130RRo LIZLLL;
    public volatile String LJ;
    public boolean LJFF;
    public volatile C0RPH LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ConditionCheckResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConditionCheckResult[] $VALUES;
        public static final ConditionCheckResult ALLOW;
        public static final ConditionCheckResult BLOCK_FPS;
        public static final ConditionCheckResult BLOCK_MEMORY;

        public static EnumEntries<ConditionCheckResult> getEntries() {
            return $ENTRIES;
        }

        public static ConditionCheckResult[] values() {
            return (ConditionCheckResult[]) $VALUES.clone();
        }

        static {
            ConditionCheckResult conditionCheckResult = new ConditionCheckResult("ALLOW", 0);
            ALLOW = conditionCheckResult;
            ConditionCheckResult conditionCheckResult2 = new ConditionCheckResult("BLOCK_MEMORY", 1);
            BLOCK_MEMORY = conditionCheckResult2;
            ConditionCheckResult conditionCheckResult3 = new ConditionCheckResult("BLOCK_FPS", 2);
            BLOCK_FPS = conditionCheckResult3;
            ConditionCheckResult[] conditionCheckResultArr = {conditionCheckResult, conditionCheckResult2, conditionCheckResult3};
            $VALUES = conditionCheckResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(conditionCheckResultArr);
        }

        public static ConditionCheckResult valueOf(String str) {
            return (ConditionCheckResult) Enum.valueOf(ConditionCheckResult.class, str);
        }

        public ConditionCheckResult(String str, int i) {
        }
    }

    public static final class Companion {
        public static void LIZ(String str) {
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" EffectMemoryPreloader ");
            sb.append(str);
            ToolsLogUtil.e(c1dwt, StringBuilderCache.release(sb));
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x004d A[PHI: r5
          0x004d: PHI (r5v1 com.ss.android.ugc.effectmanager.effect.model.Effect) = 
          (r5v0 com.ss.android.ugc.effectmanager.effect.model.Effect)
          (r5v2 com.ss.android.ugc.effectmanager.effect.model.Effect)
         binds: [B:24:0x004b, B:16:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZIZ(com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource r6, com.ss.android.ugc.asve.recorder.effect.IEffectController r7) {
            /*
                java.lang.String r0 = "effectProcessor"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.PreLoadEffectResource.LIZ
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L2a
                r1 = 0
                if (r6 == 0) goto L2a
                com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r6.getEffect()
                if (r0 != 0) goto L2b
                if (r6 == 0) goto L2a
                java.lang.String r0 = r6.getEffectId()
                if (r0 == 0) goto L2a
                int r0 = r0.length()
                if (r0 != 0) goto L2b
            L2a:
                return
            L2b:
                if (r6 == 0) goto L33
                com.ss.android.ugc.effectmanager.effect.model.Effect r5 = r6.getEffect()
                if (r5 != 0) goto L4d
            L33:
                com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
                if (r0 == 0) goto Ld4
                com.ss.android.ugc.aweme.services.external.IEffectFetchService r0 = r0.getEffectFetchService()
                if (r0 == 0) goto Ld4
                if (r6 == 0) goto L47
                java.lang.String r1 = r6.getEffectId()
            L47:
                com.ss.android.ugc.effectmanager.effect.model.Effect r5 = r0.getEffect(r1)
                if (r5 == 0) goto Ld4
            L4d:
                java.lang.String r0 = r5.getEffectId()
                if (r0 == 0) goto Ld4
                java.lang.Long r4 = kotlin.text.StringsKt.toLongOrNull(r0)
                if (r4 == 0) goto Ld4
                java.lang.String r3 = r5.getUnzipPath()
                com.ss.android.ugc.effectmanager.common.utils.FileUtils r0 = com.ss.android.ugc.effectmanager.common.utils.FileUtils.INSTANCE
                boolean r0 = r0.checkFileExists(r3)
                if (r0 != 0) goto L6b
                java.lang.String r0 = "NullEffectPath"
                LIZ(r0)
                return
            L6b:
                com.ss.android.vesdk.VEPreloadNodeParam r2 = new com.ss.android.vesdk.VEPreloadNodeParam
                r2.<init>()
                r0 = 1
                r2.LIZJ = r0
                long r0 = r4.longValue()
                r2.LIZIZ = r0
                long r0 = r4.longValue()
                r2.LIZLLL = r0
                r2.LJ = r3
                java.lang.String r0 = r5.getExtra()
                if (r0 != 0) goto L8a
                java.lang.String r0 = ""
            L8a:
                r2.LJFF = r0
                java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
                com.ss.android.vesdk.VEPreloadContext r1 = new com.ss.android.vesdk.VEPreloadContext
                r1.<init>()
                com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfigModel r0 = com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfig.LIZ()
                int r0 = r0.getEffectAvailableMemory()
                r1.LIZ = r0
                com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfigModel r0 = com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfig.LIZ()
                int r0 = r0.getEffectMemoryCapacity()
                r1.LIZIZ = r0
                int r3 = r7.updateMemoryPreloadEffects(r2, r1)
                if (r3 != 0) goto Lbe
                com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor r2 = com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor.LIZ
                java.lang.String r1 = "creative_tools_pref_path_effect_record_first_frame"
                r0 = 373(0x175, float:5.23E-43)
                kotlin.jvm.internal.AFLambdaS371S0000000_16 r0 = kotlin.jvm.internal.AFLambdaS371S0000000_16.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS371S0000000_16 r0 = (kotlin.jvm.internal.AFLambdaS371S0000000_16) r0
                r2.path(r1, r0)
            Lbe:
                X.1DWT r2 = X.C1DWT.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "xmq# EffectMemoryPreloader preload effect by record same result:"
                r1.append(r0)
                r1.append(r3)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0)
                return
            Ld4:
                java.lang.String r0 = "NullEffectId"
                LIZ(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloader.Companion.LIZIZ(com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource, com.ss.android.ugc.asve.recorder.effect.IEffectController):void");
        }
    }

    public static void LIZJ(String str) {
        if (EffectMemoryPreloadConfig.LIZ().getEnableUseALog()) {
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EffectMemoryPreloader ");
            sb.append(str);
            ToolsLogUtil.i(c1dwt, StringBuilderCache.release(sb));
        }
    }

    public static String LIZIZ(Effect effect) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name:");
        sb.append(effect.getName());
        sb.append(" id:");
        sb.append(effect.getId());
        return StringBuilderCache.release(sb);
    }

    public final void LJI(C0RPH c0rph) {
        String str;
        this.LJI = c0rph;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdatePreloadStatus:");
        sb.append(c0rph);
        sb.append(" effectId:");
        if (c0rph instanceof C0RU3) {
            str = ((C0RU3) c0rph).LIZ;
        } else {
            str = "";
        }
        sb.append(str);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIIIZ(Effect effect) {
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(effect.getEffectId());
        if (longOrNull == null) {
            LJFF(effect, "NullEffectId");
            return;
        }
        String unzipPath = effect.getUnzipPath();
        if (unzipPath.length() == 0) {
            LJFF(effect, "NullEffectPath");
        } else {
            LJIIIIZZ(longOrNull.longValue(), unzipPath, effect, EffectMemoryPreloadConfig.LIZ().getAllowReleaseMemory());
        }
    }

    public final void LIZ(String cancelScene) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(cancelScene, "cancelScene");
        if (!EnableEffectMemoryPreload.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelAllPreloadEffects invoke cancelScene:");
        sb.append(cancelScene);
        LIZJ(StringBuilderCache.release(sb));
        this.LJ = null;
        if (EffectMemoryPreloadConfig.LIZ().getEnableCancelChangeStatus()) {
            C0RPH c0rph = this.LJI;
            if (c0rph instanceof C0RU8) {
                LJI(new C0RU5(((C0RU3) c0rph).LIZ, cancelScene));
            }
        }
        VEPreloadNodesResult memoryPreloadEffectsInfo = this.LIZIZ.getMemoryPreloadEffectsInfo();
        if (memoryPreloadEffectsInfo != null && (iArr = memoryPreloadEffectsInfo.LIZ) != null && iArr.length != 0) {
            if (!EffectMemoryPreloadConfig.LIZ().getEnableCancelChangeStatus()) {
                C0RPH c0rph2 = this.LJI;
                if (c0rph2 instanceof C0RU8) {
                    LJI(new C0RU5(((C0RU3) c0rph2).LIZ, cancelScene));
                }
            }
            ArrayList arrayList = new ArrayList();
            int length = memoryPreloadEffectsInfo.LIZ.length;
            for (int i = 0; i < length; i++) {
                String str = memoryPreloadEffectsInfo.LIZIZ[i];
                if (str != null && str.length() != 0) {
                    VEPreloadNodeParam vEPreloadNodeParam = new VEPreloadNodeParam();
                    vEPreloadNodeParam.LIZJ = 1L;
                    long j = memoryPreloadEffectsInfo.LIZ[i];
                    vEPreloadNodeParam.LIZIZ = j;
                    vEPreloadNodeParam.LIZLLL = j;
                    vEPreloadNodeParam.LJ = memoryPreloadEffectsInfo.LIZIZ[i];
                    vEPreloadNodeParam.LJFF = "";
                    arrayList.add(vEPreloadNodeParam);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cancelNullPath id:");
                    sb2.append(memoryPreloadEffectsInfo.LIZ[i]);
                    Companion.LIZ(StringBuilderCache.release(sb2));
                }
            }
            int iCancelMemoryPreloadEffects = this.LIZIZ.cancelMemoryPreloadEffects(arrayList);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cancelEffects result:");
            sb3.append(iCancelMemoryPreloadEffects);
            sb3.append(" size:");
            sb3.append(arrayList.size());
            LIZJ(StringBuilderCache.release(sb3));
        }
    }

    public final void LIZLLL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!EnableEffectMemoryPreload.LIZ()) {
            return;
        }
        if (EffectMemoryPreloadConfig.LIZ().getEnableBlockSamePreload()) {
            C0RPH c0rph = this.LJI;
            if (c0rph instanceof C0RU8) {
                if (Intrinsics.areEqual(effect.getEffectId(), ((C0RU3) c0rph).LIZ)) {
                    return;
                }
            } else if ((c0rph instanceof C0RU9) && Intrinsics.areEqual(effect.getEffectId(), ((C0RU3) c0rph).LIZ)) {
                return;
            }
        }
        this.LJ = null;
        if (!this.LIZLLL.LJJIJIIJIL().LJIIJ().LIZIZ(effect, true)) {
            this.LJ = effect.getEffectId();
            final String effectId = effect.getEffectId();
            LJI(new C0RU3(effectId) { // from class: X.0RU9
                public final String toString() {
                    return "WaitDownload";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectId);
                    Intrinsics.checkNotNullParameter(effectId, "effectId");
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NotDownloadAndWait ");
            sb.append(LIZIZ(effect));
            LIZJ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryMemoryPreloadEffect ");
        sb2.append(LIZIZ(effect));
        LIZJ(StringBuilderCache.release(sb2));
        LJIIIZ(effect);
    }

    public final void LJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!EnableEffectMemoryPreload.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickEffect ");
        sb.append(LIZIZ(effect));
        LIZJ(StringBuilderCache.release(sb));
        if (EffectMemoryPreloadConfig.LIZ().getEnablePreloadOnClick()) {
            LIZLLL(effect);
            return;
        }
        if (!EffectMemoryPreloadConfig.LIZ().getEnableFastCancel()) {
            return;
        }
        C0RPH c0rph = this.LJI;
        if (c0rph instanceof C0RU8) {
            if (Intrinsics.areEqual(effect.getEffectId(), ((C0RU3) c0rph).LIZ)) {
                return;
            }
            LIZ("UserClickNotSameEffectOnSuccess");
        } else {
            if (c0rph instanceof C0RU9) {
                C0RU3 c0ru3 = (C0RU3) c0rph;
                if (Intrinsics.areEqual(effect.getEffectId(), c0ru3.LIZ)) {
                    return;
                }
                this.LJ = null;
                LJI(new C0RU5(c0ru3.LIZ, "UserClickNotSameEffectOnDownload"));
                return;
            }
            if (!Intrinsics.areEqual(c0rph, C0RPJ.LIZ) || !EffectMemoryPreloadConfig.LIZ().getEnableNotStartPreloadWhenFastSwitch()) {
                return;
            }
            this.LJ = null;
            LJI(new C0RU5("wait_delay_no_id", "UserClickNotSameEffectOnWaitDelay"));
        }
    }

    public final void LJFF(Effect effect, final String str) {
        final String effectId = effect.getEffectId();
        LJI(new C0RU3(effectId, str) { // from class: X.0RU6
            public final String LIZIZ;

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ClientFailed_");
                sb.append(this.LIZIZ);
                return StringBuilderCache.release(sb);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(effectId);
                Intrinsics.checkNotNullParameter(effectId, "effectId");
                Intrinsics.checkNotNullParameter(str, "reason");
                this.LIZIZ = str;
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(' ');
        sb.append(LIZIZ(effect));
        Companion.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJII(int i, Effect effect) {
        if (effect == null) {
            return;
        }
        Lazy lazy = OptFirstEffectMemoryPreload.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            if (i == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xmq#TriggerScene download, return!!!, ");
                sb.append(LIZIZ(effect));
                LIZJ(StringBuilderCache.release(sb));
                return;
            }
            if (this.LJFF) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("xmq# only trigger once , ");
                sb2.append(i);
                sb2.append(", ");
                sb2.append(LIZIZ(effect));
                LIZJ(StringBuilderCache.release(sb2));
                return;
            }
        } else if (i != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("xmq#TriggerScene not download, return!!!, ");
            sb3.append(LIZIZ(effect));
            LIZJ(StringBuilderCache.release(sb3));
            return;
        }
        if (EnableEffectMemoryPreload.LIZ() && EffectMemoryPreloadConfig.LIZ().getPanelFirstPreload()) {
            RecordPresetResource recordPresetResource = this.LIZJ.L1;
            if (recordPresetResource != null && recordPresetResource.containsEffect()) {
                return;
            }
            if (!this.LIZLLL.LJJIJIIJIL().LJIIJ().LIZIZ(effect, true)) {
                LJFF(effect, "NotExistAfterFirstDownload");
                return;
            }
            if (((Boolean) lazy.getValue()).booleanValue()) {
                this.LJFF = true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("xmq# memoryPreloadSceneFirst. ");
            sb4.append(i);
            sb4.append(", ");
            sb4.append(LIZIZ(effect));
            LIZJ(StringBuilderCache.release(sb4));
            LJIIIZ(effect);
        }
    }

    public EffectMemoryPreloader(InterfaceC687550QrG cameraApi, IEffectController effectProcessor, ShortVideoContext shortVideoContext, InterfaceC700130RRo stickerDataManager) {
        C0RPH c0rph;
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(effectProcessor, "effectProcessor");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        this.LIZ = cameraApi;
        this.LIZIZ = effectProcessor;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = stickerDataManager;
        if (!((Boolean) EnableEffectMemoryPreload.LIZIZ.getValue()).booleanValue()) {
            final String str = "ABClose";
            c0rph = new C0RPH(str) { // from class: X.0RPI
                public final String LIZ;

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FixConditionFailed_");
                    sb.append(this.LIZ);
                    return StringBuilderCache.release(sb);
                }

                {
                    Intrinsics.checkNotNullParameter(str, "reason");
                    this.LIZ = str;
                }
            };
        } else if (!((Boolean) EffectMemoryPreloadConfig.LIZJ.getValue()).booleanValue()) {
            final String str2 = "DeviceMemoryTotalLow";
            c0rph = new C0RPH(str2) { // from class: X.0RPI
                public final String LIZ;

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FixConditionFailed_");
                    sb.append(this.LIZ);
                    return StringBuilderCache.release(sb);
                }

                {
                    Intrinsics.checkNotNullParameter(str2, "reason");
                    this.LIZ = str2;
                }
            };
        } else {
            c0rph = new C0RPH() { // from class: X.0RPR
                public final String toString() {
                    return "IDLE";
                }
            };
        }
        this.LJI = c0rph;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(long r6, java.lang.String r8, com.ss.android.ugc.effectmanager.effect.model.Effect r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloader.LJIIIIZZ(long, java.lang.String, com.ss.android.ugc.effectmanager.effect.model.Effect, boolean):void");
    }
}
