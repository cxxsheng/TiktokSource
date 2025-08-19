package com.ss.android.ugc.aweme.album;

import O.O;
import X.AbstractC1880370yvI;
import X.AbstractC2201941Azt;
import X.AbstractC2260801DUd;
import X.AbstractC2275091Dua;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C019O;
import X.C043X;
import X.C04AB;
import X.C05U6;
import X.C099G;
import X.C0GC1;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0GY5;
import X.C0M80;
import X.C0QL0;
import X.C0QL2;
import X.C0QLH;
import X.C0QLI;
import X.C0QLK;
import X.C0QLM;
import X.C0QLP;
import X.C0QLQ;
import X.C0QLS;
import X.C0QLU;
import X.C0QLV;
import X.C0QLY;
import X.C0QM5;
import X.C0QMB;
import X.C0QMD;
import X.C0QME;
import X.C0QMF;
import X.C0QMH;
import X.C0QNH;
import X.C0QNY;
import X.C0QOO;
import X.C0QQ5;
import X.C0QQO;
import X.C0QUU;
import X.C0QX2;
import X.C0QXV;
import X.C0QZ8;
import X.C0R66;
import X.C0R9W;
import X.C0REM;
import X.C0RIN;
import X.C0RYO;
import X.C0RZF;
import X.C0TKI;
import X.C0XNL;
import X.C1044620dBJ;
import X.C1339120kqJ;
import X.C1373670lk2;
import X.C1473905j4;
import X.C1766520vxf;
import X.C1868270ybm;
import X.C1879630yu6;
import X.C1AO0;
import X.C1G59;
import X.C2135108Hy;
import X.C2268221DjV;
import X.C2268861DkX;
import X.C2268891Dka;
import X.C2274291DtI;
import X.C2275051DuW;
import X.C2317371Fga;
import X.C418110GKw;
import X.C423070Gbe;
import X.C424640GeB;
import X.C424670GeE;
import X.C424680GeF;
import X.C424740GeL;
import X.C427150GiE;
import X.C429380Glp;
import X.C431090Goa;
import X.C526040KdL;
import X.C526060KdN;
import X.C526120KdT;
import X.C526220Kdd;
import X.C545410LKm;
import X.C567970M9g;
import X.C672940QKz;
import X.C672990QLe;
import X.C673020QLh;
import X.C673030QLi;
import X.C673040QLj;
import X.C673050QLk;
import X.C673060QLl;
import X.C673090QLo;
import X.C674170QPs;
import X.C676230QXq;
import X.C677710QbO;
import X.C677990Qbq;
import X.C682030QiM;
import X.C683250QkK;
import X.C697650RIa;
import X.C701330RWe;
import X.C701690RXo;
import X.C702560RaN;
import X.C703150RbK;
import X.C706770RhA;
import X.C739390Ssg;
import X.C756890Tfo;
import X.C756900Tfp;
import X.C759160TjT;
import X.C761880Tnr;
import X.InterfaceC1760420vnp;
import X.InterfaceC1880400yvL;
import X.InterfaceC431100Gob;
import X.InterfaceC526260Kdh;
import X.InterfaceC526270Kdi;
import X.InterfaceC528970Ki4;
import X.InterfaceC672920QKx;
import X.InterfaceC672930QKy;
import X.InterfaceC672950QLa;
import X.InterfaceC672980QLd;
import X.InterfaceC673000QLf;
import X.InterfaceC674470QQw;
import X.InterfaceC676920Qa7;
import X.InterfaceC679930Qey;
import X.InterfaceC683350QkU;
import X.InterfaceC688550Qss;
import X.InterfaceC694490R5w;
import X.InterfaceC697670RIc;
import X.InterfaceC765020Tsv;
import Y.ACListenerS46S0100000_9;
import Y.ACListenerS538S0100000_9;
import Y.AComparatorS69S0000000_16;
import Y.AUListenerS23S0101000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList;
import com.ss.android.ugc.aweme.album.als.eventDispatch.AlbumEventApiComponent;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.api.DefaultAlbumFlavorService;
import com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.album.api.impl.TarotChosenResultImpl;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.extra.CutSameCompressExtraData;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanRepo;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.AlbumComposerFlow;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.AvAlbumTab;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.FirstFrameState;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.model.PermissionState;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.album.performance.AlbumPerfMonitor;
import com.ss.android.ugc.aweme.album.performance.ImageThumbnailMob;
import com.ss.android.ugc.aweme.album.preview.PreviewRootScene;
import com.ss.android.ugc.aweme.album.repo.MediaRepoManager;
import com.ss.android.ugc.aweme.album.repo.QueryMediaTypes;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.settings.AlbumOtherPerfOptimize;
import com.ss.android.ugc.aweme.album.settings.AlbumStrengthenPermissionGuidance;
import com.ss.android.ugc.aweme.album.settings.PhotoTabLivePhotoStatic;
import com.ss.android.ugc.aweme.album.settings.TemplateFollowupSupportShoot;
import com.ss.android.ugc.aweme.album.ui.ChooseLivePhotoFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.ChooseAllFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.ChooseRecommendFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.ChooseVideoFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage;
import com.ss.android.ugc.aweme.album.ui.mixed.ExtractMusicController;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedView;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumTemplateHight$$inlined$runOnIOThread$1;
import com.ss.android.ugc.aweme.album.utils.AvAlbumUtilsKt;
import com.ss.android.ugc.aweme.album.utils.InfiniJumpCheckerKt;
import com.ss.android.ugc.aweme.album.utils.MediaItemUtilsKt;
import com.ss.android.ugc.aweme.album.utils.MediaModelObjectPool;
import com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerView;
import com.ss.android.ugc.aweme.album.widget.FastScrollDispatcher;
import com.ss.android.ugc.aweme.album.widget.MediaTypeNavigator;
import com.ss.android.ugc.aweme.album.widget.SmartVideoBtn;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.inspire.event.AICreationRecreateRecordPage;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.AICreationFixEditSaveDraftRechooseNew;
import com.ss.android.ugc.aweme.property.AlbumPreloadScanModelList;
import com.ss.android.ugc.aweme.property.ClearTarotFeatureCache;
import com.ss.android.ugc.aweme.property.ExtractFeatureOptV2;
import com.ss.android.ugc.aweme.property.OpenTemplateFollowEffectOptimize;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.property.ToolsAlbumApiCenterClose;
import com.ss.android.ugc.aweme.publish.event.AlbumCloseEvent;
import com.ss.android.ugc.aweme.record.EffectBackToRecordInspireAction;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.InspireEffectAlbumModel;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumColor;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.FlowAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.AIEffectBackToInspireTabBugfix;
import com.ss.android.ugc.aweme.setting.InspirationTabAllMaterialsSupportCollection;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ExtraSession;
import com.ss.android.ugc.aweme.shortvideo.MiniMumMediaCountRateForFlexibleSlotTemplate;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import com.ss.android.ugc.aweme.shortvideo.model.NoteAlbumModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageChanges;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateEditSupportAlbum;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateSupportLivePhoto;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.template.TemplateBackToRecordInspireAction;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.AlbumVBoost;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.vesdk.VEUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.LivePhotoInfo;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerEditType;
import defpackage.v2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS44S0100100_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS51S0500000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class MvChoosePhotoScene extends AbstractC2201941Azt implements C0GR4, C0GR3 {
    public static final C0QLU Companion = new Object() { // from class: X.0QLU
    };
    public InterfaceC676920Qa7 activityEventDispatchApi;
    public Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
    public AIGCPortraitTopBannerView aigcPortraitTopBannerView;
    public final Lazy albumComponentFactory$delegate;
    public AlbumEventApiComponent albumEventApi;
    public InterfaceC526270Kdi albumRecommendApi;
    public final Lazy allKey$delegate;
    public AvAlbumModel avAlbumModel;
    public LinearLayout bottomViewContainer;
    public final AtomicBoolean callLoadMore;
    public AlbumFolderPage chooseAlbumFragment;
    public ChooseAllFragment chooseAllFragment;
    public ChooseLivePhotoFragment chooseLivePhotoFragment;
    public ChoosePhotoFragment choosePhotoFragment;
    public ChooseRecommendFragment chooseRecommendFragment;
    public int chooseScene;
    public ImageView chooseTabImg;
    public ChooseVideoFragment chooseVideoFragment;
    public boolean configEnableMulti;
    public boolean configEnableSingle;
    public LinearLayout contentContainer;
    public String currentAlbumTagKey;
    public ViewGroup customTopContainer;
    public InterfaceC672930QKy cutSameController;
    public boolean darkStyle;
    public final Lazy delegateLogicActivity$delegate;
    public final ObjectContainer diContainer;
    public FrameLayout draftEntranceContainer;
    public long enterPageTime;
    public long enterPreviewStartTime;
    public final Lazy extraMediaChooseListener$delegate;
    public boolean firstLoadByPage;
    public boolean firstSelect;
    public long firstSelectTime;
    public final C0QLI flowRegistry;
    public float fontscale;
    public boolean forceImageModeCanSwitchVideo;
    public final Lazy fragmentCreator$delegate;
    public boolean hasAlbumFolderPageInit;
    public volatile boolean hasFinishPage;
    public volatile boolean hasMobEnterPageFinish;
    public boolean hasMobEntered;
    public boolean hasMobMvEnterAlbum;
    public boolean hasPreloadedHotMusic;
    public volatile boolean hasRecordPageRecreate;
    public final Lazy hostLifecycleProvider$delegate;
    public boolean isFirstResume;
    public boolean isForceLandingImageMode;
    public boolean isIgnoreCloseMob;
    public boolean isMixedPreview;
    public boolean isPaused;
    public boolean isRecordTabMode;
    public boolean isTransitionHorizontal;
    public long lastClickTime;
    public int lastPhotoCount;
    public int lastVideoCount;
    public final Lazy mAlbumFolderViewModel$delegate;
    public final Lazy mChooseMediaViewModel$delegate;
    public MediaCheckHelper mediaCheckHelper;
    public final Lazy mediaChooseListenerDependency$delegate;
    public C0QLQ mediaProcessImpl;
    public final Lazy mediaRepoManager$delegate;
    public final MutableLiveData<Integer> mediaSelectCntEvent;
    public MediaTypeNavigator mediaTypeNavigator;
    public int mixPreviewIndex;
    public TextView multiSelectCheckBox;
    public FrameLayout multiSelectContainer;
    public C0QL0 mvImageAlbumChooseCallback;
    public Function1<? super Integer, Unit> onImageCountChanged;
    public long pageLoadAtTime;
    public View permissionTipsLayout;
    public View permissionTipsSetting;
    public int previewIndex;
    public PublishPageChanges publishPageChanges;
    public InterfaceC679930Qey queryAndAddDialog;
    public final Lazy recordLogicCallbackApi$delegate;
    public final Lazy repository$delegate;
    public View rootView;
    public final AbstractC2275091Dua sceneAnimatorExecutor;
    public final Lazy scrollDispatcher$delegate;
    public final ArrayList<MediaModel> selectMediaModel;
    public final HashMap<String, VEUtils.VEVideoFileInfo> selectMediaVideoFileInfo;
    public List<MyMediaModel> selectPhotoList;
    public List<MyMediaModel> selectVideoList;
    public ShortVideoContext shortVideoContext;
    public long singleClickTime;
    public int startActivityRequestCode;
    public TextView subTitleTextView;
    public final C672940QKz tabData;
    public Tarot tarot;
    public TarotV2 tarotV2;
    public TextView titleTextView;
    public CollapsingToolbarLayout topCollapsingBar;
    public ViewStub topPermissionTipsStub;
    public View topPermissionTipsView;
    public final Lazy uiResponseEventMobHelper$delegate;
    public InterfaceC672920QKx videoImageMixedController;
    public final C0QLH videoImageMixedControllerCreator;
    public final Lazy videoImageMixedControllerProvider$delegate;
    public InterfaceC672980QLd videoTemplateChallengeProcess;
    public ViewPager viewPager;

    private final void resetChooseScene() {
    }

    public int getAlbumFragmentContainerId() {
        return R.id.hkp;
    }

    public String getAlbumFragmentTag() {
        return "album_fragment";
    }

    public String getChooseMediaViewModelTag() {
        return "";
    }

    public ColorStateList getTabTileTextStateList() {
        return null;
    }

    public int getViewPagerId() {
        return R.id._4tw_res_0x7f0ac7cb;
    }

    public final InterfaceC676920Qa7 getActivityEventDispatchApi() {
        return this.activityEventDispatchApi;
    }

    public final AlbumEventApiComponent getAlbumEventApi() {
        return this.albumEventApi;
    }

    public final InterfaceC526270Kdi getAlbumRecommendApi() {
        return this.albumRecommendApi;
    }

    public final AlbumFolderPage getChooseAlbumFragment() {
        return this.chooseAlbumFragment;
    }

    public final ChooseAllFragment getChooseAllFragment() {
        return this.chooseAllFragment;
    }

    public final ChooseLivePhotoFragment getChooseLivePhotoFragment() {
        return this.chooseLivePhotoFragment;
    }

    public final ChoosePhotoFragment getChoosePhotoFragment() {
        return this.choosePhotoFragment;
    }

    public final ChooseRecommendFragment getChooseRecommendFragment() {
        return this.chooseRecommendFragment;
    }

    public final ChooseVideoFragment getChooseVideoFragment() {
        return this.chooseVideoFragment;
    }

    public final LinearLayout getContentContainer() {
        return this.contentContainer;
    }

    public boolean getDarkStyle() {
        return this.darkStyle;
    }

    public final TextView getMultiSelectCheckBox() {
        return this.multiSelectCheckBox;
    }

    public final FrameLayout getMultiSelectContainer() {
        return this.multiSelectContainer;
    }

    public final AbstractC2275091Dua getSceneAnimatorExecutor() {
        return this.sceneAnimatorExecutor;
    }

    public final HashMap<String, VEUtils.VEVideoFileInfo> getSelectMediaVideoFileInfo() {
        return this.selectMediaVideoFileInfo;
    }

    public C0QLH getVideoImageMixedControllerCreator() {
        return this.videoImageMixedControllerCreator;
    }

    public final boolean isForceLandingImageMode() {
        return this.isForceLandingImageMode;
    }

    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$createExtraMediaChooseListener$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430211 extends C0QLK {
        @Override // X.C0QLY, X.C0QXV
        public final boolean LJIILIIL() {
            return MvChoosePhotoScene.this.containImageMediaInCommentScene();
        }

        @Override // X.C0QLY, X.C0QXV
        public final boolean LJIILJJIL() {
            return MvChoosePhotoScene.this.containVideoMediaInCommentScene();
        }

        public C2430211(InterfaceC672950QLa interfaceC672950QLa) {
            super(interfaceC672950QLa);
        }

        @Override // X.C0QLY, X.C0QXV
        public final void LJIIJ(MyMediaModel myMediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
            MvChoosePhotoScene.this.onClickSingleImage(myMediaModel, vEVideoFileInfo);
        }

        @Override // X.C0QXV
        public final void LJ(MyMediaModel myMediaModel, InterfaceC528970Ki4 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            MvChoosePhotoScene.this.detectContent(myMediaModel, listener);
        }

        @Override // X.C0QXV
        public final int LJI(MyMediaModel myMediaModel, boolean z) {
            ChooseAllFragment chooseAllFragment;
            if (AlbumExtensionKt.LIZLLL(MvChoosePhotoScene.this.getAvAlbumModel()) && (chooseAllFragment = MvChoosePhotoScene.this.getChooseAllFragment()) != null) {
                chooseAllFragment.KV(myMediaModel, z);
            }
            return MvChoosePhotoScene.this.onSelectedImage(myMediaModel, z);
        }

        @Override // X.C0QLY, X.C0QXV
        public final void LJIIIZ(MyMediaModel myMediaModel, LivePhotoMode livePhotoMode) {
            LivePhotoMode livePhotoMode2;
            LivePhotoMode livePhotoMode3;
            int currentItem;
            if (myMediaModel != null) {
                MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                int i = C673050QLk.LIZ[myMediaModel.y.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        livePhotoMode2 = LivePhotoMode.UNKNOWN;
                    } else {
                        livePhotoMode2 = LivePhotoMode.LIVE;
                    }
                } else {
                    livePhotoMode2 = LivePhotoMode.STATIC;
                }
                ShortVideoContext shortVideoContext = mvChoosePhotoScene.shortVideoContext;
                LivePhotoMode livePhotoMode4 = myMediaModel.y;
                if (livePhotoMode == null) {
                    livePhotoMode3 = livePhotoMode2;
                } else {
                    livePhotoMode3 = livePhotoMode;
                }
                C672940QKz c672940QKz = mvChoosePhotoScene.tabData;
                ViewPager viewPager = mvChoosePhotoScene.viewPager;
                if (viewPager != null) {
                    currentItem = viewPager.getCurrentItem();
                } else {
                    currentItem = 0;
                }
                AvAlbumMobUtilsKt.LJIJ(false, livePhotoMode4, livePhotoMode3, shortVideoContext, c672940QKz.LIZIZ(currentItem), myMediaModel);
                ChooseMediaViewModel mChooseMediaViewModel = mvChoosePhotoScene.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null) {
                    if (livePhotoMode == null) {
                        livePhotoMode = livePhotoMode2;
                    }
                    mChooseMediaViewModel.nl1(myMediaModel, livePhotoMode);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x00c7  */
        @Override // X.C0QLY, X.C0QXV
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJIILLIIL(final com.ss.android.ugc.aweme.album.model.MyMediaModel r10, android.view.View r11) {
            /*
                Method dump skipped, instructions count: 376
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.C2430211.LJIILLIIL(com.ss.android.ugc.aweme.album.model.MyMediaModel, android.view.View):void");
        }

        @Override // X.C0QLY, X.C0QXV
        public final void LJIIJJI(MyMediaModel myMediaModel, List<MyMediaModel> list, MvImageChooseAdapter.ClickFrom clickFrom) {
            MvChoosePhotoScene.this.onSelectedImageCountChanged(myMediaModel, list, clickFrom);
        }
    }

    public MvChoosePhotoScene() {
        this(null);
    }

    private final void closeChoosePhotoSceneAnim() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        NavigationScene navigationSceneLIZ = C682030QiM.LIZ(this);
        if (navigationSceneLIZ != null) {
            navigationSceneLIZ.remove(this);
        }
    }

    private final InterfaceC688550Qss getRecordLogicCallbackApi() {
        return (InterfaceC688550Qss) this.recordLogicCallbackApi$delegate.getValue();
    }

    private final InterfaceC526260Kdh<C0QUU> getRepository() {
        return (InterfaceC526260Kdh) this.repository$delegate.getValue();
    }

    private final C683250QkK getUiResponseEventMobHelper() {
        return (C683250QkK) this.uiResponseEventMobHelper$delegate.getValue();
    }

    private final boolean isMultiImageTempleMode() {
        if (this.chooseScene == 56) {
            return true;
        }
        return false;
    }

    private final boolean isSingleImageTemplateMode() {
        if (this.chooseScene == 54) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.album.MvChoosePhotoScene$loadForFirstFrame$1] */
    private final void loadForFirstFrame() {
        getMediaRepoManager().LIZ(new C0M80() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.loadForFirstFrame.1
            @Override // X.C0M80
            public final void LIZIZ(List<? extends C099G> albumModels) {
                Intrinsics.checkNotNullParameter(albumModels, "albumModels");
            }

            @Override // X.C0M80
            public final void onFailed(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C1G59.LJIIIIZZ(C418110GKw.LIZIZ, "MediaRepoManager", error);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v5, types: [T, X.099G] */
            @Override // X.C0M80
            public final void LIZ(List<? extends C099G> albumModels) {
                String string;
                Resources resources;
                Intrinsics.checkNotNullParameter(albumModels, "albumModels");
                IPM.LIZ.LJI("tool_perf_record_open_album", "load_data_end", null, null);
                C526040KdL mAlbumFolderViewModel = MvChoosePhotoScene.this.getMAlbumFolderViewModel();
                if (mAlbumFolderViewModel != null) {
                    mAlbumFolderViewModel.a.setValue(albumModels);
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? FirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends ??>) albumModels);
                objectRef.element = FirstOrNull;
                if (FirstOrNull == 0) {
                    ?? c099g = new C099G();
                    Activity activity = MvChoosePhotoScene.this.getActivity();
                    if (activity == null || (resources = activity.getResources()) == null || (string = resources.getString(R.string.__res_0x7f118c7c)) == null) {
                        string = "";
                    }
                    c099g.LIZ = string;
                    objectRef.element = c099g;
                }
                PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_first_frame", new ALambdaS900S0100000_16(objectRef, 71));
                C526040KdL mAlbumFolderViewModel2 = MvChoosePhotoScene.this.getMAlbumFolderViewModel();
                if (mAlbumFolderViewModel2 != null) {
                    mAlbumFolderViewModel2.b.setValue(objectRef.element);
                }
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadForFirstFrame onClick() called with: model = ");
                sb.append(((C099G) objectRef.element).LIZ());
                C1G59.LJIILJJIL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
                C0QL0 c0ql0 = MvChoosePhotoScene.this.mvImageAlbumChooseCallback;
                C099G c099g2 = (C099G) objectRef.element;
                Lazy lazy = AlbumExtensionKt.LIZ;
                c0ql0.LIZ(c099g2, false);
                if (((C099G) objectRef.element).LIZ() == 0) {
                    Context activity2 = MvChoosePhotoScene.this.getActivity();
                    if (activity2 == null && (activity2 = ActivityStack.getTopActivity()) == null) {
                        activity2 = C2268221DjV.LIZIZ();
                    }
                    AvAlbumUtilsKt.LIZLLL(activity2, MvChoosePhotoScene.this.getAvAlbumModel());
                }
                final MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                SceneExtensionsKt.LIZLLL(mvChoosePhotoScene, new Runnable() { // from class: X.0QLT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        mvChoosePhotoScene.loadByPage();
                    }
                }, 2000L);
            }
        });
    }

    public C0QLK createExtraMediaChooseListener() {
        return new C2430211(getMediaChooseListenerDependency());
    }

    public final void firstSelect() {
        if (this.firstSelect) {
            this.firstSelectTime = System.currentTimeMillis();
            this.firstSelect = false;
        }
    }

    public final IAlbumComponentFactory getAlbumComponentFactory() {
        return (IAlbumComponentFactory) this.albumComponentFactory$delegate.getValue();
    }

    public final String getAllKey() {
        return (String) this.allKey$delegate.getValue();
    }

    public AvAlbumModel getAvAlbumModel() {
        AvAlbumModel avAlbumModel = this.avAlbumModel;
        if (avAlbumModel != null) {
            return avAlbumModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
        return null;
    }

    public final InterfaceC694490R5w getDelegateLogicActivity() {
        return (InterfaceC694490R5w) this.delegateLogicActivity$delegate.getValue();
    }

    public final C0QLK getExtraMediaChooseListener() {
        return (C0QLK) this.extraMediaChooseListener$delegate.getValue();
    }

    public C673090QLo getFragmentCreator() {
        return (C673090QLo) this.fragmentCreator$delegate.getValue();
    }

    public final C0QLP getHostLifecycleProvider() {
        return (C0QLP) this.hostLifecycleProvider$delegate.getValue();
    }

    public final C526040KdL getMAlbumFolderViewModel() {
        return (C526040KdL) this.mAlbumFolderViewModel$delegate.getValue();
    }

    public final ChooseMediaViewModel getMChooseMediaViewModel() {
        return (ChooseMediaViewModel) this.mChooseMediaViewModel$delegate.getValue();
    }

    public final InterfaceC672950QLa getMediaChooseListenerDependency() {
        return (InterfaceC672950QLa) this.mediaChooseListenerDependency$delegate.getValue();
    }

    public final MediaRepoManager getMediaRepoManager() {
        return (MediaRepoManager) this.mediaRepoManager$delegate.getValue();
    }

    public final FastScrollDispatcher getScrollDispatcher() {
        return (FastScrollDispatcher) this.scrollDispatcher$delegate.getValue();
    }

    public final C0QNY getVideoImageMixedControllerProvider() {
        return (C0QNY) this.videoImageMixedControllerProvider$delegate.getValue();
    }

    public final boolean isCutSameMode() {
        if (this.chooseScene == 5) {
            return true;
        }
        return false;
    }

    public final boolean isXiguaLongVideoMode() {
        if (this.chooseScene == 11) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.scene.Scene
    public void onPause() {
        super.onPause();
        this.isPaused = true;
        AVPerformanceMonitor.LJIL("album_panel_show");
    }

    private final void backNotifyResource() {
        ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
        if (mChooseMediaViewModel != null) {
            mChooseMediaViewModel.ml1(this, new ALambdaS847S0100000_16(this, 91));
        }
    }

    private final InspireEffectAlbumModel getInspireEffectAlbumModel() {
        BizData bizData;
        BizDataCompat bizDataCompat;
        Creation creation;
        ShortVideoContext shortVideoContext = this.shortVideoContext;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if (!(bizData instanceof BizDataCompat) || (bizDataCompat = (BizDataCompat) bizData) == null) {
            return null;
        }
        return bizDataCompat.getInspireEffectAlbumModel();
    }

    private final void setAlbumChooseCallback() {
        AlbumFolderPage albumFolderPage = this.chooseAlbumFragment;
        if (albumFolderPage != null) {
            LifecycleOwner userVisibleHintLifecycleOwner = getUserVisibleHintLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(userVisibleHintLifecycleOwner, "getUserVisibleHintLifecycleOwner(...)");
            albumFolderPage.g = userVisibleHintLifecycleOwner;
        }
        AlbumFolderPage albumFolderPage2 = this.chooseAlbumFragment;
        if (albumFolderPage2 != null) {
            C0QL0 chooseCallback = this.mvImageAlbumChooseCallback;
            Intrinsics.checkNotNullParameter(chooseCallback, "chooseCallback");
            albumFolderPage2.f = chooseCallback;
        }
    }

    public final void doLoadMediaData() {
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_album_first_frame", "load_data_start", null, 4, null);
        AVPerformance.a.step("tool_performance_open_album_panel", "MvChoosePhotoScene#loadDataStart");
        loadForFirstFrame();
    }

    public final String enterType() {
        if (Intrinsics.areEqual(requireActivity().getClass(), C2268221DjV.LIZ().LJJLJLI().LIZIZ())) {
            return "infini";
        }
        return "single_creation";
    }

    public final AlbumFolderPage getChooseAlbumFragmentLazy() {
        if (this.hasAlbumFolderPageInit) {
            return this.chooseAlbumFragment;
        }
        getChooseMediaViewModel().q.observe(this, new C526120KdT(new ALambdaS900S0100000_16(this, 50)));
        return null;
    }

    public final String getContentType() {
        String str = getAvAlbumModel().h;
        if (str == null || str.length() == 0) {
            if (getAvAlbumModel().D == 0) {
                return "mv";
            }
            return "jianying_mv";
        }
        return str;
    }

    public int getLayoutResourceId() {
        if (getAvAlbumModel().j5 != -1) {
            return R.layout.__res_0x7f0d2e51;
        }
        if (getDarkStyle()) {
            return R.layout.__res_0x7f0d2e50;
        }
        return R.layout.__res_0x7f0d2e4f;
    }

    public final SmartVideoBtn getSmartVideoBtn() {
        View viewLIZLLL;
        InterfaceC672920QKx interfaceC672920QKx = this.videoImageMixedController;
        if (interfaceC672920QKx != null && (viewLIZLLL = interfaceC672920QKx.LIZLLL()) != null && (viewLIZLLL instanceof SmartVideoBtn)) {
            return (SmartVideoBtn) viewLIZLLL;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.album.MvChoosePhotoScene$loadByPage$1] */
    public final void loadByPage() {
        if (this.callLoadMore.get()) {
            return;
        }
        this.callLoadMore.set(true);
        getMediaRepoManager().LIZIZ(new C0M80() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.loadByPage.1
            @Override // X.C0M80
            public final void onFailed(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C1G59.LJIIIIZZ(C418110GKw.LIZIZ, "MediaRepoManager", error);
            }

            @Override // X.C0M80
            public final void LIZ(List<? extends C099G> albumModels) {
                String string;
                Resources resources;
                Integer numValueOf;
                MutableLiveData<C099G> mutableLiveData;
                MutableLiveData<C099G> mutableLiveData2;
                C099G value;
                MutableLiveData<C099G> mutableLiveData3;
                Intrinsics.checkNotNullParameter(albumModels, "albumModels");
                C526040KdL mAlbumFolderViewModel = MvChoosePhotoScene.this.getMAlbumFolderViewModel();
                if (mAlbumFolderViewModel != null) {
                    mAlbumFolderViewModel.a.setValue(albumModels);
                }
                C526040KdL mAlbumFolderViewModel2 = MvChoosePhotoScene.this.getMAlbumFolderViewModel();
                C099G value2 = null;
                if (mAlbumFolderViewModel2 == null || (mutableLiveData3 = mAlbumFolderViewModel2.b) == null || mutableLiveData3.getValue() == null || MvChoosePhotoScene.this.firstLoadByPage) {
                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) albumModels);
                    Object obj = objFirstOrNull;
                    if (objFirstOrNull == null) {
                        C099G c099g = new C099G();
                        Activity activity = MvChoosePhotoScene.this.getActivity();
                        if (activity == null || (resources = activity.getResources()) == null || (string = resources.getString(R.string.__res_0x7f118c7c)) == null) {
                            string = "";
                        }
                        c099g.LIZ = string;
                        obj = c099g;
                    }
                    C526040KdL mAlbumFolderViewModel3 = MvChoosePhotoScene.this.getMAlbumFolderViewModel();
                    if (mAlbumFolderViewModel3 != null) {
                        mAlbumFolderViewModel3.b.setValue(obj);
                    }
                }
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = new StringBuilder("loadByPage onClick() called with: model = ");
                C526040KdL mAlbumFolderViewModel4 = MvChoosePhotoScene.this.getMAlbumFolderViewModel();
                if (mAlbumFolderViewModel4 != null && (mutableLiveData2 = mAlbumFolderViewModel4.b) != null && (value = mutableLiveData2.getValue()) != null) {
                    numValueOf = Integer.valueOf(value.LIZ());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1G59.LJIILJJIL(c418110GKw, "MediaRepoManager", sb.toString());
                MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                C0QL0 c0ql0 = mvChoosePhotoScene.mvImageAlbumChooseCallback;
                C526040KdL mAlbumFolderViewModel5 = mvChoosePhotoScene.getMAlbumFolderViewModel();
                if (mAlbumFolderViewModel5 != null && (mutableLiveData = mAlbumFolderViewModel5.b) != null) {
                    value2 = mutableLiveData.getValue();
                }
                Lazy lazy = AlbumExtensionKt.LIZ;
                c0ql0.LIZ(value2, false);
                MvChoosePhotoScene mvChoosePhotoScene2 = MvChoosePhotoScene.this;
                if (mvChoosePhotoScene2.firstLoadByPage) {
                    mvChoosePhotoScene2.firstLoadByPage = false;
                }
            }

            @Override // X.C0M80
            public final void LIZIZ(List<? extends C099G> albumModels) {
                Object next;
                Intrinsics.checkNotNullParameter(albumModels, "albumModels");
                Iterator<T> it = albumModels.iterator();
                if (!it.hasNext()) {
                    next = null;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        int size = ((ArrayList) ((C099G) next).LIZIZ).size();
                        do {
                            Object next2 = it.next();
                            int size2 = ((ArrayList) ((C099G) next2).LIZIZ).size();
                            if (size < size2) {
                                next = next2;
                                size = size2;
                            }
                        } while (it.hasNext());
                    }
                }
                C099G c099g = (C099G) next;
                if (c099g != null) {
                    int size3 = ((ArrayList) c099g.LIZIZ).size();
                    Lazy lazy = ILAScanRepo.LIZ;
                    if (size3 > 0) {
                        ILAScanRepo.LIZIZ().storeInt("key_all_asset_size", size3);
                    }
                    C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[storeAllAssetCount] count: ");
                    sb.append(size3);
                    c1868270ybm.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb));
                    C0QMB.LIZ.storeInt("album_media_count_key", size3);
                } else {
                    c099g = null;
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(MvChoosePhotoScene.this), null, null, new MvChoosePhotoScene$loadByPage$1$onloadMediasGroupEnd$1(MvChoosePhotoScene.this, albumModels, c099g, null), 3, null);
            }
        });
    }

    private final boolean configMultiSelectButtonChooseSingle() {
        ShortVideoContext shortVideoContext;
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        VideoImageMixedController videoImageMixedController;
        AvAlbumModel avAlbumModel = getAvAlbumModel();
        if (avAlbumModel == null || (shortVideoContext = avAlbumModel.b) == null || (creation = shortVideoContext.U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageAlbum = featureConfig.getPageAlbum()) == null || (feature = pageAlbum.getFeature()) == null || !Intrinsics.areEqual(feature.getShowMultiSelectContainer(), Boolean.TRUE)) {
            return false;
        }
        InterfaceC672920QKx interfaceC672920QKx = this.videoImageMixedController;
        if (!(interfaceC672920QKx instanceof VideoImageMixedController) || (videoImageMixedController = (VideoImageMixedController) interfaceC672920QKx) == null || videoImageMixedController.LJJJJ) {
            return false;
        }
        return true;
    }

    private final void createMediaProcessImplForQuit() {
        int i = this.chooseScene;
        if (i == 42 || i == 50) {
            setMediaProcessImpl(getAlbumComponentFactory().LIZJ(SceneExtensionsKt.LJ(this), AlsDSLKt.LIZLLL(this).LJFF(), this.chooseScene, AvAlbumUtilsKt.LIZIZ(i, this.selectMediaModel, null), getAvAlbumModel().x1, getAvAlbumModel().y1, new C2430221(this), null, getMChooseMediaViewModel()));
        }
    }

    private final ECCommentModel getEcCommentModel() {
        BizData bizData;
        ComposerPassData composerPassData;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData2;
        Creation creation;
        ShortVideoContext shortVideoContext = this.shortVideoContext;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData2 = bizDataCompat.getComposerPassData()) != null) {
            composerPassData = composerPassData2.get(PassDataType.EC_COMMENT_DATA);
        } else {
            composerPassData = null;
        }
        if (!(composerPassData instanceof ECCommentModel)) {
            return null;
        }
        return (ECCommentModel) composerPassData;
    }

    private final boolean isBubbleStyle() {
        if (TemplateFollowupSupportShoot.LIZ() && getApplicationContext() == null) {
            return false;
        }
        if (C703150RbK.LIZIZ(C0GY5.LIZIZ(this), PreviewRootScene.class) && C0QQO.LIZLLL(Integer.valueOf(this.chooseScene))) {
            return false;
        }
        return true;
    }

    private final void prefetchResources() {
        if (C0QM5.LIZIZ(SceneExtensionsKt.LJ(this), getAvAlbumModel())) {
            ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
            if (mChooseMediaViewModel != null) {
                mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.prefetchResources.1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((ChooseMediaState) obj).getPermissionState();
                    }
                }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 77));
                return;
            }
            return;
        }
        doLoadMediaData();
    }

    public final void cacheDuetCoverForFakeFrame() {
        boolean z;
        String str;
        DuetContext duetContext;
        ShortVideoContext shortVideoContext = this.shortVideoContext;
        if (shortVideoContext != null && shortVideoContext.LJLLLL()) {
            z = true;
        } else {
            z = false;
        }
        ShortVideoContext shortVideoContext2 = this.shortVideoContext;
        if (shortVideoContext2 != null && (duetContext = shortVideoContext2.b.s) != null) {
            str = duetContext.c;
        } else {
            str = null;
        }
        if (!z || str == null || str.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(str, null), 2, null);
    }

    public boolean enableAlbumSearch() {
        AlbumSearchTagModel albumSearchTagModel;
        List<String> list = C0QNH.LIZ;
        int i = this.chooseScene;
        AvAlbumModel avAlbumModel = getAvAlbumModel();
        if (avAlbumModel != null) {
            albumSearchTagModel = avAlbumModel.g5;
        } else {
            albumSearchTagModel = null;
        }
        if (C0QNH.LIZ(albumSearchTagModel, i) && findViewById(R.id.aia) != null && findViewById(R.id.aib) != null && Intrinsics.areEqual(getAvAlbumModel().h5, Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final boolean enableFetchVidFeatures() {
        AlbumSearchTagModel albumSearchTagModel;
        if (!AlbumAuthorityDataCenter.LIZ() || !SettingServiceImpl.LIZ().getAlbumScanPermissionEnable() || !enableAlbumSearch() || (albumSearchTagModel = getAvAlbumModel().g5) == null || !Intrinsics.areEqual(albumSearchTagModel.getFetchVidFeatures(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public ChooseMediaViewModel getChooseMediaViewModel() {
        Scene sceneLIZIZ = getHostLifecycleProvider().LIZIZ();
        if (sceneLIZIZ != null && sceneLIZIZ.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            JediViewModel jediViewModelLIZ = C1AO0.LIZIZ(sceneLIZIZ).LIZ(ChooseMediaViewModel.class);
            Intrinsics.checkNotNull(jediViewModelLIZ);
            return (ChooseMediaViewModel) jediViewModelLIZ;
        }
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ(SceneExtensionsKt.LJ(this)).LIZ(ChooseMediaViewModel.class);
        Intrinsics.checkNotNull(jediViewModelLIZ2);
        return (ChooseMediaViewModel) jediViewModelLIZ2;
    }

    public final void initFlowControl() {
        Creation creation;
        FlowConfig flowConfig;
        FlowAlbum flowAlbum;
        FlowControl initFlowControl;
        AlbumComposerFlow albumComposerFlow;
        ShortVideoContext shortVideoContext = this.shortVideoContext;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (flowConfig = creation.getFlowConfig()) != null && (flowAlbum = flowConfig.getFlowAlbum()) != null && (initFlowControl = flowAlbum.getInitFlowControl()) != null && Intrinsics.areEqual(initFlowControl.getEnable(), Boolean.TRUE) && (albumComposerFlow = getAvAlbumModel().d5) != null) {
            albumComposerFlow.processFlow(initFlowControl);
        }
    }

    public final void initTemplateHighLightObserver() {
        ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
        if (mChooseMediaViewModel != null) {
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.initTemplateHighLightObserver.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewDockerDelMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 51));
        }
        ChooseMediaViewModel mChooseMediaViewModel2 = getMChooseMediaViewModel();
        if (mChooseMediaViewModel2 != null) {
            mChooseMediaViewModel2.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.initTemplateHighLightObserver.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewDockerAddMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 52));
        }
    }

    public final void mobEnterAlbumPage() {
        MutableLiveData<C526060KdN> mutableLiveData;
        ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
        if (mChooseMediaViewModel != null) {
            mChooseMediaViewModel.ml1(this, new ALambdaS847S0100000_16(this, 109));
        }
        ChooseMediaViewModel mChooseMediaViewModel2 = getMChooseMediaViewModel();
        if (mChooseMediaViewModel2 != null && (mutableLiveData = mChooseMediaViewModel2.p) != null) {
            mutableLiveData.observe(this, new C526120KdT(new ALambdaS900S0100000_16(this, 72)));
        }
        ThreadExtensionKt.postOnUIThread(8000L, new ALambdaS847S0100000_16(this, 110));
        if (!this.hasMobEntered) {
            this.hasMobEntered = true;
        }
    }

    @Override // com.bytedance.scene.Scene
    public void onStart() {
        super.onStart();
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_album_first_frame", "scene_on_start", null, 4, null);
        ShortVideoContext shortVideoContext = this.shortVideoContext;
        if (shortVideoContext == null || !C701330RWe.LJJJJI(shortVideoContext)) {
            backNotifyResource();
            mobEnterAlbumPage();
        }
        List<String> list = C0QNH.LIZ;
        if (C0QNH.LJ(getAvAlbumModel())) {
            AvAlbumMobUtilsKt.LJIIIIZZ(getAvAlbumModel());
        }
    }

    public final void preloadModelFetchList() {
        if (((Boolean) AlbumPreloadScanModelList.LIZ.getValue()).booleanValue() && ExtractFeatureOptV2.LIZ()) {
            DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, new String[]{"nodehub_clip_d128_30m_fp32_version2", "nodehub_clip_d128_ilasdk", "nodehub_c3_300_extended"}, new FetchResourcesListener() { // from class: X.0LGl
                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onSuccess() {
                    C1776240wDL.LIZJ.LIZ("ILAScanLogicComponent download success");
                }

                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onFailed(Exception exc) {
                    C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ILAScanLogicComponent download failed: ");
                    sb.append(exc);
                    c1776240wDL.LIZ(StringBuilderCache.release(sb));
                    if (exc != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                    }
                }
            });
        }
    }

    public final void startFirstFrameGuardian() {
        long j;
        if ((AlbumOtherPerfOptimize.LIZ() & 4) != 0) {
            j = 2000;
        } else {
            j = 1000;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new C2430391(j, this, null), 2, null);
    }

    public final void updateMixViewMarginIfNeed() {
        LinearLayout linearLayout;
        RelativeLayout.LayoutParams layoutParams;
        if (C0QQO.LIZLLL(Integer.valueOf(this.chooseScene)) && (linearLayout = this.contentContainer) != null) {
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            int iLIZ = C427150GiE.LIZ(1.0d);
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.bottomMargin = iLIZ * (-12);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            }
        }
    }

    public final void updatePreviewBtnState() {
        TextView textView;
        ChooseMediaViewModel mChooseMediaViewModel;
        InterfaceC672920QKx interfaceC672920QKx = this.videoImageMixedController;
        View sureTextView = null;
        if (interfaceC672920QKx != null) {
            sureTextView = interfaceC672920QKx.getSureTextView();
        }
        if ((sureTextView instanceof TextView) && (textView = (TextView) sureTextView) != null && textView.getVisibility() != 0 && (mChooseMediaViewModel = getMChooseMediaViewModel()) != null) {
            mChooseMediaViewModel.Jl1(0, textView.getText().toString(), textView.isClickable());
        }
    }

    private final int getItemCoverWidth() {
        ChooseLivePhotoFragment chooseLivePhotoFragment;
        Integer numValueOf;
        Integer numValueOf2;
        ChooseAllFragment chooseAllFragment = this.chooseAllFragment;
        if (chooseAllFragment != null) {
            return chooseAllFragment.zV();
        }
        ChoosePhotoFragment choosePhotoFragment = this.choosePhotoFragment;
        if (choosePhotoFragment != null) {
            return choosePhotoFragment.zV();
        }
        ChooseVideoFragment chooseVideoFragment = this.chooseVideoFragment;
        if ((chooseVideoFragment != null && (numValueOf2 = Integer.valueOf(chooseVideoFragment.zV())) != null) || ((chooseLivePhotoFragment = this.chooseLivePhotoFragment) != null && (numValueOf2 = Integer.valueOf(chooseLivePhotoFragment.zV())) != null)) {
            return numValueOf2.intValue();
        }
        ChooseRecommendFragment chooseRecommendFragment = this.chooseRecommendFragment;
        if (chooseRecommendFragment != null && (numValueOf = Integer.valueOf(chooseRecommendFragment.zV())) != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    private final void initChooseListener() {
        final MvChoosePhotoScene$initChooseListener$imageChooseListener$1 mvChoosePhotoScene$initChooseListener$imageChooseListener$1 = new MvChoosePhotoScene$initChooseListener$imageChooseListener$1(this, getMediaChooseListenerDependency());
        final InterfaceC672950QLa mediaChooseListenerDependency = getMediaChooseListenerDependency();
        C0QLY c0qly = new C0QLY(mediaChooseListenerDependency) { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initChooseListener$videoChooseListener$1
            @Override // X.C0QLY, X.C0QXV
            public final boolean LJIILIIL() {
                return this.LIZIZ.containImageMediaInCommentScene();
            }

            @Override // X.C0QLY, X.C0QXV
            public final boolean LJIILJJIL() {
                return this.LIZIZ.containVideoMediaInCommentScene();
            }

            @Override // X.C0QLY, X.C0QXV
            public final boolean LIZJ(MyMediaModel myMediaModel) {
                InterfaceC672920QKx interfaceC672920QKx = this.LIZIZ.videoImageMixedController;
                if (interfaceC672920QKx != null) {
                    return interfaceC672920QKx.LIZJ(myMediaModel);
                }
                return true;
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIIJ(MyMediaModel myMediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                this.LIZIZ.onClickSingleImage(myMediaModel, vEVideoFileInfo);
            }

            @Override // X.C0QXV
            public final void LJ(MyMediaModel myMediaModel, InterfaceC528970Ki4 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZIZ.detectContent(myMediaModel, listener);
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIILLIIL(MyMediaModel myMediaModel, View view) {
                List<MyMediaModel> listLJIIZILJ;
                if (myMediaModel == null) {
                    return;
                }
                InterfaceC672920QKx interfaceC672920QKx = this.LIZIZ.videoImageMixedController;
                if (interfaceC672920QKx != null && (listLJIIZILJ = interfaceC672920QKx.LJIIZILJ()) != null) {
                    Iterator<T> it = listLJIIZILJ.iterator();
                    while (it.hasNext()) {
                        ((MyMediaModel) it.next()).e = -1;
                    }
                }
                ChooseMediaViewModel mChooseMediaViewModel = this.LIZIZ.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null) {
                    ALambdaS541S0200000_16 aLambdaS541S0200000_16 = new ALambdaS541S0200000_16(this.LIZIZ, myMediaModel, 13);
                    mChooseMediaViewModel.w = 2;
                    mChooseMediaViewModel.zl1(mChooseMediaViewModel.c, aLambdaS541S0200000_16);
                }
            }

            @Override // X.C0QXV
            public final int LJI(MyMediaModel myMediaModel, boolean z) {
                ChoosePhotoFragment choosePhotoFragment;
                ChooseRecommendFragment chooseRecommendFragment;
                ChooseAllFragment chooseAllFragment;
                MvChoosePhotoScene mvChoosePhotoScene = this.LIZIZ;
                mvChoosePhotoScene.mediaSelectCntEvent.setValue(Integer.valueOf(mvChoosePhotoScene.calculateMediaSelectCnt(myMediaModel, z)));
                if (myMediaModel != null) {
                    AlbumExtensionKt.LIZ(myMediaModel, z);
                }
                this.LIZIZ.firstSelect();
                ChooseMediaViewModel mChooseMediaViewModel = this.LIZIZ.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null) {
                    mChooseMediaViewModel.ql1();
                }
                if (PhotoTabLivePhotoStatic.LIZ() && myMediaModel != null && myMediaModel.isLivePhotoType() && !z && myMediaModel.z) {
                    myMediaModel.z = false;
                    ChooseMediaViewModel mChooseMediaViewModel2 = this.LIZIZ.getMChooseMediaViewModel();
                    if (mChooseMediaViewModel2 != null) {
                        mChooseMediaViewModel2.nl1(myMediaModel, LivePhotoMode.LIVE);
                    }
                }
                MvChoosePhotoScene mvChoosePhotoScene2 = this.LIZIZ;
                InterfaceC672920QKx interfaceC672920QKx = mvChoosePhotoScene2.videoImageMixedController;
                if (interfaceC672920QKx != null && myMediaModel != null) {
                    if (AlbumExtensionKt.LIZLLL(mvChoosePhotoScene2.getAvAlbumModel()) && (chooseAllFragment = mvChoosePhotoScene2.getChooseAllFragment()) != null) {
                        chooseAllFragment.KV(myMediaModel, z);
                    }
                    if (AlbumExtensionKt.LJIJJLI(mvChoosePhotoScene2.getAvAlbumModel()) && (chooseRecommendFragment = mvChoosePhotoScene2.getChooseRecommendFragment()) != null) {
                        chooseRecommendFragment.KV(myMediaModel, z);
                    }
                    if ((ExtensionKt.LJIIIIZZ(mvChoosePhotoScene2.chooseScene) || ExtensionKt.LIZLLL(mvChoosePhotoScene2.chooseScene)) && (choosePhotoFragment = mvChoosePhotoScene2.getChoosePhotoFragment()) != null) {
                        choosePhotoFragment.IV();
                    }
                    AlbumEventApiComponent albumEventApi = mvChoosePhotoScene2.getAlbumEventApi();
                    if (albumEventApi != null) {
                        albumEventApi.aq0(myMediaModel, z);
                    }
                    return interfaceC672920QKx.LJIILIIL(myMediaModel, z);
                }
                AlbumEventApiComponent albumEventApi2 = mvChoosePhotoScene2.getAlbumEventApi();
                if (albumEventApi2 != null) {
                    albumEventApi2.aq0(myMediaModel, z);
                }
                List<MyMediaModel> list = this.LIZIZ.selectVideoList;
                if (list == null || !(!list.isEmpty())) {
                    return 1;
                }
                return list.size();
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIIJJI(MyMediaModel myMediaModel, List<MyMediaModel> list, MvImageChooseAdapter.ClickFrom clickFrom) {
                int size;
                int size2 = 0;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                MvChoosePhotoScene mvChoosePhotoScene = this.LIZIZ;
                if (mvChoosePhotoScene.lastVideoCount < size) {
                    mvChoosePhotoScene.chooseVideoMediaEvent(myMediaModel, list, clickFrom);
                }
                MvChoosePhotoScene mvChoosePhotoScene2 = this.LIZIZ;
                mvChoosePhotoScene2.lastVideoCount = size;
                mvChoosePhotoScene2.selectVideoList = list;
                ChooseMediaViewModel mChooseMediaViewModel = mvChoosePhotoScene2.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null) {
                    MvChoosePhotoScene mvChoosePhotoScene3 = this.LIZIZ;
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mvChoosePhotoScene3), null, null, new MvChoosePhotoScene$initChooseListener$videoChooseListener$1$onSelectedImageCountChanged$1$1(mChooseMediaViewModel, mvChoosePhotoScene3.lastPhotoCount + mvChoosePhotoScene3.lastVideoCount, null), 3, null);
                }
                Function1<? super Integer, Unit> function1 = this.LIZIZ.onImageCountChanged;
                if (function1 != null) {
                    if (list != null) {
                        size2 = list.size();
                    }
                    function1.invoke(Integer.valueOf(size2));
                }
                this.LIZIZ.updatePreviewBtnState();
            }
        };
        final InterfaceC672950QLa mediaChooseListenerDependency2 = getMediaChooseListenerDependency();
        C0QLY c0qly2 = new C0QLY(mediaChooseListenerDependency2) { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initChooseListener$allChooseListener$1
            @Override // X.C0QLY, X.C0QXV
            public final boolean LJIILIIL() {
                return this.LIZIZ.containImageMediaInCommentScene();
            }

            @Override // X.C0QLY, X.C0QXV
            public final boolean LJIILJJIL() {
                return this.LIZIZ.containVideoMediaInCommentScene();
            }

            @Override // X.C0QLY, X.C0QXV
            public final boolean LIZJ(MyMediaModel myMediaModel) {
                InterfaceC672920QKx interfaceC672920QKx = this.LIZIZ.videoImageMixedController;
                if (interfaceC672920QKx != null) {
                    return interfaceC672920QKx.LIZJ(myMediaModel);
                }
                return true;
            }

            @Override // X.C0QXV
            public final void LJ(MyMediaModel myMediaModel, InterfaceC528970Ki4 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZIZ.detectContent(myMediaModel, listener);
            }

            @Override // X.C0QXV
            public final int LJI(MyMediaModel myMediaModel, boolean z) {
                if (myMediaModel != null) {
                    AlbumExtensionKt.LIZ(myMediaModel, z);
                }
                return this.LIZIZ.onSelectedImage(myMediaModel, z);
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIIJ(MyMediaModel myMediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                if (myMediaModel != null) {
                    MvChoosePhotoScene mvChoosePhotoScene = this.LIZIZ;
                    mvChoosePhotoScene.clickSingleImage(myMediaModel, vEVideoFileInfo);
                    mvChoosePhotoScene.onChooseUploadContentEvent(myMediaModel);
                }
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIILLIIL(MyMediaModel myMediaModel, View view) {
                List<MyMediaModel> listLJIIZILJ;
                if (myMediaModel == null) {
                    return;
                }
                InterfaceC672920QKx interfaceC672920QKx = this.LIZIZ.videoImageMixedController;
                if (interfaceC672920QKx != null && (listLJIIZILJ = interfaceC672920QKx.LJIIZILJ()) != null) {
                    Iterator<T> it = listLJIIZILJ.iterator();
                    while (it.hasNext()) {
                        ((MyMediaModel) it.next()).e = -1;
                    }
                }
                ChooseMediaViewModel mChooseMediaViewModel = this.LIZIZ.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null) {
                    ALambdaS541S0200000_16 aLambdaS541S0200000_16 = new ALambdaS541S0200000_16(this.LIZIZ, myMediaModel, 9);
                    mChooseMediaViewModel.w = 1;
                    mChooseMediaViewModel.zl1(mChooseMediaViewModel.d, aLambdaS541S0200000_16);
                }
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIIIZ(MyMediaModel myMediaModel, LivePhotoMode livePhotoMode) {
                LivePhotoMode livePhotoMode2;
                LivePhotoMode livePhotoMode3;
                int currentItem;
                if (myMediaModel != null) {
                    MvChoosePhotoScene mvChoosePhotoScene = this.LIZIZ;
                    int i = C673060QLl.LIZ[myMediaModel.y.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            livePhotoMode2 = LivePhotoMode.UNKNOWN;
                        } else {
                            livePhotoMode2 = LivePhotoMode.LIVE;
                        }
                    } else {
                        livePhotoMode2 = LivePhotoMode.STATIC;
                    }
                    ShortVideoContext shortVideoContext = mvChoosePhotoScene.shortVideoContext;
                    LivePhotoMode livePhotoMode4 = myMediaModel.y;
                    if (livePhotoMode == null) {
                        livePhotoMode3 = livePhotoMode2;
                    } else {
                        livePhotoMode3 = livePhotoMode;
                    }
                    C672940QKz c672940QKz = mvChoosePhotoScene.tabData;
                    ViewPager viewPager = mvChoosePhotoScene.viewPager;
                    if (viewPager != null) {
                        currentItem = viewPager.getCurrentItem();
                    } else {
                        currentItem = 0;
                    }
                    AvAlbumMobUtilsKt.LJIJ(false, livePhotoMode4, livePhotoMode3, shortVideoContext, c672940QKz.LIZIZ(currentItem), myMediaModel);
                    ChooseMediaViewModel mChooseMediaViewModel = mvChoosePhotoScene.getMChooseMediaViewModel();
                    if (mChooseMediaViewModel != null) {
                        if (livePhotoMode == null) {
                            livePhotoMode = livePhotoMode2;
                        }
                        mChooseMediaViewModel.nl1(myMediaModel, livePhotoMode);
                    }
                }
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIIJJI(MyMediaModel myMediaModel, List<MyMediaModel> list, MvImageChooseAdapter.ClickFrom clickFrom) {
                this.LIZIZ.onSelectedImageCountChanged(myMediaModel, list, clickFrom);
            }
        };
        C0QXV c0qxv = new C0QXV(this) { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initChooseListener$livePhotoChooseListener$1
            public final /* synthetic */ MvChoosePhotoScene$initChooseListener$imageChooseListener$1 LIZ;
            public final /* synthetic */ MvChoosePhotoScene LIZJ;

            @Override // X.C0QXV
            public final boolean LIZ() {
                return this.LIZ.LIZ();
            }

            @Override // X.C0QXV
            public final boolean LIZIZ(MyMediaModel myMediaModel) {
                return this.LIZ.LIZIZ(myMediaModel);
            }

            @Override // X.C0QXV
            public final boolean LIZJ(MyMediaModel myMediaModel) {
                return this.LIZ.LIZJ(myMediaModel);
            }

            @Override // X.C0QXV
            public final boolean LIZLLL() {
                return this.LIZ.LIZLLL();
            }

            @Override // X.C0QXV
            public final void LJ(MyMediaModel myMediaModel, InterfaceC528970Ki4 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.LJ(myMediaModel, listener);
            }

            @Override // X.C0QXV
            public final boolean LJFF() {
                return this.LIZ.LJFF();
            }

            @Override // X.C0QXV
            public final boolean LJII() {
                return this.LIZ.LJII();
            }

            @Override // X.C0QXV
            public final boolean LJIIIIZZ() {
                return this.LIZ.LJIIIIZZ();
            }

            @Override // X.C0QXV
            public final void LJIIIZ(MyMediaModel myMediaModel, LivePhotoMode livePhotoMode) {
                this.LIZ.LJIIIZ(myMediaModel, livePhotoMode);
            }

            @Override // X.C0QXV
            public final void LJIIJ(MyMediaModel myMediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                this.LIZ.LJIIJ(myMediaModel, vEVideoFileInfo);
            }

            @Override // X.C0QXV
            public final void LJIIJJI(MyMediaModel myMediaModel, List<MyMediaModel> list, MvImageChooseAdapter.ClickFrom clickFrom) {
                this.LIZ.LJIIJJI(myMediaModel, list, clickFrom);
            }

            @Override // X.C0QXV
            public final boolean LJIIL() {
                return this.LIZ.LJIIL();
            }

            @Override // X.C0QXV
            public final boolean LJIILIIL() {
                return this.LIZ.LJIILIIL();
            }

            @Override // X.C0QXV
            public final boolean LJIILJJIL() {
                return this.LIZ.LJIILJJIL();
            }

            @Override // X.C0QXV
            public final boolean LJIILL() {
                return this.LIZ.LJIILL();
            }

            {
                this.LIZJ = this;
                this.LIZ = this.LIZIZ;
            }

            @Override // X.C0QXV
            public final int LJI(MyMediaModel myMediaModel, boolean z) {
                ChoosePhotoFragment choosePhotoFragment = this.LIZJ.getChoosePhotoFragment();
                if (choosePhotoFragment != null) {
                    choosePhotoFragment.KV(myMediaModel, z);
                }
                return this.LIZIZ.LJI(myMediaModel, z);
            }

            @Override // X.C0QXV
            public final void LJIILLIIL(MyMediaModel myMediaModel, View view) {
                List<MyMediaModel> listLJIIZILJ;
                if (myMediaModel == null) {
                    return;
                }
                InterfaceC672920QKx interfaceC672920QKx = this.LIZJ.videoImageMixedController;
                if (interfaceC672920QKx != null && (listLJIIZILJ = interfaceC672920QKx.LJIIZILJ()) != null) {
                    Iterator<T> it = listLJIIZILJ.iterator();
                    while (it.hasNext()) {
                        ((MyMediaModel) it.next()).e = -1;
                    }
                }
                ChooseMediaViewModel mChooseMediaViewModel = this.LIZJ.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null) {
                    ALambdaS541S0200000_16 aLambdaS541S0200000_16 = new ALambdaS541S0200000_16(this.LIZJ, myMediaModel, 11);
                    mChooseMediaViewModel.w = 4;
                    mChooseMediaViewModel.zl1(mChooseMediaViewModel.a, aLambdaS541S0200000_16);
                }
            }
        };
        final InterfaceC672950QLa mediaChooseListenerDependency3 = getMediaChooseListenerDependency();
        C0QLY c0qly3 = new C0QLY(mediaChooseListenerDependency3) { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initChooseListener$recommendChooseListener$1
            @Override // X.C0QLY, X.C0QXV
            public final boolean LJIILIIL() {
                return this.LIZIZ.containImageMediaInCommentScene();
            }

            @Override // X.C0QLY, X.C0QXV
            public final boolean LJIILJJIL() {
                return this.LIZIZ.containVideoMediaInCommentScene();
            }

            @Override // X.C0QLY, X.C0QXV
            public final boolean LIZJ(MyMediaModel myMediaModel) {
                InterfaceC672920QKx interfaceC672920QKx = this.LIZIZ.videoImageMixedController;
                if (interfaceC672920QKx != null) {
                    return interfaceC672920QKx.LIZJ(myMediaModel);
                }
                return true;
            }

            @Override // X.C0QXV
            public final void LJ(MyMediaModel myMediaModel, InterfaceC528970Ki4 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZIZ.detectContent(myMediaModel, listener);
            }

            @Override // X.C0QXV
            public final int LJI(MyMediaModel myMediaModel, boolean z) {
                if (myMediaModel != null) {
                    AlbumExtensionKt.LIZ(myMediaModel, z);
                }
                return this.LIZIZ.onSelectedImage(myMediaModel, z);
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIIJ(MyMediaModel myMediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                if (myMediaModel != null) {
                    MvChoosePhotoScene mvChoosePhotoScene = this.LIZIZ;
                    mvChoosePhotoScene.clickSingleImage(myMediaModel, vEVideoFileInfo);
                    mvChoosePhotoScene.onChooseUploadContentEvent(myMediaModel);
                }
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIILLIIL(MyMediaModel myMediaModel, View view) {
                List<MyMediaModel> listLJIIZILJ;
                if (myMediaModel == null) {
                    return;
                }
                InterfaceC672920QKx interfaceC672920QKx = this.LIZIZ.videoImageMixedController;
                if (interfaceC672920QKx != null && (listLJIIZILJ = interfaceC672920QKx.LJIIZILJ()) != null) {
                    Iterator<T> it = listLJIIZILJ.iterator();
                    while (it.hasNext()) {
                        ((MyMediaModel) it.next()).e = -1;
                    }
                }
                ChooseMediaViewModel mChooseMediaViewModel = this.LIZIZ.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null) {
                    ALambdaS541S0200000_16 aLambdaS541S0200000_16 = new ALambdaS541S0200000_16(this.LIZIZ, myMediaModel, 12);
                    mChooseMediaViewModel.w = 5;
                    mChooseMediaViewModel.zl1(mChooseMediaViewModel.e, aLambdaS541S0200000_16);
                }
            }

            @Override // X.C0QLY, X.C0QXV
            public final void LJIIJJI(MyMediaModel myMediaModel, List<MyMediaModel> list, MvImageChooseAdapter.ClickFrom clickFrom) {
                this.LIZIZ.onSelectedImageCountChanged(myMediaModel, list, clickFrom);
            }
        };
        ChooseAllFragment chooseAllFragment = this.chooseAllFragment;
        if (chooseAllFragment != null) {
            chooseAllFragment.A = c0qly2;
        }
        ChoosePhotoFragment choosePhotoFragment = this.choosePhotoFragment;
        if (choosePhotoFragment != null) {
            choosePhotoFragment.A = mvChoosePhotoScene$initChooseListener$imageChooseListener$1;
        }
        ChooseLivePhotoFragment chooseLivePhotoFragment = this.chooseLivePhotoFragment;
        if (chooseLivePhotoFragment != null) {
            chooseLivePhotoFragment.A = c0qxv;
        }
        ChooseVideoFragment chooseVideoFragment = this.chooseVideoFragment;
        if (chooseVideoFragment != null) {
            chooseVideoFragment.A = c0qly;
        }
        ChooseRecommendFragment chooseRecommendFragment = this.chooseRecommendFragment;
        if (chooseRecommendFragment != null) {
            chooseRecommendFragment.A = c0qly3;
        }
    }

    private final void initPullLayout() {
        Creation creation;
        AlbumComposer album;
        if (!this.isRecordTabMode) {
            ShortVideoContext shortVideoContext = this.shortVideoContext;
            if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (album = creation.getAlbum()) != null && Intrinsics.areEqual(album.isFullScreenShow(), Boolean.TRUE)) {
                return;
            }
            View viewRequireViewById = requireViewById(R.id.ehu);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
            ViewGroup.LayoutParams layoutParams = viewRequireViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new ViewPagerBottomSheetBehavior(requireActivity()));
            ViewPagerBottomSheetBehavior viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(viewRequireViewById);
            if (viewPagerBottomSheetBehaviorFrom == null) {
                return;
            }
            viewPagerBottomSheetBehaviorFrom.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0QKu
                @Override // X.AbstractC2260801DUd
                public final void LIZIZ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (f < 0.0f && this.LIZ.hasRecordPageRecreate && !this.LIZ.hasFinishPage) {
                        this.LIZ.mediaProcessImpl.quit();
                        AlbumVBoost.LIZ();
                        MvChoosePhotoScene mvChoosePhotoScene = this.LIZ;
                        AvAlbumMobUtilsKt.LJJ(mvChoosePhotoScene.isIgnoreCloseMob, mvChoosePhotoScene.getAvAlbumModel(), System.currentTimeMillis() - this.LIZ.enterPageTime, "slide_down");
                        this.LIZ.finishPage(true);
                    }
                }

                @Override // X.AbstractC2260801DUd
                public final void LIZJ(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5 && !this.LIZ.hasFinishPage) {
                        this.LIZ.mediaProcessImpl.quit();
                        AlbumVBoost.LIZ();
                        MvChoosePhotoScene mvChoosePhotoScene = this.LIZ;
                        AvAlbumMobUtilsKt.LJJ(mvChoosePhotoScene.isIgnoreCloseMob, mvChoosePhotoScene.getAvAlbumModel(), System.currentTimeMillis() - this.LIZ.enterPageTime, "slide_down");
                        this.LIZ.finishPage(true);
                    }
                }
            });
            viewPagerBottomSheetBehaviorFrom.setPeekHeight(C706770RhA.LIZJ(requireSceneContext()));
            viewPagerBottomSheetBehaviorFrom.setHideable(true);
            viewPagerBottomSheetBehaviorFrom.setupViewPager(this.viewPager);
        }
    }

    public final boolean containImageMediaInCommentScene() {
        boolean z;
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKx = this.videoImageMixedController;
        if (interfaceC672920QKx == null || (listLJIIL = interfaceC672920QKx.LJIIL()) == null || ((listLJIIL instanceof Collection) && listLJIIL.isEmpty())) {
            z = false;
        } else {
            Iterator<T> it = listLJIIL.iterator();
            while (it.hasNext()) {
                if (!((MediaModel) it.next()).isVideoType()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (TextUtils.equals(getAvAlbumModel().d, "comment_image_upload") && z && C0QME.LIZ()) {
            return true;
        }
        return false;
    }

    public final boolean containVideoMediaInCommentScene() {
        boolean z;
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKx = this.videoImageMixedController;
        if (interfaceC672920QKx == null || (listLJIIL = interfaceC672920QKx.LJIIL()) == null || ((listLJIIL instanceof Collection) && listLJIIL.isEmpty())) {
            z = false;
        } else {
            Iterator<T> it = listLJIIL.iterator();
            while (it.hasNext()) {
                if (((MediaModel) it.next()).isVideoType()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (TextUtils.equals(getAvAlbumModel().d, "comment_image_upload") && z && C0QME.LIZ()) {
            return true;
        }
        return false;
    }

    public final int getNoteModel() {
        Creation creation;
        DataConfig dataConfig;
        BizDataCompat bizDataCompat;
        Creation creation2;
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("note_model", false)) {
            ShortVideoContext shortVideoContext = this.shortVideoContext;
            BizData bizData = null;
            if (shortVideoContext != null && (creation2 = shortVideoContext.U6) != null) {
                bizData = creation2.getBizData();
            }
            if (!(bizData instanceof BizDataCompat) || (bizDataCompat = (BizDataCompat) bizData) == null || !Intrinsics.areEqual(bizDataCompat.isImageTemplateSticker(), Boolean.TRUE)) {
                ShortVideoContext shortVideoContext2 = this.shortVideoContext;
                if (shortVideoContext2 != null && (creation = shortVideoContext2.U6) != null && (dataConfig = creation.getDataConfig()) != null && dataConfig.getNoteConfig() != null) {
                    return 1;
                }
                return 0;
            }
        }
        return 1;
    }

    public final MediaRepoManager initMediaRepo() {
        boolean z;
        boolean z2;
        QueryMediaTypes queryMediaTypes;
        Bundle arguments = getArguments();
        int i = -1;
        if (arguments != null) {
            i = arguments.getInt("key_support_flag", -1);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("key_photo_select_show_gif", false);
        } else {
            z = false;
        }
        if ((i & 4) == 0 && (i & 8) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if ((i & 1) == 0 && (i & 2) == 0) {
            if (z2) {
                queryMediaTypes = QueryMediaTypes.OnlyVideos;
            } else {
                queryMediaTypes = QueryMediaTypes.All;
            }
        } else if (z2) {
            queryMediaTypes = QueryMediaTypes.All;
        } else {
            queryMediaTypes = QueryMediaTypes.OnlyPhotos;
        }
        boolean zLIZ = C0QX2.LIZ(getApplicationContext());
        MediaModelObjectPool mediaModelObjectPool = MediaModelObjectPool.a;
        MediaModelObjectPool.e = zLIZ;
        mediaModelObjectPool.LJFF(this);
        LifecycleOwner lifecycleOwnerLIZ = getHostLifecycleProvider().LIZ();
        if (lifecycleOwnerLIZ == null) {
            lifecycleOwnerLIZ = SceneExtensionsKt.LJ(this);
        }
        lifecycleOwnerLIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0M8Z
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                QueryMediaTypes queryMediaTypes2 = MediaRepoManager.e;
                MediaRepoManager.Companion.LIZ();
            }
        });
        return new MediaRepoManager(this, queryMediaTypes, z);
    }

    public final boolean shouldMixControllerHideWhenEnter() {
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        if (!this.isRecordTabMode && !AlbumExtensionKt.LJIILIIL(getAvAlbumModel()) && !C0QQO.LJIIJJI(this.chooseScene)) {
            AvAlbumModel avAlbumModel = getAvAlbumModel();
            Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
            ShortVideoContext shortVideoContext = avAlbumModel.b;
            if (shortVideoContext == null || (creation = shortVideoContext.U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageAlbum = featureConfig.getPageAlbum()) == null || (feature = pageAlbum.getFeature()) == null || !feature.getHideBottomBarWhenEnter()) {
                return false;
            }
        }
        return true;
    }

    public final void tryPreloadPresetTemplate() {
        PixelPlasticModel pixelPlasticModel;
        AvAlbumModel avAlbumModel = getAvAlbumModel();
        final CKGenericTemplateModel cKGenericTemplateModelLJIILLIIL = null;
        if (avAlbumModel == null || (pixelPlasticModel = avAlbumModel.Z4) == null) {
            Bundle arguments = getArguments();
            if (arguments != null && (pixelPlasticModel = (PixelPlasticModel) arguments.getParcelable("key_pixel_plastic_model")) != null) {
                getAvAlbumModel().Z4 = pixelPlasticModel;
                cKGenericTemplateModelLJIILLIIL = ExtensionKt.LJIILLIIL(pixelPlasticModel);
            }
        } else {
            cKGenericTemplateModelLJIILLIIL = ExtensionKt.LJIILLIIL(pixelPlasticModel);
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null) {
            interfaceC765020TsvLIZ.LJJJLZIJ();
            final AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            if (cKGenericTemplateModelLJIILLIIL == null) {
                if (C0QMD.LIZ()) {
                    appGenericTemplateService.LJJIJL();
                }
            } else {
                final GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModelLJIILLIIL);
                if (!OpenTemplateFollowEffectOptimize.LIZ() && appGenericTemplateService.isGenericTemplateReady(genericTemplate)) {
                    return;
                }
                appGenericTemplateService.LJIIIIZZ(genericTemplate, ResourcePriorityStrategy.InsertFrontOnly, new NPGenericTemplatePresetProcessCallback() { // from class: X.0yoZ
                    @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                    public final void onSuccess(NPPreset nPPreset) {
                        super.onSuccess(nPPreset);
                        C1876210yoa.LIZ(genericTemplate, nPPreset);
                        CKGenericTemplateModel cKGenericTemplateModel = cKGenericTemplateModelLJIILLIIL;
                        if (cKGenericTemplateModel != null) {
                            appGenericTemplateService.LJIIJJI(cKGenericTemplateModel.getTemplate_id(), nPPreset);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initCurrentItem() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r4.getAvAlbumModel()
            java.lang.String r0 = r0.b2
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r3 = ""
            r2 = 0
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r1 = r4.getAvAlbumModel()
            X.0QKz r0 = r4.tabData
            com.ss.android.ugc.aweme.album.model.AvAlbumTab r0 = r0.LIZIZ(r2)
            if (r0 == 0) goto L21
            java.lang.String r0 = r0.getKey()
            if (r0 != 0) goto L22
        L21:
            r0 = r3
        L22:
            com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt.LJJIIZI(r1, r0)
            X.0QKz r0 = r4.tabData
            com.ss.android.ugc.aweme.album.model.AvAlbumTab r0 = r0.LIZIZ(r2)
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.getKey()
            if (r0 == 0) goto L34
            r3 = r0
        L34:
            X.C0QQO.LIZJ = r3
            return
        L37:
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r4.getAvAlbumModel()
            java.lang.String r1 = r0.b2
            java.lang.String r0 = "photo"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L85
            X.0QKz r0 = r4.tabData
            com.ss.android.ugc.aweme.album.model.AvAlbumTab r1 = com.ss.android.ugc.aweme.album.model.AvAlbumTab.PHOTO
            boolean r0 = r0.LIZLLL(r1)
            if (r0 == 0) goto L85
            X.0QKz r0 = r4.tabData
            int r1 = r0.LIZJ(r1)
            androidx.viewpager.widget.ViewPager r0 = r4.viewPager
            if (r0 == 0) goto L5c
            r0.setCurrentItem(r1, r2)
        L5c:
            r2 = r1
        L5d:
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r1 = r4.getAvAlbumModel()
            X.0QKz r0 = r4.tabData
            com.ss.android.ugc.aweme.album.model.AvAlbumTab r0 = r0.LIZIZ(r2)
            if (r0 == 0) goto L6f
            java.lang.String r0 = r0.getKey()
            if (r0 != 0) goto L70
        L6f:
            r0 = r3
        L70:
            com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt.LJJIIZI(r1, r0)
            X.0QKz r0 = r4.tabData
            com.ss.android.ugc.aweme.album.model.AvAlbumTab r0 = r0.LIZIZ(r2)
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.getKey()
            if (r0 == 0) goto L82
            r3 = r0
        L82:
            X.C0QQO.LIZJ = r3
            return
        L85:
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r4.getAvAlbumModel()
            java.lang.String r1 = r0.b2
            java.lang.String r0 = "video"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Lab
            X.0QKz r0 = r4.tabData
            com.ss.android.ugc.aweme.album.model.AvAlbumTab r1 = com.ss.android.ugc.aweme.album.model.AvAlbumTab.VIDEO
            boolean r0 = r0.LIZLLL(r1)
            if (r0 == 0) goto Lab
            X.0QKz r0 = r4.tabData
            int r1 = r0.LIZJ(r1)
            androidx.viewpager.widget.ViewPager r0 = r4.viewPager
            if (r0 == 0) goto L5c
            r0.setCurrentItem(r1, r2)
            goto L5c
        Lab:
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r4.getAvAlbumModel()
            java.lang.String r1 = r0.b2
            java.lang.String r0 = "live"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r4.getAvAlbumModel()
            boolean r0 = com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt.LJIJJ(r0)
            if (r0 == 0) goto L5d
            X.0QKz r1 = r4.tabData
            com.ss.android.ugc.aweme.album.model.AvAlbumTab r0 = com.ss.android.ugc.aweme.album.model.AvAlbumTab.LIVEPHOTO
            int r1 = r1.LIZJ(r0)
            if (r1 < 0) goto L5d
            androidx.viewpager.widget.ViewPager r0 = r4.viewPager
            if (r0 == 0) goto L5d
            r0.setCurrentItem(r1, r2)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.initCurrentItem():void");
    }

    private final void initPixelPlasticMob() {
        int size;
        PixelPlasticModel pixelPlasticModel = getAvAlbumModel().Z4;
        if (pixelPlasticModel != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - pixelPlasticModel.getContextModel().getPerformanceMob().getStartTimeToAlbum();
            if (getAvAlbumModel().a5 == null) {
                AvAlbumModel avAlbumModel = getAvAlbumModel();
                PixelPlasticModel pixelPlasticModel2 = getAvAlbumModel().Z4;
                Intrinsics.checkNotNull(pixelPlasticModel2);
                mobPixelPlasticPerformance(avAlbumModel, pixelPlasticModel2, null, false, jCurrentTimeMillis, "pixelPlasticSDKModel is null");
                return;
            }
            List<PixelRequireMaterial> list = getAvAlbumModel().b5;
            if (list != null && !list.isEmpty()) {
                ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
                if (mChooseMediaViewModel == null) {
                    return;
                }
                mChooseMediaViewModel.q.observe(this, new C526120KdT(new ALambdaS44S0100100_16(this, jCurrentTimeMillis, 1)));
                return;
            }
            AvAlbumModel avAlbumModel2 = getAvAlbumModel();
            PixelPlasticModel pixelPlasticModel3 = getAvAlbumModel().Z4;
            Intrinsics.checkNotNull(pixelPlasticModel3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pixelPlasticSDKExtra is ");
            List<PixelRequireMaterial> list2 = getAvAlbumModel().b5;
            if (list2 != null) {
                size = list2.size();
            } else {
                size = -1;
            }
            sb.append(size);
            mobPixelPlasticPerformance(avAlbumModel2, pixelPlasticModel3, null, false, jCurrentTimeMillis, StringBuilderCache.release(sb));
        }
    }

    public final boolean enableCategoryTagSearch() {
        AlbumSearchTagModel albumSearchTagModel;
        String tagJson;
        AlbumSearchTagModel albumSearchTagModel2;
        AlbumSearchTagModel albumSearchTagModel3;
        AlbumSearchTagModel albumSearchTagModel4 = null;
        if (AlbumAuthorityDataCenter.LIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            if (!enableAlbumSearch()) {
                AvAlbumModel avAlbumModel = getAvAlbumModel();
                if (avAlbumModel != null && (albumSearchTagModel3 = avAlbumModel.g5) != null) {
                    albumSearchTagModel3.setHasTagRecommend(Boolean.FALSE);
                    albumSearchTagModel3.setNoRecommendReason("no_search");
                }
                return false;
            }
            AvAlbumModel avAlbumModel2 = getAvAlbumModel();
            if (avAlbumModel2 != null) {
                albumSearchTagModel4 = avAlbumModel2.g5;
            }
            if (AlbumSearchTagModelKt.LIZ(albumSearchTagModel4)) {
                return true;
            }
            AvAlbumModel avAlbumModel3 = getAvAlbumModel();
            if (avAlbumModel3 != null && (albumSearchTagModel2 = avAlbumModel3.g5) != null) {
                albumSearchTagModel2.setHasTagRecommend(Boolean.FALSE);
                albumSearchTagModel2.setNoRecommendReason("no_sucai");
            }
            return false;
        }
        AvAlbumModel avAlbumModel4 = getAvAlbumModel();
        if (avAlbumModel4 != null && (albumSearchTagModel = avAlbumModel4.g5) != null) {
            albumSearchTagModel.setHasTagRecommend(Boolean.FALSE);
            albumSearchTagModel.setNoRecommendReason("no_authorize");
            Integer searchScene = albumSearchTagModel.getSearchScene();
            if (searchScene != null && searchScene.intValue() == 4 && (tagJson = albumSearchTagModel.getTagJson()) != null && !StringsKt__StringsKt.isBlank(tagJson) && tagJson != null) {
                String strLIZ = StyleRecommendTextManager.LIZ(13);
                String str = (String) CollectionsKt___CollectionsKt.firstOrNull(getRepository().LIZ(tagJson).keySet());
                if (str != null) {
                    albumSearchTagModel.setTagType(1);
                    albumSearchTagModel.setTagText(str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZ);
                    sb.append((char) 8220);
                    sb.append(str);
                    sb.append((char) 8221);
                    albumSearchTagModel.setSearchBarHint(StringBuilderCache.release(sb));
                }
            }
        }
        return false;
    }

    public final String getSearchBarConditionStr() {
        Map<String, C526220Kdd> map;
        int size;
        Integer searchBarScanLimit;
        MutableLiveData<C526060KdN> mutableLiveData;
        C526060KdN value;
        AlbumSearchTagModel albumSearchTagModel = getAvAlbumModel().g5;
        ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
        String tagText = null;
        if (mChooseMediaViewModel != null && (mutableLiveData = mChooseMediaViewModel.p) != null && (value = mutableLiveData.getValue()) != null) {
            map = value.LIZLLL;
        } else {
            map = null;
        }
        int iIntValue = -1;
        if (map != null) {
            if (map.keySet().contains("全部")) {
                size = map.size() - 1;
            } else {
                size = map.size();
            }
        } else {
            size = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("设置:");
        sb.append(SettingServiceImpl.LIZ().getAlbumScanPermissionEnable());
        sb.append(",分析:");
        sb.append(AlbumAuthorityDataCenter.LIZ());
        sb.append(",配置有效:");
        sb.append(AlbumSearchTagModelKt.LIZ(albumSearchTagModel));
        sb.append("\n已扫:");
        sb.append(ILAScanRepo.LJ());
        sb.append(",配置:");
        if (albumSearchTagModel != null && (searchBarScanLimit = albumSearchTagModel.getSearchBarScanLimit()) != null) {
            iIntValue = searchBarScanLimit.intValue();
        }
        sb.append(iIntValue);
        sb.append("\n\n总数:");
        sb.append(ILAScanRepo.LIZ());
        sb.append(",覆盖率:");
        sb.append(ILAScanRepo.LIZLLL());
        sb.append(", tag:");
        if (albumSearchTagModel != null) {
            tagText = albumSearchTagModel.getTagText();
        }
        sb.append(tagText);
        sb.append(", category:");
        sb.append(size);
        return StringBuilderCache.release(sb);
    }

    public final void initChooseAlbumFragment() {
        FragmentManager supportFragmentManager;
        AlbumFolderPage albumFolderPage;
        Fragment fragment;
        Object delegateLogicActivity = getDelegateLogicActivity();
        if (!(delegateLogicActivity instanceof Fragment) || (fragment = (Fragment) delegateLogicActivity) == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
            supportFragmentManager = SceneExtensionsKt.LJ(this).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(getAlbumFragmentTag());
        if (fragmentFindFragmentByTag == null) {
            this.chooseAlbumFragment = getFragmentCreator().LIZ(getAvAlbumModel());
            setAlbumChooseCallback();
            AlbumFolderPage albumFolderPage2 = this.chooseAlbumFragment;
            if (albumFolderPage2 != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("key_support_flag", getAvAlbumModel().q);
                bundle.putBoolean("extra_show_gif", getAvAlbumModel().f8567X);
                bundle.putSerializable("key_filter_by_time", getAvAlbumModel().z4);
                albumFolderPage2.setArguments(bundle);
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(getAlbumFragmentContainerId(), albumFolderPage2, getAlbumFragmentTag());
                fragmentTransactionBeginTransaction.hide(albumFolderPage2);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        } else {
            this.chooseAlbumFragment = (AlbumFolderPage) fragmentFindFragmentByTag;
            setAlbumChooseCallback();
        }
        AlbumFolderPage albumFolderPage3 = this.chooseAlbumFragment;
        if (albumFolderPage3 != null && !albumFolderPage3.isStateSaved() && (albumFolderPage = this.chooseAlbumFragment) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("key_support_flag", getAvAlbumModel().q);
            bundle2.putBoolean("extra_show_gif", getAvAlbumModel().f8567X);
            bundle2.putSerializable("key_filter_by_time", getAvAlbumModel().z4);
            albumFolderPage.setArguments(bundle2);
        }
        this.hasAlbumFolderPageInit = true;
    }

    public final void initDraftEntrance() {
        FeatureAlbum feature;
        String shootWay;
        EditReportModel editReportModel;
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        ShortVideoContext shortVideoContext = getAvAlbumModel().b;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageAlbum = featureConfig.getPageAlbum()) != null) {
            feature = pageAlbum.getFeature();
        } else {
            feature = null;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (shootWay = arguments.getString("shoot_way")) == null) {
            ShortVideoContext shortVideoContext2 = this.shortVideoContext;
            if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
        }
        if ((ABManager.getInstance().getIntValue(true, "album_support_draft_entrance_mode", 31744, 0) != 1 || !C0QQO.LIZIZ(this.chooseScene) || Intrinsics.areEqual(shootWay, "cmt_upload")) && (feature == null || !Intrinsics.areEqual(feature.getEnableDraft(), Boolean.TRUE))) {
            if (ABManager.getInstance().getIntValue(true, "album_support_draft_entrance_mode", 31744, 0) == 2 && this.chooseScene == 0) {
                if (!Intrinsics.areEqual(C0QQO.LIZIZ, "direct_shoot") && !Intrinsics.areEqual(C0QQO.LIZIZ, "direct_shoot_long_press") && !Intrinsics.areEqual(C0QQO.LIZIZ, "single_song")) {
                    return;
                }
            } else {
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GC1(CoroutineExceptionHandler.Key)), null, new AnonymousClass2(null), 2, null);
    }

    @Override // com.bytedance.scene.Scene
    public void onDestroy() {
        super.onDestroy();
        if (C0QMF.LIZ()) {
            InfiniComposer.Companion.clearFirstFrameUltraBitmap("mv_choose_photo_scene_destroy");
        }
        Tarot tarot = this.tarot;
        if (tarot != null) {
            tarot.LIZIZ();
        }
        if (((Boolean) ClearTarotFeatureCache.LIZ.getValue()).booleanValue()) {
            FeatureAnalysisManager featureAnalysisManager = FeatureAnalysisManager.LIZ;
            FeatureAnalysisManager.LIZIZ.LIZ();
        }
        C0QLI c0qli = this.flowRegistry;
        c0qli.getClass();
        InterfaceC674470QQw interfaceC674470QQwLJL = C2268221DjV.LIZ().LJL();
        Iterator it = ((ArrayList) c0qli.LIZ).iterator();
        while (it.hasNext()) {
            interfaceC674470QQwLJL.LIZJ((String) it.next());
        }
        ((ArrayList) c0qli.LIZ).clear();
        C2268221DjV.LIZ().LJLIIL().LJFF();
        if (OpenTemplateFollowEffectOptimize.LIZ()) {
            try {
                C1766520vxf.LIZ.LIZ();
                Result.m1866constructorimpl(Integer.valueOf(NLEMediaPublicJniJNI.NLEMediaUtil_releaseMediaResource()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ut.TemplateUtilKt", "releaseTemplatePreset", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoScene:OnDestroy");
    }

    private final void initViewModelAndScene() {
        ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
        if (mChooseMediaViewModel != null) {
            AvAlbumModel albumModel = getAvAlbumModel();
            Intrinsics.checkNotNullParameter(albumModel, "albumModel");
            mChooseMediaViewModel.x = albumModel;
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getSelectMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 64));
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getUnSelectMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 68));
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getUnSelectMultipleMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS489S0200000_16(mChooseMediaViewModel, this, 15));
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 70));
            if (AlbumChangeLivePhotoState.LIZ()) {
                mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$9
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((ChooseMediaState) obj).getChangeLivePhotoState();
                    }
                }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 54));
            }
            BaseJediViewModel.bl1(mChooseMediaViewModel, this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$11
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewNextBtnClickState();
                }
            }, new ALambdaS900S0100000_16(this, 55));
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$13
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewNextBtnMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 56));
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$15
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewSwapState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 57));
            BaseJediViewModel.bl1(mChooseMediaViewModel, this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$17
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewSmartBtnClickState();
                }
            }, new ALambdaS900S0100000_16(this, 58));
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$19
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewSmartBtnMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 59));
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$21
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewNoteBtnMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 60));
            BaseJediViewModel.bl1(mChooseMediaViewModel, this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$23
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewNoteBtnClickState();
                }
            }, new ALambdaS900S0100000_16(this, 61));
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$25
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getMixVideoSelectState();
                }
            }, new SubscriptionConfig(), new ALambdaS489S0200000_16(this, mChooseMediaViewModel, 14));
            mChooseMediaViewModel.q.observe(this, new C526120KdT(new ALambdaS900S0100000_16(this, 62)));
            if (C0QM5.LIZIZ(SceneExtensionsKt.LJ(this), getAvAlbumModel())) {
                ChooseMediaViewModel mChooseMediaViewModel2 = getMChooseMediaViewModel();
                if (mChooseMediaViewModel2 != null) {
                    mChooseMediaViewModel2.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$28
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((ChooseMediaState) obj).getPermissionState();
                        }
                    }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 63));
                }
            } else {
                startFirstFrameGuardian();
            }
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$30
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPermissionState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 65));
            mChooseMediaViewModel.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initViewModelAndScene$1$32
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getShowDialogState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 66));
            mChooseMediaViewModel.q.observe(this, new C526120KdT(new ALambdaS900S0100000_16(this, 67)));
        }
    }

    public final void initCustomFlowView() {
        Creation creation;
        FlowConfig flowConfig;
        FlowAlbum flowAlbum;
        FlowControl nextFlowControl;
        AlbumComposerFlow albumComposerFlow;
        String uiTag;
        FlowControl nextFlowControl2;
        ShortVideoContext shortVideoContext = this.shortVideoContext;
        FrameLayout frameLayout = null;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (flowConfig = creation.getFlowConfig()) != null && (flowAlbum = flowConfig.getFlowAlbum()) != null && (nextFlowControl = flowAlbum.getNextFlowControl()) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE) && (albumComposerFlow = getAvAlbumModel().d5) != null) {
            FlowControl nextFlowControl3 = flowAlbum.getNextFlowControl();
            if (nextFlowControl3 != null) {
                uiTag = nextFlowControl3.getUiTag();
            } else {
                uiTag = null;
            }
            IFlowControlUIAlbum flowControlUIAlbum = albumComposerFlow.getFlowControlUIAlbum(uiTag);
            if (flowControlUIAlbum != null && (this.videoImageMixedController instanceof VideoImageMixedController)) {
                flowControlUIAlbum.initData(getAvAlbumModel().q, this.mediaSelectCntEvent);
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                FlowControlUIAlbumBottom bottomView = flowControlUIAlbum.getBottomView(activityRequireActivity);
                if (bottomView != null) {
                    InterfaceC672920QKx interfaceC672920QKx = this.videoImageMixedController;
                    Intrinsics.checkNotNull(interfaceC672920QKx, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController");
                    VideoImageMixedController videoImageMixedController = (VideoImageMixedController) interfaceC672920QKx;
                    if (flowAlbum != null) {
                        nextFlowControl2 = flowAlbum.getNextFlowControl();
                    } else {
                        nextFlowControl2 = null;
                    }
                    videoImageMixedController.LJJJJL = bottomView;
                    VideoImageMixedView videoImageMixedView = videoImageMixedController.LJI;
                    if (videoImageMixedView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView = null;
                    }
                    videoImageMixedView.f8595t = true;
                    videoImageMixedView.u = bottomView.getSureTextView();
                    videoImageMixedView.v = bottomView.getHintTextView();
                    videoImageMixedView.w = bottomView.getCheckBoxOrigin();
                    if (bottomView instanceof C043X) {
                        C043X c043x = (C043X) bottomView;
                        videoImageMixedView.x = c043x.getEcCommentGoToEditTv();
                        videoImageMixedView.y = c043x.getEcCommentCanSelectCountTv();
                    }
                    if (C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
                        int iDip2Px = (int) UIUtils.dip2Px(bottomView.getContext(), 4.0f);
                        DmtTextView dmtTextView = videoImageMixedView.u;
                        Intrinsics.checkNotNull(dmtTextView);
                        dmtTextView.setPadding(iDip2Px, 0, iDip2Px, 0);
                    }
                    FrameLayout frameLayout2 = videoImageMixedView.o;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomContainerView");
                        frameLayout2 = null;
                    }
                    frameLayout2.setVisibility(0);
                    View view = videoImageMixedView.n;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                        view = null;
                    }
                    view.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    FrameLayout frameLayout3 = videoImageMixedView.o;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomContainerView");
                    } else {
                        frameLayout = frameLayout3;
                    }
                    frameLayout.addView(bottomView, layoutParams);
                    videoImageMixedController.LJJJJLI = nextFlowControl2;
                }
                flowControlUIAlbum.setLifecycleOwner(C0R66.LJIIIZ(this, SceneExtensionsKt.LJ(this)));
                Activity activityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                View topView = flowControlUIAlbum.getTopView(activityRequireActivity2);
                if (topView != null) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    ViewGroup viewGroup = this.customTopContainer;
                    if (viewGroup != null) {
                        viewGroup.addView(topView, layoutParams2);
                    }
                    ViewGroup viewGroup2 = this.customTopContainer;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                }
            }
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public void onDestroyView() {
        Context applicationContext;
        FragmentManager supportFragmentManager;
        Fragment fragment;
        super.onDestroyView();
        this.onImageCountChanged = null;
        PreviewRootScene.W = null;
        InterfaceC697670RIc interfaceC697670RIcLIZ = C756890Tfo.LIZ();
        Activity activity = getActivity();
        if (activity != null) {
            applicationContext = activity.getApplicationContext();
        } else {
            applicationContext = null;
        }
        interfaceC697670RIcLIZ.LJ(applicationContext);
        ImageThumbnailMob.LIZIZ(getAvAlbumModel());
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2RequireActivity).X(this);
            ComponentCallbacks2 componentCallbacks2RequireActivity2 = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity2, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2RequireActivity2).LJJIJIIJIL(this);
        } else if (getRecordLogicCallbackApi() instanceof C0GX3) {
            InterfaceC688550Qss recordLogicCallbackApi = getRecordLogicCallbackApi();
            if ((recordLogicCallbackApi instanceof C0GX3) && recordLogicCallbackApi != null) {
                recordLogicCallbackApi.X(this);
                recordLogicCallbackApi.LJJIJIIJIL(this);
            }
        }
        FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(this);
        if (!(fragmentActivityLJ instanceof MvChoosePhotoActivity)) {
            Object delegateLogicActivity = getDelegateLogicActivity();
            if (!(delegateLogicActivity instanceof Fragment) || (fragment = (Fragment) delegateLogicActivity) == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
                supportFragmentManager = fragmentActivityLJ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            }
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Iterator it = ((ArrayList) this.tabData.LIZ).iterator();
            while (it.hasNext()) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(getFragmentId(this.tabData.LIZJ((AvAlbumTab) it.next())));
                if (fragmentFindFragmentByTag != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                }
            }
            Fragment fragmentFindFragmentByTag2 = supportFragmentManager.findFragmentByTag(getAlbumFragmentTag());
            if (fragmentFindFragmentByTag2 != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag2);
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
            if (mChooseMediaViewModel != null) {
                mChooseMediaViewModel.resetState();
            }
            C526040KdL mAlbumFolderViewModel = getMAlbumFolderViewModel();
            if (mAlbumFolderViewModel != null) {
                mAlbumFolderViewModel.a.setValue(CollectionsKt__CollectionsKt.emptyList());
                mAlbumFolderViewModel.b.setValue(null);
            }
        }
        EventBus.getDefault().unregister(this);
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("album");
        getScrollDispatcher().LIZIZ.clear();
        C0QQO.LIZ = -1;
        C0QQO.LIZIZ = null;
        C0QQO.LIZLLL = null;
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoScene:OnDestroyView");
    }

    public final void onNoteFinish() {
        boolean z;
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getMain().getImmediate(), null, new C2430331(null), 2, null);
        ShortVideoContext shortVideoContext = this.shortVideoContext;
        if (shortVideoContext != null) {
            C0RYO.LIZJ(shortVideoContext, "album");
        }
        ArrayList<MediaModel> arrayList = this.selectMediaModel;
        boolean z2 = true;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            z = false;
        } else {
            Iterator<MediaModel> it = arrayList.iterator();
            while (it.hasNext()) {
                if (!it.next().isVideoType()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        ArrayList<MediaModel> arrayList2 = this.selectMediaModel;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            z2 = false;
        } else {
            Iterator<MediaModel> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (it2.next().isVideoType()) {
                    break;
                }
            }
            z2 = false;
        }
        int iLIZIZ = AvAlbumUtilsKt.LIZIZ(this.chooseScene, this.selectMediaModel, null);
        if (!this.mediaProcessImpl.LIZIZ()) {
            setMediaProcessImpl(getAlbumComponentFactory().LIZJ(SceneExtensionsKt.LJ(this), AlsDSLKt.LIZLLL(this).LJFF(), this.chooseScene, iLIZIZ, getAvAlbumModel().x1, getAvAlbumModel().y1, new C2430342(this), null, getMChooseMediaViewModel()));
        }
        C0QLQ c0qlq = this.mediaProcessImpl;
        if (c0qlq instanceof InfiniChosenResultImpl) {
            Intrinsics.checkNotNull(c0qlq, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl");
            ((InfiniChosenResultImpl) c0qlq).h = this.tarot;
            C0QLQ c0qlq2 = this.mediaProcessImpl;
            Intrinsics.checkNotNull(c0qlq2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl");
            ((InfiniChosenResultImpl) c0qlq2).i = this.tarotV2;
        } else if (c0qlq instanceof C0QLM) {
            Intrinsics.checkNotNull(c0qlq, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.api.impl.ITarotMediaChosenResultProcess");
            ((C0QLM) c0qlq).LIZLLL(this.tarot);
            C0QLQ c0qlq3 = this.mediaProcessImpl;
            Intrinsics.checkNotNull(c0qlq3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.api.impl.ITarotMediaChosenResultProcess");
            ((C0QLM) c0qlq3).LIZJ(this.tarotV2);
        }
        Intent intentEditIntent = editIntent(iLIZIZ, z2, z);
        C1868270ybm.LIZJ.LJIIJJI("MvChoosePhotoScene", O.C("onChosenResult: ", CollectionsKt___CollectionsKt.joinToString$default(this.selectMediaModel, null, null, null, 0, null, AFLambdaS358S0000000_6.get$arr$(262), 31, null)));
        this.mediaProcessImpl.LIZ(intentEditIntent);
        resetChooseScene();
        SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0QLO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MediaModelObjectPool.a.LIZ();
            }
        }, 1000L);
        AvAlbumMobUtilsKt.LJJIFFI(getAvAlbumModel(), this.firstSelectTime, this.enterPageTime);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initAlbumNewStyleData() {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.initAlbumNewStyleData():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initData() {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.initData():void");
    }

    @Override // com.bytedance.scene.Scene
    public void onResume() {
        PermissionState permissionState;
        AICreationModel aICreationModel;
        AICreationModel aICreationModel2;
        NoteAlbumModel noteAlbumModel;
        InspireEffectAlbumModel inspireEffectAlbumModel;
        PixelPlasticModel pixelPlasticModel;
        String shootWay;
        EditReportModel editReportModel;
        Activity activity;
        Intent intent;
        String str;
        String str2;
        View view;
        ChooseMediaViewModel mChooseMediaViewModel;
        ChooseMediaState chooseMediaStateYk1;
        super.onResume();
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        IPerfStepMonitor.DefaultImpls.step$default(perfStepMonitor, "creative_tools_pref_path_album_first_frame", "scene_on_resume", null, 4, null);
        AVPerformance.a.step(new AlbumPerfMonitor(getAvAlbumModel()), "MvChoosePhotoScene#onResumeStart");
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        C1G59.LJIILIIL(c418110GKw, "MvChoosePhotoScene#onResumeStart");
        this.isPaused = false;
        Bundle arguments = getArguments();
        if (arguments != null) {
            getUiResponseEventMobHelper().LIZ(System.currentTimeMillis() - arguments.getLong("click_album_icon_time", 0L), "click_album", true);
        }
        if (!CreativePermissionManager.LJIIJJI(2, getActivity())) {
            ChooseMediaViewModel mChooseMediaViewModel2 = getMChooseMediaViewModel();
            if (mChooseMediaViewModel2 != null) {
                mChooseMediaViewModel2.Al1(PermissionState.Denied.INSTANCE);
                return;
            }
            return;
        }
        if (CreativePermissionManager.LJIJ(requireActivity()) && ((Boolean) AlbumStrengthenPermissionGuidance.LIZ.getValue()).booleanValue()) {
            View view2 = this.topPermissionTipsView;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            AvAlbumMobUtilsKt.LJJIIJ(getAvAlbumModel());
        } else {
            View view3 = this.topPermissionTipsView;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        CreativePermissionManager.LJJIIJ();
        if (getActivity() == null) {
            return;
        }
        ChooseMediaViewModel mChooseMediaViewModel3 = getMChooseMediaViewModel();
        String str3 = null;
        if (mChooseMediaViewModel3 != null && (chooseMediaStateYk1 = mChooseMediaViewModel3.Yk1(this)) != null) {
            permissionState = chooseMediaStateYk1.getPermissionState();
        } else {
            permissionState = null;
        }
        if (permissionState == PermissionState.Denied.INSTANCE && (mChooseMediaViewModel = getMChooseMediaViewModel()) != null) {
            mChooseMediaViewModel.Al1(PermissionState.Granted.INSTANCE);
        }
        AICreationModel aICreationModel3 = getAvAlbumModel().R4;
        if (((aICreationModel3 != null && Intrinsics.areEqual(aICreationModel3.getAiCreationEnterFrom(), "aicreation_record_enter_from_tab")) || (((aICreationModel = getAvAlbumModel().R4) != null && Intrinsics.areEqual(aICreationModel.getAiCreationEnterFrom(), "aicreation_record_enter_from_create")) || (AIEffectBackToInspireTabBugfix.getEnable() && (((aICreationModel2 = getAvAlbumModel().R4) != null && C423070Gbe.LIZ(aICreationModel2)) || (((noteAlbumModel = getAvAlbumModel().W4) != null && C424740GeL.LIZ(noteAlbumModel)) || (((inspireEffectAlbumModel = getInspireEffectAlbumModel()) != null && C424670GeE.LIZ(inspireEffectAlbumModel)) || ((pixelPlasticModel = getAvAlbumModel().Z4) != null && C424680GeF.LIZ(pixelPlasticModel)))))))) && getAvAlbumModel().Y4 && (view = this.rootView) != null) {
            view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        if (this.isFirstResume) {
            this.isFirstResume = false;
        } else {
            FirstFrameState value = getChooseMediaViewModel().q.getValue();
            if (value != null && value.getHasFirstFrameLoaded()) {
                cacheDuetCoverForFakeFrame();
            }
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (shootWay = arguments2.getString("shoot_way")) == null) {
            ShortVideoContext shortVideoContext = this.shortVideoContext;
            if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
        }
        int i = this.chooseScene;
        ShortVideoContext shortVideoContext2 = this.shortVideoContext;
        C0QQO.LIZ = i;
        C0QQO.LIZIZ = shootWay;
        C0QQO.LIZLLL = shortVideoContext2;
        if (((shortVideoContext2 != null && C701330RWe.LJI(shortVideoContext2) != null) || ((activity = getActivity()) != null && (intent = activity.getIntent()) != null && intent.getParcelableExtra("extra_ai_creation_model") != null)) && AICreationFixEditSaveDraftRechooseNew.LIZ()) {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            ShortVideoContext shortVideoContext3 = this.shortVideoContext;
            if (shortVideoContext3 != null) {
                str = shortVideoContext3.F;
            } else {
                str = null;
            }
            if (draftServiceOld.LJIIZILJ(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aigc_creation_id before ");
                ShortVideoContext shortVideoContext4 = this.shortVideoContext;
                if (shortVideoContext4 != null) {
                    str3 = shortVideoContext4.F;
                }
                sb.append(str3);
                C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ShortVideoContext shortVideoContext5 = this.shortVideoContext;
                if (shortVideoContext5 != null) {
                    shortVideoContext5.LJJJJZI(string);
                }
                Bundle arguments3 = getArguments();
                if (arguments3 != null) {
                    arguments3.putString("creation_id", string);
                }
                AvAlbumModel avAlbumModel = getAvAlbumModel();
                ShortVideoContext shortVideoContext6 = this.shortVideoContext;
                if (shortVideoContext6 == null || (str2 = shortVideoContext6.F) == null) {
                    str2 = string;
                }
                avAlbumModel.i = str2;
                if (EnableTarotV2.LIZ()) {
                    String str4 = getAvAlbumModel().i;
                    Intrinsics.checkNotNull(str4);
                    Context contextRequireSceneContext = requireSceneContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                    C0REM c0rem = new C0REM();
                    c0rem.LIZJ(getAvAlbumModel().f8569m);
                    c0rem.LIZLLL(getAvAlbumModel().n);
                    this.tarotV2 = C0QZ8.LIZIZ(str4, contextRequireSceneContext, c0rem, Integer.valueOf(this.chooseScene), getAvAlbumModel().b4, Boolean.valueOf(AlbumExtensionKt.LJII(getAvAlbumModel())));
                } else {
                    String str5 = getAvAlbumModel().i;
                    Intrinsics.checkNotNull(str5);
                    Context contextRequireSceneContext2 = requireSceneContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
                    this.tarot = C676230QXq.LIZIZ(str5, contextRequireSceneContext2, Integer.valueOf(this.chooseScene), getAvAlbumModel().b4, Boolean.valueOf(AlbumExtensionKt.LJII(getAvAlbumModel())));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aigc_creation_id after ");
                sb2.append(string);
                C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb2));
            }
        }
        IPerfStepMonitor.DefaultImpls.step$default(perfStepMonitor, "creative_tools_pref_path_album_first_frame", "scene_on_resume_end", null, 4, null);
        C677990Qbq.LJI(this.shortVideoContext, "album_panel_show");
    }

    private final void initView() throws Resources.NotFoundException {
        boolean z;
        int i;
        View viewInflate;
        final FragmentManager supportFragmentManager;
        ChooseAllFragment chooseAllFragment;
        Scene scene;
        ChoosePhotoFragment choosePhotoFragmentLIZIZ;
        ChooseVideoFragment chooseVideoFragment;
        Scene scene2;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        ChooseMediaViewModel mChooseMediaViewModel;
        MediaTypeNavigator mediaTypeNavigator;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ChooseRecommendFragment chooseRecommendFragment;
        Scene scene3;
        ChooseLivePhotoFragment chooseLivePhotoFragment;
        Scene scene4;
        Fragment fragment;
        int i4;
        Creation creation;
        AlbumComposer album;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageView imageView;
        int i5;
        this.rootView = findViewById(R.id.root_view);
        this.titleTextView = (TextView) findViewById(R.id.tv_title);
        this.subTitleTextView = (TextView) findViewById(R.id.yb6);
        TextView textView = (TextView) findViewById(R.id._2p0_res_0x7f0aba90);
        if (textView != null) {
            textView.setImportantForAccessibility(1);
        } else {
            textView = null;
        }
        this.multiSelectCheckBox = textView;
        this.multiSelectContainer = (FrameLayout) findViewById(R.id.rot);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.a8u);
        this.bottomViewContainer = linearLayout;
        if (linearLayout != null) {
            linearLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0Rkd
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                }
            });
            linearLayout.setClipToOutline(true);
            linearLayout.setElevation(UIUtils.dip2Px(linearLayout.getContext(), 16.0f));
        }
        this.contentContainer = (LinearLayout) findViewById(R.id.content_container);
        this.chooseTabImg = (ImageView) findViewById(R.id.nnm);
        this.draftEntranceContainer = (FrameLayout) findViewById(R.id.ghu);
        final List<String> listLIZ = C0QM5.LIZ(requireActivity(), getAvAlbumModel());
        if (getAvAlbumModel().P2 && (!((ArrayList) listLIZ).isEmpty())) {
            z = true;
            ViewStub viewStub = (ViewStub) findViewById(R.id.y_4_res_0x7f0aa51b);
            if (viewStub != null) {
                viewStub.inflate();
            }
        } else {
            z = false;
        }
        initTopCollapsingBar(z);
        this.permissionTipsLayout = findViewById(R.id.pn7);
        this.permissionTipsSetting = findViewById(R.id._2v2_res_0x7f0abb83);
        View view = this.permissionTipsLayout;
        if (view != null) {
            if (z) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            view.setVisibility(i5);
        }
        if (((ArrayList) this.tabData.LIZ).size() == 1 && this.tabData.LIZLLL(AvAlbumTab.VIDEO)) {
            i = R.string.__res_0x7f1105b2;
        } else {
            i = R.string.__res_0x7f110594;
        }
        TextView textView2 = this.titleTextView;
        if (textView2 != null) {
            String string = getAvAlbumModel().w4;
            if (string == null) {
                string = getResources().getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView2.setText(string);
        }
        String str = getAvAlbumModel().x4;
        if (str != null) {
            TextView textView3 = this.subTitleTextView;
            if (textView3 != null) {
                textView3.setText(str);
            }
            C759160TjT.LJ(this.subTitleTextView);
        }
        if (!getAvAlbumModel().B4 && (imageView = this.chooseTabImg) != null) {
            C759160TjT.LIZ(imageView);
        }
        View view2 = this.permissionTipsLayout;
        if (view2 != null) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            view2.setElevation(com.ss.android.ugc.tools.utils.UIUtils.dip2Px(activityRequireActivity, 16.0f));
        }
        View view3 = this.permissionTipsSetting;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.initView.4
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view4) {
                    String string2;
                    FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(MvChoosePhotoScene.this);
                    String[] strArr = (String[]) listLIZ.toArray(new String[0]);
                    final MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                    CreativePermissionManager.LJJI(fragmentActivityLJ, strArr, 2, new PermissionResultListener() { // from class: X.0QLv
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z7, List<String> grantedList, List<String> deniedList) {
                            Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            if (grantedList.isEmpty() && deniedList.isEmpty()) {
                                return;
                            }
                            if (grantedList.isEmpty()) {
                                if (mvChoosePhotoScene.getActivity() == null) {
                                    return;
                                }
                                Activity activity = mvChoosePhotoScene.getActivity();
                                Intrinsics.checkNotNull(activity);
                                DefaultAlbumFlavorService.LJ().LIZ();
                                String string3 = activity.getString(R.string.__res_0x7f11050d);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                Activity activity2 = mvChoosePhotoScene.getActivity();
                                Intrinsics.checkNotNull(activity2);
                                PermissionUtils.LJ(activity2, string3, new DialogInterface.OnCancelListener() { // from class: X.0QLw
                                    @Override // android.content.DialogInterface.OnCancelListener
                                    public final void onCancel(DialogInterface dialogInterface) {
                                    }
                                }, new DialogInterface.OnClickListener() { // from class: X.0QLx
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i6) {
                                    }
                                }, new ACListenerS538S0100000_9(mvChoosePhotoScene, 0));
                                return;
                            }
                            AIGCPortraitTopBannerView aIGCPortraitTopBannerView = mvChoosePhotoScene.aigcPortraitTopBannerView;
                            if (aIGCPortraitTopBannerView != null) {
                                aIGCPortraitTopBannerView.setVisibility(8);
                            }
                            View view5 = mvChoosePhotoScene.permissionTipsLayout;
                            if (view5 != null) {
                                view5.setVisibility(8);
                            }
                            AlbumFolderPage chooseAlbumFragmentLazy = mvChoosePhotoScene.getChooseAlbumFragmentLazy();
                            if (chooseAlbumFragmentLazy != null) {
                                chooseAlbumFragmentLazy.AV();
                            }
                        }
                    });
                    if (MvChoosePhotoScene.this.isXiguaLongVideoMode()) {
                        MvChoosePhotoScene mvChoosePhotoScene2 = MvChoosePhotoScene.this;
                        try {
                            Bundle arguments = mvChoosePhotoScene2.getArguments();
                            if (arguments == null || (string2 = arguments.getString("tab_name")) == null) {
                                string2 = "";
                            }
                            CreativeMonitorExperiment.LJI("micro_app_click_album_authorize", mvChoosePhotoScene2.getAvAlbumModel().P3, new ALambdaS141S1100000_16(string2, mvChoosePhotoScene2, 0));
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.MvChoosePhotoScene$initView$4", "docl", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            });
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            this.fontscale = C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale();
            View view4 = this.permissionTipsLayout;
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._2v3_res_0x7f0abb84);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true);
            }
            View view5 = this.permissionTipsLayout;
            if (view5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._2v1_res_0x7f0abb82);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, true);
            }
            View view6 = this.permissionTipsSetting;
            if (view6 != null) {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(view6, true);
            }
            TextView textView4 = this.multiSelectCheckBox;
            if (textView4 != null && this.fontscale > 1.15f) {
                ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
                ViewZoomUtils.LJ(textView4, 1.15f);
            }
        }
        View viewFindViewById = findViewById(R.id.zub);
        if (viewFindViewById != null) {
            ShortVideoContext shortVideoContext = this.shortVideoContext;
            if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (album = creation.getAlbum()) != null && Intrinsics.areEqual(album.isFullScreenShow(), Boolean.TRUE)) {
                if (getDarkStyle()) {
                    viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"));
                } else {
                    viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new View.OnClickListener() { // from class: X.04fd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    ViewEventTracker.onViewClick(view7);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view7);
                    } else {
                        OperateMonitor.onClick(view7, ViewOnClickListenerC1197804fd.class.getName());
                        LIZ(this, view7);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1197804fd viewOnClickListenerC1197804fd, View view7) {
                    String simpleName;
                    viewOnClickListenerC1197804fd.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1197804fd.toString());
                            sb.append(',');
                            if (view7 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view7.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.MvChoosePhotoScene$initView$9$1", "com_ss_android_ugc_aweme_album_MvChoosePhotoScene$initView$9$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            viewFindViewById.setImportantForAccessibility(1);
        }
        View viewFindViewById2 = findViewById(R.id.bj1);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setImportantForAccessibility(1);
            C1373670lk2.LIZLLL(viewFindViewById2, new ALambdaS847S0100000_16(this, 103));
        }
        View viewFindViewById3 = findViewById(R.id.back_btn);
        if (viewFindViewById3 != null) {
            C1473905j4.LIZIZ(viewFindViewById3);
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(viewFindViewById3, true);
            }
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(getAlbumFragmentContainerId());
        if (viewGroup != null) {
            viewGroup.setLayoutTransition(new LayoutTransition());
        }
        ViewStub viewStub2 = (ViewStub) findViewById(R.id.y_h_res_0x7f0aa4da);
        this.topPermissionTipsStub = viewStub2;
        if (viewStub2 != null) {
            viewInflate = viewStub2.inflate();
        } else {
            viewInflate = null;
        }
        this.topPermissionTipsView = viewInflate;
        if (viewInflate != null) {
            viewInflate.setVisibility(8);
        }
        View viewFindViewById4 = findViewById(R.id.aip);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS46S0100000_9(this, 1));
        }
        ViewPager viewPager = (ViewPager) findViewById(getViewPagerId());
        this.viewPager = viewPager;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(2);
        }
        MediaTypeNavigator mediaTypeNavigator2 = (MediaTypeNavigator) findViewById(R.id.qo0);
        this.mediaTypeNavigator = mediaTypeNavigator2;
        C05U6.LIZ(mediaTypeNavigator2);
        MediaTypeNavigator mediaTypeNavigator3 = this.mediaTypeNavigator;
        if (mediaTypeNavigator3 != null) {
            if (((ArrayList) this.tabData.LIZ).size() == 1) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            mediaTypeNavigator3.setVisibility(i4);
        }
        Object delegateLogicActivity = getDelegateLogicActivity();
        if (!(delegateLogicActivity instanceof Fragment) || (fragment = (Fragment) delegateLogicActivity) == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
            supportFragmentManager = SceneExtensionsKt.LJ(this).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(getFragmentId(this.tabData.LIZJ(AvAlbumTab.ALL)));
        if (!(fragmentFindFragmentByTag instanceof ChooseAllFragment) || (chooseAllFragment = (ChooseAllFragment) fragmentFindFragmentByTag) == null) {
            C673090QLo fragmentCreator = getFragmentCreator();
            fragmentCreator.getClass();
            chooseAllFragment = new ChooseAllFragment();
            LifecycleOwner lifecycleOwner = fragmentCreator.LIZ;
            if (lifecycleOwner instanceof Scene) {
                scene = (Scene) lifecycleOwner;
            } else {
                scene = null;
            }
            chooseAllFragment.u = scene;
        }
        this.chooseAllFragment = chooseAllFragment;
        Fragment fragmentFindFragmentByTag2 = supportFragmentManager.findFragmentByTag(getFragmentId(this.tabData.LIZJ(AvAlbumTab.PHOTO)));
        if (!(fragmentFindFragmentByTag2 instanceof ChoosePhotoFragment) || (choosePhotoFragmentLIZIZ = (ChoosePhotoFragment) fragmentFindFragmentByTag2) == null) {
            choosePhotoFragmentLIZIZ = getFragmentCreator().LIZIZ();
        }
        this.choosePhotoFragment = choosePhotoFragmentLIZIZ;
        Fragment fragmentFindFragmentByTag3 = supportFragmentManager.findFragmentByTag(getFragmentId(this.tabData.LIZJ(AvAlbumTab.VIDEO)));
        if (!(fragmentFindFragmentByTag3 instanceof ChooseVideoFragment) || (chooseVideoFragment = (ChooseVideoFragment) fragmentFindFragmentByTag3) == null) {
            C673090QLo fragmentCreator2 = getFragmentCreator();
            fragmentCreator2.getClass();
            chooseVideoFragment = new ChooseVideoFragment();
            LifecycleOwner lifecycleOwner2 = fragmentCreator2.LIZ;
            if (lifecycleOwner2 instanceof Scene) {
                scene2 = (Scene) lifecycleOwner2;
            } else {
                scene2 = null;
            }
            chooseVideoFragment.u = scene2;
        }
        this.chooseVideoFragment = chooseVideoFragment;
        if (AlbumExtensionKt.LJIJJ(getAvAlbumModel())) {
            Fragment fragmentFindFragmentByTag4 = supportFragmentManager.findFragmentByTag(getFragmentId(this.tabData.LIZJ(AvAlbumTab.LIVEPHOTO)));
            if (!(fragmentFindFragmentByTag4 instanceof ChooseLivePhotoFragment) || (chooseLivePhotoFragment = (ChooseLivePhotoFragment) fragmentFindFragmentByTag4) == null) {
                C673090QLo fragmentCreator3 = getFragmentCreator();
                fragmentCreator3.getClass();
                chooseLivePhotoFragment = new ChooseLivePhotoFragment();
                LifecycleOwner lifecycleOwner3 = fragmentCreator3.LIZ;
                if (lifecycleOwner3 instanceof Scene) {
                    scene4 = (Scene) lifecycleOwner3;
                } else {
                    scene4 = null;
                }
                chooseLivePhotoFragment.u = scene4;
            }
            this.chooseLivePhotoFragment = chooseLivePhotoFragment;
        }
        if (AlbumExtensionKt.LJIJJLI(getAvAlbumModel())) {
            Fragment fragmentFindFragmentByTag5 = supportFragmentManager.findFragmentByTag(getFragmentId(this.tabData.LIZJ(AvAlbumTab.RECOMMEND)));
            if (!(fragmentFindFragmentByTag5 instanceof ChooseRecommendFragment) || (chooseRecommendFragment = (ChooseRecommendFragment) fragmentFindFragmentByTag5) == null) {
                C673090QLo fragmentCreator4 = getFragmentCreator();
                fragmentCreator4.getClass();
                chooseRecommendFragment = new ChooseRecommendFragment();
                LifecycleOwner lifecycleOwner4 = fragmentCreator4.LIZ;
                if (lifecycleOwner4 instanceof Scene) {
                    scene3 = (Scene) lifecycleOwner4;
                } else {
                    scene3 = null;
                }
                chooseRecommendFragment.u = scene3;
            }
            this.chooseRecommendFragment = chooseRecommendFragment;
        }
        ChoosePhotoFragment choosePhotoFragment = this.choosePhotoFragment;
        if (choosePhotoFragment != null) {
            choosePhotoFragment.PV(getAvAlbumModel());
            if (!getAvAlbumModel().v && !this.configEnableMulti) {
                z6 = false;
            } else {
                z6 = true;
            }
            choosePhotoFragment.vV(z6);
            choosePhotoFragment.x = getScrollDispatcher();
            choosePhotoFragment.OV(new Runnable() { // from class: X.0QL8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.addAccessPhoto(AvAlbumTab.PHOTO);
                }
            });
        }
        ChooseVideoFragment chooseVideoFragment2 = this.chooseVideoFragment;
        if (chooseVideoFragment2 != null) {
            chooseVideoFragment2.PV(getAvAlbumModel());
            if (!getAvAlbumModel().u && !this.configEnableMulti) {
                z5 = false;
            } else {
                z5 = true;
            }
            chooseVideoFragment2.vV(z5);
            chooseVideoFragment2.x = getScrollDispatcher();
            chooseVideoFragment2.OV(new Runnable() { // from class: X.0QL9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.addAccessPhoto(AvAlbumTab.VIDEO);
                }
            });
        }
        ChooseAllFragment chooseAllFragment2 = this.chooseAllFragment;
        if (chooseAllFragment2 != null) {
            chooseAllFragment2.PV(getAvAlbumModel());
            if (!getAvAlbumModel().r && !this.configEnableMulti) {
                z4 = false;
            } else {
                z4 = true;
            }
            chooseAllFragment2.vV(z4);
            chooseAllFragment2.x = getScrollDispatcher();
            chooseAllFragment2.OV(new Runnable() { // from class: X.0QLA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.addAccessPhoto(AvAlbumTab.ALL);
                }
            });
        }
        ChooseLivePhotoFragment chooseLivePhotoFragment2 = this.chooseLivePhotoFragment;
        if (chooseLivePhotoFragment2 != null) {
            chooseLivePhotoFragment2.PV(getAvAlbumModel());
            chooseLivePhotoFragment2.x = getScrollDispatcher();
            if (!getAvAlbumModel().v && !this.configEnableMulti) {
                z3 = false;
            } else {
                z3 = true;
            }
            chooseLivePhotoFragment2.vV(z3);
            chooseLivePhotoFragment2.OV(new Runnable() { // from class: X.0QLB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.addAccessPhoto(AvAlbumTab.LIVEPHOTO);
                }
            });
        }
        ChooseRecommendFragment chooseRecommendFragment2 = this.chooseRecommendFragment;
        if (chooseRecommendFragment2 != null) {
            chooseRecommendFragment2.PV(getAvAlbumModel());
            if (!getAvAlbumModel().v && !getAvAlbumModel().u && !getAvAlbumModel().r && !this.configEnableMulti) {
                z2 = false;
            } else {
                z2 = true;
            }
            chooseRecommendFragment2.vV(z2);
            chooseRecommendFragment2.x = getScrollDispatcher();
            chooseRecommendFragment2.OV(new Runnable() { // from class: X.0QLC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.addAccessPhoto(AvAlbumTab.RECOMMEND);
                }
            });
        }
        final View viewFindViewById5 = findViewById(R.id.da1);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.initView.18
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    ViewEventTracker.onViewClick(view7);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view7);
                    } else {
                        OperateMonitor.onClick(view7, AnonymousClass18.class.getName());
                        LIZ(this, view7);
                    }
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initView$18$1", f = "MvChoosePhotoScene.kt", i = {}, l = {1848}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initView$18$1, reason: invalid class name */
                /* loaded from: classes45.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ MvChoosePhotoScene this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(MvChoosePhotoScene mvChoosePhotoScene, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = mvChoosePhotoScene;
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
                        MutableSharedFlow<Unit> mutableSharedFlow;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            ChooseMediaViewModel mChooseMediaViewModel = this.this$0.getMChooseMediaViewModel();
                            if (mChooseMediaViewModel != null && (mutableSharedFlow = mChooseMediaViewModel.h) != null) {
                                Unit unit = Unit.INSTANCE;
                                this.label = 1;
                                if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                public static void LIZ(AnonymousClass18 anonymousClass18, View view7) {
                    AVMediaChooseBaseFragment aVMediaChooseBaseFragmentCurrentFragment;
                    String string2;
                    String simpleName = null;
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(MvChoosePhotoScene.this), null, null, new AnonymousClass1(MvChoosePhotoScene.this, null), 3, null);
                    AlbumFolderPage chooseAlbumFragmentLazy = MvChoosePhotoScene.this.getChooseAlbumFragmentLazy();
                    if (chooseAlbumFragmentLazy != null) {
                        FragmentManager fragmentManager = supportFragmentManager;
                        MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                        View view8 = viewFindViewById5;
                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction.show(chooseAlbumFragmentLazy);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                        boolean z7 = !chooseAlbumFragmentLazy.h;
                        mvChoosePhotoScene.animAlbumTabImg(z7);
                        if (Build.VERSION.SDK_INT >= 26) {
                            mvChoosePhotoScene.changeAlbumSceneAccessibility(!chooseAlbumFragmentLazy.h);
                        }
                        if (z7) {
                            string2 = mvChoosePhotoScene.getString(R.string.__res_0x7f112c78);
                        } else {
                            string2 = mvChoosePhotoScene.getString(R.string.__res_0x7f11314d);
                        }
                        Intrinsics.checkNotNull(string2);
                        C1473905j4.LIZ(view8, string2);
                    }
                    MvChoosePhotoScene mvChoosePhotoScene2 = MvChoosePhotoScene.this;
                    ViewPager viewPager2 = mvChoosePhotoScene2.viewPager;
                    if (viewPager2 != null && (aVMediaChooseBaseFragmentCurrentFragment = mvChoosePhotoScene2.currentFragment(viewPager2.getCurrentItem())) != null) {
                        aVMediaChooseBaseFragmentCurrentFragment.UV();
                    }
                    AlbumEventApiComponent albumEventApi = MvChoosePhotoScene.this.getAlbumEventApi();
                    if (albumEventApi != null) {
                        albumEventApi.s0();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass18.toString());
                            sb.append(',');
                            if (view7 != null) {
                                simpleName = view7.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.MvChoosePhotoScene$initView$18", "com_ss_android_ugc_aweme_album_MvChoosePhotoScene$initView$18_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        initChooseListener();
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            viewPager2.setAdapter(new FragmentPagerAdapter(this, supportFragmentManager) { // from class: X.0QN3
                public final FragmentManager a;
                public final /* synthetic */ MvChoosePhotoScene b;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return ((ArrayList) this.b.tabData.LIZ).size();
                }

                @Override // androidx.fragment.app.FragmentPagerAdapter
                public final Fragment getItem(int i6) {
                    return this.b.currentFragment(i6);
                }

                @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
                public final void finishUpdate(ViewGroup container) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    if (this.b.hasFinishPage) {
                        return;
                    }
                    super.finishUpdate(container);
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final CharSequence getPageTitle(int i6) {
                    String recommendTitle;
                    if (this.b.getActivity() == null) {
                        return null;
                    }
                    if (this.b.tabData.LIZIZ(i6) == AvAlbumTab.RECOMMEND) {
                        AlbumRecommendModel albumRecommendModel = this.b.getAvAlbumModel().f5;
                        if (albumRecommendModel != null) {
                            recommendTitle = albumRecommendModel.getRecommendTitle();
                        } else {
                            recommendTitle = null;
                        }
                        if (!TextUtils.isEmpty(recommendTitle)) {
                            AlbumRecommendModel albumRecommendModel2 = this.b.getAvAlbumModel().f5;
                            if (albumRecommendModel2 == null) {
                                return null;
                            }
                            return albumRecommendModel2.getRecommendTitle();
                        }
                    }
                    AvAlbumTab avAlbumTabLIZIZ = this.b.tabData.LIZIZ(i6);
                    if (avAlbumTabLIZIZ == null) {
                        return null;
                    }
                    return this.b.getString(avAlbumTabLIZIZ.getTabResId());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(supportFragmentManager);
                    Intrinsics.checkNotNullParameter(supportFragmentManager, "fm");
                    this.b = this;
                    this.a = supportFragmentManager;
                }

                @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup container, int i6) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    if (!AlbumExtensionKt.LJIJJ(this.b.getAvAlbumModel()) && !AlbumExtensionKt.LJIJJLI(this.b.getAvAlbumModel())) {
                        Object objInstantiateItem = super.instantiateItem(container, i6);
                        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
                        return objInstantiateItem;
                    }
                    Object objInstantiateItem2 = super.instantiateItem(container, i6);
                    Intrinsics.checkNotNull(objInstantiateItem2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                    Fragment fragment2 = (Fragment) objInstantiateItem2;
                    FragmentTransaction fragmentTransactionBeginTransaction = this.a.beginTransaction();
                    fragmentTransactionBeginTransaction.show(fragment2);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    return fragment2;
                }

                @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup container, int i6, Object object) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(object, "object");
                    if (!AlbumExtensionKt.LJIJJ(this.b.getAvAlbumModel()) && !AlbumExtensionKt.LJIJJLI(this.b.getAvAlbumModel())) {
                        super.destroyItem(container, i6, object);
                        return;
                    }
                    Fragment item = getItem(i6);
                    FragmentTransaction fragmentTransactionBeginTransaction = this.a.beginTransaction();
                    fragmentTransactionBeginTransaction.hide(item);
                    fragmentTransactionBeginTransaction.commit();
                }
            });
        }
        ViewPager viewPager3 = this.viewPager;
        if (viewPager3 != null) {
            viewPager3.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.initView.19
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i6) {
                    int i7;
                    ChooseRecommendFragment chooseRecommendFragment3;
                    ChooseMediaViewModel mChooseMediaViewModel2;
                    MutableLiveData<FirstFrameState> mutableLiveData;
                    FirstFrameState value;
                    ChooseLivePhotoFragment chooseLivePhotoFragment3;
                    ChooseMediaViewModel mChooseMediaViewModel3;
                    MutableLiveData<FirstFrameState> mutableLiveData2;
                    FirstFrameState value2;
                    InterfaceC672920QKx interfaceC672920QKx;
                    String key;
                    String key2;
                    AvAlbumTab avAlbumTabLIZIZ = MvChoosePhotoScene.this.tabData.LIZIZ(i6);
                    if (avAlbumTabLIZIZ == null) {
                        i7 = -1;
                    } else {
                        i7 = C673030QLi.LIZ[avAlbumTabLIZIZ.ordinal()];
                    }
                    String key3 = null;
                    if (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4) {
                        if (!C0QM5.LIZIZ(SceneExtensionsKt.LJ(MvChoosePhotoScene.this), MvChoosePhotoScene.this.getAvAlbumModel()) && !MvChoosePhotoScene.this.shouldMixControllerHideWhenEnter() && (interfaceC672920QKx = MvChoosePhotoScene.this.videoImageMixedController) != null) {
                            interfaceC672920QKx.setVisibility(0);
                        }
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(MvChoosePhotoScene.this), null, null, new MvChoosePhotoScene$initView$19$onPageSelected$1(MvChoosePhotoScene.this, avAlbumTabLIZIZ, null), 3, null);
                        if (avAlbumTabLIZIZ == AvAlbumTab.PHOTO && MvChoosePhotoScene.this.getChooseLivePhotoFragment() != null && (((chooseLivePhotoFragment3 = MvChoosePhotoScene.this.getChooseLivePhotoFragment()) == null || !chooseLivePhotoFragment3.q) && (mChooseMediaViewModel3 = MvChoosePhotoScene.this.getMChooseMediaViewModel()) != null && (mutableLiveData2 = mChooseMediaViewModel3.q) != null && (value2 = mutableLiveData2.getValue()) != null && value2.getHasFirstFrameLoaded())) {
                            final MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                            SceneExtensionsKt.LIZJ(mvChoosePhotoScene, new Runnable() { // from class: X.0QLD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ChooseLivePhotoFragment chooseLivePhotoFragment4 = mvChoosePhotoScene.getChooseLivePhotoFragment();
                                    if (chooseLivePhotoFragment4 != null) {
                                        chooseLivePhotoFragment4.WV();
                                    }
                                }
                            });
                        }
                        if (avAlbumTabLIZIZ == AvAlbumTab.RECOMMEND && MvChoosePhotoScene.this.getChooseRecommendFragment() != null && (((chooseRecommendFragment3 = MvChoosePhotoScene.this.getChooseRecommendFragment()) == null || !chooseRecommendFragment3.q) && (mChooseMediaViewModel2 = MvChoosePhotoScene.this.getMChooseMediaViewModel()) != null && (mutableLiveData = mChooseMediaViewModel2.q) != null && (value = mutableLiveData.getValue()) != null && value.getHasFirstFrameLoaded())) {
                            final MvChoosePhotoScene mvChoosePhotoScene2 = MvChoosePhotoScene.this;
                            SceneExtensionsKt.LIZJ(mvChoosePhotoScene2, new Runnable() { // from class: X.0QLF
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ChooseRecommendFragment chooseRecommendFragment4 = mvChoosePhotoScene2.getChooseRecommendFragment();
                                    if (chooseRecommendFragment4 != null) {
                                        chooseRecommendFragment4.WV();
                                    }
                                }
                            });
                        }
                    }
                    MvChoosePhotoScene.this.updatePreviewBtnState();
                    AvAlbumModel avAlbumModel = MvChoosePhotoScene.this.getAvAlbumModel();
                    Lazy lazy = AlbumExtensionKt.LIZ;
                    if (avAlbumModel != null && avAlbumModel.a == 41) {
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        AvAlbumTab avAlbumTabLIZIZ2 = MvChoosePhotoScene.this.tabData.LIZIZ(i6);
                        if (avAlbumTabLIZIZ2 != null) {
                            key3 = avAlbumTabLIZIZ2.getKey();
                        }
                        commentServiceLLLL.LLJJIJI(key3);
                    }
                    AvAlbumModel avAlbumModel2 = MvChoosePhotoScene.this.getAvAlbumModel();
                    AvAlbumTab avAlbumTabLIZIZ3 = MvChoosePhotoScene.this.tabData.LIZIZ(i6);
                    String str2 = "";
                    if (avAlbumTabLIZIZ3 == null || (key = avAlbumTabLIZIZ3.getKey()) == null) {
                        key = "";
                    }
                    AvAlbumMobUtilsKt.LJJIIZI(avAlbumModel2, key);
                    AvAlbumTab avAlbumTabLIZIZ4 = MvChoosePhotoScene.this.tabData.LIZIZ(i6);
                    if (avAlbumTabLIZIZ4 != null && (key2 = avAlbumTabLIZIZ4.getKey()) != null) {
                        str2 = key2;
                    }
                    C0QQO.LIZJ = str2;
                    ChooseAllFragment chooseAllFragment3 = MvChoosePhotoScene.this.getChooseAllFragment();
                    if (chooseAllFragment3 != null) {
                        chooseAllFragment3.UV();
                    }
                    ChooseVideoFragment chooseVideoFragment3 = MvChoosePhotoScene.this.getChooseVideoFragment();
                    if (chooseVideoFragment3 != null) {
                        chooseVideoFragment3.UV();
                    }
                    ChoosePhotoFragment choosePhotoFragment2 = MvChoosePhotoScene.this.getChoosePhotoFragment();
                    if (choosePhotoFragment2 != null) {
                        choosePhotoFragment2.UV();
                    }
                    ChooseLivePhotoFragment chooseLivePhotoFragment4 = MvChoosePhotoScene.this.getChooseLivePhotoFragment();
                    if (chooseLivePhotoFragment4 != null) {
                        chooseLivePhotoFragment4.UV();
                    }
                    ChooseRecommendFragment chooseRecommendFragment4 = MvChoosePhotoScene.this.getChooseRecommendFragment();
                    if (chooseRecommendFragment4 != null) {
                        chooseRecommendFragment4.UV();
                    }
                    AlbumEventApiComponent albumEventApi = MvChoosePhotoScene.this.getAlbumEventApi();
                    if (albumEventApi != null) {
                        albumEventApi.s0();
                    }
                }
            });
        }
        ViewPager viewPager4 = this.viewPager;
        if (viewPager4 != null && (mediaTypeNavigator = this.mediaTypeNavigator) != null) {
            mediaTypeNavigator.LIZ(viewPager4, getTabTileTextStateList(), getDarkStyle());
        }
        AlbumComposerFlow albumComposerFlow = getAvAlbumModel().d5;
        if (albumComposerFlow != null) {
            i2 = 2;
            albumComposerFlow.registerCommonFlowControlService(SceneExtensionsKt.LJ(this), this, getAvAlbumModel(), this.shortVideoContext, this.selectMediaModel, getEcCommentModel(), getMChooseMediaViewModel(), this.flowRegistry, new ALambdaS847S0100000_16(this, 104), new AnonymousClass22(this));
        } else {
            i2 = 2;
        }
        if (getAvAlbumModel().v || getAvAlbumModel().u || AlbumExtensionKt.LJFF(getAvAlbumModel()) || AlbumExtensionKt.LJ(getAvAlbumModel()) || AlbumExtensionKt.LJI(getAvAlbumModel()) || AlbumExtensionKt.LJIILIIL(getAvAlbumModel()) || this.configEnableMulti) {
            initVideoImageMixed(getAvAlbumModel().p2);
        }
        AlbumComposerFlow albumComposerFlow2 = getAvAlbumModel().d5;
        if (albumComposerFlow2 != null) {
            albumComposerFlow2.updateController(this.videoImageMixedController);
        }
        if (getAvAlbumModel().a == 44 || getAvAlbumModel().a == 60 || getAvAlbumModel().a == 58) {
            ViewStub viewStub3 = (ViewStub) findViewById(R.id.y_g_res_0x7f0aa4d9);
            if (viewStub3 != null) {
                viewStub3.inflate();
            }
            TextView textView5 = (TextView) findViewById(R.id.cum);
            if (textView5 != null) {
                textView5.setText(getAvAlbumModel().y4);
                Float fValueOf = Float.valueOf(getAvAlbumModel().u1);
                if (fValueOf.floatValue() > 0.0f) {
                    textView5.setTextSize(i2, fValueOf.floatValue());
                }
                textView5.setTypeface(Typeface.DEFAULT);
            }
            View viewFindViewById6 = findViewById(R.id.peb);
            if (viewFindViewById6 != null) {
                String str2 = getAvAlbumModel().y4;
                if (str2 != null && str2.length() != 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                viewFindViewById6.setVisibility(i3);
            }
            if (AlbumExtensionKt.LIZJ(getAvAlbumModel())) {
                View viewFindViewById7 = findViewById(R.id.peb);
                if (viewFindViewById7 != null) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById7.getLayoutParams();
                    Activity activityRequireActivity2 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                    layoutParams.height = (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(activityRequireActivity2, 49.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById7, layoutParams);
                }
                View viewFindViewById8 = findViewById(R.id.cum);
                if (viewFindViewById8 != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById8.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.topMargin = 0;
                        marginLayoutParams.bottomMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById8, marginLayoutParams);
                    }
                }
                View viewFindViewById9 = findViewById(R.id.cuc);
                if (viewFindViewById9 != null) {
                    viewFindViewById9.setVisibility(8);
                }
            }
        }
        if ((getAvAlbumModel().Q4 || (AlbumExtensionKt.LIZJ(getAvAlbumModel()) && !AlbumExtensionKt.LJIL(getAvAlbumModel()))) && (mChooseMediaViewModel = getMChooseMediaViewModel()) != null) {
            mChooseMediaViewModel.Jl1(0, C1044620dBJ.LJJJJZ(R.string.__res_0x7f1162e1), true);
        }
        initPixelPlasticMob();
        View view7 = this.permissionTipsLayout;
        if (view7 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._2v3_res_0x7f0abb84) != null) {
            DefaultAlbumFlavorService.LJ().LIZLLL();
        }
        View view8 = this.permissionTipsLayout;
        if (view8 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._2v1_res_0x7f0abb82) != null) {
            DefaultAlbumFlavorService.LJ().LIZJ();
        }
    }

    public final void setActivityEventDispatchApi(InterfaceC676920Qa7 interfaceC676920Qa7) {
        this.activityEventDispatchApi = interfaceC676920Qa7;
    }

    public final void setAlbumEventApi(AlbumEventApiComponent albumEventApiComponent) {
        this.albumEventApi = albumEventApiComponent;
    }

    public final void setAlbumRecommendApi(InterfaceC526270Kdi interfaceC526270Kdi) {
        this.albumRecommendApi = interfaceC526270Kdi;
    }

    public final void setChooseAlbumFragment(AlbumFolderPage albumFolderPage) {
        this.chooseAlbumFragment = albumFolderPage;
    }

    public final void setChooseAllFragment(ChooseAllFragment chooseAllFragment) {
        this.chooseAllFragment = chooseAllFragment;
    }

    public final void setChooseLivePhotoFragment(ChooseLivePhotoFragment chooseLivePhotoFragment) {
        this.chooseLivePhotoFragment = chooseLivePhotoFragment;
    }

    public final void setChoosePhotoFragment(ChoosePhotoFragment choosePhotoFragment) {
        this.choosePhotoFragment = choosePhotoFragment;
    }

    public final void setChooseRecommendFragment(ChooseRecommendFragment chooseRecommendFragment) {
        this.chooseRecommendFragment = chooseRecommendFragment;
    }

    public final void setChooseVideoFragment(ChooseVideoFragment chooseVideoFragment) {
        this.chooseVideoFragment = chooseVideoFragment;
    }

    public void setDarkStyle(boolean z) {
        this.darkStyle = z;
    }

    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$createMediaProcessImplForQuit$1, reason: invalid class name and case insensitive filesystem */
    public /* synthetic */ class C2430221 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public C2430221(Object obj) {
            super(1, obj, MvChoosePhotoScene.class, "performanceMobAlbumNext", "performanceMobAlbumNext(I)V", 0);
        }

        public final void invoke(int i) {
            ((MvChoosePhotoScene) this.receiver).performanceMobAlbumNext(i);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initView$22, reason: invalid class name */
    public /* synthetic */ class AnonymousClass22 extends FunctionReferenceImpl implements Function1<List<? extends MyMediaModel>, Unit> {
        public AnonymousClass22(Object obj) {
            super(1, obj, MvChoosePhotoScene.class, "onAlbumCameraFinish", "onAlbumCameraFinish(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends MyMediaModel> list) {
            invoke2((List<MyMediaModel>) list);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<MyMediaModel> list) {
            ((MvChoosePhotoScene) this.receiver).onAlbumCameraFinish(list);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$onNoteFinish$2, reason: invalid class name and case insensitive filesystem */
    public /* synthetic */ class C2430342 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public C2430342(Object obj) {
            super(1, obj, MvChoosePhotoScene.class, "performanceMobAlbumNext", "performanceMobAlbumNext(I)V", 0);
        }

        public final void invoke(int i) {
            ((MvChoosePhotoScene) this.receiver).performanceMobAlbumNext(i);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$validGoNext$3, reason: invalid class name and case insensitive filesystem */
    public /* synthetic */ class C2430413 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public C2430413(Object obj) {
            super(1, obj, MvChoosePhotoScene.class, "performanceMobAlbumNext", "performanceMobAlbumNext(I)V", 0);
        }

        public final void invoke(int i) {
            ((MvChoosePhotoScene) this.receiver).performanceMobAlbumNext(i);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    private final void setMediaProcessImpl(C0QLQ c0qlq) {
        this.mediaProcessImpl = c0qlq;
        assignTarotToChosenResult(c0qlq);
    }

    public void setAvAlbumModel(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "<set-?>");
        this.avAlbumModel = avAlbumModel;
    }

    @Subscribe
    public final void dealAlbumCloseEvent(AlbumCloseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ThreadUtilsKt.runOnMainThread(new ALambdaS847S0100000_16(this, 92));
    }

    @Subscribe
    public final void onRecordPageRecreate(AICreationRecreateRecordPage event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.hasRecordPageRecreate = true;
    }

    private final Bitmap captureScreen(View view) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final String getCurrentPage(AvAlbumModel avAlbumModel) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("album_");
        sb.append(getPrePage(avAlbumModel));
        return StringBuilderCache.release(sb);
    }

    public String getFragmentId(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(R.id._4tw_res_0x7f0ac7cb);
        sb.append(':');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public final void onAlbumCameraFinish(List<MyMediaModel> list) {
        this.selectMediaModel.clear();
        if (list != null) {
            mobSureEvent(list);
            this.selectMediaModel.addAll(list);
        }
        C673020QLh.LIZ = "click_album_next";
        onFinish$default(this, true, 0L, 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$onFinish$1", f = "MvChoosePhotoScene.kt", i = {}, l = {3392}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$onFinish$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2430311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $isValid;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430311(boolean z, Continuation<? super C2430311> continuation) {
            super(2, continuation);
            this.$isValid = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MvChoosePhotoScene.this.new C2430311(this.$isValid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableSharedFlow<Boolean> mutableSharedFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ChooseMediaViewModel mChooseMediaViewModel = MvChoosePhotoScene.this.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null && (mutableSharedFlow = mChooseMediaViewModel.s) != null) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isValid);
                    this.label = 1;
                    if (mutableSharedFlow.emit(boolBoxBoolean, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$onFinish$2", f = "MvChoosePhotoScene.kt", i = {}, l = {3396}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$onFinish$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2430322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2430322(Continuation<? super C2430322> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MvChoosePhotoScene.this.new C2430322(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableSharedFlow<Unit> mutableSharedFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ChooseMediaViewModel mChooseMediaViewModel = MvChoosePhotoScene.this.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null && (mutableSharedFlow = mChooseMediaViewModel.i) != null) {
                    Unit unit = Unit.INSTANCE;
                    this.label = 1;
                    if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$onNoteFinish$1", f = "MvChoosePhotoScene.kt", i = {}, l = {3692}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$onNoteFinish$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2430331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2430331(Continuation<? super C2430331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MvChoosePhotoScene.this.new C2430331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableSharedFlow<Unit> mutableSharedFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ChooseMediaViewModel mChooseMediaViewModel = MvChoosePhotoScene.this.getMChooseMediaViewModel();
                if (mChooseMediaViewModel != null && (mutableSharedFlow = mChooseMediaViewModel.f8572t) != null) {
                    Unit unit = Unit.INSTANCE;
                    this.label = 1;
                    if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void assignTarotToChosenResult(C0QLQ c0qlq) {
        Tarot tarot = this.tarot;
        if (tarot == null && this.tarotV2 == null) {
            return;
        }
        if (c0qlq instanceof TarotChosenResultImpl) {
            TarotChosenResultImpl tarotChosenResultImpl = (TarotChosenResultImpl) c0qlq;
            tarotChosenResultImpl.h = tarot;
            tarotChosenResultImpl.i = this.tarotV2;
        } else if (c0qlq instanceof InfiniChosenResultImpl) {
            InfiniChosenResultImpl infiniChosenResultImpl = (InfiniChosenResultImpl) c0qlq;
            infiniChosenResultImpl.h = tarot;
            infiniChosenResultImpl.i = this.tarotV2;
        } else {
            if (!(c0qlq instanceof C0QLM)) {
                return;
            }
            C0QLM c0qlm = (C0QLM) c0qlq;
            c0qlm.LIZLLL(tarot);
            c0qlm.LIZJ(this.tarotV2);
        }
    }

    private final boolean isAlbumDarkMode(Creation creation) {
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        AlbumColor albumColor;
        if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageAlbum = featureConfig.getPageAlbum()) == null || (feature = pageAlbum.getFeature()) == null || (albumColor = feature.getAlbumColor()) == null || albumColor != AlbumColor.BLACK) {
            return false;
        }
        return true;
    }

    public final void changeAlbumSceneAccessibility(boolean z) {
        if (z) {
            MediaTypeNavigator mediaTypeNavigator = this.mediaTypeNavigator;
            if (mediaTypeNavigator != null) {
                mediaTypeNavigator.setImportantForAccessibility(1);
            }
            ViewPager viewPager = this.viewPager;
            if (viewPager != null) {
                viewPager.setImportantForAccessibility(1);
            }
            LinearLayout linearLayout = this.bottomViewContainer;
            if (linearLayout != null) {
                linearLayout.setImportantForAccessibility(1);
            }
            LinearLayout linearLayout2 = this.contentContainer;
            if (linearLayout2 != null) {
                linearLayout2.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        MediaTypeNavigator mediaTypeNavigator2 = this.mediaTypeNavigator;
        if (mediaTypeNavigator2 != null) {
            mediaTypeNavigator2.setImportantForAccessibility(4);
        }
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            viewPager2.setImportantForAccessibility(4);
        }
        LinearLayout linearLayout3 = this.bottomViewContainer;
        if (linearLayout3 != null) {
            linearLayout3.setImportantForAccessibility(4);
        }
        LinearLayout linearLayout4 = this.contentContainer;
        if (linearLayout4 == null) {
            return;
        }
        linearLayout4.setImportantForAccessibility(4);
    }

    public final AVMediaChooseBaseFragment getFragmentByMediaModel(MyMediaModel myMediaModel) {
        ChooseAllFragment chooseAllFragment = this.chooseAllFragment;
        if (chooseAllFragment != null && chooseAllFragment.isVisible()) {
            return this.chooseAllFragment;
        }
        if (myMediaModel.isVideoType()) {
            return this.chooseVideoFragment;
        }
        if (myMediaModel.isLivePhotoType() && AlbumExtensionKt.LJIJJ(getAvAlbumModel())) {
            ChooseLivePhotoFragment chooseLivePhotoFragment = this.chooseLivePhotoFragment;
            if (chooseLivePhotoFragment != null) {
                return chooseLivePhotoFragment;
            }
            return this.choosePhotoFragment;
        }
        return this.choosePhotoFragment;
    }

    public final String getPrePage(AvAlbumModel avAlbumModel) {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("extra_perf_pre_page", null)) != null && string.length() > 0) {
            return string;
        }
        if (this.chooseScene == 0 && Intrinsics.areEqual(avAlbumModel.c, "direct_shoot_long_press")) {
            return "direct_shoot_long_press";
        }
        if (this.chooseScene == 0 && Intrinsics.areEqual(avAlbumModel.c, "multi_photo_shoot")) {
            return "multi_photo_shoot";
        }
        return "unknown";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onChooseUploadContentEvent(MediaModel mediaModel) {
        if (mediaModel instanceof MyMediaModel) {
            MyMediaModel myMediaModel = (MyMediaModel) mediaModel;
            if (myMediaModel.isVideoType()) {
                chooseVideoMediaEvent(myMediaModel, CollectionsKt__CollectionsKt.arrayListOf(mediaModel), MvImageChooseAdapter.ClickFrom.THUMBNAIL);
            } else {
                onChoosePhotoUploadContentEvent(myMediaModel, MvImageChooseAdapter.ClickFrom.THUMBNAIL);
            }
        }
    }

    @Subscribe(sticky = false, threadMode = ThreadMode.MAIN)
    public final void onEvent(C0RIN event) {
        Workspace workspace;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ) {
            C701690RXo.LJ().LJI(null, false);
            ShortVideoContext shortVideoContext = this.shortVideoContext;
            if (shortVideoContext != null && (workspace = shortVideoContext.b.j) != null) {
                workspace.V3();
            }
            ShortVideoContext shortVideoContext2 = this.shortVideoContext;
            if (shortVideoContext2 != null) {
                shortVideoContext2.LJLLI(null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performanceMobAlbumNext(int r5) {
        /*
            r4 = this;
            r0 = 2
            r3 = 0
            if (r5 == r0) goto L29
            r0 = 3
            if (r5 == r0) goto L26
            r0 = 4
            if (r5 == r0) goto L23
            r0 = 5
            if (r5 != r0) goto L1a
            java.lang.String r2 = "video_publish"
        Lf:
            kotlin.jvm.internal.ALambdaS141S1100000_16 r1 = new kotlin.jvm.internal.ALambdaS141S1100000_16
            r0 = 1
            r1.<init>(r2, r4, r0)
            java.lang.String r0 = "tool_performance_album_next"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
        L1a:
            r0 = 6
            if (r5 != r0) goto L22
            r1 = 0
            r0 = 1
            finishPage$default(r4, r1, r0, r3)
        L22:
            return
        L23:
            java.lang.String r2 = "image_publish"
            goto Lf
        L26:
            java.lang.String r2 = "video_edit"
            goto Lf
        L29:
            java.lang.String r2 = "image_edit"
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.performanceMobAlbumNext(int):void");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$cacheDuetCoverForFakeFrame$1", f = "MvChoosePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$cacheDuetCoverForFakeFrame$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $filePath;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$filePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MvChoosePhotoScene.this.new AnonymousClass1(this.$filePath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v19, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                String str = this.$filePath;
                try {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ShortVideoContext shortVideoContext = mvChoosePhotoScene.shortVideoContext;
                    Intrinsics.checkNotNull(shortVideoContext);
                    if (C0R9W.LIZ(shortVideoContext.b.s)) {
                        objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                    } else {
                        Boxing.boxInt(VEUtils.getVideoFrames(str, new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gl2
                            /* JADX WARN: Type inference failed for: r1v0, types: [T, android.graphics.Bitmap] */
                            @Override // X.InterfaceC1760420vnp
                            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                                if (byteBuffer == null) {
                                    return false;
                                }
                                Ref.ObjectRef<Bitmap> objectRef2 = objectRef;
                                ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                                Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                                objectRef2.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                return false;
                            }
                        }));
                    }
                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "MvChoosePhotoScene", "coverBitmap: " + objectRef.element);
                    InfiniComposer.Companion.setDuetOriginCoverBitmap((Bitmap) objectRef.element);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.MvChoosePhotoScene$cacheDuetCoverForFakeFrame$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$chooseVideoMediaEvent$3", f = "MvChoosePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$chooseVideoMediaEvent$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.LongRef $duration;
        public final /* synthetic */ MvImageChooseAdapter.ClickFrom $from;
        public final /* synthetic */ MyMediaModel $mediaModel;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(MyMediaModel myMediaModel, MvImageChooseAdapter.ClickFrom clickFrom, Ref.LongRef longRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$mediaModel = myMediaModel;
            this.$from = clickFrom;
            this.$duration = longRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MvChoosePhotoScene.this.new AnonymousClass3(this.$mediaModel, this.$from, this.$duration, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int currentItem;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                ShortVideoContext shortVideoContext = mvChoosePhotoScene.shortVideoContext;
                MyMediaModel myMediaModel = this.$mediaModel;
                String contentType = mvChoosePhotoScene.getContentType();
                MvImageChooseAdapter.ClickFrom clickFrom = this.$from;
                Long lBoxLong = Boxing.boxLong(this.$duration.element);
                AvAlbumModel avAlbumModel = MvChoosePhotoScene.this.getAvAlbumModel();
                MvChoosePhotoScene mvChoosePhotoScene2 = MvChoosePhotoScene.this;
                C672940QKz c672940QKz = mvChoosePhotoScene2.tabData;
                ViewPager viewPager = mvChoosePhotoScene2.viewPager;
                if (viewPager != null) {
                    currentItem = viewPager.getCurrentItem();
                } else {
                    currentItem = 0;
                }
                AvAlbumMobUtilsKt.LJIJI(shortVideoContext, myMediaModel, contentType, clickFrom, true, lBoxLong, avAlbumModel, 0, c672940QKz.LIZIZ(currentItem));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initDraftEntrance$2", f = "MvChoosePhotoScene.kt", i = {}, l = {2019}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initDraftEntrance$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MvChoosePhotoScene.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iQueryVisibleDraftCount;
            IAVDraftService iAVDraftServiceDraftService;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null) {
                    iQueryVisibleDraftCount = iAVDraftServiceDraftService.queryVisibleDraftCount(true);
                } else {
                    iQueryVisibleDraftCount = 0;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(iQueryVisibleDraftCount, MvChoosePhotoScene.this, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initDraftEntrance$2$1", f = "MvChoosePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initDraftEntrance$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ int $data;
            public int label;
            public final /* synthetic */ MvChoosePhotoScene this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(int i, MvChoosePhotoScene mvChoosePhotoScene, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$data = i;
                this.this$0 = mvChoosePhotoScene;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$data, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ViewGroup.LayoutParams layoutParams;
                FrameLayout.LayoutParams layoutParams2;
                int iLIZ;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$data > 0) {
                        FrameLayout frameLayout = this.this$0.draftEntranceContainer;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(0);
                        }
                        CreativeMonitorExperiment.LJII("draft_entrance_show", new ALambdaS114S0101000_9(this.$data, this.this$0, 0));
                        Drawable drawableLIZ = C0QQO.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.this$0.requireActivity(), R.color.__res_0x7f0618c2), (int) C04AB.LIZ(this.this$0.requireActivity(), 18.0f));
                        View viewFindViewById = this.this$0.findViewById(R.id.ghv);
                        if (viewFindViewById != null) {
                            viewFindViewById.setBackground(drawableLIZ);
                        }
                        TextView textView = (TextView) this.this$0.findViewById(R.id._17a_res_0x7f0ab6fd);
                        ViewGroup.LayoutParams layoutParams3 = null;
                        if (textView != null) {
                            textView.setImportantForAccessibility(1);
                        } else {
                            textView = null;
                        }
                        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
                            if (textView != null && this.this$0.fontscale > 1.0f) {
                                ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
                                ViewZoomUtils.LJ(textView, 1.15f);
                            }
                            FrameLayout frameLayout2 = this.this$0.draftEntranceContainer;
                            if (frameLayout2 != null) {
                                layoutParams3 = frameLayout2.getLayoutParams();
                            }
                            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null && (iLIZ = layoutParams2.rightMargin - C427150GiE.LIZ(8.0d)) >= 0) {
                                layoutParams2.rightMargin = iLIZ;
                            }
                            if (this.this$0.fontscale > 1.0f && viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
                                layoutParams.height = C739390Ssg.LIZ(35.0f);
                            }
                        }
                        MvChoosePhotoScene mvChoosePhotoScene = this.this$0;
                        FrameLayout frameLayout3 = mvChoosePhotoScene.draftEntranceContainer;
                        if (frameLayout3 != null) {
                            ViewExtensionFunctionsKt.onDebounceClick(500L, frameLayout3, new ALambdaS893S0100000_9(mvChoosePhotoScene, 91));
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$onChoosePhotoUploadContentEvent$1", f = "MvChoosePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$onChoosePhotoUploadContentEvent$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MvImageChooseAdapter.ClickFrom $from;
        public final /* synthetic */ MyMediaModel $mediaModel;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430301(MyMediaModel myMediaModel, MvImageChooseAdapter.ClickFrom clickFrom, Continuation<? super C2430301> continuation) {
            super(2, continuation);
            this.$mediaModel = myMediaModel;
            this.$from = clickFrom;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MvChoosePhotoScene.this.new C2430301(this.$mediaModel, this.$from, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int currentItem;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                ShortVideoContext shortVideoContext = mvChoosePhotoScene.shortVideoContext;
                MyMediaModel myMediaModel = this.$mediaModel;
                String contentType = mvChoosePhotoScene.getContentType();
                MvImageChooseAdapter.ClickFrom clickFrom = this.$from;
                AvAlbumModel avAlbumModel = MvChoosePhotoScene.this.getAvAlbumModel();
                int noteModel = MvChoosePhotoScene.this.getNoteModel();
                MvChoosePhotoScene mvChoosePhotoScene2 = MvChoosePhotoScene.this;
                C672940QKz c672940QKz = mvChoosePhotoScene2.tabData;
                ViewPager viewPager = mvChoosePhotoScene2.viewPager;
                if (viewPager != null) {
                    currentItem = viewPager.getCurrentItem();
                } else {
                    currentItem = 0;
                }
                AvAlbumMobUtilsKt.LJIJI(shortVideoContext, myMediaModel, contentType, clickFrom, false, null, avAlbumModel, noteModel, c672940QKz.LIZIZ(currentItem));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$startFirstFrameGuardian$1", f = "MvChoosePhotoScene.kt", i = {}, l = {4180}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$startFirstFrameGuardian$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public static final class C2430391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $delay;
        public int label;
        public final /* synthetic */ MvChoosePhotoScene this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430391(long j, MvChoosePhotoScene mvChoosePhotoScene, Continuation<? super C2430391> continuation) {
            super(2, continuation);
            this.$delay = j;
            this.this$0 = mvChoosePhotoScene;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2430391(this.$delay, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ChooseMediaViewModel mChooseMediaViewModel;
            MutableLiveData<FirstFrameState> mutableLiveData;
            FirstFrameState value;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long j = this.$delay;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ChooseMediaViewModel mChooseMediaViewModel2 = this.this$0.getMChooseMediaViewModel();
            if ((mChooseMediaViewModel2 == null || (mutableLiveData = mChooseMediaViewModel2.q) == null || (value = mutableLiveData.getValue()) == null || !value.getHasFirstFrameLoaded()) && (mChooseMediaViewModel = this.this$0.getMChooseMediaViewModel()) != null) {
                mChooseMediaViewModel.yl1(true);
            }
            return Unit.INSTANCE;
        }
    }

    private final void initCutSameData(Bundle bundle) {
        ShortVideoContext shortVideoContext;
        Bundle bundleLIZJ;
        int i = this.chooseScene;
        if ((i != 5 && i != 2) || (shortVideoContext = this.shortVideoContext) == null) {
            return;
        }
        this.cutSameController = getAlbumComponentFactory().LIZLLL(requireActivity());
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("choose media shoot way:");
        sb.append(shortVideoContext.getEditReportModel().getShootWay());
        C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
        InterfaceC672930QKy interfaceC672930QKy = this.cutSameController;
        if (interfaceC672930QKy != null) {
            interfaceC672930QKy.LIZIZ(requireActivity());
        }
        InterfaceC672930QKy interfaceC672930QKy2 = this.cutSameController;
        if (interfaceC672930QKy2 != null) {
            Intent intent = new Intent();
            intent.putExtras(bundle);
            bundleLIZJ = interfaceC672930QKy2.LIZJ(intent);
            if (bundleLIZJ != null && bundleLIZJ.isEmpty()) {
                finishPage(true);
            }
        } else {
            bundleLIZJ = null;
        }
        bundle.putAll(bundleLIZJ);
    }

    public final AVMediaChooseBaseFragment currentFragment(int i) {
        AvAlbumTab avAlbumTabLIZIZ = this.tabData.LIZIZ(i);
        if (avAlbumTabLIZIZ != null) {
            int i2 = C673040QLj.LIZ[avAlbumTabLIZIZ.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5) {
                                ChooseRecommendFragment chooseRecommendFragment = this.chooseRecommendFragment;
                                Intrinsics.checkNotNull(chooseRecommendFragment);
                                return chooseRecommendFragment;
                            }
                        } else {
                            ChooseLivePhotoFragment chooseLivePhotoFragment = this.chooseLivePhotoFragment;
                            Intrinsics.checkNotNull(chooseLivePhotoFragment);
                            return chooseLivePhotoFragment;
                        }
                    } else {
                        ChoosePhotoFragment choosePhotoFragment = this.choosePhotoFragment;
                        Intrinsics.checkNotNull(choosePhotoFragment);
                        return choosePhotoFragment;
                    }
                } else {
                    ChooseVideoFragment chooseVideoFragment = this.chooseVideoFragment;
                    Intrinsics.checkNotNull(chooseVideoFragment);
                    return chooseVideoFragment;
                }
            } else {
                ChooseAllFragment chooseAllFragment = this.chooseAllFragment;
                Intrinsics.checkNotNull(chooseAllFragment);
                return chooseAllFragment;
            }
        }
        ChooseAllFragment chooseAllFragment2 = this.chooseAllFragment;
        Intrinsics.checkNotNull(chooseAllFragment2);
        return chooseAllFragment2;
    }

    public final int findTargetPreviewIndex(MyMediaModel myMediaModel) {
        AVMediaChooseBaseFragment aVMediaChooseBaseFragmentCurrentFragment;
        MvImageChooseAdapter mvImageChooseAdapter;
        Intrinsics.checkNotNullParameter(myMediaModel, "myMediaModel");
        ViewPager viewPager = this.viewPager;
        if (viewPager != null && (aVMediaChooseBaseFragmentCurrentFragment = currentFragment(viewPager.getCurrentItem())) != null && (mvImageChooseAdapter = aVMediaChooseBaseFragmentCurrentFragment.e) != null) {
            for (int i = 0; i < ((ArrayList) mvImageChooseAdapter.y).size(); i++) {
                if (((MediaModel) ((ArrayList) mvImageChooseAdapter.y).get(i)).getId() == myMediaModel.getId()) {
                    if (mvImageChooseAdapter.LLLLLLZZ()) {
                        return i + 1;
                    }
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (((Boolean) ToolsAlbumApiCenterClose.LIZ.getValue()).booleanValue()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C697650RIa.LIZ((FragmentActivity) activityRequireActivity).LIZJ = true;
        }
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_album_first_frame", "scene_on_activity_created", null, 4, null);
        C2274291DtI.LIZIZ(this, false, new ALambdaS900S0100000_16(this, 73), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS900S0100000_16(this, 74));
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoScene:onActivityCreated");
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IPM.LIZ.LJI("tool_perf_record_open_album", "album_scene_create", null, null);
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_album_first_frame", "scene_on_create", null, 4, null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.setClassLoader(getClass().getClassLoader());
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            setAvAlbumModel(C674170QPs.LIZ(arguments2, null));
        }
        ImageThumbnailMob.LIZIZ.clear();
        ImageThumbnailMob.LIZJ = false;
        ImageThumbnailMob.LIZLLL = System.currentTimeMillis();
        initAlbumNewStyleData();
        prefetchResources();
        FileAdapterUtils.LIZ.getClass();
        FileAdapterUtils.LJIILJJIL = true;
        FileAdapterUtils.LJIIJ.evictAll();
        FileAdapterUtils.LJIIJJI.evictAll();
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoScene:OnCreate");
    }

    private final void initTopCollapsingBar(boolean z) {
        AiPortraitModelListResponse multiPortraitModel;
        if (getAvAlbumModel().j5 == -1) {
            return;
        }
        this.topCollapsingBar = (CollapsingToolbarLayout) findViewById(R.id.d5j);
        if (getAvAlbumModel().j5 == 0) {
            AiPortraitModelListResponse multiPortraitModel2 = null;
            if (z) {
                FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(this);
                Intrinsics.checkNotNull(fragmentActivityLJ, "null cannot be cast to non-null type android.content.Context");
                AIGCPortraitTopBannerView aIGCPortraitTopBannerView = new AIGCPortraitTopBannerView(fragmentActivityLJ);
                AICreationModel aICreationModel = getAvAlbumModel().R4;
                if (aICreationModel != null) {
                    multiPortraitModel = aICreationModel.getMultiPortraitModel();
                } else {
                    multiPortraitModel = null;
                }
                aIGCPortraitTopBannerView.LIZ(this, multiPortraitModel, getAvAlbumModel());
                this.aigcPortraitTopBannerView = aIGCPortraitTopBannerView;
                ViewGroup viewGroup = (ViewGroup) findViewById(R.id.hkp);
                if (viewGroup != null) {
                    AIGCPortraitTopBannerView aIGCPortraitTopBannerView2 = this.aigcPortraitTopBannerView;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, DimensUtilKt.LIZ(64));
                    layoutParams.addRule(10);
                    viewGroup.addView(aIGCPortraitTopBannerView2, layoutParams);
                }
                SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0QL7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        float z2;
                        MvChoosePhotoScene mvChoosePhotoScene = this.a;
                        AIGCPortraitTopBannerView aIGCPortraitTopBannerView3 = mvChoosePhotoScene.aigcPortraitTopBannerView;
                        if (aIGCPortraitTopBannerView3 != null) {
                            View view = mvChoosePhotoScene.permissionTipsLayout;
                            if (view != null) {
                                z2 = view.getZ();
                            } else {
                                z2 = 0.0f;
                            }
                            aIGCPortraitTopBannerView3.setZ(z2 + 1.0f);
                        }
                    }
                });
            }
            CollapsingToolbarLayout collapsingToolbarLayout = this.topCollapsingBar;
            if (collapsingToolbarLayout != null) {
                FragmentActivity fragmentActivityLJ2 = SceneExtensionsKt.LJ(this);
                Intrinsics.checkNotNull(fragmentActivityLJ2, "null cannot be cast to non-null type android.content.Context");
                AIGCPortraitTopBannerView aIGCPortraitTopBannerView3 = new AIGCPortraitTopBannerView(fragmentActivityLJ2);
                AICreationModel aICreationModel2 = getAvAlbumModel().R4;
                if (aICreationModel2 != null) {
                    multiPortraitModel2 = aICreationModel2.getMultiPortraitModel();
                }
                aIGCPortraitTopBannerView3.LIZ(this, multiPortraitModel2, getAvAlbumModel());
                collapsingToolbarLayout.addView(aIGCPortraitTopBannerView3);
            }
        }
    }

    public final void animAlbumTabImg(final boolean z) {
        int i;
        float f;
        ImageView imageView = this.chooseTabImg;
        if (imageView != null) {
            float[] fArr = new float[2];
            float f2 = 0.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 180.0f;
            }
            fArr[0] = f;
            if (z) {
                f2 = 180.0f;
            }
            fArr[1] = f2;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", fArr);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
        AlbumEventApiComponent albumEventApiComponent = this.albumEventApi;
        if (albumEventApiComponent != null) {
            C431090Goa c431090GoaX0 = albumEventApiComponent.x0();
            if (((LinkedHashMap) c431090GoaX0.LIZ).get(InterfaceC673000QLf.class) == null) {
                c431090GoaX0.LIZ.put(InterfaceC673000QLf.class, new ActivityEventListenerList());
            }
            Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(InterfaceC673000QLf.class);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
            InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
            Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
            Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(13))).iterator();
            while (it.hasNext()) {
                ((InterfaceC673000QLf) it.next()).onAlbumFolderPageVisibilityEvent(z);
            }
        }
        final AlbumFolderPage chooseAlbumFragmentLazy = getChooseAlbumFragmentLazy();
        if (chooseAlbumFragmentLazy != null) {
            chooseAlbumFragmentLazy.h = z;
            int i2 = -1;
            if (z) {
                i = 0;
            } else {
                i = -1;
                i2 = 0;
            }
            View view = chooseAlbumFragmentLazy.d;
            Intrinsics.checkNotNull(view);
            int height = view.getHeight();
            ValueAnimator duration = ValueAnimator.ofFloat(i2, i).setDuration(LivePhotoEditExperiments.DEFAULT);
            duration.setInterpolator(new AccelerateDecelerateInterpolator());
            duration.addUpdateListener(new AUListenerS23S0101000_16(chooseAlbumFragmentLazy, height, 0));
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0QLz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z2) {
                    float f3;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation, z2);
                    View view2 = chooseAlbumFragmentLazy.d;
                    Intrinsics.checkNotNull(view2);
                    View view3 = chooseAlbumFragmentLazy.d;
                    Intrinsics.checkNotNull(view3);
                    Context context = view3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (z) {
                        f3 = 18.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    view2.setElevation(com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, f3));
                }
            });
            duration.start();
        }
    }

    public MvChoosePhotoScene(ObjectContainer objectContainer) {
        this.diContainer = objectContainer;
        this.fontscale = 1.0f;
        this.tabData = new C672940QKz();
        this.mediaSelectCntEvent = new MutableLiveData<>();
        this.selectMediaModel = new ArrayList<>();
        this.selectMediaVideoFileInfo = new HashMap<>();
        this.firstSelect = true;
        this.mediaProcessImpl = new C0QLS();
        this.forceImageModeCanSwitchVideo = true;
        this.isFirstResume = true;
        this.mChooseMediaViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 106));
        this.mAlbumFolderViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 105));
        this.hostLifecycleProvider$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 97));
        this.videoImageMixedControllerProvider$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 118));
        this.mediaChooseListenerDependency$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 107));
        this.extraMediaChooseListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 94));
        this.delegateLogicActivity$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 93));
        this.recordLogicCallbackApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 113));
        this.lastClickTime = System.currentTimeMillis();
        this.uiResponseEventMobHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(58));
        this.albumComponentFactory$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(56));
        this.sceneAnimatorExecutor = new C2135108Hy(new ALambdaS847S0100000_16(this, 114));
        this.fragmentCreator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 95));
        this.flowRegistry = new C0QLI();
        this.repository$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(57));
        this.videoImageMixedControllerCreator = new C0QLH() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene$videoImageMixedControllerCreator$1
            @Override // X.C0QLH
            public final Function0<View> LIZ() {
                return new ALambdaS847S0100000_16(this.LIZ, 117);
            }

            @Override // X.C0QLH
            public final InterfaceC672920QKx LIZIZ() {
                Creation creation;
                FlowConfig flowConfig;
                FlowAlbum flowAlbum;
                FlowControl nextFlowControl;
                ShortVideoContext shortVideoContext = this.LIZ.shortVideoContext;
                if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (flowConfig = creation.getFlowConfig()) != null && (flowAlbum = flowConfig.getFlowAlbum()) != null && (nextFlowControl = flowAlbum.getNextFlowControl()) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE)) {
                    return new VideoImageMixedController(C0R66.LIZJ(this.LIZ), this.LIZ.getMultiSelectCheckBox(), this.LIZ.getMultiSelectContainer(), this.LIZ.isForceLandingImageMode(), this.LIZ.getSelectMediaVideoFileInfo(), this.LIZ.getDarkStyle());
                }
                int i = this.LIZ.chooseScene;
                if (i == 12) {
                    return new ExtractMusicController();
                }
                if (C0QQO.LJIIJJI(i)) {
                    return new VideoImageMixedControllerV2(this.LIZ.isForceLandingImageMode(), this.LIZ.getContentContainer(), this.LIZ.getMultiSelectCheckBox(), this.LIZ.getMultiSelectContainer(), this.LIZ.getSelectMediaVideoFileInfo());
                }
                return new VideoImageMixedController(C0R66.LIZJ(this.LIZ), this.LIZ.getMultiSelectCheckBox(), this.LIZ.getMultiSelectContainer(), this.LIZ.isForceLandingImageMode(), this.LIZ.getSelectMediaVideoFileInfo(), this.LIZ.getDarkStyle());
            }
        };
        this.mediaRepoManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 108));
        this.firstLoadByPage = true;
        this.callLoadMore = new AtomicBoolean(false);
        this.scrollDispatcher$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 116));
        this.allKey$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 90));
        this.mvImageAlbumChooseCallback = new C0QL0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea A[PHI: r6
      0x00ea: PHI (r6v1 java.lang.Integer) = (r6v0 java.lang.Integer), (r6v8 java.lang.Integer) binds: [B:47:0x00e6, B:18:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef A[PHI: r6 r7
      0x00ef: PHI (r6v2 java.lang.Integer) = (r6v1 java.lang.Integer), (r6v7 java.lang.Integer) binds: [B:50:0x00eb, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x00ef: PHI (r7v1 java.lang.Integer) = (r7v0 java.lang.Integer), (r7v6 java.lang.Integer) binds: [B:50:0x00eb, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f4 A[PHI: r6 r7 r8
      0x00f4: PHI (r6v3 java.lang.Integer) = (r6v2 java.lang.Integer), (r6v6 java.lang.Integer) binds: [B:53:0x00f0, B:24:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r7v2 java.lang.Integer) = (r7v1 java.lang.Integer), (r7v5 java.lang.Integer) binds: [B:53:0x00f0, B:24:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r8v1 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v4 java.lang.Integer) binds: [B:53:0x00f0, B:24:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.0QMH, com.bytedance.scene.Scene] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addAccessPhoto(com.ss.android.ugc.aweme.album.model.AvAlbumTab r12) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.addAccessPhoto(com.ss.android.ugc.aweme.album.model.AvAlbumTab):void");
    }

    public void finishPage(final boolean z) {
        EditReportModel editReportModel;
        String shootWay;
        AICreationModel aICreationModel;
        AICreationModel aICreationModel2;
        Integer categoryId;
        Map<String, String> extra;
        String strRelease;
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        IRecordPageFragmentService iRecordPageFragmentServiceLJJIFFI;
        String aiCreationEnterFrom;
        final Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        ShortVideoContext shortVideoContext = this.shortVideoContext;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null && (shootWay = editReportModel.getShootWay()) != null && ((((aICreationModel = getAvAlbumModel().R4) != null && Intrinsics.areEqual(aICreationModel.getAiCreationEnterFrom(), "aicreation_record_enter_from_tab")) || (((aICreationModel2 = getAvAlbumModel().R4) != null && C423070Gbe.LIZ(aICreationModel2)) || C424740GeL.LIZ(getAvAlbumModel().W4) || C424670GeE.LIZ(getInspireEffectAlbumModel()) || C424680GeF.LIZ(getAvAlbumModel().Z4))) && getAvAlbumModel().Y4 && shootWay.length() > 0)) {
            this.hasFinishPage = true;
            C2317371Fga.LIZ.unregisterActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: X.0QL1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity2, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    this.a.internalFinishPage(activity, z);
                    C2317371Fga.LIZ.unregisterActivityLifecycleCallbacks(this);
                }
            };
            this.activityLifecycleCallbacks = activityLifecycleCallbacks;
            C2317371Fga.LIZ.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            Map<String, String> extra2 = null;
            Map<String, String> extra3 = null;
            String str = null;
            if (getAvAlbumModel().R4 != null) {
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                String shootEnterFrom = editReportModel.getShootEnterFrom();
                AICreationModel aICreationModel3 = getAvAlbumModel().R4;
                if (aICreationModel3 != null) {
                    aiCreationEnterFrom = aICreationModel3.getAiCreationEnterFrom();
                } else {
                    aiCreationEnterFrom = null;
                }
                AICreationModel aICreationModel4 = getAvAlbumModel().R4;
                if (aICreationModel4 != null) {
                    extra3 = aICreationModel4.getExtra();
                }
                new C424640GeB(activityRequireActivity, shootWay, shootEnterFrom, aiCreationEnterFrom, extra3).LIZ();
                return;
            }
            if (getAvAlbumModel().W4 != null) {
                Activity activityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                String shootEnterFrom2 = editReportModel.getShootEnterFrom();
                NoteAlbumModel noteAlbumModel = getAvAlbumModel().W4;
                if (noteAlbumModel != null) {
                    extra = noteAlbumModel.getExtra();
                } else {
                    extra = null;
                }
                C0QL2 c0ql2 = new C0QL2(activityRequireActivity2, shootWay, shootEnterFrom2, extra);
                String str2 = c0ql2.LIZIZ;
                if (str2 == null || str2.length() == 0) {
                    return;
                }
                if (ToolVideoRecordFragment.LIZ() && C2317371Fga.LJJIJIL && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (iRecordPageFragmentServiceLJJIFFI = interfaceC765020TsvLIZ.LJJIFFI()) != null) {
                    iRecordPageFragmentServiceLJJIFFI.exitRecordFragment(false, true);
                }
                Map<String, String> map = c0ql2.LIZLLL;
                if (map != null) {
                    str = map.get("extra_inspire_category_id");
                }
                Activity activity2 = c0ql2.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("//studio/create?shoot_way=");
                sb.append(c0ql2.LIZIZ);
                sb.append("&shoot_enter_from=");
                sb.append(c0ql2.LIZJ);
                sb.append("&initial_tab=inspire");
                if (str != null && str.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("&extra_inspire_category_id=");
                    sb2.append(str);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "";
                }
                sb.append(strRelease);
                SmartRouter.buildRoute(activity2, StringBuilderCache.release(sb)).open();
                return;
            }
            if (getInspireEffectAlbumModel() != null) {
                Activity activityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity3, "requireActivity(...)");
                String enterFrom = editReportModel.getEnterFrom();
                String shootEnterFrom3 = editReportModel.getShootEnterFrom();
                InspireEffectAlbumModel inspireEffectAlbumModel = getInspireEffectAlbumModel();
                if (inspireEffectAlbumModel != null) {
                    categoryId = inspireEffectAlbumModel.getCategoryId();
                } else {
                    categoryId = null;
                }
                InspireEffectAlbumModel inspireEffectAlbumModel2 = getInspireEffectAlbumModel();
                if (inspireEffectAlbumModel2 != null) {
                    extra2 = inspireEffectAlbumModel2.getExtra();
                }
                new EffectBackToRecordInspireAction(activityRequireActivity3, shootWay, enterFrom, shootEnterFrom3, categoryId, extra2).LIZ();
                return;
            }
            if (getAvAlbumModel().Z4 == null) {
                return;
            }
            Activity activityRequireActivity4 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity4, "requireActivity(...)");
            new TemplateBackToRecordInspireAction(activityRequireActivity4, shootWay, editReportModel.getEnterFrom(), editReportModel.getShootEnterFrom(), getAvAlbumModel().l5).LIZ();
            return;
        }
        internalFinishPage(activity, z);
        this.hasFinishPage = true;
        Lazy lazy = AlbumOtherPerfOptimize.LIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ef, code lost:
    
        r22 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initVideoImageMixed(java.util.List<java.lang.String> r26) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.initVideoImageMixed(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b1 A[PHI: r12
      0x01b1: PHI (r12v5 int) = (r12v2 int), (r12v7 int) binds: [B:98:0x01ad, B:46:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobSureEvent(java.util.List<com.ss.android.ugc.aweme.album.model.MyMediaModel> r20) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.mobSureEvent(java.util.List):void");
    }

    public final void validGoNext(long j) {
        boolean z;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        Creation creation;
        String str3;
        BizData bizData;
        boolean zIsNewTextMode;
        ExtraSession extraSession;
        String str4;
        BizDataCompat bizDataCompat;
        Creation creation2;
        Bundle bundleLJLJL;
        DuetContext duetContext;
        boolean z3;
        String enterMethodAlbum;
        String str5;
        ShortVideoContext shortVideoContext;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        InterfaceC672930QKy interfaceC672930QKy;
        List<PixelRequireMaterial> list;
        MyMediaModel myMediaModel;
        Integer numValueOf;
        int iIntValue;
        PixelRequireMaterial pixelRequireMaterial;
        this.isIgnoreCloseMob = true;
        ArrayList<MediaModel> arrayList = this.selectMediaModel;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            z = false;
        } else {
            Iterator<MediaModel> it = arrayList.iterator();
            while (it.hasNext()) {
                if (!it.next().isVideoType()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        ArrayList<MediaModel> arrayList2 = this.selectMediaModel;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            z2 = false;
        } else {
            Iterator<MediaModel> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                MediaModel next = it2.next();
                if (next.isVideoType() && next.getDuration() > 1000) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        ShortVideoContext shortVideoContext2 = this.shortVideoContext;
        if (shortVideoContext2 != null) {
            C0RYO.LIZJ(shortVideoContext2, "album");
        }
        Intent intent = new Intent();
        Bundle arguments = getArguments();
        if (arguments != null) {
            intent.putExtras(arguments);
        }
        if (InfiniJumpCheckerKt.LIZ(z2, this.selectMediaModel, intent, this.shortVideoContext, new MutablePropertyReference0Impl(this) { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.validGoNext.2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Integer.valueOf(((MvChoosePhotoScene) this.receiver).chooseScene);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MvChoosePhotoScene) this.receiver).chooseScene = ((Number) obj).intValue();
            }
        }, getArguments())) {
            AVPerformance.a.start("av_video_infini_edit_first_frame", "Entrance_Album_clickNext");
        } else {
            AVPerformance.a.start("av_video_edit_first_frame", "chooseMediaToEditStart");
        }
        int iLIZIZ = AvAlbumUtilsKt.LIZIZ(this.chooseScene, this.selectMediaModel, null);
        if (!this.mediaProcessImpl.LIZIZ()) {
            setMediaProcessImpl(getAlbumComponentFactory().LIZJ(SceneExtensionsKt.LJ(this), AlsDSLKt.LIZLLL(this).LJFF(), this.chooseScene, iLIZIZ, getAvAlbumModel().x1, getAvAlbumModel().y1, new C2430413(this), this.diContainer, getMChooseMediaViewModel()));
        }
        C1868270ybm.LIZJ.LJIIJ("MvChoosePhotoScene IMediaChosenResultProcess:" + this.mediaProcessImpl);
        assignTarotToChosenResult(this.mediaProcessImpl);
        ShortVideoContext shortVideoContext3 = this.shortVideoContext;
        if (shortVideoContext3 != null) {
            str = shortVideoContext3.F;
        } else {
            str = null;
        }
        EditorMobHelper.LIZLLL(str, this.chooseScene, iLIZIZ, this.selectMediaModel, this.mediaProcessImpl);
        if ((iLIZIZ == 1 || iLIZIZ == 6) && this.selectMediaModel.size() > 1) {
            EditImportModel editImportModel = new EditImportModel();
            editImportModel.setClipSourceType(C677710QbO.LIZJ(z2, z));
            C702560RaN.LJJI(intent, editImportModel);
        }
        RecordInspireModel recordInspireModel = getAvAlbumModel().X4;
        if (!(recordInspireModel instanceof Parcelable)) {
            recordInspireModel = null;
        }
        intent.putExtra("extra_record_inspire_model", (Parcelable) recordInspireModel);
        if (ExtensionKt.LJIIIIZZ(this.chooseScene) && (list = getAvAlbumModel().b5) != null) {
            Iterator<MediaModel> it3 = this.selectMediaModel.iterator();
            while (it3.hasNext()) {
                MediaModel next2 = it3.next();
                if ((next2 instanceof MyMediaModel) && (myMediaModel = (MyMediaModel) next2) != null && (iIntValue = (numValueOf = Integer.valueOf(myMediaModel.c)).intValue()) >= 0 && iIntValue < list.size() && (pixelRequireMaterial = (PixelRequireMaterial) CollectionsKt___CollectionsKt.getOrNull(list, numValueOf.intValue())) != null) {
                    pixelRequireMaterial.setSelected(true);
                }
            }
            intent.putParcelableArrayListExtra("pixel_require_material_data", C567970M9g.LIZ(list));
        }
        if (isCutSameMode() && (interfaceC672930QKy = this.cutSameController) != null) {
            interfaceC672930QKy.LJFF(intent);
        }
        ShortVideoContext shortVideoContext4 = this.shortVideoContext;
        if (shortVideoContext4 != null) {
            if (AlbumExtensionKt.LJFF(getAvAlbumModel()) || AlbumExtensionKt.LJIILIIL(getAvAlbumModel())) {
                getAvAlbumModel();
                ChooseAllFragment chooseAllFragment = this.chooseAllFragment;
                if (chooseAllFragment != null && !chooseAllFragment.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                shortVideoContext4.c5 = z3;
            }
            if (C019O.LIZ()) {
                ArrayList<MediaModel> arrayList3 = this.selectMediaModel;
                ArrayList arrayList4 = new ArrayList();
                Iterator<MediaModel> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    MediaModel next3 = it4.next();
                    String lngLatStr = next3.getLngLatStr();
                    Intrinsics.checkNotNullExpressionValue(lngLatStr, "getLngLatStr(...)");
                    if (lngLatStr.length() > 0) {
                        arrayList4.add(next3);
                    }
                }
                shortVideoContext4.Q = CollectionsKt___CollectionsKt.joinToString$default(arrayList4, ";", null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(22), 30, null);
            }
            EditReportModel editReportModel3 = shortVideoContext4.getEditReportModel();
            if (editReportModel3 != null) {
                enterMethodAlbum = editReportModel3.getEnterMethodAlbum();
            } else {
                enterMethodAlbum = null;
            }
            if (!TextUtils.equals(enterMethodAlbum, "fast_album_slide_up") && (editReportModel2 = shortVideoContext4.getEditReportModel()) != null) {
                editReportModel2.setEnterMethodAlbum("click_album");
            }
            intent.putExtra("key_short_video_context", shortVideoContext4);
            if (InspirationTabAllMaterialsSupportCollection.getEnable() && (str5 = getAvAlbumModel().S4) != null && (shortVideoContext = this.shortVideoContext) != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
                editReportModel.setAigcType(str5);
            }
        }
        if (AlbumExtensionKt.LJIILIIL(getAvAlbumModel())) {
            ShortVideoContext shortVideoContext5 = this.shortVideoContext;
            if (shortVideoContext5 != null) {
                duetContext = shortVideoContext5.b.s;
            } else {
                duetContext = null;
            }
            intent.putExtra("key_upload_duet_context", duetContext);
        }
        ShortVideoContext shortVideoContext6 = this.shortVideoContext;
        if (shortVideoContext6 != null) {
            C0TKI.LIZ(shortVideoContext6, AnchorStage.ON_ALBUM, "mix", null);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("key_choose_scene", this.chooseScene);
        } else {
            i = this.chooseScene;
        }
        intent.putExtra("key_choose_scene", i);
        intent.putExtra("key_choose_media_item_size", getItemCoverWidth());
        intent.putExtra("key_choose_media_data", this.selectMediaModel);
        String str6 = getAvAlbumModel().c;
        String str7 = "";
        if (str6 == null) {
            str6 = "";
        }
        intent.putExtra("shoot_way", str6);
        ShortVideoContext shortVideoContext7 = getAvAlbumModel().b;
        if (shortVideoContext7 != null) {
            i2 = shortVideoContext7.x2;
        } else {
            i2 = -1;
        }
        intent.putExtra("shoot_mode", i2);
        String str8 = getAvAlbumModel().g;
        if (str8 == null) {
            str8 = "";
        }
        intent.putExtra("content_source", str8);
        String str9 = getAvAlbumModel().h;
        if (str9 == null) {
            str9 = "";
        }
        intent.putExtra("content_type", str9);
        String str10 = getAvAlbumModel().i;
        if (str10 == null) {
            str10 = "";
        }
        intent.putExtra("creation_id", str10);
        String str11 = getAvAlbumModel().P3;
        if (str11 == null) {
            str11 = "";
        }
        intent.putExtra("key_extra_string_info", str11);
        intent.putExtra("force_landing_image_mode", this.isForceLandingImageMode);
        intent.putExtra("force_landing_image_mode_can_switch_video", this.forceImageModeCanSwitchVideo);
        intent.putExtra("key_is_switch_cutsame", getAvAlbumModel().H);
        ArrayList<MediaModel> arrayList5 = this.selectMediaModel;
        ArrayList arrayList6 = new ArrayList();
        Iterator<MediaModel> it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            MediaModel next4 = it5.next();
            if (next4.isVideoType()) {
                arrayList6.add(next4);
            }
        }
        if (arrayList6.isEmpty()) {
            str2 = UGCMonitor.TYPE_PHOTO;
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        intent.putExtra("click_content", str2);
        InterfaceC672980QLd interfaceC672980QLd = this.videoTemplateChallengeProcess;
        if (interfaceC672980QLd != null && (bundleLJLJL = interfaceC672980QLd.LJLJL()) != null) {
            intent.putExtras(bundleLJLJL);
        }
        if (AlbumExtensionKt.LJIJI(getAvAlbumModel())) {
            intent.putExtra("key_album_image_compress", AlbumExtensionKt.LJIIL(getAvAlbumModel(), this.videoImageMixedController));
        }
        Anchor anchor = getAvAlbumModel().t4;
        if (!(anchor instanceof Parcelable)) {
            anchor = null;
        }
        intent.putExtra("non_commerce_anchor", (Parcelable) anchor);
        intent.putExtra("shoot_enter_mv_detail_method", getAvAlbumModel().u4);
        ShortVideoContext shortVideoContext8 = this.shortVideoContext;
        if (shortVideoContext8 != null) {
            creation = shortVideoContext8.U6;
        } else {
            creation = null;
        }
        IntentExtKt.putComposerCreationData(intent, creation);
        intent.putExtra("extra_record_perf_data", new RecordPerfData(getCurrentPage(getAvAlbumModel()), Long.valueOf(j)));
        ShootPlaylistAnchorConfig shootPlaylistAnchorConfig = getAvAlbumModel().O4;
        if (!(shootPlaylistAnchorConfig instanceof Parcelable)) {
            shootPlaylistAnchorConfig = null;
        }
        intent.putExtra("extra_shoot_playlist_anchor", (Parcelable) shootPlaylistAnchorConfig);
        intent.putStringArrayListExtra("key_selected_media_path", getAvAlbumModel().p2);
        ShortVideoContext shortVideoContext9 = this.shortVideoContext;
        if (shortVideoContext9 != null) {
            str3 = shortVideoContext9.d5;
        } else {
            str3 = null;
        }
        intent.putExtra("extra_plus_icon_type", str3);
        String str12 = getAvAlbumModel().e5;
        if (str12 != null) {
            str7 = str12;
        }
        intent.putExtra("pass_through_mob_params", str7);
        ShortVideoContext shortVideoContext10 = getAvAlbumModel().b;
        if (shortVideoContext10 != null && (creation2 = shortVideoContext10.U6) != null) {
            bizData = creation2.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
            zIsNewTextMode = bizDataCompat.isNewTextMode();
        } else {
            zIsNewTextMode = false;
        }
        intent.putExtra("has_native_next", zIsNewTextMode);
        ShortVideoContext shortVideoContext11 = this.shortVideoContext;
        if (shortVideoContext11 != null && (extraSession = shortVideoContext11.V3) != null && (str4 = extraSession.a) != null && str4.length() != 0) {
            String str13 = SupportedBusiness.MAIN_BUSINESS.intentKey;
            ShortVideoContext shortVideoContext12 = this.shortVideoContext;
            Intrinsics.checkNotNull(shortVideoContext12);
            intent.putExtra(str13, shortVideoContext12.V3.a);
        }
        String str14 = getAvAlbumModel().L4;
        if (str14 != null) {
            IntentExtKt.putQuickFlashSticker(intent, new QuickFlashStickerConfig(str14, getAvAlbumModel().M4, null, new ArrayList(), new BasicConfig(new NormalizedLocation(0.5f, 0.5f, 1.0f, 0.0f, null, null, null), new GestureSupport(true, true, true, true, 1, null, null), true, false, "", 0.0f, 0, null, null, null, null), C545410LKm.LIZ(getAvAlbumModel().N4), QuickFlashStickerEditType.QUICKFLASHSTICKEREDITTYPE_DEFAULT, null, null, null, null, null));
        }
        this.publishPageChanges = null;
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChosenResult: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.selectMediaModel, null, null, null, 0, null, AFLambdaS358S0000000_6.get$arr$(263), 31, null));
        c1868270ybm.LJIIJJI("MvChoosePhotoScene", StringBuilderCache.release(sb));
        this.mediaProcessImpl.LIZ(intent);
        resetChooseScene();
        SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0QLN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MediaModelObjectPool.a.LIZ();
            }
        }, 1000L);
        AvAlbumMobUtilsKt.LJJIFFI(getAvAlbumModel(), this.firstSelectTime, this.enterPageTime);
    }

    public final void onClickSingleImage(MediaModel mediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        if (mediaModel != null) {
            clickSingleImage(mediaModel, vEVideoFileInfo);
            onChooseUploadContentEvent(mediaModel);
        }
    }

    public final void onChoosePhotoUploadContentEvent(MyMediaModel myMediaModel, MvImageChooseAdapter.ClickFrom clickFrom) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2430301(myMediaModel, clickFrom, null), 2, null);
    }

    public final int calculateMediaSelectCnt(MyMediaModel myMediaModel, boolean z) {
        int size;
        int size2;
        List<MyMediaModel> list;
        List<MyMediaModel> list2 = this.selectPhotoList;
        boolean z2 = false;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        List<MyMediaModel> list3 = this.selectVideoList;
        if (list3 != null) {
            size2 = list3.size();
        } else {
            size2 = 0;
        }
        int i = size + size2;
        List<MyMediaModel> list4 = this.selectPhotoList;
        if ((list4 != null && CollectionsKt___CollectionsKt.contains(list4, myMediaModel)) || ((list = this.selectVideoList) != null && CollectionsKt___CollectionsKt.contains(list, myMediaModel))) {
            z2 = true;
        }
        if (z ^ z2) {
            return i + 1;
        }
        return i;
    }

    public final void detectContent(MyMediaModel myMediaModel, InterfaceC528970Ki4 interfaceC528970Ki4) {
        if (myMediaModel == null) {
            return;
        }
        this.lastClickTime = System.currentTimeMillis();
        MediaCheckHelper mediaCheckHelper = null;
        if (myMediaModel.isVideoType()) {
            MediaCheckHelper mediaCheckHelper2 = this.mediaCheckHelper;
            if (mediaCheckHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCheckHelper");
            } else {
                mediaCheckHelper = mediaCheckHelper2;
            }
            mediaCheckHelper.LJFF(myMediaModel, interfaceC528970Ki4, this.cutSameController, this.videoImageMixedController, this.selectMediaVideoFileInfo, isBubbleStyle(), true);
            return;
        }
        MediaCheckHelper mediaCheckHelper3 = this.mediaCheckHelper;
        if (mediaCheckHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaCheckHelper");
        } else {
            mediaCheckHelper = mediaCheckHelper3;
        }
        mediaCheckHelper.LIZJ(myMediaModel, interfaceC528970Ki4, true);
    }

    public final void internalFinishPage(Context context, boolean z) {
        int i;
        InterfaceC683350QkU interfaceC683350QkU;
        if (this.isRecordTabMode) {
            ObjectContainer objectContainer = this.diContainer;
            if (objectContainer != null && (interfaceC683350QkU = (InterfaceC683350QkU) objectContainer.LJIILIIL(null, InterfaceC683350QkU.class)) != null) {
                interfaceC683350QkU.U20(System.currentTimeMillis(), null, true, false);
                return;
            }
            return;
        }
        if (context instanceof MvChoosePhotoActivity) {
            MvChoosePhotoActivity mvChoosePhotoActivity = (MvChoosePhotoActivity) context;
            mvChoosePhotoActivity.finish();
            if (!z && !isCutSameMode()) {
                if (this.isTransitionHorizontal) {
                    i = R.anim.__res_0x7f010297;
                } else {
                    i = 0;
                }
                mvChoosePhotoActivity.overridePendingTransition(0, i);
                return;
            }
            mvChoosePhotoActivity.overridePendingTransition(0, 0);
            return;
        }
        if (C703150RbK.LIZIZ(C0GY5.LIZIZ(this), PreviewRootScene.class)) {
            C0GY5.LIZIZ(this).onBackPressed();
        }
        if (getAvAlbumModel().a == 25) {
            NavigationScene navigationSceneLIZ = C682030QiM.LIZ(this);
            if (navigationSceneLIZ == null) {
                return;
            }
            navigationSceneLIZ.remove(this);
            return;
        }
        closeChoosePhotoSceneAnim();
    }

    @Override // X.C0GR3
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Scene sceneLLJZIJLIL;
        if (i == 4) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            NavigationScene navigationSceneLIZ = C682030QiM.LIZ(this);
            Scene sceneLLJZIJLIL2 = null;
            if (navigationSceneLIZ != null) {
                sceneLLJZIJLIL = navigationSceneLIZ.LLJZIJLIL();
            } else {
                sceneLLJZIJLIL = null;
            }
            if (Intrinsics.areEqual(sceneLLJZIJLIL, this)) {
                ObjectContainer objectContainerLJFF = AlsDSLKt.LIZLLL(this).LJFF();
                if (objectContainerLJFF != null && getAlbumComponentFactory().LIZ(objectContainerLJFF)) {
                    return true;
                }
                this.mediaProcessImpl.quit();
                AlbumVBoost.LIZ();
                AvAlbumMobUtilsKt.LJJ(this.isIgnoreCloseMob, getAvAlbumModel(), System.currentTimeMillis() - this.enterPageTime, "back_pressed");
                finishPage$default(this, false, 1, null);
                return true;
            }
            NavigationScene navigationSceneLIZ2 = C682030QiM.LIZ(this);
            if (navigationSceneLIZ2 != null) {
                sceneLLJZIJLIL2 = navigationSceneLIZ2.LLJZIJLIL();
            }
            if (sceneLLJZIJLIL2 instanceof C0QMH) {
                return true;
            }
            NavigationScene navigationSceneLIZ3 = C682030QiM.LIZ(this);
            if (navigationSceneLIZ3 != null && navigationSceneLIZ3.onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    private final void assemblePixelPlasticAlumFromBundle(Bundle bundle, AvAlbumModel avAlbumModel) {
        boolean z;
        int size;
        PixelPlasticModel pixelPlasticModel = (PixelPlasticModel) bundle.getParcelable("key_pixel_plastic_model");
        if (pixelPlasticModel != null) {
            avAlbumModel.Z4 = pixelPlasticModel;
            CKGenericTemplateModel cKGenericTemplateModelLJIILLIIL = ExtensionKt.LJIILLIIL(pixelPlasticModel);
            if (cKGenericTemplateModelLJIILLIIL != null) {
                avAlbumModel.a5 = cKGenericTemplateModelLJIILLIIL;
                if (!isMultiImageTempleMode() && !isSingleImageTemplateMode()) {
                    z = true;
                } else {
                    z = false;
                }
                List<PixelRequireMaterial> listLJ = MediaItemUtilsKt.LJ(cKGenericTemplateModelLJIILLIIL, z);
                if (listLJ != null) {
                    if (ExtensionKt.LIZIZ(cKGenericTemplateModelLJIILLIIL)) {
                        C429380Glp.LIZ.getClass();
                        size = 35;
                    } else {
                        size = listLJ.size();
                    }
                    avAlbumModel.b5 = listLJ;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLJ) {
                        if (Intrinsics.areEqual(((PixelRequireMaterial) obj).getAigcCreateRoleType(), "aigc_role")) {
                            arrayList.add(obj);
                        }
                    }
                    int size2 = arrayList.size();
                    int i = size - size2;
                    avAlbumModel.M = i;
                    avAlbumModel.L = listLJ.size() - size2;
                    avAlbumModel.Q = i;
                    boolean zLJIIJJI = ExtensionKt.LJIIJJI(listLJ);
                    avAlbumModel.c5 = zLJIIJJI;
                    if (zLJIIJJI) {
                        avAlbumModel.L = (int) Math.ceil(listLJ.size() * MiniMumMediaCountRateForFlexibleSlotTemplate.count());
                    }
                    if (isMultiImageTempleMode() || isSingleImageTemplateMode()) {
                        avAlbumModel.L = 1;
                    }
                }
            }
        }
        if (ExtensionKt.LIZLLL(getAvAlbumModel().a)) {
            Parcelable parcelable = bundle.getParcelable("key_pixel_plastic_material");
            if (parcelable != null) {
                getAvAlbumModel().b5 = CollectionsKt__CollectionsJVMKt.listOf(parcelable);
            }
            getAvAlbumModel().c5 = ExtensionKt.LJIIJJI(getAvAlbumModel().b5);
        }
    }

    public final void clickSingleImage(MediaModel mediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        if (System.currentTimeMillis() - this.singleClickTime >= 600 && SceneExtensionsKt.LIZ(this) != null && mediaModel.getFileLocalUriPath() != null) {
            this.singleClickTime = System.currentTimeMillis();
            firstSelect();
            if (this.chooseScene == 6) {
                AvAlbumModel avAlbumModel = getAvAlbumModel();
                CustomStickerMobHelper.LIZ(avAlbumModel.c, avAlbumModel.g, avAlbumModel.h, avAlbumModel.i, avAlbumModel.e);
            }
            CreativeMonitorExperiment.LJII("tool_performance_click_single_image", new ALambdaS896S0100000_12(mediaModel, 107));
            this.selectMediaModel.clear();
            this.selectMediaModel.add(mediaModel);
            this.selectMediaVideoFileInfo.clear();
            Tarot tarot = this.tarot;
            if (tarot != null) {
                tarot.LIZIZ();
            }
            if (vEVideoFileInfo != null) {
                this.selectMediaVideoFileInfo.put(mediaModel.getFileLocalUriPath(), vEVideoFileInfo);
            }
            AvAlbumModel avAlbumModel2 = getAvAlbumModel();
            if (!avAlbumModel2.r && !avAlbumModel2.v && !avAlbumModel2.u && !avAlbumModel2.Q4 && !this.configEnableMulti) {
                C673020QLh.LIZ = "click_album_photo";
            }
            C0QQO.LJ(mediaModel, new ALambdaS900S0100000_16(this, 45));
        }
    }

    public final void crop(C0QQ5<C1879630yu6> c0qq5, PixelRequireMaterial pixelRequireMaterial) {
        C1879630yu6 result;
        boolean zLIZIZ;
        if (pixelRequireMaterial.isEnterCutPage() || (result = c0qq5.getResult()) == null) {
            return;
        }
        boolean z = true;
        if (EnableTarotV2.LIZ()) {
            zLIZIZ = c0qq5.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new TarotProcessorScene[]{TarotProcessorScene.ImageExtractFeatureProcessorScene, TarotProcessorScene.VideoExtractFeatureProcessorScene}));
        } else {
            zLIZIZ = c0qq5.LIZIZ(32, TarotProcessorScene.ImageExtractFeatureProcessorScene);
        }
        if (zLIZIZ && !pixelRequireMaterial.isEdit()) {
            if (isMultiImageTempleMode() || isSingleImageTemplateMode()) {
                z = false;
            }
            Pair<Boolean, NPFollowShootParam> pairLIZ = MediaItemUtilsKt.LIZ(pixelRequireMaterial, result, getAvAlbumModel().a5, z);
            if (pairLIZ == null) {
                pairLIZ = TuplesKt.to(Boolean.FALSE, null);
            }
            AvAlbumModel avAlbumModel = getAvAlbumModel();
            boolean zBooleanValue = pairLIZ.getFirst().booleanValue();
            pairLIZ.getSecond();
            result.LIZIZ();
            Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumTemplateHight$$inlined$runOnIOThread$1(null, avAlbumModel, zBooleanValue), 2, null);
        }
    }

    public final void onFinish(boolean z, final long j) {
        Creation creation;
        FlowConfig flowConfig;
        FlowAlbum flowAlbum;
        FlowControl nextFlowControl;
        CapabilityScheduler.requestOptimizedScene(CustomScene.COMMON_TAB_SWITCH, 5000);
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getMain().getImmediate(), null, new C2430311(z, null), 2, null);
        if (!z) {
            TarotV2 tarotV2 = this.tarotV2;
            if (tarotV2 != null) {
                tarotV2.LIZIZ();
            }
            createMediaProcessImplForQuit();
            this.mediaProcessImpl.quit();
            finishPage$default(this, false, 1, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C2430322(null), 3, null);
        if (configMultiSelectButtonChooseSingle() || (!getAvAlbumModel().r && !getAvAlbumModel().v && !getAvAlbumModel().u && !this.configEnableMulti)) {
            ShortVideoContext shortVideoContext = this.shortVideoContext;
            if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (flowConfig = creation.getFlowConfig()) != null && (flowAlbum = flowConfig.getFlowAlbum()) != null && (nextFlowControl = flowAlbum.getNextFlowControl()) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE) && !TextUtils.isEmpty(nextFlowControl.getActionTag())) {
                AlbumComposerFlow albumComposerFlow = getAvAlbumModel().d5;
                if (albumComposerFlow != null) {
                    albumComposerFlow.processFlow(nextFlowControl, new IFlowControlService.AsyncResultCallback() { // from class: X.0QLR
                        @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService.AsyncResultCallback
                        public final void onResult(boolean z2) {
                            if (!z2) {
                                this.LIZ.validGoNext(j);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            validGoNext(j);
            return;
        }
        validGoNext(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onSelectedImage(com.ss.android.ugc.aweme.album.model.MyMediaModel r4, boolean r5) {
        /*
            r3 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r3.mediaSelectCntEvent
            int r0 = r3.calculateMediaSelectCnt(r4, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setValue(r0)
            r3.firstSelect()
            com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel r0 = r3.getMChooseMediaViewModel()
            if (r0 == 0) goto L19
            r0.ql1()
        L19:
            boolean r0 = com.ss.android.ugc.aweme.album.settings.PhotoTabLivePhotoStatic.LIZ()
            r2 = 1
            r1 = 0
            if (r0 == 0) goto L84
            if (r4 == 0) goto L87
            boolean r0 = r4.isLivePhotoType()
            if (r0 != r2) goto L3c
            if (r5 != 0) goto L84
            boolean r0 = r4.z
            if (r0 == 0) goto L3c
            r4.z = r1
            com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel r1 = r3.getMChooseMediaViewModel()
            if (r1 == 0) goto L3c
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
            r1.nl1(r4, r0)
        L3c:
            boolean r0 = r4.isVideoType()
            if (r0 != r2) goto L6f
            com.ss.android.ugc.aweme.album.ui.fragment.ChooseVideoFragment r0 = r3.chooseVideoFragment
            if (r0 == 0) goto L49
            r0.KV(r4, r5)
        L49:
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r3.getAvAlbumModel()
            boolean r0 = com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt.LJIJJLI(r0)
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.album.ui.fragment.ChooseRecommendFragment r0 = r3.chooseRecommendFragment
            if (r0 == 0) goto L5a
            r0.KV(r4, r5)
        L5a:
            com.ss.android.ugc.aweme.album.als.eventDispatch.AlbumEventApiComponent r0 = r3.albumEventApi
            if (r0 == 0) goto L61
            r0.aq0(r4, r5)
        L61:
            X.0QKx r0 = r3.videoImageMixedController
            if (r0 == 0) goto L8f
            if (r4 == 0) goto L6a
            r4.isVideoType()
        L6a:
            int r0 = r0.LJIILIIL(r4, r5)
            return r0
        L6f:
            boolean r0 = r4.isLivePhotoType()
            if (r0 != r2) goto L87
            com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment r0 = r3.choosePhotoFragment
            if (r0 == 0) goto L7c
            r0.KV(r4, r5)
        L7c:
            com.ss.android.ugc.aweme.album.ui.ChooseLivePhotoFragment r0 = r3.chooseLivePhotoFragment
            if (r0 == 0) goto L49
            r0.KV(r4, r5)
            goto L49
        L84:
            if (r4 == 0) goto L87
            goto L3c
        L87:
            com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment r0 = r3.choosePhotoFragment
            if (r0 == 0) goto L49
            r0.KV(r4, r5)
            goto L49
        L8f:
            java.util.ArrayList<com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> r0 = r3.selectMediaModel
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.onSelectedImage(com.ss.android.ugc.aweme.album.model.MyMediaModel, boolean):int");
    }

    @Override // com.bytedance.scene.Scene
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_album_first_frame", "scene_on_view_created", null, 4, null);
        initData();
        AVPerformance.a.step(new AlbumPerfMonitor(getAvAlbumModel()), "MvChoosePhotoScene#onViewCreatedStart");
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoScene:onViewCreated");
        if (EnableTarotV2.LIZ()) {
            String str = getAvAlbumModel().i;
            Intrinsics.checkNotNull(str);
            Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            C0REM c0rem = new C0REM();
            c0rem.LIZJ(getAvAlbumModel().f8569m);
            c0rem.LIZLLL(getAvAlbumModel().n);
            this.tarotV2 = C0QZ8.LIZIZ(str, contextRequireSceneContext, c0rem, Integer.valueOf(this.chooseScene), getAvAlbumModel().b4, Boolean.valueOf(AlbumExtensionKt.LJII(getAvAlbumModel())));
        } else {
            String str2 = getAvAlbumModel().i;
            Intrinsics.checkNotNull(str2);
            Context contextRequireSceneContext2 = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
            this.tarot = C676230QXq.LIZIZ(str2, contextRequireSceneContext2, Integer.valueOf(this.chooseScene), getAvAlbumModel().b4, Boolean.valueOf(AlbumExtensionKt.LJII(getAvAlbumModel())));
        }
        initViewModelAndScene();
        initView();
        initPullLayout();
        initCurrentItem();
        ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
        if (mChooseMediaViewModel != null) {
            mChooseMediaViewModel.ml1(this, new ALambdaS847S0100000_16(this, 112));
        }
        ChooseMediaViewModel mChooseMediaViewModel2 = getMChooseMediaViewModel();
        if (mChooseMediaViewModel2 != null) {
            mChooseMediaViewModel2.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.onViewCreated.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getEditMediaModelState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 75));
        }
        getChooseMediaViewModel().q.observe(this, new C526120KdT(new ALambdaS900S0100000_16(this, 76)));
    }

    public final void openVideoCutPage(final MyMediaModel myMediaModel, final PixelRequireMaterial pixelRequireMaterial) {
        String strLIZLLL;
        String template_id;
        int i;
        int i2 = 1;
        pixelRequireMaterial.setEnterCutPage(true);
        if (!pixelRequireMaterial.isEdit()) {
            pixelRequireMaterial.getMob().setSlotEdit(true);
        }
        final Intent intent = new Intent();
        intent.putExtra("pixel_media_item_index", myMediaModel.c);
        String str = getAvAlbumModel().i;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        intent.putExtra("creation_id", str);
        CKGenericTemplateModel cKGenericTemplateModel = getAvAlbumModel().a5;
        if (cKGenericTemplateModel == null || (strLIZLLL = GenericTemplateExtKt.LIZLLL((int) cKGenericTemplateModel.getType(), MobMvTypeUnifiedSwitch.LIZ())) == null) {
            strLIZLLL = "";
        }
        intent.putExtra("mv_type", strLIZLLL);
        CKGenericTemplateModel cKGenericTemplateModel2 = getAvAlbumModel().a5;
        if (cKGenericTemplateModel2 == null || (template_id = cKGenericTemplateModel2.getTemplate_id()) == null) {
            template_id = "";
        }
        intent.putExtra("mv_id", template_id);
        String str3 = getAvAlbumModel().c;
        if (str3 != null) {
            str2 = str3;
        }
        intent.putExtra("shoot_way", str2);
        if (myMediaModel.isLivePhotoType() && EnableGenericTemplateSupportLivePhoto.LIZ()) {
            Tarot tarot = this.tarot;
            if (tarot != null) {
                Uri uri = Uri.parse(myMediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                if (myMediaModel.isVideoType()) {
                    i = 2;
                } else {
                    i = 1;
                }
                tarot.LIZ(i, uri);
            }
            Tarot tarot2 = this.tarot;
            if (tarot2 != null) {
                Uri uri2 = Uri.parse(myMediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                C0QQ5<C1879630yu6> c0qq5LIZJ = tarot2.LIZJ(uri2);
                if (c0qq5LIZJ != null) {
                    c0qq5LIZJ.LIZJ(new InterfaceC1880400yvL<C1879630yu6>() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.openVideoCutPage.1
                        @Override // X.InterfaceC1880400yvL
                        public final void LIZ(AbstractC1880370yvI observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LIZIZ(C0QQ5<C1879630yu6> observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LIZJ(C0QQ5<C1879630yu6> observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LIZLLL(AbstractC1880370yvI observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LJ(C0QQ5<C1879630yu6> observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LJFF(C0QQ5<C1879630yu6> observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                            ThreadExtensionKt.LIZLLL(0L, new ALambdaS51S0500000_16((C0QQ5) observable, (C0QQ5<C1879630yu6>) myMediaModel, (MyMediaModel) pixelRequireMaterial, (PixelRequireMaterial) intent, (Intent) this, (MvChoosePhotoScene) 0));
                        }
                    });
                }
            }
            TarotV2 tarotV2 = this.tarotV2;
            if (tarotV2 != null) {
                Uri uri3 = Uri.parse(myMediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                if (myMediaModel.isVideoType()) {
                    i2 = 2;
                }
                tarotV2.LIZ(i2, uri3);
            }
            TarotV2 tarotV22 = this.tarotV2;
            if (tarotV22 != null) {
                Uri uri4 = Uri.parse(myMediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri4, "parse(...)");
                C0QQ5<C1879630yu6> c0qq5LIZJ2 = tarotV22.LIZJ(uri4);
                if (c0qq5LIZJ2 != null) {
                    c0qq5LIZJ2.LJFF(this, new InterfaceC1880400yvL<C1879630yu6>() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.openVideoCutPage.2
                        @Override // X.InterfaceC1880400yvL
                        public final void LIZ(AbstractC1880370yvI observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LIZIZ(C0QQ5<C1879630yu6> observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LIZJ(C0QQ5<C1879630yu6> observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LIZLLL(AbstractC1880370yvI observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LJ(C0QQ5<C1879630yu6> observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LJFF(C0QQ5<C1879630yu6> observable) {
                            Intrinsics.checkNotNullParameter(observable, "observable");
                            ThreadExtensionKt.LIZLLL(0L, new ALambdaS51S0500000_16((C0QQ5) observable, (C0QQ5<C1879630yu6>) myMediaModel, (MyMediaModel) pixelRequireMaterial, (PixelRequireMaterial) intent, (Intent) this, (MvChoosePhotoScene) 1));
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        intent.putExtra("pixel_media_item", (Parcelable) ExtensionKt.LJIILIIL(myMediaModel, pixelRequireMaterial, null));
        C0RZF c0rzfLIZ = C756900Tfp.LIZ();
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        c0rzfLIZ.LJIIIIZZ(activityRequireActivity, intent);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void chooseVideoMediaEvent(MyMediaModel myMediaModel, List<MyMediaModel> list, MvImageChooseAdapter.ClickFrom clickFrom) {
        Ref.LongRef longRef = new Ref.LongRef();
        if (list != null && (!list.isEmpty())) {
            Iterator<MyMediaModel> it = list.iterator();
            while (it.hasNext()) {
                longRef.element += it.next().getDuration();
            }
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass3(myMediaModel, clickFrom, longRef, null), 2, null);
    }

    public final void enterPreviewScene(final MyMediaModel previewMedia, final int i, final boolean z) {
        AVMediaChooseBaseFragment aVMediaChooseBaseFragmentCurrentFragment;
        List<MyMediaModel> listLJIIZILJ;
        ChooseMediaViewModel mChooseMediaViewModel;
        View view;
        Intrinsics.checkNotNullParameter(previewMedia, "previewMedia");
        this.lastClickTime = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT >= 26 && (view = this.rootView) != null) {
            view.setImportantForAccessibility(4);
        }
        InterfaceC672920QKx interfaceC672920QKx = this.videoImageMixedController;
        String string = null;
        if (interfaceC672920QKx != null && (listLJIIZILJ = interfaceC672920QKx.LJIIZILJ()) != null && (mChooseMediaViewModel = getMChooseMediaViewModel()) != null) {
            mChooseMediaViewModel.sl1(null);
            mChooseMediaViewModel.tl1(null);
            mChooseMediaViewModel.ul1(new ArrayList<>());
            mChooseMediaViewModel.Cl1(listLJIIZILJ);
        }
        if (isXiguaLongVideoMode()) {
            this.enterPreviewStartTime = System.currentTimeMillis();
            try {
                CreativeMonitorExperiment.LJI("micro_app_enter_preview_page", getAvAlbumModel().P3, AFLambdaS371S0000000_16.get$arr$(21));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.mvc3", "enpre4sce", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        PreviewRootScene.W = new C0QOO() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.enterPreviewScene.3
            @Override // X.C0QOO
            public final boolean LIZ() {
                return z;
            }

            @Override // X.C0QOO
            public final int getPreviewType() {
                return i;
            }

            @Override // X.C0QOO
            public final int LIZJ() {
                return previewMedia.e;
            }

            @Override // X.C0QOO
            public final AvAlbumModel getAvAlbumModel() {
                return MvChoosePhotoScene.this.getAvAlbumModel();
            }

            @Override // X.C0QOO
            public final View X1() {
                AVMediaChooseBaseFragment aVMediaChooseBaseFragmentCurrentFragment2;
                RecyclerView.LayoutManager layoutManager;
                MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                ViewPager viewPager = mvChoosePhotoScene.viewPager;
                if (viewPager == null || (aVMediaChooseBaseFragmentCurrentFragment2 = mvChoosePhotoScene.currentFragment(viewPager.getCurrentItem())) == null) {
                    return null;
                }
                int i2 = MvChoosePhotoScene.this.previewIndex;
                RecyclerView recyclerView = aVMediaChooseBaseFragmentCurrentFragment2.h;
                if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
                    return null;
                }
                return layoutManager.findViewByPosition(i2);
            }

            @Override // X.C0QOO
            public final void LIZIZ() {
                Creation creation;
                AlbumComposer album;
                Activity activity;
                Window window;
                MvChoosePhotoScene mvChoosePhotoScene = MvChoosePhotoScene.this;
                VideoImageMixedView videoImageMixedView = null;
                mvChoosePhotoScene.onImageCountChanged = null;
                if (mvChoosePhotoScene.isXiguaLongVideoMode()) {
                    MvChoosePhotoScene mvChoosePhotoScene2 = MvChoosePhotoScene.this;
                    try {
                        CreativeMonitorExperiment.LJI("micro_app_exit_preview_page", mvChoosePhotoScene2.getAvAlbumModel().P3, new ALambdaS900S0100000_16(mvChoosePhotoScene2, 49));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.al.MvChoosePhotoScene$enterPreviewScene$3", "onPreviewExit", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                View view2 = MvChoosePhotoScene.this.rootView;
                if (view2 != null) {
                    view2.setImportantForAccessibility(1);
                }
                MvChoosePhotoScene.this.changeAlbumSceneAccessibility(true);
                ShortVideoContext shortVideoContext = MvChoosePhotoScene.this.shortVideoContext;
                if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (album = creation.getAlbum()) != null && Intrinsics.areEqual(album.isFullScreenShow(), Boolean.TRUE) && (activity = MvChoosePhotoScene.this.getActivity()) != null && (window = activity.getWindow()) != null) {
                    window.setStatusBarColor(-1);
                }
                Boolean bool = MvChoosePhotoScene.this.getAvAlbumModel().G2;
                if (bool != null) {
                    MvChoosePhotoScene mvChoosePhotoScene3 = MvChoosePhotoScene.this;
                    boolean zBooleanValue = bool.booleanValue();
                    InterfaceC672920QKx interfaceC672920QKx2 = mvChoosePhotoScene3.videoImageMixedController;
                    Intrinsics.checkNotNull(interfaceC672920QKx2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController");
                    VideoImageMixedView videoImageMixedView2 = ((VideoImageMixedController) interfaceC672920QKx2).LJI;
                    if (videoImageMixedView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    } else {
                        videoImageMixedView = videoImageMixedView2;
                    }
                    videoImageMixedView.LJFF(zBooleanValue);
                }
                InterfaceC672920QKx interfaceC672920QKx3 = MvChoosePhotoScene.this.videoImageMixedController;
                if (interfaceC672920QKx3 != null) {
                    interfaceC672920QKx3.LJIIJ(false);
                }
            }

            @Override // X.C0QOO
            public final void LIZLLL(Function1<? super Integer, Unit> function1) {
                MvChoosePhotoScene.this.onImageCountChanged = function1;
            }
        };
        PreviewRootScene previewRootScene = new PreviewRootScene();
        previewRootScene.H = getHostLifecycleProvider().LIZIZ();
        Pair[] pairArr = new Pair[2];
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("key_ban_preview_smart_video_condition");
        }
        pairArr[0] = TuplesKt.to("key_ban_preview_smart_video_condition", string);
        pairArr[1] = TuplesKt.to("key_choose_media_view_model_tag", getChooseMediaViewModelTag());
        push(previewRootScene, false, MapsKt__MapsKt.mapOf(pairArr));
        changeAlbumSceneAccessibility(false);
        ViewPager viewPager = this.viewPager;
        if (viewPager != null && (aVMediaChooseBaseFragmentCurrentFragment = currentFragment(viewPager.getCurrentItem())) != null) {
            aVMediaChooseBaseFragmentCurrentFragment.UV();
        }
        AlbumEventApiComponent albumEventApiComponent = this.albumEventApi;
        if (albumEventApiComponent != null) {
            albumEventApiComponent.s0();
        }
        InterfaceC672920QKx interfaceC672920QKx2 = this.videoImageMixedController;
        if (interfaceC672920QKx2 != null) {
            interfaceC672920QKx2.LJIIJ(true);
        }
        AvAlbumMobUtilsKt.LJIJJLI(getAvAlbumModel(), previewMedia);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2RequireActivity).LLIIZ(this);
            ComponentCallbacks2 componentCallbacks2RequireActivity2 = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity2, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2RequireActivity2).LJJLIL(this);
        } else if (getRecordLogicCallbackApi() instanceof C0GX3) {
            InterfaceC688550Qss recordLogicCallbackApi = getRecordLogicCallbackApi();
            if ((recordLogicCallbackApi instanceof C0GX3) && recordLogicCallbackApi != null) {
                recordLogicCallbackApi.LLIIZ(this);
                recordLogicCallbackApi.LJJLIL(this);
            }
        }
        EventBus.getDefault().register(this);
        AVPerformanceMonitor.a.LJFF("album");
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoScene:onCreateView");
        if (requireActivity() instanceof C0QLV) {
            ComponentCallbacks2 componentCallbacks2RequireActivity3 = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            View viewLIZ = ((C0QLV) componentCallbacks2RequireActivity3).getInflater().LIZ(getLayoutResourceId());
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutResourceId(), container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void onSelectedImageCountChanged(MyMediaModel myMediaModel, List<MyMediaModel> list, MvImageChooseAdapter.ClickFrom clickFrom) {
        int size;
        int i;
        int i2;
        int size2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (this.lastPhotoCount + this.lastVideoCount < size) {
            if (list != null && list.get(CollectionsKt__CollectionsKt.getLastIndex(list)).isVideoType()) {
                chooseVideoMediaEvent(myMediaModel, list, clickFrom);
            } else {
                onChoosePhotoUploadContentEvent(myMediaModel, clickFrom);
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            i = 0;
            i2 = 0;
            for (MyMediaModel myMediaModel2 : list) {
                if (myMediaModel2.isVideoType()) {
                    i++;
                    arrayList2.add(myMediaModel2);
                } else {
                    i2++;
                    arrayList.add(myMediaModel2);
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        this.lastPhotoCount = i2;
        this.lastVideoCount = i;
        this.selectPhotoList = arrayList;
        this.selectVideoList = arrayList2;
        ChooseMediaViewModel mChooseMediaViewModel = getMChooseMediaViewModel();
        if (mChooseMediaViewModel != null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new MvChoosePhotoScene$onSelectedImageCountChanged$2$1(mChooseMediaViewModel, this.lastPhotoCount + this.lastVideoCount, null), 3, null);
        }
        Function1<? super Integer, Unit> function1 = this.onImageCountChanged;
        if (function1 != null) {
            if (list != null) {
                size2 = list.size();
            }
            function1.invoke(Integer.valueOf(size2));
        }
        updatePreviewBtnState();
    }

    public final void push(Scene scene, boolean z, Map<String, ? extends Object> otherArguments) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(otherArguments, "otherArguments");
        Intrinsics.checkNotNullParameter(this, "<this>");
        NavigationScene navigationSceneLIZ = C682030QiM.LIZ(this);
        if (navigationSceneLIZ != null && C703150RbK.LIZIZ(navigationSceneLIZ, scene.getClass())) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_short_video_context", this.shortVideoContext);
        for (Map.Entry<String, ? extends Object> entry : otherArguments.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                if (value instanceof Integer) {
                    bundle.putInt(entry.getKey(), ((Number) value).intValue());
                } else if (value instanceof Float) {
                    bundle.putFloat(entry.getKey(), ((Number) value).floatValue());
                } else if (value instanceof Double) {
                    bundle.putDouble(entry.getKey(), ((Number) value).doubleValue());
                } else if (value instanceof Long) {
                    bundle.putLong(entry.getKey(), ((Number) value).longValue());
                } else if (value instanceof Boolean) {
                    bundle.putBoolean(entry.getKey(), ((Boolean) value).booleanValue());
                } else if (value instanceof String) {
                    bundle.putString(entry.getKey(), (String) value);
                } else {
                    bundle.putString(entry.getKey(), value.toString());
                }
            }
        }
        bundle.setClassLoader(scene.getClass().getClassLoader());
        scene.setArguments(bundle);
        C2268861DkX c2268861DkX = new C2268861DkX();
        if (!z) {
            c2268861DkX.LIZJ = new C2275051DuW();
        }
        c2268861DkX.LIZ = true;
        C2268891Dka c2268891DkaLIZ = c2268861DkX.LIZ();
        Intrinsics.checkNotNullExpressionValue(c2268891DkaLIZ, "build(...)");
        NavigationScene navigationSceneLIZ2 = C682030QiM.LIZ(this);
        if (navigationSceneLIZ2 != null) {
            navigationSceneLIZ2.LLLILZLLLI(scene, c2268891DkaLIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Boolean] */
    @Override // X.C0GR4
    public boolean onActivityResult(int i, int i2, Intent intent) {
        MediaItem mediaItem;
        PixelRequireMaterial pixelRequireMaterial;
        List<MyMediaModel> listLJIIZILJ;
        MyMediaModel myMediaModel;
        ChooseMediaViewModel mChooseMediaViewModel;
        PublishPageChanges publishPageChanges = null;
        CutSameCompressExtraData cutSameCompressExtraData = null;
        MediaItem mediaItem2 = null;
        publishPageChanges = null;
        if (isCutSameMode()) {
            ShortVideoContext shortVideoContext = this.shortVideoContext;
            if (shortVideoContext != null) {
                String musicPath = shortVideoContext.getMusicPath();
                String str = shortVideoContext.d;
                InteractStickerStruct interactStickerStruct = shortVideoContext.v;
                String str2 = shortVideoContext.F;
                Intrinsics.checkNotNullExpressionValue(str2, "getCreationId(...)");
                cutSameCompressExtraData = new CutSameCompressExtraData(musicPath, str, interactStickerStruct, str2);
            }
            InterfaceC672930QKy interfaceC672930QKy = this.cutSameController;
            if (interfaceC672930QKy != null) {
                interfaceC672930QKy.LJ(intent, requireActivity(), i, i2, cutSameCompressExtraData, this.selectMediaModel);
            }
            return true;
        }
        if (i2 == -1 && i == 12350 && ExtensionKt.LJIIIIZZ(this.chooseScene) && EnableGenericTemplateEditSupportAlbum.LIZ()) {
            if (intent != null) {
                mediaItem = (MediaItem) intent.getParcelableExtra("pixel_media_item");
            } else {
                mediaItem = null;
            }
            if (mediaItem instanceof MediaItem) {
                mediaItem2 = mediaItem;
            }
            if (intent != null) {
                int intExtra = intent.getIntExtra("pixel_media_item_index", -1);
                List<PixelRequireMaterial> list = getAvAlbumModel().b5;
                if (list != null && (pixelRequireMaterial = (PixelRequireMaterial) CollectionsKt___CollectionsKt.getOrNull(list, intExtra)) != null && mediaItem2 != null) {
                    pixelRequireMaterial.setEdit(true);
                    pixelRequireMaterial.setSourceStartTime(mediaItem2.getSourceStartTime());
                    pixelRequireMaterial.setCrop(mediaItem2.getCrop());
                    LivePhotoInfo livePhotoInfo = mediaItem2.getLivePhotoInfo();
                    if (livePhotoInfo != null) {
                        pixelRequireMaterial.setLiveMode(Boolean.valueOf(livePhotoInfo.isLiveMode()));
                        InterfaceC672920QKx interfaceC672920QKx = this.videoImageMixedController;
                        if (interfaceC672920QKx != null && (listLJIIZILJ = interfaceC672920QKx.LJIIZILJ()) != null && (myMediaModel = (MyMediaModel) CollectionsKt___CollectionsKt.getOrNull(listLJIIZILJ, intExtra)) != null && (mChooseMediaViewModel = getMChooseMediaViewModel()) != null) {
                            mChooseMediaViewModel.ol1(myMediaModel, intExtra, livePhotoInfo.isLiveMode());
                        }
                    }
                }
            }
            return true;
        }
        if (i == this.startActivityRequestCode) {
            int i3 = this.chooseScene;
            if ((i3 == 4 || i3 == 43 || i3 == 28 || i3 == 6) && i2 != -1) {
                return true;
            }
            requireActivity().setResult(i2, intent);
            requireActivity().finish();
        }
        ShortVideoContext shortVideoContext2 = this.shortVideoContext;
        if ((shortVideoContext2 != null && C701330RWe.LJJJJI(shortVideoContext2)) || i == 110 || i == 12345) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            return false;
        }
        this.publishPageChanges = null;
        if (i == 12349) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("creation_model_creation_id");
                if (stringExtra != null && stringExtra.length() != 0) {
                    CreationData creationData = (CreationData) C761880Tnr.LIZ().LIZ(stringExtra, C672990QLe.LIZ).LIZ(CreationData.class);
                    if (creationData != null) {
                        this.publishPageChanges = new PublishPageChanges(creationData.getPublishModel(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), new EditShareModel(), null, creationData.getEditorData().getAudioData().getMusic(), null, null, null, null, null);
                    }
                } else if (intent != null) {
                    publishPageChanges = (PublishPageChanges) intent.getParcelableExtra("extra_publish_data_changes");
                }
            }
            this.publishPageChanges = publishPageChanges;
            return true;
        }
        return true;
    }

    private final Intent editIntent(int i, boolean z, boolean z2) {
        int i2;
        String str;
        Creation creation;
        String title;
        String text;
        AVMusic aVMusic;
        String title2;
        String text2;
        ShortVideoContext shortVideoContext;
        PublishModel publishModel;
        PublishModel publishModel2;
        PublishModel publishModel3;
        PublishModel publishModel4;
        PublishModel publishModel5;
        PublishModel publishModel6;
        PublishModel publishModel7;
        ExtraSession extraSession;
        String str2;
        Bundle bundleLJLJL;
        DuetContext duetContext;
        boolean z3;
        String enterMethodAlbum;
        EditReportModel editReportModel;
        InterfaceC672930QKy interfaceC672930QKy;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intent intent = new Intent();
        Bundle arguments = getArguments();
        if (arguments != null) {
            intent.putExtras(arguments);
        }
        if ((i == 1 || i == 6) && this.selectMediaModel.size() > 1) {
            EditImportModel editImportModel = new EditImportModel();
            editImportModel.setClipSourceType(C677710QbO.LIZJ(z, z2));
            C702560RaN.LJJI(intent, editImportModel);
        }
        if (isCutSameMode() && (interfaceC672930QKy = this.cutSameController) != null) {
            interfaceC672930QKy.LJFF(intent);
        }
        ShortVideoContext shortVideoContext2 = this.shortVideoContext;
        if (shortVideoContext2 != null) {
            if (AlbumExtensionKt.LJFF(getAvAlbumModel()) || AlbumExtensionKt.LJIILIIL(getAvAlbumModel())) {
                getAvAlbumModel();
                ChooseAllFragment chooseAllFragment = this.chooseAllFragment;
                if (chooseAllFragment != null && !chooseAllFragment.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                shortVideoContext2.c5 = z3;
            }
            if (C019O.LIZ()) {
                ArrayList<MediaModel> arrayList = this.selectMediaModel;
                ArrayList arrayList2 = new ArrayList();
                Iterator<MediaModel> it = arrayList.iterator();
                while (it.hasNext()) {
                    MediaModel next = it.next();
                    String lngLatStr = next.getLngLatStr();
                    Intrinsics.checkNotNullExpressionValue(lngLatStr, "getLngLatStr(...)");
                    if (lngLatStr.length() > 0) {
                        arrayList2.add(next);
                    }
                }
                shortVideoContext2.Q = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, ";", null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(20), 30, null);
            }
            EditReportModel editReportModel2 = shortVideoContext2.getEditReportModel();
            if (editReportModel2 != null) {
                enterMethodAlbum = editReportModel2.getEnterMethodAlbum();
            } else {
                enterMethodAlbum = null;
            }
            if (!TextUtils.equals(enterMethodAlbum, "fast_album_slide_up") && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
                editReportModel.setEnterMethodAlbum("click_album");
            }
            intent.putExtra("key_short_video_context", shortVideoContext2);
        }
        if (AlbumExtensionKt.LJIILIIL(getAvAlbumModel())) {
            ShortVideoContext shortVideoContext3 = this.shortVideoContext;
            if (shortVideoContext3 != null) {
                duetContext = shortVideoContext3.b.s;
            } else {
                duetContext = null;
            }
            intent.putExtra("key_upload_duet_context", duetContext);
        }
        ShortVideoContext shortVideoContext4 = this.shortVideoContext;
        if (shortVideoContext4 != null) {
            C0TKI.LIZ(shortVideoContext4, AnchorStage.ON_ALBUM, "mix", null);
        }
        intent.putExtra("key_choose_media_item_size", getItemCoverWidth());
        intent.putExtra("key_choose_media_data", this.selectMediaModel);
        String str3 = getAvAlbumModel().c;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        intent.putExtra("shoot_way", str3);
        ShortVideoContext shortVideoContext5 = getAvAlbumModel().b;
        if (shortVideoContext5 != null) {
            i2 = shortVideoContext5.x2;
        } else {
            i2 = -1;
        }
        intent.putExtra("shoot_mode", i2);
        String str5 = getAvAlbumModel().g;
        if (str5 == null) {
            str5 = "";
        }
        intent.putExtra("content_source", str5);
        String str6 = getAvAlbumModel().h;
        if (str6 == null) {
            str6 = "";
        }
        intent.putExtra("content_type", str6);
        String str7 = getAvAlbumModel().i;
        if (str7 == null) {
            str7 = "";
        }
        intent.putExtra("creation_id", str7);
        String str8 = getAvAlbumModel().P3;
        if (str8 == null) {
            str8 = "";
        }
        intent.putExtra("key_extra_string_info", str8);
        intent.putExtra("force_landing_image_mode", this.isForceLandingImageMode);
        intent.putExtra("force_landing_image_mode_can_switch_video", this.forceImageModeCanSwitchVideo);
        intent.putExtra("key_is_switch_cutsame", getAvAlbumModel().H);
        ArrayList<MediaModel> arrayList3 = this.selectMediaModel;
        ArrayList arrayList4 = new ArrayList();
        Iterator<MediaModel> it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            MediaModel next2 = it2.next();
            if (next2.isVideoType()) {
                arrayList4.add(next2);
            }
        }
        if (arrayList4.isEmpty()) {
            str = UGCMonitor.TYPE_PHOTO;
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        intent.putExtra("click_content", str);
        InterfaceC672980QLd interfaceC672980QLd = this.videoTemplateChallengeProcess;
        if (interfaceC672980QLd != null && (bundleLJLJL = interfaceC672980QLd.LJLJL()) != null) {
            intent.putExtras(bundleLJLJL);
        }
        if (AlbumExtensionKt.LJIJI(getAvAlbumModel())) {
            intent.putExtra("key_album_image_compress", AlbumExtensionKt.LJIIL(getAvAlbumModel(), this.videoImageMixedController));
        }
        Anchor anchor = getAvAlbumModel().t4;
        if (!(anchor instanceof Parcelable)) {
            anchor = null;
        }
        intent.putExtra("non_commerce_anchor", (Parcelable) anchor);
        intent.putExtra("shoot_enter_mv_detail_method", getAvAlbumModel().u4);
        ShortVideoContext shortVideoContext6 = this.shortVideoContext;
        if (shortVideoContext6 != null) {
            creation = shortVideoContext6.U6;
        } else {
            creation = null;
        }
        IntentExtKt.putComposerCreationData(intent, creation);
        intent.putExtra("extra_record_perf_data", new RecordPerfData(getCurrentPage(getAvAlbumModel()), Long.valueOf(jCurrentTimeMillis)));
        ShootPlaylistAnchorConfig shootPlaylistAnchorConfig = getAvAlbumModel().O4;
        if (!(shootPlaylistAnchorConfig instanceof Parcelable)) {
            shootPlaylistAnchorConfig = null;
        }
        intent.putExtra("extra_shoot_playlist_anchor", (Parcelable) shootPlaylistAnchorConfig);
        intent.putStringArrayListExtra("key_selected_media_path", getAvAlbumModel().p2);
        ShortVideoContext shortVideoContext7 = this.shortVideoContext;
        if (shortVideoContext7 != null && (extraSession = shortVideoContext7.V3) != null && (str2 = extraSession.a) != null && str2.length() != 0) {
            String str9 = SupportedBusiness.MAIN_BUSINESS.intentKey;
            ShortVideoContext shortVideoContext8 = this.shortVideoContext;
            Intrinsics.checkNotNull(shortVideoContext8);
            intent.putExtra(str9, shortVideoContext8.V3.a);
        }
        PublishPageChanges publishPageChanges = this.publishPageChanges;
        if (publishPageChanges != null && (publishModel7 = publishPageChanges.a) != null) {
            title = publishModel7.getTitle();
        } else {
            title = null;
        }
        intent.putExtra("extra_last_publish_title", title);
        PublishPageChanges publishPageChanges2 = this.publishPageChanges;
        if (publishPageChanges2 != null && (publishModel6 = publishPageChanges2.a) != null) {
            text = publishModel6.getText();
        } else {
            text = null;
        }
        intent.putExtra("extra_last_publish_text", text);
        PublishPageChanges publishPageChanges3 = this.publishPageChanges;
        if (publishPageChanges3 != null) {
            aVMusic = publishPageChanges3.C;
        } else {
            aVMusic = null;
        }
        intent.putExtra("extra_last_publish_music", aVMusic);
        ShortVideoContext shortVideoContext9 = this.shortVideoContext;
        if (shortVideoContext9 != null && (publishModel5 = shortVideoContext9.getPublishModel()) != null) {
            publishModel5.setText(null);
        }
        ShortVideoContext shortVideoContext10 = this.shortVideoContext;
        if (shortVideoContext10 != null && (publishModel4 = shortVideoContext10.getPublishModel()) != null) {
            publishModel4.setTitle(null);
        }
        if (this.chooseScene != 100) {
            IAVPublishService iAVPublishServicePublishService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
            PublishPageChanges publishPageChanges4 = this.publishPageChanges;
            if (publishPageChanges4 != null && (publishModel3 = publishPageChanges4.a) != null) {
                title2 = publishModel3.getTitle();
            } else {
                title2 = null;
            }
            PublishPageChanges publishPageChanges5 = this.publishPageChanges;
            if (publishPageChanges5 != null && (publishModel2 = publishPageChanges5.a) != null) {
                text2 = publishModel2.getText();
            } else {
                text2 = null;
            }
            String strMixCaption = iAVPublishServicePublishService.mixCaption(title2, text2);
            if (!TextUtils.isEmpty(strMixCaption) && (shortVideoContext = this.shortVideoContext) != null && (publishModel = shortVideoContext.getPublishModel()) != null) {
                publishModel.setText(strMixCaption);
            }
        }
        intent.putExtra("extra_from_note_click", true);
        String str10 = getAvAlbumModel().e5;
        if (str10 != null) {
            str4 = str10;
        }
        intent.putExtra("pass_through_mob_params", str4);
        this.publishPageChanges = null;
        return intent;
    }

    public static /* synthetic */ void finishPage$default(MvChoosePhotoScene mvChoosePhotoScene, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            mvChoosePhotoScene.finishPage(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishPage");
    }

    public static /* synthetic */ void onFinish$default(MvChoosePhotoScene mvChoosePhotoScene, boolean z, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = System.currentTimeMillis();
            }
            mvChoosePhotoScene.onFinish(z, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFinish");
    }

    public final void mobPixelPlasticPerformance(final AvAlbumModel avAlbumModel, final PixelPlasticModel pixelPlasticModel, final CKGenericTemplateModel cKGenericTemplateModel, final boolean z, final long j, final String str) {
        CreativeMonitorExperiment.LJII("tools_template_enter_alum_performance", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.MvChoosePhotoScene.mobPixelPlasticPerformance.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Object objValueOf;
                String template_id;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", avAlbumModel.i);
                creativeMobEvent.appendParam("enter_from", avAlbumModel.d);
                creativeMobEvent.appendParam("shoot_way", avAlbumModel.c);
                creativeMobEvent.appendParam("mv_source", pixelPlasticModel.getContextModel().getMvSource().getName());
                CKGenericTemplateModel cKGenericTemplateModel2 = cKGenericTemplateModel;
                String str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                if (cKGenericTemplateModel2 != null) {
                    objValueOf = Long.valueOf(cKGenericTemplateModel2.getType());
                } else {
                    objValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                creativeMobEvent.appendParam("mv_type", objValueOf);
                CKGenericTemplateModel cKGenericTemplateModel3 = cKGenericTemplateModel;
                if (cKGenericTemplateModel3 != null && (template_id = cKGenericTemplateModel3.getTemplate_id()) != null) {
                    str2 = template_id;
                }
                creativeMobEvent.appendParam("mv_id", str2);
                creativeMobEvent.appendParam("event_status", 1);
                creativeMobEvent.appendParam("success", z ? 1 : 0);
                creativeMobEvent.appendParam("fetch_model_duration", pixelPlasticModel.getContextModel().getPerformanceMob().getFetchModelInfo());
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_msg", str);
                return Unit.INSTANCE;
            }
        });
    }
}
