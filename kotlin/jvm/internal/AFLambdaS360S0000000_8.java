package kotlin.jvm.internal;

import X.AbstractC380560EpH;
import X.AbstractC727990SaI;
import X.C0EX3;
import X.C0EYM;
import X.C0F47;
import X.C0F73;
import X.C0F8F;
import X.C0FAH;
import X.C0FB9;
import X.C0FBA;
import X.C0FBE;
import X.C0FD4;
import X.C0FD6;
import X.C0FG0;
import X.C0FH8;
import X.C0FI9;
import X.C0FIA;
import X.C0FIC;
import X.C0FIE;
import X.C0FIK;
import X.C0FIR;
import X.C0FIV;
import X.C0FIX;
import X.C0FIZ;
import X.C0FJ0;
import X.C0FJK;
import X.C0FJT;
import X.C0FJU;
import X.C0FK8;
import X.C0FKF;
import X.C0FLD;
import X.C0FLM;
import X.C0FLQ;
import X.C0FLS;
import X.C0FM6;
import X.C0FOV;
import X.C0FQE;
import X.C0LWJ;
import X.C100S;
import X.C114C;
import X.C117F;
import X.C1726060uuP;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1I2V;
import X.C2253271D1e;
import X.C318850CVc;
import X.C369730EUu;
import X.C370530EXw;
import X.C371070EZy;
import X.C373210EdQ;
import X.C373240EdT;
import X.C376470Eig;
import X.C377180Ejp;
import X.C377270Ejy;
import X.C377380Ek9;
import X.C377630EkY;
import X.C378810EmS;
import X.C378970Emi;
import X.C379200En5;
import X.C379300EnF;
import X.C379380EnN;
import X.C379460EnV;
import X.C379470EnW;
import X.C379590Eni;
import X.C379630Enm;
import X.C379650Eno;
import X.C379680Enr;
import X.C380450Ep6;
import X.C380470Ep8;
import X.C380970Epw;
import X.C381490Eqm;
import X.C381520Eqp;
import X.C381540Eqr;
import X.C381700Er7;
import X.C381740ErB;
import X.C381880ErP;
import X.C381900ErR;
import X.C382030Ere;
import X.C382040Erf;
import X.C382160Err;
import X.C382240Erz;
import X.C382250Es0;
import X.C382270Es2;
import X.C382560EsV;
import X.C382570EsW;
import X.C382590EsY;
import X.C382600EsZ;
import X.C382830Esw;
import X.C382850Esy;
import X.C382860Esz;
import X.C382870Et0;
import X.C382880Et1;
import X.C383920Euh;
import X.C386030Ey6;
import X.C386400Eyh;
import X.C386410Eyi;
import X.C386490Eyq;
import X.C386500Eyr;
import X.C386560Eyx;
import X.C386570Eyy;
import X.C386580Eyz;
import X.C386750EzG;
import X.C386840EzP;
import X.C387000Ezf;
import X.C387090Ezo;
import X.C387380F0r;
import X.C387540F1h;
import X.C388380F4n;
import X.C388960F6t;
import X.C390400FCh;
import X.C391850FHw;
import X.C391860FHx;
import X.C391890FIa;
import X.C391910FIc;
import X.C391960FIh;
import X.C391970FIi;
import X.C392010FIm;
import X.C392090FIu;
import X.C392350FJu;
import X.C392650FKy;
import X.C395010FUa;
import X.C397640Fbj;
import X.C432510Gqs;
import X.C844080Wx9;
import X.InterfaceC370990EZq;
import X.InterfaceC375520Eh9;
import X.InterfaceC376930EjQ;
import X.InterfaceC377540EkP;
import X.InterfaceC377640EkZ;
import X.InterfaceC381890ErQ;
import X.InterfaceC383980Eun;
import X.InterfaceC387150Ezu;
import X.InterfaceC388360F4l;
import X.InterfaceC389260F7x;
import X.InterfaceC391010FEq;
import X.InterfaceC392340FJt;
import X.InterfaceC392770FLk;
import X.InterfaceC393270FNi;
import Y.AFunctionS442S0100000_8;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverNodeOwnerScope;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.AnnotationType;
import androidx.compose.ui.text.SaversKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.compose.ui.window.PopupLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistryOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.features.IDanmakuMask;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationCard;
import com.bytedance.kmp.live.klivedataflow.KLiveDataFlow;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsManageViewModelKt;
import com.ss.android.ugc.aweme.closefriends.relation.event.CloseFriendsEventCenter;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.relation.uc.CloseFriendsUCHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.circle.socialrelation.FriendListTest;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.notice.utils.FakeFamiliarDotHelper;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.friends.friendlist.FriendsListUtils;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTaskManager;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIGrowthConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIGrowthSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIGuideSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIAddAIDoubleViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIBlockTitleViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIDetailViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIDisabledHeaderViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIMemberViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AISettingViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIUseGuideHolder;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactWriteAction;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2;
import com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition;
import com.ss.android.ugc.aweme.im.service.contact.model.IMUserDataElement;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeColumnType;
import com.ss.android.ugc.aweme.localize.storage.condition.CombinationOperator;
import com.ss.android.ugc.aweme.mate.apply.MateApplyFragment;
import com.ss.android.ugc.aweme.mate.matelist.MateListManageFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.mate.list.MateListResponse;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialrelation.model.SRException;
import com.ss.android.ugc.aweme.socialrelation.relation.friend.SRFriendHelper;
import com.ss.android.ugc.aweme.socialrelation.utils.SRUtils;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncManager;
import com.ss.android.ugc.aweme.usercenter.internal.sync.UCMultiSyncManager;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.ttm.player.MediaPlayer;
import com.tencent.wcdb.orm.Field;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;

