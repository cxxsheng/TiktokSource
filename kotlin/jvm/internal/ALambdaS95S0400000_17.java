package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.AbstractC716790RxK;
import X.C0GW1;
import X.C0RGJ;
import X.C0S4R;
import X.C1098190eZi;
import X.C1368260lbJ;
import X.C1368780lc9;
import X.C1394830mIA;
import X.C2268221DjV;
import X.C410370FwG;
import X.C501510Jes;
import X.C706770RhA;
import X.C712410RqG;
import X.C716760RxH;
import X.C716960Rxb;
import X.C717020Rxh;
import X.C717040Rxj;
import X.C717750Rys;
import X.C729640Scx;
import X.C733290Siq;
import X.C733600SjL;
import X.C733610SjM;
import X.C734770SlE;
import X.C736350Snm;
import X.C737430SpW;
import X.C739390Ssg;
import X.C743300Syz;
import X.C765280TtL;
import X.InterfaceC1368210lbE;
import X.InterfaceC20148213ll;
import X.InterfaceC2259851DQm;
import X.InterfaceC722480SFn;
import X.InterfaceC730710Seg;
import X.InterfaceC731620Sg9;
import X.InterfaceC732900SiD;
import X.InterfaceC734140SkD;
import X.InterfaceC737140Sp3;
import X.InterfaceC737800Sq7;
import X.InterfaceC739900StV;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC766270Tuw;
import Y.AObjectS121S0300000_12;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.ImageTextStickerParam;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.composer.editor.StickersComposer;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolbar;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.videoimagemixed.VideoImageMixedPresenter;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.config.PublishOpenConfigComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.music.PublishMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SCPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.modelparser.FilterParser;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.InfiniAdvanceEditorComponentV2;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bean.ShowEditorFrom;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorTrackPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.binding.TextTemplateBinding;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniCommonEditGroupScene;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditPageScene;
import com.ss.android.ugc.aweme.tools.infini.core.SolidInfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.core.pack.InfiniPackDataComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.music.EffectMusicConsumeComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniPublishMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniPublishMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.LegacyImagesDraftRestorer;
import com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerComponentV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.restore.FlashMobStickerRestoreComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.restore.FlashStickerMeasureUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.restore.HashtagStickerRestoreComponentV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.restore.PoiStickerRestoreComponent;
import com.ss.android.ugc.jingxuan.preview.JingxuanPreviewActivity;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import com.ss.android.vesdk.filterparam.VEImageTransformFilterParam;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.MusicClipData;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS95S0400000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C717750Rys c717750Rys, InfiniCommonEditGroupScene infiniCommonEditGroupScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = c717750Rys;
        this.l2 = infiniCommonEditGroupScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C717750Rys c717750Rys, InfiniEditPageScene infiniEditPageScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = c717750Rys;
        this.l2 = infiniEditPageScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, InfiniAdvanceEditorComponentV2 infiniAdvanceEditorComponentV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = infiniAdvanceEditorComponentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, InfiniBusinessRootComponent infiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = infiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = infiniEditStickerAdaptComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, EditStickerAdaptComponent editStickerAdaptComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = editStickerAdaptComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, PublishMusicComponent publishMusicComponent, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = publishMusicComponent;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, Ref.ObjectRef objectRef, SCPublishRootScene sCPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = objectRef;
        this.l2 = sCPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0RGJ c0rgj, EffectMusicConsumeComponent effectMusicConsumeComponent, IMusicServiceV2 iMusicServiceV2, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0rgj;
        this.l3 = effectMusicConsumeComponent;
        this.l2 = iMusicServiceV2;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(ReeditData reeditData, JingxuanPreviewActivity jingxuanPreviewActivity, InfiniCoverEditData infiniCoverEditData, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l2 = reeditData;
        this.l3 = jingxuanPreviewActivity;
        this.l0 = infiniCoverEditData;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(NormalTrackTimeStamp normalTrackTimeStamp, FlashMobStickerComponent flashMobStickerComponent, Context context, FlashMobInfoStruct flashMobInfoStruct, int i) {
        super(1);
        this.$t = i;
        this.l2 = normalTrackTimeStamp;
        this.l3 = flashMobStickerComponent;
        this.l0 = context;
        this.l1 = flashMobInfoStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(NormalTrackTimeStamp normalTrackTimeStamp, FlashMobStickerRestoreComponent flashMobStickerRestoreComponent, Context context, FlashMobInfoStruct flashMobInfoStruct, int i) {
        super(1);
        this.$t = i;
        this.l2 = normalTrackTimeStamp;
        this.l3 = flashMobStickerRestoreComponent;
        this.l0 = context;
        this.l1 = flashMobInfoStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(NormalTrackTimeStamp normalTrackTimeStamp, HashtagStickerRestoreComponentV2 hashtagStickerRestoreComponentV2, Context context, HashtagStruct hashtagStruct, int i) {
        super(1);
        this.$t = i;
        this.l2 = normalTrackTimeStamp;
        this.l3 = hashtagStickerRestoreComponentV2;
        this.l0 = context;
        this.l1 = hashtagStruct;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS95S0400000_17(com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent r3, com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent r4, com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r5, kotlin.Pair<java.lang.Integer, java.lang.Integer> r6, X.C733600SjL r7) {
        /*
            r2 = this;
            r2.$t = r7
            int r7 = 16 - r7
            if (r7 == 0) goto L14
            r1 = r2
            r1.l3 = r3
            r1.l0 = r4
            r1.l2 = r5
            r1.l1 = r6
            r0 = 1
        L10:
            r1.<init>(r0)
            return
        L14:
            r1 = r2
            r1.l3 = r3
            r1.l0 = r4
            r1.l1 = r5
            r1.l2 = r6
            r0 = 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS95S0400000_17.<init>(com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent, com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel, kotlin.Pair, X.0SjL, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(PoiStickerRestoreComponent poiStickerRestoreComponent, Context context, PoiStruct poiStruct, StickerItemModel stickerItemModel, int i) {
        super(1);
        this.$t = i;
        this.l3 = poiStickerRestoreComponent;
        this.l0 = context;
        this.l1 = poiStruct;
        this.l2 = stickerItemModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniPublishMusicPreloadComponent infiniPublishMusicPreloadComponent = new InfiniPublishMusicPreloadComponent(new ALambdaS490S0200000_17((PublishMusicComponent) aLambdaS95S0400000_17.l2, (CreationData) aLambdaS95S0400000_17.l1, 82), it);
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        infiniPublishMusicPreloadComponent.afterInit$als_release(jUptimeMillis);
        return infiniPublishMusicPreloadComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniPackDataComponent infiniPackDataComponent = new InfiniPackDataComponent(it);
        infiniPackDataComponent.u0((C717750Rys) aLambdaS95S0400000_17.l1, ((InfiniEditPageScene) aLambdaS95S0400000_17.l2).vd0());
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        infiniPackDataComponent.afterInit$als_release(jUptimeMillis);
        return infiniPackDataComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = new InfiniEditStickerAdaptComponent((AbstractC2274651Dts) aLambdaS95S0400000_17.l1, it, new ALambdaS901S0100000_17((CoverEditBusinessRootComponent) aLambdaS95S0400000_17.l2, 434));
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        infiniEditStickerAdaptComponent.afterInit$als_release(jUptimeMillis);
        return infiniEditStickerAdaptComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditStickerComponentV2 editStickerComponentV2 = new EditStickerComponentV2(it, (AbstractC2274651Dts) aLambdaS95S0400000_17.l1, R.id.hhs, new ALambdaS901S0100000_17((InfiniEditStickerAdaptComponent) aLambdaS95S0400000_17.l2, 641));
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        editStickerComponentV2.afterInit$als_release(jUptimeMillis);
        return editStickerComponentV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        float[] fArr;
        Map map = (Map) obj;
        if (map != null && (fArr = (float[]) map.get("rootWidget")) != null) {
            C501510Jes.LIZIZ(0L, new ALambdaS52S0500000_17((InfiniSubtitlesStickerComponent) aLambdaS95S0400000_17.l3, (InfiniSubtitlesStickerComponent) fArr, (float[]) aLambdaS95S0400000_17.l0, (TextTemplateStickerModel) aLambdaS95S0400000_17.l1, (Pair<Integer, Integer>) aLambdaS95S0400000_17.l2, (C733600SjL) 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        float[] fArr;
        Map map = (Map) obj;
        if (map != null && (fArr = (float[]) map.get("rootWidget")) != null) {
            C501510Jes.LIZIZ(0L, new ALambdaS52S0500000_17((InfiniSubtitlesStickerComponent) aLambdaS95S0400000_17.l3, (InfiniSubtitlesStickerComponent) fArr, (float[]) aLambdaS95S0400000_17.l0, (TextTemplateStickerModel) aLambdaS95S0400000_17.l2, (Pair<Integer, Integer>) aLambdaS95S0400000_17.l1, (C733600SjL) 2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditStickerComponentV2 editStickerComponentV2 = new EditStickerComponentV2(it, (AbstractC2274651Dts) aLambdaS95S0400000_17.l1, R.id.wvw, new ALambdaS901S0100000_17((EditStickerAdaptComponent) aLambdaS95S0400000_17.l2, 894));
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        editStickerComponentV2.afterInit$als_release(jUptimeMillis);
        return editStickerComponentV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts childComponentsContainer = (AbstractC2274651Dts) aLambdaS95S0400000_17.l1;
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17((CreationData) aLambdaS95S0400000_17.l2, CameraPositionSearchWaitTime.DEFAULT);
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent = new InfiniPublishMusicPanelComponent(it, childComponentsContainer, aLambdaS901S0100000_17);
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        infiniPublishMusicPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniPublishMusicPanelComponent;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.objectcontainer.ObjectContainer, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        ?? it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ((Ref.ObjectRef) aLambdaS95S0400000_17.l1).element = it;
        PublishPageParams publishPageParams = ((SCPublishRootScene) aLambdaS95S0400000_17.l2).i;
        if (publishPageParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            publishPageParams = null;
        }
        PublishOpenConfigComponent publishOpenConfigComponent = new PublishOpenConfigComponent(it, publishPageParams);
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        publishOpenConfigComponent.afterInit$als_release(jUptimeMillis);
        return publishOpenConfigComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniPackDataComponent infiniPackDataComponent = new InfiniPackDataComponent(it);
        infiniPackDataComponent.u0((C717750Rys) aLambdaS95S0400000_17.l1, ((InfiniCommonEditGroupScene) aLambdaS95S0400000_17.l2).vd0());
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        infiniPackDataComponent.afterInit$als_release(jUptimeMillis);
        return infiniPackDataComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        Boolean autoFold;
        FeatureEditor feature;
        FeatureEditorToolbar toolBar;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C729640Scx c729640Scx = C729640Scx.LIZ;
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS95S0400000_17.l1;
        PageEditor pageEditorA0 = ((SolidInfiniBusinessRootComponent) aLambdaS95S0400000_17.l2).O0().A0();
        if (pageEditorA0 != null && (feature = pageEditorA0.getFeature()) != null && (toolBar = feature.getToolBar()) != null) {
            autoFold = toolBar.getAutoFold();
        } else {
            autoFold = null;
        }
        C1394830mIA component = c729640Scx.LIZIZ(abstractC2274651Dts, it, R.id.hh6, autoFold, EditorPerfOptSwitch.LIZ().getEditToolbarComponentLazyLoadOpt());
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        Intrinsics.checkNotNullParameter(component, "component");
        component.afterInit$als_release(jUptimeMillis);
        return component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        final List poiStyles = (List) obj;
        Intrinsics.checkNotNullParameter(poiStyles, "poiStyles");
        if (poiStyles.isEmpty()) {
            ((PoiStickerRestoreComponent) aLambdaS95S0400000_17.l3).t0().wk1((Context) aLambdaS95S0400000_17.l0, (PoiStruct) aLambdaS95S0400000_17.l1, null, null, "", AFLambdaS373S0000000_17.get$arr$(340));
        } else {
            final Effect effect = (Effect) poiStyles.get(0);
            InterfaceC739900StV interfaceC739900StV = (InterfaceC739900StV) ((PoiStickerRestoreComponent) aLambdaS95S0400000_17.l3).e.getValue();
            final PoiStruct poiStruct = (PoiStruct) aLambdaS95S0400000_17.l1;
            final PoiStickerRestoreComponent poiStickerRestoreComponent = (PoiStickerRestoreComponent) aLambdaS95S0400000_17.l3;
            final Context context = (Context) aLambdaS95S0400000_17.l0;
            final StickerItemModel stickerItemModel = (StickerItemModel) aLambdaS95S0400000_17.l2;
            interfaceC739900StV.N10(new Function1<Effect, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.restore.PoiStickerRestoreComponent$autoAdd$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect2) {
                    Effect effect3 = effect2;
                    if (effect3 == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[PoiStickerEditScene:addPoiStickerWithStyle] downloadedEffect: ");
                        sb.append(poiStruct);
                        C737430SpW.LIZIZ(StringBuilderCache.release(sb));
                    } else {
                        poiStickerRestoreComponent.t0().LLLJ(effect.getEffectId());
                        poiStickerRestoreComponent.t0().wk1(context, poiStruct, effect3, null, "", new ALambdaS901S0100000_17(stickerItemModel, 935));
                        ((InterfaceC737800Sq7) poiStickerRestoreComponent.c.getValue()).v91(poiStruct);
                        poiStickerRestoreComponent.u0().vA0(effect3);
                        poiStickerRestoreComponent.u0().hM0(poiStyles);
                    }
                    return Unit.INSTANCE;
                }
            }, effect);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        final JingxuanPreviewActivity jingxuanPreviewActivity = (JingxuanPreviewActivity) aLambdaS95S0400000_17.l3;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(JingxuanPreviewActivity.class, null, new AbstractC716790RxK<JingxuanPreviewActivity>() { // from class: X.0RtC
            @Override // X.AbstractC716790RxK
            public final JingxuanPreviewActivity LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return jingxuanPreviewActivity;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final InfiniCoverEditData infiniCoverEditData = (InfiniCoverEditData) aLambdaS95S0400000_17.l0;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(InfiniCoverEditData.class, null, new AbstractC716790RxK<InfiniCoverEditData>() { // from class: X.0Rnw
            @Override // X.AbstractC716790RxK
            public final InfiniCoverEditData LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return infiniCoverEditData;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final ReeditData reeditData = (ReeditData) aLambdaS95S0400000_17.l2;
        if (reeditData != null) {
            Intrinsics.checkNotNullExpressionValue(data.LIZLLL(ReeditData.class, null, new AbstractC716790RxK<ReeditData>() { // from class: X.0GpN
                @Override // X.AbstractC716790RxK
                public final ReeditData LIZIZ(ObjectContainer container) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    return reeditData;
                }
            }), "crossinline provider: (O…ntainer)\n        }\n    })");
        }
        final JingxuanPreviewActivity jingxuanPreviewActivity2 = (JingxuanPreviewActivity) aLambdaS95S0400000_17.l3;
        final InfiniCoverEditData infiniCoverEditData2 = (InfiniCoverEditData) aLambdaS95S0400000_17.l0;
        final Boolean bool = (Boolean) aLambdaS95S0400000_17.l1;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(Boolean.class, null, new AbstractC716790RxK<Boolean>() { // from class: X.0Sde
            /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
            @Override // X.AbstractC716790RxK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Boolean LIZIZ(com.bytedance.objectcontainer.ObjectContainer r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "container"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    com.ss.android.ugc.jingxuan.preview.JingxuanPreviewActivity r1 = r1
                    com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData r2 = r2
                    java.lang.Boolean r0 = r3
                    r1.getClass()
                    if (r0 == 0) goto L19
                    boolean r0 = r0.booleanValue()
                L14:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
                L19:
                    com.ss.ugc.aweme.creative.PublishModel r0 = r2.getPublishModel()
                    boolean r1 = r0.isCoverImageEdited()
                    r0 = 0
                    if (r1 == 0) goto L38
                    com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r2.getNleCoverEditDraftModel()
                    if (r0 == 0) goto L36
                    com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
                L2e:
                    boolean r0 = X.C0TEI.LJFF(r0)
                    if (r0 != 0) goto L43
                L34:
                    r0 = 1
                    goto L14
                L36:
                    r0 = 0
                    goto L2e
                L38:
                    int r1 = r2.videoWidth(r0)
                    int r0 = r2.videoHeight(r0)
                    if (r1 >= r0) goto L43
                    goto L34
                L43:
                    r0 = 0
                    goto L14
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C730070Sde.LIZIZ(com.bytedance.objectcontainer.ObjectContainer):java.lang.Object");
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final InfiniCoverEditData infiniCoverEditData3 = (InfiniCoverEditData) aLambdaS95S0400000_17.l0;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(NewCoverMob.class, null, new AbstractC716790RxK<NewCoverMob>() { // from class: X.0RtB
            @Override // X.AbstractC716790RxK
            public final NewCoverMob LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return new NewCoverMob(infiniCoverEditData3);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS95S0400000_17.l3).builder());
        Effect effect = (Effect) aLambdaS95S0400000_17.l1;
        if (effect != null) {
            creativeMobEvent.appendParam("text_template_id", effect.getEffectId());
        }
        EffectCategoryModel effectCategoryModel = (EffectCategoryModel) aLambdaS95S0400000_17.l0;
        if (effectCategoryModel != null) {
            creativeMobEvent.appendParam("template_tab", effectCategoryModel.getName());
        }
        Pair<Integer, Integer> pairLIZJ = ((VideoTextStickerInputLayoutHelper) aLambdaS95S0400000_17.l3).LIZ.getMobData().LIZJ();
        if (pairLIZJ != null) {
            int iIntValue = pairLIZJ.getFirst().intValue();
            creativeMobEvent.appendParam("pic_cnt", pairLIZJ.getSecond().intValue());
            creativeMobEvent.appendParam("video_cnt", iIntValue);
        }
        creativeMobEvent.appendParam("is_subtitle", 0);
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS95S0400000_17.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ADVEditorTrackPanelComponent aDVEditorTrackPanelComponent = new ADVEditorTrackPanelComponent(it, (AbstractC2274651Dts) aLambdaS95S0400000_17.l1);
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new ShowEditorFrom[]{ShowEditorFrom.MUSIC_PANEL, ShowEditorFrom.DRAFT_RESTORE_MUSIC_INVALID}).contains(((InfiniAdvanceEditorComponentV2) aLambdaS95S0400000_17.l2).G.getValue())) {
            EditMode mode = EditMode.MUSIC_SPLIT;
            Intrinsics.checkNotNullParameter(mode, "mode");
            aDVEditorTrackPanelComponent.z = mode;
        }
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        aDVEditorTrackPanelComponent.afterInit$als_release(jUptimeMillis);
        return aDVEditorTrackPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        FeatureEditor feature;
        FeatureEditorToolbar toolBar;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C729640Scx c729640Scx = C729640Scx.LIZ;
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS95S0400000_17.l1;
        PageEditor pageEditorS0 = ((InfiniBusinessRootComponent) aLambdaS95S0400000_17.l2).N0().s0();
        Boolean bool = null;
        if (pageEditorS0 == null || (feature = pageEditorS0.getFeature()) == null || (toolBar = feature.getToolBar()) == null || (autoFold = toolBar.getAutoFold()) == null) {
            if (CreationReviewerExtKt.LLLLLLLZIL(((InfiniBusinessRootComponent) aLambdaS95S0400000_17.l2).p)) {
                Boolean autoFold = Boolean.FALSE;
                bool = autoFold;
            }
        } else {
            bool = autoFold;
        }
        C1394830mIA component = c729640Scx.LIZIZ(abstractC2274651Dts, it, R.id.hh6, bool, EditorPerfOptSwitch.LIZ().getEditToolbarComponentLazyLoadOpt());
        ((AlsComponentBuilder) aLambdaS95S0400000_17.l3).getClass();
        Intrinsics.checkNotNullParameter(component, "component");
        component.afterInit$als_release(jUptimeMillis);
        return component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        C717020Rxh c717020Rxh = new C717020Rxh();
        List<VideoSegment> list = (List) aLambdaS95S0400000_17.l1;
        if (list != null) {
            Ref.IntRef intRef = (Ref.IntRef) aLambdaS95S0400000_17.l2;
            VideoImageMixedPresenter videoImageMixedPresenter = (VideoImageMixedPresenter) aLambdaS95S0400000_17.l3;
            Ref.LongRef longRef = (Ref.LongRef) aLambdaS95S0400000_17.l0;
            for (VideoSegment videoSegment : list) {
                long jLJ = videoSegment.LJ() - videoSegment.LJIIIIZZ();
                if (!videoSegment.j) {
                    boolean z = false;
                    String strLJI = videoSegment.LJI(false);
                    if (!FileAdapterUtils.LJIJJLI(strLJI) && FilesKt__UtilsKt.getExtension(new File(strLJI)).length() == 0) {
                        z = true;
                    }
                    if (FileAdapterUtils.LJIJ(strLJI, z)) {
                        int i = intRef.element;
                        videoSegment.s = i;
                        videoImageMixedPresenter.getClass();
                        VEImageTransformFilterParam vEImageTransformFilterParamLIZ = VideoImageMixedPresenter.LIZ(i);
                        if (vEImageTransformFilterParamLIZ != null) {
                            C717040Rxj c717040Rxj = new C717040Rxj();
                            c717020Rxh.LIZ.add(c717040Rxj);
                            C716960Rxb c716960Rxb = new C716960Rxb();
                            c716960Rxb.LIZJ = vEImageTransformFilterParamLIZ.beginScale;
                            c716960Rxb.LIZLLL = vEImageTransformFilterParamLIZ.endScale;
                            long j = longRef.element;
                            c716960Rxb.LIZ = j;
                            c716960Rxb.LIZIZ = j + jLJ;
                            c717040Rxj.LJIILJJIL = c716960Rxb;
                            c717040Rxj.LJIIL = strLJI;
                        }
                    } else {
                        int i2 = intRef.element;
                        int i3 = VEClipAlgorithmParam.BINGO_EFFECT_ZOOMOUT;
                        if (i2 == i3) {
                            intRef.element = VEClipAlgorithmParam.BINGO_EFFECT_ZOOMIN;
                        } else {
                            intRef.element = i3;
                        }
                    }
                    longRef.element += jLJ;
                }
            }
        }
        if (!c717020Rxh.LIZ.isEmpty()) {
            editorPro.LIZJ().LJIIJ(c717020Rxh);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.13ll, com.ss.android.ugc.aweme.tools.infini.effect.music.EffectMusicConsumeComponent$consumeEffectMusic$1$disposable$1$1] */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        long jLIZ;
        SlideEffectMusicModel slideEffectMusicModel;
        final MusicBuzModel musicBuzModel = (MusicBuzModel) obj;
        C0RGJ c0rgj = (C0RGJ) aLambdaS95S0400000_17.l1;
        EffectMusicConsumeComponent effectMusicConsumeComponent = (EffectMusicConsumeComponent) aLambdaS95S0400000_17.l3;
        int duration = musicBuzModel.getDuration();
        effectMusicConsumeComponent.getClass();
        if (c0rgj.LIZ() < 0) {
            jLIZ = duration - c0rgj.LIZIZ();
        } else {
            jLIZ = c0rgj.LIZ();
        }
        c0rgj.LJI = jLIZ;
        EffectMusicConsumeComponent effectMusicConsumeComponent2 = (EffectMusicConsumeComponent) aLambdaS95S0400000_17.l3;
        C0RGJ c0rgj2 = (C0RGJ) aLambdaS95S0400000_17.l1;
        InfiniEditEffectData editPageEffectData = effectMusicConsumeComponent2.ik().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null && (slideEffectMusicModel = editPageEffectData.getSlideEffectMusicModel()) != null) {
            Intrinsics.checkNotNullParameter(c0rgj2, "<this>");
            slideEffectMusicModel.setPgcClipData(new MusicClipData(c0rgj2.LJI, 0.0d, c0rgj2.LJFF, 0.0d));
        }
        EffectMusicConsumeComponent effectMusicConsumeComponent3 = (EffectMusicConsumeComponent) aLambdaS95S0400000_17.l3;
        IMusicServiceV2 iMusicServiceV2 = (IMusicServiceV2) aLambdaS95S0400000_17.l2;
        Intrinsics.checkNotNull(iMusicServiceV2);
        Intrinsics.checkNotNull(musicBuzModel);
        final EffectMusicConsumeComponent effectMusicConsumeComponent4 = (EffectMusicConsumeComponent) aLambdaS95S0400000_17.l3;
        final Effect effect = (Effect) aLambdaS95S0400000_17.l0;
        final C0RGJ c0rgj3 = (C0RGJ) aLambdaS95S0400000_17.l1;
        final ?? r4 = new InterfaceC20148213ll() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.music.EffectMusicConsumeComponent$consumeEffectMusic$1$disposable$1$1
            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
            }

            @Override // X.InterfaceC20148213ll
            public final void onStart() {
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download music failed with musicId=");
                sb.append(musicBuzModel.getMusic().getId());
                sb.append(" error=");
                sb.append(error);
                ToolsLogUtil.e(c1098190eZi, "EffectMusicConsume", StringBuilderCache.release(sb));
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS848S0100000_17(effectMusicConsumeComponent4, 564));
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                float f;
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                if (Intrinsics.areEqual(effectMusicConsumeComponent4.d, C765280TtL.LIZ(effect))) {
                    EffectMusicConsumeComponent effectMusicConsumeComponent5 = effectMusicConsumeComponent4;
                    if (((InterfaceC756950Tfu) effectMusicConsumeComponent5.u.getValue(effectMusicConsumeComponent5, EffectMusicConsumeComponent.C[10])).getData().getAudioData().getMusicModel().getVoiceVolume() > 0.0d) {
                        f = c0rgj3.LJII;
                    } else {
                        f = 0.0f;
                    }
                    effectMusicConsumeComponent4.s0(musicFile, c0rgj3, f);
                }
            }
        };
        effectMusicConsumeComponent3.getClass();
        if (MusicSupportStreamDownload.LIZ()) {
            InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
            if (interfaceC2259851DQmLJ != null) {
                interfaceC2259851DQmLJ.LIZJ(musicBuzModel.getMusic().getPlayUrl(), "EffectMusicConsume", new InterfaceC722480SFn() { // from class: X.13m4
                    @Override // X.InterfaceC722480SFn
                    public final void onFinish(String str) {
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onStart() {
                        r4.onStart();
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void LIZ(String str) {
                        if (str != null) {
                            r4.LIZ(str, null);
                        }
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onError(String str, String str2) {
                        r4.LIZIZ(new DownloadException(-1, str2));
                    }
                });
            }
        } else {
            iMusicServiceV2.LJJII(musicBuzModel, false, r4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        C733290Siq config = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        if (((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getX() == 0.0f && ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getY() == 0.0f) {
            ((FlashMobStickerRestoreComponent) aLambdaS95S0400000_17.l3).s0((Context) aLambdaS95S0400000_17.l0, (NormalTrackTimeStamp) aLambdaS95S0400000_17.l2, (FlashMobInfoStruct) aLambdaS95S0400000_17.l1);
        }
        float x = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getX();
        float y = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getY();
        float rotation = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getRotation();
        Float scale = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getScale();
        Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
        return C733290Siq.LIZ(config, x, y, 0.0f, 0.0f, rotation, scale.floatValue(), 0.0f, 0.0f, 0.0f, 0, ((FlashMobStickerRestoreComponent) aLambdaS95S0400000_17.l3).jy().getEditor().getDuration(), 0, 0, 0, 0, false, false, true, false, false, false, null, false, false, false, -8413572, 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        InterfaceC732900SiD editor;
        C733290Siq config = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        int duration = 0;
        if (((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getX() == 0.0f && ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getY() == 0.0f) {
            HashtagStickerRestoreComponentV2 hashtagStickerRestoreComponentV2 = (HashtagStickerRestoreComponentV2) aLambdaS95S0400000_17.l3;
            NormalTrackTimeStamp normalTrackTimeStamp = (NormalTrackTimeStamp) aLambdaS95S0400000_17.l2;
            Context context = (Context) aLambdaS95S0400000_17.l0;
            ((HashtagStruct) aLambdaS95S0400000_17.l1).getHashtagName();
            hashtagStickerRestoreComponentV2.u0(context, (HashtagStruct) aLambdaS95S0400000_17.l1, normalTrackTimeStamp);
        }
        float x = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getX();
        float y = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getY();
        float rotation = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getRotation();
        Float scale = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getScale();
        Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
        float fFloatValue = scale.floatValue();
        IEditPageEventsDelegate iEditPageEventsDelegateJy = ((HashtagStickerRestoreComponentV2) aLambdaS95S0400000_17.l3).jy();
        if (iEditPageEventsDelegateJy != null && (editor = iEditPageEventsDelegateJy.getEditor()) != null) {
            duration = editor.getDuration();
        }
        return C733290Siq.LIZ(config, x, y, 0.0f, 0.0f, rotation, fFloatValue, 0.0f, 0.0f, 0.0f, 0, duration, 0, 0, 0, 0, false, false, true, false, false, false, null, false, false, false, -8413572, 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) throws InterruptedException {
        Object obj2;
        Object next;
        List<C1368780lc9> list = ((C1368260lbJ) obj).LIZ;
        FilterParser filterParser = (FilterParser) aLambdaS95S0400000_17.l3;
        Iterator<T> it = list.iterator();
        while (true) {
            obj2 = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(String.valueOf(((C1368780lc9) next).LIZ), filterParser.LIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1368780lc9 c1368780lc9 = (C1368780lc9) next;
        if (c1368780lc9 != null) {
            ((InterfaceC1368210lbE) aLambdaS95S0400000_17.l2).LIZ(c1368780lc9).blockingSubscribe();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        MutableLiveData mutableLiveDataC9 = ((InterfaceC1368210lbE) aLambdaS95S0400000_17.l2).LJIIL().C9();
        if (!C410370FwG.LIZ((Collection) mutableLiveDataC9.getValue())) {
            List list2 = (List) ((InterfaceC1368210lbE) aLambdaS95S0400000_17.l2).LJIIL().C9().getValue();
            if (list2 != null) {
                FilterParser filterParser2 = (FilterParser) aLambdaS95S0400000_17.l3;
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(String.valueOf(((FilterBean) next2).getId()), filterParser2.LIZ)) {
                        obj2 = next2;
                        break;
                    }
                }
            }
            Continuation continuation = (Continuation) aLambdaS95S0400000_17.l1;
            Result.m1866constructorimpl(obj2);
            continuation.resumeWith(obj2);
        } else {
            Activity activity = (Activity) aLambdaS95S0400000_17.l0;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveDataC9.observe((ComponentActivity) activity, new AObjectS121S0300000_12(objectRef, (Continuation) aLambdaS95S0400000_17.l1, (FilterParser) aLambdaS95S0400000_17.l3, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC734140SkD textStickerApi;
        List<C733600SjL> listTG;
        UtteranceWithWords utteranceWithWords;
        Object next;
        String currentSlotsType;
        String currentLanguage;
        String originalLanguage;
        InfiniSubtitlesTemplateData subtitlesTemplate;
        ArrayList<UtteranceWithWords> subtitleList;
        InfiniSubtitlesTemplateData subtitlesTemplate2;
        ArrayList<UtteranceWithWords> subtitleList2;
        UtteranceWithWords next2;
        LanguageData languageData;
        LanguageData languageData2;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
        InterfaceC734140SkD textStickerApi2;
        InterfaceC731620Sg9 it = (InterfaceC731620Sg9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<VeDiffInfo> list = (List) aLambdaS95S0400000_17.l0;
        if (list != null) {
            TextTemplateBinding textTemplateBinding = (TextTemplateBinding) aLambdaS95S0400000_17.l3;
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS95S0400000_17.l1;
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) aLambdaS95S0400000_17.l2;
            for (VeDiffInfo veDiffInfo : list) {
                InterfaceC730710Seg interfaceC730710SegLJ = textTemplateBinding.LJ();
                if (interfaceC730710SegLJ != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLJ.hf0()) != null && (textStickerApi = interfaceC737140Sp3Hf0.getTextStickerApi()) != null && (listTG = textStickerApi.TG()) != null) {
                    Iterator<T> it2 = listTG.iterator();
                    while (true) {
                        utteranceWithWords = null;
                        if (it2.hasNext()) {
                            next = it2.next();
                            C733600SjL c733600SjL = (C733600SjL) next;
                            if (Intrinsics.areEqual(c733600SjL.L.LIZIZ.getUuid(), veDiffInfo.getSlotId()) || ADVEditorExtKt.LJI(c733600SjL)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C733600SjL c733600SjL2 = (C733600SjL) next;
                    if (c733600SjL2 != null) {
                        if (ADVEditorExtKt.LJI(c733600SjL2) && (c733600SjL2 instanceof C733610SjM)) {
                            InfiniSubtitleApi infiniSubtitleApi = (InfiniSubtitleApi) textTemplateBinding.d.getValue(textTemplateBinding, TextTemplateBinding.h[1]);
                            if (infiniSubtitleApi != null) {
                                infiniSubtitleApi.jc(veDiffInfo.getSlotId());
                            }
                        } else {
                            InterfaceC730710Seg interfaceC730710SegLJ2 = textTemplateBinding.LJ();
                            if (interfaceC730710SegLJ2 != null && (interfaceC737140Sp3Hf02 = interfaceC730710SegLJ2.hf0()) != null && (textStickerApi2 = interfaceC737140Sp3Hf02.getTextStickerApi()) != null) {
                                textStickerApi2.o71(c733600SjL2, 0);
                            }
                            InfiniSubtitlesTemplateData subtitlesTemplate3 = interfaceC741680SwN.getData().getSubtitlesTemplate();
                            if (subtitlesTemplate3 != null) {
                                currentSlotsType = subtitlesTemplate3.getCurrentSlotsType();
                            } else {
                                currentSlotsType = null;
                            }
                            InfiniSubtitlesTemplateData subtitlesTemplate4 = interfaceC741680SwN.getData().getSubtitlesTemplate();
                            if (subtitlesTemplate4 != null && (languageData2 = subtitlesTemplate4.getLanguageData(currentSlotsType)) != null) {
                                currentLanguage = languageData2.getCurrentLanguage();
                            } else {
                                currentLanguage = null;
                            }
                            InfiniSubtitlesTemplateData subtitlesTemplate5 = interfaceC741680SwN.getData().getSubtitlesTemplate();
                            if (subtitlesTemplate5 != null && (languageData = subtitlesTemplate5.getLanguageData(currentSlotsType)) != null) {
                                originalLanguage = languageData.getOriginalLanguage();
                            } else {
                                originalLanguage = null;
                            }
                            if (currentLanguage != null && (subtitlesTemplate2 = infiniWindowsPreviewApi.r5().getData().getSubtitlesTemplate()) != null && (subtitleList2 = subtitlesTemplate2.getSubtitleList(currentSlotsType, currentLanguage)) != null) {
                                Iterator<UtteranceWithWords> it3 = subtitleList2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next2 = it3.next();
                                        if (Intrinsics.areEqual(next2.getStickerUUID(), veDiffInfo.getSlotId())) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                UtteranceWithWords utteranceWithWords2 = next2;
                                if (utteranceWithWords2 != null) {
                                    utteranceWithWords2.setVisible(false);
                                }
                            }
                            if (originalLanguage != null && (subtitlesTemplate = infiniWindowsPreviewApi.r5().getData().getSubtitlesTemplate()) != null && (subtitleList = subtitlesTemplate.getSubtitleList(currentSlotsType, originalLanguage)) != null) {
                                Iterator<UtteranceWithWords> it4 = subtitleList.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    UtteranceWithWords next3 = it4.next();
                                    if (Intrinsics.areEqual(next3.getStickerUUID(), veDiffInfo.getSlotId())) {
                                        utteranceWithWords = next3;
                                        break;
                                    }
                                }
                                UtteranceWithWords utteranceWithWords3 = utteranceWithWords;
                                if (utteranceWithWords3 != null) {
                                    utteranceWithWords3.setVisible(false);
                                }
                            }
                        }
                    }
                }
                InterfaceC766270Tuw interfaceC766270Tuw = (InterfaceC766270Tuw) textTemplateBinding.g.getValue(textTemplateBinding, TextTemplateBinding.h[4]);
                if (interfaceC766270Tuw != null) {
                    interfaceC766270Tuw.Og1();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        float fFloatValue;
        float offsetY;
        StickerItemModel stickerItemModel;
        float f;
        float fFloatValue2;
        String str;
        float fFloatValue3;
        float width;
        float height;
        String[] strArr;
        int fontSize;
        int alignMode;
        int textColor;
        int textMode;
        String fontType;
        List<String> textList;
        StickersComposer stickers = (StickersComposer) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(((LegacyImagesDraftRestorer) aLambdaS95S0400000_17.l3).LIZ.LIZIZ.LJJIII(), DraftResourceType.STICKER));
        ArrayList<ImageStickerItemModel> stickers2 = ((ImageEditBean) aLambdaS95S0400000_17.l1).getStickerInfo().getStickers();
        Pair pair = (Pair) aLambdaS95S0400000_17.l2;
        ImageEditBean imageEditBean = (ImageEditBean) aLambdaS95S0400000_17.l1;
        LegacyImagesDraftRestorer legacyImagesDraftRestorer = (LegacyImagesDraftRestorer) aLambdaS95S0400000_17.l3;
        Pair pair2 = (Pair) aLambdaS95S0400000_17.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stickers2, 10));
        Iterator<ImageStickerItemModel> it = stickers2.iterator();
        while (it.hasNext()) {
            ImageStickerItemModel next = it.next();
            if (next.getHasTextSticker()) {
                if (next.getWidth() == 0.0f) {
                    width = ((Number) pair.getFirst()).intValue();
                } else {
                    width = next.getWidth();
                }
                if (next.getHeight() == 0.0f) {
                    height = ((Number) pair.getSecond()).intValue();
                } else {
                    height = next.getHeight();
                }
                float offsetX = (next.getOffsetX() / width) * ((Number) pair.getFirst()).floatValue();
                float offsetY2 = (next.getOffsetY() / height) * ((Number) pair.getSecond()).floatValue();
                ImageTextStickerParam textParam = next.getTextParam();
                if (textParam == null || (textList = textParam.getTextList()) == null || (strArr = (String[]) textList.toArray(new String[0])) == null) {
                    strArr = new String[0];
                }
                TextStickerData textStickerData = new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, strArr, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -268435457, 4194303, null);
                ImageTextStickerParam textParam2 = next.getTextParam();
                if (textParam2 != null) {
                    fontSize = (int) textParam2.getFontSize();
                } else {
                    fontSize = 28;
                }
                textStickerData.setFontSize(fontSize);
                textStickerData.setX(offsetX);
                textStickerData.setY(offsetY2);
                ImageTextStickerParam textParam3 = next.getTextParam();
                if (textParam3 != null) {
                    alignMode = textParam3.getAlignMode();
                } else {
                    alignMode = 0;
                }
                textStickerData.setAlign(alignMode);
                textStickerData.setRotation(next.getAngle());
                textStickerData.setScale(next.getScale());
                ImageTextStickerParam textParam4 = next.getTextParam();
                if (textParam4 != null) {
                    textColor = textParam4.getTextColor();
                } else {
                    textColor = 0;
                }
                textStickerData.setColor(textColor);
                ImageTextStickerParam textParam5 = next.getTextParam();
                if (textParam5 != null) {
                    textMode = textParam5.getTextMode();
                } else {
                    textMode = 0;
                }
                textStickerData.setBgMode(textMode);
                ImageTextStickerParam textParam6 = next.getTextParam();
                if (textParam6 != null) {
                    fontType = textParam6.getFontType();
                } else {
                    fontType = null;
                }
                textStickerData.setFontType(fontType);
                stickerItemModel = new StickerItemModel();
                stickerItemModel.stickerId = next.getStickerId();
                stickerItemModel.path = next.getFilePath();
                stickerItemModel.scale = next.getScale();
                stickerItemModel.extra = GsonProtectorUtils.toJson(CukaieManifest.LJ(), textStickerData);
                stickerItemModel.currentOffsetX = offsetX;
                stickerItemModel.currentOffsetY = offsetY2;
                stickerItemModel.rotateAngle = next.getAngle();
                stickerItemModel.stickerMobParams = next.getMobParams();
                stickerItemModel.startTime = 0;
                stickerItemModel.endTime = -2;
                stickerItemModel.type = next.getType();
                stickerItemModel.x = offsetX;
                stickerItemModel.y = offsetY2;
            } else {
                float width2 = imageEditBean.getWidth();
                int iIntValue = ((Number) pair2.getFirst()).intValue();
                Integer num = 1080;
                legacyImagesDraftRestorer.getClass();
                if (iIntValue == 0) {
                    fFloatValue = num.floatValue();
                } else {
                    fFloatValue = iIntValue;
                }
                float f2 = width2 / fFloatValue;
                if (((Number) pair2.getSecond()).intValue() > imageEditBean.getHeight()) {
                    float offsetY3 = (next.getOffsetY() * imageEditBean.getHeight()) + ((((Number) pair2.getSecond()).intValue() - imageEditBean.getHeight()) / 2);
                    int iIntValue2 = ((Number) pair2.getSecond()).intValue();
                    Integer num2 = 1920;
                    if (iIntValue2 == 0) {
                        fFloatValue3 = num2.floatValue();
                    } else {
                        fFloatValue3 = iIntValue2;
                    }
                    offsetY = offsetY3 / fFloatValue3;
                } else {
                    offsetY = next.getOffsetY();
                }
                stickerItemModel = new StickerItemModel();
                stickerItemModel.stickerId = next.getStickerId();
                stickerItemModel.path = next.getFilePath();
                stickerItemModel.scale = next.getScale() * f2;
                stickerItemModel.currentOffsetX = next.getOffsetX();
                stickerItemModel.currentOffsetY = offsetY;
                if (next.getType() == 11) {
                    stickerItemModel.rotateAngle = -next.getAngle();
                } else {
                    stickerItemModel.rotateAngle = next.getAngle();
                }
                stickerItemModel.stickerMobParams = next.getMobParams();
                stickerItemModel.startTime = 0;
                stickerItemModel.endTime = -2;
                stickerItemModel.type = next.getType();
                if (next.getType() != 11) {
                    String[] extras = next.getExtras();
                    if (extras != null) {
                        str = (String) ArraysKt___ArraysKt.firstOrNull(extras);
                    } else {
                        str = null;
                    }
                    stickerItemModel.extra = str;
                }
                stickerItemModel.x = next.getOffsetX();
                stickerItemModel.y = offsetY;
                if (next.getType() == 11) {
                    String[] extras2 = next.getExtras();
                    if (extras2 != null && extras2.length >= 2) {
                        try {
                            stickerItemModel.w = Float.parseFloat(extras2[0]);
                            stickerItemModel.h = Float.parseFloat(extras2[1]);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ser3.res3.LegacyImagesDraftRestorer$convertOldModelToInfiniComposer$infiniComposer$1$1$1$5$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            stickerItemModel.w = next.getWidth();
                            stickerItemModel.h = next.getHeight();
                        }
                    }
                } else {
                    stickerItemModel.w = next.getWidth();
                    stickerItemModel.h = next.getHeight();
                }
                if (((Number) pair2.getSecond()).intValue() > imageEditBean.getHeight()) {
                    float height2 = stickerItemModel.h * imageEditBean.getHeight();
                    int iIntValue3 = ((Number) pair2.getSecond()).intValue();
                    Integer num3 = 1920;
                    if (iIntValue3 == 0) {
                        fFloatValue2 = num3.floatValue();
                    } else {
                        fFloatValue2 = iIntValue3;
                    }
                    f = height2 / fFloatValue2;
                } else {
                    f = stickerItemModel.h;
                }
                stickerItemModel.h = f;
            }
            arrayList.add(stickerItemModel);
        }
        stickers.setStickerItems(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS95S0400000_17 aLambdaS95S0400000_17, Object obj) {
        float fPx2dp;
        float f;
        float fLIZIZ;
        float fLJ;
        C733290Siq config = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        if (((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getX() >= 1.0f && ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getY() >= 1.0f) {
            FlashMobStickerComponent flashMobStickerComponent = (FlashMobStickerComponent) aLambdaS95S0400000_17.l3;
            float f2 = 2;
            float x = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getX() + (((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getWidth() / f2);
            flashMobStickerComponent.getClass();
            if (C0S4R.LIZ()) {
                fLIZIZ = flashMobStickerComponent.u0().LJJIIZI().LJIILL(x);
            } else {
                fLIZIZ = C734770SlE.LIZIZ(C734770SlE.LIZJ(x, null), null);
            }
            FlashMobStickerComponent flashMobStickerComponent2 = (FlashMobStickerComponent) aLambdaS95S0400000_17.l3;
            float y = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getY() + (((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getHeight() / f2);
            flashMobStickerComponent2.getClass();
            if (C0S4R.LIZ()) {
                fLJ = flashMobStickerComponent2.u0().LJJIIZI().LJIILIIL(y);
            } else {
                fLJ = C734770SlE.LJ(C734770SlE.LJFF(y, null), null);
            }
            float rotation = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getRotation();
            Float scale = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getScale();
            Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
            return C733290Siq.LIZ(config, fLIZIZ, fLJ, 0.0f, 0.0f, rotation, scale.floatValue(), 0.0f, 0.0f, 0.0f, 0, ((FlashMobStickerComponent) aLambdaS95S0400000_17.l3).jy().getEditor().getDuration(), 0, 0, 0, 0, false, false, false, false, false, false, null, false, false, false, -8413572, 2047);
        }
        FlashMobStickerComponent flashMobStickerComponent3 = (FlashMobStickerComponent) aLambdaS95S0400000_17.l3;
        NormalTrackTimeStamp normalTrackTimeStamp = (NormalTrackTimeStamp) aLambdaS95S0400000_17.l2;
        Context context = (Context) aLambdaS95S0400000_17.l0;
        FlashMobInfoStruct flashMobInfoStruct = (FlashMobInfoStruct) aLambdaS95S0400000_17.l1;
        flashMobStickerComponent3.getClass();
        if (flashMobInfoStruct == null) {
            fPx2dp = 220.0f;
        } else {
            FlashStickerMeasureUtils flashStickerMeasureUtils = FlashStickerMeasureUtils.LIZ;
            C736350Snm.LIZ.getClass();
            int iLJ = C736350Snm.LJ(null);
            int iLIZJ = C736350Snm.LIZJ(null);
            flashStickerMeasureUtils.getClass();
            fPx2dp = UnitUtils.px2dp(((Number) FlashStickerMeasureUtils.LIZIZ(flashMobInfoStruct, iLJ, iLIZJ).getFirst()).intValue());
        }
        if (C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleMaxLine() == 1) {
            f = 45.0f;
        } else {
            f = 165.0f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlashMobStickerRestoreComponent.kt:fillDefaultPosition], defaultWidth=");
        sb.append(fPx2dp);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        float fLIZ = C739390Ssg.LIZ(fPx2dp);
        FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
        float actualDefaultScale = fLIZ * companion.getActualDefaultScale();
        float fLIZ2 = C739390Ssg.LIZ(f) * companion.getActualDefaultScale();
        normalTrackTimeStamp.setX((((actualDefaultScale * 0.5f) - C736350Snm.LJIIIZ(C736350Snm.LIZ)) + C739390Ssg.LIZ(24.0f)) / C706770RhA.LJIIIZ(context));
        normalTrackTimeStamp.setY((((fLIZ2 * 0.5f) + C739390Ssg.LIZ(86.0f)) + 30.0f) / C706770RhA.LJI(context));
        normalTrackTimeStamp.setScale(Float.valueOf(companion.getActualDefaultScale()));
        float x2 = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getX();
        float y2 = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getY();
        Float scale2 = ((NormalTrackTimeStamp) aLambdaS95S0400000_17.l2).getScale();
        Intrinsics.checkNotNullExpressionValue(scale2, "getScale(...)");
        return C733290Siq.LIZ(config, x2, y2, 0.0f, 0.0f, 0.0f, scale2.floatValue(), 0.0f, 0.0f, 0.0f, 0, ((FlashMobStickerComponent) aLambdaS95S0400000_17.l3).jy().getEditor().getDuration(), 0, 0, 0, 0, false, false, false, false, false, false, null, false, false, false, -8413572, 2047);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S0400000_17(VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper, VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper2, Effect effect, EffectCategoryModel effectCategoryModel, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = videoTextStickerInputLayoutHelper;
        this.l1 = videoTextStickerInputLayoutHelper2;
        this.l0 = effect;
        this.l2 = effectCategoryModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S0400000_17(InterfaceC1368210lbE interfaceC1368210lbE, InterfaceC1368210lbE interfaceC1368210lbE2, Continuation<? super FilterBean> continuation, Activity activity, FilterParser filterParser) {
        super(1);
        this.$t = filterParser;
        this.l2 = interfaceC1368210lbE;
        this.l1 = interfaceC1368210lbE2;
        this.l0 = continuation;
        this.l3 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S0400000_17(LegacyImagesDraftRestorer legacyImagesDraftRestorer, LegacyImagesDraftRestorer legacyImagesDraftRestorer2, ImageEditBean imageEditBean, Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2) {
        super(1);
        this.$t = pair2;
        this.l3 = legacyImagesDraftRestorer;
        this.l1 = legacyImagesDraftRestorer2;
        this.l2 = imageEditBean;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S0400000_17(List list, List<? extends VideoSegment> list2, Ref.IntRef intRef, VideoImageMixedPresenter videoImageMixedPresenter, Ref.LongRef longRef) {
        super(1);
        this.$t = longRef;
        this.l1 = list;
        this.l2 = list2;
        this.l3 = intRef;
        this.l0 = videoImageMixedPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, SolidInfiniBusinessRootComponent solidInfiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = solidInfiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S0400000_17(List list, List<VeDiffInfo> list2, TextTemplateBinding textTemplateBinding, InterfaceC741680SwN interfaceC741680SwN, InfiniWindowsPreviewApi infiniWindowsPreviewApi) {
        super(1);
        this.$t = infiniWindowsPreviewApi;
        this.l0 = list;
        this.l3 = list2;
        this.l1 = textTemplateBinding;
        this.l2 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, CoverEditBusinessRootComponent coverEditBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = coverEditBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0400000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = creationData;
    }
}
