package kotlin.jvm.internal;

import X.C0K3V;
import X.C0K5T;
import X.C0KK3;
import X.C0KK7;
import X.C0KLO;
import X.C0KPX;
import X.C0KSE;
import X.C0L7Z;
import X.C0LCI;
import X.C0LJF;
import X.C0LJG;
import X.C0LJH;
import X.C1213740ha5;
import X.C1288300jWL;
import X.C1343360kx9;
import X.C1344930kzg;
import X.C1723450uqC;
import X.C1750190vXK;
import X.C1750380vXd;
import X.C1855070yGU;
import X.C1855820yHh;
import X.C1900090zR6;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C504940JkP;
import X.C520490KMq;
import X.C528980Ki5;
import X.C543620LDp;
import X.C543700LDx;
import X.C581710Mkw;
import X.C757990Tha;
import X.InterfaceC519960KKp;
import X.InterfaceC520450KMm;
import X.InterfaceC542830LAo;
import Y.AContinuationS663S0100000_12;
import Y.AContinuationS91S1100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ecomcs.service.api.IIMPluginService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadFileAbility;
import com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager;
import com.ss.android.ugc.aweme.fe.method.upload.UploadCompressImageHelper;
import com.ss.android.ugc.aweme.fe.method.upload.VideoUploadFeature;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ReadSwitchPresenter;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.IncentiveChatRefreshTask;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.memories.cloudalbum.datasource.EcVideoInfoStatus;
import com.ss.android.ugc.aweme.memories.publish.MemoriesBizKt;
import com.ss.android.ugc.aweme.message2.onlinelist.fold.SkylightFolderRepository;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.openplatform.helper.ImageXUploadHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod;
import com.ss.android.ugc.aweme.poi.content.album.PoiAlbumBottomTabModule;
import com.ss.android.ugc.aweme.poi.content.photo.PoiPhotoBottomTabModule;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.clonex.PublishMentionUser;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import com.ss.android.ugc.aweme.services.composer.common.TextExtraDsl;
import com.ss.android.ugc.aweme.services.composer.edit.BasicInfoDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.ImageAlbumDsl;
import com.ss.android.ugc.aweme.services.composer.edit.ImageDsl;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.edit.NewHashTagStickerConfigDsl;
import com.ss.android.ugc.aweme.services.composer.editor.StickersComposer;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.generalpost.GeneralPostLoadingFail;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.services.social.composer.slabs.HashTagMarker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InfoSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InteractInfo;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Text;
import com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CheckMediaErr;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PublishConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.STSAuthConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.social.images.InputImageResource;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.dynamic.network.BaseResponse;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.utils.DynamicToolsHelperKt;
import com.ss.android.ugc.dynamic.utils.StatusCodeException;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.aweme.EditorInstancesShowType;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.base.TextExtraType;
import com.ss.ugc.aweme.creation.publish.Permission;
import com.ss.ugc.aweme.creation.publish.PermissionType;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS137S1100000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(C0KK3 c0kk3, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0kk3;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(InterfaceC519960KKp interfaceC519960KKp, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC519960KKp;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(InterfaceC520450KMm interfaceC520450KMm, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC520450KMm;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(C0KSE c0kse, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0kse;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(C528980Ki5 c528980Ki5, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c528980Ki5;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(C543700LDx c543700LDx, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c543700LDx;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(Activity activity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(Uri uri, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = uri;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(TaskCompletionSource taskCompletionSource, TaskCompletionSource<String> taskCompletionSource2, String str) {
        super(1);
        this.$t = str;
        this.l1 = taskCompletionSource;
        this.s0 = taskCompletionSource2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(IMGuessFacialFragment iMGuessFacialFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMGuessFacialFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(VideoCommentPageParam videoCommentPageParam, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoCommentPageParam;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(HostUploadFileAbility hostUploadFileAbility, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = hostUploadFileAbility;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(StickerItemModel stickerItemModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = stickerItemModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(UploadCompressImageHelper uploadCompressImageHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = uploadCompressImageHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(CropActivity cropActivity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = cropActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(Flower flower, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = flower;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(ShortVideoContext shortVideoContext, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = shortVideoContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(PublishPresenter publishPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = publishPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMRecognizeSenseEditComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(AIGCStickerModel aIGCStickerModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aIGCStickerModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, C0K5T c0k5t, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0k5t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, C0KLO c0klo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0klo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, InterfaceC542830LAo interfaceC542830LAo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = interfaceC542830LAo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, C0LJF c0ljf, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0ljf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, C757990Tha c757990Tha, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c757990Tha;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, C1213740ha5 c1213740ha5, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1213740ha5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, C1344930kzg c1344930kzg, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1344930kzg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, Context context, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(String str, String str2, TaskCompletionSource<String> taskCompletionSource) {
        super(1);
        this.$t = taskCompletionSource;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, InfoStickerModel infoStickerModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = infoStickerModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, CreationFeedCardFrequencyManager creationFeedCardFrequencyManager, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = creationFeedCardFrequencyManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, VideoUploadFeature videoUploadFeature, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = videoUploadFeature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, IncentiveChatRefreshTask incentiveChatRefreshTask, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = incentiveChatRefreshTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, AIEmojiRouteParam aIEmojiRouteParam, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aIEmojiRouteParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, SkylightFolderRepository skylightFolderRepository, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = skylightFolderRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, NewMomentEnterEditParam newMomentEnterEditParam, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = newMomentEnterEditParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, XPoiGetPresetDataMethod xPoiGetPresetDataMethod, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = xPoiGetPresetDataMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, PoiAlbumBottomTabModule poiAlbumBottomTabModule, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = poiAlbumBottomTabModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, PoiPhotoBottomTabModule poiPhotoBottomTabModule, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = poiPhotoBottomTabModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, NaviPublishMediaInfo naviPublishMediaInfo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = naviPublishMediaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, InfiniIMShareModel infiniIMShareModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = infiniIMShareModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, IMomentPublishModel iMomentPublishModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = iMomentPublishModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, CheckMediaErr checkMediaErr, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = checkMediaErr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, LaunchConfig launchConfig, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = launchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, Memento memento, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = memento;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, MicroAppModel microAppModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = microAppModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, InfiniClipOriginalData infiniClipOriginalData, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = infiniClipOriginalData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(String str, String str2, List<String> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(String str, String str2, Continuation<? super IAVProcessService.VideoInfo> continuation) {
        super(1);
        this.$t = continuation;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(String str, String str2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(String str, String str2, Function1<? super IIMPluginService, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(String str, String str2, Ref.ObjectRef<FeedStructModel> objectRef) {
        super(1);
        this.$t = objectRef;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, Job job, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = job;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(String str, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(List list, List<String> list2, String str) {
        super(1);
        this.$t = str;
        this.l1 = list;
        this.s0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(Function1 function1, Function1<? super ActivityInfoApi.ActivityInfo, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(Function2 function2, Function2<? super Integer, ? super String, Unit> function22, String str) {
        super(1);
        this.$t = str;
        this.l1 = function2;
        this.s0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, String str) {
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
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
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* renamed from: invoke-IoAF18A$0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m3120invokeIoAF18A$0(com.ss.android.ugc.aweme.services.IExternalService r11) {
        /*
            r10 = this;
            java.lang.String r0 = "$this$execute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r9 = r10.s0
            java.lang.Object r8 = r10.l1
            X.0KLO r8 = (X.C0KLO) r8
            r6 = 0
            r5 = 0
            com.ss.android.ugc.aweme.services.external.IAVDraftService r0 = r11.draftService()     // Catch: java.lang.Throwable -> L6f
            r7 = 1
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r4 = r0.queryDraft(r7, r9)     // Catch: java.lang.Throwable -> L6f
            if (r4 == 0) goto L3a
            int r1 = r4.LJLJLLL()     // Catch: java.lang.Throwable -> L6f
            r0 = 54
            if (r1 != r0) goto L33
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiPublishCommentPostMethod.d     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "creationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)     // Catch: java.lang.Throwable -> L6f
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiPublishCommentPostMethod.d     // Catch: java.lang.Throwable -> L6f
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L6f
            boolean r0 = r0.contains(r9)     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto L33
            r0 = 1
            goto L34
        L33:
            r0 = 0
        L34:
            if (r0 != 0) goto L37
            r4 = r6
        L37:
            if (r4 == 0) goto L3a
            goto L3c
        L3a:
            r3 = r6
            goto L67
        L3c:
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r4.LJJL()     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L6d
            java.util.List r0 = r0.getImageAlbumItems()     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L6d
            int r3 = r0.size()     // Catch: java.lang.Throwable -> L6f
        L4c:
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r4.LJJZ()     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L6b
            java.lang.String r2 = r0.getMusicId()     // Catch: java.lang.Throwable -> L6f
        L56:
            com.ss.android.ugc.aweme.services.external.IAVDraftService r1 = r11.draftService()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "poi_comment"
            r1.deleteDraft(r7, r4, r0)     // Catch: java.lang.Throwable -> L6f
            r8.getClass()     // Catch: java.lang.Throwable -> L6f
            X.C0KLO.LIZLLL(r3, r9, r2, r7)     // Catch: java.lang.Throwable -> L6f
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6f
        L67:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L6f
            goto L82
        L6b:
            r2 = r6
            goto L56
        L6d:
            r3 = 0
            goto L4c
        L6f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.br.xb.XPoiCommentDraftPictureMethod$deleteDraftById$1$1"
            java.lang.String r2 = "invoke-IoAF18A"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L82:
            java.lang.Object r2 = r10.l1
            X.0KLO r2 = (X.C0KLO) r2
            java.lang.String r1 = r10.s0
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r3)
            if (r0 == 0) goto L94
            r2.getClass()
            X.C0KLO.LIZLLL(r5, r1, r6, r5)
        L94:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS137S1100000_12.m3120invokeIoAF18A$0(com.ss.android.ugc.aweme.services.IExternalService):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x000f, B:5:0x001a, B:7:0x0022, B:14:0x003b, B:16:0x0041, B:18:0x0047, B:19:0x004b, B:21:0x0051, B:22:0x0055, B:26:0x006b, B:25:0x0065), top: B:33:0x000f }] */
    /* renamed from: invoke-IoAF18A$1, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m3121invokeIoAF18A$1(com.ss.android.ugc.aweme.services.IExternalService r12) {
        /*
            r11 = this;
            java.lang.String r7 = "delete"
            java.lang.String r0 = "$this$execute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r9 = r11.s0
            java.lang.Object r8 = r11.l1
            com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod r8 = (com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod) r8
            r6 = 0
            r5 = 0
            com.ss.android.ugc.aweme.services.external.IAVDraftService r10 = r12.draftService()     // Catch: java.lang.Throwable -> L71
            r4 = 1
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r3 = r10.queryDraft(r4, r9)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L65
            int r1 = r3.LJLJLLL()     // Catch: java.lang.Throwable -> L71
            r0 = 54
            if (r1 != r0) goto L35
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiPublishCommentPostMethod.d     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "creationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)     // Catch: java.lang.Throwable -> L71
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiPublishCommentPostMethod.d     // Catch: java.lang.Throwable -> L71
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.contains(r9)     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L35
            r0 = 1
            goto L36
        L35:
            r0 = 0
        L36:
            if (r0 != 0) goto L39
            r3 = r6
        L39:
            if (r3 == 0) goto L65
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r3.LJJL()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L63
            java.util.List r0 = r0.getImageAlbumItems()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L63
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L71
        L4b:
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r3.LJJZ()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L61
            java.lang.String r1 = r0.getMusicId()     // Catch: java.lang.Throwable -> L71
        L55:
            java.lang.String r0 = "poi_comment"
            r10.deleteDraft(r4, r3, r0)     // Catch: java.lang.Throwable -> L71
            r8.getClass()     // Catch: java.lang.Throwable -> L71
            com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod.LJII(r2, r7, r9, r1, r4)     // Catch: java.lang.Throwable -> L71
            goto L6b
        L61:
            r1 = r6
            goto L55
        L63:
            r2 = 0
            goto L4b
        L65:
            r8.getClass()     // Catch: java.lang.Throwable -> L71
            com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod.LJII(r5, r7, r9, r6, r5)     // Catch: java.lang.Throwable -> L71
        L6b:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L71
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L71
            goto L84
        L71:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.br.xb.XPoiGetPresetDataMethod$deleteDraftWhenQuit$1$1"
            java.lang.String r2 = "invoke-IoAF18A"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L84:
            java.lang.Object r2 = r11.l1
            com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod r2 = (com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod) r2
            java.lang.String r1 = r11.s0
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r3)
            if (r0 == 0) goto L96
            r2.getClass()
            com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod.LJII(r5, r7, r1, r6, r5)
        L96:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS137S1100000_12.m3121invokeIoAF18A$1(com.ss.android.ugc.aweme.services.IExternalService):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        return Result.m1865boximpl(aLambdaS137S1100000_12.m3120invokeIoAF18A$0((IExternalService) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        return Result.m1865boximpl(aLambdaS137S1100000_12.m3121invokeIoAF18A$1((IExternalService) obj));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.ugc.android.cachalot.core.model.FeedStructModel, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ?? it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(aLambdaS137S1100000_12.s0, it.getId())) {
            ((Ref.ObjectRef) aLambdaS137S1100000_12.l1).element = it;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getId(), aLambdaS137S1100000_12.s0)) {
            ((Ref.BooleanRef) aLambdaS137S1100000_12.l1).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ImageDsl image = (ImageDsl) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS137S1100000_12.s0);
        image.setFilterBean(((NewMomentEnterEditParam) aLambdaS137S1100000_12.l1).getFilterBean());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ImageAlbumDsl images = (ImageAlbumDsl) obj;
        Intrinsics.checkNotNullParameter(images, "$this$images");
        images.image(new ALambdaS137S1100000_12(aLambdaS137S1100000_12.s0, (NewMomentEnterEditParam) aLambdaS137S1100000_12.l1, 103));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        NewHashTagStickerConfigDsl newHashtagSticker = (NewHashTagStickerConfigDsl) obj;
        Intrinsics.checkNotNullParameter(newHashtagSticker, "$this$newHashtagSticker");
        String str = aLambdaS137S1100000_12.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        newHashtagSticker.setTextInfo(str);
        String str3 = ((C1344930kzg) aLambdaS137S1100000_12.l1).LJIL;
        if (str3 != null) {
            str2 = str3;
        }
        newHashtagSticker.setChallengeId(str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setCreationId(((AIGCStickerModel) aLambdaS137S1100000_12.l1).getDraftId());
        basic.setCover(aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setCreationId(((AIGCStickerModel) aLambdaS137S1100000_12.l1).getDraftId());
        basic.setCover(aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IEffectFetchService effectFetchService = execute.getEffectFetchService();
        final String str = aLambdaS137S1100000_12.s0;
        final CreationFeedCardFrequencyManager creationFeedCardFrequencyManager = (CreationFeedCardFrequencyManager) aLambdaS137S1100000_12.l1;
        effectFetchService.fetchAndDownloadEffectById(str, new IEffectDownloadProgressListener() { // from class: X.0Jcp
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect, int i, long j) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                String name;
                Effect effect2 = effect;
                creationFeedCardFrequencyManager.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("道具");
                if (effect2 != null) {
                    name = effect2.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append(" ,id:");
                sb.append(str);
                sb.append(" 预加载成功");
                StringBuilderCache.release(sb);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                String name;
                Intrinsics.checkNotNullParameter(e, "e");
                creationFeedCardFrequencyManager.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("道具");
                if (effect != null) {
                    name = effect.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append(" ,id:");
                sb.append(str);
                sb.append(" 预加载失败, due to ");
                sb.append(e);
                StringBuilderCache.release(sb);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVPublishService iAVPublishServicePublishService = execute.publishService();
        String str = aLambdaS137S1100000_12.s0;
        final VideoUploadFeature videoUploadFeature = (VideoUploadFeature) aLambdaS137S1100000_12.l1;
        iAVPublishServicePublishService.startEncodeSynthetise(str, videoUploadFeature.l, new IAVPublishService.EncodeSynthetiseCallback() { // from class: X.0Kkd
            @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.EncodeSynthetiseCallback
            public final void onCallback(String str2, String str3) {
                if (str2 != null) {
                    VideoUploadFeature videoUploadFeature2 = videoUploadFeature;
                    videoUploadFeature2.d.getUploadAuthConfig().continueWith(new AContinuationS91S1100000_12(videoUploadFeature2, str2, 1), Task.UI_THREAD_EXECUTOR);
                    return;
                }
                VideoUploadFeature videoUploadFeature3 = videoUploadFeature;
                if (str3 == null) {
                    str3 = "转码失败, unknow error";
                }
                videoUploadFeature3.LIZIZ(0, str3);
                videoUploadFeature.b.LIZ();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS137S1100000_12((Function0) aLambdaS137S1100000_12.l1, (Function0<Unit>) aLambdaS137S1100000_12.s0, (String) 24));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1).LIZ(GeneralPostLoadingFail.OPEN_ABILITY.getReason(), aLambdaS137S1100000_12.s0);
            C0LCI.LIZIZ("loadCallback failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS137S1100000_12((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, 28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS137S1100000_12((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, 32));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0JiY] */
    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Observable it = (Observable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImApi imApi = C1750380vXd.LIZ;
        final String str = aLambdaS137S1100000_12.s0;
        final boolean z = false;
        final List list = (List) aLambdaS137S1100000_12.l1;
        ?? r3 = new Object(str, z, list) { // from class: X.0JiY

            @SerializedName("source")
            public final String LIZ;

            @SerializedName("is_retry")
            public final boolean LIZIZ;

            @SerializedName("msg_ids")
            public final List<C408190Fsk> LIZJ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
            }

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (obj2 instanceof C503790JiY) {
                    return CheckNpe.checkEqual(((C503790JiY) obj2).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("MsgReadSwitchReqBody:%s,%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(str, "source");
                Intrinsics.checkNotNullParameter(list, "msgIds");
                this.LIZ = str;
                this.LIZIZ = z;
                this.LIZJ = list;
            }
        };
        Disposable disposable = ReadSwitchPresenter.LIZ;
        return imApi.getMsgReadSwitch(r3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.cloneXService().clearUserConfigCache((Context) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(aLambdaS137S1100000_12.s0);
        NaviPublishMediaInfo naviPublishMediaInfo = ProfileNaviServiceHelper.LIZ;
        ProfileNaviServiceHelper.LJIIIIZZ(text, (NaviPublishMediaInfo) aLambdaS137S1100000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(aLambdaS137S1100000_12.s0);
        NaviPublishMediaInfo naviPublishMediaInfo = ProfileNaviServiceHelper.LIZ;
        ProfileNaviServiceHelper.LJIIIIZZ(text, (NaviPublishMediaInfo) aLambdaS137S1100000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.cloudAlbumService().loadImg((Flower) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", ((EcVideoInfoStatus) aLambdaS137S1100000_12.l1).name());
        creativeMobEvent.appendParam("asset_id", aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("mp_record");
        bizData.setCreationId(aLambdaS137S1100000_12.s0);
        bizData.setMicroAppModel((MicroAppModel) aLambdaS137S1100000_12.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setCreationId((String) ((Ref.ObjectRef) aLambdaS137S1100000_12.l1).element);
        basic.setTitle(aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ImageDsl image = (ImageDsl) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS137S1100000_12.s0);
        image.setFilterBean(((IMomentPublishModel) aLambdaS137S1100000_12.l1).getFilterBean());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        List list = (List) ((LinkedHashMap) PoiCommentImgKevaHelper.LIZIZ).get(aLambdaS137S1100000_12.s0);
        if (list != null) {
            list.remove((Job) aLambdaS137S1100000_12.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ImageAlbumDsl images = (ImageAlbumDsl) obj;
        Intrinsics.checkNotNullParameter(images, "$this$images");
        images.image(new ALambdaS137S1100000_12(aLambdaS137S1100000_12.s0, (IMomentPublishModel) aLambdaS137S1100000_12.l1, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVInfoService iAVInfoServiceInfoService = execute.abilityService().infoService();
        String str = aLambdaS137S1100000_12.s0;
        final Continuation continuation = (Continuation) aLambdaS137S1100000_12.l1;
        iAVInfoServiceInfoService.videoInfo(str, new IAVInfoService.IGetInfoCallback<IAVProcessService.VideoInfo>() { // from class: X.0JhG
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService.IGetInfoCallback
            public final void finish(IAVProcessService.VideoInfo videoInfo) {
                Continuation<IAVProcessService.VideoInfo> continuation2 = continuation;
                Result.m1866constructorimpl(videoInfo);
                continuation2.resumeWith(videoInfo);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.ugc.android.cachalot.core.model.FeedStructModel, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ?? it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(aLambdaS137S1100000_12.s0, it.getId())) {
            ((Ref.ObjectRef) aLambdaS137S1100000_12.l1).element = it;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS137S1100000_12.l1;
        final String str = aLambdaS137S1100000_12.s0;
        execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: X.0JYy
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().toolsService().deleteCachedVideoPath(activity, str);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS137S1100000_12.s0);
        creativeMobEvent.appendParam("videoPath", ((InfiniClipOriginalData) aLambdaS137S1100000_12.l1).getDraftDirFilePath());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        String str;
        Map<String, String> feParams;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        IMRecognizeSenseEntryData iMRecognizeSenseEntryData = (IMRecognizeSenseEntryData) aLambdaS137S1100000_12.l1;
        if (iMRecognizeSenseEntryData == null || (feParams = iMRecognizeSenseEntryData.getFeParams()) == null || (str = feParams.get("activity_enter_from")) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("activity_enter_from", str);
        creativeMobEvent.appendParam("action_type", aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        FilterBean filterBean;
        ImageDsl image = (ImageDsl) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS137S1100000_12.s0);
        NewMomentEnterEditParam momentModel = ((CreationData) aLambdaS137S1100000_12.l1).getMomentModel();
        if (momentModel != null) {
            filterBean = momentModel.getFilterBean();
        } else {
            filterBean = null;
        }
        image.setFilterBean(filterBean);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVProcessService iAVProcessServiceProcessService = execute.abilityService().processService();
        String str = aLambdaS137S1100000_12.s0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aLambdaS137S1100000_12.l1;
        iAVProcessServiceProcessService.compressPhoto(str, 180, 320, new IAVProcessService.IProcessCallback<String>() { // from class: X.0JfR
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
            public final void finish(String str2) {
                taskCompletionSource.trySetResult(str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS137S1100000_12.s0);
        bizData.setEnterFrom("ai_edit_page");
        AIEmojiRouteParam aIEmojiRouteParam = (AIEmojiRouteParam) aLambdaS137S1100000_12.l1;
        if (aIEmojiRouteParam != null && Intrinsics.areEqual(aIEmojiRouteParam.isFestival(), Boolean.TRUE)) {
            bizData.activity(new ALambdaS896S0100000_12((AIEmojiRouteParam) aLambdaS137S1100000_12.l1, 264));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVProcessService iAVProcessServiceProcessService = execute.abilityService().processService();
        String str = aLambdaS137S1100000_12.s0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aLambdaS137S1100000_12.l1;
        iAVProcessServiceProcessService.compressPhoto(str, 216, 384, new IAVProcessService.IProcessCallback<String>() { // from class: X.0JfT
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
            public final void finish(String str2) {
                taskCompletionSource.trySetResult(str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS63S1000000_12(aLambdaS137S1100000_12.s0, 64)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12((C1213740ha5) aLambdaS137S1100000_12.l1, 342)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS896S0100000_12((C1213740ha5) aLambdaS137S1100000_12.l1, 343)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        final Function0 function0 = (Function0) aLambdaS137S1100000_12.l1;
        editCallback.onNavTransient(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.feed.utils.VideoJumpToEditHelper$startInfiniVideoEdit$creation$1$3$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                if (!zBooleanValue) {
                    function0.invoke();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startVideoEdit setOnFinish ret ");
                sb.append(zBooleanValue);
                IMLog.i(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
        editCallback.onIntentTransient(new ALambdaS60S1000000_9(aLambdaS137S1100000_12.s0, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        C0LCI.LIZIZ("loadCallback success");
        C0KK7 c0kk7LIZLLL = ((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1).LIZLLL(aLambdaS137S1100000_12.s0);
        GeneralPostServiceImpl generalPostServiceImpl = (GeneralPostServiceImpl) aLambdaS137S1100000_12.l1;
        String str = aLambdaS137S1100000_12.s0;
        c0kk7LIZLLL.LIZIZ = intent;
        Creation creation = c0kk7LIZLLL.LIZJ;
        if (creation != null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
            generalPostServiceImpl.LIZIZ(validTopActivity, intent, creation);
        } else {
            generalPostServiceImpl.LIZ(GeneralPostLoadingFail.CreationCacheNull.getReason(), str);
            C0LCI.LIZ("loadCallback failed, creationCache is null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onIntent(new ALambdaS137S1100000_12((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, 26));
        editCallback.onNav(new ALambdaS137S1100000_12((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ((Number) obj).intValue();
        SPILoadTask sPILoadTaskLoadService = Hive.INSTANCE.loadService(IIMPluginService.class);
        final Function1 function1 = (Function1) aLambdaS137S1100000_12.l1;
        SPILoadTask sPILoadTaskAddOnSuccess = sPILoadTaskLoadService.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0JcT
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj2, String str) {
                function1.invoke(obj2);
            }
        });
        final Function1 function12 = (Function1) aLambdaS137S1100000_12.l1;
        sPILoadTaskAddOnSuccess.addOnFail(new PluginLoadFailCallback() { // from class: X.0JgT
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("withPluginService#onSuccess#onFail/track=");
                sb.append(str);
                sb.append(",code=");
                sb.append(i);
                C524400Kah.LIZJ(StringBuilderCache.release(sb));
                function12.invoke(null);
            }
        }).requireByUser(aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        C0LCI.LIZIZ("preloadResources success");
        C0KK7 c0kk7LIZLLL = ((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1).LIZLLL(aLambdaS137S1100000_12.s0);
        c0kk7LIZLLL.LIZIZ = intent;
        c0kk7LIZLLL.LIZ = false;
        Function1<? super Boolean, Unit> function1 = ((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1).LJFF;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C0LCI.LIZIZ("preloadResources failed");
            ((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1).LIZLLL(aLambdaS137S1100000_12.s0).LIZ = false;
            Function1<? super Boolean, Unit> function1 = ((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1).LJFF;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onIntent(new ALambdaS137S1100000_12((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, 30));
        editCallback.onNav(new ALambdaS137S1100000_12((GeneralPostServiceImpl) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, 31));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_support", Boolean.valueOf(((C528980Ki5) aLambdaS137S1100000_12.l1).LIZ));
        creativeMobEvent.appendParam("error_code", ((C528980Ki5) aLambdaS137S1100000_12.l1).LJ);
        creativeMobEvent.appendParam("file_format", ((C528980Ki5) aLambdaS137S1100000_12.l1).LIZLLL);
        creativeMobEvent.appendParam("creation_id", aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_support", Boolean.valueOf(((C0K3V) aLambdaS137S1100000_12.l1).LIZ));
        creativeMobEvent.appendParam("error_code", ((C0K3V) aLambdaS137S1100000_12.l1).LJ);
        creativeMobEvent.appendParam("file_format", ((C0K3V) aLambdaS137S1100000_12.l1).LIZLLL);
        creativeMobEvent.appendParam("creation_id", aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Pair<Float, Float> pair;
        InfoSticker infoSticker = (InfoSticker) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEffectId(aLambdaS137S1100000_12.s0);
        infoSticker.setLayerWeight(10);
        PublishConfig publishConfig = ((LaunchConfig) aLambdaS137S1100000_12.l1).getPublishConfig();
        if (publishConfig != null) {
            pair = MemoriesBizKt.LIZLLL(publishConfig);
        } else {
            pair = new Pair<>(Float.valueOf(0.2f), Float.valueOf(0.8f));
        }
        infoSticker.setOffset(pair);
        infoSticker.setScale(1.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        StickersComposer stickers = (StickersComposer) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        stickers.setStickerItems((ArrayList) aLambdaS137S1100000_12.l1);
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(aLambdaS137S1100000_12.s0, DraftResourceType.STICKER));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        StickersComposer stickers = (StickersComposer) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        stickers.setStickerItems((ArrayList) aLambdaS137S1100000_12.l1);
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(aLambdaS137S1100000_12.s0, DraftResourceType.STICKER));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wyh xxxx notifyClickSkylight from is ");
        sb.append(aLambdaS137S1100000_12.s0);
        HashMap<String, String> map = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        HashMap<String, String> map2 = ((SkylightFolderRepository) aLambdaS137S1100000_12.l1).LIZIZ;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
        } else {
            map = map2;
        }
        iMKevaConfigLIZ.setSkylightFolderMap(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(((Ref.IntRef) aLambdaS137S1100000_12.l1).element);
        hashtagMarker.setEnd(((Ref.IntRef) aLambdaS137S1100000_12.l1).element + aLambdaS137S1100000_12.s0.length());
        hashtagMarker.setHashtag(aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVProcessService iAVProcessServiceProcessService = execute.abilityService().processService();
        String str = aLambdaS137S1100000_12.s0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aLambdaS137S1100000_12.l1;
        iAVProcessServiceProcessService.compressPhoto(str, 180, 320, new IAVProcessService.IProcessCallback<String>() { // from class: X.0JfS
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
            public final void finish(String str2) {
                taskCompletionSource.trySetResult(str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setHashtag(aLambdaS137S1100000_12.s0);
        hashtagMarker.setStart(((Ref.IntRef) aLambdaS137S1100000_12.l1).element);
        hashtagMarker.setEnd(((Ref.IntRef) aLambdaS137S1100000_12.l1).element + aLambdaS137S1100000_12.s0.length());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Task taskContinueWith;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Task taskWhenAllResult = Task.whenAllResult(ILocalLifeService.DefaultImpls.getCompressAndGetBase64Tasks$default(execute.localLifeService(), CollectionsKt__CollectionsKt.arrayListOf(aLambdaS137S1100000_12.s0), 0, 0, 6, null));
        if (taskWhenAllResult != null && (taskContinueWith = taskWhenAllResult.continueWith(new AContinuationS663S0100000_12((C0K5T) aLambdaS137S1100000_12.l1, 21))) != null) {
            taskContinueWith.waitForCompletion();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.landingStrategy(AFLambdaS365S0000000_12.get$arr$(575));
        publish.setText(publish.text(new ALambdaS137S1100000_12((InterfaceC519960KKp) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, 68)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.landingStrategy(AFLambdaS365S0000000_12.get$arr$(587));
        publish.text(new ALambdaS137S1100000_12((InterfaceC520450KMm) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, 71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IStoryService iStoryServiceStoryService = execute.storyService();
        Activity activity = (Activity) aLambdaS137S1100000_12.l1;
        Intrinsics.checkNotNull(activity);
        String str = aLambdaS137S1100000_12.s0;
        iStoryServiceStoryService.openRingToneRecord(activity, str, new ALambdaS55S1000000_4(str, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        StickersComposer stickers = (StickersComposer) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(aLambdaS137S1100000_12.s0, DraftResourceType.STICKER));
        stickers.setStickerItems((List) aLambdaS137S1100000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        Iterator it = ((List) aLambdaS137S1100000_12.l1).iterator();
        while (it.hasNext()) {
            infiniEditor.instance(new ALambdaS896S0100000_12((InputImageResource) it.next(), 871));
        }
        infiniEditor.music(new ALambdaS63S1000000_12(aLambdaS137S1100000_12.s0, 140));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        StickersComposer stickers = (StickersComposer) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(aLambdaS137S1100000_12.s0, DraftResourceType.STICKER));
        stickers.setStickerItems(((InfoStickerModel) aLambdaS137S1100000_12.l1).stickers);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        StickersComposer stickers = (StickersComposer) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(aLambdaS137S1100000_12.s0, DraftResourceType.STICKER));
        stickers.setStickerItems((List) aLambdaS137S1100000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        InteractInfo interactInfo = (InteractInfo) obj;
        Intrinsics.checkNotNullParameter(interactInfo, "$this$interactInfo");
        interactInfo.setEnable(true);
        VideoShareInfoStruct videoShareInfoStruct = new VideoShareInfoStruct();
        String str = aLambdaS137S1100000_12.s0;
        JSONObject jSONObject = (JSONObject) aLambdaS137S1100000_12.l1;
        videoShareInfoStruct.awemeId = str;
        String strOptString = jSONObject.optString("share_type");
        if (strOptString == null) {
            strOptString = "5";
        }
        videoShareInfoStruct.shareFromType = strOptString;
        videoShareInfoStruct.shareFromKey = str;
        String strOptString2 = jSONObject.optString("video_share_info_extra");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        videoShareInfoStruct.extra = strOptString2;
        interactInfo.setVideoShareInfo(videoShareInfoStruct);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        com.ss.android.ugc.aweme.services.composer.edit.InteractInfo interactInfo = (com.ss.android.ugc.aweme.services.composer.edit.InteractInfo) obj;
        Intrinsics.checkNotNullParameter(interactInfo, "$this$interactInfo");
        interactInfo.setEnable(true);
        VideoShareInfoStruct videoShareInfoStruct = new VideoShareInfoStruct();
        String str = aLambdaS137S1100000_12.s0;
        JSONObject jSONObject = (JSONObject) aLambdaS137S1100000_12.l1;
        videoShareInfoStruct.awemeId = str;
        String strOptString = jSONObject.optString("share_type");
        if (strOptString == null) {
            strOptString = "5";
        }
        videoShareInfoStruct.shareFromType = strOptString;
        videoShareInfoStruct.shareFromKey = str;
        String strOptString2 = jSONObject.optString("video_share_info_extra");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        videoShareInfoStruct.extra = strOptString2;
        interactInfo.setVideoShareInfo(videoShareInfoStruct);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        StickersComposer stickers = (StickersComposer) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(aLambdaS137S1100000_12.s0, DraftResourceType.STICKER));
        stickers.setStickerItems((List) aLambdaS137S1100000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        String enterFrom;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCategoryDa(50);
        bizData.setShootWay("milestone_popup");
        VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) aLambdaS137S1100000_12.l1;
        if (videoCommentPageParam != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        bizData.setEnterFrom(enterFrom);
        bizData.setCreationId(aLambdaS137S1100000_12.s0);
        bizData.setContentSource("upload");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        InteractStickerStruct flashMobSticker;
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        String str = aLambdaS137S1100000_12.s0;
        if (str != null) {
            infiniEditor.music(new ALambdaS63S1000000_12(str, 167));
        }
        Aweme aweme = ((C1343360kx9) ((InterfaceC542830LAo) aLambdaS137S1100000_12.l1)).LJJIJL;
        if (aweme != null && (flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme)) != null) {
            infiniEditor.globalStickers(new ALambdaS896S0100000_12(flashMobSticker, 1040));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((IMRecognizeSenseEditComponent) aLambdaS137S1100000_12.l1).h = System.currentTimeMillis();
        ThreadExtensionKt.LIZIZ(new ALambdaS141S1200000_12((IMRecognizeSenseEditComponent) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, it, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((IMRecognizeSenseEditComponent) aLambdaS137S1100000_12.l1).h = System.currentTimeMillis();
        ThreadExtensionKt.LIZIZ(new ALambdaS141S1200000_12((IMRecognizeSenseEditComponent) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, it, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        String landingSchema;
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.setCover(aLambdaS137S1100000_12.s0);
        PublishNoLandingStack publishNoLandingStack = ((CreationData) aLambdaS137S1100000_12.l1).getEditReportModel().getPublishNoLandingStack();
        if (publishNoLandingStack != null && (landingSchema = publishNoLandingStack.getLandingSchema()) != null) {
            publish.landingStrategy(new ALambdaS63S1000000_12(landingSchema, 173));
        }
        publish.setPermission(new Permission(PermissionType.CloseFriends, new ArrayList(), new ArrayList(), null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IAVProcessService iAVProcessServiceProcessService;
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            ((TaskCompletionSource) aLambdaS137S1100000_12.l1).trySetResult(aLambdaS137S1100000_12.s0);
        } else {
            if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                objM1875unboximpl = null;
            }
            IAbilityService iAbilityService = (IAbilityService) objM1875unboximpl;
            if (iAbilityService != null && (iAVProcessServiceProcessService = iAbilityService.processService()) != null) {
                String str = aLambdaS137S1100000_12.s0;
                final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aLambdaS137S1100000_12.l1;
                iAVProcessServiceProcessService.compressPhoto(str, 216, 384, new IAVProcessService.IProcessCallback<String>() { // from class: X.0JfP
                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
                    public final void finish(String str2) {
                        taskCompletionSource.trySetResult(str2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        IAVProcessService iAVProcessServiceProcessService;
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            ((TaskCompletionSource) aLambdaS137S1100000_12.l1).trySetResult(aLambdaS137S1100000_12.s0);
        } else {
            if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                objM1875unboximpl = null;
            }
            IAbilityService iAbilityService = (IAbilityService) objM1875unboximpl;
            if (iAbilityService != null && (iAVProcessServiceProcessService = iAbilityService.processService()) != null) {
                String str = aLambdaS137S1100000_12.s0;
                final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aLambdaS137S1100000_12.l1;
                iAVProcessServiceProcessService.compressPhoto(str, 216, 384, new IAVProcessService.IProcessCallback<String>() { // from class: X.0JfQ
                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
                    public final void finish(String str2) {
                        taskCompletionSource.trySetResult(str2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Pair pair;
        Throwable th = (Throwable) obj;
        if (th instanceof StatusCodeException) {
            StatusCodeException statusCodeException = (StatusCodeException) th;
            pair = new Pair(Integer.valueOf(statusCodeException.getCode()), statusCodeException.getMessage());
        } else {
            Intrinsics.checkNotNull(th);
            pair = new Pair(-1, ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        }
        DynamicToolsHelperKt.LJ(((Number) pair.getFirst()).intValue(), aLambdaS137S1100000_12.s0, (String) pair.getSecond());
        ((Function0) aLambdaS137S1100000_12.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) throws StatusCodeException {
        BaseResponse baseResponse = (BaseResponse) obj;
        String str = "empty message";
        if (baseResponse.getCode() == 0) {
            Object data = baseResponse.getData();
            if (data != null) {
                Function1 function1 = (Function1) aLambdaS137S1100000_12.l1;
                String str2 = aLambdaS137S1100000_12.s0;
                function1.invoke(data);
                DynamicToolsHelperKt.LJ(0, str2, baseResponse.getMessage());
                return Unit.INSTANCE;
            }
            int code = baseResponse.getCode();
            String message = baseResponse.getMessage();
            if (message != null) {
                str = message;
            }
            throw new StatusCodeException(code, str);
        }
        int code2 = baseResponse.getCode();
        String message2 = baseResponse.getMessage();
        if (message2 != null) {
            str = message2;
        }
        throw new StatusCodeException(code2, str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Pair pair;
        Throwable th = (Throwable) obj;
        if (th instanceof StatusCodeException) {
            StatusCodeException statusCodeException = (StatusCodeException) th;
            pair = new Pair(Integer.valueOf(statusCodeException.getCode()), statusCodeException.getMessage());
        } else {
            Intrinsics.checkNotNull(th);
            pair = new Pair(-1, ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str = (String) pair.getSecond();
        ((Function2) aLambdaS137S1100000_12.l1).invoke(Integer.valueOf(iIntValue), str);
        DynamicToolsHelperKt.LJ(iIntValue, aLambdaS137S1100000_12.s0, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = it.optString("error_msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadFileFailed, errorMsg: ");
        sb.append(strOptString);
        jSONObject.put("msg", StringBuilderCache.release(sb));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("tempFilePath", aLambdaS137S1100000_12.s0);
        jSONObject2.put("mediaType", UGCMonitor.TYPE_VIDEO);
        jSONObject.put("data", jSONObject2);
        ((HostUploadFileAbility) aLambdaS137S1100000_12.l1).getClass();
        IECSendJsEventCallBack iECSendJsEventCallBack = HostUploadFileAbility.LIZ;
        if (iECSendJsEventCallBack != null) {
            iECSendJsEventCallBack.sendJsEvent("ecUploadFileStatus", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = it.optString("error_msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadFileFailed, errorMsg: ");
        sb.append(strOptString);
        jSONObject.put("msg", StringBuilderCache.release(sb));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("tempFilePath", aLambdaS137S1100000_12.s0);
        jSONObject2.put("mediaType", UGCMonitor.TYPE_VIDEO);
        jSONObject.put("data", jSONObject2);
        ((C0KSE) aLambdaS137S1100000_12.l1).getClass();
        C0KSE.LIZIZ(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zBooleanValue = ((Boolean) it.getFirst()).booleanValue();
        Object second = it.getSecond();
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decryptVideo result : ");
        sb.append(((Boolean) it.getFirst()).booleanValue());
        sb.append(" error_msg : ");
        sb.append((String) it.getSecond());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("decryptVideo  checkFileExists ");
        sb2.append(C1900090zR6.LIZ(aLambdaS137S1100000_12.s0));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        ((Function1) aLambdaS137S1100000_12.l1).invoke(new Pair(Boolean.valueOf(zBooleanValue), second));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(((Ref.IntRef) aLambdaS137S1100000_12.l1).element);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(aLambdaS137S1100000_12.s0);
        hashtagMarker.setEnd(StringBuilderCache.release(sb).length() + hashtagMarker.getStart());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('#');
        sb2.append(aLambdaS137S1100000_12.s0);
        hashtagMarker.setHashtag(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        HashTagMarker hashtagMarker = (HashTagMarker) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(((Ref.IntRef) aLambdaS137S1100000_12.l1).element);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(aLambdaS137S1100000_12.s0);
        hashtagMarker.setEnd(StringBuilderCache.release(sb).length() + hashtagMarker.getStart());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('#');
        sb2.append(aLambdaS137S1100000_12.s0);
        hashtagMarker.setName(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(((C0KK3) aLambdaS137S1100000_12.l1).LIZJ);
        bizData.setEnterFrom(bizData.getEnterFrom());
        bizData.setCallbackBusinessId(aLambdaS137S1100000_12.s0);
        Map<String, String> coreTrackParams = bizData.getCoreTrackParams();
        C0KK3 c0kk3 = (C0KK3) aLambdaS137S1100000_12.l1;
        coreTrackParams.put("highlights_content_id", c0kk3.LJI);
        coreTrackParams.put("live_hashtag_name", c0kk3.LJIIIZ);
        coreTrackParams.put("live_streamer_id", c0kk3.LJ);
        coreTrackParams.put("room_id", c0kk3.LJII);
        coreTrackParams.put("author_id", c0kk3.LJIIIIZZ);
        coreTrackParams.put("is_live_comment_highlight", ProfileManager.VERSION);
        Map<String, String> createAwemeParams = bizData.getCreateAwemeParams();
        C0KK3 c0kk32 = (C0KK3) aLambdaS137S1100000_12.l1;
        createAwemeParams.put("highlights_content_id", c0kk32.LJI);
        createAwemeParams.put("live_streamer_id", c0kk32.LJ);
        createAwemeParams.put("room_id", c0kk32.LJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS896S0100000_12((C0KK3) aLambdaS137S1100000_12.l1, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12((C0KK3) aLambdaS137S1100000_12.l1, 518)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS137S1100000_12((C0KK3) aLambdaS137S1100000_12.l1, aLambdaS137S1100000_12.s0, 43)));
        creation.setFlowConfig(CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(482)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        InfiniComposerDSL infiniComposerDSL = new InfiniComposerDSL();
        List list = (List) aLambdaS137S1100000_12.l1;
        infiniComposerDSL.setShowType(EditorInstancesShowType.INSTANCES_TO_SINGLE_VIDEO);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            infiniComposerDSL.instance(new ALambdaS63S1000000_12((String) it.next(), 98));
        }
        creation.setInfiniEditor(infiniComposerDSL);
        BizDataDsl bizDataDsl = new BizDataDsl();
        String str = aLambdaS137S1100000_12.s0;
        bizDataDsl.setShootWay("cloud_album");
        bizDataDsl.setEnterFrom("cloud_album");
        bizDataDsl.setCreationId(str);
        bizDataDsl.setCallbackBusinessId(str);
        creation.setBizData(bizDataDsl);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", aLambdaS137S1100000_12.s0);
        creativeMobEvent.appendParam("enter_from", "media_choose_page");
        CheckMediaErr checkMediaErr = (CheckMediaErr) aLambdaS137S1100000_12.l1;
        if (checkMediaErr instanceof CheckMediaErr.MediaTooLarge) {
            creativeMobEvent.appendParam("error_code", "video_size");
            creativeMobEvent.appendParam("real_size", ((CheckMediaErr.MediaTooLarge) ((CheckMediaErr) aLambdaS137S1100000_12.l1)).getRealValue());
        } else if (checkMediaErr instanceof CheckMediaErr.VideoTooLong) {
            creativeMobEvent.appendParam("error_code", "video_length");
            creativeMobEvent.appendParam("real_length", ((CheckMediaErr.VideoTooLong) ((CheckMediaErr) aLambdaS137S1100000_12.l1)).getRealValue());
        } else if (checkMediaErr instanceof CheckMediaErr.OverStorage) {
            creativeMobEvent.appendParam("error_code", "exceed_storage");
        } else if (checkMediaErr instanceof CheckMediaErr.OverUploadCountLimit) {
            creativeMobEvent.appendParam("error_code", "exceed_max_upload_count");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        int i;
        Pair<Float, Float> pair;
        TextSticker textSticker = (TextSticker) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setText(aLambdaS137S1100000_12.s0);
        textSticker.setFontSize(18);
        textSticker.setEndTime(UserPublishActiveness.INVALID_VALUE);
        ImageUrlStruct imageUrlStruct = ((Memento) aLambdaS137S1100000_12.l1).getImageUrlStruct();
        int i2 = 0;
        if (imageUrlStruct != null) {
            i = imageUrlStruct.width;
        } else {
            i = 0;
        }
        ImageUrlStruct imageUrlStruct2 = ((Memento) aLambdaS137S1100000_12.l1).getImageUrlStruct();
        if (imageUrlStruct2 != null) {
            i2 = imageUrlStruct2.height;
        }
        if (i != 0 && i2 != 0) {
            float screenWidth = (ScreenUtils.getScreenWidth(C2317371Fga.LIZ) / i) * i2;
            pair = new Pair<>(Float.valueOf(0.5f), Float.valueOf(((0.835f * screenWidth) + ((ScreenUtils.getScreenHeight(C2317371Fga.LIZ) - screenWidth) / 2.0f)) / ScreenUtils.getScreenHeight(C2317371Fga.LIZ)));
        } else {
            pair = new Pair<>(Float.valueOf(0.5f), Float.valueOf(0.5f));
        }
        textSticker.setOffset(pair);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Pair<Integer, Integer> pair;
        float f;
        Canvas canvas = (Canvas) obj;
        Intrinsics.checkNotNullParameter(canvas, "$this$canvas");
        C0L7Z c0l7z = (C0L7Z) aLambdaS137S1100000_12.l1;
        if (c0l7z == null || (pair = c0l7z.LIZ) == null) {
            pair = new Pair<>(1080, 1920);
        }
        canvas.setSize(pair);
        C0L7Z c0l7z2 = (C0L7Z) aLambdaS137S1100000_12.l1;
        if (c0l7z2 != null) {
            f = c0l7z2.LIZIZ;
        } else {
            f = 1.0f;
        }
        canvas.setScale(Float.valueOf(f));
        canvas.setDuration(30000);
        canvas.segment(new ALambdaS63S1000000_12(aLambdaS137S1100000_12.s0, 102));
        canvas.interactInfo(AFLambdaS365S0000000_12.get$arr$(501));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ArrayList arrayList;
        StickersComposer stickers = (StickersComposer) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        List<StickerItemModel> stickerItems = stickers.getStickerItems();
        if (stickerItems != null && !stickerItems.isEmpty()) {
            List<StickerItemModel> stickerItems2 = stickers.getStickerItems();
            Intrinsics.checkNotNull(stickerItems2);
            arrayList = new ArrayList(stickerItems2);
        } else {
            arrayList = new ArrayList();
        }
        arrayList.add((StickerItemModel) aLambdaS137S1100000_12.l1);
        stickers.setStickerItems(arrayList);
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(aLambdaS137S1100000_12.s0, DraftResourceType.STICKER));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ArrayList arrayList;
        StickersComposer stickers = (StickersComposer) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        List<StickerItemModel> stickerItems = stickers.getStickerItems();
        if (stickerItems != null && !stickerItems.isEmpty()) {
            List<StickerItemModel> stickerItems2 = stickers.getStickerItems();
            Intrinsics.checkNotNull(stickerItems2);
            arrayList = new ArrayList(stickerItems2);
        } else {
            arrayList = new ArrayList();
        }
        arrayList.add((StickerItemModel) aLambdaS137S1100000_12.l1);
        stickers.setStickerItems(arrayList);
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(aLambdaS137S1100000_12.s0, DraftResourceType.STICKER));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        C0LJH resp = (C0LJH) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        C0LJG c0ljgLIZ = resp.LIZ();
        if (c0ljgLIZ != null) {
            String str = aLambdaS137S1100000_12.s0;
            C0LJF c0ljf = (C0LJF) aLambdaS137S1100000_12.l1;
            UploadImageConfig uploadImageConfig = new UploadImageConfig();
            STSAuthConfig sTSAuthConfig = new STSAuthConfig();
            sTSAuthConfig.setAccessKeyId(C1288300jWL.LIZ("open_ability_key", "open_ability_i_v", c0ljgLIZ.LIZ()));
            sTSAuthConfig.setSecretAccessKey(C1288300jWL.LIZ("open_ability_key", "open_ability_i_v", c0ljgLIZ.LIZIZ()));
            sTSAuthConfig.setSessionToken(C1288300jWL.LIZ("open_ability_key", "open_ability_i_v", c0ljgLIZ.LIZLLL()));
            sTSAuthConfig.setSpaceName(C1288300jWL.LIZ("open_ability_key", "open_ability_i_v", c0ljgLIZ.LIZJ()));
            uploadImageConfig.j = sTSAuthConfig;
            uploadImageConfig.c = C1288300jWL.LIZ("open_ability_key", "open_ability_i_v", c0ljgLIZ.LJ());
            ImageXUploadHelper.LIZIZ(uploadImageConfig, str, c0ljf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(((C543700LDx) aLambdaS137S1100000_12.l1).LIZJ);
        text.setBody(aLambdaS137S1100000_12.s0);
        ArrayList<C543620LDp> arrayList = ((C543700LDx) aLambdaS137S1100000_12.l1).LJ;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<C543620LDp> it = arrayList.iterator();
            while (it.hasNext()) {
                C543620LDp next = it.next();
                C543620LDp c543620LDp = next;
                if (c543620LDp.LIZIZ() && c543620LDp.LJ) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                text.mentionMarker(new ALambdaS896S0100000_12((C543620LDp) it2.next(), 635));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        AVPublishInfo aVPublishInfoLIZJ;
        List<C520490KMq> imageList;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (execute.draftService().queryDraft(1, aLambdaS137S1100000_12.s0) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PoiImageDownloadHelper.LJ());
            sb.append(File.separator);
            sb.append(C0KPX.LIZ(((C0KLO) aLambdaS137S1100000_12.l1).getContextProviderFactory()));
            String strRelease = StringBuilderCache.release(sb);
            if (FileUtils.LIZJ(strRelease) && (aVPublishInfoLIZJ = ((C0KLO) aLambdaS137S1100000_12.l1).LIZJ()) != null && (imageList = aVPublishInfoLIZJ.getImageList()) != null && !imageList.isEmpty()) {
                C0KLO c0klo = (C0KLO) aLambdaS137S1100000_12.l1;
                String str = aLambdaS137S1100000_12.s0;
                c0klo.getClass();
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS34S2100000_12(strRelease, c0klo, str, 12));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(((InterfaceC519960KKp) aLambdaS137S1100000_12.l1).getTitle());
        String str = aLambdaS137S1100000_12.s0;
        if (str != null) {
            InterfaceC519960KKp interfaceC519960KKp = (InterfaceC519960KKp) aLambdaS137S1100000_12.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(str);
            sb.append(interfaceC519960KKp.getTitle());
            text.setBody(StringBuilderCache.release(sb));
            text.setExtra(CollectionsKt__CollectionsKt.mutableListOf(new TextExtra(0, str.length() + 1, TextExtraType.TextExtraTypeHashTag, null, str, null)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(((InterfaceC520450KMm) aLambdaS137S1100000_12.l1).getRateContent());
        String str = aLambdaS137S1100000_12.s0;
        if (str != null) {
            InterfaceC520450KMm interfaceC520450KMm = (InterfaceC520450KMm) aLambdaS137S1100000_12.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(str);
            sb.append(interfaceC520450KMm.getRateContent());
            text.setBody(StringBuilderCache.release(sb));
            text.setExtra(CollectionsKt__CollectionsKt.mutableListOf(new TextExtra(0, str.length() + 1, TextExtraType.TextExtraTypeHashTag, null, str, null)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        String shootWay;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ILocalLifeService iLocalLifeServiceLocalLifeService = execute.localLifeService();
        String str = aLambdaS137S1100000_12.s0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        MobUtilsKt.LJJJ(eventMapBuilderNewBuilder, ((PoiAlbumBottomTabModule) aLambdaS137S1100000_12.l1).LIZJ());
        EditReportModel editReportModel = ((PoiAlbumBottomTabModule) aLambdaS137S1100000_12.l1).LIZJ().getEditReportModel();
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        iLocalLifeServiceLocalLifeService.reportCommentPicShow(str, mapBuilder);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        String shootWay;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ILocalLifeService iLocalLifeServiceLocalLifeService = execute.localLifeService();
        String str = aLambdaS137S1100000_12.s0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        MobUtilsKt.LJJJ(eventMapBuilderNewBuilder, ((PoiPhotoBottomTabModule) aLambdaS137S1100000_12.l1).LJFF());
        EditReportModel editReportModel = ((PoiPhotoBottomTabModule) aLambdaS137S1100000_12.l1).LJFF().getEditReportModel();
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        iLocalLifeServiceLocalLifeService.reportCommentPicShow(str, mapBuilder);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        CropActivity cropActivity = (CropActivity) aLambdaS137S1100000_12.l1;
        cropActivity.G = true;
        AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter = cropActivity.p;
        if (avatarStoryPublishClickPresenter != null) {
            ((Keva) avatarStoryPublishClickPresenter.LIZIZ.getValue()).storeBoolean("profile_keva_key_avatar_story_confirm_dialog_show", true);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((CropActivity) aLambdaS137S1100000_12.l1).k4());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_publish_show_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.CropActivity", "com.ss.android.ugc.aweme.profile.ui.CropActivity$showConfirmDialog$2", "invoke", "(Z)V", "0");
        if (NetworkUtils.isNetworkAvailable((CropActivity) aLambdaS137S1100000_12.l1)) {
            ((CropActivity) aLambdaS137S1100000_12.l1).v4(aLambdaS137S1100000_12.s0);
        } else {
            UIUtils.displayToast((CropActivity) aLambdaS137S1100000_12.l1, R.string.__res_0x7f11853d);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        AnchorDsl anchor = (AnchorDsl) obj;
        Intrinsics.checkNotNullParameter(anchor, "$this$anchor");
        PublishExtensionModel publishExtensionModelFromString = PublishExtensionModel.fromString(URLDecoder.decode(((Uri) aLambdaS137S1100000_12.l1).getQueryParameter(aLambdaS137S1100000_12.s0)));
        anchor.setId(publishExtensionModelFromString.anchorId);
        anchor.setContent(publishExtensionModelFromString.anchorContent);
        anchor.setType(publishExtensionModelFromString.anchorBusinessType);
        anchor.setAnchorUrlIcon(publishExtensionModelFromString.anchorIcon);
        anchor.setTag(publishExtensionModelFromString.anchorTag);
        anchor.setTitle(publishExtensionModelFromString.anchorTitle);
        anchor.setMpUrl(publishExtensionModelFromString.mpUrl);
        anchor.setOpenUrl(publishExtensionModelFromString.openUrl);
        anchor.setSource(Integer.valueOf(publishExtensionModelFromString.source));
        anchor.setWebUrl(publishExtensionModelFromString.webUrl);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.globalStickers(AFLambdaS365S0000000_12.get$arr$(187));
        if (aLambdaS137S1100000_12.s0.length() > 0) {
            infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS137S1100000_12.s0, 15));
        }
        Iterator it = ((List) aLambdaS137S1100000_12.l1).iterator();
        while (it.hasNext()) {
            infiniEditor.instance(new ALambdaS63S1000000_12((String) it.next(), 17));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera(CreationDslKt.camera(AFLambdaS365S0000000_12.get$arr$(736)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(738)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS63S1000000_12(aLambdaS137S1100000_12.s0, 137)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS365S0000000_12.get$arr$(740)));
        creation.setFlowConfig(CreationDslKt.flowConfig(new ALambdaS896S0100000_12((Context) aLambdaS137S1100000_12.l1, 841)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS137S1100000_12.l1;
        if (shortVideoContext == null || (str = shortVideoContext.C1) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS137S1100000_12.l1;
        if (shortVideoContext2 == null || (str2 = shortVideoContext2.F) == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        creativeMobEvent.appendParam("click_area", aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS137S1100000_12.l1;
        if (shortVideoContext == null || (str = shortVideoContext.C1) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS137S1100000_12.l1;
        if (shortVideoContext2 == null || (str2 = shortVideoContext2.F) == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        creativeMobEvent.appendParam("click_area", aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS137S1100000_12.l1;
        if (shortVideoContext == null || (str = shortVideoContext.C1) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS137S1100000_12.l1;
        if (shortVideoContext2 == null || (str2 = shortVideoContext2.F) == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        creativeMobEvent.appendParam("click_area", aLambdaS137S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        String enterMethod;
        String enterFrom;
        ImShootBaseData baseData;
        ImShootBaseData baseData2;
        ImShootBaseData baseData3;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS137S1100000_12.s0);
        InfiniIMShareModel infiniIMShareModel = (InfiniIMShareModel) aLambdaS137S1100000_12.l1;
        if (infiniIMShareModel != null) {
            IMStartEditPageParam startEditPageParam = infiniIMShareModel.getStartEditPageParam();
            String imEntrance = null;
            if (startEditPageParam != null && (baseData3 = startEditPageParam.getBaseData()) != null) {
                enterMethod = baseData3.getEnterMethod();
            } else {
                enterMethod = null;
            }
            bizData.setEnterMethod(enterMethod);
            IMStartEditPageParam startEditPageParam2 = infiniIMShareModel.getStartEditPageParam();
            if (startEditPageParam2 != null && (baseData2 = startEditPageParam2.getBaseData()) != null) {
                enterFrom = baseData2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            bizData.setShootEnterFrom(enterFrom);
            IMStartEditPageParam startEditPageParam3 = infiniIMShareModel.getStartEditPageParam();
            if (startEditPageParam3 != null && (baseData = startEditPageParam3.getBaseData()) != null) {
                imEntrance = baseData.getImEntrance();
            }
            bizData.setShootEnterMethod(imEntrance);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(PassDataType.IM_SHARE, infiniIMShareModel);
            bizData.setComposerPassData(linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.setCreationId(((PublishPresenter) aLambdaS137S1100000_12.l1).p);
        videoComposer.setStory(false);
        videoComposer.setLandingBack(false);
        videoComposer.setNotSaveDraft(true);
        videoComposer.setDisableSaveLocal(true);
        videoComposer.m963import(new ALambdaS63S1000000_12(aLambdaS137S1100000_12.s0, 162));
        videoComposer.music(new ALambdaS896S0100000_12((PublishPresenter) aLambdaS137S1100000_12.l1, 956));
        videoComposer.bizData(AFLambdaS365S0000000_12.get$arr$(851));
        videoComposer.publishConfig(AFLambdaS365S0000000_12.get$arr$(853));
        videoComposer.mob(AFLambdaS365S0000000_12.get$arr$(854));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "draft_play_page");
        creativeMobEvent.appendParam("creation_id", aLambdaS137S1100000_12.s0);
        creativeMobEvent.appendParam("enter_method", "draft_again");
        creativeMobEvent.appendParam("shoot_way", "draft_again");
        creativeMobEvent.appendParam("music_id", ((C757990Tha) aLambdaS137S1100000_12.l1).LIZ.LIZIZ);
        creativeMobEvent.appendParam("is_ui_shoot", Boolean.FALSE);
        creativeMobEvent.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setImageTemplateSticker(Boolean.TRUE);
        bizData.setEnterFrom(aLambdaS137S1100000_12.s0);
        String str = ((C1343360kx9) ((InterfaceC542830LAo) aLambdaS137S1100000_12.l1)).LJIIJJI;
        if (str == null || str.length() <= 0) {
            str = "resue_sticker";
        }
        bizData.setShootWay(str);
        bizData.setShootEnterFrom(((C1343360kx9) ((InterfaceC542830LAo) aLambdaS137S1100000_12.l1)).LJJIJL());
        bizData.setShootPreviousPage(((C1343360kx9) ((InterfaceC542830LAo) aLambdaS137S1100000_12.l1)).LJJJ);
        bizData.activity(new ALambdaS896S0100000_12((InterfaceC542830LAo) aLambdaS137S1100000_12.l1, 1041));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) throws JSONException {
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        jSONObject.put("msg", "UploadFileSuccess");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("tempFilePath", aLambdaS137S1100000_12.s0);
        jSONObject2.put("mediaType", UGCMonitor.TYPE_VIDEO);
        jSONObject2.put("videoId", json.optString("video_id", ""));
        jSONObject2.put("coverURL", json.optString("cover_uri", ""));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("width", json.optInt("video_width", 0));
        jSONObject3.put("height", json.optInt("video_height", 0));
        jSONObject3.put("duration", json.optInt("duration", 0));
        jSONObject2.put("videoMediaInfo", jSONObject3);
        jSONObject.put("data", jSONObject2);
        ((HostUploadFileAbility) aLambdaS137S1100000_12.l1).getClass();
        IECSendJsEventCallBack iECSendJsEventCallBack = HostUploadFileAbility.LIZ;
        if (iECSendJsEventCallBack != null) {
            iECSendJsEventCallBack.sendJsEvent("ecUploadFileStatus", jSONObject);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS137S1100000_12 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerUploadResponse r6 = (com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerUploadResponse) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r4 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.RECOGNIZE_SENSE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " anwer "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r4, r0, r3)
            java.lang.Object r1 = r5.l1
            com.bytedance.im.mangguo.answer.IMGuessFacialFragment r1 = (com.bytedance.im.mangguo.answer.IMGuessFacialFragment) r1
            r0 = 100
            r1.updateProgress(r0)
            int r1 = r6.status_code
            r0 = 3008(0xbc0, float:4.215E-42)
            if (r1 != r0) goto L5b
            java.lang.Object r0 = r5.l1
            com.bytedance.im.mangguo.answer.IMGuessFacialFragment r0 = (com.bytedance.im.mangguo.answer.IMGuessFacialFragment) r0
            android.content.Context r2 = r0.getContext()
            java.lang.Object r0 = r5.l1
            com.bytedance.im.mangguo.answer.IMGuessFacialFragment r0 = (com.bytedance.im.mangguo.answer.IMGuessFacialFragment) r0
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L45
            r0 = 2131836688(0x7f113f10, float:1.930655E38)
            java.lang.String r3 = r1.getString(r0)
        L45:
            r1 = 0
            r0 = 12
            X.C1745020vOz.LJIIIIZZ(r2, r3, r1, r0)
            java.lang.Object r0 = r5.l1
            com.bytedance.im.mangguo.answer.IMGuessFacialFragment r0 = (com.bytedance.im.mangguo.answer.IMGuessFacialFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L58
            r0.finish()
        L58:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5b:
            java.lang.Integer r2 = r6.LJJLIIIJLJLI()
            com.ss.android.ugc.aweme.im.service.model.ExerciseStatusEnum r0 = com.ss.android.ugc.aweme.im.service.model.ExerciseStatusEnum.ExerciseStatusDelete
            int r1 = r0.getValue()
            if (r2 == 0) goto L6d
            int r0 = r2.intValue()
            if (r0 == r1) goto L7f
        L6d:
            java.lang.Integer r2 = r6.LJJLIIIJLJLI()
            com.ss.android.ugc.aweme.im.service.model.ExerciseStatusEnum r0 = com.ss.android.ugc.aweme.im.service.model.ExerciseStatusEnum.ExerciseStatusExpired
            int r1 = r0.getValue()
            if (r2 == 0) goto L90
            int r0 = r2.intValue()
            if (r0 != r1) goto L90
        L7f:
            java.lang.Object r2 = r5.l1
            com.bytedance.im.mangguo.answer.IMGuessFacialFragment r2 = (com.bytedance.im.mangguo.answer.IMGuessFacialFragment) r2
            kotlin.jvm.internal.ALambdaS843S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS843S0100000_12
            r0 = 21
            r1.<init>(r2, r0)
            java.lang.String r0 = "IMGuessFacialFragment-showExerciseInvalidDialog"
            X.C693502gU.LIZ(r0, r1)
            goto L58
        L90:
            int r0 = r6.status_code
            if (r0 != 0) goto La6
            java.lang.Object r3 = r5.l1
            com.bytedance.im.mangguo.answer.IMGuessFacialFragment r3 = (com.bytedance.im.mangguo.answer.IMGuessFacialFragment) r3
            kotlin.jvm.internal.ALambdaS141S1200000_12 r2 = new kotlin.jvm.internal.ALambdaS141S1200000_12
            java.lang.String r1 = r5.s0
            r0 = 2
            r2.<init>(r3, r1, r6, r0)
            java.lang.String r0 = "IMGuessFacialFragment-openIMHunterPage"
            X.C693502gU.LIZ(r0, r2)
            goto L58
        La6:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " answer error code =  "
            r1.append(r0)
            int r0 = r6.status_code
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r4, r0, r3)
            java.lang.Object r0 = r5.l1
            com.bytedance.im.mangguo.answer.IMGuessFacialFragment r0 = (com.bytedance.im.mangguo.answer.IMGuessFacialFragment) r0
            com.bytedance.im.mangguo.answer.IMGuessFacialFragment.XV(r0)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS137S1100000_12.invoke$2(kotlin.jvm.internal.ALambdaS137S1100000_12, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) throws IOException {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        UploadCompressImageHelper uploadCompressImageHelper = (UploadCompressImageHelper) aLambdaS137S1100000_12.l1;
        File file = new File(it);
        uploadCompressImageHelper.getClass();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            FileInputStream fileInputStream = new FileInputStream(file);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
            fileInputStream.close();
            if (options.outWidth > 0 && options.outHeight > 0) {
                int i = 1;
                while (true) {
                    int i2 = options.outWidth;
                    if (i2 < 1080) {
                        break;
                    }
                    options.outWidth = i2 / 2;
                    options.outHeight /= 2;
                    i *= 2;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i;
                options2.inPurgeable = true;
                options2.inPreferredConfig = Bitmap.Config.RGB_565;
                FileInputStream fileInputStream2 = new FileInputStream(file);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream2, null, options2);
                fileInputStream2.close();
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.up.upl32", "decbit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        UploadCompressImageHelper uploadCompressImageHelper2 = (UploadCompressImageHelper) aLambdaS137S1100000_12.l1;
        String str = aLambdaS137S1100000_12.s0;
        uploadCompressImageHelper2.getClass();
        Bitmap bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, BitmapUtils.readPictureDegree(str));
        Intrinsics.checkNotNullExpressionValue(bitmapRotateBitmap, "rotateBitmap(...)");
        return bitmapRotateBitmap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        Text text = (Text) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(aLambdaS137S1100000_12.s0);
        NaviPublishMediaInfo naviPublishMediaInfo = ProfileNaviServiceHelper.LIZ;
        NaviPublishMediaInfo naviPublishMediaInfo2 = (NaviPublishMediaInfo) aLambdaS137S1100000_12.l1;
        Ref.IntRef intRef = new Ref.IntRef();
        Iterator it = ((ArrayList) ProfileNaviServiceHelper.LIZJ(naviPublishMediaInfo2)).iterator();
        while (it.hasNext()) {
            PublishMentionUser publishMentionUser = (PublishMentionUser) it.next();
            if (publishMentionUser.getOtherUserNickname() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                text.mentionMarker(new ALambdaS485S0200000_12(intRef, publishMentionUser, 151));
                int i = intRef.element;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(publishMentionUser.getOtherUserNickname());
                sb.append(' ');
                intRef.element = i + StringBuilderCache.release(sb).length();
            }
        }
        Iterator it2 = ((ArrayList) ProfileNaviServiceHelper.LIZIZ(naviPublishMediaInfo2)).iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (!StringsKt__StringsKt.isBlank(str)) {
                text.hashtagMarker(new ALambdaS137S1100000_12(intRef, str, 42));
                int i2 = intRef.element;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                sb2.append(str);
                intRef.element = i2 + StringBuilderCache.release(sb2).length();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS137S1100000_12 aLambdaS137S1100000_12, Object obj) {
        final C504940JkP c504940JkPLIZIZ;
        Boolean boolValueOf;
        Long lValueOf;
        C1855820yHh c1855820yHh = (C1855820yHh) obj;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(aLambdaS137S1100000_12.s0);
        if (conversationLJII != null) {
            if (c1855820yHh != null) {
                c504940JkPLIZIZ = c1855820yHh.LIZIZ();
            } else {
                c504940JkPLIZIZ = null;
            }
            boolean zLJIILJJIL = C1855070yGU.LIZIZ.ui().LIZIZ().LJIILJJIL(aLambdaS137S1100000_12.s0, ConversationExtKt.LLIFFJFJJ(aLambdaS137S1100000_12.s0));
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("incentive chat refresh, setRefreshStatusTimer, conversationId = ");
            sb.append(aLambdaS137S1100000_12.s0);
            sb.append(", isGroup = ");
            sb.append(ConversationExtKt.LLIFFJFJJ(aLambdaS137S1100000_12.s0));
            sb.append(", activationStatus=");
            if (c504940JkPLIZIZ != null) {
                boolValueOf = Boolean.valueOf(c504940JkPLIZIZ.LIZIZ());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(", hasInactivateStyle=");
            sb.append(zLJIILJJIL);
            sb.append(", terminateTime=");
            if (c504940JkPLIZIZ != null) {
                lValueOf = Long.valueOf(c504940JkPLIZIZ.LIZJ());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", getServerTime=");
            sb.append(C581710Mkw.LIZ());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (c504940JkPLIZIZ != null && c504940JkPLIZIZ.LIZIZ() && zLJIILJJIL && c504940JkPLIZIZ.LIZJ() - C581710Mkw.LIZ() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("incentive chat refresh, setRefreshStatusTimer, set timer, conversationId=");
                sb2.append(aLambdaS137S1100000_12.s0);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                if (QmiHandler.hasMessages2((Handler) ((IncentiveChatRefreshTask) aLambdaS137S1100000_12.l1).d.getValue(), conversationLJII.hashCode())) {
                    QmiHandler.removeMessages2((Handler) ((IncentiveChatRefreshTask) aLambdaS137S1100000_12.l1).d.getValue(), conversationLJII.hashCode());
                }
                Handler handler = (Handler) ((IncentiveChatRefreshTask) aLambdaS137S1100000_12.l1).d.getValue();
                Handler handler2 = (Handler) ((IncentiveChatRefreshTask) aLambdaS137S1100000_12.l1).d.getValue();
                final String str = aLambdaS137S1100000_12.s0;
                final IncentiveChatRefreshTask incentiveChatRefreshTask = (IncentiveChatRefreshTask) aLambdaS137S1100000_12.l1;
                Message messageObtain = Message.obtain(handler2, new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.IncentiveChatRefreshTask$setRefreshStatusTimer$1$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt.LIZ(new ALambdaS141S1200000_12(str, c504940JkPLIZIZ, incentiveChatRefreshTask, 8));
                    }
                });
                messageObtain.what = conversationLJII.hashCode();
                handler.sendMessageDelayed(messageObtain, RangesKt___RangesKt.coerceAtLeast(c504940JkPLIZIZ.LIZJ() - C581710Mkw.LIZ(), 0L));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x01df, code lost:
    
        if (r11 == null) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028f  */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Object[], kotlin.Pair[]] */
    /* JADX WARN: Type inference failed for: r0v45, types: [java.lang.Object[], kotlin.Pair[]] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v3, types: [com.ss.android.ugc.aweme.mediachoose.helper.MediaModel] */
    /* JADX WARN: Type inference failed for: r14v5, types: [com.ss.android.ugc.aweme.mediachoose.helper.MediaModel] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9, types: [com.ss.android.ugc.aweme.mediachoose.helper.MediaModel] */
    /* JADX WARN: Type inference failed for: r2v0, types: [org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS137S1100000_12 r24, java.lang.Object r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS137S1100000_12.invoke$13(kotlin.jvm.internal.ALambdaS137S1100000_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(IMRecognizeSenseEntryData iMRecognizeSenseEntryData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMRecognizeSenseEntryData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(Function0 function0, Function0<Unit> function02, String str) {
        super(1);
        this.$t = str;
        this.l1 = function0;
        this.s0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(C0L7Z c0l7z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0l7z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(C0K3V c0k3v, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0k3v;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(EcVideoInfoStatus ecVideoInfoStatus, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = ecVideoInfoStatus;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S1100000_12(ArrayList arrayList, ArrayList<StickerItemModel> arrayList2, String str) {
        super(1);
        this.$t = str;
        this.l1 = arrayList;
        this.s0 = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(Ref.IntRef intRef, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S1100000_12(GeneralPostServiceImpl generalPostServiceImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = generalPostServiceImpl;
        this.s0 = str;
    }
}
