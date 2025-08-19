package kotlin.jvm.internal;

import X.C0WF5;
import X.C1369910ldy;
import X.C1371740lgv;
import X.C1372030lhO;
import X.C1376810lp6;
import X.C1376850lpA;
import X.C1381980lxR;
import X.C1383010lz6;
import X.C1383320lzb;
import X.C1383350lze;
import X.C1399130mP6;
import X.C1401410mSm;
import X.C1401420mSn;
import X.C1403050mVQ;
import X.C1406460mav;
import X.C1406470maw;
import X.C1406500maz;
import X.C1406650mbE;
import X.C1656760t6d;
import X.C430810Go8;
import X.InterfaceC1379550ltW;
import X.InterfaceC1394640mHr;
import X.InterfaceC1400690mRc;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.view.tab.TabSelectorView;
import com.bytedance.creativex.litecam.effect.composer.LiteCamComposerInfo;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayController;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveProgressView;
import com.ss.android.ugc.aweme.closefriends.moment.presenter.NotSeeHimPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment;
import com.ss.android.ugc.aweme.im.face2face.group.api.F2fCommandVerifyResponse;
import com.ss.android.ugc.aweme.im.face2face.group.api.F2fGroupApi;
import com.ss.android.ugc.aweme.im.face2face.group.api.F2fGroupApiRepo;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fGroupCreateLocationViewModel;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.memories.component.bottom.MemoriesBottomUIScene;
import com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.ClickFrom;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesPublishSettings;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentSettingEnterParam;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.BottomBtnPresenter;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelState;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.logic.FilterAbilityComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import com.ss.ugc.aweme.creative.component.AbsInfiniFilterDataComponent;
import com.ss.ugc.aweme.pixelplastic.ApplyTemplateVeDiffInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS154S1100000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(InterfaceC1379550ltW interfaceC1379550ltW, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1379550ltW;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(InterfaceC1394640mHr interfaceC1394640mHr, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1394640mHr;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(TabSelectorView tabSelectorView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = tabSelectorView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(F2fGroupCreateFragment f2fGroupCreateFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = f2fGroupCreateFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(PaymentInfoSettingActivity paymentInfoSettingActivity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = paymentInfoSettingActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(BottomBtnPresenter bottomBtnPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = bottomBtnPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(RecordBeautyBuriedManager recordBeautyBuriedManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordBeautyBuriedManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = newInfiniSubtitleViewComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(String str, C1383010lz6 c1383010lz6, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1383010lz6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(String str, C1401410mSm c1401410mSm, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1401410mSm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(String str, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(String str, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(String str, LaunchConfig launchConfig, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = launchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(String str, GenericTemplateCategory genericTemplateCategory, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = genericTemplateCategory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(String str, TemplateRequestModel templateRequestModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = templateRequestModel;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        ((Number) obj).intValue();
        ((TabSelectorView) aLambdaS154S1100000_29.l1).setSelect(aLambdaS154S1100000_29.s0);
        ((TabSelectorView) aLambdaS154S1100000_29.l1).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        InfiniFilterData it = (InfiniFilterData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FilterAbilityComponent filterAbilityComponent = (FilterAbilityComponent) aLambdaS154S1100000_29.l1;
        ALambdaS80S1000000_29 aLambdaS80S1000000_29 = new ALambdaS80S1000000_29(aLambdaS154S1100000_29.s0, 9);
        filterAbilityComponent.getClass();
        return AbsInfiniFilterDataComponent.u0(it, aLambdaS80S1000000_29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        FragmentActivity fragmentActivity;
        C1401420mSn.LIZJ.remove(aLambdaS154S1100000_29.s0);
        C1401410mSm c1401410mSm = (C1401410mSm) aLambdaS154S1100000_29.l1;
        if (c1401410mSm != null) {
            fragmentActivity = c1401410mSm.LIZLLL;
        } else {
            fragmentActivity = null;
        }
        DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f116154).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strDecrypt = ((InterfaceC1394640mHr) aLambdaS154S1100000_29.l1).decrypt(it, aLambdaS154S1100000_29.s0);
        if (strDecrypt == null) {
            return "";
        }
        return strDecrypt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        NotSeeHimPresenter.LIZIZ.remove(aLambdaS154S1100000_29.s0);
        DmtToast.makeNeutralToast((FragmentActivity) aLambdaS154S1100000_29.l1, R.string.__res_0x7f116154).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        C1381980lxR c1381980lxR = (C1381980lxR) aLambdaS154S1100000_29.l1;
        String str = ((LiteCamComposerInfo) obj).a;
        c1381980lxR.getClass();
        String strLIZIZ = C1381980lxR.LIZIZ(str);
        C1381980lxR c1381980lxR2 = (C1381980lxR) aLambdaS154S1100000_29.l1;
        String str2 = aLambdaS154S1100000_29.s0;
        c1381980lxR2.getClass();
        return Boolean.valueOf(Intrinsics.areEqual(C1381980lxR.LIZIZ(str2), strLIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        String strLJJIIZI;
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS154S1100000_29.s0);
        LaunchConfig launchConfig = (LaunchConfig) aLambdaS154S1100000_29.l1;
        List<MemoriesThemeVideoServerInfo> themeVideoInfo = null;
        if (launchConfig != null) {
            strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig);
        } else {
            strLJJIIZI = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
        LaunchConfig launchConfig2 = (LaunchConfig) aLambdaS154S1100000_29.l1;
        if (launchConfig2 != null) {
            themeVideoInfo = launchConfig2.getThemeVideoInfo();
        }
        if (themeVideoInfo != null && !themeVideoInfo.isEmpty()) {
            i = 0;
        } else {
            i = 1;
        }
        creativeMobEvent.appendParam("has_memories_recall", 1 ^ i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS154S1100000_29.s0);
        creativeMobEvent.appendParam("typo_word", ((C1383010lz6) aLambdaS154S1100000_29.l1).LIZ);
        creativeMobEvent.appendParam("cue_word", ((C1383010lz6) aLambdaS154S1100000_29.l1).LIZIZ);
        creativeMobEvent.appendParam("page", "publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        EditStickerPanelState setState = (EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.stickerViewVisibleEvent, new JediPairEvent<>(TuplesKt.to((Effect) aLambdaS154S1100000_29.l1, aLambdaS154S1100000_29.s0)), setState.locationErrorEvent, setState.temperatureErrorEvent, setState.launchChooseImageActivityEvent, setState.launchSearchPanel, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = C430810Go8.LIZ(((RecordBeautyBuriedManager) aLambdaS154S1100000_29.l1).LIZ);
        eventMapBuilderLIZ.appendParam("tab_name", aLambdaS154S1100000_29.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        C1369910ldy buildInfiniFilterData = (C1369910ldy) obj;
        Intrinsics.checkNotNullParameter(buildInfiniFilterData, "$this$buildInfiniFilterData");
        List<FilterModel> list = buildInfiniFilterData.LIZIZ;
        String str = aLambdaS154S1100000_29.s0;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((FilterModel) next).getSlotId(), str)) {
                if (next != null) {
                    buildInfiniFilterData.LIZIZ.remove(next);
                }
            }
        }
        buildInfiniFilterData.LIZIZ.add((FilterModel) aLambdaS154S1100000_29.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DataInfos dataInfos = new DataInfos(0L, false, CollectionsKt___CollectionsKt.toMutableList((Collection) it));
        Map<String, GenericTemplatePanelData> map = AppCoverGenericTemplateService.LJI;
        GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) ((LinkedHashMap) map).get(aLambdaS154S1100000_29.s0);
        if (genericTemplatePanelData != null) {
            genericTemplatePanelData.setDefault_data(dataInfos);
        }
        ((GenericTemplateCategory) aLambdaS154S1100000_29.l1).setData_infos(dataInfos);
        return Observable.just(((LinkedHashMap) map).get(aLambdaS154S1100000_29.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        String str = aLambdaS154S1100000_29.s0;
        String aid = ((Aweme) aLambdaS154S1100000_29.l1).getAid();
        if (aid == null) {
            aid = "";
        }
        C1656760t6d c1656760t6d = new C1656760t6d(str, aid, iIntValue);
        c1656760t6d.LJFF = true;
        EventBusWrapper.post(c1656760t6d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashMap<String, String> map = ((BottomBtnPresenter) aLambdaS154S1100000_29.l1).LLJL().j;
        if (map != null) {
            creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        creativeMobEvent.appendParam("page_name", "trytime_page");
        int i = C1383320lzb.LIZ[((BottomBtnPresenter) aLambdaS154S1100000_29.l1).LLJL().r.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "close";
            } else {
                str = "customize";
            }
        } else {
            str = "recommend";
        }
        creativeMobEvent.appendParam("content_type", str);
        creativeMobEvent.appendParam("button_name", aLambdaS154S1100000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashMap<String, String> map = ((BottomBtnPresenter) aLambdaS154S1100000_29.l1).LLJL().j;
        if (map != null) {
            creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        creativeMobEvent.appendParam("page_name", "trytime_page");
        creativeMobEvent.appendParam("enter_from", "trying_page");
        creativeMobEvent.appendParam("previous_page", "improve_payment_infor_page");
        int i = C1383350lze.LIZ[((BottomBtnPresenter) aLambdaS154S1100000_29.l1).LLJL().r.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "close";
            } else {
                str = "customize";
            }
        } else {
            str = "recommend";
        }
        creativeMobEvent.appendParam("content_type", str);
        creativeMobEvent.appendParam("group_id", ((BottomBtnPresenter) aLambdaS154S1100000_29.l1).LLJL().C);
        creativeMobEvent.appendParam("button_type", aLambdaS154S1100000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(new C1371740lgv(((NewInfiniSubtitleViewComponent) aLambdaS154S1100000_29.l1).E, ((NewInfiniSubtitleViewComponent) aLambdaS154S1100000_29.l1).N0(), aLambdaS154S1100000_29.s0)), null, null, false, false, 0, 33030143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        double longitude;
        LocationResult it = (LocationResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        F2fGroupCreateFragment f2fGroupCreateFragment = (F2fGroupCreateFragment) aLambdaS154S1100000_29.l1;
        String command = aLambdaS154S1100000_29.s0;
        F2fGroupCreateLocationViewModel f2fGroupCreateLocationViewModelUV = f2fGroupCreateFragment.uV();
        String groupId = f2fGroupCreateFragment.vV().getGroupId();
        f2fGroupCreateLocationViewModelUV.getClass();
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        LocationResult locationResultZk1 = f2fGroupCreateLocationViewModelUV.Zk1();
        C1376810lp6 c1376810lp6 = new C1376810lp6(0);
        double latitude = 0.0d;
        if (locationResultZk1 != null) {
            longitude = locationResultZk1.getLongitude();
        } else {
            longitude = 0.0d;
        }
        c1376810lp6.LIZ = longitude;
        if (locationResultZk1 != null) {
            latitude = locationResultZk1.getLatitude();
        }
        c1376810lp6.LIZIZ = latitude;
        c1376810lp6.LIZJ = command;
        c1376810lp6.LIZLLL = groupId;
        C1376850lpA c1376850lpA = f2fGroupCreateFragment.j;
        if (c1376850lpA != null) {
            c1376850lpA.LIZJ("command_verify");
        }
        Observable<F2fCommandVerifyResponse> observableSubscribeOn = ((F2fGroupApi) F2fGroupApiRepo.LIZ.getValue()).verifyCommand(c1376810lp6.LIZ()).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        int i;
        HashMap<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PaymentSettingEnterParam paymentSettingEnterParam = ((PaymentInfoSettingActivity) aLambdaS154S1100000_29.l1).e;
        if (paymentSettingEnterParam != null && (map = paymentSettingEnterParam.r) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        creativeMobEvent.appendParam("is_title_change", ((PaymentInfoSettingActivity) aLambdaS154S1100000_29.l1).q4() ? 1 : 0);
        creativeMobEvent.appendParam("is_cover_change", ((PaymentInfoSettingActivity) aLambdaS154S1100000_29.l1).h);
        if (((PaymentInfoSettingActivity) aLambdaS154S1100000_29.l1).j4().o > 0) {
            i = ((PaymentInfoSettingActivity) aLambdaS154S1100000_29.l1).j4().o / 1000;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("try_time", i);
        creativeMobEvent.appendParam("price", ((PaymentInfoSettingActivity) aLambdaS154S1100000_29.l1).j4().f);
        creativeMobEvent.appendParam("button_name", aLambdaS154S1100000_29.s0);
        creativeMobEvent.appendParam("is_actively_check", ((PaymentInfoSettingActivity) aLambdaS154S1100000_29.l1).f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        InterfaceC1400690mRc interfaceC1400690mRc;
        C1406650mbE c1406650mbE;
        AudioPlayController audioPlayController;
        Aweme input = (Aweme) obj;
        Intrinsics.checkNotNull(input);
        Intrinsics.checkNotNullParameter(input, "input");
        List listLIZJ = C1403050mVQ.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(input));
        C1406470maw c1406470maw = null;
        if (listLIZJ != null) {
            interfaceC1400690mRc = (InterfaceC1400690mRc) CollectionsKt___CollectionsKt.firstOrNull(listLIZJ);
        } else {
            interfaceC1400690mRc = null;
        }
        if ((interfaceC1400690mRc instanceof C1406650mbE) && (c1406650mbE = (C1406650mbE) interfaceC1400690mRc) != null) {
            ((C1406460mav) aLambdaS154S1100000_29.l1).g = c1406650mbE;
            Aweme aweme = c1406650mbE.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observe success and bind audioContext aid = ");
            sb.append(aLambdaS154S1100000_29.s0);
            ALog.d("MomentAudioBubbleWidget", StringBuilderCache.release(sb));
            C1406460mav c1406460mav = (C1406460mav) aLambdaS154S1100000_29.l1;
            C1406500maz c1406500maz = c1406460mav.c;
            if (c1406500maz != null) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                audioPlayController = c1406500maz.LIZIZ;
                audioPlayController.LIZLLL(aweme);
                audioPlayController.LIZJ(c1406500maz.LIZJ);
            } else {
                audioPlayController = null;
            }
            c1406460mav.e = audioPlayController;
            C1406460mav c1406460mav2 = (C1406460mav) aLambdaS154S1100000_29.l1;
            AudioPlayController audioPlayController2 = c1406460mav2.e;
            if (audioPlayController2 != null) {
                audioPlayController2.LIZJ(c1406460mav2.k);
            }
            C1406470maw c1406470mawLIZIZ = ((C1406460mav) aLambdaS154S1100000_29.l1).LIZIZ(c1406650mbE);
            if (c1406470mawLIZIZ != null) {
                C1406460mav c1406460mav3 = (C1406460mav) aLambdaS154S1100000_29.l1;
                AudioWaveProgressView audioWaveProgressView = c1406470mawLIZIZ.LIZIZ;
                if (audioWaveProgressView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(audioWaveProgressView, new C0WF5(c1406460mav3.e));
                }
                c1406470maw = c1406470mawLIZIZ;
            }
            C1406460mav c1406460mav4 = (C1406460mav) aLambdaS154S1100000_29.l1;
            C1399130mP6 c1399130mP6 = c1406460mav4.d;
            if (c1399130mP6 != null) {
                c1399130mP6.a = c1406470maw;
                c1399130mP6.b = c1406460mav4.e;
                c1399130mP6.Yk1();
            }
            AudioPlayController audioPlayController3 = ((C1406460mav) aLambdaS154S1100000_29.l1).e;
            if (audioPlayController3 != null) {
                audioPlayController3.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        String strLJJIIZI;
        int i;
        Mob mob;
        String activityTitle;
        List<MemoriesThemeVideoServerInfo> themeVideoInfo;
        Mob mob2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS154S1100000_29.s0);
        LaunchConfig launchConfig = (LaunchConfig) aLambdaS154S1100000_29.l1;
        String enterMethod = null;
        if (launchConfig != null) {
            strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig);
        } else {
            strLJJIIZI = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
        LaunchConfig launchConfig2 = (LaunchConfig) aLambdaS154S1100000_29.l1;
        if (launchConfig2 != null && (mob2 = launchConfig2.getMob()) != null) {
            enterMethod = mob2.getEnterMethod();
        }
        creativeMobEvent.appendParam("enter_method", enterMethod);
        int i2 = 0;
        if (!Intrinsics.areEqual(aLambdaS154S1100000_29.s0, "message") && !Intrinsics.areEqual(aLambdaS154S1100000_29.s0, "private_tab")) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_own_photo", i);
        creativeMobEvent.appendParam("is_new_agreement", 1);
        LaunchConfig launchConfig3 = (LaunchConfig) aLambdaS154S1100000_29.l1;
        if (launchConfig3 == null || (themeVideoInfo = launchConfig3.getThemeVideoInfo()) == null || themeVideoInfo.isEmpty()) {
            i2 = 1;
        }
        creativeMobEvent.appendParam("has_memories_recall", i2 ^ 1);
        LaunchConfig launchConfig4 = (LaunchConfig) aLambdaS154S1100000_29.l1;
        if (launchConfig4 != null && (mob = launchConfig4.getMob()) != null && (activityTitle = mob.getActivityTitle()) != null) {
            creativeMobEvent.appendParam("activity_title", activityTitle);
        }
        creativeMobEvent.appendParam("story_category", "memories");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        String str;
        String fromParentId;
        Integer numIsGrootNew;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("scene_id", 1002);
        creativeMobEvent.appendParam("creation_id", ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shoot_enter_from", ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("draft_id", ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().getEditReportModel().getDraftId());
        if (((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().LJIIIIZZ()) {
            creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        } else {
            if (((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().LJIIJ()) {
                str = "cover_editor_page";
            } else {
                str = "video_edit_page";
            }
            creativeMobEvent.appendParam("enter_from", str);
        }
        creativeMobEvent.appendParam("content_type", ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().getEditReportModel().getContentType());
        creativeMobEvent.appendParam("content_source", ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("is_multi_content", ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().LIZ());
        creativeMobEvent.appendParam("content_type", ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().getContentType());
        creativeMobEvent.appendParam(((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().LJIIJJI().LIZ(false).builder());
        EditReportModel editReportModel = ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().getEditReportModel();
        Intrinsics.checkNotNullParameter(editReportModel, "<this>");
        if (Intrinsics.areEqual(editReportModel.getShootWay(), "shopping_comment")) {
            creativeMobEvent.appendParam("is_commerce_comment", 1);
        }
        creativeMobEvent.appendParam("enter_method", aLambdaS154S1100000_29.s0);
        GrootStickerModel grootStickerModelJf = ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().jf();
        Integer numIsGrootToastShow = null;
        if (grootStickerModelJf != null) {
            fromParentId = grootStickerModelJf.getFromParentId();
        } else {
            fromParentId = null;
        }
        creativeMobEvent.appendParam("from_parent_id", fromParentId);
        GrootStickerModel grootStickerModelJf2 = ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().jf();
        if (grootStickerModelJf2 != null) {
            numIsGrootNew = grootStickerModelJf2.isGrootNew();
        } else {
            numIsGrootNew = null;
        }
        creativeMobEvent.appendParam("is_groot_new", numIsGrootNew);
        GrootStickerModel grootStickerModelJf3 = ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().jf();
        if (grootStickerModelJf3 != null) {
            numIsGrootToastShow = grootStickerModelJf3.isGrootToastShow();
        }
        creativeMobEvent.appendParam("is_groot_toast_show", numIsGrootToastShow);
        creativeMobEvent.appendParam(((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().LJFF().builder());
        creativeMobEvent.appendParam(((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().LJIIJJI().LIZIZ().builder());
        if (((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().of()) {
            creativeMobEvent.appendParam("fast_share_enter_source", "caption");
        }
        ((StickerPanelMobComponent) aLambdaS154S1100000_29.l1).getDataProvider().LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$22(kotlin.jvm.internal.ALambdaS154S1100000_29 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelResp r8 = (com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelResp) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.getStatus_code()
            if (r0 != 0) goto Lf7
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData r0 = r8.getData()
            r3 = 0
            if (r0 == 0) goto Lf4
            com.ss.android.ugc.aweme.sticker.repository.params.DataInfos r0 = r0.getDefault_data()
            if (r0 == 0) goto Lf4
            java.util.List r0 = r0.getTemplate_list()
        L1e:
            r6 = 0
            r2 = 1
            if (r0 == 0) goto L72
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L72
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData> r2 = com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService.LJI
            java.lang.String r1 = r7.s0
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData r0 = r8.getData()
            r2.put(r1, r0)
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData r0 = r8.getData()
            if (r0 == 0) goto L67
            java.util.List r0 = r0.getCategories()
            if (r0 == 0) goto L67
            java.util.Iterator r2 = r0.iterator()
        L43:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory r0 = (com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory) r0
            boolean r0 = r0.is_default()
            if (r0 == 0) goto L43
        L56:
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory r1 = (com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory) r1
            if (r1 == 0) goto L67
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData r0 = r8.getData()
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.sticker.repository.params.DataInfos r3 = r0.getDefault_data()
        L64:
            r1.setData_infos(r3)
        L67:
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData r0 = r8.getData()
            io.reactivex.Observable r3 = io.reactivex.Observable.just(r0)
        L6f:
            return r3
        L70:
            r1 = r3
            goto L56
        L72:
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData> r4 = com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService.LJI
            java.lang.String r1 = r7.s0
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData r0 = r8.getData()
            r4.put(r1, r0)
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData r0 = r8.getData()
            if (r0 == 0) goto La4
            java.util.List r0 = r0.getCategories()
            if (r0 == 0) goto La4
            java.util.Iterator r1 = r0.iterator()
        L8d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lf2
            java.lang.Object r4 = r1.next()
            r0 = r4
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory r0 = (com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory) r0
            boolean r0 = r0.is_default()
            if (r0 == 0) goto L8d
        La0:
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory r4 = (com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory) r4
            if (r4 != 0) goto Lb8
        La4:
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData r0 = r8.getData()
            if (r0 == 0) goto L6f
            java.util.List r0 = r0.getCategories()
            if (r0 == 0) goto L6f
            java.lang.Object r4 = kotlin.collections.CollectionsKt.first(r0)
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory r4 = (com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory) r4
            if (r4 == 0) goto L6f
        Lb8:
            java.lang.Object r3 = r7.l1
            com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel r3 = (com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel) r3
            java.lang.String r5 = r7.s0
            java.lang.Long[] r2 = new java.lang.Long[r2]
            long r0 = r4.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2[r6] = r0
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r2)
            java.lang.String r0 = r0.toString()
            r3.setCategoryIds(r0)
            com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService r2 = com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService.LIZ
            long r0 = r4.getId()
            io.reactivex.Observable r3 = r2.LJIJI(r0, r3)
            kotlin.jvm.internal.ALambdaS154S1100000_29 r2 = new kotlin.jvm.internal.ALambdaS154S1100000_29
            r0 = 21
            r2.<init>(r5, r4, r0)
            Y.AFunctionS462S0100000_29 r1 = new Y.AFunctionS462S0100000_29
            r0 = 24
            r1.<init>(r2, r0)
            io.reactivex.Observable r3 = r3.flatMap(r1)
            return r3
        Lf2:
            r4 = r3
            goto La0
        Lf4:
            r0 = r3
            goto L1e
        Lf7:
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r1 = new com.ss.android.ugc.aweme.base.api.exceptions.ApiException
            int r0 = r8.getStatus_code()
            r1.<init>(r0)
            io.reactivex.Observable r3 = io.reactivex.Observable.error(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS154S1100000_29.invoke$22(kotlin.jvm.internal.ALambdaS154S1100000_29, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        String str;
        String fromParentId;
        Integer numIsGrootNew;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("scene_id", 1002);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shoot_enter_from", ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("draft_id", ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).getEditReportModel().getDraftId());
        if (((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).LJIIIIZZ()) {
            creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        } else {
            if (((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).LJIIJ()) {
                str = "cover_editor_page";
            } else {
                str = "video_edit_page";
            }
            creativeMobEvent.appendParam("enter_from", str);
        }
        creativeMobEvent.appendParam("content_type", ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).getEditReportModel().getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("is_multi_content", ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).LIZ());
        creativeMobEvent.appendParam("content_type", ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).getContentType());
        creativeMobEvent.appendParam(((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).LJIIJJI().LIZ(false).builder());
        EditReportModel editReportModel = ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).getEditReportModel();
        Intrinsics.checkNotNullParameter(editReportModel, "<this>");
        if (Intrinsics.areEqual(editReportModel.getShootWay(), "shopping_comment")) {
            creativeMobEvent.appendParam("is_commerce_comment", 1);
        }
        creativeMobEvent.appendParam("enter_method", aLambdaS154S1100000_29.s0);
        GrootStickerModel grootStickerModelJf = ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).jf();
        Integer numIsGrootToastShow = null;
        if (grootStickerModelJf != null) {
            fromParentId = grootStickerModelJf.getFromParentId();
        } else {
            fromParentId = null;
        }
        creativeMobEvent.appendParam("from_parent_id", fromParentId);
        GrootStickerModel grootStickerModelJf2 = ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).jf();
        if (grootStickerModelJf2 != null) {
            numIsGrootNew = grootStickerModelJf2.isGrootNew();
        } else {
            numIsGrootNew = null;
        }
        creativeMobEvent.appendParam("is_groot_new", numIsGrootNew);
        GrootStickerModel grootStickerModelJf3 = ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).jf();
        if (grootStickerModelJf3 != null) {
            numIsGrootToastShow = grootStickerModelJf3.isGrootToastShow();
        }
        creativeMobEvent.appendParam("is_groot_toast_show", numIsGrootToastShow);
        creativeMobEvent.appendParam(((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).LJFF().builder());
        creativeMobEvent.appendParam(((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).LJIIJJI().LIZIZ().builder());
        if (((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).of()) {
            creativeMobEvent.appendParam("fast_share_enter_source", "caption");
        }
        ((InterfaceC1379550ltW) aLambdaS154S1100000_29.l1).LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        String nleString;
        AVMusic aVMusicInvoke;
        MemoriesPublishSettings settings = (MemoriesPublishSettings) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setSilentPublish(false);
        settings.setEnterEditMethod(ClickFrom.ENTER_FROM_CLICK_PLAYER_PUBLISH);
        List<ApplyTemplateVeDiffInfo> mutableList = null;
        if (ToolThemeVideoSupportTemplate.LIZ()) {
            nleString = ((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LIZJ.invoke().getData().getNleString();
        } else {
            nleString = null;
        }
        settings.setNleString(nleString);
        if (ToolThemeVideoSupportTemplate.LIZIZ() && ((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LIZJ.invoke().getData().getUuid().length() > 0) {
            aVMusicInvoke = ((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LIZLLL.invoke(((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LIZJ.invoke().getData().getUuid());
        } else {
            aVMusicInvoke = null;
        }
        settings.setMusic(aVMusicInvoke);
        if (ToolThemeVideoSupportTemplate.LIZJ() && ((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LIZJ.invoke().getData().getUuid().length() > 0) {
            settings.setTemplateModel(((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LJ.invoke(aLambdaS154S1100000_29.s0));
            settings.setTemplateRecommendList(((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LJFF.invoke(aLambdaS154S1100000_29.s0));
            settings.setRecommendIdList(((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LJI.invoke(aLambdaS154S1100000_29.s0));
            List<ApplyTemplateVeDiffInfo> listInvoke = ((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LJIIIIZZ.invoke(aLambdaS154S1100000_29.s0);
            if (listInvoke != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listInvoke);
            }
            settings.setTrackChangeInfo(mutableList);
        }
        if (ToolThemeVideoSupportTemplate.LIZ()) {
            settings.setAutoAddTemplateSlotId(((MemoriesBottomUIScene) aLambdaS154S1100000_29.l1).getUiActions().LJIIIZ.invoke(aLambdaS154S1100000_29.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS154S1100000_29 aLambdaS154S1100000_29, Object obj) {
        String nleString;
        AVMusic aVMusicInvoke;
        MemoriesPublishSettings settings = (MemoriesPublishSettings) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setSilentPublish(false);
        settings.setEnterEditMethod(ClickFrom.ENTER_FROM_CLICK_TEMPLATE_EDIT_PUBLISH);
        List<ApplyTemplateVeDiffInfo> mutableList = null;
        if (ToolThemeVideoSupportTemplate.LIZ()) {
            nleString = ((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LIZJ.invoke().getData().getNleString();
        } else {
            nleString = null;
        }
        settings.setNleString(nleString);
        if (ToolThemeVideoSupportTemplate.LIZIZ() && ((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LIZJ.invoke().getData().getUuid().length() > 0) {
            aVMusicInvoke = ((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LIZLLL.invoke(((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LIZJ.invoke().getData().getUuid());
        } else {
            aVMusicInvoke = null;
        }
        settings.setMusic(aVMusicInvoke);
        if (ToolThemeVideoSupportTemplate.LIZJ() && ((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LIZJ.invoke().getData().getUuid().length() > 0) {
            settings.setTemplateModel(((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LJ.invoke(aLambdaS154S1100000_29.s0));
            settings.setTemplateRecommendList(((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LJFF.invoke(aLambdaS154S1100000_29.s0));
            settings.setRecommendIdList(((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LJI.invoke(aLambdaS154S1100000_29.s0));
            List<ApplyTemplateVeDiffInfo> listInvoke = ((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LJIIIIZZ.invoke(aLambdaS154S1100000_29.s0);
            if (listInvoke != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listInvoke);
            }
            settings.setTrackChangeInfo(mutableList);
        }
        if (ToolThemeVideoSupportTemplate.LIZ()) {
            settings.setAutoAddTemplateSlotId(((MemoriesThumbnailScene) aLambdaS154S1100000_29.l1).getUiActions().LJIIIZ.invoke(aLambdaS154S1100000_29.s0));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(StickerPanelMobComponent stickerPanelMobComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = stickerPanelMobComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(C1406460mav c1406460mav, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1406460mav;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(C1381980lxR c1381980lxR, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1381980lxR;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(MemoriesBottomUIScene memoriesBottomUIScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = memoriesBottomUIScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(Effect effect, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = effect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(FilterAbilityComponent filterAbilityComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = filterAbilityComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(MemoriesThumbnailScene memoriesThumbnailScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = memoriesThumbnailScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1100000_29(FilterModel filterModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = filterModel;
        this.s0 = str;
    }
}
