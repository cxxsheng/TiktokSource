package com.ss.android.ugc.aweme.social.bind;

import X.C2268221DjV;
import X.C545360LKh;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer;
import com.ss.android.ugc.aweme.services.binding.IMaterialBindingService;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingDataSource;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingRequestParam;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingResponse;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.bind.ComposerBindSourceParser;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.CameraMusic;
import com.ss.ugc.aweme.creation.camera.CameraSticker;
import com.ss.ugc.aweme.creation.camera.Effect;
import com.ss.ugc.aweme.effect.EditorEffect;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes5.dex */
public final class ComposerBindSourceParser {
    public final Creation LIZ;
    public C545360LKh LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LandingPage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LandingPage[] $VALUES;
        public static final LandingPage PAGE_ALBUM;
        public static final LandingPage PAGE_CAMERA;
        public static final LandingPage PAGE_EDITOR;
        public static final LandingPage PAGE_PUBLISH;

        public static EnumEntries<LandingPage> getEntries() {
            return $ENTRIES;
        }

        public static LandingPage[] values() {
            return (LandingPage[]) $VALUES.clone();
        }

        static {
            LandingPage landingPage = new LandingPage("PAGE_ALBUM", 0);
            PAGE_ALBUM = landingPage;
            LandingPage landingPage2 = new LandingPage("PAGE_CAMERA", 1);
            PAGE_CAMERA = landingPage2;
            LandingPage landingPage3 = new LandingPage("PAGE_EDITOR", 2);
            PAGE_EDITOR = landingPage3;
            LandingPage landingPage4 = new LandingPage("PAGE_PUBLISH", 3);
            PAGE_PUBLISH = landingPage4;
            LandingPage[] landingPageArr = {landingPage, landingPage2, landingPage3, landingPage4};
            $VALUES = landingPageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(landingPageArr);
        }

        public static LandingPage valueOf(String str) {
            return (LandingPage) Enum.valueOf(LandingPage.class, str);
        }

