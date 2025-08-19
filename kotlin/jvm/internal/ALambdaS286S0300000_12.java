package kotlin.jvm.internal;

import X.C07D6;
import X.C0I88;
import X.C0JX3;
import X.C0K3X;
import X.C0KT7;
import X.C0KVG;
import X.C0KWH;
import X.C0LHO;
import X.C0LHU;
import X.C0S43;
import X.C14RO;
import X.C499840JcB;
import X.C504640Jjv;
import X.C522140KSz;
import X.C530470KkU;
import X.C538220Kwz;
import X.C538320Kx9;
import X.C539050KyK;
import X.C539060KyL;
import X.C544920LIp;
import X.C947440aeZ;
import X.InterfaceC537170KvI;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.bytedance.timon.permission.storage.manager.TimonMediaInternal;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.ImageSelectionMethod;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod;
import com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod;
import com.ss.android.ugc.aweme.enterprise.certification.UploadLicenseDialog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.im.FaceFeatureData;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.FeatureStruct;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.module.session.fold.FoldSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.fold.FoldSessionListLogic$refreshRequester$1;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic$refreshRequester$1;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.OwnerLiveStateRefreshTask;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.message.aigc.UnifyAIGCEffectProcessorImpl;
import com.ss.android.ugc.aweme.openplatform.api.model.ThirdShareParams;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.video.ImVideoCompileService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xbridge.utils.features.BDXTakeVideoFeature;
import com.ss.android.ugc.aweme.xbridge.utils.features.XTakeVideoFeature;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS286S0300000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(C0JX3 c0jx3, Activity activity, AIGCStickerModel aIGCStickerModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0jx3;
        this.l0 = activity;
        this.l1 = aIGCStickerModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(Activity activity, Intent intent, C538320Kx9 c538320Kx9, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = intent;
        this.l2 = c538320Kx9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(Activity activity, VideoPublishEditModel videoPublishEditModel, C530470KkU c530470KkU, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l2 = videoPublishEditModel;
        this.l1 = c530470KkU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(TraceLog traceLog, TraceLog traceLog2, List<? extends SessionInteract> list, SessionListLogic sessionListLogic) {
        super(0);
        this.$t = sessionListLogic;
        this.l1 = traceLog;
        this.l0 = traceLog2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(IMGuessFacialFragment iMGuessFacialFragment, IMGuessFacialFragment iMGuessFacialFragment2, FaceFeaturePickMessage faceFeaturePickMessage, Map<String, ? extends List<Integer>> map) {
        super(0);
        this.$t = map;
        this.l2 = iMGuessFacialFragment;
        this.l1 = iMGuessFacialFragment2;
        this.l0 = faceFeaturePickMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(ImageSelectionMethod imageSelectionMethod, IActivityResult iActivityResult, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l2 = imageSelectionMethod;
        this.l1 = iActivityResult;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(UploadBusinessLicenseBulletMethod uploadBusinessLicenseBulletMethod, JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(0);
        this.$t = i;
        this.l2 = uploadBusinessLicenseBulletMethod;
        this.l1 = jSONObject;
        this.l0 = interfaceC537170KvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(UploadBusinessLicenseMethod uploadBusinessLicenseMethod, JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn, int i) {
        super(0);
        this.$t = i;
        this.l2 = uploadBusinessLicenseMethod;
        this.l1 = jSONObject;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(LabelTabSessionListLogic labelTabSessionListLogic, SessionInteract sessionInteract, TraceLog traceLog, int i) {
        super(0);
        this.$t = i;
        this.l2 = labelTabSessionListLogic;
        this.l0 = sessionInteract;
        this.l1 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(LabelTabSessionListLogic labelTabSessionListLogic, LabelTabSessionListLogic labelTabSessionListLogic2, List<? extends SessionInteract> list, TraceLog traceLog) {
        super(0);
        this.$t = traceLog;
        this.l2 = labelTabSessionListLogic;
        this.l0 = labelTabSessionListLogic2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(SessionListLogic sessionListLogic, SessionListLogic sessionListLogic2, List<? extends SessionInteract> list, TraceLog traceLog) {
        super(0);
        this.$t = traceLog;
        this.l2 = sessionListLogic;
        this.l0 = sessionListLogic2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(SessionInteract sessionInteract, FoldSessionListLogic$refreshRequester$1 foldSessionListLogic$refreshRequester$1, FoldSessionListLogic foldSessionListLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = sessionInteract;
        this.l1 = foldSessionListLogic$refreshRequester$1;
        this.l2 = foldSessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(SessionInteract sessionInteract, LabelTabSessionListLogic$refreshRequester$1 labelTabSessionListLogic$refreshRequester$1, LabelTabSessionListLogic labelTabSessionListLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = sessionInteract;
        this.l1 = labelTabSessionListLogic$refreshRequester$1;
        this.l2 = labelTabSessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent, C504640Jjv c504640Jjv, C0KVG c0kvg, int i) {
        super(0);
        this.$t = i;
        this.l2 = iMRecognizeSenseEditComponent;
        this.l0 = c504640Jjv;
        this.l1 = c0kvg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(BDXTakeVideoFeature bDXTakeVideoFeature, Activity activity, XChooseMediaParams xChooseMediaParams, int i) {
        super(0);
        this.$t = i;
        this.l2 = bDXTakeVideoFeature;
        this.l0 = activity;
        this.l1 = xChooseMediaParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(List list, List<? extends MusicModel> list2, IAVInfoService.IFilterMedia<Integer> iFilterMedia, IAVInfoService.IGetInfoCallback<List<MusicModel>> iGetInfoCallback) {
        super(0);
        this.$t = iGetInfoCallback;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = iFilterMedia;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function1<? super Boolean, Unit> function1, Ref.ObjectRef<Object> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<Function0<Unit>> objectRef, Ref.ObjectRef<Object> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
        this.l2 = objectRef;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ((LabelTabSessionListLogic) aLambdaS286S0300000_12.l2).onRefreshUI((List) aLambdaS286S0300000_12.l0, true, true, (TraceLog) aLambdaS286S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ((LabelTabSessionListLogic) aLambdaS286S0300000_12.l2).setState(new ALambdaS485S0200000_12((SessionInteract) aLambdaS286S0300000_12.l0, (TraceLog) aLambdaS286S0300000_12.l1, 133));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        SessionListLogic.onRefreshUI$default((SessionListLogic) aLambdaS286S0300000_12.l2, (List) aLambdaS286S0300000_12.l0, null, false, false, null, (TraceLog) aLambdaS286S0300000_12.l1, "del", 22, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        SessionListLogic.onRefreshUI$default((SessionListLogic) aLambdaS286S0300000_12.l2, (List) aLambdaS286S0300000_12.l0, null, false, false, null, (TraceLog) aLambdaS286S0300000_12.l1, "onUp", 30, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ((OwnerLiveStateRefreshTask) aLambdaS286S0300000_12.l2).d.Zk1((List) aLambdaS286S0300000_12.l0, (List) aLambdaS286S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        OpenShareResult openShareResult = (OpenShareResult) aLambdaS286S0300000_12.l1;
        openShareResult.LJFF = Boolean.FALSE;
        ((SharePipeline) aLambdaS286S0300000_12.l2).LJII((Activity) aLambdaS286S0300000_12.l0, openShareResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        OpenShareResult openShareResult = (OpenShareResult) aLambdaS286S0300000_12.l1;
        openShareResult.LJFF = Boolean.TRUE;
        ((SharePipeline) aLambdaS286S0300000_12.l2).LJII((Activity) aLambdaS286S0300000_12.l0, openShareResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        OpenShareResult openShareResult = (OpenShareResult) aLambdaS286S0300000_12.l1;
        openShareResult.LJFF = Boolean.TRUE;
        ((SharePipeline) aLambdaS286S0300000_12.l2).LJII((Activity) aLambdaS286S0300000_12.l0, openShareResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        OpenShareResult openShareResult = (OpenShareResult) aLambdaS286S0300000_12.l1;
        openShareResult.LJFF = Boolean.FALSE;
        ((SharePipeline) aLambdaS286S0300000_12.l2).LJII((Activity) aLambdaS286S0300000_12.l0, openShareResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        OpenShareResult openShareResult = (OpenShareResult) aLambdaS286S0300000_12.l1;
        openShareResult.LJFF = Boolean.TRUE;
        ((SharePipeline) aLambdaS286S0300000_12.l2).LJII((Activity) aLambdaS286S0300000_12.l0, openShareResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ((C0JX3) aLambdaS286S0300000_12.l2).editDraft((Activity) aLambdaS286S0300000_12.l0, ((AIGCStickerModel) aLambdaS286S0300000_12.l1).getDraftId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        Activity activity = (Activity) aLambdaS286S0300000_12.l0;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C0S43.LIZ((FragmentActivity) activity, (VideoPublishEditModel) aLambdaS286S0300000_12.l2, (C530470KkU) aLambdaS286S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        C538220Kwz.LIZ((Activity) aLambdaS286S0300000_12.l0, (Intent) aLambdaS286S0300000_12.l1, (C538320Kx9) aLambdaS286S0300000_12.l2, TimonMediaType.IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        C538220Kwz.LIZ((Activity) aLambdaS286S0300000_12.l0, (Intent) aLambdaS286S0300000_12.l1, (C538320Kx9) aLambdaS286S0300000_12.l2, TimonMediaType.VIDEO);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.1GHp] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ((Function1) aLambdaS286S0300000_12.l1).invoke(AFLambdaS365S0000000_12.get$arr$(6));
        ((Ref.ObjectRef) aLambdaS286S0300000_12.l2).element = C947440aeZ.LIZIZ(BalanceExecutionNormalLow.ID, new ALambdaS843S0100000_12((C499840JcB) aLambdaS286S0300000_12.l0, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        Map<String, List<FeatureStruct>> senseOptionMap;
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS286S0300000_12.l2;
        FaceFeatureData data = ((FaceFeaturePickMessage) aLambdaS286S0300000_12.l1).getData();
        if (data != null) {
            senseOptionMap = data.getSenseOptionMap();
        } else {
            senseOptionMap = null;
        }
        iMGuessFacialFragment.u2 = senseOptionMap;
        ((IMGuessFacialFragment) aLambdaS286S0300000_12.l2).p2.setValue((Map) aLambdaS286S0300000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ((Ref.BooleanRef) aLambdaS286S0300000_12.l1).element = true;
        ((Function1) aLambdaS286S0300000_12.l0).invoke(Boolean.FALSE);
        C947440aeZ.LIZ(((Ref.ObjectRef) aLambdaS286S0300000_12.l2).element);
        ((Ref.ObjectRef) aLambdaS286S0300000_12.l2).element = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        boolean z;
        Function3 function3 = (Function3) aLambdaS286S0300000_12.l2;
        C0K3X c0k3x = (C0K3X) aLambdaS286S0300000_12.l0;
        String str = c0k3x.LIZIZ;
        Long lValueOf = Long.valueOf(c0k3x.LIZJ);
        if (((MediaModel) aLambdaS286S0300000_12.l1).getDuration() < 1000) {
            z = true;
        } else {
            z = false;
        }
        function3.invoke(str, lValueOf, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ((Ref.BooleanRef) aLambdaS286S0300000_12.l1).element = true;
        ((Function0) ((Ref.ObjectRef) aLambdaS286S0300000_12.l0).element).invoke();
        C947440aeZ.LIZ(((Ref.ObjectRef) aLambdaS286S0300000_12.l2).element);
        ((Ref.ObjectRef) aLambdaS286S0300000_12.l2).element = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        Integer num;
        BDXTakeVideoFeature bDXTakeVideoFeature = (BDXTakeVideoFeature) aLambdaS286S0300000_12.l2;
        if (bDXTakeVideoFeature.LIZJ) {
            TimonMedia.withWritePermission((Activity) aLambdaS286S0300000_12.l0, "bpea-bdxbridge_upload_video_request_storage_and_camera", TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), new ALambdaS537S0200000_12(bDXTakeVideoFeature, (XChooseMediaParams) aLambdaS286S0300000_12.l1, 97));
        } else {
            String cameraType = ((XChooseMediaParams) aLambdaS286S0300000_12.l1).getCameraType();
            C0KT7 c0kt7 = ((XChooseMediaParams) aLambdaS286S0300000_12.l1).LIZIZ;
            if (c0kt7 != null) {
                num = c0kt7.LIZ;
            } else {
                num = null;
            }
            bDXTakeVideoFeature.LIZIZ(num, cameraType);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        Integer num;
        XTakeVideoFeature xTakeVideoFeature = (XTakeVideoFeature) aLambdaS286S0300000_12.l2;
        if (xTakeVideoFeature.LIZJ) {
            TimonMedia.withWritePermission((Activity) aLambdaS286S0300000_12.l0, "bpea-xbridge_upload_video_request_storage_and_camera", TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), new ALambdaS537S0200000_12(xTakeVideoFeature, (C0KWH) aLambdaS286S0300000_12.l1, 98));
        } else {
            C0KWH c0kwh = (C0KWH) aLambdaS286S0300000_12.l1;
            String str = c0kwh.LJFF;
            C522140KSz c522140KSz = c0kwh.LJIIJ;
            if (c522140KSz != null) {
                num = c522140KSz.LIZ;
            } else {
                num = null;
            }
            xTakeVideoFeature.LIZIZ(num, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ImVideoCompileService.Companion.getInstance().compileVideo((IAVProcessService.CompileParam) aLambdaS286S0300000_12.l1, (Function4) aLambdaS286S0300000_12.l2, (IAVProcessService.CompiledCallBack) aLambdaS286S0300000_12.l0).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((IAVProcessService.CompiledCallBack) aLambdaS286S0300000_12.l0, 275), 30), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((IAVProcessService.CompiledCallBack) aLambdaS286S0300000_12.l0, 276), 30));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        Integer numValueOf;
        ((SessionInteract) aLambdaS286S0300000_12.l0).LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh One Item with ");
        sb.append(((SessionInteract) aLambdaS286S0300000_12.l0).a);
        sb.append(", ");
        sb.append(((SessionInteract) aLambdaS286S0300000_12.l0).LJIIJ().getTitle());
        sb.append(", ");
        UnreadState unreadStateLIZIZ = ((SessionInteract) aLambdaS286S0300000_12.l0).LJIIJ().LIZIZ();
        if (unreadStateLIZIZ != null) {
            numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZLLL());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        NoticeSessionUtilsKt.LIZLLL("ripsSession/FoldSessionListLogic/requestRefresh", StringBuilderCache.release(sb));
        NoticeSessionUtilsKt.runOnMain((FoldSessionListLogic$refreshRequester$1) aLambdaS286S0300000_12.l1, new ALambdaS843S0100000_12((FoldSessionListLogic) aLambdaS286S0300000_12.l2, 156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        Long lValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[2];
        TraceLog traceLog = (TraceLog) aLambdaS286S0300000_12.l1;
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("readOnlyListSize", Integer.valueOf(((List) aLambdaS286S0300000_12.l0).size()));
        IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_onCreate refresh after snapshot", MapsKt__MapsKt.mapOf(pairArr));
        SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS286S0300000_12.l2;
        SessionListLogic.onRefreshUI$default(sessionListLogic, (List) aLambdaS286S0300000_12.l0, null, false, false, sessionListLogic.getIMLoadMoreStatus(), (TraceLog) aLambdaS286S0300000_12.l1, null, 78, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCPreProcessResult: body = ");
        sb.append((JSONObject) aLambdaS286S0300000_12.l1);
        sb.append(", onAIGCPreProcessResult = ");
        Function2<Integer, JSONObject, Unit> function2 = ((UnifyAIGCEffectProcessorImpl) aLambdaS286S0300000_12.l2).LIZIZ;
        if (function2 != null) {
            numValueOf = Integer.valueOf(function2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        Function2<Integer, JSONObject, Unit> function22 = ((UnifyAIGCEffectProcessorImpl) aLambdaS286S0300000_12.l2).LIZIZ;
        if (function22 != null) {
            function22.invoke((Integer) aLambdaS286S0300000_12.l0, (JSONObject) aLambdaS286S0300000_12.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ((IMRecognizeSenseEditComponent) aLambdaS286S0300000_12.l2).r = IMProxy.get().getMessageService().LJIIIZ((C504640Jjv) aLambdaS286S0300000_12.l0).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12((IMRecognizeSenseEditComponent) aLambdaS286S0300000_12.l2, (C0KVG) aLambdaS286S0300000_12.l1, 378), 109), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((IMRecognizeSenseEditComponent) aLambdaS286S0300000_12.l2, 1053), 109));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ArrayList arrayList = new ArrayList();
        for (MusicModel musicModel : (List) aLambdaS286S0300000_12.l0) {
            if (VEUtils.checkAudioFile(musicModel.getLocalPath()) >= 0 && ((IAVInfoService.IFilterMedia) aLambdaS286S0300000_12.l2).filter(Integer.valueOf(((List) aLambdaS286S0300000_12.l0).indexOf(musicModel)))) {
                arrayList.add(musicModel);
            }
        }
        IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS286S0300000_12.l1;
        if (iGetInfoCallback != null) {
            iGetInfoCallback.finish(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        Integer numValueOf;
        Map<String, SessionInteract> map = ((LabelTabSessionListLogic) aLambdaS286S0300000_12.l2).deletedData;
        SessionInteract sessionInteract = (SessionInteract) aLambdaS286S0300000_12.l0;
        map.put(sessionInteract.a, sessionInteract);
        List<SessionInteract> readSortedSessionList = ((LabelTabSessionListLogic) aLambdaS286S0300000_12.l2).getReadSortedSessionList();
        SessionInteract sessionInteract2 = (SessionInteract) aLambdaS286S0300000_12.l0;
        Iterator<SessionInteract> it = readSortedSessionList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().a, sessionInteract2.a)) {
                if (i != -1) {
                    ((LabelTabSessionListLogic) aLambdaS286S0300000_12.l2).getReadSortedSessionList().remove(i);
                    IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS286S0300000_12.l1).LIZ));
                    pairArr[1] = TuplesKt.to("id", ((SessionInteract) aLambdaS286S0300000_12.l0).a);
                    pairArr[2] = TuplesKt.to(MiPushMessage.KEY_TITLE, ((SessionInteract) aLambdaS286S0300000_12.l0).LJIIJ().getTitle());
                    UnreadState unreadStateLIZIZ = ((SessionInteract) aLambdaS286S0300000_12.l0).LJIIJ().LIZIZ();
                    if (unreadStateLIZIZ != null) {
                        numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZLLL());
                    } else {
                        numValueOf = null;
                    }
                    pairArr[3] = TuplesKt.to("unreadCount", numValueOf);
                    pairArr[4] = TuplesKt.to("readSortedSessionListSize", Integer.valueOf(((LabelTabSessionListLogic) aLambdaS286S0300000_12.l2).getReadSortedSessionList().size()));
                    IMLog2.LJIIJ(iMModuleTag, "LabelTabSessionListLogic_onDeleteSessionData", MapsKt__MapsKt.mapOf(pairArr));
                    LabelTabSessionListLogic labelTabSessionListLogic = (LabelTabSessionListLogic) aLambdaS286S0300000_12.l2;
                    labelTabSessionListLogic.setState(new ALambdaS485S0200000_12(labelTabSessionListLogic, (TraceLog) aLambdaS286S0300000_12.l1, 132));
                }
            } else {
                i++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        ((SessionInteract) aLambdaS286S0300000_12.l0).LJIIL();
        Integer numValueOf = null;
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("RefreshRequester_refresh", true);
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
        pairArr[1] = TuplesKt.to("id", ((SessionInteract) aLambdaS286S0300000_12.l0).a);
        pairArr[2] = TuplesKt.to(MiPushMessage.KEY_TITLE, ((SessionInteract) aLambdaS286S0300000_12.l0).LJIIJ().getTitle());
        UnreadState unreadStateLIZIZ = ((SessionInteract) aLambdaS286S0300000_12.l0).LJIIJ().LIZIZ();
        if (unreadStateLIZIZ != null) {
            numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZLLL());
        }
        pairArr[3] = TuplesKt.to("unreadCount", numValueOf);
        IMLog2.LJIIJ(iMModuleTag, "RefreshRequester_refresh refresh One Item", MapsKt__MapsKt.mapOf(pairArr));
        NoticeSessionUtilsKt.runOnMain((LabelTabSessionListLogic$refreshRequester$1) aLambdaS286S0300000_12.l1, new ALambdaS286S0300000_12((LabelTabSessionListLogic) aLambdaS286S0300000_12.l2, (SessionInteract) aLambdaS286S0300000_12.l0, traceLog, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        if (((ThirdShareParams) aLambdaS286S0300000_12.l2).getShareType() == 8) {
            C544920LIp.LIZ((ThirdShareParams) aLambdaS286S0300000_12.l2, "backflow");
        }
        String clientKey = ((ThirdShareParams) aLambdaS286S0300000_12.l2).getClientKey();
        String str = "";
        if (clientKey == null) {
            clientKey = "";
        }
        String sdkVersion = ((ThirdShareParams) aLambdaS286S0300000_12.l2).getSdkVersion();
        if (sdkVersion != null) {
            str = sdkVersion;
        }
        String coldStart = ((ThirdShareParams) aLambdaS286S0300000_12.l2).getColdStart();
        String str2 = ProfileManager.VERSION;
        if (coldStart == null) {
            if (!C0LHO.LIZ()) {
                coldStart = "0";
            } else {
                coldStart = ProfileManager.VERSION;
            }
        }
        if (((ThirdShareParams) aLambdaS286S0300000_12.l2).getImSelectNumber() <= 1) {
            str2 = "0";
        }
        C0LHO.LJ(clientKey, "share_to_im", ProfileManager.VERSION, str, coldStart, str2, "return", String.valueOf(ShareCallbackMob.TerminalPage.VIDEO_EDIT.ordinal()), "local_item", null);
        ThirdShareParams thirdShareParams = (ThirdShareParams) aLambdaS286S0300000_12.l2;
        ((Activity) aLambdaS286S0300000_12.l0).getClass();
        C0LHU c0lhu = new C0LHU(1);
        c0lhu.LIZIZ = thirdShareParams;
        EventBusWrapper.post(c0lhu);
        Function0 function0 = (Function0) aLambdaS286S0300000_12.l1;
        if (function0 != null) {
            function0.invoke();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        if (((ThirdShareParams) aLambdaS286S0300000_12.l2).getShareType() == 8) {
            C544920LIp.LIZ((ThirdShareParams) aLambdaS286S0300000_12.l2, "stay");
        }
        String clientKey = ((ThirdShareParams) aLambdaS286S0300000_12.l2).getClientKey();
        String str = "";
        if (clientKey == null) {
            clientKey = "";
        }
        String sdkVersion = ((ThirdShareParams) aLambdaS286S0300000_12.l2).getSdkVersion();
        if (sdkVersion != null) {
            str = sdkVersion;
        }
        String coldStart = ((ThirdShareParams) aLambdaS286S0300000_12.l2).getColdStart();
        String str2 = ProfileManager.VERSION;
        if (coldStart == null) {
            if (!C0LHO.LIZ()) {
                coldStart = "0";
            } else {
                coldStart = ProfileManager.VERSION;
            }
        }
        if (((ThirdShareParams) aLambdaS286S0300000_12.l2).getImSelectNumber() <= 1) {
            str2 = "0";
        }
        C0LHO.LJ(clientKey, "share_to_im", ProfileManager.VERSION, str, coldStart, str2, "stay", String.valueOf(ShareCallbackMob.TerminalPage.VIDEO_EDIT.ordinal()), "local_item", null);
        Intent intent = new Intent();
        intent.setAction("com.aweme.opensdk.action.stay.in.dy.im");
        intent.setPackage(((ThirdShareParams) aLambdaS286S0300000_12.l2).getPackageName());
        ((Activity) aLambdaS286S0300000_12.l0).sendBroadcast(intent);
        ThirdShareParams thirdShareParams = (ThirdShareParams) aLambdaS286S0300000_12.l2;
        ((Activity) aLambdaS286S0300000_12.l0).getClass();
        C0LHU c0lhu = new C0LHU(2);
        c0lhu.LIZIZ = thirdShareParams;
        EventBusWrapper.post(c0lhu);
        Function0 function0 = (Function0) aLambdaS286S0300000_12.l1;
        if (function0 != null) {
            function0.invoke();
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS286S0300000_12 aLambdaS286S0300000_12) {
        Object obj;
        Object objCreateFailure;
        try {
            C539050KyK c539050KyKLIZ = C539060KyL.LIZ((FragmentActivity) aLambdaS286S0300000_12.l0, "png");
            Result.m1866constructorimpl(c539050KyKLIZ);
            obj = c539050KyKLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.br.ima.pic.ImageSelectionMethod$showFeatureActionSheet$bottomMenu$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure2);
            obj = objCreateFailure2;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        Object obj2 = obj;
        if (thM1869exceptionOrNullimpl != null) {
            C539050KyK c539050KyK = new C539050KyK(JSBImageResultCode.FILE_EXCEPTION, (String) null, 6);
            c539050KyK.LIZ(thM1869exceptionOrNullimpl);
            obj2 = c539050KyK;
        }
        C539050KyK c539050KyK2 = (C539050KyK) obj2;
        File file = (File) c539050KyK2.LIZJ;
        if (c539050KyK2.LIZJ() && file != null) {
            ((ImageSelectionMethod) aLambdaS286S0300000_12.l2).h = file.getAbsolutePath();
            IActivityResult iActivityResult = (IActivityResult) aLambdaS286S0300000_12.l1;
            final ImageSelectionMethod imageSelectionMethod = (ImageSelectionMethod) aLambdaS286S0300000_12.l2;
            iActivityResult.setActivityResultListener(new ActivityResultListener() { // from class: X.0KyP
                @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                public final boolean onActivityResult(int i, int i2, Intent intent) {
                    return imageSelectionMethod.LJ(i, i2, intent);
                }
            });
            ImageSelectionMethod imageSelectionMethod2 = (ImageSelectionMethod) aLambdaS286S0300000_12.l2;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS286S0300000_12.l0;
            imageSelectionMethod2.getClass();
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.addFlags(1);
            intent.putExtra("output", C0I88.LIZ(fragmentActivity, file));
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(fragmentActivity, intent, 10004);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.br.ima.pic.ima22", "stcamac", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                imageSelectionMethod2.LIZLLL(new C539050KyK<>(JSBImageResultCode.ACTIVITY_INVALID, (String) null, 6));
            }
        } else {
            ((ImageSelectionMethod) aLambdaS286S0300000_12.l2).LIZLLL(new C539050KyK<>(c539050KyK2.LIZ, (String) null, 6));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS286S0300000_12 aLambdaS286S0300000_12) throws Resources.NotFoundException {
        Context context;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Object obj;
        UploadBusinessLicenseBulletMethod uploadBusinessLicenseBulletMethod = (UploadBusinessLicenseBulletMethod) aLambdaS286S0300000_12.l2;
        JSONObject params = (JSONObject) aLambdaS286S0300000_12.l1;
        InterfaceC537170KvI iReturn = (InterfaceC537170KvI) aLambdaS286S0300000_12.l0;
        uploadBusinessLicenseBulletMethod.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String string7 = JSONObjectProtectorUtils.getString(params, "type");
        uploadBusinessLicenseBulletMethod.c = "";
        if (TextUtils.equals("image", string7) && (context = uploadBusinessLicenseBulletMethod.getContext()) != 0) {
            String strOptString = params.optString("source");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            uploadBusinessLicenseBulletMethod.c = strOptString;
            uploadBusinessLicenseBulletMethod.e = params.optBoolean("skip_img_base64", false);
            params.optInt("maxSelectNum", 1);
            params.optBoolean("skip_img_base64", false);
            uploadBusinessLicenseBulletMethod.f = params.optBoolean("use_sensitive_server", false);
            params.optInt("image_width", -1);
            String strOptString2 = params.optString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            uploadBusinessLicenseBulletMethod.i = strOptString2;
            String strOptString3 = params.optString("tips_text", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            uploadBusinessLicenseBulletMethod.g = strOptString3;
            Resources resources = context.getResources();
            if (resources != null) {
                string = resources.getString(R.string.__res_0x7f112c0d);
            } else {
                string = null;
            }
            Intrinsics.checkNotNullExpressionValue(params.optString("tap_text", string), "optString(...)");
            String strOptString4 = params.optString("link_url", "");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            uploadBusinessLicenseBulletMethod.h = strOptString4;
            String strOptString5 = params.optString("camera_page_name", "");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            uploadBusinessLicenseBulletMethod.b = strOptString5;
            String strOptString6 = params.optString("upload_page_name", "");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            uploadBusinessLicenseBulletMethod.a = strOptString6;
            Resources resources2 = context.getResources();
            if (resources2 != null) {
                string2 = resources2.getString(R.string.__res_0x7f112bed);
            } else {
                string2 = null;
            }
            String strOptString7 = params.optString(MiPushMessage.KEY_TITLE, string2);
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            uploadBusinessLicenseBulletMethod.j = strOptString7;
            Object[] objArr = new Object[2];
            Resources resources3 = context.getResources();
            if (resources3 != null) {
                string3 = resources3.getString(R.string.__res_0x7f112b7f);
            } else {
                string3 = null;
            }
            objArr[0] = string3;
            Resources resources4 = context.getResources();
            if (resources4 != null) {
                string4 = resources4.getString(R.string.__res_0x7f112b80);
            } else {
                string4 = null;
            }
            objArr[1] = string4;
            String str = String.format("%s\n%s", Arrays.copyOf(objArr, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String strOptString8 = params.optString("camera_tips_horizontal", str);
            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
            uploadBusinessLicenseBulletMethod.k = strOptString8;
            Object[] objArr2 = new Object[2];
            Resources resources5 = context.getResources();
            if (resources5 != null) {
                string5 = resources5.getString(R.string.__res_0x7f112b7f);
            } else {
                string5 = null;
            }
            objArr2[0] = string5;
            Resources resources6 = context.getResources();
            if (resources6 != null) {
                string6 = resources6.getString(R.string.__res_0x7f112b81);
            } else {
                string6 = null;
            }
            objArr2[1] = string6;
            String str2 = String.format("%s\n%s", Arrays.copyOf(objArr2, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String strOptString9 = params.optString("camera_tips_vertical", str2);
            Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
            uploadBusinessLicenseBulletMethod.l = strOptString9;
            uploadBusinessLicenseBulletMethod.f9706m = params.optBoolean("show_national_emblem", true);
            uploadBusinessLicenseBulletMethod.o = params.optBoolean("need_show_gallery", true);
            uploadBusinessLicenseBulletMethod.p = params.optBoolean("need_show_hint", true);
            uploadBusinessLicenseBulletMethod.q = params.optInt("mask_type", 0);
            uploadBusinessLicenseBulletMethod.r = params.optString("upload_id");
            uploadBusinessLicenseBulletMethod.f9707t = params.optString("upload_image_path");
            uploadBusinessLicenseBulletMethod.u = params.optLong("max_file_size", -1L);
            uploadBusinessLicenseBulletMethod.w = params.optBoolean("image_type_change", false);
            uploadBusinessLicenseBulletMethod.x = params.optBoolean("use_compress_image", false);
            uploadBusinessLicenseBulletMethod.y = params.optInt("data_threshold", -1);
            uploadBusinessLicenseBulletMethod.z = params.optInt("is_safe_api", 0);
            if (context instanceof IActivityResult) {
                ((IActivityResult) context).setActivityResultListener(uploadBusinessLicenseBulletMethod);
                obj = context;
            } else if (context instanceof C14RO) {
                Object baseContext = ((ContextWrapper) context).getBaseContext();
                if (baseContext instanceof IActivityResult) {
                    ((IActivityResult) baseContext).setActivityResultListener(uploadBusinessLicenseBulletMethod);
                    obj = baseContext;
                }
            }
            iReturn.onSuccess(null);
            uploadBusinessLicenseBulletMethod.n = new CompositeDisposable();
            if (uploadBusinessLicenseBulletMethod.o) {
                Activity activity = (Activity) obj;
                C07D6 c07d6 = UploadLicenseDialog.Companion;
                ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(uploadBusinessLicenseBulletMethod, activity, 85);
                c07d6.getClass();
                if (activity != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new UploadLicenseDialog(activity, aLambdaS485S0200000_12));
                }
            } else {
                uploadBusinessLicenseBulletMethod.LJII((Activity) obj);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.content.Context] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS286S0300000_12 aLambdaS286S0300000_12) throws Resources.NotFoundException {
        Activity activity;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Object obj;
        Resources resources;
        Resources resources2;
        Resources resources3;
        Resources resources4;
        Resources resources5;
        Resources resources6;
        UploadBusinessLicenseMethod uploadBusinessLicenseMethod = (UploadBusinessLicenseMethod) aLambdaS286S0300000_12.l2;
        JSONObject jSONObject = (JSONObject) aLambdaS286S0300000_12.l1;
        BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS286S0300000_12.l0;
        uploadBusinessLicenseMethod.getClass();
        if (jSONObject != null) {
            String string7 = JSONObjectProtectorUtils.getString(jSONObject, "type");
            uploadBusinessLicenseMethod.c = "";
            if (TextUtils.equals("image", string7)) {
                WeakReference<Context> weakReference = uploadBusinessLicenseMethod.mContextRef;
                if (weakReference != null) {
                    activity = weakReference.get();
                } else {
                    activity = null;
                }
                String strOptString = jSONObject.optString("source");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                uploadBusinessLicenseMethod.c = strOptString;
                uploadBusinessLicenseMethod.e = jSONObject.optBoolean("skip_img_base64", false);
                jSONObject.optInt("maxSelectNum", 1);
                jSONObject.optBoolean("skip_img_base64", false);
                uploadBusinessLicenseMethod.f = jSONObject.optBoolean("use_sensitive_server", false);
                jSONObject.optInt("image_width", -1);
                String strOptString2 = jSONObject.optString("enter_from", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                uploadBusinessLicenseMethod.i = strOptString2;
                String strOptString3 = jSONObject.optString("tips_text", "");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                uploadBusinessLicenseMethod.g = strOptString3;
                if (activity != null && (resources6 = activity.getResources()) != null) {
                    string = resources6.getString(R.string.__res_0x7f112c0d);
                } else {
                    string = null;
                }
                Intrinsics.checkNotNullExpressionValue(jSONObject.optString("tap_text", string), "optString(...)");
                String strOptString4 = jSONObject.optString("link_url", "");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                uploadBusinessLicenseMethod.h = strOptString4;
                String strOptString5 = jSONObject.optString("camera_page_name", "");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                uploadBusinessLicenseMethod.b = strOptString5;
                String strOptString6 = jSONObject.optString("upload_page_name", "");
                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                uploadBusinessLicenseMethod.a = strOptString6;
                if (activity != null && (resources5 = activity.getResources()) != null) {
                    string2 = resources5.getString(R.string.__res_0x7f112bed);
                } else {
                    string2 = null;
                }
                String strOptString7 = jSONObject.optString(MiPushMessage.KEY_TITLE, string2);
                Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                uploadBusinessLicenseMethod.j = strOptString7;
                Object[] objArr = new Object[2];
                if (activity != null && (resources4 = activity.getResources()) != null) {
                    string3 = resources4.getString(R.string.__res_0x7f112b7f);
                } else {
                    string3 = null;
                }
                objArr[0] = string3;
                if (activity != null && (resources3 = activity.getResources()) != null) {
                    string4 = resources3.getString(R.string.__res_0x7f112b80);
                } else {
                    string4 = null;
                }
                objArr[1] = string4;
                String str = String.format("%s\n%s", Arrays.copyOf(objArr, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String strOptString8 = jSONObject.optString("camera_tips_horizontal", str);
                Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                uploadBusinessLicenseMethod.k = strOptString8;
                Object[] objArr2 = new Object[2];
                if (activity != null && (resources2 = activity.getResources()) != null) {
                    string5 = resources2.getString(R.string.__res_0x7f112b7f);
                } else {
                    string5 = null;
                }
                objArr2[0] = string5;
                if (activity != null && (resources = activity.getResources()) != null) {
                    string6 = resources.getString(R.string.__res_0x7f112b81);
                } else {
                    string6 = null;
                }
                objArr2[1] = string6;
                String str2 = String.format("%s\n%s", Arrays.copyOf(objArr2, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                String strOptString9 = jSONObject.optString("camera_tips_vertical", str2);
                Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                uploadBusinessLicenseMethod.l = strOptString9;
                uploadBusinessLicenseMethod.f9708m = jSONObject.optBoolean("show_national_emblem", true);
                uploadBusinessLicenseMethod.o = jSONObject.optBoolean("need_show_gallery", true);
                uploadBusinessLicenseMethod.p = jSONObject.optBoolean("need_show_hint", true);
                uploadBusinessLicenseMethod.q = jSONObject.optInt("mask_type", 0);
                uploadBusinessLicenseMethod.r = jSONObject.optString("upload_id");
                uploadBusinessLicenseMethod.f9709t = jSONObject.optString("upload_image_path");
                uploadBusinessLicenseMethod.u = jSONObject.optLong("max_file_size", -1L);
                uploadBusinessLicenseMethod.w = jSONObject.optBoolean("image_type_change", false);
                uploadBusinessLicenseMethod.x = jSONObject.optBoolean("use_compress_image", false);
                uploadBusinessLicenseMethod.y = jSONObject.optInt("data_threshold", -1);
                uploadBusinessLicenseMethod.z = jSONObject.optInt("is_safe_api", 0);
                if (activity instanceof IActivityResult) {
                    ((IActivityResult) activity).setActivityResultListener(uploadBusinessLicenseMethod);
                    obj = activity;
                } else if (activity instanceof C14RO) {
                    Object baseContext = activity.getBaseContext();
                    if (baseContext instanceof IActivityResult) {
                        ((IActivityResult) baseContext).setActivityResultListener(uploadBusinessLicenseMethod);
                        obj = baseContext;
                    }
                }
                if (iReturn != null) {
                    iReturn.onSuccess(null);
                }
                uploadBusinessLicenseMethod.n = new CompositeDisposable();
                if (uploadBusinessLicenseMethod.o) {
                    Activity activity2 = (Activity) obj;
                    C07D6 c07d6 = UploadLicenseDialog.Companion;
                    ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(uploadBusinessLicenseMethod, activity2, 86);
                    c07d6.getClass();
                    if (activity2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new UploadLicenseDialog(activity2, aLambdaS485S0200000_12));
                    }
                } else {
                    uploadBusinessLicenseMethod.LJIIL((Activity) obj);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(JSONObject jSONObject, UnifyAIGCEffectProcessorImpl unifyAIGCEffectProcessorImpl, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = unifyAIGCEffectProcessorImpl;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(OpenShareResult openShareResult, SharePipeline sharePipeline, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = openShareResult;
        this.l2 = sharePipeline;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(IAVProcessService.CompileParam compileParam, IAVProcessService.CompileParam compileParam2, Function4<? super byte[], ? super Long, ? super Integer, ? super Boolean, Unit> function4, IAVProcessService.CompiledCallBack compiledCallBack) {
        super(0);
        this.$t = compiledCallBack;
        this.l1 = compileParam;
        this.l2 = compileParam2;
        this.l0 = function4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(Function1 function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12, Ref.ObjectRef<Object> objectRef, C499840JcB c499840JcB) {
        super(0);
        this.$t = c499840JcB;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(ThirdShareParams thirdShareParams, ThirdShareParams thirdShareParams2, Activity activity, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = thirdShareParams;
        this.l0 = thirdShareParams2;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS286S0300000_12(XTakeVideoFeature xTakeVideoFeature, Activity activity, C0KWH c0kwh, int i) {
        super(0);
        this.$t = i;
        this.l2 = xTakeVideoFeature;
        this.l0 = activity;
        this.l1 = c0kwh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(Function3 function3, Function3<? super String, ? super Long, ? super Boolean, Unit> function32, C0K3X c0k3x, MediaModel mediaModel) {
        super(0);
        this.$t = mediaModel;
        this.l2 = function3;
        this.l0 = function32;
        this.l1 = c0k3x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS286S0300000_12(OwnerLiveStateRefreshTask ownerLiveStateRefreshTask, OwnerLiveStateRefreshTask ownerLiveStateRefreshTask2, List<? extends SessionInteract> list, List<? extends SessionInteract> list2) {
        super(0);
        this.$t = list2;
        this.l2 = ownerLiveStateRefreshTask;
        this.l0 = ownerLiveStateRefreshTask2;
        this.l1 = list;
    }
}
