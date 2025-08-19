package kotlin.jvm.internal;

import X.C0KK3;
import X.C0KK7;
import X.C0KSE;
import X.C0LEP;
import X.C0LFF;
import X.C0LFG;
import X.C0TRM;
import X.C0Z41;
import X.C1343360kx9;
import X.C1343570kxU;
import X.C1405530mZQ;
import X.C1745020vOz;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1893040zFj;
import X.C20844016ah;
import X.C2268221DjV;
import X.C438810H2m;
import X.C442640HHf;
import X.C500320Jcx;
import X.C501180JeL;
import X.C504300JjN;
import X.C531060KlR;
import X.C542930LAy;
import X.C543620LDp;
import X.C543630LDq;
import X.C543640LDr;
import X.C543650LDs;
import X.C543660LDt;
import X.C543680LDv;
import X.C543690LDw;
import X.C543700LDx;
import X.C543710LDy;
import X.C544110LFm;
import X.C701330RWe;
import X.InterfaceC1340650ksm;
import Y.ACallableS399S0100000_12;
import android.app.Activity;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.creativetools.publish.IMPublishVideoEditHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment;
import com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment$memoryFetchSelf$1$result$1$1;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod;
import com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fe.method.upload.UploadCompressImageHelper;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.abtest.IMEditUseIncreaseModeExp;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.im.camera.InputMediaInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIPublishModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic$Companion$dataContext$1;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract$dataContext$1;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.model.EcTokenBean;
import com.ss.android.ugc.aweme.memories.publish.MemoriesBizKt;
import com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.DownloadType;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.PrivateStatus;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDeleteHelper$deletePublishInfoImage$1;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.camera.MusicDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDslFunctionsKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.editor.StickersComposer;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.external.AuthConfig;
import com.ss.android.ugc.aweme.services.external.IECommerceIMService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InfoSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Text;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesSource;
import com.ss.android.ugc.aweme.servicimpl.AVMobServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallbackDsl;
import com.ss.android.ugc.aweme.social.util.ComposerTarget;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import com.ss.android.ugc.dynamic.bridge.TakePhotoBridge;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.PoiInfo;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.CameraMusic;
import com.ss.ugc.aweme.creation.camera.CameraSticker;
import com.ss.ugc.aweme.creation.camera.DuetMovie;
import com.ss.ugc.aweme.effect.EditorAIGCEffect;
import com.ss.ugc.aweme.effect.EditorEffect;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerStyleType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public class ALambdaS94S1200000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(C0KK3 c0kk3, String str, Creation creation, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0kk3;
        this.s0 = str;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(C0KK7 c0kk7, String str, GeneralPostServiceImpl generalPostServiceImpl, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0kk7;
        this.s0 = str;
        this.l2 = generalPostServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(C542930LAy c542930LAy, IMomentPublishModel iMomentPublishModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = c542930LAy;
        this.l1 = iMomentPublishModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(C1343570kxU c1343570kxU, RecordPresetResource recordPresetResource, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1343570kxU;
        this.l1 = recordPresetResource;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(Activity activity, String str, NewMomentEnterEditParam newMomentEnterEditParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
        this.l2 = newMomentEnterEditParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(FragmentActivity fragmentActivity, String str, IVideoComposerService iVideoComposerService, int i) {
        super(1);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.s0 = str;
        this.l2 = iVideoComposerService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(IMPublishVideoEditHelper iMPublishVideoEditHelper, IComposerService iComposerService, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = iMPublishVideoEditHelper;
        this.l1 = iComposerService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(MomentListFragment momentListFragment, Activity activity, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = momentListFragment;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(AVPublishInfo aVPublishInfo, AVPublishInfo aVPublishInfo2, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = aVPublishInfo;
        this.s0 = aVPublishInfo2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(StickerItemModel stickerItemModel, StickerItemModel stickerItemModel2, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = stickerItemModel;
        this.l1 = stickerItemModel2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(UploadBusinessLicenseBulletMethod uploadBusinessLicenseBulletMethod, File file, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = uploadBusinessLicenseBulletMethod;
        this.l1 = file;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(UploadBusinessLicenseMethod uploadBusinessLicenseMethod, File file, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = uploadBusinessLicenseMethod;
        this.l1 = file;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(UploadCompressImageHelper uploadCompressImageHelper, WeakHandler weakHandler, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = uploadCompressImageHelper;
        this.l1 = weakHandler;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(BaseSessionListLogic$Companion$dataContext$1 baseSessionListLogic$Companion$dataContext$1, BaseSessionListLogic$Companion$dataContext$1 baseSessionListLogic$Companion$dataContext$12, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = baseSessionListLogic$Companion$dataContext$1;
        this.s0 = baseSessionListLogic$Companion$dataContext$12;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(IMSessionInteract$dataContext$1 iMSessionInteract$dataContext$1, IMSessionInteract$dataContext$1 iMSessionInteract$dataContext$12, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = iMSessionInteract$dataContext$1;
        this.s0 = iMSessionInteract$dataContext$12;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment, String str, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l2 = editGenderAndAgeAfterLoginFragment;
        this.s0 = str;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(NewMomentEnterEditParam newMomentEnterEditParam, String str, TEImageFactory.ImageInfo imageInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = newMomentEnterEditParam;
        this.s0 = str;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(NaviPublishMediaInfo naviPublishMediaInfo, String str, AnchorDsl anchorDsl, int i) {
        super(1);
        this.$t = i;
        this.l2 = naviPublishMediaInfo;
        this.s0 = str;
        this.l1 = anchorDsl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(IComposerService iComposerService, String str, C0KK3 c0kk3, int i) {
        super(1);
        this.$t = i;
        this.l1 = iComposerService;
        this.s0 = str;
        this.l2 = c0kk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(Creation creation, String str, MainShootBizData mainShootBizData, int i) {
        super(1);
        this.$t = i;
        this.l1 = creation;
        this.s0 = str;
        this.l2 = mainShootBizData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(User user, User user2, List<? extends AVChallenge> list, String str) {
        super(1);
        this.$t = str;
        this.l2 = user;
        this.l1 = user2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(MemoriesSource memoriesSource, String str, LaunchConfig launchConfig, int i) {
        super(1);
        this.$t = i;
        this.l2 = memoriesSource;
        this.s0 = str;
        this.l1 = launchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(RecordPresetResource recordPresetResource, String str, C1343570kxU c1343570kxU, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordPresetResource;
        this.s0 = str;
        this.l2 = c1343570kxU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(TakePhotoBridge takePhotoBridge, XBridgeMethod.Callback callback, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = takePhotoBridge;
        this.l1 = callback;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(String str, C0KSE c0kse, AuthConfig authConfig, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c0kse;
        this.l1 = authConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(String str, ShareDataWrapService shareDataWrapService, BaseShareContext baseShareContext, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = shareDataWrapService;
        this.l1 = baseShareContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(String str, AiCardClientDataHolder aiCardClientDataHolder, StringBuilder sb, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = aiCardClientDataHolder;
        this.l1 = sb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(String str, Creation creation, AVMobServiceImpl aVMobServiceImpl, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = creation;
        this.l2 = aVMobServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(String str, ComposerTarget composerTarget, ComposerFrom composerFrom, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = composerTarget;
        this.l1 = composerFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(String str, String str2, HashMap<String, Map<String, String>> map, Ref.ObjectRef<Map<PassDataType, ComposerPassData>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(String str, String str2, Function1<? super Boolean, Unit> function1, AVPublishInfo aVPublishInfo) {
        super(1);
        this.$t = aVPublishInfo;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function1<? super Boolean, Unit> function1, String str) {
        super(1);
        this.$t = str;
        this.l2 = booleanRef;
        this.l1 = booleanRef2;
        this.s0 = function1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        NoticeSessionUtilsKt.LIZJ("BaseSessionListLogic_addHiddenPageChangedListener", new ALambdaS19S1210000_12((BaseSessionListLogic$Companion$dataContext$1) aLambdaS94S1200000_12.l2, (BaseSessionListLogic$Companion$dataContext$1) aLambdaS94S1200000_12.s0, (String) aLambdaS94S1200000_12.l1, (Function1<? super Boolean, Unit>) ((Boolean) obj).booleanValue(), true), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final String str = aLambdaS94S1200000_12.s0;
        final Function1 function1 = (Function1) aLambdaS94S1200000_12.l1;
        NoticeSessionUtilsKt.LIZJ("IMSessionInteract_addHiddenPageChangedListener", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract$dataContext$1$addHiddenPageChangedListener$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragmentCompactApi invoke observer id is ");
                sb.append(str);
                IMLog.LIZ(StringBuilderCache.release(sb));
                function1.invoke(Boolean.valueOf(zBooleanValue));
                return Unit.INSTANCE;
            }
        }, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        PublishCallbackDsl publishCallback = (PublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(publishCallback, "$this$publishCallback");
        publishCallback.onFinishAction(new ALambdaS181S1200000_12((IComposerService) aLambdaS94S1200000_12.l1, aLambdaS94S1200000_12.s0, (C0KK3) aLambdaS94S1200000_12.l2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.publishCallback(new ALambdaS94S1200000_12((IComposerService) aLambdaS94S1200000_12.l1, aLambdaS94S1200000_12.s0, (C0KK3) aLambdaS94S1200000_12.l2, 19));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final C0KK3 c0kk3 = (C0KK3) aLambdaS94S1200000_12.l2;
        Activity activity = c0kk3.LIZIZ;
        String str = c0kk3.LIZJ;
        final String str2 = aLambdaS94S1200000_12.s0;
        final Creation creation = (Creation) aLambdaS94S1200000_12.l1;
        execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.live.util.LiveHighlightMarkUtil$openEditPage$1$1
            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                super.onFailed();
                c0kk3.LJIIJJI.LIZ(1);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                final IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final C0KK3 c0kk32 = c0kk3;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0Jg5
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "LIVE_EDITOR_BACK_WITH_NO_DIALOG_FLOW_CONTROL.Callback";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str3, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "LiveEditorBackWithNoDialogFlowControl")) {
                            c0kk32.LJIIJJI.LIZ(2);
                            iComposerServiceComposerService.unRegisterFlowControlCallback("LIVE_EDITOR_BACK_WITH_NO_DIALOG_FLOW_CONTROL.Callback");
                        }
                    }
                });
                ICallbackService iCallbackServiceCallbackService = iComposerServiceComposerService.callbackService();
                String str3 = str2;
                iCallbackServiceCallbackService.setCallback(str3, CreationDslKt.callback(new ALambdaS94S1200000_12(iComposerServiceComposerService, str3, c0kk3, 20)));
                Activity activity2 = c0kk3.LIZIZ;
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity2, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), null, null, 384, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onNavTransient(new ALambdaS94S1200000_12((Function1) aLambdaS94S1200000_12.l1, (Function1<? super Integer, Unit>) aLambdaS94S1200000_12.l2, (IExternalService) aLambdaS94S1200000_12.s0, (String) 22));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS94S1200000_12((Function1) aLambdaS94S1200000_12.l1, (Function1<? super Integer, Unit>) aLambdaS94S1200000_12.l2, (IExternalService) aLambdaS94S1200000_12.s0, (String) 23));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS94S1200000_12.l2;
        if (!booleanRef.element) {
            booleanRef.element = true;
            ((Function1) aLambdaS94S1200000_12.l1).invoke(Boolean.TRUE);
            C504300JjN.LIZ(aLambdaS94S1200000_12.s0, "error");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        PublishCallbackDsl publishCallback = (PublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(publishCallback, "$this$publishCallback");
        publishCallback.onStartAction(new ALambdaS485S0200000_12((IMPublishVideoEditHelper) aLambdaS94S1200000_12.l2, (IComposerService) aLambdaS94S1200000_12.l1, 2));
        publishCallback.onFinishAction(new ALambdaS181S1200000_12((IComposerService) aLambdaS94S1200000_12.l1, aLambdaS94S1200000_12.s0, (IMPublishVideoEditHelper) aLambdaS94S1200000_12.l2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        UploadCompressImageHelper uploadCompressImageHelper = (UploadCompressImageHelper) aLambdaS94S1200000_12.l2;
        WeakHandler weakHandler = (WeakHandler) aLambdaS94S1200000_12.l1;
        String str = aLambdaS94S1200000_12.s0;
        uploadCompressImageHelper.getClass();
        String str2 = uploadCompressImageHelper.LIZJ;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUploadFileName");
            str2 = null;
        }
        C531060KlR.LJ(20971520, weakHandler, str, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS60S1000000_9(aLambdaS94S1200000_12.s0, 8)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS896S0100000_12((List) aLambdaS94S1200000_12.l2, (List<String>) 421)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12((AIPublishModel) aLambdaS94S1200000_12.l1, 424)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        PublishConfig publishConfig = (PublishConfig) obj;
        Intrinsics.checkNotNullParameter(publishConfig, "$this$publishConfig");
        publishConfig.text(new ALambdaS137S1100000_12(aLambdaS94S1200000_12.s0, (NaviPublishMediaInfo) aLambdaS94S1200000_12.l2, 38));
        publishConfig.anchor(new ALambdaS896S0100000_12((AnchorDsl) aLambdaS94S1200000_12.l1, 488));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS896S0100000_12((IMPublishVideoEditHelper) aLambdaS94S1200000_12.l2, 2));
        callback.publishCallback(new ALambdaS94S1200000_12((IMPublishVideoEditHelper) aLambdaS94S1200000_12.l2, (IComposerService) aLambdaS94S1200000_12.l1, aLambdaS94S1200000_12.s0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Function1) aLambdaS94S1200000_12.l1).invoke(0);
        } else {
            ((Function1) aLambdaS94S1200000_12.l1).invoke(-1);
        }
        ((IExternalService) aLambdaS94S1200000_12.l2).composerService().callbackService().removeCallback(aLambdaS94S1200000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        String str = (String) obj;
        if (str != null) {
            C500320Jcx.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str), (FragmentActivity) aLambdaS94S1200000_12.l1, aLambdaS94S1200000_12.s0, new ALambdaS485S0200000_12((IVideoComposerService) aLambdaS94S1200000_12.l2, (FragmentActivity) aLambdaS94S1200000_12.l1, 185));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.images(new ALambdaS137S1100000_12(aLambdaS94S1200000_12.s0, (IMomentPublishModel) aLambdaS94S1200000_12.l1, 7));
        editor.filter(new ALambdaS896S0100000_12((IMomentPublishModel) aLambdaS94S1200000_12.l1, 166));
        C542930LAy c542930LAy = (C542930LAy) aLambdaS94S1200000_12.l2;
        IMomentPublishModel iMomentPublishModel = (IMomentPublishModel) aLambdaS94S1200000_12.l1;
        c542930LAy.getClass();
        editor.basic(new ALambdaS485S0200000_12(iMomentPublishModel, c542930LAy, 51));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        if (((IExternalService) then.getService(IExternalService.class)).publishService().checkIsAlreadyPublished(((Activity) aLambdaS94S1200000_12.l1).getApplicationContext())) {
            ((InterfaceC1340650ksm) aLambdaS94S1200000_12.l2).LIZJ(aLambdaS94S1200000_12.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            C438810H2m.LIZ.execute(new PoiImageDeleteHelper$deletePublishInfoImage$1((AVPublishInfo) aLambdaS94S1200000_12.l2, aLambdaS94S1200000_12.s0));
        }
        Function1 function1 = (Function1) aLambdaS94S1200000_12.l1;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        String str = aLambdaS94S1200000_12.s0;
        if (str != null && str.length() != 0) {
            execute.draftService().deleteImage(((AVPublishInfo) aLambdaS94S1200000_12.l2).getCreationId(), aLambdaS94S1200000_12.s0, new ALambdaS896S0100000_12((Function1) aLambdaS94S1200000_12.l1, (Function1<? super Long, Unit>) 677));
        } else {
            ((Function1) aLambdaS94S1200000_12.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MomentListFragment$memoryFetchSelf$1$result$1$1((C1405530mZQ) obj, (MomentListFragment) aLambdaS94S1200000_12.l2, (Activity) aLambdaS94S1200000_12.l1, aLambdaS94S1200000_12.s0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        String uniqueName;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("business_type", aLambdaS94S1200000_12.s0);
        creativeMobEvent.appendParam("composer_target", ((ComposerTarget) aLambdaS94S1200000_12.l2).getUniqueName());
        ComposerFrom composerFrom = (ComposerFrom) aLambdaS94S1200000_12.l1;
        if (composerFrom == null || (uniqueName = composerFrom.getUniqueName()) == null) {
            uniqueName = "";
        }
        creativeMobEvent.appendParam("composer_from", uniqueName);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        String musicId;
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        RecordPresetResource recordPresetResource = (RecordPresetResource) aLambdaS94S1200000_12.l1;
        if (recordPresetResource != null && (musicId = recordPresetResource.getMusicId()) != null) {
            music.setId(musicId);
            music.setAutoApply(Boolean.TRUE);
        }
        String str = aLambdaS94S1200000_12.s0;
        if (str != null) {
            music.setOriginalClipId(str);
        }
        music.setMusicSelectedFrom(((C1343360kx9) ((C1343570kxU) aLambdaS94S1200000_12.l2).LIZIZ).LJIILIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        InfiniComposer infini = (InfiniComposer) obj;
        Intrinsics.checkNotNullParameter(infini, "$this$infini");
        EditComposerDslFunctionsKt.images(new ALambdaS137S1100000_12(aLambdaS94S1200000_12.s0, (NewMomentEnterEditParam) aLambdaS94S1200000_12.l2, 104));
        infini.pack(new ALambdaS94S1200000_12((NewMomentEnterEditParam) aLambdaS94S1200000_12.l2, aLambdaS94S1200000_12.s0, TEImageFactory.getImageInfo(((Activity) aLambdaS94S1200000_12.l1).getContentResolver(), aLambdaS94S1200000_12.s0), 45));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS94S1200000_12.s0);
        bizData.setEnterFrom(aLambdaS94S1200000_12.s0);
        bizData.setComposerMob((HashMap) aLambdaS94S1200000_12.l2);
        bizData.setComposerPassData((Map) ((Ref.ObjectRef) aLambdaS94S1200000_12.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IECommerceIMService iECommerceIMServiceEcommerceIMService = execute.ecommerceIMService();
        String str = aLambdaS94S1200000_12.s0;
        C0KSE c0kse = (C0KSE) aLambdaS94S1200000_12.l2;
        iECommerceIMServiceEcommerceIMService.uploadVideo(str, c0kse.e, (AuthConfig) aLambdaS94S1200000_12.l1, new ALambdaS137S1100000_12(c0kse, str, 13), new ALambdaS137S1100000_12((C0KSE) aLambdaS94S1200000_12.l2, aLambdaS94S1200000_12.s0, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        String str = (String) obj;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS94S1200000_12.l2;
        if (!booleanRef.element) {
            booleanRef.element = true;
            ((Function1) aLambdaS94S1200000_12.l1).invoke(Boolean.TRUE);
            String str2 = aLambdaS94S1200000_12.s0;
            Intrinsics.checkNotNull(str);
            C504300JjN.LIZ(str2, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS94S1200000_12 r4, java.lang.Object r5) {
        /*
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            if (r0 == 0) goto L5a
            java.lang.Object r1 = r4.l1
            X.0KK7 r1 = (X.C0KK7) r1
            android.content.Intent r0 = r1.LIZIZ
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r1.LIZJ
            if (r0 == 0) goto L5a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "runSchema, themeId="
            r1.append(r0)
            java.lang.String r0 = r4.s0
            r1.append(r0)
            java.lang.String r0 = " preload success, jumpToEdit"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0LCI.LIZIZ(r0)
            java.lang.Object r3 = r4.l2
            com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl r3 = (com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl) r3
            android.app.Activity r2 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            java.lang.String r0 = "getValidTopActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.Object r0 = r4.l1
            X.0KK7 r0 = (X.C0KK7) r0
            android.content.Intent r1 = r0.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Object r0 = r4.l1
            X.0KK7 r0 = (X.C0KK7) r0
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r3.LIZIZ(r2, r1, r0)
        L50:
            java.lang.Object r1 = r4.l2
            com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl r1 = (com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl) r1
            r0 = 0
            r1.LJFF = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5a:
            java.lang.Object r2 = r4.l2
            com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl r2 = (com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl) r2
            com.ss.android.ugc.aweme.services.external.generalpost.GeneralPostLoadingFail r0 = com.ss.android.ugc.aweme.services.external.generalpost.GeneralPostLoadingFail.OPEN_ABILITY
            java.lang.String r1 = r0.getReason()
            java.lang.String r0 = r4.s0
            r2.LIZ(r1, r0)
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS94S1200000_12.invoke$12(kotlin.jvm.internal.ALambdaS94S1200000_12, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.landingStrategy(new ALambdaS896S0100000_12((NaviPublishMediaInfo) aLambdaS94S1200000_12.l2, 494));
        publish.text(new ALambdaS137S1100000_12(aLambdaS94S1200000_12.s0, (NaviPublishMediaInfo) aLambdaS94S1200000_12.l2, 39));
        publish.anchor(new ALambdaS896S0100000_12((AnchorDsl) aLambdaS94S1200000_12.l1, 495));
        NaviPublishMediaInfo naviPublishMediaInfo = ProfileNaviServiceHelper.LIZ;
        publish.mission(new ALambdaS485S0200000_12(ProfileNaviServiceHelper.LJ(((NaviPublishMediaInfo) aLambdaS94S1200000_12.l2).getMissionInfoJson()), (NaviPublishMediaInfo) aLambdaS94S1200000_12.l2, 148));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.text(new ALambdaS137S1100000_12(aLambdaS94S1200000_12.s0, (NaviPublishMediaInfo) aLambdaS94S1200000_12.l2, 40));
        publish.anchor(new ALambdaS896S0100000_12((AnchorDsl) aLambdaS94S1200000_12.l1, 496));
        NaviPublishMediaInfo naviPublishMediaInfo = ProfileNaviServiceHelper.LIZ;
        publish.mission(new ALambdaS485S0200000_12(ProfileNaviServiceHelper.LJ(((NaviPublishMediaInfo) aLambdaS94S1200000_12.l2).getMissionInfoJson()), (NaviPublishMediaInfo) aLambdaS94S1200000_12.l2, 149));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        String mainStickerId;
        Pair<Float, Float> pair;
        InfoSticker infoSticker = (InfoSticker) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        MemoriesSource memoriesSource = (MemoriesSource) aLambdaS94S1200000_12.l2;
        if (memoriesSource == null || (mainStickerId = memoriesSource.getMainStickerId()) == null) {
            mainStickerId = aLambdaS94S1200000_12.s0;
        }
        infoSticker.setEffectId(mainStickerId);
        infoSticker.setLayerWeight(10);
        com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PublishConfig publishConfig = ((LaunchConfig) aLambdaS94S1200000_12.l1).getPublishConfig();
        if (publishConfig != null) {
            pair = MemoriesBizKt.LIZLLL(publishConfig);
        } else {
            pair = new Pair<>(Float.valueOf(0.2f), Float.valueOf(0.8f));
        }
        infoSticker.setOffset(pair);
        infoSticker.setScale(1.0f);
        infoSticker.setEndTime(30000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        String mainStickerId;
        Pair<Float, Float> pair;
        InfoSticker infoSticker = (InfoSticker) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        MemoriesSource memoriesSource = (MemoriesSource) aLambdaS94S1200000_12.l2;
        if (memoriesSource == null || (mainStickerId = memoriesSource.getMainStickerId()) == null) {
            mainStickerId = aLambdaS94S1200000_12.s0;
        }
        infoSticker.setEffectId(mainStickerId);
        infoSticker.setLayerWeight(10);
        com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PublishConfig publishConfig = ((LaunchConfig) aLambdaS94S1200000_12.l1).getPublishConfig();
        if (publishConfig != null) {
            pair = MemoriesBizKt.LIZLLL(publishConfig);
        } else {
            pair = new Pair<>(Float.valueOf(0.2f), Float.valueOf(0.8f));
        }
        infoSticker.setOffset(pair);
        infoSticker.setScale(1.0f);
        infoSticker.setEndTime(30000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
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
        arrayList.add((StickerItemModel) aLambdaS94S1200000_12.l2);
        arrayList.add((StickerItemModel) aLambdaS94S1200000_12.l1);
        stickers.setStickerItems(arrayList);
        stickers.setWorkSpace(C2268221DjV.LIZ().LJJIJL().LIZIZ(aLambdaS94S1200000_12.s0, DraftResourceType.STICKER));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        FeedStructModel structModel = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(structModel, "structModel");
        if (Intrinsics.areEqual(C0Z41.LIZIZ(structModel), aLambdaS94S1200000_12.s0)) {
            AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) aLambdaS94S1200000_12.l2;
            String id = structModel.getId();
            if (id == null) {
                id = "";
            }
            aiCardClientDataHolder.getClass();
            String str = (String) ((Map) aiCardClientDataHolder.I.getValue()).get(id);
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                if (true ^ StringsKt__StringsKt.isBlank((StringBuilder) aLambdaS94S1200000_12.l1)) {
                    ((StringBuilder) aLambdaS94S1200000_12.l1).append("\n\n");
                }
                ((StringBuilder) aLambdaS94S1200000_12.l1).append(StringsKt__StringsKt.trim((CharSequence) str).toString());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        FeedStructModel structModel = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(structModel, "structModel");
        if (Intrinsics.areEqual(C0Z41.LIZIZ(structModel), aLambdaS94S1200000_12.s0)) {
            AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) aLambdaS94S1200000_12.l2;
            String id = structModel.getId();
            if (id == null) {
                id = "";
            }
            aiCardClientDataHolder.getClass();
            String str = (String) ((Map) aiCardClientDataHolder.I.getValue()).get(id);
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                if (true ^ StringsKt__StringsKt.isBlank((StringBuilder) aLambdaS94S1200000_12.l1)) {
                    ((StringBuilder) aLambdaS94S1200000_12.l1).append("\n\n");
                }
                ((StringBuilder) aLambdaS94S1200000_12.l1).append(StringsKt__StringsKt.trim((CharSequence) str).toString());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        String quickFlashTextInfo;
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.music(new ALambdaS94S1200000_12((RecordPresetResource) aLambdaS94S1200000_12.l1, aLambdaS94S1200000_12.s0, (C1343570kxU) aLambdaS94S1200000_12.l2, 43));
        camera.feature(new ALambdaS896S0100000_12((C1343570kxU) aLambdaS94S1200000_12.l2, 1042));
        C1343360kx9 c1343360kx9 = (C1343360kx9) ((C1343570kxU) aLambdaS94S1200000_12.l2).LIZIZ;
        RecordConfig recordConfig = c1343360kx9.LJJIZ;
        if (recordConfig != null && recordConfig.getQuickFlashTextInfo() != null && (quickFlashTextInfo = c1343360kx9.LJJIZ.getQuickFlashTextInfo()) != null) {
            camera.stickerConfig(new ALambdaS63S1000000_12(quickFlashTextInfo, 169));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS98S1200000_16((NewMomentEnterEditParam) aLambdaS94S1200000_12.l2, aLambdaS94S1200000_12.s0, (TEImageFactory.ImageInfo) aLambdaS94S1200000_12.l1, 34));
        GestureSupport gestureSupport = new GestureSupport(true, true, true, true, 1, null, null);
        gestureSupport.setTap(true);
        gestureSupport.setPan(false);
        gestureSupport.setPinch(true);
        gestureSupport.setRotate(false);
        pack.setGestureSupport(gestureSupport);
        pack.filter(new ALambdaS896S0100000_12((NewMomentEnterEditParam) aLambdaS94S1200000_12.l2, 1066));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            TakePhotoBridge takePhotoBridge = (TakePhotoBridge) aLambdaS94S1200000_12.l2;
            XBridgeMethod.Callback callback = (XBridgeMethod.Callback) aLambdaS94S1200000_12.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("result:");
            sb.append(iIntValue);
            XCoreBridgeMethod.onFailure$default(takePhotoBridge, callback, 0, StringBuilderCache.release(sb), null, 8, null);
        } else {
            C1893040zFj.LJFF(7, aLambdaS94S1200000_12.s0, new File(aLambdaS94S1200000_12.s0).getName(), false, false, null);
            XCoreBridgeMethod.onSuccess$default((TakePhotoBridge) aLambdaS94S1200000_12.l2, (XBridgeMethod.Callback) aLambdaS94S1200000_12.l1, new LinkedHashMap(), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        int i;
        File it = (File) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Uri uriFromFile = Uri.fromFile(it);
        ((UploadBusinessLicenseMethod) aLambdaS94S1200000_12.l2).v = C442640HHf.LIZ((File) aLambdaS94S1200000_12.l1);
        UploadBusinessLicenseMethod uploadBusinessLicenseMethod = (UploadBusinessLicenseMethod) aLambdaS94S1200000_12.l2;
        if (uploadBusinessLicenseMethod.x && (i = uploadBusinessLicenseMethod.y) > 0 && uploadBusinessLicenseMethod.v > i) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("upload_image_source", ((UploadBusinessLicenseMethod) aLambdaS94S1200000_12.l2).s);
            eventMapBuilderNewBuilder.appendParam("file_size", ((UploadBusinessLicenseMethod) aLambdaS94S1200000_12.l2).v);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("upload_business_license_use_compress_image", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod", "com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod$onActivityResult$disposable$1", "invoke", "(Ljava/io/File;)Ljava/io/File;", "0");
            BdFile bdFile = new BdFile("y+2T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJP3Ye36baTAhFJZS46vS", File.separator + System.currentTimeMillis() + aLambdaS94S1200000_12.s0);
            int i2 = ((UploadBusinessLicenseMethod) aLambdaS94S1200000_12.l2).y;
            String path = bdFile.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            it = C442640HHf.LIZJ(uriFromFile, i2, path);
            if (C442640HHf.LIZ(it) < ((UploadBusinessLicenseMethod) aLambdaS94S1200000_12.l2).v) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("upload_image_source", ((UploadBusinessLicenseMethod) aLambdaS94S1200000_12.l2).s);
                eventMapBuilderNewBuilder2.appendParam("file_size", Float.valueOf(((UploadBusinessLicenseMethod) aLambdaS94S1200000_12.l2).v));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("upload_business_license_compress_image_success", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod", "com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod$onActivityResult$disposable$1", "invoke", "(Ljava/io/File;)Ljava/io/File;", "0");
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        EcTokenBean ecTokenBean = (EcTokenBean) obj;
        String token = ecTokenBean.getToken();
        long epUid = ecTokenBean.getEpUid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getToken] token = ");
        sb.append(token);
        sb.append(", epUid = ");
        sb.append(epUid);
        sb.append(", status_code = ");
        sb.append(ecTokenBean.status_code);
        C501180JeL.LIZIZ(StringBuilderCache.release(sb));
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS94S1200000_12.l1;
        Result.m1866constructorimpl(ecTokenBean);
        cancellableContinuation.resumeWith(ecTokenBean);
        if (ecTokenBean.status_code == 0 && !TextUtils.isEmpty(token) && epUid != 0) {
            Keva kevaLIZLLL = ((CloudAlbumServiceImpl) aLambdaS94S1200000_12.l2).LIZLLL();
            String str = "";
            if (kevaLIZLLL != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cloud_album_token_of");
                String str2 = aLambdaS94S1200000_12.s0;
                if (str2 == null) {
                    str2 = "";
                }
                sb2.append(str2);
                kevaLIZLLL.storeString(StringBuilderCache.release(sb2), token);
            }
            Keva kevaLIZLLL2 = ((CloudAlbumServiceImpl) aLambdaS94S1200000_12.l2).LIZLLL();
            if (kevaLIZLLL2 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("cloud_album_epuid_of");
                String str3 = aLambdaS94S1200000_12.s0;
                if (str3 != null) {
                    str = str3;
                }
                sb3.append(str);
                kevaLIZLLL2.storeLong(StringBuilderCache.release(sb3), epUid);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS94S1200000_12 r8, java.lang.Object r9) {
        /*
            com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope r9 = (com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope) r9
            java.lang.String r0 = "$this$then"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Class<com.ss.android.ugc.aweme.services.IExternalService> r0 = com.ss.android.ugc.aweme.services.IExternalService.class
            java.lang.Object r0 = r9.getService(r0)
            com.ss.android.ugc.aweme.services.IExternalService r0 = (com.ss.android.ugc.aweme.services.IExternalService) r0
            com.ss.android.ugc.aweme.services.social.IVideoComposerService r3 = r0.videoComposerService()
            java.lang.Object r0 = r8.l2
            com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment r0 = (com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment) r0
            java.lang.String r2 = r8.s0
            r0.getClass()
            java.io.File r0 = X.C536530KuG.LIZJ()
            java.lang.String r1 = r0.getAbsolutePath()
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            android.net.Uri r7 = android.net.Uri.fromFile(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            r4 = 0
            r6 = 0
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getAvatarMedium()
            if (r0 == 0) goto La7
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto La7
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getAvatarMedium()
            if (r0 == 0) goto Lcb
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
        L6b:
            android.net.Uri r7 = android.net.Uri.parse(r0)
        L6f:
            if (r7 == 0) goto La7
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.familiar.presenter.AvatarAndNewUserVideoComposerPresenter.LIZ
            kotlin.jvm.internal.ALambdaS94S1200000_12 r5 = new kotlin.jvm.internal.ALambdaS94S1200000_12
            java.lang.Object r2 = r8.l1
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            java.lang.String r1 = r8.s0
            r0 = 29
            r5.<init>(r2, r1, r3, r0)
            boolean r0 = com.facebook.common.util.UriUtil.isNetworkUri(r7)
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r3.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r1 = r7.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.add(r1)
            r3.setUrlList(r2)
            X.0Jd6 r0 = new X.0Jd6
            r0.<init>()
            com.ss.android.ugc.aweme.base.FrescoHelper.loadBitmapSynchronized(r3, r4, r4, r0)
        La7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Laa:
            java.lang.String r0 = r7.getPath()
            if (r0 != 0) goto Lb4
            r5.invoke(r6)
            goto La7
        Lb4:
            r5.invoke(r0)     // Catch: java.lang.Throwable -> Lb8
            goto La7
        Lb8:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.fa.pre.ava11"
            java.lang.String r2 = "cal2imwborfoneus"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r5.invoke(r6)
            goto La7
        Lcb:
            r0 = r6
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS94S1200000_12.invoke$30(kotlin.jvm.internal.ALambdaS94S1200000_12, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        ShareContext shareContext;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS94S1200000_12.s0);
        bizData.setShootWay(((ShareDataWrapService) aLambdaS94S1200000_12.l2).LIZIZ.LJIIJ());
        bizData.setEnterFrom("open_platform_share");
        bizData.setShootEnterFrom("open_platform_share_record");
        BaseShareContext baseShareContext = (BaseShareContext) aLambdaS94S1200000_12.l1;
        if (baseShareContext instanceof ShareContext) {
            shareContext = (ShareContext) baseShareContext;
        } else {
            shareContext = null;
        }
        bizData.setShareContext(shareContext);
        PoiDetail poiDetail = ((ShareDataWrapService) aLambdaS94S1200000_12.l2).LIZIZ.LJJIIZ;
        if (poiDetail != null) {
            bizData.setPoi(new PoiInfo(poiDetail.getPoiId(), poiDetail.getPoiName(), null, null, null));
        }
        HashMap map = new HashMap();
        map.put("open_land_page_type", "shoot_page");
        map.put("open_platform_share_from", "sdk");
        map.put("is_open_platform", ProfileManager.VERSION);
        map.put("opensdk_type", "shoot");
        String str = ((BaseShareContext) aLambdaS94S1200000_12.l1).mClientKey;
        if (str == null) {
            str = "";
        }
        map.put("client_key", str);
        bizData.setPublishTrackJson(map);
        HashMap map2 = new HashMap();
        map2.put("enter_video_edit_page", map);
        bizData.setComposerMob(map2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        String enterFrom;
        String sticker;
        String shootWay;
        String creationId;
        RecordPresetResource recordPresetResource;
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        BizData bizData = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        String enterMethod = null;
        if (bizData != null) {
            enterFrom = bizData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("search_params", aLambdaS94S1200000_12.s0);
        MainShootBizData mainShootBizData = (MainShootBizData) aLambdaS94S1200000_12.l2;
        if (mainShootBizData == null || (sticker = mainShootBizData.getSticker()) == null) {
            sticker = "";
        }
        creativeMobEvent.appendParam("prop_id", sticker);
        BizData bizData2 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData2 != null) {
            shootWay = bizData2.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        BizData bizData3 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData3 != null) {
            enterMethod = bizData3.getEnterMethod();
        }
        creativeMobEvent.appendParam("enter_method", enterMethod);
        MainShootBizData mainShootBizData2 = (MainShootBizData) aLambdaS94S1200000_12.l2;
        Creation creation = (Creation) aLambdaS94S1200000_12.l1;
        if (mainShootBizData2 != null && (recordPresetResource = mainShootBizData2.getRecordPresetResource()) != null) {
            Effect effect = recordPresetResource.getEffect();
            if (effect != null && (effectId = effect.getEffectId()) != null) {
                creativeMobEvent.appendParam("prop_id", effectId);
            }
            String effectId2 = recordPresetResource.getEffectId();
            if (effectId2 != null) {
                creativeMobEvent.appendParam("prop_id", effectId2);
            }
        }
        BizData bizData4 = creation.getBizData();
        if (bizData4 != null && (creationId = bizData4.getCreationId()) != null) {
            creativeMobEvent.appendParam("creation_id", creationId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        int i;
        File it = (File) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Uri uriFromFile = Uri.fromFile(it);
        ((UploadBusinessLicenseBulletMethod) aLambdaS94S1200000_12.l2).v = C442640HHf.LIZ((File) aLambdaS94S1200000_12.l1);
        UploadBusinessLicenseBulletMethod uploadBusinessLicenseBulletMethod = (UploadBusinessLicenseBulletMethod) aLambdaS94S1200000_12.l2;
        if (uploadBusinessLicenseBulletMethod.x && (i = uploadBusinessLicenseBulletMethod.y) > 0 && uploadBusinessLicenseBulletMethod.v > i) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("upload_image_source", ((UploadBusinessLicenseBulletMethod) aLambdaS94S1200000_12.l2).s);
            eventMapBuilderNewBuilder.appendParam("file_size", ((UploadBusinessLicenseBulletMethod) aLambdaS94S1200000_12.l2).v);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("upload_business_license_use_compress_image", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod", "com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod$onActivityResult$disposable$1", "invoke", "(Ljava/io/File;)Ljava/io/File;", "0");
            BdFile bdFile = new BdFile("y+2T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJP3Ye36baTAhFJZS46vS", File.separator + System.currentTimeMillis() + aLambdaS94S1200000_12.s0);
            int i2 = ((UploadBusinessLicenseBulletMethod) aLambdaS94S1200000_12.l2).y;
            String path = bdFile.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            it = C442640HHf.LIZJ(uriFromFile, i2, path);
            if (C442640HHf.LIZ(it) < ((UploadBusinessLicenseBulletMethod) aLambdaS94S1200000_12.l2).v) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("upload_image_source", ((UploadBusinessLicenseBulletMethod) aLambdaS94S1200000_12.l2).s);
                eventMapBuilderNewBuilder2.appendParam("file_size", Float.valueOf(((UploadBusinessLicenseBulletMethod) aLambdaS94S1200000_12.l2).v));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("upload_business_license_compress_image_success", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod", "com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod$onActivityResult$disposable$1", "invoke", "(Ljava/io/File;)Ljava/io/File;", "0");
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        ImShootBaseData baseData;
        ImShootBaseData baseData2;
        ImShootBaseData baseData3;
        ImShootBaseData baseData4;
        ImShootBaseData baseData5;
        ImShootBaseData baseData6;
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            Activity activity = (Activity) aLambdaS94S1200000_12.l1;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                C1745020vOz.LJIIIIZZ(activity, activity.getString(R.string.__res_0x7f113f8c), 0, 8);
            } else {
                Task.call(new ACallableS399S0100000_12(activity, 1), Task.UI_THREAD_EXECUTOR);
            }
        } else {
            String str2 = aLambdaS94S1200000_12.s0;
            String strValueOf = String.valueOf(((Message) aLambdaS94S1200000_12.l2).getMsgType());
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", str2);
            c1849320y7D.LJJIFFI("msg_type", strValueOf);
            C1866710yZG.LJFF("im_media_msg_edit", c1849320y7D.builder());
            if (IMEditUseIncreaseModeExp.LIZ()) {
                Lazy lazy = ToolsServiceHelper.LIZ;
                Activity activity2 = (Activity) aLambdaS94S1200000_12.l1;
                IMStartEditPageParam iMStartEditPageParam = new IMStartEditPageParam(new ImShootBaseData(), 0, false, null, null, -1, null, null, false);
                String str3 = aLambdaS94S1200000_12.s0;
                Message message = (Message) aLambdaS94S1200000_12.l2;
                iMStartEditPageParam.getBaseData().setShootWay("im_shoot");
                iMStartEditPageParam.getBaseData().setImEntrance(str3);
                iMStartEditPageParam.getBaseData().setEnterMethod(str3);
                iMStartEditPageParam.getBaseData().setEnterFrom("chat");
                iMStartEditPageParam.getBaseData().setImFinishActivity(false);
                iMStartEditPageParam.getBaseData().setConversationId(message.getConversationId());
                ArrayList arrayList = new ArrayList();
                Intrinsics.checkNotNull(str);
                arrayList.add(new InputMediaInfo(str, null));
                iMStartEditPageParam.setEditMediaList(arrayList);
                iMStartEditPageParam.setForceUseIncreaseMode(true);
                ToolsServiceHelper.LJIIJJI(activity2, iMStartEditPageParam);
            } else {
                Lazy lazy2 = ToolsServiceHelper.LIZ;
                Activity activity3 = (Activity) aLambdaS94S1200000_12.l1;
                InfiniIMShareModel infiniIMShareModel = new InfiniIMShareModel(false, false, false, false, false, new HashMap(), null, null, null, null, null, null, null, null, 0, null, false, false, false, false, false, null, null, null, null, null, false, null, false, new IMStartEditPageParam(new ImShootBaseData(), 0, false, null, null, -1, null, null, false));
                String str4 = aLambdaS94S1200000_12.s0;
                Message message2 = (Message) aLambdaS94S1200000_12.l2;
                IMStartEditPageParam startEditPageParam = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Intrinsics.checkNotNull(str);
                    arrayList2.add(new InputMediaInfo(str, null));
                    startEditPageParam.setEditMediaList(arrayList2);
                }
                IMStartEditPageParam startEditPageParam2 = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam2 != null && (baseData6 = startEditPageParam2.getBaseData()) != null) {
                    baseData6.setShootWay("im_shoot");
                }
                IMStartEditPageParam startEditPageParam3 = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam3 != null && (baseData5 = startEditPageParam3.getBaseData()) != null) {
                    baseData5.setImEntrance(str4);
                }
                IMStartEditPageParam startEditPageParam4 = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam4 != null && (baseData4 = startEditPageParam4.getBaseData()) != null) {
                    baseData4.setEnterMethod(str4);
                }
                IMStartEditPageParam startEditPageParam5 = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam5 != null && (baseData3 = startEditPageParam5.getBaseData()) != null) {
                    baseData3.setEnterFrom("chat");
                }
                IMStartEditPageParam startEditPageParam6 = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam6 != null && (baseData2 = startEditPageParam6.getBaseData()) != null) {
                    baseData2.setImFinishActivity(false);
                }
                IMStartEditPageParam startEditPageParam7 = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam7 != null && (baseData = startEditPageParam7.getBaseData()) != null) {
                    baseData.setConversationId(message2.getConversationId());
                }
                ToolsServiceHelper.LJIIJ(activity3, infiniIMShareModel);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        Text text = (Text) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        Ref.IntRef intRef = new Ref.IntRef();
        User user = (User) aLambdaS94S1200000_12.l2;
        if (user != null) {
            text.mentionMarker(new ALambdaS485S0200000_12(intRef, user, 300));
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(((User) aLambdaS94S1200000_12.l2).getNickname());
            text.setBody(StringBuilderCache.release(sb));
            intRef.element += ((User) aLambdaS94S1200000_12.l2).getNickname().length() + 1;
        }
        intRef.element++;
        if (text.getBody() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(text.getBody());
            sb2.append(' ');
            text.setBody(StringBuilderCache.release(sb2));
        }
        List<AVChallenge> list = (List) aLambdaS94S1200000_12.l1;
        if (list != null) {
            for (AVChallenge aVChallenge : list) {
                text.hashtagMarker(new ALambdaS485S0200000_12(intRef, aVChallenge, 301));
                if (text.getBody() == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('#');
                    sb3.append(aVChallenge.challengeName);
                    text.setBody(StringBuilderCache.release(sb3));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(text.getBody());
                    sb4.append('#');
                    sb4.append(aVChallenge.challengeName);
                    text.setBody(StringBuilderCache.release(sb4));
                }
                intRef.element = intRef.element + aVChallenge.challengeName.length() + 1 + 1;
                if (text.getBody() != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(text.getBody());
                    sb5.append(' ');
                    text.setBody(StringBuilderCache.release(sb5));
                }
            }
        }
        String str = "";
        if (text.getBody() != null) {
            String str2 = aLambdaS94S1200000_12.s0;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(text.getBody());
            if (str2 != null) {
                str = str2;
            }
            sb6.append(str);
            text.setBody(StringBuilderCache.release(sb6));
        } else {
            String str3 = aLambdaS94S1200000_12.s0;
            if (str3 != null) {
                str = str3;
            }
            text.setBody(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        Ref.IntRef intRef = new Ref.IntRef();
        User user = (User) aLambdaS94S1200000_12.l2;
        if (user != null) {
            text.mentionMarker(new ALambdaS485S0200000_12(intRef, user, 302));
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(((User) aLambdaS94S1200000_12.l2).getNickname());
            text.setBody(StringBuilderCache.release(sb));
            intRef.element += ((User) aLambdaS94S1200000_12.l2).getNickname().length() + 1;
        }
        intRef.element++;
        if (text.getBody() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(text.getBody());
            sb2.append(' ');
            text.setBody(StringBuilderCache.release(sb2));
        }
        List<AVChallenge> list = (List) aLambdaS94S1200000_12.l1;
        if (list != null) {
            for (AVChallenge aVChallenge : list) {
                text.hashtagMarker(new ALambdaS485S0200000_12(intRef, aVChallenge, 303));
                if (text.getBody() == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('#');
                    sb3.append(aVChallenge.challengeName);
                    text.setBody(StringBuilderCache.release(sb3));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(text.getBody());
                    sb4.append('#');
                    sb4.append(aVChallenge.challengeName);
                    text.setBody(StringBuilderCache.release(sb4));
                }
                intRef.element = intRef.element + aVChallenge.challengeName.length() + 1 + 1;
                if (text.getBody() != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(text.getBody());
                    sb5.append(' ');
                    text.setBody(StringBuilderCache.release(sb5));
                }
            }
        }
        String str = "";
        if (text.getBody() != null) {
            String str2 = aLambdaS94S1200000_12.s0;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(text.getBody());
            if (str2 != null) {
                str = str2;
            }
            sb6.append(str);
            text.setBody(StringBuilderCache.release(sb6));
        } else {
            String str3 = aLambdaS94S1200000_12.s0;
            if (str3 != null) {
                str = str3;
            }
            text.setBody(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) {
        String str;
        String strLIZ;
        String str2;
        Integer numValueOf;
        Integer numValueOf2;
        boolean z;
        int size;
        int size2;
        int size3;
        PoiStruct poiStruct;
        String str3;
        int size4;
        int size5;
        String strLIZJ;
        String str4;
        String strValueOf;
        C543690LDw c543690LDw;
        C543680LDv c543680LDv;
        C543690LDw c543690LDw2;
        ArrayList<C543640LDr> arrayList;
        ArrayList<C543650LDs> arrayList2;
        C543680LDv c543680LDv2;
        ArrayList<C543630LDq> arrayList3;
        ArrayList<C543620LDp> arrayList4;
        ArrayList<C543660LDt> arrayList5;
        int size6;
        int size7;
        int size8;
        int i;
        int size9;
        int size10;
        String strLIZJ2;
        String str5;
        C543690LDw c543690LDw3;
        C543680LDv c543680LDv3;
        ArrayList<C543640LDr> arrayList6;
        ArrayList<C543650LDs> arrayList7;
        ArrayList<C543630LDq> arrayList8;
        ArrayList<C543620LDp> arrayList9;
        ArrayList<C543660LDt> arrayList10;
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0LFG c0lfg = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJIL;
        if (c0lfg != null) {
            str = c0lfg.LIZ;
        } else {
            str = null;
        }
        it.addValuePair("bg_music_id", str);
        it.addValuePair("anchor_poi_id", ((C0LFF) aLambdaS94S1200000_12.l1).LJJIIJZLJL);
        it.addValuePair("anchor_info", ((ShareContext) aLambdaS94S1200000_12.l2).mAnchorInfo);
        C0LEP c0lepLJI = ((C0LFF) aLambdaS94S1200000_12.l1).LJI();
        if (c0lepLJI != null) {
            strLIZ = c0lepLJI.LIZ();
        } else {
            strLIZ = null;
        }
        it.addValuePair("anchor_micro_app_id", strLIZ);
        C543700LDx c543700LDx = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJ;
        if (c543700LDx != null) {
            str2 = c543700LDx.LIZIZ;
        } else {
            str2 = null;
        }
        it.addValuePair(MiPushMessage.KEY_TITLE, str2);
        it.addValuePair("stage", aLambdaS94S1200000_12.s0);
        PrivateStatus privateStatus = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJJ;
        if (privateStatus != null) {
            numValueOf = Integer.valueOf(privateStatus.type);
        } else {
            numValueOf = null;
        }
        it.addValuePair("private_status", numValueOf);
        DownloadType downloadType = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJJI;
        if (downloadType != null) {
            numValueOf2 = Integer.valueOf(downloadType.type);
        } else {
            numValueOf2 = null;
        }
        it.addValuePair("download_type", numValueOf2);
        it.addValuePair("need_callback_item_id", Boolean.valueOf(((C0LFF) aLambdaS94S1200000_12.l1).LJJJLZIJ));
        int i2 = 1;
        if (((C0LFF) aLambdaS94S1200000_12.l1).LJJJZ != null) {
            z = true;
        } else {
            z = false;
        }
        it.addValuePair("has_set_capcut_cover", Boolean.valueOf(z));
        if (Intrinsics.areEqual(aLambdaS94S1200000_12.s0, "start")) {
            C543700LDx c543700LDx2 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJ;
            if (c543700LDx2 != null && (arrayList10 = c543700LDx2.LIZLLL) != null) {
                size6 = arrayList10.size();
            } else {
                size6 = 0;
            }
            it.addValuePair("title_hashtag_count", Integer.valueOf(size6));
            C543700LDx c543700LDx3 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJ;
            if (c543700LDx3 != null && (arrayList9 = c543700LDx3.LJ) != null) {
                size7 = arrayList9.size();
            } else {
                size7 = 0;
            }
            it.addValuePair("title_mention_count", Integer.valueOf(size7));
            C543710LDy c543710LDy = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy != null && (arrayList8 = c543710LDy.LIZIZ) != null) {
                size8 = arrayList8.size();
            } else {
                size8 = 0;
            }
            it.addValuePair("sticker_mention_count", Integer.valueOf(size8));
            C543710LDy c543710LDy2 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy2 != null && c543710LDy2.LIZLLL != null) {
                i = 1;
            } else {
                i = 0;
            }
            it.addValuePair("sticker_poi_count", Integer.valueOf(i));
            C543710LDy c543710LDy3 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy3 != null && (arrayList7 = c543710LDy3.LIZ) != null) {
                size9 = arrayList7.size();
            } else {
                size9 = 0;
            }
            it.addValuePair("sticker_hashtag_count", Integer.valueOf(size9));
            C543710LDy c543710LDy4 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy4 != null && (arrayList6 = c543710LDy4.LIZJ) != null) {
                size10 = arrayList6.size();
            } else {
                size10 = 0;
            }
            it.addValuePair("sticker_custom_count", Integer.valueOf(size10));
            C543710LDy c543710LDy5 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy5 == null || c543710LDy5.LJ == null) {
                i2 = 0;
            }
            it.addValuePair("sticker_quick_flash_count", Integer.valueOf(i2));
            C543710LDy c543710LDy6 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy6 != null && (c543680LDv3 = c543710LDy6.LIZLLL) != null) {
                strLIZJ2 = c543680LDv3.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            it.addValuePair("sticker_poi_id", strLIZJ2);
            C543710LDy c543710LDy7 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy7 != null && (c543690LDw3 = c543710LDy7.LJ) != null) {
                str5 = c543690LDw3.LJIIJ;
            } else {
                str5 = null;
            }
            it.addValuePair("sticker_quick_flash_text_info", str5);
        } else if (Intrinsics.areEqual(aLambdaS94S1200000_12.s0, "middle")) {
            C543700LDx c543700LDx4 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJ;
            if (c543700LDx4 != null && (arrayList5 = c543700LDx4.LIZLLL) != null) {
                ArrayList arrayList11 = new ArrayList();
                Iterator<C543660LDt> it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    C543660LDt next = it2.next();
                    if (next.LIZ()) {
                        arrayList11.add(next);
                    }
                }
                size = arrayList11.size();
            } else {
                size = 0;
            }
            it.addValuePair("title_hashtag_count", Integer.valueOf(size));
            C543700LDx c543700LDx5 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJ;
            if (c543700LDx5 != null && (arrayList4 = c543700LDx5.LJ) != null) {
                ArrayList arrayList12 = new ArrayList();
                Iterator<C543620LDp> it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    C543620LDp next2 = it3.next();
                    C543620LDp c543620LDp = next2;
                    if (c543620LDp.LIZIZ() && c543620LDp.LJ) {
                        arrayList12.add(next2);
                    }
                }
                size2 = arrayList12.size();
            } else {
                size2 = 0;
            }
            it.addValuePair("title_mention_count", Integer.valueOf(size2));
            C543710LDy c543710LDy8 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy8 != null && (arrayList3 = c543710LDy8.LIZIZ) != null) {
                ArrayList arrayList13 = new ArrayList();
                Iterator<C543630LDq> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    C543630LDq next3 = it4.next();
                    if (next3.LIZIZ()) {
                        arrayList13.add(next3);
                    }
                }
                size3 = arrayList13.size();
            } else {
                size3 = 0;
            }
            it.addValuePair("sticker_mention_count", Integer.valueOf(size3));
            C543710LDy c543710LDy9 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy9 != null && (c543680LDv2 = c543710LDy9.LIZLLL) != null) {
                poiStruct = c543680LDv2.LJIIJ;
            } else {
                poiStruct = null;
            }
            if (poiStruct != null) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            it.addValuePair("sticker_poi_count", str3);
            C543710LDy c543710LDy10 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy10 != null && (arrayList2 = c543710LDy10.LIZ) != null) {
                ArrayList arrayList14 = new ArrayList();
                Iterator<C543650LDs> it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    C543650LDs next4 = it5.next();
                    if (next4.LIZIZ()) {
                        arrayList14.add(next4);
                    }
                }
                size4 = arrayList14.size();
            } else {
                size4 = 0;
            }
            it.addValuePair("sticker_hashtag_count", Integer.valueOf(size4));
            C543710LDy c543710LDy11 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy11 != null && (arrayList = c543710LDy11.LIZJ) != null) {
                ArrayList arrayList15 = new ArrayList();
                Iterator<C543640LDr> it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    C543640LDr next5 = it6.next();
                    if (next5.LIZIZ()) {
                        arrayList15.add(next5);
                    }
                }
                size5 = arrayList15.size();
            } else {
                size5 = 0;
            }
            it.addValuePair("sticker_custom_count", Integer.valueOf(size5));
            C543710LDy c543710LDy12 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy12 == null || (c543690LDw2 = c543710LDy12.LJ) == null || !c543690LDw2.LIZ()) {
                i2 = 0;
            }
            it.addValuePair("sticker_quick_flash_count", Integer.valueOf(i2));
            C543710LDy c543710LDy13 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy13 != null && (c543680LDv = c543710LDy13.LIZLLL) != null) {
                strLIZJ = c543680LDv.LIZJ();
            } else {
                strLIZJ = null;
            }
            it.addValuePair("sticker_poi_id", strLIZJ);
            C543710LDy c543710LDy14 = ((C0LFF) aLambdaS94S1200000_12.l1).LJJJI;
            if (c543710LDy14 != null && (c543690LDw = c543710LDy14.LJ) != null) {
                str4 = c543690LDw.LJIIJ;
            } else {
                str4 = null;
            }
            it.addValuePair("sticker_quick_flash_text_info", str4);
            ShareContext shareContext = (ShareContext) aLambdaS94S1200000_12.l2;
            if (shareContext.mMicroAppInfo != null) {
                strValueOf = "4";
            } else if (((C0LFF) aLambdaS94S1200000_12.l1).LJJIIZ != null) {
                strValueOf = "2";
            } else {
                String str6 = shareContext.mAnchorInfo;
                if (str6 != null) {
                    try {
                        strValueOf = String.valueOf(((C544110LFm) GsonUtil.fromJson(str6, C544110LFm.class)).LIZ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ShareMobExtKt$mobShareParamUse$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    strValueOf = "";
                }
            }
            it.addValuePair("anchor_type", strValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS94S1200000_12 aLambdaS94S1200000_12, Object obj) throws NumberFormatException {
        String shootWay;
        String enterFrom;
        String shootEnterFrom;
        String effectId;
        String propReqId;
        EditorComposer infiniEditor;
        String stickerId;
        GlobalStickersConfig globalStickers;
        List<QuickFlashStickerConfig> quickFlashSticker;
        QuickFlashStickerConfig quickFlashStickerConfig;
        EditorComposer infiniEditor2;
        String textInfo;
        GlobalStickersConfig globalStickers2;
        List<QuickFlashStickerConfig> quickFlashSticker2;
        QuickFlashStickerConfig quickFlashStickerConfig2;
        EditorComposer infiniEditor3;
        Object objValueOf;
        GlobalStickersConfig globalStickers3;
        List<QuickFlashStickerConfig> quickFlashSticker3;
        QuickFlashStickerConfig quickFlashStickerConfig3;
        QuickFlashStickerStyleType flashStyleType;
        String str;
        String id;
        String musicPublishFrom;
        String activityMobJson;
        BizDataCompat bizDataCompat;
        boolean zAreEqual;
        boolean z;
        String effectId2;
        BizDataSchemaCompat bizDataSchemaCompat;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        Long lValueOf;
        MVDataConfig mvData;
        Integer numIsDynamicTemplate;
        Integer coldStartPlayCnt;
        String shootWay2;
        ComposerPassData composerPassData;
        IMRecognizeSenseEntryData recognizeSenseData;
        String str2;
        String str3;
        Map<String, String> feParams;
        Map<String, String> feParams2;
        InfiniIMShareModel infiniIMShareModel;
        BizDataCompat bizDataCompat2;
        Map<PassDataType, ComposerPassData> composerPassData2;
        EditorAIGCEffect aigcEffect;
        Map<String, String> coreTrackParams;
        Set<Map.Entry<String, String>> setEntrySet;
        DataConfig dataConfig;
        Map<String, String> passThrough;
        com.ss.ugc.aweme.creation.Activity activity;
        DuetMovie duetMovie;
        String fromGroupId;
        CameraMusic music;
        Map<String, String> coreTrackParams2;
        CameraSticker stickerConfig;
        QuickFlashStickerConfig quickFlashSticker4;
        CameraSticker stickerConfig2;
        QuickFlashStickerConfig quickFlashSticker5;
        CameraSticker stickerConfig3;
        QuickFlashStickerConfig quickFlashSticker6;
        com.ss.ugc.aweme.creation.camera.Effect effect;
        EditorEffect effect2;
        com.ss.ugc.aweme.creation.camera.Effect effect3;
        String enterMethod;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS94S1200000_12.s0);
        BizData bizData = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        String str4 = "composer";
        if (bizData == null || (shootWay = bizData.getShootWay()) == null) {
            shootWay = "composer";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        BizData bizData2 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData2 == null || (enterFrom = bizData2.getEnterFrom()) == null) {
            enterFrom = "composer";
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        BizData bizData3 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData3 == null || (shootEnterFrom = bizData3.getShootEnterFrom()) == null) {
            shootEnterFrom = "composer";
        }
        creativeMobEvent.appendParam("shoot_enter_from", shootEnterFrom);
        BizData bizData4 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData4 != null && (enterMethod = bizData4.getEnterMethod()) != null) {
            str4 = enterMethod;
        }
        creativeMobEvent.appendParam("enter_method", str4);
        AVMobServiceImpl aVMobServiceImpl = (AVMobServiceImpl) aLambdaS94S1200000_12.l2;
        Creation creation = (Creation) aLambdaS94S1200000_12.l1;
        aVMobServiceImpl.getClass();
        CameraComposer camera = creation.getCamera();
        if (camera != null && (effect3 = camera.getEffect()) != null) {
            effectId = effect3.getId();
        } else {
            effectId = null;
        }
        if (TextUtils.isEmpty(effectId)) {
            EditorComposer infiniEditor4 = creation.getInfiniEditor();
            if (infiniEditor4 != null && (effect2 = infiniEditor4.getEffect()) != null) {
                effectId = effect2.getEffectId();
            } else {
                effectId = null;
            }
            if (TextUtils.isEmpty(effectId)) {
                effectId = null;
            }
        }
        creativeMobEvent.appendParam("prop_id", effectId);
        CameraComposer camera2 = ((Creation) aLambdaS94S1200000_12.l1).getCamera();
        String str5 = "0";
        if (camera2 == null || (effect = camera2.getEffect()) == null || (propReqId = effect.getPropReqId()) == null) {
            propReqId = "0";
        }
        creativeMobEvent.appendParam("prop_req_id", propReqId);
        CameraComposer camera3 = ((Creation) aLambdaS94S1200000_12.l1).getCamera();
        String str6 = "";
        if ((camera3 == null || (stickerConfig3 = camera3.getStickerConfig()) == null || (quickFlashSticker6 = stickerConfig3.getQuickFlashSticker()) == null || (stickerId = quickFlashSticker6.getStickerId()) == null) && ((infiniEditor = ((Creation) aLambdaS94S1200000_12.l1).getInfiniEditor()) == null || (globalStickers = infiniEditor.getGlobalStickers()) == null || (quickFlashSticker = globalStickers.getQuickFlashSticker()) == null || (quickFlashStickerConfig = (QuickFlashStickerConfig) CollectionsKt___CollectionsKt.firstOrNull((List) quickFlashSticker)) == null || (stickerId = quickFlashStickerConfig.getStickerId()) == null)) {
            stickerId = "";
        }
        creativeMobEvent.appendParam("flash_mob_id", stickerId);
        CameraComposer camera4 = ((Creation) aLambdaS94S1200000_12.l1).getCamera();
        if ((camera4 == null || (stickerConfig2 = camera4.getStickerConfig()) == null || (quickFlashSticker5 = stickerConfig2.getQuickFlashSticker()) == null || (textInfo = quickFlashSticker5.getTextInfo()) == null) && ((infiniEditor2 = ((Creation) aLambdaS94S1200000_12.l1).getInfiniEditor()) == null || (globalStickers2 = infiniEditor2.getGlobalStickers()) == null || (quickFlashSticker2 = globalStickers2.getQuickFlashSticker()) == null || (quickFlashStickerConfig2 = (QuickFlashStickerConfig) CollectionsKt___CollectionsKt.firstOrNull((List) quickFlashSticker2)) == null || (textInfo = quickFlashStickerConfig2.getTextInfo()) == null)) {
            textInfo = "";
        }
        creativeMobEvent.appendParam("flash_mob_title", textInfo);
        CameraComposer camera5 = ((Creation) aLambdaS94S1200000_12.l1).getCamera();
        if ((camera5 == null || (stickerConfig = camera5.getStickerConfig()) == null || (quickFlashSticker4 = stickerConfig.getQuickFlashSticker()) == null || (flashStyleType = quickFlashSticker4.getFlashStyleType()) == null) && ((infiniEditor3 = ((Creation) aLambdaS94S1200000_12.l1).getInfiniEditor()) == null || (globalStickers3 = infiniEditor3.getGlobalStickers()) == null || (quickFlashSticker3 = globalStickers3.getQuickFlashSticker()) == null || (quickFlashStickerConfig3 = (QuickFlashStickerConfig) CollectionsKt___CollectionsKt.firstOrNull((List) quickFlashSticker3)) == null || (flashStyleType = quickFlashStickerConfig3.getFlashStyleType()) == null)) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(flashStyleType.getValue());
        }
        creativeMobEvent.appendParam("flash_mob_type", objValueOf);
        creativeMobEvent.appendParam("flash_mob_title_from", "auto");
        BizData bizData5 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData5 != null && (coreTrackParams2 = bizData5.getCoreTrackParams()) != null) {
            str = coreTrackParams2.get("previous_page");
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("previous_page", str);
        CameraComposer camera6 = ((Creation) aLambdaS94S1200000_12.l1).getCamera();
        if (camera6 == null || (music = camera6.getMusic()) == null || (id = music.getId()) == null) {
            id = "";
        }
        creativeMobEvent.appendParam("music_id", id);
        creativeMobEvent.appendParam("last_group_id", ((C20844016ah) C2268221DjV.LIZ().LJJJJIZL()).LIZIZ());
        creativeMobEvent.appendParam("publish_cnt", ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().getPublishTaskSize());
        BizData bizData6 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData6 != null) {
            musicPublishFrom = bizData6.getMusicPublishFrom();
        } else {
            musicPublishFrom = null;
        }
        C0TRM.LJIILL(musicPublishFrom, creativeMobEvent);
        BizData bizData7 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData7 != null && (fromGroupId = bizData7.getFromGroupId()) != null) {
            str6 = fromGroupId;
        }
        creativeMobEvent.appendParam("from_group_id", str6);
        C0TRM.LJIILLIIL(null, creativeMobEvent);
        C0TRM.LJIJ(creativeMobEvent);
        CameraComposer camera7 = ((Creation) aLambdaS94S1200000_12.l1).getCamera();
        if (camera7 != null && (duetMovie = camera7.getDuetMovie()) != null) {
            creativeMobEvent.appendParam("duet_group_id", duetMovie.getDuetGroupId());
            creativeMobEvent.appendParam("duet_original_group_id", duetMovie.getDuetOriginalGroupId());
        }
        BizData bizData8 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData8 != null && (activity = bizData8.getActivity()) != null) {
            activityMobJson = activity.getActivityMobJson();
        } else {
            activityMobJson = null;
        }
        C0TRM.LJIILJJIL(activityMobJson, creativeMobEvent);
        BizData bizData9 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData9 != null && (passThrough = bizData9.getPassThrough()) != null) {
            for (Map.Entry<String, String> entry : passThrough.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        BizData bizData10 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData10 instanceof BizDataCompat) {
            bizDataCompat = (BizDataCompat) bizData10;
        } else {
            bizDataCompat = null;
        }
        if (bizDataCompat != null) {
            zAreEqual = Intrinsics.areEqual(bizDataCompat.isImageTemplateSticker(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual || ((dataConfig = ((Creation) aLambdaS94S1200000_12.l1).getDataConfig()) != null && dataConfig.getNoteConfig() != null)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str5 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_note", str5);
        BizData bizData11 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData11 != null && (coreTrackParams = bizData11.getCoreTrackParams()) != null && (setEntrySet = coreTrackParams.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                creativeMobEvent.appendParam((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        EditorComposer infiniEditor5 = ((Creation) aLambdaS94S1200000_12.l1).getInfiniEditor();
        if (infiniEditor5 != null && (aigcEffect = infiniEditor5.getAigcEffect()) != null) {
            effectId2 = aigcEffect.getEffectId();
        } else {
            effectId2 = null;
        }
        if (!TextUtils.isEmpty(effectId2)) {
            creativeMobEvent.appendParam("is_sticker_aigc", ProfileManager.VERSION);
        }
        BizData bizData12 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData12 != null && (shootWay2 = bizData12.getShootWay()) != null && C701330RWe.LJJIJIIJIL(shootWay2)) {
            BizData bizData13 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
            if ((bizData13 instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData13) != null && (composerPassData2 = bizDataCompat2.getComposerPassData()) != null) {
                composerPassData = composerPassData2.get(PassDataType.IM_SHARE);
            } else {
                composerPassData = null;
            }
            if ((composerPassData instanceof InfiniIMShareModel) && (infiniIMShareModel = (InfiniIMShareModel) composerPassData) != null) {
                recognizeSenseData = infiniIMShareModel.getRecognizeSenseData();
            } else {
                recognizeSenseData = null;
            }
            if (recognizeSenseData == null || (feParams2 = recognizeSenseData.getFeParams()) == null || (str2 = feParams2.get("params_for_activity")) == null) {
                str2 = "2025mango";
            }
            creativeMobEvent.appendParam("params_for_activity", str2);
            if (recognizeSenseData != null && (feParams = recognizeSenseData.getFeParams()) != null) {
                str3 = feParams.get("activity_enter_from");
            } else {
                str3 = null;
            }
            creativeMobEvent.appendParam("activity_enter_from", str3);
        }
        creativeMobEvent.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        BizData bizData14 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if (bizData14 != null && (coldStartPlayCnt = bizData14.getColdStartPlayCnt()) != null && coldStartPlayCnt.intValue() > 0) {
            creativeMobEvent.appendParam("cold_start_play_cnt", coldStartPlayCnt.intValue());
        }
        BizData bizData15 = ((Creation) aLambdaS94S1200000_12.l1).getBizData();
        if ((bizData15 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData15) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("shoot")) != null) {
            Creation creation2 = (Creation) aLambdaS94S1200000_12.l1;
            for (Map.Entry<String, String> entry3 : map.entrySet()) {
                if (TextUtils.equals(entry3.getKey(), "mv_type")) {
                    int i = Integer.parseInt(entry3.getValue());
                    boolean zLIZ = MobMvTypeUnifiedSwitch.LIZ();
                    DataConfig dataConfig2 = creation2.getDataConfig();
                    if (dataConfig2 != null && (mvData = dataConfig2.getMvData()) != null && (numIsDynamicTemplate = mvData.isDynamicTemplate()) != null) {
                        lValueOf = Long.valueOf(numIsDynamicTemplate.intValue());
                    } else {
                        lValueOf = null;
                    }
                    creativeMobEvent.appendParamIfNotEmpty(entry3.getKey(), GenericTemplateExtKt.LJ(zLIZ, i, lValueOf));
                } else {
                    creativeMobEvent.appendParamIfNotEmpty(entry3.getKey(), entry3.getValue());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(C0LFF c0lff, ShareContext shareContext, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0lff;
        this.l2 = shareContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(CancellableContinuation cancellableContinuation, CancellableContinuation<? super EcTokenBean> cancellableContinuation2, CloudAlbumServiceImpl cloudAlbumServiceImpl, String str) {
        super(1);
        this.$t = str;
        this.l1 = cancellableContinuation;
        this.l2 = cancellableContinuation2;
        this.s0 = cloudAlbumServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(Function1 function1, Function1<? super Integer, Unit> function12, IExternalService iExternalService, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.l2 = function12;
        this.s0 = iExternalService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(Activity activity, InterfaceC1340650ksm interfaceC1340650ksm, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.l2 = interfaceC1340650ksm;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(String str, String str2, List<String> list, AIPublishModel aIPublishModel) {
        super(1);
        this.$t = aIPublishModel;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(String str, NaviPublishMediaInfo naviPublishMediaInfo, AnchorDsl anchorDsl, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = naviPublishMediaInfo;
        this.l1 = anchorDsl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1200000_12(String str, Message message, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = message;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S1200000_12(String str, String str2, Ref.BooleanRef booleanRef, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = booleanRef;
    }
}