        public LandingPage(String str, int i) {
        }
    }

    public final String LIZIZ() {
        EditorEffect effect;
        Effect effect2;
        String id;
        CameraComposer camera = this.LIZ.getCamera();
        if (camera == null || (effect2 = camera.getEffect()) == null || (id = effect2.getId()) == null) {
            EditorComposer infiniEditor = this.LIZ.getInfiniEditor();
            if (infiniEditor != null && (effect = infiniEditor.getEffect()) != null) {
                return effect.getEffectId();
            }
            return null;
        }
        return id;
    }

    public final String LIZJ() {
        Music music;
        CameraMusic music2;
        String id;
        CameraComposer camera = this.LIZ.getCamera();
        if (camera == null || (music2 = camera.getMusic()) == null || (id = music2.getId()) == null) {
            EditorComposer infiniEditor = this.LIZ.getInfiniEditor();
            if (infiniEditor != null && (music = infiniEditor.getMusic()) != null) {
                return music.getMusicId();
            }
            return null;
        }
        return id;
    }

    public ComposerBindSourceParser(Context context, Creation creation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        this.LIZ = creation;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0LKh] */
    public final Object LIZ(final LandingPage landingPage, final Intent intent, ContinuationImpl continuationImpl) {
        String enterFrom;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        ?? r0 = new IMaterialBindingDataConsumer() { // from class: X.0LKh
            @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
            public final boolean checkCanApply() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
            public final boolean checkCanFetch() {
                String stickerId;
                GlobalStickersConfig globalStickers;
                List<QuickFlashStickerConfig> quickFlashSticker;
                QuickFlashStickerConfig quickFlashStickerConfig;
                CameraSticker stickerConfig;
                QuickFlashStickerConfig quickFlashSticker2;
                ComposerBindSourceParser composerBindSourceParser = this.a;
                if (TextUtils.isEmpty(composerBindSourceParser.LIZIZ()) && TextUtils.isEmpty(composerBindSourceParser.LIZJ())) {
                    ToolsLogUtil.e(ToolsLogBusiness.ComposerScheme.LIZIZ, "bind check failed effect&music id is null");
                    return false;
                }
                CameraComposer camera = composerBindSourceParser.LIZ.getCamera();
                if (camera == null || (stickerConfig = camera.getStickerConfig()) == null || (quickFlashSticker2 = stickerConfig.getQuickFlashSticker()) == null || (stickerId = quickFlashSticker2.getStickerId()) == null) {
                    EditorComposer infiniEditor = composerBindSourceParser.LIZ.getInfiniEditor();
                    if (infiniEditor != null && (globalStickers = infiniEditor.getGlobalStickers()) != null && (quickFlashSticker = globalStickers.getQuickFlashSticker()) != null && (quickFlashStickerConfig = (QuickFlashStickerConfig) CollectionsKt___CollectionsKt.firstOrNull((List) quickFlashSticker)) != null) {
                        stickerId = quickFlashStickerConfig.getStickerId();
                    } else {
                        stickerId = null;
                    }
                }
                if (!TextUtils.isEmpty(stickerId)) {
                    ToolsLogUtil.e(ToolsLogBusiness.ComposerScheme.LIZIZ, "bind check failed already has falshmob");
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
            public final void onBindingAllData(MaterialBindingResponse materialBindingResponse) {
                IMaterialBindingDataConsumer.DefaultImpls.onBindingAllData(this, materialBindingResponse);
                C545360LKh c545360LKh = this.a.LIZIZ;
                if (c545360LKh != null) {
                    C2268221DjV.LIZ().LJIL().unregisterBindingDataApply(c545360LKh);
                }
                ToolsLogUtil.e(ToolsLogBusiness.ComposerScheme.LIZIZ, "bind finished");
                ComposerBindSourceParser composerBindSourceParser = this.a;
                ComposerBindSourceParser.LandingPage landingPage2 = landingPage;
                Intent intent2 = intent;
                composerBindSourceParser.getClass();
                if (landingPage2 == ComposerBindSourceParser.LandingPage.PAGE_ALBUM) {
                    composerBindSourceParser.LIZ.setMaterialBinding(materialBindingResponse);
                } else {
                    C2268221DjV.LIZ().LJJIIJZLJL().LJFF(intent2, materialBindingResponse);
                }
                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuation.resumeWith(unit);
            }

            @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
            public final void onBindingEffectApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, com.ss.android.ugc.effectmanager.effect.model.Effect effect) {
                IMaterialBindingDataConsumer.DefaultImpls.onBindingEffectApply(this, str, str2, num, list, effect);
            }

            @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
            public final void onBindingMusicApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, com.ss.android.ugc.aweme.music.model.Music music) {
                IMaterialBindingDataConsumer.DefaultImpls.onBindingMusicApply(this, str, str2, num, list, music);
            }

            @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
            public final void onBindingMvApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, MvModel mvModel) {
                IMaterialBindingDataConsumer.DefaultImpls.onBindingMvApply(this, str, str2, num, list, mvModel);
            }

            @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
            public final void onBindingQuickFlashApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, InteractStickerStruct interactStickerStruct) {
                IMaterialBindingDataConsumer.DefaultImpls.onBindingQuickFlashApply(this, str, str2, num, list, interactStickerStruct);
            }
        };
        this.LIZIZ = r0;
        if (r0.checkCanFetch()) {
            C545360LKh c545360LKh = this.LIZIZ;
            if (c545360LKh != null) {
                C2268221DjV.LIZ().LJIL().registerBindingDataApply(c545360LKh);
            }
            ToolsLogUtil.e(ToolsLogBusiness.ComposerScheme.LIZIZ, "bind started");
            IMaterialBindingService iMaterialBindingServiceLJIL = C2268221DjV.LIZ().LJIL();
            ArrayList arrayList = new ArrayList();
            String strLIZIZ = LIZIZ();
            if (strLIZIZ != null) {
                arrayList.add(new MaterialBindingRequestParam(strLIZIZ, 2, null, null));
            }
            String strLIZJ = LIZJ();
            if (strLIZJ != null) {
                arrayList.add(new MaterialBindingRequestParam(strLIZJ, 3, null, null));
            }
            BizData bizData = this.LIZ.getBizData();
            if (bizData == null || (enterFrom = bizData.getEnterFrom()) == null) {
                enterFrom = "compsoer";
            }
            iMaterialBindingServiceLJIL.fetchBindings(arrayList, enterFrom);
        } else {
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            cancellableContinuationImpl.resumeWith(unit);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return Unit.INSTANCE;
    }
}
