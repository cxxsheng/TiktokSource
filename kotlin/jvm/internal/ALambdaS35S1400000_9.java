package kotlin.jvm.internal;

import X.C091V;
import X.C0G48;
import X.C0GIK;
import X.C0GSY;
import X.C0GU1;
import X.C0MDO;
import X.C1G59;
import X.C2268221DjV;
import X.C416920GGh;
import X.C417570GIu;
import X.C418540GMn;
import X.C424410Gdo;
import X.C424420Gdp;
import X.C429430Glu;
import X.C429440Glv;
import X.InterfaceC418710GNe;
import X.InterfaceC679930Qey;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitTaskStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.property.AICreationMultipleStyles;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$2$1$1;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl$startAIGCAlbumWithCreation$2$3;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes2.dex */
public class ALambdaS35S1400000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS35S1400000_9 aLambdaS35S1400000_9) {
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS35S1400000_9((AICreationLoraUploadResultActivity) aLambdaS35S1400000_9.l4, (IAIGCLoraService.ICreateModelCallback) aLambdaS35S1400000_9.l3, (AiProfileTaskResponse) aLambdaS35S1400000_9.l2, (AiPortraitModelListResponse) aLambdaS35S1400000_9.l1, aLambdaS35S1400000_9.s0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S1400000_9 aLambdaS35S1400000_9) {
        IRecordInspireDetailService iRecordInspireDetailServiceLJJJJLI = C2268221DjV.LIZ().LJJJJLI();
        String str = aLambdaS35S1400000_9.s0;
        ICategory iCategory = (ICategory) aLambdaS35S1400000_9.l1;
        String logid = ((TmpMaterialDetail) aLambdaS35S1400000_9.l2).getLogid();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS35S1400000_9.l3;
        ((RecordInspireBottomPresenterLogic) aLambdaS35S1400000_9.l4).getClass();
        iRecordInspireDetailServiceLJJJJLI.LJJJJI(str, iCategory, logid, fragmentActivity, RecordInspireBottomPresenterLogic.LJFF("card_detail_page"), "main", ((RecordInspireBottomPresenterLogic) aLambdaS35S1400000_9.l4).LJIILJJIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS35S1400000_9 aLambdaS35S1400000_9) {
        C0GU1 c0gu1 = (C0GU1) aLambdaS35S1400000_9.l2;
        String str = aLambdaS35S1400000_9.s0;
        Function1 function1 = (Function1) aLambdaS35S1400000_9.l4;
        Function0 function0 = (Function0) aLambdaS35S1400000_9.l3;
        LivePhotoModel livePhotoModel = (LivePhotoModel) aLambdaS35S1400000_9.l1;
        C429440Glv.LIZLLL("start download");
        c0gu1.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(str), true, null, new C429430Glu(function0, livePhotoModel, function1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS35S1400000_9 aLambdaS35S1400000_9) {
        if (FileUtils.LIZJ(aLambdaS35S1400000_9.s0)) {
            EditAwemePublishFragment editAwemePublishFragment = (EditAwemePublishFragment) aLambdaS35S1400000_9.l4;
            BuildersKt__Builders_commonKt.launch$default(editAwemePublishFragment, C0MDO.LIZ, null, new EditAwemePublishFragment$initDownloadVideoManager$2$1$1(editAwemePublishFragment, aLambdaS35S1400000_9.s0, (Ref.ObjectRef) aLambdaS35S1400000_9.l3, (Ref.ObjectRef) aLambdaS35S1400000_9.l1, (Ref.ObjectRef) aLambdaS35S1400000_9.l2, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS35S1400000_9 aLambdaS35S1400000_9) {
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS35S1400000_9.l4).O0((UnifyAIGCLoadingSceneType) aLambdaS35S1400000_9.l3, true);
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS35S1400000_9.l4).s0(false);
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS35S1400000_9.l4).show();
        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) aLambdaS35S1400000_9.l4;
        InterfaceC418710GNe interfaceC418710GNe = unifyAIGCEditLoadingUIComponent.v;
        if (interfaceC418710GNe != null) {
            interfaceC418710GNe.LJI((UnifyAIGCEditLoadingRetryState) aLambdaS35S1400000_9.l1, new ALambdaS91S1200000_9(unifyAIGCEditLoadingUIComponent, (C416920GGh) aLambdaS35S1400000_9.l2, aLambdaS35S1400000_9.s0, 45));
        }
        InfiniEditEffectData infiniEditEffectDataA0 = ((UnifyAIGCEditLoadingUIComponent) aLambdaS35S1400000_9.l4).A0();
        if (infiniEditEffectDataA0 != null) {
            C418540GMn.LJJJJZI(infiniEditEffectDataA0, AFLambdaS362S0000000_9.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        }
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS35S1400000_9.l4).x0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S1400000_9 aLambdaS35S1400000_9) {
        String modelIdImpl;
        AiPortraitModelStruct aiPortraitModelStruct;
        String shootWay;
        String str;
        String str2;
        String str3;
        EditReportModel editReportModel;
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        Object next;
        String modelIdImpl2;
        AiPortraitTaskStruct taskImpl;
        AiPortraitTaskStruct taskImpl2;
        InterfaceC679930Qey interfaceC679930Qey = ((AICreationLoraUploadResultActivity) aLambdaS35S1400000_9.l4).u;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        IAIGCLoraService.ICreateModelCallback iCreateModelCallback = (IAIGCLoraService.ICreateModelCallback) aLambdaS35S1400000_9.l3;
        AiProfileTaskResponse aiProfileTaskResponse = (AiProfileTaskResponse) aLambdaS35S1400000_9.l2;
        String modeIdImpl = null;
        if (aiProfileTaskResponse != null && (taskImpl2 = aiProfileTaskResponse.getTaskImpl()) != null) {
            modelIdImpl = taskImpl2.getModelIdImpl();
        } else {
            modelIdImpl = null;
        }
        iCreateModelCallback.onSuccess(modelIdImpl, (AiPortraitModelListResponse) aLambdaS35S1400000_9.l1);
        C091V.LIZJ(aLambdaS35S1400000_9.s0);
        C1G59.LJIILJJIL(C0GIK.LIZIZ, "AICreationLoraUploadResultActivity", "[PortraitRefreshEvent], add portrait model callbackKey");
        EventBus.getDefault().post(new C417570GIu((AiPortraitModelListResponse) aLambdaS35S1400000_9.l1, "add", false));
        AICreationLoraPreUpload.LIZ.getClass();
        AICreationLoraPreUpload.LIZ();
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) aLambdaS35S1400000_9.l1;
        if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
            AiProfileTaskResponse aiProfileTaskResponse2 = (AiProfileTaskResponse) aLambdaS35S1400000_9.l2;
            Iterator<T> it = modelListImpl.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String modeIdImpl2 = ((AiPortraitModelStruct) next).getModeIdImpl();
                    if (aiProfileTaskResponse2 != null && (taskImpl = aiProfileTaskResponse2.getTaskImpl()) != null) {
                        modelIdImpl2 = taskImpl.getModelIdImpl();
                    } else {
                        modelIdImpl2 = null;
                    }
                    if (Intrinsics.areEqual(modeIdImpl2, modelIdImpl2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            aiPortraitModelStruct = (AiPortraitModelStruct) next;
        } else {
            aiPortraitModelStruct = null;
        }
        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
        ShortVideoContext shortVideoContext = ((AICreationLoraUploadResultActivity) aLambdaS35S1400000_9.l4).i;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity = (AICreationLoraUploadResultActivity) aLambdaS35S1400000_9.l4;
        String str4 = aICreationLoraUploadResultActivity.j;
        String str5 = aICreationLoraUploadResultActivity.l;
        C0GSY c0gsy = aICreationLoraUploadResultActivity.g;
        if (c0gsy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c0gsy = null;
        }
        List<Pair<String, AICreationLoraImageCheckResult>> listLLLLIL = c0gsy.LLLLIL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLLLIL, 10));
        Iterator it2 = ((ArrayList) listLLLLIL).iterator();
        while (it2.hasNext()) {
            arrayList.add(((Pair) it2.next()).getSecond());
        }
        int size = arrayList.size();
        AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity2 = (AICreationLoraUploadResultActivity) aLambdaS35S1400000_9.l4;
        AICreationLoraMobParams aICreationLoraMobParams = aICreationLoraUploadResultActivity2.o;
        if (aICreationLoraMobParams != null) {
            str = aICreationLoraMobParams.c;
            str2 = aICreationLoraMobParams.d;
            str3 = aICreationLoraMobParams.e;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        String enterFrom = aICreationLoraUploadResultActivity2.getEnterFrom();
        if (aiPortraitModelStruct != null) {
            modeIdImpl = aiPortraitModelStruct.getModeIdImpl();
        }
        iAIGCMobServiceLJJLIIIJJIZ.LIZLLL(shootWay, enterFrom, str4, str5, Boolean.TRUE, Integer.valueOf(size), str, str2, str3, null, null, modeIdImpl, null, null);
        ((AICreationLoraUploadResultActivity) aLambdaS35S1400000_9.l4).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS35S1400000_9 aLambdaS35S1400000_9) throws NumberFormatException {
        String string;
        String shootWay;
        String reactId;
        Activity activity;
        String activityVideoType;
        String enterFrom;
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null && (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) != null) {
            iAVMobServiceProvideMobService.mobShoot((Creation) aLambdaS35S1400000_9.l2);
        }
        BizData bizData = ((Creation) aLambdaS35S1400000_9.l2).getBizData();
        if (bizData == null || (string = bizData.getCreationId()) == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        BizData bizData2 = ((Creation) aLambdaS35S1400000_9.l2).getBizData();
        String str = "composer";
        if (bizData2 == null || (shootWay = bizData2.getShootWay()) == null) {
            shootWay = "composer";
        }
        BizData bizData3 = ((Creation) aLambdaS35S1400000_9.l2).getBizData();
        if (bizData3 != null && (enterFrom = bizData3.getEnterFrom()) != null) {
            str = enterFrom;
        }
        C424420Gdp.LIZ = new C424410Gdo(shootWay, string, str);
        try {
            BizData bizData4 = ((Creation) aLambdaS35S1400000_9.l2).getBizData();
            if (bizData4 != null && (activity = bizData4.getActivity()) != null && (activityVideoType = activity.getActivityVideoType()) != null) {
                Integer.parseInt(activityVideoType);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.ComposerServiceImpl$startAIGCAlbumWithCreation$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            MapModeKtxKt.runOnUiThread((ComposerServiceImpl) aLambdaS35S1400000_9.l4, 0L, new ALambdaS534S0200000_9((Creation) aLambdaS35S1400000_9.l2, (Context) aLambdaS35S1400000_9.l3, 34));
            BizData bizData5 = ((Creation) aLambdaS35S1400000_9.l2).getBizData();
            if (bizData5 != null && (reactId = bizData5.getReactId()) != null) {
                ((ComposerServiceImpl) aLambdaS35S1400000_9.l4).getClass();
                ComposerServiceImpl.LJIILL(reactId, false);
            }
        } else {
            AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
            String str2 = aLambdaS35S1400000_9.s0;
            aICreationEffectDownloader.getClass();
            AICreationEffectDownloader.LJIIJ(str2);
            if (AICreationMultipleStyles.LIZ()) {
                C0G48.LIZ(null);
                C0G48.LIZIZ(null);
            }
            BizData bizData6 = ((Creation) aLambdaS35S1400000_9.l2).getBizData();
            if (bizData6 != null) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ComposerServiceImpl$startAIGCAlbumWithCreation$2$3((ComposerServiceImpl) aLambdaS35S1400000_9.l4, (Context) aLambdaS35S1400000_9.l3, (Creation) aLambdaS35S1400000_9.l2, aLambdaS35S1400000_9.s0, aLambdaS35S1400000_9.l1, bizData6, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S1400000_9(String str, String str2, EditAwemePublishFragment editAwemePublishFragment, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3) {
        super(0);
        this.$t = objectRef3;
        this.s0 = str;
        this.l4 = str2;
        this.l3 = editAwemePublishFragment;
        this.l1 = objectRef;
        this.l2 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1400000_9(AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity, IAIGCLoraService.ICreateModelCallback iCreateModelCallback, AiProfileTaskResponse aiProfileTaskResponse, AiPortraitModelListResponse aiPortraitModelListResponse, String str, int i) {
        super(0);
        this.$t = i;
        this.l4 = aICreationLoraUploadResultActivity;
        this.l3 = iCreateModelCallback;
        this.l2 = aiProfileTaskResponse;
        this.l1 = aiPortraitModelListResponse;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1400000_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, C416920GGh c416920GGh, String str, int i) {
        super(0);
        this.$t = i;
        this.l4 = unifyAIGCEditLoadingUIComponent;
        this.l3 = unifyAIGCLoadingSceneType;
        this.l1 = unifyAIGCEditLoadingRetryState;
        this.l2 = c416920GGh;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S1400000_9(C0GU1 c0gu1, C0GU1 c0gu12, String str, Function1<? super Effect, Unit> function1, Function0<Unit> function0, LivePhotoModel livePhotoModel) {
        super(0);
        this.$t = livePhotoModel;
        this.l2 = c0gu1;
        this.s0 = c0gu12;
        this.l4 = str;
        this.l3 = function1;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1400000_9(String str, ICategory iCategory, TmpMaterialDetail tmpMaterialDetail, FragmentActivity fragmentActivity, RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = iCategory;
        this.l2 = tmpMaterialDetail;
        this.l3 = fragmentActivity;
        this.l4 = recordInspireBottomPresenterLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1400000_9(Creation creation, ComposerServiceImpl composerServiceImpl, String str, Context context, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l2 = creation;
        this.l4 = composerServiceImpl;
        this.s0 = str;
        this.l3 = context;
        this.l1 = obj;
    }
}
