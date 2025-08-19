package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.AbstractViewOnClickListenerC1395280mIt;
import X.C0S1H;
import X.C0S4R;
import X.C0S71;
import X.C0SFO;
import X.C0SFP;
import X.C0SHM;
import X.C0SHP;
import X.C0SJZ;
import X.C0SK6;
import X.C0SKA;
import X.C0SMM;
import X.C0SZ4;
import X.C1395270mIs;
import X.C2268221DjV;
import X.C429380Glp;
import X.C535750Kt0;
import X.C620802Nn;
import X.C676810QZw;
import X.C698530RLk;
import X.C701690RXo;
import X.C706770RhA;
import X.C708630RkA;
import X.C709920RmF;
import X.C712190Rpu;
import X.C712930Rr6;
import X.C713070RrK;
import X.C715310Ruw;
import X.C716950Rxa;
import X.C716960Rxb;
import X.C717020Rxh;
import X.C717040Rxj;
import X.C717390RyI;
import X.C721270SAw;
import X.C721520SBv;
import X.C722920SHf;
import X.C722960SHj;
import X.C723400SJb;
import X.C723420SJd;
import X.C728670SbO;
import X.C729570Scq;
import X.C729580Scr;
import X.C729620Scv;
import X.C730500SeL;
import X.C732290ShE;
import X.C733480Sj9;
import X.C733600SjL;
import X.C733610SjM;
import X.C734130SkC;
import X.C734710Sl8;
import X.C734770SlE;
import X.C735650Sme;
import X.C735840Smx;
import X.C736350Snm;
import X.C736370Sno;
import X.C736420Snt;
import X.C736840SoZ;
import X.C736940Soj;
import X.C737430SpW;
import X.C765500Tth;
import X.InterfaceC714950RuM;
import X.InterfaceC716300RwX;
import X.InterfaceC716890RxU;
import X.InterfaceC720600S8h;
import X.InterfaceC720620S8j;
import X.InterfaceC729590Scs;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC734300SkT;
import X.InterfaceC737140Sp3;
import X.InterfaceC737380SpR;
import X.InterfaceC755650Tdo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentMV;
import com.bytedance.ies.nle.editor_jni.NLESegmentMVResolution;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.common.references.CloseableReference;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmOperation;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.template.v2.render.TextTemplateStickerRenderV2;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectScene;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.categorypanel.VcCategoryPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.util.PublishExtractCoverManager;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.aweme.sticker.text2.restore.TextStickerRestoreComponent;
import com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.ADVEditorInfiniPackEditorWrapper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarManager;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.trackpanel.MixSlotTrackPanel;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.InfiniAudioEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEVoiceEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterExtKt;
import com.ss.android.ugc.aweme.tools.infini.nativetext.InfiniNativeTextEditComponent;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextTemplateLogicComponent;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityChangelogReport;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemScene;
import com.ss.android.ugc.gamora.editor.prompt.EditPromptConfigHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.EditStickerServiceComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import com.ss.android.vesdk.filterparam.VEImageTransformFilterParam;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import com.ss.ugc.android.editor.track.holder.VideoTrackHolder;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import defpackage.v2;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorCanvasImpl;
import dmt.av.video.editorfactory.VEVideoEditorCutVideoImpl;
import dmt.av.video.editorfactory.VEVideoEditorDefaultImpl;
import dmt.av.video.editorfactory.VEVideoEditorMultiEditImpl;
import dmt.av.video.editorfactory.VEVideoEditorMusicEffectImpl;
import dmt.av.video.editorfactory.VEVideoEditorMvImpl;
import dmt.av.video.editorfactory.VEVideoEditorNLEModelImpl;
import dmt.av.video.editorfactory.VEVideoEditorStickPointImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS52S0500000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class ALambdaS291S0300000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(InterfaceC714950RuM interfaceC714950RuM, NLEEditor nLEEditor, VEVideoEditorCutVideoImpl vEVideoEditorCutVideoImpl, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC714950RuM;
        this.l0 = nLEEditor;
        this.l2 = vEVideoEditorCutVideoImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(InterfaceC714950RuM interfaceC714950RuM, NLEModel nLEModel, VEVideoEditorCanvasImpl vEVideoEditorCanvasImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC714950RuM;
        this.l1 = nLEModel;
        this.l2 = vEVideoEditorCanvasImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(InterfaceC714950RuM interfaceC714950RuM, VEVideoEditorMultiEditImpl vEVideoEditorMultiEditImpl, NLEEditor nLEEditor, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC714950RuM;
        this.l2 = vEVideoEditorMultiEditImpl;
        this.l0 = nLEEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(InterfaceC714950RuM interfaceC714950RuM, VEVideoEditorNLEModelImpl vEVideoEditorNLEModelImpl, NLEEditor nLEEditor, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC714950RuM;
        this.l2 = vEVideoEditorNLEModelImpl;
        this.l0 = nLEEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(InterfaceC716890RxU interfaceC716890RxU, InterfaceC716300RwX interfaceC716300RwX, VideoPublishEditModel videoPublishEditModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = interfaceC716890RxU;
        this.l0 = interfaceC716300RwX;
        this.l1 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(InterfaceC716890RxU interfaceC716890RxU, VideoPublishEditModel videoPublishEditModel, InterfaceC716300RwX interfaceC716300RwX, int i) {
        super(0);
        this.$t = i;
        this.l2 = interfaceC716890RxU;
        this.l1 = videoPublishEditModel;
        this.l0 = interfaceC716300RwX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS291S0300000_17(C729570Scq c729570Scq, C729570Scq c729570Scq2, InterfaceC729590Scs interfaceC729590Scs, Iterator<? extends InterfaceC729590Scs> it) {
        super(0);
        this.$t = it;
        this.l2 = c729570Scq;
        this.l1 = c729570Scq2;
        this.l0 = interfaceC729590Scs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS291S0300000_17(C729580Scr c729580Scr, C729580Scr c729580Scr2, InterfaceC729590Scs interfaceC729590Scs, Iterator<? extends InterfaceC729590Scs> it) {
        super(0);
        this.$t = it;
        this.l2 = c729580Scr;
        this.l1 = c729580Scr2;
        this.l0 = interfaceC729590Scs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(C732290ShE c732290ShE, float[] fArr, C733600SjL c733600SjL, int i) {
        super(0);
        this.$t = i;
        this.l2 = c732290ShE;
        this.l0 = fArr;
        this.l1 = c733600SjL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS291S0300000_17(C733600SjL c733600SjL, C733600SjL c733600SjL2, Pair<Integer, Integer> pair, InfiniEditTextTemplateLogicComponent infiniEditTextTemplateLogicComponent) {
        super(0);
        this.$t = infiniEditTextTemplateLogicComponent;
        this.l0 = c733600SjL;
        this.l1 = c733600SjL2;
        this.l2 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(ImageView imageView, Bitmap bitmap, C730500SeL c730500SeL, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageView;
        this.l0 = bitmap;
        this.l2 = c730500SeL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(NLEEditor nLEEditor, InterfaceC714950RuM interfaceC714950RuM, VEVideoEditorMusicEffectImpl vEVideoEditorMusicEffectImpl, int i) {
        super(0);
        this.$t = i;
        this.l1 = nLEEditor;
        this.l0 = interfaceC714950RuM;
        this.l2 = vEVideoEditorMusicEffectImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(ObjectContainer objectContainer, AbstractC2274651Dts abstractC2274651Dts, InfiniAudioEffectComponent infiniAudioEffectComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = objectContainer;
        this.l1 = abstractC2274651Dts;
        this.l2 = infiniAudioEffectComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(RecordFlashMobStickerScene recordFlashMobStickerScene, FlashMobInteractCommonStickerView flashMobInteractCommonStickerView, Animator.AnimatorListener animatorListener, int i) {
        super(0);
        this.$t = i;
        this.l2 = recordFlashMobStickerScene;
        this.l1 = flashMobInteractCommonStickerView;
        this.l0 = animatorListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(VideoPublishEditModel videoPublishEditModel, InterfaceC716890RxU interfaceC716890RxU, InterfaceC716300RwX interfaceC716300RwX, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.l2 = interfaceC716890RxU;
        this.l0 = interfaceC716300RwX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(VideoPublishEditModel videoPublishEditModel, ChooseCoverVideoPlayerController chooseCoverVideoPlayerController, InterfaceC755650Tdo interfaceC755650Tdo, int i) {
        super(0);
        this.$t = i;
        this.l2 = videoPublishEditModel;
        this.l1 = chooseCoverVideoPlayerController;
        this.l0 = interfaceC755650Tdo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS291S0300000_17(EditAudioEffectScene editAudioEffectScene, EditAudioEffectScene editAudioEffectScene2, List<? extends Effect> list, List<? extends EffectCategoryResponse> list2) {
        super(0);
        this.$t = list2;
        this.l2 = editAudioEffectScene;
        this.l0 = editAudioEffectScene2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(CreationData creationData, InfiniPackData infiniPackData, PreviewRenderInfo previewRenderInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = infiniPackData;
        this.l2 = previewRenderInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS291S0300000_17(EditSubtitleScene editSubtitleScene, EditSubtitleScene editSubtitleScene2, StickerItemModel stickerItemModel, ArrayList<String> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l2 = editSubtitleScene;
        this.l0 = editSubtitleScene2;
        this.l1 = stickerItemModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS291S0300000_17(TextStickerRestoreComponent textStickerRestoreComponent, TextStickerRestoreComponent textStickerRestoreComponent2, StickerItemModel stickerItemModel, Pair<Float, Float> pair) {
        super(0);
        this.$t = pair;
        this.l2 = textStickerRestoreComponent;
        this.l0 = textStickerRestoreComponent2;
        this.l1 = stickerItemModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(ADVEditorInfiniPackEditorWrapper aDVEditorInfiniPackEditorWrapper, C0SHM c0shm, CommitLevel commitLevel, int i) {
        super(0);
        this.$t = i;
        this.l2 = aDVEditorInfiniPackEditorWrapper;
        this.l1 = c0shm;
        this.l0 = commitLevel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(ADVEditorInfiniPackEditorWrapper aDVEditorInfiniPackEditorWrapper, C722960SHj c722960SHj, CommitLevel commitLevel, int i) {
        super(0);
        this.$t = i;
        this.l2 = aDVEditorInfiniPackEditorWrapper;
        this.l1 = c722960SHj;
        this.l0 = commitLevel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS291S0300000_17(ADVEditorInfiniPackEditorWrapper aDVEditorInfiniPackEditorWrapper, ADVEditorInfiniPackEditorWrapper aDVEditorInfiniPackEditorWrapper2, List<EditMedia> list, C0SHP c0shp) {
        super(0);
        this.$t = c0shp;
        this.l2 = aDVEditorInfiniPackEditorWrapper;
        this.l1 = aDVEditorInfiniPackEditorWrapper2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS291S0300000_17(BottomBarManager bottomBarManager, BottomBarManager bottomBarManager2, BottomBarMenu bottomBarMenu, Function1<? super BottomBarMenu, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = bottomBarManager;
        this.l0 = bottomBarManager2;
        this.l1 = bottomBarMenu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(ADVEditorStickerComponent aDVEditorStickerComponent, C733480Sj9 c733480Sj9, float[] fArr, int i) {
        super(0);
        this.$t = i;
        this.l2 = aDVEditorStickerComponent;
        this.l1 = c733480Sj9;
        this.l0 = fArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(InfiniNativeTextEditComponent infiniNativeTextEditComponent, TextStickerV2 textStickerV2, InfiniNativeTextData infiniNativeTextData, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniNativeTextEditComponent;
        this.l1 = textStickerV2;
        this.l0 = infiniNativeTextData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS291S0300000_17(ImageEditItemScene imageEditItemScene, ImageEditItemScene imageEditItemScene2, ArrayList<TextStickerModel> arrayList, ArrayList<C0SFO> arrayList2) {
        super(0);
        this.$t = arrayList2;
        this.l2 = imageEditItemScene;
        this.l1 = imageEditItemScene2;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(EditStickerServiceComponent editStickerServiceComponent, C736420Snt c736420Snt, StickerContainer stickerContainer, int i) {
        super(0);
        this.$t = i;
        this.l2 = editStickerServiceComponent;
        this.l0 = c736420Snt;
        this.l1 = stickerContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(StickerContainer stickerContainer, StickerContainerServiceImpl stickerContainerServiceImpl, C736370Sno c736370Sno, int i) {
        super(0);
        this.$t = i;
        this.l1 = stickerContainer;
        this.l2 = stickerContainerServiceImpl;
        this.l0 = c736370Sno;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(TrackPanel trackPanel, NLETrackSlot nLETrackSlot, TrackStyle trackStyle, int i) {
        super(0);
        this.$t = i;
        this.l2 = trackPanel;
        this.l0 = nLETrackSlot;
        this.l1 = trackStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(Ref.BooleanRef booleanRef, VEVideoEditorMvImpl vEVideoEditorMvImpl, VEVolumeChangeOp vEVolumeChangeOp, int i) {
        super(0);
        this.$t = i;
        this.l1 = booleanRef;
        this.l2 = vEVideoEditorMvImpl;
        this.l0 = vEVolumeChangeOp;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        super/*com.ss.ugc.android.editor.core.api.impl.DefaultEditor*/.LJJJJJL((C722960SHj) aLambdaS291S0300000_17.l1, (CommitLevel) aLambdaS291S0300000_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        super/*com.ss.ugc.android.editor.core.api.impl.DefaultEditor*/.LJIILJJIL((C722960SHj) aLambdaS291S0300000_17.l1, (CommitLevel) aLambdaS291S0300000_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        super/*com.ss.ugc.android.editor.core.api.impl.DefaultEditor*/.LJIIZILJ((C0SHM) aLambdaS291S0300000_17.l1, (CommitLevel) aLambdaS291S0300000_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        ((BottomBarManager) aLambdaS291S0300000_17.l2).LIZJ((BottomBarMenu) aLambdaS291S0300000_17.l0, (Function1) aLambdaS291S0300000_17.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        return new InfiniVEVoiceEffectComponent((ObjectContainer) aLambdaS291S0300000_17.l0, (AbstractC2274651Dts) aLambdaS291S0300000_17.l1, ((InfiniAudioEffectComponent) aLambdaS291S0300000_17.l2).D0());
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        CreationData creationData = (CreationData) aLambdaS291S0300000_17.l0;
        if (creationData != null) {
            VideoQualityChangelogReport.LIZLLL(creationData, (InfiniPackData) aLambdaS291S0300000_17.l1, (PreviewRenderInfo) aLambdaS291S0300000_17.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        final Context context = (Context) aLambdaS291S0300000_17.l0;
        final C736940Soj c736940Soj = ((C736840SoZ) aLambdaS291S0300000_17.l2).L;
        final C734710Sl8 c734710Sl8 = (C734710Sl8) aLambdaS291S0300000_17.l1;
        return new BaseInteractStickerRender<C736840SoZ>(context, c736940Soj, c734710Sl8) { // from class: X.0Son
            public final C736990Soo LIZLLL;
            public final C736990Soo LJ;

            @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
            public final InteractStickerContentView LJJIII() {
                return this.LJ;
            }

            @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
            public final void LJJIIJ() {
                View coreView = getCoreView();
                Intrinsics.checkNotNull(coreView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tag.widget.tagView.TagView");
                C741830Swc c741830Swc = (C741830Swc) coreView;
                int i = c741830Swc.f2258m;
                int i2 = c741830Swc.a.orientation;
                if (i != i2) {
                    c741830Swc.f2258m = i2;
                    c741830Swc.d.LIZ();
                    c741830Swc.requestLayout();
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender, X.InterfaceC733390Sj0
            public final void LJIIIZ(float f, float f2) {
                super.LJIIIZ(f, f2);
                InterfaceC733730SjY<T> interfaceC733730SjY = this.LIZIZ;
                if (interfaceC733730SjY != 0) {
                    interfaceC733730SjY.LJIIIZ(null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v4, types: [X.0Soo] */
            {
                super(c736940Soj.LIZ);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(c736940Soj, "model");
                Intrinsics.checkNotNullParameter(c734710Sl8, "coordinateTransformer");
                ?? r0 = new InteractStickerContentView(context, c736940Soj, c734710Sl8) { // from class: X.0Soo
                    public final C741830Swc g;

                    @Override // com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView
                    public View getCoreView() {
                        return this.g;
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.st.tag.ui.TagStickerView", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_runtime_sticker_tag_ui_TagStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0, c736940Soj.LIZ, c734710Sl8);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(c736940Soj, "model");
                        Intrinsics.checkNotNullParameter(c734710Sl8, "coordinateTransformer");
                        C741830Swc c741830Swc = new C741830Swc(context, c736940Soj.LIZIZ.LIZJ(), -1);
                        getStickerContentContainer().addView(c741830Swc, new FrameLayout.LayoutParams(-2, -2));
                        this.g = c741830Swc;
                    }
                };
                this.LIZLLL = r0;
                this.LJ = r0;
            }

            @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender, X.AbstractC733370Siy
            public final void LJIJJLI(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
                LJIIIZ(f3, f4);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        if (((NLEEditor) aLambdaS291S0300000_17.l0).LJIIIZ() != null) {
            ((VEVideoEditorDefaultImpl) aLambdaS291S0300000_17.l2).LJJIL((InterfaceC714950RuM) aLambdaS291S0300000_17.l1, (NLEEditor) aLambdaS291S0300000_17.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS291S0300000_17.l1;
        super/*dmt.av.video.editorfactory.VEVideoEditor*/.LJIIJJI((VEVolumeChangeOp) aLambdaS291S0300000_17.l0);
        booleanRef.element = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        super/*com.ss.ugc.android.editor.core.api.impl.DefaultEditor*/.LJJJ((C0SHM) aLambdaS291S0300000_17.l1, (CommitLevel) aLambdaS291S0300000_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        View viewFindViewById;
        ImageView imageView = (ImageView) aLambdaS291S0300000_17.l1;
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) aLambdaS291S0300000_17.l0);
        }
        Activity activity = ((C730500SeL) aLambdaS291S0300000_17.l2).getActivity();
        if (activity != null && (viewFindViewById = activity.findViewById(R.id.awd)) != null) {
            viewFindViewById.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        VEVideoEditor vEVideoEditorSA;
        InterfaceC716890RxU interfaceC716890RxU = (InterfaceC716890RxU) aLambdaS291S0300000_17.l2;
        if (interfaceC716890RxU != null) {
            interfaceC716890RxU.LIZ();
        }
        InterfaceC716300RwX interfaceC716300RwX = (InterfaceC716300RwX) aLambdaS291S0300000_17.l0;
        if (interfaceC716300RwX != null) {
            interfaceC716300RwX.Yz0();
        }
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS291S0300000_17.l1;
        InterfaceC716300RwX interfaceC716300RwX2 = (InterfaceC716300RwX) aLambdaS291S0300000_17.l0;
        if (interfaceC716300RwX2 != null && (vEVideoEditorSA = interfaceC716300RwX2.sA()) != null) {
            C715310Ruw.LIZLLL("", vEVideoEditorSA.LJJ(), new ALambdaS901S0100000_17(videoPublishEditModel, 835));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        ((VideoPublishEditModel) aLambdaS291S0300000_17.l1).getEditMusicModel().setLazyGetStreamMusicUrl(false);
        InterfaceC716890RxU interfaceC716890RxU = (InterfaceC716890RxU) aLambdaS291S0300000_17.l2;
        if (interfaceC716890RxU != null) {
            interfaceC716890RxU.LIZ();
        }
        InterfaceC716300RwX interfaceC716300RwX = (InterfaceC716300RwX) aLambdaS291S0300000_17.l0;
        if (interfaceC716300RwX != null) {
            interfaceC716300RwX.Yz0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        VEVideoEditor vEVideoEditorSA;
        InterfaceC716890RxU interfaceC716890RxU = (InterfaceC716890RxU) aLambdaS291S0300000_17.l2;
        if (interfaceC716890RxU != null) {
            interfaceC716890RxU.LIZ();
        }
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS291S0300000_17.l1;
        InterfaceC716300RwX interfaceC716300RwX = (InterfaceC716300RwX) aLambdaS291S0300000_17.l0;
        if (interfaceC716300RwX != null && (vEVideoEditorSA = interfaceC716300RwX.sA()) != null) {
            C715310Ruw.LIZLLL("", vEVideoEditorSA.LJJ(), new ALambdaS901S0100000_17(videoPublishEditModel, 835));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        C0SZ4 infoStickerApi;
        InterfaceC730710Seg interfaceC730710SegLLJLLIL = ((EditSubtitleScene) aLambdaS291S0300000_17.l2).LLJLLIL();
        if (interfaceC730710SegLLJLLIL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLLJLLIL.hf0()) != null && (infoStickerApi = interfaceC737140Sp3Hf0.getInfoStickerApi()) != null) {
            infoStickerApi.Zp(((StickerItemModel) aLambdaS291S0300000_17.l0).uuid, "");
        }
        if (!TextUtils.isEmpty(((StickerItemModel) aLambdaS291S0300000_17.l0).uuid)) {
            ((ArrayList) aLambdaS291S0300000_17.l1).add(((StickerItemModel) aLambdaS291S0300000_17.l0).uuid);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        float fFloatValue;
        float fFloatValue2;
        InterfaceC730710Seg interfaceC730710SegD0 = ((EditStickerServiceComponent) aLambdaS291S0300000_17.l2).D0();
        Float f = ((C736420Snt) aLambdaS291S0300000_17.l0).LJ;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        Float f2 = ((C736420Snt) aLambdaS291S0300000_17.l0).LJIIJ;
        float fFloatValue3 = 0.0f;
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        Float f3 = ((C736420Snt) aLambdaS291S0300000_17.l0).LJIIIZ;
        if (f3 != null) {
            fFloatValue3 = f3.floatValue();
        }
        interfaceC730710SegD0.Aq0((StickerContainer) aLambdaS291S0300000_17.l1, fFloatValue, fFloatValue2, fFloatValue3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        InterfaceC720600S8h interfaceC720600S8hLJJJJI = C2268221DjV.LIZ().LJJJJI();
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS291S0300000_17.l2;
        C0S1H mVEEditor = ((ChooseCoverVideoPlayerController) aLambdaS291S0300000_17.l1).LJIIIZ().LJIJJ;
        Intrinsics.checkNotNullExpressionValue(mVEEditor, "mVEEditor");
        final ChooseCoverVideoPlayerController chooseCoverVideoPlayerController = (ChooseCoverVideoPlayerController) aLambdaS291S0300000_17.l1;
        final InterfaceC755650Tdo interfaceC755650Tdo = (InterfaceC755650Tdo) aLambdaS291S0300000_17.l0;
        final VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS291S0300000_17.l2;
        interfaceC720600S8hLJJJJI.LIZ(videoPublishEditModel, mVEEditor, new InterfaceC720620S8j() { // from class: X.0Tdl
            @Override // X.InterfaceC720620S8j
            public final void onFailed() {
                chooseCoverVideoPlayerController.LJIIIZ().LJ();
                interfaceC755650Tdo.LIZIZ(PublishExtractCoverManager.LoadCoverError.VECompileFailedError.INSTANCE);
            }

            @Override // X.InterfaceC720620S8j
            public final void onSuccess() {
                chooseCoverVideoPlayerController.LJIIIZ().LJ();
                interfaceC755650Tdo.LIZ(PublishExtractCoverManager.LIZ(videoPublishEditModel2, false));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        InterfaceC720600S8h interfaceC720600S8hLJJJJI = C2268221DjV.LIZ().LJJJJI();
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS291S0300000_17.l2;
        C0S1H mVEEditor = ((ChooseCoverVideoPlayerController) aLambdaS291S0300000_17.l1).LJIIIZ().LJIJJ;
        Intrinsics.checkNotNullExpressionValue(mVEEditor, "mVEEditor");
        final ChooseCoverVideoPlayerController chooseCoverVideoPlayerController = (ChooseCoverVideoPlayerController) aLambdaS291S0300000_17.l1;
        final InterfaceC755650Tdo interfaceC755650Tdo = (InterfaceC755650Tdo) aLambdaS291S0300000_17.l0;
        final VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS291S0300000_17.l2;
        interfaceC720600S8hLJJJJI.LIZ(videoPublishEditModel, mVEEditor, new InterfaceC720620S8j() { // from class: X.0Tdm
            @Override // X.InterfaceC720620S8j
            public final void onFailed() {
                chooseCoverVideoPlayerController.LJIIIZ().LJ();
                interfaceC755650Tdo.LIZIZ(PublishExtractCoverManager.LoadCoverError.VECompileFailedError.INSTANCE);
            }

            @Override // X.InterfaceC720620S8j
            public final void onSuccess() {
                chooseCoverVideoPlayerController.LJIIIZ().LJ();
                interfaceC755650Tdo.LIZ(PublishExtractCoverManager.LIZ(videoPublishEditModel2, false));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0SkM, com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        final Context context = (Context) aLambdaS291S0300000_17.l0;
        final C0SFP c0sfpLLIILII = ((TextStickerV2) aLambdaS291S0300000_17.l2).LLIILII();
        final C734710Sl8 c734710Sl8 = (C734710Sl8) aLambdaS291S0300000_17.l1;
        ?? r3 = new TextStickerViewV2(context, c0sfpLLIILII, c734710Sl8) { // from class: X.0SkM
            public boolean j;
            public final Lazy k;

            @Override // com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2
            public C734240SkN getMDrawHandler() {
                return (C734240SkN) this.k.getValue();
            }

            @Override // com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2
            public final boolean LJII() {
                if (ToolsVideoTemplateMainRatio.LIZ() && !getModel().LIZIZ.isNoteNewSturct()) {
                    return true;
                }
                return false;
            }

            public final void setCanUseUnderLine(boolean z) {
                this.j = z;
            }

            @Override // com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2, android.view.View
            public final void onDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                getMDrawHandler().LJJJJLL = this.j;
                super.onDraw(canvas);
            }

            @Override // com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex8.int3.InteractTextStickerViewV2", "com_ss_android_ugc_aweme_sticker_text2_interact_InteractTextStickerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0, c0sfpLLIILII, c734710Sl8);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(c0sfpLLIILII, "model");
                Intrinsics.checkNotNullParameter(c734710Sl8, "coordinateTransformer");
                this.j = true;
                this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(context, 313));
            }
        };
        r3.setCanUseUnderLine(r3.getModel().LIZIZ.getCanUseUnderLine());
        return r3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        float[] fArr = (float[]) aLambdaS291S0300000_17.l0;
        C733480Sj9 c733480Sj9 = (C733480Sj9) aLambdaS291S0300000_17.l1;
        ADVEditorStickerComponent aDVEditorStickerComponent = (ADVEditorStickerComponent) aLambdaS291S0300000_17.l2;
        if (!C0S4R.LIZ()) {
            RectF rectF = new RectF(fArr[0], fArr[3], fArr[2], fArr[1]);
            if (rectF.width() != 0.0f) {
                c733480Sj9.f2231O.LJJIIZ().LJIIIIZZ(rectF.width(), rectF.height());
                BaseSticker value = aDVEditorStickerComponent.l.getValue();
                if (value != null) {
                    value.LJLIIL();
                }
                c733480Sj9.f2231O.LJJIIZ().getHelpBoxView().LJIJ();
                if (!c733480Sj9.L.LIZ.LJJIIJ) {
                    c733480Sj9.f2231O.LJJIIZ().getHelpBoxView().LJI();
                }
                c733480Sj9.LLIIJI(false);
                C0S4R.LIZ();
                ((ADVEditorStickerComponent) aLambdaS291S0300000_17.l2).UP((C733480Sj9) aLambdaS291S0300000_17.l1, false);
            }
        } else {
            C0S4R.LIZ();
            ((ADVEditorStickerComponent) aLambdaS291S0300000_17.l2).UP((C733480Sj9) aLambdaS291S0300000_17.l1, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        InfiniNativeTextData nativeTextData = ((InfiniNativeTextEditComponent) aLambdaS291S0300000_17.l2).x0().r5().getData().getNativeTextData();
        if (nativeTextData != null && !nativeTextData.isUsingTemplate()) {
            ((InfiniNativeTextEditComponent) aLambdaS291S0300000_17.l2).B0((TextStickerV2) aLambdaS291S0300000_17.l1, nativeTextData.getFontAlignType());
            ((InfiniNativeTextEditComponent) aLambdaS291S0300000_17.l2).A0((TextStickerV2) aLambdaS291S0300000_17.l1, nativeTextData.getTextContent().getContentHeight());
            ((TextStickerV2) aLambdaS291S0300000_17.l1).f14098Y.setAlpha(1.0f);
            if (StringsKt__StringsKt.isBlank(((InfiniNativeTextData) aLambdaS291S0300000_17.l0).getTempCoverPathWithNoTemplate())) {
                TextStickerViewV2 textStickerViewV2LJJIII = ((TextStickerV2) aLambdaS291S0300000_17.l1).f14098Y.LJJIII();
                final InfiniNativeTextEditComponent infiniNativeTextEditComponent = (InfiniNativeTextEditComponent) aLambdaS291S0300000_17.l2;
                final TextStickerV2 textStickerV2 = (TextStickerV2) aLambdaS291S0300000_17.l1;
                TimonTransmit.android_view_View_post(textStickerViewV2LJJIII, new Runnable() { // from class: X.0Srw
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Srx] */
                    /* JADX WARN: Type inference failed for: r4v1, types: [com.ss.android.ugc.aweme.tools.infini.nativetext.InfiniNativeTextEditComponent$generateTempCoverForNativeTextTextSticker$1] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        final InfiniNativeTextEditComponent infiniNativeTextEditComponent2 = infiniNativeTextEditComponent;
                        TextStickerV2 textStickerV22 = textStickerV2;
                        infiniNativeTextEditComponent2.getClass();
                        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                        String creationId = infiniNativeTextEditComponent2.getCreationData().getEditContextModel().getCreationId();
                        if (creationId == null) {
                            creationId = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
                        }
                        final String dir = interfaceC753170TZoLJJIIJ.LJIILLIIL(creationId);
                        Pair pair = TuplesKt.to(Integer.valueOf(infiniNativeTextEditComponent2.x0().k20().width()), Integer.valueOf(infiniNativeTextEditComponent2.x0().k20().height()));
                        final int iIntValue = ((Number) pair.getFirst()).intValue();
                        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
                        final C735490SmO c735490SmO = new C735490SmO(textStickerV22);
                        final int iFW0 = infiniNativeTextEditComponent2.fW0();
                        final ?? r4 = new InterfaceC738960Srz() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.InfiniNativeTextEditComponent$generateTempCoverForNativeTextTextSticker$1
                            @Override // X.InterfaceC738960Srz
                            public final void LIZ(StickerItemModel stickerItemModel) {
                                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS542S0200000_17(infiniNativeTextEditComponent2, stickerItemModel, 75));
                            }
                        };
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        TextStickerV2 textStickerV23 = c735490SmO.LIZ;
                        if (!TextUtils.isEmpty(textStickerV23.Z)) {
                            String str = textStickerV23.Z;
                            Intrinsics.checkNotNull(str);
                            if (new File(str).exists()) {
                                TextStickerV2 textStickerV24 = c735490SmO.LIZ;
                                String str2 = textStickerV24.Z;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                r4.LIZ(C733560SjH.LIZLLL(textStickerV24, 0, str2));
                                return;
                            }
                        }
                        TextStickerV2 textStickerV25 = c735490SmO.LIZ;
                        TextStickerViewV2 textStickerViewV2LJJIII2 = textStickerV25.f14098Y.LJJIII();
                        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
                        final C738950Sry c738950Sry = new C738950Sry(textStickerV25, textStickerViewV2LJJIII2, iOExecutor, new InterfaceC739210SsO() { // from class: X.0Srx
                            public final /* synthetic */ int LIZJ = 0;

                            @Override // X.InterfaceC739210SsO
                            public final void LIZIZ(String path) {
                                Intrinsics.checkNotNullParameter(path, "path");
                                r4.LIZ(C733560SjH.LIZLLL(c735490SmO.LIZ, this.LIZJ, path));
                            }

                            @Override // X.InterfaceC739210SsO
                            public final void LIZ(String errorCode, String errorMsg) {
                                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("errorCode: ");
                                sb.append(errorCode);
                                sb.append(" message: ");
                                sb.append(errorMsg);
                                ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
                            }
                        });
                        c738950Sry.LIZJ.submit(new Runnable() { // from class: X.0SsN
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ int c = 0;

                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                CloseableReference closeableReferenceLIZ;
                                CloseableReference closeableReferenceLIZIZ;
                                Bitmap bitmap;
                                C738950Sry c738950Sry2 = c738950Sry;
                                String str3 = dir;
                                int i = this.c;
                                c738950Sry2.getClass();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str3);
                                sb.append(c738950Sry2.LIZ.getClass().getSimpleName());
                                sb.append('-');
                                sb.append(i);
                                sb.append('-');
                                sb.append(System.currentTimeMillis());
                                sb.append(".png");
                                String strRelease = StringBuilderCache.release(sb);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[StickerCompileHelper:createCompileFile] ");
                                sb2.append(strRelease);
                                C737430SpW.LIZ(StringBuilderCache.release(sb2));
                                File fileLIZ = C638402Uh.LIZ(strRelease);
                                if (fileLIZ == null) {
                                    InterfaceC739210SsO interfaceC739210SsO = c738950Sry2.LIZLLL;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("StickerCompileHelper:createCompileFile] create file failed ");
                                    sb3.append(strRelease);
                                    interfaceC739210SsO.LIZ("100010", StringBuilderCache.release(sb3));
                                    C737430SpW.LIZIZ("[StickerCompileHelper:createCompileFile] create file failed");
                                    return;
                                }
                                C738950Sry c738950Sry3 = c738950Sry;
                                View view = c738950Sry3.LIZIZ;
                                int i2 = iIntValue;
                                int i3 = iIntValue2;
                                int i4 = iFW0;
                                try {
                                    C1776890wEO c1776890wEO = C1776890wEO.LIZ;
                                    int width = view.getWidth();
                                    int height = view.getHeight();
                                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                    c1776890wEO.getClass();
                                    closeableReferenceLIZ = C1776890wEO.LIZ(width, height, config);
                                    try {
                                        try {
                                            Canvas canvas = new Canvas((Bitmap) closeableReferenceLIZ.get());
                                            canvas.drawColor(i4);
                                            view.draw(canvas);
                                            try {
                                                bitmap = (Bitmap) closeableReferenceLIZ.get();
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.com27.sti40", "saveStickerBitmapFile", "java/lang/Exception", ProfileManager.VERSION);
                                                InterfaceC739210SsO interfaceC739210SsO2 = c738950Sry3.LIZLLL;
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("compile bitmap scale error ");
                                                sb4.append(e);
                                                interfaceC739210SsO2.LIZ("100030", StringBuilderCache.release(sb4));
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("[StickerCompileUtils:compile] ");
                                                sb5.append(e.getMessage());
                                                C737430SpW.LIZ(StringBuilderCache.release(sb5));
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            try {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.com27.sti40", "saveStickerBitmapFile", "java/lang/Exception", ProfileManager.VERSION);
                                                InterfaceC739210SsO interfaceC739210SsO3 = c738950Sry3.LIZLLL;
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("compile draw canvas error ");
                                                sb6.append(e);
                                                interfaceC739210SsO3.LIZ("100020", StringBuilderCache.release(sb6));
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append("[StickerCompileUtils:compile] ");
                                                sb7.append(e.getMessage());
                                                C737430SpW.LIZ(StringBuilderCache.release(sb7));
                                                closeableReferenceLIZIZ = null;
                                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZ);
                                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZIZ);
                                            } catch (Throwable th) {
                                                th = th;
                                                closeableReferenceLIZIZ = null;
                                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZ);
                                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZIZ);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        closeableReferenceLIZIZ = null;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    closeableReferenceLIZ = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    closeableReferenceLIZ = null;
                                    closeableReferenceLIZIZ = null;
                                }
                                if (bitmap != null) {
                                    int width2 = bitmap.getWidth();
                                    int height2 = bitmap.getHeight();
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("[StickerCompileUtils:compile] ");
                                    sb8.append(width2);
                                    sb8.append(", ");
                                    sb8.append(height2);
                                    sb8.append(", ");
                                    sb8.append(i2);
                                    sb8.append(", ");
                                    sb8.append(i3);
                                    C737430SpW.LIZ(StringBuilderCache.release(sb8));
                                    if (width2 == i2 && height2 == i3) {
                                        closeableReferenceLIZIZ = closeableReferenceLIZ.m680clone();
                                        Intrinsics.checkNotNull(closeableReferenceLIZIZ);
                                    } else {
                                        Matrix matrix = new Matrix();
                                        matrix.postScale(i2 / width2, i3 / height2);
                                        closeableReferenceLIZIZ = C1776890wEO.LIZIZ(bitmap, width2, height2, matrix);
                                    }
                                    try {
                                        try {
                                            boolean zLJII = C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, (Bitmap) closeableReferenceLIZIZ.get(), fileLIZ);
                                            if (!zLJII) {
                                                c738950Sry3.LIZLLL.LIZ("100040", "compile bitmap file save error");
                                            }
                                            CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZ);
                                            CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZIZ);
                                            if (zLJII) {
                                                InterfaceC739210SsO interfaceC739210SsO4 = c738950Sry.LIZLLL;
                                                String absolutePath = fileLIZ.getAbsolutePath();
                                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                                interfaceC739210SsO4.LIZIZ(absolutePath);
                                                return;
                                            }
                                            return;
                                        } catch (Exception e4) {
                                            CatcherTrace.reportThrowable(e4, "c.s.a.u.ga.ed.v2.st.com27.sti40", "saveStickerBitmapFile", "java/lang/Exception", ProfileManager.VERSION);
                                            c738950Sry3.LIZLLL.LIZ("100040", "compile bitmap file save error " + e4);
                                            C737430SpW.LIZ("[StickerCompileUtils:compile] " + e4.getMessage());
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZ);
                                        CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZIZ);
                                        throw th;
                                    }
                                } else {
                                    closeableReferenceLIZIZ = null;
                                }
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZ);
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZIZ);
                            }
                        });
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        TextTemplateStickerModel textTemplateStickerModel = ((C732290ShE) aLambdaS291S0300000_17.l2).LIZIZ;
        float[] fArr = (float[]) aLambdaS291S0300000_17.l0;
        textTemplateStickerModel.setWidth(Math.abs(fArr[2] - fArr[0]) / ((C732290ShE) aLambdaS291S0300000_17.l2).LIZIZ.getScale());
        TextTemplateStickerModel textTemplateStickerModel2 = ((C732290ShE) aLambdaS291S0300000_17.l2).LIZIZ;
        float[] fArr2 = (float[]) aLambdaS291S0300000_17.l0;
        textTemplateStickerModel2.setHeight(Math.abs(fArr2[1] - fArr2[3]) / ((C732290ShE) aLambdaS291S0300000_17.l2).LIZIZ.getScale());
        TextTemplateStickerModel textTemplateStickerModel3 = ((C732290ShE) aLambdaS291S0300000_17.l2).LIZIZ;
        float[] fArr3 = (float[]) aLambdaS291S0300000_17.l0;
        float f = 2;
        textTemplateStickerModel3.setCenterX((fArr3[0] + fArr3[2]) / f);
        TextTemplateStickerModel textTemplateStickerModel4 = ((C732290ShE) aLambdaS291S0300000_17.l2).LIZIZ;
        float[] fArr4 = (float[]) aLambdaS291S0300000_17.l0;
        textTemplateStickerModel4.setCenterY((fArr4[1] + fArr4[3]) / f);
        ((C733610SjM) ((C733600SjL) aLambdaS291S0300000_17.l1)).LLILLIZIL(((C732290ShE) aLambdaS291S0300000_17.l2).LIZIZ, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        C729580Scr c729580Scr = (C729580Scr) aLambdaS291S0300000_17.l2;
        InterfaceC729590Scs interfaceC729590Scs = (InterfaceC729590Scs) aLambdaS291S0300000_17.l1;
        c729580Scr.d = interfaceC729590Scs;
        interfaceC729590Scs.LIZIZ();
        ((Iterator) aLambdaS291S0300000_17.l0).remove();
        C729580Scr c729580Scr2 = (C729580Scr) aLambdaS291S0300000_17.l2;
        EditPromptConfigHelper.EditPromptConfig config = ((InterfaceC729590Scs) aLambdaS291S0300000_17.l1).getConfig();
        c729580Scr2.getClass();
        C729620Scv.LIZIZ = false;
        if (config.getMaxCount() == 1) {
            C729620Scv.LIZ.LIZJ(config.getTag());
        } else {
            C729620Scv.LIZLLL(config.getTag());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        if (!((AbsToolbarItemConfiguration) aLambdaS291S0300000_17.l0).LJIILL()) {
            ((C729580Scr) aLambdaS291S0300000_17.l2).d = null;
        }
        C729580Scr c729580Scr = (C729580Scr) aLambdaS291S0300000_17.l2;
        if (c729580Scr.d == null && C729620Scv.LIZIZ) {
            Iterator<InterfaceC729590Scs> it = c729580Scr.a.iterator();
            List<Integer> listLJII = ((C729580Scr) aLambdaS291S0300000_17.l2).LJII(((AbsToolbarItemConfiguration) aLambdaS291S0300000_17.l0).LJJIJIL());
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC729590Scs next = it.next();
                if (((ArrayList) listLJII).contains(Integer.valueOf(next.getConfig().getAnchor())) && ((C729580Scr) aLambdaS291S0300000_17.l2).LIZ(next)) {
                    next.LIZ((View) aLambdaS291S0300000_17.l1, new ALambdaS291S0300000_17((C729580Scr) aLambdaS291S0300000_17.l2, (C729580Scr) next, (InterfaceC729590Scs) it, (Iterator<? extends InterfaceC729590Scs>) 22));
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        if (((ImageEditItemScene) aLambdaS291S0300000_17.l2).getActivity() != null) {
            ArrayList arrayList = (ArrayList) aLambdaS291S0300000_17.l1;
            ImageEditItemScene imageEditItemScene = (ImageEditItemScene) aLambdaS291S0300000_17.l2;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TextStickerModel textStickerModel = (TextStickerModel) it.next();
                ((InterfaceC737380SpR) imageEditItemScene.f13830J.getValue()).tE0(textStickerModel, null, new ALambdaS490S0200000_17(imageEditItemScene, textStickerModel, 404));
            }
            ((ImageEditItemScene) aLambdaS291S0300000_17.l2).LLL().Ai1(SceneExtensionsKt.LJ((ImageEditItemScene) aLambdaS291S0300000_17.l2), (ArrayList) aLambdaS291S0300000_17.l0, CollectionsKt__CollectionsJVMKt.listOf(BubbleItemType.DELETE));
            ((ImageEditItemScene) aLambdaS291S0300000_17.l2).s = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        C2268221DjV.LIZ().LJJJZ();
        DraftMobService.LIZ.LIZIZ(((VideoPublishEditModel) aLambdaS291S0300000_17.l1).getEditContextModel().getCreationId());
        ((VideoPublishEditModel) aLambdaS291S0300000_17.l1).getEditMusicModel().setLazyGetStreamMusicUrl(false);
        C701690RXo.LJ().LJI(null, false);
        C620802Nn.LIZ(new ALambdaS291S0300000_17((InterfaceC716890RxU) aLambdaS291S0300000_17.l2, (InterfaceC716300RwX) aLambdaS291S0300000_17.l0, (VideoPublishEditModel) aLambdaS291S0300000_17.l1, 25));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        C729570Scq c729570Scq = (C729570Scq) aLambdaS291S0300000_17.l2;
        InterfaceC729590Scs interfaceC729590Scs = (InterfaceC729590Scs) aLambdaS291S0300000_17.l1;
        c729570Scq.d = interfaceC729590Scs;
        interfaceC729590Scs.LIZIZ();
        ((Iterator) aLambdaS291S0300000_17.l0).remove();
        C729570Scq c729570Scq2 = (C729570Scq) aLambdaS291S0300000_17.l2;
        EditPromptConfigHelper.EditPromptConfig config = ((InterfaceC729590Scs) aLambdaS291S0300000_17.l1).getConfig();
        c729570Scq2.getClass();
        C729620Scv.LIZIZ = false;
        if (config.getMaxCount() == 1) {
            C729620Scv.LIZ.LIZJ(config.getTag());
        } else {
            C729620Scv.LIZLLL(config.getTag());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        if (!((AbsToolbarItemConfiguration) aLambdaS291S0300000_17.l0).LJIILL()) {
            ((C729570Scq) aLambdaS291S0300000_17.l2).d = null;
        }
        C729570Scq c729570Scq = (C729570Scq) aLambdaS291S0300000_17.l2;
        if (c729570Scq.d == null && C729620Scv.LIZIZ) {
            Iterator<InterfaceC729590Scs> it = c729570Scq.a.iterator();
            List<Integer> listLJII = ((C729570Scq) aLambdaS291S0300000_17.l2).LJII(((AbsToolbarItemConfiguration) aLambdaS291S0300000_17.l0).LJJIJIL());
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC729590Scs next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                InterfaceC729590Scs interfaceC729590Scs = next;
                if (((ArrayList) listLJII).contains(Integer.valueOf(interfaceC729590Scs.getConfig().getAnchor())) && ((C729570Scq) aLambdaS291S0300000_17.l2).LIZ(interfaceC729590Scs)) {
                    interfaceC729590Scs.LIZ((View) aLambdaS291S0300000_17.l1, new ALambdaS291S0300000_17((C729570Scq) aLambdaS291S0300000_17.l2, (C729570Scq) interfaceC729590Scs, (InterfaceC729590Scs) it, (Iterator<? extends InterfaceC729590Scs>) 29));
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        VEEditor.setEnableEffectCanvas(true);
        InterfaceC714950RuM interfaceC714950RuM = (InterfaceC714950RuM) aLambdaS291S0300000_17.l0;
        Intrinsics.checkNotNull(interfaceC714950RuM, "null cannot be cast to non-null type dmt.av.video.VEPreviewParams");
        VEPreviewParams vEPreviewParams = (VEPreviewParams) interfaceC714950RuM;
        CanvasVideoData canvasVideoData = vEPreviewParams.canvasVideoPreviewData;
        if (canvasVideoData != null) {
            List<CanvasSegment> sourceInfo = canvasVideoData.getSourceInfo();
            int i = 0;
            if (sourceInfo != null && !sourceInfo.isEmpty()) {
                if (vEPreviewParams.getCanvasHeight() != 0) {
                    ((NLEModel) aLambdaS291S0300000_17.l1).LJJLIIJ(vEPreviewParams.getCanvasWidth() / vEPreviewParams.getCanvasHeight());
                }
                VEVideoEditorCanvasImpl vEVideoEditorCanvasImpl = (VEVideoEditorCanvasImpl) aLambdaS291S0300000_17.l2;
                NLEModel nLEModel = (NLEModel) aLambdaS291S0300000_17.l1;
                Intrinsics.checkNotNull(nLEModel);
                vEVideoEditorCanvasImpl.LJJIL(nLEModel, canvasVideoData, vEPreviewParams, 0);
                List<CanvasVideoData> externalTracks = canvasVideoData.getExternalTracks();
                if (externalTracks != null) {
                    VEVideoEditorCanvasImpl vEVideoEditorCanvasImpl2 = (VEVideoEditorCanvasImpl) aLambdaS291S0300000_17.l2;
                    NLEModel nLEModel2 = (NLEModel) aLambdaS291S0300000_17.l1;
                    for (Object obj : externalTracks) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Intrinsics.checkNotNull(nLEModel2);
                        vEVideoEditorCanvasImpl2.LJJIL(nLEModel2, (CanvasVideoData) obj, vEPreviewParams, i2);
                        i = i2;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectSlot ");
        sb.append((NLETrackSlot) aLambdaS291S0300000_17.l0);
        C721270SAw.LIZIZ("MixSlotTrackPanel", StringBuilderCache.release(sb));
        NLEModel nleModel = ((MixSlotTrackPanel) aLambdaS291S0300000_17.l2).getNleModel();
        if (nleModel != null) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) aLambdaS291S0300000_17.l0;
            MixSlotTrackPanel mixSlotTrackPanel = (MixSlotTrackPanel) aLambdaS291S0300000_17.l2;
            TrackStyle style = (TrackStyle) aLambdaS291S0300000_17.l1;
            NLETrack nLETrackLJJLIIIJJI = nleModel.LJJLIIIJJI(nLETrackSlot);
            if (nLETrackLJJLIIIJJI != null) {
                if (nLETrackLJJLIIIJJI.LJJLIIIJ()) {
                    VideoTrackHolder videoTrackHolder = mixSlotTrackPanel.getVideoTrackHolder();
                    if (videoTrackHolder != null) {
                        int iLJJLIIIJLJLI = nLETrackLJJLIIIJJI.LJJLIIIJLJLI(nLETrackSlot);
                        Intrinsics.checkNotNullParameter(style, "style");
                        videoTrackHolder.b.LJFF(iLJJLIIIJLJLI, style);
                    }
                    mixSlotTrackPanel.getMultiTrackLayoutListener().b(nLETrackSlot, false);
                    mixSlotTrackPanel.setCurrentSelectSlotValue(nLETrackSlot);
                } else {
                    TrackPanelSlotType trackPanelSlotTypeLIZJ = ADVEditorExtKt.LIZJ(nLETrackLJJLIIIJJI);
                    if (trackPanelSlotTypeLIZJ != null) {
                        switch (C713070RrK.LIZ[trackPanelSlotTypeLIZJ.ordinal()]) {
                            case -1:
                                break;
                            case 0:
                            default:
                                throw new NoWhenBranchMatchedException();
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                if (TrackGroup.LJIIJ((TrackGroup) mixSlotTrackPanel.LJI(R.id.zb__res_0x7f0aa571), nLETrackSlot, style, 2) != -1) {
                                    mixSlotTrackPanel.setCurrentSelectSlotValue(nLETrackSlot);
                                    mixSlotTrackPanel.getGroupActionListener().LIZLLL(nLETrackSlot, false);
                                    break;
                                }
                                break;
                        }
                    }
                }
                mixSlotTrackPanel.setSelectTrackStyle(style);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2;
        StickerContainer container;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        InterfaceC733950Sju interfaceC733950SjuXw02;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV22;
        C733600SjL c733600SjL = (C733600SjL) aLambdaS291S0300000_17.l0;
        Pair<Integer, Integer> pair = (Pair) aLambdaS291S0300000_17.l1;
        if (C0S4R.LIZ() && c733600SjL != null && (textTemplateStickerRenderV22 = c733600SjL.L0) != null) {
            C734710Sl8 c734710Sl8 = c733600SjL.g;
            if (c734710Sl8 != null) {
                int iLIZJ = c734710Sl8.LIZJ();
                C734710Sl8 c734710Sl82 = c733600SjL.g;
                if (c734710Sl82 != null) {
                    textTemplateStickerRenderV22.LJJIIJ(iLIZJ, c734710Sl82.LIZ(), pair, true, false);
                } else {
                    throw new IllegalStateException("sticker.coordinateTransformer?.getContainerHeight() is null");
                }
            } else {
                throw new IllegalStateException("sticker.coordinateTransformer?.getContainerWidth() is null");
            }
        }
        C733600SjL c733600SjL2 = (C733600SjL) aLambdaS291S0300000_17.l0;
        InfiniEditTextTemplateLogicComponent infiniEditTextTemplateLogicComponent = (InfiniEditTextTemplateLogicComponent) aLambdaS291S0300000_17.l2;
        Pair<Integer, Integer> pair2 = (Pair) aLambdaS291S0300000_17.l1;
        if (!C0S4R.LIZ() && c733600SjL2 != null && (textTemplateStickerRenderV2 = c733600SjL2.L0) != null) {
            C736350Snm c736350Snm = C736350Snm.LIZ;
            InterfaceC732660Shp editStickerServiceApi = infiniEditTextTemplateLogicComponent.s0().hf0().getEditStickerServiceApi();
            StickerContainer container2 = null;
            if (editStickerServiceApi != null && (interfaceC733950SjuXw02 = editStickerServiceApi.Xw0()) != null) {
                container = interfaceC733950SjuXw02.getContainer();
            } else {
                container = null;
            }
            c736350Snm.getClass();
            int iLJ = C736350Snm.LJ(container);
            InterfaceC732660Shp editStickerServiceApi2 = infiniEditTextTemplateLogicComponent.s0().hf0().getEditStickerServiceApi();
            if (editStickerServiceApi2 != null && (interfaceC733950SjuXw0 = editStickerServiceApi2.Xw0()) != null) {
                container2 = interfaceC733950SjuXw0.getContainer();
            }
            textTemplateStickerRenderV2.LJJIIJ(iLJ, C736350Snm.LIZJ(container2), pair2, true, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2;
        StickerContainer container;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        InterfaceC733950Sju interfaceC733950SjuXw02;
        C734710Sl8 c734710Sl8;
        C733600SjL c733600SjL = (C733600SjL) aLambdaS291S0300000_17.l0;
        Pair<Integer, Integer> pair = (Pair) aLambdaS291S0300000_17.l1;
        if (C0S4R.LIZ() && (c734710Sl8 = c733600SjL.g) != null && c734710Sl8.LIZJ() > 0 && c734710Sl8.LIZ() > 0) {
            c733600SjL.L0.LJJIIJ(c734710Sl8.LIZJ(), c734710Sl8.LIZ(), pair, true, false);
        }
        C733600SjL c733600SjL2 = (C733600SjL) aLambdaS291S0300000_17.l0;
        InfiniEditTextTemplateLogicComponent infiniEditTextTemplateLogicComponent = (InfiniEditTextTemplateLogicComponent) aLambdaS291S0300000_17.l2;
        Pair<Integer, Integer> pair2 = (Pair) aLambdaS291S0300000_17.l1;
        if (!C0S4R.LIZ() && c733600SjL2 != null && (textTemplateStickerRenderV2 = c733600SjL2.L0) != null) {
            C736350Snm c736350Snm = C736350Snm.LIZ;
            InterfaceC732660Shp editStickerServiceApi = infiniEditTextTemplateLogicComponent.s0().hf0().getEditStickerServiceApi();
            StickerContainer container2 = null;
            if (editStickerServiceApi != null && (interfaceC733950SjuXw02 = editStickerServiceApi.Xw0()) != null) {
                container = interfaceC733950SjuXw02.getContainer();
            } else {
                container = null;
            }
            c736350Snm.getClass();
            int iLJ = C736350Snm.LJ(container);
            InterfaceC732660Shp editStickerServiceApi2 = infiniEditTextTemplateLogicComponent.s0().hf0().getEditStickerServiceApi();
            if (editStickerServiceApi2 != null && (interfaceC733950SjuXw0 = editStickerServiceApi2.Xw0()) != null) {
                container2 = interfaceC733950SjuXw0.getContainer();
            }
            textTemplateStickerRenderV2.LJJIIJ(iLJ, C736350Snm.LIZJ(container2), pair2, true, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        StickerContainer stickerContainer = (StickerContainer) aLambdaS291S0300000_17.l1;
        if (stickerContainer != null) {
            stickerContainer.addView(((StickerContainerServiceImpl) aLambdaS291S0300000_17.l2).LJIIIZ);
            if (((C736370Sno) aLambdaS291S0300000_17.l0).LJIIZILJ) {
                ((StickerContainer) aLambdaS291S0300000_17.l1).addView(((StickerContainerServiceImpl) aLambdaS291S0300000_17.l2).LJIIJ);
            }
        } else {
            StickerContainerServiceImpl stickerContainerServiceImpl = (StickerContainerServiceImpl) aLambdaS291S0300000_17.l2;
            stickerContainerServiceImpl.LIZ.addView(stickerContainerServiceImpl.LJIIIZ);
            if (((C736370Sno) aLambdaS291S0300000_17.l0).LJIIZILJ) {
                StickerContainerServiceImpl stickerContainerServiceImpl2 = (StickerContainerServiceImpl) aLambdaS291S0300000_17.l2;
                stickerContainerServiceImpl2.LIZ.addView(stickerContainerServiceImpl2.LJIIJ);
            }
        }
        StickerContainerServiceImpl stickerContainerServiceImpl3 = (StickerContainerServiceImpl) aLambdaS291S0300000_17.l2;
        if (stickerContainerServiceImpl3.LJIILLIIL) {
            C735650Sme c735650Sme = stickerContainerServiceImpl3.LJIIJ;
            c735650Sme.setId(R.id.y3d);
            SceneContextHookUtil.setViewInvokePoint(c735650Sme, "com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl$init$1.invoke()");
            C735840Smx c735840Smx = ((StickerContainerServiceImpl) aLambdaS291S0300000_17.l2).LJIIIZ;
            c735840Smx.setId(R.id.y3b);
            SceneContextHookUtil.setViewInvokePoint(c735840Smx, "com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl$init$1.invoke()");
        } else {
            C735650Sme c735650Sme2 = stickerContainerServiceImpl3.LJIIJ;
            c735650Sme2.setId(R.id.y3c);
            SceneContextHookUtil.setViewInvokePoint(c735650Sme2, "com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl$init$1.invoke()");
            C735840Smx c735840Smx2 = ((StickerContainerServiceImpl) aLambdaS291S0300000_17.l2).LJIIIZ;
            c735840Smx2.setId(R.id.y3a);
            SceneContextHookUtil.setViewInvokePoint(c735840Smx2, "com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl$init$1.invoke()");
        }
        ((StickerContainerServiceImpl) aLambdaS291S0300000_17.l2).LJJLIIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        String str = ((TrackPanel) aLambdaS291S0300000_17.l2).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectSlot ");
        sb.append((NLETrackSlot) aLambdaS291S0300000_17.l0);
        C721270SAw.LIZIZ(str, StringBuilderCache.release(sb));
        ((TrackPanel) aLambdaS291S0300000_17.l2).setCurrentSelectSlotValue((NLETrackSlot) aLambdaS291S0300000_17.l0);
        NLEModel nleModel = ((TrackPanel) aLambdaS291S0300000_17.l2).getNleModel();
        if (nleModel != null) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) aLambdaS291S0300000_17.l0;
            TrackPanel trackPanel = (TrackPanel) aLambdaS291S0300000_17.l2;
            TrackStyle style = (TrackStyle) aLambdaS291S0300000_17.l1;
            NLETrack nLETrackLJJLIIIJJI = nleModel.LJJLIIIJJI(nLETrackSlot);
            if (nLETrackLJJLIIIJJI != null || (nLETrackLJJLIIIJJI = C709920RmF.LIZ(nleModel, nLETrackSlot)) != null) {
                int i = C712190Rpu.LIZ[C722920SHf.LJIILJJIL(nLETrackLJJLIIIJJI).ordinal()];
                if (i != 1 && i != 2 && i != 3 && i != 4) {
                    if (i == 5) {
                        if (nLETrackLJJLIIIJJI.LJJLIIIJ() && !C721520SBv.LJIILJJIL(nLETrackSlot)) {
                            VideoTrackHolder videoTrackHolder = trackPanel.getVideoTrackHolder();
                            if (videoTrackHolder != null) {
                                int iLJJLIIIJLJLI = nLETrackLJJLIIIJJI.LJJLIIIJLJLI(nLETrackSlot);
                                Intrinsics.checkNotNullParameter(style, "style");
                                videoTrackHolder.b.LJFF(iLJJLIIIJLJLI, style);
                            }
                            trackPanel.getMultiTrackLayoutListener().b(nLETrackSlot, false);
                        } else {
                            TrackGroup.LJIIJ((TrackGroup) trackPanel.LJI(R.id.zb__res_0x7f0aa571), nLETrackSlot, null, 6);
                        }
                    }
                } else {
                    TrackGroup.LJIIJ((TrackGroup) trackPanel.LJI(R.id.zb__res_0x7f0aa571), nLETrackSlot, style, 2);
                    trackPanel.getGroupActionListener().LIZLLL(nLETrackSlot, false);
                }
                trackPanel.setSelectTrackStyle(style);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        InterfaceC714950RuM interfaceC714950RuM = (InterfaceC714950RuM) aLambdaS291S0300000_17.l1;
        Intrinsics.checkNotNull(interfaceC714950RuM, "null cannot be cast to non-null type dmt.av.video.VEPreviewParams");
        VEPreviewParams vEPreviewParams = (VEPreviewParams) interfaceC714950RuM;
        android.util.Pair<Integer, Integer> playInOutTime = vEPreviewParams.getRecordData().curMultiEditVideoRecordData.getPlayInOutTime();
        Integer num = (Integer) playInOutTime.first;
        Integer num2 = (Integer) playInOutTime.second;
        MultiEditVideoRecordData curMultiEditVideoRecordData = vEPreviewParams.getRecordData().curMultiEditVideoRecordData;
        Intrinsics.checkNotNullExpressionValue(curMultiEditVideoRecordData, "curMultiEditVideoRecordData");
        VERecordData vERecordDataLIZJ = C0S71.LIZJ(curMultiEditVideoRecordData);
        vERecordDataLIZJ.setTimeRange(num.intValue() * 1000, num2.intValue() * 1000);
        List<MultiEditVideoSegmentRecordData> segmentDataList = vEPreviewParams.getRecordData().curMultiEditVideoRecordData.segmentDataList;
        Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(segmentDataList, 10));
        int i = 0;
        for (Object obj : segmentDataList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(TuplesKt.to(Integer.valueOf(i), Boolean.valueOf(((MultiEditVideoSegmentRecordData) obj).enable)));
            i = i2;
        }
        Map map = MapsKt__MapsKt.toMap(arrayList);
        ((VEVideoEditorMultiEditImpl) aLambdaS291S0300000_17.l2).getClass();
        if (!vEPreviewParams.isFromDraft() ? !(vEPreviewParams.isVideoRecordToEditFrameOptimized() || ((vEPreviewParams.getClipSupportCut() && vEPreviewParams.isFromCut()) || !(!vEPreviewParams.getRecordData().isUseMultiEdit))) : !(vEPreviewParams.getRecordData() != null && vEPreviewParams.getRecordData().isSupportMultiEdit && vEPreviewParams.getRecordData().curMultiEditVideoRecordData != null)) {
            C717390RyI.LIZ(vERecordDataLIZJ, (NLEEditor) aLambdaS291S0300000_17.l0);
        } else {
            C717390RyI.LIZIZ(vEPreviewParams, vERecordDataLIZJ, map, (NLEEditor) aLambdaS291S0300000_17.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$42(kotlin.jvm.internal.ALambdaS291S0300000_17 r4) {
        /*
            java.lang.Object r1 = r4.l1
            X.0RuM r1 = (X.InterfaceC714950RuM) r1
            java.lang.String r0 = "null cannot be cast to non-null type dmt.av.video.VEPreviewParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            dmt.av.video.VEPreviewParams r1 = (dmt.av.video.VEPreviewParams) r1
            java.lang.String r3 = r1.nleDraftPath
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L7a
            com.bytedance.ies.cutsame.util.FileUtils r1 = com.bytedance.ies.cutsame.util.FileUtils.LIZ
            java.lang.Object r0 = r4.l2
            dmt.av.video.editorfactory.VEVideoEditorNLEModelImpl r0 = (dmt.av.video.editorfactory.VEVideoEditorNLEModelImpl) r0
            android.content.Context r0 = r0.LJII
            r1.getClass()
            boolean r0 = com.bytedance.ies.cutsame.util.FileUtils.LJFF(r0, r3)
            if (r0 == 0) goto L7a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.String r1 = com.bytedance.ies.cutsame.util.FileUtils.LJIIIIZZ(r3)
            java.lang.Object r0 = r4.l0
            com.bytedance.ies.nle.editor_jni.NLEEditor r0 = (com.bytedance.ies.nle.editor_jni.NLEEditor) r0
            r0.LJIILIIL(r1)
            java.lang.Object r1 = r4.l2
            dmt.av.video.editorfactory.VEVideoEditorNLEModelImpl r1 = (dmt.av.video.editorfactory.VEVideoEditorNLEModelImpl) r1
            java.lang.Object r0 = r4.l0
            com.bytedance.ies.nle.editor_jni.NLEEditor r0 = (com.bytedance.ies.nle.editor_jni.NLEEditor) r0
            com.bytedance.ies.nle.editor_jni.NLEModel r4 = r0.LJIIIZ()
            java.lang.String r0 = "getModel(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r1.getClass()
            java.util.ArrayList r1 = r4.LJJLIIIJL()
            java.lang.String r0 = "getTracks(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r3 = r1.iterator()
        L53:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r2 = r3.next()
            com.bytedance.ies.nle.editor_jni.NLETrack r2 = (com.bytedance.ies.nle.editor_jni.NLETrack) r2
            com.bytedance.ies.nle.editor_jni.NLETrackType r1 = r2.LJJLJ()
            com.bytedance.ies.nle.editor_jni.NLETrackType r0 = com.bytedance.ies.nle.editor_jni.NLETrackType.AUDIO
            if (r1 != r0) goto L53
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r0 = X.C712030Rpe.LIZ(r2)
            if (r0 == 0) goto L76
            int r0 = r0.length()
            if (r0 != 0) goto L53
        L76:
            r4.LJJLIIIJLLLLLLLZ(r2)
            goto L53
        L7a:
            X.0SR4 r2 = X.C0SR4.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "invalid nleDraftPath: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "VENLEModelImpl"
            X.C1G59.LJIILJJIL(r2, r0, r1)
            goto L99
        L92:
            com.bytedance.ies.nleeditor.NLE r0 = com.bytedance.ies.nleeditor.NLE.LIZ
            X.0Ruo r0 = X.C715230Ruo.LIZ
            com.bytedance.ies.nleeditor.NLE.LJFF(r0)
        L99:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS291S0300000_17.invoke$42(kotlin.jvm.internal.ALambdaS291S0300000_17):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS291S0300000_17 aLambdaS291S0300000_17) throws Resources.NotFoundException {
        boolean z;
        String uploadId;
        TextView textView = ((EditAudioEffectScene) aLambdaS291S0300000_17.l2).x;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ViewPager viewPager = ((EditAudioEffectScene) aLambdaS291S0300000_17.l2).e;
        if (viewPager != null) {
            viewPager.setVisibility(0);
        }
        EditAudioEffectScene editAudioEffectScene = (EditAudioEffectScene) aLambdaS291S0300000_17.l2;
        DmtTextView dmtTextView = editAudioEffectScene.w;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        DmtStatusView dmtStatusView = editAudioEffectScene.v;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = editAudioEffectScene.v;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setVisibility(8);
        }
        EditAudioEffectScene editAudioEffectScene2 = (EditAudioEffectScene) aLambdaS291S0300000_17.l2;
        List<? extends Effect> list = (List) aLambdaS291S0300000_17.l0;
        editAudioEffectScene2.f12413m = list;
        editAudioEffectScene2.LLJJJIL(list);
        final EditAudioEffectScene editAudioEffectScene3 = (EditAudioEffectScene) aLambdaS291S0300000_17.l2;
        final List list2 = (List) aLambdaS291S0300000_17.l0;
        if (list2 != null) {
            View view = editAudioEffectScene3.o;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = editAudioEffectScene3.o;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0SJU
                    @Override // X.AbstractViewOnClickListenerC1395280mIt
                    public final void LIZ(View v) {
                        String uploadId2;
                        C0SJZ c0sjzLJJ;
                        List<? extends Effect> mutableList;
                        ArrayList arrayList;
                        C0SJZ c0sjzLJJ2;
                        Intrinsics.checkNotNullParameter(v, "v");
                        AudioEffectParam audioEffectParam = editAudioEffectScene3.LLJJL().veAudioEffectParam;
                        if (audioEffectParam != null && (uploadId2 = audioEffectParam.getUploadId()) != null) {
                            EditAudioEffectScene editAudioEffectScene4 = editAudioEffectScene3;
                            List<Effect> list3 = list2;
                            Context contextRequireSceneContext = editAudioEffectScene4.requireSceneContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                            if (NetworkUtils.isNetworkAvailable(contextRequireSceneContext)) {
                                PagerAdapter adapter = null;
                                String name = "";
                                if (editAudioEffectScene4.LLJLIL(uploadId2)) {
                                    List<? extends Effect> list4 = editAudioEffectScene4.n;
                                    if (list4 != null) {
                                        for (Effect effect : list4) {
                                            if (Intrinsics.areEqual(effect.getEffectId(), uploadId2)) {
                                                name = effect.getName();
                                            }
                                        }
                                    }
                                    List<? extends Effect> list5 = editAudioEffectScene4.n;
                                    if (list5 != null) {
                                        arrayList = new ArrayList();
                                        int i = 0;
                                        for (Object obj : list5) {
                                            int i2 = i + 1;
                                            if (i < 0) {
                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                            }
                                            if (!Intrinsics.areEqual(((Effect) obj).getEffectId(), uploadId2)) {
                                                arrayList.add(obj);
                                            }
                                            i = i2;
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    editAudioEffectScene4.n = arrayList;
                                    editAudioEffectScene4.LLJLLL(uploadId2);
                                    ViewPager viewPager2 = editAudioEffectScene4.e;
                                    if (viewPager2 != null) {
                                        adapter = viewPager2.getAdapter();
                                    }
                                    C723420SJd c723420SJd = (C723420SJd) adapter;
                                    if (c723420SJd != null && (c0sjzLJJ2 = c723420SJd.LJJ()) != null) {
                                        c0sjzLJJ2.LIZIZ(editAudioEffectScene4.n);
                                        c0sjzLJJ2.LIZJ();
                                    }
                                    VcCategoryPageMobHelper.LIZIZ(uploadId2, name, editAudioEffectScene4.r, editAudioEffectScene4.s);
                                    Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
                                    AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
                                    IModFavoriteList iModFavoriteList = new IModFavoriteList() { // from class: X.0SJz
                                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
                                        public final void onFail(ExceptionResult exceptionResult) {
                                        }

                                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                        public final /* bridge */ /* synthetic */ void onSuccess(List<String> list6) {
                                        }
                                    };
                                    audioEffectManagerLIZ.getClass();
                                    AudioEffectManager.LJ(uploadId2, false, iModFavoriteList);
                                    return;
                                }
                                for (Effect effect2 : list3) {
                                    if (Intrinsics.areEqual(effect2.getEffectId(), uploadId2)) {
                                        name = effect2.getName();
                                        List<? extends Effect> list6 = editAudioEffectScene4.n;
                                        if (list6 != null) {
                                            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list6);
                                            if (mutableList != null) {
                                                mutableList.add(0, effect2);
                                            }
                                        } else {
                                            mutableList = null;
                                        }
                                        editAudioEffectScene4.n = mutableList;
                                    }
                                }
                                editAudioEffectScene4.LLJLLL(uploadId2);
                                ViewPager viewPager3 = editAudioEffectScene4.e;
                                if (viewPager3 != null) {
                                    adapter = viewPager3.getAdapter();
                                }
                                C723420SJd c723420SJd2 = (C723420SJd) adapter;
                                if (c723420SJd2 != null && (c0sjzLJJ = c723420SJd2.LJJ()) != null) {
                                    c0sjzLJJ.LIZIZ(editAudioEffectScene4.n);
                                    c0sjzLJJ.LIZJ();
                                }
                                VcCategoryPageMobHelper.LIZ(uploadId2, name, editAudioEffectScene4.r, editAudioEffectScene4.s);
                                Lazy<AudioEffectManager> lazy2 = AudioEffectManager.LIZ;
                                AudioEffectManager audioEffectManagerLIZ2 = C0SK6.LIZ();
                                IModFavoriteList iModFavoriteList2 = new IModFavoriteList() { // from class: X.0SJz
                                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
                                    public final void onFail(ExceptionResult exceptionResult) {
                                    }

                                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                    public final /* bridge */ /* synthetic */ void onSuccess(List<String> list62) {
                                    }
                                };
                                audioEffectManagerLIZ2.getClass();
                                AudioEffectManager.LJ(uploadId2, true, iModFavoriteList2);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(LivePhotoEditExperiments.DEFAULT, 2);
                    }
                });
            }
            final EditAudioEffectScene editAudioEffectScene4 = (EditAudioEffectScene) aLambdaS291S0300000_17.l2;
            final List<EffectCategoryResponse> list3 = (List) aLambdaS291S0300000_17.l1;
            if (list3 != null) {
                final List list4 = (List) aLambdaS291S0300000_17.l0;
                if (list4 != null) {
                    ViewPager viewPager2 = editAudioEffectScene4.e;
                    if (viewPager2 != null && viewPager2.getAdapter() != null) {
                        z = true;
                    } else {
                        z = false;
                        ViewPager viewPager3 = editAudioEffectScene4.e;
                        if (viewPager3 != null) {
                            Activity activityRequireActivity = editAudioEffectScene4.requireActivity();
                            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                            viewPager3.setAdapter(new C723420SJd((AppCompatActivity) activityRequireActivity, list3, new ALambdaS901S0100000_17(editAudioEffectScene4, 135), new ALambdaS848S0100000_17(editAudioEffectScene4, 178), editAudioEffectScene4.l, editAudioEffectScene4.LLJJL(), editAudioEffectScene4.LLJJL().veAudioEffectParam));
                        }
                        ViewPager viewPager4 = editAudioEffectScene4.e;
                        if (viewPager4 != null) {
                            viewPager4.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(editAudioEffectScene4.f));
                        }
                        TabLayout tabLayout = editAudioEffectScene4.f;
                        if (tabLayout != null) {
                            TabLayout.Tab tabNewTab = tabLayout.newTab();
                            Intrinsics.checkNotNullExpressionValue(tabNewTab, "newTab(...)");
                            tabNewTab.setContentDescription("收藏");
                            tabNewTab.setText("收藏");
                            tabLayout.addTab(tabNewTab);
                            for (EffectCategoryResponse effectCategoryResponse : list3) {
                                TabLayout.Tab tabNewTab2 = tabLayout.newTab();
                                Intrinsics.checkNotNullExpressionValue(tabNewTab2, "newTab(...)");
                                tabNewTab2.setContentDescription(effectCategoryResponse.getName());
                                tabNewTab2.setText(effectCategoryResponse.getName());
                                tabLayout.addTab(tabNewTab2);
                            }
                        }
                        TabLayout tabLayout2 = editAudioEffectScene4.f;
                        if (tabLayout2 != null) {
                            tabLayout2.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectScene$updateCatagoryView$3
                                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                                public final void onTabReselected(TabLayout.Tab tab) {
                                }

                                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                                public final void onTabUnselected(TabLayout.Tab tab) {
                                }

                                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                                public final void onTabSelected(final TabLayout.Tab tab) throws Resources.NotFoundException {
                                    PagerAdapter adapter;
                                    PagerAdapter adapter2;
                                    final C0SJZ c0sjzLJJ;
                                    C0SJZ c0sjz;
                                    C723400SJb c723400SJb;
                                    ViewPager viewPager5 = editAudioEffectScene4.e;
                                    Integer numValueOf = null;
                                    if (viewPager5 != null) {
                                        adapter = viewPager5.getAdapter();
                                    } else {
                                        adapter = null;
                                    }
                                    C723420SJd c723420SJd = (C723420SJd) adapter;
                                    if (c723420SJd != null && (c0sjz = c723420SJd.j) != null && (c723400SJb = c0sjz.k) != null) {
                                        c723400SJb.LLLLLIL();
                                    }
                                    VEApiComponentProxy.a.Jb();
                                    if (tab != null) {
                                        int position = tab.getPosition();
                                        EditAudioEffectScene editAudioEffectScene5 = editAudioEffectScene4;
                                        List<EffectCategoryResponse> list5 = list3;
                                        if (position == 0) {
                                            editAudioEffectScene5.s = "收藏";
                                        } else {
                                            int i = position - 1;
                                            if (i < list5.size()) {
                                                editAudioEffectScene5.s = list5.get(i).getName();
                                            }
                                        }
                                        if (editAudioEffectScene5.f12414t) {
                                            ViewPager viewPager6 = editAudioEffectScene5.e;
                                            if (viewPager6 != null && position == viewPager6.getCurrentItem()) {
                                                editAudioEffectScene5.r = "slide";
                                            } else {
                                                editAudioEffectScene5.r = "click_tab";
                                            }
                                        }
                                        ViewPager viewPager7 = editAudioEffectScene5.e;
                                        if (viewPager7 != null) {
                                            viewPager7.setCurrentItem(position);
                                        }
                                    }
                                    if (editAudioEffectScene4.f12414t) {
                                        Object systemService = C765500Tth.LIZIZ().getSystemService("vibrator");
                                        if (systemService != null) {
                                            ((Vibrator) systemService).vibrate(20L);
                                        }
                                        EditAudioEffectScene editAudioEffectScene6 = editAudioEffectScene4;
                                        VcCategoryPageMobHelper.LIZJ(0, editAudioEffectScene6.r, editAudioEffectScene6.s);
                                    }
                                    editAudioEffectScene4.f12414t = true;
                                    if (tab != null && tab.getPosition() == 0) {
                                        ViewPager viewPager8 = editAudioEffectScene4.e;
                                        if (viewPager8 != null) {
                                            adapter2 = viewPager8.getAdapter();
                                        } else {
                                            adapter2 = null;
                                        }
                                        C723420SJd c723420SJd2 = (C723420SJd) adapter2;
                                        final EditAudioEffectScene editAudioEffectScene7 = editAudioEffectScene4;
                                        final List<Effect> list6 = list4;
                                        if (c723420SJd2 != null) {
                                            c0sjzLJJ = c723420SJd2.LJJ();
                                        } else {
                                            c0sjzLJJ = null;
                                        }
                                        List<? extends Effect> list7 = editAudioEffectScene7.n;
                                        if (list7 != null) {
                                            if (c0sjzLJJ != null) {
                                                c0sjzLJJ.LIZIZ(list7);
                                            }
                                        } else {
                                            Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
                                            AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
                                            C0SKA c0ska = new C0SKA() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectScene$updateCatagoryView$3$onTabSelected$3$1
                                                @Override // X.C0SKA
                                                public final void onFail(String msg) {
                                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                                    editAudioEffectScene7.n = CollectionsKt__CollectionsKt.emptyList();
                                                }

                                                @Override // X.C0SKA
                                                public final void onSuccess(List<? extends Effect> favoriteList) {
                                                    Intrinsics.checkNotNullParameter(favoriteList, "favoriteList");
                                                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS52S0500000_17(editAudioEffectScene7, (EditAudioEffectScene) favoriteList, (List<? extends Effect>) list6, (List<? extends Effect>) c0sjzLJJ, (C0SJZ) tab, (TabLayout.Tab) 0));
                                                }
                                            };
                                            audioEffectManagerLIZ.getClass();
                                            AudioEffectManager.LIZIZ(c0ska);
                                        }
                                    }
                                    EditAudioEffectScene editAudioEffectScene8 = editAudioEffectScene4;
                                    if (tab != null) {
                                        numValueOf = Integer.valueOf(tab.getPosition());
                                    }
                                    editAudioEffectScene8.getClass();
                                    if (numValueOf != null) {
                                        C1395270mIs.LIZJ(0L, new ALambdaS542S0200000_17(editAudioEffectScene8, numValueOf, 19));
                                    }
                                }
                            });
                        }
                        StyleImageView styleImageView = editAudioEffectScene4.g;
                        if (styleImageView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0SJl
                                {
                                    super(0, 3);
                                }

                                @Override // X.AbstractViewOnClickListenerC1395280mIt
                                public final void LIZ(View v) {
                                    Intrinsics.checkNotNullParameter(v, "v");
                                    editAudioEffectScene4.getClass();
                                    Object systemService = C765500Tth.LIZIZ().getSystemService("vibrator");
                                    if (systemService != null) {
                                        ((Vibrator) systemService).vibrate(20L);
                                    }
                                    editAudioEffectScene4.LLJJJ();
                                }
                            });
                        }
                    }
                    if (editAudioEffectScene4.LLJJL().veAudioEffectParam != null) {
                        AudioEffectParam audioEffectParam = editAudioEffectScene4.LLJJL().veAudioEffectParam;
                        if (audioEffectParam != null) {
                            uploadId = audioEffectParam.getUploadId();
                        } else {
                            uploadId = null;
                        }
                        if (editAudioEffectScene4.LLJJIJIL(uploadId, list4)) {
                            VEApiComponentProxy.a.LLZLLLL();
                            editAudioEffectScene4.LLJJJ();
                        } else {
                            editAudioEffectScene4.LLJLLIL(uploadId, false, z, list3);
                        }
                    } else {
                        String string = editAudioEffectScene4.E.getString("last_use_effect_id", "");
                        Intrinsics.checkNotNull(string);
                        if (string.length() == 0) {
                            editAudioEffectScene4.LLJLLIL(string, true, z, list3);
                        } else {
                            editAudioEffectScene4.LLJLLIL(string, false, z, list3);
                        }
                    }
                    return Unit.INSTANCE;
                }
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        ArrayList<String> arrayList;
        String str;
        int iSwigValue;
        NLEModel nLEModelLJIIIZ = ((NLEEditor) aLambdaS291S0300000_17.l1).LJIIIZ();
        if (nLEModelLJIIIZ != null) {
            InterfaceC714950RuM interfaceC714950RuM = (InterfaceC714950RuM) aLambdaS291S0300000_17.l0;
            Intrinsics.checkNotNull(interfaceC714950RuM, "null cannot be cast to non-null type dmt.av.video.VEPreviewParams");
            MvCreateVideoData mvCreateVideoData = ((VEPreviewParams) interfaceC714950RuM).getMvCreateVideoData();
            if (mvCreateVideoData != null) {
                ((VEVideoEditorMusicEffectImpl) aLambdaS291S0300000_17.l2).getClass();
                ArrayList<String> selectMediaList = mvCreateVideoData.selectMediaList;
                Intrinsics.checkNotNullExpressionValue(selectMediaList, "selectMediaList");
                if (!selectMediaList.isEmpty()) {
                    arrayList = mvCreateVideoData.selectMediaList;
                    Intrinsics.checkNotNull(arrayList);
                } else {
                    ArrayList<MvSourceItemInfo> sourceItemList = mvCreateVideoData.sourceItemList;
                    Intrinsics.checkNotNullExpressionValue(sourceItemList, "sourceItemList");
                    arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceItemList, 10));
                    Iterator<MvSourceItemInfo> it = sourceItemList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getSource());
                    }
                }
                int i = 0;
                if (arrayList != null && !arrayList.isEmpty() && (str = mvCreateVideoData.mvResUnzipPath) != null && str.length() != 0) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator<String> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                        arrayList2.add("img");
                    }
                    List<VESize> listLIZ = C708630RkA.LIZ(mvCreateVideoData);
                    NLETrackMV nLETrackMV = new NLETrackMV();
                    nLETrackMV.LJLIL(true);
                    NLEResourceNode nLEResourceNode = new NLEResourceNode();
                    nLEResourceNode.LJIILJJIL(mvCreateVideoData.mvResUnzipPath);
                    nLETrackMV.LJLLLL(nLEResourceNode);
                    if (mvCreateVideoData.resRatio == 1) {
                        iSwigValue = NLESegmentMVResolution.RES_1080P.swigValue();
                    } else {
                        iSwigValue = NLESegmentMVResolution.RES_720P.swigValue();
                    }
                    nLETrackMV.LJLLLLLL(iSwigValue);
                    Iterator<String> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        String next = it3.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        NLETrackSlot nLETrackSlot = new NLETrackSlot();
                        NLESegmentMV nLESegmentMV = new NLESegmentMV();
                        NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
                        nLEResourceNode2.LJIILJJIL(next);
                        nLESegmentMV.LJI(nLEResourceNode2);
                        if (i < arrayList2.size()) {
                            nLESegmentMV.LJII((String) arrayList2.get(i));
                        }
                        if (i < ((ArrayList) listLIZ).size()) {
                            nLESegmentMV.LJFF(((VESize) r2.get(i)).height);
                            nLESegmentMV.LJIIIIZZ(((VESize) r2.get(i)).width);
                        }
                        nLETrackSlot.LJLIIL(nLESegmentMV);
                        nLETrackMV.LJJJJ(nLETrackSlot);
                        i = i2;
                    }
                    nLEModelLJIIIZ.LJJJI(nLETrackMV);
                    MusicBgmParams musicBgmParams = new MusicBgmParams();
                    musicBgmParams.LJIIZILJ = MusicBgmParams.MVType.MV_MUSIC;
                    musicBgmParams.LIZIZ = "";
                    musicBgmParams.LJII = 1.0f;
                    new MusicBgmOperation(musicBgmParams).LIZJ((NLEEditor) aLambdaS291S0300000_17.l1);
                    C535750Kt0.LIZ = System.currentTimeMillis();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        NLETrack nLETrack;
        long jLongValue;
        if (((NLEEditor) aLambdaS291S0300000_17.l0).LJIIIZ() != null) {
            C717020Rxh c717020RxhLJJIL = ((VEVideoEditorStickPointImpl) aLambdaS291S0300000_17.l2).LJJIL((InterfaceC714950RuM) aLambdaS291S0300000_17.l1, (NLEEditor) aLambdaS291S0300000_17.l0);
            InterfaceC714950RuM interfaceC714950RuM = (InterfaceC714950RuM) aLambdaS291S0300000_17.l1;
            if ((interfaceC714950RuM instanceof VEPreviewParams) && ((VEPreviewParams) interfaceC714950RuM).isVideoImageMixFastImport()) {
                String[] videoPaths = ((VEPreviewParams) ((InterfaceC714950RuM) aLambdaS291S0300000_17.l1)).getVideoPaths();
                Intrinsics.checkNotNullExpressionValue(videoPaths, "<get-videoPaths>(...)");
                int[] vTrimIn = ((VEPreviewParams) ((InterfaceC714950RuM) aLambdaS291S0300000_17.l1)).getVTrimIn();
                Intrinsics.checkNotNullExpressionValue(vTrimIn, "<get-vTrimIn>(...)");
                int[] vTrimOut = ((VEPreviewParams) ((InterfaceC714950RuM) aLambdaS291S0300000_17.l1)).getVTrimOut();
                Intrinsics.checkNotNullExpressionValue(vTrimOut, "<get-vTrimOut>(...)");
                if (videoPaths.length == vTrimIn.length && videoPaths.length == vTrimOut.length && !C676810QZw.LIZ(c717020RxhLJJIL.LIZ)) {
                    ((VEVideoEditorStickPointImpl) aLambdaS291S0300000_17.l2).getClass();
                    if (!C676810QZw.LIZ(c717020RxhLJJIL.LIZ)) {
                        Iterator<C717040Rxj> it = c717020RxhLJJIL.LIZ.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C717040Rxj next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            if (!C429380Glp.LIZIZ(C429380Glp.LIZ, next.LJIIL)) {
                                int i = VEClipAlgorithmParam.BINGO_EFFECT_ZOOMIN;
                                Iterator<C717040Rxj> it2 = c717020RxhLJJIL.LIZ.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (true) {
                                    nLETrack = null;
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    C717040Rxj next2 = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                    C717040Rxj c717040Rxj = next2;
                                    if (C429380Glp.LIZIZ(C429380Glp.LIZ, c717040Rxj.LJIIL)) {
                                        ((VEVideoEditorStickPointImpl) aLambdaS291S0300000_17.l2).getClass();
                                        VEImageTransformFilterParam vEImageTransformFilterParam = new VEImageTransformFilterParam();
                                        if (i == VEClipAlgorithmParam.BINGO_EFFECT_ZOOMIN) {
                                            vEImageTransformFilterParam.beginScale = 1.0f;
                                            vEImageTransformFilterParam.endScale = 1.1f;
                                        } else if (i == VEClipAlgorithmParam.BINGO_EFFECT_ZOOMOUT) {
                                            vEImageTransformFilterParam.beginScale = 1.1f;
                                            vEImageTransformFilterParam.endScale = 1.0f;
                                        }
                                        C716960Rxb c716960Rxb = new C716960Rxb();
                                        c716960Rxb.LIZJ = vEImageTransformFilterParam.beginScale;
                                        c716960Rxb.LIZLLL = vEImageTransformFilterParam.endScale;
                                        long j = c717040Rxj.LIZLLL;
                                        c716960Rxb.LIZ = j;
                                        Long l = c717040Rxj.LJIIJJI;
                                        if (l != null) {
                                            jLongValue = l.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        c716960Rxb.LIZIZ = j + jLongValue;
                                        c717040Rxj.LJIILJJIL = c716960Rxb;
                                    } else {
                                        int i2 = VEClipAlgorithmParam.BINGO_EFFECT_ZOOMOUT;
                                        if (i == i2) {
                                            i = VEClipAlgorithmParam.BINGO_EFFECT_ZOOMIN;
                                        } else {
                                            i = i2;
                                        }
                                    }
                                }
                                ArrayList<NLETrack> arrayListLJJLIIIJL = ((NLEEditor) aLambdaS291S0300000_17.l0).LJIIIZ().LJJLIIIJL();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                                Iterator<NLETrack> it3 = arrayListLJJLIIIJL.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    NLETrack next3 = it3.next();
                                    if (next3.LJJLIIIJ()) {
                                        nLETrack = next3;
                                        break;
                                    }
                                }
                                NLETrack nLETrack2 = nLETrack;
                                if (nLETrack2 != null) {
                                    new C716950Rxa(c717020RxhLJJIL).LJII(nLETrack2);
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        String str;
        float f;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        C734710Sl8 c734710Sl8LJJIIZI;
        TextStickerRestoreComponent textStickerRestoreComponent = (TextStickerRestoreComponent) aLambdaS291S0300000_17.l2;
        StickerItemModel stickerItemModel = (StickerItemModel) aLambdaS291S0300000_17.l0;
        Pair pair = (Pair) aLambdaS291S0300000_17.l1;
        textStickerRestoreComponent.getClass();
        float fFloatValue = ((Number) pair.getSecond()).floatValue();
        if (fFloatValue >= 0.0f) {
            Pair<Integer, Integer> pairU0 = textStickerRestoreComponent.u0();
            int iIntValue = pairU0.getFirst().intValue();
            int iIntValue2 = pairU0.getSecond().intValue();
            try {
                Gson gsonLIZ = C728670SbO.LIZ();
                if (stickerItemModel != null) {
                    str = stickerItemModel.extra;
                } else {
                    str = null;
                }
                Object objFromJson = gsonLIZ.fromJson(str, TextStickerData.class);
                if (objFromJson != null && stickerItemModel != null) {
                    float f2 = (((iIntValue / 2) + stickerItemModel.currentOffsetX) * 1.0f) / iIntValue;
                    if (C0S4R.LIZ()) {
                        EditStickerAdaptApi editStickerAdaptApiX0 = textStickerRestoreComponent.x0();
                        if (editStickerAdaptApiX0 != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiX0.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (c734710Sl8LJJIIZI = interfaceC733950SjuXw0.LJJIIZI()) != null) {
                            ((TextStickerData) objFromJson).setX(c734710Sl8LJJIIZI.LJIIJJI(f2));
                        }
                    } else {
                        ((TextStickerData) objFromJson).setX(C734770SlE.LIZ(f2, null));
                    }
                    float f3 = stickerItemModel.currentOffsetY;
                    if (f3 > 0.0f) {
                        float f4 = iIntValue2;
                        float f5 = 2;
                        f = (((((f4 * 1.0f) / f5) + ((fFloatValue * 1.0f) / f5)) + f3) * 1.0f) / f4;
                    } else if (f3 < 0.0f) {
                        float f6 = iIntValue2;
                        f = ((((f6 - fFloatValue) / 2) + f3) * 1.0f) / f6;
                    } else {
                        f = 0.5f;
                    }
                    ((TextStickerData) objFromJson).setY(C734770SlE.LIZLLL(f, null));
                }
                TextStickerData textStickerData = (TextStickerData) objFromJson;
                if (textStickerData != null) {
                    InterfaceC734300SkT interfaceC734300SkT = (InterfaceC734300SkT) textStickerRestoreComponent.d.getValue();
                    if (interfaceC734300SkT != null) {
                        interfaceC734300SkT.l70(textStickerData);
                    }
                    textStickerRestoreComponent.tE0(C734130SkC.LIZLLL(textStickerData), null, AFLambdaS373S0000000_17.get$arr$(74));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex8.res3.tex13", "afor6testi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[TextStickerRestoreComponent:restoreTextStickerFromDraft] ");
                sb.append(e.getMessage());
                C737430SpW.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        NLERefactoredComposerFilter next;
        boolean zLJFF = FilterExtKt.LJFF(((ADVEditorInfiniPackEditorWrapper) aLambdaS291S0300000_17.l2).LJJZ().r5());
        NLERefactoredComposerFilter nLERefactoredComposerFilter = null;
        if (zLJFF) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((ADVEditorInfiniPackEditorWrapper) aLambdaS291S0300000_17.l2).LJJZ().r5().getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ2 = ((NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ)).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getRefactoredComposerFilters(...)");
            Iterator<NLERefactoredComposerFilter> it = arrayListLJJLIIIJLLLLLLLZ2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    NLERefactoredComposerFilter nLERefactoredComposerFilter2 = next;
                    Intrinsics.checkNotNull(nLERefactoredComposerFilter2);
                    if (C712930Rr6.LIZ(nLERefactoredComposerFilter2) == FilterParamsNewType.COLOR) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLERefactoredComposerFilter nLERefactoredComposerFilter3 = next;
            if (nLERefactoredComposerFilter3 != null) {
                ((C0SHP) aLambdaS291S0300000_17.l0).LJ = nLERefactoredComposerFilter3;
            }
        }
        boolean z = !InfiniPackDataReviewerExtKt.LJJJJI(((ADVEditorInfiniPackEditorWrapper) aLambdaS291S0300000_17.l2).LJJZ().r5().getData());
        if (z) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = ((ADVEditorInfiniPackEditorWrapper) aLambdaS291S0300000_17.l2).LJJZ().r5().getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ3, "getSlots(...)");
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ4 = ((NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ3)).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ4, "getRefactoredComposerFilters(...)");
            Iterator<NLERefactoredComposerFilter> it2 = arrayListLJJLIIIJLLLLLLLZ4.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                NLERefactoredComposerFilter next2 = it2.next();
                NLERefactoredComposerFilter nLERefactoredComposerFilter4 = next2;
                Intrinsics.checkNotNull(nLERefactoredComposerFilter4);
                if (C712930Rr6.LIZ(nLERefactoredComposerFilter4) == FilterParamsNewType.ADJUSTMENT) {
                    nLERefactoredComposerFilter = next2;
                    break;
                }
            }
            NLERefactoredComposerFilter nLERefactoredComposerFilter5 = nLERefactoredComposerFilter;
            if (nLERefactoredComposerFilter5 != null) {
                ((C0SHP) aLambdaS291S0300000_17.l0).LJFF = nLERefactoredComposerFilter5;
            }
        }
        super/*com.ss.ugc.android.editor.core.api.impl.DefaultEditor*/.LJIILLIIL((List) aLambdaS291S0300000_17.l1, (C0SHP) aLambdaS291S0300000_17.l0, null);
        if (zLJFF) {
            ADVEditorInfiniPackEditorWrapper aDVEditorInfiniPackEditorWrapper = (ADVEditorInfiniPackEditorWrapper) aLambdaS291S0300000_17.l2;
            ((C0SMM) aDVEditorInfiniPackEditorWrapper.f13132t.getValue(aDVEditorInfiniPackEditorWrapper, ADVEditorInfiniPackEditorWrapper.u[5])).vY(((ADVEditorInfiniPackEditorWrapper) aLambdaS291S0300000_17.l2).LJJZ().r5(), "add_media", DataBindingBizType.TYPE_FILTER);
        }
        if (z) {
            ADVEditorInfiniPackEditorWrapper aDVEditorInfiniPackEditorWrapper2 = (ADVEditorInfiniPackEditorWrapper) aLambdaS291S0300000_17.l2;
            ((C0SMM) aDVEditorInfiniPackEditorWrapper2.f13132t.getValue(aDVEditorInfiniPackEditorWrapper2, ADVEditorInfiniPackEditorWrapper.u[5])).vY(((ADVEditorInfiniPackEditorWrapper) aLambdaS291S0300000_17.l2).LJJZ().r5(), "add_media", DataBindingBizType.TYPE_ADJUSTMENT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS291S0300000_17 aLambdaS291S0300000_17) {
        float f;
        Float fValueOf;
        Float fValueOf2;
        int i;
        FlashMobInfoStruct flashMobInfoStruct;
        final RecordFlashMobStickerScene recordFlashMobStickerScene = (RecordFlashMobStickerScene) aLambdaS291S0300000_17.l2;
        FlashMobInteractCommonStickerView flashMobInteractCommonStickerView = (FlashMobInteractCommonStickerView) aLambdaS291S0300000_17.l1;
        Animator.AnimatorListener animatorListener = (Animator.AnimatorListener) aLambdaS291S0300000_17.l0;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recordFlashMobStickerScene.LLJLLIL(), "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(recordFlashMobStickerScene.LLLII(), "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(flashMobInteractCommonStickerView, "scaleX", recordFlashMobStickerScene.f10958O.LIZ, recordFlashMobStickerScene.N.LIZ);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(flashMobInteractCommonStickerView, "scaleY", recordFlashMobStickerScene.f10958O.LIZIZ, recordFlashMobStickerScene.N.LIZIZ);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(flashMobInteractCommonStickerView, "alpha", 1.0f, 0.7f);
        float[] fArr = new float[2];
        float f2 = recordFlashMobStickerScene.N.LIZJ;
        if (f2 > 180.0f) {
            f = 360.0f;
        } else {
            f = recordFlashMobStickerScene.f10958O.LIZJ;
        }
        fArr[0] = f;
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(flashMobInteractCommonStickerView, "rotation", fArr);
        if (recordFlashMobStickerScene.LLLFF().getFlashMobView() != null) {
            if (recordFlashMobStickerScene.N.LIZLLL + (r15.getMeasuredWidth() * (1.0f - recordFlashMobStickerScene.N.LIZ) * 0.5f) < C698530RLk.LIZ(8.0f)) {
                recordFlashMobStickerScene.N.LIZLLL = C698530RLk.LIZ(8.0f) - ((r15.getMeasuredWidth() * (1.0f - recordFlashMobStickerScene.N.LIZ)) * 0.5f);
            }
            double radians = (float) Math.toRadians(recordFlashMobStickerScene.N.LIZJ);
            float measuredWidth = (r15.getMeasuredWidth() * recordFlashMobStickerScene.N.LIZ * Math.abs((float) Math.cos(radians))) + (r15.getMeasuredHeight() * recordFlashMobStickerScene.N.LIZIZ * Math.abs((float) Math.sin(radians)));
            if (recordFlashMobStickerScene.N.LIZLLL + measuredWidth > C706770RhA.LJIIIZ(r15.getContext()) - C698530RLk.LIZ(56.0f)) {
                recordFlashMobStickerScene.N.LIZLLL = (C706770RhA.LJIIIZ(r15.getContext()) - C698530RLk.LIZ(56.0f)) - measuredWidth;
            }
            if (recordFlashMobStickerScene.N.LJ < C698530RLk.LIZ(86.0f)) {
                recordFlashMobStickerScene.N.LJ = C698530RLk.LIZ(86.0f);
            }
            if (recordFlashMobStickerScene.N.LJ + (r15.getMeasuredHeight() * recordFlashMobStickerScene.N.LIZIZ) > C706770RhA.LJI(r15.getContext()) - C698530RLk.LIZ(201.0f)) {
                recordFlashMobStickerScene.N.LJ = (C706770RhA.LJI(r15.getContext()) - C698530RLk.LIZ(201.0f)) - (r15.getMeasuredHeight() * recordFlashMobStickerScene.N.LIZIZ);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Position x: ");
        FlashMobInteractCommonStickerView flashMobView = recordFlashMobStickerScene.LLLFF().getFlashMobView();
        String str = null;
        if (flashMobView != null) {
            fValueOf = Float.valueOf(flashMobView.getX());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        sb.append(" tx: ");
        FlashMobInteractCommonStickerView flashMobView2 = recordFlashMobStickerScene.LLLFF().getFlashMobView();
        if (flashMobView2 != null) {
            fValueOf2 = Float.valueOf(flashMobView2.getTranslationX());
        } else {
            fValueOf2 = null;
        }
        sb.append(fValueOf2);
        sb.append(" anim.x: ");
        sb.append(recordFlashMobStickerScene.f10958O.LIZLLL);
        sb.append(' ');
        StringBuilderCache.release(sb);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(flashMobInteractCommonStickerView, "x", recordFlashMobStickerScene.f10958O.LIZLLL, recordFlashMobStickerScene.N.LIZLLL);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(flashMobInteractCommonStickerView, "y", recordFlashMobStickerScene.f10958O.LJ, recordFlashMobStickerScene.N.LJ);
        AnimatorSet animatorSet = recordFlashMobStickerScene.f10961m;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = recordFlashMobStickerScene.n;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, animatorListener);
        animatorSet3.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7).with(objectAnimatorOfFloat8).with(objectAnimatorOfFloat).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0SzK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                recordFlashMobStickerScene.LLLJL();
                recordFlashMobStickerScene.LLJLLIL().setVisibility(4);
                RecordFlashMobStickerScene recordFlashMobStickerScene2 = recordFlashMobStickerScene;
                ((View) recordFlashMobStickerScene2.s.getValue()).setVisibility(8);
                recordFlashMobStickerScene2.LLJLLL().setVisibility(8);
                recordFlashMobStickerScene2.LLJLLIL().setVisibility(8);
                FlashMobInteractCommonStickerView flashMobView3 = recordFlashMobStickerScene.LLLFF().getFlashMobView();
                if (flashMobView3 != null) {
                    flashMobView3.X1(true);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) throws Throwable {
                long j;
                FlashMobInfoStruct flashMobInfoStruct2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                RecordFlashMobStickerScene recordFlashMobStickerScene2 = recordFlashMobStickerScene;
                if (!recordFlashMobStickerScene2.V) {
                    recordFlashMobStickerScene2.LLLFF().LJJIFFI(recordFlashMobStickerScene.N.LIZ);
                }
                recordFlashMobStickerScene.LLLLLLLLL(true);
                FlashMobInteractCommonStickerView flashMobView3 = recordFlashMobStickerScene.LLLFF().getFlashMobView();
                if (flashMobView3 != null) {
                    flashMobView3.a2();
                }
                recordFlashMobStickerScene.LLLFF().getFlashMobView();
                recordFlashMobStickerScene.LLLFF().LJJIII();
                FlashMobInteractCommonStickerView flashMobView4 = recordFlashMobStickerScene.LLLFF().getFlashMobView();
                if (flashMobView4 != null) {
                    flashMobView4.Z1();
                }
                recordFlashMobStickerScene.LLLLLLZZ();
                RecordFlashMobStickerScene recordFlashMobStickerScene3 = recordFlashMobStickerScene;
                PointF[] pointFArrLIZIZ = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(recordFlashMobStickerScene3.LLJZIJLIL(), null);
                recordFlashMobStickerScene3.LLJZIJLIL().setEnabled(false);
                recordFlashMobStickerScene3.LLJZIJLIL().setClickable(false);
                recordFlashMobStickerScene.LLLLLJLJLL();
                FlashMobInteractCommonStickerView flashMobView5 = recordFlashMobStickerScene.LLLFF().getFlashMobView();
                if (flashMobView5 != null) {
                    flashMobView5.setX(recordFlashMobStickerScene.N.LIZLLL);
                }
                FlashMobInteractCommonStickerView flashMobView6 = recordFlashMobStickerScene.LLLFF().getFlashMobView();
                if (flashMobView6 != null) {
                    flashMobView6.setY(recordFlashMobStickerScene.N.LJ);
                }
                InteractStickerStruct interactStickerStructLJIIIZ = recordFlashMobStickerScene.getShortVideoContext().LJIIIZ();
                if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct2 = interactStickerStructLJIIIZ.flashMobInfo) != null) {
                    j = flashMobInfoStruct2.count;
                } else {
                    j = 0;
                }
                RecordFlashMobStickerScene recordFlashMobStickerScene4 = recordFlashMobStickerScene;
                recordFlashMobStickerScene4.LLLLLLZ(Boolean.TRUE, recordFlashMobStickerScene4.LLLIILIL(j));
                C743860Szt c743860Szt = recordFlashMobStickerScene.w;
                if (c743860Szt == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt = null;
                }
                C728660SbN.LIZ(c743860Szt);
                MutableLiveData<PointF[]> mutableLiveData = recordFlashMobStickerScene.LLLILZ().q;
                FlashMobInteractCommonStickerView flashMobView7 = recordFlashMobStickerScene.LLLFF().getFlashMobView();
                if (flashMobView7 != null) {
                    pointFArrLIZIZ = C739390Ssg.LIZIZ(flashMobView7);
                }
                mutableLiveData.setValue(pointFArrLIZIZ);
            }
        });
        animatorSet3.start();
        recordFlashMobStickerScene.n = animatorSet3;
        recordFlashMobStickerScene.f10960Y = false;
        FlashMobMobHelper flashMobMobHelper = FlashMobMobHelper.LIZ;
        String contentType = recordFlashMobStickerScene.getShortVideoContext().getEditReportModel().getContentType();
        String contentSource = recordFlashMobStickerScene.getShortVideoContext().getEditReportModel().getContentSource();
        String str2 = recordFlashMobStickerScene.getShortVideoContext().F;
        String shootWay = recordFlashMobStickerScene.getShortVideoContext().getEditReportModel().getShootWay();
        String str3 = recordFlashMobStickerScene.o;
        int i2 = !recordFlashMobStickerScene.LLLLIILLL() ? 1 : 0;
        InteractStickerStruct interactStickerStructLJIIIZ = recordFlashMobStickerScene.getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ != null && interactStickerStructLJIIIZ.flashMobInfo != null) {
            i = 1;
        } else {
            i = 0;
        }
        InteractStickerStruct interactStickerStructLJIIIZ2 = recordFlashMobStickerScene.getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ2 != null && (flashMobInfoStruct = interactStickerStructLJIIIZ2.flashMobInfo) != null) {
            str = flashMobInfoStruct.id;
        }
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(recordFlashMobStickerScene, 82);
        flashMobMobHelper.getClass();
        FlashMobMobHelper.LIZIZ("flash_mob_edit_complete", "video_shoot_page", contentType, contentSource, str2, shootWay, str3, i2, i, str, null, aLambdaS901S0100000_17);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023c A[LOOP:4: B:71:0x0236->B:73:0x023c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$36(kotlin.jvm.internal.ALambdaS291S0300000_17 r15) {
        /*
            Method dump skipped, instructions count: 1015
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS291S0300000_17.invoke$36(kotlin.jvm.internal.ALambdaS291S0300000_17):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$40(kotlin.jvm.internal.ALambdaS291S0300000_17 r23) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS291S0300000_17.invoke$40(kotlin.jvm.internal.ALambdaS291S0300000_17):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(InterfaceC714950RuM interfaceC714950RuM, VEVideoEditorMvImpl vEVideoEditorMvImpl, NLEEditor nLEEditor, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC714950RuM;
        this.l2 = vEVideoEditorMvImpl;
        this.l1 = nLEEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(AbsToolbarItemConfiguration absToolbarItemConfiguration, C729580Scr c729580Scr, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = absToolbarItemConfiguration;
        this.l2 = c729580Scr;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(NLEEditor nLEEditor, VEVideoEditorDefaultImpl vEVideoEditorDefaultImpl, InterfaceC714950RuM interfaceC714950RuM, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLEEditor;
        this.l2 = vEVideoEditorDefaultImpl;
        this.l1 = interfaceC714950RuM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(Context context, C736840SoZ c736840SoZ, C734710Sl8 c734710Sl8, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l2 = c736840SoZ;
        this.l1 = c734710Sl8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(Context context, TextStickerV2 textStickerV2, C734710Sl8 c734710Sl8, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l2 = textStickerV2;
        this.l1 = c734710Sl8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(NLETrackSlot nLETrackSlot, MixSlotTrackPanel mixSlotTrackPanel, TrackStyle trackStyle, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLETrackSlot;
        this.l2 = mixSlotTrackPanel;
        this.l1 = trackStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(NLEEditor nLEEditor, VEVideoEditorStickPointImpl vEVideoEditorStickPointImpl, InterfaceC714950RuM interfaceC714950RuM, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLEEditor;
        this.l2 = vEVideoEditorStickPointImpl;
        this.l1 = interfaceC714950RuM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS291S0300000_17(AbsToolbarItemConfiguration absToolbarItemConfiguration, C729570Scq c729570Scq, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = absToolbarItemConfiguration;
        this.l2 = c729570Scq;
        this.l1 = view;
    }
}
