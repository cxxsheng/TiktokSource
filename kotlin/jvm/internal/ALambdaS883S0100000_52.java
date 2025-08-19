package kotlin.jvm.internal;

import X.AbstractC2386941IPh;
import X.AbstractC753930Tb2;
import X.C03ZF;
import X.C1252480iaZ;
import X.C1263970it6;
import X.C1376990lpO;
import X.C1877090yq0;
import X.C1877110yq2;
import X.C1877160yq7;
import X.C1886800z5f;
import X.C1894850zIe;
import X.C1903240zWB;
import X.C1903250zWC;
import X.C1903280zWF;
import X.C1916670zrq;
import X.C1CS2;
import X.C1GMK;
import X.C1I10;
import X.C1IGJ;
import X.C1IGO;
import X.C1IJD;
import X.C1ITI;
import X.C1ITS;
import X.C1ITT;
import X.C1ITU;
import X.C1ITV;
import X.C2305731F6y;
import X.C2377491HvM;
import X.C2377501HvN;
import X.C2377581HvV;
import X.C2377601HvX;
import X.C2377611HvY;
import X.C2377621HvZ;
import X.C2377671Hve;
import X.C2381941I6b;
import X.C2381951I6c;
import X.C2382191I7a;
import X.C2383531ICe;
import X.C2383541ICf;
import X.C2383551ICg;
import X.C2383561ICh;
import X.C2383601ICl;
import X.C2383611ICm;
import X.C2385081IId;
import X.C268930AZc;
import X.C406260Fpd;
import X.C409100FuD;
import X.C769620U0v;
import X.C770520U4h;
import X.C770530U4i;
import X.C770550U4k;
import X.C853520XTn;
import X.C899603Wt;
import X.C960540azh;
import X.InterfaceC205063155u;
import X.InterfaceC2381091I2u;
import X.InterpolatorC2386421INh;
import Y.AObjectS187S0100000_52;
import Y.AUListenerS237S0200000_52;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.aweme.im.platform.PlatformAbilityBase;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceLynxExplainCardContextService;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.utils.SafeNotifyContext;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.window.controller.DuxWindowSizeController;
import com.bytedance.ies.ezpermission.core.global.EzPermissionGlobalConfig;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageRender;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceHandler;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.ies.nleimage.jni.ResourceVector;
import com.bytedance.ies.nleimage.jni.StickerLayer;
import com.bytedance.ies.nleimage.jni.StringVector;
import com.bytedance.ies.nleimage.jni.TextTemplateLayer;
import com.bytedance.ies.nlemedia.DefaultNLEExecutor;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.plugin.VirtualRefreshPageTask;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.AppBarScrollPresenter;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.SLEventType;
import com.bytedance.ttcjpaysdk.code.common.securitylock.CJSecurityLock;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.legoimpl.configservice.EzPermissionGlobalConfigProviderServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.UIParam;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.ui.NearbyUgcDetailBottomPresenter;
import com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLowPowerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdPowerDowngradeOpt;
import com.ss.android.ugc.aweme.commercialize.power.IFeedAdPowerDowngradeTask;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editor.nle.NLEImageEditor;
import com.ss.android.ugc.aweme.editor.nle.NLEImageEditor$stickerManager$2$1;
import com.ss.android.ugc.aweme.editor.nle.utils.NLEImageRenderHolder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adaption.ContainerCornerComponent;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.im.audiorecord.AudioKitImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioASRHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.AbsInlineManager;
import com.ss.android.ugc.aweme.im.sdk.components.common.VisibleComponent;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.banner.StrangerBaseBarViewStub;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnManager;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelLifecycleOwner;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUIAnimatorPresenter;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUIGesturePresenter;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUILayoutPresenter;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUIStatePresenter;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenDrawerLayout;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.player.sdk.v3.PlayerHandlerThreadWrapper;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.ui.AlbumAutoFileBottomDialog;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.ui.AlbumAutoFilmLoadingUi;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleResourceManager;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.RealMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.ImagesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SingleVideoPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SlidesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.widget.AllInOneRecordLayout;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.byteaudiokit.ByteAudioKitDevice;
import com.ss.byteaudiokit.IBAudioKitADMObserver;
import com.ss.byteaudiokit.IBAudioKitAudioRecorderObserver;
import com.ss.byteaudiokit.IBAudioKitAudioStreamSink;
import com.ss.byteaudiokit.type.BAudioKitAudioAEDStateType;
import com.ss.byteaudiokit.type.BAudioKitAudioDiagnosisResult;
import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.BAudioKitAudioPropertiesInfo;
import com.ss.byteaudiokit.type.BAudioKitAudioVADStateType;
import com.ss.byteaudiokit.type.BAudioKitEventInfo;
import com.ss.byteaudiokit.type.BAudioKitMsgErrorWhat;
import com.ss.byteaudiokit.type.BAudioKitMsgInfoWhat;
import com.ss.byteaudiokit.type.BAudioKitRecordingErrorCode;
import com.ss.byteaudiokit.type.BAudioKitRecordingState;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviveState;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioMetaData;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamSinkPositionType;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public class ALambdaS883S0100000_52 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C1376990lpO c1376990lpO, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1376990lpO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C1GMK c1gmk, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1gmk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2377581HvV c2377581HvV, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2377581HvV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2377601HvX c2377601HvX, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2377601HvX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2377611HvY c2377611HvY, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2377611HvY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2377621HvZ c2377621HvZ, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2377621HvZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2381941I6b c2381941I6b, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2381941I6b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2381951I6c c2381951I6c, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2381951I6c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2382191I7a c2382191I7a, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2382191I7a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2383601ICl c2383601ICl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2383601ICl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2383611ICm c2383611ICm, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2383611ICm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2385081IId c2385081IId, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2385081IId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(InterpolatorC2386421INh interpolatorC2386421INh, int i) {
        super(0);
        this.$t = i;
        this.l0 = interpolatorC2386421INh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C1ITI c1iti, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1iti;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C1ITS c1its, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1its;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C1ITT c1itt, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1itt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C1ITU c1itu, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1itu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C1ITV c1itv, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1itv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS883S0100000_52(PlatformAbilityBase platformAbilityBase, PlatformAbilityBase<T> platformAbilityBase2) {
        super(0);
        this.$t = platformAbilityBase2;
        this.l0 = platformAbilityBase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(AudienceLynxExplainCardContextService audienceLynxExplainCardContextService, int i) {
        super(0);
        this.$t = i;
        this.l0 = audienceLynxExplainCardContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(SafeNotifyContext safeNotifyContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = safeNotifyContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(IXrtcHostFeedShareComponent iXrtcHostFeedShareComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = iXrtcHostFeedShareComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(DefaultNLEExecutor defaultNLEExecutor, int i) {
        super(0);
        this.$t = i;
        this.l0 = defaultNLEExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(VirtualRefreshPageTask virtualRefreshPageTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = virtualRefreshPageTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(AppBarScrollPresenter appBarScrollPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = appBarScrollPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask virtualRefreshPageTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = virtualRefreshPageTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(WaveNet waveNet, int i) {
        super(0);
        this.$t = i;
        this.l0 = waveNet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(UIParam uIParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = uIParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(NearbyUgcDetailBottomPresenter nearbyUgcDetailBottomPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = nearbyUgcDetailBottomPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(MomentPageShareAnimServiceImp momentPageShareAnimServiceImp, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentPageShareAnimServiceImp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(FeedAdLowPowerServiceImpl feedAdLowPowerServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedAdLowPowerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(NLEImageEditor nLEImageEditor, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLEImageEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(NLEImageRenderHolder nLEImageRenderHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLEImageRenderHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(ContainerCornerComponent containerCornerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = containerCornerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(AudioKitImpl audioKitImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioKitImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(VisibleComponent visibleComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = visibleComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(QLifecycleFragmentPresenter qLifecycleFragmentPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = qLifecycleFragmentPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(MLVideoChannelLifecycleOwner mLVideoChannelLifecycleOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = mLVideoChannelLifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(MultiScreenUIAnimatorPresenter multiScreenUIAnimatorPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = multiScreenUIAnimatorPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(MultiScreenUIGesturePresenter multiScreenUIGesturePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = multiScreenUIGesturePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(MultiScreenUILayoutPresenter multiScreenUILayoutPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = multiScreenUILayoutPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(MultiScreenUIStatePresenter multiScreenUIStatePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = multiScreenUIStatePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = newPadMultiScreenDrawerLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(PadMultiScreenDrawerLayout padMultiScreenDrawerLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = padMultiScreenDrawerLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(PlayerHandlerThreadWrapper playerHandlerThreadWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = playerHandlerThreadWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(PreviewNleImageRender previewNleImageRender, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewNleImageRender;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(RealMonitor realMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = realMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(SingleVideoPublishRootScene singleVideoPublishRootScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = singleVideoPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(SlidesPublishRootScene slidesPublishRootScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = slidesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(AllInOneRecordLayout allInOneRecordLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = allInOneRecordLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(NLEImagePreviewView nLEImagePreviewView, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLEImagePreviewView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l0 = runnable;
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
            default:
                return null;
        }
    }

    public final boolean invoke$0() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        ALambdaS1034S0100000_52 aLambdaS1034S0100000_52 = new ALambdaS1034S0100000_52(booleanRef, 0);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedList<WaveNode> linkedList = new LinkedList<>();
        for (WaveNode waveNode : ((WaveNet) this.l0).LJIIIIZZ) {
            aLambdaS1034S0100000_52.invoke$0(waveNode, linkedHashSet, linkedList);
        }
        return booleanRef.element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITU) aLambdaS883S0100000_52.l0).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITV) aLambdaS883S0100000_52.l0).LIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITV) aLambdaS883S0100000_52.l0).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITS) aLambdaS883S0100000_52.l0).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITS) aLambdaS883S0100000_52.l0).LJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITS) aLambdaS883S0100000_52.l0).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITT) aLambdaS883S0100000_52.l0).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1376990lpO) aLambdaS883S0100000_52.l0).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((PlatformAbilityBase) aLambdaS883S0100000_52.l0).get();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Integer.valueOf(StatusBarUtils.getStatusBarHeight(((C2381941I6b) aLambdaS883S0100000_52.l0).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Integer.valueOf(StatusBarUtils.getStatusBarHeight(((UIParam) aLambdaS883S0100000_52.l0).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Integer.valueOf(StatusBarUtils.getStatusBarHeight(((C2381951I6c) aLambdaS883S0100000_52.l0).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((MomentPageShareAnimServiceImp) aLambdaS883S0100000_52.l0).LJII = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((MomentPageShareAnimServiceImp) aLambdaS883S0100000_52.l0).LJII = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        InterfaceC2381091I2u interfaceC2381091I2u = ((MomentPageShareAnimServiceImp) aLambdaS883S0100000_52.l0).LIZJ;
        if (interfaceC2381091I2u != null) {
            interfaceC2381091I2u.LJJLIIIIJ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        NLEImageEditor nLEImageEditor = (NLEImageEditor) aLambdaS883S0100000_52.l0;
        nLEImageEditor.getClass();
        return new C1IGJ(nLEImageEditor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        final NLEImageEditor$stickerManager$2$1 nLEImageEditor$stickerManager$2$1 = new NLEImageEditor$stickerManager$2$1((NLEImageEditor) aLambdaS883S0100000_52.l0);
        return new C1IGO(nLEImageEditor$stickerManager$2$1) { // from class: X.1IG4
            public final Function1<C1IG3, Unit> LIZ;
            public final Map<Integer, C1IG7> LIZIZ;
            public final Map<Integer, C1IG6> LIZJ;
            public final AtomicInteger LIZLLL;

            @Override // X.C1IGO
            public final void destroy() {
                ((LinkedHashMap) this.LIZIZ).clear();
                ((LinkedHashMap) this.LIZJ).clear();
            }

            @Override // X.C1IGO
            public final void LJJJJZ() {
                Iterator it = ((LinkedHashMap) this.LIZIZ).values().iterator();
                while (it.hasNext()) {
                    this.LIZ.invoke(new C1IG5((C1IGQ) it.next()));
                }
                Iterator it2 = ((LinkedHashMap) this.LIZJ).values().iterator();
                while (it2.hasNext()) {
                    this.LIZ.invoke(new C1IG5((C1IGQ) it2.next()));
                }
                destroy();
            }

            @Override // X.C1IGO
            public final int LIZJ(final C1IG7 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.invoke(new C1IGM(params) { // from class: X.1IGA
                    public final C1IG7 LIZIZ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(params);
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.LIZIZ = params;
                    }

                    @Override // X.C1IGM
                    public final void LIZIZ(Layer layer) {
                        if (layer instanceof StickerLayer) {
                            StickerLayer stickerLayer = (StickerLayer) layer;
                            NLEImageSwigJNI.StickerLayer_setAlpha(stickerLayer.LIZJ, stickerLayer, this.LIZIZ.LJIIIZ);
                        }
                    }

                    @Override // X.C1IGM
                    public final Layer LIZJ(NLEImage nleImage) {
                        String strLJIIIIZZ;
                        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
                        Layer layerLIZLLL = nleImage.LIZLLL(this.LIZ.LIZ);
                        if (layerLIZLLL != null) {
                            strLJIIIIZZ = layerLIZLLL.LJIIIIZZ();
                        } else {
                            strLJIIIIZZ = null;
                        }
                        if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.StickerLayer_typeName_get())) {
                            long jStickerLayer_dynamicCast = NLEImageSwigJNI.StickerLayer_dynamicCast(Layer.LIZIZ(layerLIZLLL), layerLIZLLL);
                            if (jStickerLayer_dynamicCast == 0) {
                                return null;
                            }
                            return new StickerLayer(jStickerLayer_dynamicCast);
                        }
                        return layerLIZLLL;
                    }
                });
                return params.LJIIIIZZ;
            }

            @Override // X.C1IGO
            public final C1IGQ LIZLLL(int i) {
                C1IGQ c1igq = (C1IGQ) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
                if (c1igq == null) {
                    return (C1IGQ) ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(i));
                }
                return c1igq;
            }

            @Override // X.C1IGO
            public final int LJ(final C1IG6 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.invoke(new C1IGM(params) { // from class: X.1IG9
                    public final C1IG6 LIZIZ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(params);
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.LIZIZ = params;
                    }

                    @Override // X.C1IGM
                    public final void LIZIZ(Layer layer) {
                        if (layer instanceof TextTemplateLayer) {
                            for (TextContent textContent : this.LIZIZ.LJIIIZ) {
                                TextTemplateLayer textTemplateLayer = (TextTemplateLayer) layer;
                                NLEImageSwigJNI.TextTemplateLayer_setText(textTemplateLayer.LIZJ, textTemplateLayer, textContent.getIndex(), textContent.getValue());
                            }
                        }
                    }

                    @Override // X.C1IGM
                    public final Layer LIZJ(NLEImage nleImage) {
                        String strLJIIIIZZ;
                        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
                        Layer layerLIZLLL = nleImage.LIZLLL(this.LIZ.LIZ);
                        if (layerLIZLLL != null) {
                            strLJIIIIZZ = layerLIZLLL.LJIIIIZZ();
                        } else {
                            strLJIIIIZZ = null;
                        }
                        if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextTemplateLayer_typeName_get())) {
                            return TextTemplateLayer.LJIILIIL(layerLIZLLL);
                        }
                        return layerLIZLLL;
                    }
                });
                return params.LJIIIIZZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(nLEImageEditor$stickerManager$2$1, "handleOperation");
                this.LIZ = nLEImageEditor$stickerManager$2$1;
                this.LIZIZ = new LinkedHashMap();
                this.LIZJ = new LinkedHashMap();
                this.LIZLLL = new AtomicInteger(1);
            }

            @Override // X.C1IGO
            public final void LIZ(int i) {
                C1IGQ c1igqLIZLLL = LIZLLL(i);
                if (c1igqLIZLLL == null) {
                    return;
                }
                this.LIZ.invoke(new C1IG5(c1igqLIZLLL));
                if (c1igqLIZLLL.LIZ == null) {
                    this.LIZIZ.remove(Integer.valueOf(i));
                    this.LIZJ.remove(Integer.valueOf(i));
                }
            }

            @Override // X.C1IGO
            public final int LJFF(final C1IG7 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.invoke(new C1IG3(params) { // from class: X.1IGC
                    public final C1IG7 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.LIZ = params;
                    }

                    @Override // X.C1IG3
                    public final void LIZ(NLEImage nleImage) {
                        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
                        Resource resource = new Resource();
                        resource.LJI(ResourceType.kResourceTypeFile);
                        resource.LJFF(this.LIZ.LJI);
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        String[] strArr = this.LIZ.LJII;
                        if (strArr == null) {
                            strArr = new String[0];
                        }
                        StringVector stringVector = new StringVector();
                        NLEImageSwigJNI.StringVector_reserve(stringVector.a, stringVector, strArr.length);
                        for (String str : strArr) {
                            stringVector.LIZ(str);
                        }
                        StickerLayer stickerLayer = new StickerLayer(NLEImageSwigJNI.new_StickerLayer__SWIG_1(string, Resource.LIZ(resource), resource, stringVector.a, stringVector));
                        NLEImageSwigJNI.StickerLayer_setDependWidth(stickerLayer.LIZJ, stickerLayer, nleImage.LJIIIIZZ());
                        NLEImageSwigJNI.StickerLayer_setDependHeight(stickerLayer.LIZJ, stickerLayer, nleImage.LIZJ());
                        if (C1IGF.LJI(Integer.valueOf(NLEImageSwigJNI.NLEImage_addLayer__SWIG_0(nleImage.LIZ, nleImage, Layer.LIZIZ(stickerLayer), stickerLayer)))) {
                            this.LIZ.LIZ = string;
                            NLEImageSwigJNI.NLEImage_layout(nleImage.LIZ, nleImage);
                        }
                    }
                });
                String str = params.LIZ;
                if (str != null && str.length() != 0) {
                    int andIncrement = this.LIZLLL.getAndIncrement();
                    params.LJIIIIZZ = andIncrement;
                    this.LIZIZ.put(Integer.valueOf(andIncrement), params);
                }
                return params.LJIIIIZZ;
            }

            @Override // X.C1IGO
            public final int LJI(final C1IG6 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.invoke(new C1IG3(params) { // from class: X.1IGB
                    public final C1IG6 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.LIZ = params;
                    }

                    @Override // X.C1IG3
                    public final void LIZ(NLEImage nleImage) {
                        C1IGD[] c1igdArrLIZ;
                        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
                        Resource resource = new Resource();
                        resource.LJI(ResourceType.kResourceTypeFile);
                        resource.LJFF(this.LIZ.LJI);
                        ResourceVector resourceVector = new ResourceVector();
                        if (!TextUtils.isEmpty(this.LIZ.LJII) && (c1igdArrLIZ = ((C1IGE) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), this.LIZ.LJII, C1IGE.class)).LIZ()) != null) {
                            for (C1IGD c1igd : c1igdArrLIZ) {
                                if (c1igd.LIZ() != null && c1igd.LIZIZ() != null) {
                                    Resource resource2 = new Resource();
                                    resource2.LJI(ResourceType.kResourceTypeFile);
                                    resource2.LJFF(c1igd.LIZ());
                                    resource2.LJ(c1igd.LIZIZ());
                                }
                            }
                        }
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        TextTemplateLayer textTemplateLayer = new TextTemplateLayer(string, resource, resourceVector);
                        if (C1IGF.LJI(Integer.valueOf(NLEImageSwigJNI.NLEImage_addLayer__SWIG_0(nleImage.LIZ, nleImage, Layer.LIZIZ(textTemplateLayer), textTemplateLayer)))) {
                            this.LIZ.LIZ = string;
                            NLEImageSwigJNI.NLEImage_layout(nleImage.LIZ, nleImage);
                        }
                    }
                });
                String str = params.LIZ;
                if (str != null && str.length() != 0) {
                    int andIncrement = this.LIZLLL.getAndIncrement();
                    params.LJIIIIZZ = andIncrement;
                    this.LIZJ.put(Integer.valueOf(andIncrement), params);
                }
                return params.LJIIIIZZ;
            }

            @Override // X.C1IGO
            public final int LIZIZ(int i, int i2) {
                final C1IGQ c1igqLIZLLL = LIZLLL(i);
                if (c1igqLIZLLL == null) {
                    return -1;
                }
                this.LIZ.invoke(new C1IG3(c1igqLIZLLL) { // from class: X.1IG8
                    public final C1IGQ LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c1igqLIZLLL, "params");
                        this.LIZ = c1igqLIZLLL;
                    }

                    @Override // X.C1IG3
                    public final void LIZ(NLEImage nleImage) {
                        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
                        if (nleImage.LIZLLL(this.LIZ.LIZ) == null) {
                            return;
                        }
                        NLEImageSwigJNI.NLEImage_moveLayerOnTop(nleImage.LIZ, nleImage, this.LIZ.LIZ);
                    }
                });
                return 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJ("call_interception_popup_show", new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        final AudioKitImpl audioKitImpl = (AudioKitImpl) aLambdaS883S0100000_52.l0;
        return new IBAudioKitADMObserver() { // from class: X.1IIn
            @Override // com.ss.byteaudiokit.IBAudioKitADMObserver
            public final void onAudioDiagnosisResult(BAudioKitAudioDiagnosisResult bAudioKitAudioDiagnosisResult) {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "onAudioDiagnosisResult", null);
            }

            @Override // com.ss.byteaudiokit.IBAudioKitADMObserver
            public final void onReportCaptureVolume(BAudioKitAudioPropertiesInfo bAudioKitAudioPropertiesInfo) {
                Integer numValueOf;
                Integer numValueOf2;
                int i;
                IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("info?.linearVolume: ");
                if (bAudioKitAudioPropertiesInfo != null) {
                    numValueOf = Integer.valueOf(bAudioKitAudioPropertiesInfo.linearVolume);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("， info?.nonlinearVolume: ");
                if (bAudioKitAudioPropertiesInfo != null) {
                    numValueOf2 = Integer.valueOf(bAudioKitAudioPropertiesInfo.nonlinearVolume);
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(' ');
                sb.append(audioKitImpl.LJI().hashCode());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                AudioKitImpl audioKitImpl2 = audioKitImpl;
                if (bAudioKitAudioPropertiesInfo != null) {
                    i = bAudioKitAudioPropertiesInfo.linearVolume;
                } else {
                    i = 0;
                }
                audioKitImpl2.LIZ = i;
            }

            @Override // com.ss.byteaudiokit.IBAudioKitADMObserver
            public final void onEventInfo(ByteAudioKitDevice byteAudioKitDevice, BAudioKitEventInfo bAudioKitEventInfo) {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "onEventInfo", null);
            }

            @Override // com.ss.byteaudiokit.IBAudioKitADMObserver
            public final void onAudioAEDStateUpdate(ByteAudioKitDevice adm, BAudioKitAudioAEDStateType state) {
                Intrinsics.checkNotNullParameter(adm, "adm");
                Intrinsics.checkNotNullParameter(state, "state");
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "onAudioAEDStateUpdate", null);
            }

            @Override // com.ss.byteaudiokit.IBAudioKitADMObserver
            public final void onAudioVADStateUpdate(ByteAudioKitDevice adm, BAudioKitAudioVADStateType state) {
                Intrinsics.checkNotNullParameter(adm, "adm");
                Intrinsics.checkNotNullParameter(state, "state");
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "onAudioVADStateUpdate", null);
            }

            @Override // com.ss.byteaudiokit.IBAudioKitADMObserver
            public final void onError(ByteAudioKitDevice adm, BAudioKitMsgErrorWhat what, int i, String msg) {
                Intrinsics.checkNotNullParameter(adm, "adm");
                Intrinsics.checkNotNullParameter(what, "what");
                Intrinsics.checkNotNullParameter(msg, "msg");
                IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError: ");
                sb.append(what.value());
                sb.append(", ext_code: ");
                sb.append(i);
                sb.append(", msg: ");
                sb.append(msg);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                Function2<? super Integer, ? super String, Unit> function2 = audioKitImpl.LJIJ;
                if (function2 != null) {
                    function2.invoke(1, msg);
                }
            }

            @Override // com.ss.byteaudiokit.IBAudioKitADMObserver
            public final void onInfo(ByteAudioKitDevice adm, BAudioKitMsgInfoWhat what, int i, String msg) {
                Intrinsics.checkNotNullParameter(adm, "adm");
                Intrinsics.checkNotNullParameter(what, "what");
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (what.value() != BAudioKitMsgInfoWhat.NONE.value() || i == -103 || i == -104) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("error_code", what.value());
                    eventMapBuilderNewBuilder.appendParam("ext_code", i);
                    eventMapBuilderNewBuilder.appendParam("msg", msg);
                    eventMapBuilderNewBuilder.appendParam("audioId", audioKitImpl.LJ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("im_byte_audio_kit_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.audiorecord.AudioKitImpl", "com.ss.android.ugc.aweme.im.audiorecord.AudioKitImpl$audioKitObserver$2$1", "onInfo", "(Lcom/ss/byteaudiokit/ByteAudioKitDevice;Lcom/ss/byteaudiokit/type/BAudioKitMsgInfoWhat;ILjava/lang/String;)V", "0");
                }
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "onInfo: " + what.value() + ", ext_code: " + i + ", address: " + audioKitImpl.LJI().hashCode() + ", msg: " + msg, null);
            }

            @Override // com.ss.byteaudiokit.IBAudioKitADMObserver
            public final void onDeviceStateChanged(ByteAudioKitDevice adm, BAudioKitAudioDeviceType type, BAudioKitAudioDeviveState deviceState, String deviceId, String deviceInfo) {
                Intrinsics.checkNotNullParameter(adm, "adm");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(deviceState, "deviceState");
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
                IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDeviceStateChanged: ");
                sb.append(deviceInfo);
                sb.append(' ');
                sb.append(audioKitImpl.LJI().hashCode());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }

            @Override // com.ss.byteaudiokit.IBAudioKitADMObserver
            public final void onVolumeChanged(ByteAudioKitDevice adm, BAudioKitAudioDeviceType type, int i, boolean z, boolean z2, String msg) {
                Intrinsics.checkNotNullParameter(adm, "adm");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(msg, "msg");
                IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVolumeChanged：");
                sb.append(msg);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        final AudioKitImpl audioKitImpl = (AudioKitImpl) aLambdaS883S0100000_52.l0;
        return new IBAudioKitAudioStreamSink() { // from class: X.1Hn9
            @Override // com.ss.byteaudiokit.IBAudioKitAudioStreamSink
            public final int write(String str, BAudioKitAudioFrame bAudioKitAudioFrame) {
                return 0;
            }

            @Override // com.ss.byteaudiokit.IBAudioKitAudioStreamSink
            public final BAudioKitAudioStreamSinkPositionType getPostionType() {
                return BAudioKitAudioStreamSinkPositionType.INPUT_STREAM_SINK_ENCODING_AFTER;
            }

            @Override // com.ss.byteaudiokit.IBAudioKitAudioStreamSink
            public final BAudioKitAudioMetaData getOutputFormat() {
                return new BAudioKitAudioMetaData();
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
            @Override // com.ss.byteaudiokit.IBAudioKitAudioStreamSink
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int writeEncodedFrame(java.lang.String r5, com.ss.byteaudiokit.type.BAudioKitAudioFrame r6) {
                /*
                    r4 = this;
                    if (r6 == 0) goto L8
                    java.nio.ByteBuffer r0 = r6.data
                L4:
                    r3 = 0
                    if (r0 != 0) goto La
                    return r3
                L8:
                    r0 = 0
                    goto L4
                La:
                    com.ss.android.ugc.aweme.im.audiorecord.AudioKitImpl r1 = r1
                    r0 = 1
                    r1.LIZIZ = r0
                    com.ss.android.ugc.aweme.im.audiorecord.AudioKitImpl r0 = r1
                    byte[] r0 = r0.LIZJ
                    if (r0 == 0) goto L1d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r1 = r0.length
                    int r0 = r6.dataSize
                    if (r1 >= r0) goto L25
                L1d:
                    com.ss.android.ugc.aweme.im.audiorecord.AudioKitImpl r1 = r1
                    int r0 = r6.dataSize
                    byte[] r0 = new byte[r0]
                    r1.LIZJ = r0
                L25:
                    com.ss.android.ugc.aweme.im.audiorecord.AudioKitImpl r2 = r1
                    byte[] r1 = r2.LIZJ
                    if (r1 == 0) goto L37
                    java.nio.ByteBuffer r0 = r6.data
                    r0.get(r1)
                    kotlin.jvm.functions.Function1<? super byte[], kotlin.Unit> r0 = r2.LJIIZILJ
                    if (r0 == 0) goto L37
                    r0.invoke(r1)
                L37:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2372401Hn9.writeEncodedFrame(java.lang.String, com.ss.byteaudiokit.type.BAudioKitAudioFrame):int");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        final AudioKitImpl audioKitImpl = (AudioKitImpl) aLambdaS883S0100000_52.l0;
        return new IBAudioKitAudioRecorderObserver() { // from class: X.1IIm
            @Override // com.ss.byteaudiokit.IBAudioKitAudioRecorderObserver
            public final void onAudioRecordingStateUpdate(BAudioKitRecordingState bAudioKitRecordingState, BAudioKitRecordingErrorCode bAudioKitRecordingErrorCode) {
                Function2<? super Integer, ? super String, Unit> function2;
                IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioRecordingStateUpdate: ");
                sb.append(bAudioKitRecordingState.value());
                sb.append(", ");
                sb.append(bAudioKitRecordingErrorCode.value());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (bAudioKitRecordingErrorCode != BAudioKitRecordingErrorCode.OK && (function2 = audioKitImpl.LJIJ) != null) {
                    function2.invoke(2, String.valueOf(bAudioKitRecordingErrorCode));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new AudioASRHelper(((C2385081IId) aLambdaS883S0100000_52.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((AbsInlineManager) aLambdaS883S0100000_52.l0).LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((VisibleComponent) aLambdaS883S0100000_52.l0).getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new AObjectS187S0100000_52((QLifecycleFragmentPresenter) aLambdaS883S0100000_52.l0, 16);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new AObjectS187S0100000_52((QLifecycleFragmentPresenter) aLambdaS883S0100000_52.l0, 17);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0).b.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0).b.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0).b.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_authenticatiing_identity_popup_show", new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0).b.handleLifecycleEvent(Lifecycle.Event.ON_START);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0).b.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((MultiScreenUIAnimatorPresenter) aLambdaS883S0100000_52.l0).LIZ, R.id.sx__res_0x7f0a7cc2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((MultiScreenUIGesturePresenter) aLambdaS883S0100000_52.l0).LIZ, R.id.sx__res_0x7f0a7cc2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((MultiScreenUIGesturePresenter) aLambdaS883S0100000_52.l0).LIZ.getMobVM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((MultiScreenUILayoutPresenter) aLambdaS883S0100000_52.l0).LIZ, R.id.sx__res_0x7f0a7cc2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((MultiScreenUILayoutPresenter) aLambdaS883S0100000_52.l0).LIZ, R.id.e48);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((MultiScreenUILayoutPresenter) aLambdaS883S0100000_52.l0).LIZ.getMobVM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((MultiScreenUILayoutPresenter) aLambdaS883S0100000_52.l0).LIZ.getMultiScreenListener();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((MultiScreenUIStatePresenter) aLambdaS883S0100000_52.l0).LIZ, R.id.sx__res_0x7f0a7cc2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((MultiScreenUIStatePresenter) aLambdaS883S0100000_52.l0).LIZ.getMobVM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((NewPadMultiScreenDrawerLayout) aLambdaS883S0100000_52.l0, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((NewPadMultiScreenDrawerLayout) aLambdaS883S0100000_52.l0, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PadMultiScreenDrawerLayout) aLambdaS883S0100000_52.l0, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((PadMultiScreenDrawerLayout) aLambdaS883S0100000_52.l0, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new AlbumAutoFilmLoadingUi(((AlbumAutoFileBottomDialog) aLambdaS883S0100000_52.l0).getContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        final AlbumAutoFileBottomDialog albumAutoFileBottomDialog = (AlbumAutoFileBottomDialog) aLambdaS883S0100000_52.l0;
        return new Runnable() { // from class: X.1I6w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLIZ;
                AlbumAutoFileBottomDialog albumAutoFileBottomDialog2 = albumAutoFileBottomDialog;
                int i = albumAutoFileBottomDialog2.currentProgressStatus;
                int iLIZ2 = 0;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            iLIZ = 0;
                        } else {
                            iLIZ2 = albumAutoFileBottomDialog2.getUiConfig().LIZ() + albumAutoFileBottomDialog.getUiConfig().LIZLLL();
                            iLIZ = 99;
                        }
                    } else {
                        iLIZ2 = albumAutoFileBottomDialog2.getUiConfig().LIZ();
                        iLIZ = albumAutoFileBottomDialog.getUiConfig().LIZ() + albumAutoFileBottomDialog.getUiConfig().LIZLLL();
                    }
                } else {
                    iLIZ = albumAutoFileBottomDialog2.getUiConfig().LIZ();
                }
                AlbumAutoFileBottomDialog albumAutoFileBottomDialog3 = albumAutoFileBottomDialog;
                int i2 = albumAutoFileBottomDialog3.currentProgressValue + 1;
                albumAutoFileBottomDialog3.currentProgressValue = i2;
                albumAutoFileBottomDialog3.updateProgressText(RangesKt___RangesKt.coerceAtMost(iLIZ2 + i2, iLIZ));
                albumAutoFileBottomDialog.getMainHandler().postDelayed(albumAutoFileBottomDialog.getRunnable(), albumAutoFileBottomDialog.getUiConfig().LIZIZ());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((AllInOneRecordLayout) aLambdaS883S0100000_52.l0).invalidate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((Activity) aLambdaS883S0100000_52.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((AllInOneRecordLayout) aLambdaS883S0100000_52.l0).invalidate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((Activity) aLambdaS883S0100000_52.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        NLEImagePreviewView nLEImagePreviewView = (NLEImagePreviewView) aLambdaS883S0100000_52.l0;
        nLEImagePreviewView.LJFF(nLEImagePreviewView.f, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Runnable runnable = (Runnable) aLambdaS883S0100000_52.l0;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Jato.tryCpuBoost(((C1GMK) aLambdaS883S0100000_52.l0).LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Jato.tryGpuBoost(((C1GMK) aLambdaS883S0100000_52.l0).LJFF());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Jato.requestBlockGc(((C1GMK) aLambdaS883S0100000_52.l0).LIZLLL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_double_confirm_popup_show", new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_double_confirm_popup_show", new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((IXrtcHostFeedShareComponent) aLambdaS883S0100000_52.l0).LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        DefaultNLEExecutor defaultNLEExecutor = (DefaultNLEExecutor) aLambdaS883S0100000_52.l0;
        defaultNLEExecutor.LIZIZ = true;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(defaultNLEExecutor.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        final C2383601ICl c2383601ICl = (C2383601ICl) aLambdaS883S0100000_52.l0;
        return new View.OnLayoutChangeListener() { // from class: X.1ICo
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                boolean z;
                View viewFindViewByPosition;
                if (i4 - i2 != i8 - i6) {
                    z = true;
                } else {
                    z = false;
                }
                C2383601ICl c2383601ICl2 = c2383601ICl;
                if (c2383601ICl2.LJ && z && !c2383601ICl2.LJIIL) {
                    C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                    c1916670zrq.d("DitoSmoothScrollHelper", "stickContainer height changed");
                    C960500azd c960500azdLIZ = c2383601ICl.LIZ();
                    if (c960500azdLIZ.LIZ) {
                        int i9 = c960500azdLIZ.LIZIZ;
                        C2383601ICl c2383601ICl3 = c2383601ICl;
                        RecyclerView.LayoutManager layoutManager = c2383601ICl3.LIZ.getLayoutManager();
                        if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(c2383601ICl3.LIZIZ)) != null && viewFindViewByPosition.getTop() < i4) {
                            C2383601ICl c2383601ICl4 = c2383601ICl;
                            RecyclerView recyclerView = c2383601ICl4.LIZ;
                            recyclerView.stopScroll();
                            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                            if (layoutManager2 != null) {
                                if (layoutManager2 instanceof LinearLayoutManager) {
                                    ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(c2383601ICl4.LIZIZ, i9);
                                } else if (layoutManager2 instanceof StaggeredGridLayoutManager) {
                                    ((StaggeredGridLayoutManager) layoutManager2).scrollToPositionWithOffset(c2383601ICl4.LIZIZ, i9);
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("layoutManager's type is error, layoutManager = ");
                                    sb.append(layoutManager2);
                                    c1916670zrq.e("DitoSmoothScrollHelper", StringBuilderCache.release(sb));
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("interrupt smooth scroll, need to jump to target position, scrollOffset is ");
                            sb2.append(i9);
                            c1916670zrq.d("DitoSmoothScrollHelper", StringBuilderCache.release(sb2));
                            return;
                        }
                        C2383601ICl c2383601ICl5 = c2383601ICl;
                        RecyclerView recyclerView2 = c2383601ICl5.LIZ;
                        C2383581ICj c2383581ICj = new C2383581ICj(c2383601ICl5, i9, recyclerView2.getContext());
                        c2383581ICj.setTargetPosition(c2383601ICl5.LIZIZ);
                        RecyclerView.LayoutManager layoutManager3 = recyclerView2.getLayoutManager();
                        if (layoutManager3 != null) {
                            layoutManager3.startSmoothScroll(c2383581ICj);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("start a new smooth scroll, scrollOffset is ");
                        sb3.append(i9);
                        c1916670zrq.d("DitoSmoothScrollHelper", StringBuilderCache.release(sb3));
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        VirtualRefreshPageTask virtualRefreshPageTask = (VirtualRefreshPageTask) aLambdaS883S0100000_52.l0;
        if (virtualRefreshPageTask.b.LJI) {
            virtualRefreshPageTask.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((AppBarScrollPresenter) aLambdaS883S0100000_52.l0).LJJIJIIJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((AppBarScrollPresenter) aLambdaS883S0100000_52.l0).LJJIJIIJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((AppBarScrollPresenter) aLambdaS883S0100000_52.l0).getOwner();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((AppBarScrollPresenter) aLambdaS883S0100000_52.l0).LJJIJIIJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask virtualRefreshPageTask = (com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask) aLambdaS883S0100000_52.l0;
        if (virtualRefreshPageTask.b.LJI) {
            virtualRefreshPageTask.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        final C2383611ICm c2383611ICm = (C2383611ICm) aLambdaS883S0100000_52.l0;
        return new View.OnLayoutChangeListener() { // from class: X.1ICn
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                boolean z;
                View viewFindViewByPosition;
                if (i4 - i2 != i8 - i6) {
                    z = true;
                } else {
                    z = false;
                }
                C2383611ICm c2383611ICm2 = c2383611ICm;
                if (c2383611ICm2.LJ && z && !c2383611ICm2.LJIIL) {
                    C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                    c1916390zrO.d("DitoSmoothScrollHelper", "stickContainer height changed");
                    C960510aze c960510azeLIZ = c2383611ICm.LIZ();
                    if (c960510azeLIZ.LIZ) {
                        int i9 = c960510azeLIZ.LIZIZ;
                        C2383611ICm c2383611ICm3 = c2383611ICm;
                        RecyclerView.LayoutManager layoutManager = c2383611ICm3.LIZ.getLayoutManager();
                        if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(c2383611ICm3.LIZIZ)) != null && viewFindViewByPosition.getTop() < i4) {
                            C2383611ICm c2383611ICm4 = c2383611ICm;
                            RecyclerView recyclerView = c2383611ICm4.LIZ;
                            recyclerView.stopScroll();
                            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                            if (layoutManager2 != null) {
                                if (layoutManager2 instanceof LinearLayoutManager) {
                                    ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(c2383611ICm4.LIZIZ, i9);
                                } else if (layoutManager2 instanceof StaggeredGridLayoutManager) {
                                    ((StaggeredGridLayoutManager) layoutManager2).scrollToPositionWithOffset(c2383611ICm4.LIZIZ, i9);
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("layoutManager's type is error, layoutManager = ");
                                    sb.append(layoutManager2);
                                    c1916390zrO.e("DitoSmoothScrollHelper", StringBuilderCache.release(sb));
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("interrupt smooth scroll, need to jump to target position, scrollOffset is ");
                            sb2.append(i9);
                            c1916390zrO.w("DitoSmoothScrollHelper", StringBuilderCache.release(sb2));
                            return;
                        }
                        C2383611ICm c2383611ICm5 = c2383611ICm;
                        RecyclerView recyclerView2 = c2383611ICm5.LIZ;
                        C2383591ICk c2383591ICk = new C2383591ICk(c2383611ICm5, i9, recyclerView2.getContext());
                        c2383591ICk.setTargetPosition(c2383611ICm5.LIZIZ);
                        RecyclerView.LayoutManager layoutManager3 = recyclerView2.getLayoutManager();
                        if (layoutManager3 != null) {
                            layoutManager3.startSmoothScroll(c2383591ICk);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("start a new smooth scroll, scrollOffset is ");
                        sb3.append(i9);
                        c1916390zrO.d("DitoSmoothScrollHelper", StringBuilderCache.release(sb3));
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJ("call_interception_popup_show", new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        CJSecurityLock.b.startSecurityLockActivity((Context) aLambdaS883S0100000_52.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Boolean.valueOf(aLambdaS883S0100000_52.invoke$0());
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Runnable runnable = (Runnable) aLambdaS883S0100000_52.l0;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITU) aLambdaS883S0100000_52.l0).LIZLLL.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITU) aLambdaS883S0100000_52.l0).LIZLLL.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITV) aLambdaS883S0100000_52.l0).LJI.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITV) aLambdaS883S0100000_52.l0).LIZJ.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITV) aLambdaS883S0100000_52.l0).LIZJ.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITV) aLambdaS883S0100000_52.l0).LIZJ.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITV) aLambdaS883S0100000_52.l0).LIZJ.LIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITV) aLambdaS883S0100000_52.l0).LIZJ.LJ.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Boolean.valueOf(((C1ITV) aLambdaS883S0100000_52.l0).LIZJ.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_authenticatiing_identity_popup_show", new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITS) aLambdaS883S0100000_52.l0).LJIIIIZZ.LJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITS) aLambdaS883S0100000_52.l0).LJFF.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITS) aLambdaS883S0100000_52.l0).LJFF.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITT) aLambdaS883S0100000_52.l0).LIZLLL.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return ((C1ITT) aLambdaS883S0100000_52.l0).LIZLLL.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Integer.valueOf(StatusBarUtils.getStatusBarHeight(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        C268930AZc.LIZJ("AudienceLynxExplainCardContextService", "on explain card destroy");
        ((AudienceLynxExplainCardContextService) aLambdaS883S0100000_52.l0).a = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        SafeNotifyContext safeNotifyContext = (SafeNotifyContext) aLambdaS883S0100000_52.l0;
        XrRtcMonitorHelper.LJJIL("show", safeNotifyContext.LIZJ, safeNotifyContext.LIZLLL, safeNotifyContext.LJ, safeNotifyContext.LJI, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Integer.valueOf((int) UIUtils.dip2Px(((UIParam) aLambdaS883S0100000_52.l0).LIZ, 58.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return (Integer) ((Pair) ((UIParam) aLambdaS883S0100000_52.l0).LJIIL.getValue()).getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return (Integer) ((Pair) ((UIParam) aLambdaS883S0100000_52.l0).LJIIL.getValue()).getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Integer.valueOf((int) UIUtils.dip2Px(((C2381951I6c) aLambdaS883S0100000_52.l0).LIZ, 58.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return (Integer) ((Pair) ((C2381951I6c) aLambdaS883S0100000_52.l0).LJIIL.getValue()).getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return (Integer) ((Pair) ((C2381951I6c) aLambdaS883S0100000_52.l0).LJIIL.getValue()).getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ConstraintLayout constraintLayout = ((NearbyUgcDetailBottomPresenter) aLambdaS883S0100000_52.l0).f;
        if (constraintLayout != null) {
            C03ZF.LIZ(constraintLayout, false, 350L, false, null, null, 28);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_double_confirm_popup_button_click", TuplesKt.to("enter_method", "click_cancel_close"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ContainerCornerComponent containerCornerComponent = (ContainerCornerComponent) aLambdaS883S0100000_52.l0;
        C1IJD c1ijd = containerCornerComponent.p;
        if (c1ijd != null) {
            containerCornerComponent.p = null;
            containerCornerComponent.LJLLJ();
            c1ijd.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        final ALambdaS883S0100000_52 aLambdaS883S0100000_522 = new ALambdaS883S0100000_52((ContainerCornerComponent) aLambdaS883S0100000_52.l0, 139);
        return new FeedPlayContextObserver() { // from class: X.0mMd
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.A0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                aLambdaS883S0100000_522.invoke();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                aLambdaS883S0100000_522.invoke();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        StrangerBaseBarViewStub strangerBaseBarViewStub = (StrangerBaseBarViewStub) aLambdaS883S0100000_52.l0;
        if (strangerBaseBarViewStub.a != null) {
            final InterfaceC205063155u interfaceC205063155u = strangerBaseBarViewStub.a;
            return new AbstractC2386941IPh(interfaceC205063155u) { // from class: X.1IPj
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1.0f, interfaceC205063155u);
                    Intrinsics.checkNotNullParameter(interfaceC205063155u, "manager");
                }
            };
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJ("call_interception_popup_button_click", TuplesKt.to("enter_method", "click_known_btn"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Keva keva = ScreenInBurnManager.LIZ;
        C1252480iaZ c1252480iaZ = C1252480iaZ.a;
        C1ITI c1iti = (C1ITI) aLambdaS883S0100000_52.l0;
        c1252480iaZ.getClass();
        C1252480iaZ.LIZ(c1iti);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Keva keva = ScreenInBurnManager.LIZ;
        C1252480iaZ c1252480iaZ = C1252480iaZ.a;
        C1ITI c1iti = (C1ITI) aLambdaS883S0100000_52.l0;
        c1252480iaZ.getClass();
        C1252480iaZ.LIZ(c1iti);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        MLVideoChannelLifecycleOwner mLVideoChannelLifecycleOwner = (MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0;
        mLVideoChannelLifecycleOwner.c = false;
        mLVideoChannelLifecycleOwner.b.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        MLVideoChannelLifecycleOwner mLVideoChannelLifecycleOwner = (MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0;
        mLVideoChannelLifecycleOwner.c = false;
        mLVideoChannelLifecycleOwner.b.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        MLVideoChannelLifecycleOwner mLVideoChannelLifecycleOwner = (MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0;
        if (mLVideoChannelLifecycleOwner.c) {
            mLVideoChannelLifecycleOwner.b.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewPadMultiScreenDrawerLayout) aLambdaS883S0100000_52.l0).getDrawerView(), R.id.sya);
        UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -3, C853520XTn.LIZJ());
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PadMultiScreenDrawerLayout) aLambdaS883S0100000_52.l0).getDrawerView(), R.id.sya);
        UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -3, C853520XTn.LIZJ());
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        PlayerHandlerThreadWrapper playerHandlerThreadWrapper = (PlayerHandlerThreadWrapper) aLambdaS883S0100000_52.l0;
        playerHandlerThreadWrapper.b++;
        playerHandlerThreadWrapper.d = playerHandlerThreadWrapper.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        AlbumAutoFilmLoadingUi loadingUI = ((AlbumAutoFileBottomDialog) aLambdaS883S0100000_52.l0).getLoadingUI();
        View view = loadingUI.LJIIIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = loadingUI.LIZLLL;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        RealMonitor realMonitor = (RealMonitor) aLambdaS883S0100000_52.l0;
        return new RealMonitor.SuccessProbeMob(realMonitor.LIZJ, new ALambdaS1034S0100000_52(realMonitor, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        SafeNotifyContext safeNotifyContext = (SafeNotifyContext) aLambdaS883S0100000_52.l0;
        XrRtcMonitorHelper.LJJIL("show", safeNotifyContext.LIZJ, safeNotifyContext.LIZLLL, safeNotifyContext.LJ, safeNotifyContext.LJI, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        SafeNotifyContext safeNotifyContext = (SafeNotifyContext) aLambdaS883S0100000_52.l0;
        XrRtcMonitorHelper.LJJIL("click_hang_up", safeNotifyContext.LIZJ, safeNotifyContext.LIZLLL, safeNotifyContext.LJ, safeNotifyContext.LJI, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        EzPermissionGlobalConfig ezPermissionGlobalConfig = (EzPermissionGlobalConfig) aLambdaS883S0100000_52.l0;
        EzPermissionGlobalConfigProviderServiceImpl.LJIIIIZZ().LIZ();
        ezPermissionGlobalConfig.LJFF = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        EzPermissionGlobalConfig ezPermissionGlobalConfig = (EzPermissionGlobalConfig) aLambdaS883S0100000_52.l0;
        EzPermissionGlobalConfigProviderServiceImpl.LJIIIIZZ().LIZIZ();
        ezPermissionGlobalConfig.LJII = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        EzPermissionGlobalConfig ezPermissionGlobalConfig = (EzPermissionGlobalConfig) aLambdaS883S0100000_52.l0;
        EzPermissionGlobalConfigProviderServiceImpl.LJIIIIZZ().LJI();
        ezPermissionGlobalConfig.LIZLLL = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        EzPermissionGlobalConfig ezPermissionGlobalConfig = (EzPermissionGlobalConfig) aLambdaS883S0100000_52.l0;
        EzPermissionGlobalConfigProviderServiceImpl.LJIIIIZZ().LJII();
        ezPermissionGlobalConfig.LIZIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((EzPermissionGlobalConfig) aLambdaS883S0100000_52.l0).LJIIIZ = EzPermissionGlobalConfigProviderServiceImpl.LJIIIIZZ().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((EzPermissionGlobalConfig) aLambdaS883S0100000_52.l0).LJIIJJI = EzPermissionGlobalConfigProviderServiceImpl.LJIIIIZZ().LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((EzPermissionGlobalConfig) aLambdaS883S0100000_52.l0).LJIILIIL = EzPermissionGlobalConfigProviderServiceImpl.LJIIIIZZ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        VirtualRefreshPageTask virtualRefreshPageTask = (VirtualRefreshPageTask) aLambdaS883S0100000_52.l0;
        if (virtualRefreshPageTask.a.N != null) {
            return new C2383541ICf(virtualRefreshPageTask);
        }
        return new C2383531ICe(virtualRefreshPageTask);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_double_confirm_popup_button_click", TuplesKt.to("enter_method", "click_cancel_close"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask virtualRefreshPageTask = (com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask) aLambdaS883S0100000_52.l0;
        if (virtualRefreshPageTask.a.M != null) {
            return new C2383551ICg(virtualRefreshPageTask);
        }
        return new C2383561ICh(virtualRefreshPageTask);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Map<String, Object> mapLIZJ = C2377501HvN.LIZJ((C2377581HvV) aLambdaS883S0100000_52.l0);
        C2305731F6y c2305731F6y = C2377671Hve.LIZ;
        ((C2377581HvV) aLambdaS883S0100000_52.l0).getClass();
        SLEventType sLEventType = SLEventType.END_TO_END;
        c2305731F6y.getClass();
        C2305731F6y.LIZ(sLEventType, mapLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Map<String, Object> mapLJI = C2377501HvN.LJI((C2377491HvM) aLambdaS883S0100000_52.l0);
        C2305731F6y c2305731F6y = C2377671Hve.LIZ;
        ((C2377491HvM) aLambdaS883S0100000_52.l0).getClass();
        SLEventType sLEventType = SLEventType.JSB_PERF;
        c2305731F6y.getClass();
        C2305731F6y.LIZ(sLEventType, mapLJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Map<String, Object> mapLJ = C2377501HvN.LJ((C2377601HvX) aLambdaS883S0100000_52.l0);
        C2305731F6y c2305731F6y = C2377671Hve.LIZ;
        ((C2377601HvX) aLambdaS883S0100000_52.l0).getClass();
        SLEventType sLEventType = SLEventType.JS_EXCEPTION;
        c2305731F6y.getClass();
        C2305731F6y.LIZ(sLEventType, mapLJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Map<String, Object> mapLJIIIIZZ = C2377501HvN.LJIIIIZZ((C2377611HvY) aLambdaS883S0100000_52.l0);
        C2305731F6y c2305731F6y = C2377671Hve.LIZ;
        ((C2377611HvY) aLambdaS883S0100000_52.l0).getClass();
        SLEventType sLEventType = SLEventType.PV;
        c2305731F6y.getClass();
        C2305731F6y.LIZ(sLEventType, mapLJIIIIZZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Map<String, Object> mapLJII = C2377501HvN.LJII((C2377621HvZ) aLambdaS883S0100000_52.l0);
        C2305731F6y c2305731F6y = C2377671Hve.LIZ;
        ((C2377621HvZ) aLambdaS883S0100000_52.l0).getClass();
        SLEventType sLEventType = SLEventType.PERFORMANCE;
        c2305731F6y.getClass();
        C2305731F6y.LIZ(sLEventType, mapLJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Map<String, Object> mapLJIIIIZZ = C2377501HvN.LJIIIIZZ((C2377611HvY) aLambdaS883S0100000_52.l0);
        C2305731F6y c2305731F6y = C2377671Hve.LIZ;
        ((C2377611HvY) aLambdaS883S0100000_52.l0).getClass();
        SLEventType sLEventType = SLEventType.PV;
        c2305731F6y.getClass();
        C2305731F6y.LIZ(sLEventType, mapLJIIIIZZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJ("call_interception_popup_button_click", TuplesKt.to("enter_method", "click_known_btn"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Size size = ((C1ITV) aLambdaS883S0100000_52.l0).LIZIZ.LIZIZ;
        return Integer.valueOf(Math.min(size.getWidth(), size.getHeight()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Integer.valueOf((int) UIUtils.dip2Px(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZ, 58.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return (Integer) ((Pair) ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJIIJJI.getValue()).getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return (Integer) ((Pair) ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJIIJJI.getValue()).getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return Integer.valueOf((int) UIUtils.dip2Px(((C2381941I6b) aLambdaS883S0100000_52.l0).LIZ, 58.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return (Integer) ((Pair) ((C2381941I6b) aLambdaS883S0100000_52.l0).LJIIL.getValue()).getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return (Integer) ((Pair) ((C2381941I6b) aLambdaS883S0100000_52.l0).LJIIL.getValue()).getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int screenHeight = UIUtils.getScreenHeight(((C2381941I6b) aLambdaS883S0100000_52.l0).LIZ);
        if (((C2381941I6b) aLambdaS883S0100000_52.l0).LIZLLL() > 0) {
            screenHeight += ((C2381941I6b) aLambdaS883S0100000_52.l0).LIZLLL();
        }
        C2381941I6b c2381941I6b = (C2381941I6b) aLambdaS883S0100000_52.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screenHeight 屏幕高度 = ");
        sb.append(screenHeight);
        c2381941I6b.LJ(StringBuilderCache.release(sb));
        return Integer.valueOf(screenHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((C2381941I6b) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id._2au_res_0x7f0ab82b)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((C2381941I6b) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id._00y_res_0x7f0aafb6)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((UIParam) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id.bottom_space)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Function0<Unit> function0 = ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJIIJ;
        if (function0 != null) {
            function0.invoke();
        }
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        SafeNotifyContext safeNotifyContext = (SafeNotifyContext) aLambdaS883S0100000_52.l0;
        XrRtcMonitorHelper.LJJIL("click_continue_call", safeNotifyContext.LIZJ, safeNotifyContext.LIZLLL, safeNotifyContext.LJ, safeNotifyContext.LJI, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int screenHeight = UIUtils.getScreenHeight(((UIParam) aLambdaS883S0100000_52.l0).LIZ);
        if (((UIParam) aLambdaS883S0100000_52.l0).LIZLLL() > 0) {
            screenHeight += ((UIParam) aLambdaS883S0100000_52.l0).LIZLLL();
        }
        UIParam uIParam = (UIParam) aLambdaS883S0100000_52.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screenHeight 屏幕高度 = ");
        sb.append(screenHeight);
        uIParam.LJ(StringBuilderCache.release(sb));
        return Integer.valueOf(screenHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((UIParam) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id._2au_res_0x7f0ab82b)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((UIParam) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id._00y_res_0x7f0aafb6)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((C2381951I6c) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id.bottom_space)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Function0<Unit> function0 = ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJIIJJI;
        if (function0 != null) {
            function0.invoke();
        }
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        SafeNotifyContext safeNotifyContext = (SafeNotifyContext) aLambdaS883S0100000_52.l0;
        XrRtcMonitorHelper.LJJIL("click_hang_up", safeNotifyContext.LIZJ, safeNotifyContext.LIZLLL, safeNotifyContext.LJ, safeNotifyContext.LJI, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int screenHeight = UIUtils.getScreenHeight(((C2381951I6c) aLambdaS883S0100000_52.l0).LIZ);
        if (((C2381951I6c) aLambdaS883S0100000_52.l0).LJII() > 0) {
            screenHeight += ((C2381951I6c) aLambdaS883S0100000_52.l0).LJII();
        }
        C2381951I6c c2381951I6c = (C2381951I6c) aLambdaS883S0100000_52.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screenHeight 屏幕高度 = ");
        sb.append(screenHeight);
        c2381951I6c.LJIIIZ(StringBuilderCache.release(sb));
        return Integer.valueOf(screenHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((C2381951I6c) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id._2au_res_0x7f0ab82b)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((C2381951I6c) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id._00y_res_0x7f0aafb6)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int i = ((InterpolatorC2386421INh) aLambdaS883S0100000_52.l0).LIZIZ;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                InterpolatorC2386421INh interpolatorC2386421INh = (InterpolatorC2386421INh) aLambdaS883S0100000_52.l0;
                interpolatorC2386421INh.LIZJ[i2] = interpolatorC2386421INh.LIZ.getInterpolation(i2 / interpolatorC2386421INh.LIZIZ);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        NLEImageRender nLEImageRender;
        long jNLEImageRender_create = NLEImageSwigJNI.NLEImageRender_create(1920, 1920, 1);
        if (jNLEImageRender_create == 0) {
            nLEImageRender = null;
        } else {
            nLEImageRender = new NLEImageRender(jNLEImageRender_create);
        }
        ResourceHandler resourceHandler = ((NLEImageRenderHolder) aLambdaS883S0100000_52.l0).LIZ;
        NLEImageSwigJNI.NLEImageRender_setResourceHandler(nLEImageRender.LIZ, nLEImageRender, ResourceHandler.getCPtr(resourceHandler), resourceHandler);
        return nLEImageRender;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        C2382191I7a.LIZ(0.0f, ((C2382191I7a) aLambdaS883S0100000_52.l0).LIZ);
        C2382191I7a.LIZJ(0.0f, ((C2382191I7a) aLambdaS883S0100000_52.l0).LIZ);
        View view = ((C2382191I7a) aLambdaS883S0100000_52.l0).LIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        C2382191I7a.LIZ(1.0f, ((C2382191I7a) aLambdaS883S0100000_52.l0).LIZ);
        C2382191I7a.LIZJ(r2.LJ + 0.0f, ((C2382191I7a) aLambdaS883S0100000_52.l0).LIZ);
        final C2382191I7a c2382191I7a = (C2382191I7a) aLambdaS883S0100000_52.l0;
        Runnable runnable = new Runnable() { // from class: X.1I7c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C2382191I7a c2382191I7a2 = c2382191I7a;
                Animator animator = c2382191I7a2.LIZJ;
                if (animator != null) {
                    animator.start();
                    return;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                final ALambdaS883S0100000_52 aLambdaS883S0100000_522 = new ALambdaS883S0100000_52(c2382191I7a2, 141);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1I7d
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        aLambdaS883S0100000_522.invoke();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        aLambdaS883S0100000_522.invoke();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C2382191I7a.LIZ(1.0f, c2382191I7a2.LIZ);
                        C2382191I7a.LIZJ(r2.LJ + 0.0f, c2382191I7a2.LIZ);
                    }
                });
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS237S0200000_52(valueAnimatorOfFloat, c2382191I7a2, 0));
                valueAnimatorOfFloat.setDuration(c2382191I7a2.LJFF);
                c2382191I7a2.LIZJ = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            }
        };
        c2382191I7a.LIZLLL = runnable;
        View view = c2382191I7a.LIZ;
        if (view != null) {
            return Boolean.valueOf(TimonTransmit.android_view_View_postDelayed(view, runnable, c2382191I7a.LJI));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        MLVideoChannelLifecycleOwner mLVideoChannelLifecycleOwner = (MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0;
        mLVideoChannelLifecycleOwner.c = true;
        if (mLVideoChannelLifecycleOwner.a.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            ((MLVideoChannelLifecycleOwner) aLambdaS883S0100000_52.l0).b.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJI();
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_identity_verification_guidance_popup_button_click", TuplesKt.to("enter_method", "click_verify_btn"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LIZLLL();
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_identity_verification_guidance_popup_button_click", TuplesKt.to("enter_method", "click_known_btn"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        C769620U0v c769620U0v = ((PreviewNleImageRender) aLambdaS883S0100000_52.l0).a;
        long jNLEImageRender_create = NLEImageSwigJNI.NLEImageRender_create(c769620U0v.LIZIZ, c769620U0v.LIZJ, 1);
        NLEImageRender nLEImageRender = null;
        if (jNLEImageRender_create != 0) {
            nLEImageRender = new NLEImageRender(jNLEImageRender_create);
            PreviewNleResourceManager previewNleResourceManager = ((PreviewNleImageRender) aLambdaS883S0100000_52.l0).a.LIZ;
            if (previewNleResourceManager != null) {
                NLEImageSwigJNI.NLEImageRender_setResourceHandler(nLEImageRender.LIZ, nLEImageRender, ResourceHandler.getCPtr(previewNleResourceManager), previewNleResourceManager);
            }
        }
        return nLEImageRender;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS883S0100000_52 aLambdaS883S0100000_52) throws UnsupportedBranchException {
        PublishData publishData = ((ImagesPublishRootScene) aLambdaS883S0100000_52.l0).c.a;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                return C1886800z5f.LIZIZ(((CreationDataPublishData) publishData).getCreationData());
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS883S0100000_52 aLambdaS883S0100000_52) throws UnsupportedBranchException {
        PublishData publishData = ((SingleVideoPublishRootScene) aLambdaS883S0100000_52.l0).c.a;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                return C1886800z5f.LIZIZ(((CreationDataPublishData) publishData).getCreationData());
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS883S0100000_52 aLambdaS883S0100000_52) throws UnsupportedBranchException {
        PublishData publishData = ((SlidesPublishRootScene) aLambdaS883S0100000_52.l0).c.a;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                return C1886800z5f.LIZIZ(((CreationDataPublishData) publishData).getCreationData());
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Function0<Unit> function0 = ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJIIIZ;
        if (function0 != null) {
            function0.invoke();
        }
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        SafeNotifyContext safeNotifyContext = (SafeNotifyContext) aLambdaS883S0100000_52.l0;
        XrRtcMonitorHelper.LJJIL("click_continue_call", safeNotifyContext.LIZJ, safeNotifyContext.LIZLLL, safeNotifyContext.LJ, safeNotifyContext.LJI, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Function0<Unit> function0 = ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJIIIZ;
        if (function0 != null) {
            function0.invoke();
        }
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_double_confirm_popup_button_click", TuplesKt.to("enter_method", "click_continue_btn"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        NextLiveData nextLiveData = new NextLiveData();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get((View) aLambdaS883S0100000_52.l0);
        if (lifecycleOwner != null) {
            nextLiveData.observe(lifecycleOwner, DuxWindowSizeController.a);
        } else {
            nextLiveData.observeForever(DuxWindowSizeController.a);
        }
        C1I10.LJIILLIIL(nextLiveData, (View) aLambdaS883S0100000_52.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        Function0<Unit> function0 = ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJIIJ;
        if (function0 != null) {
            function0.invoke();
        }
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_double_confirm_popup_button_click", TuplesKt.to("enter_method", "click_continue_btn"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJI();
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_identity_verification_guidance_popup_button_click", TuplesKt.to("enter_method", "click_verify_btn"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id.bottom_space)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LIZLLL();
        ((SafeNotifyContext) aLambdaS883S0100000_52.l0).LJFF("call_identity_verification_guidance_popup_button_click", TuplesKt.to("enter_method", "click_known_btn"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int screenHeight = UIUtils.getScreenHeight(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZ);
        if (((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJI() > 0) {
            screenHeight += ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJI();
        }
        com.ss.android.ugc.aweme.bigcard.UIParam uIParam = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screenHeight: result=");
        sb.append(screenHeight);
        uIParam.LJIIIIZZ(StringBuilderCache.release(sb));
        return Integer.valueOf(screenHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id._2au_res_0x7f0ab82b)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id._00y_res_0x7f0aafb6)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int measuredHeight;
        Activity activity;
        View viewFindViewById;
        Context context = ((C2381941I6b) aLambdaS883S0100000_52.l0).LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id.bottom_space)) != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        return Integer.valueOf(measuredHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int pagerViewMeasureHeight = ((C2381941I6b) aLambdaS883S0100000_52.l0).LIZIZ.getPagerViewMeasureHeight();
        C2381941I6b c2381941I6b = (C2381941I6b) aLambdaS883S0100000_52.l0;
        if (pagerViewMeasureHeight == 0) {
            pagerViewMeasureHeight = ((Number) c2381941I6b.LJIIIZ.getValue()).intValue();
            if (c2381941I6b.LIZLLL() > 0) {
                pagerViewMeasureHeight -= c2381941I6b.LIZLLL();
            }
            if (((Number) c2381941I6b.LJIILL.getValue()).intValue() > 0) {
                pagerViewMeasureHeight -= ((Number) c2381941I6b.LJIILL.getValue()).intValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pagerViewMeasureHeight 测量高度兜底 = ");
            sb.append(pagerViewMeasureHeight);
            c2381941I6b.LJ(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pagerViewMeasureHeight 测量高度 = ");
            sb2.append(pagerViewMeasureHeight);
            c2381941I6b.LJ(StringBuilderCache.release(sb2));
        }
        return Integer.valueOf(pagerViewMeasureHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int pagerViewMeasureHeight = ((UIParam) aLambdaS883S0100000_52.l0).LIZIZ.getPagerViewMeasureHeight();
        UIParam uIParam = (UIParam) aLambdaS883S0100000_52.l0;
        if (pagerViewMeasureHeight == 0) {
            pagerViewMeasureHeight = ((Number) uIParam.LJIIIZ.getValue()).intValue();
            if (uIParam.LIZLLL() > 0) {
                pagerViewMeasureHeight -= uIParam.LIZLLL();
            }
            if (((Number) uIParam.LJIILL.getValue()).intValue() > 0) {
                pagerViewMeasureHeight -= ((Number) uIParam.LJIILL.getValue()).intValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pagerViewMeasureHeight 测量高度兜底 = ");
            sb.append(pagerViewMeasureHeight);
            uIParam.LJ(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pagerViewMeasureHeight 测量高度 = ");
            sb2.append(pagerViewMeasureHeight);
            uIParam.LJ(StringBuilderCache.release(sb2));
        }
        return Integer.valueOf(pagerViewMeasureHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int pagerViewMeasureHeight = ((C2381951I6c) aLambdaS883S0100000_52.l0).LIZIZ.getPagerViewMeasureHeight();
        C2381951I6c c2381951I6c = (C2381951I6c) aLambdaS883S0100000_52.l0;
        if (pagerViewMeasureHeight == 0) {
            pagerViewMeasureHeight = ((Number) c2381951I6c.LJIIIZ.getValue()).intValue();
            if (c2381951I6c.LJII() > 0) {
                pagerViewMeasureHeight -= c2381951I6c.LJII();
            }
            if (c2381951I6c.LIZIZ() > 0) {
                pagerViewMeasureHeight -= c2381951I6c.LIZIZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pagerViewMeasureHeight 测量高度兜底 = ");
            sb.append(pagerViewMeasureHeight);
            c2381951I6c.LJIIIZ(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pagerViewMeasureHeight 测量高度 = ");
            sb2.append(pagerViewMeasureHeight);
            c2381951I6c.LJIIIZ(StringBuilderCache.release(sb2));
        }
        return Integer.valueOf(pagerViewMeasureHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        C1CS2 c1cs2;
        Context context = ((ContainerCornerComponent) aLambdaS883S0100000_52.l0).getContext();
        if (context == null) {
            return null;
        }
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        ContainerCornerComponent containerCornerComponent = (ContainerCornerComponent) aLambdaS883S0100000_52.l0;
        duxImageView.setImageResource(R.drawable.__res_0x7f084212);
        if (containerCornerComponent.f9786m.getValue() != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(containerCornerComponent.LJLL(), containerCornerComponent.LJLL());
            layoutParams.addRule(2, R.id.bottom_space);
            c1cs2 = layoutParams;
        } else {
            C1CS2 c1cs22 = new C1CS2(containerCornerComponent.LJLL(), containerCornerComponent.LJLL());
            c1cs22.LIZ(2, R.id.bottom_space);
            c1cs2 = c1cs22;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, c1cs2);
        return duxImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        C1CS2 c1cs2;
        Context context = ((ContainerCornerComponent) aLambdaS883S0100000_52.l0).getContext();
        if (context == null) {
            return null;
        }
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        ContainerCornerComponent containerCornerComponent = (ContainerCornerComponent) aLambdaS883S0100000_52.l0;
        duxImageView.setImageResource(R.drawable.__res_0x7f084213);
        if (containerCornerComponent.f9786m.getValue() != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(containerCornerComponent.LJLL(), containerCornerComponent.LJLL());
            layoutParams.addRule(2, R.id.bottom_space);
            layoutParams.addRule(21);
            c1cs2 = layoutParams;
        } else {
            C1CS2 c1cs22 = new C1CS2(containerCornerComponent.LJLL(), containerCornerComponent.LJLL());
            c1cs22.LIZ(2, R.id.bottom_space);
            c1cs22.LIZ(21, -1);
            c1cs2 = c1cs22;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, c1cs2);
        return duxImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        C1CS2 c1cs2;
        Context context = ((ContainerCornerComponent) aLambdaS883S0100000_52.l0).getContext();
        if (context == null) {
            return null;
        }
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        ContainerCornerComponent containerCornerComponent = (ContainerCornerComponent) aLambdaS883S0100000_52.l0;
        duxImageView.setImageResource(R.drawable.__res_0x7f084210);
        if (containerCornerComponent.f9786m.getValue() != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(containerCornerComponent.LJLL(), containerCornerComponent.LJLL());
            layoutParams.addRule(3, R.id._00y_res_0x7f0aafb6);
            c1cs2 = layoutParams;
        } else {
            C1CS2 c1cs22 = new C1CS2(containerCornerComponent.LJLL(), containerCornerComponent.LJLL());
            c1cs22.LIZ(3, R.id._00y_res_0x7f0aafb6);
            c1cs2 = c1cs22;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, c1cs2);
        return duxImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        C1CS2 c1cs2;
        Context context = ((ContainerCornerComponent) aLambdaS883S0100000_52.l0).getContext();
        if (context == null) {
            return null;
        }
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        ContainerCornerComponent containerCornerComponent = (ContainerCornerComponent) aLambdaS883S0100000_52.l0;
        duxImageView.setImageResource(R.drawable.__res_0x7f084211);
        if (containerCornerComponent.f9786m.getValue() != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(containerCornerComponent.LJLL(), containerCornerComponent.LJLL());
            layoutParams.addRule(3, R.id._00y_res_0x7f0aafb6);
            layoutParams.addRule(21);
            c1cs2 = layoutParams;
        } else {
            C1CS2 c1cs22 = new C1CS2(containerCornerComponent.LJLL(), containerCornerComponent.LJLL());
            c1cs22.LIZ(3, R.id._00y_res_0x7f0aafb6);
            c1cs22.LIZ(21, -1);
            c1cs2 = c1cs22;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, c1cs2);
        return duxImageView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        if (((VirtualRefreshPageTask) aLambdaS883S0100000_52.l0).h.get()) {
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh page has already done ,");
            sb.append((VirtualRefreshPageTask) aLambdaS883S0100000_52.l0);
            c1916670zrq.w("VirtualRefreshPage", StringBuilderCache.release(sb));
        } else {
            VirtualRefreshPageTask virtualRefreshPageTask = (VirtualRefreshPageTask) aLambdaS883S0100000_52.l0;
            if (virtualRefreshPageTask.b.LIZLLL) {
                DitoFragment ditoFragment = virtualRefreshPageTask.j;
                if (ditoFragment != null) {
                    virtualRefreshPageTask.LIZJ(ditoFragment, 1);
                } else {
                    VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask, "target page not create yet", null, 1, 2);
                }
            } else {
                VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask, "timeout called", null, 1, 2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new C770520U4h(new ALambdaS946S0100000_9((C1ITU) aLambdaS883S0100000_52.l0, 5), new C770530U4i(new ALambdaS883S0100000_52((C1ITU) aLambdaS883S0100000_52.l0, 54), new ALambdaS883S0100000_52((C1ITU) aLambdaS883S0100000_52.l0, 55), new ALambdaS883S0100000_52((C1ITU) aLambdaS883S0100000_52.l0, 56)), new C406260Fpd(new ALambdaS936S0100000_52((C1ITU) aLambdaS883S0100000_52.l0, 100)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new C1877090yq0(new C1877110yq2(new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 58), new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 59), new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 60), new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 61)), new C1877160yq7(new ALambdaS936S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 102), new ALambdaS936S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 103)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new C1903240zWB(new C1903250zWC(new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 63), new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 64), new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 65), new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 66), new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 67), new ALambdaS883S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 68)), new C1903280zWF(new ALambdaS936S0100000_52((C1ITV) aLambdaS883S0100000_52.l0, 104)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        final C770550U4k c770550U4k = new C770550U4k(new ALambdaS883S0100000_52((C1ITS) aLambdaS883S0100000_52.l0, 70), new ALambdaS883S0100000_52((C1ITS) aLambdaS883S0100000_52.l0, 71), new ALambdaS840S0100000_9((C1ITS) aLambdaS883S0100000_52.l0, 34), new ALambdaS883S0100000_52((C1ITS) aLambdaS883S0100000_52.l0, 72));
        final C409100FuD c409100FuD = new C409100FuD(new ALambdaS1034S0100000_52((C1ITS) aLambdaS883S0100000_52.l0, 1));
        return new AbstractC753930Tb2(c770550U4k, c409100FuD) { // from class: X.0U4j
            public final C770550U4k a;
            public final C409100FuD b;
            public final String c;

            {
                Intrinsics.checkNotNullParameter(c770550U4k, "input");
                Intrinsics.checkNotNullParameter(c409100FuD, "output");
                this.a = c770550U4k;
                this.b = c409100FuD;
                this.c = "InpaintingLocalCompileTask";
            }

            @Override // X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                boolean z;
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                String strInvoke = this.a.LIZ.invoke();
                String strInvoke2 = this.a.LIZIZ.invoke();
                if (strInvoke.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && FileUtils.LIZJ(strInvoke) && strInvoke2.length() != 0 && FileUtils.LIZJ(strInvoke2)) {
                    String strInvoke3 = this.a.LIZJ.invoke();
                    if (strInvoke3.length() == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.c);
                        sb.append(" Failed, Invalid Param: targetDir: ");
                        sb.append(strInvoke3);
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10012, new Throwable(StringBuilderCache.release(sb)));
                        return;
                    }
                    Size sizeInvoke = this.a.LIZLLL.invoke();
                    if (sizeInvoke.getWidth() > 0 && sizeInvoke.getHeight() > 0) {
                        try {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(sizeInvoke.getWidth(), sizeInvoke.getHeight(), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            Bitmap bitmapLIZJ = C527310KfO.LIZJ(sizeInvoke.getWidth(), sizeInvoke.getHeight(), strInvoke);
                            if (bitmapLIZJ == null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(this.c);
                                sb2.append(" Failed, Base Bitmap Invalid: null");
                                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10012, new Throwable(StringBuilderCache.release(sb2)));
                                return;
                            }
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strInvoke2);
                            Paint paint = new Paint(1);
                            paint.setFilterBitmap(true);
                            canvas.drawBitmap(bitmapLIZJ, 0.0f, 0.0f, paint);
                            canvas.save();
                            Matrix matrix = new Matrix();
                            matrix.postScale(bitmapLIZJ.getWidth() / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapLIZJ.getHeight() / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight());
                            canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, matrix, paint);
                            canvas.restore();
                            File fileLIZ = C382430EsI.LIZ(strInvoke3);
                            C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, fileLIZ);
                            Function3<String, Size, Bitmap, Unit> function3 = this.b.LIZ;
                            String absolutePath = fileLIZ.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            function3.invoke(absolutePath, sizeInvoke, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.nod.inp17", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(this.c);
                            sb3.append(" Failed, exception: ");
                            sb3.append(e.getMessage());
                            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10012, new Throwable(StringBuilderCache.release(sb3)));
                            return;
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(this.c);
                    sb4.append(" Failed, Invalid Param: outputSize: ");
                    sb4.append(sizeInvoke);
                    ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10012, new Throwable(StringBuilderCache.release(sb4)));
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.c);
                sb5.append(" Failed, Invalid Param: basePath: ");
                sb5.append(strInvoke);
                sb5.append(", blendPath: ");
                sb5.append(strInvoke2);
                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10012, new Throwable(StringBuilderCache.release(sb5)));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new C770520U4h(new ALambdaS974S0100000_37((C1ITS) aLambdaS883S0100000_52.l0, 27), new C770530U4i(new ALambdaS883S0100000_52((C1ITS) aLambdaS883S0100000_52.l0, 74), new ALambdaS883S0100000_52((C1ITS) aLambdaS883S0100000_52.l0, 75), new ALambdaS883S0100000_52((C1ITS) aLambdaS883S0100000_52.l0, 76)), new C406260Fpd(new ALambdaS936S0100000_52((C1ITS) aLambdaS883S0100000_52.l0, 106)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new C770520U4h(new ALambdaS974S0100000_37((C1ITT) aLambdaS883S0100000_52.l0, 29), new C770530U4i(new ALambdaS883S0100000_52((C1ITT) aLambdaS883S0100000_52.l0, 78), new ALambdaS883S0100000_52((C1ITT) aLambdaS883S0100000_52.l0, 79), new ALambdaS883S0100000_52((C1ITT) aLambdaS883S0100000_52.l0, 80)), new C406260Fpd(new ALambdaS936S0100000_52((C1ITT) aLambdaS883S0100000_52.l0, 109)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        return new C770520U4h(new ALambdaS946S0100000_9((C1376990lpO) aLambdaS883S0100000_52.l0, 8), new C770530U4i(new ALambdaS883S0100000_52((C1376990lpO) aLambdaS883S0100000_52.l0, 82), new ALambdaS860S0100000_29((C1376990lpO) aLambdaS883S0100000_52.l0, 113), new ALambdaS860S0100000_29((C1376990lpO) aLambdaS883S0100000_52.l0, 114)), new C406260Fpd(new ALambdaS936S0100000_52((C1376990lpO) aLambdaS883S0100000_52.l0, 111)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int iIntValue = ((Number) ((UIParam) aLambdaS883S0100000_52.l0).LJIIZILJ.getValue()).intValue() - ((Number) ((UIParam) aLambdaS883S0100000_52.l0).LJIILIIL.getValue()).intValue();
        UIParam uIParam = (UIParam) aLambdaS883S0100000_52.l0;
        if (uIParam.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cardAndBtnMaxHeight 卡片最大高度减去上滑引导 ");
            int i = UIParam.LJIJJ;
            sb.append(i);
            uIParam.LJ(StringBuilderCache.release(sb));
            iIntValue -= i;
        }
        if (((UIParam) aLambdaS883S0100000_52.l0).LIZLLL() == 0) {
            UIParam uIParam2 = (UIParam) aLambdaS883S0100000_52.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cardAndBtnMaxHeight 卡片最大高度减去状态栏 ");
            sb2.append(((Number) ((UIParam) aLambdaS883S0100000_52.l0).LJIILJJIL.getValue()).intValue());
            uIParam2.LJ(StringBuilderCache.release(sb2));
            iIntValue -= ((Number) ((UIParam) aLambdaS883S0100000_52.l0).LJIILJJIL.getValue()).intValue();
        }
        if (((Number) ((UIParam) aLambdaS883S0100000_52.l0).LJIILL.getValue()).intValue() == 0) {
            UIParam uIParam3 = (UIParam) aLambdaS883S0100000_52.l0;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cardAndBtnMaxHeight 卡片最大高度减去底 bar ");
            sb3.append(((Number) ((UIParam) aLambdaS883S0100000_52.l0).LJIILLIIL.getValue()).intValue());
            uIParam3.LJ(StringBuilderCache.release(sb3));
            iIntValue -= ((Number) ((UIParam) aLambdaS883S0100000_52.l0).LJIILLIIL.getValue()).intValue();
        }
        UIParam uIParam4 = (UIParam) aLambdaS883S0100000_52.l0;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("cardAndBtnMaxHeight 卡片最大高度 = ");
        sb4.append(iIntValue);
        uIParam4.LJ(StringBuilderCache.release(sb4));
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int iIntValue = ((Number) ((C2381951I6c) aLambdaS883S0100000_52.l0).LJIIZILJ.getValue()).intValue() - ((C2381951I6c) aLambdaS883S0100000_52.l0).LJI();
        C2381951I6c c2381951I6c = (C2381951I6c) aLambdaS883S0100000_52.l0;
        if (c2381951I6c.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cardAndBtnMaxHeight 卡片最大高度减去上滑引导 ");
            int i = C2381951I6c.LJIJJ;
            sb.append(i);
            c2381951I6c.LJIIIZ(StringBuilderCache.release(sb));
            iIntValue -= i;
        }
        if (((C2381951I6c) aLambdaS883S0100000_52.l0).LJII() == 0) {
            C2381951I6c c2381951I6c2 = (C2381951I6c) aLambdaS883S0100000_52.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cardAndBtnMaxHeight 卡片最大高度减去状态栏 ");
            sb2.append(((C2381951I6c) aLambdaS883S0100000_52.l0).LJFF());
            c2381951I6c2.LJIIIZ(StringBuilderCache.release(sb2));
            iIntValue -= ((C2381951I6c) aLambdaS883S0100000_52.l0).LJFF();
        }
        if (((C2381951I6c) aLambdaS883S0100000_52.l0).LIZIZ() == 0) {
            C2381951I6c c2381951I6c3 = (C2381951I6c) aLambdaS883S0100000_52.l0;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cardAndBtnMaxHeight 卡片最大高度减去底 bar ");
            sb3.append(((C2381951I6c) aLambdaS883S0100000_52.l0).LIZJ());
            c2381951I6c3.LJIIIZ(StringBuilderCache.release(sb3));
            iIntValue -= ((C2381951I6c) aLambdaS883S0100000_52.l0).LIZJ();
        }
        int i2 = (iIntValue - C2381951I6c.LJIJ) - C2381951I6c.LJIJI;
        C2381951I6c c2381951I6c4 = (C2381951I6c) aLambdaS883S0100000_52.l0;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("cardAndBtnMaxHeight 卡片最大高度 = ");
        sb4.append(i2);
        c2381951I6c4.LJIIIZ(StringBuilderCache.release(sb4));
        return Integer.valueOf(i2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        float f;
        String key;
        C899603Wt c899603WtLIZ;
        Unit unit;
        FeedAdLowPowerServiceImpl feedAdLowPowerServiceImpl = (FeedAdLowPowerServiceImpl) aLambdaS883S0100000_52.l0;
        for (Map.Entry<String, IFeedAdPowerDowngradeTask> entry : feedAdLowPowerServiceImpl.LIZIZ.entrySet()) {
            IFeedAdPowerDowngradeTask value = entry.getValue();
            if (value != null) {
                int iLJFF = feedAdLowPowerServiceImpl.LJFF(entry.getKey());
                if (value.LIZIZ(iLJFF)) {
                    try {
                        C1894850zIe c1894850zIeRemove = feedAdLowPowerServiceImpl.LIZJ.remove(entry.getKey());
                        if (c1894850zIeRemove != null) {
                            c1894850zIeRemove.cancel();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pow.FeedAdLowPowerServiceImpl", "cancelTimeoutScheduler", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    int i = feedAdLowPowerServiceImpl.LIZLLL;
                    int i2 = feedAdLowPowerServiceImpl.LJ;
                    C1263970it6 c1263970it6 = feedAdLowPowerServiceImpl.LJFF;
                    float f2 = 0.0f;
                    if (c1263970it6 != null) {
                        f = c1263970it6.LJI;
                    } else {
                        f = 0.0f;
                    }
                    C1263970it6 c1263970it62 = feedAdLowPowerServiceImpl.LJFF;
                    if (c1263970it62 != null) {
                        f2 = c1263970it62.LJII;
                    }
                    value.LIZJ(iLJFF, new C960540azh(i, i2, f, f2));
                    if (iLJFF > 0 && (c899603WtLIZ = FeedAdPowerDowngradeOpt.LIZ((key = entry.getKey()))) != null && c899603WtLIZ.LJIIIIZZ() > 0) {
                        feedAdLowPowerServiceImpl.LJII(c899603WtLIZ.LJFF(), c899603WtLIZ.LJIIIIZZ(), key);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int iLIZLLL = ((((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZLLL() - ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJFF()) - (com.ss.android.ugc.aweme.bigcard.UIParam.LJIJI * 2)) - com.ss.android.ugc.aweme.bigcard.UIParam.LJIJJ;
        if (((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJI() == 0) {
            iLIZLLL -= ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJ();
        }
        if (((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZIZ() == 0) {
            iLIZLLL -= ((Number) ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJIILL.getValue()).intValue();
        }
        com.ss.android.ugc.aweme.bigcard.UIParam uIParam = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardAndBtnMaxHeight: result=");
        sb.append(iLIZLLL);
        sb.append(", pagerViewMeasureHeight=");
        sb.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZLLL());
        sb.append(", titleBarHeight=");
        sb.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJFF());
        sb.append(", topSpaceHeight=");
        sb.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJI());
        sb.append(", bottomSpaceHeight=");
        sb.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZIZ());
        uIParam.LJIIIIZZ(StringBuilderCache.release(sb));
        return Integer.valueOf(iLIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int pagerViewMeasureHeight = ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZIZ.getPagerViewMeasureHeight();
        com.ss.android.ugc.aweme.bigcard.UIParam uIParam = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pagerViewMeasureHeight: measure height=");
        sb.append(pagerViewMeasureHeight);
        uIParam.LJIIIIZZ(StringBuilderCache.release(sb));
        if (pagerViewMeasureHeight == 0) {
            pagerViewMeasureHeight = ((Number) uIParam.LJIIIIZZ.getValue()).intValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pagerViewMeasureHeight: result=");
            sb2.append(pagerViewMeasureHeight);
            uIParam.LJIIIIZZ(StringBuilderCache.release(sb2));
            if (uIParam.LJI() > 0) {
                pagerViewMeasureHeight -= uIParam.LJI();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pagerViewMeasureHeight: topSpaceHeight=");
                sb3.append(uIParam.LJI());
                sb3.append(", result=");
                sb3.append(pagerViewMeasureHeight);
                uIParam.LJIIIIZZ(StringBuilderCache.release(sb3));
            }
            if (uIParam.LIZIZ() > 0) {
                pagerViewMeasureHeight -= uIParam.LIZIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("pagerViewMeasureHeight: bottomSpaceHeight=");
                sb4.append(uIParam.LIZIZ());
                sb4.append(", result=");
                sb4.append(pagerViewMeasureHeight);
                uIParam.LJIIIIZZ(StringBuilderCache.release(sb4));
            }
        }
        return Integer.valueOf(pagerViewMeasureHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        int iIntValue = ((Number) ((C2381941I6b) aLambdaS883S0100000_52.l0).LJIIZILJ.getValue()).intValue() - ((Number) ((C2381941I6b) aLambdaS883S0100000_52.l0).LJIILIIL.getValue()).intValue();
        C2381941I6b c2381941I6b = (C2381941I6b) aLambdaS883S0100000_52.l0;
        if (c2381941I6b.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cardAndBtnMaxHeight 卡片最大高度减去上滑引导 ");
            int i = C2381941I6b.LJIJJ;
            sb.append(i);
            c2381941I6b.LJ(StringBuilderCache.release(sb));
            iIntValue -= i;
        }
        if (((C2381941I6b) aLambdaS883S0100000_52.l0).LIZLLL() == 0) {
            C2381941I6b c2381941I6b2 = (C2381941I6b) aLambdaS883S0100000_52.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cardAndBtnMaxHeight 卡片最大高度减去状态栏 ");
            sb2.append(((Number) ((C2381941I6b) aLambdaS883S0100000_52.l0).LJIILJJIL.getValue()).intValue());
            c2381941I6b2.LJ(StringBuilderCache.release(sb2));
            iIntValue -= ((Number) ((C2381941I6b) aLambdaS883S0100000_52.l0).LJIILJJIL.getValue()).intValue();
        }
        if (((Number) ((C2381941I6b) aLambdaS883S0100000_52.l0).LJIILL.getValue()).intValue() == 0) {
            C2381941I6b c2381941I6b3 = (C2381941I6b) aLambdaS883S0100000_52.l0;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cardAndBtnMaxHeight 卡片最大高度减去底 bar ");
            sb3.append(((Number) ((C2381941I6b) aLambdaS883S0100000_52.l0).LJIILLIIL.getValue()).intValue());
            c2381941I6b3.LJ(StringBuilderCache.release(sb3));
            iIntValue -= ((Number) ((C2381941I6b) aLambdaS883S0100000_52.l0).LJIILLIIL.getValue()).intValue();
        }
        C2381941I6b c2381941I6b4 = (C2381941I6b) aLambdaS883S0100000_52.l0;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("cardAndBtnMaxHeight 卡片最大高度 = ");
        sb4.append(iIntValue);
        c2381941I6b4.LJ(StringBuilderCache.release(sb4));
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        boolean zLJIIIIZZ = ((C2381951I6c) aLambdaS883S0100000_52.l0).LJIIIIZZ();
        C2381951I6c c2381951I6c = (C2381951I6c) aLambdaS883S0100000_52.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardTopMargin: isCalculateSizeByWidth=");
        sb.append(zLJIIIIZZ);
        c2381951I6c.LJIIIZ(StringBuilderCache.release(sb));
        int cardHeight = ((C2381951I6c) aLambdaS883S0100000_52.l0).getCardHeight();
        int i = C2381951I6c.LJIJI;
        int i2 = C2381951I6c.LJIJ;
        int i3 = cardHeight + i + i2;
        C2381951I6c c2381951I6c2 = (C2381951I6c) aLambdaS883S0100000_52.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cardTopMargin: cardAndBtnHeight=");
        sb2.append(((C2381951I6c) aLambdaS883S0100000_52.l0).getCardHeight());
        sb2.append(" + ");
        sb2.append(i);
        sb2.append(" + ");
        sb2.append(i2);
        sb2.append(" = ");
        sb2.append(i3);
        c2381951I6c2.LJIIIZ(StringBuilderCache.release(sb2));
        int iIntValue = (((Number) ((C2381951I6c) aLambdaS883S0100000_52.l0).LJIIZILJ.getValue()).intValue() - ((C2381951I6c) aLambdaS883S0100000_52.l0).LJI()) - i3;
        C2381951I6c c2381951I6c3 = (C2381951I6c) aLambdaS883S0100000_52.l0;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cardTopMargin: result=");
        sb3.append(((Number) ((C2381951I6c) aLambdaS883S0100000_52.l0).LJIIZILJ.getValue()).intValue());
        sb3.append(" - ");
        sb3.append(((C2381951I6c) aLambdaS883S0100000_52.l0).LJI());
        sb3.append(" - ");
        sb3.append(i3);
        sb3.append(" = ");
        sb3.append(iIntValue);
        c2381951I6c3.LJIIIZ(StringBuilderCache.release(sb3));
        if (((C2381951I6c) aLambdaS883S0100000_52.l0).LJII() == 0) {
            iIntValue -= ((C2381951I6c) aLambdaS883S0100000_52.l0).LJFF();
            C2381951I6c c2381951I6c4 = (C2381951I6c) aLambdaS883S0100000_52.l0;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("cardTopMargin: topSpaceHeight=");
            sb4.append(((C2381951I6c) aLambdaS883S0100000_52.l0).LJII());
            sb4.append(", statusBarHeight=");
            sb4.append(((C2381951I6c) aLambdaS883S0100000_52.l0).LJFF());
            sb4.append(", result=");
            sb4.append(iIntValue);
            c2381951I6c4.LJIIIZ(StringBuilderCache.release(sb4));
        }
        if (((C2381951I6c) aLambdaS883S0100000_52.l0).LIZIZ() == 0) {
            iIntValue -= ((C2381951I6c) aLambdaS883S0100000_52.l0).LIZJ();
            C2381951I6c c2381951I6c5 = (C2381951I6c) aLambdaS883S0100000_52.l0;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("cardTopMargin: bottomSpaceHeight=");
            sb5.append(((C2381951I6c) aLambdaS883S0100000_52.l0).LIZIZ());
            sb5.append(", bottomTabHeight=");
            sb5.append(((C2381951I6c) aLambdaS883S0100000_52.l0).LIZJ());
            sb5.append(", result=");
            sb5.append(iIntValue);
            c2381951I6c5.LJIIIZ(StringBuilderCache.release(sb5));
        }
        int iLJI = (iIntValue / 2) + ((C2381951I6c) aLambdaS883S0100000_52.l0).LJI();
        C2381951I6c c2381951I6c6 = (C2381951I6c) aLambdaS883S0100000_52.l0;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("cardTopMargin: result=");
        sb6.append(iLJI);
        c2381951I6c6.LJIIIZ(StringBuilderCache.release(sb6));
        if (((C2381951I6c) aLambdaS883S0100000_52.l0).LJII() == 0) {
            iLJI += ((C2381951I6c) aLambdaS883S0100000_52.l0).LJFF();
            C2381951I6c c2381951I6c7 = (C2381951I6c) aLambdaS883S0100000_52.l0;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("cardTopMargin: topSpaceHeight=");
            sb7.append(((C2381951I6c) aLambdaS883S0100000_52.l0).LJII());
            sb7.append(", statusBarHeight=");
            sb7.append(((C2381951I6c) aLambdaS883S0100000_52.l0).LJFF());
            sb7.append(", result=");
            sb7.append(iLJI);
            c2381951I6c7.LJIIIZ(StringBuilderCache.release(sb7));
        }
        return Integer.valueOf(iLJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS883S0100000_52 aLambdaS883S0100000_52) {
        boolean zLJII = ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJII();
        com.ss.android.ugc.aweme.bigcard.UIParam uIParam = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardTopMargin: isCalculateSizeByWidth=");
        sb.append(zLJII);
        uIParam.LJIIIIZZ(StringBuilderCache.release(sb));
        int cardHeight = ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).getCardHeight();
        int i = com.ss.android.ugc.aweme.bigcard.UIParam.LJIJ;
        int i2 = com.ss.android.ugc.aweme.bigcard.UIParam.LJIIZILJ;
        int i3 = cardHeight + i + i2;
        com.ss.android.ugc.aweme.bigcard.UIParam uIParam2 = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cardTopMargin: cardAndBtnHeight=");
        sb2.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).getCardHeight());
        sb2.append(" + ");
        sb2.append(i);
        sb2.append(" + ");
        sb2.append(i2);
        sb2.append(" = ");
        sb2.append(i3);
        uIParam2.LJIIIIZZ(StringBuilderCache.release(sb2));
        int iLIZLLL = (((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZLLL() - ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJFF()) - i3;
        com.ss.android.ugc.aweme.bigcard.UIParam uIParam3 = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cardTopMargin: result=");
        sb3.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZLLL());
        sb3.append(" - ");
        sb3.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJFF());
        sb3.append(" - ");
        sb3.append(i3);
        sb3.append(" = ");
        sb3.append(iLIZLLL);
        uIParam3.LJIIIIZZ(StringBuilderCache.release(sb3));
        if (((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJI() == 0) {
            iLIZLLL -= ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJ();
            com.ss.android.ugc.aweme.bigcard.UIParam uIParam4 = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("cardTopMargin: topSpaceHeight=");
            sb4.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJI());
            sb4.append(", statusBarHeight=");
            sb4.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJ());
            sb4.append(", result=");
            sb4.append(iLIZLLL);
            uIParam4.LJIIIIZZ(StringBuilderCache.release(sb4));
        }
        if (((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZIZ() == 0) {
            iLIZLLL -= ((Number) ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJIILL.getValue()).intValue();
            com.ss.android.ugc.aweme.bigcard.UIParam uIParam5 = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("cardTopMargin: bottomSpaceHeight=");
            sb5.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LIZIZ());
            sb5.append(", bottomTabHeight=");
            sb5.append(((Number) ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJIILL.getValue()).intValue());
            sb5.append(", result=");
            sb5.append(iLIZLLL);
            uIParam5.LJIIIIZZ(StringBuilderCache.release(sb5));
        }
        int iLJFF = (iLIZLLL / 2) + ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJFF();
        com.ss.android.ugc.aweme.bigcard.UIParam uIParam6 = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("cardTopMargin: result=");
        sb6.append(iLJFF);
        uIParam6.LJIIIIZZ(StringBuilderCache.release(sb6));
        if (((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJI() == 0) {
            iLJFF += ((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJ();
            com.ss.android.ugc.aweme.bigcard.UIParam uIParam7 = (com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("cardTopMargin: topSpaceHeight=");
            sb7.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJI());
            sb7.append(", statusBarHeight=");
            sb7.append(((com.ss.android.ugc.aweme.bigcard.UIParam) aLambdaS883S0100000_52.l0).LJ());
            sb7.append(", result=");
            sb7.append(iLJFF);
            uIParam7.LJIIIIZZ(StringBuilderCache.release(sb7));
        }
        return Integer.valueOf(iLJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(AbsInlineManager absInlineManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = absInlineManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(com.ss.android.ugc.aweme.bigcard.UIParam uIParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = uIParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(EzPermissionGlobalConfig ezPermissionGlobalConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = ezPermissionGlobalConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(AlbumAutoFileBottomDialog albumAutoFileBottomDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = albumAutoFileBottomDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(C2377491HvM c2377491HvM, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2377491HvM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(ImagesPublishRootScene imagesPublishRootScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = imagesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS883S0100000_52(StrangerBaseBarViewStub strangerBaseBarViewStub, int i) {
        super(0);
        this.$t = i;
        this.l0 = strangerBaseBarViewStub;
    }
}
