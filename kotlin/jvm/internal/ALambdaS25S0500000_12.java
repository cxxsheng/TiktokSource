package kotlin.jvm.internal;

import X.C018W;
import X.C0KN6;
import X.C0KNK;
import X.C0KNM;
import X.C0L45;
import X.C0L8H;
import X.C0LEF;
import X.C0LFF;
import X.C0LLN;
import X.C520490KMq;
import X.C535900KtF;
import X.C540660L2f;
import X.C742900SyL;
import X.InterfaceC520450KMm;
import Y.AContinuationS15S0500000_12;
import Y.AContinuationS663S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.OpenGroupStickerPublishRoute;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareException;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiPublishCommentPostMethod;
import com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditConfig;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.ConversationStickerConfig;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.services.social.StickerTextConfig;
import com.ss.android.ugc.aweme.services.social.VideoEditGenerateInfo;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Background;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.services.video.ImVideoCompileService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerEditingLayout;
import com.ss.android.ugc.aweme.tools.external.forward.FowardUtilKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.ImGroupStickerStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import io.reactivex.ObservableEmitter;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes5.dex */
public class ALambdaS25S0500000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0500000_12(C0L8H c0l8h, ShareVideoToStoryModel shareVideoToStoryModel, BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, CanvasNewStyleConfig canvasNewStyleConfig, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l4 = c0l8h;
        this.l3 = shareVideoToStoryModel;
        this.l0 = blackAreaDetectResultWrapper;
        this.l1 = canvasNewStyleConfig;
        this.l2 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0500000_12(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, Bundle bundle, HashMap<String, String> map, Object obj, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = fragmentActivity;
        this.l4 = fragmentActivity2;
        this.l1 = bundle;
        this.l3 = map;
        this.l2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0500000_12(CameraComposer cameraComposer, EditComposerCompat editComposerCompat, OpenGroupStickerPublishRoute openGroupStickerPublishRoute, Callback callback, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l1 = cameraComposer;
        this.l3 = editComposerCompat;
        this.l4 = openGroupStickerPublishRoute;
        this.l0 = callback;
        this.l2 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0500000_12(WeakReference weakReference, WeakReference<FragmentActivity> weakReference2, ObservableEmitter<List<StickerItemModel>> observableEmitter, VideoEditGenerateInfo videoEditGenerateInfo, List<GenerateStickerConfig> list, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.l0 = weakReference;
        this.l1 = weakReference2;
        this.l2 = observableEmitter;
        this.l4 = videoEditGenerateInfo;
        this.l3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0500000_12(ArrayList arrayList, ArrayList<C0KNM> arrayList2, Activity activity, VideoPublishEditModel videoPublishEditModel, PoiImageEditConfig poiImageEditConfig, Intent intent) {
        super(1);
        this.$t = intent;
        this.l4 = arrayList;
        this.l0 = arrayList2;
        this.l2 = activity;
        this.l1 = videoPublishEditModel;
        this.l3 = poiImageEditConfig;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        XPoiPublishCommentPostMethod xPoiPublishCommentPostMethod = (XPoiPublishCommentPostMethod) aLambdaS25S0500000_12.l4;
        Context context = (Context) aLambdaS25S0500000_12.l1;
        AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS25S0500000_12.l3;
        InterfaceC520450KMm interfaceC520450KMm = (InterfaceC520450KMm) aLambdaS25S0500000_12.l2;
        CompletionBlock<C0KN6> completionBlock = (CompletionBlock) aLambdaS25S0500000_12.l0;
        List<String> list = XPoiPublishCommentPostMethod.d;
        xPoiPublishCommentPostMethod.LIZJ(context, aVPublishInfo, interfaceC520450KMm, completionBlock, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        IExternalService call = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(call, "$this$call");
        call.publishService().startECPublishDirectly((FragmentActivity) aLambdaS25S0500000_12.l0, (Bundle) aLambdaS25S0500000_12.l4, (HashMap) aLambdaS25S0500000_12.l1, aLambdaS25S0500000_12.l3, (Function2) aLambdaS25S0500000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setPublish((PublishComposer) aLambdaS25S0500000_12.l4);
        creation.setBizData((BizData) aLambdaS25S0500000_12.l0);
        creation.setDataConfig((DataConfig) aLambdaS25S0500000_12.l2);
        creation.setInfiniEditor((EditorComposer) aLambdaS25S0500000_12.l3);
        creation.setCallback((Callback) aLambdaS25S0500000_12.l1);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(733)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS25S0500000_12((C0L8H) aLambdaS25S0500000_12.l4, (ShareVideoToStoryModel) aLambdaS25S0500000_12.l3, (BlackAreaDetectResultWrapper) aLambdaS25S0500000_12.l0, (CanvasNewStyleConfig) aLambdaS25S0500000_12.l1, (Integer) aLambdaS25S0500000_12.l2, 14));
        infiniEditor.music(new ALambdaS896S0100000_12((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3, 1007));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        String challengeName;
        XPoiPublishCommentPostMethod xPoiPublishCommentPostMethod = (XPoiPublishCommentPostMethod) aLambdaS25S0500000_12.l4;
        Context context = (Context) aLambdaS25S0500000_12.l1;
        AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS25S0500000_12.l3;
        InterfaceC520450KMm interfaceC520450KMm = (InterfaceC520450KMm) aLambdaS25S0500000_12.l2;
        CompletionBlock<C0KN6> completionBlock = (CompletionBlock) aLambdaS25S0500000_12.l0;
        Challenge challenge = ((ChallengeDetail) obj).getChallenge();
        if (challenge != null) {
            challengeName = challenge.getChallengeName();
        } else {
            challengeName = null;
        }
        xPoiPublishCommentPostMethod.LIZJ(context, aVPublishInfo, interfaceC520450KMm, completionBlock, challengeName);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        VEUtils.VEVideoFileInfo it = (VEUtils.VEVideoFileInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((IAVProcessService.CompileResult) aLambdaS25S0500000_12.l3).setVideoWidth(((IAVProcessService.CompileParam) aLambdaS25S0500000_12.l1).getVideoWidth());
        ((IAVProcessService.CompileResult) aLambdaS25S0500000_12.l3).setVideoHeight(((IAVProcessService.CompileParam) aLambdaS25S0500000_12.l1).getVideoHeight());
        return ((ImVideoCompileService) aLambdaS25S0500000_12.l4).compileImVideo((IAVProcessService.CompileResult) aLambdaS25S0500000_12.l3, (IAVProcessService.CompileParam) aLambdaS25S0500000_12.l1, it, (Function4) aLambdaS25S0500000_12.l2, (IAVProcessService.CompiledCallBack) aLambdaS25S0500000_12.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        long conversationShortId;
        ConversationCoreInfo coreInfo;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        String name = null;
        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        CameraComposer cameraComposer = (CameraComposer) aLambdaS25S0500000_12.l1;
        EditComposerCompat editComposerCompat = (EditComposerCompat) aLambdaS25S0500000_12.l3;
        OpenGroupStickerPublishRoute openGroupStickerPublishRoute = (OpenGroupStickerPublishRoute) aLambdaS25S0500000_12.l4;
        String str = openGroupStickerPublishRoute.enterFrom;
        String str2 = "chat";
        if (str == null) {
            str = "chat";
        }
        String str3 = openGroupStickerPublishRoute.enterMethod;
        if (str3 != null) {
            str2 = str3;
        }
        ConversationStickerConfig conversationStickerConfig = new ConversationStickerConfig();
        Conversation conversation = (Conversation) aLambdaS25S0500000_12.l2;
        ImGroupStickerStruct imGroupStickerStruct = new ImGroupStickerStruct();
        if (conversation != null) {
            conversationShortId = conversation.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        imGroupStickerStruct.conversationShortId = conversationShortId;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            name = coreInfo.getName();
        }
        imGroupStickerStruct.name = name;
        conversationStickerConfig.setConversationStickerModel(imGroupStickerStruct);
        iComposerServiceComposerService.startCamera(topActivity, cameraComposer, editComposerCompat, null, openGroupStickerPublishRoute.generateBizData$im_douyin_only_impl_release("group_sticker_shoot", str, str2, conversationStickerConfig), null, null, null, (Callback) aLambdaS25S0500000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS896S0100000_12((C0L8H) aLambdaS25S0500000_12.l4, 1000));
        instance.canvas(new ALambdaS90S0400000_12((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3, (BlackAreaDetectResultWrapper) aLambdaS25S0500000_12.l0, (CanvasNewStyleConfig) aLambdaS25S0500000_12.l1, (C0L8H) aLambdaS25S0500000_12.l4, 25));
        instance.interactInfo(new ALambdaS235S0300000_12((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3, (C0L8H) aLambdaS25S0500000_12.l4, (Integer) aLambdaS25S0500000_12.l2, 87));
        instance.stickers(new ALambdaS485S0200000_12((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3, (C0L8H) aLambdaS25S0500000_12.l4, 348));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        Task taskContinueWith;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Task taskWhenAllResult = Task.whenAllResult(ILocalLifeService.DefaultImpls.getCompressAndGetBase64Tasks$default(execute.localLifeService(), (ArrayList) aLambdaS25S0500000_12.l2, 0, 0, 6, null));
        if (taskWhenAllResult != null && (taskContinueWith = taskWhenAllResult.continueWith(new AContinuationS15S0500000_12((ArrayList) aLambdaS25S0500000_12.l1, (ArrayList) aLambdaS25S0500000_12.l2, (XPoiGetPresetDataMethod) aLambdaS25S0500000_12.l4, (List) aLambdaS25S0500000_12.l3, (List) aLambdaS25S0500000_12.l0, 1))) != null) {
            taskContinueWith.waitForCompletion();
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String[]] */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        Integer numValueOf;
        String strLJI;
        Background background = (Background) obj;
        Intrinsics.checkNotNullParameter(background, "$this$background");
        background.setBaseColor((Integer) aLambdaS25S0500000_12.l0);
        background.setComplementaryColor((Integer) aLambdaS25S0500000_12.l1);
        if (((MusicModel) aLambdaS25S0500000_12.l3).isPgc()) {
            try {
                background.setBaseColor(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((C0LEF) aLambdaS25S0500000_12.l2).LJI(((MusicModel) aLambdaS25S0500000_12.l3).getLunaColor()))));
                background.setComplementaryColor(background.getBaseColor());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.mu.MusicShareVideoComposerKt$getMusicShareStoryVideoComposer$1$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(e, "startShareMusic parse luna background color failed");
            }
        } else {
            Integer num = (Integer) aLambdaS25S0500000_12.l0;
            if (num != null) {
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS25S0500000_12.l4;
                C0LEF c0lef = (C0LEF) aLambdaS25S0500000_12.l2;
                num.intValue();
                objectRef.element = c0lef.LJFF(num.intValue());
            }
            try {
                String[] strArr = (String[]) ((Ref.ObjectRef) aLambdaS25S0500000_12.l4).element;
                if (strArr == null || (strLJI = (String) ArraysKt___ArraysKt.getOrNull(strArr, 0)) == null) {
                    strLJI = ((C0LEF) aLambdaS25S0500000_12.l2).LJI(((MusicModel) aLambdaS25S0500000_12.l3).getLunaColor());
                }
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJI));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.mu.MusicShareVideoComposerKt$getMusicShareStoryVideoComposer$1$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(e2, "startShareMusic parse ugc opt background color failed");
                numValueOf = (Integer) aLambdaS25S0500000_12.l0;
            }
            background.setBaseColor(numValueOf);
            background.setComplementaryColor(background.getBaseColor());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) throws JSONException, ShareException {
        String str;
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            MetricManager metricManagerLJFF = ((C0LFF) aLambdaS25S0500000_12.l3).LJFF();
            boolean z = ((Ref.BooleanRef) aLambdaS25S0500000_12.l2).element;
            String str2 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            metricManagerLJFF.LIZ("convert_file_to_real_path", str);
            MetricManager metricManagerLJFF2 = ((C0LFF) aLambdaS25S0500000_12.l3).LJFF();
            if (((Ref.IntRef) aLambdaS25S0500000_12.l1).element <= 0) {
                str2 = "0";
            }
            metricManagerLJFF2.LIZ("copy_media_file", str2);
            ((C0LFF) aLambdaS25S0500000_12.l3).LJFF().LIZ("copy_media_file_count", String.valueOf(((Ref.IntRef) aLambdaS25S0500000_12.l1).element));
            ((C0LFF) aLambdaS25S0500000_12.l3).LJFF().LIZIZ(Long.valueOf(((Ref.LongRef) aLambdaS25S0500000_12.l0).element));
            return (ShareDataWrapService) aLambdaS25S0500000_12.l4;
        }
        C535900KtF.LJ("SHARE_ShareImageHandler", "image size not match rule");
        C0LFF c0lff = (C0LFF) aLambdaS25S0500000_12.l3;
        c0lff.LJJIL = 20008;
        c0lff.LJJIZ = c0lff.LIZ.getString(R.string.__res_0x7f116557);
        throw new ShareException(13, (C0LFF) aLambdaS25S0500000_12.l3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) throws JSONException, ShareException {
        String str;
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            MetricManager metricManagerLJFF = ((C0LFF) aLambdaS25S0500000_12.l3).LJFF();
            boolean z = ((Ref.BooleanRef) aLambdaS25S0500000_12.l2).element;
            String str2 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            metricManagerLJFF.LIZ("convert_file_to_real_path", str);
            MetricManager metricManagerLJFF2 = ((C0LFF) aLambdaS25S0500000_12.l3).LJFF();
            if (((Ref.IntRef) aLambdaS25S0500000_12.l1).element <= 0) {
                str2 = "0";
            }
            metricManagerLJFF2.LIZ("copy_media_file", str2);
            ((C0LFF) aLambdaS25S0500000_12.l3).LJFF().LIZ("copy_media_file_count", String.valueOf(((Ref.IntRef) aLambdaS25S0500000_12.l1).element));
            ((C0LFF) aLambdaS25S0500000_12.l3).LJFF().LIZIZ(Long.valueOf(((Ref.LongRef) aLambdaS25S0500000_12.l0).element));
            return (ShareDataWrapService) aLambdaS25S0500000_12.l4;
        }
        C535900KtF.LJ("ShareMixHandler", "media type not match rule");
        C0LFF c0lff = (C0LFF) aLambdaS25S0500000_12.l3;
        c0lff.LJJIL = 20002;
        c0lff.LJJIZ = c0lff.LIZ.getString(R.string.__res_0x7f116550);
        throw new ShareException(13, (C0LFF) aLambdaS25S0500000_12.l3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) throws JSONException, ShareException {
        String str;
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            MetricManager metricManagerLJFF = ((C0LFF) aLambdaS25S0500000_12.l3).LJFF();
            boolean z = ((Ref.BooleanRef) aLambdaS25S0500000_12.l2).element;
            String str2 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            metricManagerLJFF.LIZ("convert_file_to_real_path", str);
            MetricManager metricManagerLJFF2 = ((C0LFF) aLambdaS25S0500000_12.l3).LJFF();
            if (((Ref.IntRef) aLambdaS25S0500000_12.l1).element <= 0) {
                str2 = "0";
            }
            metricManagerLJFF2.LIZ("copy_media_file", str2);
            ((C0LFF) aLambdaS25S0500000_12.l3).LJFF().LIZ("copy_media_file_count", String.valueOf(((Ref.IntRef) aLambdaS25S0500000_12.l1).element));
            ((C0LFF) aLambdaS25S0500000_12.l3).LJFF().LIZIZ(Long.valueOf(((Ref.LongRef) aLambdaS25S0500000_12.l0).element));
            return (ShareDataWrapService) aLambdaS25S0500000_12.l4;
        }
        C535900KtF.LJ("SHARE_ShareVideoHandler", "share video not match rule");
        C0LFF c0lff = (C0LFF) aLambdaS25S0500000_12.l3;
        c0lff.LJJIL = 20007;
        c0lff.LJJIZ = "视频格式不符合要求，分享失败";
        throw new ShareException(13, (C0LFF) aLambdaS25S0500000_12.l3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        Task taskContinueWith;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        PoiContentSetting.LIZ.getClass();
        if (!PoiContentSetting.LIZLLL()) {
            ILocalLifeService iLocalLifeServiceLocalLifeService = execute.localLifeService();
            ArrayList arrayList = (ArrayList) aLambdaS25S0500000_12.l4;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = ((C0KNM) it.next()).LIZ;
                if (str == null) {
                    str = "";
                }
                arrayList2.add(str);
            }
            Task taskWhenAllResult = Task.whenAllResult(ILocalLifeService.DefaultImpls.getCompressAndGetBase64Tasks$default(iLocalLifeServiceLocalLifeService, new ArrayList(arrayList2), 0, 0, 6, null));
            if (taskWhenAllResult != null && (taskContinueWith = taskWhenAllResult.continueWith(new AContinuationS663S0100000_12((ArrayList) aLambdaS25S0500000_12.l4, 23))) != null) {
                taskContinueWith.waitForCompletion();
            }
        }
        PoiCommentDraftManager.LJFF((Activity) aLambdaS25S0500000_12.l0, (VideoPublishEditModel) aLambdaS25S0500000_12.l2, ((PoiImageEditConfig) aLambdaS25S0500000_12.l1).getDraftList(), new ALambdaS90S0400000_12((Intent) aLambdaS25S0500000_12.l3, (Intent) aLambdaS25S0500000_12.l4, (ArrayList<C0KNM>) aLambdaS25S0500000_12.l2, (VideoPublishEditModel) aLambdaS25S0500000_12.l0, (Activity) 18));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        String text;
        Effect effect = (Effect) obj;
        Context context = (Context) ((WeakReference) aLambdaS25S0500000_12.l0).get();
        if (context != null) {
            ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS25S0500000_12.l1;
            VideoEditGenerateInfo info = (VideoEditGenerateInfo) aLambdaS25S0500000_12.l2;
            List<GenerateStickerConfig> list = (List) aLambdaS25S0500000_12.l4;
            Intrinsics.checkNotNull(list);
            Intrinsics.checkNotNull(effect);
            Pair screenSize = (Pair) aLambdaS25S0500000_12.l3;
            ArrayList arrayList = new ArrayList();
            int i = 2;
            for (GenerateStickerConfig stickData : list) {
                i++;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(stickData, "stickData");
                Intrinsics.checkNotNullParameter(screenSize, "screenSize");
                StickerTextConfig stickerText = stickData.getStickerText();
                if (stickerText == null || (text = stickerText.getText()) == null) {
                    text = "";
                }
                float offsetX = stickData.getPosition().getOffsetX();
                float offsetY = stickData.getPosition().getOffsetY();
                C742900SyL c742900SyL = new C742900SyL(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c742900SyL, new FrameLayout.LayoutParams(-1, -1));
                c742900SyL.LJJIIZ(new HashTagStickerEditingLayout(context), new HashtagStruct("", text));
                Triple tripleLJII = C0LLN.LJII(context, c742900SyL, offsetX, offsetY, screenSize);
                Bitmap bitmap = (Bitmap) tripleLJII.getFirst();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(StringsKt__StringsJVMKt.replace$default(effect.getUnzipPath(), "interact_sticker.png", "", false, 4, (Object) null));
                String str = File.separator;
                sb.append(str);
                sb.append(System.currentTimeMillis());
                sb.append(text);
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(DigestUtils.md5Hex(UUID.randomUUID().toString()));
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append("interact_sticker_");
                sb3.append(i);
                sb3.append(".png");
                String strRelease3 = StringBuilderCache.release(sb3);
                info.setMainBusinessData(C0LLN.LIZ(i, text, offsetX, offsetY, ((Number) tripleLJII.getSecond()).floatValue(), ((Number) tripleLJII.getThird()).floatValue()));
                info.setHashTagTextList(CollectionsKt__CollectionsJVMKt.listOf(text));
                C0LLN.LIZIZ(strRelease3);
                C540660L2f.LJII(80, Bitmap.CompressFormat.PNG, bitmap, new File(strRelease3));
                C540660L2f.LJI(bitmap);
                StickerItemModel stickerItemModel = new StickerItemModel("1230236", strRelease3, "", i, false, 0, 10000, 9);
                stickerItemModel.w = 1.0f;
                stickerItemModel.h = 1.0f;
                stickerItemModel.isImageStickerLayer = true;
                arrayList.add(stickerItemModel);
            }
            observableEmitter.onNext(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS25S0500000_12 aLambdaS25S0500000_12, Object obj) {
        float duration;
        Pair<Float, Float> pair;
        float fFloatValue;
        float fFloatValue2;
        Float maxScale;
        Float minScale;
        Float fLJ;
        Float fValueOf;
        float fFloatValue3;
        float fFloatValue4;
        Float maxScale2;
        Float minScale2;
        Float duration2;
        Canvas canvas = (Canvas) obj;
        Intrinsics.checkNotNullParameter(canvas, "$this$canvas");
        int width = (int) ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getWidth();
        int height = (int) ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getHeight();
        canvas.setSize(C0L45.LIZ(width, height, (BlackAreaDetectResultWrapper) aLambdaS25S0500000_12.l0));
        com.ss.ugc.aweme.canvas.Canvas canvas2 = ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getCanvas();
        if (canvas2 != null && (duration2 = canvas2.getDuration()) != null) {
            duration = duration2.floatValue();
        } else {
            duration = ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getDuration();
        }
        canvas.setDuration((int) duration);
        boolean z = C018W.LIZ;
        if (C018W.LIZ) {
            com.ss.ugc.aweme.canvas.Canvas canvas3 = ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getCanvas();
            if (canvas3 != null && (minScale2 = canvas3.getMinScale()) != null) {
                fFloatValue3 = minScale2.floatValue();
            } else {
                fFloatValue3 = 0.4f;
            }
            Float fValueOf2 = Float.valueOf(fFloatValue3);
            com.ss.ugc.aweme.canvas.Canvas canvas4 = ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getCanvas();
            if (canvas4 != null && (maxScale2 = canvas4.getMaxScale()) != null) {
                fFloatValue4 = maxScale2.floatValue();
            } else {
                fFloatValue4 = 0.8f;
            }
            pair = new Pair<>(fValueOf2, Float.valueOf(fFloatValue4));
        } else {
            com.ss.ugc.aweme.canvas.Canvas canvas5 = ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getCanvas();
            if (canvas5 != null && (minScale = canvas5.getMinScale()) != null) {
                fFloatValue = minScale.floatValue();
            } else {
                fFloatValue = 0.25f;
            }
            Float fValueOf3 = Float.valueOf(fFloatValue);
            com.ss.ugc.aweme.canvas.Canvas canvas6 = ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getCanvas();
            if (canvas6 != null && (maxScale = canvas6.getMaxScale()) != null) {
                fFloatValue2 = maxScale.floatValue();
            } else {
                fFloatValue2 = 10.0f;
            }
            pair = new Pair<>(fValueOf3, Float.valueOf(fFloatValue2));
        }
        canvas.setScaleRange(pair);
        com.ss.ugc.aweme.canvas.Canvas canvas7 = ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getCanvas();
        if ((canvas7 == null || (fLJ = canvas7.getScale()) == null) && (fLJ = FowardUtilKt.LJ(new Pair(Integer.valueOf(width), Integer.valueOf(height)))) == null) {
            fLJ = Float.valueOf(((CanvasNewStyleConfig) aLambdaS25S0500000_12.l1).getScaleMagnifyFactor() * 0.58f);
        }
        canvas.setScale(fLJ);
        com.ss.ugc.aweme.canvas.Canvas canvas8 = ((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getCanvas();
        if (canvas8 != null) {
            fValueOf = Float.valueOf(canvas8.getRotation());
        } else {
            fValueOf = null;
        }
        canvas.setRotation(fValueOf);
        canvas.setRemoteVideoScene(((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getVideoScene());
        canvas.setRemoteVideoResourceId(((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3).getVideoVidList());
        canvas.setCanvasNewStyleConfig((CanvasNewStyleConfig) aLambdaS25S0500000_12.l1);
        canvas.setCanvasNewStyleInputParam(((CanvasNewStyleConfig) aLambdaS25S0500000_12.l1).getCanvasNewStyleInputParam());
        ((C0L8H) aLambdaS25S0500000_12.l4).getClass();
        canvas.setApiDownloadUrl(null);
        canvas.segment(new ALambdaS896S0100000_12((C0L8H) aLambdaS25S0500000_12.l4, 992));
        canvas.background(new ALambdaS896S0100000_12((C0L8H) aLambdaS25S0500000_12.l4, 993));
        canvas.interactInfo(new ALambdaS235S0300000_12((ShareVideoToStoryModel) aLambdaS25S0500000_12.l3, (C0L8H) aLambdaS25S0500000_12.l4, (Integer) aLambdaS25S0500000_12.l2, 86));
        canvas.gesture(AFLambdaS365S0000000_12.get$arr$(865));
        BlackAreaDetectResultWrapper blackAreaDetectResultWrapper = (BlackAreaDetectResultWrapper) aLambdaS25S0500000_12.l0;
        if (blackAreaDetectResultWrapper != null) {
            canvas.setLeftTopPoint(TuplesKt.to(Float.valueOf(blackAreaDetectResultWrapper.getX1()), Float.valueOf(blackAreaDetectResultWrapper.getY1())));
            canvas.setRightBottomPoint(TuplesKt.to(Float.valueOf(blackAreaDetectResultWrapper.getX2()), Float.valueOf(blackAreaDetectResultWrapper.getY2())));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0500000_12(ArrayList arrayList, ArrayList<String> arrayList2, ArrayList<PoiCommentImage> arrayList3, XPoiGetPresetDataMethod xPoiGetPresetDataMethod, List<C0KNK> list, List<C520490KMq> list2) {
        super(1);
        this.$t = list2;
        this.l2 = arrayList;
        this.l1 = arrayList2;
        this.l4 = arrayList3;
        this.l3 = xPoiGetPresetDataMethod;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0500000_12(XPoiPublishCommentPostMethod xPoiPublishCommentPostMethod, XPoiPublishCommentPostMethod xPoiPublishCommentPostMethod2, Context context, AVPublishInfo aVPublishInfo, InterfaceC520450KMm interfaceC520450KMm, CompletionBlock<C0KN6> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l4 = xPoiPublishCommentPostMethod;
        this.l1 = xPoiPublishCommentPostMethod2;
        this.l3 = context;
        this.l2 = aVPublishInfo;
        this.l0 = interfaceC520450KMm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0500000_12(Integer num, Integer num2, Integer num3, MusicModel musicModel, C0LEF c0lef, Ref.ObjectRef<String[]> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = num;
        this.l1 = num2;
        this.l3 = num3;
        this.l2 = musicModel;
        this.l4 = c0lef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0500000_12(ShareVideoToStoryModel shareVideoToStoryModel, BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, CanvasNewStyleConfig canvasNewStyleConfig, C0L8H c0l8h, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l3 = shareVideoToStoryModel;
        this.l0 = blackAreaDetectResultWrapper;
        this.l1 = canvasNewStyleConfig;
        this.l4 = c0l8h;
        this.l2 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0500000_12(C0LFF c0lff, Ref.BooleanRef booleanRef, Ref.IntRef intRef, Ref.LongRef longRef, ShareDataWrapService shareDataWrapService, int i) {
        super(1);
        this.$t = i;
        this.l3 = c0lff;
        this.l2 = booleanRef;
        this.l1 = intRef;
        this.l0 = longRef;
        this.l4 = shareDataWrapService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0500000_12(IAVProcessService.CompileResult compileResult, IAVProcessService.CompileResult compileResult2, IAVProcessService.CompileParam compileParam, ImVideoCompileService imVideoCompileService, Function4<? super byte[], ? super Long, ? super Integer, ? super Boolean, Unit> function4, IAVProcessService.CompiledCallBack compiledCallBack) {
        super(1);
        this.$t = compiledCallBack;
        this.l3 = compileResult;
        this.l1 = compileResult2;
        this.l4 = compileParam;
        this.l2 = imVideoCompileService;
        this.l0 = function4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0500000_12(PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, EditorComposer editorComposer, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l4 = publishComposer;
        this.l0 = bizData;
        this.l2 = dataConfig;
        this.l3 = editorComposer;
        this.l1 = callback;
    }
}