/* loaded from: classes54.dex */
public class AFLambdaS360S0000000_8 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(348);
    public final int $t;

    public static AFLambdaS360S0000000_8 get$arr$(int i) {
        AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = (AFLambdaS360S0000000_8) arr$.get(i);
        if (aFLambdaS360S0000000_8 != null) {
            return aFLambdaS360S0000000_8;
        }
        arr$.compareAndSet(i, null, new AFLambdaS360S0000000_8(i));
        return (AFLambdaS360S0000000_8) arr$.get(i);
    }

    public static final Object invoke$3(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return obj;
    }

    public static final Object invoke$5(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return obj;
    }

    public static final Object invoke$55(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return obj;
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
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return m3101invokejTk7eUs$17(obj);
            case 100:
                return m3100invokeijrfgN4$18(obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return m3108invokex9fifI$19(obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return m3095invokeVqIyPBM$20(obj);
            case 112:
                return m3096invokeXNhUCwk$21(obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            default:
                return null;
        }
    }

    /* renamed from: invoke-58bKbWc$22, reason: not valid java name */
    public final void m3089invoke58bKbWc$22(float[] fArr) {
    }

    /* renamed from: invoke-KlQnJC8$23, reason: not valid java name */
    public final void m3093invokeKlQnJC8$23(int i) {
    }

    /* renamed from: invoke-3ESFkO8$15, reason: not valid java name */
    public final FocusRequester m3087invoke3ESFkO8$15(int i) {
        return FocusRequester.LIZIZ;
    }

    /* renamed from: invoke-3ESFkO8$16, reason: not valid java name */
    public final FocusRequester m3088invoke3ESFkO8$16(int i) {
        return FocusRequester.LIZIZ;
    }

    /* renamed from: invoke-u2uoSUM$6, reason: not valid java name */
    public final float m3106invokeu2uoSUM$6(C373210EdQ c373210EdQ) {
        return c373210EdQ.LIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS360S0000000_8(int i) {
        super(1);
        this.$t = i;
    }

    /* renamed from: invoke-0680j_4$5, reason: not valid java name */
    public final C373210EdQ m3086invoke0680j_4$5(float f) {
        return new C373210EdQ(f);
    }

    /* renamed from: invoke-7Ah8Wj8$14, reason: not valid java name */
    public final long m3090invoke7Ah8Wj8$14(C386500Eyr c386500Eyr) {
        return C386410Eyi.LIZ(c386500Eyr.LIZ, c386500Eyr.LIZIZ);
    }

    /* renamed from: invoke-__ExYCQ$1, reason: not valid java name */
    public final C386500Eyr m3098invoke__ExYCQ$1(long j) {
        return new C386500Eyr(C0F73.LIZ(j), C0F73.LIZIZ(j));
    }

    /* renamed from: invoke-gVRvYmI$4, reason: not valid java name */
    public final long m3099invokegVRvYmI$4(C386500Eyr c386500Eyr) {
        return C386580Eyz.LIZ(c386500Eyr.LIZ, c386500Eyr.LIZIZ);
    }

    /* renamed from: invoke-jo-Fl9I$3, reason: not valid java name */
    public final C386500Eyr m3102invokejoFl9I$3(long j) {
        return new C386500Eyr(C386570Eyy.LIZ(j), C386570Eyy.LIZIZ(j));
    }

    /* renamed from: invoke-k-4lQ0M$11, reason: not valid java name */
    public final C386500Eyr m3103invokek4lQ0M$11(long j) {
        return new C386500Eyr(C0EYM.LIZLLL(j), C0EYM.LJ(j));
    }

    /* renamed from: invoke-tuRUvjQ$12, reason: not valid java name */
    public final long m3105invoketuRUvjQ$12(C386500Eyr c386500Eyr) {
        return C0EX3.LIZ(c386500Eyr.LIZ, c386500Eyr.LIZIZ);
    }

    /* renamed from: invoke-uvyYCjk$13, reason: not valid java name */
    public final C386500Eyr m3107invokeuvyYCjk$13(long j) {
        return new C386500Eyr(C387000Ezf.LIZLLL(j), C387000Ezf.LIZIZ(j));
    }

    /* renamed from: invoke--gyyYBs$7, reason: not valid java name */
    public final C386500Eyr m3085invokegyyYBs$7(long j) {
        return new C386500Eyr((int) (j >> 32), C387380F0r.LIZJ(j));
    }

    /* renamed from: invoke-8_81llA$0, reason: not valid java name */
    public final C386490Eyq m3091invoke8_81llA$0(long j) {
        long jLIZ = C0FBA.LIZ(j, C1I2V.LJIJI);
        return new C386490Eyq(C0FBA.LIZJ(jLIZ), C0FBA.LJI(jLIZ), C0FBA.LJFF(jLIZ), C0FBA.LIZLLL(jLIZ));
    }

    /* renamed from: invoke-Bjo55l4$8, reason: not valid java name */
    public final long m3092invokeBjo55l4$8(C386500Eyr c386500Eyr) {
        return C371070EZy.LIZ(MathKt__MathJVMKt.roundToInt(c386500Eyr.LIZ), MathKt__MathJVMKt.roundToInt(c386500Eyr.LIZIZ));
    }

    /* renamed from: invoke-LIALnN8$2, reason: not valid java name */
    public final long m3094invokeLIALnN8$2(C386500Eyr c386500Eyr) {
        float f = c386500Eyr.LIZ;
        float f2 = c386500Eyr.LIZIZ;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
        int i = C0F73.LIZJ;
        return jFloatToRawIntBits;
    }

    /* renamed from: invoke-YEO4UFw$10, reason: not valid java name */
    public final long m3097invokeYEO4UFw$10(C386500Eyr c386500Eyr) {
        return C386400Eyh.LIZ(MathKt__MathJVMKt.roundToInt(c386500Eyr.LIZ), MathKt__MathJVMKt.roundToInt(c386500Eyr.LIZIZ));
    }

    /* renamed from: invoke-jTk7eUs$17, reason: not valid java name */
    public final C369730EUu m3101invokejTk7eUs$17(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
        return new C369730EUu(((Float) obj).floatValue());
    }

    /* renamed from: invoke-ozmzZPI$9, reason: not valid java name */
    public final C386500Eyr m3104invokeozmzZPI$9(long j) {
        return new C386500Eyr((int) (j >> 32), C0F47.LIZIZ(j));
    }

    /* renamed from: invoke-VqIyPBM$20, reason: not valid java name */
    public final C0FJU m3095invokeVqIyPBM$20(Object obj) {
        Integer num;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Integer num2 = null;
        if (obj2 != null) {
            num = (Integer) obj2;
        } else {
            num = null;
        }
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Object obj3 = list.get(1);
        if (obj3 != null) {
            num2 = (Integer) obj3;
        }
        Intrinsics.checkNotNull(num2);
        return new C0FJU(C0FJT.LIZ(iIntValue, num2.intValue()));
    }

    /* renamed from: invoke-ijrfgN4$18, reason: not valid java name */
    public final C0FBA m3100invokeijrfgN4$18(Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            int i = C0FBA.LJIIIIZZ;
            return new C0FBA(C0FBA.LJII);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return new C0FBA(C0FB9.LIZIZ(((Integer) obj).intValue()));
    }

    /* renamed from: invoke-XNhUCwk$21, reason: not valid java name */
    public final C0FIR m3096invokeXNhUCwk$21(Object obj) {
        Float f;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            C392090FIu[] c392090FIuArr = C0FIR.LIZIZ;
            return new C0FIR(C0FIR.LIZJ);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        C392090FIu c392090FIu = null;
        if (obj2 != null) {
            f = (Float) obj2;
        } else {
            f = null;
        }
        Intrinsics.checkNotNull(f);
        float fFloatValue = f.floatValue();
        Object obj3 = list.get(1);
        if (obj3 != null) {
            c392090FIu = (C392090FIu) obj3;
        }
        Intrinsics.checkNotNull(c392090FIu);
        return new C0FIR(C0FIE.LJ(fFloatValue, c392090FIu.LIZ));
    }

    /* renamed from: invoke-x-9fifI$19, reason: not valid java name */
    public final C0EYM m3108invokex9fifI$19(Object obj) {
        Float f;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            int i = C0EYM.LJ;
            return new C0EYM(C0EYM.LIZLLL);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Float f2 = null;
        if (obj2 != null) {
            f = (Float) obj2;
        } else {
            f = null;
        }
        Intrinsics.checkNotNull(f);
        float fFloatValue = f.floatValue();
        Object obj3 = list.get(1);
        if (obj3 != null) {
            f2 = (Float) obj3;
        }
        Intrinsics.checkNotNull(f2);
        return new C0EYM(C0EX3.LIZ(fFloatValue, f2.floatValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return (InterfaceC393270FNi) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return EnterExitTransitionKt.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        RelationMemberListViewModel viewModel = (RelationMemberListViewModel) obj;
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ViewModel viewModel = (ViewModel) obj;
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        return viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return String.valueOf(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return String.valueOf(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((InterfaceC370990EZq) obj).LJJJJIZL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC383980Eun it = (InterfaceC383980Eun) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((Number) obj).intValue();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((Number) obj).intValue();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return obj.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new SaveableStateHolderImpl((Map<Object, Map<String, List<Object>>>) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((BackwardsCompatNode) obj).LLFII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return C386030Ey6.LIZIZ(0.0f, 0.0f, null, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String str;
        if (obj != null) {
            str = (String) obj;
        } else {
            str = null;
        }
        Intrinsics.checkNotNull(str);
        return new C318850CVc(str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String str;
        if (obj != null) {
            str = (String) obj;
        } else {
            str = null;
        }
        Intrinsics.checkNotNull(str);
        return new C391960FIh(str);
    }

    public static /* synthetic */ Object invoke$115(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        obj.getClass();
        aFLambdaS360S0000000_8.m3089invoke58bKbWc$22(null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$118(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        obj.getClass();
        aFLambdaS360S0000000_8.m3093invokeKlQnJC8$23(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        ((C0F8F) obj).LIZ(SemanticsProperties.LJIIZILJ, Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        PopupLayout popupLayout = (PopupLayout) obj;
        if (popupLayout.isAttachedToWindow()) {
            popupLayout.LJIIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$13(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3102invokejoFl9I$3(((C386570Eyy) obj).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ContactFollowCondition it = (ContactFollowCondition) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getFollowStatus());
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        JsonBuilder Json = (JsonBuilder) obj;
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        PipelineDraweeControllerBuilder it = (PipelineDraweeControllerBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        GenericDraweeHierarchy it = (GenericDraweeHierarchy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ImageRequestBuilder it = (ImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$14(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C386570Eyy(aFLambdaS360S0000000_8.m3099invokegVRvYmI$4((C386500Eyr) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC389260F7x it = (InterfaceC389260F7x) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC389260F7x it = (InterfaceC389260F7x) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        KMPTabUIInfo it = (KMPTabUIInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.LIZ);
    }

    public static /* synthetic */ Object invoke$15(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3086invoke0680j_4$5(((C386750EzG) obj).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        OperationCard it = (OperationCard) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        KMPTabUIInfo it = (KMPTabUIInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        JsonBuilder Json = (JsonBuilder) obj;
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        JsonBuilder Json = (JsonBuilder) obj;
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMUserDataElement it = (IMUserDataElement) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.name();
    }

    public static /* synthetic */ Object invoke$16(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C386750EzG(aFLambdaS360S0000000_8.m3106invokeu2uoSUM$6((C373210EdQ) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C377180Ejp it = (C377180Ejp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        LocalizeUserEntity it = (LocalizeUserEntity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uidValue = it.getUidValue();
        if (uidValue == null) {
            return "";
        }
        return uidValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMUser iMUser = new IMUser();
        iMUser.setUid(it);
        return iMUser;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C373210EdQ(((Number) obj).floatValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382240Erz build = (C382240Erz) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C381740ErB it = (C381740ErB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C381740ErB it = (C381740ErB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Float.valueOf(((C373210EdQ) obj).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382600EsZ c382600EsZ = (C382600EsZ) obj;
        Intrinsics.checkNotNull(c382600EsZ);
        FriendListTest.LIZJ("本地异步读", c382600EsZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382600EsZ c382600EsZ = (C382600EsZ) obj;
        Intrinsics.checkNotNull(c382600EsZ);
        FriendListTest.LIZJ("本地优先读", c382600EsZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382600EsZ c382600EsZ = (C382600EsZ) obj;
        Intrinsics.checkNotNull(c382600EsZ);
        FriendListTest.LIZJ("网络读", c382600EsZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382600EsZ c382600EsZ = (C382600EsZ) obj;
        Intrinsics.checkNotNull(c382600EsZ);
        FriendListTest.LIZJ("同时读", c382600EsZ);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$19(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3085invokegyyYBs$7(((C387380F0r) obj).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        if (((Throwable) obj) instanceof CancellationException) {
            FakeFamiliarDotHelper.LIZ("showFakeDotDelay: job is cancelled");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IDanmakuMask it = (IDanmakuMask) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.updateMaskPath(null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        JsonBuilder Json = (JsonBuilder) obj;
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C1754270vdu.LJI().forceRefresh();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$20(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C387380F0r(aFLambdaS360S0000000_8.m3092invokeBjo55l4$8((C386500Eyr) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AIAddAIDoubleViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AIBlockTitleViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AIDetailViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AIDisabledHeaderViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AIMemberViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AISettingViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AIUseGuideHolder(it);
    }

    public static /* synthetic */ Object invoke$21(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3104invokeozmzZPI$9(((C0F47) obj).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        RelationMemberListViewModel viewModel = (RelationMemberListViewModel) obj;
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        viewModel.x = true;
        return viewModel;
    }

    public static /* synthetic */ Object invoke$22(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C0F47(aFLambdaS360S0000000_8.m3097invokeYEO4UFw$10((C386500Eyr) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMContactWriteAction.LIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C378810EmS it = (C378810EmS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMUser it = (IMUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMUser it = (IMUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMUser it = (IMUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C373210EdQ(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMUserColumnsV2 it = (IMUserColumnsV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.name();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ContactFollowCondition it = (ContactFollowCondition) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getFollowStatus());
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Integer.valueOf((int) ((C373210EdQ) obj).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC377640EkZ it = (InterfaceC377640EkZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C377630EkY(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C377180Ejp it = (C377180Ejp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* synthetic */ Object invoke$25(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3103invokek4lQ0M$11(((C0EYM) obj).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String name = ((Field) obj).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C376470Eig it = (C376470Eig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* synthetic */ Object invoke$26(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C0EYM(aFLambdaS360S0000000_8.m3105invoketuRUvjQ$12((C386500Eyr) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C378970Emi updateList = (C378970Emi) obj;
        Intrinsics.checkNotNullParameter(updateList, "$this$updateList");
        updateList.LJIIJ();
        updateList.LJII = false;
        return updateList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C378970Emi updateList = (C378970Emi) obj;
        Intrinsics.checkNotNullParameter(updateList, "$this$updateList");
        updateList.LJII = false;
        return updateList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        MateApplyFragment mateApplyFragment = new MateApplyFragment();
        mateApplyFragment.setArguments((Bundle) obj);
        return mateApplyFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382830Esw mate = (C382830Esw) obj;
        Intrinsics.checkNotNullParameter(mate, "$this$mate");
        mate.LIZ = true;
        mate.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382870Et0 privacy = (C382870Et0) obj;
        Intrinsics.checkNotNullParameter(privacy, "$this$privacy");
        privacy.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C370530EXw c370530EXw = (C370530EXw) obj;
        return new C386490Eyq(c370530EXw.LIZ, c370530EXw.LIZIZ, c370530EXw.LIZJ, c370530EXw.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382880Et1 userActive = (C382880Et1) obj;
        Intrinsics.checkNotNullParameter(userActive, "$this$userActive");
        userActive.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382850Esy closeFriend = (C382850Esy) obj;
        Intrinsics.checkNotNullParameter(closeFriend, "$this$closeFriend");
        closeFriend.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        DuxSearchBar.Config updateSearchBarConfig = (DuxSearchBar.Config) obj;
        Intrinsics.checkNotNullParameter(updateSearchBarConfig, "$this$updateSearchBarConfig");
        updateSearchBarConfig.LJIILIIL = FriendsListUtils.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382830Esw mate = (C382830Esw) obj;
        Intrinsics.checkNotNullParameter(mate, "$this$mate");
        mate.LIZ = true;
        mate.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382870Et0 privacy = (C382870Et0) obj;
        Intrinsics.checkNotNullParameter(privacy, "$this$privacy");
        privacy.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382880Et1 userActive = (C382880Et1) obj;
        Intrinsics.checkNotNullParameter(userActive, "$this$userActive");
        userActive.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382850Esy closeFriend = (C382850Esy) obj;
        Intrinsics.checkNotNullParameter(closeFriend, "$this$closeFriend");
        closeFriend.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C386490Eyq c386490Eyq = (C386490Eyq) obj;
        return new C370530EXw(c386490Eyq.LIZ, c386490Eyq.LIZIZ, c386490Eyq.LIZJ, c386490Eyq.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        MateModel it = (MateModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* synthetic */ Object invoke$29(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3107invokeuvyYCjk$13(((C387000Ezf) obj).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$30(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C387000Ezf(aFLambdaS360S0000000_8.m3090invoke7Ah8Wj8$14((C386500Eyr) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getNewFriendCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getMateCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C379200En5) it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getIdlTableName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C379380EnN it = (C379380EnN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ.name();
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C379380EnN it = (C379380EnN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ.name();
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Boolean) it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getIdlTableName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getIdlTableName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ApiTable it = (ApiTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C379650Eno it = (C379650Eno) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C379650Eno it = (C379650Eno) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new ScrollState(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Intrinsics.checkNotNullParameter((C0LWJ) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC383980Eun it = (InterfaceC383980Eun) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AbstractC727990SaI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Sequence it = (Sequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.iterator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Iterable it = (Iterable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.iterator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        CoroutineContext.Element element = (CoroutineContext.Element) obj;
        if (element instanceof CoroutineDispatcher) {
            return (CoroutineDispatcher) element;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        CoroutineContext.Element element = (CoroutineContext.Element) obj;
        if (element instanceof ExecutorCoroutineDispatcher) {
            return (ExecutorCoroutineDispatcher) element;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Boolean.valueOf(!(((InterfaceC387150Ezu) obj) instanceof C387090Ezo));
    }

    public static /* synthetic */ Object invoke$59(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3087invoke3ESFkO8$15(((C0FLD) obj).LIZ);
    }

    public static /* synthetic */ Object invoke$6(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3091invoke8_81llA$0(((C0FBA) obj).LIZ);
    }

    public static /* synthetic */ Object invoke$60(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3088invoke3ESFkO8$16(((C0FLD) obj).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Boolean.valueOf(C392650FKy.LJI((FocusTargetNode) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Boolean.valueOf(C392650FKy.LJI((FocusTargetNode) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) obj;
        backwardsCompatNode.o = true;
        C0FG0.LIZ(backwardsCompatNode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((C0FKF) obj).LIZLLL().LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((C0FKF) obj).LIZLLL().LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((C0FKF) obj).LIZLLL().LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((C0FKF) obj).LIZLLL().LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC392340FJt interfaceC392340FJt = ((NodeCoordinator) obj).A;
        if (interfaceC392340FJt != null) {
            interfaceC392340FJt.invalidate();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ObserverNodeOwnerScope observerNodeOwnerScope = (ObserverNodeOwnerScope) obj;
        if (observerNodeOwnerScope.LJJ()) {
            observerNodeOwnerScope.a.LJLLI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        if (layoutNode.LJJIJIL()) {
            layoutNode.LJJJJJL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        if (layoutNode.LJJIJIL()) {
            layoutNode.LJJJJJL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        if (layoutNode.LJJIJIL()) {
            layoutNode.LJJJJIZL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$8(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return aFLambdaS360S0000000_8.m3098invoke__ExYCQ$1(((C0F73) obj).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        if (layoutNode.LJJIJIL()) {
            layoutNode.LJJJJIZL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        if (layoutNode.LJJIJIL()) {
            LayoutNode.LJJJJJ(layoutNode, false, 3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        if (layoutNode.LJJIJIL()) {
            LayoutNode.LJJJJL(layoutNode, false, 3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        if (layoutNode.LJJIJIL()) {
            layoutNode.LJJIJIIJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Boolean.valueOf(((LayoutNode) obj).x.LIZJ(8));
    }

    public static /* synthetic */ Object invoke$9(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C0F73(aFLambdaS360S0000000_8.m3094invokeLIALnN8$2((C386500Eyr) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Boolean.valueOf(C0FH8.LIZ(obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Boolean.valueOf(((LayoutNode) obj).x.LIZJ(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object parent = it.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object tag = it.getTag(R.id._4tb_res_0x7f0ac7b5);
        if (tag instanceof OnBackPressedDispatcherOwner) {
            return (OnBackPressedDispatcherOwner) tag;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return new C387540F1h(((Integer) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        return new C392010FIm(C0FJ0.LIZ.LIZ((String) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return new C0FIX(((Integer) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ((AndroidViewHolder) obj).getHandler().post(new Runnable() { // from class: X.0FNa
            @Override // java.lang.Runnable
            public final void run() {
                ((Function0) null).invoke();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(R.id._4td_res_0x7f0ac7b7);
        if (tag instanceof ViewModelStoreOwner) {
            return (ViewModelStoreOwner) tag;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(R.id._4tc_res_0x7f0ac7b6);
        if (tag instanceof SavedStateRegistryOwner) {
            return (SavedStateRegistryOwner) tag;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        FamiliarUserList it = (FamiliarUserList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C397640Fbj(it.status_code, it.LJJLIIIJLLLLLLLZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C844080Wx9.LIZIZ("SwitchLessonPageFragmentPresenter", ExceptionsKt__ExceptionsKt.stackTraceToString(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual((String) obj, AppWidgetKey.DESKTOP_ICON_HANGOUT.getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object v) {
        Intrinsics.checkNotNullParameter(v, "v");
        String simpleName = Reflection.getOrCreateKotlinClass(Boolean.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        return new KLiveDataFlow(v, simpleName, new Function1<Boolean, String>() { // from class: X.0EcS
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(Boolean bool) {
                String str;
                String string = null;
                if (bool != null) {
                    try {
                        Json.Default r1 = Json.Default;
                        if (!(bool instanceof Boolean)) {
                            bool = null;
                        }
                        r1.getSerializersModule();
                        string = r1.encodeToJsonElement(BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), bool).toString();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.ba.RoomBaseContext$special$$inlined$mutable$default$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        str = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(string);
                str = string;
                if (Result.m1869exceptionOrNullimpl(str) != null) {
                    return "";
                }
                return str;
            }
        }, new Function1<String, Boolean>() { // from class: X.0EcU
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String str) {
                Boolean bool;
                Object objDecodeFromString;
                String str2 = str;
                if (str2 == null) {
                    objDecodeFromString = null;
                } else {
                    try {
                        Json.Default r1 = Json.Default;
                        r1.getSerializersModule();
                        objDecodeFromString = r1.decodeFromString(BooleanSerializer.INSTANCE, str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.ba.RoomBaseContext$special$$inlined$mutable$default$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        bool = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(objDecodeFromString);
                bool = objDecodeFromString;
                if (Result.m1869exceptionOrNullimpl(bool) != null) {
                    return null;
                }
                return bool;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object v) {
        Intrinsics.checkNotNullParameter(v, "v");
        String simpleName = Reflection.getOrCreateKotlinClass(Integer.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        return new KLiveDataFlow(v, simpleName, new Function1<Integer, String>() { // from class: X.0EcQ
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(Integer num) {
                String str;
                String string = null;
                if (num != null) {
                    try {
                        Json.Default r1 = Json.Default;
                        if (!(num instanceof Integer)) {
                            num = null;
                        }
                        r1.getSerializersModule();
                        string = r1.encodeToJsonElement(BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), num).toString();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.ba.RoomBaseContext$special$$inlined$mutable$default$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        str = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(string);
                str = string;
                if (Result.m1869exceptionOrNullimpl(str) != null) {
                    return "";
                }
                return str;
            }
        }, new Function1<String, Integer>() { // from class: X.0EcV
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Integer invoke(String str) {
                Integer num;
                Object objDecodeFromString;
                String str2 = str;
                if (str2 == null) {
                    objDecodeFromString = null;
                } else {
                    try {
                        Json.Default r1 = Json.Default;
                        r1.getSerializersModule();
                        objDecodeFromString = r1.decodeFromString(IntSerializer.INSTANCE, str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.ba.RoomBaseContext$special$$inlined$mutable$default$2$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        num = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(objDecodeFromString);
                num = objDecodeFromString;
                if (Result.m1869exceptionOrNullimpl(num) != null) {
                    return null;
                }
                return num;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object v) {
        Intrinsics.checkNotNullParameter(v, "v");
        String simpleName = Reflection.getOrCreateKotlinClass(Boolean.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        return new KLiveDataFlow(v, simpleName, new Function1<Boolean, String>() { // from class: X.0EcT
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(Boolean bool) {
                String str;
                String string = null;
                if (bool != null) {
                    try {
                        Json.Default r1 = Json.Default;
                        if (!(bool instanceof Boolean)) {
                            bool = null;
                        }
                        r1.getSerializersModule();
                        string = r1.encodeToJsonElement(BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), bool).toString();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.r.dis.DiscoveryContext$special$$inlined$mutable$default$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        str = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(string);
                str = string;
                if (Result.m1869exceptionOrNullimpl(str) != null) {
                    return "";
                }
                return str;
            }
        }, new Function1<String, Boolean>() { // from class: X.0EcX
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String str) {
                Boolean bool;
                Object objDecodeFromString;
                String str2 = str;
                if (str2 == null) {
                    objDecodeFromString = null;
                } else {
                    try {
                        Json.Default r1 = Json.Default;
                        r1.getSerializersModule();
                        objDecodeFromString = r1.decodeFromString(BooleanSerializer.INSTANCE, str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.r.dis.DiscoveryContext$special$$inlined$mutable$default$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        bool = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(objDecodeFromString);
                bool = objDecodeFromString;
                if (Result.m1869exceptionOrNullimpl(bool) != null) {
                    return null;
                }
                return bool;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object v) {
        Intrinsics.checkNotNullParameter(v, "v");
        String simpleName = Reflection.getOrCreateKotlinClass(Integer.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        return new KLiveDataFlow(v, simpleName, new Function1<Integer, String>() { // from class: X.0EcR
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(Integer num) {
                String str;
                String string = null;
                if (num != null) {
                    try {
                        Json.Default r1 = Json.Default;
                        if (!(num instanceof Integer)) {
                            num = null;
                        }
                        r1.getSerializersModule();
                        string = r1.encodeToJsonElement(BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), num).toString();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.r.dis.DiscoveryContext$special$$inlined$mutable$default$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        str = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(string);
                str = string;
                if (Result.m1869exceptionOrNullimpl(str) != null) {
                    return "";
                }
                return str;
            }
        }, new Function1<String, Integer>() { // from class: X.0EcW
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Integer invoke(String str) {
                Integer num;
                Object objDecodeFromString;
                String str2 = str;
                if (str2 == null) {
                    objDecodeFromString = null;
                } else {
                    try {
                        Json.Default r1 = Json.Default;
                        r1.getSerializersModule();
                        objDecodeFromString = r1.decodeFromString(IntSerializer.INSTANCE, str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.r.dis.DiscoveryContext$special$$inlined$mutable$default$2$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        num = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(objDecodeFromString);
                num = objDecodeFromString;
                if (Result.m1869exceptionOrNullimpl(num) != null) {
                    return null;
                }
                return num;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        boolean z;
        Set it = (Set) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.contains("videoFooterStruct") && !it.contains("viewControlStruct")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMUser iMUser;
        String uid;
        InterfaceC375520Eh9 it = (InterfaceC375520Eh9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof IMUser) && (iMUser = (IMUser) it) != null && (uid = iMUser.getUid()) != null) {
            return uid;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
        ApiTable.Companion.getClass();
        return c381700Er7.LJIILL(ApiTable.BasicUserV2, RequestSource.CLOSE_FRIENDS, 6000L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C381700Er7.LIZIZ.LJIILL(ApiTable.BasicUser, RequestSource.CLOSE_FRIENDS, 6000L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C379200En5 c379200En5 = (C379200En5) obj;
        Intrinsics.checkNotNull(c379200En5);
        C382270Es2 c382270Es2LIZ = CloseFriendsUCHelper.LIZ(c379200En5);
        if (!c382270Es2LIZ.LIZ.isEmpty()) {
            CloseFriendsEventCenter.LIZ(c382270Es2LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        boolean z;
        Set it = (Set) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.contains("videoFooterStruct") && !it.contains("viewControlStruct")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String linkSchema = IMGroupAssistantAIGuideSettings.LIZ().getLinkSchema();
        if (linkSchema == null) {
            linkSchema = "";
        }
        C1726060uuP.LIZJ(linkSchema, "group_assistant_ai_use_guide", "smart_router");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cb0, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.exview.ImImageView");
        return (ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cb2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.exview.ImImageView");
        return (ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C378810EmS it = (C378810EmS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMContactAdaptDataLayer.LIZ.getClass();
        return IMContactAdaptDataLayer.LIZJ.invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getUidS(), C0FQE.LIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getUidS(), C0FQE.LIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        LocalizeFollowEntity it = (LocalizeFollowEntity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFollowStatus() == 2) {
            it.setFollowStatus(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC377640EkZ it = (InterfaceC377640EkZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final C377630EkY c377630EkY = new C377630EkY(it);
        return new InterfaceC376930EjQ<E>(c377630EkY) { // from class: X.0Eka
            public final InterfaceC376930EjQ<E> LIZ;

            @Override // X.InterfaceC377640EkZ
            public final String LJII() {
                return "Soft";
            }

            @Override // X.InterfaceC377640EkZ
            public final String LJIIIIZZ() {
                return this.LIZ.LJIIIIZZ();
            }

            @Override // X.InterfaceC377640EkZ
            public final String tableName() {
                return this.LIZ.tableName();
            }

            {
                Intrinsics.checkNotNullParameter(c377630EkY, "dao");
                this.LIZ = c377630EkY;
            }

            @Override // X.InterfaceC377640EkZ
            public final C377670Ekc LIZJ(C377810Ekq whereExpression) {
                Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
                return this.LIZ.LIZJ(LJIIIZ(whereExpression));
            }

            @Override // X.InterfaceC377640EkZ
            public final C377670Ekc<Integer> LIZLLL(C377810Ekq whereExpression) {
                Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
                return this.LIZ.LIZLLL(LJIIIZ(whereExpression));
            }

            public static C377810Ekq LJIIIZ(C377810Ekq c377810Ekq) {
                C377810Ekq c377810EkqLIZIZ;
                InterfaceC376690Ej2 interfaceC376690Ej2 = c377810Ekq.LIZIZ;
                C378300Eld c378300Eld = new C378300Eld("deleted", 1);
                if (!c377810Ekq.LIZ && interfaceC376690Ej2 != null) {
                    c377810EkqLIZIZ = C377590EkU.LIZIZ(new C378340Elh(c378300Eld, interfaceC376690Ej2, CombinationOperator.AND));
                } else {
                    c377810EkqLIZIZ = C377590EkU.LIZIZ(c378300Eld);
                }
                c377810EkqLIZIZ.LIZJ = c377810Ekq.LIZJ;
                return c377810EkqLIZIZ;
            }

            @Override // X.InterfaceC377640EkZ
            public final C377670Ekc<Unit> LIZ(C377810Ekq whereExpression) {
                Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
                Long lValueOf = Long.valueOf(1);
                LocalizeColumnType localizeColumnType = LocalizeColumnType.Integer;
                return this.LIZ.LJI(CollectionsKt__CollectionsKt.listOf((Object[]) new C378200ElT[]{new C378200ElT(lValueOf, localizeColumnType), new C378200ElT(Long.valueOf(System.currentTimeMillis()), localizeColumnType)}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deleted", "modify_time"}), whereExpression);
            }

            @Override // X.InterfaceC377640EkZ
            public final C377670Ekc<Unit> LIZIZ(List<? extends E> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                Iterator<T> it2 = items.iterator();
                while (it2.hasNext()) {
                    InterfaceC377530EkO interfaceC377530EkO = (InterfaceC377530EkO) it2.next();
                    interfaceC377530EkO.setDeleted(0);
                    interfaceC377530EkO.setModifyTime(System.currentTimeMillis());
                }
                return this.LIZ.LIZIZ(items);
            }

            @Override // X.InterfaceC377640EkZ
            public final C377670Ekc LJ(List columns, C377810Ekq whereExpression) {
                Intrinsics.checkNotNullParameter(columns, "columns");
                Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
                return this.LIZ.LJ(columns, LJIIIZ(whereExpression));
            }

            @Override // X.InterfaceC377640EkZ
            public final C377670Ekc<Unit> LJFF(C377910El0 columnValue, C377810Ekq whereExpression) {
                Intrinsics.checkNotNullParameter(columnValue, "columnValue");
                Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
                return this.LIZ.LJFF(columnValue, whereExpression);
            }

            @Override // X.InterfaceC377640EkZ
            public final C377670Ekc<Unit> LJI(List<C378200ElT> values, List<String> columns, C377810Ekq whereExpression) {
                Intrinsics.checkNotNullParameter(values, "values");
                Intrinsics.checkNotNullParameter(columns, "columns");
                Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
                return this.LIZ.LJI(values, columns, whereExpression);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC377640EkZ it = (InterfaceC377640EkZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C377630EkY c377630EkY = new C377630EkY(it);
        c377630EkY.LIZIZ = new InterfaceC377540EkP<E>() { // from class: X.0EkN
            @Override // X.InterfaceC377540EkP
            public final void LIZ(List<? extends E> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                Iterator<T> it2 = items.iterator();
                while (it2.hasNext()) {
                    InterfaceC377530EkO interfaceC377530EkO = (InterfaceC377530EkO) it2.next();
                    Intrinsics.checkNotNullParameter(interfaceC377530EkO, "<this>");
                    interfaceC377530EkO.setDeleted(0);
                    interfaceC377530EkO.setModifyTime(0L);
                    interfaceC377530EkO.setSyncTime(System.currentTimeMillis());
                }
            }
        };
        return c377630EkY;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count:");
        sb.append(it.size());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C377270Ejy it = (C377270Ejy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<Object> list = it.LIZIZ;
        if (!(list instanceof List)) {
            list = null;
        }
        return new C377380Ek9(list);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Bundle bundle = (Bundle) obj;
        MateListManageFragment mateListManageFragment = new MateListManageFragment();
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("list_container_mode", 2);
        mateListManageFragment.setArguments(bundle);
        return mateListManageFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        SRException sRExceptionLIZ;
        C382600EsZ c382600EsZ = (C382600EsZ) obj;
        if ((c382600EsZ.LIZ instanceof C382590EsY) && (sRExceptionLIZ = c382600EsZ.LIZ()) != null) {
            throw sRExceptionLIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiChooseMusic requestSuggestLyricList ");
        sb.append(((Throwable) obj).getMessage());
        ToolsLogUtil.e(c432510Gqs, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C383920Euh it = (C383920Euh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NoticeSessionUtilsKt.runOnMain(C114C.LIZ, new ALambdaS839S0100000_8(it, 388));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadForCreateAigc, download success, ");
        sb.append(((File) obj).getPath());
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeQR, error, ");
        sb.append(((Throwable) obj).getMessage());
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api deleteAigcCode failed, ");
        sb.append(((Throwable) obj).getMessage());
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMutualList api failed, ");
        sb.append(SocialExtentionsKt.LIZ((Throwable) obj));
        RelationLog.i("friend_list_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C382570EsW.LIZ(C382560EsV.LIZ(it), C382160Err.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(SRFriendHelper.LIZ("count_observer"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("momentTab, onPublishFail ");
        sb.append(((Throwable) obj).getMessage());
        C2253271D1e.LJ("MomentPublishManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        UCDataSyncManager.LIZ = false;
        UCDataSyncManager.LIZIZ.onNext(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        UCDataSyncManager.LIZ = false;
        UCDataSyncManager.LIZIZ.onNext(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C379300EnF onUserMatch = (C379300EnF) obj;
        Intrinsics.checkNotNullParameter(onUserMatch, "$this$onUserMatch");
        UCMultiSyncManager.LIZ.LIZJ = SystemClock.elapsedRealtime();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        RelationLog.LIZ("double check error", String.valueOf(((Throwable) obj).getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FM6 c0fm6 = C0FM6.LIZLLL;
        C0FM6 c0fm62 = C0FM6.LIZLLL;
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        C0FLQ<C0FM6> c0flq = SemanticsProperties.LIZLLL;
        KProperty<Object>[] kPropertyArr2 = C0FLS.LIZ;
        c0flq.getClass();
        ((C0F8F) obj).LIZ(c0flq, c0fm62);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        AbstractC380560EpH it = (AbstractC380560EpH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(it);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C379650Eno it = (C379650Eno) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZIZ, AccountProxyService.userService().getCurUserId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C379650Eno it = (C379650Eno) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZIZ, AccountProxyService.userService().getCurUserId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        boolean z;
        if (((C373240EdT) obj).LJIIIIZZ == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List list = (List) obj;
        return new LazyListState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List list = (List) obj;
        return new LazyGridState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List list = (List) obj;
        return new LazyStaggeredGridState((int[]) list.get(0), (int[]) list.get(1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        C0FLQ<Boolean> c0flq = SemanticsProperties.LJIIL;
        KProperty<Object>[] kPropertyArr2 = C0FLS.LIZ;
        Boolean bool = Boolean.TRUE;
        c0flq.getClass();
        ((C0F8F) obj).LIZ(c0flq, bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FKF c0fkf = (C0FKF) obj;
        c0fkf.LIZLLL().LJ = c0fkf.LIZLLL().LIZLLL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C386560Eyx(get$arr$(6), new ALambdaS892S0100000_8((C0FBE) obj, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FKF c0fkf = (C0FKF) obj;
        c0fkf.LIZLLL().LJ = c0fkf.LIZLLL().LIZLLL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
        return Boolean.valueOf(!((InterfaceC392770FLk) obj).LJJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FLM c0flmLJIJJ = ((LayoutNode) obj).LJIJJ();
        boolean z = false;
        if (c0flmLJIJJ != null && c0flmLJIJJ.b) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$88(kotlin.jvm.internal.AFLambdaS360S0000000_8 r1, java.lang.Object r2) {
        /*
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            X.0FLM r2 = r2.LJIJJ()
            r1 = 1
            if (r2 == 0) goto L1c
            boolean r0 = r2.b
            if (r0 != r1) goto L1c
            X.0FLQ<X.0FLi<kotlin.jvm.functions.Function1<java.util.List<X.0FHh>, java.lang.Boolean>>> r0 = X.C392760FLj.LIZ
            X.0FLQ<X.0FLi<kotlin.jvm.functions.Function1<X.0FHw, java.lang.Boolean>>> r0 = X.C392760FLj.LJII
            boolean r0 = r2.LIZLLL(r0)
            if (r0 == 0) goto L1c
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L1c:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS360S0000000_8.invoke$88(kotlin.jvm.internal.AFLambdaS360S0000000_8, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FLM c0flmLJIJJ = ((LayoutNode) obj).LJIJJ();
        boolean z = false;
        if (c0flmLJIJJ != null && c0flmLJIJJ.b) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FLM c0flmLJIJJ = ((LayoutNode) obj).LJIJJ();
        boolean z = false;
        if (c0flmLJIJJ != null && c0flmLJIJJ.b) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Object objLIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = list.get(i);
            C0FAH c0fah = SaversKt.LJIJ;
            if ((Intrinsics.areEqual(obj2, Boolean.FALSE) && !(c0fah instanceof InterfaceC391010FEq)) || obj2 == null) {
                objLIZIZ = null;
            } else {
                objLIZIZ = c0fah.LIZIZ(obj2);
            }
            Intrinsics.checkNotNull(objLIZIZ);
            arrayList.add(objLIZIZ);
        }
        return new C0FIV(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
        List list = (List) obj;
        return new C0FIZ(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC388360F4l Canvas = (InterfaceC388360F4l) obj;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        C388380F4n.LIZIZ(Canvas, C0FB9.LIZLLL(4294907748L), C387000Ezf.LIZJ(Canvas.LIZIZ()) / 2, 0L, 0.0f, new C390400FCh(Canvas.LJJLIIIJJIZ(1), 0.0f, 0, 0, 30), 108);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        InterfaceC388360F4l Canvas = (InterfaceC388360F4l) obj;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        C388380F4n.LIZIZ(Canvas, C0FB9.LIZLLL(4294907748L), C387000Ezf.LIZJ(Canvas.LIZIZ()) / 2, 0L, 1.0f, new C390400FCh(Canvas.LJJLIIIJJIZ(1), 0.0f, 0, 0, 30), 100);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ApiTable.Companion.getClass();
        C379380EnN c379380EnN = new C379380EnN(ApiTable.BasicUserV2, true, true);
        C379460EnV c379460EnVLIZ = C379470EnW.LIZ();
        c379460EnVLIZ.LIZ(CollectionsKt__CollectionsJVMKt.listOf(c379380EnN));
        return C381700Er7.LIZIZ.LIZJ(ApiTable.CloseFriend, c379460EnVLIZ).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
        ApiTable apiTable = ApiTable.CloseFriend;
        C379460EnV c379460EnVLIZ = C379470EnW.LIZ();
        c379460EnVLIZ.LIZ(CollectionsKt__CollectionsJVMKt.listOf(new C379380EnN(ApiTable.BasicUser, true, false)));
        return c381700Er7.LIZJ(apiTable, c379460EnVLIZ).LIZ().map(new AFunctionS442S0100000_8((Function1) get$arr$(168), 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C379200En5 it = (C379200En5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<C379630Enm> list = it.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            ColorRingModel colorRingModel = ((C379630Enm) it2.next()).LJI;
            if (colorRingModel != null) {
                arrayList.add(colorRingModel);
            }
        }
        return new Pair(arrayList, it.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UserCenterResponse it = (UserCenterResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) it.getResult();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ColorRingModel colorRingModel = ((C379630Enm) it2.next()).LJI;
                if (colorRingModel != null) {
                    arrayList.add(colorRingModel);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382250Es0 it = (C382250Es0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(it.LIZ);
        sb.append(", from:");
        sb.append(it.LIZIZ.getValue());
        sb.append(", to:");
        sb.append(it.LIZJ.getValue());
        sb.append("),");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        FamiliarUserList familiarUserList = (FamiliarUserList) obj;
        InterfaceC381890ErQ interfaceC381890ErQLJIIIZ = C381700Er7.LIZIZ.LJIIIZ();
        if (interfaceC381890ErQLJIIIZ.LJFF()) {
            List<String> listLJJLIIIJLLLLLLLZ = familiarUserList.LJJLIIIJLLLLLLLZ();
            if (listLJJLIIIJLLLLLLLZ == null) {
                listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
            }
            List<String> listLJJLIIIJLJLI = familiarUserList.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI == null) {
                listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
            }
            interfaceC381890ErQLJIIIZ.LJII(listLJJLIIIJLLLLLLLZ, listLJJLIIIJLJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UserCenterResponse it = (UserCenterResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        UserCenterResponse<List<User>> userCenterResponseLIZ = C379680Enr.LIZ(it);
        if (userCenterResponseLIZ.isSuccess()) {
            List<User> result = userCenterResponseLIZ.getResult();
            if (result == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return result;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UserCenterResponse it = (UserCenterResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        UserCenterResponse<List<User>> userCenterResponseLIZ = C379680Enr.LIZ(it);
        if (userCenterResponseLIZ.isSuccess()) {
            List<User> result = userCenterResponseLIZ.getResult();
            if (result == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return result;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        if (commonSubscribePanelTask != null) {
            CommonSubscribePanelTaskManager.LIZ(commonSubscribePanelTask.LIZ, new C395010FUa(-2003, "首页页面切换", Integer.valueOf(commonSubscribePanelTask.hashCode()), false, null, 24));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CREATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFollowBothUsers error ");
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        sb.append(message);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String schema = ((GroupAssistantAIGrowthConfigModel) IMGroupAssistantAIGrowthSettings.LIZIZ.getValue()).getSchema();
        if (schema == null) {
            schema = "";
        }
        C1726060uuP.LIZJ(schema, "group_assistant_ai_use_guide", "smart_router");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C388960F6t(EnterExitTransitionKt.LIZ(C386030Ey6.LIZJ(220, 90, null, 4)).LIZIZ(EnterExitTransitionKt.LIZJ(C386030Ey6.LIZJ(220, 90, null, 4))), EnterExitTransitionKt.LIZIZ(C386030Ey6.LIZJ(90, 0, null, 6)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (!it.isGroupChat() ? !it.isSingleChat() : C1838840xqJ.LIZIZ.LIZJ().LJIIJ(it) || ConversationExtKt.LLD(it)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C378810EmS it = (C378810EmS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ) {
            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            List<String> list = it.LIZ;
            iMUserRepository.getClass();
            return IMUserRepository.LJJIJIIJIL(listEmptyList, list);
        }
        IMUserRepository iMUserRepository2 = IMUserRepository.LIZ;
        List<String> list2 = it.LIZ;
        List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        iMUserRepository2.getClass();
        return IMUserRepository.LJJIJIIJIL(list2, listEmptyList2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CREATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFollowBothUsers error ");
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        sb.append(message);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List<InterfaceC375520Eh9> list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (InterfaceC375520Eh9 interfaceC375520Eh9 : list) {
            if ((interfaceC375520Eh9 instanceof IMUser) && interfaceC375520Eh9 != null) {
                arrayList.add(interfaceC375520Eh9);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String strLIZJ;
        RecommendFans it = (RecommendFans) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (it.LIZLLL() != null && ((strLIZJ = it.LIZJ()) == null || strLIZJ.length() != 0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C380970Epw it = (C380970Epw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        String str = it.LIZIZ;
        if (str.length() <= 0) {
            str = it.LIZ;
        }
        sb.append(str);
        sb.append(".deleted != 1");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List<? extends User> listEmptyList;
        C382600EsZ it = (C382600EsZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ()) {
            C381900ErR c381900ErR = (C381900ErR) it.LIZIZ();
            if (c381900ErR == null || (listEmptyList = c381900ErR.LIZ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return C382570EsW.LIZJ(listEmptyList, it.LIZIZ);
        }
        Throwable thLIZ = it.LIZ();
        if (thLIZ == null) {
            thLIZ = new RuntimeException("error");
        }
        return C382570EsW.LIZIZ(thLIZ, it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadListByAffinity net error, code:");
        sb.append(ObjectExtKt.getStatusCode(-1, th));
        sb.append(". ");
        sb.append(th.getMessage());
        C382040Erf.LJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FamiliarUserList familiarUserList = (FamiliarUserList) it.getSecond();
        C381900ErR c381900ErR = new C381900ErR();
        List<String> listLJJLIIIJLLLLLLLZ = familiarUserList.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ == null) {
            listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listLJJLIIIJLLLLLLLZ, "<set-?>");
        c381900ErR.LIZIZ = listLJJLIIIJLLLLLLLZ;
        List<String> listLJJLIIIJLJLI = familiarUserList.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        c381900ErR.LIZ(listLJJLIIIJLJLI);
        List<? extends User> list = (List) it.getFirst();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        c381900ErR.LIZ = list;
        return c381900ErR;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FamiliarUserList familiarUserList = (FamiliarUserList) it.getSecond();
        C381900ErR c381900ErR = new C381900ErR();
        List<String> listLJJLIIIJLLLLLLLZ = familiarUserList.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ == null) {
            listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listLJJLIIIJLLLLLLLZ, "<set-?>");
        c381900ErR.LIZIZ = listLJJLIIIJLLLLLLLZ;
        List<String> listLJJLIIIJLJLI = familiarUserList.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        c381900ErR.LIZ(listLJJLIIIJLJLI);
        List<? extends User> list = (List) it.getFirst();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        c381900ErR.LIZ = list;
        return c381900ErR;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UserCenterResponse it = (UserCenterResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        UserCenterResponse<List<User>> userCenterResponseLIZ = C379680Enr.LIZ(it);
        if (userCenterResponseLIZ.isSuccess()) {
            List<User> result = userCenterResponseLIZ.getResult();
            if (result == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return result;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List<C380470Ep8> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        for (C380470Ep8 c380470Ep8 : it) {
            Intrinsics.checkNotNullParameter(c380470Ep8, "<this>");
            c380470Ep8.LJFF = 0;
            c380470Ep8.LJ = 0;
            c380470Ep8.LJI = 0;
            c380470Ep8.LJII = 0L;
            c380470Ep8.LJIIIIZZ = 0L;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        return new C388960F6t(EnterExitTransitionKt.LIZ(C386030Ey6.LIZJ(220, 90, null, 4)).LIZIZ(EnterExitTransitionKt.LIZJ(C386030Ey6.LIZJ(220, 90, null, 4))), EnterExitTransitionKt.LIZIZ(C386030Ey6.LIZJ(90, 0, null, 6)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C386840EzP c386840EzP = (C386840EzP) obj;
        c386840EzP.LIZ = 1332;
        c386840EzP.LIZ(0, Float.valueOf(0.0f)).LIZIZ = ProgressIndicatorKt.LIZIZ;
        c386840EzP.LIZ(666, Float.valueOf(290.0f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C386840EzP c386840EzP = (C386840EzP) obj;
        c386840EzP.LIZ = 1332;
        c386840EzP.LIZ(666, Float.valueOf(0.0f)).LIZIZ = ProgressIndicatorKt.LIZIZ;
        c386840EzP.LIZ(c386840EzP.LIZ, Float.valueOf(290.0f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Object objLIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = list.get(i);
            C0FAH c0fah = SaversKt.LIZJ;
            if ((Intrinsics.areEqual(obj2, Boolean.FALSE) && !(c0fah instanceof InterfaceC391010FEq)) || obj2 == null) {
                objLIZIZ = null;
            } else {
                objLIZIZ = c0fah.LIZIZ(obj2);
            }
            Intrinsics.checkNotNull(objLIZIZ);
            arrayList.add(objLIZIZ);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FJK c0fjk;
        C391970FIi c391970FIi;
        C0FIR c0fir;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        C0FIC c0fic = null;
        if (obj2 != null) {
            c0fjk = (C0FJK) obj2;
        } else {
            c0fjk = null;
        }
        Intrinsics.checkNotNull(c0fjk);
        int i = c0fjk.LIZ;
        Object obj3 = list.get(1);
        if (obj3 != null) {
            c391970FIi = (C391970FIi) obj3;
        } else {
            c391970FIi = null;
        }
        Intrinsics.checkNotNull(c391970FIi);
        int i2 = c391970FIi.LIZ;
        Object obj4 = list.get(2);
        C392090FIu[] c392090FIuArr = C0FIR.LIZIZ;
        C391890FIa c391890FIa = SaversKt.LJIILL;
        Boolean bool = Boolean.FALSE;
        if ((Intrinsics.areEqual(obj4, bool) && !(c391890FIa instanceof InterfaceC391010FEq)) || obj4 == null) {
            c0fir = null;
        } else {
            c0fir = (C0FIR) c391890FIa.LIZIZ(obj4);
        }
        Intrinsics.checkNotNull(c0fir);
        long j = c0fir.LIZ;
        Object obj5 = list.get(3);
        C0FIC c0fic2 = C0FIC.LIZJ;
        C0FAH c0fah = SaversKt.LJIIIZ;
        if ((!Intrinsics.areEqual(obj5, bool) || (c0fah instanceof InterfaceC391010FEq)) && obj5 != null) {
            c0fic = (C0FIC) c0fah.LIZIZ(obj5);
        }
        return new C0FIA(i, i2, j, c0fic, null, null, 0, Integer.MIN_VALUE, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FBA c0fba;
        C0EYM c0eym;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        int i = C0FBA.LJIIIIZZ;
        C391890FIa c391890FIa = SaversKt.LJIILJJIL;
        Boolean bool = Boolean.FALSE;
        Float f = null;
        if ((Intrinsics.areEqual(obj2, bool) && !(c391890FIa instanceof InterfaceC391010FEq)) || obj2 == null) {
            c0fba = null;
        } else {
            c0fba = (C0FBA) c391890FIa.LIZIZ(obj2);
        }
        Intrinsics.checkNotNull(c0fba);
        long j = c0fba.LIZ;
        Object obj3 = list.get(1);
        int i2 = C0EYM.LJ;
        C391890FIa c391890FIa2 = SaversKt.LJIILLIIL;
        if ((Intrinsics.areEqual(obj3, bool) && !(c391890FIa2 instanceof InterfaceC391010FEq)) || obj3 == null) {
            c0eym = null;
        } else {
            c0eym = (C0EYM) c391890FIa2.LIZIZ(obj3);
        }
        Intrinsics.checkNotNull(c0eym);
        long j2 = c0eym.LIZ;
        Object obj4 = list.get(2);
        if (obj4 != null) {
            f = (Float) obj4;
        }
        Intrinsics.checkNotNull(f);
        return new C0FD6(j, j2, f.floatValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FIR c0fir;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        C392090FIu[] c392090FIuArr = C0FIR.LIZIZ;
        C391890FIa c391890FIa = SaversKt.LJIILL;
        Boolean bool = Boolean.FALSE;
        C0FIR c0fir2 = null;
        if ((Intrinsics.areEqual(obj2, bool) && !(c391890FIa instanceof InterfaceC391010FEq)) || obj2 == null) {
            c0fir = null;
        } else {
            c0fir = (C0FIR) c391890FIa.LIZIZ(obj2);
        }
        Intrinsics.checkNotNull(c0fir);
        long j = c0fir.LIZ;
        Object obj3 = list.get(1);
        if ((!Intrinsics.areEqual(obj3, bool) || (c391890FIa instanceof InterfaceC391010FEq)) && obj3 != null) {
            c0fir2 = (C0FIR) c391890FIa.LIZIZ(obj3);
        }
        Intrinsics.checkNotNull(c0fir2);
        return new C0FIC(j, c0fir2.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C391850FHw c391850FHw;
        C0FJU c0fju;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        C0FAH c0fah = SaversKt.LIZ;
        Boolean bool = Boolean.FALSE;
        if ((Intrinsics.areEqual(obj2, bool) && !(c0fah instanceof InterfaceC391010FEq)) || obj2 == null) {
            c391850FHw = null;
        } else {
            c391850FHw = (C391850FHw) c0fah.LIZIZ(obj2);
        }
        Intrinsics.checkNotNull(c391850FHw);
        Object obj3 = list.get(1);
        int i = C0FJU.LIZJ;
        C0FAH c0fah2 = SaversKt.LJIIL;
        if ((Intrinsics.areEqual(obj3, bool) && !(c0fah2 instanceof InterfaceC391010FEq)) || obj3 == null) {
            c0fju = null;
        } else {
            c0fju = (C0FJU) c0fah2.LIZIZ(obj3);
        }
        Intrinsics.checkNotNull(c0fju);
        return new TextFieldValue(c391850FHw, c0fju.LIZ, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UserCenterResponse it = (UserCenterResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isSuccess()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<User> result = C379680Enr.LIZ(it).getResult();
        if (result != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : result) {
                if (C117F.LIZ(((User) obj2).getCloseFriendType())) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        UserCenterResponse it = (UserCenterResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) it.getResult();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                C379630Enm c379630Enm = (C379630Enm) obj2;
                int closeFriendType = 0;
                if (CloseFriendsRelationService.LIZIZ.getTwoWayCloseFriendEnable()) {
                    CloseFriendModel closeFriendModel = c379630Enm.LJII;
                    if (closeFriendModel != null && closeFriendModel.getCloseFriendType() == 3) {
                        arrayList.add(obj2);
                    }
                } else {
                    CloseFriendModel closeFriendModel2 = c379630Enm.LJII;
                    if (closeFriendModel2 != null) {
                        closeFriendType = closeFriendModel2.getCloseFriendType();
                    }
                    if (C117F.LIZ(closeFriendType)) {
                        arrayList.add(obj2);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BasicUserModel basicUserModel = ((C379630Enm) it2.next()).LIZJ;
                if (basicUserModel != null) {
                    arrayList2.add(basicUserModel);
                }
            }
            return arrayList2;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List<FriendList> listEmptyList;
        List<? extends User> list;
        C382600EsZ it = (C382600EsZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ()) {
            C381900ErR c381900ErR = (C381900ErR) it.LIZIZ();
            if (c381900ErR != null && (list = c381900ErR.LIZ) != null) {
                listEmptyList = C100S.LIZ(list);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return C382570EsW.LIZJ(CloseFriendsManageViewModelKt.LIZJ(listEmptyList), it.LIZIZ);
        }
        Throwable thLIZ = it.LIZ();
        if (thLIZ == null) {
            thLIZ = new RuntimeException("failed");
        }
        return C382570EsW.LIZIZ(thLIZ, it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String uid;
        C379590Eni it = (C379590Eni) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<C379630Enm> list = it.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            ColorRingModel colorRingModel = ((C379630Enm) it2.next()).LJI;
            if (colorRingModel != null) {
                arrayList.add(colorRingModel);
            }
        }
        List<C379630Enm> list2 = it.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            ColorRingModel colorRingModel2 = ((C379630Enm) it3.next()).LJI;
            if (colorRingModel2 != null && (uid = colorRingModel2.getUid()) != null) {
                arrayList2.add(uid);
            }
        }
        return new Pair(arrayList, arrayList2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String strValueOf;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            HashMap map = new HashMap();
            String uid = iMUser.getUid();
            if (uid == null) {
                uid = "";
            }
            map.put("to_user_id", uid);
            if (TextUtils.equals(iMUser.getUid(), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                strValueOf = "0";
            } else {
                strValueOf = String.valueOf(iMUser.getFollowStatus());
            }
            map.put("relation_tag", strValueOf);
            map.put("enter_from", "inner_push");
            map.put("enter_method", "inner_push");
            map.put("previous_page", "inner_push");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveNotificationWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveNotificationWidget$enterPersonalDetail$1", "invoke", "(Lcom/ss/android/ugc/aweme/im/service/model/IMUser;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        String strValueOf;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            HashMap map = new HashMap();
            String uid = iMUser.getUid();
            if (uid == null) {
                uid = "";
            }
            map.put("to_user_id", uid);
            if (TextUtils.equals(iMUser.getUid(), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                strValueOf = "0";
            } else {
                strValueOf = String.valueOf(iMUser.getFollowStatus());
            }
            map.put("relation_tag", strValueOf);
            map.put("enter_from", "inner_push");
            map.put("enter_method", "inner_push");
            map.put("previous_page", "inner_push");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB$enterPersonalDetail$1", "invoke", "(Lcom/ss/android/ugc/aweme/im/service/model/IMUser;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382860Esz build = (C382860Esz) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        AFLambdaS360S0000000_8 block = get$arr$(268);
        build.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(build.LIZ);
        AFLambdaS360S0000000_8 block2 = get$arr$(269);
        Intrinsics.checkNotNullParameter(block2, "block");
        block2.invoke(build.LIZIZ);
        AFLambdaS360S0000000_8 block3 = get$arr$(270);
        Intrinsics.checkNotNullParameter(block3, "block");
        block3.invoke(build.LIZLLL);
        AFLambdaS360S0000000_8 block4 = get$arr$(271);
        Intrinsics.checkNotNullParameter(block4, "block");
        block4.invoke(build.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C382860Esz build = (C382860Esz) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        AFLambdaS360S0000000_8 block = get$arr$(275);
        build.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(build.LIZ);
        AFLambdaS360S0000000_8 block2 = get$arr$(276);
        Intrinsics.checkNotNullParameter(block2, "block");
        block2.invoke(build.LIZIZ);
        AFLambdaS360S0000000_8 block3 = get$arr$(277);
        Intrinsics.checkNotNullParameter(block3, "block");
        block3.invoke(build.LIZLLL);
        AFLambdaS360S0000000_8 block4 = get$arr$(278);
        Intrinsics.checkNotNullParameter(block4, "block");
        block4.invoke(build.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object first = it.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        UserCenterResponse<List<User>> userCenterResponseLIZ = C379680Enr.LIZ((UserCenterResponse) first);
        Object second = it.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        FamiliarUserList familiarUserList = (FamiliarUserList) second;
        C381900ErR c381900ErR = new C381900ErR();
        List<String> listLJJLIIIJLLLLLLLZ = familiarUserList.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ == null) {
            listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listLJJLIIIJLLLLLLLZ, "<set-?>");
        c381900ErR.LIZIZ = listLJJLIIIJLLLLLLLZ;
        List<String> listLJJLIIIJLJLI = familiarUserList.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        c381900ErR.LIZ(listLJJLIIIJLJLI);
        List<User> result = userCenterResponseLIZ.getResult();
        if (result == null) {
            result = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(result, "<set-?>");
        c381900ErR.LIZ = result;
        return c381900ErR;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List<User> listEmptyList;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object first = it.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        UserCenterResponse<List<User>> userCenterResponseLIZ = C379680Enr.LIZ((UserCenterResponse) first);
        if (!userCenterResponseLIZ.isSuccess() || (listEmptyList = userCenterResponseLIZ.getResult()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C381900ErR c381900ErR = new C381900ErR();
        Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
        c381900ErR.LIZ = listEmptyList;
        List<String> listLJJLIIIJLLLLLLLZ = ((FamiliarUserList) it.getSecond()).LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ == null) {
            listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listLJJLIIIJLLLLLLLZ, "<set-?>");
        c381900ErR.LIZIZ = listLJJLIIIJLLLLLLLZ;
        List<String> listLJJLIIIJLJLI = ((FamiliarUserList) it.getSecond()).LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        c381900ErR.LIZ(listLJJLIIIJLJLI);
        return c381900ErR;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        NodeCoordinator nodeCoordinator = (NodeCoordinator) obj;
        if (nodeCoordinator.LJJ()) {
            C392350FJu c392350FJu = nodeCoordinator.w;
            if (c392350FJu == null) {
                nodeCoordinator.LLII(true);
            } else {
                C392350FJu c392350FJu2 = NodeCoordinator.E;
                c392350FJu2.getClass();
                c392350FJu2.LIZ = c392350FJu.LIZ;
                c392350FJu2.LIZIZ = c392350FJu.LIZIZ;
                c392350FJu2.LIZJ = c392350FJu.LIZJ;
                c392350FJu2.LIZLLL = c392350FJu.LIZLLL;
                c392350FJu2.LJ = c392350FJu.LJ;
                c392350FJu2.LJFF = c392350FJu.LJFF;
                c392350FJu2.LJI = c392350FJu.LJI;
                c392350FJu2.LJII = c392350FJu.LJII;
                c392350FJu2.LJIIIIZZ = c392350FJu.LJIIIIZZ;
                nodeCoordinator.LLII(true);
                if (c392350FJu2.LIZ != c392350FJu.LIZ || c392350FJu2.LIZIZ != c392350FJu.LIZIZ || c392350FJu2.LIZJ != c392350FJu.LIZJ || c392350FJu2.LIZLLL != c392350FJu.LIZLLL || c392350FJu2.LJ != c392350FJu.LJ || c392350FJu2.LJFF != c392350FJu.LJFF || c392350FJu2.LJI != c392350FJu.LJI || c392350FJu2.LJII != c392350FJu.LJII || c392350FJu2.LJIIIIZZ != c392350FJu.LJIIIIZZ) {
                    LayoutNode layoutNode = nodeCoordinator.i;
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
                    if (layoutNodeLayoutDelegate.LJIILIIL > 0) {
                        if (layoutNodeLayoutDelegate.LJIIL || layoutNodeLayoutDelegate.LJIIJJI) {
                            layoutNode.LJJJJJL(false);
                        }
                        layoutNodeLayoutDelegate.LJIILJJIL.LJJLI();
                    }
                    C0FK8 c0fk8 = layoutNode.i;
                    if (c0fk8 != null) {
                        c0fk8.LJIIL(layoutNode);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        List list;
        List list2;
        String str;
        List list3;
        List list4;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list5 = (List) obj;
        Object obj2 = list5.get(1);
        C0FAH c0fah = SaversKt.LIZIZ;
        Boolean bool = Boolean.FALSE;
        List list6 = null;
        if ((Intrinsics.areEqual(obj2, bool) && !(c0fah instanceof InterfaceC391010FEq)) || obj2 == null) {
            list = null;
        } else {
            list = (List) c0fah.LIZIZ(obj2);
        }
        Object obj3 = list5.get(2);
        if ((Intrinsics.areEqual(obj3, bool) && !(c0fah instanceof InterfaceC391010FEq)) || obj3 == null) {
            list2 = null;
        } else {
            list2 = (List) c0fah.LIZIZ(obj3);
        }
        Object obj4 = list5.get(0);
        if (obj4 != null) {
            str = (String) obj4;
        } else {
            str = null;
        }
        Intrinsics.checkNotNull(str);
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            list3 = list;
        } else {
            list3 = null;
        }
        if (list2 != null) {
            if (list2.isEmpty()) {
                list2 = null;
            }
            list4 = list2;
        } else {
            list4 = null;
        }
        Object obj5 = list5.get(3);
        if ((!Intrinsics.areEqual(obj5, bool) || (c0fah instanceof InterfaceC391010FEq)) && obj5 != null) {
            list6 = (List) c0fah.LIZIZ(obj5);
        }
        return new C391850FHw(str, list3, list4, list6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        AnnotationType annotationType;
        Integer num;
        Integer num2;
        String str;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Object objLIZIZ = null;
        if (obj2 != null) {
            annotationType = (AnnotationType) obj2;
        } else {
            annotationType = null;
        }
        Intrinsics.checkNotNull(annotationType);
        Object obj3 = list.get(2);
        if (obj3 != null) {
            num = (Integer) obj3;
        } else {
            num = null;
        }
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Object obj4 = list.get(3);
        if (obj4 != null) {
            num2 = (Integer) obj4;
        } else {
            num2 = null;
        }
        Intrinsics.checkNotNull(num2);
        int iIntValue2 = num2.intValue();
        Object obj5 = list.get(4);
        if (obj5 != null) {
            str = (String) obj5;
        } else {
            str = null;
        }
        Intrinsics.checkNotNull(str);
        int i = C391910FIc.LIZ[annotationType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Object obj6 = list.get(1);
                            if (obj6 != null) {
                                objLIZIZ = obj6;
                            }
                            Intrinsics.checkNotNull(objLIZIZ);
                            return new C391860FHx(iIntValue, iIntValue2, str, objLIZIZ);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Object obj7 = list.get(1);
                    C0FAH c0fah = SaversKt.LJ;
                    if ((!Intrinsics.areEqual(obj7, Boolean.FALSE) || (c0fah instanceof InterfaceC391010FEq)) && obj7 != null) {
                        objLIZIZ = c0fah.LIZIZ(obj7);
                    }
                    Intrinsics.checkNotNull(objLIZIZ);
                    return new C391860FHx(iIntValue, iIntValue2, str, objLIZIZ);
                }
                Object obj8 = list.get(1);
                C0FAH c0fah2 = SaversKt.LIZLLL;
                if ((!Intrinsics.areEqual(obj8, Boolean.FALSE) || (c0fah2 instanceof InterfaceC391010FEq)) && obj8 != null) {
                    objLIZIZ = c0fah2.LIZIZ(obj8);
                }
                Intrinsics.checkNotNull(objLIZIZ);
                return new C391860FHx(iIntValue, iIntValue2, str, objLIZIZ);
            }
            Object obj9 = list.get(1);
            C0FAH c0fah3 = SaversKt.LJI;
            if ((!Intrinsics.areEqual(obj9, Boolean.FALSE) || (c0fah3 instanceof InterfaceC391010FEq)) && obj9 != null) {
                objLIZIZ = c0fah3.LIZIZ(obj9);
            }
            Intrinsics.checkNotNull(objLIZIZ);
            return new C391860FHx(iIntValue, iIntValue2, str, objLIZIZ);
        }
        Object obj10 = list.get(1);
        C0FAH c0fah4 = SaversKt.LJFF;
        if ((!Intrinsics.areEqual(obj10, Boolean.FALSE) || (c0fah4 instanceof InterfaceC391010FEq)) && obj10 != null) {
            objLIZIZ = c0fah4.LIZIZ(obj10);
        }
        Intrinsics.checkNotNull(objLIZIZ);
        return new C391860FHx(iIntValue, iIntValue2, str, objLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        C0FBA c0fba;
        C0FIR c0fir;
        C387540F1h c387540F1h;
        C0FD4 c0fd4;
        C0FIK c0fik;
        String str;
        C0FIR c0fir2;
        C369730EUu c369730EUu;
        C0FIZ c0fiz;
        C0FIV c0fiv;
        C0FBA c0fba2;
        C0FIX c0fix;
        C0FD6 c0fd6;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        int i = C0FBA.LJIIIIZZ;
        C391890FIa c391890FIa = SaversKt.LJIILJJIL;
        Boolean bool = Boolean.FALSE;
        if ((Intrinsics.areEqual(obj2, bool) && !(c391890FIa instanceof InterfaceC391010FEq)) || obj2 == null) {
            c0fba = null;
        } else {
            c0fba = (C0FBA) c391890FIa.LIZIZ(obj2);
        }
        Intrinsics.checkNotNull(c0fba);
        long j = c0fba.LIZ;
        Object obj3 = list.get(1);
        C392090FIu[] c392090FIuArr = C0FIR.LIZIZ;
        C391890FIa c391890FIa2 = SaversKt.LJIILL;
        if ((Intrinsics.areEqual(obj3, bool) && !(c391890FIa2 instanceof InterfaceC391010FEq)) || obj3 == null) {
            c0fir = null;
        } else {
            c0fir = (C0FIR) c391890FIa2.LIZIZ(obj3);
        }
        Intrinsics.checkNotNull(c0fir);
        long j2 = c0fir.LIZ;
        Object obj4 = list.get(2);
        C387540F1h c387540F1h2 = C387540F1h.b;
        C0FAH c0fah = SaversKt.LJIIJ;
        if ((Intrinsics.areEqual(obj4, bool) && !(c0fah instanceof InterfaceC391010FEq)) || obj4 == null) {
            c387540F1h = null;
        } else {
            c387540F1h = (C387540F1h) c0fah.LIZIZ(obj4);
        }
        Object obj5 = list.get(3);
        if (obj5 != null) {
            c0fd4 = (C0FD4) obj5;
        } else {
            c0fd4 = null;
        }
        Object obj6 = list.get(4);
        if (obj6 != null) {
            c0fik = (C0FIK) obj6;
        } else {
            c0fik = null;
        }
        Object obj7 = list.get(6);
        if (obj7 != null) {
            str = (String) obj7;
        } else {
            str = null;
        }
        Object obj8 = list.get(7);
        if ((Intrinsics.areEqual(obj8, bool) && !(c391890FIa2 instanceof InterfaceC391010FEq)) || obj8 == null) {
            c0fir2 = null;
        } else {
            c0fir2 = (C0FIR) c391890FIa2.LIZIZ(obj8);
        }
        Intrinsics.checkNotNull(c0fir2);
        long j3 = c0fir2.LIZ;
        Object obj9 = list.get(8);
        C0FAH c0fah2 = SaversKt.LJIIJJI;
        if ((Intrinsics.areEqual(obj9, bool) && !(c0fah2 instanceof InterfaceC391010FEq)) || obj9 == null) {
            c369730EUu = null;
        } else {
            c369730EUu = (C369730EUu) c0fah2.LIZIZ(obj9);
        }
        Object obj10 = list.get(9);
        C0FAH c0fah3 = SaversKt.LJIIIIZZ;
        if ((Intrinsics.areEqual(obj10, bool) && !(c0fah3 instanceof InterfaceC391010FEq)) || obj10 == null) {
            c0fiz = null;
        } else {
            c0fiz = (C0FIZ) c0fah3.LIZIZ(obj10);
        }
        Object obj11 = list.get(10);
        C0FAH c0fah4 = SaversKt.LJIIZILJ;
        if ((Intrinsics.areEqual(obj11, bool) && !(c0fah4 instanceof InterfaceC391010FEq)) || obj11 == null) {
            c0fiv = null;
        } else {
            c0fiv = (C0FIV) c0fah4.LIZIZ(obj11);
        }
        Object obj12 = list.get(11);
        if ((Intrinsics.areEqual(obj12, bool) && !(c391890FIa instanceof InterfaceC391010FEq)) || obj12 == null) {
            c0fba2 = null;
        } else {
            c0fba2 = (C0FBA) c391890FIa.LIZIZ(obj12);
        }
        Intrinsics.checkNotNull(c0fba2);
        long j4 = c0fba2.LIZ;
        Object obj13 = list.get(12);
        C0FAH c0fah5 = SaversKt.LJII;
        if ((Intrinsics.areEqual(obj13, bool) && !(c0fah5 instanceof InterfaceC391010FEq)) || obj13 == null) {
            c0fix = null;
        } else {
            c0fix = (C0FIX) c0fah5.LIZIZ(obj13);
        }
        Object obj14 = list.get(13);
        C0FD6 c0fd62 = C0FD6.LIZLLL;
        C0FAH c0fah6 = SaversKt.LJIILIIL;
        if ((Intrinsics.areEqual(obj14, bool) && !(c0fah6 instanceof InterfaceC391010FEq)) || obj14 == null) {
            c0fd6 = null;
        } else {
            c0fd6 = (C0FD6) c0fah6.LIZIZ(obj14);
        }
        return new C0FI9(j, j2, c387540F1h, c0fd4, c0fik, (C0FOV) null, str, j3, c369730EUu, c0fiz, c0fiv, j4, c0fix, c0fd6, 49184);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0ErQ] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ?? uids;
        Object objCreateFailure;
        List<C382030Ere> userList = ((MateListResponse) obj).getUserList();
        if (userList != null) {
            uids = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10));
            Iterator it = userList.iterator();
            while (it.hasNext()) {
                String strLIZ = ((C382030Ere) it.next()).LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                uids.add(strLIZ);
            }
        } else {
            uids = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(uids, "uids");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveIdListSync called with scene: ");
        sb.append("mate_list");
        sb.append(", uids: ");
        sb.append(SRUtils.LIZ(uids));
        RelationLog.i("Social_Relation_MateIdListCache", StringBuilderCache.release(sb));
        File fileLIZ = C381880ErP.LIZ(true);
        if (fileLIZ != null) {
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileLIZ));
                Throwable th = null;
                try {
                    outputStreamWriter.write(CollectionsKt___CollectionsKt.joinToString$default(uids, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    CloseableKt.closeFinally(outputStreamWriter, null);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } finally {
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.rel1.mat1.lis.mat6", "saidlisy", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mate saveIdList ");
                sb2.append("mate_list");
                sb2.append(", success,");
                sb2.append(SRUtils.LIZ(uids));
                C382040Erf.LJ(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("saveIdListSync success for scene: ");
                sb3.append("mate_list");
                RelationLog.i("Social_Relation_MateIdListCache", StringBuilderCache.release(sb3));
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("mate saveIdList, ");
                sb4.append("mate_list");
                sb4.append(", failed,");
                sb4.append(SRUtils.LIZ(uids));
                C382040Erf.LJ(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("saveIdListSync failed for scene: ");
                sb5.append("mate_list");
                sb5.append(", error: ");
                sb5.append(thM1869exceptionOrNullimpl);
                RelationLog.LIZ("Social_Relation_MateIdListCache", StringBuilderCache.release(sb5));
            }
            Result.m1865boximpl(objCreateFailure);
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("saveIdListSync failed, cache file is null for scene: ");
            sb6.append("mate_list");
            RelationLog.LIZ("Social_Relation_MateIdListCache", StringBuilderCache.release(sb6));
        }
        ?? LJIIIZ = C381700Er7.LIZIZ.LJIIIZ();
        if (LJIIIZ.LJI()) {
            LJIIIZ.LIZJ(uids);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS360S0000000_8 aFLambdaS360S0000000_8, Object obj) {
        ColorRingModel colorRingModelLJIIIIZZ;
        FamiliarModel familiarModelLJIIIZ;
        FriendModel friendModelLJIIIIZZ;
        BasicUserModel basicUserModelLJIIIIZZ;
        ColorRingModel colorRingModelLJIIIIZZ2;
        FamiliarModel familiarModelLJIIIZ2;
        FriendModel friendModelLJIIIIZZ2;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : it) {
            if (((UCRowStruct) obj2).getOperationType() != 2) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            BasicUserModel basicUserModelLJIIIIZZ2 = null;
            if (!it2.hasNext()) {
                break;
            }
            UCRowStruct uCRowStruct = (UCRowStruct) it2.next();
            C379630Enm c379630Enm = new C379630Enm();
            ColorRingIdlModel colorRing = uCRowStruct.getColorRing();
            if (colorRing != null) {
                colorRingModelLJIIIIZZ2 = C381490Eqm.LJIIIIZZ(colorRing);
            } else {
                colorRingModelLJIIIIZZ2 = null;
            }
            c379630Enm.LJI = colorRingModelLJIIIIZZ2;
            FamiliarIdlModel familiar = uCRowStruct.getFamiliar();
            if (familiar != null) {
                familiarModelLJIIIZ2 = C381520Eqp.LJIIIZ(familiar);
            } else {
                familiarModelLJIIIZ2 = null;
            }
            c379630Enm.LIZ = familiarModelLJIIIZ2;
            FriendIdlModel friend = uCRowStruct.getFriend();
            if (friend != null) {
                friendModelLJIIIIZZ2 = C380450Ep6.LJIIIIZZ(friend);
            } else {
                friendModelLJIIIIZZ2 = null;
            }
            c379630Enm.LIZIZ = friendModelLJIIIIZZ2;
            BasicUserIdlModel basicUser = uCRowStruct.getBasicUser();
            if (basicUser != null) {
                basicUserModelLJIIIIZZ2 = C381540Eqr.LJIIIIZZ(basicUser);
            }
            c379630Enm.LIZJ = basicUserModelLJIIIIZZ2;
            arrayList2.add(c379630Enm);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : it) {
            if (((UCRowStruct) obj3).getOperationType() == 2) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            UCRowStruct uCRowStruct2 = (UCRowStruct) it3.next();
            C379630Enm c379630Enm2 = new C379630Enm();
            ColorRingIdlModel colorRing2 = uCRowStruct2.getColorRing();
            if (colorRing2 != null) {
                colorRingModelLJIIIIZZ = C381490Eqm.LJIIIIZZ(colorRing2);
            } else {
                colorRingModelLJIIIIZZ = null;
            }
            c379630Enm2.LJI = colorRingModelLJIIIIZZ;
            FamiliarIdlModel familiar2 = uCRowStruct2.getFamiliar();
            if (familiar2 != null) {
                familiarModelLJIIIZ = C381520Eqp.LJIIIZ(familiar2);
            } else {
                familiarModelLJIIIZ = null;
            }
            c379630Enm2.LIZ = familiarModelLJIIIZ;
            FriendIdlModel friend2 = uCRowStruct2.getFriend();
            if (friend2 != null) {
                friendModelLJIIIIZZ = C380450Ep6.LJIIIIZZ(friend2);
            } else {
                friendModelLJIIIIZZ = null;
            }
            c379630Enm2.LIZIZ = friendModelLJIIIIZZ;
            BasicUserIdlModel basicUser2 = uCRowStruct2.getBasicUser();
            if (basicUser2 != null) {
                basicUserModelLJIIIIZZ = C381540Eqr.LJIIIIZZ(basicUser2);
            } else {
                basicUserModelLJIIIIZZ = null;
            }
            c379630Enm2.LIZJ = basicUserModelLJIIIIZZ;
            arrayList4.add(c379630Enm2);
        }
        return new C379590Eni(arrayList2, arrayList4);
    }
}
