package kotlin.jvm.internal;

import X.AbstractC1826340xW9;
import X.AbstractC1838200xpH;
import X.C0FTY;
import X.C0LKR;
import X.C0MS2;
import X.C0RGC;
import X.C1070370dqq;
import X.C1434605cj;
import X.C1733320v67;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1825320xUV;
import X.C1826420xWH;
import X.C1830460xcn;
import X.C1832810xga;
import X.C1835810xlQ;
import X.C1837590xoI;
import X.C1837600xoJ;
import X.C1838310xpS;
import X.C1839270xr0;
import X.C1845650y1I;
import X.C1846160y27;
import X.C1847130y3g;
import X.C1848030y58;
import X.C1849720y7r;
import X.C1851220yAH;
import X.C394640FSp;
import X.C403220Fkj;
import X.C425320GfH;
import X.C553401yz;
import X.C568800MCl;
import X.InterfaceC1565850qk0;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import X.InterfaceC1826590xWY;
import X.InterfaceC1838320xpT;
import X.InterfaceC1838350xpW;
import X.InterfaceC1838970xqW;
import X.InterfaceC1843430xxi;
import X.InterfaceC1843730xyC;
import X.InterfaceC1849730y7s;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bd.im.model.xr.StartCallPointer;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.group.IVoipService;
import com.bytedance.android.xr.group.room.VoipRoomCore;
import com.bytedance.android.xr.impl.notification.MissFeedNotificationWidget;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.XrFromPage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel;
import com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.group.api.exp.ABShowInvitePanelAfterCreatePublicGroupExp;
import com.ss.android.ugc.aweme.im.group.api.exp.ShowInvitePanelAfterCreatePublicGroupConfig;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.OpenGroupSchemaAction;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImSelfAvatarOptimizeIsVaild;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupMsgReinderSettingNewStyleDialog;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate;
import com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineUserListController;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.PromotInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.OutShareListEntrance;
import com.ss.android.ugc.aweme.im.sdk.setting.IMReduceRecommendOnlySkylightSettings;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.widget.SendMsgProgressDialog;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectViewContainer;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS259S0300000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(C0RGC c0rgc, AbstractGenericEffectView abstractGenericEffectView, InterfaceC1826590xWY interfaceC1826590xWY, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0rgc;
        this.l2 = abstractGenericEffectView;
        this.l0 = interfaceC1826590xWY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(InterfaceC1565850qk0 interfaceC1565850qk0, C1837590xoI c1837590xoI, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1565850qk0;
        this.l2 = c1837590xoI;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(InterfaceC1565850qk0 interfaceC1565850qk0, C1837600xoJ c1837600xoJ, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1565850qk0;
        this.l2 = c1837600xoJ;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(C1832810xga c1832810xga, FragmentActivity fragmentActivity, C0MS2 c0ms2, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1832810xga;
        this.l0 = fragmentActivity;
        this.l2 = c0ms2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(C1837600xoJ c1837600xoJ, InterfaceC1565850qk0 interfaceC1565850qk0, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1837600xoJ;
        this.l0 = interfaceC1565850qk0;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(InterfaceC1849730y7s interfaceC1849730y7s, IMUser iMUser, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1849730y7s;
        this.l1 = iMUser;
        this.l2 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(IVoipService iVoipService, IVoipService iVoipService2, MissFeedNotificationWidget missFeedNotificationWidget, ArrayList<Pair<Long, String>> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l0 = iVoipService;
        this.l2 = iVoipService2;
        this.l1 = missFeedNotificationWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(VoipRoomCore voipRoomCore, Context context, Intent intent, int i) {
        super(1);
        this.$t = i;
        this.l2 = voipRoomCore;
        this.l0 = context;
        this.l1 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(CompletionBlock completionBlock, CompletionBlock<InterfaceC1838350xpW> completionBlock2, C1838310xpS c1838310xpS, InterfaceC1838320xpT interfaceC1838320xpT) {
        super(1);
        this.$t = interfaceC1838320xpT;
        this.l0 = completionBlock;
        this.l2 = completionBlock2;
        this.l1 = c1838310xpS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(RecommendUserResponse recommendUserResponse, RecommendUserResponse recommendUserResponse2, TopOnlineUserListController topOnlineUserListController, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = recommendUserResponse;
        this.l2 = recommendUserResponse2;
        this.l0 = topOnlineUserListController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(MonitorPipeLine monitorPipeLine, MonitorPipeLine<T, O> monitorPipeLine2, T t2, C1847130y3g c1847130y3g) {
        super(1);
        this.$t = c1847130y3g;
        this.l2 = monitorPipeLine;
        this.l0 = monitorPipeLine2;
        this.l1 = t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(StartIMSingleCallParams startIMSingleCallParams, StartIMSingleCallParams startIMSingleCallParams2, Function2<? super Boolean, ? super String, Unit> function2, IIMXRtcProxy iIMXRtcProxy) {
        super(1);
        this.$t = iIMXRtcProxy;
        this.l1 = startIMSingleCallParams;
        this.l0 = startIMSingleCallParams2;
        this.l2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(Function1 function1, Function1<? super GetGroupNormalRecommendResponse, Unit> function12, Function1<? super GetGroupNormalRecommendResponse.RecommendNormalGroupStruct, GetGroupNormalRecommendResponse.RecommendNormalGroupStruct> function13, C1754050vdY c1754050vdY) {
        super(1);
        this.$t = c1754050vdY;
        this.l1 = function1;
        this.l0 = function12;
        this.l2 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(Ref.IntRef intRef, SendMsgProgressDialog sendMsgProgressDialog, RelationSelectShareDelegate relationSelectShareDelegate, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = sendMsgProgressDialog;
        this.l2 = relationSelectShareDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(Ref.IntRef intRef, Ref.IntRef intRef2, List<? extends SharePackage> list, SystemSearchShareListAdapter systemSearchShareListAdapter) {
        super(1);
        this.$t = systemSearchShareListAdapter;
        this.l0 = intRef;
        this.l1 = intRef2;
        this.l2 = list;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        VoipRoomCore.LJIILL((VoipRoomCore) aLambdaS259S0300000_36.l2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aLambdaS259S0300000_36.l0, (Intent) aLambdaS259S0300000_36.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController groupMsgPartRemindController = (GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController) aLambdaS259S0300000_36.l2;
        groupMsgPartRemindController.LIZJ = (List) aLambdaS259S0300000_36.l1;
        groupMsgPartRemindController.LIZLLL = (Conversation) obj;
        groupMsgPartRemindController.LIZ.invoke((Conversation) aLambdaS259S0300000_36.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((MonitorPipeLine) aLambdaS259S0300000_36.l2).LIZLLL(aLambdaS259S0300000_36.l0, (C1847130y3g) aLambdaS259S0300000_36.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS259S0300000_36.l1;
        int i = intRef.element + 1;
        intRef.element = i;
        ((SendMsgProgressDialog) aLambdaS259S0300000_36.l0).setProgress((i * 1.0f) / ((RelationSelectShareDelegate) aLambdaS259S0300000_36.l2).f.size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null) {
            UIUtils.displayToast((Context) aLambdaS259S0300000_36.l1, R.string.__res_0x7f113b90);
        } else {
            Lazy lazy = IMSendMessageLinkUtils.LIZ;
            IMSendMessageLinkUtils.LIZ((C1848030y58) aLambdaS259S0300000_36.l2, iMUser, LinkScene.FAST_CHAT);
            C1733320v67.LIZ(iMUser, ((C1848030y58) aLambdaS259S0300000_36.l2).LIZIZ.getEditTextStr(), (C1848030y58) aLambdaS259S0300000_36.l2, (IImShareCallback) aLambdaS259S0300000_36.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS259S0300000_36.l0;
        int i = intRef.element + 1;
        intRef.element = i;
        if (i == ((List) aLambdaS259S0300000_36.l1).size()) {
            InterfaceC1843430xxi interfaceC1843430xxi = ((SystemSearchShareListAdapter) aLambdaS259S0300000_36.l2).Q;
            if (interfaceC1843430xxi != null) {
                interfaceC1843430xxi.LJLIL();
            }
            IMLog iMLog = IMLog.LIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        InterfaceC1843430xxi interfaceC1843430xxi = ((SystemSearchShareListAdapter) aLambdaS259S0300000_36.l2).Q;
        if (interfaceC1843430xxi != null) {
            interfaceC1843430xxi.R1();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??ylq ");
        sb.append(((List) aLambdaS259S0300000_36.l1).size() - ((Ref.IntRef) aLambdaS259S0300000_36.l0).element);
        sb.append(" messages failed to be sent ");
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS259S0300000_36.l1);
        ((GenericEffectPanelMobHelper) aLambdaS259S0300000_36.l2).LJIILJJIL(creativeMobEvent);
        C425320GfH.LIZIZ(creativeMobEvent, "prop_show", (Effect) aLambdaS259S0300000_36.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1837600xoJ c1837600xoJ = (C1837600xoJ) aLambdaS259S0300000_36.l2;
        if (zBooleanValue) {
            i = 0;
        } else {
            i = -1;
        }
        JSONObject jSONObjectLIZJ = c1837600xoJ.LIZJ(i, "");
        InterfaceC1565850qk0 interfaceC1565850qk0 = (InterfaceC1565850qk0) aLambdaS259S0300000_36.l0;
        if (interfaceC1565850qk0 != null) {
            interfaceC1565850qk0.onRawSuccess(jSONObjectLIZJ);
        }
        C553401yz.LIZ(!zBooleanValue ? 1 : 0, "requestJoinImGroup", System.currentTimeMillis() - ((C1837600xoJ) aLambdaS259S0300000_36.l2).a, String.valueOf((JSONObject) aLambdaS259S0300000_36.l1), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && ((BaseFeedImShareGuidePresenter) aLambdaS259S0300000_36.l2).isValid(iMUser) && iMUser != null) {
            ((Function1) aLambdaS259S0300000_36.l1).invoke(CollectionsKt__CollectionsKt.mutableListOf(C1846160y27.LIZ(iMUser)));
        } else {
            ((BaseFeedImShareGuidePresenter) aLambdaS259S0300000_36.l2).querySharePanel(1, (Function1) aLambdaS259S0300000_36.l1, (Function1) aLambdaS259S0300000_36.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        String str;
        PromotInfo promotInfoLJJLJ;
        String str2;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecommendUserResponse recommendUserResponse = (RecommendUserResponse) aLambdaS259S0300000_36.l1;
        if (recommendUserResponse != null && (promotInfoLJJLJ = recommendUserResponse.LJJLJ()) != null) {
            RecommendUserResponse recommendUserResponse2 = (RecommendUserResponse) aLambdaS259S0300000_36.l1;
            if (recommendUserResponse2 != null && (serverTimeExtra = recommendUserResponse2.extra) != null) {
                str2 = serverTimeExtra.logid;
            } else {
                str2 = null;
            }
            promotInfoLJJLJ.e = str2;
        }
        TopOnlineUserListController topOnlineUserListController = (TopOnlineUserListController) aLambdaS259S0300000_36.l2;
        Map map = (Map) aLambdaS259S0300000_36.l0;
        topOnlineUserListController.getClass();
        new ArrayList();
        CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) it);
        if (map != null && (str = (String) map.get("disable_settings")) != null) {
            str.equals(ProfileManager.VERSION);
        }
        ABImSelfAvatarOptimizeIsVaild.LIZ.getClass();
        if (ABImSelfAvatarOptimizeIsVaild.LIZJ) {
            C1851220yAH c1851220yAH = C1851220yAH.LIZ;
            throw null;
        }
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            InterfaceC1849730y7s interfaceC1849730y7s = (InterfaceC1849730y7s) aLambdaS259S0300000_36.l0;
            if (interfaceC1849730y7s != null) {
                interfaceC1849730y7s.postSuccess();
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postRecoverReduceRecommendUser request Error msg: ");
            sb.append(baseResponse.status_msg);
            IMLog.i(StringBuilderCache.release(sb));
            String uid = ((IMUser) aLambdaS259S0300000_36.l1).getUid();
            if (uid != null) {
                Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS259S0300000_36.l2;
                C1849720y7r.LJ(uid);
                if (booleanRef.element && IMReduceRecommendOnlySkylightSettings.LIZ()) {
                    Set<String> setLIZLLL = C1849720y7r.LIZLLL();
                    if (!setLIZLLL.contains(uid)) {
                        setLIZLLL.add(uid);
                        C1754050vdY.LJ().LIZ.storeStringSet("key_reduce_recommend_user_list_v2", setLIZLLL);
                    }
                }
            }
            InterfaceC1849730y7s interfaceC1849730y7s2 = (InterfaceC1849730y7s) aLambdaS259S0300000_36.l0;
            if (interfaceC1849730y7s2 != null) {
                interfaceC1849730y7s2.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        final int iIntValue = ((Number) obj).intValue();
        if (!NetworkUtils.isNetworkAvailable((Context) aLambdaS259S0300000_36.l1)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (Context) aLambdaS259S0300000_36.l1, "当前无网络，请检查网络设置", null, null, 0, false, null, false, 252, null);
        } else {
            OutShareListEntrance outShareListEntrance = (OutShareListEntrance) aLambdaS259S0300000_36.l2;
            InterfaceC1838970xqW interfaceC1838970xqW = (InterfaceC1838970xqW) aLambdaS259S0300000_36.l0;
            outShareListEntrance.callback = interfaceC1838970xqW;
            outShareListEntrance.mobChannelClick(iIntValue, interfaceC1838970xqW);
            if (((OutShareListEntrance) aLambdaS259S0300000_36.l2).getOutShareInterceptor() != null) {
                InterfaceC1843730xyC outShareInterceptor = ((OutShareListEntrance) aLambdaS259S0300000_36.l2).getOutShareInterceptor();
                if (outShareInterceptor != null) {
                    final OutShareListEntrance outShareListEntrance2 = (OutShareListEntrance) aLambdaS259S0300000_36.l2;
                    outShareInterceptor.LIZ(iIntValue, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.OutShareListEntrance$getContentView$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                            outShareListEntrance2.outShare(iIntValue, str, str2);
                            return Unit.INSTANCE;
                        }
                    });
                }
            } else {
                ((OutShareListEntrance) aLambdaS259S0300000_36.l2).outShare(iIntValue, null, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        ArrayList arrayList;
        GetGroupNormalRecommendResponse getGroupNormalRecommendResponse = (GetGroupNormalRecommendResponse) obj;
        if (getGroupNormalRecommendResponse != null) {
            Function1 function1 = (Function1) aLambdaS259S0300000_36.l0;
            C1754050vdY c1754050vdY = (C1754050vdY) aLambdaS259S0300000_36.l2;
            List<GetGroupNormalRecommendResponse.RecommendNormalGroupStruct> listLJJLIIIJLJLI = getGroupNormalRecommendResponse.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                arrayList = new ArrayList();
                Iterator<T> it = listLJJLIIIJLJLI.iterator();
                while (it.hasNext()) {
                    Object objInvoke = function1.invoke(it.next());
                    if (objInvoke != null) {
                        arrayList.add(objInvoke);
                    }
                }
            } else {
                arrayList = null;
            }
            getGroupNormalRecommendResponse.LJJLIIIJLLLLLLLZ(arrayList);
            C1845650y1I.LJ(getGroupNormalRecommendResponse, c1754050vdY);
        }
        Function1 function12 = (Function1) aLambdaS259S0300000_36.l1;
        if (function12 != null) {
            function12.invoke(getGroupNormalRecommendResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        StickerViewState stickerViewState = (StickerViewState) obj;
        if (stickerViewState == StickerViewState.PRE_HIDE) {
            ((C0RGC) aLambdaS259S0300000_36.l1).hideKeyboard();
        } else if (stickerViewState == StickerViewState.SHOWN) {
            SearchGenericEffectViewContainer searchGenericEffectViewContainer = ((AbstractGenericEffectView) aLambdaS259S0300000_36.l2).v;
            C1826420xWH c1826420xWH = null;
            if ((searchGenericEffectViewContainer != null && !searchGenericEffectViewContainer.LJJIJ(null)) || ((InterfaceC1826590xWY) aLambdaS259S0300000_36.l0).LIZ()) {
                C1826420xWH c1826420xWH2 = ((AbstractGenericEffectView) aLambdaS259S0300000_36.l2).x;
                if (c1826420xWH2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
                } else {
                    c1826420xWH = c1826420xWH2;
                }
                c1826420xWH.rb(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        C1825320xUV c1825320xUV;
        View viewLJI;
        StickerViewState stickerViewState = (StickerViewState) obj;
        if (stickerViewState == StickerViewState.PRE_HIDE) {
            ((C0RGC) aLambdaS259S0300000_36.l1).hideKeyboard();
        } else if (stickerViewState == StickerViewState.SHOWN && (((AbstractC1826340xW9) aLambdaS259S0300000_36.l2).w != null || ((InterfaceC1826590xWY) aLambdaS259S0300000_36.l0).LIZ())) {
            AbstractC1826340xW9 abstractC1826340xW9 = (AbstractC1826340xW9) aLambdaS259S0300000_36.l2;
            abstractC1826340xW9.getClass();
            int i = abstractC1826340xW9.g.LJII;
            if (i == 1 ? abstractC1826340xW9.LJI() == abstractC1826340xW9.y : i == 2 && (c1825320xUV = abstractC1826340xW9.w) != null && (viewLJI = c1825320xUV.LJI()) != null && viewLJI.getVisibility() == 0) {
                C1826420xWH c1826420xWH = ((AbstractC1826340xW9) aLambdaS259S0300000_36.l2).x;
                if (c1826420xWH == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
                    c1826420xWH = null;
                }
                c1826420xWH.rb(true);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c8, code lost:
    
        r1 = (kotlin.jvm.functions.Function1) r9.l1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cc, code lost:
    
        if (r1 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ce, code lost:
    
        r1.invoke(-1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS259S0300000_36 r9, java.lang.Object r10) {
        /*
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r0 = r10.booleanValue()
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel r0 = (com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel) r0
            java.util.List<X.0FTY> r0 = r0.j
            java.lang.Object r7 = r9.l0
            X.0FTY r7 = (X.C0FTY) r7
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r8 = r0.iterator()
            r5 = 0
            r4 = 0
        L1a:
            boolean r0 = r8.hasNext()
            r3 = -1
            r6 = 0
            if (r0 == 0) goto Lc8
            java.lang.Object r2 = r8.next()
            X.0FTY r2 = (X.C0FTY) r2
            java.lang.Integer r1 = r2.LIZ
            java.lang.Integer r0 = r7.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc4
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.LIZIZ
            if (r0 == 0) goto Lc1
            java.lang.String r1 = r0.getUid()
        L3a:
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.LIZIZ
            if (r0 == 0) goto Lbf
            java.lang.String r0 = r0.getUid()
        L42:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc4
            if (r4 < 0) goto Lc8
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel r0 = (com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel) r0
            java.util.List<X.0FTY> r0 = r0.j
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r4 >= r0) goto Lc8
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel r0 = (com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel) r0
            java.util.List<X.0FTY> r0 = r0.j
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r1 = r0.get(r4)
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel r0 = (com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel) r0
            java.util.List<X.0FTY> r0 = r0.j
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.remove(r1)
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel r0 = (com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel) r0
            java.util.List<X.0FTY> r1 = r0.j
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r0 = r1.size()
            java.util.ListIterator r3 = r1.listIterator(r0)
        L7f:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L98
            java.lang.Object r2 = r3.previous()
            r0 = r2
            X.0FTY r0 = (X.C0FTY) r0
            java.lang.Integer r0 = r0.LIZ
            if (r0 == 0) goto L7f
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L7f
            r6 = r2
        L98:
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel r0 = (com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel) r0
            if (r6 == 0) goto L9f
            r5 = 1
        L9f:
            r0.i = r5
            r0.kl1()
            java.lang.Object r2 = r9.l2
            com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel r2 = (com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel) r2
            java.util.List<X.0FTY> r1 = r2.j
            boolean r0 = r2.g
            r2.jl1(r1, r0)
            java.lang.Object r1 = r9.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto Lbc
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.invoke(r0)
        Lbc:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbf:
            r0 = r6
            goto L42
        Lc1:
            r1 = r6
            goto L3a
        Lc4:
            int r4 = r4 + 1
            goto L1a
        Lc8:
            java.lang.Object r1 = r9.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto Lbc
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.invoke(r0)
            goto Lbc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS259S0300000_36.invoke$2(kotlin.jvm.internal.ALambdaS259S0300000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) throws JSONException {
        if (((C1835810xlQ) obj) == null) {
            InterfaceC1565850qk0 interfaceC1565850qk0 = (InterfaceC1565850qk0) aLambdaS259S0300000_36.l0;
            ((C1837590xoI) aLambdaS259S0300000_36.l2).getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("data", "");
            interfaceC1565850qk0.onRawSuccess(jSONObject);
            ((C1837590xoI) aLambdaS259S0300000_36.l2).getClass();
            C553401yz.LIZ(0, "openChatRoom", System.currentTimeMillis() - ((C1837590xoI) aLambdaS259S0300000_36.l2).a, String.valueOf((JSONObject) aLambdaS259S0300000_36.l1), null, null);
        } else {
            ((C1837590xoI) aLambdaS259S0300000_36.l2).getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 0);
            jSONObject2.put("data", "start fail");
            ((InterfaceC1565850qk0) aLambdaS259S0300000_36.l0).onRawSuccess(jSONObject2);
            ((C1837590xoI) aLambdaS259S0300000_36.l2).getClass();
            C553401yz.LIZ(1, "openChatRoom", System.currentTimeMillis() - ((C1837590xoI) aLambdaS259S0300000_36.l2).a, String.valueOf((JSONObject) aLambdaS259S0300000_36.l1), String.valueOf(jSONObject2), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) throws JSONException {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        try {
            if (c1835810xlQ == null) {
                ((InterfaceC1565850qk0) aLambdaS259S0300000_36.l0).onRawSuccess(((C1837600xoJ) aLambdaS259S0300000_36.l2).LIZJ(0, ""));
                C553401yz.LIZ(0, "requestJoinImGroup", System.currentTimeMillis() - ((C1837600xoJ) aLambdaS259S0300000_36.l2).a, String.valueOf((JSONObject) aLambdaS259S0300000_36.l1), null, null);
            } else {
                JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(c1835810xlQ.LJ);
                InterfaceC1565850qk0 interfaceC1565850qk0 = (InterfaceC1565850qk0) aLambdaS259S0300000_36.l0;
                if (interfaceC1565850qk0 != null) {
                    ((C1837600xoJ) aLambdaS259S0300000_36.l2).getClass();
                    JSONObject jSONObjectPut = new JSONObject().put("data", jSONObjectString2JSONObject);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    interfaceC1565850qk0.onRawSuccess(jSONObjectPut);
                }
                C553401yz.LIZ(1, "requestJoinImGroup", System.currentTimeMillis() - ((C1837600xoJ) aLambdaS259S0300000_36.l2).a, String.valueOf((JSONObject) aLambdaS259S0300000_36.l1), String.valueOf(jSONObjectString2JSONObject), null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.RequestJoinImGroupMethod$handle$4$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            JSONObject jSONObjectLIZJ = ((C1837600xoJ) aLambdaS259S0300000_36.l2).LIZJ(-1, e.getMessage());
            InterfaceC1565850qk0 interfaceC1565850qk02 = (InterfaceC1565850qk0) aLambdaS259S0300000_36.l0;
            if (interfaceC1565850qk02 != null) {
                interfaceC1565850qk02.onRawSuccess(jSONObjectLIZJ);
            }
            C553401yz.LIZ(2, "requestJoinImGroup", System.currentTimeMillis() - ((C1837600xoJ) aLambdaS259S0300000_36.l2).a, String.valueOf((JSONObject) aLambdaS259S0300000_36.l1), String.valueOf(jSONObjectLIZJ), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        AbstractC1838200xpH callbackStatus = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(callbackStatus, "callbackStatus");
        String str = "";
        if (callbackStatus instanceof C1070370dqq) {
            CompletionBlock completionBlock = (CompletionBlock) aLambdaS259S0300000_36.l0;
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1838350xpW.class);
            ((InterfaceC1838350xpW) xBaseModelCreateXModel).setConversationId(((C1070370dqq) callbackStatus).LIZJ);
            XBaseResultModel xBaseResultModel = (XBaseResultModel) xBaseModelCreateXModel;
            String strLIZ = callbackStatus.LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            completionBlock.onSuccess(xBaseResultModel, str);
            C553401yz.LIZ(0, ((C1838310xpS) aLambdaS259S0300000_36.l2).a, System.currentTimeMillis() - ((C1838310xpS) aLambdaS259S0300000_36.l2).d, String.valueOf(((InterfaceC1838320xpT) aLambdaS259S0300000_36.l1).toJSON()), null, null);
        } else {
            CompletionBlock completionBlock2 = (CompletionBlock) aLambdaS259S0300000_36.l0;
            String strLIZ2 = callbackStatus.LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 7, strLIZ2, null, 4, null);
            String str2 = ((C1838310xpS) aLambdaS259S0300000_36.l2).a;
            String strValueOf = String.valueOf(((InterfaceC1838320xpT) aLambdaS259S0300000_36.l1).toJSON());
            String strLIZ3 = callbackStatus.LIZ();
            if (strLIZ3 != null) {
                str = strLIZ3;
            }
            C553401yz.LIZ(1, str2, System.currentTimeMillis() - ((C1838310xpS) aLambdaS259S0300000_36.l2).d, strValueOf, str, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        long jCalCulateRecordTime;
        if (!((Boolean) obj).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startChatCall [");
            sb.append(((StartIMSingleCallParams) aLambdaS259S0300000_36.l1).getClickFrom());
            sb.append("] failed: rtc not enableds");
            IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb));
            Function2 function2 = (Function2) aLambdaS259S0300000_36.l0;
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, "unknown");
            }
        } else {
            ((StartIMSingleCallParams) aLambdaS259S0300000_36.l1).setFromUid(Long.valueOf(C568800MCl.LIZLLL()));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startChatCall [");
            sb2.append(((StartIMSingleCallParams) aLambdaS259S0300000_36.l1).getClickFrom());
            sb2.append("] success, rtcProxy startChatCall");
            IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb2));
            StartCallPointer startCallPointer = ((StartIMSingleCallParams) aLambdaS259S0300000_36.l1).getStartCallPointer();
            if (startCallPointer != null) {
                StartCallPointer startCallPointer2 = ((StartIMSingleCallParams) aLambdaS259S0300000_36.l1).getStartCallPointer();
                long startTime = 0;
                if (startCallPointer2 != null) {
                    jCalCulateRecordTime = startCallPointer2.calCulateRecordTime();
                } else {
                    jCalCulateRecordTime = 0;
                }
                StartCallPointer startCallPointer3 = ((StartIMSingleCallParams) aLambdaS259S0300000_36.l1).getStartCallPointer();
                if (startCallPointer3 != null) {
                    startTime = startCallPointer3.getStartTime();
                }
                startCallPointer.setDurationPreCheck(jCalCulateRecordTime - startTime);
            }
            ((IIMXRtcProxy) aLambdaS259S0300000_36.l2).LJJJJIZL(AppContextManager.INSTANCE.getApplicationContext(), (StartIMSingleCallParams) aLambdaS259S0300000_36.l1);
            Function2 function22 = (Function2) aLambdaS259S0300000_36.l0;
            if (function22 != null) {
                function22.invoke(Boolean.TRUE, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((IVoipService) aLambdaS259S0300000_36.l0).LJIJ(((MissFeedNotificationWidget) aLambdaS259S0300000_36.l2).r.getRoomId(), "co_play_back_push", "co_play_back_push", false, false, null, null, new XrMobParams(XrMobEnterFrom.INNER_PUSH.getValue(), XrMobEnterMethod.INNER_PUSH.getValue(), null, null));
        } else if (((MissFeedNotificationWidget) aLambdaS259S0300000_36.l2).r.getConversationShortId() != 0) {
            String conversationId = String.valueOf(((MissFeedNotificationWidget) aLambdaS259S0300000_36.l2).r.getConversationShortId());
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = XrHostInquireUtils.LIZIZ();
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            ALambdaS29S1400000_36 aLambdaS29S1400000_36 = new ALambdaS29S1400000_36(conversationId, (String) objectRef, (Ref.ObjectRef<String>) aLambdaS259S0300000_36.l2, (MissFeedNotificationWidget) aLambdaS259S0300000_36.l0, (IVoipService) aLambdaS259S0300000_36.l1, (ArrayList<Pair<Long, String>>) 1);
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
            if (interfaceC1817040xH9LJ != null) {
                interfaceC1817040xH9LJ.LJJIJIIJI(conversationId, aLambdaS29S1400000_36);
            }
        } else if (((MissFeedNotificationWidget) aLambdaS259S0300000_36.l2).r.isFeed()) {
            ((IVoipService) aLambdaS259S0300000_36.l0).LJJIFFI(-1L, (ArrayList) aLambdaS259S0300000_36.l1, new AwemeCallExtraParam(null, null, null, "co_play_back_push", "co_play_back_push", null, null, 0, null, null, null, false, null, false, null, null, null, null, true, null, 0, null, 0, false, false, null, null, XrFromPage.PERSONAL, null, null, new XrMobParams(XrMobEnterFrom.INNER_PUSH.getValue(), XrMobEnterMethod.CALL_BACK_PUSH.getValue(), null, null)), "", null);
        } else {
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJJJJIZL();
            ((IVoipService) aLambdaS259S0300000_36.l0).LJJIIJZLJL(1, VoipType.VOIP_TYPE_VIDEO, ((MissFeedNotificationWidget) aLambdaS259S0300000_36.l2).r.getUid(), new AwemeCallExtraParam(null, null, null, "co_play_game_back_push", "co_play_game_back_push", null, 1, 0, null, null, null, false, new AwemeCallExtraParam.GameCallParams(true, true), false, null, null, null, null, true, null, 0, null, 0, false, false, null, null, null, null, ((MissFeedNotificationWidget) aLambdaS259S0300000_36.l2).r.getSecUid(), new XrMobParams(XrMobEnterFrom.INNER_PUSH.getValue(), XrMobEnterMethod.CALL_BACK_PUSH.getValue(), null, null)), ((MissFeedNotificationWidget) aLambdaS259S0300000_36.l2).r.getSecUid(), AFLambdaS334S0000000_36.get$arr$(161));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS259S0300000_36 aLambdaS259S0300000_36, Object obj) {
        String str;
        Context contextLIZJ;
        AbstractC1838200xpH callbackStatus = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(callbackStatus, "callbackStatus");
        if (callbackStatus instanceof C1070370dqq) {
            ((C1832810xga) aLambdaS259S0300000_36.l1).w = true;
            String str2 = ((C1070370dqq) callbackStatus).LIZJ;
            String string = null;
            EventBusWrapper.post(new C1830460xcn(RefreshFrom.CREATE_GROUP.getValue(), str2, null));
            C1839270xr0.LIZIZ.LIZ();
            String str3 = "";
            if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            EventBusWrapper.post(new C403220Fkj(str));
            EventCenter.enqueueEvent(new Event("kIESIMGroupCreateOpenGroupVCDismissForCreateSuccess", System.currentTimeMillis(), null));
            ((FragmentActivity) aLambdaS259S0300000_36.l0).finish();
            if (((C0MS2) aLambdaS259S0300000_36.l2).LIZLLL) {
                callbackStatus.getClass();
                String strLJ = ((C1832810xga) aLambdaS259S0300000_36.l1).LJIILLIIL().LJ("enter_from");
                if (strLJ == null) {
                    strLJ = "";
                }
                String strLJ2 = ((C1832810xga) aLambdaS259S0300000_36.l1).LJIILLIIL().LJ("enter_method");
                if (strLJ2 != null) {
                    str3 = strLJ2;
                }
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                C394640FSp c394640FSp = ((C1832810xga) aLambdaS259S0300000_36.l1).d;
                if (c394640FSp == null || (contextLIZJ = c394640FSp.LIZ) == null) {
                    contextLIZJ = C1740710vI2.LIZJ();
                }
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                c0lkr.LIZLLL = str2;
                c0lkr.LJI = strLJ;
                c0lkr.LJII = str3;
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                businessExtra.setNeedHalfScreen(false);
                businessExtra.setEnterFromEnum(9);
                Integer showInvitePanel = ((ShowInvitePanelAfterCreatePublicGroupConfig) ABShowInvitePanelAfterCreatePublicGroupExp.LIZIZ.getValue()).getShowInvitePanel();
                if (showInvitePanel != null && showInvitePanel.intValue() == 1) {
                    OpenGroupSchemaAction.Companion.getClass();
                    StringBuilder sb = new StringBuilder("//im/group/open_schema");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("?target=");
                    sb2.append("invite_public_group_member");
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("&biz_line=");
                    sb3.append(999);
                    sb.append(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("&biz_scene=");
                    sb4.append("show_invite_member_after_create_public_group");
                    sb.append(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("&enter_from=");
                    sb5.append(strLJ);
                    sb.append(StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("&enter_method=");
                    sb6.append(str3);
                    sb.append(StringBuilderCache.release(sb6));
                    if (str2 != null) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("&conversation_id=");
                        sb7.append(str2);
                        sb.append(StringBuilderCache.release(sb7));
                    }
                    string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                businessExtra.setAfterActionSchema(string);
                c0lkr.LJIIIIZZ = businessExtra;
                iChatRoomServiceLIZIZ.LJJLIIIJJI(contextLIZJ, c0lkr.LIZ(), AFLambdaS365S0000000_12.get$arr$(380));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController groupMsgPartRemindController, GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController groupMsgPartRemindController2, List<C1434605cj> list, Conversation conversation) {
        super(1);
        this.$t = conversation;
        this.l2 = groupMsgPartRemindController;
        this.l1 = groupMsgPartRemindController2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(BaseFeedImShareGuidePresenter baseFeedImShareGuidePresenter, BaseFeedImShareGuidePresenter baseFeedImShareGuidePresenter2, Function1<? super List<FastShareTarget>, Unit> function1, Function1<? super Throwable, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l2 = baseFeedImShareGuidePresenter;
        this.l1 = baseFeedImShareGuidePresenter2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(SystemSearchShareListAdapter systemSearchShareListAdapter, SystemSearchShareListAdapter systemSearchShareListAdapter2, List<? extends SharePackage> list, Ref.IntRef intRef) {
        super(1);
        this.$t = intRef;
        this.l2 = systemSearchShareListAdapter;
        this.l1 = systemSearchShareListAdapter2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(EnterpriseRecommendModel enterpriseRecommendModel, EnterpriseRecommendModel enterpriseRecommendModel2, Function1<? super Integer, Unit> function1, C0FTY c0fty) {
        super(1);
        this.$t = c0fty;
        this.l2 = enterpriseRecommendModel;
        this.l1 = enterpriseRecommendModel2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS259S0300000_36(Map map, Map<String, String> map2, GenericEffectPanelMobHelper genericEffectPanelMobHelper, Effect effect) {
        super(1);
        this.$t = effect;
        this.l1 = map;
        this.l2 = map2;
        this.l0 = genericEffectPanelMobHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(C0RGC c0rgc, AbstractC1826340xW9 abstractC1826340xW9, InterfaceC1826590xWY interfaceC1826590xWY, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0rgc;
        this.l2 = abstractC1826340xW9;
        this.l0 = interfaceC1826590xWY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(Context context, C1848030y58 c1848030y58, IImShareCallback iImShareCallback, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l2 = c1848030y58;
        this.l0 = iImShareCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS259S0300000_36(Context context, OutShareListEntrance outShareListEntrance, InterfaceC1838970xqW interfaceC1838970xqW, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l2 = outShareListEntrance;
        this.l0 = interfaceC1838970xqW;
    }
}
