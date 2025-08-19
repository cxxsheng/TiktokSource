package kotlin.jvm.internal;

import X.C0FTY;
import X.C0HAM;
import X.C0K5P;
import X.C0K5T;
import X.C0KHD;
import X.C0LJF;
import X.C0XZ2;
import X.C10RI;
import X.C1113830eyw;
import X.C1865570yXQ;
import X.C1865580yXR;
import X.C19VI;
import X.C19VL;
import X.C1G59;
import X.C500100Jcb;
import X.C500200Jcl;
import X.C501180JeL;
import X.C502410JgK;
import X.C503370Jhs;
import X.C511420Jur;
import X.C511450Juu;
import X.C520050KKy;
import X.C520490KMq;
import X.C524400Kah;
import X.C528780Khl;
import X.C528800Khn;
import X.C530450KkS;
import X.C533930Kq4;
import X.C535900KtF;
import X.C543040LBj;
import X.C543580LDl;
import X.C739390Ssg;
import X.C817760Vvn;
import X.C818910Vxe;
import X.InterfaceC499980JcP;
import X.InterfaceC528840Khr;
import X.InterfaceC537170KvI;
import X.InterfaceC679930Qey;
import Y.ACallableS0S1110000_12;
import Y.ACallableS109S0200000_12;
import Y.ACallableS50S0300000_12;
import Y.AContinuationS663S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.CustomSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.MentionSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.MentionTitleMarker;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.model.AwemeAccountInfo;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ecomcs.service.api.IIMPluginService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.capcut.CrossDiversionDeeplinkRouter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ability.AbilityServiceImpl;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechSentence;
import com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel;
import com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.HighIntentionTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationFragment;
import com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$NAVIGATE;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$PageStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenShowTemplate;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler;
import com.ss.android.ugc.aweme.openplatform.ui.AuthCustomProfileActivity;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import com.ss.android.ugc.aweme.poi.model.UrlStruct;
import com.ss.android.ugc.aweme.poi.utils.LifeRateVideoStruct;
import com.ss.android.ugc.aweme.poi.utils.LifeVideoResponse;
import com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user.PostTabLocateAwemeComponent;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxListRvComponent;
import com.ss.android.ugc.aweme.profile.videocover.PostSelectionPanel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SaveImageToLocalPublishEntrance;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.common.ActivityDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EnterFrom;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.VegaCacheManagerImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.PrivateAdapter;
import com.ss.android.ugc.aweme.tools.external.forward.quick.QuickShareHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ZoomAnimationUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS949S0100000_12 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC537170KvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(C0LJF c0ljf, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0ljf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(InterfaceC679930Qey interfaceC679930Qey, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC679930Qey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(C19VI c19vi, int i) {
        super(2);
        this.$t = i;
        this.l0 = c19vi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(VideoPublishInfo videoPublishInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(MentionSticker mentionSticker, int i) {
        super(2);
        this.$t = i;
        this.l0 = mentionSticker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(MentionTitleMarker mentionTitleMarker, int i) {
        super(2);
        this.$t = i;
        this.l0 = mentionTitleMarker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(IMGuessFacialFragment iMGuessFacialFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = iMGuessFacialFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(CrossDiversionDeeplinkRouter crossDiversionDeeplinkRouter, int i) {
        super(2);
        this.$t = i;
        this.l0 = crossDiversionDeeplinkRouter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(AbilityServiceImpl.InternalTask internalTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = internalTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(ImageChooseActivity imageChooseActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageChooseActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(ImageChooseUploadActivity imageChooseUploadActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageChooseUploadActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(ChatRecoverMsgActivity chatRecoverMsgActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = chatRecoverMsgActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(EcAssetListScene ecAssetListScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = ecAssetListScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(OpenShowTemplate openShowTemplate, int i) {
        super(2);
        this.$t = i;
        this.l0 = openShowTemplate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(IMShareJoinGroupHandler iMShareJoinGroupHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = iMShareJoinGroupHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(AuthCustomProfileActivity authCustomProfileActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = authCustomProfileActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(com.ss.android.ugc.aweme.openplatform.webjsb.OpenShowTemplate openShowTemplate, int i) {
        super(2);
        this.$t = i;
        this.l0 = openShowTemplate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(ChangeCoverPresenter changeCoverPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = changeCoverPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(PostDraftComponent postDraftComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = postDraftComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(PostTabLocateAwemeComponent postTabLocateAwemeComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = postTabLocateAwemeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(FireFoxListRvComponent fireFoxListRvComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = fireFoxListRvComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(SaveImageToLocalPublishEntrance saveImageToLocalPublishEntrance, int i) {
        super(2);
        this.$t = i;
        this.l0 = saveImageToLocalPublishEntrance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS949S0100000_12(ComposerType composerType, ComposerType<Object, Object> composerType2) {
        super(2);
        this.$t = composerType2;
        this.l0 = composerType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(ActivityDsl activityDsl, int i) {
        super(2);
        this.$t = i;
        this.l0 = activityDsl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(BizDataDsl bizDataDsl, int i) {
        super(2);
        this.$t = i;
        this.l0 = bizDataDsl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(VegaCacheManagerImpl vegaCacheManagerImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = vegaCacheManagerImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(PrivateAdapter privateAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = privateAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS949S0100000_12(ObservableEmitter observableEmitter, ObservableEmitter<C500200Jcl> observableEmitter2) {
        super(2);
        this.$t = observableEmitter2;
        this.l0 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(Integer num, int i) {
        super(2);
        this.$t = i;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS949S0100000_12(Function3 function3, Function3<? super String, ? super String, ? super Integer, Unit> function32) {
        super(2);
        this.$t = function32;
        this.l0 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = booleanRef;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(AVPublishInfo aVPublishInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = aVPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS949S0100000_12(Function1 function1, Function1<? super IIMPluginService, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS949S0100000_12(CompletionBlock completionBlock, CompletionBlock<C0K5P> completionBlock2) {
        super(2);
        this.$t = completionBlock2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(Ref.ObjectRef objectRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(HighIntentionTabSessionListLogic highIntentionTabSessionListLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = highIntentionTabSessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS949S0100000_12(Function2 function2, Function2<Object, Object, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS949S0100000_12(WorkBenchConversationFragment workBenchConversationFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = workBenchConversationFragment;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((Ref.ObjectRef) aLambdaS949S0100000_12.l0).element = (String) obj2;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((Ref.ObjectRef) aLambdaS949S0100000_12.l0).element = (String) obj2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((C0LJF) aLambdaS949S0100000_12.l0).LIZ((Integer) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((InterfaceC679930Qey) aLambdaS949S0100000_12.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((Function2) aLambdaS949S0100000_12.l0).invoke(obj, obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        final String str = (String) obj;
        final Function1 function1 = (Function1) obj2;
        final Function3 function3 = (Function3) aLambdaS949S0100000_12.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0K9l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HlgPanelUtils, F2F_CREATE, cid = ");
                sb.append(str);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Function3<String, String, Integer, Unit> function32 = function3;
                String str2 = str;
                function32.invoke(str2, str2, Integer.valueOf(SelectGroupChatStatus.F2F_CREATE.getValue()));
                Function1<C1835810xlQ, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C543580LDl.LJ("close", ((CrossDiversionDeeplinkRouter) aLambdaS949S0100000_12.l0).logExtraMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String shootWay = (String) obj;
        String enterFrom = (String) obj2;
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ((BizDataDsl) aLambdaS949S0100000_12.l0).setShootWay(shootWay);
        ((BizDataDsl) aLambdaS949S0100000_12.l0).setEnterFrom(enterFrom);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C0HAM.LJFF((Activity) aLambdaS949S0100000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C0HAM.LJFF((FragmentActivity) aLambdaS949S0100000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        SendAuth$Response response = (SendAuth$Response) obj;
        String auto = (String) obj2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(auto, "auto");
        ((OpenShowTemplate) aLambdaS949S0100000_12.l0).onError(response, auto);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        SendAuth$Response response = (SendAuth$Response) obj;
        String auto = (String) obj2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(auto, "auto");
        ((com.ss.android.ugc.aweme.openplatform.webjsb.OpenShowTemplate) aLambdaS949S0100000_12.l0).onError(response, auto);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        List list;
        Flow asList = (Flow) obj;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        List<CustomSticker> customStickers = ((VideoPublishInfo) aLambdaS949S0100000_12.l0).getCustomStickers();
        if (customStickers == null || (list = CollectionsKt___CollectionsKt.toList(customStickers)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String msg = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("withPluginService#onFailed/msg=");
        sb.append(msg);
        sb.append(",code=");
        sb.append(iIntValue);
        C524400Kah.LIZJ(StringBuilderCache.release(sb));
        ((Function1) aLambdaS949S0100000_12.l0).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String activityExtraJson = (String) obj2;
        Intrinsics.checkNotNullParameter(activityExtraJson, "activityExtraJson");
        ((ActivityDsl) aLambdaS949S0100000_12.l0).setActivityVideoType(String.valueOf(iIntValue));
        ((ActivityDsl) aLambdaS949S0100000_12.l0).setActivityExtraJson(activityExtraJson);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        ((ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0).Y3().setValue(Boolean.valueOf(zBooleanValue));
        ((ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0).Z3().setValue(Boolean.valueOf(zBooleanValue2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String cid = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(cid, "cid");
        ChatRecoverMsgActivity chatRecoverMsgActivity = (ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0;
        if (chatRecoverMsgActivity.q) {
            return Boolean.FALSE;
        }
        C503370Jhs c503370Jhs = chatRecoverMsgActivity.h;
        if (c503370Jhs != null) {
            final ALambdaS949S0100000_12 aLambdaS949S0100000_122 = new ALambdaS949S0100000_12(chatRecoverMsgActivity, 22);
            Task.callInBackground(new ACallableS0S1110000_12(c503370Jhs, cid, zBooleanValue, 0)).continueWith(new Continuation() { // from class: X.02dw
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    Pair pair = (Pair) task.getResult();
                    aLambdaS949S0100000_122.invoke(Boolean.valueOf(((Boolean) pair.getFirst()).booleanValue()), Boolean.valueOf(((Boolean) pair.getSecond()).booleanValue()));
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        SessionListState.LoadMoreStatus loadMoreStatus;
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        HighIntentionTabSessionListLogic highIntentionTabSessionListLogic = (HighIntentionTabSessionListLogic) aLambdaS949S0100000_12.l0;
        EnterpriseRecommendModel enterpriseRecommendModel = highIntentionTabSessionListLogic.enterpriseRecommendModel;
        if (enterpriseRecommendModel != null && !enterpriseRecommendModel.i) {
            loadMoreStatus = SessionListState.LoadMoreStatus.HIDE;
        } else if (zBooleanValue) {
            loadMoreStatus = SessionListState.LoadMoreStatus.Loading;
        } else {
            loadMoreStatus = SessionListState.LoadMoreStatus.Empty;
        }
        highIntentionTabSessionListLogic.setState(new ALambdaS485S0200000_12(loadMoreStatus, (SessionListState.LoadMoreStatus) list, (List<C0FTY>) 137));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        SessionListState.LoadMoreStatus loadMoreStatus;
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        HighIntentionTabSessionListLogic highIntentionTabSessionListLogic = (HighIntentionTabSessionListLogic) aLambdaS949S0100000_12.l0;
        EnterpriseRecommendModel enterpriseRecommendModel = highIntentionTabSessionListLogic.enterpriseRecommendModel;
        if (enterpriseRecommendModel != null && !enterpriseRecommendModel.i) {
            loadMoreStatus = SessionListState.LoadMoreStatus.HIDE;
        } else if (zBooleanValue) {
            loadMoreStatus = SessionListState.LoadMoreStatus.Loading;
        } else {
            loadMoreStatus = SessionListState.LoadMoreStatus.Empty;
        }
        highIntentionTabSessionListLogic.setState(new ALambdaS485S0200000_12(loadMoreStatus, (SessionListState.LoadMoreStatus) list, (List<C0FTY>) 138));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        if (str != null && str.length() != 0) {
            ((ObservableEmitter) aLambdaS949S0100000_12.l0).onNext(new C500200Jcl(str, str2));
        } else {
            ((ObservableEmitter) aLambdaS949S0100000_12.l0).onError(new Throwable("synthesize video failed"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        ((EcAssetListScene) aLambdaS949S0100000_12.l0).LLJLLIL().cancel();
        ((EcAssetListScene) aLambdaS949S0100000_12.l0).getActivity().finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        if (zBooleanValue) {
            ((EcAssetListScene) aLambdaS949S0100000_12.l0).LLJJIJIL();
        } else {
            ((EcAssetListScene) aLambdaS949S0100000_12.l0).LLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        if (iIntValue == EcAssetListApi$PageStatus.ENTER_MANAGE_STATUS.getStatus()) {
            ((EcAssetListScene) aLambdaS949S0100000_12.l0).LLLL();
        } else if (iIntValue == EcAssetListApi$PageStatus.ENTER_UPLOAD_STATUS.getStatus()) {
            ((EcAssetListScene) aLambdaS949S0100000_12.l0).LLLLIILLL();
        } else {
            ((EcAssetListScene) aLambdaS949S0100000_12.l0).LLLLIILL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        int iIntValue;
        Integer num = (Integer) obj;
        String str = (String) obj2;
        if (num != null && num.intValue() == 0) {
            ((IMShareJoinGroupHandler) aLambdaS949S0100000_12.l0).LJIIIZ();
        } else {
            IMShareJoinGroupHandler iMShareJoinGroupHandler = (IMShareJoinGroupHandler) aLambdaS949S0100000_12.l0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 20028;
            }
            if (str == null) {
                str = "The group must be created by a whitelisted user";
            }
            iMShareJoinGroupHandler.LJIIIIZZ(iIntValue, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String str = ((AuthCustomProfileActivity) aLambdaS949S0100000_12.l0).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorNo: ");
        sb.append((Integer) obj);
        sb.append(" errMsg: ");
        sb.append((String) obj2);
        C535900KtF.LIZJ(str, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AwemeAccountInfo awemeAccountInfo = (AwemeAccountInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (awemeAccountInfo != null) {
            MentionSticker mentionSticker = (MentionSticker) aLambdaS949S0100000_12.l0;
            mentionSticker.setUserId(awemeAccountInfo.getUid());
            mentionSticker.setSecUserId(awemeAccountInfo.getSecUid());
            mentionSticker.setNickname(awemeAccountInfo.getNickname());
            mentionSticker.setFollowStatus(awemeAccountInfo.getHasFollowed() ? 1 : 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String path = (String) obj;
        String videoId = (String) obj2;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        C0K5T c0k5t = (C0K5T) XBridgeKTXKt.createXModel(C0K5T.class);
        c0k5t.setMediaType(2);
        c0k5t.setFilePath(path);
        c0k5t.setVid(videoId);
        ((ObservableEmitter) aLambdaS949S0100000_12.l0).onNext(c0k5t);
        ((ObservableEmitter) aLambdaS949S0100000_12.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ChangeCoverPresenter changeCoverPresenter = (ChangeCoverPresenter) aLambdaS949S0100000_12.l0;
        if (!C10RI.LJIILIIL(changeCoverPresenter.LIZJ)) {
            changeCoverPresenter.LJI();
        }
        C818910Vxe.LIZ.LIZLLL().LIZLLL(Integer.valueOf(UserPublishActiveness.INVALID_VALUE), false);
        ((ChangeCoverPresenter) aLambdaS949S0100000_12.l0).LIZLLL("sys_album");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        PostDraftComponent postDraftComponent = (PostDraftComponent) aLambdaS949S0100000_12.l0;
        IAVDraftService iAVDraftServiceDraftService = loadServiceByUser.draftService();
        Task.call(new ACallableS109S0200000_12(postDraftComponent, iAVDraftServiceDraftService, 20), iAVDraftServiceDraftService.executor());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        FragmentActivity activity = (FragmentActivity) obj;
        Fragment fragment = (Fragment) obj2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LiveData<C0XZ2> liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity);
        if (liveDataLJJI != null) {
            liveDataLJJI.observe(fragment, new C511420Jur(new ALambdaS932S0100000_48((PostTabLocateAwemeComponent) aLambdaS949S0100000_12.l0, 385)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        FragmentActivity activity = (FragmentActivity) obj;
        Fragment fragment = (Fragment) obj2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LiveData<C0XZ2> liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity);
        if (liveDataLJJI != null) {
            liveDataLJJI.observe(fragment, new C511450Juu(new ALambdaS511S0200000_38((FireFoxListRvComponent) aLambdaS949S0100000_12.l0, fragment, 124)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((PublishModel) obj2, "<unused var>");
        if (!((Ref.BooleanRef) aLambdaS949S0100000_12.l0).element) {
            EventBusWrapper.post(new Object() { // from class: X.0JhS
            });
            ((Ref.BooleanRef) aLambdaS949S0100000_12.l0).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AwemeAccountInfo awemeAccountInfo = (AwemeAccountInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (awemeAccountInfo != null) {
            MentionTitleMarker mentionTitleMarker = (MentionTitleMarker) aLambdaS949S0100000_12.l0;
            mentionTitleMarker.setUserId(awemeAccountInfo.getUid());
            mentionTitleMarker.setSecUserId(awemeAccountInfo.getSecUid());
            mentionTitleMarker.setNickname(awemeAccountInfo.getNickname());
            mentionTitleMarker.setFollowStatus(awemeAccountInfo.getHasFollowed() ? 1 : 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        List<String> hashTagList = (List) obj2;
        Intrinsics.checkNotNullParameter(hashTagList, "hashTagList");
        VegaCacheManagerImpl vegaCacheManagerImpl = (VegaCacheManagerImpl) aLambdaS949S0100000_12.l0;
        vegaCacheManagerImpl.LIZJ.put(Integer.valueOf(iIntValue), hashTagList);
        IVegaCacheManager.LazyVegaHashTagNotifier lazyVegaHashTagNotifierRemove = vegaCacheManagerImpl.LJ.remove(Integer.valueOf(iIntValue));
        if (lazyVegaHashTagNotifierRemove != null) {
            lazyVegaHashTagNotifierRemove.onVegaHashTagLoaded(hashTagList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String tag = (String) obj;
        final Function1 builder = (Function1) obj2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Map<ComposerType<?, ?>, C500100Jcb> map = C543040LBj.LIZIZ;
        ComposerType composerType = (ComposerType) aLambdaS949S0100000_12.l0;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object c500100Jcb = linkedHashMap.get(composerType);
        if (c500100Jcb == null) {
            c500100Jcb = new C500100Jcb();
            linkedHashMap.put(composerType, c500100Jcb);
        }
        ((C500100Jcb) c500100Jcb).LIZ.put(tag, new InterfaceC499980JcP<Object, Object>() { // from class: X.0JcR
            @Override // X.InterfaceC499980JcP
            public final Function1<Object, Object> create() {
                return builder;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((ImageEditBean) obj2, "<unused var>");
        Integer num = (Integer) aLambdaS949S0100000_12.l0;
        if (num != null && iIntValue == num.intValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aLambdaS949S0100000_12.l0;
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onSuccess(obj2);
            }
        } else {
            InterfaceC537170KvI interfaceC537170KvI2 = (InterfaceC537170KvI) aLambdaS949S0100000_12.l0;
            if (interfaceC537170KvI2 != null) {
                interfaceC537170KvI2.onFailed(0, "failed", obj2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((IMGuessFacialFragment) aLambdaS949S0100000_12.l0).OV("exit");
        FragmentActivity activity = ((IMGuessFacialFragment) aLambdaS949S0100000_12.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        View v = (View) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        if (!TextUtils.isEmpty(str)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((ImageChooseActivity) aLambdaS949S0100000_12.l0, "aweme://user/header/preview");
            smartRouteBuildRoute.withParam("extra_zoom_info", ZoomAnimationUtils.LIZ(v));
            smartRouteBuildRoute.withParam("uri", new String[]{str});
            smartRouteBuildRoute.withParam("wh_ratio", (UIUtils.getScreenWidth((ImageChooseActivity) aLambdaS949S0100000_12.l0) * 1.0f) / UIUtils.getScreenHeight((ImageChooseActivity) aLambdaS949S0100000_12.l0));
            smartRouteBuildRoute.withParam("enable_download_img", false);
            smartRouteBuildRoute.withParam("handle_with_video_avatar", false);
            smartRouteBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        View v = (View) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        if (!TextUtils.isEmpty(str)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((ImageChooseUploadActivity) aLambdaS949S0100000_12.l0, "aweme://user/header/preview");
            smartRouteBuildRoute.withParam("extra_zoom_info", ZoomAnimationUtils.LIZ(v));
            smartRouteBuildRoute.withParam("uri", new String[]{str});
            smartRouteBuildRoute.withParam("wh_ratio", (UIUtils.getScreenWidth((ImageChooseUploadActivity) aLambdaS949S0100000_12.l0) * 1.0f) / UIUtils.getScreenHeight((ImageChooseUploadActivity) aLambdaS949S0100000_12.l0));
            smartRouteBuildRoute.withParam("enable_download_img", false);
            smartRouteBuildRoute.withParam("handle_with_video_avatar", false);
            smartRouteBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0).n4(R.string.__res_0x7f113e58);
        ((ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0).q = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ChatRecoverMsgActivity chatRecoverMsgActivity = (ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0;
        C503370Jhs c503370Jhs = chatRecoverMsgActivity.h;
        if (c503370Jhs != null) {
            ALambdaS95S0100100_12 aLambdaS95S0100100_12 = new ALambdaS95S0100100_12(chatRecoverMsgActivity, jCurrentTimeMillis, 0);
            ALambdaS40S0100100_12 aLambdaS40S0100100_12 = new ALambdaS40S0100100_12((ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0, jCurrentTimeMillis, 6);
            IMLog2.LJIIJ(IMModuleTag.RECOVER_MSG, "deleteSelectedConversation call", null);
            Task.callInBackground(new ACallableS50S0300000_12(aLambdaS40S0100100_12, c503370Jhs, aLambdaS95S0100100_12, 4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ChatRecoverMsgActivity chatRecoverMsgActivity = (ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0;
        chatRecoverMsgActivity.q = true;
        chatRecoverMsgActivity.n4(R.string.__res_0x7f114754);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ChatRecoverMsgActivity chatRecoverMsgActivity2 = (ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0;
        C503370Jhs c503370Jhs = chatRecoverMsgActivity2.h;
        if (c503370Jhs != null) {
            ALambdaS95S0100100_12 aLambdaS95S0100100_12 = new ALambdaS95S0100100_12(chatRecoverMsgActivity2, jCurrentTimeMillis, 1);
            ALambdaS40S0100100_12 aLambdaS40S0100100_12 = new ALambdaS40S0100100_12((ChatRecoverMsgActivity) aLambdaS949S0100000_12.l0, jCurrentTimeMillis, 8);
            IMLog2.LJIIJ(IMModuleTag.RECOVER_MSG, "recoverySelectedConversation", null);
            Task.callInBackground(new ACallableS50S0300000_12(aLambdaS40S0100100_12, c503370Jhs, aLambdaS95S0100100_12, 5));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        List value = (List) obj;
        ((Boolean) obj2).booleanValue();
        if (value != null && !value.isEmpty()) {
            C1865570yXQ c1865570yXQ = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).h;
            if (c1865570yXQ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1865570yXQ = null;
            }
            c1865570yXQ.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            ImTask.callInBackground("CoopConversationAdapter_updateConversations", new ACallableS109S0200000_12(c1865570yXQ, value, 17)).continueWith(new AContinuationS663S0100000_12(c1865570yXQ, 15), Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        PrivateAdapter privateAdapter = (PrivateAdapter) aLambdaS949S0100000_12.l0;
        privateAdapter.getClass();
        int iLLLZLZ = privateAdapter.LLLZLZ(MemoriesEntranceType.LOCAL);
        if (iLLLZLZ >= 0) {
            privateAdapter.Q.remove(iLLLZLZ);
            CloudAlbumManager.LIZ.getClass();
            Object value = CloudAlbumManager.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeBoolean("local_album_has_been_closed", true);
            privateAdapter.notifyItemRemoved(iLLLZLZ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_local_remove", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(new Pair("enter_from", "personal_homepage")), "com.ss.android.ugc.aweme.memories.cloudAlbum.LocalAlbumViewHolder", "com.ss.android.ugc.aweme.memories.cloudAlbum.LocalAlbumViewHolder$showCloseDialog$1$1", "invoke", "(Landroid/view/View;Landroidx/fragment/app/DialogFragment;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String path = (String) obj;
        String videoId = (String) obj2;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS949S0100000_12.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5P.class);
        C0K5P c0k5p = (C0K5P) xBaseModelCreateXModel;
        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5T.class);
        C0K5T c0k5t = (C0K5T) xBaseModelCreateXModel2;
        c0k5t.setMediaType(2);
        c0k5t.setFilePath(path);
        c0k5t.setVid(videoId);
        c0k5p.setMaterials(CollectionsKt__CollectionsJVMKt.listOf(xBaseModelCreateXModel2));
        c0k5p.setContentSource("camera");
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        FragmentManager supportFragmentManager;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        PostSelectionPanel postSelectionPanel = new PostSelectionPanel();
        ChangeCoverPresenter changeCoverPresenter = (ChangeCoverPresenter) aLambdaS949S0100000_12.l0;
        String strLIZJ = changeCoverPresenter.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        postSelectionPanel.setEnterFrom(strLIZJ);
        Fragment fragment = changeCoverPresenter.LIZ;
        if (fragment == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
            Activity activity = changeCoverPresenter.LIZJ;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        }
        postSelectionPanel.show(supportFragmentManager, (String) null);
        ((ChangeCoverPresenter) aLambdaS949S0100000_12.l0).LIZLLL("item_list");
        dialog.dismiss();
        Keva.getRepo("keva_repo_profile_component").storeBoolean("change_cover_by_post_btn_clicked", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        SaveImageToLocalPublishEntrance.ISaveImageToLocalListener iSaveImageToLocalListener = ((SaveImageToLocalPublishEntrance) aLambdaS949S0100000_12.l0).listener;
        if (iSaveImageToLocalListener != null && iSaveImageToLocalListener.needConvertToVideo()) {
            iSaveImageToLocalListener.onCompileComplete(new ArrayList());
        } else {
            ((SaveImageToLocalPublishEntrance) aLambdaS949S0100000_12.l0).sendDownloadStatusEvent(false, "merge_failed");
            ((SaveImageToLocalPublishEntrance) aLambdaS949S0100000_12.l0).hideLoading();
            ((SaveImageToLocalPublishEntrance) aLambdaS949S0100000_12.l0).showToast(R.string.__res_0x7f1186e2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String str = (String) obj;
        final String str2 = (String) obj2;
        if (Intrinsics.areEqual(str, "-1111")) {
            Context context = (Context) aLambdaS949S0100000_12.l0;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                DmtToast.makeNeutralToast(context, C817760Vvn.LJFF(R.string.__res_0x7f1181c5)).show();
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } else {
            Intent intentPutStringArrayListExtra = new Intent().putStringArrayListExtra("multi_publish_id", CollectionsKt__CollectionsKt.arrayListOf(str));
            Intrinsics.checkNotNullExpressionValue(intentPutStringArrayListExtra, "let(...)");
            IExternalService.Companion companion = IExternalService.Companion;
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().processPublish((FragmentActivity) ((Context) aLambdaS949S0100000_12.l0), intentPutStringArrayListExtra);
            QuickShareHelper.LIZ.LIZ(str2);
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$shareVideoToCloudAndSilentPublish$1$1$onLoad$1$2$2
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return "shareVideoToCloudAndSilentPublish";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str3, float f) {
                    PublishCallback.DefaultImpls.onStageUpdateV2(this, str3, f);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult result, PublishModel model) {
                    String str3;
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(model, "model");
                    if (result instanceof C502410JgK) {
                        QuickShareHelper quickShareHelper = QuickShareHelper.LIZ;
                        String str4 = str2;
                        CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                        if (createBaseAwemeResponse != null) {
                            str3 = createBaseAwemeResponse.itemAwemeId;
                        } else {
                            str3 = null;
                        }
                        quickShareHelper.LIZJ(str4, str3);
                        return;
                    }
                    if (!(result instanceof C520050KKy)) {
                        return;
                    }
                    QuickShareHelper.LIZ.LIZIZ(str2);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                @Deprecated(message = "请使用onStageUpdateV2")
                public void onStageUpdate(String str3, State state, PublishModel publishModel, Object obj3) {
                    PublishCallback.DefaultImpls.onStageUpdate(this, str3, state, publishModel, obj3);
                }
            }, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        String str = (String) obj;
        if (Intrinsics.areEqual(str, "-1111")) {
            DmtToast.makeNeutralToast((Context) aLambdaS949S0100000_12.l0, C817760Vvn.LJFF(R.string.__res_0x7f1181c5)).show();
        } else {
            Intent intentPutStringArrayListExtra = new Intent().putStringArrayListExtra("multi_publish_id", CollectionsKt__CollectionsKt.arrayListOf(str));
            Intrinsics.checkNotNullExpressionValue(intentPutStringArrayListExtra, "let(...)");
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().processPublish((FragmentActivity) ((Context) aLambdaS949S0100000_12.l0), intentPutStringArrayListExtra);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        IAVPublishService iAVPublishServicePublishService;
        IAVPublishService iAVPublishServicePublishService2;
        String str = (String) obj;
        final String str2 = (String) obj2;
        Intent intentPutStringArrayListExtra = new Intent().putStringArrayListExtra("multi_publish_id", CollectionsKt__CollectionsKt.arrayListOf(str));
        Intrinsics.checkNotNullExpressionValue(intentPutStringArrayListExtra, "let(...)");
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orNull = companion.getOrNull();
        if (orNull != null && (iAVPublishServicePublishService2 = orNull.publishService()) != null) {
            iAVPublishServicePublishService2.processPublish((FragmentActivity) ((Context) aLambdaS949S0100000_12.l0), intentPutStringArrayListExtra);
        }
        QuickShareHelper.LIZ.LIZ(str2);
        IExternalService orNull2 = companion.getOrNull();
        if (orNull2 != null && (iAVPublishServicePublishService = orNull2.publishService()) != null) {
            iAVPublishServicePublishService.addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$2$1
                public boolean isStart;

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return "startSilentPublishSingleImage";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str3, float f) {
                    PublishCallback.DefaultImpls.onStageUpdateV2(this, str3, f);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    if (!this.isStart) {
                        this.isStart = true;
                    }
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult result, PublishModel model) {
                    String str3;
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(model, "model");
                    if (result instanceof C502410JgK) {
                        QuickShareHelper quickShareHelper = QuickShareHelper.LIZ;
                        String str4 = str2;
                        CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                        if (createBaseAwemeResponse != null) {
                            str3 = createBaseAwemeResponse.itemAwemeId;
                        } else {
                            str3 = null;
                        }
                        quickShareHelper.LIZJ(str4, str3);
                        return;
                    }
                    if (!(result instanceof C520050KKy)) {
                        return;
                    }
                    QuickShareHelper.LIZ.LIZIZ(str2);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                @Deprecated(message = "请使用onStageUpdateV2")
                public void onStageUpdate(String str3, State state, PublishModel publishModel, Object obj3) {
                    PublishCallback.DefaultImpls.onStageUpdate(this, str3, state, publishModel, obj3);
                }
            }, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download effect fail, ");
        sb.append(iIntValue);
        sb.append(", ");
        sb.append(msg);
        C1113830eyw.LIZIZ("StopMotionAlgorithmHand_", StringBuilderCache.release(sb));
        Function2 function2 = (Function2) aLambdaS949S0100000_12.l0;
        if (function2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("download effect fail,e: ");
            sb2.append(iIntValue);
            sb2.append(", ");
            sb2.append(msg);
            function2.invoke(-1, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).longValue();
        if (zBooleanValue) {
            Function0<Unit> function0 = ((AbilityServiceImpl.InternalTask) aLambdaS949S0100000_12.l0).LIZIZ;
            if (function0 != null) {
                function0.invoke();
            }
            RuntimeException runtimeException = new RuntimeException("AbilityService, decompress success");
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            ((AbilityServiceImpl.InternalTask) aLambdaS949S0100000_12.l0).getClass();
            sb.append("So decompress: AbilityServiceImpl");
            sb.append(", ");
            sb.append(runtimeException.getMessage());
            sb.append(", ");
            sb.append(Log.getStackTraceString(runtimeException));
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        } else {
            Function0<Unit> function02 = ((AbilityServiceImpl.InternalTask) aLambdaS949S0100000_12.l0).LIZ;
            if (function02 != null) {
                function02.invoke();
            }
            RuntimeException runtimeException2 = new RuntimeException("AbilityService, decompress fail");
            C530450KkS c530450KkS2 = C530450KkS.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            ((AbilityServiceImpl.InternalTask) aLambdaS949S0100000_12.l0).getClass();
            sb2.append("So decompress: AbilityServiceImpl");
            sb2.append(", ");
            sb2.append(runtimeException2.getMessage());
            sb2.append(", ");
            sb2.append(Log.getStackTraceString(runtimeException2));
            C1G59.LIZJ(c530450KkS2, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        int endIndex;
        int iIntValue;
        CharSequence charSequence = (CharSequence) obj;
        int iIntValue2 = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        C533930Kq4 c533930Kq4 = ((C19VI) aLambdaS949S0100000_12.l0).k;
        c533930Kq4.getClass();
        Map<Integer, VisualSpeechSentence> mapEmptyMap = c533930Kq4.LIZ;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Iterator<T> it = mapEmptyMap.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                iIntValue = ((Number) it.next()).intValue();
                VisualSpeechSentence visualSpeechSentence = mapEmptyMap.get(Integer.valueOf(iIntValue));
                if (iIntValue2 > iIntValue) {
                    if (visualSpeechSentence != null) {
                        endIndex = visualSpeechSentence.getEndIndex();
                    } else {
                        endIndex = iIntValue2 + 2;
                    }
                }
            } else {
                endIndex = -1;
                iIntValue = -1;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectSentence: ");
        sb.append(iIntValue2);
        sb.append(" to [");
        sb.append(iIntValue);
        sb.append(", ");
        sb.append(endIndex);
        sb.append(']');
        C19VL.LIZIZ("VisualSpeechIterator", StringBuilderCache.release(sb), false);
        if (iIntValue == -1) {
            endIndex = iIntValue2 + 2;
        } else {
            iIntValue2 = iIntValue;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue2), Integer.valueOf(endIndex));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        boolean z;
        List<T> value = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (value != 0 && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        C1865570yXQ c1865570yXQ = null;
        DmtStatusView dmtStatusView = null;
        if (z) {
            WorkBenchConversationFragment workBenchConversationFragment = (WorkBenchConversationFragment) aLambdaS949S0100000_12.l0;
            DmtStatusView dmtStatusView2 = workBenchConversationFragment.g;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.reset();
            dmtStatusView.showEmpty();
            workBenchConversationFragment.KV(true);
        } else {
            DmtStatusView dmtStatusView3 = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).g;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView3 = null;
            }
            dmtStatusView3.reset(true);
            C1865570yXQ c1865570yXQ2 = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).h;
            if (c1865570yXQ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1865570yXQ2 = null;
            }
            c1865570yXQ2.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            c1865570yXQ2.mItems = value;
            c1865570yXQ2.y = new HashSet(value.size());
            Iterator it = value.iterator();
            while (it.hasNext()) {
                c1865570yXQ2.y.add(((C1865580yXR) it.next()).LIZIZ());
            }
            c1865570yXQ2.setData(c1865570yXQ2.mItems);
            C1865570yXQ c1865570yXQ3 = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).h;
            if (c1865570yXQ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1865570yXQ3 = null;
            }
            c1865570yXQ3.notifyDataSetChanged();
            C1865570yXQ c1865570yXQ4 = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).h;
            if (c1865570yXQ4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c1865570yXQ = c1865570yXQ4;
            }
            c1865570yXQ.setShowFooter(zBooleanValue);
        }
        WorkBenchConversationFragment workBenchConversationFragment2 = (WorkBenchConversationFragment) aLambdaS949S0100000_12.l0;
        if (workBenchConversationFragment2.j) {
            workBenchConversationFragment2.j = false;
            workBenchConversationFragment2.JV(true);
        }
        C0KHD.LIZIZ(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        List<C1865580yXR> value = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int i = 0;
        if (value != null && !value.isEmpty()) {
            DmtStatusView dmtStatusView = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).g;
            C1865570yXQ c1865570yXQ = null;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset(true);
            C1865570yXQ c1865570yXQ2 = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).h;
            if (c1865570yXQ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1865570yXQ2 = null;
            }
            c1865570yXQ2.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            for (C1865580yXR c1865580yXR : value) {
                if (!c1865570yXQ2.y.contains(c1865580yXR.LIZIZ())) {
                    c1865570yXQ2.mItems.add(c1865580yXR);
                    c1865570yXQ2.y.add(c1865580yXR.LIZIZ());
                    i++;
                }
            }
            c1865570yXQ2.LLLLZI(c1865570yXQ2.mItems);
            C1865570yXQ c1865570yXQ3 = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).h;
            if (c1865570yXQ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1865570yXQ3 = null;
            }
            C1865570yXQ c1865570yXQ4 = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).h;
            if (c1865570yXQ4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1865570yXQ4 = null;
            }
            c1865570yXQ3.notifyItemRangeInserted(c1865570yXQ4.getItemCount(), i);
            C1865570yXQ c1865570yXQ5 = ((WorkBenchConversationFragment) aLambdaS949S0100000_12.l0).h;
            if (c1865570yXQ5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c1865570yXQ = c1865570yXQ5;
            }
            c1865570yXQ.setShowFooter(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        Integer numValueOf;
        Object next;
        String videoId;
        Integer numValueOf2;
        String str;
        Integer numValueOf3;
        UrlStruct cover;
        List<String> urlList;
        String path;
        LifeVideoResponse lifeVideoResponse = (LifeVideoResponse) obj2;
        if (((Boolean) obj).booleanValue() && lifeVideoResponse != null) {
            Iterator<T> it = ((AVPublishInfo) aLambdaS949S0100000_12.l0).getImageList().iterator();
            while (true) {
                numValueOf = null;
                if (it.hasNext()) {
                    next = it.next();
                    String str2 = ((C520490KMq) next).LIZJ;
                    LifeRateVideoStruct playInfo = lifeVideoResponse.getPlayInfo();
                    if (playInfo != null) {
                        path = playInfo.getPath();
                    } else {
                        path = null;
                    }
                    if (Intrinsics.areEqual(str2, path)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C520490KMq c520490KMq = (C520490KMq) next;
            if (c520490KMq != null) {
                LifeRateVideoStruct playInfo2 = lifeVideoResponse.getPlayInfo();
                if (playInfo2 != null) {
                    videoId = playInfo2.getVideoId();
                } else {
                    videoId = null;
                }
                c520490KMq.LJIIL = videoId;
                LifeRateVideoStruct playInfo3 = lifeVideoResponse.getPlayInfo();
                if (playInfo3 != null) {
                    numValueOf2 = Integer.valueOf(playInfo3.getDuration());
                } else {
                    numValueOf2 = null;
                }
                c520490KMq.LJIILIIL = numValueOf2;
                LifeRateVideoStruct playInfo4 = lifeVideoResponse.getPlayInfo();
                if (playInfo4 == null || (cover = playInfo4.getCover()) == null || (urlList = cover.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                    str = "";
                }
                c520490KMq.LJIILLIIL = str;
                LifeRateVideoStruct playInfo5 = lifeVideoResponse.getPlayInfo();
                if (playInfo5 != null) {
                    numValueOf3 = Integer.valueOf(playInfo5.getWidth());
                } else {
                    numValueOf3 = null;
                }
                c520490KMq.LJIILJJIL = numValueOf3;
                LifeRateVideoStruct playInfo6 = lifeVideoResponse.getPlayInfo();
                if (playInfo6 != null) {
                    numValueOf = Integer.valueOf(playInfo6.getHeight());
                }
                c520490KMq.LJIILL = numValueOf;
                Lazy lazy = PoiCommentImgKevaHelper.LIZ;
                PoiCommentImgKevaHelper.LIZ((AVPublishInfo) aLambdaS949S0100000_12.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS949S0100000_12 aLambdaS949S0100000_12, Object obj, Object obj2) {
        boolean z;
        C528780Khl c528780Khl;
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFirst() == EcAssetListApi$NAVIGATE.TO_CHOOSE_MEDIA) {
            if (((EcAssetListScene) aLambdaS949S0100000_12.l0).LLJLLIL().currentStatus() != EcTaskStatus.IDLE) {
                CreativeStyleToastFactory.LIZJ(((EcAssetListScene) aLambdaS949S0100000_12.l0).getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f1114d7));
            } else {
                IExternalService.Companion.ensureReady().cloudAlbumService().chooseMediaForCloudAlbum(((EcAssetListScene) aLambdaS949S0100000_12.l0).getActivity(), EnterFrom.ALBUM_DETAIL, new Pair<>(Long.valueOf(((EcAssetListScene) aLambdaS949S0100000_12.l0).LLJJJIL().LIZIZ), ((EcAssetListScene) aLambdaS949S0100000_12.l0).LLJJJIL().LIZJ));
            }
        } else if (it.getFirst() == EcAssetListApi$NAVIGATE.TO_PREVIEW_MEDIA) {
            EcTaskStatus ecTaskStatusCurrentStatus = ((EcAssetListScene) aLambdaS949S0100000_12.l0).LLJLLIL().currentStatus();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EcAssetListScene curStatus: ");
            sb.append(ecTaskStatusCurrentStatus);
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            EcAssetListScene ecAssetListScene = (EcAssetListScene) aLambdaS949S0100000_12.l0;
            int iIntValue = ((Number) it.getSecond()).intValue();
            if (ecTaskStatusCurrentStatus != EcTaskStatus.RUNNING && ecTaskStatusCurrentStatus != EcTaskStatus.PAUSED) {
                z = false;
            } else {
                z = true;
            }
            if (ecAssetListScene.LLJJJ().LLLLLJIL(iIntValue) && (c528780Khl = ((C528800Khn) ecAssetListScene.LLJJJ().f3277m.get(iIntValue)).LIZ) != null) {
                boolean zLJI = c528780Khl.LJI();
                boolean zLJFF = c528780Khl.LJFF();
                if (!zLJI && !zLJFF) {
                    CreativeStyleToastFactory.LIZJ(ecAssetListScene.getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f1114d6));
                } else {
                    EcMob.LJI("inside_album", c528780Khl.LJII());
                    ((InterfaceC528840Khr) ecAssetListScene.j.getValue(ecAssetListScene, EcAssetListScene.u1[5])).P00(iIntValue, z);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS949S0100000_12 r9, java.lang.Object r10, java.lang.Object r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS949S0100000_12.invoke$31(kotlin.jvm.internal.ALambdaS949S0100000_12, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
