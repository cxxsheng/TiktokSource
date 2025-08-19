package kotlin.jvm.internal;

import X.AbstractC1336680kmN;
import X.C098S;
import X.C0G0D;
import X.C1068880doR;
import X.C1289380jY5;
import X.C1306190jzC;
import X.C1311200k7H;
import X.C1313660kBF;
import X.C1320760kMh;
import X.C1325400kUB;
import X.C1327600kXj;
import X.C1329740kbB;
import X.C1335380kkH;
import X.C1336690kmO;
import X.C1336720kmR;
import X.C1337590knq;
import X.C1338180kon;
import X.C19358710hi;
import X.C19358810hj;
import X.C19471010zp;
import X.C1BSL;
import X.C2178201A6l;
import X.C554240Lhj;
import X.C892703Uc;
import X.InterfaceC1082190e9u;
import X.InterfaceC1313670kBG;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.anchor.OpenPlatformFeedsAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ui.ParentAcceptBindingFragment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomGoodsListPresenter;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.MusicDetailListMonitor;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailFeedViewModel;
import com.ss.android.ugc.aweme.profile.guide.flow.avatar.ProfileGuideFillFlowAvatarDialog;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.ActivityDsl;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.teen.commonfeed.model.DetailHotSpotModel;
import com.ss.android.ugc.aweme.teen.search.general.model.TeenSearchSugWordResponse;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFPlusLongPressComponent;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.tool.TrendsDetailBottomController;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.RelatedMusicAnchorStruct;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public class ALambdaS153S1100000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(InterfaceC1082190e9u interfaceC1082190e9u, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1082190e9u;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(VideoItemParams videoItemParams, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoItemParams;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(MusicDetailFragmentData musicDetailFragmentData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicDetailFragmentData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(IMomentPublishModel iMomentPublishModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMomentPublishModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(TeenSearchViewModel teenSearchViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = teenSearchViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(String str, C1313660kBF c1313660kBF, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1313660kBF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(String str, C1320760kMh c1320760kMh, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1320760kMh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(String str, C1329740kbB c1329740kbB, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1329740kbB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(String str, C1335380kkH c1335380kkH, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1335380kkH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(String str, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(String str, FeedBottomGoodsListPresenter feedBottomGoodsListPresenter, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = feedBottomGoodsListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(String str, ProfileGuideFillFlowAvatarDialog profileGuideFillFlowAvatarDialog, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = profileGuideFillFlowAvatarDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(String str, FlashMobInteractStickerViewNew flashMobInteractStickerViewNew, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = flashMobInteractStickerViewNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(String str, NewFaceStickerBean newFaceStickerBean, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = newFaceStickerBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S1100000_28(HashMap map, HashMap<String, String> map2, String str) {
        super(1);
        this.$t = str;
        this.l1 = map;
        this.s0 = map2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        MainShootBizData mainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aLambdaS153S1100000_28.l1;
        if (interactStickerStruct != null) {
            mainShoot.flashMobStickerJoinMode(interactStickerStruct);
        }
        mainShoot.setPlusIconType(aLambdaS153S1100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1327600kXj) aLambdaS153S1100000_28.l1).a.invoke(aLambdaS153S1100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        DetailHotSpotModel detailHotSpotModel = (DetailHotSpotModel) obj;
        if (detailHotSpotModel != null) {
            detailHotSpotModel.setAwemeListRequestId();
        }
        ((C1306190jzC) aLambdaS153S1100000_28.l1).LJ(aLambdaS153S1100000_28.s0, detailHotSpotModel, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        Throwable th = (Throwable) obj;
        C1306190jzC c1306190jzC = (C1306190jzC) aLambdaS153S1100000_28.l1;
        String str = aLambdaS153S1100000_28.s0;
        Intrinsics.checkNotNull(th);
        c1306190jzC.LIZJ(Math.abs(2), str, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        EventMapBuilder builder = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        builder.appendParam("all_title_show", aLambdaS153S1100000_28.s0);
        ((FeedBottomGoodsListPresenter) aLambdaS153S1100000_28.l1).LJJLIIIJLJLI(builder);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(aLambdaS153S1100000_28.s0, "uploaded_no_publish")) {
            CheckBox checkBox = ((ProfileGuideFillFlowAvatarDialog) aLambdaS153S1100000_28.l1).mStoryCheckbox;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStoryCheckbox");
                checkBox = null;
            }
            checkBox.performClick();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        StickerPropDetailState setState = (StickerPropDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.shareEnable, setState.shareClickedEvent, setState.stickerMakerEntranceClickedEvent, setState.favoriteClickedEvent, setState.favoriteStateChangedEvent, setState.currentSelectedSticker, setState.currentProfilePortraitData, setState.multiPortraitDataList, new JediPairEvent<>(TuplesKt.to(aLambdaS153S1100000_28.s0, (NewFaceStickerBean) aLambdaS153S1100000_28.l1)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        TeenSearchSugWordResponse teenSearchSugWordResponse = (TeenSearchSugWordResponse) obj;
        Integer value = ((TeenSearchViewModel) aLambdaS153S1100000_28.l1).e.getValue();
        if (value == null || value.intValue() != 3) {
            ((TeenSearchViewModel) aLambdaS153S1100000_28.l1).l.setValue(new C1311200k7H(teenSearchSugWordResponse, aLambdaS153S1100000_28.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        CommonUtilsKt.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"group_id", "page_name", "enter_method", "enter_from_button", "show_type", "page_name", "page_type", "jianying_mv_id", "jianying_mv_name", "trends_id", "trends_name", "trends_type"}), (HashMap) aLambdaS153S1100000_28.l1, creativeMobEvent, null);
        creativeMobEvent.appendParam("btn_name", aLambdaS153S1100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(aLambdaS153S1100000_28.s0);
        lightenImageRequestBuilderLoad.callerId("AbsCommonHeaderView");
        lightenImageRequestBuilderLoad.into(((C1329740kbB) aLambdaS153S1100000_28.l1).d);
        lightenImageRequestBuilderLoad.display();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.monitorService().providePerfStepMonitor().pathStart("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(491));
        final TrendsDetailBottomController trendsDetailBottomController = (TrendsDetailBottomController) aLambdaS153S1100000_28.l1;
        final String str = aLambdaS153S1100000_28.s0;
        execute.asyncService("TrendsDetail", new SimpleServiceLoadCallback() { // from class: X.0kks
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                ToolsLogUtil.d(C1337940koP.LIZIZ, "TrendsDetailBottomController:doSchemaAction onLoad");
                SmartRouter.buildRoute(trendsDetailBottomController.LIZ, str).open();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        String str;
        MainShootBizData mainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
        if (((MusicDetailFragmentData) aLambdaS153S1100000_28.l1).isShowGuideText()) {
            str = "music_cover_change";
        } else {
            str = "music_detail";
        }
        mainShoot.setMusicPublishFrom(str);
        mainShoot.setOriginVideoLength(((MusicDetailFragmentData) aLambdaS153S1100000_28.l1).getVideoLength());
        mainShoot.setTrackingParams(aLambdaS153S1100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        String realSchema = (String) obj;
        Intrinsics.checkNotNullParameter(realSchema, "realSchema");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((OpenPlatformFeedsAnchor) aLambdaS153S1100000_28.l1).x, realSchema);
        smartRouteBuildRoute.withParam("enter_from", "mv_anchor_page");
        smartRouteBuildRoute.withParam(((OpenPlatformFeedsAnchor) aLambdaS153S1100000_28.l1).LJJI());
        Uri uri = Uri.parse(aLambdaS153S1100000_28.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        smartRouteBuildRoute.withParam("server_jump_lv_schema", C1325400kUB.LJI(uri));
        Uri uri2 = Uri.parse(aLambdaS153S1100000_28.s0);
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        smartRouteBuildRoute.withParam("lv_log_extra", C1325400kUB.LJ(uri2));
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((RecordConfig) aLambdaS153S1100000_28.l1).getEnterFrom());
        creativeMobEvent.appendParam("search_params", aLambdaS153S1100000_28.s0);
        String sticker = ((RecordConfig) aLambdaS153S1100000_28.l1).getSticker();
        if (sticker == null) {
            sticker = "";
        }
        creativeMobEvent.appendParam("prop_id", sticker);
        creativeMobEvent.appendParam("shoot_way", ((RecordConfig) aLambdaS153S1100000_28.l1).getShootway());
        creativeMobEvent.appendParam("enter_method", ((RecordConfig) aLambdaS153S1100000_28.l1).getEnterMethod());
        RecordConfig recordConfig = (RecordConfig) aLambdaS153S1100000_28.l1;
        RecordPresetResource recordPresetResource = recordConfig.getRecordPresetResource();
        if (recordPresetResource != null) {
            Effect effect = recordPresetResource.getEffect();
            if (effect != null && (effectId = effect.getEffectId()) != null) {
                creativeMobEvent.appendParam("prop_id", effectId);
            }
            String effectId2 = recordPresetResource.getEffectId();
            if (effectId2 != null) {
                creativeMobEvent.appendParam("prop_id", effectId2);
            }
        }
        String creationId = recordConfig.getCreationId();
        if (creationId != null) {
            creativeMobEvent.appendParam("creation_id", creationId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        activity.setActivityVideoType(((IMomentPublishModel) aLambdaS153S1100000_28.l1).getActivityVideoType());
        activity.setActivityExtraJson(((IMomentPublishModel) aLambdaS153S1100000_28.l1).getActivityExtraJson());
        activity.setActivityMobJson(GsonProtectorUtils.toJson(new Gson(), MapsKt__MapsKt.mapOf(TuplesKt.to("is_painted", String.valueOf(((IMomentPublishModel) aLambdaS153S1100000_28.l1).isPainted())), TuplesKt.to("text_added", String.valueOf(((IMomentPublishModel) aLambdaS153S1100000_28.l1).isTextAdded())), TuplesKt.to("content_type", aLambdaS153S1100000_28.s0))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        TabRouteConfig tabRouteConfig = new TabRouteConfig("visitor_digg", "click_popup", "VisitorModeManager_sendDiggRequest_tryShowSnackBar", 0);
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility != null) {
            iMPFPageAbility.qC("USER", tabRouteConfig);
        }
        String str = aLambdaS153S1100000_28.s0;
        Aweme aweme = (Aweme) aLambdaS153S1100000_28.l1;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("like_snackbar_click", C1068880doR.LIZ(aweme, str), "com.ss.ugc.aweme.visitor.impl.mob.VisitorModeReporter", "com.ss.ugc.aweme.visitor.impl.mob.VisitorModeReporter", "mobLikeSnackBarClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        DmtTextView it = (DmtTextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(aLambdaS153S1100000_28.s0);
        it.setVisibility(0);
        it.setTypeface(Typeface.defaultFromStyle(0));
        C1320760kMh c1320760kMh = (C1320760kMh) aLambdaS153S1100000_28.l1;
        int i = c1320760kMh.p;
        if (i != 0) {
            if (i != 1) {
                it.setTextColor(C554240Lhj.LIZ("#57161823", null));
            } else {
                it.setTextColor(C554240Lhj.LIZ("#57FFFFFF", null));
            }
        } else {
            it.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1320760kMh.getQContext().context(), R.color.__res_0x7f060187));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        Fragment fragmentLJIILIIL;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS153S1100000_28.l1;
        Fragment fragmentLJJIII = null;
        if (videoItemParams != null) {
            fragmentLJIILIIL = videoItemParams.LJIILIIL();
        } else {
            fragmentLJIILIIL = null;
        }
        if (fragmentLJIILIIL != null) {
            it.appendParam("show_from", "comment_panel");
        }
        VideoItemParams videoItemParams2 = (VideoItemParams) aLambdaS153S1100000_28.l1;
        if (videoItemParams2 != null) {
            fragmentLJJIII = videoItemParams2.LJJIII();
        }
        if (fragmentLJJIII != null) {
            it.appendParam("show_from", "title_toast");
        }
        if (DetailPagePanelProxy.LJFF((VideoItemParams) aLambdaS153S1100000_28.l1)) {
            it.appendParam("show_from", "title_toast");
        }
        if (StringExtKt.isNotNullOrEmpty(aLambdaS153S1100000_28.s0) && !Intrinsics.areEqual(aLambdaS153S1100000_28.s0, "2")) {
            it.appendParam("all_title_show", aLambdaS153S1100000_28.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null) {
            ((InterfaceC1082190e9u) aLambdaS153S1100000_28.l1).onFail(2);
        } else {
            InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
            final InterfaceC1082190e9u interfaceC1082190e9u = (InterfaceC1082190e9u) aLambdaS153S1100000_28.l1;
            interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.0e9v
                @Override // X.InterfaceC19359610hr
                public final void onFollowFail(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    interfaceC1082190e9u.onFail(3);
                }

                @Override // X.InterfaceC19359610hr
                public final void onFollowSuccess(FollowStatus followStatus) {
                    Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                    interfaceC1082190e9u.onSuccess();
                }
            });
            C19358810hj c19358810hj = new C19358810hj();
            c19358810hj.LIZJ(iMUser.getUid());
            c19358810hj.LIZIZ(aLambdaS153S1100000_28.s0);
            C19358710hi c19358710hi = c19358810hj.LIZ;
            c19358710hi.LIZJ = 1;
            c19358710hi.LIZLLL = 35;
            c19358710hi.LJ = -1;
            interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        List<Aweme> items;
        IAVMobService iAVMobServiceProvideMobService;
        String str;
        IAVMonitorService iAVMonitorService;
        IAVPerformance iAVPerformanceProvideAVPerformance;
        MusicAwemeList musicAwemeList = (MusicAwemeList) obj;
        if (musicAwemeList != null && (items = musicAwemeList.getItems()) != null) {
            MusicDetailListMonitor musicDetailListMonitor = (MusicDetailListMonitor) aLambdaS153S1100000_28.l1;
            boolean zLIZLLL = C0G0D.LIZLLL(musicDetailListMonitor.LIZIZ.isHalfScreen());
            String str2 = aLambdaS153S1100000_28.s0;
            if (musicDetailListMonitor.LJFF == 1 && (iAVMonitorService = (IAVMonitorService) musicDetailListMonitor.LJI.getValue()) != null && (iAVPerformanceProvideAVPerformance = iAVMonitorService.provideAVPerformance()) != null) {
                iAVPerformanceProvideAVPerformance.step("music_detail_page", "aweme_success");
            }
            IAVMonitorService iAVMonitorService2 = (IAVMonitorService) musicDetailListMonitor.LJI.getValue();
            if (iAVMonitorService2 != null && (iAVMobServiceProvideMobService = iAVMonitorService2.provideMobService()) != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (musicDetailListMonitor.LJFF == 1) {
                    str = "music_aweme_list_refresh";
                } else {
                    str = "music_aweme_list_loadmore";
                }
                eventMapBuilderNewBuilder.appendParam("resource_type", str);
                eventMapBuilderNewBuilder.appendParam("resource_id", str2);
                eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - musicDetailListMonitor.LJ);
                eventMapBuilderNewBuilder.appendParam("status", 0);
                iAVMobServiceProvideMobService.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder.builder());
            }
            C1289380jY5.LJI("music", "list", null);
            if (musicDetailListMonitor.LJFF == 1) {
                C892703Uc.LIZ(musicDetailListMonitor.LIZ(str2), (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items), zLIZLLL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        String str;
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        Map<String, String> mobParam;
        String str2;
        Map<String, String> mobParam2;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IMemoriesService iMemoriesServiceMemoriesService = execute.memoriesService();
        String str3 = aLambdaS153S1100000_28.s0;
        C1335380kkH c1335380kkH = (C1335380kkH) aLambdaS153S1100000_28.l1;
        iMemoriesServiceMemoriesService.dataService().preloadRemoteVideo(str3);
        iMemoriesServiceMemoriesService.dataService().preloadGenericTemplate();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_type", "annual_memory");
        eventMapBuilderNewBuilder.appendParam("yearbook_flashback_cnt_case", iMemoriesServiceMemoriesService.dataService().getAnnualMemoryType(str3));
        TrendsDetailActivityPageData trendsDetailActivityPageData = c1335380kkH.LIZIZ;
        String str4 = "";
        if (trendsDetailActivityPageData == null || (mobParam2 = trendsDetailActivityPageData.getMobParam()) == null || (str = mobParam2.get("enter_method")) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrendsDetailActivityPageData trendsDetailActivityPageData2 = c1335380kkH.LIZIZ;
        if (trendsDetailActivityPageData2 != null && (mobParam = trendsDetailActivityPageData2.getMobParam()) != null && (str2 = mobParam.get("enter_from")) != null) {
            str4 = str2;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null && (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) != null) {
            iAVMobServiceProvideMobService.onEventV3("trends_page_detail_activity_show", eventMapBuilderNewBuilder.builder());
        }
        return iMemoriesServiceMemoriesService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        ApiServerException apiServerException;
        ParentAcceptBindingFragment parentAcceptBindingFragment;
        MutableLiveData<String> mutableLiveData;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            String errorMsg = aLambdaS153S1100000_28.s0;
            C1313660kBF c1313660kBF = (C1313660kBF) aLambdaS153S1100000_28.l1;
            if (apiServerException.getErrorCode() == -2) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                    errorMsg = apiServerException.getErrorMsg();
                }
                DmtToast.makeNeutralToast(applicationContext, errorMsg).show();
                InterfaceC1313670kBG interfaceC1313670kBG = c1313660kBF.LIZIZ;
                if ((interfaceC1313670kBG instanceof ParentAcceptBindingFragment) && (parentAcceptBindingFragment = (ParentAcceptBindingFragment) interfaceC1313670kBG) != null && (mutableLiveData = parentAcceptBindingFragment.h) != null) {
                    mutableLiveData.postValue("password_check_failure");
                }
            } else if (apiServerException.getErrorCode() != 2702 && apiServerException.getErrorCode() != -1) {
                InterfaceC1313670kBG interfaceC1313670kBG2 = c1313660kBF.LIZIZ;
                if (interfaceC1313670kBG2 != null) {
                    interfaceC1313670kBG2.onFailed();
                }
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), errorMsg).show();
            } else {
                InterfaceC1313670kBG interfaceC1313670kBG3 = c1313660kBF.LIZIZ;
                if (interfaceC1313670kBG3 != null) {
                    interfaceC1313670kBG3.onFailed();
                }
                Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                    errorMsg = apiServerException.getErrorMsg();
                }
                DmtToast.makeNeutralToast(applicationContext2, errorMsg).show();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        Exception exc;
        IAVMobService iAVMobServiceProvideMobService;
        String str;
        String message;
        int i;
        IAVMobService iAVMobServiceProvideMobService2;
        IAVPerformance iAVPerformanceProvideAVPerformance;
        AbstractC1336680kmN abstractC1336680kmN = (AbstractC1336680kmN) obj;
        List<Aweme> items = null;
        if (Intrinsics.areEqual(abstractC1336680kmN, C1336720kmR.LIZ)) {
            MusicDetailListMonitor musicDetailListMonitor = (MusicDetailListMonitor) aLambdaS153S1100000_28.l1;
            musicDetailListMonitor.getClass();
            musicDetailListMonitor.LJ = System.currentTimeMillis();
            MusicAwemeList value = ((MusicDetailFeedViewModel) musicDetailListMonitor.LIZLLL.getValue()).c.getValue();
            if (value != null) {
                items = value.getItems();
            }
            if (items != null && !items.isEmpty()) {
                i = 4;
            } else {
                i = 1;
            }
            musicDetailListMonitor.LJFF = i;
            if (i == 1) {
                IAVMonitorService iAVMonitorService = (IAVMonitorService) musicDetailListMonitor.LJI.getValue();
                if (iAVMonitorService != null && (iAVPerformanceProvideAVPerformance = iAVMonitorService.provideAVPerformance()) != null) {
                    iAVPerformanceProvideAVPerformance.step("music_detail_page", "aweme_start");
                }
                IAVMonitorService iAVMonitorService2 = (IAVMonitorService) musicDetailListMonitor.LJI.getValue();
                if (iAVMonitorService2 != null && (iAVMobServiceProvideMobService2 = iAVMonitorService2.provideMobService()) != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("resource_type", "music_aweme_list_refresh_start");
                    iAVMobServiceProvideMobService2.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder.builder());
                }
            }
            C1337590knq.LIZIZ(musicDetailListMonitor.LJFF, false);
        } else if (abstractC1336680kmN instanceof C1336690kmO) {
            MusicDetailListMonitor musicDetailListMonitor2 = (MusicDetailListMonitor) aLambdaS153S1100000_28.l1;
            String str2 = aLambdaS153S1100000_28.s0;
            C1336690kmO c1336690kmO = (C1336690kmO) abstractC1336680kmN;
            if (c1336690kmO != null) {
                exc = c1336690kmO.LIZ;
            } else {
                exc = null;
            }
            IAVMonitorService iAVMonitorService3 = (IAVMonitorService) musicDetailListMonitor2.LJI.getValue();
            if (iAVMonitorService3 != null && (iAVMobServiceProvideMobService = iAVMonitorService3.provideMobService()) != null) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                if (musicDetailListMonitor2.LJFF == 1) {
                    str = "music_aweme_list_refresh";
                } else {
                    str = "music_aweme_list_loadmore";
                }
                eventMapBuilderNewBuilder2.appendParam("resource_type", str);
                eventMapBuilderNewBuilder2.appendParam("resource_id", str2);
                eventMapBuilderNewBuilder2.appendParam("duration", System.currentTimeMillis() - musicDetailListMonitor2.LJ);
                if (exc != null) {
                    message = exc.getMessage();
                } else {
                    message = null;
                }
                eventMapBuilderNewBuilder2.appendParam("error_msg", message);
                eventMapBuilderNewBuilder2.appendParam("status", 1);
                iAVMobServiceProvideMobService.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder2.builder());
            }
            C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "music", "list", null);
            if (musicDetailListMonitor2.LJFF == 1) {
                C892703Uc.LIZ(musicDetailListMonitor2.LIZ(str2), null, C098S.LIZIZ(musicDetailListMonitor2.LIZIZ.isHalfScreen()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS153S1100000_28 aLambdaS153S1100000_28, Object obj) {
        int iIntValue;
        String str;
        int i;
        String strLIZIZ;
        String str2;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        Aweme aweme;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct2;
        Music music;
        Object objValueOf;
        String string;
        String string2;
        String authorUid;
        String mid;
        String songId;
        RelatedMusicAnchorStruct relatedMusicAnchorStruct;
        String str3;
        String strLIZJ;
        String strLJ;
        String strLIZLLL;
        String strLIZIZ2;
        String str4;
        String stickerIDs;
        List listSplit$default;
        String str5;
        AwemeAigcStruct awemeAigcStruct;
        String aid;
        String str6;
        Music music2;
        MatchedSongStruct matchedSongStructValid;
        Music music3;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct3;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct4;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct5;
        List<TrendsInfo> list;
        TrendsInfo trendsInfo;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        Integer num;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str7 = aLambdaS153S1100000_28.s0;
        if (str7 != null && str7.length() > 0) {
            it.appendParam("previous_page", aLambdaS153S1100000_28.s0);
        }
        it.appendParam("enter_method", "flash_mob_sticker");
        Aweme aweme2 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme2 != null && (num = aweme2.isMultiContent) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        it.appendParam("is_multi_content", iIntValue);
        FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
        InteractStickerStruct data = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getData();
        Integer numValueOf = null;
        if (data != null && (flashMobInfoStruct2 = data.flashMobInfo) != null) {
            str = flashMobInfoStruct2.typeExtra;
        } else {
            str = null;
        }
        ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getClass();
        flashMobUtils.getClass();
        it.appendParam("detail_entrance_text", FlashMobUtils.LJIIL(str, null));
        InteractStickerStruct data2 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getData();
        if (data2 != null && (flashMobInfoStruct = data2.flashMobInfo) != null) {
            i = flashMobInfoStruct.type;
        } else {
            i = 0;
        }
        it.appendParam("flash_mob_type", i);
        Aweme aweme3 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme3 != null && (list = aweme3.trendsInfos) != null && (trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            it.appendParam("trends_id", trendsInfo.id);
            it.appendParam("trends_name", trendsInfo.title);
        }
        String strLIZJ2 = C1338180kon.LIZIZ.LIZJ(((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme());
        it.appendParam("trends_type", strLIZJ2);
        it.appendParam("item_trends_type", strLIZJ2);
        Aweme aweme4 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme4 != null) {
            strLIZIZ = AwemeMaterialUtil.LIZIZ(aweme4);
        } else {
            strLIZIZ = null;
        }
        it.appendParam("item_sucai_type", strLIZIZ);
        String queryParameter = "";
        if (((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme() == null) {
            str2 = "";
        } else {
            Aweme aweme5 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
            if (aweme5 != null && (music = aweme5.getMusic()) != null && music.musicDiversion != null) {
                str2 = "qishui";
            } else {
                Aweme aweme6 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
                if (aweme6 == null || (unifiedMusicGroupStruct = aweme6.unifiedMusicGroup) == null || Long.valueOf(unifiedMusicGroupStruct.songId) == null || ((aweme = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme()) != null && (unifiedMusicGroupStruct2 = aweme.unifiedMusicGroup) != null && unifiedMusicGroupStruct2.songId == 0)) {
                    str2 = "ugc";
                } else {
                    str2 = "meta_song";
                }
            }
        }
        it.appendParam("music_type", str2);
        Aweme aweme7 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme7 == null || (unifiedMusicGroupStruct5 = aweme7.unifiedMusicGroup) == null) {
            objValueOf = "";
        } else {
            objValueOf = Long.valueOf(unifiedMusicGroupStruct5.ugId);
        }
        it.appendParam("ugid", objValueOf.toString());
        Aweme aweme8 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme8 != null && (unifiedMusicGroupStruct4 = aweme8.unifiedMusicGroup) != null) {
            string = Long.valueOf(unifiedMusicGroupStruct4.majorUgId).toString();
        } else {
            string = null;
        }
        it.appendParam("major_ug_id", string);
        Aweme aweme9 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme9 != null && (unifiedMusicGroupStruct3 = aweme9.unifiedMusicGroup) != null) {
            string2 = Long.valueOf(unifiedMusicGroupStruct3.minorUgId).toString();
        } else {
            string2 = null;
        }
        it.appendParam("minor_ug_id", string2);
        Aweme aweme10 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme10 != null) {
            authorUid = aweme10.getAuthorUid();
        } else {
            authorUid = null;
        }
        it.appendParam("author_id", authorUid);
        Aweme aweme11 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme11 != null && (music3 = aweme11.getMusic()) != null) {
            mid = music3.getMid();
        } else {
            mid = null;
        }
        it.appendParam("music_id", mid);
        Aweme aweme12 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme12 == null || (music2 = aweme12.getMusic()) == null || (matchedSongStructValid = music2.getMatchedSongStructValid()) == null || (songId = matchedSongStructValid.getSongId()) == null) {
            Aweme aweme13 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
            if (aweme13 != null && (relatedMusicAnchorStruct = aweme13.relatedMusicAnchor) != null && (str3 = relatedMusicAnchorStruct.schemaUrl) != null) {
                try {
                    queryParameter = Uri.parse(str3).getQueryParameter("meta_song_id");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla.FlashMobInteractStickerViewNew$setupClickListener$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            songId = queryParameter;
        }
        it.appendParam("meta_song_id", songId);
        Aweme aweme14 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme14 != null) {
            strLIZJ = AwemeUtilKt.LIZJ(aweme14);
        } else {
            strLIZJ = null;
        }
        it.appendParamIfNotEmpty("mv_id", strLIZJ);
        Aweme aweme15 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme15 != null) {
            strLJ = AwemeUtilKt.LJ(aweme15);
        } else {
            strLJ = null;
        }
        it.appendParamIfNotEmpty("mv_type", strLJ);
        Aweme aweme16 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme16 != null) {
            strLIZLLL = AwemeUtilKt.LIZLLL(aweme16);
        } else {
            strLIZLLL = null;
        }
        it.appendParamIfNotEmpty("mv_provider", strLIZLLL);
        Aweme aweme17 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme17 != null) {
            strLIZIZ2 = AwemeUtilKt.LIZIZ(aweme17);
        } else {
            strLIZIZ2 = null;
        }
        it.appendParamIfNotEmpty("mv_ability", strLIZIZ2);
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        Aweme aweme18 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme18 != null) {
            str4 = aweme18.duetOriginItemId;
        } else {
            str4 = null;
        }
        if (loaderUtil.isNotNullOrEmpty(str4)) {
            Aweme aweme19 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
            if (aweme19 != null) {
                aid = aweme19.getAid();
            } else {
                aid = null;
            }
            it.appendParam("duet_group_id", aid);
            Aweme aweme20 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
            if (aweme20 != null) {
                str6 = aweme20.duetOriginItemId;
            } else {
                str6 = null;
            }
            it.appendParam("duet_original_group_id", str6);
        }
        Aweme aweme21 = ((FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1).getAweme();
        if (aweme21 != null && (stickerIDs = aweme21.getStickerIDs()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickerIDs, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (str5 = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default)) != null) {
            FlashMobInteractStickerViewNew flashMobInteractStickerViewNew = (FlashMobInteractStickerViewNew) aLambdaS153S1100000_28.l1;
            it.appendParam("prop_id", str5);
            Aweme aweme22 = flashMobInteractStickerViewNew.getAweme();
            if (aweme22 != null && (awemeAigcStruct = aweme22.aigcInfo) != null) {
                numValueOf = Integer.valueOf(awemeAigcStruct.isStickerAigc);
            }
            it.appendParam("is_sticker_aigc", numValueOf);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0224  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$20(kotlin.jvm.internal.ALambdaS153S1100000_28 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS153S1100000_28.invoke$20(kotlin.jvm.internal.ALambdaS153S1100000_28, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(TrendsDetailBottomController trendsDetailBottomController, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = trendsDetailBottomController;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(MPFPlusLongPressComponent mPFPlusLongPressComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = mPFPlusLongPressComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(MusicDetailListMonitor musicDetailListMonitor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicDetailListMonitor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(C1327600kXj c1327600kXj, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1327600kXj;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(C1306190jzC c1306190jzC, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1306190jzC;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(RecordConfig recordConfig, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordConfig;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(InteractStickerStruct interactStickerStruct, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interactStickerStruct;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1100000_28(OpenPlatformFeedsAnchor openPlatformFeedsAnchor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = openPlatformFeedsAnchor;
        this.s0 = str;
    }
}
