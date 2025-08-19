package kotlin.jvm.internal;

import X.AbstractC686590Qpi;
import X.C0MDT;
import X.C0QNT;
import X.C0QSP;
import X.C0QUA;
import X.C0R1H;
import X.C0R1K;
import X.C0R1L;
import X.C0R2L;
import X.C0R30;
import X.C0R36;
import X.C0R3A;
import X.C0R3T;
import X.C0R93;
import X.C0RBT;
import X.C0RBX;
import X.C0RET;
import X.C0RH9;
import X.C0RHB;
import X.C0RMJ;
import X.C0RMU;
import X.C0RMX;
import X.C0RMY;
import X.C0RQW;
import X.C0RQX;
import X.C0SYF;
import X.C0SZ4;
import X.C1014003r5;
import X.C1367860laf;
import X.C2186281Aad;
import X.C2187001Abn;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C410370FwG;
import X.C431470GpC;
import X.C533890Kq0;
import X.C539201wh;
import X.C674160QPr;
import X.C675940QWn;
import X.C677770QbU;
import X.C679730Qee;
import X.C688990Qta;
import X.C690530Qw4;
import X.C692450QzA;
import X.C692500QzF;
import X.C693000R0d;
import X.C693630R2o;
import X.C695500R9t;
import X.C697550RHq;
import X.C697900RIz;
import X.C698690RMa;
import X.C700060RRh;
import X.C701690RXo;
import X.C706770RhA;
import X.C707650Ria;
import X.C729640Scx;
import X.C733480Sj9;
import X.C769110TzW;
import X.C836090WkG;
import X.C915403bB;
import X.InterfaceC1272404rf;
import X.InterfaceC419010GOi;
import X.InterfaceC685810QoS;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC692550QzK;
import X.InterfaceC696020RBt;
import X.InterfaceC697230RGk;
import X.InterfaceC698430RLa;
import X.InterfaceC699930RQu;
import X.InterfaceC741680SwN;
import X.InterfaceC744470T2c;
import X.InterfaceC756950Tfu;
import X.InterpolatorC699070RNm;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bef.effectsdk.view.BEFView;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.filter.view.widget.CompositeFilterIndicator;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.view.onboarding.ProfileNaviOnboardingFragment;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiComponent;
import com.facebook.drawee.view.SimpleDraweeView;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceScene;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.ChooseAllFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelSmartCircleImageView;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.infoSticker.CustomStickerUtils;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvHeaderInfoWidget;
import com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolbar;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootModeKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.prop.RecordFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction.RecordRatioImpl;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions;
import com.ss.android.ugc.aweme.shortvideo.scan.base.ScanBEFViewScene;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanBottomHintScene;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanTitleScene;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.RecordFrameStageUtils;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.aweme.sticker.presenter.handler.SlowMotionStickerHandler;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.teen.creation.edit.gesture.EditGestureScene;
import com.ss.android.ugc.aweme.toolbar.ToolbarOptimizeEditMaxItemCount;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.bottom.DraftPreviewBottomScene;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransActivity;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$showNotEnoughStorageSpaceDialog$1;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene$showAllDraftMigratedUI$1;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditScene;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.model.VideoMetaDataInfo;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPublishMusicBeatLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.corner.EditCornerScene;
import com.ss.android.ugc.gamora.editor.filter.indicator.EditFilterIndicatorScene;
import com.ss.android.ugc.gamora.editor.filter.indicator.EditFilterIndicatorViewModel;
import com.ss.android.ugc.gamora.editor.music.EditMusicComponent;
import com.ss.android.ugc.gamora.editor.music.EditMusicScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import com.ss.android.ugc.gamora.editor.story.EnhanceAddTextScene;
import com.ss.android.ugc.gamora.editor.text.content.TextContentScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;
import com.ss.android.ugc.gamora.editor.toolbar.SimpleModeTitleBarScene;
import com.ss.android.ugc.gamora.editor.toolbar.StoryEditToolbarScene;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicModule;
import com.ss.android.ugc.gamora.recorder.qrcode.QRCodeArg1;
import com.ss.android.ugc.gamora.recorder.qrcode.QRCodeArg2;
import com.ss.android.ugc.gamora.recorder.qrcode.QRCodeEffectBridgeManager;
import com.ss.android.ugc.gamora.recorder.qrcode.impl.ScanQRCodeComponent;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.ScanUiHintStyleExp;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class ALambdaS953S0100000_16 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(C677770QbU c677770QbU, int i) {
        super(2);
        this.$t = i;
        this.l0 = c677770QbU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(C692450QzA c692450QzA, int i) {
        super(2);
        this.$t = i;
        this.l0 = c692450QzA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(C693000R0d c693000R0d, int i) {
        super(2);
        this.$t = i;
        this.l0 = c693000R0d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(C0R1L c0r1l, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0r1l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(C0R2L c0r2l, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0r2l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(C0R93 c0r93, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(C0RET c0ret, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0ret;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ImageView imageView, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS953S0100000_16(StickerCoreLogicComponent stickerCoreLogicComponent, StickerCoreLogicComponent<InterfaceC697230RGk> stickerCoreLogicComponent2) {
        super(2);
        this.$t = stickerCoreLogicComponent2;
        this.l0 = stickerCoreLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ProfileNaviOnboardingFragment profileNaviOnboardingFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = profileNaviOnboardingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS953S0100000_16(UiComponent uiComponent, UiComponent<T> uiComponent2) {
        super(2);
        this.$t = uiComponent2;
        this.l0 = uiComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(AlbumSearchComponent albumSearchComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = albumSearchComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(AlbumSearchEntranceScene albumSearchEntranceScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = albumSearchEntranceScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(CutSameVideoImageMixedAdapter cutSameVideoImageMixedAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = cutSameVideoImageMixedAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ChooseAllFragment chooseAllFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = chooseAllFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(AlbumPageTemplateDragHandler albumPageTemplateDragHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = albumPageTemplateDragHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(LongPressPanelSmartCircleImageView longPressPanelSmartCircleImageView, int i) {
        super(2);
        this.$t = i;
        this.l0 = longPressPanelSmartCircleImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(SoloKtvHeaderInfoWidget soloKtvHeaderInfoWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = soloKtvHeaderInfoWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(AwemeLivePhotoComponent awemeLivePhotoComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = awemeLivePhotoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(IPerfStepMonitor.IBuilder iBuilder, int i) {
        super(2);
        this.$t = i;
        this.l0 = iBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(CameraShootMode cameraShootMode, int i) {
        super(2);
        this.$t = i;
        this.l0 = cameraShootMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(DuetLayoutScene duetLayoutScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = duetLayoutScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(RecordFollowingShootComponent recordFollowingShootComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = recordFollowingShootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(RecordRatioComponentV2 recordRatioComponentV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = recordRatioComponentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(RecordRatioImpl recordRatioImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = recordRatioImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(PhotoSessionCompanions photoSessionCompanions, int i) {
        super(2);
        this.$t = i;
        this.l0 = photoSessionCompanions;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ScanBEFViewScene scanBEFViewScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = scanBEFViewScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ScanShootScene scanShootScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = scanShootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ScanTitleScene scanTitleScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = scanTitleScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ImagesPublishFragment imagesPublishFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = imagesPublishFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(MainRecordRootScene mainRecordRootScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = mainRecordRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(RecordStickerLogicComponent recordStickerLogicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = recordStickerLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(RecordStickerEntrancePresenter recordStickerEntrancePresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = recordStickerEntrancePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(SlowMotionStickerHandler slowMotionStickerHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = slowMotionStickerHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(SlideSlipBottomStickerComponent slideSlipBottomStickerComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = slideSlipBottomStickerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(EditGestureScene editGestureScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editGestureScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(DraftPreviewBottomScene draftPreviewBottomScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftPreviewBottomScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(DraftPreviewScene draftPreviewScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftPreviewScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(DraftTransActivity draftTransActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftTransActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(DraftTransDoingScene draftTransDoingScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftTransDoingScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(CoverSelectorOperateUIComponent coverSelectorOperateUIComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = coverSelectorOperateUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(GenericTemplateEditScene genericTemplateEditScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = genericTemplateEditScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(GenericTemplateCutComponent genericTemplateCutComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = genericTemplateCutComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(InfiniQuickSaveComponent infiniQuickSaveComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniQuickSaveComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(SlotEditScene slotEditScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = slotEditScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(EditCornerScene editCornerScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editCornerScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(EditFilterIndicatorScene editFilterIndicatorScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editFilterIndicatorScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(com.ss.android.ugc.gamora.editor.gesture.EditGestureScene editGestureScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editGestureScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(EditMusicComponent editMusicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = editMusicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(EditMusicScene editMusicScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editMusicScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(EnhanceAddTextScene enhanceAddTextScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = enhanceAddTextScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(TextContentScene textContentScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = textContentScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(EditTitlebarScene editTitlebarScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editTitlebarScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(SimpleModeTitleBarScene simpleModeTitleBarScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = simpleModeTitleBarScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(StoryEditToolbarScene storyEditToolbarScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = storyEditToolbarScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(RecommendMusicComponent recommendMusicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = recommendMusicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ScanQRCodeComponent scanQRCodeComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = scanQRCodeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS953S0100000_16(List list, List<? extends FeatureCameraTabMode> list2) {
        super(2);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS953S0100000_16(Function2 function2, Function2<? super BaseJediView, ? super A, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS953S0100000_16(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            case 112:
                return invoke$112(this, obj, obj2);
            case 113:
                return invoke$113(this, obj, obj2);
            case 114:
                return invoke$114(this, obj, obj2);
            case 115:
                return invoke$115(this, obj, obj2);
            case 116:
                return invoke$116(this, obj, obj2);
            case 117:
                return invoke$117(this, obj, obj2);
            case 118:
                return invoke$118(this, obj, obj2);
            case 119:
                return invoke$119(this, obj, obj2);
            case 120:
                return invoke$120(this, obj, obj2);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj, obj2);
            case 122:
                return invoke$122(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS953S0100000_16(ObservableEmitter observableEmitter, ObservableEmitter<Pair<String, String>> observableEmitter2) {
        super(2);
        this.$t = observableEmitter2;
        this.l0 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ScanBottomHintScene scanBottomHintScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = scanBottomHintScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(AlbumSearchScene albumSearchScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = albumSearchScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(InfiniPublishMusicBeatLogicComponent infiniPublishMusicBeatLogicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniPublishMusicBeatLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(DraftTransEnsureScene draftTransEnsureScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftTransEnsureScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(GenericTemplateEditComponent genericTemplateEditComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = genericTemplateEditComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(EditStickerPanelScene editStickerPanelScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editStickerPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS953S0100000_16(ObjectContainer objectContainer, int i) {
        super(2);
        this.$t = i;
        this.l0 = objectContainer;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Pair<Boolean, String> it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((EditStickerPanelScene) aLambdaS953S0100000_16.l0).onStickerViewVisibleEvent(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        ((EnhanceAddTextScene) aLambdaS953S0100000_16.l0).n = zBooleanValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediUnitEvent it = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        final TextContentScene textContentScene = (TextContentScene) aLambdaS953S0100000_16.l0;
        SceneExtensionsKt.LIZLLL(textContentScene, new Runnable() { // from class: X.0m1u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final TextContentScene textContentScene2 = textContentScene;
                final WebView webView = textContentScene2.l;
                if (webView != null) {
                    webView.requestFocus();
                    webView.evaluateJavascript("window.editor.focus()", new ValueCallback() { // from class: X.0m1v
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj3) {
                            ((InterfaceC719990S5y) textContentScene2.e.getValue()).E11(webView);
                        }
                    });
                }
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        Drawable it = (Drawable) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C677770QbU) aLambdaS953S0100000_16.l0).setIcon(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C677770QbU) aLambdaS953S0100000_16.l0).setContentDescription(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        ?? it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.ObjectRef) aLambdaS953S0100000_16.l0).element = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C677770QbU) aLambdaS953S0100000_16.l0).setText(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        Drawable it = (Drawable) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C677770QbU) aLambdaS953S0100000_16.l0).setIcon(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        Drawable it = (Drawable) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C677770QbU) aLambdaS953S0100000_16.l0).setIcon(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C677770QbU) aLambdaS953S0100000_16.l0).setText(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C677770QbU) aLambdaS953S0100000_16.l0).setText(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final String fileName = (String) obj2;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        final MvImageChooseAdapter mvImageChooseAdapter = ((ChooseAllFragment) aLambdaS953S0100000_16.l0).e;
        if (mvImageChooseAdapter != null) {
            new Function0() { // from class: X.0QMQ
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    final MvImageChooseAdapter mvImageChooseAdapter2 = mvImageChooseAdapter;
                    String str = fileName;
                    boolean z = zBooleanValue;
                    for (int i = 0; i < ((ArrayList) mvImageChooseAdapter2.y).size(); i++) {
                        final MyMediaModel myMediaModel = (MyMediaModel) ((ArrayList) mvImageChooseAdapter2.y).get(i);
                        if (FileAdapterUtils.LJIIJ(myMediaModel).endsWith(str)) {
                            if (z) {
                                mvImageChooseAdapter2.o.LJ(myMediaModel, new InterfaceC528970Ki4() { // from class: X.0QMU
                                    @Override // X.InterfaceC528970Ki4
                                    public final void onFailure() {
                                    }

                                    @Override // X.InterfaceC528970Ki4
                                    public final void LIZ(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                                        MvImageChooseAdapter mvImageChooseAdapter3 = mvImageChooseAdapter2;
                                        C0QMV c0qmv = mvImageChooseAdapter3.f8591m;
                                        MyMediaModel myMediaModel2 = myMediaModel;
                                        if (mvImageChooseAdapter3.r) {
                                            vEVideoFileInfo = null;
                                        }
                                        c0qmv.LIZ(null, myMediaModel2, vEVideoFileInfo);
                                    }
                                });
                                return null;
                            }
                            mvImageChooseAdapter2.LLLLLLZ(myMediaModel, -1, MvImageChooseAdapter.ClickFrom.THUMBNAIL);
                            return null;
                        }
                    }
                    return null;
                }
            };
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ((C693000R0d) aLambdaS953S0100000_16.l0).c = zBooleanValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        RecordRatioImpl recordRatioImpl = (RecordRatioImpl) aLambdaS953S0100000_16.l0;
        recordRatioImpl.s = iIntValue;
        recordRatioImpl.f12511t = iIntValue2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        RecordRatioImpl recordRatioImpl = (RecordRatioImpl) aLambdaS953S0100000_16.l0;
        recordRatioImpl.s = iIntValue;
        recordRatioImpl.f12511t = iIntValue2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        it.checkHandled(new ALambdaS489S0200000_16((Function2) aLambdaS953S0100000_16.l0, selectNonNullSubscribe, (BaseJediView) 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = ((ScanTitleScene) aLambdaS953S0100000_16.l0).i;
        if (textView != null) {
            textView.setText(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = ((ScanTitleScene) aLambdaS953S0100000_16.l0).j;
        if (textView != null) {
            textView.setText(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0((CameraShootMode) aLambdaS953S0100000_16.l0, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0((CameraShootMode) aLambdaS953S0100000_16.l0, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C0R1K it = (C0R1K) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function2) aLambdaS953S0100000_16.l0).invoke(selectNonNullSubscribe, it.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0((CameraShootMode) aLambdaS953S0100000_16.l0, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0((CameraShootMode) aLambdaS953S0100000_16.l0, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0((CameraShootMode) aLambdaS953S0100000_16.l0, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        RecordFrameStageUtils.LIZ(((MainRecordRootScene) aLambdaS953S0100000_16.l0).getShortVideoContext(), (String) obj, (Effect) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0((CameraShootMode) aLambdaS953S0100000_16.l0, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String unzipPath;
        Effect effect = (Effect) obj;
        String str = (String) obj2;
        if (effect != null) {
            unzipPath = effect.getUnzipPath();
        } else {
            unzipPath = null;
        }
        return DiyPropParser.LJII(C700060RRh.LIZLLL((RecordStickerLogicComponent) aLambdaS953S0100000_16.l0), unzipPath, str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        ((RecordStickerLogicComponent) aLambdaS953S0100000_16.l0).Q0().LIZ(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((RecordStickerLogicComponent) aLambdaS953S0100000_16.l0).z4.LJFF(effect);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        AwemeDraft awemeDraft = (AwemeDraft) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (awemeDraft != null) {
            ((DraftPreviewBottomScene) aLambdaS953S0100000_16.l0).f = awemeDraft;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((DraftPreviewBottomScene) aLambdaS953S0100000_16.l0).h = zBooleanValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        DraftTransActivity draftTransActivity = (DraftTransActivity) aLambdaS953S0100000_16.l0;
        draftTransActivity.b = zBooleanValue;
        draftTransActivity.finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String tip = (String) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(tip, "tip");
        if (tip.length() > 0) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ((GenericTemplateEditComponent) aLambdaS953S0100000_16.l0), tip);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((RecyclerView) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((RecyclerView.ViewHolder) obj2, "<unused var>");
        return ((GenericTemplateEditScene) aLambdaS953S0100000_16.l0).getUiActions().LJI.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ((com.ss.android.ugc.gamora.editor.gesture.EditGestureScene) aLambdaS953S0100000_16.l0).LLJJIJIIJIL(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110813, ((EditStickerPanelScene) aLambdaS953S0100000_16.l0).getSceneContext());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110815, ((EditStickerPanelScene) aLambdaS953S0100000_16.l0).getSceneContext());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        EditStickerPanelScene.LLLFF((EditStickerPanelScene) aLambdaS953S0100000_16.l0, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(effect, "effect");
        Function2<? super Effect, ? super Boolean, Unit> function2 = ((StickerCoreLogicComponent) aLambdaS953S0100000_16.l0).g.LJ;
        if (function2 != null) {
            function2.invoke(effect, Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        ((AlbumSearchScene) aLambdaS953S0100000_16.l0).getUiActions().LJIIIZ.invoke(str);
        AvAlbumMobUtilsKt.LJIILLIIL(((AlbumSearchScene) aLambdaS953S0100000_16.l0).a.LIZ.invoke(), str, iIntValue, "ablum_sub_tag", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ImageView imageView = ((EditTitlebarScene) aLambdaS953S0100000_16.l0).h;
        if (imageView != null) {
            if (zBooleanValue) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        TextView textView = ((EditTitlebarScene) aLambdaS953S0100000_16.l0).i;
        if (textView != null) {
            if (zBooleanValue) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = ((EditTitlebarScene) aLambdaS953S0100000_16.l0).i;
        if (textView != null) {
            textView.setText(it);
        }
        TextView textView2 = ((EditTitlebarScene) aLambdaS953S0100000_16.l0).j;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvBackTipCenter");
            textView2 = null;
        }
        textView2.setText(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        MyMediaModel data = (MyMediaModel) obj;
        C674160QPr keptInfo = (C674160QPr) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(keptInfo, "keptInfo");
        if (StringExtKt.isNotNullOrEmpty(data.getFileLocalUriPath())) {
            data.c = ((CutSameVideoImageMixedAdapter) aLambdaS953S0100000_16.l0).e.indexOf(data);
        } else {
            data.c = -1;
        }
        data.w = keptInfo.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        RecommendMusicComponent recommendMusicComponent = (RecommendMusicComponent) aLambdaS953S0100000_16.l0;
        recommendMusicComponent.getClass();
        CreativeMonitorExperiment.LJII("prop_weak_bind_music_load", new ALambdaS0S0120100_16(recommendMusicComponent, jLongValue, true, zBooleanValue, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        RecommendMusicComponent recommendMusicComponent = (RecommendMusicComponent) aLambdaS953S0100000_16.l0;
        recommendMusicComponent.getClass();
        CreativeMonitorExperiment.LJII("prop_weak_bind_music_load", new ALambdaS0S0120100_16(recommendMusicComponent, jLongValue, false, zBooleanValue, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        PixelRequireMaterial pixelRequireMaterial = (PixelRequireMaterial) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(pixelRequireMaterial, "pixelRequireMaterial");
        ItemCrop crop = pixelRequireMaterial.getCrop();
        long sourceStartTime = pixelRequireMaterial.getSourceStartTime();
        Boolean boolIsLiveMode = pixelRequireMaterial.isLiveMode();
        boolean zIsSelected = pixelRequireMaterial.isSelected();
        pixelRequireMaterial.isEdit();
        return new C675940QWn(crop, sourceStartTime, boolIsLiveMode, zIsSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        Object objLJII = ((ObjectContainer) aLambdaS953S0100000_16.l0).LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685810QoS.class);
        if (interfaceC685810QoS != null) {
            interfaceC685810QoS.um0(fFloatValue, fFloatValue2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        LongPressPanelSmartCircleImageView longPressPanelSmartCircleImageView = (LongPressPanelSmartCircleImageView) aLambdaS953S0100000_16.l0;
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(iIntValue / 2.0f);
        longPressPanelSmartCircleImageView.setCircleOptions(builderNewBuilder.build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediBooleanEvent it = (JediBooleanEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = (ImageView) aLambdaS953S0100000_16.l0;
        boolean zBooleanValue = it.peekContent().booleanValue();
        imageView.setEnabled(zBooleanValue);
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (((AwemeLivePhotoComponent) aLambdaS953S0100000_16.l0).DY0() && zBooleanValue2) {
            return Boolean.TRUE;
        }
        if (((AwemeLivePhotoComponent) aLambdaS953S0100000_16.l0).DY0() && !zBooleanValue) {
            ((AwemeLivePhotoComponent) aLambdaS953S0100000_16.l0).N0(false);
            ((AwemeLivePhotoComponent) aLambdaS953S0100000_16.l0).V = SystemClock.uptimeMillis();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        Throwable error = (Throwable) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(error, "error");
        ((C0R93) aLambdaS953S0100000_16.l0).LIZJ(iIntValue, error);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client_ve_callback_error: ");
        sb.append(iIntValue);
        IPM.LIZ.LIZJ(iIntValue, null, "tool_perf_start_record", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        if (zBooleanValue) {
            C915403bB.LIZIZ(((C0R1L) aLambdaS953S0100000_16.l0).LLJJIJIIJIL());
        } else {
            ((C0R1L) aLambdaS953S0100000_16.l0).LLJJIJIIJIL().setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        if (zBooleanValue) {
            C915403bB.LIZ(((C0R1L) aLambdaS953S0100000_16.l0).LLJJIJIIJIL());
        } else {
            ((C0R1L) aLambdaS953S0100000_16.l0).LLJJIJIIJIL().setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ImageView imageView = ((C0RET) aLambdaS953S0100000_16.l0).a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        TextView textView = ((C0RET) aLambdaS953S0100000_16.l0).b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNext");
            textView = null;
        }
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 4;
        }
        textView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ImageView imageView = ((C0RET) aLambdaS953S0100000_16.l0).a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        imageView.setEnabled(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        TextView textView = ((C0RET) aLambdaS953S0100000_16.l0).b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNext");
            textView = null;
        }
        textView.setEnabled(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (obj2 != null) {
            try {
                ((Function2) aLambdaS953S0100000_16.l0).invoke((BaseJediView) selectSubscribe, obj2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.jed.arc.BaseJediView$selectNonNullSubscribe$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C539201wh.LIZ.post(new Runnable() { // from class: X.0R1J
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        throw th;
                    }
                });
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        Intent intent = (Intent) obj2;
        if (((Number) obj).intValue() == -1 && intent != null && intent.getBooleanExtra("permission_ok", false)) {
            ((C0R2L) aLambdaS953S0100000_16.l0).LLJJIJIIJIL().wx0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ScanBottomHintScene scanBottomHintScene = (ScanBottomHintScene) aLambdaS953S0100000_16.l0;
        scanBottomHintScene.i = it;
        DuxTextView duxTextView = scanBottomHintScene.d;
        if (duxTextView != null) {
            duxTextView.setText(it);
        }
        ((ScanBottomHintScene) aLambdaS953S0100000_16.l0).LLJJIJIIJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        if (zBooleanValue && ScanUiHintStyleExp.LIZIZ) {
            DuxTextView duxTextView = ((ScanBottomHintScene) aLambdaS953S0100000_16.l0).d;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
        } else {
            DuxTextView duxTextView2 = ((ScanBottomHintScene) aLambdaS953S0100000_16.l0).d;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        boolean z;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        ScanShootScene scanShootScene = (ScanShootScene) aLambdaS953S0100000_16.l0;
        if (zBooleanValue && scanShootScene.isVisible()) {
            z = true;
        } else {
            z = false;
        }
        scanShootScene.ls(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        if (zBooleanValue) {
            ImageView imageView = ((ScanTitleScene) aLambdaS953S0100000_16.l0).k;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else {
            ImageView imageView2 = ((ScanTitleScene) aLambdaS953S0100000_16.l0).k;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        CameraShootMode cameraShootModeFindCameraShootModeByLabel;
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        Iterator it = ((List) aLambdaS953S0100000_16.l0).iterator();
        while (it.hasNext()) {
            String modeId = ((FeatureCameraTabMode) it.next()).getModeId();
            if (modeId != null && (cameraShootModeFindCameraShootModeByLabel = CameraShootModeKt.findCameraShootModeByLabel(modeId)) != null) {
                shootModeManageApi.Rv0(cameraShootModeFindCameraShootModeByLabel, shootModeApi);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String key = (String) obj;
        String path = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        RecordStickerLogicComponent recordStickerLogicComponent = (RecordStickerLogicComponent) aLambdaS953S0100000_16.l0;
        MediaData mediaData = new MediaData(0, 0, 0L, 0, path, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        C697900RIz c697900RIz = RecordStickerLogicComponent.T4;
        recordStickerLogicComponent.d1(null, key, mediaData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String str;
        Integer num = (Integer) obj;
        JSONObject body = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(body, "body");
        if (C0RQX.LJJJ(C700060RRh.LIZLLL((RecordStickerLogicComponent) aLambdaS953S0100000_16.l0))) {
            str = "UnifyRecordAIGCSyncEffectComponent";
        } else {
            str = "UnifyRecordAIGCEffectComponent";
        }
        C0RBX c0rbxO1 = ((RecordStickerLogicComponent) aLambdaS953S0100000_16.l0).o1();
        C0RBX c0rbxYL = null;
        if (c0rbxO1 != null) {
            c0rbxYL = c0rbxO1.YL(str);
        }
        if ((c0rbxYL instanceof InterfaceC696020RBt) && c0rbxYL != null) {
            c0rbxYL.LJZ(num, body);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        InterfaceC697230RGk interfaceC697230RGk;
        MotionEvent event = (MotionEvent) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0 && (interfaceC697230RGk = (InterfaceC697230RGk) ((RecordStickerEntrancePresenter) aLambdaS953S0100000_16.l0).LJIIL.getValue()) != null) {
            interfaceC697230RGk.o10(1, ((RecordStickerEntrancePresenter) aLambdaS953S0100000_16.l0).LJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        ((SlowMotionStickerHandler) aLambdaS953S0100000_16.l0).g = zBooleanValue;
        ((SlowMotionStickerHandler) aLambdaS953S0100000_16.l0).e.LJ(new C688990Qta(zBooleanValue, fFloatValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediBooleanEvent it = (JediBooleanEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = (ImageView) aLambdaS953S0100000_16.l0;
        boolean zBooleanValue = it.peekContent().booleanValue();
        imageView.setEnabled(zBooleanValue);
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        ((Number) obj2).intValue();
        if (bitmap != null && ((ArrayList) ((C692450QzA) aLambdaS953S0100000_16.l0).u).size() > ((C692450QzA) aLambdaS953S0100000_16.l0).D0()) {
            C692450QzA c692450QzA = (C692450QzA) aLambdaS953S0100000_16.l0;
            ((C692500QzF) ((ArrayList) c692450QzA.u).get(c692450QzA.D0())).LIZJ = bitmap;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Triple it = (Triple) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        C1014003r5.LIZ(((EditGestureScene) aLambdaS953S0100000_16.l0).a.getRootView(), ((Number) it.getFirst()).floatValue(), ((Number) it.getSecond()).floatValue(), ((Number) it.getThird()).floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String input = (String) obj;
        String method = (String) obj2;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(method, "method");
        if (input.length() != 0 && !StringsKt__StringsKt.isBlank(input)) {
            AlbumSearchComponent albumSearchComponent = (AlbumSearchComponent) aLambdaS953S0100000_16.l0;
            albumSearchComponent.I0(albumSearchComponent.o, new C0QUA(input, method, Boolean.FALSE, null));
        } else {
            ((AlbumSearchComponent) aLambdaS953S0100000_16.l0).setState(AFLambdaS371S0000000_16.get$arr$(27));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        ArrayList<AwemeDraft> arrayList = (ArrayList) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (arrayList != null) {
            DraftPreviewScene draftPreviewScene = (DraftPreviewScene) aLambdaS953S0100000_16.l0;
            draftPreviewScene.b = arrayList;
            C0R3T c0r3t = draftPreviewScene.f;
            if (c0r3t != null && !C410370FwG.LIZ(arrayList)) {
                c0r3t.d.clear();
                c0r3t.c = arrayList;
                c0r3t.f = true;
                c0r3t.notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        DraftTransDoingScene draftTransDoingScene = (DraftTransDoingScene) aLambdaS953S0100000_16.l0;
        BuildersKt__Builders_commonKt.launch$default(draftTransDoingScene.LLJJIJIIJIL().a, C0MDT.LIZ, null, new DraftTransDoingScene$showNotEnoughStorageSpaceDialog$1(draftTransDoingScene, fFloatValue, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DraftTransEnsureScene draftTransEnsureScene = (DraftTransEnsureScene) aLambdaS953S0100000_16.l0;
        BuildersKt__Builders_commonKt.launch$default(draftTransEnsureScene.LLJJIJIIJIL().a, C0MDT.LIZ, null, new DraftTransEnsureScene$showAllDraftMigratedUI$1(draftTransEnsureScene, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String filePath = (String) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = (CoverSelectorOperateUIComponent) aLambdaS953S0100000_16.l0;
        CoverSelectorOperateUIComponent.s0(coverSelectorOperateUIComponent, bitmap, filePath, false, new ALambdaS194S1100000_18(coverSelectorOperateUIComponent, filePath, 11), 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        C0QSP data = (C0QSP) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        GenericTemplateEditScene genericTemplateEditScene = (GenericTemplateEditScene) aLambdaS953S0100000_16.l0;
        genericTemplateEditScene.LLJJIJIL(true);
        genericTemplateEditScene.getUiActions().LJ.invoke(data, Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        ((AlbumSearchEntranceScene) aLambdaS953S0100000_16.l0).getUiActions().LIZJ.invoke(str);
        AvAlbumMobUtilsKt.LJIILLIIL(((AlbumSearchEntranceScene) aLambdaS953S0100000_16.l0).a.LIZ.invoke(), str, iIntValue, "ablum_sub_tag", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        GenericTemplateCutComponent genericTemplateCutComponent = (GenericTemplateCutComponent) aLambdaS953S0100000_16.l0;
        if (genericTemplateCutComponent.r != null && genericTemplateCutComponent.s != null) {
            genericTemplateCutComponent.z0(iIntValue, zBooleanValue);
            GenericTemplateCutComponent genericTemplateCutComponent2 = (GenericTemplateCutComponent) aLambdaS953S0100000_16.l0;
            MediaItem mediaItem = genericTemplateCutComponent2.r;
            Intrinsics.checkNotNull(mediaItem);
            VideoMetaDataInfo videoMetaDataInfo = ((GenericTemplateCutComponent) aLambdaS953S0100000_16.l0).s;
            Intrinsics.checkNotNull(videoMetaDataInfo);
            genericTemplateCutComponent2.x0(iIntValue, mediaItem, videoMetaDataInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        ((InfiniPublishMusicBeatLogicComponent) aLambdaS953S0100000_16.l0).l.LJI(TuplesKt.to(Integer.valueOf(((Number) obj).intValue()), Float.valueOf(((Number) obj2).floatValue())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        C769110TzW data = (C769110TzW) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        SlotEditScene slotEditScene = (SlotEditScene) aLambdaS953S0100000_16.l0;
        slotEditScene.LLJJIJIL(true);
        slotEditScene.getUiActions().LIZJ.invoke(data, Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String modelPath = (String) obj;
        String defaultClothPath = (String) obj2;
        Intrinsics.checkNotNullParameter(modelPath, "modelPath");
        Intrinsics.checkNotNullParameter(defaultClothPath, "defaultClothPath");
        C2186281Aad.LIZ("download model And default dress success by Gecko");
        ((ObservableEmitter) aLambdaS953S0100000_16.l0).onNext(new Pair(modelPath, defaultClothPath));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        RelativeLayout relativeLayout = ((EditCornerScene) aLambdaS953S0100000_16.l0).a;
        int i2 = 0;
        if (relativeLayout != null) {
            if (zBooleanValue) {
                i = 0;
            } else {
                i = 4;
            }
            relativeLayout.setVisibility(i);
        }
        RelativeLayout relativeLayout2 = ((EditCornerScene) aLambdaS953S0100000_16.l0).b;
        if (relativeLayout2 != null) {
            if (!zBooleanValue) {
                i2 = 4;
            }
            relativeLayout2.setVisibility(i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        RelativeLayout relativeLayout = ((EditCornerScene) aLambdaS953S0100000_16.l0).a;
        if (relativeLayout != null) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, marginLayoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        RelativeLayout relativeLayout = ((EditCornerScene) aLambdaS953S0100000_16.l0).b;
        if (relativeLayout != null) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, marginLayoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        View v = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(v, "v");
        boolean z = true;
        if (iIntValue < ((AlbumSearchScene) aLambdaS953S0100000_16.l0).u.getItemCount() - 1 && iIntValue != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Triple it = (Triple) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        C707650Ria.LIZ(((com.ss.android.ugc.gamora.editor.gesture.EditGestureScene) aLambdaS953S0100000_16.l0).a.getRootView(), ((Number) it.getFirst()).floatValue(), ((Number) it.getSecond()).floatValue(), ((Number) it.getThird()).floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((EditMusicScene) aLambdaS953S0100000_16.l0).l = ((Boolean) it.peekContent()).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((EditMusicScene) aLambdaS953S0100000_16.l0).f13854m = ((Boolean) it.peekContent()).booleanValue();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$112(kotlin.jvm.internal.ALambdaS953S0100000_16 r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            com.bytedance.jedi.arch.BaseJediView r3 = (com.bytedance.jedi.arch.BaseJediView) r3
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.String r0 = "$this$selectNonNullSubscribe"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r3 = r2.l0
            X.0QbU r3 = (X.C677770QbU) r3
            java.util.Map<java.lang.Integer, android.view.View> r0 = r3.a
            if (r0 != 0) goto L1c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.a = r0
        L1c:
            java.util.Map<java.lang.Integer, android.view.View> r2 = r3.a
            r1 = 2131411822(0x7f0ac36e, float:1.844482E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r2 = r2.get(r0)
            android.view.View r2 = (android.view.View) r2
            if (r2 != 0) goto L3e
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r1)
            if (r2 == 0) goto L44
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.util.Map<java.lang.Integer, android.view.View> r0 = r3.a
            r0.put(r1, r2)
        L3e:
            if (r4 == 0) goto L47
            r0 = 0
            r2.setVisibility(r0)
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            r2.clearAnimation()
            r0 = 8
            r2.setVisibility(r0)
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS953S0100000_16.invoke$112(kotlin.jvm.internal.ALambdaS953S0100000_16, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeMultiEvent = (BaseJediView) obj;
        AVMusic aVMusic = (AVMusic) obj2;
        Intrinsics.checkNotNullParameter(subscribeMultiEvent, "$this$subscribeMultiEvent");
        if (aVMusic == null) {
            StoryEditToolbarScene storyEditToolbarScene = (StoryEditToolbarScene) aLambdaS953S0100000_16.l0;
            View view = (View) ((LinkedHashMap) storyEditToolbarScene.v).get(Integer.valueOf(storyEditToolbarScene.E));
            if (view != null && (view instanceof C677770QbU)) {
                ((C677770QbU) view).LIZ();
            }
        } else {
            ((StoryEditToolbarScene) aLambdaS953S0100000_16.l0).getClass();
            AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
            if (aVMusic2 != null && aVMusic2.musicStatus == 0) {
                StoryEditToolbarScene storyEditToolbarScene2 = (StoryEditToolbarScene) aLambdaS953S0100000_16.l0;
                View view2 = (View) ((LinkedHashMap) storyEditToolbarScene2.v).get(Integer.valueOf(storyEditToolbarScene2.E));
                if (view2 != null && (view2 instanceof C677770QbU)) {
                    ((C677770QbU) view2).LIZ();
                }
            } else {
                StoryEditToolbarScene storyEditToolbarScene3 = (StoryEditToolbarScene) aLambdaS953S0100000_16.l0;
                View view3 = (View) ((LinkedHashMap) storyEditToolbarScene3.v).get(Integer.valueOf(storyEditToolbarScene3.E));
                if (view3 != null && (view3 instanceof C677770QbU)) {
                    ((C677770QbU) view3).LIZ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String musicId;
        MusicModel musicModel = (MusicModel) obj;
        ((RecommendMusicComponent) aLambdaS953S0100000_16.l0).s0();
        RecommendMusicModule recommendMusicModule = RecommendMusicModule.LIZ;
        ALambdaS953S0100000_16 aLambdaS953S0100000_162 = new ALambdaS953S0100000_16((RecommendMusicComponent) aLambdaS953S0100000_16.l0, 120);
        recommendMusicModule.getClass();
        RecommendMusicModule.LIZIZ(musicModel, aLambdaS953S0100000_162);
        boolean z = ((RecommendMusicComponent) aLambdaS953S0100000_16.l0).r;
        String localPath = null;
        if (musicModel != null) {
            musicId = musicModel.getMusicId();
        } else {
            musicId = null;
        }
        String musicId2 = String.valueOf(musicId);
        if (musicModel != null) {
            localPath = musicModel.getLocalPath();
        }
        String url = String.valueOf(localPath);
        boolean z2 = ((RecommendMusicComponent) aLambdaS953S0100000_16.l0).q;
        long jCurrentTimeMillis = System.currentTimeMillis() - ((RecommendMusicComponent) aLambdaS953S0100000_16.l0).p;
        Intrinsics.checkNotNullParameter(musicId2, "musicId");
        Intrinsics.checkNotNullParameter(url, "url");
        if (z) {
            C0QNT.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, musicId2, url, z2, false);
        } else {
            CreativeMonitorExperiment.LJII("music_panel_download_music_prop_page_stream", new ALambdaS0S2020100_16(musicId2, url, z2, System.currentTimeMillis() - jCurrentTimeMillis, false, 6));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        int i2;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        KtvMusic ktvMusic = (KtvMusic) it.peekContent();
        if (ktvMusic != null) {
            SoloKtvHeaderInfoWidget soloKtvHeaderInfoWidget = (SoloKtvHeaderInfoWidget) aLambdaS953S0100000_16.l0;
            CheckableImageView checkableImageView = soloKtvHeaderInfoWidget.s;
            DuxTextView duxTextView = null;
            if (checkableImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
                checkableImageView = null;
            }
            if (ktvMusic.LJJIIZI()) {
                i = R.drawable.__res_0x7f084238;
            } else {
                i = R.drawable.__res_0x7f0831bd;
            }
            checkableImageView.setImageResource(i);
            DuxTextView duxTextView2 = soloKtvHeaderInfoWidget.f11062t;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCollect");
            } else {
                duxTextView = duxTextView2;
            }
            if (ktvMusic.LJJIIZI()) {
                i2 = R.string.__res_0x7f115384;
            } else {
                i2 = R.string.__res_0x7f115382;
            }
            duxTextView.setText(i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) throws Resources.NotFoundException {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C2187001Abn c2187001Abn = (C2187001Abn) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ProfileNaviOnboardingFragment profileNaviOnboardingFragment = (ProfileNaviOnboardingFragment) aLambdaS953S0100000_16.l0;
        if (c2187001Abn == null) {
            profileNaviOnboardingFragment.getClass();
        } else {
            C0R3A c0r3aUV = profileNaviOnboardingFragment.uV();
            if (c0r3aUV != null) {
                String newSelectedId = c2187001Abn.LIZ;
                Intrinsics.checkNotNullParameter(newSelectedId, "newSelectedId");
                c0r3aUV.b = newSelectedId;
                c0r3aUV.notifyDataSetChanged();
            }
            ViewPager viewPager = (ViewPager) profileNaviOnboardingFragment._$_findCachedViewById(R.id.rzi);
            C0RH9 c0rh9VV = profileNaviOnboardingFragment.vV();
            int i = 0;
            if (c0rh9VV != null) {
                Iterator<C2187001Abn> it = c0rh9VV.b.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(c2187001Abn.LIZ, it.next().LIZ)) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
            }
            viewPager.setCurrentItem(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        BgAnimRadioGroup bgAnimRadioGroup = null;
        if (zBooleanValue) {
            C693000R0d c693000R0d = (C693000R0d) aLambdaS953S0100000_16.l0;
            BgAnimRadioGroup bgAnimRadioGroup2 = c693000R0d.b;
            if (bgAnimRadioGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedView");
                bgAnimRadioGroup2 = null;
            }
            ViewGroup.LayoutParams layoutParams = bgAnimRadioGroup2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = (int) c693000R0d.f;
            BgAnimRadioGroup bgAnimRadioGroup3 = c693000R0d.b;
            if (bgAnimRadioGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedView");
                bgAnimRadioGroup3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bgAnimRadioGroup3, layoutParams2);
        }
        BgAnimRadioGroup bgAnimRadioGroup4 = ((C693000R0d) aLambdaS953S0100000_16.l0).b;
        if (bgAnimRadioGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speedView");
        } else {
            bgAnimRadioGroup = bgAnimRadioGroup4;
        }
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        bgAnimRadioGroup.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        float f = 0.0f;
        float f2 = 1.0f;
        if (!zBooleanValue) {
            f2 = 0.0f;
            f = 1.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((C0RET) aLambdaS953S0100000_16.l0).getView(), "alpha", f, f2);
        objectAnimatorOfFloat.setDuration(200L);
        final C0RET c0ret = (C0RET) aLambdaS953S0100000_16.l0;
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Qbl
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (zBooleanValue) {
                    View view = c0ret.getView();
                    if (view != null) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view2 = c0ret.getView();
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(4);
            }
        });
        objectAnimatorOfFloat.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        DuetLayoutScene duetLayoutScene = (DuetLayoutScene) aLambdaS953S0100000_16.l0;
        int i = duetLayoutScene.e;
        if (i == 0) {
            i = 1;
        }
        float f = fFloatValue2 / i;
        if (duetLayoutScene.getActivity() != null) {
            int iLIZJ = C706770RhA.LIZJ(duetLayoutScene.getActivity());
            if (duetLayoutScene.D) {
                duetLayoutScene.E = f;
                duetLayoutScene.H.LJIILLIIL(0.5f, (-fFloatValue) / iLIZJ, 0, 0);
                duetLayoutScene.D = false;
            }
            float f2 = iLIZJ;
            duetLayoutScene.H.LJIILJJIL(0.5f, ((-fFloatValue) + f) / f2, 0.0f, (-(f - duetLayoutScene.E)) / f2, 1.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue == VEInfo.TE_INFO_RECORD_FOLLOW_SHOT_FIRST_FRAME_RENDER) {
            MapModeKtxKt.runOnUiThread(C2274291DtI.LJFF((RecordFollowingShootComponent) aLambdaS953S0100000_16.l0), 0L, new ALambdaS847S0100000_16((RecordFollowingShootComponent) aLambdaS953S0100000_16.l0, 507));
        } else if (iIntValue == VEInfo.TE_INFO_RECORD_FOLLOW_SHOT_PLAYING_TIMESTAMP) {
            DemonstrationContent demonstrationContent = ((RecordFollowingShootComponent) aLambdaS953S0100000_16.l0).f12481J;
            if (demonstrationContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("demonstrationContent");
                demonstrationContent = null;
            }
            if (demonstrationContent.getTotalDuration() != null) {
                RecordFollowingShootComponent recordFollowingShootComponent = (RecordFollowingShootComponent) aLambdaS953S0100000_16.l0;
                MapModeKtxKt.runOnUiThread(C2274291DtI.LJFF(recordFollowingShootComponent), 0L, new ALambdaS28S0100001_16(recordFollowingShootComponent, iIntValue2 / r0.longValue(), 2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object value) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof String) {
            ((IPerfStepMonitor.IBuilder) aLambdaS953S0100000_16.l0).param(key, (String) value);
        } else if (value instanceof Integer) {
            ((IPerfStepMonitor.IBuilder) aLambdaS953S0100000_16.l0).param(key, ((Number) value).intValue());
        } else if (value instanceof Long) {
            ((IPerfStepMonitor.IBuilder) aLambdaS953S0100000_16.l0).param(key, ((Number) value).longValue());
        } else if (value instanceof Double) {
            ((IPerfStepMonitor.IBuilder) aLambdaS953S0100000_16.l0).param(key, ((Number) value).doubleValue());
        } else {
            ((IPerfStepMonitor.IBuilder) aLambdaS953S0100000_16.l0).paramJsonString(key, value);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        C695500R9t t1 = (C695500R9t) obj;
        C695500R9t t2 = (C695500R9t) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBlur, animation BiFunction, t1 is ");
        sb.append(t1);
        sb.append(", t2 is ");
        sb.append(t2);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        int i2 = t1.LIZ;
        if (i2 != -1 && (i = t2.LIZ) != -1 && i2 == i && i2 == ((RecordRatioComponentV2) aLambdaS953S0100000_16.l0).f12504J) {
            return new C695500R9t(i2, t1.LIZIZ & t2.LIZIZ);
        }
        return new C695500R9t(-1, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        C695500R9t t1 = (C695500R9t) obj;
        C695500R9t t2 = (C695500R9t) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBlur, expand BiFunction, t1 is ");
        sb.append(t1);
        sb.append(", t2 is ");
        sb.append(t2);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        int i2 = t1.LIZ;
        if (i2 != -1 && (i = t2.LIZ) != -1 && i2 == i && i2 == ((PhotoSessionCompanions) aLambdaS953S0100000_16.l0).LJFF) {
            return new C695500R9t(i2, t1.LIZIZ & t2.LIZIZ);
        }
        return new C695500R9t(-1, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int i;
        C695500R9t t1 = (C695500R9t) obj;
        C695500R9t t2 = (C695500R9t) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBlur, shrink BiFunction, t1 is ");
        sb.append(t1);
        sb.append(", t2 is ");
        sb.append(t2);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        int i2 = t1.LIZ;
        if (i2 != -1 && (i = t2.LIZ) != -1 && i2 == i && i2 == ((PhotoSessionCompanions) aLambdaS953S0100000_16.l0).LJFF) {
            return new C695500R9t(i2, t1.LIZIZ & t2.LIZIZ);
        }
        return new C695500R9t(-1, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Drawable drawable;
        Resources resources;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C0R36 it = (C0R36) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        DuxTextView duxTextView = ((ScanBottomHintScene) aLambdaS953S0100000_16.l0).d;
        if (duxTextView != null) {
            duxTextView.setText(it.LIZ);
        }
        ScanBottomHintScene scanBottomHintScene = (ScanBottomHintScene) aLambdaS953S0100000_16.l0;
        DuxTextView duxTextView2 = scanBottomHintScene.d;
        ViewGroup.LayoutParams layoutParams = null;
        if (duxTextView2 != null) {
            Context sceneContext = scanBottomHintScene.getSceneContext();
            if (sceneContext != null && (resources = sceneContext.getResources()) != null) {
                drawable = resources.getDrawable(R.drawable.__res_0x7f080d18);
            } else {
                drawable = null;
            }
            duxTextView2.setBackground(drawable);
        }
        ScanBottomHintScene scanBottomHintScene2 = (ScanBottomHintScene) aLambdaS953S0100000_16.l0;
        scanBottomHintScene2.k = true;
        DuxTextView duxTextView3 = scanBottomHintScene2.d;
        if (duxTextView3 != null) {
            layoutParams = duxTextView3.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            ScanBottomHintScene scanBottomHintScene3 = (ScanBottomHintScene) aLambdaS953S0100000_16.l0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            DuxTextView duxTextView4 = scanBottomHintScene3.d;
            if (duxTextView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView4, marginLayoutParams);
            }
        }
        final ScanBottomHintScene scanBottomHintScene4 = (ScanBottomHintScene) aLambdaS953S0100000_16.l0;
        DuxTextView duxTextView5 = scanBottomHintScene4.d;
        if (duxTextView5 != null) {
            TimonTransmit.android_view_View_postDelayed(duxTextView5, new Runnable() { // from class: X.0R0y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ScanBottomHintScene scanBottomHintScene5 = scanBottomHintScene4;
                    DuxTextView duxTextView6 = scanBottomHintScene5.d;
                    if (duxTextView6 != null) {
                        duxTextView6.setText(scanBottomHintScene5.i);
                    }
                    scanBottomHintScene4.LLJJIJIIJIL();
                }
            }, 2000L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        if (zBooleanValue && !ScanUiHintStyleExp.LIZIZ) {
            TextView textView = ((ScanTitleScene) aLambdaS953S0100000_16.l0).i;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = ((ScanTitleScene) aLambdaS953S0100000_16.l0).j;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else {
            TextView textView3 = ((ScanTitleScene) aLambdaS953S0100000_16.l0).i;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = ((ScanTitleScene) aLambdaS953S0100000_16.l0).j;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        String text = (String) obj;
        String icon = (String) obj2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        CommonItemView commonItemView = ((ImagesPublishFragment) aLambdaS953S0100000_16.l0).q;
        CommonItemView commonItemView2 = null;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("declareItem");
            commonItemView = null;
        }
        commonItemView.setLeftText(text);
        CommonItemView commonItemView3 = ((ImagesPublishFragment) aLambdaS953S0100000_16.l0).q;
        if (commonItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("declareItem");
        } else {
            commonItemView2 = commonItemView3;
        }
        commonItemView2.getTvwLeft().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((ImagesPublishFragment) aLambdaS953S0100000_16.l0).requireContext(), R.color.__res_0x7f06103a));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        RecordFrameStageModel recordFrameStageModel;
        ((Boolean) obj).booleanValue();
        Effect effect = (Effect) obj2;
        ShortVideoContext shortVideoContext = ((MainRecordRootScene) aLambdaS953S0100000_16.l0).getShortVideoContext();
        if (shortVideoContext != null && effect != null) {
            String effect_id = effect.getEffect_id();
            String original_effect_id = effect.getOriginal_effect_id();
            C0RQW c0rqw = C0RQW.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[markDownloadPropEndTime] effect_id: ");
            sb.append(effect_id);
            sb.append(", effect_origin_id: ");
            sb.append(original_effect_id);
            sb.append(", targetEffectId: ");
            sb.append(RecordFrameStageUtils.LIZ);
            ToolsLogUtil.d(c0rqw, StringBuilderCache.release(sb));
            if (((effect_id.length() > 0 && Intrinsics.areEqual(effect_id, RecordFrameStageUtils.LIZ)) || (original_effect_id != null && original_effect_id.length() != 0 && Intrinsics.areEqual(original_effect_id, RecordFrameStageUtils.LIZ))) && (recordFrameStageModel = shortVideoContext.getEditReportModel().getRecordFrameStageModel()) != null) {
                recordFrameStageModel.setDownloadPropEndTime(System.currentTimeMillis());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        UI it = (UI) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            if (it instanceof C0R30) {
                ((UiComponent) aLambdaS953S0100000_16.l0).B0();
            } else {
                ((UiComponent) aLambdaS953S0100000_16.l0).A0();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ui_component.UiComponent$onCreate$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Throwable cause = th.getCause();
            if (cause != null) {
                ExceptionsKt__ExceptionsKt.stackTraceToString(cause);
            }
            Lazy<Handler> lazy = UiComponent.e;
            UiComponent.e.getValue().post(new Runnable() { // from class: X.0R2t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    throw th;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout layout = ((EditGestureScene) aLambdaS953S0100000_16.l0).a.getRootView();
        float fFloatValue = ((Number) it.getFirst()).floatValue();
        long jLongValue = ((Number) it.getSecond()).longValue();
        Intrinsics.checkNotNullParameter(layout, "layout");
        layout.animate().translationY(fFloatValue).setDuration(jLongValue).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (videoPublishEditModel != null) {
            DraftPreviewBottomScene draftPreviewBottomScene = (DraftPreviewBottomScene) aLambdaS953S0100000_16.l0;
            draftPreviewBottomScene.g = videoPublishEditModel;
            InterfaceC744470T2c interfaceC744470T2cLJIIZILJ = C2268221DjV.LIZ().LJIIZILJ();
            Object value = draftPreviewBottomScene.i.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (interfaceC744470T2cLJIIZILJ.LJJJIL(videoPublishEditModel, (IFamiliarToolsServiceProxy) value)) {
                View view = draftPreviewBottomScene.c;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                View view2 = draftPreviewBottomScene.c;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
            LinearLayout linearLayout = draftPreviewBottomScene.e;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int iLIZ;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorToolbar toolBar;
        Integer exposedCount;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        C729640Scx c729640Scx = C729640Scx.LIZ;
        ObjectContainer objectContainer = (ObjectContainer) aLambdaS953S0100000_16.l0;
        c729640Scx.getClass();
        Object objLJII = objectContainer.LJII(null, CreationData.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        FeatureConfig featureConfig = ((CreationData) objLJII).getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (toolBar = feature.getToolBar()) != null && (exposedCount = toolBar.getExposedCount()) != null) {
            if (!zBooleanValue) {
                iIntValue = exposedCount.intValue();
            }
        } else if (!C729640Scx.LIZIZ) {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        } else if (!zBooleanValue) {
            if (ToolbarOptimizeEditMaxItemCount.LIZ() <= 2) {
                iLIZ = 8;
            } else {
                iLIZ = ToolbarOptimizeEditMaxItemCount.LIZ();
            }
            if (iIntValue <= 0) {
                iIntValue = 0;
            } else if (iIntValue >= 3) {
                iIntValue = iIntValue <= iLIZ ? iIntValue - 1 : iLIZ;
            }
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout layout = ((com.ss.android.ugc.gamora.editor.gesture.EditGestureScene) aLambdaS953S0100000_16.l0).a.getRootView();
        float fFloatValue = ((Number) it.getFirst()).floatValue();
        long jLongValue = ((Number) it.getSecond()).longValue();
        Intrinsics.checkNotNullParameter(layout, "layout");
        layout.animate().translationY(fFloatValue).setDuration(jLongValue).start();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0R39] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0R38] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) throws Resources.NotFoundException {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List<C2187001Abn> it = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isEmpty()) {
            final ProfileNaviOnboardingFragment profileNaviOnboardingFragment = (ProfileNaviOnboardingFragment) aLambdaS953S0100000_16.l0;
            C0R3A c0r3aUV = profileNaviOnboardingFragment.uV();
            if (c0r3aUV == null) {
                c0r3aUV = new C0R3A(new InterfaceC1272404rf() { // from class: X.0R39
                    @Override // X.InterfaceC1272404rf
                    public final void LIZ(C2187001Abn starterAvatar, int i) {
                        Intrinsics.checkNotNullParameter(starterAvatar, "starterAvatar");
                        profileNaviOnboardingFragment.wV().gl1(starterAvatar, i);
                    }
                });
                RecyclerView recyclerView = (RecyclerView) profileNaviOnboardingFragment._$_findCachedViewById(R.id.rzh);
                if (recyclerView != null) {
                    recyclerView.setLayoutManager(new GridLayoutManager(profileNaviOnboardingFragment.getActivity(), 4));
                }
                RecyclerView recyclerView2 = (RecyclerView) profileNaviOnboardingFragment._$_findCachedViewById(R.id.rzh);
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(c0r3aUV);
                }
            }
            c0r3aUV.c = it;
            c0r3aUV.notifyDataSetChanged();
            final ProfileNaviOnboardingFragment profileNaviOnboardingFragment2 = (ProfileNaviOnboardingFragment) aLambdaS953S0100000_16.l0;
            C0RH9 c0rh9VV = profileNaviOnboardingFragment2.vV();
            if (c0rh9VV == null) {
                c0rh9VV = new C0RH9(new C0RHB() { // from class: X.0R38
                    @Override // X.C0RHB
                    public final void onLoad() {
                        ProfileNaviOnboardingFragment profileNaviOnboardingFragment3 = profileNaviOnboardingFragment2;
                        if (!profileNaviOnboardingFragment3.f) {
                            C2186491Aay c2186491Aay = profileNaviOnboardingFragment3.e;
                            if (c2186491Aay != null) {
                                c2186491Aay.LIZ();
                            }
                            profileNaviOnboardingFragment3.f = true;
                        }
                        if (profileNaviOnboardingFragment3._$_findCachedViewById(R.id.uz6).getVisibility() != 0) {
                            ((ImageView) profileNaviOnboardingFragment3._$_findCachedViewById(R.id.uz6)).setVisibility(0);
                        }
                    }
                });
                ((ViewPager) profileNaviOnboardingFragment2._$_findCachedViewById(R.id.rzi)).setAdapter(c0rh9VV);
                ((ViewPager) profileNaviOnboardingFragment2._$_findCachedViewById(R.id.rzi)).addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0R37
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        profileNaviOnboardingFragment2.wV().fl1(i);
                        if (i != 0) {
                            ((TextView) profileNaviOnboardingFragment2._$_findCachedViewById(R.id.rzg)).setText(profileNaviOnboardingFragment2.getString(R.string.__res_0x7f116fc3));
                        } else {
                            ((TextView) profileNaviOnboardingFragment2._$_findCachedViewById(R.id.rzg)).setText(profileNaviOnboardingFragment2.getString(R.string.__res_0x7f116fc5));
                        }
                        EventHelper.LIZ.onEvent("choose_initial_avatar", null);
                    }
                });
            }
            c0rh9VV.b = it;
            c0rh9VV.notifyDataSetChanged();
            ((ProfileNaviOnboardingFragment) aLambdaS953S0100000_16.l0).wV().fl1(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Triple it = (Triple) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        EditStickerPanelScene editStickerPanelScene = (EditStickerPanelScene) aLambdaS953S0100000_16.l0;
        String shootWay = editStickerPanelScene.LLJLLIL().getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        String strLJIJJ = VideoPublishEditModelExtKt.LJIJJ(editStickerPanelScene.LLJLLIL());
        String strLJIL = VideoPublishEditModelExtKt.LJIL(editStickerPanelScene.LLJLLIL());
        String creationId = editStickerPanelScene.LLJLLIL().getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        CustomStickerMobHelper.LIZLLL(shootWay, strLJIJJ, strLJIL, str, "sticker_panel_hot", null);
        CustomStickerUtils.LIZ(editStickerPanelScene.getActivity(), (Effect) it.getFirst(), ((Boolean) it.getThird()).booleanValue(), new ShortVideoCommonParams(editStickerPanelScene.LLJLLIL().getEditReportModel().getShootWay(), VideoPublishEditModelExtKt.LJIJJ(editStickerPanelScene.LLJLLIL()), VideoPublishEditModelExtKt.LJIL(editStickerPanelScene.LLJLLIL()), editStickerPanelScene.LLJLLIL().getEditContextModel().getCreationId(), null, null, null, "sticker_panel_hot", null, null, null, null, null, null, 16240), new ALambdaS847S0100000_16(editStickerPanelScene, 1148));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        SimpleDraweeView imageView;
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) ((LinkedHashMap) ((SimpleModeTitleBarScene) aLambdaS953S0100000_16.l0).v).get(1);
        if ((view instanceof C677770QbU) && (imageView = ((C677770QbU) view).getImageView()) != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator duration = ObjectAnimator.ofFloat(imageView, (Property<SimpleDraweeView, Float>) View.ROTATION, 0.0f, -30.0f, 0.0f, 40.0f, 0.0f).setDuration(800L);
            duration.setStartDelay(200L);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(imageView, (Property<SimpleDraweeView, Float>) View.ROTATION, 0.0f, -30.0f, 0.0f, 40.0f, 0.0f).setDuration(800L);
            duration2.setStartDelay(800L);
            animatorSet.play(duration2).after(duration);
            animatorSet.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) ((LinkedHashMap) ((StoryEditToolbarScene) aLambdaS953S0100000_16.l0).v).get(1);
        if (view instanceof C677770QbU) {
            SimpleDraweeView imageView = ((C677770QbU) view).getImageView();
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator duration = ObjectAnimator.ofFloat(imageView, (Property<SimpleDraweeView, Float>) View.ROTATION, 0.0f, -25.0f, 25.0f, 0.0f).setDuration(600L);
            duration.setStartDelay(200L);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(imageView, (Property<SimpleDraweeView, Float>) View.ROTATION, 0.0f, -25.0f, 25.0f, 0.0f).setDuration(600L);
            duration2.setStartDelay(500L);
            duration.setInterpolator(new InterpolatorC699070RNm(0.25f, 0.1f, 0.25f, 1.0f));
            duration2.setInterpolator(new InterpolatorC699070RNm(0.25f, 0.1f, 0.25f, 1.0f));
            animatorSet.play(duration2).after(duration);
            animatorSet.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        final ScanBEFViewScene scanBEFViewScene = (ScanBEFViewScene) aLambdaS953S0100000_16.l0;
        ((InterfaceC698430RLa) scanBEFViewScene.i.getValue(scanBEFViewScene, ScanBEFViewScene.n[3])).log();
        C697550RHq.LIZ.d("scan-BEF", "initBEFView");
        Pair pair = TuplesKt.to(1080, 1920);
        BEFView.Builder builderObtain = BEFView.Builder.obtain();
        builderObtain.setRenderSize(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        builderObtain.setFPS(30.0d);
        builderObtain.setFitMode(BEFView.FitMode.FILL_SCREEN);
        BEFView bEFViewBuild = builderObtain.build(scanBEFViewScene.getSceneContext());
        scanBEFViewScene.d = bEFViewBuild;
        if (bEFViewBuild != null) {
            bEFViewBuild.setStickerPath(it);
        }
        scanBEFViewScene.e = it;
        BEFView bEFView = scanBEFViewScene.d;
        if (bEFView != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bEFView, layoutParams);
        }
        BEFView bEFView2 = scanBEFViewScene.d;
        if (bEFView2 != null) {
            bEFView2.setOpaque(false);
        }
        View view = scanBEFViewScene.getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view).addView(scanBEFViewScene.d);
        BEFView bEFView3 = scanBEFViewScene.d;
        if (bEFView3 != null) {
            bEFView3.addMessageListener(new BEFView.MessageListener() { // from class: X.0R1m
                @Override // com.bef.effectsdk.view.BEFView.MessageListener
                public final void onMessageReceived(long j, long j2, long j3, String str) {
                    ScanBEFViewScene scanBEFViewScene2 = scanBEFViewScene;
                    C680150QfK c680150QfK = scanBEFViewScene2.g;
                    KProperty<?>[] kPropertyArr = ScanBEFViewScene.n;
                    if (!((C0R17) c680150QfK.getValue(scanBEFViewScene2, kPropertyArr[1])).Ft() && j != 50103) {
                        return;
                    }
                    if (j != 50105) {
                        ScanBEFViewScene scanBEFViewScene3 = scanBEFViewScene;
                        ((InterfaceC698430RLa) scanBEFViewScene3.i.getValue(scanBEFViewScene3, kPropertyArr[3])).log();
                        C697550RHq c697550RHq = C697550RHq.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receive id: ");
                        sb.append(j);
                        sb.append(" , arg: ");
                        sb.append(str);
                        c697550RHq.d("scan-BEF", StringBuilderCache.release(sb));
                    }
                    ScanBEFViewScene scanBEFViewScene4 = scanBEFViewScene;
                    scanBEFViewScene4.getClass();
                    if (j != 50101) {
                        String str2 = ProfileManager.VERSION;
                        if (j == 50102) {
                            scanBEFViewScene4.LLJJIJIL(50001, "");
                            scanBEFViewScene4.LLJJIJIL(50007, ProfileManager.VERSION);
                            if (Intrinsics.areEqual(((C0R17) scanBEFViewScene4.g.getValue(scanBEFViewScene4, kPropertyArr[1])).M91().LIZLLL(), Boolean.TRUE)) {
                                str2 = "0";
                            }
                            scanBEFViewScene4.LLJJIJIL(50006, str2);
                        } else if (j == 50103) {
                            scanBEFViewScene4.LLJJIJIIJIL(Intrinsics.areEqual(str, ProfileManager.VERSION));
                        }
                    }
                    InterfaceC693330R1k interfaceC693330R1k = scanBEFViewScene4.b;
                    if (interfaceC693330R1k != null) {
                        interfaceC693330R1k.LIZ(j, str);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$65(kotlin.jvm.internal.ALambdaS953S0100000_16 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.effectmanager.effect.model.Effect r4 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r4
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r0.getShortVideoContext()
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.U6
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera r0 = r0.getPageCamera()
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera r0 = r0.getFeature()
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect r0 = r0.getEffect()
            if (r0 == 0) goto L89
            java.lang.Boolean r1 = r0.getAutoApplyEffectWithEnterMethod()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L37:
            r2 = 2
            java.lang.String r1 = "auto_open"
            if (r0 == 0) goto L54
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r0.getShortVideoContext()
            boolean r0 = r0.U
            if (r0 == 0) goto L4f
        L4e:
            r2 = 1
        L4f:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            return r0
        L54:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r0.getShortVideoContext()
            boolean r0 = X.C0RE4.LJIIIZ(r0)
            if (r0 == 0) goto L65
            if (r4 != 0) goto L65
            goto L4e
        L65:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 != 0) goto L4f
            java.lang.String r0 = "click_tap"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L4f
            java.lang.String r0 = "recover"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L4f
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r0.getShortVideoContext()
            boolean r0 = r0.U
            if (r0 != 0) goto L4e
            r2 = -1
            goto L4f
        L89:
            r0 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS953S0100000_16.invoke$65(kotlin.jvm.internal.ALambdaS953S0100000_16, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        List<C733480Sj9> listEmptyList;
        List positions = (List) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(positions, "positions");
        List listSorted = CollectionsKt___CollectionsKt.sorted(positions);
        ArrayList arrayList = new ArrayList();
        List<String> listLJJII = CreationReviewerExtKt.LJJII(((InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0).getCreationData());
        if (listLJJII != null || (listLJJII = CreationReviewerExtKt.LJJIIJZLJL(((InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0).getCreationData())) != null) {
            InfiniQuickSaveComponent infiniQuickSaveComponent = (InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0;
            Iterator it = listSorted.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue >= 0 && iIntValue < listLJJII.size()) {
                    arrayList.add(listLJJII.get(iIntValue));
                }
            }
            SaveLocalModel saveLocalModel = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
            if (saveLocalModel != null) {
                saveLocalModel.setAiSelectedSaveList(arrayList);
            }
            InterfaceC756950Tfu interfaceC756950TfuVd0 = infiniQuickSaveComponent.vd0();
            CreationData creationData = infiniQuickSaveComponent.getCreationData();
            List<InterfaceC741680SwN> listLJJIJLIJ = infiniQuickSaveComponent.vd0().LJJIJLIJ();
            InfiniSaveLocalType infiniSaveLocalType = InfiniSaveLocalType.NORMAL;
            Pair pair = TuplesKt.to(Integer.valueOf(infiniQuickSaveComponent.ik().k20().width()), Integer.valueOf(infiniQuickSaveComponent.ik().k20().height()));
            C0SZ4 infoStickerApi = infiniQuickSaveComponent.Bg1().hf0().getInfoStickerApi();
            if (infoStickerApi == null || (listEmptyList = infoStickerApi.b60()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            infiniQuickSaveComponent.A0(new C679730Qee(interfaceC756950TfuVd0, creationData, listLJJIJLIJ, infiniSaveLocalType, pair, listEmptyList), str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        List<C733480Sj9> listEmptyList;
        List positions = (List) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(positions, "positions");
        List listSorted = CollectionsKt___CollectionsKt.sorted(positions);
        ArrayList arrayList = new ArrayList();
        InfiniQuickSaveComponent infiniQuickSaveComponent = (InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0;
        Iterator it = listSorted.iterator();
        while (it.hasNext()) {
            arrayList.add(infiniQuickSaveComponent.vd0().LJJIJLIJ().get(((Number) it.next()).intValue()));
        }
        InterfaceC756950Tfu interfaceC756950TfuVd0 = ((InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0).vd0();
        CreationData creationData = ((InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0).getCreationData();
        InfiniSaveLocalType infiniSaveLocalType = InfiniSaveLocalType.NORMAL;
        Pair pair = TuplesKt.to(Integer.valueOf(((InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0).ik().k20().width()), Integer.valueOf(((InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0).ik().k20().height()));
        C0SZ4 infoStickerApi = ((InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0).Bg1().hf0().getInfoStickerApi();
        if (infoStickerApi == null || (listEmptyList = infoStickerApi.b60()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ((InfiniQuickSaveComponent) aLambdaS953S0100000_16.l0).A0(new C679730Qee(interfaceC756950TfuVd0, creationData, arrayList, infiniSaveLocalType, pair, listEmptyList), str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        int iLJII;
        int iLJII2;
        String name;
        C1367860laf c1367860laf;
        C1367860laf c1367860laf2;
        boolean z;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        FilterBean it = (FilterBean) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        EditFilterIndicatorScene editFilterIndicatorScene = (EditFilterIndicatorScene) aLambdaS953S0100000_16.l0;
        boolean z2 = ((EditFilterIndicatorViewModel) editFilterIndicatorScene.c.getValue()).a;
        boolean z3 = ((EditFilterIndicatorViewModel) ((EditFilterIndicatorScene) aLambdaS953S0100000_16.l0).c.getValue()).b;
        boolean z4 = ((EditFilterIndicatorViewModel) ((EditFilterIndicatorScene) aLambdaS953S0100000_16.l0).c.getValue()).c;
        FilterBean filterBean = editFilterIndicatorScene.f;
        if (filterBean != null && (iLJII = C0SYF.LJII(filterBean, editFilterIndicatorScene.b.LJIIL())) != (iLJII2 = C0SYF.LJII(it, editFilterIndicatorScene.b.LJIIL()))) {
            EffectCategoryResponse effectCategoryResponseLIZ = C0SYF.LIZ(filterBean, editFilterIndicatorScene.b.LJIIL());
            String name2 = null;
            if (effectCategoryResponseLIZ != null) {
                name = effectCategoryResponseLIZ.getName();
            } else {
                name = null;
            }
            EffectCategoryResponse effectCategoryResponseLIZ2 = C0SYF.LIZ(it, editFilterIndicatorScene.b.LJIIL());
            if (effectCategoryResponseLIZ2 != null) {
                name2 = effectCategoryResponseLIZ2.getName();
            }
            if (z4) {
                CompositeFilterIndicator compositeFilterIndicator = (CompositeFilterIndicator) editFilterIndicatorScene.d.getValue();
                if (z2) {
                    c1367860laf = new C1367860laf("", "");
                } else {
                    String name3 = filterBean.getName();
                    if (name3 == null) {
                        name3 = "";
                    }
                    if (!editFilterIndicatorScene.g) {
                        name = "";
                    }
                    c1367860laf = new C1367860laf(name3, name);
                }
                if (z3) {
                    String name4 = it.getName();
                    if (name4 == null) {
                        name4 = "";
                    }
                    if (!editFilterIndicatorScene.g) {
                        name2 = "";
                    }
                    c1367860laf2 = new C1367860laf(name4, name2);
                } else {
                    c1367860laf2 = new C1367860laf("", "");
                }
                if (iLJII < iLJII2) {
                    z = true;
                } else {
                    z = false;
                }
                compositeFilterIndicator.LIZ(c1367860laf, c1367860laf2, z);
            }
            editFilterIndicatorScene.f = it;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        C0RMJ c0rmj;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C0R1K c0r1k = (C0R1K) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((EditMusicComponent) aLambdaS953S0100000_16.l0).D0().getEditMusicModel().setEditMusicFrom("none");
        if (c0r1k != null) {
            AVMusic aVMusic = (AVMusic) c0r1k.LIZ;
            if (aVMusic == null) {
                C0RMJ c0rmj2 = (C0RMJ) ((EditMusicComponent) aLambdaS953S0100000_16.l0).f13853t.getValue();
                if (c0rmj2 != null) {
                    c0rmj2.FA();
                }
            } else {
                String str = aVMusic.mid;
                if (str != null && str.length() != 0) {
                    C0RMJ c0rmj3 = (C0RMJ) ((EditMusicComponent) aLambdaS953S0100000_16.l0).f13853t.getValue();
                    if (c0rmj3 != null && c0rmj3.Du() && (c0rmj = (C0RMJ) ((EditMusicComponent) aLambdaS953S0100000_16.l0).f13853t.getValue()) != null) {
                        Intrinsics.checkNotNullExpressionValue(((EditMusicComponent) aLambdaS953S0100000_16.l0).h.requireActivity(), "requireActivity(...)");
                        new C836090WkG(aVMusic.mid, aVMusic.coverMedium, aVMusic.musicName, aVMusic.authorName, 0, 33);
                        AFLambdaS371S0000000_16.get$arr$(524);
                        c0rmj.Tq0();
                    }
                } else {
                    C0RMJ c0rmj4 = (C0RMJ) ((EditMusicComponent) aLambdaS953S0100000_16.l0).f13853t.getValue();
                    if (c0rmj4 != null) {
                        c0rmj4.FA();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS953S0100000_16 aLambdaS953S0100000_16, Object obj, Object obj2) {
        C0RBT c0rbtDe;
        C431470GpC<Boolean> c431470GpCSB;
        C533890Kq0 effectSDKMessage = (C533890Kq0) obj2;
        Intrinsics.checkNotNullParameter(effectSDKMessage, "effectSDKMessage");
        if (effectSDKMessage.LIZIZ == ((int) QRCodeArg1.RECEIVE_RESULT.getValue())) {
            ScanQRCodeComponent scanQRCodeComponent = (ScanQRCodeComponent) aLambdaS953S0100000_16.l0;
            C690530Qw4 c690530Qw4 = scanQRCodeComponent.f;
            KProperty<Object>[] kPropertyArr = ScanQRCodeComponent.o;
            InterfaceC692550QzK interfaceC692550QzK = (InterfaceC692550QzK) c690530Qw4.getValue(scanQRCodeComponent, kPropertyArr[3]);
            if (interfaceC692550QzK != null && (c431470GpCSB = interfaceC692550QzK.SB()) != null) {
                c431470GpCSB.LJI(Boolean.FALSE);
            }
            if (effectSDKMessage.LIZJ == 1) {
                ScanQRCodeComponent scanQRCodeComponent2 = (ScanQRCodeComponent) aLambdaS953S0100000_16.l0;
                C698690RMa c698690RMa = new AbstractC686590Qpi() { // from class: X.0RMa
                };
                scanQRCodeComponent2.getClass();
                Intrinsics.checkNotNullParameter(c698690RMa, "<set-?>");
                scanQRCodeComponent2.h = c698690RMa;
                ((ScanQRCodeComponent) aLambdaS953S0100000_16.l0).getClass();
                ScanQRCodeComponent scanQRCodeComponent3 = (ScanQRCodeComponent) aLambdaS953S0100000_16.l0;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ((ScanQRCodeComponent) aLambdaS953S0100000_16.l0).getClass();
                long j = jUptimeMillis - 0;
                scanQRCodeComponent3.getClass();
                CukaieManifest.LJFF().i("ScanMonitorImpl monitorScanQRCodeDuration: duration = " + j);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", String.valueOf(j));
                    TerminalMonitor.monitorStatusRate("scan_rate", 0, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.qr.im.sca35", "moscaqrcoddu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                ((ScanQRCodeComponent) aLambdaS953S0100000_16.l0).s0(effectSDKMessage.LIZLLL, false);
            } else {
                C0RMU.LIZ("ScanQRCodeComponent effect handle scan qr code failed! please retry!");
                ScanQRCodeComponent scanQRCodeComponent4 = (ScanQRCodeComponent) aLambdaS953S0100000_16.l0;
                scanQRCodeComponent4.getClass();
                if (!Intrinsics.areEqual(scanQRCodeComponent4.h, new AbstractC686590Qpi() { // from class: X.0RMW
                }) && !Intrinsics.areEqual(scanQRCodeComponent4.h, new AbstractC686590Qpi() { // from class: X.0RMY
                }) && !Intrinsics.areEqual(scanQRCodeComponent4.h, C0RMX.LIZ) && !Intrinsics.areEqual(scanQRCodeComponent4.h, new AbstractC686590Qpi() { // from class: X.0RMZ
                })) {
                    scanQRCodeComponent4.h = new AbstractC686590Qpi() { // from class: X.0RMZ
                    };
                    QRCodeEffectBridgeManager qRCodeEffectBridgeManager = scanQRCodeComponent4.g;
                    if (qRCodeEffectBridgeManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("effectBridgeManager");
                        qRCodeEffectBridgeManager = null;
                    }
                    qRCodeEffectBridgeManager.getClass();
                    long value = QRCodeArg1.CONTROL_SCAN.getValue();
                    long value2 = QRCodeArg2.STOP_SCAN.getValue();
                    ((C0R1H) qRCodeEffectBridgeManager.b.getValue(qRCodeEffectBridgeManager, QRCodeEffectBridgeManager.e[0])).l0().getEffectController().LIZJ(MessageConstant.CommandId.COMMAND_UNREGISTER, value, value2, "");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("QRCodeEffectBridgeManager sendMsgToEffect msgID = ");
                    sb.append(value);
                    sb.append(", arg2 = ");
                    sb.append(value2);
                    sb.append(" msg = ");
                    sb.append("");
                    C0RMU.LIZ(StringBuilderCache.release(sb));
                    InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) scanQRCodeComponent4.c.getValue(scanQRCodeComponent4, kPropertyArr[0]);
                    if (interfaceC688630Qt0 != null && (c0rbtDe = interfaceC688630Qt0.De()) != null) {
                        c0rbtDe.LIZIZ();
                    }
                    C0RMU.LIZ("ScanQRCodeComponent stop scan");
                }
                ScanQRCodeComponent scanQRCodeComponent5 = (ScanQRCodeComponent) aLambdaS953S0100000_16.l0;
                C0RMY c0rmy = new AbstractC686590Qpi() { // from class: X.0RMY
                };
                scanQRCodeComponent5.getClass();
                Intrinsics.checkNotNullParameter(c0rmy, "<set-?>");
                scanQRCodeComponent5.h = c0rmy;
            }
        }
        return Unit.INSTANCE;
    }
}
