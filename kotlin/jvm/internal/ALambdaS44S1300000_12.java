package kotlin.jvm.internal;

import X.C0KK2;
import X.C0KNK;
import X.C0LAA;
import X.C0LKZ;
import X.C0R93;
import X.C11HA;
import X.C1343360kx9;
import X.C1343570kxU;
import X.C1AOH;
import X.C1G59;
import X.C2199891Awa;
import X.C2268221DjV;
import X.C421890GZk;
import X.C429360Gln;
import X.C438810H2m;
import X.C500380Jd3;
import X.C545340LKf;
import X.C681190Qh0;
import X.C688270QsQ;
import X.C763150Tpu;
import X.ExecutorC438800H2l;
import X.InterfaceC421880GZj;
import X.InterfaceC519960KKp;
import X.InterfaceC520340KMb;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.CameraWidgetAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter$onConfirmClicked$1$1$onLoad$1$1;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiUploadFileMethod;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDslFunctionsKt;
import com.ss.android.ugc.aweme.services.composer.edit.ImageAlbumDsl;
import com.ss.android.ugc.aweme.services.composer.flow.result.AiSearchPublishModel;
import com.ss.android.ugc.aweme.services.external.poi.content.DraftConfig;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreationDSLKt;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditDSL;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.social.camera.service.SocialCameraRouterService;
import com.ss.android.ugc.aweme.tools.draft.service.DraftToRecordNavigator;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.custom.UploadLoadingActivity;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$launchCompileJob$2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.InitialScene;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.tt.miniapphost.AppbrandHostConstants;
import com.unity3d.player.api.BuildConfig;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ALambdaS44S1300000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(InterfaceC519960KKp interfaceC519960KKp, InterfaceC519960KKp interfaceC519960KKp2, XPoiCreationPublishMethod xPoiCreationPublishMethod, List<? extends EditorResource> list, String str) {
        super(1);
        this.$t = str;
        this.l2 = interfaceC519960KKp;
        this.l3 = interfaceC519960KKp2;
        this.l1 = xPoiCreationPublishMethod;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(C1343570kxU c1343570kxU, ReuseMobParamModel reuseMobParamModel, RecordPresetResource recordPresetResource, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1343570kxU;
        this.l2 = reuseMobParamModel;
        this.l1 = recordPresetResource;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(Context context, Uri uri, String str, Intent intent, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l3 = uri;
        this.s0 = str;
        this.l2 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(Uri uri, Uri uri2, Map<String, Object> map, String str, Activity activity) {
        super(1);
        this.$t = activity;
        this.l3 = uri;
        this.l2 = uri2;
        this.s0 = map;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(BaseShareContext baseShareContext, String str, ShareDataWrapService shareDataWrapService, ShareImageToStoryModel shareImageToStoryModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = baseShareContext;
        this.s0 = str;
        this.l3 = shareDataWrapService;
        this.l1 = shareImageToStoryModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(AIEmojiComposeActivity aIEmojiComposeActivity, DialogInterface dialogInterface, AiEmoji aiEmoji, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = aIEmojiComposeActivity;
        this.l2 = dialogInterface;
        this.l1 = aiEmoji;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(Aweme aweme, ShareDataOutput shareDataOutput, String str, C0R93 c0r93, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l3 = shareDataOutput;
        this.s0 = str;
        this.l2 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(IVideoComposerService iVideoComposerService, FragmentActivity fragmentActivity, String str, AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter, int i) {
        super(1);
        this.$t = i;
        this.l2 = iVideoComposerService;
        this.l1 = fragmentActivity;
        this.s0 = str;
        this.l3 = avatarStoryPublishClickPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(IVideoComposerService iVideoComposerService, CropActivity cropActivity, String str, AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter, int i) {
        super(1);
        this.$t = i;
        this.l2 = iVideoComposerService;
        this.l1 = cropActivity;
        this.s0 = str;
        this.l3 = avatarStoryPublishClickPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(DraftToRecordNavigator draftToRecordNavigator, DraftToRecordNavigator draftToRecordNavigator2, C0LKZ c0lkz, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = draftToRecordNavigator;
        this.l1 = draftToRecordNavigator2;
        this.s0 = c0lkz;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(DraftToRecordNavigator draftToRecordNavigator, DraftToRecordNavigator draftToRecordNavigator2, String str, C0LKZ c0lkz, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = draftToRecordNavigator;
        this.s0 = draftToRecordNavigator2;
        this.l1 = str;
        this.l2 = c0lkz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(ShareVideoToStoryModel shareVideoToStoryModel, BaseShareContext baseShareContext, ShareDataWrapService shareDataWrapService, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = shareVideoToStoryModel;
        this.l1 = baseShareContext;
        this.l3 = shareDataWrapService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(String str, String str2, XPoiGetPresetDataMethod xPoiGetPresetDataMethod, Function1<? super List<? extends C0KNK>, Unit> function1, AVPublishInfo aVPublishInfo) {
        super(1);
        this.$t = aVPublishInfo;
        this.s0 = str;
        this.l3 = str2;
        this.l1 = xPoiGetPresetDataMethod;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(String str, String str2, DraftToRecordNavigator draftToRecordNavigator, C0LKZ c0lkz, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l3 = str2;
        this.l1 = draftToRecordNavigator;
        this.l2 = c0lkz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(String str, String str2, ArrayList<String> arrayList, Ref.ObjectRef<String> objectRef, Ref.IntRef intRef) {
        super(1);
        this.$t = intRef;
        this.s0 = str;
        this.l3 = str2;
        this.l1 = arrayList;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(Map map, Map<String, String> map2, String str, Map<String, String> map3, C0KK2 c0kk2) {
        super(1);
        this.$t = c0kk2;
        this.l2 = map;
        this.s0 = map2;
        this.l3 = str;
        this.l1 = map3;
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
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d7  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* renamed from: invoke-IoAF18A$0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m3135invokeIoAF18A$0(com.ss.android.ugc.aweme.services.IExternalService r18) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS44S1300000_12.m3135invokeIoAF18A$0(com.ss.android.ugc.aweme.services.IExternalService):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        return Result.m1865boximpl(aLambdaS44S1300000_12.m3135invokeIoAF18A$0((IExternalService) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        ExecutorC438800H2l executorC438800H2l = C438810H2m.LIZ;
        final PoiCommentImage poiCommentImage = (PoiCommentImage) aLambdaS44S1300000_12.l2;
        final AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS44S1300000_12.l3;
        final String str = aLambdaS44S1300000_12.s0;
        final Function1 function1 = (Function1) aLambdaS44S1300000_12.l1;
        executorC438800H2l.execute(new Runnable() { // from class: X.0Jh5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiImageDownloadHelper.LJIIIIZZ(poiCommentImage.getId(), poiCommentImage.getIndex(), aVPublishInfo, str);
                function1.invoke(Boolean.FALSE);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        ExecutorC438800H2l executorC438800H2l = C438810H2m.LIZ;
        final PoiCommentImage poiCommentImage = (PoiCommentImage) aLambdaS44S1300000_12.l2;
        final AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS44S1300000_12.l3;
        final String str = aLambdaS44S1300000_12.s0;
        final Function1 function1 = (Function1) aLambdaS44S1300000_12.l1;
        executorC438800H2l.execute(new Runnable() { // from class: X.0Jh6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiImageDownloadHelper.LJIIIIZZ(poiCommentImage.getId(), poiCommentImage.getIndex(), aVPublishInfo, str);
                function1.invoke(Boolean.FALSE);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final AIEmojiComposeActivity aIEmojiComposeActivity = (AIEmojiComposeActivity) aLambdaS44S1300000_12.l3;
        final DialogInterface dialogInterface = (DialogInterface) aLambdaS44S1300000_12.l2;
        final AiEmoji aiEmoji = (AiEmoji) aLambdaS44S1300000_12.l1;
        final String str = aLambdaS44S1300000_12.s0;
        TimonTransmit.android_app_Activity_runOnUiThread(aIEmojiComposeActivity, new Runnable() { // from class: X.0L3M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C08T8 c08t8;
                dialogInterface.dismiss();
                if (zBooleanValue) {
                    aiEmoji.LIZ.setDisplayName(str);
                    int iIndexOf = aIEmojiComposeActivity.X3().bl1().indexOf(aiEmoji);
                    if (iIndexOf >= 0 && (c08t8 = aIEmojiComposeActivity.c) != null) {
                        c08t8.notifyItemChanged(iIndexOf);
                        return;
                    }
                    return;
                }
                AIEmojiComposeActivity aIEmojiComposeActivity2 = aIEmojiComposeActivity;
                aIEmojiComposeActivity2.showToast(aIEmojiComposeActivity2.getString(R.string.__res_0x7f110466));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.abilityService().cameraService().jumpToRecordActivity((Context) aLambdaS44S1300000_12.l1, (Uri) aLambdaS44S1300000_12.l3, aLambdaS44S1300000_12.s0, (Intent) aLambdaS44S1300000_12.l2, CameraWidgetAction.i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.abilityService().cameraService().jumpToRecordActivity((Context) aLambdaS44S1300000_12.l1, (Uri) aLambdaS44S1300000_12.l3, aLambdaS44S1300000_12.s0, (Intent) aLambdaS44S1300000_12.l2, CameraWidgetAction.i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        if (videoComposer != null) {
            IVideoComposerService.DefaultImpls.silentPublish$default((IVideoComposerService) aLambdaS44S1300000_12.l2, (FragmentActivity) aLambdaS44S1300000_12.l1, videoComposer, new AvatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1(aLambdaS44S1300000_12.s0, (AvatarStoryPublishClickPresenter) aLambdaS44S1300000_12.l3, null), null, 8, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        PoiCreation poiCreation = (PoiCreation) obj;
        Intrinsics.checkNotNullParameter(poiCreation, "$this$poiCreation");
        poiCreation.setPoiRecordConfig(PoiCreationDSLKt.poiRecord(new ALambdaS896S0100000_12((InterfaceC520340KMb) aLambdaS44S1300000_12.l2, 710)));
        poiCreation.setPoiImageEditConfig(PoiCreationDSLKt.poiImageEdit(new ALambdaS44S1300000_12(aLambdaS44S1300000_12.s0, (DraftConfig) aLambdaS44S1300000_12.l1, (InterfaceC520340KMb) aLambdaS44S1300000_12.l2, (XPoiUploadFileMethod) aLambdaS44S1300000_12.l3, 18)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        IExternalService.Companion.asyncSpi((Context) aLambdaS44S1300000_12.l1).execute(new ALambdaS44S1300000_12((Context) aLambdaS44S1300000_12.l1, (Uri) aLambdaS44S1300000_12.l3, aLambdaS44S1300000_12.s0, (Intent) aLambdaS44S1300000_12.l2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(((DraftToRecordNavigator) aLambdaS44S1300000_12.l3).LJII);
        bizData.setCreationId(aLambdaS44S1300000_12.s0);
        bizData.mainShoot(new ALambdaS485S0200000_12((C0LKZ) aLambdaS44S1300000_12.l1, (C0LKZ) aLambdaS44S1300000_12.l2, (Map<String, String>) 333));
        bizData.setAllowRecreate(Boolean.valueOf(((DraftToRecordNavigator) aLambdaS44S1300000_12.l3).LJIIIIZZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        ImageAlbumDsl images = (ImageAlbumDsl) obj;
        Intrinsics.checkNotNullParameter(images, "$this$images");
        images.image(new ALambdaS137S1100000_12(aLambdaS44S1300000_12.s0, (CreationData) aLambdaS44S1300000_12.l1, 101));
        EditComposerDslFunctionsKt.stickers(new ALambdaS485S0200000_12((List) aLambdaS44S1300000_12.l2, (List<String>) aLambdaS44S1300000_12.l3, (List<String>) 381));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS44S1300000_12.l3;
        it.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aLambdaS44S1300000_12.s0);
        function1.invoke(it);
        ECommerceIMServiceImpl.AnonymousClass1.invokeSuspend$decrementCount((AtomicInteger) aLambdaS44S1300000_12.l2, (Function1) aLambdaS44S1300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS44S1300000_12.l3;
        it.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aLambdaS44S1300000_12.s0);
        function1.invoke(it);
        ECommerceIMServiceImpl.AnonymousClass1.invokeSuspend$decrementCount((AtomicInteger) aLambdaS44S1300000_12.l2, (Function1) aLambdaS44S1300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS44S1300000_12.l3;
        it.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aLambdaS44S1300000_12.s0);
        function1.invoke(it);
        ECommerceIMServiceImpl.AnonymousClass2.invokeSuspend$decrementCount((AtomicInteger) aLambdaS44S1300000_12.l2, (Function1) aLambdaS44S1300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS44S1300000_12.l3;
        it.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aLambdaS44S1300000_12.s0);
        function1.invoke(it);
        ECommerceIMServiceImpl.AnonymousClass2.invokeSuspend$decrementCount((AtomicInteger) aLambdaS44S1300000_12.l2, (Function1) aLambdaS44S1300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        if (videoComposer != null) {
            IVideoComposerService iVideoComposerService = (IVideoComposerService) aLambdaS44S1300000_12.l2;
            CropActivity cropActivity = (CropActivity) aLambdaS44S1300000_12.l1;
            IVideoComposerService.DefaultImpls.silentPublish$default(iVideoComposerService, cropActivity, videoComposer, new AvatarStoryPublishClickPresenter$onConfirmClicked$1$1$onLoad$1$1(aLambdaS44S1300000_12.s0, (AvatarStoryPublishClickPresenter) aLambdaS44S1300000_12.l3, cropActivity, null), null, 8, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        BaseShareContext baseShareContext = (BaseShareContext) aLambdaS44S1300000_12.l2;
        String shareFromType = null;
        baseShareContext.mMicroAppInfo = null;
        baseShareContext.mAnchorInfo = null;
        intent.putExtra("extra_share_context", baseShareContext);
        intent.putExtra("creation_id", aLambdaS44S1300000_12.s0);
        intent.putExtra("shoot_way", ((ShareDataWrapService) aLambdaS44S1300000_12.l3).LIZIZ.LJIIJ());
        intent.putExtra("enter_from", ((ShareImageToStoryModel) aLambdaS44S1300000_12.l1).getEnterFrom());
        ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) aLambdaS44S1300000_12.l1;
        if (shareImageToStoryModel != null) {
            shareFromType = shareImageToStoryModel.getShareFromType();
        }
        intent.putExtra("key_share_from_key", shareFromType);
        intent.putExtra("open_platform_share_context", (BaseShareContext) aLambdaS44S1300000_12.l2);
        intent.putExtra("key_show_music_choose_scene", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS896S0100000_12((InterfaceC519960KKp) aLambdaS44S1300000_12.l2, 695)));
        creation.setEditor(CreationDslKt.editor(new ALambdaS235S0300000_12((InterfaceC519960KKp) aLambdaS44S1300000_12.l2, (InterfaceC519960KKp) aLambdaS44S1300000_12.l3, (XPoiCreationPublishMethod) aLambdaS44S1300000_12.l1, (List<? extends EditorResource>) 50)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS137S1100000_12((InterfaceC519960KKp) aLambdaS44S1300000_12.l2, aLambdaS44S1300000_12.s0, 69)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        PublishConfigModel it = (PublishConfigModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = ((Aweme) aLambdaS44S1300000_12.l1).getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[vidCanReuse: ");
        sb.append(it.LJJLIIIJLJLI());
        sb.append(']');
        C0LAA.LIZIZ(aid, null, "RemoteConfigTask", StringBuilderCache.release(sb), false);
        if (it.LJJLIIIJLJLI()) {
            ((ShareDataOutput) aLambdaS44S1300000_12.l3).setValidReusedVid(aLambdaS44S1300000_12.s0);
            ((C0R93) aLambdaS44S1300000_12.l2).LIZIZ(null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera(CreationDslKt.camera(new ALambdaS485S0200000_12((DraftToRecordNavigator) aLambdaS44S1300000_12.l3, (C0LKZ) aLambdaS44S1300000_12.l1, 332)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS44S1300000_12((DraftToRecordNavigator) aLambdaS44S1300000_12.l3, (DraftToRecordNavigator) aLambdaS44S1300000_12.s0, (String) aLambdaS44S1300000_12.l1, (C0LKZ) aLambdaS44S1300000_12.l2, (Map<String, String>) 23)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS485S0200000_12((DraftToRecordNavigator) aLambdaS44S1300000_12.l3, (DraftToRecordNavigator) aLambdaS44S1300000_12.l2, (Map<String, String>) 335)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.images(new ALambdaS44S1300000_12(aLambdaS44S1300000_12.s0, (String) aLambdaS44S1300000_12.l1, (CreationData) aLambdaS44S1300000_12.l2, (List<? extends StickerItemModel>) aLambdaS44S1300000_12.l3, (List<String>) 27));
        editor.basic(new ALambdaS63S1000000_12(aLambdaS44S1300000_12.s0, 172));
        editor.filter(new ALambdaS896S0100000_12((CreationData) aLambdaS44S1300000_12.l1, 1062));
        editor.stickers(new ALambdaS485S0200000_12((List) aLambdaS44S1300000_12.l2, (List<String>) aLambdaS44S1300000_12.l3, (List<String>) 382));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS896S0100000_12((List) aLambdaS44S1300000_12.l2, (List<String>) 263)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS137S1100000_12(aLambdaS44S1300000_12.s0, (AIEmojiRouteParam) aLambdaS44S1300000_12.l1, 18)));
        creation.setFlowConfig(CreationDslKt.flowConfig(new ALambdaS896S0100000_12((PublishNoLandingStack) aLambdaS44S1300000_12.l3, 265)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        if (((Throwable) obj) == null) {
            ToolsLogBusiness.SendMsg sendMsg = ToolsLogBusiness.SendMsg.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===> latest compile job result got, key: ");
            sb.append(aLambdaS44S1300000_12.s0);
            C1G59.LIZLLL(sendMsg, "send_msg", StringBuilderCache.release(sb));
            Continuation continuation = (Continuation) aLambdaS44S1300000_12.l1;
            String str = ShareMsgTask.s.get(((ShareMsgParam) aLambdaS44S1300000_12.l2).LIZIZ);
            Intrinsics.checkNotNull(str);
            Result.m1866constructorimpl(str);
            continuation.resumeWith(str);
        } else {
            ToolsLogBusiness.SendMsg sendMsg2 = ToolsLogBusiness.SendMsg.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("===> latest compile job failed, retry this compile job, key: ");
            sb2.append(aLambdaS44S1300000_12.s0);
            C1G59.LIZLLL(sendMsg2, "send_msg", StringBuilderCache.release(sb2));
            ShareMsgTask shareMsgTask = (ShareMsgTask) aLambdaS44S1300000_12.l3;
            ShareMsgParam shareMsgParam = (ShareMsgParam) aLambdaS44S1300000_12.l2;
            Continuation continuation2 = (Continuation) aLambdaS44S1300000_12.l1;
            shareMsgTask.getClass();
            ShareMsgTask.r.put(aLambdaS44S1300000_12.s0, BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ShareMsgTask$launchCompileJob$2(shareMsgParam, shareMsgTask, continuation2, null), 3, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(aLambdaS44S1300000_12.s0);
        int size = ((ArrayList) aLambdaS44S1300000_12.l3).size();
        for (int i = 0; i < size; i++) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS44S1300000_12.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) ((Ref.ObjectRef) aLambdaS44S1300000_12.l1).element);
            sb.append('#');
            objectRef.element = StringBuilderCache.release(sb);
            String str = (String) ((ArrayList) aLambdaS44S1300000_12.l3).get(i);
            text.hashtagMarker(new ALambdaS137S1100000_12((Ref.IntRef) aLambdaS44S1300000_12.l2, str, 59));
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS44S1300000_12.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) ((Ref.ObjectRef) aLambdaS44S1300000_12.l1).element);
            sb2.append(str);
            objectRef2.element = StringBuilderCache.release(sb2);
            if (i != ((ArrayList) aLambdaS44S1300000_12.l3).size() - 1) {
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) aLambdaS44S1300000_12.l1;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append((String) ((Ref.ObjectRef) aLambdaS44S1300000_12.l1).element);
                sb3.append(' ');
                objectRef3.element = StringBuilderCache.release(sb3);
            }
            ((Ref.IntRef) aLambdaS44S1300000_12.l2).element = ((String) ((Ref.ObjectRef) aLambdaS44S1300000_12.l1).element).length();
        }
        text.setBody((String) ((Ref.ObjectRef) aLambdaS44S1300000_12.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        String enterFrom;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS44S1300000_12.l2;
        String shareFromType = null;
        if (shareVideoToStoryModel != null) {
            enterFrom = shareVideoToStoryModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        intent.putExtra("enter_from", enterFrom);
        LandingStrategy landingStrategy = ((ShareVideoToStoryModel) aLambdaS44S1300000_12.l2).getLandingStrategy();
        if (landingStrategy != null && landingStrategy.getNoLanding()) {
            intent.putExtra("extra_publish_no_landing", true);
            intent.putExtra("extra_publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        }
        BaseShareContext baseShareContext = (BaseShareContext) aLambdaS44S1300000_12.l1;
        baseShareContext.mMicroAppInfo = null;
        baseShareContext.mAnchorInfo = null;
        intent.putExtra("is_from_sys_share", true);
        intent.putExtra("extra_share_app_name", ((BaseShareContext) aLambdaS44S1300000_12.l1).mAppName);
        intent.putExtra("extra_share_context", (BaseShareContext) aLambdaS44S1300000_12.l1);
        intent.putExtra("music_origin", (String) ((ShareDataWrapService) aLambdaS44S1300000_12.l3).LIZIZ.LJJIJIIJI.getValue());
        intent.putExtra("shoot_way", ((ShareDataWrapService) aLambdaS44S1300000_12.l3).LIZIZ.LJIIJ());
        intent.putExtra("creation_id", aLambdaS44S1300000_12.s0);
        ShareVideoToStoryModel shareVideoToStoryModel2 = (ShareVideoToStoryModel) aLambdaS44S1300000_12.l2;
        if (shareVideoToStoryModel2 != null) {
            shareFromType = shareVideoToStoryModel2.getShareFromType();
        }
        intent.putExtra("key_share_from_key", shareFromType);
        intent.putExtra("key_show_music_choose_scene", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("ai_chat_result_publish");
        bizData.setEnterFrom("ai_chat_result");
        bizData.setShootEnterFrom("ai_chat_result");
        Map<String, String> mapMutableMapOf = (Map) aLambdaS44S1300000_12.l2;
        if (mapMutableMapOf == null) {
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("key", "value"));
        }
        bizData.setCreateAwemeParams(mapMutableMapOf);
        bizData.setCallbackBusinessId(aLambdaS44S1300000_12.s0);
        Map<String, String> mapMutableMapOf2 = (Map) aLambdaS44S1300000_12.l3;
        if (mapMutableMapOf2 == null) {
            mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(new Pair("search_params", BuildConfig.VERSION_CODE));
        }
        bizData.setCoreTrackParams(mapMutableMapOf2);
        AiSearchPublishModel aiSearchPublishModel = ((C0KK2) aLambdaS44S1300000_12.l1).LJI;
        if (aiSearchPublishModel != null && aiSearchPublishModel.getNeedCustomCover()) {
            PassDataType passDataType = PassDataType.AI_SEARCH_PUBLISH_MODEL;
            AiSearchPublishModel aiSearchPublishModel2 = ((C0KK2) aLambdaS44S1300000_12.l1).LJI;
            if (aiSearchPublishModel2 == null) {
                aiSearchPublishModel2 = new AiSearchPublishModel(false, null);
            }
            bizData.setComposerPassData(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(passDataType, aiSearchPublishModel2)));
        }
        bizData.activity(AFLambdaS365S0000000_12.get$arr$(664));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        CommonData commonData;
        String enterFrom;
        String shootWay;
        AsyncAVService service = (AsyncAVService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Pair<Creation, CommonData> pairUriToCreation = service.composerSchemaService().uriToCreation((Uri) aLambdaS44S1300000_12.l3);
        Creation creationLJIILLIIL = null;
        if (pairUriToCreation != null) {
            creationLJIILLIIL = pairUriToCreation.getFirst();
            commonData = pairUriToCreation.getSecond();
        } else {
            commonData = null;
        }
        String queryParameter = ((Uri) aLambdaS44S1300000_12.l3).getQueryParameter("enter_from");
        String str = "social_camera_scheme";
        if (queryParameter == null) {
            queryParameter = "social_camera_scheme";
        }
        String queryParameter2 = ((Uri) aLambdaS44S1300000_12.l3).getQueryParameter("shoot_way");
        if (queryParameter2 != null) {
            str = queryParameter2;
        }
        ((Map) aLambdaS44S1300000_12.l2).put("social_camera_type", aLambdaS44S1300000_12.s0);
        if (commonData != null && commonData.getInitialScene() != null) {
            ((Map) aLambdaS44S1300000_12.l2).put("social_initial_scene", commonData.getInitialScene());
        }
        if (creationLJIILLIIL == null) {
            creationLJIILLIIL = SocialCameraRouterService.LIZ.LJIILLIIL(queryParameter, str, new SocialCameraConfig(SocialCameraCreationType.DEFAULT, SocialCameraFeatureType.SCHEME, SocialCameraFlowType.DEFAULT), (Map) aLambdaS44S1300000_12.l2);
        } else {
            SocialCameraRouterService.LIZ.LJII(creationLJIILLIIL, new SocialCameraConfig(SocialCameraCreationType.SCHEME, SocialCameraFeatureType.SCHEME, SocialCameraFlowType.DEFAULT), (Map) aLambdaS44S1300000_12.l2);
        }
        if (commonData == null) {
            commonData = new CommonData(InitialScene.INITIALSCENE_CAMERA, 0);
        }
        SocialCameraRouterService.LJIJI("openSocialCameraByScheme", creationLJIILLIIL);
        if (Intrinsics.areEqual(aLambdaS44S1300000_12.s0, "text")) {
            InterfaceC421880GZj interfaceC421880GZjLIZJ = C763150Tpu.LIZIZ.LIZJ();
            if (interfaceC421880GZjLIZJ != null) {
                Activity activity = (Activity) aLambdaS44S1300000_12.l1;
                BizData bizData = creationLJIILLIIL.getBizData();
                if (bizData != null && (shootWay = bizData.getShootWay()) != null) {
                    str = shootWay;
                }
                BizData bizData2 = creationLJIILLIIL.getBizData();
                if (bizData2 != null && (enterFrom = bizData2.getEnterFrom()) != null) {
                    queryParameter = enterFrom;
                }
                interfaceC421880GZjLIZJ.LIZ(activity, new C421890GZk(str, queryParameter, 12));
            }
        } else {
            service.composerSchemaService().schemaParser((Activity) aLambdaS44S1300000_12.l1, (Uri) aLambdaS44S1300000_12.l3, creationLJIILLIIL, commonData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        String str;
        C545340LKf c545340LKf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS44S1300000_12.s0);
        creativeMobEvent.appendParam("shoot_way", ((DraftToRecordNavigator) aLambdaS44S1300000_12.l3).LJII);
        C0LKZ c0lkz = (C0LKZ) aLambdaS44S1300000_12.l1;
        if (c0lkz == null || (c545340LKf = c0lkz.LIZ) == null || (str = c545340LKf.LIZIZ) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("music_id", str);
        creativeMobEvent.appendParam("prop_id", DraftToRecordNavigator.LIZIZ(((DraftToRecordNavigator) aLambdaS44S1300000_12.l3).LIZLLL));
        creativeMobEvent.appendParam("is_ui_shoot", Boolean.FALSE);
        creativeMobEvent.appendParam("is_silence_mode", MuteModeService.LIZIZ.LIZIZ() ? 1 : 0);
        Map map = (Map) aLambdaS44S1300000_12.l2;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (((String) entry.getKey()).equals("enter_method")) {
                    creativeMobEvent.appendParam("enter_edit_method", (String) entry.getValue());
                } else {
                    creativeMobEvent.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        creativeMobEvent.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        boolean z;
        C2199891Awa c2199891AwaLJJJJJL;
        C2199891Awa c2199891AwaLJJJJJL2;
        ArrayList mediaModels = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(mediaModels, "mediaModels");
        ((Intent) aLambdaS44S1300000_12.l1).putExtra("key_choose_media_data", mediaModels);
        if ((mediaModels instanceof Collection) && mediaModels.isEmpty()) {
            z = false;
        } else {
            Iterator it = mediaModels.iterator();
            while (it.hasNext()) {
                if (C429360Gln.LIZLLL((MediaModel) it.next())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (z) {
            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
            if (c1aohLJLJLLL != null && (c2199891AwaLJJJJJL2 = c1aohLJLJLLL.LJJJJJL()) != null) {
                c2199891AwaLJJJJJL2.LJFF(((ShortVideoContext) aLambdaS44S1300000_12.l2).F, new C11HA("", false, false, 0L, 0 - LivePhotoEditExperiments.DEFAULT, false, 78), null);
            }
        } else {
            C1AOH c1aohLJLJLLL2 = C2268221DjV.LIZ().LJLJLLL();
            if (c1aohLJLJLLL2 != null && (c2199891AwaLJJJJJL = c1aohLJLJLLL2.LJJJJJL()) != null) {
                c2199891AwaLJJJJJL.LJFF(((ShortVideoContext) aLambdaS44S1300000_12.l2).F, new C11HA("", true, false, 0L, 0L, true, 60), null);
            }
        }
        ((Intent) aLambdaS44S1300000_12.l1).putExtra("enter_from", aLambdaS44S1300000_12.s0);
        C681190Qh0 c681190Qh0 = (C681190Qh0) aLambdaS44S1300000_12.l3;
        Intent intent = (Intent) aLambdaS44S1300000_12.l1;
        intent.setClass(c681190Qh0.a, UploadLoadingActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c681190Qh0.a, intent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        ArrayList arrayList;
        String str;
        String str2;
        String str3;
        String musicId;
        List<String> contributeImageList;
        PoiImageEditDSL poiImageEdit = (PoiImageEditDSL) obj;
        Intrinsics.checkNotNullParameter(poiImageEdit, "$this$poiImageEdit");
        String strLIZ = aLambdaS44S1300000_12.s0;
        boolean zBooleanValue = false;
        String str4 = null;
        if (strLIZ == null || strLIZ.length() <= 0) {
            strLIZ = C500380Jd3.LIZ();
        }
        poiImageEdit.setCreationId(strLIZ);
        DraftConfig draftConfig = (DraftConfig) aLambdaS44S1300000_12.l1;
        String str5 = "";
        if (draftConfig != null && (contributeImageList = draftConfig.getContributeImageList()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contributeImageList, 10));
            for (Object obj2 : contributeImageList) {
                if (obj2 == null) {
                    obj2 = "";
                }
                arrayList.add(obj2);
            }
        } else {
            arrayList = null;
        }
        poiImageEdit.setDraftList(arrayList);
        if (((InterfaceC520340KMb) aLambdaS44S1300000_12.l2).getNeedMusic()) {
            AVPublishInfo aVPublishInfoLIZLLL = ((XPoiUploadFileMethod) aLambdaS44S1300000_12.l3).LIZLLL();
            if (aVPublishInfoLIZLLL != null) {
                if (aVPublishInfoLIZLLL.getVideoContext() == null) {
                    musicId = "";
                } else {
                    AVMusic music = aVPublishInfoLIZLLL.getMusic();
                    if (music != null && (musicId = music.getMusicId()) != null) {
                    }
                }
                str5 = musicId;
            }
            poiImageEdit.setMusicId(str5);
            poiImageEdit.setNeedLoadMusic(true);
        } else {
            poiImageEdit.setNeedLoadMusic(false);
        }
        Object obj3 = ((InterfaceC520340KMb) aLambdaS44S1300000_12.l2).getLogParams().get("enter_from");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        poiImageEdit.setCommentEnterFrom(str);
        Object obj4 = ((InterfaceC520340KMb) aLambdaS44S1300000_12.l2).getLogParams().get("enter_method");
        if (obj4 instanceof String) {
            str2 = (String) obj4;
        } else {
            str2 = null;
        }
        poiImageEdit.setCommentEnterMethod(str2);
        Object obj5 = ((InterfaceC520340KMb) aLambdaS44S1300000_12.l2).getLogParams().get("poi_id");
        if (obj5 instanceof String) {
            str3 = (String) obj5;
        } else {
            str3 = null;
        }
        poiImageEdit.setPoiId(str3);
        Object obj6 = ((InterfaceC520340KMb) aLambdaS44S1300000_12.l2).getLogParams().get("poi_backend_type");
        if (obj6 instanceof String) {
            str4 = (String) obj6;
        }
        poiImageEdit.setPoiBackendType(str4);
        poiImageEdit.setEnterFrom("comment_shoot_page");
        poiImageEdit.setShootWay("comment_page");
        poiImageEdit.setLogParams(((InterfaceC520340KMb) aLambdaS44S1300000_12.l2).getLogParams());
        Boolean hideEditPage = ((InterfaceC520340KMb) aLambdaS44S1300000_12.l2).getHideEditPage();
        if (hideEditPage != null) {
            zBooleanValue = hideEditPage.booleanValue();
        }
        poiImageEdit.setSkipEditPage(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS44S1300000_12 aLambdaS44S1300000_12, Object obj) {
        String enterMethod;
        RecordConfig recordConfig;
        RecordConfig recordConfig2;
        String presetTrackParamsForEvents;
        String presetTrackParamsForEvents2;
        Map<String, String> passThroughMobParams;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJIIJJI);
        bizData.setShootEnterFrom(((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJIJL());
        bizData.setCreationId(((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJIIL);
        bizData.setEnterFrom(C688270QsQ.LIZ);
        C1343360kx9 c1343360kx9 = (C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ;
        c1343360kx9.getClass();
        String presetTrackParamsForEvents3 = null;
        if (!TextUtils.isEmpty(C688270QsQ.LIZIZ)) {
            enterMethod = C688270QsQ.LIZIZ;
        } else {
            RecordConfig recordConfig3 = c1343360kx9.LJJIZ;
            if (recordConfig3 != null) {
                enterMethod = recordConfig3.getEnterMethod();
            } else {
                enterMethod = null;
            }
        }
        bizData.setEnterMethod(enterMethod);
        bizData.setShootPreviousPage(((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJJ);
        RecordConfig recordConfig4 = ((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJIZ;
        if ((recordConfig4 != null && recordConfig4.getActivityMobJsonContent() != null) || ((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJIJIIJI() != -1 || (((recordConfig = ((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJIZ) != null && recordConfig.getActivityExtraJsonContent() != null) || ((recordConfig2 = ((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJIZ) != null && recordConfig2.getActivityFeedJsonContent() != null))) {
            bizData.activity(new ALambdaS896S0100000_12((C1343570kxU) aLambdaS44S1300000_12.l3, 1043));
        }
        RecordConfig recordConfig5 = ((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJIZ;
        if (recordConfig5 != null && (passThroughMobParams = recordConfig5.getPassThroughMobParams()) != null) {
            bizData.setCoreTrackParams(passThroughMobParams);
        }
        bizData.mainShoot(new ALambdaS56S1300000_28((C1343570kxU) aLambdaS44S1300000_12.l3, (ReuseMobParamModel) aLambdaS44S1300000_12.l2, (RecordPresetResource) aLambdaS44S1300000_12.l1, aLambdaS44S1300000_12.s0, 5));
        RecordConfig recordConfig6 = ((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJIZ;
        if (recordConfig6 != null) {
            presetTrackParamsForEvents = recordConfig6.getPresetTrackParamsForEvents();
        } else {
            presetTrackParamsForEvents = null;
        }
        if (!TextUtils.isEmpty(presetTrackParamsForEvents)) {
            RecordConfig recordConfig7 = ((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJIZ;
            if (recordConfig7 != null) {
                presetTrackParamsForEvents2 = recordConfig7.getPresetTrackParamsForEvents();
            } else {
                presetTrackParamsForEvents2 = null;
            }
            bizData.setPresetTrackParams(presetTrackParamsForEvents2);
            try {
                Type type = new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.088y
                }.getType();
                RecordConfig recordConfig8 = ((C1343360kx9) ((C1343570kxU) aLambdaS44S1300000_12.l3).LIZIZ).LJJIZ;
                if (recordConfig8 != null) {
                    presetTrackParamsForEvents3 = recordConfig8.getPresetTrackParamsForEvents();
                }
                bizData.setComposerMob((Map) GsonUtil.fromJson(presetTrackParamsForEvents3, type));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.h.ReuseStickerComposerHelper$buildCreationWithoutDownload$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(Function1 function1, Function1<? super JSONObject, Unit> function12, String str, AtomicInteger atomicInteger, Function1<? super JSONObject, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l3 = function1;
        this.s0 = function12;
        this.l2 = str;
        this.l1 = atomicInteger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(String str, String str2, Continuation<? super String> continuation, ShareMsgParam shareMsgParam, ShareMsgTask shareMsgTask) {
        super(1);
        this.$t = shareMsgTask;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = continuation;
        this.l3 = shareMsgParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(String str, DraftConfig draftConfig, InterfaceC520340KMb interfaceC520340KMb, XPoiUploadFileMethod xPoiUploadFileMethod, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = draftConfig;
        this.l2 = interfaceC520340KMb;
        this.l3 = xPoiUploadFileMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(String str, String str2, CreationData creationData, List<? extends StickerItemModel> list, List<String> list2) {
        super(1);
        this.$t = list2;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = creationData;
        this.l3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(Intent intent, ShortVideoContext shortVideoContext, String str, C681190Qh0 c681190Qh0, int i) {
        super(1);
        this.$t = i;
        this.l1 = intent;
        this.l2 = shortVideoContext;
        this.s0 = str;
        this.l3 = c681190Qh0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1300000_12(InterfaceC520340KMb interfaceC520340KMb, String str, DraftConfig draftConfig, XPoiUploadFileMethod xPoiUploadFileMethod, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC520340KMb;
        this.s0 = str;
        this.l1 = draftConfig;
        this.l3 = xPoiUploadFileMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(List list, List<String> list2, String str, AIEmojiRouteParam aIEmojiRouteParam, PublishNoLandingStack publishNoLandingStack) {
        super(1);
        this.$t = publishNoLandingStack;
        this.l2 = list;
        this.s0 = list2;
        this.l1 = str;
        this.l3 = aIEmojiRouteParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S1300000_12(PoiCommentImage poiCommentImage, PoiCommentImage poiCommentImage2, AVPublishInfo aVPublishInfo, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = poiCommentImage;
        this.l3 = poiCommentImage2;
        this.s0 = aVPublishInfo;
        this.l1 = str;
    }
}
