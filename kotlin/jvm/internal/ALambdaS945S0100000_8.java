package kotlin.jvm.internal;

import X.AbstractC1838200xpH;
import X.AbstractC2386651IOe;
import X.AbstractC389020F6z;
import X.AbstractC772000U9z;
import X.C08QH;
import X.C0EV9;
import X.C0F1W;
import X.C0F24;
import X.C0F3W;
import X.C0F40;
import X.C0F47;
import X.C0F5S;
import X.C0F7S;
import X.C0FA5;
import X.C0FB9;
import X.C0FRC;
import X.C0FTM;
import X.C0HQ8;
import X.C0UA0;
import X.C1070370dqq;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C19391710n2;
import X.C2386691IOi;
import X.C290370BJo;
import X.C298240Bfn;
import X.C371070EZy;
import X.C374500EfV;
import X.C374520EfX;
import X.C376590Eis;
import X.C376790EjC;
import X.C378670EmE;
import X.C379410EnQ;
import X.C381570Equ;
import X.C381880ErP;
import X.C382040Erf;
import X.C382360EsB;
import X.C384450EvY;
import X.C384860EwD;
import X.C384870EwE;
import X.C385950Exy;
import X.C387090Ezo;
import X.C387380F0r;
import X.C389810FAa;
import X.C391500FGn;
import X.C396200FYp;
import X.C399210FeG;
import X.C842950WvK;
import X.InterfaceC371430EaY;
import X.InterfaceC372240Ebr;
import X.InterfaceC377530EkO;
import X.InterfaceC378530Em0;
import X.InterfaceC378960Emh;
import X.InterfaceC385710Exa;
import X.InterfaceC387150Ezu;
import X.InterfaceC387190Ezy;
import X.InterfaceC387320F0l;
import X.InterfaceC387330F0m;
import X.InterfaceC391430FGg;
import X.InterfaceC393790FPi;
import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import androidx.compose.animation.EnterExitState;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteContainerDialogFragment;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditActionsPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditKeyboardPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditTitlePresenter;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.stikcy.MaxHeightScrollView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.kmp.krouter.KRoutePage;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterLayoutKt;
import com.bytedance.kmp.live.commonui.feed.FlexDuxStatusInfo;
import com.bytedance.kmp.live.commonui.feed.FlexListFeedTypeConfigKt;
import com.bytedance.kmp.live.commonui.feed.FlexListFooterStatusInfo;
import com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightKt;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.SkylightOperationComponentKt;
import com.bytedance.kmp.play_feedback.model.PlayerFeedbackDetailScreenParams;
import com.bytedance.kmp.play_feedback.ui.PlayerFeedbackDetailScreenKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.filecache.service.CacheDir;
import com.bytedance.oscar.filecache.service.CacheDir$initObserver$2$1;
import com.bytedance.oscar.filecache.service.FileCacheService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.ui.AccountHotsoonQQDialogActivity;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleClearMsgBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupQrCodeExpireTimeDialogController;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupClearMsgBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupDissolveAndExitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupDissolveBlock;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.group.GroupListBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupListFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberAddFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberDetailFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberFansFragment;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.LandscapeGroupListFragment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.ClearMsgAction;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugFragment$showMoreDialog$1$1$1;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugFragment$showMoreDialog$1$3$1;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugFragment$showMoreDialog$1$4$1;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugFragment$showMoreDialog$1$5$1;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment$showMoreDialog$1$1$1;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment$showMoreDialog$1$4$1;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment$showMoreDialog$1$5$1;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment$showMoreDialog$1$6$1;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment$showMoreDialog$1$7$1;
import com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM;
import com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$deleteAllRowData$1;
import com.ss.android.ugc.aweme.localize.debug.rowdetail.LocalizeRowDataDetailDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode;
import com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel$deleteAll$1;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UserCenterTableDataFragment;
import com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager;
import com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportRowManager;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.internal.SafeCollector;
import kotlinx.coroutines.flow.internal.SafeCollector_commonKt;

