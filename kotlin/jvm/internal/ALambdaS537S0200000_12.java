package kotlin.jvm.internal;

import X.AsyncTaskC522960KWd;
import X.C0I8P;
import X.C0I8Q;
import X.C0JX2;
import X.C0K3V;
import X.C0K3X;
import X.C0K6F;
import X.C0KT7;
import X.C0KWH;
import X.C0KWQ;
import X.C0KX3;
import X.C0LAZ;
import X.C0LFF;
import X.C0LGG;
import X.C0RZF;
import X.C0SDQ;
import X.C0XA1;
import X.C0XAQ;
import X.C1403505Uo;
import X.C1754050vdY;
import X.C1859830yOA;
import X.C1861990yRe;
import X.C1865790yXm;
import X.C1868270ybm;
import X.C1DRD;
import X.C424410Gdo;
import X.C424420Gdp;
import X.C432070GqA;
import X.C490310J4o;
import X.C490390J4w;
import X.C501180JeL;
import X.C502030Jfi;
import X.C503770JiW;
import X.C513590JyM;
import X.C522140KSz;
import X.C527610Kfs;
import X.C528010KgW;
import X.C528780Khl;
import X.C528800Khn;
import X.C533880Kpz;
import X.C538260Kx3;
import X.C538320Kx9;
import X.C538480KxP;
import X.C539330Kym;
import X.C539340Kyn;
import X.C543080LBn;
import X.C739390Ssg;
import X.C755690Tds;
import X.C756900Tfp;
import X.C947440aeZ;
import X.InterfaceC1395760mJf;
import X.InterfaceC490340J4r;
import X.InterfaceC515960K5f;
import X.InterfaceC516130K5w;
import X.InterfaceC516150K5y;
import X.InterfaceC534590Kr8;
import X.InterfaceC568000M9j;
import X.InterfaceC676920Qa7;
import X.InterfaceC679930Qey;
import Y.ACListenerS535S0100000_6;
import Y.AComparatorS796S0100000_12;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.monitor.ActivityLeakChecker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.ies.ugc.aweme.tempo.impl.bridge.ShowActionSheetBridge;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.manager.TimonMediaInternal;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent;
import com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent$onCreate$listener$1;
import com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi;
import com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$onCreate$listener$1;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.cache.AbsLocalCache;
import com.ss.android.ugc.aweme.cache.LocalUrlModel;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod;
import com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl;
import com.ss.android.ugc.aweme.im.ShootTogetherPageText;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.fold.FoldSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.ReadStateRefreshTask;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.TimeUpdateTask;
import com.ss.android.ugc.aweme.im.sdk.view.ImBottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellSession;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAlbumComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.AlbumType;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcAlbumChoosePanel;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.message.aigc.UnifyAIGCEffectProcessorImpl;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareRespHelper;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance;
import com.ss.android.ugc.aweme.services.SaveSingleImageToLocalPublishEntrance;
import com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance;
import com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService;
import com.ss.android.ugc.aweme.services.video.VideoCoverServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.util.ComposerMobUtilKt;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.channel.EffectAsyncTaskResolver;
import com.ss.android.ugc.aweme.task.SyntheticImageTask;
import com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchHistoryLastDelegate;
import com.ss.android.ugc.aweme.tools.evaluation.VQEvaluationUtils;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateBaseCustomInfoProvider;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateUserInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationModel;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationSourceModel;
import com.ss.android.ugc.aweme.xbridge.utils.features.BDXTakeVideoFeature;
import com.ss.android.ugc.aweme.xbridge.utils.features.XTakeVideoFeature;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.pendant.atom.impl.BasePageService;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS537S0200000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(C502030Jfi c502030Jfi, VEImagePublishEditPresenter vEImagePublishEditPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c502030Jfi;
        this.l1 = vEImagePublishEditPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(C502030Jfi c502030Jfi, C502030Jfi c502030Jfi2, List<C0SDQ> list) {
        super(0);
        this.$t = list;
        this.l0 = c502030Jfi;
        this.l1 = c502030Jfi2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(C0KWQ c0kwq, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0kwq;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(C0KX3 c0kx3, C0KWH c0kwh, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0kx3;
        this.l0 = c0kwh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(C533880Kpz c533880Kpz, C539330Kym c539330Kym, int i) {
        super(0);
        this.$t = i;
        this.l0 = c533880Kpz;
        this.l1 = c539330Kym;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(C539330Kym c539330Kym, C539340Kyn c539340Kyn, int i) {
        super(0);
        this.$t = i;
        this.l1 = c539330Kym;
        this.l0 = c539340Kyn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(C539330Kym c539330Kym, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c539330Kym;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(C0XAQ c0xaq, C0XAQ c0xaq2, Continuation<? super Bitmap> continuation) {
        super(0);
        this.$t = continuation;
        this.l1 = c0xaq;
        this.l0 = c0xaq2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Activity activity, C538320Kx9 c538320Kx9, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = c538320Kx9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Activity activity, C0LGG c0lgg, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = c0lgg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Activity activity, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Activity activity, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Activity activity, OpenShareResult openShareResult, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = openShareResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Context context, InterfaceC516130K5w interfaceC516130K5w, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = interfaceC516130K5w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Context context, InterfaceC516150K5y interfaceC516150K5y, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = interfaceC516150K5y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Context context, C0K6F c0k6f, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c0k6f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Context context, RouteIntent routeIntent, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = routeIntent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(View view, TeenSearchHistoryLastDelegate.TeenSearchHistoryLastViewHolder teenSearchHistoryLastViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = teenSearchHistoryLastViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(FragmentActivity fragmentActivity, BasePageService basePageService, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = basePageService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(LifecycleOwner lifecycleOwner, CreationData creationData, int i) {
        super(0);
        this.$t = i;
        this.l1 = lifecycleOwner;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(FunctionToken functionToken, ShowActionSheetBridge showActionSheetBridge, int i) {
        super(0);
        this.$t = i;
        this.l0 = functionToken;
        this.l1 = showActionSheetBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(AlbumLivePhotoLogicComponent albumLivePhotoLogicComponent, AlbumLivePhotoLogicComponent$onCreate$listener$1 albumLivePhotoLogicComponent$onCreate$listener$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = albumLivePhotoLogicComponent;
        this.l1 = albumLivePhotoLogicComponent$onCreate$listener$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(AlbumLivePhotoLogicComponent albumLivePhotoLogicComponent, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l1 = albumLivePhotoLogicComponent;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(DowngradeAlbumLivePhotoApi downgradeAlbumLivePhotoApi, DowngradeAlbumLivePhotoApi$onCreate$listener$1 downgradeAlbumLivePhotoApi$onCreate$listener$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = downgradeAlbumLivePhotoApi;
        this.l1 = downgradeAlbumLivePhotoApi$onCreate$listener$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(DowngradeAlbumLivePhotoApi downgradeAlbumLivePhotoApi, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l1 = downgradeAlbumLivePhotoApi;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(MediaCheckHelper mediaCheckHelper, C0K3V c0k3v, int i) {
        super(0);
        this.$t = i;
        this.l1 = mediaCheckHelper;
        this.l0 = c0k3v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(AbsLocalCache absLocalCache, LocalUrlModel localUrlModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = absLocalCache;
        this.l0 = localUrlModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(MomentMemoryManager momentMemoryManager, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = momentMemoryManager;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(ShareContext shareContext, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = shareContext;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(AwemeDraft awemeDraft, AwemeDraft awemeDraft2, IAVInfoService.IGetInfoCallback<Bitmap> iGetInfoCallback) {
        super(0);
        this.$t = iGetInfoCallback;
        this.l1 = awemeDraft;
        this.l0 = awemeDraft2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(UploadBusinessLicenseBulletMethod uploadBusinessLicenseBulletMethod, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = uploadBusinessLicenseBulletMethod;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(UploadBusinessLicenseMethod uploadBusinessLicenseMethod, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = uploadBusinessLicenseMethod;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(GeneralPostServiceImpl generalPostServiceImpl, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = generalPostServiceImpl;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(FoldSessionListLogic foldSessionListLogic, FoldSessionListLogic foldSessionListLogic2, List<? extends SessionInteract> list) {
        super(0);
        this.$t = list;
        this.l1 = foldSessionListLogic;
        this.l0 = foldSessionListLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(LabelTabSessionListLogic labelTabSessionListLogic, TraceLog traceLog, int i) {
        super(0);
        this.$t = i;
        this.l1 = labelTabSessionListLogic;
        this.l0 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(LabelTabSessionListLogic labelTabSessionListLogic, LabelTabSessionListLogic labelTabSessionListLogic2, ConcurrentHashMap<String, MessageReadStatusModel> concurrentHashMap) {
        super(0);
        this.$t = concurrentHashMap;
        this.l1 = labelTabSessionListLogic;
        this.l0 = labelTabSessionListLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(SessionListLogic sessionListLogic, C503770JiW c503770JiW, int i) {
        super(0);
        this.$t = i;
        this.l1 = sessionListLogic;
        this.l0 = c503770JiW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(SessionListLogic sessionListLogic, TraceLog traceLog, int i) {
        super(0);
        this.$t = i;
        this.l1 = sessionListLogic;
        this.l0 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(SessionListLogic sessionListLogic, SessionListLogic sessionListLogic2, List<? extends SessionInteract> list) {
        super(0);
        this.$t = list;
        this.l1 = sessionListLogic;
        this.l0 = sessionListLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(ReadStateRefreshTask readStateRefreshTask, ReadStateRefreshTask readStateRefreshTask2, ConcurrentHashMap<String, MessageReadStatusModel> concurrentHashMap) {
        super(0);
        this.$t = concurrentHashMap;
        this.l1 = readStateRefreshTask;
        this.l0 = readStateRefreshTask2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(WorkBenchCellSession workBenchCellSession, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = workBenchCellSession;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(AsyncQuery asyncQuery, CharSequence charSequence, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = charSequence;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(EcAlbumComponent ecAlbumComponent, EcAlbumComponent ecAlbumComponent2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = ecAlbumComponent;
        this.l0 = ecAlbumComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(EcAssetDownloadComponent ecAssetDownloadComponent, EcAssetDownloadComponent ecAssetDownloadComponent2, List<C528800Khn> list) {
        super(0);
        this.$t = list;
        this.l1 = ecAssetDownloadComponent;
        this.l0 = ecAssetDownloadComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(EcAssetListScene ecAssetListScene, EcAssetListScene ecAssetListScene2, List<C528780Khl> list) {
        super(0);
        this.$t = list;
        this.l1 = ecAssetListScene;
        this.l0 = ecAssetListScene2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(EcMediaChooseActivity ecMediaChooseActivity, EcMediaChooseActivity ecMediaChooseActivity2, Pair<Long, String> pair) {
        super(0);
        this.$t = pair;
        this.l1 = ecMediaChooseActivity;
        this.l0 = ecMediaChooseActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(EcMediaChooseActivity ecMediaChooseActivity, EcMediaChooseActivity ecMediaChooseActivity2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = ecMediaChooseActivity;
        this.l0 = ecMediaChooseActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(MvCreateVideoData mvCreateVideoData, MvCreateVideoData mvCreateVideoData2, ArrayList<MvSourceItemInfo> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l0 = mvCreateVideoData;
        this.l1 = mvCreateVideoData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(IMShareHandler iMShareHandler, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMShareHandler;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(OpenShareResult openShareResult, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = openShareResult;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(SaveSingleImageToLocalPublishEntrance saveSingleImageToLocalPublishEntrance, SaveSingleImageToLocalPublishEntrance saveSingleImageToLocalPublishEntrance2, C755690Tds<SynthetiseResult> c755690Tds) {
        super(0);
        this.$t = c755690Tds;
        this.l1 = saveSingleImageToLocalPublishEntrance;
        this.l0 = saveSingleImageToLocalPublishEntrance2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance, SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance2, C755690Tds<SynthetiseResult> c755690Tds) {
        super(0);
        this.$t = c755690Tds;
        this.l1 = saveVideoToLocalPublishEntrance;
        this.l0 = saveVideoToLocalPublishEntrance2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance, Job job, int i) {
        super(0);
        this.$t = i;
        this.l1 = saveVideoToLocalPublishEntrance;
        this.l0 = job;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Creation creation, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = creation;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(IAVInfoService.IGetInfoCallback iGetInfoCallback, IAVInfoService.IGetInfoCallback<IAVProcessService.VideoInfo> iGetInfoCallback2, IAVProcessService.VideoInfo videoInfo) {
        super(0);
        this.$t = videoInfo;
        this.l0 = iGetInfoCallback;
        this.l1 = iGetInfoCallback2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(IAVInfoService.IGetInfoCallback iGetInfoCallback, IAVInfoService.IGetInfoCallback<int[]> iGetInfoCallback2, int[] iArr) {
        super(0);
        this.$t = iArr;
        this.l1 = iGetInfoCallback;
        this.l0 = iGetInfoCallback2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(EffectAsyncTaskResolver effectAsyncTaskResolver, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = effectAsyncTaskResolver;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(SyntheticImageTask syntheticImageTask, SyntheticImageTask syntheticImageTask2, List<C0SDQ> list) {
        super(0);
        this.$t = list;
        this.l1 = syntheticImageTask;
        this.l0 = syntheticImageTask2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent, C539340Kyn c539340Kyn, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMRecognizeSenseEditComponent;
        this.l0 = c539340Kyn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(BDXTakeVideoFeature bDXTakeVideoFeature, XChooseMediaParams xChooseMediaParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = bDXTakeVideoFeature;
        this.l0 = xChooseMediaParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(XTakeVideoFeature xTakeVideoFeature, C0KWH c0kwh, int i) {
        super(0);
        this.$t = i;
        this.l1 = xTakeVideoFeature;
        this.l0 = c0kwh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(ImageEditHelper imageEditHelper, ImageEditBean imageEditBean, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageEditHelper;
        this.l0 = imageEditBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(StickerContainerServiceImpl stickerContainerServiceImpl, LifecycleOwner lifecycleOwner, int i) {
        super(0);
        this.$t = i;
        this.l1 = stickerContainerServiceImpl;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(File file, UploadBusinessLicenseBulletMethod uploadBusinessLicenseBulletMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = file;
        this.l1 = uploadBusinessLicenseBulletMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(File file, UploadBusinessLicenseMethod uploadBusinessLicenseMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = file;
        this.l1 = uploadBusinessLicenseMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(WeakReference weakReference, WeakReference<Activity> weakReference2, ActivityLeakChecker activityLeakChecker) {
        super(0);
        this.$t = activityLeakChecker;
        this.l0 = weakReference;
        this.l1 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(List list, List<C528780Khl> list2, EcAlbumComponent ecAlbumComponent) {
        super(0);
        this.$t = ecAlbumComponent;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(List list, List<? extends InterfaceC568000M9j> list2, EcMediaChooseActivity ecMediaChooseActivity) {
        super(0);
        this.$t = ecMediaChooseActivity;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(List list, List<String> list2, IAVInfoService.IGetInfoCallback<List<Integer>> iGetInfoCallback) {
        super(0);
        this.$t = iGetInfoCallback;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(List list, List<String> list2, AVMusic aVMusic) {
        super(0);
        this.$t = aVMusic;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(List list, List<CharSequence> list2, CharSequence charSequence) {
        super(0);
        this.$t = charSequence;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Function0 function0, C538320Kx9 c538320Kx9, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
        this.l1 = c538320Kx9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Function0 function0, Function0<Unit> function02, Creation creation) {
        super(0);
        this.$t = creation;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Function1 function1, Function1<? super Conversation, Unit> function12, Conversation conversation) {
        super(0);
        this.$t = conversation;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Function1 function1, Function1<? super Integer, Unit> function12, IMError iMError) {
        super(0);
        this.$t = iMError;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Function1 function1, Function1<? super String, Unit> function12, Message message) {
        super(0);
        this.$t = message;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Function1 function1, Function1<? super Integer, Unit> function12, DownloadInfo downloadInfo) {
        super(0);
        this.$t = downloadInfo;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Function1 function1, Function1<? super List<FastShareTarget>, Unit> function12, CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList) {
        super(0);
        this.$t = copyOnWriteArrayList;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Function4 function4, Function4<? super String, ? super Long, ? super Integer, ? super String, Unit> function42, C0K3X c0k3x) {
        super(0);
        this.$t = c0k3x;
        this.l1 = function4;
        this.l0 = function42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Ref.LongRef longRef, TimeUpdateTask timeUpdateTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = longRef;
        this.l1 = timeUpdateTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Ref.ObjectRef objectRef, Ref.ObjectRef<Object> objectRef2, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Ref.ObjectRef objectRef, Ref.ObjectRef<Object> objectRef2, Ref.ObjectRef<Object> objectRef3) {
        super(0);
        this.$t = objectRef3;
        this.l1 = objectRef;
        this.l0 = objectRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((List) aLambdaS537S0200000_12.l1).remove((CharSequence) aLambdaS537S0200000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((AbsLocalCache) aLambdaS537S0200000_12.l1).LJIIIIZZ((LocalUrlModel) aLambdaS537S0200000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((UploadBusinessLicenseBulletMethod) aLambdaS537S0200000_12.l1).LIZJ((Activity) aLambdaS537S0200000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((UploadBusinessLicenseMethod) aLambdaS537S0200000_12.l1).LJIIIZ((Activity) aLambdaS537S0200000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((IAVInfoService.IGetInfoCallback) aLambdaS537S0200000_12.l1).finish((int[]) aLambdaS537S0200000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((IAVInfoService.IGetInfoCallback) aLambdaS537S0200000_12.l0).finish((IAVProcessService.VideoInfo) aLambdaS537S0200000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((Function1) aLambdaS537S0200000_12.l0).invoke((CopyOnWriteArrayList) aLambdaS537S0200000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((Function1) aLambdaS537S0200000_12.l1).invoke((Conversation) aLambdaS537S0200000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((Function1) aLambdaS537S0200000_12.l0).invoke(((ShareDataWrapService) aLambdaS537S0200000_12.l1).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((IMRecognizeSenseEditComponent) aLambdaS537S0200000_12.l1).k.setValue((C539340Kyn) aLambdaS537S0200000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Function0 function0;
        if (!((Ref.BooleanRef) aLambdaS537S0200000_12.l0).element && (function0 = (Function0) aLambdaS537S0200000_12.l1) != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Function1<List<C0SDQ>, Unit> function1 = ((C502030Jfi) aLambdaS537S0200000_12.l0).LIZJ;
        if (function1 != null) {
            function1.invoke((List) aLambdaS537S0200000_12.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        List list = (List) aLambdaS537S0200000_12.l1;
        String musicName = ((AVMusic) aLambdaS537S0200000_12.l0).musicName;
        Intrinsics.checkNotNullExpressionValue(musicName, "musicName");
        list.add(musicName);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        StickerContainerServiceImpl stickerContainerServiceImpl = (StickerContainerServiceImpl) aLambdaS537S0200000_12.l1;
        MutableLiveData<Integer> mutableLiveData = stickerContainerServiceImpl.LJI;
        if (mutableLiveData != null) {
            mutableLiveData.observe((LifecycleOwner) aLambdaS537S0200000_12.l0, new C513590JyM(new ALambdaS896S0100000_12(stickerContainerServiceImpl, 1125)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((FragmentActivity) aLambdaS537S0200000_12.l0).getLifecycle().addObserver((BasePageService) aLambdaS537S0200000_12.l1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        FunctionToken functionToken = (FunctionToken) aLambdaS537S0200000_12.l0;
        if (functionToken != null) {
            ((ShowActionSheetBridge) aLambdaS537S0200000_12.l1).LIZIZ(functionToken, "dismiss");
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        T t2 = ((Ref.ObjectRef) aLambdaS537S0200000_12.l1).element;
        if (t2 != 0) {
            C947440aeZ.LIZ(t2);
            ((Ref.ObjectRef) aLambdaS537S0200000_12.l1).element = null;
            ((Function1) aLambdaS537S0200000_12.l0).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((Function0) aLambdaS537S0200000_12.l0).invoke();
        ((C538320Kx9) aLambdaS537S0200000_12.l1).LIZ(ResultCode.RESULT_OK.getValue(), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((Function0) aLambdaS537S0200000_12.l0).invoke();
        ((C538320Kx9) aLambdaS537S0200000_12.l1).LIZ(ResultCode.RESULT_OK.getValue(), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        AlbumLivePhotoLogicComponent albumLivePhotoLogicComponent = (AlbumLivePhotoLogicComponent) aLambdaS537S0200000_12.l0;
        ((InterfaceC676920Qa7) albumLivePhotoLogicComponent.c.getValue(albumLivePhotoLogicComponent, AlbumLivePhotoLogicComponent.g[1])).O4().LIZIZ((AlbumLivePhotoLogicComponent$onCreate$listener$1) aLambdaS537S0200000_12.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, X.1GHp] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((Ref.ObjectRef) aLambdaS537S0200000_12.l1).element = C947440aeZ.LIZIZ(300, new ALambdaS843S0100000_12((Function1) aLambdaS537S0200000_12.l0, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        DowngradeAlbumLivePhotoApi downgradeAlbumLivePhotoApi = (DowngradeAlbumLivePhotoApi) aLambdaS537S0200000_12.l0;
        ((InterfaceC676920Qa7) downgradeAlbumLivePhotoApi.c.getValue(downgradeAlbumLivePhotoApi, DowngradeAlbumLivePhotoApi.h[1])).O4().LIZIZ((DowngradeAlbumLivePhotoApi$onCreate$listener$1) aLambdaS537S0200000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        MediaCheckHelper mediaCheckHelper = (MediaCheckHelper) aLambdaS537S0200000_12.l1;
        Context context = mediaCheckHelper.LIZ;
        int i = ((C0K3V) aLambdaS537S0200000_12.l0).LJ;
        AvAlbumModel avAlbumModel = mediaCheckHelper.LIZIZ;
        C1403505Uo.LIZIZ(context, i, (int) avAlbumModel.x1, (int) avAlbumModel.y1, avAlbumModel.a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        File file = (File) aLambdaS537S0200000_12.l0;
        final UploadBusinessLicenseBulletMethod uploadBusinessLicenseBulletMethod = (UploadBusinessLicenseBulletMethod) aLambdaS537S0200000_12.l1;
        C0I8P.LIZ(file, new C0I8Q() { // from class: X.0KmP
            @Override // X.C0I8Q
            public final void t0() throws JSONException {
                UploadBusinessLicenseBulletMethod uploadBusinessLicenseBulletMethod2 = uploadBusinessLicenseBulletMethod;
                uploadBusinessLicenseBulletMethod2.LJI("image", uploadBusinessLicenseBulletMethod2.LIZIZ(0, "", ""));
            }

            @Override // X.C0I8Q
            public final void u0(final String filedId, final String ticketUrl) {
                Intrinsics.checkNotNullParameter(filedId, "filedId");
                Intrinsics.checkNotNullParameter(ticketUrl, "ticketUrl");
                CompositeDisposable compositeDisposable = uploadBusinessLicenseBulletMethod.n;
                if (compositeDisposable != null && compositeDisposable.isDisposed()) {
                    return;
                }
                CompositeDisposable compositeDisposable2 = uploadBusinessLicenseBulletMethod.n;
                if (compositeDisposable2 != null) {
                    compositeDisposable2.dispose();
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "UploadBusinessLicenseBulletMethod$postSensitiveData$1$1_onUploadSuccess");
                final UploadBusinessLicenseBulletMethod uploadBusinessLicenseBulletMethod2 = uploadBusinessLicenseBulletMethod;
                transmitHandler.post(new Runnable() { // from class: X.0KmO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLIZIZ = uploadBusinessLicenseBulletMethod2.LIZIZ(1, "", "");
                        try {
                            jSONObjectLIZIZ.put("file_id", filedId);
                            jSONObjectLIZIZ.put("url", ticketUrl);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.br.bul.UploadBusinessLicenseBulletMethod$postSensitiveData$1$1$onUploadSuccess$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        uploadBusinessLicenseBulletMethod2.LJI("image", jSONObjectLIZIZ);
                    }
                });
            }
        });
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        File file = (File) aLambdaS537S0200000_12.l0;
        final UploadBusinessLicenseMethod uploadBusinessLicenseMethod = (UploadBusinessLicenseMethod) aLambdaS537S0200000_12.l1;
        C0I8P.LIZ(file, new C0I8Q() { // from class: X.0KmQ
            @Override // X.C0I8Q
            public final void t0() throws JSONException {
                UploadBusinessLicenseMethod uploadBusinessLicenseMethod2 = uploadBusinessLicenseMethod;
                uploadBusinessLicenseMethod2.LJIIJJI("image", uploadBusinessLicenseMethod2.LJIIIIZZ(0, "", ""));
            }

            @Override // X.C0I8Q
            public final void u0(final String filedId, final String ticketUrl) {
                Intrinsics.checkNotNullParameter(filedId, "filedId");
                Intrinsics.checkNotNullParameter(ticketUrl, "ticketUrl");
                CompositeDisposable compositeDisposable = uploadBusinessLicenseMethod.n;
                if (compositeDisposable != null && compositeDisposable.isDisposed()) {
                    return;
                }
                CompositeDisposable compositeDisposable2 = uploadBusinessLicenseMethod.n;
                if (compositeDisposable2 != null) {
                    compositeDisposable2.dispose();
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "UploadBusinessLicenseMethod$postSensitiveData$1$1_onUploadSuccess");
                final UploadBusinessLicenseMethod uploadBusinessLicenseMethod2 = uploadBusinessLicenseMethod;
                transmitHandler.post(new Runnable() { // from class: X.0KmR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLJIIIIZZ = uploadBusinessLicenseMethod2.LJIIIIZZ(1, "", "");
                        try {
                            jSONObjectLJIIIIZZ.put("file_id", filedId);
                            jSONObjectLJIIIIZZ.put("url", ticketUrl);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.br.cro1.UploadBusinessLicenseMethod$postSensitiveData$1$1$onUploadSuccess$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        uploadBusinessLicenseMethod2.LJIIJJI("image", jSONObjectLJIIIIZZ);
                    }
                });
            }
        });
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        VideoCoverServiceImpl videoCoverServiceImpl = new VideoCoverServiceImpl();
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS537S0200000_12.l1;
        final IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS537S0200000_12.l0;
        videoCoverServiceImpl.getVideoCoverByCallback(awemeDraft, new IEffectService.OnVideoCoverCallback() { // from class: X.0JhH
            @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
            public final void onGetVideoCoverFailed(int i) {
                IAVInfoService.IGetInfoCallback<Bitmap> iGetInfoCallback2 = iGetInfoCallback;
                if (iGetInfoCallback2 != null) {
                    iGetInfoCallback2.finish(null);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
            public final void onGetVideoCoverSuccess(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                IAVInfoService.IGetInfoCallback<Bitmap> iGetInfoCallback2 = iGetInfoCallback;
                if (iGetInfoCallback2 != null) {
                    iGetInfoCallback2.finish(bitmap);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Function1 function1 = (Function1) aLambdaS537S0200000_12.l1;
        String uuid = ((Message) aLambdaS537S0200000_12.l0).getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        function1.invoke(uuid);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        int code;
        Function1 function1 = (Function1) aLambdaS537S0200000_12.l1;
        IMError iMError = (IMError) aLambdaS537S0200000_12.l0;
        if (iMError != null) {
            code = iMError.getCode();
        } else {
            code = -1;
        }
        function1.invoke(Integer.valueOf(code));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        int code;
        Function1 function1 = (Function1) aLambdaS537S0200000_12.l1;
        IMError iMError = (IMError) aLambdaS537S0200000_12.l0;
        if (iMError != null) {
            code = iMError.getCode();
        } else {
            code = -1;
        }
        function1.invoke(Integer.valueOf(code));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        int code;
        Function1 function1 = (Function1) aLambdaS537S0200000_12.l1;
        IMError iMError = (IMError) aLambdaS537S0200000_12.l0;
        if (iMError != null) {
            code = iMError.getCode();
        } else {
            code = -1;
        }
        function1.invoke(Integer.valueOf(code));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((FoldSessionListLogic) aLambdaS537S0200000_12.l1).setState(new ALambdaS896S0100000_12((List) aLambdaS537S0200000_12.l0, (List<String>) 440));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((Ref.ObjectRef) aLambdaS537S0200000_12.l1).element = null;
        ((Function1) aLambdaS537S0200000_12.l0).invoke(AFLambdaS365S0000000_12.get$arr$(11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        List<SessionInteract> listAssembleListData = ((LabelTabSessionListLogic) aLambdaS537S0200000_12.l1).assembleListData();
        LabelTabSessionListLogic labelTabSessionListLogic = (LabelTabSessionListLogic) aLambdaS537S0200000_12.l1;
        NoticeSessionUtilsKt.runOnMain(labelTabSessionListLogic, new ALambdaS286S0300000_12(labelTabSessionListLogic, (LabelTabSessionListLogic) listAssembleListData, (List<? extends SessionInteract>) aLambdaS537S0200000_12.l0, (TraceLog) 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        LabelTabSessionListLogic.onRefreshUI$default((LabelTabSessionListLogic) aLambdaS537S0200000_12.l1, null, false, false, (TraceLog) aLambdaS537S0200000_12.l0, 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        C501180JeL.LIZ("EcAssetUploadComponent [cancelAndRemove] cancel success");
        ((EcAlbumComponent) aLambdaS537S0200000_12.l1).g = false;
        ((Function1) aLambdaS537S0200000_12.l0).invoke(Boolean.TRUE);
        EcMob.LJJ(null, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Activity activity = (Activity) aLambdaS537S0200000_12.l0;
        Intent intent = new Intent((Activity) aLambdaS537S0200000_12.l0, (Class<?>) EcMediaChooseActivity.class);
        Bundle bundle = (Bundle) aLambdaS537S0200000_12.l1;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        EcMediaChooseActivity ecMediaChooseActivity = (EcMediaChooseActivity) aLambdaS537S0200000_12.l1;
        Pair pair = (Pair) aLambdaS537S0200000_12.l0;
        ecMediaChooseActivity.getClass();
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS485S0200000_12(pair, (Pair<Long, String>) ecMediaChooseActivity, (EcMediaChooseActivity) 172));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((EcMediaChooseActivity) aLambdaS537S0200000_12.l1).f11218m = true;
        ((Function0) aLambdaS537S0200000_12.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Activity activity = (Activity) ((WeakReference) aLambdaS537S0200000_12.l0).get();
        if (activity != null) {
            ((ActivityLeakChecker) aLambdaS537S0200000_12.l1).LIZ(activity, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((IMShareHandler) aLambdaS537S0200000_12.l1).LJIIIIZZ(20029, ((Activity) aLambdaS537S0200000_12.l0).getString(R.string.__res_0x7f116534));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((IMShareHandler) aLambdaS537S0200000_12.l1).LJIIIIZZ(20018, ((Activity) aLambdaS537S0200000_12.l0).getString(R.string.__res_0x7f11656d));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        OpenShareResult openShareResult = (OpenShareResult) aLambdaS537S0200000_12.l1;
        openShareResult.LJFF = Boolean.FALSE;
        new ShareRespHelper((Activity) aLambdaS537S0200000_12.l0).LIZIZ(openShareResult, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        OpenShareResult openShareResult = (OpenShareResult) aLambdaS537S0200000_12.l1;
        openShareResult.LJFF = Boolean.TRUE;
        new ShareRespHelper((Activity) aLambdaS537S0200000_12.l0).LIZIZ(openShareResult, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Intent intent = new Intent();
        intent.setAction("com.aweme.opensdk.action.stay.in.dy");
        intent.setPackage(((ShareContext) aLambdaS537S0200000_12.l1).mCallerPackage);
        ((Activity) aLambdaS537S0200000_12.l0).sendBroadcast(intent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        new ShareRespHelper((Activity) aLambdaS537S0200000_12.l0).LIZIZ((OpenShareResult) aLambdaS537S0200000_12.l1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Activity activity = (Activity) aLambdaS537S0200000_12.l0;
        String strLIZLLL = ((C0LGG) aLambdaS537S0200000_12.l1).LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        SmartRouter.buildRoute(activity, strLIZLLL).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance = (SaveVideoToLocalPublishEntrance) aLambdaS537S0200000_12.l1;
        saveVideoToLocalPublishEntrance.cancelDownload = true;
        saveVideoToLocalPublishEntrance.sendDownloadStatusEvent(false, "user_cancel");
        ((C755690Tds) aLambdaS537S0200000_12.l0).cancel(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance = (SaveVideoToLocalPublishEntrance) aLambdaS537S0200000_12.l1;
        saveVideoToLocalPublishEntrance.cancelDownload = true;
        saveVideoToLocalPublishEntrance.sendDownloadStatusEvent(false, "user_cancel");
        JobKt__JobKt.cancel$default((Job) aLambdaS537S0200000_12.l0, "user_cancel", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((Function0) aLambdaS537S0200000_12.l1).invoke();
        ComposerMobUtilKt.LIZ("editor", (Creation) aLambdaS537S0200000_12.l0, 1, "", 0L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        C756900Tfp.LIZ().LJIIIZ((Activity) aLambdaS537S0200000_12.l0, (Intent) aLambdaS537S0200000_12.l1, false, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Function1<List<C0SDQ>, Unit> function1 = ((SyntheticImageTask) aLambdaS537S0200000_12.l1).f.LIZJ;
        if (function1 != null) {
            function1.invoke((List) aLambdaS537S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        C539330Kym c539330Kym = (C539330Kym) aLambdaS537S0200000_12.l1;
        C539340Kyn c539340Kyn = (C539340Kyn) aLambdaS537S0200000_12.l0;
        Intrinsics.checkNotNull(c539340Kyn);
        c539330Kym.getClass();
        MapModeKtxKt.runOnUiThread(c539330Kym, 0L, new ALambdaS537S0200000_12(c539330Kym, c539340Kyn, 92));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        int downloadProcess;
        Function1 function1 = (Function1) aLambdaS537S0200000_12.l1;
        DownloadInfo downloadInfo = (DownloadInfo) aLambdaS537S0200000_12.l0;
        if (downloadInfo != null) {
            downloadProcess = downloadInfo.getDownloadProcess();
        } else {
            downloadProcess = 0;
        }
        function1.invoke(Integer.valueOf(downloadProcess));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((MvCreateVideoData) aLambdaS537S0200000_12.l0).sourceItemList.clear();
        ((MvCreateVideoData) aLambdaS537S0200000_12.l0).sourceItemList.addAll((ArrayList) aLambdaS537S0200000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Integer num;
        BDXTakeVideoFeature bDXTakeVideoFeature = (BDXTakeVideoFeature) aLambdaS537S0200000_12.l1;
        String cameraType = ((XChooseMediaParams) aLambdaS537S0200000_12.l0).getCameraType();
        C0KT7 c0kt7 = ((XChooseMediaParams) aLambdaS537S0200000_12.l0).LIZIZ;
        if (c0kt7 != null) {
            num = c0kt7.LIZ;
        } else {
            num = null;
        }
        bDXTakeVideoFeature.LIZIZ(num, cameraType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Integer num;
        XTakeVideoFeature xTakeVideoFeature = (XTakeVideoFeature) aLambdaS537S0200000_12.l1;
        C0KWH c0kwh = (C0KWH) aLambdaS537S0200000_12.l0;
        String str = c0kwh.LJFF;
        C522140KSz c522140KSz = c0kwh.LJIIJ;
        if (c522140KSz != null) {
            num = c522140KSz.LIZ;
        } else {
            num = null;
        }
        xTakeVideoFeature.LIZIZ(num, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exportBitmap starts for ");
        sb.append(((ImageEditHelper) aLambdaS537S0200000_12.l1).LIZLLL((ImageEditBean) aLambdaS537S0200000_12.l0));
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Activity activity = (Activity) aLambdaS537S0200000_12.l0;
        C538320Kx9 c538320Kx9 = (C538320Kx9) aLambdaS537S0200000_12.l1;
        if (activity instanceof FragmentActivity) {
            C538480KxP.LIZ((FragmentActivity) activity, new Intent("android.provider.MediaStore.RECORD_SOUND"), new C538260Kx3(null, c538320Kx9));
        } else {
            c538320Kx9.LIZ(ResultCode.ArgumentError.getValue(), null, "context 不是一个 FragmentActivity");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Object objCreateFailure;
        if (!((AlbumLivePhotoLogicComponent) aLambdaS537S0200000_12.l1).x0()) {
            try {
                DefaultSchedules.LIZLLL().execute((Runnable) aLambdaS537S0200000_12.l0);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.als.liv219.AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$1$invoke$lambda$1$$inlined$post$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1868270ybm.LIZJ.LJI("AlbumLivePhotoApi", thM1869exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        MomentMemoryManager momentMemoryManager = (MomentMemoryManager) aLambdaS537S0200000_12.l1;
        if (momentMemoryManager.LIZIZ == null) {
            IAVUtilsService iAVUtilsServiceAvUtilsService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().avUtilsService();
            Activity activity = (Activity) aLambdaS537S0200000_12.l0;
            momentMemoryManager.LIZIZ = iAVUtilsServiceAvUtilsService.createCreativeProgressDialog(activity, 1803, activity.getResources().getString(R.string.__res_0x7f115df2));
        }
        Dialog dialog = ((MomentMemoryManager) aLambdaS537S0200000_12.l1).LIZIZ;
        if (dialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) aLambdaS537S0200000_12.l0).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(VEUtils.checkAudioFile((String) it.next())));
        }
        IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS537S0200000_12.l1;
        if (iGetInfoCallback != null) {
            iGetInfoCallback.finish(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        T t2 = ((Ref.ObjectRef) aLambdaS537S0200000_12.l1).element;
        if (t2 != 0) {
            C947440aeZ.LIZ(t2);
            ((Ref.ObjectRef) aLambdaS537S0200000_12.l1).element = null;
        }
        T t3 = ((Ref.ObjectRef) aLambdaS537S0200000_12.l0).element;
        if (t3 != 0) {
            C947440aeZ.LIZ(t3);
            ((Ref.ObjectRef) aLambdaS537S0200000_12.l0).element = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        if (C0XA1.LIZJ(((C0XAQ) aLambdaS537S0200000_12.l1).LIZJ.getDanmakuTypeBits())) {
            Continuation continuation = (Continuation) aLambdaS537S0200000_12.l0;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.drawable.__res_0x7f081ee4);
            Result.m1866constructorimpl(bitmapDecodeResource);
            continuation.resumeWith(bitmapDecodeResource);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS537S0200000_12.l0;
            Result.m1866constructorimpl(null);
            continuation2.resumeWith(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        GeneralPostServiceImpl generalPostServiceImpl = (GeneralPostServiceImpl) aLambdaS537S0200000_12.l1;
        Activity activity = (Activity) aLambdaS537S0200000_12.l0;
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        final GeneralPostServiceImpl generalPostServiceImpl2 = (GeneralPostServiceImpl) aLambdaS537S0200000_12.l1;
        creativeStyleProgressBuilder.LIZ.LIZJ = "加载中";
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJI = new DialogInterface.OnCancelListener() { // from class: X.0LCJ
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                generalPostServiceImpl2.LIZJ = true;
            }
        };
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1803, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        generalPostServiceImpl.LIZIZ = interfaceC679930QeyLIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((SessionListLogic) aLambdaS537S0200000_12.l1).buildFullInteracts((TraceLog) aLambdaS537S0200000_12.l0);
        List<SessionInteract> listAssembleListData = ((SessionListLogic) aLambdaS537S0200000_12.l1).assembleListData();
        SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS537S0200000_12.l1;
        NoticeSessionUtilsKt.runOnMain(sessionListLogic, new ALambdaS286S0300000_12((TraceLog) aLambdaS537S0200000_12.l0, (TraceLog) listAssembleListData, (List<? extends SessionInteract>) sessionListLogic, (SessionListLogic) 17));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((SessionListLogic) aLambdaS537S0200000_12.l1).getRefreshTaskGroup().update(((SessionListLogic) aLambdaS537S0200000_12.l1).getReadOnlySortedSessionList());
        ((SessionListLogic) aLambdaS537S0200000_12.l1).getRefreshTaskGroup().j1(((SessionListLogic) aLambdaS537S0200000_12.l1).getReadOnlySortedSessionList(), (List) aLambdaS537S0200000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((Ref.LongRef) aLambdaS537S0200000_12.l0).element = ((TimeUpdateTask) aLambdaS537S0200000_12.l1).b - (System.currentTimeMillis() - ((TimeUpdateTask) aLambdaS537S0200000_12.l1).e);
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS537S0200000_12.l0;
        if (longRef.element < 5) {
            longRef.element = 5L;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        final WorkBenchCellSession workBenchCellSession = (WorkBenchCellSession) aLambdaS537S0200000_12.l1;
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellSession$createAction$1$2$clickListener$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (i == -1) {
                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                    c1754050vdYLJ.LIZ.storeLong("key_workbench_delete_time", workBenchCellSession.LJIL());
                    TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                    traceLog.LIZIZ("WorkBenchCellSession_delete", true);
                    C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
                    workBenchCellSession.getClass();
                    c1859830yOALJIIIIZZ.getClass();
                    C1859830yOA.LJFF("work_bench_cell_session_id", traceLog);
                    C1865790yXm.LJIL(0);
                    C1861990yRe.LJFF().LJIIJJI(0);
                    SessionPageEventUtils.LJIILJJIL("workbench_delete_click", AFLambdaS309S0000000_12.get$arr$(277), null);
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        };
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            Context context = (Context) aLambdaS537S0200000_12.l0;
            ImBottomSheetDeleteDialog imBottomSheetDeleteDialog = new ImBottomSheetDeleteDialog(topActivity);
            String string = context.getString(R.string.__res_0x7f113d6e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            imBottomSheetDeleteDialog.setTitleText(string);
            String string2 = context.getString(R.string.__res_0x7f113d63);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            imBottomSheetDeleteDialog.setConfirmText(string2);
            imBottomSheetDeleteDialog.setClickListener(onClickListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imBottomSheetDeleteDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        T t2 = ((Ref.ObjectRef) aLambdaS537S0200000_12.l1).element;
        if (t2 != 0) {
            C947440aeZ.LIZ(t2);
            ((Ref.ObjectRef) aLambdaS537S0200000_12.l1).element = null;
        }
        T t3 = ((Ref.ObjectRef) aLambdaS537S0200000_12.l0).element;
        if (t3 != 0) {
            C947440aeZ.LIZ(t3);
            ((Ref.ObjectRef) aLambdaS537S0200000_12.l0).element = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        View view = ((AsyncQuery) aLambdaS537S0200000_12.l1).LIZ;
        if (view instanceof TextView) {
            try {
                ((TextView) view).setText((CharSequence) aLambdaS537S0200000_12.l0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.uti.AsyncQuery$text$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Function4 function4 = (Function4) aLambdaS537S0200000_12.l1;
        C0K3X c0k3x = (C0K3X) aLambdaS537S0200000_12.l0;
        function4.invoke(c0k3x.LIZIZ, Long.valueOf(c0k3x.LIZJ), Integer.valueOf(((C0K3X) aLambdaS537S0200000_12.l0).LIZLLL), ((C0K3X) aLambdaS537S0200000_12.l0).LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        InterfaceC679930Qey interfaceC679930Qey = ((EcAssetDownloadComponent) aLambdaS537S0200000_12.l1).n;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        ((EcAssetDownloadComponent) aLambdaS537S0200000_12.l1).s70((List) aLambdaS537S0200000_12.l0, new C527610Kfs(NitaOptAB.OPEN_ALL), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        EcMob.LJJIIJ();
        ((EcAssetListScene) aLambdaS537S0200000_12.l1).LLJJL().Jl0((List) aLambdaS537S0200000_12.l0);
        ((EcAssetListScene) aLambdaS537S0200000_12.l1).LLJJIJIL();
        ((EcAssetListScene) aLambdaS537S0200000_12.l1).LLLLIILL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCStart: body = ");
        sb.append((JSONObject) aLambdaS537S0200000_12.l0);
        sb.append(", onAIGCStart = ");
        Function1<JSONObject, Unit> function1 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LIZ;
        if (function1 != null) {
            numValueOf = Integer.valueOf(function1.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        Function1<JSONObject, Unit> function12 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LIZ;
        if (function12 != null) {
            function12.invoke((JSONObject) aLambdaS537S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xhgg AIGCPostProcessResult: body = ");
        sb.append((JSONObject) aLambdaS537S0200000_12.l0);
        sb.append(", onAIGCPostProcessResult = ");
        Function1<JSONObject, Unit> function1 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LIZJ;
        if (function1 != null) {
            numValueOf = Integer.valueOf(function1.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        Function1<JSONObject, Unit> function12 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LIZJ;
        if (function12 != null) {
            function12.invoke((JSONObject) aLambdaS537S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCRecord: body = ");
        sb.append((JSONObject) aLambdaS537S0200000_12.l0);
        sb.append(", onAIGCRecord = ");
        Function1<JSONObject, Unit> function1 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LIZLLL;
        if (function1 != null) {
            numValueOf = Integer.valueOf(function1.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        Function1<JSONObject, Unit> function12 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LIZLLL;
        if (function12 != null) {
            function12.invoke((JSONObject) aLambdaS537S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCLoading: body = ");
        sb.append((JSONObject) aLambdaS537S0200000_12.l0);
        sb.append(", onAIGCLoading = ");
        Function1<JSONObject, Unit> function1 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LJ;
        if (function1 != null) {
            numValueOf = Integer.valueOf(function1.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        Function1<JSONObject, Unit> function12 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LJ;
        if (function12 != null) {
            function12.invoke((JSONObject) aLambdaS537S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCEnd: body = ");
        sb.append((JSONObject) aLambdaS537S0200000_12.l0);
        sb.append(", onAIGCEnd = ");
        Function1<JSONObject, Unit> function1 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LJFF;
        if (function1 != null) {
            numValueOf = Integer.valueOf(function1.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        Function1<JSONObject, Unit> function12 = ((UnifyAIGCEffectProcessorImpl) aLambdaS537S0200000_12.l1).LJFF;
        if (function12 != null) {
            function12.invoke((JSONObject) aLambdaS537S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        if (!((Disposable) aLambdaS537S0200000_12.l0).isDisposed()) {
            ((SaveImageListAndConvertToVideoEntrance) aLambdaS537S0200000_12.l1).mobDownloadStatusIfNeeded(false, "user_cancel");
            ((Disposable) aLambdaS537S0200000_12.l0).dispose();
            ((SaveImageListAndConvertToVideoEntrance) aLambdaS537S0200000_12.l1).isCanceled = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((SaveSingleImageToLocalPublishEntrance) aLambdaS537S0200000_12.l1).cancelDownload = true;
        VideoEditPageMobHelper.LJJLIIIJ(false, "user_cancel", String.valueOf(System.currentTimeMillis() - ((SaveSingleImageToLocalPublishEntrance) aLambdaS537S0200000_12.l1).startTime), ((SaveSingleImageToLocalPublishEntrance) aLambdaS537S0200000_12.l1).getModel());
        C755690Tds c755690Tds = (C755690Tds) aLambdaS537S0200000_12.l0;
        if (c755690Tds != null) {
            c755690Tds.cancel(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        C0JX2 c0jx2 = (C0JX2) ((EffectAsyncTaskResolver) aLambdaS537S0200000_12.l1).f.getValue();
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        String str = AsyncAIEffectUtils.LIZIZ;
        Effect effect = (Effect) aLambdaS537S0200000_12.l0;
        EffectAsyncTaskResolver effectAsyncTaskResolver = (EffectAsyncTaskResolver) aLambdaS537S0200000_12.l1;
        c0jx2.startAIGCTask(str, AsyncAIEffectUtils.LIZJ(effect, effectAsyncTaskResolver.b, effectAsyncTaskResolver.e), AsyncAIEffectUtils.LIZJ, ((Effect) aLambdaS537S0200000_12.l0).getName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Context context = ((View) aLambdaS537S0200000_12.l0).getContext();
        if (context == null) {
            return null;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        TeenSearchHistoryLastDelegate.TeenSearchHistoryLastViewHolder teenSearchHistoryLastViewHolder = (TeenSearchHistoryLastDelegate.TeenSearchHistoryLastViewHolder) aLambdaS537S0200000_12.l1;
        builder.setTitle(R.string.__res_0x7f118a07);
        builder.setMessage(" ");
        builder.setNegativeButton(R.string.__res_0x7f118a04, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R.string.__res_0x7f118a08, new ACListenerS535S0100000_6(teenSearchHistoryLastViewHolder, 84));
        return builder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS537S0200000_12.l0;
            ShootTogetherPageText shootTogetherPageText = (ShootTogetherPageText) aLambdaS537S0200000_12.l1;
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = (CharSequence) objectRef.element;
            c1drd.LIZ.LIZIZ = shootTogetherPageText.getTitle();
            c1drd.LIZIZ(shootTogetherPageText.getBtnOK(), null);
            CreativeStyleDialogFactory.LIZ(topActivity, 1435, c1drd).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        if (((C533880Kpz) aLambdaS537S0200000_12.l0).LIZ) {
            ((C539330Kym) aLambdaS537S0200000_12.l1).getLoadingDialog().showOrHideLoading(true);
            ((C539330Kym) aLambdaS537S0200000_12.l1).getLoadingDialog().setProgress(((C533880Kpz) aLambdaS537S0200000_12.l0).LIZIZ);
        } else {
            ((C539330Kym) aLambdaS537S0200000_12.l1).getLoadingDialog().showOrHideLoading(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        C0KWQ c0kwq = (C0KWQ) aLambdaS537S0200000_12.l1;
        Activity activity = (Activity) aLambdaS537S0200000_12.l0;
        AsyncTaskC522960KWd asyncTaskC522960KWd = c0kwq.LJI;
        if (asyncTaskC522960KWd != null) {
            asyncTaskC522960KWd.cancel(false);
        }
        AsyncTaskC522960KWd asyncTaskC522960KWd2 = new AsyncTaskC522960KWd(activity, c0kwq, c0kwq.LJIIJ);
        AsyncTaskHook.executeOnExecutor(asyncTaskC522960KWd2, c0kwq.LIZJ, new Void[0]);
        c0kwq.LJI = asyncTaskC522960KWd2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        C0KWQ c0kwq = (C0KWQ) aLambdaS537S0200000_12.l1;
        if (c0kwq.LJIIJ) {
            Activity activity = (Activity) aLambdaS537S0200000_12.l0;
            TimonMedia.withWritePermission(activity, "bpea-bdxbridge_upload_image_request_permission", TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), new ALambdaS537S0200000_12(c0kwq, activity, 95));
        } else {
            Activity activity2 = (Activity) aLambdaS537S0200000_12.l0;
            AsyncTaskC522960KWd asyncTaskC522960KWd = c0kwq.LJI;
            if (asyncTaskC522960KWd != null) {
                asyncTaskC522960KWd.cancel(false);
            }
            AsyncTaskC522960KWd asyncTaskC522960KWd2 = new AsyncTaskC522960KWd(activity2, c0kwq, c0kwq.LJIIJ);
            AsyncTaskHook.executeOnExecutor(asyncTaskC522960KWd2, c0kwq.LIZJ, new Void[0]);
            c0kwq.LJI = asyncTaskC522960KWd2;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Function1<List<String>, Unit> function1 = ((C502030Jfi) aLambdaS537S0200000_12.l0).LIZLLL;
        if (function1 != null) {
            ArrayList<Pair<C0SDQ, Integer>> arrayList = ((VEImagePublishEditPresenter) aLambdaS537S0200000_12.l1).LJFF;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<Pair<C0SDQ, Integer>> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().getFirst().LIZ);
            }
            function1.invoke(arrayList2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        String userId;
        IHostUserDepend hostUserDepend;
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance != null && (hostUserDepend = instance.getHostUserDepend()) != null) {
            userId = hostUserDepend.getUserId();
        } else {
            userId = null;
        }
        InterfaceC490340J4r interfaceC490340J4rLIZ = C490390J4w.LIZ((Context) aLambdaS537S0200000_12.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(userId);
        sb.append('_');
        sb.append(((InterfaceC516150K5y) aLambdaS537S0200000_12.l1).getAppId());
        ((C490310J4o) interfaceC490340J4rLIZ).LJ(StringBuilderCache.release(sb), ((InterfaceC516150K5y) aLambdaS537S0200000_12.l1).getKey(), ((InterfaceC516150K5y) aLambdaS537S0200000_12.l1).getData().toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Integer num;
        C0KX3 c0kx3 = (C0KX3) aLambdaS537S0200000_12.l1;
        C0KWH c0kwh = (C0KWH) aLambdaS537S0200000_12.l0;
        String str = c0kwh.LJFF;
        C522140KSz c522140KSz = c0kwh.LJIIJ;
        if (c522140KSz != null) {
            num = c522140KSz.LIZ;
        } else {
            num = null;
        }
        Activity activity = c0kx3.LIZIZ.get();
        if (activity == null) {
            c0kx3.LIZ.onFailed(0, "Sif Activity obtained a null");
        } else {
            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
            intent.putExtra("android.intent.extra.durationLimit", num);
            if (Intrinsics.areEqual(str, "front")) {
                C543080LBn.LIZ(intent);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 800);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Object objCreateFailure;
        if (((DowngradeAlbumLivePhotoApi) aLambdaS537S0200000_12.l1).getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            try {
                DefaultSchedules.LIZLLL().execute((Runnable) aLambdaS537S0200000_12.l0);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.als.liv219.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$1$invoke$lambda$1$$inlined$post$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1868270ybm.LIZJ.LJI("DowngradeAlbumLivePhotoApi", thM1869exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Collection<SessionInteract> collectionValues = ((SessionListLogic) aLambdaS537S0200000_12.l1).getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        C503770JiW c503770JiW = (C503770JiW) aLambdaS537S0200000_12.l0;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Intrinsics.areEqual(((IMSessionInteract) next).LJIJJ().LIZ.getConversationId(), c503770JiW.LIZ)) {
                arrayList2.add(next);
            }
        }
        ((SessionListLogic) aLambdaS537S0200000_12.l1).batchRefresh(arrayList2, "onSingleHintVoicePlayed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        EcMob.LJIILLIIL(((List) aLambdaS537S0200000_12.l0).size(), String.valueOf(((EcAlbumComponent) aLambdaS537S0200000_12.l1).s0().LIZIZ), null, null, true);
        StringBuilder sb = StringBuilderCache.get();
        EcAlbumComponent.j.getClass();
        sb.append(EcAlbumComponent.l);
        sb.append(" [removeAssets] success = ");
        sb.append(((EcAlbumComponent) aLambdaS537S0200000_12.l1).s0().LJFF);
        sb.append(" \n allSelectedItem = ");
        sb.append((List) aLambdaS537S0200000_12.l0);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        CopyOnWriteArrayList<C528780Khl> copyOnWriteArrayList = ((EcAlbumComponent) aLambdaS537S0200000_12.l1).s0().LJFF;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.removeAll((List) aLambdaS537S0200000_12.l0);
        }
        EcAlbumComponent ecAlbumComponent = (EcAlbumComponent) aLambdaS537S0200000_12.l1;
        List<C528780Khl> removeList = (List) aLambdaS537S0200000_12.l0;
        ecAlbumComponent.getClass();
        Intrinsics.checkNotNullParameter(removeList, "removeList");
        ecAlbumComponent.h.LJI(removeList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAssetListScene saveToLocal: ");
        sb.append((List) aLambdaS537S0200000_12.l0);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        List list = (List) aLambdaS537S0200000_12.l0;
        if (list != null && !list.isEmpty()) {
            EcMob.LJIIL();
            ((EcAssetListScene) aLambdaS537S0200000_12.l1).LLJLIL().s70((List) aLambdaS537S0200000_12.l0, new C527610Kfs(NitaOptAB.OPEN_ALL), null);
        } else {
            CreativeStyleToastFactory.LIZJ(((EcAssetListScene) aLambdaS537S0200000_12.l1).getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f1114ff));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        final List listSortedWith = CollectionsKt___CollectionsKt.sortedWith((List) aLambdaS537S0200000_12.l0, new AComparatorS796S0100000_12(AFLambdaS425S0000000_12.get$arr$(17), 2));
        if (((EcMediaChooseActivity) aLambdaS537S0200000_12.l1).g != null) {
            C501180JeL.LIZ("EcMediaChooseActivity handleMediaChosen, originEcAlbum is not null, upload medias for origin album directly");
            EcMediaChooseActivity ecMediaChooseActivity = (EcMediaChooseActivity) aLambdaS537S0200000_12.l1;
            Pair<Long, String> pair = ecMediaChooseActivity.g;
            Intrinsics.checkNotNull(pair);
            ecMediaChooseActivity.k4(ecMediaChooseActivity, pair, listSortedWith, AlbumType.ORIGINAL_ALBUM);
        } else {
            C501180JeL.LIZ("EcMediaChooseActivity handleMediaChosen, originEcAlbum is  null, choose Album or create Album");
            final EcMediaChooseActivity ecMediaChooseActivity2 = (EcMediaChooseActivity) aLambdaS537S0200000_12.l1;
            ecMediaChooseActivity2.getClass();
            InterfaceC1395760mJf interfaceC1395760mJf = new InterfaceC1395760mJf() { // from class: X.0LIR
                @Override // X.InterfaceC1395760mJf
                public final void LIZ(String albumName) {
                    Intrinsics.checkNotNullParameter(albumName, "albumName");
                    EcMob.LIZLLL(true);
                    EcMediaChooseActivity ecMediaChooseActivity3 = ecMediaChooseActivity2;
                    ecMediaChooseActivity3.k4(ecMediaChooseActivity3, new Pair(-1L, albumName), listSortedWith, AlbumType.NEW_CREATED_ALBUM);
                }

                @Override // X.InterfaceC1395760mJf
                public final void LIZIZ(long j, String albumName) {
                    Intrinsics.checkNotNullParameter(albumName, "albumName");
                    EcMob.LIZLLL(false);
                    EcMediaChooseActivity ecMediaChooseActivity3 = ecMediaChooseActivity2;
                    ecMediaChooseActivity3.k4(ecMediaChooseActivity3, new Pair(Long.valueOf(j), albumName), listSortedWith, AlbumType.CHOSEN_ALBUM);
                }
            };
            if (ecMediaChooseActivity2.l == null) {
                ecMediaChooseActivity2.l = new EcAlbumChoosePanel(ecMediaChooseActivity2, null);
            }
            EcAlbumChoosePanel ecAlbumChoosePanel = ecMediaChooseActivity2.l;
            if (ecAlbumChoosePanel != null) {
                ecAlbumChoosePanel.setChooseAlbumCallback(interfaceC1395760mJf);
            }
            EcAlbumChoosePanel ecAlbumChoosePanel2 = ecMediaChooseActivity2.l;
            if (ecAlbumChoosePanel2 != null) {
                ecAlbumChoosePanel2.setTempCover(((InterfaceC568000M9j) listSortedWith.get(0)).getPath());
            }
            C0LAZ.LIZJ(ecMediaChooseActivity2.l);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        String userId;
        Set<String> setKeySet;
        List list;
        IHostUserDepend hostUserDepend;
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance != null && (hostUserDepend = instance.getHostUserDepend()) != null) {
            userId = hostUserDepend.getUserId();
        } else {
            userId = null;
        }
        InterfaceC490340J4r interfaceC490340J4rLIZ = C490390J4w.LIZ((Context) aLambdaS537S0200000_12.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(userId);
        sb.append('_');
        sb.append(((C0K6F) aLambdaS537S0200000_12.l1).getAppId());
        Map<String, ?> mapLIZ = ((C490310J4o) interfaceC490340J4rLIZ).LIZ(StringBuilderCache.release(sb));
        if (mapLIZ != null && (setKeySet = mapLIZ.keySet()) != null && (list = CollectionsKt___CollectionsKt.toList(setKeySet)) != null) {
            return list;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        C501180JeL.LIZ("UploadToCloudEntrance --> user cancel save and upload");
        if (!((Disposable) aLambdaS537S0200000_12.l0).isDisposed()) {
            VideoEditPageMobHelper.LJJLIIIJ(false, "user_cancel", String.valueOf(System.currentTimeMillis() - ((SaveToLocalAndUploadToCloudEntrance) aLambdaS537S0200000_12.l1).startTime), ((SaveToLocalAndUploadToCloudEntrance) aLambdaS537S0200000_12.l1).getModel());
            try {
                ((SaveToLocalAndUploadToCloudEntrance) aLambdaS537S0200000_12.l1).getCloudAlbumService().cancelCreateUploadTask(((SaveToLocalAndUploadToCloudEntrance) aLambdaS537S0200000_12.l1).uploadToCloudTaskId);
                ((Disposable) aLambdaS537S0200000_12.l0).dispose();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.SaveToLocalAndUploadToCloudEntrance$showDialogCancelBtn$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UploadToCloudEntrance , cancel error : ");
                sb.append(e);
                C501180JeL.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        String userId;
        IHostUserDepend hostUserDepend;
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance != null && (hostUserDepend = instance.getHostUserDepend()) != null) {
            userId = hostUserDepend.getUserId();
        } else {
            userId = null;
        }
        InterfaceC490340J4r interfaceC490340J4rLIZ = C490390J4w.LIZ((Context) aLambdaS537S0200000_12.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(userId);
        sb.append('_');
        sb.append(((InterfaceC515960K5f) aLambdaS537S0200000_12.l1).getAppId());
        return ((C490310J4o) interfaceC490340J4rLIZ).LIZJ(StringBuilderCache.release(sb), ((InterfaceC515960K5f) aLambdaS537S0200000_12.l1).getKey());
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Activity activity;
        Context context = (Context) aLambdaS537S0200000_12.l0;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (C432070GqA.LIZ()) {
                VQEvaluationModel vQEvaluationModelLIZ = VQEvaluationUtils.LIZ((RouteIntent) aLambdaS537S0200000_12.l1);
                if (vQEvaluationModelLIZ != null) {
                    C528010KgW.LIZ = vQEvaluationModelLIZ;
                    VQEvaluationSourceModel sourceModel = vQEvaluationModelLIZ.getSourceModel();
                    if (sourceModel != null) {
                        IComposerService.DefaultImpls.startEditor$default(AVExternalServiceImpl.LIZ().composerService(), activity, CreationDslKt.infiniEditor(new ALambdaS485S0200000_12(sourceModel, vQEvaluationModelLIZ, 338)), null, null, null, null, null, null, null, 412, null);
                    }
                }
            } else {
                VQEvaluationModel vQEvaluationModelLIZ2 = VQEvaluationUtils.LIZ((RouteIntent) aLambdaS537S0200000_12.l1);
                if (vQEvaluationModelLIZ2 != null) {
                    C528010KgW.LIZ = vQEvaluationModelLIZ2;
                    VQEvaluationSourceModel sourceModel2 = vQEvaluationModelLIZ2.getSourceModel();
                    if (sourceModel2 != null) {
                        IComposerService.DefaultImpls.startEditor$default(AVExternalServiceImpl.LIZ().composerService(), activity, CreationDslKt.editor(new ALambdaS485S0200000_12(vQEvaluationModelLIZ2, sourceModel2, 336)), null, null, null, null, null, 124, null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        CKTemplateBaseCustomInfoProvider cKTemplateBaseCustomInfoProvider = new CKTemplateBaseCustomInfoProvider((LifecycleOwner) aLambdaS537S0200000_12.l1, (CreationData) aLambdaS537S0200000_12.l0);
        return new InterfaceC534590Kr8[]{new CKTemplateMediaInfoHandler(cKTemplateBaseCustomInfoProvider), new CKTemplateSocialInfoHandler(), new CKTemplateTimeInfoHandler(cKTemplateBaseCustomInfoProvider), new CKTemplateWeatherInfoHandler(cKTemplateBaseCustomInfoProvider), new CKTemplatePOIInfoHandler(cKTemplateBaseCustomInfoProvider), new CKTemplateUserInfoHandler()};
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        String userId;
        IHostUserDepend hostUserDepend;
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance != null && (hostUserDepend = instance.getHostUserDepend()) != null) {
            userId = hostUserDepend.getUserId();
        } else {
            userId = null;
        }
        InterfaceC490340J4r interfaceC490340J4rLIZ = C490390J4w.LIZ((Context) aLambdaS537S0200000_12.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(userId);
        sb.append('_');
        sb.append(((InterfaceC516130K5w) aLambdaS537S0200000_12.l1).getAppId());
        ((C490310J4o) interfaceC490340J4rLIZ).LIZLLL(StringBuilderCache.release(sb), ((InterfaceC516130K5w) aLambdaS537S0200000_12.l1).getKey());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Collection<SessionInteract> collectionValues = ((LabelTabSessionListLogic) aLambdaS537S0200000_12.l1).getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS537S0200000_12.l0;
        LabelTabSessionListLogic labelTabSessionListLogic = (LabelTabSessionListLogic) aLambdaS537S0200000_12.l1;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Conversation conversationLJIJI = ((IMSessionInteract) next).LJIJI();
            String conversationId = conversationLJIJI.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (!TextUtils.isEmpty(conversationId) && concurrentHashMap.containsKey(conversationId) && labelTabSessionListLogic.readStateViewModel.dl1(conversationLJIJI, (MessageReadStatusModel) concurrentHashMap.get(conversationId))) {
                arrayList2.add(next);
            }
        }
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("readStateViewModelUpdate", true);
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "LabelTabSessionListLogic_observeViewModel mReadStateMap change", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("size", Integer.valueOf(arrayList2.size()))));
        ((LabelTabSessionListLogic) aLambdaS537S0200000_12.l1).batchRefresh(arrayList2, "readStateViewModelUpdate", traceLog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        Collection<SessionInteract> collectionValues = ((ReadStateRefreshTask) aLambdaS537S0200000_12.l1).c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS537S0200000_12.l0;
        ReadStateRefreshTask readStateRefreshTask = (ReadStateRefreshTask) aLambdaS537S0200000_12.l1;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Conversation conversationLJIJI = ((IMSessionInteract) next).LJIJI();
            String conversationId = conversationLJIJI.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (!TextUtils.isEmpty(conversationId) && concurrentHashMap.containsKey(conversationId)) {
                if (readStateRefreshTask.d.dl1(conversationLJIJI, (MessageReadStatusModel) concurrentHashMap.get(conversationId))) {
                    arrayList2.add(next);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("readStateViewModel start refresh request with ");
        sb.append(arrayList2.size());
        sb.append(" items");
        NoticeSessionUtilsKt.LIZLLL("ripsSession/batchRefresh", StringBuilderCache.release(sb));
        ((ReadStateRefreshTask) aLambdaS537S0200000_12.l1).a.batchRefresh(arrayList2, "readStateViewModel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        String creationId;
        LandingStrategy landingStrategy;
        LandingStrategy landingStrategy2;
        String scheme;
        LandingStrategy landingStrategy3;
        String shootWay;
        String enterFrom;
        BizData bizData = ((Creation) aLambdaS537S0200000_12.l1).getBizData();
        String scheme2 = null;
        if (bizData != null) {
            creationId = bizData.getCreationId();
        } else {
            creationId = null;
        }
        if (creationId != null && !StringsKt__StringsKt.isBlank(creationId)) {
            Creation creation = (Creation) aLambdaS537S0200000_12.l1;
            BizData bizData2 = creation.getBizData();
            String str = "composer";
            if (bizData2 == null || (shootWay = bizData2.getShootWay()) == null) {
                shootWay = "composer";
            }
            BizData bizData3 = creation.getBizData();
            if (bizData3 != null && (enterFrom = bizData3.getEnterFrom()) != null) {
                str = enterFrom;
            }
            C424420Gdp.LIZ = new C424410Gdo(shootWay, creationId, str);
        }
        C0RZF c0rzfLIZ = C756900Tfp.LIZ();
        Activity activity = (Activity) aLambdaS537S0200000_12.l0;
        Intent intent = new Intent();
        Creation creation2 = (Creation) aLambdaS537S0200000_12.l1;
        IntentExtKt.putComposerCreationData(intent, creation2);
        IntentExtKt.putComposerMobData(intent, creation2);
        IntentExtKt.putComposerActivityData(intent, creation2);
        PublishComposer publish = creation2.getPublish();
        if (publish != null && (landingStrategy = publish.getLandingStrategy()) != null) {
            boolean noLanding = landingStrategy.getNoLanding();
            intent.putExtra("extra_publish_no_landing", noLanding);
            if (noLanding) {
                PublishNoLandingStack.Companion companion = PublishNoLandingStack.Companion;
                PublishComposer publish2 = creation2.getPublish();
                if (publish2 != null && (landingStrategy3 = publish2.getLandingStrategy()) != null) {
                    scheme2 = landingStrategy3.getScheme();
                }
                intent.putExtra("extra_publish_no_landing_stack", companion.getPublishNoLandingStack(scheme2));
            }
            PublishComposer publish3 = creation2.getPublish();
            if (publish3 != null && (landingStrategy2 = publish3.getLandingStrategy()) != null && (scheme = landingStrategy2.getScheme()) != null) {
                intent.putExtra("extra_publish_no_landing_schema", scheme);
            }
        }
        c0rzfLIZ.LJIIIZ(activity, intent, false, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ViewGroup.LayoutParams layoutParams;
        C539330Kym c539330Kym = (C539330Kym) aLambdaS537S0200000_12.l1;
        View viewInflate = LayoutInflater.from((Context) aLambdaS537S0200000_12.l0).inflate(R.layout.__res_0x7f0d2df7, (ViewGroup) null);
        C539330Kym c539330Kym2 = (C539330Kym) aLambdaS537S0200000_12.l1;
        Context context = (Context) aLambdaS537S0200000_12.l0;
        c539330Kym2.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a7d);
        c539330Kym2.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h5x);
        c539330Kym2.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r_v_res_0x7f0a786e);
        c539330Kym2.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r_w_res_0x7f0a786f);
        c539330Kym2.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cpi);
        c539330Kym2.f = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
        c539330Kym2.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.op4);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061b8a);
        DuxTextView duxTextView = c539330Kym2.h;
        if (duxTextView != null) {
            duxTextView.setShadowLayer(8.0f, 0.0f, 1.0f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        DuxTextView duxTextView2 = c539330Kym2.c;
        if (duxTextView2 != null) {
            duxTextView2.setShadowLayer(8.0f, 0.0f, 1.0f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        View view = c539330Kym2.i;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null) + ((int) UIUtils.dip2Px(context, 115.0f));
            }
        } else {
            layoutParams = null;
        }
        View view2 = c539330Kym2.i;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        c539330Kym.addView(viewInflate, new FrameLayout.LayoutParams(-1, UIUtils.getScreenHeight((Context) aLambdaS537S0200000_12.l0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS537S0200000_12 aLambdaS537S0200000_12) {
        ((C539330Kym) aLambdaS537S0200000_12.l1).k = Integer.valueOf(((C539340Kyn) aLambdaS537S0200000_12.l0).LIZIZ);
        C539330Kym c539330Kym = (C539330Kym) aLambdaS537S0200000_12.l1;
        c539330Kym.getClass();
        MapModeKtxKt.runOnUiThread(c539330Kym, 0L, new ALambdaS843S0100000_12(c539330Kym, 354));
        if (!((C539340Kyn) aLambdaS537S0200000_12.l0).LIZ) {
            FrameLayout frameLayout = ((C539330Kym) aLambdaS537S0200000_12.l1).d;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            Integer num = ((C539330Kym) aLambdaS537S0200000_12.l1).k;
            if (num != null && num.intValue() == 1) {
                DuxTextView duxTextView = ((C539330Kym) aLambdaS537S0200000_12.l1).c;
                if (duxTextView != null) {
                    duxTextView.setVisibility(0);
                }
                DuxTextView duxTextView2 = ((C539330Kym) aLambdaS537S0200000_12.l1).c;
                if (duxTextView2 != null) {
                    duxTextView2.setText(((C539340Kyn) aLambdaS537S0200000_12.l0).LIZJ);
                }
                DuxTextView duxTextView3 = ((C539330Kym) aLambdaS537S0200000_12.l1).h;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(8);
                }
                C539330Kym c539330Kym2 = (C539330Kym) aLambdaS537S0200000_12.l1;
                DuxTextView duxTextView4 = c539330Kym2.g;
                if (duxTextView4 != null) {
                    duxTextView4.setText(c539330Kym2.getSenseConfig().getEditRetryBtn());
                }
                DuxImageView duxImageView = ((C539330Kym) aLambdaS537S0200000_12.l1).f;
                if (duxImageView != null) {
                    duxImageView.setVisibility(0);
                }
            } else {
                Integer num2 = ((C539330Kym) aLambdaS537S0200000_12.l1).k;
                if (num2 != null && num2.intValue() == 2) {
                    DuxTextView duxTextView5 = ((C539330Kym) aLambdaS537S0200000_12.l1).c;
                    if (duxTextView5 != null) {
                        duxTextView5.setVisibility(8);
                    }
                    DuxTextView duxTextView6 = ((C539330Kym) aLambdaS537S0200000_12.l1).h;
                    if (duxTextView6 != null) {
                        duxTextView6.setVisibility(8);
                    }
                    C539330Kym c539330Kym3 = (C539330Kym) aLambdaS537S0200000_12.l1;
                    DuxTextView duxTextView7 = c539330Kym3.g;
                    if (duxTextView7 != null) {
                        duxTextView7.setText(c539330Kym3.getSenseConfig().getEditTimeOutRetryBtn());
                    }
                    DuxImageView duxImageView2 = ((C539330Kym) aLambdaS537S0200000_12.l1).f;
                    if (duxImageView2 != null) {
                        duxImageView2.setVisibility(8);
                    }
                }
            }
            View view = ((C539330Kym) aLambdaS537S0200000_12.l1).e;
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f080553);
            }
        } else {
            FrameLayout frameLayout2 = ((C539330Kym) aLambdaS537S0200000_12.l1).d;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            DuxTextView duxTextView8 = ((C539330Kym) aLambdaS537S0200000_12.l1).c;
            if (duxTextView8 != null) {
                duxTextView8.setVisibility(8);
            }
            DuxTextView duxTextView9 = ((C539330Kym) aLambdaS537S0200000_12.l1).h;
            if (duxTextView9 != null) {
                duxTextView9.setVisibility(0);
            }
            C539330Kym c539330Kym4 = (C539330Kym) aLambdaS537S0200000_12.l1;
            DuxTextView duxTextView10 = c539330Kym4.h;
            if (duxTextView10 != null) {
                duxTextView10.setText(c539330Kym4.getSenseConfig().getEditPicLegalTips());
            }
            C539330Kym c539330Kym5 = (C539330Kym) aLambdaS537S0200000_12.l1;
            DuxTextView duxTextView11 = c539330Kym5.g;
            if (duxTextView11 != null) {
                duxTextView11.setText(c539330Kym5.getSenseConfig().getGenerateExerciseBtn());
            }
            DuxImageView duxImageView3 = ((C539330Kym) aLambdaS537S0200000_12.l1).f;
            if (duxImageView3 != null) {
                duxImageView3.setVisibility(8);
            }
            View view2 = ((C539330Kym) aLambdaS537S0200000_12.l1).e;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f080554);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Function1 function1, Function1<? super C0LFF, Unit> function12, ShareDataWrapService shareDataWrapService) {
        super(0);
        this.$t = shareDataWrapService;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Disposable disposable, SaveToLocalAndUploadToCloudEntrance saveToLocalAndUploadToCloudEntrance, int i) {
        super(0);
        this.$t = i;
        this.l0 = disposable;
        this.l1 = saveToLocalAndUploadToCloudEntrance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(List list, List<C528800Khn> list2, EcAssetListScene ecAssetListScene) {
        super(0);
        this.$t = ecAssetListScene;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, ShootTogetherPageText shootTogetherPageText) {
        super(0);
        this.$t = shootTogetherPageText;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Context context, InterfaceC515960K5f interfaceC515960K5f, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = interfaceC515960K5f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS537S0200000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(JSONObject jSONObject, UnifyAIGCEffectProcessorImpl unifyAIGCEffectProcessorImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = unifyAIGCEffectProcessorImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS537S0200000_12(Disposable disposable, SaveImageListAndConvertToVideoEntrance saveImageListAndConvertToVideoEntrance, int i) {
        super(0);
        this.$t = i;
        this.l0 = disposable;
        this.l1 = saveImageListAndConvertToVideoEntrance;
    }
}
