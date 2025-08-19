package kotlin.jvm.internal;

import X.AbstractC1022140cb3;
import X.AbstractC1022410cbU;
import X.AbstractC2304221F1d;
import X.C1298460jmj;
import X.C1305620jyH;
import X.C1311830k8I;
import X.C1791600wc7;
import X.C1BUJ;
import X.C1FEX;
import X.C1FO4;
import X.C2302791EyA;
import X.C2306821FBd;
import X.C2306831FBe;
import X.C2306841FBf;
import X.C502410JgK;
import X.C520050KKy;
import X.C545401xh;
import X.C722170SEi;
import X.C786480UmR;
import X.InterfaceC1790950wb4;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.CircleLoadingDialog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility;
import com.bytedance.ies.hunter.ability.TemplateBundleSourceEnum;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import com.ss.android.ugc.aweme.monitor.Error;
import com.ss.android.ugc.aweme.monitor.commands.BuryCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.CommentInnerFlowShowActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.CommentListShowActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DiggCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DuplicateMobClickCommentButtonActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DuplicateMobCloseCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DuplicateMobPostCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DuplicateShowKeyboardActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.HighLightTargetCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.KeyboardShowActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.MobClickCommentButtonActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.MobCloseCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.MobCommentDurationActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.MobPostCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.PublishCommentActionCreator;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.specact.xtab.container.FlowerBulletCampaignView;
import com.ss.android.ugc.aweme.teen.common.utlis.ActivityUtils;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationPublishSuccessEvent;
import com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.tools.utils.FileUtils;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class ALambdaS625S0200000_50 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(BuryCommentActionCreator buryCommentActionCreator, BuryCommentActionCreator buryCommentActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = buryCommentActionCreator;
        this.l0 = buryCommentActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(CommentInnerFlowShowActionCreator commentInnerFlowShowActionCreator, CommentInnerFlowShowActionCreator commentInnerFlowShowActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = commentInnerFlowShowActionCreator;
        this.l0 = commentInnerFlowShowActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(CommentListShowActionCreator commentListShowActionCreator, CommentListShowActionCreator commentListShowActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = commentListShowActionCreator;
        this.l0 = commentListShowActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(DiggCommentActionCreator diggCommentActionCreator, DiggCommentActionCreator diggCommentActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = diggCommentActionCreator;
        this.l0 = diggCommentActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(KeyboardShowActionCreator keyboardShowActionCreator, KeyboardShowActionCreator keyboardShowActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = keyboardShowActionCreator;
        this.l0 = keyboardShowActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(MobClickCommentButtonActionCreator mobClickCommentButtonActionCreator, MobClickCommentButtonActionCreator mobClickCommentButtonActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = mobClickCommentButtonActionCreator;
        this.l0 = mobClickCommentButtonActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(MobCommentDurationActionCreator mobCommentDurationActionCreator, MobCommentDurationActionCreator mobCommentDurationActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = mobCommentDurationActionCreator;
        this.l0 = mobCommentDurationActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(MobPostCommentActionCreator mobPostCommentActionCreator, MobPostCommentActionCreator mobPostCommentActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = mobPostCommentActionCreator;
        this.l0 = mobPostCommentActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(PublishCommentActionCreator publishCommentActionCreator, PublishCommentActionCreator publishCommentActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = publishCommentActionCreator;
        this.l0 = publishCommentActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS625S0200000_50(IAVPublishService iAVPublishService, PublishPresenter publishPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = iAVPublishService;
        this.l1 = publishPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS625S0200000_50(FlowerBulletCampaignView flowerBulletCampaignView, C1FO4 c1fo4, int i) {
        super(2);
        this.$t = i;
        this.l1 = flowerBulletCampaignView;
        this.l0 = c1fo4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(Function2 function2, Function2<? super Boolean, ? super InterfaceC1790950wb4, Unit> function22, AbstractC1022410cbU abstractC1022410cbU) {
        super(2);
        this.$t = abstractC1022410cbU;
        this.l1 = function2;
        this.l0 = function22;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(MobCloseCommentActionCreator mobCloseCommentActionCreator, MobCloseCommentActionCreator mobCloseCommentActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = mobCloseCommentActionCreator;
        this.l0 = mobCloseCommentActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(DuplicateShowKeyboardActionCreator duplicateShowKeyboardActionCreator, DuplicateShowKeyboardActionCreator duplicateShowKeyboardActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = duplicateShowKeyboardActionCreator;
        this.l0 = duplicateShowKeyboardActionCreator2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        final String str = (String) obj;
        if (str != null) {
            final IAVPublishService iAVPublishService = (IAVPublishService) aLambdaS625S0200000_50.l0;
            final PublishPresenter publishPresenter = (PublishPresenter) aLambdaS625S0200000_50.l1;
            iAVPublishService.addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter$publishWorksActually$2$1
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return "teen_private_publish";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str2, float f) {
                    PublishCallback.DefaultImpls.onStageUpdateV2(this, str2, f);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    CircleLoadingDialog circleLoadingDialog = publishPresenter.f12947t;
                    if (circleLoadingDialog != null) {
                        circleLoadingDialog.LIZJ(((int) (i * 0.4f)) + 60);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult result, PublishModel model) {
                    boolean z;
                    String localizedMessage;
                    final CreateAwemeResponse createAwemeResponse;
                    String curUserId;
                    Aweme aweme;
                    Aweme aweme2;
                    String imprId;
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(model, "model");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("publishId:");
                    sb.append(str);
                    sb.append(" curCreationId:");
                    sb.append(publishPresenter.p);
                    CrashlyticsWrapper.log(4, "PublishPresenter", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFinish, EndResult: ");
                    sb2.append(result);
                    sb2.append("\nPublishModel, creationId:");
                    sb2.append(model.getCreationId());
                    sb2.append(" shootWay:");
                    sb2.append(model.getShootWay());
                    CrashlyticsWrapper.log(4, "PublishPresenter", StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(model.getCreationId(), publishPresenter.p) && Intrinsics.areEqual(model.getShootWay(), C722170SEi.LIZIZ)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    boolean z2 = result instanceof C502410JgK;
                    if (z2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Success response, publishId:");
                        C502410JgK c502410JgK = (C502410JgK) result;
                        sb3.append(c502410JgK.LIZ.publishId);
                        sb3.append(" itemAwemeId:");
                        sb3.append(c502410JgK.LIZ.itemAwemeId);
                        CrashlyticsWrapper.log(4, "PublishPresenter", StringBuilderCache.release(sb3));
                        z = !Intrinsics.areEqual(str, c502410JgK.LIZ.publishId);
                    }
                    if (z) {
                        CrashlyticsWrapper.log(6, "PublishPresenter", "publishService onFinish 回调错乱!!!");
                        return;
                    }
                    NetworkStateManager.getInstance().unRegisterChangeListener((NetworkStateManager.NetworkStateChangeListener) publishPresenter.y.getValue());
                    CircleLoadingDialog circleLoadingDialog = publishPresenter.f12947t;
                    if (circleLoadingDialog != null) {
                        circleLoadingDialog.LIZ();
                    }
                    String localizedMessage2 = null;
                    if (z2) {
                        CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                        if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null) {
                            Aweme aweme3 = createAwemeResponse.aweme;
                            if (aweme3 != null) {
                                LogPbBean logPbBean = createAwemeResponse.logPbBean;
                                if (logPbBean != null) {
                                    imprId = logPbBean.getImprId();
                                } else {
                                    imprId = null;
                                }
                                aweme3.setRequestId(imprId);
                            }
                        } else {
                            createAwemeResponse = null;
                        }
                        IAVPublishService iAVPublishService2 = iAVPublishService;
                        PublishPresenter publishPresenter2 = publishPresenter;
                        final Bitmap cover = iAVPublishService2.getCover(model, publishPresenter2.i, publishPresenter2.j);
                        if (Intrinsics.areEqual(ProfileManager.VERSION, publishPresenter.e)) {
                            ActivityUtils activityUtils = ActivityUtils.INSTANCE;
                            Activity teenMainActivityInBottom = activityUtils.getTeenMainActivityInBottom();
                            if (teenMainActivityInBottom != null) {
                                activityUtils.clearActivityAboveBottom();
                                if (createAwemeResponse != null) {
                                    aweme2 = createAwemeResponse.aweme;
                                } else {
                                    aweme2 = null;
                                }
                                EventBusWrapper.post(new TeenCreationPublishSuccessEvent(aweme2, cover, false, teenMainActivityInBottom));
                            } else {
                                SmartRouter.buildRoute(publishPresenter.LIZJ(), "//teen_mode_only/land_teen_feed").open();
                                if (createAwemeResponse != null) {
                                    aweme = createAwemeResponse.aweme;
                                } else {
                                    aweme = null;
                                }
                                EventBusWrapper.postSticky(new TeenCreationPublishSuccessEvent(aweme, cover, true, null));
                            }
                        } else {
                            FragmentActivity fragmentActivityLIZJ = publishPresenter.LIZJ();
                            final PublishPresenter publishPresenter3 = publishPresenter;
                            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivityLIZJ, new Runnable() { // from class: X.1FEV
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Aweme aweme4;
                                    ActivityUtils activityUtils2 = ActivityUtils.INSTANCE;
                                    Activity thirdTopActivity = activityUtils2.getThirdTopActivity();
                                    Activity secondTopActivity = activityUtils2.getSecondTopActivity();
                                    publishPresenter3.LIZJ().finish();
                                    if (secondTopActivity != null) {
                                        secondTopActivity.finish();
                                    }
                                    CreateAwemeResponse createAwemeResponse2 = createAwemeResponse;
                                    if (createAwemeResponse2 != null) {
                                        aweme4 = createAwemeResponse2.aweme;
                                    } else {
                                        aweme4 = null;
                                    }
                                    EventBusWrapper.post(new TeenCreationPublishSuccessEvent(aweme4, cover, false, thirdTopActivity));
                                }
                            });
                        }
                        Keva keva = C1311830k8I.LIZ;
                        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                        if (c1305620jyH.hasLogin()) {
                            curUserId = c1305620jyH.getCurUserId();
                        } else {
                            curUserId = "";
                        }
                        Keva keva2 = C1311830k8I.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("works_been_published");
                        sb4.append(curUserId);
                        keva2.storeBoolean(StringBuilderCache.release(sb4), true);
                        String creationId = model.getCreationId();
                        String str2 = publishPresenter.f12946m;
                        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("shoot_way", C722170SEi.LIZIZ);
                        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
                        eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
                        eventMapBuilderNewBuilder.appendParam("from_group_id", C722170SEi.LIZJ);
                        eventMapBuilderNewBuilder.appendParam("content_source", "shoot");
                        eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
                        eventMapBuilderNewBuilder.appendParam("is_multi_content", "0");
                        eventMapBuilderNewBuilder.appendParam("mix_type", "none");
                        eventMapBuilderNewBuilder.appendParam("music_selected_from", "original");
                        eventMapBuilderNewBuilder.appendParam("prop_id", str2);
                        eventMapBuilderNewBuilder.appendParam("tab_name", "fast_shoot");
                        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", C722170SEi.LIZ);
                        eventMapBuilderNewBuilder.appendParam("is_fast_shoot", 1);
                        eventMapBuilderNewBuilder.appendParam("prop_list", str2);
                        eventMapBuilderNewBuilder.appendParam("last_group_id", C722170SEi.LIZJ);
                        eventMapBuilderNewBuilder.appendParam("privacy_status", "private");
                        eventMapBuilderNewBuilder.appendParam("is_draft", "0");
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        c1298460jmj.onEvent("publish_finish", mapBuilder);
                        publishPresenter.getClass();
                        PublishPresenter.LJFF(null, null, true);
                        publishPresenter.getClass();
                        String str3 = C1FEX.LIZJ;
                        if (FileUtils.LIZJ(str3)) {
                            FileUtils.LJIJ(str3);
                            return;
                        }
                        return;
                    }
                    if (!(result instanceof C520050KKy)) {
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Failed message: ");
                    C520050KKy c520050KKy = (C520050KKy) result;
                    Throwable th = c520050KKy.LIZ.LIZLLL;
                    if (th != null) {
                        localizedMessage = th.getLocalizedMessage();
                    } else {
                        localizedMessage = null;
                    }
                    sb5.append(localizedMessage);
                    CrashlyticsWrapper.log(6, "PublishPresenter", StringBuilderCache.release(sb5));
                    DuxToast.showToast(publishPresenter.LIZJ(), R.string.__res_0x7f118823, R.drawable.__res_0x7f085d41);
                    VEVideoEditor vEVideoEditorSA = publishPresenter.LJ().sA();
                    if (vEVideoEditorSA != null) {
                        vEVideoEditorSA.LJJ().LJLLLL();
                    }
                    VEVideoEditor vEVideoEditorSA2 = publishPresenter.LJ().sA();
                    if (vEVideoEditorSA2 != null) {
                        vEVideoEditorSA2.LJJ().LLILLIZIL((SurfaceView) publishPresenter.LJ().wF0().getValue());
                    }
                    VEVideoEditor vEVideoEditorSA3 = publishPresenter.LJ().sA();
                    if (vEVideoEditorSA3 != null) {
                        vEVideoEditorSA3.LJJ().prepare();
                    }
                    VEVideoEditor vEVideoEditorSA4 = publishPresenter.LJ().sA();
                    if (vEVideoEditorSA4 != null) {
                        vEVideoEditorSA4.LJJ().play();
                    }
                    PublishPresenter publishPresenter4 = publishPresenter;
                    String str4 = c520050KKy.LIZ.LIZ;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(c520050KKy.LIZ.LIZJ);
                    sb6.append(": ");
                    Throwable th2 = c520050KKy.LIZ.LIZLLL;
                    if (th2 != null) {
                        localizedMessage2 = th2.getLocalizedMessage();
                    }
                    sb6.append(localizedMessage2);
                    String strRelease = StringBuilderCache.release(sb6);
                    publishPresenter4.getClass();
                    PublishPresenter.LJFF(str4, strRelease, false);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                @Deprecated(message = "请使用onStageUpdateV2")
                public void onStageUpdate(String str2, State state, PublishModel publishModel, Object obj3) {
                    PublishCallback.DefaultImpls.onStageUpdate(this, str2, state, publishModel, obj3);
                }
            }, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(DuplicateMobCloseCommentActionCreator duplicateMobCloseCommentActionCreator, DuplicateMobCloseCommentActionCreator duplicateMobCloseCommentActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = duplicateMobCloseCommentActionCreator;
        this.l0 = duplicateMobCloseCommentActionCreator2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        C2302791EyA rule = (C2302791EyA) obj2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        JSONObject jSONObject = new JSONObject();
        ((JSONArray) aLambdaS625S0200000_50.l0).put(iIntValue, jSONObject);
        return rule.LIZ((Function1) aLambdaS625S0200000_50.l1, jSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        DuplicateShowKeyboardActionCreator duplicateShowKeyboardActionCreator = (DuplicateShowKeyboardActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        duplicateShowKeyboardActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_duplicate_show_keyboard_panel", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 561));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        HighLightTargetCommentActionCreator highLightTargetCommentActionCreator = (HighLightTargetCommentActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        highLightTargetCommentActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_target_comment_not_highlight", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 562));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        KeyboardShowActionCreator keyboardShowActionCreator = (KeyboardShowActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        keyboardShowActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_keyboard_panel_not_show", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 563));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        MobClickCommentButtonActionCreator mobClickCommentButtonActionCreator = (MobClickCommentButtonActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        mobClickCommentButtonActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_mob_click_comment_button", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 564));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        MobCloseCommentActionCreator mobCloseCommentActionCreator = (MobCloseCommentActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        mobCloseCommentActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_mob_close_comment", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 565));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        MobCommentDurationActionCreator mobCommentDurationActionCreator = (MobCommentDurationActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        mobCommentDurationActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_mob_comment_duration", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 566));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        MobPostCommentActionCreator mobPostCommentActionCreator = (MobPostCommentActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        mobPostCommentActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_mob_post_comment", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 567));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        PublishCommentActionCreator publishCommentActionCreator = (PublishCommentActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        publishCommentActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_publish_comment", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 568));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String enterFrom = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        FlowerBulletCampaignView flowerBulletCampaignView = (FlowerBulletCampaignView) aLambdaS625S0200000_50.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageRefreshFinish. enterFrom:");
        sb.append(enterFrom);
        sb.append(", success:");
        sb.append(zBooleanValue);
        campaignLogger.d("FlowerXtabView", flowerBulletCampaignView.LJIJ(StringBuilderCache.release(sb)));
        ((C1FO4) aLambdaS625S0200000_50.l0).Zw(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        BuryCommentActionCreator buryCommentActionCreator = (BuryCommentActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        buryCommentActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_bury_comment_error", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 554));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        CommentInnerFlowShowActionCreator commentInnerFlowShowActionCreator = (CommentInnerFlowShowActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        commentInnerFlowShowActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_comment_inner_flow_not_show", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 555));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        CommentListShowActionCreator commentListShowActionCreator = (CommentListShowActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        commentListShowActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_comment_list_page_not_show", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 556));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        DiggCommentActionCreator diggCommentActionCreator = (DiggCommentActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        diggCommentActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_digg_comment_error", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 557));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        DuplicateMobClickCommentButtonActionCreator duplicateMobClickCommentButtonActionCreator = (DuplicateMobClickCommentButtonActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        duplicateMobClickCommentButtonActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_duplicate_mob_click_comment_button", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 558));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        DuplicateMobCloseCommentActionCreator duplicateMobCloseCommentActionCreator = (DuplicateMobCloseCommentActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        duplicateMobCloseCommentActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_duplicate_mob_close_comment", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 559));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        String key = (String) obj;
        Error error = (Error) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        DuplicateMobPostCommentActionCreator duplicateMobPostCommentActionCreator = (DuplicateMobPostCommentActionCreator) aLambdaS625S0200000_50.l1;
        HashMap map = (HashMap) aLambdaS625S0200000_50.l0;
        duplicateMobPostCommentActionCreator.getClass();
        AbstractC2304221F1d.LIZIZ(key);
        C545401xh.LIZ("detect_duplicate_mob_post_comment", key, new ALambdaS908S0100000_24(map, (HashMap<String, String>) 560));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(DuplicateMobClickCommentButtonActionCreator duplicateMobClickCommentButtonActionCreator, DuplicateMobClickCommentButtonActionCreator duplicateMobClickCommentButtonActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = duplicateMobClickCommentButtonActionCreator;
        this.l0 = duplicateMobClickCommentButtonActionCreator2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        TemplateBundle templateBundle = (TemplateBundle) obj;
        long jLongValue = ((Number) obj2).longValue();
        HunterDecodeBundleAbility hunterDecodeBundleAbility = (HunterDecodeBundleAbility) aLambdaS625S0200000_50.l1;
        if (templateBundle != null) {
            if (jLongValue != 0) {
                HunterContext hunterContext = hunterDecodeBundleAbility.c;
                if (hunterContext != null) {
                    hunterContext.LJIIIIZZ = "gecko";
                }
                HunterContext hunterContext2 = hunterDecodeBundleAbility.c;
                if (hunterContext2 != null) {
                    hunterContext2.LIZIZ(TemplateBundleSourceEnum.FROM_GECKO);
                }
            } else {
                HunterContext hunterContext3 = hunterDecodeBundleAbility.c;
                if (hunterContext3 != null) {
                    hunterContext3.LJIIIIZZ = "cdn";
                }
                HunterContext hunterContext4 = hunterDecodeBundleAbility.c;
                if (hunterContext4 != null) {
                    hunterContext4.LIZIZ(TemplateBundleSourceEnum.FROM_CDN);
                }
            }
        } else {
            templateBundle = null;
        }
        hunterDecodeBundleAbility.b = templateBundle;
        ((C786480UmR) aLambdaS625S0200000_50.l0).LIZIZ.countDown();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(DuplicateMobPostCommentActionCreator duplicateMobPostCommentActionCreator, DuplicateMobPostCommentActionCreator duplicateMobPostCommentActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = duplicateMobPostCommentActionCreator;
        this.l0 = duplicateMobPostCommentActionCreator2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS625S0200000_50 aLambdaS625S0200000_50, Object obj, Object obj2) {
        AbstractC1022140cb3 c2306831FBe;
        String strLIZLLL;
        C1791600wc7 result = (C1791600wc7) obj;
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LJ()) {
            ((Function2) aLambdaS625S0200000_50.l1).invoke(Boolean.TRUE, interfaceC1790950wb4);
        } else {
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FailType.BUBBLE_VERIFY_FAILED.getMessage());
            sb.append("\ttabId:");
            sb.append(((AbstractC1022410cbU) aLambdaS625S0200000_50.l0).LIZ);
            sb.append("\tcomponentId:");
            sb.append(((AbstractC1022410cbU) aLambdaS625S0200000_50.l0).LIZIZ);
            sb.append("\tbizId:");
            sb.append(((AbstractC1022410cbU) aLambdaS625S0200000_50.l0).LJFF);
            sb.append(" pre check");
            c1buj.LJIIIIZZ("Bubble", StringBuilderCache.release(sb));
            AbstractC1022410cbU abstractC1022410cbU = (AbstractC1022410cbU) aLambdaS625S0200000_50.l0;
            if (result.LJ()) {
                c2306831FBe = null;
            } else if (result.LIZJ()) {
                c2306831FBe = C2306841FBf.LIZLLL;
            } else if (result.LIZLLL()) {
                if (interfaceC1790950wb4 == null || (strLIZLLL = interfaceC1790950wb4.LIZLLL()) == null) {
                    strLIZLLL = "null_component";
                }
                c2306831FBe = new C2306821FBd(strLIZLLL);
            } else {
                c2306831FBe = new C2306831FBe(result.LIZIZ);
            }
            abstractC1022410cbU.LJIJJLI = c2306831FBe;
            ((Function2) aLambdaS625S0200000_50.l1).invoke(Boolean.FALSE, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(Function1 function1, Function1<? super C2302791EyA, Unit> function12, JSONArray jSONArray) {
        super(2);
        this.$t = jSONArray;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS625S0200000_50(HighLightTargetCommentActionCreator highLightTargetCommentActionCreator, HighLightTargetCommentActionCreator highLightTargetCommentActionCreator2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = highLightTargetCommentActionCreator;
        this.l0 = highLightTargetCommentActionCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS625S0200000_50(HunterDecodeBundleAbility hunterDecodeBundleAbility, C786480UmR c786480UmR, int i) {
        super(2);
        this.$t = i;
        this.l1 = hunterDecodeBundleAbility;
        this.l0 = c786480UmR;
    }
}
