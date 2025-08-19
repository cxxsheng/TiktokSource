package kotlin.jvm.internal;

import X.C05M4;
import X.C0GAV;
import X.C0GB0;
import X.C0GB3;
import X.C0GJP;
import X.C0GK0;
import X.C0GQU;
import X.C0GV3;
import X.C0GV4;
import X.C0LCE;
import X.C0R93;
import X.C1339120kqJ;
import X.C1376990lpO;
import X.C16JL;
import X.C1776250wDM;
import X.C1826230xVy;
import X.C1878580ysP;
import X.C1FDY;
import X.C1FDZ;
import X.C1FE2;
import X.C1G59;
import X.C1ITS;
import X.C1ITU;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2307341FDd;
import X.C2307561FDz;
import X.C411430Fxy;
import X.C415210G9s;
import X.C415520GAx;
import X.C416000GCt;
import X.C416810GFw;
import X.C416840GFz;
import X.C416880GGd;
import X.C417920GKd;
import X.C418540GMn;
import X.C418690GNc;
import X.C418820GNp;
import X.C419060GOn;
import X.C419080GOp;
import X.C419680GQx;
import X.C421100GWj;
import X.C421110GWk;
import X.C421410GXo;
import X.C422500Gaj;
import X.C422910GbO;
import X.C422980GbV;
import X.C430450GnY;
import X.C549160LYx;
import X.C680160QfL;
import X.C812910Vny;
import X.InterfaceC417850GJw;
import X.InterfaceC418710GNe;
import X.InterfaceC418790GNm;
import X.InterfaceC419050GOm;
import X.InterfaceC427000Ghz;
import X.InterfaceC428020Gjd;
import X.InterfaceC679930Qey;
import X.InterfaceC691210QxA;
import Y.AConsumerS97S0100000_9;
import Y.AOSubscribeS49S1200000_9;
import Y.ARunnableS43S0400000_50;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateCategoryRequest;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUIType;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUpdateType;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.ies.uikit.layout.WrapLineFlowLayout;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.model.AIGCUnifyLocalRequestParams;
import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitTaskStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECGiftListView;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.enterprise.model.RawCommentData;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingCommentInfo;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingViewModel;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingViewModel$updateDiggStatus$1;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.SmartFeedReusingConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActivePrivacyHintDialogFragment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent;
import com.ss.android.ugc.aweme.main.guidemanager.RestoreCheckPointTask;
import com.ss.android.ugc.aweme.port.in.common.model.AigcQueryResponseJson;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelCreateEffectHolder;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span.AIFusionKeywordSpan;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$handleLoraCreateModelV2$2$1;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$sendAIProcessRequest$1$1;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAipModel;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorRoleSelectPanel;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchUser;
import com.ss.android.ugc.aweme.shortvideo.cocreate.search.CoCreateSearchFragment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.exclude.ExcludeListViewModel;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeListFragment;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeSearchFragment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser;
import com.ss.android.ugc.aweme.social.log.ComposerLogUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.draft.repository.task.SaveDraftTask;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AIGCTemplateLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAILoraPostProcessComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.CategoryInfoType;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.config.OneClickFilmPanelCategoryId;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm.OneClickFilmPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.android.ugc.aweme.utils.AVChallengeUtils;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelCategoryId;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketComponent;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketComponent$updateDraftRpInfo$1;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketViewModel;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.inspire.InspireLogicComponent;
import com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder;
import com.ss.ugc.aweme.creation.BizData;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public class ALambdaS946S0100000_9 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(C0GAV c0gav, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0gav;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(C0GB0 c0gb0, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0gb0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(C416810GFw c416810GFw, int i) {
        super(2);
        this.$t = i;
        this.l0 = c416810GFw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(InterfaceC428020Gjd interfaceC428020Gjd, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC428020Gjd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(InterfaceC679930Qey interfaceC679930Qey, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC679930Qey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(C1826230xVy c1826230xVy, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1826230xVy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(C16JL c16jl, int i) {
        super(2);
        this.$t = i;
        this.l0 = c16jl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(C1ITS c1its, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1its;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(C1ITU c1itu, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1itu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(ECGiftListView eCGiftListView, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCGiftListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(ServiceRatingTabFragment serviceRatingTabFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = serviceRatingTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(SmartFeedReusingConfig smartFeedReusingConfig, int i) {
        super(2);
        this.$t = i;
        this.l0 = smartFeedReusingConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(UserActivePrivacyHintDialogFragment userActivePrivacyHintDialogFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = userActivePrivacyHintDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS946S0100000_9(BaseLivePhotoComponent baseLivePhotoComponent, BaseLivePhotoComponent<InterfaceC691210QxA> baseLivePhotoComponent2) {
        super(2);
        this.$t = baseLivePhotoComponent2;
        this.l0 = baseLivePhotoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(RestoreCheckPointTask restoreCheckPointTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = restoreCheckPointTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(OrderCenterComponent orderCenterComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = orderCenterComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(MyPandaFragment myPandaFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = myPandaFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(AICreationCreatePanelScene aICreationCreatePanelScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = aICreationCreatePanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = aIGCUgcFusionToolsUIScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = aICreationLoraUploadResultActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(AICreationQueueInfoActivity aICreationQueueInfoActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = aICreationQueueInfoActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(ExcludeListViewModel excludeListViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = excludeListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(ExcludeListFragment excludeListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = excludeListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(ExcludeSearchFragment excludeSearchFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = excludeSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(InfiniEditComposerSourceParser infiniEditComposerSourceParser, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniEditComposerSourceParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(RecordStickerLogicComponent recordStickerLogicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = recordStickerLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(SaveDraftTask saveDraftTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = saveDraftTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(InfiniAICreationComponent infiniAICreationComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniAICreationComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniAILoraPostProcessComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = unifyAIGCEditLoadingUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = aIGCEffectLoadingBusinessImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(InfiniAILivePhotoComponent infiniAILivePhotoComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniAILivePhotoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(EditRedPacketComponent editRedPacketComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = editRedPacketComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(InspireLogicComponent inspireLogicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = inspireLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS946S0100000_9(List list, List<C1878580ysP> list2) {
        super(2);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS946S0100000_9(Function1 function1, Function1<? super BaseResponse, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS946S0100000_9(Function2 function2, Function2<? super String, ? super String, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(Ref.BooleanRef booleanRef, int i) {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = aIGCTemplateLoadingBusinessImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(Ref.ObjectRef objectRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(AICreationCreatePanelCreateEffectHolder aICreationCreatePanelCreateEffectHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = aICreationCreatePanelCreateEffectHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(OneClickFilmPanelComponent oneClickFilmPanelComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = oneClickFilmPanelComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(AIGCUnifyLocalRequestParams aIGCUnifyLocalRequestParams, int i) {
        super(2);
        this.$t = i;
        this.l0 = aIGCUnifyLocalRequestParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(C1376990lpO c1376990lpO, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1376990lpO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(InspirePageItemViewHolder inspirePageItemViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = inspirePageItemViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS946S0100000_9(CoCreateSearchFragment coCreateSearchFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = coCreateSearchFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        EditPageModelExtension.LJI(((SaveDraftTask) aLambdaS946S0100000_9.l0).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        ((Function2) aLambdaS946S0100000_9.l0).invoke((AwemeDraft) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((Function2) aLambdaS946S0100000_9.l0).invoke(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((Pair) obj2, "<unused var>");
        if (iIntValue < ((SmartFeedReusingConfig) aLambdaS946S0100000_9.l0).getMaxKeepCount()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((Function2) aLambdaS946S0100000_9.l0).invoke(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        BaseResponse baseResponse = (BaseResponse) obj2;
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Function1 function1 = (Function1) aLambdaS946S0100000_9.l0;
        if (function1 != null) {
            function1.invoke(baseResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Throwable) obj2, "<unused var>");
        Function1 function1 = (Function1) aLambdaS946S0100000_9.l0;
        if (function1 != null) {
            function1.invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        ((C0GAV) aLambdaS946S0100000_9.l0).onResult(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C415210G9s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Throwable) obj2, "<unused var>");
        ((C0GAV) aLambdaS946S0100000_9.l0).onResult(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS534S0200000_9((AICreationLoraUploadResultActivity) aLambdaS946S0100000_9.l0, (AiProfileTaskResponse) obj, 23));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationQueueInfoActivity$handleLoraCreateModelV2$2$1((AICreationQueueInfoActivity) aLambdaS946S0100000_9.l0, (AiProfileTaskResponse) obj, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        DmtToast.makePositiveToast((Context) aLambdaS946S0100000_9.l0, iIntValue).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        CoCreatorRoleSelectPanel panel = (CoCreatorRoleSelectPanel) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(panel, "panel");
        panel.dismiss();
        ((Function1) aLambdaS946S0100000_9.l0).invoke(Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String path = (String) obj2;
        Intrinsics.checkNotNullParameter(path, "path");
        ((InterfaceC428020Gjd) aLambdaS946S0100000_9.l0).LIZ(iIntValue, path);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List challengeIds = (List) obj;
        Function1 onSuccess = (Function1) obj2;
        Intrinsics.checkNotNullParameter(challengeIds, "challengeIds");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        ((RecordStickerLogicComponent) aLambdaS946S0100000_9.l0).L0 = AVChallengeUtils.LIZ(challengeIds, onSuccess);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        C418690GNc c418690GNcLJIIIIZZ;
        C418820GNp c418820GNp;
        Function2<AigcClickType, Function0<Unit>, Unit> function2;
        AigcClickType aigcClickType = (AigcClickType) obj;
        Function0<Unit> function0 = (Function0) obj2;
        InterfaceC418710GNe interfaceC418710GNe = ((UnifyAIGCEditLoadingUIComponent) aLambdaS946S0100000_9.l0).v;
        if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) != null && (c418820GNp = c418690GNcLJIIIIZZ.LIZIZ) != null && (function2 = c418820GNp.LIZIZ) != null) {
            function2.invoke(aigcClickType, function0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        ((Number) obj).intValue();
        AICreationTaskInfo taskInfo = (AICreationTaskInfo) obj2;
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        ((C416810GFw) aLambdaS946S0100000_9.l0).LIZJ = taskInfo;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        InfiniAILivePhotoComponent infiniAILivePhotoComponent = (InfiniAILivePhotoComponent) aLambdaS946S0100000_9.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ai live photo fail to save draft manually: ");
        sb.append((String) obj2);
        infiniAILivePhotoComponent.I0(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((InterfaceC679930Qey) aLambdaS946S0100000_9.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (((C16JL) aLambdaS946S0100000_9.l0).LJ == aweme) {
            aweme.getAnchorInfo();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        ?? r4 = (String) obj2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attestation logid: ");
        sb.append((String) r4);
        C812910Vny.LIZIZ("TicketGuardNetworkHelper", StringBuilderCache.release(sb));
        ((Ref.ObjectRef) aLambdaS946S0100000_9.l0).element = r4;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String itemId = (String) obj2;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        ECGiftListView eCGiftListView = (ECGiftListView) aLambdaS946S0100000_9.l0;
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", Integer.valueOf(iIntValue)), TuplesKt.to("item_id", itemId));
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = eCGiftListView.f;
        if (function2 != null) {
            function2.invoke("onCardClick", mapHashMapOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Function3<? super Integer, ? super Boolean, ? super BottomSheetDialogFragment, Unit> function3 = UserActivePrivacyHintDialogFragment.mSelectCallback;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(iIntValue), Boolean.valueOf(zBooleanValue), (UserActivePrivacyHintDialogFragment) aLambdaS946S0100000_9.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        ((BaseLivePhotoComponent) aLambdaS946S0100000_9.l0).o = false;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto realStartRecord startRecordMp4 ret:");
        sb.append(iIntValue);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Boolean bool = (Boolean) obj2;
        RestoreCheckPointTask restoreCheckPointTask = (RestoreCheckPointTask) aLambdaS946S0100000_9.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needRestoreCheckPoint callback needRestore=");
        sb.append(bool);
        restoreCheckPointTask.LJI(StringBuilderCache.release(sb));
        RestoreCheckPointTask restoreCheckPointTask2 = (RestoreCheckPointTask) aLambdaS946S0100000_9.l0;
        Intrinsics.checkNotNull(bool);
        C549160LYx.LIZ(restoreCheckPointTask2, bool.booleanValue());
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String track = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(track, "track");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Load plugin async failed, err code: ");
        sb.append(iIntValue);
        BdpLogger.w("PluginServiceWrapper", StringBuilderCache.release(sb));
        Function2 function2 = (Function2) aLambdaS946S0100000_9.l0;
        if (function2 != null) {
            function2.invoke(track, Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Throwable t2 = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C0GB3) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network onError, e = ");
        sb.append(t2);
        PandaLog.LIZIZ("OrderCenter", StringBuilderCache.release(sb));
        OrderCenterComponent orderCenterComponent = (OrderCenterComponent) aLambdaS946S0100000_9.l0;
        orderCenterComponent.k = false;
        orderCenterComponent.l = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Throwable t2 = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C411430Fxy) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network onError, e = ");
        sb.append(t2);
        PandaLog.LIZIZ("OrderCenterSideBarViewModel", StringBuilderCache.release(sb));
        ((C0GB0) aLambdaS946S0100000_9.l0).a.setValue(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Exception runtimeException;
        C415520GAx req = (C415520GAx) obj;
        Throwable t2 = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(t2, "t");
        ALog.d("Net_Diag", "from PandaNetWork profile_my_request failed.");
        MyPandaFragment myPandaFragment = (MyPandaFragment) aLambdaS946S0100000_9.l0;
        if (!(t2 instanceof Exception) || (runtimeException = (Exception) t2) == null) {
            runtimeException = new RuntimeException(t2.getMessage());
        }
        myPandaFragment.WO0(runtimeException);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        C419680GQx prompts = (C419680GQx) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = (AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0;
        aIGCUgcFusionToolsUIScene.getClass();
        C0GQU c0gqu = aIGCUgcFusionToolsUIScene.a;
        AIGCMobUtils.LJJJJ(c0gqu.LIZIZ, c0gqu.LIZJ, prompts.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        boolean z;
        AigcGenerationStruct deletedItem = (AigcGenerationStruct) obj;
        InterfaceC419050GOm existedItem = (InterfaceC419050GOm) obj2;
        Intrinsics.checkNotNullParameter(deletedItem, "deletedItem");
        Intrinsics.checkNotNullParameter(existedItem, "existedItem");
        if ((existedItem instanceof C419060GOn) && C419080GOp.LIZ(deletedItem, ((C419060GOn) existedItem).LIZ)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS946S0100000_9.l0;
        if (boolValueOf.booleanValue()) {
            booleanRef.element = true;
        }
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        AigcGenerationStruct deletedItem = (AigcGenerationStruct) obj;
        AigcGenerationStruct existedItem = (AigcGenerationStruct) obj2;
        Intrinsics.checkNotNullParameter(deletedItem, "deletedItem");
        Intrinsics.checkNotNullParameter(existedItem, "existedItem");
        Boolean boolValueOf = Boolean.valueOf(C419080GOp.LIZ(deletedItem, existedItem));
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS946S0100000_9.l0;
        if (boolValueOf.booleanValue()) {
            booleanRef.element = true;
        }
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        MutableLiveData<Pair<Object, Integer>> mutableLiveData;
        CoSearchUser coSearchUser = (CoSearchUser) obj;
        int iIntValue = ((Number) obj2).intValue();
        C430450GnY c430450GnY = ((CoCreateSearchFragment) aLambdaS946S0100000_9.l0).e;
        if (c430450GnY != null && (mutableLiveData = c430450GnY.f) != null) {
            mutableLiveData.setValue(TuplesKt.to(coSearchUser, Integer.valueOf(iIntValue)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        if (((Boolean) obj2).booleanValue()) {
            ((CoCreateSearchFragment) aLambdaS946S0100000_9.l0).uV().resetLoadMoreState();
        } else {
            ((CoCreateSearchFragment) aLambdaS946S0100000_9.l0).uV().LLLLLLLLLL();
        }
        ((CoCreateSearchFragment) aLambdaS946S0100000_9.l0).uV().LLLLZI(list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            ((ArrayList) excludeListViewModel.g).addAll(list);
            if (excludeListViewModel.k == 2) {
                ((ArrayList) excludeListViewModel.j).addAll(list);
            }
        }
        ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel2.al1(CollectionsKt___CollectionsKt.toMutableList((Collection) excludeListViewModel2.g), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            ((ArrayList) excludeListViewModel.h).addAll(list);
            if (excludeListViewModel.k == 3) {
                ((ArrayList) excludeListViewModel.j).addAll(list);
            }
        }
        ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel2.al1(CollectionsKt___CollectionsKt.toMutableList((Collection) excludeListViewModel2.h), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            ((ArrayList) ((ExcludeListViewModel) aLambdaS946S0100000_9.l0).j).addAll(list);
        }
        ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel.f12470m = zBooleanValue;
        excludeListViewModel.al1(excludeListViewModel.j, zBooleanValue);
        if (!zBooleanValue && CollectionUtils.isEmpty(((ExcludeListViewModel) aLambdaS946S0100000_9.l0).j)) {
            ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            excludeListViewModel2.cl1(excludeListViewModel2.j, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            ((ArrayList) excludeListViewModel.f).addAll(list);
            if (excludeListViewModel.k == 1) {
                ((ArrayList) excludeListViewModel.j).addAll(list);
            }
        }
        ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel2.al1(CollectionsKt___CollectionsKt.toMutableList((Collection) excludeListViewModel2.f), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            ((ArrayList) excludeListViewModel.g).clear();
            ((ArrayList) excludeListViewModel.g).addAll(list);
        }
        ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel2.cl1(CollectionsKt___CollectionsKt.toMutableList((Collection) excludeListViewModel2.g), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            ((ArrayList) excludeListViewModel.h).clear();
            ((ArrayList) excludeListViewModel.h).addAll(list);
        }
        ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel2.cl1(CollectionsKt___CollectionsKt.toMutableList((Collection) excludeListViewModel2.h), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (((C1ITU) aLambdaS946S0100000_9.l0).LIZJ.length() <= 0 && ((C1ITU) aLambdaS946S0100000_9.l0).LIZIZ.length() <= 0) {
            return Boolean.FALSE;
        }
        nodeCallback.LIZIZ(null, false);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            ((ArrayList) excludeListViewModel.f).clear();
            ((ArrayList) excludeListViewModel.f).addAll(list);
        }
        ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel2.cl1(CollectionsKt___CollectionsKt.toMutableList((Collection) excludeListViewModel2.f), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        if (((Boolean) obj2).booleanValue()) {
            ((ExcludeSearchFragment) aLambdaS946S0100000_9.l0).uV().resetLoadMoreState();
        } else {
            ((ExcludeSearchFragment) aLambdaS946S0100000_9.l0).uV().LLLLJI();
        }
        ((ExcludeSearchFragment) aLambdaS946S0100000_9.l0).uV().LLLLLIL(list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        AigcClickType aigcClickType = (AigcClickType) obj;
        Function0<Unit> function0 = (Function0) obj2;
        AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl = (AIGCTemplateLoadingBusinessImpl) aLambdaS946S0100000_9.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickNoticeBtn invoke ");
        sb.append(aigcClickType);
        aIGCTemplateLoadingBusinessImpl.LJIILL(StringBuilderCache.release(sb));
        InterfaceC418790GNm interfaceC418790GNm = ((AIGCTemplateLoadingBusinessImpl) aLambdaS946S0100000_9.l0).g;
        if (interfaceC418790GNm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aigcAsyncBridge");
            interfaceC418790GNm = null;
        }
        interfaceC418790GNm.LJ(aigcClickType, function0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        SlipEffect data = (SlipEffect) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (((InfiniAICreationComponent) aLambdaS946S0100000_9.l0).x && (data instanceof SlipEffect.SlipAIResult) && ((SlipEffect.SlipAIResult) data).getType() == SlipAIResultType.EFFECT && iIntValue == ((InfiniAICreationComponent) aLambdaS946S0100000_9.l0).F + 1) {
            return "，点按两次重新生成";
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        boolean z;
        ((Number) obj).intValue();
        SlipEffect data = (SlipEffect) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (((InfiniAICreationComponent) aLambdaS946S0100000_9.l0).x && (data instanceof SlipEffect.SlipAIResult) && ((SlipEffect.SlipAIResult) data).getType() == SlipAIResultType.EFFECT) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        boolean z;
        ((Number) obj).intValue();
        SlipEffect data = (SlipEffect) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (((InfiniAICreationComponent) aLambdaS946S0100000_9.l0).x && (data instanceof SlipEffect.SlipAIResult) && ((SlipEffect.SlipAIResult) data).getType() == SlipAIResultType.EFFECT) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        SlipEffect data = (SlipEffect) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (((InfiniAICreationComponent) aLambdaS946S0100000_9.l0).x && (data instanceof SlipEffect.SlipAIResult) && ((SlipEffect.SlipAIResult) data).getType() == SlipAIResultType.EFFECT && iIntValue == ((InfiniAICreationComponent) aLambdaS946S0100000_9.l0).F + 1) {
            return "，点按两次重新生成";
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (((List) aLambdaS946S0100000_9.l0).isEmpty()) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (Intrinsics.areEqual(((C416810GFw) aLambdaS946S0100000_9.l0).LIZLLL, C416840GFz.LIZ) && ((C416810GFw) aLambdaS946S0100000_9.l0).LJ != null) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (((C1376990lpO) aLambdaS946S0100000_9.l0).LIZIZ.length() > 0) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (!((C416810GFw) aLambdaS946S0100000_9.l0).LJII.LIZ) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String key = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(key, "key");
        ((C1826230xVy) aLambdaS946S0100000_9.l0).M31().isCache().put(key, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String templateIds = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        C1826230xVy c1826230xVy = (C1826230xVy) aLambdaS946S0100000_9.l0;
        C422980GbV c422980GbV = new C422980GbV(iIntValue, templateIds, (String) c1826230xVy.B.getValue(), C2268221DjV.LIZ().LJLJJL().LJIILL());
        HashMap<String, Object> map = new HashMap<>();
        c1826230xVy.s0(map);
        return TuplesKt.to(c422980GbV, map);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String key = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(key, "key");
        ((OneClickFilmPanelComponent) aLambdaS946S0100000_9.l0).M31().isCache().put(key, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String templateIds = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        return TuplesKt.to(new C422980GbV(iIntValue, templateIds, (String) ((OneClickFilmPanelComponent) aLambdaS946S0100000_9.l0).C.getValue(), C2268221DjV.LIZ().LJLJJL().LJIILL()), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (((InspireLogicComponent) aLambdaS946S0100000_9.l0).e && !((InspireLogicComponent) aLambdaS946S0100000_9.l0).getShortVideoContext().b.k) {
            C2268221DjV.LIZ().LJJJJLI().backToInspire();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String str;
        Object objCreateFailure;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ServiceRatingCommentInfo serviceRatingInfo = (ServiceRatingCommentInfo) obj2;
        Intrinsics.checkNotNullParameter(serviceRatingInfo, "serviceRatingInfo");
        ServiceRatingViewModel serviceRatingViewModelZV = ((ServiceRatingTabFragment) aLambdaS946S0100000_9.l0).zV();
        Aweme aweme = ((ServiceRatingTabFragment) aLambdaS946S0100000_9.l0).c;
        serviceRatingViewModelZV.getClass();
        if (aweme != null && (str = aweme.rawCommentData) != null) {
            Object obj3 = null;
            try {
                RawCommentData rawCommentData = (RawCommentData) GsonUtil.getGson().fromJson(str, RawCommentData.class);
                if (rawCommentData != null) {
                    objCreateFailure = Long.valueOf(rawCommentData.getComponentId()).toString();
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.ser8.ser26", "udigsta", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj3 = objCreateFailure;
            }
            String str2 = (String) obj3;
            if (str2 != null && str2.length() != 0) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(serviceRatingViewModelZV), null, null, new ServiceRatingViewModel$updateDiggStatus$1(zBooleanValue, str2, serviceRatingInfo, serviceRatingViewModelZV, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS946S0100000_9 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            X.0Fxy r5 = (X.C411430Fxy) r5
            com.ss.android.ugc.aweme.profile.panda.network.response.OrderCenterSubtitleResponse r6 = (com.ss.android.ugc.aweme.profile.panda.network.response.OrderCenterSubtitleResponse) r6
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r1 = r4.l0
            X.0GB0 r1 = (X.C0GB0) r1
            r0 = 1
            r1.b = r0
            r3 = 0
            if (r6 == 0) goto L59
            X.0GAz r2 = r6.LJJLIIIJLJLI()
            if (r2 == 0) goto L5a
            java.lang.String r0 = r2.LIZLLL()
        L1d:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L4b
            java.lang.Object r1 = r4.l0
            X.0GB0 r1 = (X.C0GB0) r1
            if (r2 == 0) goto L2f
            java.lang.String r0 = r2.LIZIZ()
            if (r0 != 0) goto L31
        L2f:
            java.lang.String r0 = ""
        L31:
            r1.e = r0
            java.lang.Object r1 = r4.l0
            X.0GB0 r1 = (X.C0GB0) r1
            if (r2 == 0) goto L57
            java.lang.Integer r0 = r2.LJ()
        L3d:
            r1.f = r0
            java.lang.Object r0 = r4.l0
            X.0GB0 r0 = (X.C0GB0) r0
            if (r2 == 0) goto L49
            java.lang.Integer r3 = r2.LIZ()
        L49:
            r0.g = r3
        L4b:
            java.lang.Object r0 = r4.l0
            X.0GB0 r0 = (X.C0GB0) r0
            androidx.lifecycle.MutableLiveData<X.0GAz> r0 = r0.a
            r0.setValue(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L57:
            r0 = r3
            goto L3d
        L59:
            r2 = r3
        L5a:
            r0 = r3
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS946S0100000_9.invoke$18(kotlin.jvm.internal.ALambdaS946S0100000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        User user;
        String imprId;
        LogPbBean logPb;
        C415520GAx req = (C415520GAx) obj;
        UserResponse userResponse = (UserResponse) obj2;
        Intrinsics.checkNotNullParameter(req, "req");
        ALog.d("Net_Diag", "from PandaNetWork profile_my_request success.");
        User user2 = null;
        if (userResponse != null) {
            user = userResponse.getUser();
            if (user != null) {
                if (userResponse != null && (logPb = userResponse.getLogPb()) != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                user.setReqLogId(imprId);
            }
        } else {
            user = null;
        }
        AccountProxyService.userService().updateCurUser(user, "MyPandaFragment_requestUserByPandaNetwork");
        MyPandaFragment myPandaFragment = (MyPandaFragment) aLambdaS946S0100000_9.l0;
        if (userResponse != null) {
            user2 = userResponse.getUser();
        }
        myPandaFragment.tm(user2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        ((Boolean) obj2).booleanValue();
        ((CoCreateSearchFragment) aLambdaS946S0100000_9.l0).uV().setData(list);
        if (CollectionUtils.isEmpty(list)) {
            CoCreateSearchFragment coCreateSearchFragment = (CoCreateSearchFragment) aLambdaS946S0100000_9.l0;
            coCreateSearchFragment._$_findCachedViewById(R.id.x2z).setVisibility(0);
            ((DmtStatusView) coCreateSearchFragment._$_findCachedViewById(R.id.xf__res_0x7f0a9969)).showEmpty(false);
        } else {
            ((CoCreateSearchFragment) aLambdaS946S0100000_9.l0)._$_findCachedViewById(R.id.x2z).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        final List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((ExcludeListFragment) aLambdaS946S0100000_9.l0).vV();
        if (zBooleanValue) {
            ((ExcludeListFragment) aLambdaS946S0100000_9.l0).uV().resetLoadMoreState();
        } else {
            ((ExcludeListFragment) aLambdaS946S0100000_9.l0).uV().LLLLJI();
        }
        View view_$_findCachedViewById = ((ExcludeListFragment) aLambdaS946S0100000_9.l0)._$_findCachedViewById(R.id.wne);
        final ExcludeListFragment excludeListFragment = (ExcludeListFragment) aLambdaS946S0100000_9.l0;
        TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0G7M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                excludeListFragment.uV().LLLLLIL(list);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        ((Boolean) obj2).booleanValue();
        ((ExcludeSearchFragment) aLambdaS946S0100000_9.l0).uV().setData(list);
        if (CollectionUtils.isEmpty(list)) {
            ExcludeSearchFragment excludeSearchFragment = (ExcludeSearchFragment) aLambdaS946S0100000_9.l0;
            excludeSearchFragment._$_findCachedViewById(R.id.xf__res_0x7f0a9969).setVisibility(0);
            ((DmtStatusView) excludeSearchFragment._$_findCachedViewById(R.id.xf__res_0x7f0a9969)).showEmpty(false);
        } else {
            ((ExcludeSearchFragment) aLambdaS946S0100000_9.l0)._$_findCachedViewById(R.id.xf__res_0x7f0a9969).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String rawSchema;
        String creationId;
        BizDataSchemaCompat bizDataSchemaCompat;
        String str = (String) obj2;
        if (((Number) obj).intValue() == 1) {
            BizData bizData = ((InfiniEditComposerSourceParser) aLambdaS946S0100000_9.l0).LIZIZ.getBizData();
            String shootWay = null;
            if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null) {
                rawSchema = bizDataSchemaCompat.getRawSchema();
            } else {
                rawSchema = null;
            }
            ComposerLogUtils.LogText logText = new ComposerLogUtils.LogText(false, str, rawSchema);
            ComposerLogUtils.ComposerStage composerStage = ComposerLogUtils.ComposerStage.EDITOR_RESOURCE_FILE;
            BizData bizData2 = ((InfiniEditComposerSourceParser) aLambdaS946S0100000_9.l0).LIZIZ.getBizData();
            if (bizData2 != null) {
                creationId = bizData2.getCreationId();
            } else {
                creationId = null;
            }
            BizData bizData3 = ((InfiniEditComposerSourceParser) aLambdaS946S0100000_9.l0).LIZIZ.getBizData();
            if (bizData3 != null) {
                shootWay = bizData3.getShootWay();
            }
            C0LCE.LIZ(logText, composerStage, creationId, shootWay);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String rawSchema;
        String creationId;
        BizDataSchemaCompat bizDataSchemaCompat;
        String str = (String) obj2;
        if (((Number) obj).intValue() == 1) {
            BizData bizData = ((InfiniEditComposerSourceParser) aLambdaS946S0100000_9.l0).LIZIZ.getBizData();
            String shootWay = null;
            if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null) {
                rawSchema = bizDataSchemaCompat.getRawSchema();
            } else {
                rawSchema = null;
            }
            ComposerLogUtils.LogText logText = new ComposerLogUtils.LogText(false, str, rawSchema);
            ComposerLogUtils.ComposerStage composerStage = ComposerLogUtils.ComposerStage.EDITOR_RESOURCE_FILE;
            BizData bizData2 = ((InfiniEditComposerSourceParser) aLambdaS946S0100000_9.l0).LIZIZ.getBizData();
            if (bizData2 != null) {
                creationId = bizData2.getCreationId();
            } else {
                creationId = null;
            }
            BizData bizData3 = ((InfiniEditComposerSourceParser) aLambdaS946S0100000_9.l0).LIZIZ.getBizData();
            if (bizData3 != null) {
                shootWay = bizData3.getShootWay();
            }
            C0LCE.LIZ(logText, composerStage, creationId, shootWay);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        C1FDY c1fdy;
        String text = (String) obj2;
        Intrinsics.checkNotNullParameter(text, "text");
        ((RecordStickerLogicComponent) aLambdaS946S0100000_9.l0).getClass();
        C2307341FDd c2307341FDdLJIIIZ = DiyPropParser.LJIIIZ((String) obj);
        if (c2307341FDdLJIIIZ != null && (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_TextInput)) != null) {
            C1FDZ<?, ?> c1fdz = c1fdzArrLIZJ[0];
            if ((c1fdz instanceof C1FDY) && (c1fdy = (C1FDY) c1fdz) != null) {
                UIAnnotationUpdateType uIAnnotationUpdateType = UIAnnotationUpdateType.UIAnnotationUpdateType_Done;
                C1FE2 c1fe2 = new C1FE2() { // from class: X.0Gf1
                    @Override // X.C1FE7
                    public final void onSuccess() {
                    }

                    @Override // X.C1FE1
                    public final void LIZ(UIAnnotationErrorCode uIAnnotationErrorCode) {
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DiyPropParser#previewText errorCode:");
                        sb.append(uIAnnotationErrorCode);
                        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                    }
                };
                C2307561FDz.LIZ();
                ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS43S0400000_50(c1fdy, text, uIAnnotationUpdateType, c1fe2, 5));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String event = (String) obj;
        final Map map = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(map, "map");
        InfiniAICreationComponent infiniAICreationComponent = (InfiniAICreationComponent) aLambdaS946S0100000_9.l0;
        final String effect_id = null;
        if (infiniAICreationComponent.w) {
            final List<String> customizedKeywords = infiniAICreationComponent.d.getCustomizedKeywords();
            Effect effect = ((InfiniAICreationComponent) aLambdaS946S0100000_9.l0).d.getEffect();
            if (effect != null) {
                effect_id = C418540GMn.LJIIJ(effect);
            }
            Effect effect2 = ((InfiniAICreationComponent) aLambdaS946S0100000_9.l0).d.getEffect();
            if (effect2 != null) {
                C418540GMn.LJIIIZ(effect2);
            }
            CreativeMonitorExperiment.LJII(event, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobAICreationPropEventForAISuite$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String strJoinToString$default;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(map);
                    List<String> list = customizedKeywords;
                    if (list != null) {
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    } else {
                        strJoinToString$default = null;
                    }
                    creativeMobEvent.appendParam("keywords", strJoinToString$default);
                    creativeMobEvent.appendParam("ai_type", effect_id);
                    creativeMobEvent.appendParam("ai_suite_type", effect_id);
                    return Unit.INSTANCE;
                }
            });
        } else {
            Effect effect3 = infiniAICreationComponent.D;
            if (effect3 != null) {
                effect_id = effect3.getEffect_id();
            }
            final List<String> customizedKeywords2 = ((InfiniAICreationComponent) aLambdaS946S0100000_9.l0).d.getCustomizedKeywords();
            CreativeMonitorExperiment.LJII(event, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobAICreationPropEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String strJoinToString$default;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(map);
                    creativeMobEvent.appendParam("effect_id", effect_id);
                    List<String> list = customizedKeywords2;
                    if (list != null) {
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    } else {
                        strJoinToString$default = null;
                    }
                    creativeMobEvent.appendParam("keywords", strJoinToString$default);
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String path;
        List medias = (List) obj;
        Intrinsics.checkNotNullParameter(medias, "medias");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(medias, 10)), 16));
        for (Object obj3 : medias) {
            linkedHashMap.put(((AigcMedia) obj3).getUsage(), obj3);
        }
        AigcMedia aigcMedia = (AigcMedia) linkedHashMap.get("client_render");
        String path2 = null;
        if (aigcMedia != null) {
            path = aigcMedia.getPath();
        } else {
            path = null;
        }
        AigcMedia aigcMedia2 = (AigcMedia) linkedHashMap.get("save_local");
        if (aigcMedia2 != null) {
            path2 = aigcMedia2.getPath();
        }
        if (path != null && path2 != null) {
            ((InfiniAILoraPostProcessComponent) aLambdaS946S0100000_9.l0).onResponse(path, path2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Map<String, List<AigcResource>> resourceMapImpl;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse;
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse2 = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ;
        if (aigcProcessTaskInfoResponse2 != null) {
            resourceMapImpl = aigcProcessTaskInfoResponse2.getResourceMapImpl();
        } else {
            resourceMapImpl = null;
        }
        if (resourceMapImpl != null && !resourceMapImpl.isEmpty()) {
            if (((C416810GFw) aLambdaS946S0100000_9.l0).LJFF.getDownloadUgcEffect() != null) {
                C416810GFw c416810GFw = (C416810GFw) aLambdaS946S0100000_9.l0;
                c416810GFw.LJI = c416810GFw.LJFF.getDownloadUgcEffect();
                nodeCallback.LIZIZ(null, false);
                return Boolean.TRUE;
            }
            if (AIGCRetryConfig.LIZ() && (aigcProcessTaskInfoResponse = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ) != null && aigcProcessTaskInfoResponse.getRetryDetailImpl() != null) {
                nodeCallback.LIZIZ(null, false);
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        nodeCallback.LIZIZ(null, false);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Effect effect = ((C416810GFw) aLambdaS946S0100000_9.l0).LJI;
        if (effect != null) {
            if (!C418540GMn.LJJIJLIJ(effect) && !C418540GMn.LJJJIL(effect)) {
                nodeCallback.LIZIZ(null, false);
                return Boolean.TRUE;
            }
            if (!C418540GMn.LIZ(effect) || (C418540GMn.LJIILL(effect) && !C418540GMn.LJJJJLI(effect))) {
                nodeCallback.LIZIZ(null, false);
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List<String> firstRawResourceUrlList;
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (!((C416810GFw) aLambdaS946S0100000_9.l0).LJII.LIZLLL) {
            nodeCallback.LIZIZ(null, false);
            C417920GKd.LJII("[DownloadRawImageListNode]: ");
            return Boolean.TRUE;
        }
        if (!AigcUgcFusionMainConfig.LIZ()) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ;
        if (aigcProcessTaskInfoResponse != null && (firstRawResourceUrlList = aigcProcessTaskInfoResponse.getFirstRawResourceUrlList()) != null && !firstRawResourceUrlList.isEmpty()) {
            return Boolean.FALSE;
        }
        nodeCallback.LIZIZ(null, false);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        Map<String, List<AigcResource>> resourceMapImpl;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse;
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse2 = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ;
        if (aigcProcessTaskInfoResponse2 != null) {
            resourceMapImpl = aigcProcessTaskInfoResponse2.getResourceMapImpl();
        } else {
            resourceMapImpl = null;
        }
        if (resourceMapImpl != null && !resourceMapImpl.isEmpty()) {
            if (AIGCRetryConfig.LIZ() && (aigcProcessTaskInfoResponse = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ) != null && aigcProcessTaskInfoResponse.getRetryDetailImpl() != null) {
                nodeCallback.LIZIZ(null, false);
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        nodeCallback.LIZIZ(null, false);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String strLJFF;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse;
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Effect effect = ((C416810GFw) aLambdaS946S0100000_9.l0).LJI;
        if (effect != null) {
            strLJFF = C418540GMn.LJFF(effect);
        } else {
            strLJFF = null;
        }
        if (strLJFF != null && strLJFF.length() != 0) {
            if (AIGCRetryConfig.LIZ() && (aigcProcessTaskInfoResponse = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ) != null && aigcProcessTaskInfoResponse.getRetryDetailImpl() != null) {
                nodeCallback.LIZIZ(null, false);
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        nodeCallback.LIZIZ(null, false);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String ugcEffectIdImpl;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse;
        Map<String, List<AigcResource>> resourceMapImpl;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse2;
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse3 = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ;
        if (aigcProcessTaskInfoResponse3 != null) {
            ugcEffectIdImpl = aigcProcessTaskInfoResponse3.getUgcEffectIdImpl();
        } else {
            ugcEffectIdImpl = null;
        }
        if (ugcEffectIdImpl != null && ugcEffectIdImpl.length() != 0 && (aigcProcessTaskInfoResponse = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ) != null && (resourceMapImpl = aigcProcessTaskInfoResponse.getResourceMapImpl()) != null && !resourceMapImpl.isEmpty()) {
            if (AIGCRetryConfig.LIZ() && (aigcProcessTaskInfoResponse2 = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ) != null && aigcProcessTaskInfoResponse2.getRetryDetailImpl() != null) {
                nodeCallback.LIZIZ(null, false);
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        nodeCallback.LIZIZ(null, false);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse;
        Map<String, List<AigcResource>> resourceMapImpl;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse2;
        AigcQueryResponseJson aigcQueryResponseJsonLJ;
        String postProcessIdList;
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (!AigcUgcFusionMainConfig.LIZ()) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse3 = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ;
        if ((aigcProcessTaskInfoResponse3 != null && (aigcQueryResponseJsonLJ = C416880GGd.LJ(aigcProcessTaskInfoResponse3)) != null && (postProcessIdList = aigcQueryResponseJsonLJ.getPostProcessIdList()) != null && postProcessIdList.length() == 0) || (aigcProcessTaskInfoResponse = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ) == null || (resourceMapImpl = aigcProcessTaskInfoResponse.getResourceMapImpl()) == null || resourceMapImpl.isEmpty()) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        if (AIGCRetryConfig.LIZ() && (aigcProcessTaskInfoResponse2 = ((C416810GFw) aLambdaS946S0100000_9.l0).LJ) != null && aigcProcessTaskInfoResponse2.getRetryDetailImpl() != null) {
            nodeCallback.LIZIZ(null, false);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String effectId;
        ((Number) obj).intValue();
        AigcProcessTaskInfoResponse queryResult = (AigcProcessTaskInfoResponse) obj2;
        Intrinsics.checkNotNullParameter(queryResult, "queryResult");
        C416810GFw c416810GFw = (C416810GFw) aLambdaS946S0100000_9.l0;
        c416810GFw.LJ = queryResult;
        c416810GFw.LJFF.setQueryResponse(queryResult);
        AICreationTaskInfo aICreationTaskInfo = ((C416810GFw) aLambdaS946S0100000_9.l0).LIZJ;
        AICreationTaskInfo aICreationTaskInfoLIZ = null;
        if (aICreationTaskInfo == null || (effectId = aICreationTaskInfo.getEffectId()) == null || effectId.length() == 0) {
            C416810GFw c416810GFw2 = (C416810GFw) aLambdaS946S0100000_9.l0;
            AICreationTaskInfo aICreationTaskInfo2 = c416810GFw2.LIZJ;
            if ((aICreationTaskInfo2 instanceof AICreationTaskInfo) && aICreationTaskInfo2 != null) {
                String ugcEffectIdImpl = queryResult.getUgcEffectIdImpl();
                if (ugcEffectIdImpl == null && (ugcEffectIdImpl = queryResult.getEffectIdImpl()) == null) {
                    ugcEffectIdImpl = "";
                }
                aICreationTaskInfoLIZ = AICreationTaskInfo.LIZ(aICreationTaskInfo2, ugcEffectIdImpl, null, 0, null, 0, null, null, false, 16777214);
            }
            c416810GFw2.LIZJ = aICreationTaskInfoLIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        HashMap<String, Object> map;
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        C1826230xVy c1826230xVy = (C1826230xVy) aLambdaS946S0100000_9.l0;
        String str = (String) c1826230xVy.B.getValue();
        if (iIntValue == CategoryInfoType.ChildrenCategories.getValue()) {
            jLongValue = EditGenericEffectPanelCategoryId.LIZ();
        }
        String strLJIILL = C2268221DjV.LIZ().LJLJJL().LJIILL();
        String json = GsonProtectorUtils.toJson(GsonUtils.LIZIZ.getINSTANCE(), NLETemplateJNI.NLETemplateModel_getSupportFeatureList());
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        CKTemplateCategoryRequest cKTemplateCategoryRequest = new CKTemplateCategoryRequest(str, jLongValue, json, iIntValue, false, 0L, 0, 0, 0, strLJIILL, c1826230xVy.I0());
        if (C422910GbO.LIZ()) {
            map = new HashMap<>();
            map.put("get_collect_status", Boolean.TRUE);
            c1826230xVy.s0(map);
        } else {
            map = null;
        }
        return TuplesKt.to(cKTemplateCategoryRequest, map);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) aLambdaS946S0100000_9.l0;
        String str = (String) oneClickFilmPanelComponent.C.getValue();
        if (iIntValue == CategoryInfoType.ChildrenCategories.getValue()) {
            jLongValue = ((Number) OneClickFilmPanelCategoryId.LIZ.getValue()).longValue();
        }
        String strLJIILL = C2268221DjV.LIZ().LJLJJL().LJIILL();
        String json = GsonProtectorUtils.toJson(GsonUtils.LIZIZ.getINSTANCE(), NLETemplateJNI.NLETemplateModel_getSupportFeatureList());
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        CKTemplateCategoryRequest cKTemplateCategoryRequest = new CKTemplateCategoryRequest(str, jLongValue, json, iIntValue, false, 0L, 0, 0, 0, strLJIILL, oneClickFilmPanelComponent.A0());
        HashMap<String, Object> map = new HashMap<>();
        oneClickFilmPanelComponent.t0(map);
        return TuplesKt.to(cKTemplateCategoryRequest, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        ?? EmptyList;
        List listSplit$default;
        ((Number) obj).intValue();
        C0GV4 c0gv4 = (C0GV4) obj2;
        if (c0gv4 instanceof C0GV3) {
            ((AICreationCreatePanelCreateEffectHolder) aLambdaS946S0100000_9.l0).LIZJ.LIZ.invoke(c0gv4);
            ((AICreationCreatePanelCreateEffectHolder) aLambdaS946S0100000_9.l0).LIZJ.LIZLLL.invoke();
            WrapLineFlowLayout wrapLineFlowLayout = ((AICreationCreatePanelCreateEffectHolder) aLambdaS946S0100000_9.l0).LJI;
            if (wrapLineFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
                wrapLineFlowLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(wrapLineFlowLayout);
            String keywords = ((C0GV3) c0gv4).LIZ.getKeywords();
            if (keywords != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) keywords, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP, ", "}, false, 0, 6, (Object) null)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : listSplit$default) {
                    if (((String) obj3).length() > 0) {
                        arrayList.add(obj3);
                    }
                }
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    EmptyList.add(new C421110GWk(AICreationArtStyleKeywordType.SERVER, (String) it.next()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List listPlus = CollectionsKt___CollectionsKt.plus((Collection) EmptyList, (Iterable) ((AICreationCreatePanelCreateEffectHolder) aLambdaS946S0100000_9.l0).LIZIZ.getState().LJII);
            AICreationCreatePanelCreateEffectHolder aICreationCreatePanelCreateEffectHolder = (AICreationCreatePanelCreateEffectHolder) aLambdaS946S0100000_9.l0;
            int i = 0;
            for (Object obj4 : listPlus) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C421100GWj c421100GWjLIZ = aICreationCreatePanelCreateEffectHolder.LIZ(i, (C421110GWk) obj4);
                WrapLineFlowLayout wrapLineFlowLayout2 = aICreationCreatePanelCreateEffectHolder.LJI;
                if (wrapLineFlowLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
                    wrapLineFlowLayout2 = null;
                }
                wrapLineFlowLayout2.addView(c421100GWjLIZ);
                i = i2;
            }
            AICreationCreatePanelCreateEffectHolder aICreationCreatePanelCreateEffectHolder2 = (AICreationCreatePanelCreateEffectHolder) aLambdaS946S0100000_9.l0;
            if (aICreationCreatePanelCreateEffectHolder2.LJIILLIIL) {
                aICreationCreatePanelCreateEffectHolder2.LJIILLIIL = false;
            }
            aICreationCreatePanelCreateEffectHolder2.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        ?? EmptyList;
        List listSplit$default;
        ((Number) obj).intValue();
        C0GV4 c0gv4 = (C0GV4) obj2;
        if (c0gv4 instanceof C0GV3) {
            ((AICreationCreatePanelScene) aLambdaS946S0100000_9.l0).getUiActions().LIZ.invoke(c0gv4);
            ((AICreationCreatePanelScene) aLambdaS946S0100000_9.l0).getUiActions().LIZLLL.invoke();
            WrapLineFlowLayout wrapLineFlowLayout = ((AICreationCreatePanelScene) aLambdaS946S0100000_9.l0).d;
            if (wrapLineFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
                wrapLineFlowLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(wrapLineFlowLayout);
            String keywords = ((C0GV3) c0gv4).LIZ.getKeywords();
            if (keywords != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) keywords, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP, ", "}, false, 0, 6, (Object) null)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : listSplit$default) {
                    if (((String) obj3).length() > 0) {
                        arrayList.add(obj3);
                    }
                }
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    EmptyList.add(new C421110GWk(AICreationArtStyleKeywordType.SERVER, (String) it.next()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List listPlus = CollectionsKt___CollectionsKt.plus((Collection) EmptyList, (Iterable) ((AICreationCreatePanelScene) aLambdaS946S0100000_9.l0).getUiStates().getState().LJII);
            AICreationCreatePanelScene aICreationCreatePanelScene = (AICreationCreatePanelScene) aLambdaS946S0100000_9.l0;
            int i = 0;
            for (Object obj4 : listPlus) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C421100GWj c421100GWjLLJJIJIIJIL = aICreationCreatePanelScene.LLJJIJIIJIL(i, (C421110GWk) obj4);
                WrapLineFlowLayout wrapLineFlowLayout2 = aICreationCreatePanelScene.d;
                if (wrapLineFlowLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
                    wrapLineFlowLayout2 = null;
                }
                wrapLineFlowLayout2.addView(c421100GWjLLJJIJIIJIL);
                i = i2;
            }
            AICreationCreatePanelScene aICreationCreatePanelScene2 = (AICreationCreatePanelScene) aLambdaS946S0100000_9.l0;
            if (aICreationCreatePanelScene2.o) {
                aICreationCreatePanelScene2.o = false;
            }
            aICreationCreatePanelScene2.LLJJIJIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        SpannableStringBuilder spannableStringBuilder;
        C419680GQx prompts = (C419680GQx) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("append ");
        sb.append(prompts.LIZIZ());
        C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
        ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).LLJLLIL(prompts, iIntValue, "choose");
        AppCompatEditText appCompatEditText = ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).u;
        AppCompatEditText appCompatEditText2 = null;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            appCompatEditText = null;
        }
        Editable text = appCompatEditText.getText();
        if (text instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) text;
        } else {
            spannableStringBuilder = null;
        }
        int length = 0;
        if (spannableStringBuilder != null) {
            AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = (AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0;
            aIGCUgcFusionToolsUIScene.getClass();
            if (!StringsKt__StringsKt.endsWith$default((CharSequence) spannableStringBuilder, (CharSequence) "，", false, 2, (Object) null) && !StringsKt__StringsKt.endsWith$default((CharSequence) spannableStringBuilder, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null) && spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "，");
            }
            spannableStringBuilder.append((CharSequence) aIGCUgcFusionToolsUIScene.M.LIZ(new AIFusionKeywordSpan(prompts)));
            spannableStringBuilder.append((CharSequence) "，");
        }
        AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene2 = (AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0;
        if (aIGCUgcFusionToolsUIScene2.g1) {
            AppCompatEditText appCompatEditText3 = aIGCUgcFusionToolsUIScene2.u;
            if (appCompatEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                appCompatEditText3 = null;
            }
            AppCompatEditText appCompatEditText4 = ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).u;
            if (appCompatEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            } else {
                appCompatEditText2 = appCompatEditText4;
            }
            Editable text2 = appCompatEditText2.getText();
            if (text2 != null) {
                length = text2.length();
            }
            appCompatEditText3.setSelection(length);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson;
        int statusCodeImpl;
        String statusMsgImpl;
        String taskIdImpl;
        int waitingMinutes;
        String waitTimeTip;
        String respJsonImpl;
        AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) obj;
        Effect effect = (Effect) obj2;
        if (aigcProcessResponse != null && (respJsonImpl = aigcProcessResponse.getRespJsonImpl()) != null) {
            aigcAsyncProcessResponseJson = (AigcAsyncProcessResponseJson) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), respJsonImpl, AigcAsyncProcessResponseJson.class);
        } else {
            aigcAsyncProcessResponseJson = null;
        }
        if (aigcProcessResponse != null) {
            statusCodeImpl = aigcProcessResponse.getStatusCodeImpl();
        } else {
            statusCodeImpl = -1;
        }
        if (aigcProcessResponse != null) {
            statusMsgImpl = aigcProcessResponse.getStatusMsgImpl();
        } else {
            statusMsgImpl = null;
        }
        if (aigcProcessResponse != null) {
            taskIdImpl = aigcProcessResponse.getTaskIdImpl();
        } else {
            taskIdImpl = null;
        }
        if (aigcAsyncProcessResponseJson != null) {
            waitingMinutes = aigcAsyncProcessResponseJson.getWaitingMinutes();
        } else {
            waitingMinutes = 1;
        }
        if (aigcAsyncProcessResponseJson != null) {
            waitTimeTip = aigcAsyncProcessResponseJson.getWaitTimeTip();
        } else {
            waitTimeTip = null;
        }
        AiProfileTaskResponse aiProfileTaskResponse = new AiProfileTaskResponse(statusCodeImpl, statusMsgImpl, new AiPortraitTaskStruct(taskIdImpl, null, waitingMinutes, waitTimeTip, null, null, null, null, null, null, null, null, null, null), null, null, null, null, null);
        C0GJP.LIZ();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(((AICreationQueueInfoActivity) aLambdaS946S0100000_9.l0).v)), null, null, new AICreationQueueInfoActivity$sendAIProcessRequest$1$1((AICreationQueueInfoActivity) aLambdaS946S0100000_9.l0, aiProfileTaskResponse, effect, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        boolean z;
        String taskUUID = (String) obj;
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter(taskUUID, "taskUUID");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        AigcEnhanceAipModel aigcEnhanceAipModel = ((C1ITU) aLambdaS946S0100000_9.l0).LJI.LIZ;
        if (aigcEnhanceAipModel.getBizName().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && aigcEnhanceAipModel.getStepName().length() != 0 && aigcEnhanceAipModel.getReqJson().length() != 0) {
            if (((C1ITU) aLambdaS946S0100000_9.l0).LJI.LIZ.getAipUploadBinary()) {
                if (((C1ITU) aLambdaS946S0100000_9.l0).LIZIZ.length() == 0 || !FileUtils.LIZ(((C1ITU) aLambdaS946S0100000_9.l0).LIZIZ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(taskUUID);
                    sb.append(" Failed1, Invalid compressedSourcePath: ");
                    sb.append(((C1ITU) aLambdaS946S0100000_9.l0).LIZIZ);
                    nodeCallback.LIZJ(-10007, new Throwable(StringBuilderCache.release(sb)));
                    return Boolean.TRUE;
                }
            } else if (((C1ITU) aLambdaS946S0100000_9.l0).LIZJ.length() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(taskUUID);
                sb2.append(" Failed1, Invalid compressedSourceTosUri: ");
                sb2.append(((C1ITU) aLambdaS946S0100000_9.l0).LIZJ);
                nodeCallback.LIZJ(-10007, new Throwable(StringBuilderCache.release(sb2)));
                return Boolean.TRUE;
            }
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(taskUUID);
        sb3.append(" Failed1, Invalid Param: ");
        sb3.append(aigcEnhanceAipModel.getBizName());
        sb3.append(", ");
        sb3.append(aigcEnhanceAipModel.getStepName());
        sb3.append(", ");
        sb3.append(aigcEnhanceAipModel.getReqJson());
        nodeCallback.LIZJ(-10007, new Throwable(StringBuilderCache.release(sb3)));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            ((ArrayList) ((ExcludeListViewModel) aLambdaS946S0100000_9.l0).j).addAll(list);
        }
        ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel.f12470m = true;
        if (!zBooleanValue && ((Number) excludeListViewModel.f12471t.getValue()).intValue() > 0) {
            ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            ((ArrayList) excludeListViewModel2.j).add(new C05M4(((Context) excludeListViewModel2.u.getValue()).getString(R.string.__res_0x7f117219, Integer.valueOf(((Number) ((ExcludeListViewModel) aLambdaS946S0100000_9.l0).f12471t.getValue()).intValue())), 3));
        }
        ExcludeListViewModel excludeListViewModel3 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel3.al1(excludeListViewModel3.j, true);
        if (!zBooleanValue) {
            ExcludeListViewModel excludeListViewModel4 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            excludeListViewModel4.k = 3;
            excludeListViewModel4.l = true;
            if (CollectionUtils.isEmpty(excludeListViewModel4.j)) {
                ((ExcludeListViewModel) aLambdaS946S0100000_9.l0).loadMore(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null) {
            ((ArrayList) ((ExcludeListViewModel) aLambdaS946S0100000_9.l0).j).addAll(list);
        }
        ExcludeListViewModel excludeListViewModel = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel.f12470m = true;
        if (!zBooleanValue && ((Number) excludeListViewModel.s.getValue()).intValue() != 0) {
            ExcludeListViewModel excludeListViewModel2 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            ((ArrayList) excludeListViewModel2.j).add(new C05M4(((Context) excludeListViewModel2.u.getValue()).getString(R.string.__res_0x7f117218, Integer.valueOf(((Number) ((ExcludeListViewModel) aLambdaS946S0100000_9.l0).s.getValue()).intValue())), 2));
        }
        ExcludeListViewModel excludeListViewModel3 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
        excludeListViewModel3.al1(excludeListViewModel3.j, true);
        if (!zBooleanValue) {
            ExcludeListViewModel excludeListViewModel4 = (ExcludeListViewModel) aLambdaS946S0100000_9.l0;
            excludeListViewModel4.k = 2;
            excludeListViewModel4.l = true;
            if (CollectionUtils.isEmpty(excludeListViewModel4.j)) {
                ((ExcludeListViewModel) aLambdaS946S0100000_9.l0).loadMore(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String taskUUID = (String) obj;
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter(taskUUID, "taskUUID");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        C1ITS c1its = (C1ITS) aLambdaS946S0100000_9.l0;
        if (c1its.LJIIIIZZ.LJI) {
            if (c1its.LIZJ.length() == 0 || ((C1ITS) aLambdaS946S0100000_9.l0).LIZLLL.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(taskUUID);
                sb.append(" Failed1, Invalid Param: ");
                sb.append(((C1ITS) aLambdaS946S0100000_9.l0).LIZJ);
                sb.append(", ");
                sb.append(((C1ITS) aLambdaS946S0100000_9.l0).LIZLLL);
                nodeCallback.LIZJ(-10007, new Throwable(StringBuilderCache.release(sb)));
                return Boolean.TRUE;
            }
        } else if (c1its.LIZJ.length() == 0 || ((C1ITS) aLambdaS946S0100000_9.l0).LJ.length() == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(taskUUID);
            sb2.append(" Failed2, Invalid Param: ");
            sb2.append(((C1ITS) aLambdaS946S0100000_9.l0).LIZJ);
            sb2.append(", ");
            sb2.append(((C1ITS) aLambdaS946S0100000_9.l0).LJ);
            nodeCallback.LIZJ(-10007, new Throwable(StringBuilderCache.release(sb2)));
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        AigcClickType aigcClickType = (AigcClickType) obj;
        Function0 function0 = (Function0) obj2;
        AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl = (AIGCEffectLoadingBusinessImpl) aLambdaS946S0100000_9.l0;
        aIGCEffectLoadingBusinessImpl.LJJ("clickNoticeBtnListener");
        if (CreationReviewerExtKt.LLILZ(aIGCEffectLoadingBusinessImpl.LJIIZILJ())) {
            C680160QfL c680160QfL = aIGCEffectLoadingBusinessImpl.d;
            KProperty<?>[] kPropertyArr = AIGCEffectLoadingBusinessImpl.x;
            InterfaceC417850GJw interfaceC417850GJw = (InterfaceC417850GJw) c680160QfL.getValue(aIGCEffectLoadingBusinessImpl, kPropertyArr[1]);
            if (interfaceC417850GJw != null) {
                interfaceC417850GJw.X21(aIGCEffectLoadingBusinessImpl.LJIJI());
            }
            InterfaceC417850GJw interfaceC417850GJw2 = (InterfaceC417850GJw) aIGCEffectLoadingBusinessImpl.d.getValue(aIGCEffectLoadingBusinessImpl, kPropertyArr[1]);
            if (interfaceC417850GJw2 != null) {
                interfaceC417850GJw2.r70("inform_me", null);
            }
            ObjectContainer objectContainer = aIGCEffectLoadingBusinessImpl.a;
            Activity activityLJIILLIIL = aIGCEffectLoadingBusinessImpl.LJIILLIIL();
            Intrinsics.checkNotNull(activityLJIILLIIL, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            new C422500Gaj(objectContainer, (FragmentActivity) activityLJIILLIIL).LIZ(new ALambdaS840S0100000_9(aIGCEffectLoadingBusinessImpl, 414));
            InterfaceC417850GJw interfaceC417850GJw3 = (InterfaceC417850GJw) aIGCEffectLoadingBusinessImpl.d.getValue(aIGCEffectLoadingBusinessImpl, kPropertyArr[1]);
            if (interfaceC417850GJw3 != null) {
                interfaceC417850GJw3.M21(aIGCEffectLoadingBusinessImpl.LJIILLIIL());
            }
        } else {
            C0GK0 c0gk0 = (C0GK0) aIGCEffectLoadingBusinessImpl.j.getValue(aIGCEffectLoadingBusinessImpl, AIGCEffectLoadingBusinessImpl.x[7]);
            if (c0gk0 != null) {
                String strLJIJI = aIGCEffectLoadingBusinessImpl.LJIJI();
                if (strLJIJI == null) {
                    strLJIJI = "";
                }
                c0gk0.Y60(strLJIJI, new ALambdaS283S0300000_9(aIGCEffectLoadingBusinessImpl, (AIGCEffectLoadingBusinessImpl) aigcClickType, (AigcClickType) function0, (Function0<Unit>) 23));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$92(kotlin.jvm.internal.ALambdaS946S0100000_9 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.rv.LoadType r7 = (com.ss.android.ugc.aweme.rv.LoadType) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.rv.LoadType r0 = com.ss.android.ugc.aweme.rv.LoadType.FIRST
            r2 = 2131850267(0x7f11741b, float:1.9334091E38)
            r4 = -3
            r1 = -2
            if (r7 != r0) goto L73
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter r0 = r0.LJI
            boolean r0 = r0.LLLLZ()
            r3 = 1
            if (r0 != 0) goto L4f
            if (r5 == r4) goto L47
            if (r5 == r1) goto L47
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            r0.LIZLLL(r3)
        L2e:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.LJIIIIZZ
            r1 = 0
            r0.setRefreshing(r1)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            r0.LJIIIZ = r1
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            r0.LJIIJ = r1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            r0.LIZJ(r3)
            goto L2e
        L4f:
            if (r5 == r1) goto L53
            if (r5 != r4) goto L69
        L53:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher r1 = r0.LIZJ
            com.ss.android.ugc.aweme.inspire.model.InspireCategory r0 = r0.LIZIZ
            boolean r0 = r1.hasMore(r0)
            if (r0 != 0) goto L69
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            r0.LIZJ(r3)
            goto L2e
        L69:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            android.app.Activity r0 = r0.LIZ
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r2, r0)
            goto L2e
        L73:
            com.ss.android.ugc.aweme.rv.LoadType r0 = com.ss.android.ugc.aweme.rv.LoadType.MORE
            if (r7 != r0) goto L2e
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter r0 = r0.LJI
            boolean r0 = r0.LLLLZ()
            if (r0 == 0) goto L95
            if (r5 == r1) goto L87
            if (r5 != r4) goto L95
        L87:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher r1 = r0.LIZJ
            com.ss.android.ugc.aweme.inspire.model.InspireCategory r0 = r0.LIZIZ
            boolean r0 = r1.hasMore(r0)
            if (r0 == 0) goto L2e
        L95:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            boolean r0 = r0.LJIIJ
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder) r0
            android.app.Activity r0 = r0.LIZ
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r2, r0)
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS946S0100000_9.invoke$92(kotlin.jvm.internal.ALambdaS946S0100000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        ?? EmptyList;
        SpannableStringBuilder spannableStringBuilder;
        Character orNull;
        C419680GQx prompts = (C419680GQx) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKeywordRemove ");
        sb.append(prompts.LIZIZ());
        C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
        ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).LLJLLIL(prompts, iIntValue, "cancel");
        AppCompatEditText appCompatEditText = ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).u;
        AppCompatEditText appCompatEditText2 = null;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            appCompatEditText = null;
        }
        Editable text = appCompatEditText.getText();
        if (text != null) {
            ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).getClass();
            AIFusionKeywordSpan[] aIFusionKeywordSpanArr = (AIFusionKeywordSpan[]) text.getSpans(0, text.length(), AIFusionKeywordSpan.class);
            if (aIFusionKeywordSpanArr != null) {
                EmptyList = new ArrayList(aIFusionKeywordSpanArr.length);
                for (AIFusionKeywordSpan aIFusionKeywordSpan : aIFusionKeywordSpanArr) {
                    Intrinsics.checkNotNull(aIFusionKeywordSpan, "null cannot be cast to non-null type com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span.AIFusionKeywordSpan");
                    EmptyList.add(aIFusionKeywordSpan);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (EmptyList != 0) {
                }
            }
            Iterator it = EmptyList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((AIFusionKeywordSpan) next).a.LIZ, prompts.LIZ)) {
                    if (next != null) {
                        AppCompatEditText appCompatEditText3 = ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).u;
                        if (appCompatEditText3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                            appCompatEditText3 = null;
                        }
                        Editable text2 = appCompatEditText3.getText();
                        if (text2 != null) {
                            Integer numValueOf = Integer.valueOf(text2.getSpanStart(next));
                            if (numValueOf.intValue() >= 0) {
                                int iIntValue2 = numValueOf.intValue();
                                AppCompatEditText appCompatEditText4 = ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).u;
                                if (appCompatEditText4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                                    appCompatEditText4 = null;
                                }
                                Editable text3 = appCompatEditText4.getText();
                                if (text3 != null) {
                                    Integer numValueOf2 = Integer.valueOf(text3.getSpanEnd(next));
                                    if (numValueOf2.intValue() >= 0) {
                                        int iIntValue3 = numValueOf2.intValue();
                                        AppCompatEditText appCompatEditText5 = ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).u;
                                        if (appCompatEditText5 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                                            appCompatEditText5 = null;
                                        }
                                        Editable text4 = appCompatEditText5.getText();
                                        if ((text4 instanceof SpannableStringBuilder) && (spannableStringBuilder = (SpannableStringBuilder) text4) != null) {
                                            AppCompatEditText appCompatEditText6 = ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).u;
                                            if (appCompatEditText6 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                                            } else {
                                                appCompatEditText2 = appCompatEditText6;
                                            }
                                            Editable text5 = appCompatEditText2.getText();
                                            if (text5 != null && (orNull = StringsKt___StringsKt.getOrNull(text5, iIntValue3)) != null && C421410GXo.LIZIZ(orNull.charValue())) {
                                                iIntValue3++;
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("onKeywordRemove range: ");
                                            sb2.append(iIntValue2);
                                            sb2.append(' ');
                                            sb2.append(iIntValue3);
                                            C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb2));
                                            spannableStringBuilder.delete(iIntValue2, iIntValue3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS946S0100000_9 r12, java.lang.Object r13, java.lang.Object r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS946S0100000_9.invoke$3(kotlin.jvm.internal.ALambdaS946S0100000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        String str;
        Object objFirstOrNull;
        C419680GQx prompts = (C419680GQx) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKeywordSelected ");
        sb.append(prompts.LIZIZ());
        C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
        AppCompatEditText appCompatEditText = ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).u;
        IntRange intRange = null;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            appCompatEditText = null;
        }
        Editable text = appCompatEditText.getText();
        if (text instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) text;
        } else {
            spannableStringBuilder = null;
        }
        if (spannableStringBuilder == null) {
            return Boolean.FALSE;
        }
        String prompt = prompts.LIZ;
        AppCompatEditText appCompatEditText2 = ((AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0).u;
        if (appCompatEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            appCompatEditText2 = null;
        }
        Editable text2 = appCompatEditText2.getText();
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        if (text2 != null && text2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("(?<![,，])(?:^|[,，])");
            sb2.append(prompt);
            sb2.append("(?:$|[,，])(?![,，])");
            try {
                MatchResult matchResultFind$default = Regex.find$default(new Regex(StringBuilderCache.release(sb2)), text2, 0, 2, null);
                if (matchResultFind$default != null) {
                    int first = matchResultFind$default.getRange().getFirst();
                    int last = matchResultFind$default.getRange().getLast();
                    if (C421410GXo.LIZIZ(text2.charAt(first))) {
                        first++;
                    }
                    if (C421410GXo.LIZIZ(text2.charAt(last))) {
                        last--;
                    }
                    intRange = new IntRange(first, last);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.keywords.RecommendKeywordExpanderKt", "findFirstPromptIndex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (intRange == null) {
            return Boolean.FALSE;
        }
        int first2 = intRange.getFirst();
        int length = prompts.LIZ.length() + first2;
        AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = (AIGCUgcFusionToolsUIScene) aLambdaS946S0100000_9.l0;
        if (prompts.LIZLLL) {
            str = "choose";
        } else {
            str = "cancel";
        }
        aIGCUgcFusionToolsUIScene.LLJLLIL(prompts, iIntValue, str);
        if (prompts.LIZLLL) {
            spannableStringBuilder.setSpan(new AIFusionKeywordSpan(prompts), first2, length, 17);
        } else {
            Object[] spans = spannableStringBuilder.getSpans(first2, length, AIFusionKeywordSpan.class);
            if (spans != null && (objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(spans)) != null) {
                C417920GKd.LJI("FusionToolsPage", "onKeywordSelected removeSpan");
                spannableStringBuilder.removeSpan(objFirstOrNull);
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        ((java.util.ArrayList) r8.a).add(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$52(kotlin.jvm.internal.ALambdaS946S0100000_9 r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS946S0100000_9.invoke$52(kotlin.jvm.internal.ALambdaS946S0100000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS946S0100000_9 aLambdaS946S0100000_9, Object obj, Object obj2) {
        String redPacketId;
        boolean z;
        int i;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        RedPacketInfo redPacketInfo = (RedPacketInfo) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (redPacketInfo != null) {
            String couponId = redPacketInfo.getCouponId();
            if ((couponId == null || couponId.length() == 0) && ((redPacketId = redPacketInfo.getRedPacketId()) == null || redPacketId.length() == 0)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                redPacketInfo = null;
            }
            ((EditRedPacketComponent) aLambdaS946S0100000_9.l0).D0().redPacketInfo = redPacketInfo;
            ((EditRedPacketViewModel) ((EditRedPacketComponent) aLambdaS946S0100000_9.l0).f13856m.getValue()).d = redPacketInfo;
            EditRedPacketComponent editRedPacketComponent = (EditRedPacketComponent) aLambdaS946S0100000_9.l0;
            EditRedPacketApi editRedPacketApi = (EditRedPacketApi) editRedPacketComponent.n.getValue(editRedPacketComponent, EditRedPacketComponent.p[2]);
            Activity activityLJ = C2274291DtI.LJ((EditRedPacketComponent) aLambdaS946S0100000_9.l0);
            if (z) {
                i = R.string.__res_0x7f1174ef;
            } else {
                i = R.string.__res_0x7f1174f3;
            }
            String string = activityLJ.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            editRedPacketApi.P81(string);
            String creationId = ((EditRedPacketComponent) aLambdaS946S0100000_9.l0).D0().getEditContextModel().getCreationId();
            if (creationId != null && creationId.length() != 0) {
                if (!C416000GCt.LIZ()) {
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                    Observable.create(new AOSubscribeS49S1200000_9(draftServiceOld, creationId, redPacketInfo, 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9((InterfaceC427000Ghz) draftServiceOld, 1053), 101), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(586), 101));
                } else {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditRedPacketComponent$updateDraftRpInfo$1(creationId, redPacketInfo, null), 2, null);
                }
            }
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("component redPacketInfo=");
            sb.append(redPacketInfo);
            C1G59.LJIILJJIL(c1776250wDM, "EditRedPacketComponent", StringBuilderCache.release(sb));
            VideoPublishEditModelExt.LJJL(((EditRedPacketComponent) aLambdaS946S0100000_9.l0).D0());
            C2268221DjV.LIZ().getPublishService().LJIILLIIL(((EditRedPacketComponent) aLambdaS946S0100000_9.l0).D0(), "edit_page_red_packet");
        }
        return Unit.INSTANCE;
    }
}
