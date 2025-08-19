package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C019I;
import X.C019U;
import X.C0GHI;
import X.C0GYL;
import X.C0QZ9;
import X.C0RYO;
import X.C0SAL;
import X.C0SKN;
import X.C0T4C;
import X.C0T54;
import X.C0T5Y;
import X.C0T70;
import X.C0TAY;
import X.C0TB4;
import X.C0TDB;
import X.C0TEP;
import X.C0TEQ;
import X.C0TES;
import X.C0TH3;
import X.C0TH7;
import X.C0THC;
import X.C0THO;
import X.C0THS;
import X.C0TI7;
import X.C0TID;
import X.C0TIG;
import X.C0TIH;
import X.C0TIK;
import X.C0TIQ;
import X.C0TIW;
import X.C0TJP;
import X.C0TKF;
import X.C0TKI;
import X.C0TKX;
import X.C0TL4;
import X.C0TMS;
import X.C0TQ4;
import X.C0TRM;
import X.C0TTS;
import X.C0TYL;
import X.C1080060e6T;
import X.C1289670jYY;
import X.C1301720jrz;
import X.C1339120kqJ;
import X.C1356405Cl;
import X.C16YZ;
import X.C1FTD;
import X.C1G59;
import X.C1GAI;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C420420GTt;
import X.C426320Ggt;
import X.C428370GkC;
import X.C430240GnD;
import X.C430840GoB;
import X.C433820Gsz;
import X.C679840Qep;
import X.C701690RXo;
import X.C701730RXs;
import X.C702220RZp;
import X.C702490RaG;
import X.C702660RaX;
import X.C722060SDx;
import X.C723950SLe;
import X.C738390Sr4;
import X.C739390Ssg;
import X.C739410Ssi;
import X.C746300T9d;
import X.C746330T9g;
import X.C746740TAv;
import X.C746760TAx;
import X.C746780TAz;
import X.C747830TFa;
import X.C748360THb;
import X.C748480THn;
import X.C749200TKh;
import X.C749650TMa;
import X.C750150TNy;
import X.C756220Tej;
import X.C757600Tgx;
import X.C759230Tja;
import X.C765410TtY;
import X.C769960U2d;
import X.C821650W4y;
import X.C858203Gv;
import X.InterfaceC426970Ghw;
import X.InterfaceC430510Gne;
import X.InterfaceC497690JWy;
import X.InterfaceC746200T8t;
import X.InterfaceC759520Tk3;
import X.InterfaceC765020Tsv;
import X.InterfaceC766410TvA;
import X.InterfaceC766420TvB;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS46S0100000_9;
import Y.AConsumerS105S0100000_18;
import Y.ATListenerS624S0100000_18;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.transition.AutoTransition;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.common.base.Preconditions;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.draft.DraftFileChecker;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController;
import com.ss.android.ugc.aweme.extension.PublishExtensionManager;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.feed.ui.HotSpotLabelAb;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IHashTagService;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptNoNetWorkCheckSwitch;
import com.ss.android.ugc.aweme.publish.event.VideoPublishEvent;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.services.AVCommerceMediaServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVMentionEditText;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtensionKt;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.services.publish.MobParam;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.services.publish.TopicData;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.settings.SyncToTTXGWaringContentSettings;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.chapter.VideoPublishChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.cocreate.CoCreateModuleNew;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.expand.ExpandModule;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.MyWorkSettingPanelFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishThumbnailContainer;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.AdvancedSettingsEntry;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.images.ImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText;
import com.ss.android.ugc.aweme.shortvideo.widget.AvDraftPublishView;
import com.ss.android.ugc.aweme.shortvideo.widget.ExpandableLinearLayout;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.video.hashtag.FakeHorizontalHashTagListModule;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.MicroApp;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.SearchParams;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import dmt.av.video.SynthesisSettingsResolverKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS15S1110000_17;
import kotlin.jvm.internal.ALambdaS17S1100100_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class ImagesPublishFragment extends Fragment implements C0TI7, C0TIG, AVPublishExtensionComponent, C16YZ, InterfaceC426970Ghw, IPublishService.IPublishDataContainer, SceneInterface {
    public CoCreateModuleNew A;
    public Dialog C;
    public final List<String> C1;
    public CheckBox D;
    public View E;
    public View F;
    public CheckBox G;
    public C746760TAx H;
    public boolean H0;
    public final PublishSubject<Boolean> H1;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f12561J;
    public boolean K;
    public boolean L;
    public boolean L0;
    public volatile boolean L1;
    public boolean M;
    public C746330T9g N;

    /* renamed from: O, reason: collision with root package name */
    public ImagesAdvanceSettingsManager f12562O;
    public long P;
    public DuxPopupNotice P0;
    public final CompositeDisposable P1;
    public ShareContext R;
    public final TransmitHandler V;
    public boolean V0;
    public final AtomicInteger W;

    /* renamed from: X, reason: collision with root package name */
    public String f12563X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f12564Y;
    public boolean Z;
    public final ATListenerS624S0100000_18 b1;
    public TitleModule c;
    public C759230Tja d;
    public C0THO e;
    public C0TIH f;
    public VideoPublishEditModel g;
    public ImagePublishThumbnailContainer g1;
    public boolean j;
    public View k;
    public CommonItemView l;

    /* renamed from: m, reason: collision with root package name */
    public CommonItemView f12565m;
    public CommonItemView n;
    public LinearLayout o;
    public C769960U2d p;
    public VEImagePublishEditPresenter p1;
    public CommonItemView q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public HashTagMentionEditText f12566t;
    public TouchWatcherDmtEditText u;
    public ExpandModule u1;
    public PermissionSettingItem v;
    public PublishPerfMobHelper v1;
    public CommonItemView w;
    public C0THC x;
    public ExtensionDataRepo x1;
    public AvDraftPublishView y;
    public final ArrayList<String> y1;
    public CommonItemView z;
    public final MutableLiveData<Pair<PermissionWrapper, C1FTD>> h = new MutableLiveData<>();
    public int B = -1;
    public final Lazy Q = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(451));
    public String S = "";
    public final List<C746740TAv> T = new ArrayList();
    public final Lazy U = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 209));

    @Override // X.C16YZ
    public final List<PoiStruct> Ne() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final int ZF() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final C16YZ dataContainer() {
        return this;
    }

    @Override // X.C16YZ
    public final String getContributionHotSpot() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ String getCoverImagePath() {
        return IPublishService.IPublishDataContainer.CC.$default$getCoverImagePath(this);
    }

    @Override // X.C16YZ
    public final Triple<String, Integer, Integer> getPublishCover() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ int getPublishType() {
        return IPublishService.IPublishDataContainer.CC.$default$getPublishType(this);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/ui/ImagesPublishFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ImagesPublishFragment";
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ List getTitleTags() {
        return IPublishService.IPublishDataContainer.CC.$default$getTitleTags(this);
    }

    @Override // X.C16YZ
    public final String getTitleText() {
        return "";
    }

    @Override // X.C16YZ
    public final VideoBindMaterial getVideoBindMaterial() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ String getVideoPath() {
        return IPublishService.IPublishDataContainer.CC.$default$getVideoPath(this);
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final boolean hJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final double[] mg(String str) {
        return new double[2];
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final void mobPoiLoadEnd() {
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final void mobPoiLoadStart() {
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ void updateTitle(String str) {
        IPublishService.IPublishDataContainer.CC.$default$updateTitle(this, str);
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final void xT() {
    }

    @Override // X.C16YZ
    public final String xb() {
        return "";
    }

    @Override // X.C16YZ
    public final String yI() {
        return "";
    }

    @Override // X.C0TI7
    public final void yT(TitleModule sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
    }

    @Override // X.InterfaceC426970Ghw
    public final void nk() {
        LLLJL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v2, types: [android.widget.CheckBox] */
    /* JADX WARN: Type inference failed for: r3v199, types: [com.bytedance.ies.dmt.ui.common.views.CommonItemView] */
    /* JADX WARN: Type inference failed for: r3v200 */
    /* JADX WARN: Type inference failed for: r3v297, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v338 */
    /* JADX WARN: Type inference failed for: r42v0 */
    /* JADX WARN: Type inference failed for: r42v1, types: [com.ss.android.ugc.aweme.services.publish.PublishComposerBizData] */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r44v0, types: [com.ss.android.ugc.aweme.utils.AnchorChecker, java.lang.String, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v136 */
    /* JADX WARN: Type inference failed for: r4v58, types: [com.bytedance.ies.dmt.ui.common.views.CommonItemView] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r5v12, types: [X.0THF] */
    /* JADX WARN: Type inference failed for: r7v15, types: [X.0TAx] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.bytedance.ies.dmt.ui.common.views.CommonItemView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [X.0THK] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final void JV(View view, Bundle bundle) throws Resources.NotFoundException {
        Class<? extends FragmentActivity> commentActivityClass;
        ICommentService iCommentService;
        LinearLayout linearLayout;
        int i;
        TextView textView;
        Integer numValueOf;
        TextView textView2;
        TextView textView3;
        ArrayList<C739410Ssi> publishTitleMention;
        User user;
        List<TaskMentionedUser> listLIZIZ;
        ImagesPublishActivity imagesPublishActivity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PublishComposer publish;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i2v), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_x_res_0x7f0a0c61), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gh__res_0x7f0a2e4d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.y = (AvDraftPublishView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ohd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.o = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lip);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g1 = (ImagePublishThumbnailContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eco);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a55);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a53);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hi9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f12566t = (HashTagMentionEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hxf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.u = (TouchWatcherDmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u55);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.q = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        ExtensionDataRepo extensionDataRepo = (ExtensionDataRepo) ViewModelProviders.of(this).get(ExtensionDataRepo.class);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s___res_0x7f0a7ed7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        PermissionSettingItem permissionSettingItem = (PermissionSettingItem) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.v = permissionSettingItem;
        HashTagMentionEditText hashTagMentionEditText = null;
        if (permissionSettingItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPermissionSettingItem");
            permissionSettingItem = null;
        }
        permissionSettingItem.LIZ(new ACListenerS46S0100000_9(this, 31));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rxw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.w = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        PermissionSettingItem permissionSettingItem2 = this.v;
        if (permissionSettingItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPermissionSettingItem");
            permissionSettingItem2 = null;
        }
        C0THC c0thc = new C0THC(this, permissionSettingItem2, BV().getEditReportModel().getShootEnterFrom(), BV());
        this.x = c0thc;
        c0thc.LJFF(BV().fromDraft() ? 1 : 0, new C0TAY() { // from class: X.0THx
            @Override // X.C0TAY
            public final void LIZ() {
            }

            @Override // X.C0TAY
            public final void LIZIZ() {
            }
        });
        C0THC c0thc2 = this.x;
        if (c0thc2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPermissionModule");
            c0thc2 = null;
        }
        c0thc2.LJ = new C0TID() { // from class: X.0TAV
            @Override // X.C0TID
            public final void LIZ(C747690TEm result) {
                boolean z;
                Intrinsics.checkNotNullParameter(result, "result");
                PublishMobHelper.LJIJJLI(result.LIZ, this.LIZ.BV(), "video_post_page", result.LIZJ, result.LIZLLL, -1);
                if (!TextUtils.equals(result.LIZLLL, "click_confirm") && !TextUtils.equals(result.LIZLLL, "auto")) {
                    z = false;
                } else {
                    z = true;
                }
                this.LIZ.h.setValue(new Pair<>(new PermissionWrapper(result.LIZ, result.LIZIZ, result.LIZJ, result.LJI, z, 0, null), new C1FTD(AwemePermissionModifierTag.OLD_IMAGE_PUBLISH_ON_DIALOG_CHANGE, C0TDB.LJIILIIL(this.LIZ.BV()).LIZ, null)));
                this.LIZ.BV().getEditPermissionModel().setAllowRecommend(result.LIZJ);
                this.LIZ.M = true;
            }
        };
        this.h.observe(getViewLifecycleOwner(), new C858203Gv(new ALambdaS491S0200000_18(this, extensionDataRepo, 56)));
        C2317371Fga.LJIIL.getClass();
        new C748360THb().LIZ(Boolean.valueOf(PrivacyPermissionService.LIZIZ.LJJIII(Integer.valueOf(BV().isPrivate()))));
        this.h.setValue(new Pair<>(BV().getEditPermissionModel().toPermissionWrapper(C0TDB.LJIILIIL(BV())), new C1FTD(AwemePermissionModifierTag.OLD_IMAGE_PUBLISH_FRAGMENT_INIT_BY_MODEL, C0TDB.LJIILIIL(BV()).LIZ, null)));
        this.x1 = extensionDataRepo;
        if (C019U.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d1s);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
            this.z = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            CoCreateModuleNew coCreateModuleNew = new CoCreateModuleNew(activity, fragmentActivityRequireActivity, false, true, new CoCreateMobParam(BV().getEditReportModel().getShootWay(), BV().getEditContextModel().getCreationId(), VideoPublishEditModelExtKt.LJIL(BV())), new InterfaceC430510Gne() { // from class: X.0TD3
                @Override // X.InterfaceC430510Gne
                public final PublishModel getPublishModel() {
                    return this.LIZ.BV().getPublishModel();
                }
            });
            this.A = coCreateModuleNew;
            CommonItemView commonItemView = this.z;
            if (commonItemView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoCreateSettingItem");
                commonItemView = null;
            }
            coCreateModuleNew.LJ(commonItemView, null);
            ((ExtensionDataRepo) ViewModelProviders.of(this).get(ExtensionDataRepo.class)).getWithStarAtlasMission().observe(this, new C858203Gv(new ALambdaS902S0100000_18(this, 194)));
        }
        HashTagMentionEditText hashTagMentionEditText2 = this.f12566t;
        if (hashTagMentionEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionEditText");
            hashTagMentionEditText2 = null;
        }
        hashTagMentionEditText2.requestFocus();
        HashTagMentionEditText hashTagMentionEditText3 = this.f12566t;
        if (hashTagMentionEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionEditText");
            hashTagMentionEditText3 = null;
        }
        hashTagMentionEditText3.setOnExtraListListener(this);
        HashTagMentionEditText hashTagMentionEditText4 = this.f12566t;
        if (hashTagMentionEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionEditText");
        } else {
            hashTagMentionEditText = hashTagMentionEditText4;
        }
        this.c = new TitleModule(this, hashTagMentionEditText, this.r, this.s, true);
        this.p = new C769960U2d(BV(), null, CV(), view, new InterfaceC766420TvB() { // from class: X.0THy
        }, false, new InterfaceC766410TvA() { // from class: X.0THz
        });
        HashTagMentionEditText hashTagMentionEditText5 = this.f12566t;
        if (hashTagMentionEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionEditText");
            hashTagMentionEditText5 = null;
        }
        C769960U2d c769960U2d = this.p;
        if (c769960U2d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
            c769960U2d = null;
        }
        hashTagMentionEditText5.setHashTagsModule(c769960U2d);
        Creation creation = BV().getCreation();
        if (creation != null && (publish = creation.getPublish()) != null) {
            ComposerExt.LIZIZ(publish, BV(), new ALambdaS594S0200000_18(creation, this, 1));
        }
        Pattern pattern = C0TJP.LIZ;
        if (C0TJP.LIZJ(BV())) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) view;
            TitleModule titleModuleCV = CV();
            C769960U2d c769960U2d2 = this.p;
            if (c769960U2d2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
                c769960U2d2 = null;
            }
            this.d = new C759230Tja(viewGroup, titleModuleCV, c769960U2d2, BV());
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) view;
            TitleModule titleModuleCV2 = CV();
            C769960U2d c769960U2d3 = this.p;
            if (c769960U2d3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
                c769960U2d3 = null;
            }
            ExpandModule expandModule = new ExpandModule(activity2, this, viewGroup2, titleModuleCV2, c769960U2d3, BV());
            expandModule.LJIIJ(this.d);
            expandModule.M = new C748480THn(BV());
            expandModule.LIZIZ();
            this.u1 = expandModule;
        }
        CV().LJIIZILJ();
        HashTagMentionEditText hashTagMentionEditText6 = this.f12566t;
        if (hashTagMentionEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionEditText");
            hashTagMentionEditText6 = null;
        }
        hashTagMentionEditText6.setHint(ABManager.getInstance().getStringValue(true, "publish_page_video_default_description", 31744, "添加作品描述.."));
        ArrayList<C0TI7> arrayList = CV().LJIILLIIL;
        Preconditions.checkNotNull(this);
        arrayList.add(this);
        HashTagMentionEditText hashTagMentionEditText7 = this.f12566t;
        if (hashTagMentionEditText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionEditText");
            hashTagMentionEditText7 = null;
        }
        hashTagMentionEditText7.LIZIZ(new InterfaceC759520Tk3() { // from class: X.0TBp
            @Override // X.InterfaceC759520Tk3
            public final void LIZ() {
                PublishMobHelper.LJIIL(this.LIZ.BV(), "main_body");
            }
        });
        TouchWatcherDmtEditText touchWatcherDmtEditText = this.u;
        if (touchWatcherDmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIndependentCaptionET");
            touchWatcherDmtEditText = null;
        }
        touchWatcherDmtEditText.LIZIZ(new InterfaceC759520Tk3() { // from class: X.0TBq
            @Override // X.InterfaceC759520Tk3
            public final void LIZ() {
                PublishMobHelper.LJIIL(this.LIZ.BV(), MiPushMessage.KEY_TITLE);
            }
        });
        this.e = new C0THO(BV());
        List<C746740TAv> list = this.T;
        View view2 = this.F;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishSettingBtn");
            view2 = null;
        }
        MutableLiveData<Pair<PermissionWrapper, C1FTD>> mutableLiveData = this.h;
        VideoPublishEditModel videoPublishEditModelBV = BV();
        C769960U2d c769960U2d4 = this.p;
        if (c769960U2d4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
            c769960U2d4 = null;
        }
        this.f = new C0TIH(list, view, view2, mutableLiveData, this, videoPublishEditModelBV, c769960U2d4);
        ABManager.getInstance().getStringValue(true, "publish_page_video_default_description", 31744, "添加作品描述..");
        if (!TextUtils.isEmpty(FV().LIZ())) {
            HashTagMentionEditText hashTagMentionEditText8 = this.f12566t;
            if (hashTagMentionEditText8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMentionEditText");
                hashTagMentionEditText8 = null;
            }
            hashTagMentionEditText8.setHint(FV().LIZ());
        } else {
            HashTagMentionEditText hashTagMentionEditText9 = this.f12566t;
            if (hashTagMentionEditText9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMentionEditText");
                hashTagMentionEditText9 = null;
            }
            hashTagMentionEditText9.setHint(R.string.__res_0x7f118cae);
        }
        this.p1 = new VEImagePublishEditPresenter(this, VideoPublishEditModelExt.LJJLIIIJJI(BV()), false, 12);
        ArrayList<String> arrayList2 = this.y1;
        List<ImageEditBean> imageAlbumItems = BV().getImageAlbumData().getImageAlbumItems();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
        Iterator it = imageAlbumItems.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ImageEditBean) it.next()).getEditPath());
        }
        arrayList2.addAll(arrayList3);
        MV(view, false, BV());
        AvDraftPublishView avDraftPublishView = this.y;
        if (avDraftPublishView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDraftPublishView");
            avDraftPublishView = null;
        }
        avDraftPublishView.setPublishButtonText(R.string.__res_0x7f1171b4);
        AvDraftPublishView avDraftPublishView2 = this.y;
        if (avDraftPublishView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDraftPublishView");
            avDraftPublishView2 = null;
        }
        avDraftPublishView2.LIZLLL(R.string.__res_0x7f1171b4, "");
        UV();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lii);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.setVisibility(((Number) callScope.getCallResult().value).intValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, new ACListenerS40S0100000_2(this, 3977));
        if (C433820Gsz.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jiq)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (!BV().fromDraft() && BV().publishFromLive()) {
            Iterator it2 = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(it2.next().getClass(), ((C20786516Fo) C2317371Fga.LIZJ).LIZLLL())) {
                    commentActivityClass = ((C20786516Fo) C2317371Fga.LIZJ).LIZLLL();
                    Intrinsics.checkNotNullExpressionValue(commentActivityClass, "getLiveActivityClass(...)");
                    C1G59.LJIILIIL(C0GHI.LIZIZ, "publish container is live");
                    break;
                }
            }
            if (BV().publishInCommentPanel()) {
                C2317371Fga.LIZJ.getClass();
                commentActivityClass = MainActivity.class;
            } else {
                C2317371Fga.LIZJ.getClass();
                commentActivityClass = MainActivity.class;
            }
        } else if (BV().publishInCommentPanel() || (iCommentService = (ICommentService) ServiceManager.get().getService(ICommentService.class)) == null || (commentActivityClass = iCommentService.getCommentActivityClass()) == null) {
            C2317371Fga.LIZJ.getClass();
            commentActivityClass = MainActivity.class;
        }
        ((C20786516Fo) C2317371Fga.LIZJ).LIZ = commentActivityClass;
        AvDraftPublishView avDraftPublishView3 = this.y;
        if (avDraftPublishView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDraftPublishView");
            avDraftPublishView3 = null;
        }
        avDraftPublishView3.LIZIZ(new ALambdaS849S0100000_18(this, 148));
        AvDraftPublishView avDraftPublishView4 = this.y;
        if (avDraftPublishView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDraftPublishView");
            avDraftPublishView4 = null;
        }
        avDraftPublishView4.LIZJ(new ImagesPublishFragment$init$3(this));
        AvDraftPublishView avDraftPublishView5 = this.y;
        if (avDraftPublishView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDraftPublishView");
            avDraftPublishView5 = null;
        }
        avDraftPublishView5.setPublishIcon(R.drawable.__res_0x7f082a1c);
        String text = BV().getPublishModel().getText();
        if (text != null) {
            int length = text.length() - 1;
            boolean z = false;
            int i2 = 0;
            while (i2 <= length) {
                boolean z2 = Intrinsics.compare((int) text.charAt(!z ? i2 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i2++;
                } else {
                    z = true;
                }
            }
            if (text.subSequence(i2, length + 1).toString().length() == 0) {
                PublishModel publishModel = BV().getPublishModel();
                int length2 = text.length() - 1;
                boolean z3 = false;
                int i3 = 0;
                while (i3 <= length2) {
                    boolean z4 = Intrinsics.compare((int) text.charAt(!z3 ? i3 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z4) {
                        i3++;
                    } else {
                        z3 = true;
                    }
                }
                publishModel.setText(text.subSequence(i3, length2 + 1).toString());
            }
        }
        if (TextUtils.isEmpty(BV().getPublishModel().getFixChain())) {
            CV().LIZIZ.setText(text);
        } else {
            CV().LJIILL(text, BV().getPublishModel().getFixChain(), true);
        }
        TitleModule titleModuleCV3 = CV();
        String creationId = BV().getEditContextModel().getCreationId();
        titleModuleCV3.LJ = creationId;
        HashTagMentionEditText hashTagMentionEditText10 = titleModuleCV3.LIZIZ;
        if (hashTagMentionEditText10 != null) {
            hashTagMentionEditText10.setCreationId(creationId);
        }
        CV().LJIILJJIL = BV();
        if (BV().isDuet()) {
            CV().LJIILLIIL(1);
        } else if (BV().isReaction()) {
            CV().LJIILLIIL(2);
        }
        CV().LJIILIIL = BV().getEditReportModel();
        BV().getStructList();
        CV().LJIILJJIL(BV().getStructList());
        ChallengeCenter challengeCenter = BV().getChallengeCenter();
        if (challengeCenter != null) {
            FragmentActivity activity3 = getActivity();
            int intExtra = (!(activity3 instanceof ImagesPublishActivity) || (imagesPublishActivity = (ImagesPublishActivity) activity3) == null) ? 0 : imagesPublishActivity.X3().getIntExtra("fromDraft", 0);
            if (!BV().fromDraft() || intExtra == 0) {
                CV().LIZ(challengeCenter.getNonRedundantChallenges());
            }
        }
        if (!CollectionUtils.isEmpty(BV().getChallenges())) {
            for (AVChallenge aVChallenge : BV().getChallenges()) {
                if (aVChallenge != null && (listLIZIZ = C702220RZp.LIZIZ(aVChallenge)) != null && !listLIZIZ.isEmpty()) {
                    for (TaskMentionedUser taskMentionedUser : listLIZIZ) {
                        CV().LIZJ(taskMentionedUser.getNickname(), taskMentionedUser.getUserId(), taskMentionedUser.getSecUid());
                    }
                }
            }
        }
        if (BV().mentionUserModel != null) {
            ExtraMentionUserModel mentionUserModel = BV().mentionUserModel;
            Intrinsics.checkNotNullExpressionValue(mentionUserModel, "mentionUserModel");
            List<User> listLIZIZ2 = C756220Tej.LIZIZ(mentionUserModel);
            if (listLIZIZ2 != null && !listLIZIZ2.isEmpty()) {
                for (User user2 : listLIZIZ2) {
                    if (user2 != null) {
                        CV().LIZLLL(user2);
                    }
                }
            }
        }
        if (!BV().fromDraft() && (publishTitleMention = BV().getPublishTitleMention()) != null && (!publishTitleMention.isEmpty())) {
            Iterator<C739410Ssi> it3 = publishTitleMention.iterator();
            while (it3.hasNext()) {
                C739410Ssi next = it3.next();
                String text2 = BV().getPublishModel().getText();
                if (text2 == null) {
                    User user3 = next.LIZ;
                    if (user3 != null) {
                        CV().LIZLLL(user3);
                    }
                } else {
                    String nickname = next.LIZ.getNickname();
                    if (nickname == null) {
                        nickname = "";
                    }
                    if (!StringsKt__StringsKt.contains$default((CharSequence) text2, (CharSequence) nickname, false, 2, (Object) null) && (user = next.LIZ) != null) {
                        CV().LIZLLL(user);
                    }
                }
            }
        }
        CV().LIZIZ.LJIIZILJ(true);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        View view3 = this.r;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        View view4 = this.s;
        Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        C757600Tgx.LIZJ(contextRequireContext, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, (DmtTextView) view3, (DmtTextView) view4, (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h2g));
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
            View view5 = this.s;
            Integer numValueOf2 = view5 != null ? Integer.valueOf(view5.getPaddingLeft() / 2) : null;
            View view6 = this.s;
            Integer numValueOf3 = view6 != null ? Integer.valueOf(view6.getPaddingRight() / 2) : null;
            if (numValueOf2 != null && numValueOf3 != null) {
                View view7 = this.s;
                if (view7 != null) {
                    view7.setPadding(numValueOf2.intValue(), 0, numValueOf3.intValue(), 0);
                }
                View view8 = this.r;
                if (view8 != null) {
                    view8.setPadding(numValueOf2.intValue(), 0, numValueOf3.intValue(), 0);
                }
            }
            View view9 = this.s;
            if ((view9 instanceof TextView) && (textView = (TextView) view9) != null && (numValueOf = Integer.valueOf(textView.getCompoundDrawablePadding() / 3)) != null) {
                View view10 = this.s;
                if ((view10 instanceof TextView) && (textView3 = (TextView) view10) != null) {
                    textView3.setCompoundDrawablePadding(numValueOf.intValue());
                }
                View view11 = this.r;
                if ((view11 instanceof TextView) && (textView2 = (TextView) view11) != null) {
                    textView2.setCompoundDrawablePadding(numValueOf.intValue());
                }
            }
        }
        if (bundle != null) {
            linearLayout = null;
            this.h.setValue(new Pair<>(new PermissionWrapper(bundle.getInt("permission"), (List) bundle.getSerializable("excludeUserList"), 0, null, false, 0, null), new C1FTD(AwemePermissionModifierTag.OLD_IMAGE_PUBLISH_FRAGMENT_INIT_BY_INTENT, C0TDB.LJIILIIL(BV()).LIZ, null)));
            this.M = bundle.getBoolean("contentModified");
            this.f12563X = bundle.getString("publish_id");
            this.S = bundle.getString("publish_action_trace_id");
        } else {
            linearLayout = null;
            this.S = UUID.randomUUID().toString();
        }
        ExtensionDataRepo extensionDataRepo2 = this.x1;
        if (extensionDataRepo2 != null && !CreativeLoginDSLKt.LJIIIIZZ()) {
            PublishExtensionManager publishExtensionManagerAV = AV();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h4w);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
            LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
            PublishOutput publishOutputLIZ = C0TES.LIZ(BV());
            String str = BV().poiData;
            DefaultSelectStickerPoi defaultSelectStickerPoi = BV().defaultSelectStickerPoi;
            POIModel pOIModel = BV().getPOIModel();
            MicroAppModel microAppModel = BV().microAppModel;
            MobParam mobParam = new MobParam("video_post_page", BV().getEditReportModel().getShootWay(), BV().getEditContextModel().getCreationId(), VideoPublishEditModelExtKt.LJIJJ(BV()), String.valueOf(new VideoPublishChapterEditData(BV()).getVideoDurationMS()), BV().getVideoResolution(), EditPageModelExtension.LJ(BV()), BV().getEditReportModel().getShootEnterFrom());
            String strLJIL = VideoPublishEditModelExtKt.LJIL(BV());
            boolean zFromDraft = BV().fromDraft();
            String activityExtraJson = BV().getEditReportModel().getActivityExtraJson();
            OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo = BV().microAppExtraInfo;
            IExtensionEditModelDelegate iExtensionEditModelDelegate = new IExtensionEditModelDelegate() { // from class: X.0THe
                @Override // com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate
                public final BaseShortVideoContext getEditModel() {
                    return this.LIZ.BV();
                }
            };
            Creation creation2 = BV().getCreation();
            ?? r44 = linearLayout;
            publishExtensionManagerAV.LIZJ(this, linearLayout2, bundle, publishOutputLIZ, new ExtensionMisc(str, defaultSelectStickerPoi, pOIModel, microAppModel, this, extensionDataRepo2, mobParam, false, 0, Boolean.valueOf(zFromDraft), false, 0, activityExtraJson, false, "", strLJIL, 0, iExtensionEditModelDelegate, -1, false, false, "", openPlatformMicroAppExtraInfo, false, creation2 != null ? IAVPublishExtensionKt.toPublishComposerBizData(creation2) : linearLayout, this, r44, r44, false, r44), new IAVPublishExtension.Callback() { // from class: X.0THX
                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void onLiveRecordChannelChange(int i4) {
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void hideLayer() {
                    IAVPublishExtension.Callback.DefaultImpls.hideLayer(this);
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void onPrepared() {
                    IAVPublishExtension.Callback.DefaultImpls.onPrepared(this);
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void onContentModified() {
                    this.LIZ.getClass();
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void showLayer(View view12) {
                    IAVPublishExtension.Callback.DefaultImpls.showLayer(this, view12);
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vge);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.f12565m = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        FragmentActivity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4);
        BV().fromDraft();
        C746330T9g c746330T9g = new C746330T9g(activity4);
        this.N = c746330T9g;
        Intrinsics.checkNotNull(c746330T9g);
        LinearLayout linearLayout3 = this.o;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutSettingContainer");
            linearLayout3 = linearLayout;
        }
        C746330T9g.LIZ(c746330T9g, linearLayout3);
        C746330T9g c746330T9g2 = this.N;
        Intrinsics.checkNotNull(c746330T9g2);
        LinearLayout viewContainer = this.o;
        if (viewContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutSettingContainer");
            viewContainer = linearLayout;
        }
        VideoPublishEditModel model = BV();
        HashMap map = new HashMap();
        String creationId2 = BV().getEditContextModel().getCreationId();
        if (creationId2 == null) {
            creationId2 = "";
        }
        map.put("creation_id", creationId2);
        map.put("enter_from", "video_post_page");
        map.put("content_type", UGCMonitor.TYPE_VIDEO);
        String shootWay = BV().getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        map.put("shoot_way", shootWay);
        BV().getEditContextModel().getCreationId();
        View reactDuetSettingItem = this.f12565m;
        if (reactDuetSettingItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReactDuetSettingItem");
            reactDuetSettingItem = linearLayout;
        }
        CommonItemView commonItemView2 = this.l;
        ?? commentSettingItem = commonItemView2;
        if (commonItemView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommentSettingItem");
            commentSettingItem = linearLayout;
        }
        c746330T9g2.getClass();
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(reactDuetSettingItem, "reactDuetSettingItem");
        Intrinsics.checkNotNullParameter(commentSettingItem, "commentSettingItem");
        reactDuetSettingItem.setVisibility(8);
        IPublishService iPublishService = C2317371Fga.LJIILLIIL;
        boolean z5 = model.getEditPermissionModel().getCommentSetting() == 0;
        iPublishService.getClass();
        new C821650W4y(commentSettingItem, z5, map);
        ?? c746760TAx = new C746760TAx();
        this.H = c746760TAx;
        FragmentActivity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5);
        List<C746740TAv> list2 = this.T;
        VideoPublishEditModel videoPublishEditModelBV2 = BV();
        KeyEvent.Callback callback = this.G;
        KeyEvent.Callback callback2 = callback;
        if (callback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSaveCheck");
            callback2 = linearLayout;
        }
        View view12 = this.F;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishSettingBtn");
            view12 = linearLayout;
        }
        c746760TAx.LIZIZ(activity5, list2, videoPublishEditModelBV2, callback2, view12, BV());
        Object obj = this.H;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDTInsulateUtil");
            obj = linearLayout;
        }
        final ?? r8 = new C0TKX() { // from class: X.0THK
            @Override // X.C0TKX
            public final EditPermissionModel LIZ() {
                EditPermissionModel editPermissionModel = this.LIZ.BV().getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
                return editPermissionModel;
            }

            @Override // X.C0TKX
            public final String getDescription() {
                boolean z6;
                if (this.LIZ.BV().commentVideoModel != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116137);
                    Intrinsics.checkNotNull(strLJFF);
                    return strLJFF;
                }
                String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f116137);
                Intrinsics.checkNotNull(strLJFF2);
                return strLJFF2;
            }
        };
        final FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        View myWorkItem = this.w;
        if (myWorkItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myWorkSettingItem");
            myWorkItem = linearLayout;
        }
        final ?? r5 = new C0TIQ() { // from class: X.0THF
            @Override // X.C0TIQ
            public final void onChanged() {
                ImagesPublishFragment imagesPublishFragment = this.LIZ;
                CommonItemView commonItemView3 = null;
                if (imagesPublishFragment.BV().getEditPermissionModel().getShouldHideInMyWorks()) {
                    CommonItemView commonItemView4 = imagesPublishFragment.w;
                    if (commonItemView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("myWorkSettingItem");
                        commonItemView4 = null;
                    }
                    commonItemView4.setLeftIcon(R.drawable.__res_0x7f0833d9);
                    CommonItemView commonItemView5 = imagesPublishFragment.w;
                    if (commonItemView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("myWorkSettingItem");
                    } else {
                        commonItemView3 = commonItemView5;
                    }
                    commonItemView3.setLeftText(imagesPublishFragment.getString(R.string.__res_0x7f116375));
                    return;
                }
                CommonItemView commonItemView6 = imagesPublishFragment.w;
                if (commonItemView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("myWorkSettingItem");
                    commonItemView6 = null;
                }
                commonItemView6.setLeftIcon(R.drawable.__res_0x7f083388);
                CommonItemView commonItemView7 = imagesPublishFragment.w;
                if (commonItemView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("myWorkSettingItem");
                } else {
                    commonItemView3 = commonItemView7;
                }
                commonItemView3.setLeftText(imagesPublishFragment.getString(R.string.__res_0x7f116139));
            }
        };
        obj.getClass();
        Intrinsics.checkNotNullParameter(myWorkItem, "myWorkItem");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myWorkItem, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.shortvideo.util.VideoPublishActivityDTInsulateUtil$setMyWorkVisibility$1
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view13) {
                new MyWorkSettingPanelFragment(r8, r5).show(fragmentActivityRequireActivity2.getSupportFragmentManager(), "MyWorkSettingPanelFragment");
                CreativeMonitorExperiment.LJII("show_in_list_items_toast_show", AFLambdaS375S0000000_18.get$arr$(156));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1000L);
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5b5_res_0x7f0acb4f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.n = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        VideoPublishEditModel videoPublishEditModelBV3 = BV();
        xiguaVideoSyncHelper.getClass();
        XiguaVideoSyncHelper.LJ(videoPublishEditModelBV3);
        if (XiguaVideoSyncHelper.LJIIL(BV())) {
            View view13 = this.n;
            if (view13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSyncItem");
                view13 = linearLayout;
            }
            i = 0;
            view13.setVisibility(0);
            XiguaVideoSyncHelper.LJIIJJI(BV());
            VideoPublishEditModel shortVideoContext = BV();
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
            videoSyncModel.setOpenOriginal(false);
            videoSyncModel.setOpenExclusive(false);
            XiguaVideoSyncHelper.LJIIJ(shortVideoContext);
            VideoSyncMob.LJI(BV());
            CommonItemView commonItemView3 = this.n;
            ?? r4 = commonItemView3;
            if (commonItemView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSyncItem");
                r4 = linearLayout;
            }
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            r4.LJIILJJIL(R.drawable.__res_0x7f08345e, XiguaVideoSyncHelper.LIZJ(context, BV()));
            Object obj2 = this.H;
            if (obj2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDTInsulateUtil");
                obj2 = linearLayout;
            }
            FragmentActivity activity6 = getActivity();
            Intrinsics.checkNotNull(activity6);
            CommonItemView commonItemView4 = this.n;
            ?? r3 = commonItemView4;
            if (commonItemView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSyncItem");
                r3 = linearLayout;
            }
            VideoPublishEditModel videoPublishEditModelBV4 = BV();
            obj2.getClass();
            C746760TAx.LIZJ(activity6, r3, videoPublishEditModelBV4);
        } else {
            i = 0;
            View view14 = this.n;
            if (view14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSyncItem");
                view14 = linearLayout;
            }
            view14.setVisibility(8);
        }
        WV(view);
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(BV().getMainBusinessContext(), 19, InteractTrackPage.TRACK_PAGE_EDIT);
        ExtensionDataRepo extensionDataRepo3 = (ExtensionDataRepo) ViewModelProviders.of(this).get(ExtensionDataRepo.class);
        if (listLJIIJJI == null || listLJIIJJI.isEmpty()) {
            extensionDataRepo3.getGoodsState().postValue(Boolean.TRUE);
            extensionDataRepo3.getAddedTagsInfo().postValue(Boolean.FALSE);
        } else {
            Iterator it4 = listLJIIJJI.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next2 = it4.next();
                TagInteractionStickerStruct tagInteractionStickerStruct = ((InteractStickerStruct) next2).tagInteraction;
                if (tagInteractionStickerStruct != null && tagInteractionStickerStruct.productTag != null) {
                    if (next2 != null) {
                        extensionDataRepo3.getGoodsState().postValue(Boolean.FALSE);
                        extensionDataRepo3.getAddedTagsInfo().postValue(Boolean.TRUE);
                    }
                }
            }
        }
        if (C0TB4.LIZ("publish_page")) {
            C0TB4.LIZJ("publish_page", new ALambdaS902S0100000_18(this, 197));
        }
        FragmentActivity activity7 = getActivity();
        Intrinsics.checkNotNull(activity7);
        FragmentManager fragmentManager = getFragmentManager();
        Intrinsics.checkNotNull(fragmentManager);
        ImagesAdvanceSettingsManager imagesAdvanceSettingsManager = new ImagesAdvanceSettingsManager(activity7, fragmentManager, BV(), AdvancedSettingsEntry.PublishPage);
        this.f12562O = imagesAdvanceSettingsManager;
        imagesAdvanceSettingsManager.init();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._8z_res_0x7f0a05ca);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, new ACListenerS46S0100000_9(this, 27));
    }

    @Override // X.C16YZ
    public final void GK() {
        BV().microAppModel = null;
    }

    @Override // X.C16YZ
    public final List<List<String>> Qp() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final Context getComponentContext() {
        return getActivity();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final List<String> getFilePaths() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final List<Triple<String, String, String>> getImageInfo() {
        return new ArrayList();
    }

    @Override // X.C16YZ
    public final BaseShortVideoContext sE() {
        return BV();
    }

    public final PublishExtensionManager AV() {
        return (PublishExtensionManager) this.Q.getValue();
    }

    public final VideoPublishEditModel BV() {
        VideoPublishEditModel videoPublishEditModel = this.g;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mModel");
        return null;
    }

    public final TitleModule CV() {
        TitleModule titleModule = this.c;
        if (titleModule != null) {
            return titleModule;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTitleModule");
        return null;
    }

    public final C0SKN EV() {
        return (C0SKN) this.U.getValue();
    }

    @Override // X.C16YZ
    public final void Eq() {
        BV().getEditReportModel().setNonCommerceAnchor(null);
    }

    public final C0TIH FV() {
        C0TIH c0tih = this.f;
        if (c0tih != null) {
            return c0tih;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nearByPublishModule");
        return null;
    }

    @Override // X.C16YZ
    public final CommerceModel getCommerceModel() {
        return C0TRM.LIZIZ(BV());
    }

    @Override // X.C16YZ
    public final String getContentText() {
        String strLJI = CV().LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getTextAsString(...)");
        return strLJI;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getPublishTitleString() {
        String strLJI = CV().LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getTextAsString(...)");
        return strLJI;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getTitleTagString() {
        String strLJ = CV().LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "getAllHashTagNameAsString(...)");
        return strLJ;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final IAVMentionEditText mentionEditText() {
        HashTagMentionEditText hashTagMentionEditText = this.f12566t;
        if (hashTagMentionEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionEditText");
            return null;
        }
        return hashTagMentionEditText;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static void UV() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final boolean RV() {
        if (BV().hasOriginalSound()) {
            return true;
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null && aVMusic.isOriginalSound()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final int getItemType() {
        if (C0T54.LJ(C722060SDx.LIZ(BV()))) {
            return ICommonFeedService.ItemTypeForAnchor.VIDEO.getRpcValue();
        }
        return ICommonFeedService.ItemTypeForAnchor.IMAGE.getRpcValue();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getRecommendTagString() {
        String strLIZ;
        C769960U2d c769960U2d = this.p;
        if (c769960U2d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
            c769960U2d = null;
        }
        FakeHorizontalHashTagListModule fakeHorizontalHashTagListModule = c769960U2d.f2316t;
        if (fakeHorizontalHashTagListModule != null) {
            strLIZ = fakeHorizontalHashTagListModule.LIZ();
        } else {
            strLIZ = "";
        }
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getHashTagListString(...)");
        return strLIZ;
    }

    @Override // X.C16YZ
    public final boolean yB() {
        if (TextUtils.isEmpty(BV().microAppId) && BV().microAppModel == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLJL() {
        /*
            r3 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r3.W
            int r0 = r0.decrementAndGet()
            r2 = 1
            if (r0 != 0) goto L3c
            android.app.Dialog r0 = r3.C
            if (r0 == 0) goto L3c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L3c
            r1 = 1
        L17:
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            if (r0 == 0) goto L3a
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L3a
        L2a:
            if (r1 == 0) goto L39
            if (r2 == 0) goto L39
            android.app.Dialog r0 = r3.C
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.dismiss()
            r0 = 0
            r3.C = r0
        L39:
            return
        L3a:
            r2 = 0
            goto L2a
        L3c:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment.LLLJL():void");
    }

    public final void aW() {
        BV().setMainBusinessData(MainBusinessContext.updateSDKShareContextWhenSaveOrPost(BV().fromDraft(), BV().getMainBusinessData()));
        this.R = (ShareContext) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, MainBusinessContext.getShareContext(BV().getMainBusinessContext()), ShareContext.class);
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getEmbeddingUri() {
        MutableLiveData<String> embeddingUri;
        String value;
        ExtensionDataRepo extensionDataRepo = this.x1;
        if (extensionDataRepo == null || (embeddingUri = extensionDataRepo.getEmbeddingUri()) == null || (value = embeddingUri.getValue()) == null) {
            String str = (String) ((LinkedHashMap) C738390Sr4.LIZ).get("embedding_uri");
            if (str == null) {
                return "";
            }
            return str;
        }
        return value;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getZipUri() {
        MutableLiveData<String> zipUrl;
        String value;
        ExtensionDataRepo extensionDataRepo = this.x1;
        if (extensionDataRepo == null || (zipUrl = extensionDataRepo.getZipUrl()) == null || (value = zipUrl.getValue()) == null) {
            String str = (String) ((LinkedHashMap) C738390Sr4.LIZ).get("server_zip_uri");
            if (str == null) {
                return "";
            }
            return str;
        }
        return value;
    }

    public final void vV() {
        if (this.L0 && NV("Publish")) {
            return;
        }
        KV(this);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        PublicationExamineController.LIZIZ(activity, BV(), false, new ALambdaS849S0100000_18(this, 141), new ALambdaS849S0100000_18(this, 142));
    }

    public final void wV() {
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        VideoPublishEditModel videoPublishEditModelBV = BV();
        xiguaVideoSyncHelper.getClass();
        if (!XiguaVideoSyncHelper.LJIIL(videoPublishEditModelBV)) {
            BV().getShareModel().setSyncPlatForms(null);
            XiguaVideoSyncHelper.LJIIIZ(BV());
        }
    }

    public final void zV() {
        Intent intent = new Intent();
        intent.putExtra("publish result", "PublishActivity success");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        activity.setResult(-1, intent);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        activity2.finish();
    }

    public ImagesPublishFragment() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ImagesPublishFragment_<init>_handler");
        this.V = transmitHandler;
        this.W = new AtomicInteger(0);
        this.b1 = new ATListenerS624S0100000_18(this, 1);
        this.y1 = new ArrayList<>();
        this.C1 = new ArrayList();
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.H1 = publishSubjectCreate;
        this.P1 = new CompositeDisposable();
    }

    public final void OV() {
        ImagesPublishActivity imagesPublishActivity;
        InterfaceC497690JWy accountService;
        Intent intentX3;
        FragmentActivity activity = getActivity();
        if (activity instanceof ImagesPublishActivity) {
            imagesPublishActivity = (ImagesPublishActivity) activity;
        } else {
            imagesPublishActivity = null;
        }
        boolean zIsLogin = false;
        if (imagesPublishActivity != null && (intentX3 = imagesPublishActivity.X3()) != null && intentX3.getBooleanExtra("is_from_sys_share", false)) {
            CreativeMonitorExperiment.LJII("login_notify", AFLambdaS371S0000000_16.get$arr$(279));
        }
        String string = getString(R.string.__res_0x7f116b69);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        FragmentActivity activity2 = getActivity();
        C430840GoB c430840GoB = new C430840GoB();
        c430840GoB.LIZ.putString("login_title", string);
        CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activity2, "video_post_page", "click_shoot", c430840GoB.LIZ)), AFLambdaS316S0000000_18.get$arr$(452));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        AV().LJFF();
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(BV().getEditContextModel().getCreationId(), BV().getEditReportModel().getEnterFrom(), BV().getEditReportModel().getShootWay(), BV().getCommerceModel(), BV().microAppModel, BV().getPOIModel(), BV().getEditReportModel().getNonCommerceAnchor(), "enter_publish_image");
        PublicationExamineController.LJIIL(BV());
    }

    public final class ShortVideoPublishEntrance extends BasePublishEntrance {
        public final /* synthetic */ ImagesPublishFragment LIZ;

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
        public final void realPublish() {
            if (this.LIZ.L1) {
                this.LIZ.P1.add(this.LIZ.H1.subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 191), 33), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 192), 33)));
                return;
            }
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "QuickStory", "Story reset from real publish ImagesPublishFragment");
            this.LIZ.BV().getPublishModel().setFromShortCutPublish(false);
            this.LIZ.BV().getQuickStoryModel().set24Story(Boolean.FALSE);
            this.LIZ.BV().getQuickStoryModel().setFriendPanel(0);
            PublishTask prestartPublishTask = PublishScheduler.getPrestartPublishTask();
            if (prestartPublishTask != null) {
                C0TTS c0tts = prestartPublishTask.d;
                if (!C416000GCt.LIZ()) {
                    AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(this.LIZ.BV(), "publish");
                    c0tts.LIZIZ.setDraft(awemeDraftLIZIZ);
                    setDraft(awemeDraftLIZIZ);
                    C1301720jrz.LIZLLL(new ALambdaS534S0200000_9(awemeDraftLIZIZ, this, 32));
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1(this.LIZ, c0tts, this, null), 2, null);
                return;
            }
            Runnable runnable = new Runnable() { // from class: X.0T8z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.gotoPublish();
                }
            };
            final ImagesPublishFragment imagesPublishFragment = this.LIZ;
            saveDraftBeforePublish(runnable, new Runnable() { // from class: X.0T8y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C749650TMa.LIZ.getClass();
                    C749650TMa.LJIIJ("");
                    ImagesPublishFragment imagesPublishFragment2 = imagesPublishFragment;
                    imagesPublishFragment2.L0 = false;
                    DraftMonitorLog.LJIILIIL(imagesPublishFragment2.getContext(), null);
                }
            }, "video_post_page");
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
        public final void toMainActivity() {
            if (this.LIZ.getActivity() != null) {
                FragmentActivity activity = this.LIZ.getActivity();
                Intrinsics.checkNotNull(activity);
                if (!activity.isFinishing()) {
                    ImagesPublishFragment imagesPublishFragment = this.LIZ;
                    imagesPublishFragment.j = true;
                    if (!imagesPublishFragment.K) {
                        FragmentActivity activity2 = imagesPublishFragment.getActivity();
                        Intrinsics.checkNotNull(activity2);
                        activity2.finish();
                    }
                    if (AVExternalServiceImpl.LIZ().infoService().shareContextInfo(this.LIZ.BV()) != null) {
                        C428370GkC.LIZ(new C0QZ9());
                    }
                    ((C20786516Fo) C2317371Fga.LIZJ).LJIIIZ(this.LIZ.getActivity(), this.LIZ.BV().getStickers());
                    RuntimeBehaviorManager.LIZIZ();
                    PublishMob.LJIJJ(this.LIZ.BV());
                    PublishMob.LJJIFFI(this.LIZ.BV(), this.LIZ.CV().LJFF());
                    PublishMob.LJJ(this.LIZ.BV());
                    PublishMob.LJJIII(this.LIZ.BV());
                    this.LIZ.BV().screenBrightness = BrightnessKt.LJFF(this.LIZ.getActivity());
                    PublishMob.LJJIJ(getContext(), new C0TEP(this.LIZ.BV(), null).LIZ(), "video_post_page", false, new ALambdaS902S0100000_18(this.LIZ, 193));
                    final VideoPublishEditModel model = this.LIZ.BV();
                    final Context context = this.LIZ.getContext();
                    Intrinsics.checkNotNull(context);
                    ImagesPublishFragment imagesPublishFragment2 = this.LIZ;
                    final int i = imagesPublishFragment2.B;
                    final String str = imagesPublishFragment2.S;
                    if (str == null) {
                        str = "";
                    }
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(context, "context");
                    CreativeMonitorExperiment.LJII("performance_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment$ImagesPublishMobHelper$mobPerformancePublish$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                            creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                            creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(model));
                            creativeMobEvent.appendParam("video_type", 10);
                            long j = 1024;
                            creativeMobEvent.appendParam("memory_total_size_mb", (int) ((C0SAL.LIZ(context) / j) / j));
                            creativeMobEvent.appendParam("retry_publish", 0);
                            creativeMobEvent.appendParam("pre_publish_type", i);
                            creativeMobEvent.appendParam("publish_action_trace_id", str);
                            creativeMobEvent.appendParam("is_hd_video", SynthesisSettingsResolverKt.LJFF(new C0TEQ(model).LIZIZ(0)));
                            creativeMobEvent.appendParam("video_upload_type", 0);
                            return Unit.INSTANCE;
                        }
                    });
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("video_type", 10);
                        jSONObject.put("retry_publish", 0);
                        jSONObject.put("video_upload_type", 0);
                        TerminalMonitor.monitorStatusRate("user_publish_success_rate_parallel", -1, jSONObject);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.ima91", "mperpub", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    C2268221DjV.LIZ().getPoiService().LIZJ();
                    C749650TMa c749650TMa = C749650TMa.LIZ;
                    RealStartPublishServiceFrom realStartPublishServiceFrom = RealStartPublishServiceFrom.PUBLISH_PAGE_NORMAL;
                    FragmentActivity activity3 = this.LIZ.getActivity();
                    Intrinsics.checkNotNull(activity3);
                    Bundle bundleXV = this.LIZ.xV(false);
                    Intrinsics.checkNotNull(bundleXV);
                    String str2 = this.LIZ.f12563X;
                    AwemeDraft draft = getDraft();
                    c749650TMa.getClass();
                    C749650TMa.LJIIJJI(realStartPublishServiceFrom, activity3, bundleXV, str2, draft);
                    this.LIZ.PV("publish");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShortVideoPublishEntrance(ImagesPublishFragment imagesPublishFragment, FragmentActivity context, VideoPublishEditModel model) {
            super(context, model);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(model, "model");
            this.LIZ = imagesPublishFragment;
        }
    }

    public final void TV() {
        PermissionWrapper first;
        int iLIZ = SyncToTTXGWaringContentSettings.LIZ();
        if (this.H == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDTInsulateUtil");
        }
        if (C746300T9d.LIZ(iLIZ, getContext(), BV(), new Runnable() { // from class: X.0THl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.TV();
            }
        })) {
            return;
        }
        if (C2317371Fga.LJIJI.isTeenModeOn()) {
            RuntimeBehaviorManager.LIZ("LG");
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            CreativeStyleToastFactory.LIZLLL(context, C739390Ssg.LIZJ(R.string.__res_0x7f1188ca), CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        CV().LJIIJ();
        EventBus.getDefault().post(new VideoPublishEvent(true));
        Pair<PermissionWrapper, C1FTD> value = this.h.getValue();
        if (value != null && (first = value.getFirst()) != null) {
            int permission = first.getPermission();
            TitleModule titleModuleCV = CV();
            C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
            Intrinsics.checkNotNull(currentUser);
            TitleSensitivityChecker titleSensitivityCheckerLJII = titleModuleCV.LJII(permission, currentUser.isSecret());
            C0TKF.LIZIZ = null;
            if (titleSensitivityCheckerLJII != null) {
                titleSensitivityCheckerLJII.LIZJ(String.valueOf(CV().LIZIZ.getText()));
                titleSensitivityCheckerLJII.LIZIZ();
            } else {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "TitleSensitivity checkPrivacyConfirmation() checker is null");
            }
            FV().LIZIZ(new ALambdaS849S0100000_18(this, 143));
        }
    }

    public final void VV() {
        String strLIZ;
        CV().LJIJ();
        CV().LIZIZ.removeStarAtlas();
        PublishModel publishModel = BV().getPublishModel();
        C759230Tja c759230Tja = this.d;
        if (c759230Tja != null) {
            strLIZ = c759230Tja.LIZ();
        } else {
            strLIZ = null;
        }
        publishModel.setTitle(strLIZ);
        BV().getPublishModel().setText(CV().LJI());
        PublishModel publishModel2 = BV().getPublishModel();
        List<TextExtraStruct> listLJFF = CV().LJFF();
        if (listLJFF == null) {
            listLJFF = new ArrayList<>();
        }
        publishModel2.setTextExtra(listLJFF);
        Pair<PermissionWrapper, C1FTD> value = this.h.getValue();
        if (value != null) {
            C747830TFa.LIZ(value.getFirst().getPermission());
            BV().getEditPermissionModel().update(value.getFirst(), value.getSecond());
        }
        BV().setChallenges(null);
        C701690RXo.LJ().LIZLLL = null;
        C701690RXo.LJ().LJ = null;
        AV().LJIIIIZZ(PoiPublishModel.class, new ALambdaS902S0100000_18(this, 201));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        IV(view, null);
        C746780TAz.LIZ.clear();
        DuxPopupNotice duxPopupNotice = this.P0;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        PublishCheck.LJIIIIZZ = null;
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessPublish DestroyPublishFragment isPublish:");
        sb.append(this.j);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (!this.j) {
            C2268221DjV.LIZ().LJJLI().LJIIJJI(BV().getEditContextModel().getCreationId());
        }
        FV().getClass();
        super.onDestroyView();
        TitleSensitivityChecker titleSensitivityChecker = CV().LJIIJJI;
        if (titleSensitivityChecker != null) {
            Disposable disposable = titleSensitivityChecker.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = titleSensitivityChecker.LJII;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        AV().LJ();
        ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().startCacheTask();
        QmiHandler.removeCallbacksAndMessages2(this.V, null);
        this.P1.dispose();
        C0THO c0tho = this.e;
        if (c0tho != null) {
            EventCenter.unregisterJsEventSubscriber("event_user_type_changed", c0tho.LIZIZ);
        }
    }

    @Override // X.InterfaceC426970Ghw
    public final Dialog fC(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        KV(this);
        return this.C;
    }

    public static void uV(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0TIW c0tiw = C0TIW.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelPreUpload scene: ");
        sb.append(scene);
        c0tiw.LJIIJ(StringBuilderCache.release(sb));
        PublishScheduler.cancelPrePublish(null, null);
    }

    public final void PV(String str) {
        CreativeMonitorExperiment.LJII("leave_post_page", new ALambdaS17S1100100_18(this, str, System.currentTimeMillis() - 0, 1));
    }

    public final boolean NV(String str) {
        String strConcat = "DoubleManualFinishPublish ".concat(str);
        C0GHI c0ghi = C0GHI.LIZIZ;
        C1G59.LJI(c0ghi, strConcat);
        Throwable th = new Throwable();
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, strConcat);
        if (SettingsManager.getInstance().getBooleanValue("is_block_double_manual_finish_publish", true)) {
            C1G59.LJI(c0ghi, "BlockDoubleManualFinishPublish");
            return true;
        }
        return false;
    }

    @Override // X.C0TIG
    public final void fp(List<TextExtraStruct> list) {
        if (list == null) {
            return;
        }
        boolean z = true;
        if (this.H0) {
            C0THC c0thc = this.x;
            if (c0thc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPermissionModule");
                c0thc = null;
            }
            if (c0thc.LIZ() != 1) {
                z = false;
            }
        }
        IHashTagService iHashTagService = C2317371Fga.LJIIIZ;
        for (TextExtraStruct textExtraStruct : list) {
            Intrinsics.checkNotNullExpressionValue(textExtraStruct, "next(...)");
            iHashTagService.LIZ(textExtraStruct.getHashTagName(), z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        List<ImageEditBean> imageAlbumItems;
        super.onActivityCreated(bundle);
        if (!VideoPublishEditModelExt.LJJLIIIJJI(BV()) && !this.V0 && C019I.LIZ() && (imageAlbumItems = BV().getImageAlbumData().getImageAlbumItems()) != null && !imageAlbumItems.isEmpty()) {
            ZV(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        C0THC c0thc = this.x;
        if (c0thc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPermissionModule");
            c0thc = null;
        }
        c0thc.LIZJ(outState);
        AV().LJII(outState);
        outState.putBoolean("contentModified", this.M);
        outState.putString("publish_id", this.f12563X);
        outState.putString("publish_action_trace_id", this.S);
    }

    public static void KV(final ImagesPublishFragment imagesPublishFragment) {
        imagesPublishFragment.W.incrementAndGet();
        if (imagesPublishFragment.C == null && imagesPublishFragment.getActivity() != null) {
            FragmentActivity activity = imagesPublishFragment.getActivity();
            Intrinsics.checkNotNull(activity);
            if (!activity.isFinishing()) {
                imagesPublishFragment.C = BlankDialog.show(imagesPublishFragment.getActivity());
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoPublish prepareEffectPlatformImpl:");
                sb.append(imagesPublishFragment.C);
                C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                imagesPublishFragment.V.postDelayed(new Runnable() { // from class: X.0RJw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.W.get() > 0) {
                            ImagesPublishFragment imagesPublishFragment2 = this.a;
                            if (imagesPublishFragment2.C != null && imagesPublishFragment2.getActivity() != null) {
                                FragmentActivity activity2 = this.a.getActivity();
                                Intrinsics.checkNotNull(activity2);
                                if (!activity2.isFinishing()) {
                                    Dialog dialog = this.a.C;
                                    if (dialog != null) {
                                        dialog.dismiss();
                                    }
                                    ImagesPublishFragment imagesPublishFragment3 = this.a;
                                    FragmentActivity activity3 = imagesPublishFragment3.getActivity();
                                    Intrinsics.checkNotNull(activity3);
                                    CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                                    creativeStyleProgressBuilder.LIZ.LIZJ = this.a.getString(R.string.__res_0x7f117668);
                                    InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity3, 1102, creativeStyleProgressBuilder);
                                    interfaceC679930QeyLIZ.show();
                                    imagesPublishFragment3.C = interfaceC679930QeyLIZ.LIZ();
                                }
                            }
                        }
                    }
                }, 500L);
            }
        }
    }

    public final void SV(VideoPublishEditModel videoPublishEditModel) {
        EditPermissionModel editPermissionModel = BV().getEditPermissionModel();
        EditShareModel shareModel = BV().getShareModel();
        ArrayList<ImportVideoInfo> arrayList = BV().importInfoList;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
        this.g = videoPublishEditModel;
        BV().setEditPermissionModel(editPermissionModel, AwemePermissionModifierTag.IMAGE_CHOOSE_COVER_UPDATE_FOR_PASS);
        BV().setShareModel(shareModel);
        BV().importInfoList = arrayList;
        ImagesAdvanceSettingsManager imagesAdvanceSettingsManager = this.f12562O;
        if (imagesAdvanceSettingsManager != null) {
            VideoPublishEditModel editModel = BV();
            Intrinsics.checkNotNullParameter(editModel, "editModel");
            imagesAdvanceSettingsManager.LIZJ = editModel;
            ((ArrayList) imagesAdvanceSettingsManager.LJFF).clear();
            imagesAdvanceSettingsManager.init();
        }
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final void addTopicToPublish(List<TopicData> list) {
        if (list == null) {
            return;
        }
        for (TopicData topicData : list) {
            if (HashTagCountLimitLevelExperiment.LIZJ()) {
                return;
            }
            if (!C0TYL.LIZIZ(topicData.getName(), String.valueOf(CV().LIZIZ.getText()), CV().LIZIZ.getExternalHashTagList())) {
                TitleModule titleModuleCV = CV();
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.challengeName = topicData.getName();
                titleModuleCV.LIZIZ(aVChallenge);
            }
        }
    }

    @Override // X.C16YZ
    public final void setCommerceModel(CommerceModel commerceModel) {
        BV().setCommerceModel(commerceModel);
        C0TKI.LIZIZ(BV(), AnchorStage.ON_PUBLISH, "mixCommerce", null);
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(BV().getEditContextModel().getCreationId(), BV().getEditReportModel().getEnterFrom(), BV().getEditReportModel().getShootWay(), BV().getCommerceModel(), BV().microAppModel, BV().getPOIModel(), BV().getEditReportModel().getNonCommerceAnchor(), "change_anchor_image");
        if (commerceModel != null && HotSpotLabelAb.LIZ()) {
            CV().LJIILIIL(commerceModel.getRelatedHotSentence(), commerceModel.getSentenceId());
        }
    }

    public final Bundle xV(boolean z) {
        AVRecommendHashTagResponse aVRecommendHashTagResponseQh;
        C702490RaG.LIZJ(C701730RXs.LIZJ(BV()), new C0TL4(BV()), Scene.PUBLISH, Scene.SEND_REQUEST);
        BV().userClickPublishTime = this.P;
        if (C2317371Fga.LIZLLL != null && getActivity() != null) {
            aVRecommendHashTagResponseQh = C2317371Fga.LIZLLL.LIZ(this).Qh();
        } else {
            aVRecommendHashTagResponseQh = null;
        }
        InterfaceC746200T8t interfaceC746200T8tLIZ = PublishExtKt.LIZ(BV());
        interfaceC746200T8tLIZ.LIZJ(this.K, this.f12561J, false, false, false);
        interfaceC746200T8tLIZ.LIZ(aVRecommendHashTagResponseQh);
        return interfaceC746200T8tLIZ.build();
    }

    public final void WV(View view) throws Resources.NotFoundException {
        String string;
        if (AVCommerceMediaServiceImpl.createICommerceMediaServicebyMonsterPlugin(false).isCommerceUser() && RV()) {
            if (this.E == null) {
                this.E = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ru__res_0x7f0a75f1)).inflate();
            }
            String string2 = view.getResources().getString(R.string.__res_0x7f116b7b);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = view.getResources().getString(R.string.__res_0x7f116b7c);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = string3.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            CheckBox checkBox = null;
            if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) lowerCase, false, 2, (Object) null)) {
                String lowerCase2 = string3.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                string = StringsKt__StringsJVMKt.replace$default(string2, lowerCase2, string3, false, 4, (Object) null);
            } else {
                string = view.getResources().getString(R.string.__res_0x7f116b7b, string3);
                Intrinsics.checkNotNull(string);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            spannableStringBuilder.setSpan(new C1356405Cl(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f061b75)), string.length() - string3.length(), string.length(), 18);
            View view2 = this.E;
            Intrinsics.checkNotNull(view2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rva);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            textView.setText(spannableStringBuilder);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setHighlightColor(0);
            View view3 = this.E;
            if (view3 != null) {
                checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ew__res_0x7f0a240d);
            }
            this.D = checkBox;
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
            CheckBox checkBox2 = this.D;
            if (checkBox2 != null) {
                checkBox2.setClickable(false);
            }
            View view4 = this.E;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 3948));
            }
        }
    }

    public static void XV(ImagesPublishFragment imagesPublishFragment) {
        Object systemService;
        InputMethodManager inputMethodManager;
        InterfaceC497690JWy accountService;
        View currentFocus;
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(imagesPublishFragment, 153);
        imagesPublishFragment.getClass();
        if (InfiniPublishExpOptExperiments$InfiniPublishExpOptNoNetWorkCheckSwitch.LIZ()) {
            CreativeStyleToastFactory.LJ(imagesPublishFragment.getActivity(), R.string.__res_0x7f115792, CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        imagesPublishFragment.BV().getPublishSafeModel().setClickPublishBtnTime(Long.valueOf(System.currentTimeMillis()));
        boolean zIsLogin = false;
        C1080060e6T.LIZ.LIZ(imagesPublishFragment.BV(), false);
        if (HashTagCountLimitLevelExperiment.LIZIZ()) {
            HashTagCountLimitLevelExperiment.LJFF(imagesPublishFragment.getContext(), imagesPublishFragment.BV().getEditReportModel(), imagesPublishFragment.BV().getEditContextModel().getCreationId());
            return;
        }
        FragmentActivity activity = imagesPublishFragment.getActivity();
        IBinder windowToken = null;
        if (activity != null) {
            systemService = activity.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            inputMethodManager = (InputMethodManager) systemService;
        } else {
            inputMethodManager = null;
        }
        if (inputMethodManager != null) {
            FragmentActivity activity2 = imagesPublishFragment.getActivity();
            if (activity2 != null && (currentFocus = activity2.getCurrentFocus()) != null) {
                windowToken = currentFocus.getWindowToken();
            }
            if (inputMethodManager.hideSoftInputFromWindow(windowToken, 0)) {
                imagesPublishFragment.Z = true;
            }
        }
        if (imagesPublishFragment.BV().getImageAlbumData() != null && (!imagesPublishFragment.BV().getImageAlbumData().getImageAlbumItems().isEmpty())) {
            VideoPublishEditModel model = imagesPublishFragment.BV();
            String str = imagesPublishFragment.S;
            if (str == null) {
                str = "";
            }
            boolean z = imagesPublishFragment.EV().LIZJ;
            Intrinsics.checkNotNullParameter(model, "model");
            CreativeMonitorExperiment.LJII("performance_publish_click", new ALambdaS15S1110000_17(str, z, model, 6));
            LiveModel liveModel = model.livePublishModel;
            if (liveModel != null) {
                Intrinsics.checkNotNull(liveModel);
                if (Intrinsics.areEqual(EnterInfiniBlockUtil.LIVE_HIGHLIGHT, liveModel.getLiveType())) {
                    C2268221DjV.LIZ().LJJLL();
                    C0TQ4 c0tq4 = C0TQ4.LIZ;
                    LiveModel liveModel2 = model.livePublishModel;
                    Intrinsics.checkNotNull(liveModel2);
                    c0tq4.LIZLLL(liveModel2.getTrackExtras());
                }
            }
            C1G59.LJIILIIL(C0GHI.LIZIZ, "PublishDurationMonitor MANUAL_START");
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            }
            new C420420GTt(zIsLogin);
            if (!zIsLogin) {
                RuntimeBehaviorManager.LIZ("LG");
                imagesPublishFragment.OV();
            }
            if (!zIsLogin) {
                return;
            }
            aLambdaS849S0100000_18.invoke();
            return;
        }
        CreativeStyleToastFactory.LIZLLL(C2268221DjV.LIZIZ(), imagesPublishFragment.getString(R.string.__res_0x7f11672b, "发布"), CreativeStyleToastFactory.ToastScene.PUBLISH);
    }

    public static void ZV(final ImagesPublishFragment imagesPublishFragment) {
        if (imagesPublishFragment.getContext() == null) {
            C0TIW.LIZJ.LJIIJ("can not startPrePublish, due to context is null.");
            return;
        }
        C0THS.LIZJ.getClass();
        C0THS.LJIIL("tryStartPrePublish", "start tryStartPrePublish =====>");
        C0TIW c0tiw = C0TIW.LIZJ;
        c0tiw.LJIIJ("start calculatePrePublishType");
        if (imagesPublishFragment.B == -1) {
            Context context = imagesPublishFragment.getContext();
            Intrinsics.checkNotNull(context);
            imagesPublishFragment.B = C749200TKh.LIZ(context, imagesPublishFragment.BV());
        }
        imagesPublishFragment.V0 = true;
        if (imagesPublishFragment.B == 2 && EditPagePrePublishController.LJFF()) {
            c0tiw.LJIIJ("current publishType is :Publish.TYPE_PRE_PUBLISH, start check PublishTaskList");
            Intent intent = new Intent();
            final Bundle bundleXV = imagesPublishFragment.xV(true);
            if (bundleXV != null) {
                bundleXV.putInt("pre_publish_type", imagesPublishFragment.B);
            }
            intent.putExtra("publish_bundle", bundleXV);
            imagesPublishFragment.f12563X = "";
            c0tiw.LJIIJ("tryStartPrePublish bundleCreated && setPublishId='' ");
            if (PublishScheduler.getPublishTaskListSize() == 0 && !AutoRetryController.LIZLLL()) {
                c0tiw.LJIIJ("tryStartPrePublish getPublishTaskListSize is empty, can start pre publish");
                c0tiw.LJIIJ("tryStartPrePublish start checkDraft");
                if (bundleXV == null) {
                    return;
                }
                if (imagesPublishFragment.BV().fromDraft()) {
                    c0tiw.LJIIJ("draftPrePublish fromDraft:true");
                    C1301720jrz.LIZJ(new Runnable() { // from class: X.0Gju
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0TSD c0tsdLIZJ;
                            String draftPrimaryKey = this.a.BV().getDraftPrimaryKey();
                            C0TIW c0tiw2 = C0TIW.LIZJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("draftPrePublish fromDraft:true, draftPrimaryKey:");
                            sb.append(draftPrimaryKey);
                            c0tiw2.LJIIJ(StringBuilderCache.release(sb));
                            IAVDraftService iAVDraftServiceDraftService = AVExternalServiceImpl.LIZ().draftService();
                            Intrinsics.checkNotNull(draftPrimaryKey);
                            AwemeDraft awemeDraftQueryDraft = iAVDraftServiceDraftService.queryDraft(1, draftPrimaryKey);
                            if (awemeDraftQueryDraft != null && (c0tsdLIZJ = DraftFileChecker.LIZJ(5, awemeDraftQueryDraft)) != null && c0tsdLIZJ.LIZ == 0) {
                                com.ss.android.ugc.aweme.shortvideo.publish.PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundleXV);
                                publishModelLIZIZ.setDraft(awemeDraftQueryDraft);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("draftPrePublish fromNewDraft:false, AwemeDraft is null?:false, publishModel build Success, creationId:");
                                sb2.append(publishModelLIZIZ.getCreationId());
                                c0tiw2.LJIIJ(StringBuilderCache.release(sb2));
                                c0tiw2.LJIIJ("draftPrePublish fromNewDraft:false, prestartOnePublsihTask by PublishScheduler");
                                ImagesPublishFragment imagesPublishFragment2 = this.a;
                                List<String> list = imagesPublishFragment2.C1;
                                List<ImageEditBean> imageAlbumItems = imagesPublishFragment2.BV().getImageAlbumData().getImageAlbumItems();
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                                Iterator<T> it = imageAlbumItems.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((ImageEditBean) it.next()).getOriginalImageInfo().getOriginPath());
                                }
                                ((ArrayList) list).addAll(arrayList);
                                PublishScheduler.prestartOnePublsihTask(PreStartPublishServiceFrom.PUBLISH_PAGE, publishModelLIZIZ, "imagePage");
                                return;
                            }
                            c0tiw2.LJIIJ("draftPrePublish fromNewDraft:false, AwemeDraft is null?:true, stop prePublish");
                        }
                    });
                    return;
                }
                c0tiw.LJIIJ("draftPrePublish fromDraft:false, need saveDraft before prePublish, prepare to start save draft");
                imagesPublishFragment.L1 = true;
                c0tiw.LJIIJ("saveDraftPrePublish start saving draft for prePublish");
                if (!C416000GCt.LIZ()) {
                    final AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(imagesPublishFragment.BV(), "to_publish");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("saveDraftPrePublish create draft success for prePublish, creationId:");
                    sb.append(awemeDraftLIZIZ.LJJIII());
                    sb.append(", stage:");
                    sb.append(awemeDraftLIZIZ.LJLJLLL());
                    c0tiw.LJIIJ(StringBuilderCache.release(sb));
                    PublishExtKt.LJIIIZ(awemeDraftLIZIZ, imagesPublishFragment.BV());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("saveDraftPrePublish updateDraftPublishStageIfNeeded, creationId:");
                    sb2.append(awemeDraftLIZIZ.LJJIII());
                    sb2.append(", stage:");
                    sb2.append(awemeDraftLIZIZ.LJLJLLL());
                    c0tiw.LJIIJ(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("saveDraftPrePublish start saving draft for prePublish, creationId:");
                    sb3.append(awemeDraftLIZIZ.LJJIII());
                    sb3.append(", stage:");
                    sb3.append(awemeDraftLIZIZ.LJLJLLL());
                    c0tiw.LJIIJ(StringBuilderCache.release(sb3));
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld.LIZ.LJIL(false, new C426320Ggt<>(DraftSaveFrom.PRE_PUBLISH, awemeDraftLIZIZ, imagesPublishFragment.BV(), null), null, new IDraftSaveCallback() { // from class: X.0Gjt
                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                        public final void onDraftSaveSuccess() {
                            C0TIW c0tiw2 = C0TIW.LIZJ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("saveDraftPrePublish save draft success, creationId:");
                            sb4.append(awemeDraftLIZIZ.LJJIII());
                            sb4.append(", stage:");
                            sb4.append(awemeDraftLIZIZ.LJLJLLL());
                            c0tiw2.LJIIJ(StringBuilderCache.release(sb4));
                            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundleXV);
                            ImagesPublishFragment imagesPublishFragment2 = imagesPublishFragment;
                            List<String> list = imagesPublishFragment2.C1;
                            List<ImageEditBean> imageAlbumItems = imagesPublishFragment2.BV().getImageAlbumData().getImageAlbumItems();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                            Iterator<T> it = imageAlbumItems.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((ImageEditBean) it.next()).getOriginalImageInfo().getOriginPath());
                            }
                            ((ArrayList) list).addAll(arrayList);
                            ImagesPublishFragment imagesPublishFragment3 = imagesPublishFragment;
                            VideoPublishEditModel videoPublishEditModelLIZLLL = PublishExtKt.LIZLLL(awemeDraftLIZIZ, imagesPublishFragment3.BV(), "ImagesPublishFragment");
                            imagesPublishFragment3.getClass();
                            Intrinsics.checkNotNullParameter(videoPublishEditModelLIZLLL, "<set-?>");
                            imagesPublishFragment3.g = videoPublishEditModelLIZLLL;
                            C0TIW c0tiw3 = C0TIW.LIZJ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("saveDraftPrePublish >>> reAssign mModel 2 >>> onDraftSaveSuccess >>> mModel = ");
                            sb5.append(imagesPublishFragment.BV());
                            c0tiw3.LJIIJ(StringBuilderCache.release(sb5));
                            publishModelLIZIZ.setEditModel(imagesPublishFragment.BV());
                            publishModelLIZIZ.setDraft(awemeDraftLIZIZ);
                            c0tiw3.LJIIJ("saveDraftPrePublish fromNewDraft:true, prestartOnePublsihTask by PublishScheduler");
                            PublishScheduler.prestartOnePublsihTask(PreStartPublishServiceFrom.PUBLISH_PAGE, publishModelLIZIZ, "imagePage");
                            imagesPublishFragment.L1 = false;
                            ImagesPublishFragment imagesPublishFragment4 = imagesPublishFragment;
                            imagesPublishFragment4.H1.onNext(Boolean.valueOf(imagesPublishFragment4.L1));
                        }

                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                        public final void onDraftSaveFailed(String str) {
                            C0TIW c0tiw2 = C0TIW.LIZJ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("saveDraftPrePublish save draft failed, msg:");
                            if (str == null) {
                                str = "null";
                            }
                            sb4.append(str);
                            sb4.append(", stop prePublish");
                            c0tiw2.LJIIJ(StringBuilderCache.release(sb4));
                            imagesPublishFragment.L1 = false;
                            ImagesPublishFragment imagesPublishFragment2 = imagesPublishFragment;
                            imagesPublishFragment2.H1.onNext(Boolean.valueOf(imagesPublishFragment2.L1));
                        }
                    });
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ImagesPublishFragment$saveDraftPrePublish$1(imagesPublishFragment, bundleXV, null), 2, null);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("tryStartPrePublish FAILED PublishTaskListSize:");
            sb4.append(PublishScheduler.getPublishTaskListSize());
            sb4.append(", hasWaitRetry:");
            sb4.append(AutoRetryController.LIZLLL());
            sb4.append(", can not start pre publish. STOP PrePublish");
            c0tiw.LJIIJ(StringBuilderCache.release(sb4));
            return;
        }
        c0tiw.LJIIJ("tryStartPrePublish publishType=Publish.TYPE_NORMAL_PUBLISH. Cannot start pre publish, STOP PrePublish");
    }

    public final void YV(final DraftSaveFrom draftSaveFrom) {
        boolean zIsLogin;
        int i;
        String str;
        String strLJIL;
        int i2;
        String imprPosition;
        Object creationMode;
        Integer numValueOf;
        String strLLIILII;
        String strLLIIZ;
        CommerceModel commerce;
        MicroAppModel microAppModel;
        MicroApp microApp;
        CreationModel creationModel;
        InterfaceC497690JWy accountService;
        int i3 = 0;
        if (BV().getImageAlbumData().getImageAlbumItems().isEmpty()) {
            CreativeStyleToastFactory.LIZLLL(C2268221DjV.LIZIZ(), getString(R.string.__res_0x7f11672b, "存草稿"), CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        POIModel poi = null;
        if (!zIsLogin) {
            OV();
        }
        if (zIsLogin) {
            C2268221DjV.LIZ().LJJLI().LJIILL(BV().getEditContextModel().getCreationId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[realSaveDraft]: creation id = ");
            sb.append(BV().getEditContextModel().getCreationId());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            if (this.L0 && NV("SaveDraft")) {
                return;
            }
            this.L0 = true;
            C749650TMa c749650TMa = C749650TMa.LIZ;
            getContext();
            c749650TMa.getClass();
            C749650TMa.LIZIZ("SaveDraft");
            final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("photo_source", BV().getEditReportModel().getPhotoSource());
            eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(BV()));
            List<ImageEditBean> imageAlbumItems = BV().getImageAlbumData().getImageAlbumItems();
            if (imageAlbumItems != null && !imageAlbumItems.isEmpty()) {
                i = 0;
            } else {
                i = 1;
            }
            eventMapBuilderNewBuilder.appendParam("is_empty", i);
            eventMapBuilderNewBuilder.appendParam("creation_id", BV().getEditContextModel().getCreationId());
            eventMapBuilderNewBuilder.appendParam("shoot_way", BV().getEditReportModel().getShootWay());
            eventMapBuilderNewBuilder.appendParam("draft_id", BV().getEditReportModel().getDraftId());
            boolean zHasSubtitle = BV().hasSubtitle();
            String str2 = ProfileManager.VERSION;
            if (!zHasSubtitle) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_subtitle", str);
            eventMapBuilderNewBuilder.appendParam("task_id", PublishMob.LJJIJIIJIL(BV()));
            eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
            eventMapBuilderNewBuilder.appendParam("content_source", C0TH7.GV(BV()));
            if (BV().isImageEditMode()) {
                strLJIL = "multi_photo";
            } else {
                strLJIL = VideoPublishEditModelExtKt.LJIL(BV());
            }
            eventMapBuilderNewBuilder.appendParam("content_type", strLJIL);
            eventMapBuilderNewBuilder.appendParam("last_group_id", BV().getEditContextModel().getLastGroupId());
            MainBusinessContext mainBusinessContext = BV().getMainBusinessContext();
            List<TextExtraStruct> structList = BV().getStructList();
            if (structList == null || ((structList instanceof Collection) && structList.isEmpty())) {
                i2 = 0;
            } else {
                Iterator<T> it = structList.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((TextExtraStruct) it.next()).getType() == 0 && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            eventMapBuilderNewBuilder.appendParam("at_prop_cnt", C0T5Y.LIZLLL(mainBusinessContext, i2));
            MainBusinessContext mainBusinessContext2 = BV().getMainBusinessContext();
            List<TextExtraStruct> structList2 = BV().getStructList();
            if (structList2 != null && (!(structList2 instanceof Collection) || !structList2.isEmpty())) {
                Iterator<T> it2 = structList2.iterator();
                i3 = 0;
                while (it2.hasNext()) {
                    if (((TextExtraStruct) it2.next()).getType() == 1 && (i3 = i3 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            eventMapBuilderNewBuilder.appendParam("tag_prop_cnt", C0T5Y.LIZ(mainBusinessContext2, i3));
            eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
            eventMapBuilderNewBuilder.appendParam("shoot_way", BV().getEditReportModel().getShootWay());
            eventMapBuilderNewBuilder.appendParam("prop_list", BV().getStickers());
            eventMapBuilderNewBuilder.appendParam("music_selected_from", BV().getMusicOrigin());
            C0T4C.LJFF(BV(), eventMapBuilderNewBuilder);
            C0GYL c0gyl = DraftSaveFrom.Companion;
            int uniqueCode = draftSaveFrom.getUniqueCode();
            c0gyl.getClass();
            eventMapBuilderNewBuilder.appendParam("save_draft_method", C0GYL.LIZ(uniqueCode));
            C0T70.LIZIZ(eventMapBuilderNewBuilder, "enter_method", BV().getEditReportModel().getEnterMethod(), Intrinsics.areEqual(BV().getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
            VideoPublishEditModelExtKt.LJLLLL(BV(), eventMapBuilderNewBuilder);
            if (BV().aspectRatioContext != null) {
                eventMapBuilderNewBuilder.appendParam("canvas_type", C702660RaX.LIZIZ(BV().aspectRatioContext.getAspectRatioRatioTag(), BV()));
                eventMapBuilderNewBuilder.appendParam("original_canvas_type", C702660RaX.LIZ(BV().aspectRatioContext.getAspectRatioRatioTag()));
            }
            MobUtilsKt.LJIIIIZZ(BV().getPropCardPosition(), BV().getEditReportModel().getShootWay(), eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("publish_cnt", ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().getPublishTaskSize());
            if (BV().getEditMusicModel().isPropPageMusic() && !TextUtils.isEmpty(BV().getMusicPath())) {
                eventMapBuilderNewBuilder.appendParam("is_prop_page_music", 1);
            }
            eventMapBuilderNewBuilder.appendParam("is_similar_music", VideoPublishEditModelExtKt.LJI(BV()) ? 1 : 0);
            C0TRM.LJIILLIIL(null, eventMapBuilderNewBuilder);
            C0TRM.LJIILJJIL(BV().getEditReportModel().getActivityMobJson(), eventMapBuilderNewBuilder);
            SearchParams searchParams = BV().getEditReportModel().getSearchParams();
            if (searchParams != null) {
                eventMapBuilderNewBuilder.appendParam("search_params", searchParams);
            }
            eventMapBuilderNewBuilder.appendParam("is_music_template", "0");
            StickerInfo stickerInfo = BV().getStickerInfo();
            String str3 = "";
            if (stickerInfo == null || (imprPosition = stickerInfo.getImprPosition()) == null) {
                imprPosition = "";
            }
            eventMapBuilderNewBuilder.appendParam("prop_impr_position", imprPosition);
            String str4 = BV().mStickerTabTypes;
            if (str4 != null) {
                str3 = str4;
            }
            eventMapBuilderNewBuilder.appendParam("tab_type", str3);
            eventMapBuilderNewBuilder.appendParam("plus_icon_type", BV().plusIconType);
            eventMapBuilderNewBuilder.appendParam("shoot_enter_from", BV().getEditReportModel().getShootEnterFrom());
            EditReportModel editReportModel = BV().getEditReportModel();
            if (editReportModel == null || (creationModel = editReportModel.getCreationModel()) == null || (creationMode = creationModel.getCreationMode()) == null) {
                creationMode = "0";
            }
            eventMapBuilderNewBuilder.appendParam("creation_mode", creationMode);
            eventMapBuilderNewBuilder.appendParam("lv_previous", BV().getLvPreviousByUpload());
            C0TRM.LJIILL(BV().getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
            for (Map.Entry<String, String> entry : BV().getEditReportModel().getPassthoughMobParams().entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
            AVMusic aVMusic = BV().music;
            if (aVMusic != null) {
                numValueOf = Integer.valueOf(aVMusic.getPresenterDuration());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_duration", numValueOf);
            eventMapBuilderNewBuilder.appendParam("music_edited_from", BV().getEditMusicModel().getEditMusicFrom());
            if (!BV().hasEditStickerTime()) {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_time_set", str2);
            eventMapBuilderNewBuilder.appendParam("time_sticker_cnt", BV().editInfoStickerCount());
            eventMapBuilderNewBuilder.appendParam("time_text_sticker_cnt", BV().editTextStickerCount());
            CreativeMonitorExperiment.LJII("save_draft", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment$realSaveDraft$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                    return Unit.INSTANCE;
                }
            });
            PV("save_draft");
            C2268221DjV.LIZ().getPoiService().LIZ();
            aW();
            VV();
            AV().LJI(C0TES.LIZ(BV()));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start save draft before publish creation id = ");
            sb2.append(BV().getEditContextModel().getCreationId());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
            final AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(BV(), "save_draft");
            if (TextUtils.isEmpty(BV().poiData)) {
                awemeDraftLIZIZ.LLLLZ(C1GAI.LIZLLL(8));
            }
            wV();
            if (C2268221DjV.LIZ().getAccountService().isBindToutiao() && BV().videoSyncStruct != null && BV().videoSyncStruct.getVideoSyncPermissionStruct() != null) {
                XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
                VideoPublishEditModel videoPublishEditModelBV = BV();
                xiguaVideoSyncHelper.getClass();
                XiguaVideoSyncHelper.LJIIJ(videoPublishEditModelBV);
            }
            IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
            String strLJJIII = awemeDraftLIZIZ.LJJIII();
            C750150TNy c750150TNyLJJJJI = awemeDraftLIZIZ.LJJJJI();
            if (c750150TNyLJJJJI != null) {
                strLLIILII = c750150TNyLJJJJI.LLIILII();
            } else {
                strLLIILII = null;
            }
            C750150TNy c750150TNyLJJJJI2 = awemeDraftLIZIZ.LJJJJI();
            if (c750150TNyLJJJJI2 != null) {
                strLLIIZ = c750150TNyLJJJJI2.LLIIZ();
            } else {
                strLLIIZ = null;
            }
            AwemeDraftModel awemeDraftModelLJJIJ = awemeDraftLIZIZ.LJJIJ();
            if (awemeDraftModelLJJIJ != null) {
                commerce = awemeDraftModelLJJIJ.getCommerce();
            } else {
                commerce = null;
            }
            AwemeDraftModel awemeDraftModelLJJIJ2 = awemeDraftLIZIZ.LJJIJ();
            if (awemeDraftModelLJJIJ2 != null && (microApp = awemeDraftModelLJJIJ2.getMicroApp()) != null) {
                microAppModel = microApp.getMicroAppModel();
            } else {
                microAppModel = null;
            }
            AwemeDraftModel awemeDraftModelLJJIJ3 = awemeDraftLIZIZ.LJJIJ();
            if (awemeDraftModelLJJIJ3 != null) {
                poi = awemeDraftModelLJJIJ3.getPoi();
            }
            iAVPublishServicePublishService.anchorMonitoringMob(strLJJIII, strLLIILII, strLLIIZ, commerce, microAppModel, poi, null, "save_draft");
            uV("SaveDraft");
            if (C416000GCt.LIZ()) {
                String string = C2317371Fga.LIZ.getString(R.string.__res_0x7f116cb7);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ImagesPublishFragment$saveDraft$1(awemeDraftLIZIZ, draftSaveFrom, fC(string), this, true, null), 2, null);
            } else {
                C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(draftSaveFrom, awemeDraftLIZIZ, BV(), DraftVisibility.VISIBLE);
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld.LIZ.LJIL(true, c426320Ggt, this, new IDraftSaveCallback() { // from class: X.0GEe
                    public final /* synthetic */ boolean LIZJ = true;

                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveSuccess() {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[saveDraftNew]: creation id = ");
                        sb3.append(awemeDraftLIZIZ.LJJIII());
                        sb3.append(" save to draft successfully");
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                        this.HV(awemeDraftLIZIZ, this.LIZJ);
                    }

                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveFailed(String str5) {
                        this.GV(draftSaveFrom, str5, this.LIZJ);
                    }
                });
            }
        }
    }

    public final boolean dW(VideoPublishEditModel videoPublishEditModel, String str) {
        C2268221DjV.LIZ().LJJIIZ();
        boolean zLJIILLIIL = DraftServiceOld.LIZ.LJIILLIIL(videoPublishEditModel);
        if (zLJIILLIIL) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().consumeReShootGuideIfAny(null);
        }
        return zLJIILLIIL;
    }

    public static void IV(View view, ATListenerS624S0100000_18 aTListenerS624S0100000_18) {
        if ((view instanceof ExpandableLinearLayout) || view.getId() == R.id.kik) {
            return;
        }
        if (!(view instanceof EditText)) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, aTListenerS624S0100000_18);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                IV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, aTListenerS624S0100000_18);
            }
        }
    }

    public final void cW(int i, int i2) {
        List<ImageEditBean> arrayList;
        String editPath;
        ImageAlbumData imageAlbumData = BV().getImageAlbumData();
        if (imageAlbumData == null || (arrayList = imageAlbumData.getImageAlbumItems()) == null) {
            arrayList = new ArrayList<>();
        }
        String str = "";
        if (arrayList.size() <= i2) {
            editPath = "";
        } else {
            editPath = arrayList.get(i2).getEditPath();
        }
        String[] strArr = new String[3];
        int i3 = 0;
        strArr[0] = BV().getCoverPublishModel().getVideoCropCoverPath();
        strArr[1] = BV().getVideoCoverPath();
        if (this.y1.size() > i2) {
            str = this.y1.get(i2);
        }
        strArr[2] = str;
        while (true) {
            if (FileUtils.LIZJ(strArr[i3])) {
                editPath = strArr[i3];
                Intrinsics.checkNotNull(editPath);
                break;
            } else {
                i3++;
                if (i3 >= 3) {
                    break;
                }
            }
        }
        ImagePublishThumbnailContainer imagePublishThumbnailContainer = null;
        if (i != i2) {
            ImagePublishThumbnailContainer imagePublishThumbnailContainer2 = this.g1;
            if (imagePublishThumbnailContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImagesPublishThumbnailContainer");
                imagePublishThumbnailContainer2 = null;
            }
            String str2 = this.y1.get(i);
            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
            imagePublishThumbnailContainer2.LIZJ(i, str2);
        }
        ImagePublishThumbnailContainer imagePublishThumbnailContainer3 = this.g1;
        if (imagePublishThumbnailContainer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImagesPublishThumbnailContainer");
            imagePublishThumbnailContainer3 = null;
        }
        imagePublishThumbnailContainer3.setCoverIndicator(i2);
        ImagePublishThumbnailContainer imagePublishThumbnailContainer4 = this.g1;
        if (imagePublishThumbnailContainer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImagesPublishThumbnailContainer");
        } else {
            imagePublishThumbnailContainer = imagePublishThumbnailContainer4;
        }
        imagePublishThumbnailContainer.LIZJ(i2, editPath);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HV(com.ss.android.ugc.aweme.draft.model.AwemeDraft r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment.HV(com.ss.android.ugc.aweme.draft.model.AwemeDraft, boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String str;
        String str2;
        String str3;
        String content;
        List<TextExtraStruct> mutableList;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AutoTransition autoTransition = new AutoTransition();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        activity.getWindow().setSharedElementReenterTransition(autoTransition);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        activity2.getWindow().setSharedElementExitTransition(new AutoTransition());
        IV(view, this.b1);
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        Serializable serializable = arguments.getSerializable("args");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) serializable;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
        this.g = videoPublishEditModel;
        Pattern pattern = C0TJP.LIZ;
        VideoPublishEditModel model = BV();
        Intrinsics.checkNotNullParameter(model, "model");
        if (!model.isImageEditMode()) {
            String title = model.getPublishModel().getTitle();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<recalCaptionAndExtraIfExperimentChanged>    caption = <");
            sb.append(title);
            sb.append('>');
            ALog.d("IndependentCaption", StringBuilderCache.release(sb));
            if (title != null && !StringsKt__StringsKt.isBlank(title)) {
                Pair pairLIZ = C0TJP.LIZ(model);
                model.getPublishModel().setTitle(null);
                model.getPublishModel().setText((String) pairLIZ.getFirst());
                List list = (List) pairLIZ.getSecond();
                if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
                    model.getPublishModel().setTextExtra(mutableList);
                }
            }
        }
        this.f12561J = C0TH3.LIZ(arguments, BV());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dh_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.G = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.K = arguments.getBoolean("enter_record_from_other_platform", false);
        this.L = arguments.getBoolean("edit_publish_session_end_together", false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cu5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (BV().microAppExtraInfo == null) {
            VideoPublishEditModel videoPublishEditModelBV = BV();
            C765410TtY c765410TtY = OpenPlatformMicroAppExtraInfo.Companion;
            MicroAppModel microAppModel = BV().microAppModel;
            Anchor anchor = getCommerceModel().getAnchor();
            if (anchor != null) {
                content = anchor.getContent();
            } else {
                content = null;
            }
            c765410TtY.getClass();
            videoPublishEditModelBV.microAppExtraInfo = C765410TtY.LIZ(content, microAppModel);
        }
        JV(view, bundle);
        String string = arguments.getString("image_publish_page_title");
        if (string != null && string.length() != 0) {
            AvDraftPublishView avDraftPublishView = this.y;
            if (avDraftPublishView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDraftPublishView");
                avDraftPublishView = null;
            }
            avDraftPublishView.setPublishButtonText(string);
            AvDraftPublishView avDraftPublishView2 = this.y;
            if (avDraftPublishView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDraftPublishView");
                avDraftPublishView2 = null;
            }
            avDraftPublishView2.LIZLLL(R.string.__res_0x7f11672f, string);
        }
        C723950SLe.LIZ(getActivity());
        C769960U2d c769960U2d = this.p;
        if (c769960U2d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
            c769960U2d = null;
        }
        c769960U2d.LIZLLL(this, C738390Sr4.LJ(BV()));
        FV().getClass();
        EditPagePrePublishController.LIZIZ(BV(), "image_publish_page");
        if (BV().getAnchorNoteModel().getLastFieldMapIsNullOrEmpty()) {
            str = "add";
        } else {
            str = "lose";
        }
        C0TKI.LIZIZ(BV(), AnchorStage.START_PUBLISH, str, null);
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            this.v1 = C679840Qep.LIZ(activity3, BV());
        }
        if (BV() != null && (str2 = BV().sentenceId) != null && str2.length() != 0 && (str3 = BV().hotSpotTag) != null && str3.length() != 0 && HotSpotLabelAb.LIZ()) {
            CV().LJIILIIL(BV().hotSpotTag, BV().sentenceId);
        }
        BV().getPublishSafeModel().setEnterPublishPageTime(Long.valueOf(System.currentTimeMillis()));
        C0RYO.LIZIZ(BV(), "shoot_from_third");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1291, viewGroup, false);
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void GV(DraftSaveFrom draftSaveFrom, String str, boolean z) {
        if (z) {
            if (str != null && (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "disk is full", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "No space left on device", false, 2, (Object) null))) {
                CreativeStyleToastFactory.LIZLLL(C2317371Fga.LIZ, getString(R.string.__res_0x7f112673), CreativeStyleToastFactory.ToastScene.PUBLISH);
            } else {
                CreativeStyleToastFactory.LIZLLL(C2317371Fga.LIZ, getString(R.string.__res_0x7f112674), CreativeStyleToastFactory.ToastScene.PUBLISH);
            }
            this.L0 = false;
        }
        if (draftSaveFrom == DraftSaveFrom.PUBLISH_ELIGIBLE_CHECK) {
            HV(null, z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        Serializable serializableExtra;
        Serializable serializableExtra2;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        CoCreateModuleNew coCreateModuleNew = null;
        if (i != 4) {
            if (i != 5) {
                if (i != 6) {
                    if (i != 2333) {
                        if (i == 10 && i2 == -1 && C019U.LIZ()) {
                            CoCreateModuleNew coCreateModuleNew2 = this.A;
                            if (coCreateModuleNew2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoCreateModule");
                            } else {
                                coCreateModuleNew = coCreateModuleNew2;
                            }
                            coCreateModuleNew.LJFF(intent);
                        }
                    } else {
                        FV().LIZJ();
                    }
                } else {
                    C0SKN c0sknEV = EV();
                    ALambdaS1004S0100000_17 aLambdaS1004S0100000_17 = new ALambdaS1004S0100000_17(this, 0);
                    c0sknEV.getClass();
                    if ((i2 == -1 || i2 == 9) && intent != null) {
                        Serializable serializableExtra3 = intent.getSerializableExtra("extra_image_edit_model");
                        boolean z = false;
                        boolean booleanExtra = intent.getBooleanExtra("extra_has_edit_cover", false);
                        if (serializableExtra3 != null && (serializableExtra3 instanceof VideoPublishEditModel)) {
                            if (i2 == 9) {
                                z = true;
                            }
                            aLambdaS1004S0100000_17.invoke(serializableExtra3, Boolean.valueOf(z), Boolean.valueOf(booleanExtra));
                        }
                    }
                }
            } else {
                C0SKN c0sknEV2 = EV();
                ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 191);
                c0sknEV2.getClass();
                if (i2 == -1) {
                    if (intent != null) {
                        serializableExtra2 = intent.getSerializableExtra("extra_image_edit_model");
                    } else {
                        serializableExtra2 = null;
                    }
                    if (!(serializableExtra2 instanceof VideoPublishEditModel)) {
                        serializableExtra2 = null;
                    }
                    aLambdaS901S0100000_17.invoke(serializableExtra2);
                }
            }
        } else {
            C0SKN c0sknEV3 = EV();
            ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 198);
            c0sknEV3.getClass();
            if (i2 == -1 && intent != null && (serializableExtra = intent.getSerializableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT")) != null) {
                aLambdaS902S0100000_18.invoke(serializableExtra);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MV(final android.view.View r27, boolean r28, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r29) {
        /*
            Method dump skipped, instructions count: 881
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment.MV(android.view.View, boolean, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }
}