/* loaded from: classes54.dex */
public class ALambdaS945S0100000_8 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS945S0100000_8(C0EV9 c0ev9, C0EV9<? extends Function2<? super C0F5S, ? super Integer, Unit>> c0ev92) {
        super(2);
        this.$t = c0ev92;
        this.l0 = c0ev9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(InterfaceC372240Ebr interfaceC372240Ebr, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC372240Ebr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS945S0100000_8(InterfaceC378960Emh interfaceC378960Emh, InterfaceC378960Emh<AbstractC772000U9z> interfaceC378960Emh2) {
        super(2);
        this.$t = interfaceC378960Emh2;
        this.l0 = interfaceC378960Emh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(C382360EsB c382360EsB, int i) {
        super(2);
        this.$t = i;
        this.l0 = c382360EsB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(InterfaceC387320F0l interfaceC387320F0l, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC387320F0l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(C0F24 c0f24, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0f24;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(C0F5S c0f5s, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0f5s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(AbstractC389020F6z abstractC389020F6z, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC389020F6z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(C389810FAa c389810FAa, int i) {
        super(2);
        this.$t = i;
        this.l0 = c389810FAa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(Recomposer recomposer, int i) {
        super(2);
        this.$t = i;
        this.l0 = recomposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(SnapshotStateObserver snapshotStateObserver, int i) {
        super(2);
        this.$t = i;
        this.l0 = snapshotStateObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(SubcomposeLayoutState subcomposeLayoutState, int i) {
        super(2);
        this.$t = i;
        this.l0 = subcomposeLayoutState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(AbstractComposeView abstractComposeView, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractComposeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(NoteEditActionsPresenter noteEditActionsPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = noteEditActionsPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(NoteEditKeyboardPresenter noteEditKeyboardPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = noteEditKeyboardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(NoteEditTitlePresenter noteEditTitlePresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = noteEditTitlePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(FlexDuxStatusInfo flexDuxStatusInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = flexDuxStatusInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(FlexListFooterStatusInfo flexListFooterStatusInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = flexListFooterStatusInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(PlayerFeedbackDetailScreenParams playerFeedbackDetailScreenParams, int i) {
        super(2);
        this.$t = i;
        this.l0 = playerFeedbackDetailScreenParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(CacheDir cacheDir, int i) {
        super(2);
        this.$t = i;
        this.l0 = cacheDir;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(AccountHotsoonQQDialogActivity accountHotsoonQQDialogActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = accountHotsoonQQDialogActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(BasicFruitHandler basicFruitHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = basicFruitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(SingleClearMsgBlock singleClearMsgBlock, int i) {
        super(2);
        this.$t = i;
        this.l0 = singleClearMsgBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(GroupQrCodeExpireTimeDialogController groupQrCodeExpireTimeDialogController, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupQrCodeExpireTimeDialogController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(GroupClearMsgBlock groupClearMsgBlock, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupClearMsgBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(GroupDissolveAndExitBlock groupDissolveAndExitBlock, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupDissolveAndExitBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(GroupListBottomSheetFragment groupListBottomSheetFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupListBottomSheetFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(GroupListFragment groupListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(GroupMemberDetailFragment groupMemberDetailFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupMemberDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(GroupMemberFansFragment groupMemberFansFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupMemberFansFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = callingInviteFriendViewModelV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(LandscapeGroupListFragment landscapeGroupListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = landscapeGroupListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(LocalizeDebugTableFragment localizeDebugTableFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = localizeDebugTableFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(User user, int i) {
        super(2);
        this.$t = i;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler basicFruitHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = basicFruitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(RecentDeleteFragment recentDeleteFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = recentDeleteFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(UserCenterTableDataFragment userCenterTableDataFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = userCenterTableDataFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(KMPRevisitComponent kMPRevisitComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = kMPRevisitComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS945S0100000_8(List list, List<? extends InterfaceC385710Exa<Object>> list2) {
        super(2);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS945S0100000_8(Function1 function1, Function1<? super Throwable, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS945S0100000_8(Function3 function3, Function3<? super SharePackage, ? super BaseContent, ? super Integer, Unit> function32) {
        super(2);
        this.$t = function32;
        this.l0 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(Ref.FloatRef floatRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = floatRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS945S0100000_8(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS945S0100000_8(Channel channel, Channel<Set<Object>> channel2) {
        super(2);
        this.$t = channel2;
        this.l0 = channel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS945S0100000_8(SafeCollector safeCollector, SafeCollector<?> safeCollector2) {
        super(2);
        this.$t = safeCollector2;
        this.l0 = safeCollector;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(InterfaceC387330F0m interfaceC387330F0m, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC387330F0m;
    }

    /* renamed from: invoke-5SAbXVA$1, reason: not valid java name */
    public final long m3214invoke5SAbXVA$1(long j, LayoutDirection layoutDirection) {
        return ((C0F24) this.l0).LIZ(0L, j, layoutDirection);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = chatStickTopBarServiceLogic;
    }

    /* renamed from: invoke-5SAbXVA$0, reason: not valid java name */
    public final long m3213invoke5SAbXVA$0(long j, LayoutDirection layoutDirection) {
        return C371070EZy.LIZ(0, ((InterfaceC387330F0m) this.l0).LIZ(0, C0F47.LIZIZ(j)));
    }

    /* renamed from: invoke-5SAbXVA$2, reason: not valid java name */
    public final long m3215invoke5SAbXVA$2(long j, LayoutDirection layoutDirection) {
        return C371070EZy.LIZ(((InterfaceC387320F0l) this.l0).LIZ(0, (int) (j >> 32), layoutDirection), 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(C384450EvY c384450EvY, int i) {
        super(2);
        this.$t = i;
        this.l0 = c384450EvY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(GroupDissolveBlock groupDissolveBlock, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupDissolveBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(KRoutePage kRoutePage, int i) {
        super(2);
        this.$t = i;
        this.l0 = kRoutePage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(LiveTabSkylightEnvironment liveTabSkylightEnvironment, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveTabSkylightEnvironment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(Collator collator, int i) {
        super(2);
        this.$t = i;
        this.l0 = collator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS945S0100000_8(GroupMemberAddFragment groupMemberAddFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupMemberAddFragment;
    }

    public static /* synthetic */ Object invoke$1(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        return new C387380F0r(aLambdaS945S0100000_8.m3213invoke5SAbXVA$0(((C0F47) obj).LIZ, (LayoutDirection) obj2));
    }

    public static /* synthetic */ Object invoke$2(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        return new C387380F0r(aLambdaS945S0100000_8.m3214invoke5SAbXVA$1(((C0F47) obj).LIZ, (LayoutDirection) obj2));
    }

    public static /* synthetic */ Object invoke$3(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        return new C387380F0r(aLambdaS945S0100000_8.m3215invoke5SAbXVA$2(((C0F47) obj).LIZ, (LayoutDirection) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        return FlexListFeedTypeConfigKt.LIZJ(((Number) obj).intValue(), obj2, (List) aLambdaS945S0100000_8.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        boolean z;
        EnterExitState enterExitState = (EnterExitState) obj;
        EnterExitState enterExitState2 = (EnterExitState) obj2;
        EnterExitState enterExitState3 = EnterExitState.PostExit;
        if (enterExitState == enterExitState3 && enterExitState2 == enterExitState3 && !((AbstractC389020F6z) aLambdaS945S0100000_8.l0).LIZ().LIZJ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        final Function2 function2 = (Function2) obj2;
        final C391500FGn c391500FGnLIZ = ((SubcomposeLayoutState) aLambdaS945S0100000_8.l0).LIZ();
        final String str = c391500FGnLIZ.p;
        ((LayoutNode) obj).LIZJ(new C0F7S(str) { // from class: X.0FGk
            @Override // X.C0FH2
            public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, List<? extends C0F3U> list, long j) {
                c391500FGnLIZ.h.a = interfaceC387420F0v.getLayoutDirection();
                c391500FGnLIZ.h.b = interfaceC387420F0v.getDensity();
                c391500FGnLIZ.h.c = interfaceC387420F0v.getFontScale();
                if (!interfaceC387420F0v.LJJJJJ()) {
                    C391500FGn c391500FGn = c391500FGnLIZ;
                    if (c391500FGn.a.c != null) {
                        c391500FGn.e = 0;
                        final InterfaceC387300F0j interfaceC387300F0jInvoke = function2.invoke(c391500FGn.i, new C0F43(j));
                        final C391500FGn c391500FGn2 = c391500FGnLIZ;
                        final int i = c391500FGn2.e;
                        return new InterfaceC387300F0j() { // from class: X.0FGl
                            @Override // X.InterfaceC387300F0j
                            public final Map<C0EZT, Integer> LIZLLL() {
                                return interfaceC387300F0jInvoke.LIZLLL();
                            }

                            @Override // X.InterfaceC387300F0j
                            public final int getHeight() {
                                return interfaceC387300F0jInvoke.getHeight();
                            }

                            @Override // X.InterfaceC387300F0j
                            public final int getWidth() {
                                return interfaceC387300F0jInvoke.getWidth();
                            }

                            @Override // X.InterfaceC387300F0j
                            public final void LJFF() {
                                c391500FGn2.e = i;
                                interfaceC387300F0jInvoke.LJFF();
                                C391500FGn c391500FGn3 = c391500FGn2;
                                CollectionsKt__MutableCollectionsKt.removeAll(((LinkedHashMap) c391500FGn3.l).entrySet(), new ALambdaS892S0100000_8(c391500FGn3, 68));
                            }
                        };
                    }
                }
                C391500FGn c391500FGn3 = c391500FGnLIZ;
                c391500FGn3.d = 0;
                final InterfaceC387300F0j interfaceC387300F0jInvoke2 = function2.invoke(c391500FGn3.h, new C0F43(j));
                final C391500FGn c391500FGn4 = c391500FGnLIZ;
                final int i2 = c391500FGn4.d;
                return new InterfaceC387300F0j() { // from class: X.0FGm
                    @Override // X.InterfaceC387300F0j
                    public final Map<C0EZT, Integer> LIZLLL() {
                        return interfaceC387300F0jInvoke2.LIZLLL();
                    }

                    @Override // X.InterfaceC387300F0j
                    public final int getHeight() {
                        return interfaceC387300F0jInvoke2.getHeight();
                    }

                    @Override // X.InterfaceC387300F0j
                    public final int getWidth() {
                        return interfaceC387300F0jInvoke2.getWidth();
                    }

                    @Override // X.InterfaceC387300F0j
                    public final void LJFF() {
                        c391500FGn4.d = i2;
                        interfaceC387300F0jInvoke2.LJFF();
                        C391500FGn c391500FGn5 = c391500FGn4;
                        c391500FGn5.LIZ(c391500FGn5.d);
                    }
                };
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((NoteEditActionsPresenter) aLambdaS945S0100000_8.l0).w0().hl1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((NoteEditTitlePresenter) aLambdaS945S0100000_8.l0).r.setEnabled(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Function1 function1 = (Function1) aLambdaS945S0100000_8.l0;
        if (function1 != null) {
            function1.invoke(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Function1 function1 = (Function1) aLambdaS945S0100000_8.l0;
        if (function1 != null) {
            function1.invoke(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Function1 function1 = (Function1) aLambdaS945S0100000_8.l0;
        if (function1 != null) {
            function1.invoke(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Function1 function1 = (Function1) aLambdaS945S0100000_8.l0;
        if (function1 != null) {
            function1.invoke(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Function1 function1 = (Function1) aLambdaS945S0100000_8.l0;
        if (function1 != null) {
            function1.invoke(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        DialogInterface d = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(d, "d");
        d.dismiss();
        ((AccountHotsoonQQDialogActivity) aLambdaS945S0100000_8.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((Ref.FloatRef) aLambdaS945S0100000_8.l0).element = ((Number) obj).intValue() / ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        long jLongValue = ((Number) obj2).longValue();
        if (SelectionRegistrarKt.LIZ((InterfaceC372240Ebr) aLambdaS945S0100000_8.l0, jLongValue)) {
            return Long.valueOf(jLongValue);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        GroupQrCodeExpireTimeDialogController groupQrCodeExpireTimeDialogController = (GroupQrCodeExpireTimeDialogController) aLambdaS945S0100000_8.l0;
        C08QH c08qh = groupQrCodeExpireTimeDialogController.LIZIZ;
        if (c08qh != null) {
            c08qh.setChecked(groupQrCodeExpireTimeDialogController.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        List<? extends IMContact> resultList = (List) obj;
        List<? extends IMContact> groupMemberList = (List) obj2;
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        Intrinsics.checkNotNullParameter(groupMemberList, "groupMemberList");
        ((CallingInviteFriendViewModelV2) aLambdaS945S0100000_8.l0).zl1(resultList, groupMemberList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C399210FeG it = (C399210FeG) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function3) aLambdaS945S0100000_8.l0).invoke(it.LIZIZ, it.LIZJ, Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status instanceof C1070370dqq) {
            ((Ref.ObjectRef) aLambdaS945S0100000_8.l0).element = ((C1070370dqq) status).LIZJ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((SubcomposeLayoutState) aLambdaS945S0100000_8.l0).LIZ().b = (AbstractC2386651IOe) obj2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((AbstractComposeView) aLambdaS945S0100000_8.l0).LIZ(c0f5s, 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C0EV9 c0ev9 = (C0EV9) aLambdaS945S0100000_8.l0;
            C385950Exy c385950Exy = AndroidPopup_androidKt.LIZ;
            ((Function2) c0ev9.getValue()).invoke(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((NoteOperationViewModel) ((NoteEditTitlePresenter) aLambdaS945S0100000_8.l0).f7633m.getValue()).ml1(OrientationType.HALF_SCREEN);
        ((NoteEditTitlePresenter) aLambdaS945S0100000_8.l0).r.setEnabled(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((KRoutePage) aLambdaS945S0100000_8.l0).LIZ(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            LiveTabCapsuleKt.LIZ((C384450EvY) aLambdaS945S0100000_8.l0, c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            SkylightOperationComponentKt.LIZ(((C389810FAa) aLambdaS945S0100000_8.l0).LIZ, c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            LiveTabSkylightKt.LIZ((LiveTabSkylightEnvironment) aLambdaS945S0100000_8.l0, c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((FlexDuxStatusInfo) aLambdaS945S0100000_8.l0).LIZ(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((FlexDuxStatusInfo) aLambdaS945S0100000_8.l0).LIZ(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            DuxListFooterLayoutKt.LIZJ(0, 2, c0f5s, null, ((FlexListFooterStatusInfo) aLambdaS945S0100000_8.l0).LJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            DuxListFooterLayoutKt.LIZ(0, 2, c0f5s, null, ((FlexListFooterStatusInfo) aLambdaS945S0100000_8.l0).LJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((Number) obj).intValue();
        GlobalScope globalScope = GlobalScope.INSTANCE;
        FileCacheService.LJI.getClass();
        CoroutineDispatcher coroutineDispatcher = FileCacheService.LIZLLL;
        if (coroutineDispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        }
        BuildersKt__Builders_commonKt.launch$default(globalScope, coroutineDispatcher, null, new CacheDir$initObserver$2$1(aLambdaS945S0100000_8, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int[] consumed = (int[]) obj2;
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (((BasicFruitHandler) aLambdaS945S0100000_8.l0).getViewModel().isKiwiFruitMode() && ((BasicFruitHandler) aLambdaS945S0100000_8.l0).getViewModel().isBehaviorExpand() && iIntValue > 0) {
            consumed[1] = iIntValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            PlayerFeedbackDetailScreenKt.LIZ((PlayerFeedbackDetailScreenParams) aLambdaS945S0100000_8.l0, c0f5s, PlayerFeedbackDetailScreenParams.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        IMLog2.LJIIJ(IMModuleTag.CLEAR_MSG, "single onClick", null);
        new C396200FYp(((SingleClearMsgBlock) aLambdaS945S0100000_8.l0).f3733t, "click_confirm_clear").report();
        new ClearMsgAction(((SingleClearMsgBlock) aLambdaS945S0100000_8.l0).f3733t).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        IMLog2.LJIIJ(IMModuleTag.CLEAR_MSG, "group onClick", null);
        new C396200FYp(((GroupClearMsgBlock) aLambdaS945S0100000_8.l0).f3733t, "click_confirm_clear").report();
        new ClearMsgAction(((GroupClearMsgBlock) aLambdaS945S0100000_8.l0).f3733t).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(((GroupDissolveAndExitBlock) aLambdaS945S0100000_8.l0).f3733t);
        InterfaceC393790FPi interfaceC393790FPiQuit = C1838840xqJ.LIZIZ.quit();
        final GroupDissolveAndExitBlock groupDissolveAndExitBlock = (GroupDissolveAndExitBlock) aLambdaS945S0100000_8.l0;
        String str = groupDissolveAndExitBlock.f3733t;
        boolean z = groupDissolveAndExitBlock.v;
        interfaceC393790FPiQuit.LIZ(str, !z, z, z, new IRequestListener<String>() { // from class: X.0FPb
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("group dissolve ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                ChatProfileLogger.LJIIJ(conversationLJII, false, Boolean.valueOf(groupDissolveAndExitBlock.v));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(String str2) {
                EventBusWrapper.post(new C1830460xcn(RefreshFrom.EXIT_GROUP.getValue(), groupDissolveAndExitBlock.f3733t, null));
                GroupDissolveAndExitBlock groupDissolveAndExitBlock2 = groupDissolveAndExitBlock;
                C1754260vdt.LIZ(groupDissolveAndExitBlock2.u, groupDissolveAndExitBlock2.d);
                ChatProfileLogger.LJIIJ(conversationLJII, true, Boolean.valueOf(groupDissolveAndExitBlock.v));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        final GroupDissolveBlock groupDissolveBlock = (GroupDissolveBlock) aLambdaS945S0100000_8.l0;
        groupDissolveBlock.getClass();
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupDissolveBlock.f3733t);
        InterfaceC393790FPi interfaceC393790FPiQuit = C1838840xqJ.LIZIZ.quit();
        String str = groupDissolveBlock.f3733t;
        boolean z = groupDissolveBlock.x;
        interfaceC393790FPiQuit.LIZ(str, !z, z, z, new IRequestListener<String>() { // from class: X.0FPc
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("group dissolve ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                ChatProfileLogger.LJIIJ(conversationLJII, false, Boolean.valueOf(groupDissolveBlock.x));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(String str2) {
                EventBusWrapper.post(new C1830460xcn(RefreshFrom.EXIT_GROUP.getValue(), groupDissolveBlock.f3733t, null));
                GroupDissolveBlock groupDissolveBlock2 = groupDissolveBlock;
                C1754260vdt.LIZ(groupDissolveBlock2.u, groupDissolveBlock2.d);
                ChatProfileLogger.LJIIJ(conversationLJII, true, Boolean.valueOf(groupDissolveBlock.x));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LocalizeDebugFragment$showMoreDialog$1$1$1(dialog, (C382360EsB) aLambdaS945S0100000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Set set = (Set) obj;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            for (Object obj3 : set) {
                if (!(obj3 instanceof C0FRC) || ((C0FRC) obj3).LJIILL(4)) {
                    ((Channel) aLambdaS945S0100000_8.l0).mo3514trySendJP2dKIU(set);
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LocalizeDebugFragment$showMoreDialog$1$3$1(dialog, (C382360EsB) aLambdaS945S0100000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LocalizeDebugFragment$showMoreDialog$1$4$1(dialog, (C382360EsB) aLambdaS945S0100000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LocalizeDebugFragment$showMoreDialog$1$5$1(dialog, (C382360EsB) aLambdaS945S0100000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new LocalizeDebugTableFragment$showMoreDialog$1$1$1((LocalizeDebugTableFragment) aLambdaS945S0100000_8.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        TableDataLoadVM tableDataLoadVM = ((LocalizeDebugTableFragment) aLambdaS945S0100000_8.l0).d;
        tableDataLoadVM.getClass();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new TableDataLoadVM$deleteAllRowData$1(tableDataLoadVM, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        String table = ((LocalizeDebugTableFragment) aLambdaS945S0100000_8.l0).c;
        Intrinsics.checkNotNullParameter(table, "table");
        C376590Eis.LIZ(table);
        C376790EjC.LJIIIZ(0L, table);
        C376790EjC.LJI(0L, table);
        C376790EjC.LJIIIIZZ(0, table);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LocalizeDebugTableFragment$showMoreDialog$1$4$1(dialog, (LocalizeDebugTableFragment) aLambdaS945S0100000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LocalizeDebugTableFragment$showMoreDialog$1$5$1(dialog, (LocalizeDebugTableFragment) aLambdaS945S0100000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LocalizeDebugTableFragment$showMoreDialog$1$6$1(dialog, (LocalizeDebugTableFragment) aLambdaS945S0100000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LocalizeDebugTableFragment$showMoreDialog$1$7$1(dialog, (LocalizeDebugTableFragment) aLambdaS945S0100000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int[] consumed = (int[]) obj2;
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (((com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler) aLambdaS945S0100000_8.l0).k.isKiwiFruitMode() && ((com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler) aLambdaS945S0100000_8.l0).k.isBehaviorExpand() && iIntValue > 0) {
            consumed[1] = iIntValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        C378670EmE.LJIIIIZZ(((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).c, "", "debug");
        UIUtils.displayToast(((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).requireContext(), "完成");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) obj;
        InterfaceC387190Ezy interfaceC387190EzyLIZ = (InterfaceC387150Ezu) obj2;
        if (interfaceC387190EzyLIZ instanceof C387090Ezo) {
            Function3<InterfaceC387190Ezy, C0F5S, Integer, InterfaceC387190Ezy> function3 = ((C387090Ezo) interfaceC387190EzyLIZ).LIZJ;
            Intrinsics.checkNotNull(function3, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(function3, 3);
            interfaceC387190EzyLIZ = ComposedModifierKt.LIZ((C0F5S) aLambdaS945S0100000_8.l0, function3.invoke(InterfaceC387190Ezy.LIZ, (C0F5S) aLambdaS945S0100000_8.l0, 0));
        }
        return interfaceC387190Ezy.LJIIIZ(interfaceC387190EzyLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object item) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        UserCenterTableDataFragment userCenterTableDataFragment = (UserCenterTableDataFragment) aLambdaS945S0100000_8.l0;
        userCenterTableDataFragment.getClass();
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        duxActionSheetBuilder.LIZ = "选择操作";
        duxActionSheetBuilder.LIZIZ = "";
        duxActionSheetBuilder.addAction("删除行", null, new ALambdaS140S0201000_8(userCenterTableDataFragment, item, iIntValue, 26));
        duxActionSheetBuilder.build().show(userCenterTableDataFragment.getChildFragmentManager(), (String) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        UCDebugViewModel uCDebugViewModelUV = ((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).uV();
        if (uCDebugViewModelUV != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UCDebugViewModel$deleteAll$1(uCDebugViewModelUV, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        UCDebugViewModel uCDebugViewModelUV = ((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).uV();
        if (uCDebugViewModelUV != null) {
            TableStorageIns tableStorageIns = TableStorageIns.LIZ;
            UCTable table = uCDebugViewModelUV.c;
            Intrinsics.checkNotNullParameter(table, "table");
            TableStorageIns.LIZIZ.remove(table);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        C19391710n2.LIZIZ.LJJIIZI().LIZIZ();
        RelationLog.i("Social_Relation_MateIdListCache", "deleteCache called");
        C382040Erf.LJ("deleteCache");
        C0HQ8.LJI(C381880ErP.LIZ(false));
        UIUtils.displayToast(((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).requireContext(), "完成");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        boolean z = false;
        if (Math.abs(fFloatValue2) > Math.abs(fFloatValue) && (fFloatValue2 < 0.0f || ((liveTabFeedCommonViewModelLIZLLL = ((KMPRevisitComponent) aLambdaS945S0100000_8.l0).LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.k) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((InterfaceC378960Emh) aLambdaS945S0100000_8.l0).onComplete(new C0UA0((((Number) obj).intValue() / ((Number) obj2).intValue()) * 90));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        LayoutNode layoutNode = (LayoutNode) obj;
        SubcomposeLayoutState subcomposeLayoutState = (SubcomposeLayoutState) aLambdaS945S0100000_8.l0;
        C391500FGn c391500FGn = layoutNode.z;
        if (c391500FGn == null) {
            c391500FGn = new C391500FGn(layoutNode, subcomposeLayoutState.LIZ);
            layoutNode.z = c391500FGn;
        }
        subcomposeLayoutState.LIZIZ = c391500FGn;
        ((SubcomposeLayoutState) aLambdaS945S0100000_8.l0).LIZ().LIZIZ();
        C391500FGn c391500FGnLIZ = ((SubcomposeLayoutState) aLambdaS945S0100000_8.l0).LIZ();
        InterfaceC391430FGg interfaceC391430FGg = ((SubcomposeLayoutState) aLambdaS945S0100000_8.l0).LIZ;
        if (c391500FGnLIZ.c != interfaceC391430FGg) {
            c391500FGnLIZ.c = interfaceC391430FGg;
            c391500FGnLIZ.LIZJ(false);
            LayoutNode.LJJJJL(c391500FGnLIZ.a, false, 3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0EwD] */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            final InterfaceC371430EaY interfaceC371430EaY = (InterfaceC371430EaY) c0f5s.LJIILLIIL(CompositionLocalsKt.LJIILL);
            final C384450EvY c384450EvY = (C384450EvY) aLambdaS945S0100000_8.l0;
            ?? r3 = new InterfaceC371430EaY(c384450EvY) { // from class: X.0EwD
                public final long LIZIZ;

                @Override // X.InterfaceC371430EaY
                public final long LIZ() {
                    return this.LIZ.LIZ();
                }

                @Override // X.InterfaceC371430EaY
                public final long LIZIZ() {
                    return this.LIZ.LIZIZ();
                }

                @Override // X.InterfaceC371430EaY
                public final float LIZJ() {
                    return this.LIZ.LIZJ();
                }

                @Override // X.InterfaceC371430EaY
                public final float LJ() {
                    return this.LIZ.LJ();
                }

                @Override // X.InterfaceC371430EaY
                public final long LIZLLL() {
                    return this.LIZIZ;
                }

                {
                    int i = c384450EvY.LIZJ;
                    this.LIZIZ = C386580Eyz.LIZIZ(i, i);
                }
            };
            C384450EvY c384450EvY2 = (C384450EvY) aLambdaS945S0100000_8.l0;
            C0FA5.LIZ("LiveTabCapsuleView", c384450EvY2.LIZ, null, C0FTM.LIZIZ(c0f5s, -416389559, new ALambdaS584S0200000_8((C384860EwD) r3, c384450EvY2, 15)), c0f5s, 3078, 4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0EwE] */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            final InterfaceC371430EaY interfaceC371430EaY = (InterfaceC371430EaY) c0f5s.LJIILLIIL(CompositionLocalsKt.LJIILL);
            final LiveTabSkylightEnvironment liveTabSkylightEnvironment = (LiveTabSkylightEnvironment) aLambdaS945S0100000_8.l0;
            ?? r3 = new InterfaceC371430EaY(liveTabSkylightEnvironment) { // from class: X.0EwE
                public final long LIZIZ;

                @Override // X.InterfaceC371430EaY
                public final long LIZ() {
                    return this.LIZ.LIZ();
                }

                @Override // X.InterfaceC371430EaY
                public final long LIZIZ() {
                    return this.LIZ.LIZIZ();
                }

                @Override // X.InterfaceC371430EaY
                public final float LIZJ() {
                    return this.LIZ.LIZJ();
                }

                @Override // X.InterfaceC371430EaY
                public final float LJ() {
                    return this.LIZ.LJ();
                }

                @Override // X.InterfaceC371430EaY
                public final long LIZLLL() {
                    return this.LIZIZ;
                }

                {
                    int i = liveTabSkylightEnvironment.LJIIIIZZ;
                    this.LIZIZ = C386580Eyz.LIZIZ(i, i);
                }
            };
            LiveTabSkylightEnvironment liveTabSkylightEnvironment2 = (LiveTabSkylightEnvironment) aLambdaS945S0100000_8.l0;
            C0FA5.LIZ("LiveTabRevisitView", liveTabSkylightEnvironment2.LIZ, null, C0FTM.LIZIZ(c0f5s, -450043636, new ALambdaS584S0200000_8((C384870EwE) r3, liveTabSkylightEnvironment2, 16)), c0f5s, 3078, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            SurfaceKt.LIZ(PaddingKt.LJII(C0F3W.LIZJ(C0F1W.LIZIZ(InterfaceC387190Ezy.LIZ, C0FB9.LIZLLL(4294177780L), C0F40.LIZ)), 0.0f, StatusBarUtil.LIZ(0), 0.0f, 0.0f, 13), null, 0L, 0L, null, 0.0f, C0FTM.LIZIZ(c0f5s, 1751300922, new ALambdaS945S0100000_8((PlayerFeedbackDetailScreenParams) aLambdaS945S0100000_8.l0, 38)), c0f5s, 1572864, 62);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        CancellableContinuation<Unit> cancellableContinuationLJIJJLI;
        Set set = (Set) obj;
        Recomposer recomposer = (Recomposer) aLambdaS945S0100000_8.l0;
        synchronized (recomposer.LIZIZ) {
            if (recomposer.LJIIZILJ.getValue().compareTo(Recomposer.State.Idle) >= 0) {
                if (set instanceof IdentityArraySet) {
                    IdentityArraySet identityArraySet = (IdentityArraySet) set;
                    Object[] objArr = identityArraySet.b;
                    int i = identityArraySet.a;
                    for (int i2 = 0; i2 < i; i2++) {
                        Object obj3 = objArr[i2];
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                        if (!(obj3 instanceof C0FRC) || ((C0FRC) obj3).LJIILL(1)) {
                            recomposer.LJI.add(obj3);
                        }
                    }
                } else {
                    for (Object obj4 : set) {
                        if (!(obj4 instanceof C0FRC) || ((C0FRC) obj4).LJIILL(1)) {
                            recomposer.LJI.add(obj4);
                        }
                    }
                }
                cancellableContinuationLJIJJLI = recomposer.LJIJJLI();
            } else {
                cancellableContinuationLJIJJLI = null;
            }
        }
        if (cancellableContinuationLJIJJLI != null) {
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            cancellableContinuationLJIJJLI.resumeWith(unit);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String string = null;
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                GroupMemberAddFragment groupMemberAddFragment = (GroupMemberAddFragment) aLambdaS945S0100000_8.l0;
                groupMemberAddFragment.y = false;
                int i = groupMemberAddFragment.z - 1;
                groupMemberAddFragment.z = i;
                groupMemberAddFragment.sW(i, groupMemberAddFragment.x, false, null, null, true);
            } else {
                GroupMemberAddFragment groupMemberAddFragment2 = (GroupMemberAddFragment) aLambdaS945S0100000_8.l0;
                groupMemberAddFragment2.y = true;
                int i2 = groupMemberAddFragment2.z - 1;
                groupMemberAddFragment2.z = i2;
                boolean z = groupMemberAddFragment2.x;
                Context context = groupMemberAddFragment2.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f11412e);
                }
                groupMemberAddFragment2.sW(i2, z, true, null, string, zBooleanValue);
            }
        } else {
            GroupMemberAddFragment groupMemberAddFragment3 = (GroupMemberAddFragment) aLambdaS945S0100000_8.l0;
            groupMemberAddFragment3.y = false;
            int i3 = groupMemberAddFragment3.z - 1;
            groupMemberAddFragment3.z = i3;
            boolean z2 = groupMemberAddFragment3.x;
            Context context2 = groupMemberAddFragment3.getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f1142f8);
            }
            groupMemberAddFragment3.sW(i3, z2, false, null, string, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        String str;
        ((Number) obj).intValue();
        int iIntValue = ((Number) obj2).intValue();
        C1849320y7D c1849320y7D = (C1849320y7D) ChatProfileLogger.LIZJ(((GroupMemberDetailFragment) aLambdaS945S0100000_8.l0).UV().B);
        c1849320y7D.LJJIFFI("enter_from", "group_more_member");
        if (iIntValue == 14) {
            str = "by_time";
        } else {
            str = "by_act";
        }
        c1849320y7D.LJJIFFI("rank_type", str);
        C1866710yZG.LJFF("group_member_setting_click", c1849320y7D.builder());
        ((GroupMemberDetailFragment) aLambdaS945S0100000_8.l0).kW(true, false);
        GroupMemberDetailFragment groupMemberDetailFragment = (GroupMemberDetailFragment) aLambdaS945S0100000_8.l0;
        groupMemberDetailFragment.p = iIntValue;
        groupMemberDetailFragment.UV().f = groupMemberDetailFragment.p;
        groupMemberDetailFragment.UV().refresh();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        List<IMContact> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh onSuccess: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        ((GroupMemberFansFragment) aLambdaS945S0100000_8.l0).hideRequestLoading();
        BaseSelectListAdapter<IMContact> mAdapter = ((GroupMemberFansFragment) aLambdaS945S0100000_8.l0).getMAdapter();
        GroupMemberFansFragment groupMemberFansFragment = (GroupMemberFansFragment) aLambdaS945S0100000_8.l0;
        if (list != null && !list.isEmpty() && mAdapter != null) {
            mAdapter.setData(list);
            mAdapter.setShowFooter(true);
            if (zBooleanValue) {
                mAdapter.resetLoadMoreState();
            } else {
                mAdapter.LLLLLLLLLL();
            }
        } else {
            mAdapter.setShowFooter(false);
            groupMemberFansFragment.showEmptyView();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        List<IMContact> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        BaseSelectListAdapter<IMContact> mAdapter = ((GroupMemberFansFragment) aLambdaS945S0100000_8.l0).getMAdapter();
        if (list != null && !list.isEmpty() && mAdapter != null) {
            mAdapter.LLLLZI(list);
        }
        if (zBooleanValue && mAdapter != null) {
            mAdapter.resetLoadMoreState();
        } else {
            mAdapter.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        List<IMContact> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh onSuccess: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        ((LandscapeGroupListFragment) aLambdaS945S0100000_8.l0).hideRequestLoading();
        BaseSelectListAdapter<IMContact> mAdapter = ((LandscapeGroupListFragment) aLambdaS945S0100000_8.l0).getMAdapter();
        LandscapeGroupListFragment landscapeGroupListFragment = (LandscapeGroupListFragment) aLambdaS945S0100000_8.l0;
        if (list != null && !list.isEmpty() && mAdapter != null) {
            mAdapter.setData(list);
            mAdapter.setShowFooter(true);
            if (zBooleanValue) {
                mAdapter.resetLoadMoreState();
            } else {
                mAdapter.LLLLLLLLLL();
            }
        } else {
            mAdapter.setShowFooter(false);
            landscapeGroupListFragment.showEmptyView();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        List<IMContact> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        BaseSelectListAdapter<IMContact> mAdapter = ((LandscapeGroupListFragment) aLambdaS945S0100000_8.l0).getMAdapter();
        if (list != null && !list.isEmpty() && mAdapter != null) {
            mAdapter.LLLLZI(list);
        }
        if (zBooleanValue && mAdapter != null) {
            mAdapter.resetLoadMoreState();
        } else {
            mAdapter.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ((Number) obj).intValue();
        final C374520EfX item = (C374520EfX) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        final LocalizeDebugTableFragment localizeDebugTableFragment = (LocalizeDebugTableFragment) aLambdaS945S0100000_8.l0;
        localizeDebugTableFragment.getClass();
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        duxActionSheetBuilder.LIZ = "选择当前表操作";
        duxActionSheetBuilder.LIZIZ = "";
        duxActionSheetBuilder.addAction("查看完整行数据", null, new Function2<View, DialogFragment, Unit>() { // from class: com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment$showRowDialog$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(View view, DialogFragment dialogFragment) {
                List<String> listEmptyList;
                View view2 = view;
                DialogFragment dialog = dialogFragment;
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismissAllowingStateLoss();
                LocalizeDebugTableFragment localizeDebugTableFragment2 = localizeDebugTableFragment;
                C374520EfX c374520EfX = item;
                localizeDebugTableFragment2.getClass();
                LocalizeRowDataDetailDialog localizeRowDataDetailDialog = new LocalizeRowDataDetailDialog();
                C374500EfV c374500EfV = localizeDebugTableFragment2.d.LIZLLL;
                if (c374500EfV == null || (listEmptyList = c374500EfV.LIZIZ) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                for (String str : listEmptyList) {
                    arrayList.add(new C298240Bfn(str, c374520EfX.LIZ(str)));
                }
                localizeRowDataDetailDialog.setPresetData(arrayList);
                FragmentManager childFragmentManager = localizeDebugTableFragment2.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                C290370BJo.LIZ(childFragmentManager, localizeRowDataDetailDialog, "info");
                return Unit.INSTANCE;
            }
        });
        duxActionSheetBuilder.addAction("删除行", null, new ALambdaS584S0200000_8(localizeDebugTableFragment, item, 29));
        DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
        FragmentManager childFragmentManager = localizeDebugTableFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        C290370BJo.LIZ(childFragmentManager, duxActionSheetBuild, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Object objPlus;
        Set set = (Set) obj;
        SnapshotStateObserver snapshotStateObserver = (SnapshotStateObserver) aLambdaS945S0100000_8.l0;
        while (true) {
            Object obj3 = snapshotStateObserver.LIZIZ.get();
            if (obj3 == null) {
                objPlus = set;
            } else if (obj3 instanceof Set) {
                objPlus = CollectionsKt__CollectionsKt.listOf((Object[]) new Set[]{obj3, set});
            } else if (obj3 instanceof List) {
                objPlus = CollectionsKt___CollectionsKt.plus((Collection) obj3, (Iterable) CollectionsKt__CollectionsJVMKt.listOf(set));
            } else {
                C2386691IOi.LIZIZ("Unexpected notification");
                throw null;
            }
            AtomicReference<Object> atomicReference = snapshotStateObserver.LIZIZ;
            while (!atomicReference.compareAndSet(obj3, objPlus)) {
                if (atomicReference.get() != obj3) {
                    break;
                }
            }
            if (((SnapshotStateObserver) aLambdaS945S0100000_8.l0).LIZIZ()) {
                SnapshotStateObserver snapshotStateObserver2 = (SnapshotStateObserver) aLambdaS945S0100000_8.l0;
                snapshotStateObserver2.LIZ.invoke(new ALambdaS839S0100000_8(snapshotStateObserver2, 37));
            }
            return Unit.INSTANCE;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Class<?> entityClass = (Class) obj;
        InterfaceC377530EkO row = (InterfaceC377530EkO) obj2;
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        Intrinsics.checkNotNullParameter(row, "row");
        InterfaceC378530Em0 interfaceC378530Em0LIZ = C381570Equ.LIZIZ.LIZ(entityClass);
        if (interfaceC378530Em0LIZ != null) {
            interfaceC378530Em0LIZ.LIZ(row, (User) aLambdaS945S0100000_8.l0);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("warning, ");
            sb.append(entityClass);
            sb.append(" TableExtensionService not found, toUser failed");
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException(StringBuilderCache.release(sb)));
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1865boximpl(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        IMUser iMUser = (IMUser) obj;
        IMUser iMUser2 = (IMUser) obj2;
        IExternalContactService contactService = IMProxy.get().getContactService();
        Intrinsics.checkNotNull(iMUser);
        String strLJJJLIIL = contactService.LJJJLIIL(UserNameUtils.LIZIZ(iMUser, ""), null, false);
        IExternalContactService contactService2 = IMProxy.get().getContactService();
        Intrinsics.checkNotNull(iMUser2);
        String strLJJJLIIL2 = contactService2.LJJJLIIL(UserNameUtils.LIZIZ(iMUser2, ""), null, false);
        int iCompare = 1;
        if ((!Character.isLetter(StringsKt___StringsKt.first(strLJJJLIIL))) && (!Character.isLetter(StringsKt___StringsKt.first(strLJJJLIIL2)))) {
            iCompare = ((Collator) aLambdaS945S0100000_8.l0).compare(strLJJJLIIL, strLJJJLIIL2);
        } else if (!(!Character.isLetter(StringsKt___StringsKt.first(strLJJJLIIL)))) {
            if (!Character.isLetter(StringsKt___StringsKt.first(strLJJJLIIL2))) {
                iCompare = -1;
            } else {
                iCompare = ((Collator) aLambdaS945S0100000_8.l0).compare(strLJJJLIIL, strLJJJLIIL2);
            }
        }
        return Integer.valueOf(iCompare);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$74(kotlin.jvm.internal.ALambdaS945S0100000_8 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            java.lang.Number r6 = (java.lang.Number) r6
            int r1 = r6.intValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r0 = r7.booleanValue()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType.DELETE
            int r0 = r0.getValue()
            r3 = 0
            if (r1 != r0) goto L41
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment r0 = (com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment) r0
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            if (r1 == 0) goto L53
            r0 = 2131850121(0x7f117389, float:1.9333795E38)
            java.lang.String r6 = r1.getString(r0)
        L28:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment r0 = (com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment) r0
            androidx.fragment.app.FragmentActivity r2 = r0.getActivity()
            if (r2 == 0) goto L3c
            com.bytedance.dux.toast.DuxToastV2 r1 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            r4 = 1
            r7 = 18
            r5 = r4
            com.bytedance.dux.toast.PopupToast r3 = com.bytedance.dux.toast.DuxToastV2.LJ(r1, r2, r3, r4, r5, r6, r7)
        L3c:
            r0.s = r3
        L3e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L41:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment r0 = (com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment) r0
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            if (r1 == 0) goto L53
            r0 = 2131850122(0x7f11738a, float:1.9333797E38)
            java.lang.String r6 = r1.getString(r0)
            goto L28
        L53:
            r6 = r3
            goto L28
        L55:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment r0 = (com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment) r0
            com.bytedance.dux.toast.PopupToast r0 = r0.s
            if (r0 == 0) goto L3e
            r0.dismiss()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS945S0100000_8.invoke$74(kotlin.jvm.internal.ALambdaS945S0100000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        Context context = ((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).getContext();
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title("sync_params");
            duxAlertDialogBuilder.message(C378670EmE.LIZJ());
            duxAlertDialogBuilder.positiveButton("清空", AFLambdaS421S0000000_8.get$arr$(92));
            duxAlertDialogBuilder.negativeButton("取消", AFLambdaS421S0000000_8.get$arr$(93));
            duxAlertDialogBuilder.show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        Context context = ((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).getContext();
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title("report_params");
            duxAlertDialogBuilder.message(C378670EmE.LIZIZ());
            duxAlertDialogBuilder.positiveButton("清空", AFLambdaS421S0000000_8.get$arr$(94));
            duxAlertDialogBuilder.negativeButton("取消", AFLambdaS421S0000000_8.get$arr$(95));
            duxAlertDialogBuilder.show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        UCDebugViewModel uCDebugViewModelUV = ((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).uV();
        if (uCDebugViewModelUV != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UCDebugViewModel$deleteAll$1(uCDebugViewModelUV, null), 2, null);
        }
        UCDebugViewModel uCDebugViewModelUV2 = ((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).uV();
        if (uCDebugViewModelUV2 != null) {
            TableStorageIns tableStorageIns = TableStorageIns.LIZ;
            UCTable table = uCDebugViewModelUV2.c;
            Intrinsics.checkNotNullParameter(table, "table");
            TableStorageIns.LIZIZ.remove(table);
        }
        UCTable table2 = ((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).c;
        Intrinsics.checkNotNullParameter(table2, "table");
        C378670EmE.LJIIIIZZ(table2, "", "debug");
        C378670EmE.LJIIIZ(table2, 0L);
        C378670EmE.LJII(table2, 0L);
        C378670EmE.LJIIJ(table2, false);
        if (table2.isMultiSync()) {
            C378670EmE.LJI("");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        int i = C379410EnQ.LIZ[((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).c.getConfig().LIZJ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                UCReportRowManager uCReportRowManager = UCReportRowManager.LIZ;
                String idlTableName = ((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).c.getIdlTableName();
                uCReportRowManager.getClass();
                UCReportRowManager.LIZJ(idlTableName);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            UCReportManager uCReportManager = UCReportManager.LIZ;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(((UserCenterTableDataFragment) aLambdaS945S0100000_8.l0).c);
            uCReportManager.getClass();
            UCReportManager.LJ(listListOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
        CoroutineContext.Key<?> key = element.getKey();
        CoroutineContext.Element element2 = ((SafeCollector) aLambdaS945S0100000_8.l0).collectContext.get(key);
        if (key != Job.Key) {
            if (element != element2) {
                i = Integer.MIN_VALUE;
            } else {
                i = iIntValue + 1;
            }
            return Integer.valueOf(i);
        }
        Job job = (Job) element2;
        Intrinsics.checkNotNull(element, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        Job jobTransitiveCoroutineParent = SafeCollector_commonKt.transitiveCoroutineParent((Job) element, job);
        if (jobTransitiveCoroutineParent == job) {
            if (job != null) {
                iIntValue++;
            }
            return Integer.valueOf(iIntValue);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of ");
        sb.append(jobTransitiveCoroutineParent);
        sb.append(", expected child of ");
        sb.append(job);
        sb.append(".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        List barExtDataList = (List) obj;
        Map availableUserBarData = (Map) obj2;
        Intrinsics.checkNotNullParameter(barExtDataList, "barExtDataList");
        Intrinsics.checkNotNullParameter(availableUserBarData, "availableUserBarData");
        Set<Integer> setKeySet = ((ChatStickTopBarServiceLogic) aLambdaS945S0100000_8.l0).f10477m.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : barExtDataList) {
            if (setKeySet.contains(Integer.valueOf(((GeneralFloatingBarExtModel) obj3).LIZJ()))) {
                arrayList.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            GeneralFloatingBarExtModel generalFloatingBarExtModel = (GeneralFloatingBarExtModel) it.next();
            Integer numValueOf = Integer.valueOf(generalFloatingBarExtModel.LIZJ());
            Object arrayList2 = linkedHashMap.get(numValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList2);
            }
            ((List) arrayList2).add(generalFloatingBarExtModel);
        }
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ((ChatStickTopBarServiceLogic) aLambdaS945S0100000_8.l0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1((ChatStickTopBarServiceLogic) aLambdaS945S0100000_8.l0, barExtDataList, linkedHashMap, availableUserBarData, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Integer numValueOf;
        List<IMContact> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh onSuccess: ");
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        ((GroupListBottomSheetFragment) aLambdaS945S0100000_8.l0).getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refresh onSuccess after filter: ");
        if (list != null) {
            numValueOf2 = Integer.valueOf(list.size());
        }
        sb2.append(numValueOf2);
        sb2.append(", ");
        sb2.append(zBooleanValue);
        StringBuilderCache.release(sb2);
        ((GroupListBottomSheetFragment) aLambdaS945S0100000_8.l0).hideRequestLoading();
        BaseSelectListAdapter<IMContact> mAdapter = ((GroupListBottomSheetFragment) aLambdaS945S0100000_8.l0).getMAdapter();
        GroupListBottomSheetFragment groupListBottomSheetFragment = (GroupListBottomSheetFragment) aLambdaS945S0100000_8.l0;
        if (list != null && !list.isEmpty() && mAdapter != null) {
            mAdapter.setData(list);
            IUserActiveViewModel iUserActiveViewModel = groupListBottomSheetFragment.j;
            if (iUserActiveViewModel != null) {
                iUserActiveViewModel.l80(list, UserActiveFetchScene.SHARE_PULL, 0);
            }
            mAdapter.setShowFooter(true);
            if (zBooleanValue) {
                mAdapter.resetLoadMoreState();
            } else {
                mAdapter.LLLLLLLLLL();
            }
        } else {
            mAdapter.setShowFooter(false);
            groupListBottomSheetFragment.showEmptyView();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Integer numValueOf;
        List<IMContact> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore: ");
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        ((GroupListBottomSheetFragment) aLambdaS945S0100000_8.l0).getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refresh onSuccess after filter: ");
        if (list != null) {
            numValueOf2 = Integer.valueOf(list.size());
        }
        sb2.append(numValueOf2);
        sb2.append(", ");
        sb2.append(zBooleanValue);
        StringBuilderCache.release(sb2);
        BaseSelectListAdapter<IMContact> mAdapter = ((GroupListBottomSheetFragment) aLambdaS945S0100000_8.l0).getMAdapter();
        GroupListBottomSheetFragment groupListBottomSheetFragment = (GroupListBottomSheetFragment) aLambdaS945S0100000_8.l0;
        if (list != null && !list.isEmpty() && mAdapter != null) {
            mAdapter.LLLLZI(list);
            IUserActiveViewModel iUserActiveViewModel = groupListBottomSheetFragment.j;
            if (iUserActiveViewModel != null) {
                iUserActiveViewModel.l80(list, UserActiveFetchScene.SHARE_PULL, 1);
            }
        }
        if (zBooleanValue && mAdapter != null) {
            mAdapter.resetLoadMoreState();
        } else {
            mAdapter.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.lang.Iterable, java.util.List] */
    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ?? r10 = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh onSuccess: ");
        Integer numValueOf = null;
        if (r10 != 0) {
            numValueOf = Integer.valueOf(r10.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = r10;
        SharePackage sharePackage = ((GroupListFragment) aLambdaS945S0100000_8.l0).u;
        if (sharePackage != null && sharePackage.getExtras().getBoolean("isShieldSelf") && r10 != 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : r10) {
                IMContact iMContact = (IMContact) obj3;
                if (!(iMContact instanceof IMConversation) || ((IMConversation) iMContact).getConversationMemberCount() != 1) {
                    arrayList.add(obj3);
                }
            }
            objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        ((GroupListFragment) aLambdaS945S0100000_8.l0).hideRequestLoading();
        BaseSelectListAdapter<IMContact> mAdapter = ((GroupListFragment) aLambdaS945S0100000_8.l0).getMAdapter();
        GroupListFragment groupListFragment = (GroupListFragment) aLambdaS945S0100000_8.l0;
        Collection collection = (Collection) objectRef.element;
        if (collection != null && !collection.isEmpty() && mAdapter != null) {
            mAdapter.setData((List) objectRef.element);
            IUserActiveViewModel iUserActiveViewModel = groupListFragment.j;
            if (iUserActiveViewModel != null) {
                iUserActiveViewModel.l80((List) objectRef.element, UserActiveFetchScene.SHARE_PULL, 0);
            }
            mAdapter.setShowFooter(true);
            if (zBooleanValue) {
                mAdapter.resetLoadMoreState();
            } else {
                mAdapter.LLLLLLLLLL();
            }
        } else {
            mAdapter.setShowFooter(false);
            groupListFragment.showEmptyView();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, java.lang.Iterable, java.util.List] */
    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        ?? r9 = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore: ");
        Integer numValueOf = null;
        if (r9 != 0) {
            numValueOf = Integer.valueOf(r9.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = r9;
        SharePackage sharePackage = ((GroupListFragment) aLambdaS945S0100000_8.l0).u;
        if (sharePackage != null && sharePackage.getExtras().getBoolean("isShieldSelf") && r9 != 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : r9) {
                IMContact iMContact = (IMContact) obj3;
                if (!(iMContact instanceof IMConversation) || ((IMConversation) iMContact).getConversationMemberCount() != 1) {
                    arrayList.add(obj3);
                }
            }
            objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        BaseSelectListAdapter<IMContact> mAdapter = ((GroupListFragment) aLambdaS945S0100000_8.l0).getMAdapter();
        GroupListFragment groupListFragment = (GroupListFragment) aLambdaS945S0100000_8.l0;
        Collection collection = (Collection) objectRef.element;
        if (collection != null && !collection.isEmpty() && mAdapter != null) {
            mAdapter.LLLLZI((List) objectRef.element);
            IUserActiveViewModel iUserActiveViewModel = groupListFragment.j;
            if (iUserActiveViewModel != null) {
                iUserActiveViewModel.l80((List) objectRef.element, UserActiveFetchScene.SHARE_PULL, 1);
            }
        }
        if (zBooleanValue && mAdapter != null) {
            mAdapter.resetLoadMoreState();
        } else {
            mAdapter.LLLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        long j;
        String aid;
        String aid2;
        Aweme item = (Aweme) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(item, "item");
        RecentDeleteViewModel recentDeleteViewModel = ((RecentDeleteFragment) aLambdaS945S0100000_8.l0).f;
        if (recentDeleteViewModel != null) {
            Integer value = recentDeleteViewModel.g.getValue();
            int mode = RecentDeleteManagementMode.MANAGE.getMode();
            if (value != null && value.intValue() == mode) {
                List<String> value2 = recentDeleteViewModel.h.getValue();
                if (value2 == null) {
                    value2 = new ArrayList<>();
                }
                if (zBooleanValue) {
                    if (!CollectionsKt___CollectionsKt.contains(value2, item.getAid()) && (aid2 = item.getAid()) != null) {
                        value2.add(aid2);
                    }
                } else if (CollectionsKt___CollectionsKt.contains(value2, item.getAid()) && (aid = item.getAid()) != null) {
                    value2.remove(aid);
                }
                recentDeleteViewModel.h.setValue(value2);
            }
        }
        AwemeStatus status = item.getStatus();
        if (status != null) {
            j = status.softExpireTime;
        } else {
            j = 0;
        }
        Lazy lazy = RecentDeleteMobUtils.LIZ;
        RecentDeleteMobUtils.LIZJ((int) ((j + 86399) / 86400), item.getAid(), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Object obj, Object obj2) {
        Fragment fragment;
        View view;
        NoteContainerDialogFragment noteContainerDialogFragment;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        NoteEditKeyboardPresenter noteEditKeyboardPresenter = (NoteEditKeyboardPresenter) aLambdaS945S0100000_8.l0;
        MaxHeightScrollView maxHeightScrollView = noteEditKeyboardPresenter.f7637t;
        if (maxHeightScrollView != null && (fragment = QPresenterKt.getFragment(noteEditKeyboardPresenter)) != null && (view = fragment.getView()) != null) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), iIntValue);
            int height = view.getHeight();
            if (height <= 0) {
                Fragment fragment2 = QPresenterKt.getFragment(noteEditKeyboardPresenter);
                Fragment parentFragment = null;
                if (fragment2 != null) {
                    parentFragment = fragment2.getParentFragment();
                }
                if ((parentFragment instanceof NoteContainerDialogFragment) && (noteContainerDialogFragment = (NoteContainerDialogFragment) parentFragment) != null) {
                    height = noteContainerDialogFragment.getContentHeightInHalfScreen() - C842950WvK.LJFF(QPresenterKt.getActivity(noteEditKeyboardPresenter));
                }
            }
            if (zBooleanValue) {
                int iMax = ((height - iIntValue) - noteEditKeyboardPresenter.v) - noteEditKeyboardPresenter.w;
                float f = 80;
                if (iMax >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                    iMax = Math.max(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iMax - noteEditKeyboardPresenter.x);
                }
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iMax, 5);
                if (maxHeightScrollView.getMaxHeight() != iCoerceAtLeast) {
                    maxHeightScrollView.setMaxHeight(iCoerceAtLeast);
                    EditText editText = noteEditKeyboardPresenter.u;
                    if (editText != null) {
                        editText.requestLayout();
                    }
                }
                noteEditKeyboardPresenter.B.setEnabled(true);
                noteEditKeyboardPresenter.x0().ll1(true);
            } else {
                int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(((height - noteEditKeyboardPresenter.v) - noteEditKeyboardPresenter.x) - noteEditKeyboardPresenter.w, 5);
                if (maxHeightScrollView.getMaxHeight() != iCoerceAtLeast2) {
                    maxHeightScrollView.setMaxHeight(iCoerceAtLeast2);
                }
                noteEditKeyboardPresenter.B.setEnabled(false);
                noteEditKeyboardPresenter.x0().ll1(false);
            }
        }
        NoteEditKeyboardPresenter noteEditKeyboardPresenter2 = (NoteEditKeyboardPresenter) aLambdaS945S0100000_8.l0;
        EditText editText2 = noteEditKeyboardPresenter2.u;
        if (editText2 != null) {
            if (zBooleanValue) {
                if (!editText2.hasFocus()) {
                    int length = editText2.length();
                    editText2.requestFocus();
                    editText2.setSelection(Math.min(noteEditKeyboardPresenter2.y.getFirst().intValue(), length), Math.min(noteEditKeyboardPresenter2.y.getSecond().intValue(), length));
                }
            } else if (editText2.hasFocus()) {
                noteEditKeyboardPresenter2.y = new Pair<>(Integer.valueOf(editText2.getSelectionStart()), Integer.valueOf(editText2.getSelectionEnd()));
                editText2.clearFocus();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031 A[PHI: r1
      0x0031: PHI (r1v19 java.lang.String) = (r1v0 java.lang.String), (r1v20 java.lang.String) binds: [B:71:0x012b, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$75(kotlin.jvm.internal.ALambdaS945S0100000_8 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS945S0100000_8.invoke$75(kotlin.jvm.internal.ALambdaS945S0100000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
