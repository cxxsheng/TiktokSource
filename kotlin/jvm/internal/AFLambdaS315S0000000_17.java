package kotlin.jvm.internal;

import O.O;
import X.AbstractC1380720lvP;
import X.AbstractC732600Shj;
import X.C0GOU;
import X.C0GU1;
import X.C0GYQ;
import X.C0RXL;
import X.C0S1Y;
import X.C0S23;
import X.C0S78;
import X.C0SAC;
import X.C0SET;
import X.C0SEU;
import X.C0SFO;
import X.C0SFP;
import X.C0SIH;
import X.C0SII;
import X.C0SIJ;
import X.C0SIK;
import X.C0SIL;
import X.C0SJ0;
import X.C0SJ1;
import X.C0SJ2;
import X.C0SJ4;
import X.C0SJL;
import X.C0SJM;
import X.C0SJO;
import X.C0SKW;
import X.C0SNN;
import X.C0SO6;
import X.C0SOA;
import X.C0SP9;
import X.C0SQT;
import X.C0SQX;
import X.C0SR7;
import X.C0SU0;
import X.C0SUE;
import X.C0SW1;
import X.C0SW2;
import X.C0SWB;
import X.C0SWH;
import X.C0SXH;
import X.C0SYK;
import X.C0SZW;
import X.C0SZX;
import X.C0T1B;
import X.C0T1D;
import X.C0T1E;
import X.C0T1T;
import X.C0T30;
import X.C0T31;
import X.C0T32;
import X.C0T34;
import X.C0T36;
import X.C0T3P;
import X.C1278530jGa;
import X.C1371380lgL;
import X.C1380740lvR;
import X.C1534980pwD;
import X.C192338106j;
import X.C19785612Mp;
import X.C2182381AMn;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C417990GKk;
import X.C418590GMs;
import X.C420620GUn;
import X.C470960ISd;
import X.C694510R5y;
import X.C696380RDd;
import X.C706850RhI;
import X.C713920Rsh;
import X.C714030Rss;
import X.C714600Rtn;
import X.C714710Rty;
import X.C714890RuG;
import X.C715650RvU;
import X.C716340Rwb;
import X.C716980Rxd;
import X.C717000Rxf;
import X.C717010Rxg;
import X.C717400RyJ;
import X.C719250S3c;
import X.C721980SDp;
import X.C723210SIi;
import X.C723340SIv;
import X.C723350SIw;
import X.C723360SIx;
import X.C723370SIy;
import X.C723380SIz;
import X.C724510SNi;
import X.C724910SOw;
import X.C725000SPf;
import X.C725150SPu;
import X.C725230SQc;
import X.C725500SRd;
import X.C726010STc;
import X.C728440Sb1;
import X.C728450Sb2;
import X.C728540SbB;
import X.C728610SbI;
import X.C728670SbO;
import X.C728680SbP;
import X.C728690SbQ;
import X.C728700SbR;
import X.C728790Sba;
import X.C729010Sbw;
import X.C730310Se2;
import X.C730780Sen;
import X.C732330ShI;
import X.C733290Siq;
import X.C733480Sj9;
import X.C734710Sl8;
import X.C737340SpN;
import X.C738060SqX;
import X.C739450Ssm;
import X.C740200Stz;
import X.C740360SuF;
import X.C743850Szs;
import X.C744230T1e;
import X.C826260WMr;
import X.InterfaceC1113840eyx;
import X.InterfaceC2259851DQm;
import X.InterfaceC429700GmL;
import X.InterfaceC712150Rpq;
import X.InterfaceC712470RqM;
import X.InterfaceC716880RxT;
import X.InterfaceC720600S8h;
import X.InterfaceC722160SEh;
import X.InterfaceC727070SXe;
import X.InterfaceC727310SYc;
import X.InterfaceC728710SbS;
import X.InterfaceC732810Si4;
import X.InterfaceC733730SjY;
import X.InterfaceC734980SlZ;
import X.InterfaceC736620SoD;
import X.InterfaceC736820SoX;
import X.InterfaceC737140Sp3;
import X.InterfaceC737310SpK;
import X.InterfaceC737620Spp;
import X.InterfaceC738250Sqq;
import X.InterfaceC739810StM;
import X.InterfaceC740980SvF;
import Y.AContinuationS666S0100000_17;
import Y.AObjectS155S0100000_17;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Throwables;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.asve.editor.NLEDropFrameParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.EditAutoLoadMusicUseLocalCloudConfig;
import com.ss.android.ugc.aweme.abtest.EditAutoLoadMusicUseRecomConfig;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSoundEffectTabs;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.android.ugc.aweme.adveditor.AdvanceEditorBottomBarConfigV2;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bitmap.ToolsBitmapServiceApi;
import com.ss.android.ugc.aweme.config.ImagePixelExp;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerString;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadMgr;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.editSticker.util.BooleanAsIntTypeAdapter;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingStatus;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.ktv.CustomSegmentInfo;
import com.ss.android.ugc.aweme.ktv.KtvEffectDownloadSettings;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.ktv.LyricsLineInfo;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.musicStream.MusicDownloadUseUrlKey;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService;
import com.ss.android.ugc.aweme.poi.anchor.recommend.IPoiFrameAPI;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.property.CreateEnableTemplate;
import com.ss.android.ugc.aweme.property.ImagePixelMaxSize32Bit;
import com.ss.android.ugc.aweme.publish.SkipExtractCoverConfig;
import com.ss.android.ugc.aweme.publish.SkipExtractCoverTaskSwitch;
import com.ss.android.ugc.aweme.serviceimpl.CreativeImageEditServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.EnableEditCreationNewCustomTag;
import com.ss.android.ugc.aweme.setting.KtvLETargetLufs;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.edit.EditDropFrameParamsExp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.NLEDraftBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.GrootStickerEditingLayout;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.view.PoiStickerHollowTextView;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniImageSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniInfoSticker;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.TextStickerService;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.sticker.delegate.impl.DefaultASVEEditorDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.impl.DefaultRecordPassThroughDataDelegate;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobInspirationApi;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListNetworkApi;
import com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerEditingLayout;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionStickerEditingLayout;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene;
import com.ss.android.ugc.aweme.tag.api.TagDataApi;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene;
import com.ss.android.ugc.aweme.tools.biz.effect.GenericEffectMessageScene;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.AdvKevaHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.ADVEditorBottomDisableFeatureConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.privoder.AdvanceEditorBottomBarCutConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.privoder.AdvanceEditorBottomBarEffectConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.privoder.AdvanceEditorBottomBarMusicConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.privoder.AdvanceEditorBottomBarSoundEffectConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.privoder.AdvanceEditorBottomBarStickerConfig;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipAnimatorDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEnableDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipLivePhotoDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipScaleAnimationDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipSpeedDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipVideoCompileInfoDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniVideoCompileInfo;
import com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelNetwork;
import com.ss.android.ugc.aweme.tools.ktv.utils.ReverberationDownloader;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.utils.AbiUtil;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.gamora.editor.CompileProbe;
import com.ss.android.ugc.gamora.editor.sticker.info.MobClickUtils;
import com.ss.android.ugc.gamora.editor.sticker.poi.effect.style.EffectPoiStyleManager;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.DefaultStickerInnerApiHolder;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EmptyEditStickerComponentV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.DefaultInfoStickerComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobHashTagNetworkApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.HashtagStickerOperationType;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.list.PoiStickerStyleCache;
import com.ss.android.ugc.tools.service.ICreativexLibApiModelService;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.utils.InterceptEnterOldEditPage;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.davinciresource.jni.DAVLogLevel;
import com.ss.ugc.android.davinciresource.jni.DAVLoggerListener;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.data.TextPanelTab;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.components.base.api.IAlbumService;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import com.ss.ugc.android.editor.track.utils.OrientationManager;
import com.ss.ugc.aweme.GrootInfoStruct;
import com.ss.ugc.aweme.GrootInteractionStickerStruct;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS136S0400000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class AFLambdaS315S0000000_17 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(457);
    public final int $t;

    public static AFLambdaS315S0000000_17 get$arr$(int i) {
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = (AFLambdaS315S0000000_17) arr$.get(i);
        if (aFLambdaS315S0000000_17 != null) {
            return aFLambdaS315S0000000_17;
        }
        arr$.compareAndSet(i, null, new AFLambdaS315S0000000_17(i));
        return (AFLambdaS315S0000000_17) arr$.get(i);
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
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            case 410:
                return invoke$410(this);
            case 411:
                return invoke$411(this);
            case 412:
                return invoke$412(this);
            case 413:
                return invoke$413(this);
            case 414:
                return invoke$414(this);
            case 415:
                return invoke$415(this);
            case 416:
                return invoke$416(this);
            case 417:
                return invoke$417(this);
            case 418:
                return invoke$418(this);
            case 419:
                return invoke$419(this);
            case 420:
                return invoke$420(this);
            case 421:
                return invoke$421(this);
            case 422:
                return invoke$422(this);
            case 423:
                return invoke$423(this);
            case 424:
                return invoke$424(this);
            case 425:
                return invoke$425(this);
            case 426:
                return invoke$426(this);
            case 427:
                return invoke$427(this);
            case 428:
                return invoke$428(this);
            case 429:
                return invoke$429(this);
            case 430:
                return invoke$430(this);
            case 431:
                return invoke$431(this);
            case 432:
                return invoke$432(this);
            case 433:
                return invoke$433(this);
            case 434:
                return invoke$434(this);
            case 435:
                return invoke$435(this);
            case 436:
                return invoke$436(this);
            case 437:
                return invoke$437(this);
            case 438:
                return invoke$438(this);
            case 439:
                return invoke$439(this);
            case 440:
                return invoke$440(this);
            case 441:
                return invoke$441(this);
            case 442:
                return invoke$442(this);
            case 443:
                return invoke$443(this);
            case 444:
                return invoke$444(this);
            case 445:
                return invoke$445(this);
            case 446:
                return invoke$446(this);
            case 447:
                return invoke$447(this);
            case 448:
                return invoke$448(this);
            case 449:
                return invoke$449(this);
            case 450:
                return invoke$450(this);
            case 451:
                return invoke$451(this);
            case 452:
                return invoke$452(this);
            case 453:
                return invoke$453(this);
            case 454:
                return invoke$454(this);
            case 455:
                return invoke$455(this);
            case 456:
                return invoke$456(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "test";
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "clip_edit_page";
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return C730780Sen.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "video_edit_page";
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "video_edit_page";
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "点位数据不足";
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "insertNewData: launchCheckLooper";
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "insertNewData: FingerUp";
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return C730780Sen.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "video_edit_page";
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS315S0000000_17(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C1534980pwD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C1534980pwD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC727310SYc() { // from class: X.0SxG
            @Override // X.InterfaceC727310SYc
            public final C740440SuN LJI() {
                return new C740440SuN();
            }

            @Override // X.InterfaceC727310SYc
            public final String LJII() {
                List<String> list = EffectPoiStyleManager.LIZ;
                Effect effect = EffectPoiStyleManager.LJII;
                if (effect != null) {
                    return effect.getUnzipPath();
                }
                return null;
            }

            @Override // X.InterfaceC727310SYc
            public final String LIZ(Effect effect) {
                return EffectPoiStyleManager.LIZ(effect);
            }

            @Override // X.InterfaceC727310SYc
            public final boolean LIZJ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return C739500Ssr.LJIILJJIL(effect);
            }

            @Override // X.InterfaceC727310SYc
            public final void LJIIIIZZ(InterfaceC727030SXa stickerModule) {
                Intrinsics.checkNotNullParameter(stickerModule, "stickerModule");
                if (stickerModule instanceof C1375450lmu) {
                    ((C1375450lmu) stickerModule).LJII = true;
                }
            }

            @Override // X.InterfaceC727310SYc
            public final void LJIIL(VideoPublishEditModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                VideoEditPageMobHelper.LJJJJLL(model, "click_text");
            }

            @Override // X.InterfaceC727310SYc
            public final void LJIILJJIL(InterfaceC727030SXa module) {
                Intrinsics.checkNotNullParameter(module, "module");
                if (module instanceof C1375450lmu) {
                    C1358050lKq.LIZ(((C1375450lmu) module).LIZ.getApplication()).getClass();
                    C1358050lKq.b = null;
                }
            }

            @Override // X.InterfaceC727310SYc
            public final boolean LJIIZILJ(FragmentActivity activity) {
                EditStickerAdaptApi editStickerAdaptApiBg1;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if ((activity instanceof VEVideoPublishEditActivity) && (editStickerAdaptApiBg1 = ((VEVideoPublishEditActivity) activity).N.Bg1()) != null) {
                    return editStickerAdaptApiBg1.LJJIJLIJ();
                }
                return false;
            }

            @Override // X.InterfaceC727310SYc
            public final boolean LJIJ(AppCompatActivity appCompatActivity) {
                InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
                C0SH6 lyricStickerApi;
                InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
                C0SH6 lyricStickerApi2;
                if (appCompatActivity instanceof VEVideoPublishEditActivity) {
                    VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) appCompatActivity;
                    EditStickerAdaptApi editStickerAdaptApiBg1 = vEVideoPublishEditActivity.N.Bg1();
                    if (editStickerAdaptApiBg1 != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiBg1.hf0()) != null && (lyricStickerApi = interfaceC737140Sp3Hf0.getLyricStickerApi()) != null && lyricStickerApi.jj1()) {
                        EditStickerAdaptApi editStickerAdaptApiBg12 = vEVideoPublishEditActivity.N.Bg1();
                        if (editStickerAdaptApiBg12 != null && (interfaceC737140Sp3Hf02 = editStickerAdaptApiBg12.hf0()) != null && (lyricStickerApi2 = interfaceC737140Sp3Hf02.getLyricStickerApi()) != null) {
                            lyricStickerApi2.hide();
                        }
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC727310SYc
            public final boolean LJJZ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                if (!C739500Ssr.LIZLLL(effect) && !C739500Ssr.LJIILLIIL(effect) && !C739500Ssr.LJIIJJI(effect) && !C739500Ssr.LJII(effect) && !C739500Ssr.LJIIIZ(effect)) {
                    if (C739500Ssr.LJI(effect) && !C739500Ssr.LJIJ(effect)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC727310SYc
            public final void LJIILIIL(FragmentActivity fragmentActivity) {
                List<String> list = EffectPoiStyleManager.LIZ;
                if (fragmentActivity != null) {
                    if (EffectPoiStyleManager.LJIIL == null) {
                        Context applicationContext = fragmentActivity.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        EffectPoiStyleManager.LJIIL = EffectPlatformExtension.LIZIZ(applicationContext, true, null);
                    }
                    C0GU1 c0gu1 = EffectPoiStyleManager.LJIIL;
                    Intrinsics.checkNotNull(c0gu1);
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prefetch start, threadName: ");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    C1G59.LIZLLL(c1776250wDM, "EffectPoiStyleManger", StringBuilderCache.release(sb));
                    c0gu1.LIZJ((List) EffectPoiStyleManager.LJIILIIL.getValue(), true, null, new IFetchEffectListListener() { // from class: X.0SxJ
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            EffectPoiStyleManager.LJII = null;
                            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("prefetch onFail, threadName: ");
                            sb2.append(ThreadMethodProxy.currentThread().getName());
                            C1G59.LJII(c1776250wDM2, "EffectPoiStyleManger", StringBuilderCache.release(sb2));
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(List<Effect> list2) {
                            String unzipPath;
                            Effect effect;
                            String unzipPath2;
                            List<Effect> list3 = list2;
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            if (list3 != null) {
                                for (Effect effect2 : list3) {
                                    EffectPoiStyleManager.LIZJ(effect2);
                                    if (Intrinsics.areEqual(effect2.getEffectId(), EffectPoiStyleManager.LJ)) {
                                        EffectPoiStyleManager.LJII = effect2;
                                    }
                                    if (EffectPoiStyleManager.LJIIJJI.contains(effect2.getEffectId()) && (unzipPath2 = effect2.getUnzipPath()) != null) {
                                        linkedHashSet.add(unzipPath2);
                                    }
                                }
                            }
                            Lazy lazy = PoiStickerStyleCache.LIZ;
                            if (list3 != null) {
                                for (Effect effect3 : list3) {
                                    ((HashMap) PoiStickerStyleCache.LIZ.getValue()).put(effect3.getEffectId(), effect3);
                                }
                            }
                            C409760FvH.LIZ = linkedHashSet;
                            C742270SxK c742270SxK = (C742270SxK) ((LinkedHashMap) EffectPoiStyleManager.LIZLLL).get(EffectPoiStyleManager.LJIIIIZZ);
                            if (c742270SxK != null && (effect = c742270SxK.LIZIZ) != null) {
                                unzipPath = effect.getUnzipPath();
                            } else {
                                unzipPath = null;
                            }
                            C409760FvH.LIZIZ = unzipPath;
                            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("prefetch onSuccess, threadName: ");
                            sb2.append(ThreadMethodProxy.currentThread().getName());
                            C1G59.LIZLLL(c1776250wDM2, "EffectPoiStyleManger", StringBuilderCache.release(sb2));
                        }
                    });
                }
            }

            @Override // X.InterfaceC727310SYc
            public final void LIZIZ(Context context) {
                List<String> list = EffectPoiStyleManager.LIZ;
                if (context != null) {
                    C2317371Fga.LJJIII.LJJIIZ();
                    if (DraftServiceOld.LIZ.LJIIJJI(null) && EffectPoiStyleManager.LIZJ) {
                        return;
                    }
                    if (EffectPoiStyleManager.LJIIL == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        EffectPoiStyleManager.LJIIL = EffectPlatformExtension.LIZIZ(applicationContext, true, null);
                    }
                    C0GU1 c0gu1 = EffectPoiStyleManager.LJIIL;
                    Intrinsics.checkNotNull(c0gu1);
                    final Object obj = new Object();
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prefetchSync fetchEffects start, threadName: ");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    C1G59.LIZLLL(c1776250wDM, "EffectPoiStyleManger", StringBuilderCache.release(sb));
                    c0gu1.LIZJ((List) EffectPoiStyleManager.LJIILIIL.getValue(), true, null, new IFetchEffectListListener() { // from class: X.0SxI
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            EffectPoiStyleManager.LJII = null;
                            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("prefetchSync onFail notify, threadName: ");
                            sb2.append(ThreadMethodProxy.currentThread().getName());
                            C1G59.LJII(c1776250wDM2, "EffectPoiStyleManger", StringBuilderCache.release(sb2));
                            Object obj2 = obj;
                            synchronized (obj2) {
                                obj2.notify();
                            }
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(List<Effect> list2) {
                            String unzipPath;
                            Effect effect;
                            String unzipPath2;
                            List<Effect> list3 = list2;
                            List<String> list4 = EffectPoiStyleManager.LIZ;
                            EffectPoiStyleManager.LIZJ = true;
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            if (list3 != null) {
                                for (Effect effect2 : list3) {
                                    EffectPoiStyleManager.LIZJ(effect2);
                                    if (Intrinsics.areEqual(effect2.getEffectId(), EffectPoiStyleManager.LJ)) {
                                        EffectPoiStyleManager.LJII = effect2;
                                    }
                                    if (EffectPoiStyleManager.LJIIJJI.contains(effect2.getEffectId()) && (unzipPath2 = effect2.getUnzipPath()) != null) {
                                        linkedHashSet.add(unzipPath2);
                                    }
                                }
                            }
                            C409760FvH.LIZ = linkedHashSet;
                            C742270SxK c742270SxK = (C742270SxK) ((LinkedHashMap) EffectPoiStyleManager.LIZLLL).get(EffectPoiStyleManager.LJIIIIZZ);
                            if (c742270SxK != null && (effect = c742270SxK.LIZIZ) != null) {
                                unzipPath = effect.getUnzipPath();
                            } else {
                                unzipPath = null;
                            }
                            C409760FvH.LIZIZ = unzipPath;
                            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("prefetchSync onSuccess notify, threadName: ");
                            sb2.append(ThreadMethodProxy.currentThread().getName());
                            C1G59.LIZLLL(c1776250wDM2, "EffectPoiStyleManger", StringBuilderCache.release(sb2));
                            Object obj2 = obj;
                            synchronized (obj2) {
                                obj2.notify();
                            }
                        }
                    });
                    synchronized (obj) {
                        try {
                            C1G59.LIZLLL(c1776250wDM, "EffectPoiStyleManger", "prefetchSync lock wait");
                            obj.wait(30000L);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.p.ef.sty.eff14", "pre3sy", "java/lang/InterruptedException", ProfileManager.VERSION);
                            C1G59.LJII(C1776250wDM.LIZIZ, "EffectPoiStyleManger", "prefetchSync lock wait exception");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    C1G59.LIZLLL(C1776250wDM.LIZIZ, "EffectPoiStyleManger", "prefetchSync return");
                }
            }

            @Override // X.InterfaceC727310SYc
            public final void LJIILL(VideoPublishEditModel model, boolean z) {
                Intrinsics.checkNotNullParameter(model, "model");
                VideoEditPageMobHelper.LLFII(model, false, z);
            }

            @Override // X.InterfaceC727310SYc
            public final void LJIIJ(Intent intent, VideoPublishEditModel model) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                Intrinsics.checkNotNullParameter(model, "model");
                intent.putParcelableArrayListExtra("effect_poi_style_list", model.effectPoiStyleList);
                intent.putExtra("selected_effect_poi_style", (Parcelable) model.selectedEffectPoiStyle);
            }

            @Override // X.InterfaceC727310SYc
            public final C742900SyL LJIIIZ(final Context context, InteractStickerStruct struct) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(struct, "struct");
                HashTagStickerEditingLayout hashTagStickerEditingLayout = new HashTagStickerEditingLayout(context) { // from class: X.0U28
                    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerEditingLayout
                    public final BaseSocialStickerInputView<C0U4F> LIZLLL() {
                        Float fValueOf;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C0U27 c0u27 = new C0U27(context2);
                        SocialTouchableEditText mEditTextView = c0u27.getMEditTextView();
                        mEditTextView.setTypeface(getTypeFace(), getMTextBold());
                        if (getMTextColorArray() != null) {
                            mEditTextView.setShaderColors(getMTextColorArray());
                        } else if (getMTextColor() != null) {
                            Integer mTextColor = getMTextColor();
                            Intrinsics.checkNotNull(mTextColor);
                            mEditTextView.setTextColor(mTextColor.intValue());
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0u27, R.id.kje).setBackground(getBackgroundDrawable());
                        c0u27.setIconDrawable(getIconPic());
                        if (c0u27.getIconDrawable() != null) {
                            fValueOf = Float.valueOf(r2.getIntrinsicHeight() / r2.getIntrinsicWidth());
                        } else {
                            fValueOf = null;
                        }
                        c0u27.setIconHeightToWidth(fValueOf);
                        if (c0u27.getIconDrawable() != null) {
                            c0u27.setIconSizeWithTextSizeInSp(c0u27.getMaxTextSize());
                            return c0u27;
                        }
                        c0u27.getMIconView().setTypeface(Typeface.createFromAsset(c0u27.getContext().getAssets(), "hashtag_sticker_iconfont.ttf"));
                        TextView mIconView = c0u27.getMIconView();
                        char[] chars = Character.toChars(59648);
                        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
                        mIconView.setText(new String(chars));
                        c0u27.getMIconView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0u27.getResources(), R.color.__res_0x7f060548));
                        return c0u27;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
                    public final void LIZJ(Context context2) {
                        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060183));
                        LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d20fd, this);
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerEditingLayout, com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.has4.OnlyRenderHashTagStickerEditingLayout", "com_ss_android_ugc_aweme_sticker_interact_animator_hashtag_OnlyRenderHashTagStickerEditingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hashTagStickerEditingLayout, layoutParams);
                C742900SyL c742900SyL = new C742900SyL(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c742900SyL, new FrameLayout.LayoutParams(-1, -1));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c742900SyL, new FrameLayout.LayoutParams(c742900SyL.getWidth(), c742900SyL.getHeight()));
                c742900SyL.LJJIIZ(hashTagStickerEditingLayout, struct.getHashtagInfo());
                BaseSocialStickerInputView<C0U4F> mBaseView = c742900SyL.getMBaseView();
                if (mBaseView != null) {
                    mBaseView.LIZ(false);
                }
                return c742900SyL;
            }

            @Override // X.InterfaceC727310SYc
            public final C742240SxH LJ(Context context, InteractStickerStruct struct) {
                String str;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(struct, "struct");
                C742240SxH c742240SxH = new C742240SxH(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c742240SxH, new FrameLayout.LayoutParams(-1, -1));
                c742240SxH.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c742240SxH, new FrameLayout.LayoutParams(c742240SxH.getWidth(), c742240SxH.getHeight()));
                PoiStickerHollowTextView contentTextView = c742240SxH.getContentTextView();
                PoiStruct poiStruct = struct.getPoiStruct();
                if (poiStruct != null) {
                    str = poiStruct.poiName;
                } else {
                    str = null;
                }
                contentTextView.setText(str);
                c742240SxH.I.setTextSize(c742240SxH.K);
                ViewGroup.LayoutParams layoutParams = c742240SxH.I.getLayoutParams();
                layoutParams.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c742240SxH.I, layoutParams);
                c742240SxH.measure(c742240SxH.getWidth(), c742240SxH.getHeight());
                c742240SxH.layout(0, 0, c742240SxH.getMeasuredWidth(), c742240SxH.getMeasuredHeight());
                if (c742240SxH.getContentTextView().getTextViewWidth() > c742240SxH.getScreenWidth()) {
                    ViewGroup.LayoutParams layoutParams2 = c742240SxH.I.getLayoutParams();
                    layoutParams2.width = c742240SxH.L;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c742240SxH.I, layoutParams2);
                    c742240SxH.I.setTextSize(c742240SxH.K * 0.75f);
                }
                ViewGroup.LayoutParams layoutParams3 = c742240SxH.getContentView().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                layoutParams4.gravity = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c742240SxH.getContentView(), layoutParams4);
                return c742240SxH;
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [X.0SyI, X.0SyJ, X.0SyK, android.view.View] */
            /* JADX WARN: Type inference failed for: r5v0, types: [X.0SxS, android.view.View] */
            @Override // X.InterfaceC727310SYc
            public final C742880SyJ LJIJI(final Context context, InteractStickerStruct struct) {
                GrootInfoStruct grootInfoStruct;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(struct, "struct");
                ?? r5 = new GrootStickerEditingLayout(context) { // from class: X.0SxS
                    public final BaseSocialStickerInputView<GrootDetailInfoStruct> LJFF() {
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C769910U1y c769910U1y = new C769910U1y(context2);
                        SocialTouchableEditText mEditTextView = c769910U1y.getMEditTextView();
                        Typeface customTypeface = getCustomTypeface();
                        if (customTypeface != null) {
                            mEditTextView.setTypeface(customTypeface);
                        }
                        return c769910U1y;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.GrootStickerEditingLayout, com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
                    public final void LIZJ(Context context2) {
                        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060183));
                        LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d20fd, this);
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.GrootStickerEditingLayout, com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.so.gro1.OnlyRenderGrootStickerEditingLayout", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_social_groot_OnlyRenderGrootStickerEditingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, layoutParams);
                ?? r3 = new C742890SyK<GrootDetailInfoStruct>(context) { // from class: X.0SyJ
                    public final GrootDetailInfoStruct getGrootStruct() {
                        C769910U1y c769910U1y;
                        GrootDetailInfoStruct grootStruct;
                        BaseSocialStickerInputView<GrootDetailInfoStruct> mBaseView = getMBaseView();
                        if (!(mBaseView instanceof C769910U1y) || (c769910U1y = (C769910U1y) mBaseView) == null || (grootStruct = c769910U1y.getGrootStruct()) == null) {
                            return new GrootDetailInfoStruct();
                        }
                        return grootStruct;
                    }

                    @Override // X.C742870SyI
                    public final void LJJIII() {
                        Rect rect = new Rect();
                        int measuredWidth = this.g.getMeasuredWidth();
                        int measuredHeight = this.g.getMeasuredHeight();
                        int x = (int) this.g.getX();
                        int y = (int) this.g.getY();
                        rect.set(x, y, measuredWidth + x, measuredHeight + y);
                        this.f.a.set(rect);
                        this.f.LIZIZ(this.b, this.c);
                        this.f.setStickerShowHelpboxCallback(new InterfaceC743000SyV() { // from class: X.0SyP
                            @Override // X.InterfaceC743000SyV
                            public final void O2(boolean z, boolean z2) {
                                if (z) {
                                    getClass();
                                }
                                InterfaceC742920SyN interfaceC742920SyN = this.LIZ.h;
                                if (interfaceC742920SyN != null) {
                                    if (z) {
                                        interfaceC742920SyN.LJI(true);
                                    } else {
                                        interfaceC742920SyN.LJI(false);
                                    }
                                }
                                LIZLLL(z, z2);
                            }
                        });
                    }

                    {
                        this.H = LIZJ();
                    }

                    @Override // X.C742890SyK, X.C742870SyI, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.so.gro1.GrootStickerView", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_social_groot_GrootStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, new FrameLayout.LayoutParams(-1, -1));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, new FrameLayout.LayoutParams(r3.getWidth(), r3.getHeight()));
                GrootInteractionStickerStruct grootInteractionStickerStruct = struct.grootInteraction;
                if (grootInteractionStickerStruct != null) {
                    grootInfoStruct = grootInteractionStickerStruct.userGrootInfo;
                } else {
                    grootInfoStruct = null;
                }
                GrootDetailInfoStruct grootDetailInfoStruct = new GrootDetailInfoStruct(grootInfoStruct);
                if (r3.getMBaseView() == null) {
                    r3.setMBaseView(r5.LJFF());
                    BaseSocialStickerInputView mBaseView = r3.getMBaseView();
                    Intrinsics.checkNotNull(mBaseView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.GrootStickerInputView");
                    C769910U1y c769910U1y = (C769910U1y) mBaseView;
                    c769910U1y.getClass();
                    c769910U1y.setCurModel2(GrootDetailInfoStruct.build(grootDetailInfoStruct));
                    c769910U1y.LJIIIZ();
                    SocialTouchableEditText mEditTextView = c769910U1y.getMEditTextView();
                    mEditTextView.setIsDisableTouch(true);
                    C811990VmU.LIZIZ(mEditTextView, false);
                }
                View view = r3.g;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
                View view2 = r3.g;
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view2).addView(r3.getMBaseView());
                BaseSocialStickerInputView mBaseView2 = r3.getMBaseView();
                if (mBaseView2 != null) {
                    mBaseView2.LIZ(false);
                }
                return r3;
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [X.0SyI, X.0SyK, X.0SyM, android.view.View] */
            /* JADX WARN: Type inference failed for: r5v0, types: [X.0U25, android.view.View] */
            @Override // X.InterfaceC727310SYc
            public final C742910SyM LJIJJ(final Context context, InteractStickerStruct struct) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(struct, "struct");
                ?? r5 = new MentionStickerEditingLayout(context) { // from class: X.0U25
                    public final BaseSocialStickerInputView<User> LIZLLL() {
                        Float fValueOf;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C0U24 c0u24 = new C0U24(context2);
                        SocialTouchableEditText mEditTextView = c0u24.getMEditTextView();
                        if (mEditTextView != null) {
                            mEditTextView.setTypeface(getTypeFace(), getMTextBold());
                            if (getMTextColorArray() != null) {
                                mEditTextView.setShaderColors(getMTextColorArray());
                            } else if (getMTextColor() != null) {
                                Integer mTextColor = getMTextColor();
                                Intrinsics.checkNotNull(mTextColor);
                                mEditTextView.setTextColor(mTextColor.intValue());
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0u24, R.id.qqw).setBackground(getBackgroundDrawable());
                        c0u24.setIconDrawable(getIconPic());
                        if (c0u24.getIconDrawable() != null) {
                            fValueOf = Float.valueOf(r2.getIntrinsicHeight() / r2.getIntrinsicWidth());
                        } else {
                            fValueOf = null;
                        }
                        c0u24.setIconHeightToWidth(fValueOf);
                        if (c0u24.getIconDrawable() != null) {
                            c0u24.setIconSizeWithTextSizeInSp(c0u24.getMaxTextSize());
                            return c0u24;
                        }
                        c0u24.getMIconView().setTypeface(Typeface.createFromAsset(c0u24.getContext().getAssets(), "mention_sticker_iconfont.ttf"));
                        TextView mIconView = c0u24.getMIconView();
                        char[] chars = Character.toChars(59648);
                        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
                        mIconView.setText(new String(chars));
                        c0u24.getMIconView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0u24.getResources(), R.color.__res_0x7f06054f));
                        return c0u24;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
                    public final void LIZJ(Context context2) {
                        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060183));
                        LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d20fd, this);
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionStickerEditingLayout, com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.OnlyRenderMentionStickerEditingLayout", "com_ss_android_ugc_aweme_sticker_interact_animator_mention_OnlyRenderMentionStickerEditingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, layoutParams);
                ?? r2 = new C742890SyK<User>(context) { // from class: X.0SyM
                    public final MentionStruct getMentionStruct() {
                        C0U24 c0u24;
                        MentionStruct mentionStruct;
                        BaseSocialStickerInputView<User> mBaseView = getMBaseView();
                        if (!(mBaseView instanceof C0U24) || (c0u24 = (C0U24) mBaseView) == null || (mentionStruct = c0u24.getMentionStruct()) == null) {
                            return new MentionStruct();
                        }
                        return mentionStruct;
                    }

                    {
                        this.H = LIZJ();
                    }

                    @Override // X.C742890SyK, X.C742870SyI, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.so.men2.MentionStickerView", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_social_mention_MentionStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, new FrameLayout.LayoutParams(-1, -1));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, new FrameLayout.LayoutParams(r2.getWidth(), r2.getHeight()));
                MentionStruct mentionInfo = struct.getMentionInfo();
                if (r2.getMBaseView() == null) {
                    r2.setMBaseView(r5.LIZLLL());
                    BaseSocialStickerInputView mBaseView = r2.getMBaseView();
                    Intrinsics.checkNotNull(mBaseView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionStickerInputView");
                    mBaseView.getClass();
                    User user = new User();
                    if (mentionInfo != null) {
                        String userId = mentionInfo.getUserId();
                        if (userId != null && userId.length() != 0) {
                            user.setUid(mentionInfo.getUserId());
                            user.setSecUid(mentionInfo.getSecUid());
                            user.setNickname(mentionInfo.getUsername());
                        } else {
                            user.setNickname(mentionInfo.getTextContent());
                        }
                    }
                    mBaseView.setCurModel(user);
                    mBaseView.LJIIIZ();
                    SocialTouchableEditText mEditTextView = mBaseView.getMEditTextView();
                    mEditTextView.setIsDisableTouch(true);
                    C811990VmU.LIZIZ(mEditTextView, false);
                }
                View view = r2.g;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
                View view2 = r2.g;
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view2).addView(r2.getMBaseView());
                BaseSocialStickerInputView mBaseView2 = r2.getMBaseView();
                if (mBaseView2 != null) {
                    mBaseView2.LIZ(false);
                }
                return r2;
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x0110  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01e1  */
            @Override // X.InterfaceC727310SYc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LJIIJJI(com.ss.android.ugc.effectmanager.effect.model.Effect r15, java.lang.String r16) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 486
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C742230SxG.LJIIJJI(com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String):java.lang.String");
            }

            @Override // X.InterfaceC727310SYc
            public final void LJIILLIIL(FragmentActivity activity, Intent intent) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(intent, "intent");
                C2317371Fga.LJIILJJIL.LIZ();
                int i = C2382801I9j.LIZ;
                C2317371Fga.LJIILJJIL.LIZ();
                int i2 = C2382801I9j.LIZIZ;
                int iLJFF = C706770RhA.LJFF(activity);
                AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
                if (iLJFF != aVScreenAdaptPresenter.LJIIIIZZ()) {
                    aVScreenAdaptPresenter.LJFF(iLJFF);
                }
                Pair pairLJ = C0LLN.LJ(i, i2);
                TextStickerData textStickerData = new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
                textStickerData.setTextStr(C765500Tth.LIZIZ().getString(R.string.__res_0x7f11210a));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String textStr = textStickerData.getTextStr();
                String str = "";
                if (textStr == null) {
                    textStr = "";
                }
                linkedHashMap.put(new TextStickerString(textStr), new ArrayList());
                String textStr2 = textStickerData.getTextStr();
                if (textStr2 != null) {
                    str = textStr2;
                }
                Pair pair = new Pair(str, new ArrayList());
                textStickerData.setTextWrapList(CollectionsKt__CollectionsKt.arrayListOf(new TextStickerTextWrap(linkedHashMap, pair, ((String) pair.getFirst()).length(), false, false)));
                textStickerData.setAlign(2);
                textStickerData.setFontSize((int) ((C427150GiE.LIZ(56.0d) / activity.getResources().getDisplayMetrics().scaledDensity) + 0.5d));
                textStickerData.setScale(1.0f);
                textStickerData.setX(((Number) pairLJ.getFirst()).floatValue() * 0.5f);
                textStickerData.setY(C427150GiE.LIZ(350.0d));
                textStickerData.setColor(-1);
                textStickerData.setFontType(C765500Tth.LIZIZ().getString(R.string.__res_0x7f112109));
                textStickerData.setBgMode(TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag());
                InfoStickerModel infoStickerModel = (InfoStickerModel) intent.getParcelableExtra("infosticker_model");
                if (infoStickerModel == null) {
                    infoStickerModel = new InfoStickerModel(C2268221DjV.LIZ().LJJIJL().LIZIZ(intent.getStringExtra("creation_id"), null));
                }
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.enableComplexMapKeySerialization();
                gsonBuilder.registerTypeAdapter(Integer.TYPE, new BooleanAsIntTypeAdapter());
                Gson gsonCreate = gsonBuilder.create();
                StickerItemModel stickerItemModel = new StickerItemModel();
                stickerItemModel.type = 2;
                stickerItemModel.extra = GsonProtectorUtils.toJson(gsonCreate, textStickerData);
                infoStickerModel.addSticker(stickerItemModel);
                intent.putExtra("infosticker_model", (Parcelable) infoStickerModel);
            }

            @Override // X.InterfaceC727310SYc
            public final C1375450lmu LIZLLL(AppCompatActivity activity, C0GX3 istenableActivityRegistry, FrameLayout extraLayout, VideoPublishEditModel model) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(istenableActivityRegistry, "istenableActivityRegistry");
                Intrinsics.checkNotNullParameter(extraLayout, "extraLayout");
                Intrinsics.checkNotNullParameter(model, "model");
                return new C1375450lmu(activity, istenableActivityRegistry, new C424950Geg(), extraLayout, model);
            }

            @Override // X.InterfaceC727310SYc
            public final boolean LJFF(C0S1H veEditor, C0SFV sizeProvider, InfoStickerModel infoStickerModel, ArrayList<InterfaceC741650SwK> arrayList) {
                Intrinsics.checkNotNullParameter(veEditor, "veEditor");
                Intrinsics.checkNotNullParameter(sizeProvider, "sizeProvider");
                boolean zSP = false;
                if (sizeProvider.getCanvasVideoWidth() != sizeProvider.getSourceVideoWidth(true) || sizeProvider.getCanvasVideoHeight() != sizeProvider.getSourceVideoHeight(true)) {
                    VESize vESizeLJJ = veEditor.LJJ();
                    int sourceVideoWidth = sizeProvider.getSourceVideoWidth(true);
                    int sourceVideoHeight = sizeProvider.getSourceVideoHeight(true);
                    sizeProvider.getCanvasVideoWidth();
                    sizeProvider.getCanvasVideoHeight();
                    float f = (vESizeLJJ.height - (sourceVideoHeight * ((vESizeLJJ.width * 1.0f) / sourceVideoWidth))) / 2.0f;
                    RectF rectF = new RectF();
                    rectF.set(0.0f, f, vESizeLJJ.width, vESizeLJJ.height - f);
                    Iterator<InterfaceC741650SwK> it = arrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC741650SwK next = it.next();
                        if (next != null) {
                            zSP |= next.sP(rectF, infoStickerModel);
                        }
                    }
                }
                return zSP;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new AudioEffectManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SZW(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SZW(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C716340Rwb.LIZIZ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C714710Rty(GenericEffectMessageScene.RECORD);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC737620Spp() { // from class: X.0SuH
            @Override // X.InterfaceC737620Spp
            public final String LIZ() {
                return "";
            }

            @Override // X.InterfaceC737620Spp
            public final String LJIILL() {
                return "";
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC736820SoX() { // from class: X.0SQg
            @Override // X.InterfaceC736820SoX
            public final float LIZIZ() {
                return 0.0f;
            }

            @Override // X.InterfaceC736820SoX
            public final boolean LJFF() {
                return false;
            }

            @Override // X.InterfaceC736820SoX
            public final long LJII() {
                return 0L;
            }

            @Override // X.InterfaceC736820SoX
            public final String LJIIIIZZ() {
                return null;
            }

            @Override // X.InterfaceC736820SoX
            public final boolean LJIIJ() {
                return false;
            }

            @Override // X.InterfaceC736820SoX
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.InterfaceC736820SoX
            public final CanvasVideoData LJIILIIL() {
                return null;
            }

            @Override // X.InterfaceC736820SoX
            public final MvCreateVideoData LJIILJJIL() {
                return null;
            }

            @Override // X.InterfaceC736820SoX
            public final boolean LJIILL(String str) {
                return false;
            }

            @Override // X.InterfaceC736820SoX
            public final boolean LJLJJLL() {
                return false;
            }

            @Override // X.InterfaceC736820SoX
            public final Float getScale() {
                return null;
            }

            @Override // X.InterfaceC736820SoX
            public final int LIZJ() {
                return AVScreenAdaptPresenter.LIZ.LIZ();
            }

            @Override // X.InterfaceC736820SoX
            public final List<MediaModel> LJI() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC736820SoX
            public final int LJIIIZ() {
                return AVScreenAdaptPresenter.LIZ.LIZ();
            }

            @Override // X.InterfaceC736820SoX
            public final List<String> LJIIL() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC736820SoX
            public final int LIZ() {
                return AVScreenAdaptPresenter.LIZ.LJIIJJI(1, 1, null, null, true).width;
            }

            @Override // X.InterfaceC736820SoX
            public final int LIZLLL() {
                return AVScreenAdaptPresenter.LIZ.LJIIJJI(9, 16, null, null, true).width;
            }

            @Override // X.InterfaceC736820SoX
            public final int[] LJ() {
                ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = AVScreenAdaptPresenter.LIZ.LJIIJJI(9, 16, null, null, true);
                return new int[]{marginLayoutParamsLJIIJJI.width, marginLayoutParamsLJIIJJI.height};
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C740360SuF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new DefaultRecordPassThroughDataDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC737310SpK() { // from class: X.0SuI
            @Override // X.InterfaceC737310SpK
            public final boolean Ai() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final void LJ() {
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJFF() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJI() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJII() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJIIJ() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJIJ() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJIJJ() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJIL() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJJI() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean LJJIIJ() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean isImageEditMode() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean isMvThemeVideoType() {
                return false;
            }

            @Override // X.InterfaceC737310SpK
            public final boolean tf() {
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new DefaultASVEEditorDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC736620SoD() { // from class: X.0S10
            @Override // X.InterfaceC736620SoD
            public final void LIZ(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // X.InterfaceC736620SoD
            public final C711610Roy f9() {
                return null;
            }

            @Override // X.InterfaceC736620SoD
            public final void LIZIZ(int i, int i2, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                AVScreenAdaptPresenter.LIZ.LIZJ(i, i2, view);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC738250Sqq() { // from class: X.0Sqp
            public final /* synthetic */ InterfaceC738250Sqq a;

            @Override // X.InterfaceC738250Sqq
            public final void LIZ() {
                this.a.LIZ();
            }

            @Override // X.InterfaceC738250Sqq
            public final void LIZIZ(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.LIZIZ(owner, observer);
            }

            @Override // X.InterfaceC738250Sqq
            public final void LIZJ(AVChooseMusicResult musicResult, String str) {
                Intrinsics.checkNotNullParameter(musicResult, "musicResult");
                this.a.LIZJ(musicResult, str);
            }

            @Override // X.InterfaceC738250Sqq
            public final void LIZLLL(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.LIZLLL(owner, observer);
            }

            @Override // X.InterfaceC738250Sqq
            public final void LJ(String str) {
                this.a.LJ(str);
            }

            @Override // X.InterfaceC738250Sqq
            public final void LJFF(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.LJFF(owner, observer);
            }

            @Override // X.InterfaceC738250Sqq
            public final void LJI(C715170Rui param, String str) {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a.LJI(param, str);
            }

            @Override // X.InterfaceC738250Sqq
            public final void LJJIJL() {
                this.a.LJJIJL();
            }

            @Override // X.InterfaceC738250Sqq
            public final AVMusic getCurMusic() {
                return this.a.getCurMusic();
            }

            @Override // X.InterfaceC738250Sqq
            public final void h4(boolean z) {
                this.a.h4(z);
            }

            @Override // X.InterfaceC738250Sqq
            public final void kf(int i, String str) {
                this.a.kf(i, str);
            }

            {
                Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(InterfaceC738250Sqq.class.getClassLoader(), new Class[]{InterfaceC738250Sqq.class}, new C1278530jGa());
                if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                    this.a = (InterfaceC738250Sqq) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.delegate.ILyricStickerDependenciesDelegate");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC732810Si4() { // from class: X.0S19
            @Override // X.InterfaceC732810Si4
            public final String Ee(StickerItemModel model, String str) {
                Intrinsics.checkNotNullParameter(model, "model");
                return "";
            }

            @Override // X.InterfaceC732810Si4
            public final int LIZ(String str, String str2) {
                return 0;
            }

            @Override // X.InterfaceC732810Si4
            public final String LIZIZ(StickerItemModel model, String packUuid) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                return "";
            }

            @Override // X.InterfaceC732810Si4
            public final void LIZLLL(long j, String str, boolean z) {
            }

            @Override // X.InterfaceC732810Si4
            public final void LJ(int i, int i2, long j, boolean z, TextTemplateStickerModel data, String str) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC732810Si4
            public final String LJI(C0S1A lyricInfo, String str) {
                Intrinsics.checkNotNullParameter(lyricInfo, "lyricInfo");
                return "";
            }

            @Override // X.InterfaceC732810Si4
            public final void LJII(String str, List stickers) {
                Intrinsics.checkNotNullParameter(stickers, "stickers");
            }

            @Override // X.InterfaceC732810Si4
            public final String LJIIIIZZ(StickerItemModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return "";
            }

            @Override // X.InterfaceC732810Si4
            public final String LJIIIZ(String voicePath, long j, long j2, long j3, float f, String str, String str2) {
                Intrinsics.checkNotNullParameter(voicePath, "voicePath");
                return "";
            }

            @Override // X.InterfaceC732810Si4
            public final void LJIIJJI(StickerItemModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // X.InterfaceC732810Si4
            public final void LJIIL(int i, long j, TextStickerModel data, String str) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC732810Si4
            public final String LJIILIIL(StickerItemModel model, String str, boolean z) {
                Intrinsics.checkNotNullParameter(model, "model");
                return "";
            }

            @Override // X.InterfaceC732810Si4
            public final String LJIILJJIL(StickerItemModel model, String packUuid) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                return "";
            }

            @Override // X.InterfaceC732810Si4
            public final String X5(StickerItemModel sticker, String packUuid) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                return "";
            }

            @Override // X.InterfaceC732810Si4
            public final List LIZJ(String str, List sentenceList) {
                Intrinsics.checkNotNullParameter(sentenceList, "sentenceList");
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC732810Si4
            public final Pair<C733290Siq, InfoStickerBizModel> LJFF(InfiniInfoSticker sticker, String packUuid) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                return TuplesKt.to(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -1, 2047), new InfoStickerBizModel());
            }

            @Override // X.InterfaceC732810Si4
            public final Pair<C733290Siq, InfoStickerBizModel> LJIIJ(InfiniImageSticker sticker, String packUuid) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                return TuplesKt.to(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -1, 2047), new InfoStickerBizModel());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new EditDuetModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new FlashMobRecListNetworkApi();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new ADVEditorTextStickerEditorScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C737340SpN();
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new TextPaint(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new EditStickerScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SET();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Lazy lazy = ImagePixelExp.LIZ;
        return "vertical_1920_horizontal_1440";
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC712470RqM() { // from class: X.0RqP
            @Override // X.InterfaceC712470RqM
            public final void logD(String debug) {
                Intrinsics.checkNotNullParameter(debug, "debug");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("| ");
                sb.append(debug);
                StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC712470RqM
            public final void logE(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("| ");
                sb.append(error);
                StringBuilderCache.release(sb);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC727070SXe() { // from class: X.0SXZ
            @Override // X.InterfaceC727070SXe
            public final C1385980m3t LIZ(View rootParentView, VideoPublishEditModel model, C0SXJ c0sxj) {
                Intrinsics.checkNotNullParameter(rootParentView, "rootParentView");
                Intrinsics.checkNotNullParameter(model, "model");
                return new C1385980m3t(rootParentView, false, false, false, "", "", c0sxj);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new CreativeImageEditServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC712150Rpq() { // from class: X.0Rpr
            @Override // X.InterfaceC712150Rpq
            public final void LIZ() {
                C717210Ry0.LIZ();
            }

            @Override // X.InterfaceC712150Rpq
            public final void LIZJ() {
                try {
                    NLE.LIZ.LIZIZ(false);
                    C1766520vxf.LIZ.LIZ();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser3.cre41", "innlelib", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC712150Rpq
            public final NLEEditor LIZLLL(VideoPublishEditModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return NLEDraftBuilder.LIZ(model);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC712150Rpq
            public final String LIZIZ(String nleModel) {
                Integer num;
                Integer numValueOf;
                int iIntValue;
                boolean z;
                Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                NLEEditor nLEEditor = new NLEEditor();
                nLEEditor.LJIILIIL(nleModel);
                NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                Integer num2 = null;
                if (nLEModelLJIIIZ.hasExtra("DVersion")) {
                    try {
                        String extra = nLEModelLJIIIZ.getExtra("DVersion");
                        if (extra != null) {
                            numValueOf = Integer.valueOf(Integer.parseInt(extra));
                        } else {
                            numValueOf = null;
                        }
                        Result.m1866constructorimpl(numValueOf);
                        num = numValueOf;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gdve", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        num = objCreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(num)) {
                        num2 = num;
                    }
                    num2 = num2;
                }
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue == 0 || iIntValue == 2) {
                    return nleModel;
                }
                while (iIntValue != 2) {
                    if (iIntValue == 1) {
                        Iterator<NLETrack> it = nLEEditor.LJIIIZ().LJJLIIIJL().iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            NLETrack next = it.next();
                            if (next.LJJJZ() == NLETrackType.EFFECT) {
                                ArrayList<NLETrackSlot> arrayListLJJLIIJ = next.LJJLIIJ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                                Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                                while (it2.hasNext()) {
                                    NLETrackSlot next2 = it2.next();
                                    if (NLESegmentEffect.LIZLLL(next2.LJJLIIIJILLIZJL()) != null) {
                                        Intrinsics.checkNotNull(next);
                                        C712030Rpe.LJJIFFI(next, "NORMAL");
                                    }
                                    if (NLESegmentTimeEffect.LIZ(next2.LJJLIIIJILLIZJL()) != null) {
                                        Intrinsics.checkNotNull(next);
                                        C712030Rpe.LJJIFFI(next, "TIME");
                                    }
                                }
                            }
                            if (next.getExtra("REWIND_TRACK") != null) {
                                Intrinsics.checkNotNull(next);
                                String extra2 = next.getExtra("REWIND_TRACK");
                                Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
                                next.setExtra("RewindTrackType", extra2);
                            }
                            Intrinsics.checkNotNull(next);
                            String strLJIILIIL = C712030Rpe.LJIILIIL(next);
                            if (strLJIILIIL != null && strLJIILIIL.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z && strLJIILIIL != null) {
                                int iHashCode = strLJIILIIL.hashCode();
                                if (iHashCode != 65290051) {
                                    if (iHashCode != 254481370) {
                                        if (iHashCode == 1985805468 && strLJIILIIL.equals("Beauty")) {
                                            C712030Rpe.LJJII(next, "BEAUTY");
                                        }
                                    } else if (strLJIILIIL.equals("MultiSegment")) {
                                        C712030Rpe.LJJII(next, "MULTI_SEGMENT");
                                    }
                                } else if (strLJIILIIL.equals("Color")) {
                                    C712030Rpe.LJJII(next, "COLOR");
                                }
                            }
                        }
                        iIntValue = 2;
                    }
                }
                String strLJIIZILJ = nLEEditor.LJIIZILJ();
                Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "store(...)");
                return strLJIIZILJ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC720600S8h() { // from class: X.0S8g
            @Override // X.InterfaceC720600S8h
            public final void LIZ(VideoPublishEditModel editModel, C0S1H veEditor, final InterfaceC720620S8j callback) {
                Intrinsics.checkNotNullParameter(editModel, "editModel");
                Intrinsics.checkNotNullParameter(veEditor, "veEditor");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C720280S7b.LIZ(null, editModel, veEditor, new C0S13() { // from class: X.0S8i
                    @Override // X.C0S13
                    public final void onFailed() {
                        callback.onFailed();
                    }

                    @Override // X.C0S13
                    public final void onSuccess() {
                        callback.onSuccess();
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0RXL() { // from class: X.0St9
            @Override // X.C0RXL
            public final void LIZLLL() {
                TaskCompletionSource<Void> taskCompletionSource = ReverberationDownloader.LIZ;
                ReverberationDownloader.LIZ = new TaskCompletionSource<>();
                Task.call(new Callable() { // from class: X.0Sti
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        TaskCompletionSource<Void> taskCompletionSource2 = ReverberationDownloader.LIZ;
                        C1G59.LIZJ(C423330Gc4.LIZIZ, "fetchReverberationEffect");
                        ((C0GU1) ReverberationDownloader.LIZLLL.getValue()).LJJLIIIJ("reverberation", new IFetchEffectChannelListener() { // from class: X.0Stj
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                            public final void onFail(ExceptionResult exceptionResult) {
                                TaskCompletionSource<Void> taskCompletionSource3 = ReverberationDownloader.LIZ;
                                C1G59.LIZJ(C423330Gc4.LIZIZ, "fetchReverberationFromServer");
                                ((C0GDR) ReverberationDownloader.LIZLLL.getValue()).LJIIJJI((String) KtvEffectDownloadSettings.LIZJ.getValue(), null, new C740050Stk());
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                                List<Effect> allCategoryEffects;
                                Object next;
                                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                                if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                                    Iterator<T> it = allCategoryEffects.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(((Effect) next).getEffectId(), KtvEffectDownloadSettings.LIZJ.getValue())) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    Effect effect = (Effect) next;
                                    if (effect != null) {
                                        ReverberationDownloader.LIZIZ(effect);
                                        return;
                                    }
                                }
                                TaskCompletionSource<Void> taskCompletionSource3 = ReverberationDownloader.LIZ;
                                C1G59.LIZJ(C423330Gc4.LIZIZ, "fetchReverberationFromServer");
                                ((C0GDR) ReverberationDownloader.LIZLLL.getValue()).LJIIJJI((String) KtvEffectDownloadSettings.LIZJ.getValue(), null, new C740050Stk());
                            }
                        });
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // X.C0RXL
            public final int LIZIZ(KtvRecordParam param) {
                LyricsLineInfo lyricsLineInfo;
                Intrinsics.checkNotNullParameter(param, "param");
                if (param.getCustomSegmentInfo() != null) {
                    CustomSegmentInfo customSegmentInfo = param.getCustomSegmentInfo();
                    Intrinsics.checkNotNull(customSegmentInfo);
                    return customSegmentInfo.getLyricStartTime();
                }
                if (param.isFull()) {
                    TreeMap<Integer, LyricsLineInfo> lyricLines = param.getLyricLines();
                    if (lyricLines != null && (lyricsLineInfo = lyricLines.get(0)) != null) {
                        return lyricsLineInfo.getStartTime();
                    }
                    return param.getLyricStartTime();
                }
                return param.getLyricStartTime();
            }

            @Override // X.C0RXL
            public final void LIZ(KtvRecordParam param) {
                int lyricStartTime;
                int lyricStartTime2;
                LyricsLineInfo lyricsLineInfo;
                Intrinsics.checkNotNullParameter(param, "param");
                TuningData tuningData = param.getTuningData();
                tuningData.setVoiceTrack(param.getVoiceTrack());
                tuningData.setAudioPaths(param.getAudioPaths());
                tuningData.setAudioDurations(param.getAudioDurations());
                tuningData.setOriginTrack(param.getOriginTrack());
                tuningData.setOriginTrackPath(param.getOriginTrackPath());
                tuningData.setSubTrack(param.getSubTrack());
                tuningData.setSubTrackPath(param.getSubTrackPath());
                tuningData.setVideoDuration(param.getVideoDuration());
                if (param.getCustomSegmentInfo() != null) {
                    CustomSegmentInfo customSegmentInfo = param.getCustomSegmentInfo();
                    Intrinsics.checkNotNull(customSegmentInfo);
                    lyricStartTime = customSegmentInfo.getStartTimeOffset();
                } else if (param.isFull()) {
                    TreeMap<Integer, LyricsLineInfo> lyricLines = param.getLyricLines();
                    if (lyricLines != null && (lyricsLineInfo = lyricLines.get(0)) != null) {
                        lyricStartTime2 = lyricsLineInfo.getStartTime();
                    } else {
                        lyricStartTime2 = param.getLyricStartTime();
                    }
                    lyricStartTime = lyricStartTime2 - param.getLyricStartTime();
                } else {
                    lyricStartTime = 0;
                }
                tuningData.setAudioTrackStartTimeOffset(lyricStartTime);
            }

            @Override // X.C0RXL
            public final void LIZJ(InterfaceC739700StB callback) {
                Task<Void> task;
                Task<Void> task2;
                Intrinsics.checkNotNullParameter(callback, "callback");
                TaskCompletionSource<Void> taskCompletionSource = ReverberationDownloader.LIZ;
                TaskCompletionSource<Void> taskCompletionSource2 = ReverberationDownloader.LIZ;
                if (taskCompletionSource2 != null && (task2 = taskCompletionSource2.getTask()) != null && task2.isCompleted()) {
                    if (ReverberationDownloader.LIZIZ == 2) {
                        callback.LIZ(ReverberationDownloader.LIZJ);
                        return;
                    } else {
                        callback.onFail();
                        return;
                    }
                }
                TaskCompletionSource<Void> taskCompletionSource3 = ReverberationDownloader.LIZ;
                if (taskCompletionSource3 != null && (task = taskCompletionSource3.getTask()) != null && task.continueWith(new AContinuationS666S0100000_17(callback, 7)) != null) {
                    return;
                }
                callback.onFail();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new AbstractC1380720lvP() { // from class: X.0lvV
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new TextStickerService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SOA(false, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SP9() { // from class: X.0SQS
            @Override // X.C0SP9
            public final void LIZ(InfiniAdvanceEditorData bizModel) {
                Intrinsics.checkNotNullParameter(bizModel, "bizModel");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SR7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C714710Rty(GenericEffectMessageScene.EDIT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Intent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Long.valueOf(30000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Long.valueOf(5000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return C0S23.LIZ("INFEditActivity");
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C732330ShI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C732330ShI();
    }

    public static final Object invoke$300(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C1380740lvR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Long.valueOf(30000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Long.valueOf(5000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC429700GmL() { // from class: X.0StF
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                return i == 4;
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new EditTextInputScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C694510R5y();
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C694510R5y();
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Object() { // from class: X.0Rvj
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Object() { // from class: X.0Sbc
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C192338106j();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SAC(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C719250S3c(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Float.valueOf(0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C719250S3c(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InfiniTagPanelNetwork();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return C0T36.LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Object() { // from class: X.0Sux
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0T3P();
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C19785612Mp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("new_hashtag_toolbar_guide_keva", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Float.valueOf(1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Float.valueOf(1.5f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return C744230T1e.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC2259851DQm() { // from class: X.0SFl
            @Override // X.InterfaceC2259851DQm
            public final boolean LIZ() {
                return MusicDownloadUseUrlKey.LIZ();
            }

            @Override // X.InterfaceC2259851DQm
            public final boolean LIZLLL() {
                return MusicSupportStreamDownload.LIZ();
            }

            @Override // X.InterfaceC2259851DQm
            public final int LJ(String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                return VEUtils.checkAudioFile(filePath);
            }

            @Override // X.InterfaceC2259851DQm
            public final String LIZIZ(String str, String str2) {
                boolean z;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return "";
                }
                if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                    String strLJFF = C730780Sen.LIZ.LJFF(str, str2);
                    if (strLJFF != null && !StringsKt__StringsKt.isBlank(strLJFF)) {
                        return strLJFF;
                    }
                } else if (FileUtils.LIZ(str)) {
                    return str;
                }
                return "";
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
            @Override // X.InterfaceC2259851DQm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(com.ss.android.ugc.aweme.base.model.UrlModel r6, final java.lang.String r7, final X.InterfaceC722480SFn r8) {
                /*
                    r5 = this;
                    java.lang.String r0 = "scene"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "listener"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    r1 = 0
                    r4 = 0
                    if (r6 == 0) goto L31
                    java.util.List r0 = r6.getUrlList()
                    if (r0 == 0) goto L31
                    java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
                    java.lang.String r3 = (java.lang.String) r3
                L1a:
                    java.lang.String r2 = r6.getUrlKey()
                L1e:
                    if (r3 == 0) goto L2f
                    boolean r0 = kotlin.text.StringsKt.isBlank(r3)
                    if (r0 != 0) goto L2f
                    r0 = 0
                L27:
                    java.lang.String r1 = "null"
                    if (r0 == 0) goto L36
                    r8.onError(r3, r1)
                    return
                L2f:
                    r0 = 1
                    goto L27
                L31:
                    r3 = r4
                    if (r6 != 0) goto L1a
                    r2 = r4
                    goto L1e
                L36:
                    boolean r0 = com.ss.android.ugc.aweme.musicStream.MusicDownloadUseUrlKey.LIZ()
                    if (r0 == 0) goto L48
                    if (r2 == 0) goto L44
                    boolean r0 = kotlin.text.StringsKt.isBlank(r2)
                    if (r0 == 0) goto L48
                L44:
                    r8.onError(r3, r1)
                    return
                L48:
                    X.0Sen r1 = X.C730780Sen.LIZ
                    boolean r0 = com.ss.android.ugc.aweme.musicStream.MusicDownloadUseUrlKey.LIZ()
                    if (r0 == 0) goto L51
                    r4 = r2
                L51:
                    X.0SFm r0 = new X.0SFm
                    r0.<init>()
                    r1.LJI(r0, r3, r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C722460SFl.LIZJ(com.ss.android.ugc.aweme.base.model.UrlModel, java.lang.String, X.0SFn):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new InterfaceC1113840eyx() { // from class: X.0Rzr
            @Override // X.InterfaceC1113840eyx
            public final void LIZ(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tag);
                sb.append('|');
                sb.append(msg);
                C1G59.LIZLLL(c433190Gry, "CutSameSDK", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1113840eyx
            public final void LIZJ(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tag);
                sb.append('|');
                sb.append(msg);
                C1G59.LJII(c433190Gry, "CutSameSDK", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1113840eyx
            public final void LIZLLL(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tag);
                sb.append('|');
                sb.append(msg);
                C1G59.LJIJI(c433190Gry, "CutSameSDK", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1113840eyx
            public final void LJ(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tag);
                sb.append('|');
                sb.append(msg);
                C1G59.LJIILJJIL(c433190Gry, "CutSameSDK", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1113840eyx
            public final void LIZIZ(String tag, String msg, Throwable t2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(t2, "t");
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tag);
                sb.append('|');
                sb.append(msg);
                C1G59.LJII(c433190Gry, "CutSameSDK", StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new DAVLoggerListener() { // from class: X.0eZQ
            @Override // com.ss.ugc.android.davinciresource.jni.DAVLoggerListener
            public final void onLog(DAVLogLevel dAVLogLevel, String str) {
                int i;
                if (dAVLogLevel == null) {
                    i = -1;
                } else {
                    i = C1097930eZI.LIZ[dAVLogLevel.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    C433190Gry c433190Gry = C433190Gry.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("DAVResource:");
                                    sb.append(str);
                                    C1G59.LIZJ(c433190Gry, StringBuilderCache.release(sb));
                                    return;
                                }
                                C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("DAVResource:");
                                sb2.append(str);
                                C1G59.LJI(c433190Gry2, StringBuilderCache.release(sb2));
                                return;
                            }
                            C433190Gry c433190Gry3 = C433190Gry.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("DAVResource:");
                            sb3.append(str);
                            C1G59.LJIJ(c433190Gry3, StringBuilderCache.release(sb3));
                            return;
                        }
                        C433190Gry c433190Gry4 = C433190Gry.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("DAVResource:");
                        sb4.append(str);
                        C1G59.LJIILIIL(c433190Gry4, StringBuilderCache.release(sb4));
                        return;
                    }
                    C433190Gry c433190Gry5 = C433190Gry.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("DAVResource:");
                    sb5.append(str);
                    C1G59.LIZJ(c433190Gry5, StringBuilderCache.release(sb5));
                    return;
                }
                C433190Gry tag = C433190Gry.LIZIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("DAVResource:");
                sb6.append(str);
                String strRelease = StringBuilderCache.release(sb6);
                int i2 = C1G59.LIZ;
                Intrinsics.checkNotNullParameter(tag, "tag");
                C1G59.LJIILL(2, tag.getValue(), null, strRelease);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Object() { // from class: X.0S8F
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return C744230T1e.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new EffectDownloadMgr(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SEU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new EmptyEditStickerComponentV2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C737340SpN();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SEU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new DefaultStickerInnerApiHolder(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new DefaultStickerInnerApiHolder(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new EditStickerGestureInterceptorScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new FlashMobRecListNetworkApi();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new FlashMobHashTagNetworkApi();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C728790Sba();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C728790Sba();
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new AbstractC732600Shj() { // from class: X.0SoI
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Keva.getRepo("template_sticker_guide");
    }

    public static final Object invoke$410(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C1380740lvR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Paint(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Float.valueOf(1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Point();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new TextPaint(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return SetsKt__SetsJVMKt.setOf("CameraClientNavigationImpl.openTextEditActivity");
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new EditorSDK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C826260WMr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SKW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new CompileProbe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new FlashMobRecListNetworkApi();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SZX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("bugfix_flash_editor_show_state", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return (ToolsBitmapServiceApi) ServiceManagerExt.getOrNull(ToolsBitmapServiceApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return AVExternalServiceImpl.LIZ().monitorService().provideCrashReportService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return (FlashMobRecListNetworkApi.Api) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), FlashMobRecListNetworkApi.Api.class, 1104, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return (TagDataApi.Api) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), TagDataApi.Api.class, 1114, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return C2268221DjV.LIZ().LJIIZILJ().LJJJLZIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(Lists.notEmpty(C717400RyJ.LIZ.stickers));
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2182381AMn c2182381AMn = new C2182381AMn();
        C706850RhI c706850RhI = C706850RhI.LIZ;
        return new C0SWB(c2182381AMn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return ABManager.getInstance().getStringValue(true, "dynamic_template_test_music_id", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Lazy lazy = AdvKevaHelper.LIZ;
        return Keva.getRepo("adv_edit_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return AVExternalServiceImpl.LIZ().monitorService().provideCrashReportService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "add_sticker";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "text_add";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "sticker_apply_all";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "text_apply_all";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "sticker_apply_current";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "text_apply_current";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "audio_copy";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "sticker_copy";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "text_copy";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "audio_delete";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "sticker_delete";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "subtitle_delete";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "text_delete";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "video_delete";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "subtitle_edit";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "text_edit";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "audio_desalination";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "sticker_mirror";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "music_sync";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "video_range";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "text_audio";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "audio_replace";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "sticker_replace";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "video_reshoot";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "video_reverse";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "video_rotate";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "audio_speed";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "video_normal_speed";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "audio_spilt";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "video_spilt";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "add_sticker";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "subtitle_style";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "text_style";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "auto_subtitle";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "audio_volume";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "video_volume";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(DuxUnitExtensionKt.dp2px(64));
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(DuxUnitExtensionKt.dp2px(72));
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(C0SW2.LIZ(1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(C0SW2.LIZ(4.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZJ = "video_transaction";
        return c724510SNi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SQX(false, 0, 0, ToolsSeekBarState.Action.VIDEO_CHANGE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2268221DjV.LIZ().getBridgeService().getClass();
        return Boolean.FALSE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return CollectionsKt__CollectionsKt.arrayListOf(new InterfaceC739810StM() { // from class: X.0Skb
            public final Pair<Integer, Integer> LIZ = C2276561Dwx.LIZJ(false);
            public final Gson LIZIZ = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();

            @Override // X.InterfaceC739810StM
            public final boolean LIZIZ(StickerItemModel sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                return sticker.isTextSticker();
            }

            @Override // X.InterfaceC739810StM
            public final void LIZ(StickerItemModel sticker) {
                boolean z;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                System.currentTimeMillis();
                try {
                    TextStickerData textStickerData = (TextStickerData) this.LIZIZ.fromJson(sticker.extra, TextStickerData.class);
                    if (textStickerData == null) {
                        return;
                    }
                    if (textStickerData.getNormalizedCenterX() == 0.5f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && textStickerData.getX() > 0.0f) {
                        textStickerData.setNormalizedCenterX(textStickerData.getX() / this.LIZ.getFirst().floatValue());
                    }
                    if (textStickerData.getNormalizedCenterY() == 0.5f && textStickerData.getY() > 0.0f) {
                        textStickerData.setNormalizedCenterY(textStickerData.getY() / this.LIZ.getSecond().floatValue());
                    }
                    String json = this.LIZIZ.toJson(textStickerData);
                    if (json == null) {
                        json = sticker.extra;
                    }
                    sticker.extra = json;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ser3.res3.vi.leg20", "pr", "java/lang/Exception", ProfileManager.VERSION);
                    C737430SpW.LIZIZ(O.C("[TextStickerDataModifier:process] ", e.getMessage()));
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("adjust_sticker_restore_timing", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C740200Stz(false, null, EnableEditCreationNewCustomTag.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("show_key_board_when_no_window_focus_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(C715650RvU.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(Process.is64Bit());
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2268221DjV.LIZ().LJJIJIIJI();
        return new ResourceManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Double.valueOf(KtvLETargetLufs.INSTANCE.getEditTargetLufs());
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Double.valueOf(KtvLETargetLufs.INSTANCE.getRecordTargetLufs());
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return (FlashMobHashTagNetworkApi.Api) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), FlashMobHashTagNetworkApi.Api.class, 1104, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return (FlashMobInspirationApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), FlashMobInspirationApi.class, 1104, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new String[]{"1231969", "1231970"};
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        String[] strArr = InterceptEnterOldEditPage.LIZ;
        return ArraysKt___ArraysKt.toMutableSet((Object[]) InterceptEnterOldEditPage.LIZIZ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C0SUE c0sue = ThemeStore.LIZ;
        if (c0sue != null) {
            c0sue.LIZLLL();
        }
        return new C0SNN(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        final TextPanelTab textPanelTab = TextPanelTab.BUBBLE;
        mutableLiveData.setValue(new Object(textPanelTab) { // from class: X.0SNy
            {
                Intrinsics.checkNotNullParameter(textPanelTab, "tab");
            }
        });
        return mutableLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return (IAlbumService) ServiceManager.getService(IAlbumService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        HashMap<String, Object> map = C0SO6.LIZ;
        return (Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(C0SW1.LIZ(72.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return BitmapFactory.decodeResource(C0SYK.LIZ().getResources(), R.drawable.__res_0x7f0828bf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return BitmapFactory.decodeResource(C0SYK.LIZ().getResources(), R.drawable.__res_0x7f0828c0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new FrameLayout(C2268221DjV.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        final Context contextLIZ = C0SYK.LIZ();
        return new OrientationEventListener(contextLIZ) { // from class: X.0SYH
            public final /* synthetic */ Context LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLIZ, 3);
                this.LIZ = contextLIZ;
            }

            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i) {
                final int i2 = this.LIZ.getResources().getConfiguration().orientation;
                if (i2 != 0 && i2 != OrientationManager.LIZIZ) {
                    OrientationManager.LIZIZ = i2;
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        synchronized (OrientationManager.LIZ) {
                            Iterator<C0SYJ> it = OrientationManager.LIZJ.iterator();
                            while (it.hasNext()) {
                                it.next().onOrientationChanged();
                            }
                        }
                        return;
                    }
                    OrientationManager.LIZLLL.post(new Runnable(i2) { // from class: X.0SYI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            synchronized (OrientationManager.LIZ) {
                                Iterator<C0SYJ> it2 = OrientationManager.LIZJ.iterator();
                                while (it2.hasNext()) {
                                    it2.next().onOrientationChanged();
                                }
                            }
                        }
                    });
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2268221DjV.LIZ().LJJIL().LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2268221DjV.LIZ().LJ().LIZ();
        return new C0S78() { // from class: X.0S77
            @Override // X.C0S78
            public final void LIZ() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C729010Sbw(GeneralPostLoadingStatus.LOADING, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return (FlashMobInspirationApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), FlashMobInspirationApi.class, 1104, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(!AbiUtil.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C0SQT c0sqt = ADVEditorSupportSoundEffect.LIZIZ;
        C0SQT c0sqt2 = (C0SQT) aBManager.getValueSafely(true, "advance_editor_support_sound_effect", 31744, C0SQT.class, c0sqt);
        if (c0sqt2 != null) {
            return c0sqt2;
        }
        return c0sqt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_opt_tool_bar_guide_hide", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "anchor_control_info_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_publish_dynamic_image_read_text_extract_sound", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        SkipExtractCoverConfig skipExtractCoverConfig = SkipExtractCoverTaskSwitch.LIZ;
        SkipExtractCoverConfig skipExtractCoverConfig2 = (SkipExtractCoverConfig) aBManager.getValueSafely(true, "edit_skip_extract_cover_switch_2", 31744, SkipExtractCoverConfig.class, skipExtractCoverConfig);
        if (skipExtractCoverConfig2 == null) {
            SkipExtractCoverConfig skipExtractCoverConfig3 = SkipExtractCoverTaskSwitch.LIZ;
            return skipExtractCoverConfig;
        }
        return skipExtractCoverConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("edit_skip_extract_cover_use_ve_device_mem_switch", -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_preview_close_touch_space_exit_experiment", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "publish_preview_feed_components_style_experiment", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_preview_page_animation_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C714890RuG c714890RuG = (C714890RuG) ABManager.getInstance().getValueSafely(true, "advance_editor_refactor_bottom_bar_config", 31744, C714890RuG.class, AdvanceEditorBottomBarConfigV2.LIZ);
        if (c714890RuG == null) {
            return new C714890RuG(true, C714890RuG.LIZJ);
        }
        return c714890RuG;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        NLEDropFrameParams nLEDropFrameParams = EditDropFrameParamsExp.LIZ;
        NLEDropFrameParams nLEDropFrameParams2 = (NLEDropFrameParams) aBManager.getValueSafely(true, "edit_opt_2022_drop_frame_param_exp", 31744, NLEDropFrameParams.class, nLEDropFrameParams);
        if (nLEDropFrameParams2 == null) {
            NLEDropFrameParams nLEDropFrameParams3 = EditDropFrameParamsExp.LIZ;
            return nLEDropFrameParams;
        }
        return nLEDropFrameParams2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2268221DjV.LIZ().LJJZZI().LIZJ().LIZ();
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2268221DjV.LIZ().LJJZZI().LIZJ().LIZJ();
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "save_draft_add_user_action_params_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "advance_editor_draft_music_restore", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "advance_editor_exit_check_pack_lock_state", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        com.ss.android.ugc.aweme.framework.services.ServiceManager serviceManager = com.ss.android.ugc.aweme.framework.services.ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
        if (iAVInitialIzerConfigProviderService != null) {
            return iAVInitialIzerConfigProviderService.getICreativeStyleActionSheetService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_new_text_sticker_mask_issue_repair", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        final C728440Sb1 c728440Sb1 = new C728440Sb1(576, 1024, 28);
        return new InterfaceC722160SEh(c728440Sb1) { // from class: X.0SbD
            public final C728440Sb1 LIZ;

            {
                Intrinsics.checkNotNullParameter(c728440Sb1, "config");
                this.LIZ = c728440Sb1;
            }

            @Override // X.InterfaceC722160SEh
            public final void LIZ(Application application, Gson gson) {
                C706850RhI c706850RhI = C706850RhI.LIZ;
                C728570SbE editStickerLog = new C0SE9() { // from class: X.0SbE
                    @Override // X.C0SE9
                    public final void LIZ(Throwable th) {
                        CrashlyticsWrapper.log(6, "Teen_DmtEditStickerLog", th.getMessage());
                    }

                    @Override // X.C0SE9
                    public final void d(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CrashlyticsWrapper.log(3, "Teen_DmtEditStickerLog", msg);
                    }

                    @Override // X.C0SE9
                    public final void i(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CrashlyticsWrapper.log(4, "Teen_DmtEditStickerLog", msg);
                    }
                };
                C728590SbG editStickerToast = new InterfaceC728600SbH() { // from class: X.0SbG
                };
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(editStickerLog, "editStickerLog");
                Intrinsics.checkNotNullParameter(editStickerToast, "editStickerToast");
                C728440Sb1 config = this.LIZ;
                Intrinsics.checkNotNullParameter(config, "config");
                if (!C728550SbC.LJI) {
                    C728550SbC.LIZ = application;
                    if (gson == null) {
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.enableComplexMapKeySerialization();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new com.ss.android.ugc.tools.type_adapter.BooleanAsIntTypeAdapter());
                        Gson gsonCreate = gsonBuilder.create();
                        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
                        C728550SbC.LIZIZ = gsonCreate;
                    } else {
                        C728550SbC.LIZIZ = gson;
                    }
                    C728550SbC.LIZJ = config;
                    C728550SbC.LIZLLL = c706850RhI;
                    C728550SbC.LJ = editStickerLog;
                    C728550SbC.LJFF = editStickerToast;
                    C728550SbC.LJI = true;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        Context context = C723210SIi.LIZ().LIZ;
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "studio_optim_sidebar_edit_max_item_count", 31744, 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.enableComplexMapKeySerialization();
        gsonBuilder.registerTypeAdapter(Integer.TYPE, new com.ss.android.ugc.tools.type_adapter.BooleanAsIntTypeAdapter());
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C713920Rsh c713920Rsh = VolumeAdjustmentOpt.LIZ;
        C713920Rsh c713920Rsh2 = (C713920Rsh) aBManager.getValueSafely(true, "generic_template_volume_adjust_opt", 31744, C713920Rsh.class, c713920Rsh);
        if (c713920Rsh2 == null) {
            C713920Rsh c713920Rsh3 = VolumeAdjustmentOpt.LIZ;
            return c713920Rsh;
        }
        return c713920Rsh2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2317371Fga.LJJIII.LJJIIZ();
        return Boolean.valueOf(!DraftServiceOld.LIZ.LJIIJJI(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$205(kotlin.jvm.internal.AFLambdaS315S0000000_17 r3) {
        /*
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r2 = "use_open_gl_three"
            r0 = 31744(0x7c00, float:4.4483E-41)
            r1 = 1
            int r0 = r3.getIntValue(r1, r2, r0, r1)
            if (r0 != r1) goto L1c
            X.0SDR r0 = X.C0SDR.LIZ
            boolean r0 = X.C0SDR.LJFF()
            if (r0 != 0) goto L1c
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L1c:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS315S0000000_17.invoke$205(kotlin.jvm.internal.AFLambdaS315S0000000_17):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_adv_support_state_changed", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C725150SPu[] c725150SPuArr = ADVEditorBottomDisableFeatureConfig.LIZ;
        C725150SPu[] c725150SPuArr2 = (C725150SPu[]) aBManager.getValueSafely(true, "advance_editor_bottom_disable_feature_config", 31744, C725150SPu[].class, c725150SPuArr);
        if (c725150SPuArr2 != null) {
            return c725150SPuArr2;
        }
        return c725150SPuArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C725000SPf[] c725000SPfArr = AdvanceEditorBottomBarCutConfig.LIZ;
        C725000SPf[] c725000SPfArr2 = (C725000SPf[]) aBManager.getValueSafely(true, "advance_editor_bottom_cut_config", 31744, C725000SPf[].class, c725000SPfArr);
        if (c725000SPfArr2 != null) {
            return c725000SPfArr2;
        }
        return c725000SPfArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C725000SPf[] c725000SPfArr = AdvanceEditorBottomBarEffectConfig.LIZ;
        C725000SPf[] c725000SPfArr2 = (C725000SPf[]) aBManager.getValueSafely(true, "advance_editor_bottom_effect_config", 31744, C725000SPf[].class, c725000SPfArr);
        if (c725000SPfArr2 != null) {
            return c725000SPfArr2;
        }
        return c725000SPfArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C725000SPf[] c725000SPfArr = AdvanceEditorBottomBarMusicConfig.LIZ;
        C725000SPf[] c725000SPfArr2 = (C725000SPf[]) aBManager.getValueSafely(true, "advance_editor_bottom_music_config", 31744, C725000SPf[].class, c725000SPfArr);
        if (c725000SPfArr2 != null) {
            return c725000SPfArr2;
        }
        return c725000SPfArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C725000SPf[] c725000SPfArr = AdvanceEditorBottomBarSoundEffectConfig.LIZ;
        C725000SPf[] c725000SPfArr2 = (C725000SPf[]) aBManager.getValueSafely(true, "advance_editor_bottom_sound_effect_config", 31744, C725000SPf[].class, c725000SPfArr);
        if (c725000SPfArr2 != null) {
            return c725000SPfArr2;
        }
        return c725000SPfArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C725000SPf[] c725000SPfArr = AdvanceEditorBottomBarStickerConfig.LIZ;
        C725000SPf[] c725000SPfArr2 = (C725000SPf[]) aBManager.getValueSafely(true, "advance_editor_bottom_sticker_config", 31744, C725000SPf[].class, c725000SPfArr);
        if (c725000SPfArr2 != null) {
            return c725000SPfArr2;
        }
        return c725000SPfArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "editkit_pack_editor_crash", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "add_main_track_into_audios", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_edit_kit_audio", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_edit_kit_audio_first_frame_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_edit_kit_audio_fix_image_use_template_origin_voice", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_edit_kit_audio_lifecycle_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_adv_sound_effect_resource_npe_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_sticker_is_dynamic_fun_fix_v2", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "undo_batching_use_int", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_text_template_bbox", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_slardar_crash_fix_audio_anr", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_enable_slides_template_pinch_draw_line", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "editkit_window_optimized", 31744, true) && !EnableEditKitAudio.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_music_ugc_note_image_edit_bugfix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C725230SQc[] c725230SQcArr = ADVEditorSoundEffectTabs.LIZ;
        return new C724910SOw(null, 0, null, "", (C725230SQc[]) ADVEditorSoundEffectTabs.LIZIZ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creation_publish_preview_v2_landing_fake_personal_page", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiFrameAPI.class, false);
        if (serviceFromMap != null) {
            return (IPoiFrameAPI) serviceFromMap;
        }
        return PoiFrameService.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_forbid_enter_text_panel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("sticker_drag_perf_span_setting", 200L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C728610SbI(C728670SbO.LIZJ().LIZ, C728670SbO.LIZJ().LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C2182381AMn c2182381AMn = new C2182381AMn();
        C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11735c);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        C0SWH c0swh = new C0SWH(c2182381AMn);
        MobClickUtils.LIZ();
        return c0swh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_page_effect_template_music_recover", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(C2268221DjV.LIZ().getAccountService().getCurUser().isHideSearch());
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        int i = BaseSticker.H;
        paint.setStrokeWidth(BaseSticker.f14093J);
        paint.setAntiAlias(true);
        paint.setColor(-1996554240);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_slardar_crash_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "text_mode_is_open_snapshot_async_when_share", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return (C696380RDd) SettingsManager.getInstance().getValueSafely("note_studio_optim_sidebar_list", C696380RDd.class, C721980SDp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setTextSize(UIUtils.sp2px(10.0f));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("text_sticker_font_size_setting", 33));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        int i = BaseSticker.H;
        paint.setStrokeWidth(BaseSticker.f14093J);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C739450Ssm(null, null, null, null, HashtagStickerOperationType.DEFAULT.getType(), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_new_template_bug", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_record_sticker_rotation", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sticker_layer_adjustment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setTextSize(UIUtils.sp2px(10.0f));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_edit_disable_auto_enhance", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setTextSize(UIUtils.sp2px(10.0f));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        int i = BaseSticker.H;
        paint.setStrokeWidth(BaseSticker.f14093J);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        paint.setAntiAlias(true);
        paint.setTextSize(UIUtils.sp2px(8.0f));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setTextSize(UIUtils.sp2px(10.0f));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_record_music_panel_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "studio_intercept_enter_old_edit_page", 31744, InterceptEnterOldEditPage.LIZ);
        if (strArr == null) {
            return new String[0];
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C0SU0 c0su0LIZ;
        C0SUE c0sue = ThemeStore.LIZ;
        if (c0sue == null || (c0su0LIZ = c0sue.LIZ()) == null) {
            return new C0SU0(null, null, null, 31);
        }
        return c0su0LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C470960ISd c470960ISdLIZJ;
        C0SUE c0sue = ThemeStore.LIZ;
        if (c0sue == null || (c470960ISdLIZJ = c0sue.LIZJ()) == null) {
            return new C470960ISd(null, 7);
        }
        return c470960ISdLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_record_the_2nd_support_add_delay_in_musin_api", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        int i;
        if (ABManager.getInstance().getBooleanValue(true, "adv_editor_add_audio_text_enable", 31744, false)) {
            i = R.string.__res_0x7f1102a9;
        } else {
            i = R.string.__res_0x7f1102a8;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "asnle_enable_effect_segment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "note_support_brush", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        EditAutoLoadMusicUseLocalCloudConfig.Config config = EditAutoLoadMusicUseLocalCloudConfig.LIZ;
        EditAutoLoadMusicUseLocalCloudConfig.Config config2 = (EditAutoLoadMusicUseLocalCloudConfig.Config) aBManager.getValueSafely(true, "edit_auto_load_music_use_local_cloud_config", 31744, EditAutoLoadMusicUseLocalCloudConfig.Config.class, config);
        if (config2 == null) {
            EditAutoLoadMusicUseLocalCloudConfig.Config config3 = EditAutoLoadMusicUseLocalCloudConfig.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_hotspot_fire_tag", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "awe_camera_enable_acc_web_image", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "text_sticker_end_time_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        EditAutoLoadMusicUseRecomConfig.Config config = EditAutoLoadMusicUseRecomConfig.LIZIZ;
        EditAutoLoadMusicUseRecomConfig.Config config2 = (EditAutoLoadMusicUseRecomConfig.Config) aBManager.getValueSafely(true, "edit_auto_load_music_use_recom_config", 31744, EditAutoLoadMusicUseRecomConfig.Config.class, config);
        if (config2 == null) {
            EditAutoLoadMusicUseRecomConfig.LIZ.getClass();
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_download_use_url_key", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("music_stream_on_edit_cached_time_buffer", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("music_stream_on_edit_loading_lap", 16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiFrameAPI.class, false);
        if (serviceFromMap != null) {
            return (IPoiFrameAPI) serviceFromMap;
        }
        return PoiFrameService.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "stream_wave_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "adv_acc_camera_ai_clip_video_max_duration", 31744, 60));
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "adv_acc_camera_ai_clip_track_duration", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_publish_cover_edit_render_info_by_resource", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_enable_click_through_transparent_area", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "create_sticker_transparent_threshold", 31744, 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "create_sticker_transparent_width_height", 31744, 0.05f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C725230SQc[] c725230SQcArr = ADVEditorSoundEffectTabs.LIZ;
        C725230SQc[] c725230SQcArr2 = (C725230SQc[]) aBManager.getValueSafely(true, "advance_editor_sound_effect_tab_list", 31744, C725230SQc[].class, c725230SQcArr);
        if (c725230SQcArr2 != null) {
            return c725230SQcArr2;
        }
        return c725230SQcArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_basic_uei_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_memory_trim_config", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        boolean z = false;
        if (CreateEnableTemplate.LIZ() && ABManager.getInstance().getBooleanValue(true, "edit_page_slip_support_generic_template_for_multi_image", 31744, false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_downgrade_algo_when_drag_image_interval", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_downgrade_algo_when_drag_image_interval", 31744, -1) == -1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_image_album_reedit_edit", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_large_transaction", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_large_transaction_not_replace_intent", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "extract_frame_and_feature_opt_v2_use_in_edit_template", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_fix_composer_recreate_record_activity", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ABManager aBManager = ABManager.getInstance();
        C725500SRd c725500SRd = ADVEditorSupportEffect.LIZIZ;
        C725500SRd c725500SRd2 = (C725500SRd) aBManager.getValueSafely(true, "advance_editor_support_effect", 31744, C725500SRd.class, c725500SRd);
        if (c725500SRd2 != null) {
            return c725500SRd2;
        }
        return c725500SRd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_fix_duet_image_to_video", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        if (AbiUtil.LIZ()) {
            return ImagePixelMaxSize32Bit.LIZ;
        }
        return new ImagePixelMaxSize32Bit.MaxSize(960, 1440, OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxH.OPTION_H);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_change_record_duration", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_effect_no_origin_bugfix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_microphone_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "replace_nle_by_preset", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "social_cam_fix_cover_choose", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_camera_specifications_record_music_scroll", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_sc_fix_intent_params", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(InterfaceC740980SvF.class.getClassLoader(), new Class[]{InterfaceC740980SvF.class}, new C1278530jGa());
        if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
            return (InterfaceC740980SvF) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.delegate.IListenableActivityRegistryDelegate");
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        return new C0SJL(null, new Pair(CollectionsKt__CollectionsKt.emptyList(), Boolean.FALSE), new Pair(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsKt.emptyList(), "first_landing", "", 0, false, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Function1<C0S1Y, Unit> function1LIZJ;
        C0S1Y c0s1y = new C0S1Y(null);
        com.ss.android.ugc.aweme.framework.services.ServiceManager serviceManager = com.ss.android.ugc.aweme.framework.services.ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiModelService iCreativexLibApiModelService = (ICreativexLibApiModelService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiModelService.class));
        if (iCreativexLibApiModelService != null && (function1LIZJ = iCreativexLibApiModelService.LIZJ()) != null) {
            function1LIZJ.invoke(c0s1y);
        }
        return c0s1y;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        int i;
        if (AbiUtil.LIZ()) {
            i = C2317371Fga.LIZ.getResources().getDisplayMetrics().heightPixels;
        } else {
            i = C2317371Fga.LIZ.getResources().getDisplayMetrics().heightPixels / 2;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        int i;
        if (AbiUtil.LIZ()) {
            i = C2317371Fga.LIZ.getResources().getDisplayMetrics().widthPixels;
        } else {
            i = C2317371Fga.LIZ.getResources().getDisplayMetrics().widthPixels / 2;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        List<String> list = EffectPoiStyleManager.LIZ;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = EffectPoiStyleManager.LJIIJ.keySet().iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        linkedHashSet.add(EffectPoiStyleManager.LJIIIIZZ);
        linkedHashSet.add(EffectPoiStyleManager.LJIIIZ);
        linkedHashSet.add(EffectPoiStyleManager.LJFF);
        linkedHashSet.add(EffectPoiStyleManager.LJ);
        linkedHashSet.add(EffectPoiStyleManager.LJI);
        return CollectionsKt___CollectionsKt.toList(linkedHashSet);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(new DashPathEffect(new float[]{20.0f, 10.0f}, 0.0f));
        paint.setAntiAlias(true);
        int i = BaseSticker.H;
        paint.setStrokeWidth(BaseSticker.f14093J);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        HashTagInteractStickerViewNew hashTagInteractStickerViewNew = new HashTagInteractStickerViewNew(applicationLIZIZ, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hashTagInteractStickerViewNew, new FrameLayout.LayoutParams(-2, -2));
        hashTagInteractStickerViewNew.setClipChildren(false);
        hashTagInteractStickerViewNew.setClipToPadding(false);
        hashTagInteractStickerViewNew.setScaleX(0.8f);
        hashTagInteractStickerViewNew.setScaleY(0.8f);
        return hashTagInteractStickerViewNew;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(new DashPathEffect(new float[]{20.0f, 10.0f}, 0.0f));
        paint.setAntiAlias(true);
        int i = BaseSticker.H;
        paint.setStrokeWidth(BaseSticker.f14093J);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C726010STc c726010STcLIZIZ;
        C0SUE c0sue = ThemeStore.LIZ;
        if (c0sue == null || (c726010STcLIZIZ = c0sue.LIZIZ()) == null) {
            return new C726010STc(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, NitaOptAB.OPEN_ALL);
        }
        return c726010STcLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ActionType actionType : ActionType.values()) {
            linkedHashMap.put(actionType.getNameId(), Integer.valueOf(actionType.getResId()));
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        String effectId;
        List<C1371380lgL> listLJI = C0T36.LJIIIIZZ().LJI();
        Intrinsics.checkNotNullExpressionValue(listLJI, "getFontList(...)");
        ArrayList arrayList = new ArrayList();
        for (C1371380lgL c1371380lgL : listLJI) {
            C1371380lgL c1371380lgL2 = c1371380lgL;
            Effect effect = c1371380lgL2.LJIILIIL;
            String effectId2 = null;
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            if (!Intrinsics.areEqual(effectId, "1136038")) {
                Effect effect2 = c1371380lgL2.LJIILIIL;
                if (effect2 != null) {
                    effectId2 = effect2.getEffectId();
                }
                if (!Intrinsics.areEqual(effectId2, "1136037")) {
                    arrayList.add(c1371380lgL);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0T1A] */
    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C0GU1 fontPlatform;
        C0T1T c0t1t = new C0T1T() { // from class: X.0T2z
            @Override // X.C0T1T
            public final void LIZ(C0T12 effectConfig, C0GU1 effectPlatform) {
                C504480Jjf c504480Jjf = new C1FSP() { // from class: X.0Jjf
                    @Override // X.C1FSP
                    public final void LIZIZ() {
                        try {
                            TerminalMonitor.monitorStatusRate("effect_text_res_download_suc_rate", 0, new JSONObject());
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex.eff5", "mores4dowsuc", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }

                    @Override // X.C1FSP
                    public final void LIZJ() {
                        try {
                            TerminalMonitor.monitorStatusRate("effect_text_font_download_suc_rate", 0, new JSONObject());
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex.eff5", "mofondowsuc", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }

                    @Override // X.C1FSP
                    public final void LIZ(String effectId, Throwable th) {
                        String stackTraceAsString;
                        Intrinsics.checkNotNullParameter(effectId, "effectId");
                        if (th != null) {
                            stackTraceAsString = Throwables.getStackTraceAsString(th);
                        } else {
                            stackTraceAsString = "";
                        }
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("effectId", effectId);
                            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
                            TerminalMonitor.monitorStatusRate("effect_text_res_download_suc_rate", 1, jSONObject);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.tex.eff5", "mores4dowfa", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }

                    @Override // X.C1FSP
                    public final void LIZLLL(String effectId, Throwable th) {
                        String stackTraceAsString;
                        Intrinsics.checkNotNullParameter(effectId, "effectId");
                        if (th != null) {
                            stackTraceAsString = Throwables.getStackTraceAsString(th);
                        } else {
                            stackTraceAsString = "";
                        }
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("effectId", effectId);
                            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
                            TerminalMonitor.monitorStatusRate("effect_text_font_download_suc_rate", 1, jSONObject);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.tex.eff5", "mofondowfa", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                C0T1B config = C0T31.LIZ();
                C0GDR fontPlatform2 = C0T31.LIZIZ;
                if (fontPlatform2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontEffectPlatform");
                    fontPlatform2 = null;
                }
                InterfaceC726820SWf interfaceC726820SWf = C0T31.LIZJ;
                C0T34 c0t34 = C0T31.LIZLLL;
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(fontPlatform2, "fontPlatform");
                if (!C744690T2y.LIZLLL) {
                    if (!C0T31.LJ) {
                        C0T31.LIZ = config;
                        C0T31.LIZIZ = fontPlatform2;
                        C0T31.LIZJ = interfaceC726820SWf;
                        C0T31.LIZLLL = c0t34;
                        C0T31.LJ = true;
                    }
                    C744690T2y.LIZ = effectConfig;
                    C744690T2y.LIZIZ = effectPlatform;
                    C744690T2y.LIZJ = c504480Jjf;
                    C744690T2y.LIZLLL = true;
                }
            }
        };
        C0T1B c0t1b = new C0T1B(new C0T1E() { // from class: X.0T1A
            @Override // X.C0T1E
            public final C0RNW LIZ(C744010T0i contentView, C0T10 c0t10) {
                Intrinsics.checkNotNullParameter(contentView, "contentView");
                return new C0RNW(contentView, c0t10, true, true);
            }
        });
        if (StoryOptimizeSwitch.LJII()) {
            fontPlatform = EffectPlatformExtension.LIZLLL();
        } else {
            fontPlatform = AVServiceImpl.LIZ().effectService().createFontEffectPlatform(C2268221DjV.LIZIZ());
        }
        Intrinsics.checkNotNull(fontPlatform);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        C0T30 c0t30 = new C0T34() { // from class: X.0T30
            @Override // X.C0T34
            public final void LIZ(C1371380lgL c1371380lgL, boolean z, Exception exc) {
                String str;
                String str2;
                String str3;
                String str4;
                String strLIZ = "";
                if (z) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (c1371380lgL == null || (str3 = c1371380lgL.LIZIZ) == null) {
                            str3 = "";
                        }
                        jSONObject.put("font_title", str3);
                        if (c1371380lgL != null && (str4 = c1371380lgL.LJ) != null) {
                            strLIZ = str4;
                        }
                        jSONObject.put("font_name", strLIZ);
                        TerminalMonitor.monitorStatusRate("font_resource_download_error_state", 0, jSONObject);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex.tex29", "modowd", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (c1371380lgL == null || (str = c1371380lgL.LIZIZ) == null) {
                        str = "";
                    }
                    jSONObject2.put("font_title", str);
                    if (c1371380lgL == null || (str2 = c1371380lgL.LJ) == null) {
                        str2 = "";
                    }
                    jSONObject2.put("font_name", str2);
                    if (exc != null) {
                        strLIZ = C1785210wRo.LIZ(exc);
                    }
                    jSONObject2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, strLIZ);
                    TerminalMonitor.monitorStatusRate("font_resource_download_error_state", 1, jSONObject2);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.tex.tex29", "modowd", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        };
        Intrinsics.checkNotNullParameter(fontPlatform, "fontPlatform");
        if (!C0T31.LJ) {
            C0T31.LIZ = c0t1b;
            C0T31.LIZIZ = fontPlatform;
            C0T31.LIZJ = aVScreenAdaptPresenter;
            C0T31.LIZLLL = c0t30;
            C0T31.LJ = true;
        }
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        c0t36LJIIIIZZ.LJIIIZ = new C0T32(c0t1b.LIZ, (C0T34) c0t30, true);
        c0t36LJIIIIZZ.LJIIIIZZ = fontPlatform;
        c0t36LJIIIIZZ.LJIIJ = true;
        return c0t1t;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C730310Se2());
        arrayList.add(new C717010Rxg());
        arrayList.add(new C717000Rxf());
        arrayList.add(new InterfaceC716880RxT<ClipAnimatorDecoration>() { // from class: X.0Rsx
            @Override // X.InterfaceC716880RxT
            public final IClipDecoration LIZ(NLETrackSlot clip) {
                String strLIZ;
                NLEVideoAnimation nLEVideoAnimation;
                NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL;
                NLEResourceNode nLEResourceNodeLIZJ;
                NLEVideoAnimation nLEVideoAnimation2;
                NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL2;
                Intrinsics.checkNotNullParameter(clip, "clip");
                ArrayList<NLEVideoAnimation> arrayListLJJLIL = clip.LJJLIL();
                String strLJ = null;
                if (arrayListLJJLIL != null && (nLEVideoAnimation2 = (NLEVideoAnimation) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIL)) != null && (nLESegmentVideoAnimationLJJJIL2 = nLEVideoAnimation2.LJJJIL()) != null) {
                    strLIZ = nLESegmentVideoAnimationLJJJIL2.LIZ();
                } else {
                    strLIZ = null;
                }
                ArrayList<NLEVideoAnimation> arrayListLJJLIL2 = clip.LJJLIL();
                if (arrayListLJJLIL2 != null && (nLEVideoAnimation = (NLEVideoAnimation) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIL2)) != null && (nLESegmentVideoAnimationLJJJIL = nLEVideoAnimation.LJJJIL()) != null && (nLEResourceNodeLIZJ = nLESegmentVideoAnimationLJJJIL.LIZJ()) != null) {
                    strLJ = nLEResourceNodeLIZJ.LJ();
                }
                return new ClipAnimatorDecoration(strLIZ, strLJ);
            }
        });
        arrayList.add(new InterfaceC716880RxT<ClipVideoCompileInfoDecoration>() { // from class: X.0S6Q
            @Override // X.InterfaceC716880RxT
            public final IClipDecoration LIZ(NLETrackSlot clip) {
                Intrinsics.checkNotNullParameter(clip, "clip");
                String extra = clip.getExtra("video_codec");
                String extra2 = clip.getExtra("video_fps");
                String extra3 = clip.getExtra("video_bitrate");
                if ((extra == null || extra.length() == 0) && ((extra2 == null || extra2.length() == 0) && (extra3 == null || extra3.length() == 0))) {
                    return null;
                }
                return new ClipVideoCompileInfoDecoration(new InfiniVideoCompileInfo(C766910Tvy.LIZLLL(extra2), C766910Tvy.LIZLLL(extra2), C766910Tvy.LIZLLL(extra2)));
            }
        });
        arrayList.add(new C714600Rtn());
        arrayList.add(new InterfaceC716880RxT<ClipScaleAnimationDecoration>() { // from class: X.0Rxc
            @Override // X.InterfaceC716880RxT
            public final IClipDecoration LIZ(NLETrackSlot clip) {
                NLESegmentImageVideoAnimation nLESegmentImageVideoAnimationLJII;
                Intrinsics.checkNotNullParameter(clip, "clip");
                ArrayList<NLEVideoAnimation> arrayListLJJLIL = clip.LJJLIL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIL, "getVideoAnims(...)");
                Iterator<NLEVideoAnimation> it = arrayListLJJLIL.iterator();
                while (it.hasNext()) {
                    NLEVideoAnimation next = it.next();
                    NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL = next.LJJJIL();
                    if (((nLESegmentVideoAnimationLJJJIL instanceof NLESegmentImageVideoAnimation) && (nLESegmentImageVideoAnimationLJII = (NLESegmentImageVideoAnimation) nLESegmentVideoAnimationLJJJIL) != null) || (nLESegmentImageVideoAnimationLJII = NLESegmentImageVideoAnimation.LJII(next.LJJJIL())) != null) {
                        if (nLESegmentImageVideoAnimationLJII.LJIIJ() && nLESegmentImageVideoAnimationLJII.LJIIJJI() && nLESegmentImageVideoAnimationLJII.LIZLLL()) {
                            return new ClipScaleAnimationDecoration(nLESegmentImageVideoAnimationLJII.LJIIIIZZ(), nLESegmentImageVideoAnimationLJII.LJIIIZ(), nLESegmentImageVideoAnimationLJII.getDuration(), Long.valueOf(next.LJIIJJI() / 1000), Long.valueOf(next.LIZIZ() / 1000));
                        }
                    }
                }
                return null;
            }
        });
        arrayList.add(new C716980Rxd());
        arrayList.add(new C714030Rss());
        arrayList.add(new InterfaceC716880RxT<ClipSpeedDecoration>() { // from class: X.0Rtm
            @Override // X.InterfaceC716880RxT
            public final IClipDecoration LIZ(NLETrackSlot clip) {
                Intrinsics.checkNotNullParameter(clip, "clip");
                return new ClipSpeedDecoration(NLESegmentVideo.dynamicCast((NLENode) clip.LJJLIIIJILLIZJL()).getAbsSpeed());
            }
        });
        arrayList.add(new InterfaceC716880RxT<ClipLivePhotoDecoration>() { // from class: X.0SeG
            @Override // X.InterfaceC716880RxT
            public final IClipDecoration LIZ(NLETrackSlot clip) {
                Intrinsics.checkNotNullParameter(clip, "clip");
                return new ClipLivePhotoDecoration(clip.LJJLIIIJ(), clip.LJJLIIIIJ());
            }
        });
        arrayList.add(new InterfaceC716880RxT<ClipEnableDecoration>() { // from class: X.0Rxe
            @Override // X.InterfaceC716880RxT
            public final IClipDecoration LIZ(NLETrackSlot clip) {
                Intrinsics.checkNotNullParameter(clip, "clip");
                return new ClipEnableDecoration(clip.getEnable());
            }
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        HashSet hashSet = new HashSet();
        Iterator it = ArrayIteratorKt.iterator(InterfaceC737140Sp3.class.getDeclaredMethods());
        while (it.hasNext()) {
            Class<?> returnType = ((Method) it.next()).getReturnType();
            if (!returnType.isAssignableFrom(Void.class) && !Intrinsics.areEqual(returnType.getName(), "void")) {
                hashSet.add(returnType);
            }
        }
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Class cls = (Class) it2.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cls.getName());
            sb.append(' ');
            arrayList.add(StringBuilderCache.release(sb));
        }
        arrayList.toString();
        c743850Szs.LIZLLL("innerApi");
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        int i = -1;
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        float f = 0.0f;
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        Object[] objArr7 = 0 == true ? 1 : 0;
        Object[] objArr8 = 0 == true ? 1 : 0;
        Object[] objArr9 = 0 == true ? 1 : 0;
        Object[] objArr10 = 0 == true ? 1 : 0;
        Object[] objArr11 = 0 == true ? 1 : 0;
        Object[] objArr12 = 0 == true ? 1 : 0;
        Object[] objArr13 = 0 == true ? 1 : 0;
        Object[] objArr14 = 0 == true ? 1 : 0;
        Object[] objArr15 = 0 == true ? 1 : 0;
        Object[] objArr16 = 0 == true ? 1 : 0;
        Object[] objArr17 = 0 == true ? 1 : 0;
        Object[] objArr18 = 0 == true ? 1 : 0;
        Object[] objArr19 = 0 == true ? 1 : 0;
        Object[] objArr20 = 0 == true ? 1 : 0;
        Object[] objArr21 = 0 == true ? 1 : 0;
        Object[] objArr22 = 0 == true ? 1 : 0;
        Object[] objArr23 = 0 == true ? 1 : 0;
        Object[] objArr24 = 0 == true ? 1 : 0;
        Object[] objArr25 = 0 == true ? 1 : 0;
        return new C733480Sj9((Context) applicationLIZIZ, i, new C0SFO(new C733290Siq(f, f, f, f, f, f, f, f, f, f, f, f, 0, objArr, objArr2, objArr3, objArr4, objArr5, objArr6, objArr7, objArr8, objArr9, objArr10, objArr11, objArr12, objArr13, objArr14, objArr15, objArr16, objArr17, objArr18, null, objArr25, objArr19, 0L, objArr20, objArr21, objArr22, objArr23, objArr24, i, 2047), infoStickerBizModel), (InterfaceC734980SlZ) new DefaultInfoStickerComponent.FakeInfoStickerEditorImpl(), (InterfaceC733730SjY) (0 == true ? 1 : 0), 48);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0SZS] */
    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C728690SbQ c728690SbQ = new C728690SbQ(new C728450Sb2(C2268221DjV.LIZ().LJJJ().getVideoWidth(), C2268221DjV.LIZ().LJJJ().getVideoHeight(), new C0SXH() { // from class: X.0SZS
            @Override // X.C0SXH
            public final C0SXG LIZ(int i, Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C728380Sav c728380Sav = new C728380Sav(context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C706770RhA.LJIIIZ(context), C728380Sav.LJIJJLI(context));
                layoutParams.gravity = 1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c728380Sav, layoutParams);
                c728380Sav.setDeltaX(i);
                return c728380Sav;
            }
        }, new C728540SbB(), 4));
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
        C728680SbP editStickerLog = new C0T1D() { // from class: X.0SbP
            @Override // X.C0T1D
            public final void LIZ(Throwable th) {
                C1G59.LJIIIZ(C418520GMl.LIZIZ, th);
            }

            @Override // X.C0T1D
            public final void d(String str) {
                C1G59.LIZJ(C418520GMl.LIZIZ, str);
            }

            @Override // X.C0T1D
            public final void e(String str) {
                C1G59.LJI(C418520GMl.LIZIZ, str);
            }

            @Override // X.C0T1D
            public final void i(String str) {
                C1G59.LJIILIIL(C418520GMl.LIZIZ, str);
            }
        };
        C728700SbR editStickerToast = new InterfaceC728710SbS() { // from class: X.0SbR
        };
        Intrinsics.checkNotNullParameter(editStickerLog, "editStickerLog");
        Intrinsics.checkNotNullParameter(editStickerToast, "editStickerToast");
        C728450Sb2 config = c728690SbQ.LIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!C728670SbO.LJFF) {
            C728670SbO.LIZ = applicationLIZIZ;
            if (gson == null) {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.enableComplexMapKeySerialization();
                gsonBuilder.registerTypeAdapter(Integer.TYPE, new BooleanAsIntTypeAdapter());
                Gson gsonCreate = gsonBuilder.create();
                Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
                C728670SbO.LIZIZ = gsonCreate;
            } else {
                C728670SbO.LIZIZ = gson;
            }
            C728670SbO.LIZJ = config;
            C728670SbO.LIZLLL = editStickerLog;
            C728670SbO.LJ = editStickerToast;
            C728670SbO.LJFF = true;
        }
        return c728690SbQ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        AttributeSet attributeSet = null;
        C0SFP c0sfp = new C0SFP(new TextStickerModel(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, 1, -1, false, 2, new ArrayList(), 28.0f, null, 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1));
        Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ2, "getApplication(...)");
        int i = 6;
        return new TextStickerV2(applicationLIZIZ, -1, c0sfp, 0 == true ? 1 : 0, new C734710Sl8(new StickerContainer(applicationLIZIZ2, attributeSet, i, 0)), 56);
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS315S0000000_17 aFLambdaS315S0000000_17) {
        C0SJ4 c0sj4 = new C0SJ4();
        c0sj4.LIZ.put(C723370SIy.class, new C0SJM<EditPermissionModel, String>() { // from class: X.0SIy
            @Override // X.C0SJM
            public final int LJFF() {
                return 2;
            }

            @Override // X.C0SJM
            public final String LIZJ(EditPermissionModel editPermissionModel) {
                return String.valueOf(editPermissionModel);
            }

            @Override // X.C0SJM
            public final EditPermissionModel LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return creationData.getEditPermissionModel();
            }
        });
        c0sj4.LIZ.put(C0SJO.class, new C0SJM<NLEModel, NLEModel>() { // from class: X.0SJO
            public static final C409510Fus<String, NLEModel> LIZIZ;

            @Override // X.C0SJM
            public final int LJFF() {
                return 100;
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
            static {
                /*
                    com.ss.android.ugc.aweme.publish.EditorNextStepOpt$Config r0 = com.ss.android.ugc.aweme.publish.EditorNextStepOpt.LIZ()
                    int r0 = r0.getEditorDiffNleOpt()
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                    int r0 = r2.intValue()
                    if (r0 > 0) goto L16
                    r0 = 0
                    r1 = 0
                    if (r0 == 0) goto L1f
                L16:
                    int r0 = r2.intValue()
                    X.0Fus r1 = new X.0Fus
                    r1.<init>(r0)
                L1f:
                    X.C0SJO.LIZIZ = r1
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0SJO.<clinit>():void");
            }

            @Override // X.C0SJM
            public final NLEModel LIZJ(NLEModel nLEModel) {
                return nLEModel;
            }

            @Override // X.C0SJM
            public final NLEModel LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                NLEModel nLEModelLIZIZ;
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                C409510Fus<String, NLEModel> c409510Fus = LIZIZ;
                if (c409510Fus != null && (nLEModelLIZIZ = c409510Fus.LIZIZ(infiniPack.getNleString())) != null) {
                    return NLEModel.LJJJJ(nLEModelLIZIZ.deepClone());
                }
                NLEEditor nLEEditor = new NLEEditor();
                nLEEditor.LJIILIIL(infiniPack.getNleString());
                NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEEditor.LJIIIZ().deepClone());
                if (c409510Fus == null) {
                    return nLEModelLJJJJ;
                }
                c409510Fus.LIZJ(infiniPack.getNleString(), nLEModelLJJJJ);
                return nLEModelLJJJJ;
            }

            @Override // X.C0SJM
            public final boolean LIZ(String key, NLEModel nLEModel, DataDiff$Stage stage) {
                Boolean boolValueOf;
                NLEModel nLEModel2 = nLEModel;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(stage, "stage");
                if (((LinkedHashMap) this.LIZ).get(key) == null) {
                    return false;
                }
                Object obj = ((LinkedHashMap) this.LIZ).get(key);
                Intrinsics.checkNotNull(obj);
                if (((Map) obj).get(stage) == null) {
                    return false;
                }
                if (nLEModel2 != null) {
                    Object obj2 = ((LinkedHashMap) this.LIZ).get(key);
                    Intrinsics.checkNotNull(obj2);
                    Object obj3 = ((Map) obj2).get(stage);
                    Intrinsics.checkNotNull(obj3);
                    boolValueOf = Boolean.valueOf(nLEModel2.unorderEquals((NLENode) obj3, false));
                } else {
                    boolValueOf = null;
                }
                return C759160TjT.LIZJ(boolValueOf);
            }

            @Override // X.C0SJM
            public final void LJ(CreationData creationData, InfiniPackData infiniPack, DataDiff$Stage stage, NLEModel nLEModel, NLEModel nLEModel2) {
                NLEModel nLEModel3 = nLEModel;
                NLEModel nLEModel4 = nLEModel2;
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                Intrinsics.checkNotNullParameter(stage, "stage");
                if (stage == DataDiff$Stage.ADVANCE_EDITOR_ENTER) {
                    ThreadExtensionKt.LIZIZ(new ALambdaS136S0400000_17(nLEModel3, nLEModel4, creationData, infiniPack, 2));
                }
            }
        });
        c0sj4.LIZ.put(C0SIH.class, new C0SJM<InfiniAudioModel, String>() { // from class: X.0SIH
            @Override // X.C0SJM
            public final int LJFF() {
                return 4;
            }

            @Override // X.C0SJM
            public final String LIZJ(InfiniAudioModel infiniAudioModel) {
                String musicOrigin;
                String musicId;
                Boolean boolValueOf;
                Integer numValueOf;
                Integer numValueOf2;
                int beatModeState;
                EditMusicModel musicModel;
                InfiniMusicBeatModel musicBeatModel;
                InfiniAudioModel infiniAudioModel2 = infiniAudioModel;
                StringBuilder sb = new StringBuilder();
                Double dValueOf = null;
                if (infiniAudioModel2 != null) {
                    musicOrigin = infiniAudioModel2.getMusicOrigin();
                } else {
                    musicOrigin = null;
                }
                sb.append(musicOrigin);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(' ');
                if (infiniAudioModel2 != null) {
                    musicId = infiniAudioModel2.getMusicId();
                } else {
                    musicId = null;
                }
                sb2.append(musicId);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(' ');
                if (infiniAudioModel2 != null) {
                    boolValueOf = Boolean.valueOf(infiniAudioModel2.isMuted());
                } else {
                    boolValueOf = null;
                }
                sb3.append(boolValueOf);
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(' ');
                if (infiniAudioModel2 != null) {
                    numValueOf = Integer.valueOf(infiniAudioModel2.getMusicDuration());
                } else {
                    numValueOf = null;
                }
                sb4.append(numValueOf);
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(' ');
                if (infiniAudioModel2 != null) {
                    numValueOf2 = Integer.valueOf(infiniAudioModel2.getMusicStartTime());
                } else {
                    numValueOf2 = null;
                }
                sb5.append(numValueOf2);
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(' ');
                if (infiniAudioModel2 != null && (musicBeatModel = infiniAudioModel2.getMusicBeatModel()) != null) {
                    beatModeState = musicBeatModel.getBeatModeState();
                } else {
                    beatModeState = 0;
                }
                sb6.append(beatModeState);
                sb.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(' ');
                if (infiniAudioModel2 != null && (musicModel = infiniAudioModel2.getMusicModel()) != null) {
                    dValueOf = Double.valueOf(musicModel.getMusicVolume());
                }
                sb7.append(dValueOf);
                sb.append(StringBuilderCache.release(sb7));
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }

            @Override // X.C0SJM
            public final InfiniAudioModel LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return creationData.getEditorData().getAudioData();
            }
        });
        c0sj4.LIZ.put(C0SJ1.class, new C0SJM<FilterModel, String>() { // from class: X.0SJ1
            @Override // X.C0SJM
            public final int LJFF() {
                return 3;
            }

            @Override // X.C0SJM
            public final String LIZJ(FilterModel filterModel) {
                FilterModel filterModel2 = filterModel;
                if (filterModel2 != null) {
                    return filterModel2.toString();
                }
                return null;
            }

            @Override // X.C0SJM
            public final FilterModel LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return infiniPack.getFilterModel();
            }
        });
        c0sj4.LIZ.put(C0SII.class, new C0SJM<InfiniPackStickerData, String>() { // from class: X.0SII
            @Override // X.C0SJM
            public final int LJFF() {
                return 201;
            }

            @Override // X.C0SJM
            public final String LIZJ(InfiniPackStickerData infiniPackStickerData) {
                InfoStickerModel infoStickerModel;
                List<StickerItemModel> list;
                InfiniPackStickerData infiniPackStickerData2 = infiniPackStickerData;
                if (infiniPackStickerData2 == null || (infoStickerModel = infiniPackStickerData2.getInfoStickerModel()) == null || (list = infoStickerModel.stickers) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    StickerItemModel stickerItemModel = (StickerItemModel) obj;
                    if (stickerItemModel.isTextSticker() || stickerItemModel.isTextTemplateSticker()) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(169), 31, null);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [android.os.Parcelable, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData] */
            @Override // X.C0SJM
            public final InfiniPackStickerData LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return C418600GMt.LIZ(infiniPack.getStickerData());
            }
        });
        c0sj4.LIZ.put(C723360SIx.class, new C0SJM<InfiniAudioEffectData, String>() { // from class: X.0SIx
            @Override // X.C0SJM
            public final int LJFF() {
                return 6;
            }

            @Override // X.C0SJM
            public final String LIZJ(InfiniAudioEffectData infiniAudioEffectData) {
                String effectPath;
                InfiniAudioEffectData infiniAudioEffectData2 = infiniAudioEffectData;
                StringBuilder sb = StringBuilderCache.get();
                String voiceConversionAudioPath = null;
                if (infiniAudioEffectData2 != null) {
                    effectPath = infiniAudioEffectData2.getEffectPath();
                } else {
                    effectPath = null;
                }
                sb.append(effectPath);
                sb.append('+');
                if (infiniAudioEffectData2 != null) {
                    voiceConversionAudioPath = infiniAudioEffectData2.getVoiceConversionAudioPath();
                }
                sb.append(voiceConversionAudioPath);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0SJM
            public final InfiniAudioEffectData LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return infiniPack.getAudioEffectData();
            }
        });
        c0sj4.LIZ.put(C0GOU.class, new C0SJM<InfiniEditEffectData, String>() { // from class: X.0GOU
            @Override // X.C0SJM
            public final int LJFF() {
                return 5;
            }

            @Override // X.C0SJM
            public final String LIZJ(InfiniEditEffectData infiniEditEffectData) {
                String effectListString;
                EditPageSlideEffectMobModel editPageSlideEffectMobModel;
                InfiniEditEffectData infiniEditEffectData2 = infiniEditEffectData;
                if (infiniEditEffectData2 != null && (editPageSlideEffectMobModel = infiniEditEffectData2.getEditPageSlideEffectMobModel()) != null) {
                    effectListString = editPageSlideEffectMobModel.getEffectListString();
                } else {
                    effectListString = null;
                }
                return String.valueOf(effectListString);
            }

            @Override // X.C0SJM
            public final InfiniEditEffectData LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return infiniPack.getEditPageEffectData();
            }
        });
        c0sj4.LIZ.put(C723350SIw.class, new C0SJM<InfiniPackStickerData, String>() { // from class: X.0SIw
            @Override // X.C0SJM
            public final int LJFF() {
                return 202;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
            @Override // X.C0SJM
            public final String LIZJ(InfiniPackStickerData infiniPackStickerData) {
                ?? EmptyList;
                InteractStickerData interactStickerData;
                List<InteractStickerStruct> pluginStickerStructs;
                InfiniPackStickerData infiniPackStickerData2 = infiniPackStickerData;
                if (infiniPackStickerData2 != null && (interactStickerData = infiniPackStickerData2.getInteractStickerData()) != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null) {
                    EmptyList = new ArrayList();
                    for (Object obj : pluginStickerStructs) {
                        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
                        if (interactStickerStruct.getType() != 15 && interactStickerStruct.getType() != 23) {
                            EmptyList.add(obj);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                return CollectionsKt___CollectionsKt.joinToString$default(EmptyList, null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(492), 31, null);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [android.os.Parcelable, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData] */
            @Override // X.C0SJM
            public final InfiniPackStickerData LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return C418600GMt.LIZ(infiniPack.getStickerData());
            }
        });
        c0sj4.LIZ.put(C0SIL.class, new C0SJM<InfiniProjectStickerData, String>() { // from class: X.0SIL
            @Override // X.C0SJM
            public final int LJFF() {
                return 203;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
            @Override // X.C0SJM
            public final String LIZJ(InfiniProjectStickerData infiniProjectStickerData) {
                ?? EmptyList;
                List<InteractStickerStruct> allProjectStickerStruct;
                boolean z;
                InfiniProjectStickerData infiniProjectStickerData2 = infiniProjectStickerData;
                if (infiniProjectStickerData2 != null && (allProjectStickerStruct = infiniProjectStickerData2.getAllProjectStickerStruct()) != null) {
                    EmptyList = new ArrayList();
                    for (Object obj : allProjectStickerStruct) {
                        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
                        if (interactStickerStruct.getType() != 15 && interactStickerStruct.getType() != 23) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            EmptyList.add(obj);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                try {
                    return CollectionsKt___CollectionsKt.joinToString$default(EmptyList, null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(493), 31, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.dat47.str.pro143", "gsto1dfenv", "java/lang/Exception", ProfileManager.VERSION);
                    C743850Szs.LIZJ.LJII(e);
                    return null;
                }
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [android.os.Parcelable, com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData] */
            @Override // X.C0SJM
            public final InfiniProjectStickerData LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return C418600GMt.LIZ(creationData.getEditorData().getProjectStickerData());
            }
        });
        c0sj4.LIZ.put(C723380SIz.class, new C0SJM<SlideImageTemplateModel, String>() { // from class: X.0SIz
            @Override // X.C0SJM
            public final int LJFF() {
                return 7;
            }

            @Override // X.C0SJM
            public final String LIZJ(SlideImageTemplateModel slideImageTemplateModel) {
                SlideImageTemplateModel slideImageTemplateModel2 = slideImageTemplateModel;
                if (slideImageTemplateModel2 != null) {
                    return slideImageTemplateModel2.getTemplateId();
                }
                return null;
            }

            @Override // X.C0SJM
            public final SlideImageTemplateModel LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                InfiniEditEffectData editPageEffectData = infiniPack.getEditPageEffectData();
                if (editPageEffectData != null) {
                    return editPageEffectData.getSlideImageTemplateModel();
                }
                return null;
            }
        });
        c0sj4.LIZ.put(C420620GUn.class, new C0SJM<String, String>() { // from class: X.0GUn
            @Override // X.C0SJM
            public final int LJFF() {
                return 8;
            }

            @Override // X.C0SJM
            public final String LIZJ(String str) {
                return str;
            }

            @Override // X.C0SJM
            public final String LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                List<InfiniPackData> packData = creationData.getEditorData().getPackData();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InfiniPackData) it.next()).getUuid());
                }
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
            }
        });
        c0sj4.LIZ.put(C723340SIv.class, new C0SJM<Boolean, Boolean>() { // from class: X.0SIv
            @Override // X.C0SJM
            public final int LJFF() {
                return 10;
            }

            @Override // X.C0SJM
            public final Boolean LIZJ(Boolean bool) {
                return bool;
            }

            @Override // X.C0SJM
            public final Boolean LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return Boolean.valueOf(infiniPack.getSyntheticData().getUseCanvasSize());
            }
        });
        c0sj4.LIZ.put(C0GYQ.class, new C0SJM<SlideGenericTemplateModel, String>() { // from class: X.0GYQ
            @Override // X.C0SJM
            public final int LJFF() {
                return 11;
            }

            @Override // X.C0SJM
            public final String LIZJ(SlideGenericTemplateModel slideGenericTemplateModel) {
                SlideGenericTemplateModel slideGenericTemplateModel2 = slideGenericTemplateModel;
                if (slideGenericTemplateModel2 != null) {
                    return slideGenericTemplateModel2.getTemplateId();
                }
                return null;
            }

            @Override // X.C0SJM
            public final SlideGenericTemplateModel LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                InfiniEditEffectData editPageEffectData = infiniPack.getEditPageEffectData();
                if (editPageEffectData != null) {
                    return editPageEffectData.getSlideGenericTemplateModel();
                }
                return null;
            }
        });
        c0sj4.LIZ.put(C0SIK.class, new C0SJM<InfoStickerModel, InfoStickerModel>() { // from class: X.0SIK
            @Override // X.C0SJM
            public final int LJFF() {
                return 204;
            }

            @Override // X.C0SJM
            public final InfoStickerModel LIZJ(InfoStickerModel infoStickerModel) {
                return infoStickerModel;
            }

            /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel, java.lang.Object] */
            @Override // X.C0SJM
            public final InfoStickerModel LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                InfoStickerModel infoStickerModel = infiniPack.getStickerData().getInfoStickerModel();
                if (infoStickerModel != null) {
                    return C2325508x8.LIZ(C2325508x8.LIZJ(infoStickerModel), InfoStickerModel.class);
                }
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Collection, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
            @Override // X.C0SJM
            public final boolean LIZ(String key, InfoStickerModel infoStickerModel, DataDiff$Stage stage) {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                ?? EmptyList;
                ?? EmptyList2;
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                Integer numValueOf5;
                Integer numValueOf6;
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                List<StickerItemModel> list;
                List<StickerItemModel> list2;
                InfoStickerModel infoStickerModel2 = infoStickerModel;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(stage, "stage");
                Object obj = ((LinkedHashMap) this.LIZ).get(key);
                Intrinsics.checkNotNull(obj);
                InfoStickerModel infoStickerModel3 = (InfoStickerModel) ((Map) obj).get(stage);
                String str6 = null;
                if (infoStickerModel3 != null) {
                    boolValueOf = Boolean.valueOf(infoStickerModel3.hasSubtitle());
                } else {
                    boolValueOf = null;
                }
                if (infoStickerModel2 != null) {
                    boolValueOf2 = Boolean.valueOf(infoStickerModel2.hasSubtitle());
                } else {
                    boolValueOf2 = null;
                }
                if (Intrinsics.areEqual(boolValueOf, boolValueOf2)) {
                    if (infoStickerModel3 != null && (list2 = infoStickerModel3.stickers) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (((StickerItemModel) obj2).isSubtitle()) {
                                arrayList.add(obj2);
                            }
                        }
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                            EmptyList.add(TuplesKt.to(stickerItemModel.uuid, stickerItemModel.getText()));
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (infoStickerModel2 != null && (list = infoStickerModel2.stickers) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : list) {
                            if (((StickerItemModel) obj3).isSubtitle()) {
                                arrayList2.add(obj3);
                            }
                        }
                        EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            StickerItemModel stickerItemModel2 = (StickerItemModel) it2.next();
                            EmptyList2.add(TuplesKt.to(stickerItemModel2.uuid, stickerItemModel2.getText()));
                        }
                    } else {
                        EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (EmptyList.size() == EmptyList2.size()) {
                        int size = EmptyList.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                if (!Intrinsics.areEqual(((Pair) EmptyList.get(i)).getFirst(), ((Pair) EmptyList2.get(i)).getFirst()) || !Intrinsics.areEqual(((Pair) EmptyList.get(i)).getSecond(), ((Pair) EmptyList2.get(i)).getSecond())) {
                                    break;
                                }
                                i++;
                            } else {
                                if (infoStickerModel3 != null) {
                                    numValueOf = Integer.valueOf(infoStickerModel3.mAlign);
                                } else {
                                    numValueOf = null;
                                }
                                if (infoStickerModel2 != null) {
                                    numValueOf2 = Integer.valueOf(infoStickerModel2.mAlign);
                                } else {
                                    numValueOf2 = null;
                                }
                                if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                                    if (infoStickerModel3 != null) {
                                        numValueOf3 = Integer.valueOf(infoStickerModel3.mColor);
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    if (infoStickerModel2 != null) {
                                        numValueOf4 = Integer.valueOf(infoStickerModel2.mColor);
                                    } else {
                                        numValueOf4 = null;
                                    }
                                    if (Intrinsics.areEqual(numValueOf3, numValueOf4)) {
                                        if (infoStickerModel3 != null) {
                                            numValueOf5 = Integer.valueOf(infoStickerModel3.mBgMode);
                                        } else {
                                            numValueOf5 = null;
                                        }
                                        if (infoStickerModel2 != null) {
                                            numValueOf6 = Integer.valueOf(infoStickerModel2.mBgMode);
                                        } else {
                                            numValueOf6 = null;
                                        }
                                        if (Intrinsics.areEqual(numValueOf5, numValueOf6)) {
                                            if (infoStickerModel3 != null) {
                                                str = infoStickerModel3.mFontId;
                                            } else {
                                                str = null;
                                            }
                                            if (infoStickerModel2 != null) {
                                                str2 = infoStickerModel2.mFontId;
                                            } else {
                                                str2 = null;
                                            }
                                            if (Intrinsics.areEqual(str, str2)) {
                                                if (infoStickerModel3 != null) {
                                                    str3 = infoStickerModel3.mFontPath;
                                                } else {
                                                    str3 = null;
                                                }
                                                if (infoStickerModel2 != null) {
                                                    str4 = infoStickerModel2.mFontPath;
                                                } else {
                                                    str4 = null;
                                                }
                                                if (Intrinsics.areEqual(str3, str4)) {
                                                    if (infoStickerModel3 != null) {
                                                        str5 = infoStickerModel3.mFontType;
                                                    } else {
                                                        str5 = null;
                                                    }
                                                    if (infoStickerModel2 != null) {
                                                        str6 = infoStickerModel2.mFontType;
                                                    }
                                                    if (Intrinsics.areEqual(str5, str6)) {
                                                        return false;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
        });
        c0sj4.LIZ.put(C0SJ0.class, new C0SJM<QuickStoryModel, String>() { // from class: X.0SJ0
            public String LIZIZ = "";

            @Override // X.C0SJM
            public final int LJFF() {
                return 12;
            }

            @Override // X.C0SJM
            public final String LIZJ(QuickStoryModel quickStoryModel) {
                Integer numLJFF;
                List listLIZJ;
                QuickStoryModel quickStoryModel2 = quickStoryModel;
                StringBuilder sb = StringBuilderCache.get();
                String strJoinToString$default = null;
                if (quickStoryModel2 != null) {
                    numLJFF = C748930TJg.LJFF(new C745360T5n(AwemePermissionDependScene.EDIT_PAGE_DIFF_CHECK, this.LIZIZ), quickStoryModel2);
                } else {
                    numLJFF = null;
                }
                sb.append(numLJFF);
                sb.append('+');
                if (quickStoryModel2 != null && (listLIZJ = C748930TJg.LIZJ(new C745360T5n(AwemePermissionDependScene.EDIT_PAGE_DIFF_CHECK, this.LIZIZ), quickStoryModel2)) != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLIZJ, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(609), 31, null);
                }
                sb.append(strJoinToString$default);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0SJM
            public final QuickStoryModel LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                String creationId = creationData.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                this.LIZIZ = creationId;
                return creationData.getQuickStoryModel();
            }
        });
        c0sj4.LIZ.put(C418590GMs.class, new C0SJM<C417990GKk, C417990GKk>() { // from class: X.0GMs
            @Override // X.C0SJM
            public final int LJFF() {
                return 13;
            }

            @Override // X.C0SJM
            public final C417990GKk LIZJ(C417990GKk c417990GKk) {
                return c417990GKk;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0SJM
            public final C417990GKk LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                T t2;
                InfiniEditEffectData editPageEffectData;
                EditPageSlideEffectMobModel editPageSlideEffectMobModel;
                AICreationEditModel aiCreationEditModel;
                EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
                T t3;
                EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
                AICreationEditModel aiCreationEditModel2;
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                try {
                    InfiniEditEffectData editPageEffectData2 = infiniPack.getEditPageEffectData();
                    if (editPageEffectData2 != null && (editPageSlideEffectMobModel3 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel3.getAiCreationEditModel()) != null) {
                        t3 = (AICreationEditModel) C418600GMt.LIZ(aiCreationEditModel2);
                    } else {
                        t3 = 0;
                    }
                    objectRef.element = t3;
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.dat47.str.EditAIGCEffectDiffStrategy", "iniEnvironment", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (objectRef.element == 0) {
                    try {
                        ClassLoader classLoader = IExternalService.class.getClassLoader();
                        if (classLoader != null && (editPageEffectData = infiniPack.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
                            Parcel parcelObtain = Parcel.obtain();
                            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                            parcelObtain.writeValue(aiCreationEditModel);
                            parcelObtain.setDataPosition(0);
                            Object value = parcelObtain.readValue(classLoader);
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of com.bytedance.creativex.model.ModelExtensionsKt.cloneFromParcel");
                            parcelObtain.recycle();
                            t2 = (AICreationEditModel) ((Parcelable) value);
                        } else {
                            t2 = 0;
                        }
                        objectRef.element = t2;
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.dat47.str.EditAIGCEffectDiffStrategy", "iniEnvironment", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                InfiniEditEffectData editPageEffectData3 = infiniPack.getEditPageEffectData();
                if (editPageEffectData3 == null || (editPageSlideEffectMobModel2 = editPageEffectData3.getEditPageSlideEffectMobModel()) == null) {
                    return null;
                }
                return new C417990GKk((AICreationEditModel) objectRef.element, editPageSlideEffectMobModel2.isAICreationProp(), editPageSlideEffectMobModel2.isAICreationForSave());
            }

            @Override // X.C0SJM
            public final boolean LIZ(String key, C417990GKk c417990GKk, DataDiff$Stage stage) {
                C417990GKk c417990GKk2;
                List<AigcMedia> synGeneratedResult;
                List<AigcMedia> synGeneratedResult2;
                AICreationQueueInfo aiCreationQueueInfo;
                AICreationQueueInfo aiCreationQueueInfo2;
                String postFirstFramePath;
                String postFirstFramePath2;
                String staticFirstFramePath;
                String staticFirstFramePath2;
                String bottomSlideIconCover;
                String bottomSlideIconCover2;
                List<String> rawMediaList;
                List<String> rawMediaList2;
                String coverPath;
                String coverPath2;
                String effectExtra;
                AICreationEditModel aICreationEditModel;
                AICreationEditModel aICreationEditModel2;
                AICreationEditModel aICreationEditModel3;
                AICreationEditModel aICreationEditModel4;
                AICreationEditModel aICreationEditModel5;
                AICreationEditModel aICreationEditModel6;
                AICreationEditModel aICreationEditModel7;
                AICreationEditModel aICreationEditModel8;
                C417990GKk c417990GKk3 = c417990GKk;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(stage, "stage");
                Map map = (Map) ((LinkedHashMap) this.LIZ).get(key);
                if (map != null && (c417990GKk2 = (C417990GKk) map.get(stage)) != null) {
                    AICreationEditModel aICreationEditModel9 = c417990GKk2.LIZ;
                    String effectExtra2 = null;
                    if (aICreationEditModel9 != null) {
                        synGeneratedResult = aICreationEditModel9.getSynGeneratedResult();
                    } else {
                        synGeneratedResult = null;
                    }
                    if (c417990GKk3 != null && (aICreationEditModel8 = c417990GKk3.LIZ) != null) {
                        synGeneratedResult2 = aICreationEditModel8.getSynGeneratedResult();
                    } else {
                        synGeneratedResult2 = null;
                    }
                    if (!Intrinsics.areEqual(synGeneratedResult, synGeneratedResult2)) {
                        return true;
                    }
                    AICreationEditModel aICreationEditModel10 = c417990GKk2.LIZ;
                    if (aICreationEditModel10 != null) {
                        aiCreationQueueInfo = aICreationEditModel10.getAiCreationQueueInfo();
                    } else {
                        aiCreationQueueInfo = null;
                    }
                    if (c417990GKk3 != null && (aICreationEditModel7 = c417990GKk3.LIZ) != null) {
                        aiCreationQueueInfo2 = aICreationEditModel7.getAiCreationQueueInfo();
                    } else {
                        aiCreationQueueInfo2 = null;
                    }
                    if (!Intrinsics.areEqual(aiCreationQueueInfo, aiCreationQueueInfo2)) {
                        return true;
                    }
                    AICreationEditModel aICreationEditModel11 = c417990GKk2.LIZ;
                    if (aICreationEditModel11 != null) {
                        postFirstFramePath = aICreationEditModel11.getPostFirstFramePath();
                    } else {
                        postFirstFramePath = null;
                    }
                    if (c417990GKk3 != null && (aICreationEditModel6 = c417990GKk3.LIZ) != null) {
                        postFirstFramePath2 = aICreationEditModel6.getPostFirstFramePath();
                    } else {
                        postFirstFramePath2 = null;
                    }
                    if (!Intrinsics.areEqual(postFirstFramePath, postFirstFramePath2)) {
                        return true;
                    }
                    AICreationEditModel aICreationEditModel12 = c417990GKk2.LIZ;
                    if (aICreationEditModel12 != null) {
                        staticFirstFramePath = aICreationEditModel12.getStaticFirstFramePath();
                    } else {
                        staticFirstFramePath = null;
                    }
                    if (c417990GKk3 != null && (aICreationEditModel5 = c417990GKk3.LIZ) != null) {
                        staticFirstFramePath2 = aICreationEditModel5.getStaticFirstFramePath();
                    } else {
                        staticFirstFramePath2 = null;
                    }
                    if (!Intrinsics.areEqual(staticFirstFramePath, staticFirstFramePath2)) {
                        return true;
                    }
                    AICreationEditModel aICreationEditModel13 = c417990GKk2.LIZ;
                    if (aICreationEditModel13 != null) {
                        bottomSlideIconCover = aICreationEditModel13.getBottomSlideIconCover();
                    } else {
                        bottomSlideIconCover = null;
                    }
                    if (c417990GKk3 != null && (aICreationEditModel4 = c417990GKk3.LIZ) != null) {
                        bottomSlideIconCover2 = aICreationEditModel4.getBottomSlideIconCover();
                    } else {
                        bottomSlideIconCover2 = null;
                    }
                    if (!Intrinsics.areEqual(bottomSlideIconCover, bottomSlideIconCover2)) {
                        return true;
                    }
                    AICreationEditModel aICreationEditModel14 = c417990GKk2.LIZ;
                    if (aICreationEditModel14 != null) {
                        rawMediaList = aICreationEditModel14.getRawMediaList();
                    } else {
                        rawMediaList = null;
                    }
                    if (c417990GKk3 != null && (aICreationEditModel3 = c417990GKk3.LIZ) != null) {
                        rawMediaList2 = aICreationEditModel3.getRawMediaList();
                    } else {
                        rawMediaList2 = null;
                    }
                    if (!Intrinsics.areEqual(rawMediaList, rawMediaList2)) {
                        return true;
                    }
                    AICreationEditModel aICreationEditModel15 = c417990GKk2.LIZ;
                    if (aICreationEditModel15 != null) {
                        coverPath = aICreationEditModel15.getCoverPath();
                    } else {
                        coverPath = null;
                    }
                    if (c417990GKk3 != null && (aICreationEditModel2 = c417990GKk3.LIZ) != null) {
                        coverPath2 = aICreationEditModel2.getCoverPath();
                    } else {
                        coverPath2 = null;
                    }
                    if (!Intrinsics.areEqual(coverPath, coverPath2)) {
                        return true;
                    }
                    AICreationEditModel aICreationEditModel16 = c417990GKk2.LIZ;
                    if (aICreationEditModel16 != null) {
                        effectExtra = aICreationEditModel16.getEffectExtra();
                    } else {
                        effectExtra = null;
                    }
                    if (c417990GKk3 != null && (aICreationEditModel = c417990GKk3.LIZ) != null) {
                        effectExtra2 = aICreationEditModel.getEffectExtra();
                    }
                    if (!Intrinsics.areEqual(effectExtra, effectExtra2) || c417990GKk3 == null || c417990GKk2.LIZIZ != c417990GKk3.LIZIZ || c417990GKk2.LIZJ != c417990GKk3.LIZJ) {
                        return true;
                    }
                    return false;
                }
                return true ^ AigcRefactorMultiModeEnable.LIZ();
            }
        });
        c0sj4.LIZ.put(C0SIJ.class, new C0SJM<NLEModel, NLEModel>() { // from class: X.0SIJ
            @Override // X.C0SJM
            public final int LJFF() {
                return 103;
            }

            @Override // X.C0SJM
            public final NLEModel LIZJ(NLEModel nLEModel) {
                NLEModel nLEModel2 = nLEModel;
                if (nLEModel2 == null) {
                    return null;
                }
                NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEModel2.deepClone());
                NLEModel nLEModel3 = new NLEModel();
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJJJJ.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    if (next.LJJLJ() == NLETrackType.AUDIO) {
                        nLEModel3.LJJJI(next);
                    }
                }
                return nLEModel3;
            }

            @Override // X.C0SJM
            public final NLEModel LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                NLEEditor nLEEditor = new NLEEditor();
                nLEEditor.LJIILIIL(infiniPack.getNleString());
                NLEModel nLEModel = new NLEModel();
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEEditor.LJIIIZ().LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    if (next.LJJLJ() == NLETrackType.AUDIO) {
                        nLEModel.LJJJI(next);
                    }
                }
                return nLEModel;
            }

            @Override // X.C0SJM
            public final boolean LIZ(String key, NLEModel nLEModel, DataDiff$Stage stage) {
                Boolean boolValueOf;
                NLEModel nLEModel2 = nLEModel;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(stage, "stage");
                if (((LinkedHashMap) this.LIZ).get(key) == null) {
                    return false;
                }
                Object obj = ((LinkedHashMap) this.LIZ).get(key);
                Intrinsics.checkNotNull(obj);
                if (((Map) obj).get(stage) == null) {
                    return false;
                }
                if (nLEModel2 != null) {
                    Object obj2 = ((LinkedHashMap) this.LIZ).get(key);
                    Intrinsics.checkNotNull(obj2);
                    Object obj3 = ((Map) obj2).get(stage);
                    Intrinsics.checkNotNull(obj3);
                    boolValueOf = Boolean.valueOf(nLEModel2.unorderEquals((NLENode) obj3, false));
                } else {
                    boolValueOf = null;
                }
                return C759160TjT.LIZJ(boolValueOf);
            }
        });
        c0sj4.LIZ.put(C0SJ2.class, new C0SJM<Boolean, Boolean>() { // from class: X.0SJ2
            @Override // X.C0SJM
            public final int LJFF() {
                return 14;
            }

            @Override // X.C0SJM
            public final Boolean LIZJ(Boolean bool) {
                return bool;
            }

            @Override // X.C0SJM
            public final Boolean LIZLLL(CreationData creationData, InfiniPackData infiniPack) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
                return creationData.getAdvanceEditorModel().isAdvancedEditNew();
            }
        });
        return c0sj4;
    }
}
