package kotlin.jvm.internal;

import X.AbstractC1754990vf4;
import X.AbstractC1834280xix;
import X.AbstractC380560EpH;
import X.AbstractC399250FeK;
import X.C0EV9;
import X.C0EYM;
import X.C0F45;
import X.C0F8K;
import X.C0F8O;
import X.C0FBS;
import X.C0FK2;
import X.C0FK5;
import X.C0FK7;
import X.C0FKA;
import X.C0FKV;
import X.C0FLM;
import X.C0FMM;
import X.C0FOI;
import X.C0FQQ;
import X.C1371380lgL;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1775630wCM;
import X.C370530EXw;
import X.C371070EZy;
import X.C372120Ebf;
import X.C372180Ebl;
import X.C372190Ebm;
import X.C375060EgP;
import X.C375840Ehf;
import X.C377590EkU;
import X.C377810Ekq;
import X.C378650EmC;
import X.C378730EmK;
import X.C378970Emi;
import X.C379460EnV;
import X.C379470EnW;
import X.C379620Enl;
import X.C379670Enq;
import X.C380880Epn;
import X.C382300Es5;
import X.C384410EvU;
import X.C384420EvV;
import X.C384530Evg;
import X.C384960EwN;
import X.C385930Exw;
import X.C386400Eyh;
import X.C387380F0r;
import X.C387640F1r;
import X.C390100FBd;
import X.C392820FLp;
import X.C395790FXa;
import X.C397000Fah;
import X.C397100Far;
import X.C398100FcT;
import X.C398400Fcx;
import X.C399220FeH;
import X.C532600Knv;
import X.InterfaceC371120Ea3;
import X.InterfaceC371500Eaf;
import X.InterfaceC372130Ebg;
import X.InterfaceC372210Ebo;
import X.InterfaceC372460EcD;
import X.InterfaceC375520Eh9;
import X.InterfaceC376930EjQ;
import X.InterfaceC379550Ene;
import X.InterfaceC380930Eps;
import X.InterfaceC384830EwA;
import X.InterfaceC387150Ezu;
import X.InterfaceC389360F8h;
import X.InterfaceC392520FKl;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteContainerDialogFragment;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditKeyboardPresenter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabPasterData;
import com.bytedance.kmp.live.commonui.feed.FlexListDataCenter;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history.SkyLightHistoryViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1$2$2$1;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel;
import com.bytedance.kmp.live.util.LiveKMPWrapperKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.view.StoryFlowEmptyView;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceViewOverlapAB;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter$subscribeLifecycle$1;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuSurfaceViewCompat;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework.CommonSubscribeServiceAccountAdapter;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.page.CommonSubscribeManageActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic$tickleByManual$1$1;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic$ticklePetAIMsgByManual$1$1;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingsRadioButtonGroup;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgListView;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.SpecificMsgListViewModel;
import com.ss.android.ugc.aweme.im.sdk.detail.viewmodel.GroupSpeakPermissionManageViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendLandScapeFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.GroupDangerMemberFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupManagerAddFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberDetailFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.GroupSilentSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupSpeakableMemberSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.group.utils.MemberListUtil;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupTransferOwnerFragment;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.contact.model.FollowContactReadParam;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.test.TestMainActivity;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.localize.data.database.wcdb.WCDBTableDao;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import com.ss.android.ugc.aweme.mate.apply.MateApplyFragment;
import com.ss.android.ugc.aweme.mate.apply.MateApplyNoticeViewHolder;
import com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel;
import com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel$remoteMateApplyNotice$1;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.privacy.model.SearchPerformanceStep;
import com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.resize.ImageResizeState;
import com.ss.android.ugc.aweme.shortvideo.ui.RecommendCoverTaskObserver;
import com.ss.android.ugc.aweme.shortvideo.ui.RecommendCoverTaskObserver$onStateChanged$1$1$1;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryTask;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.db.MemoryAndDbWriteOperate;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableSharedFlow;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public class ALambdaS533S0200000_8 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(C0EV9 c0ev9, C0EV9<LazyGridIntervalContent> c0ev92, LazyGridState lazyGridState) {
        super(0);
        this.$t = lazyGridState;
        this.l0 = c0ev9;
        this.l1 = c0ev92;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(C0EV9 c0ev9, C0EV9<C387640F1r> c0ev92, LazyStaggeredGridState lazyStaggeredGridState) {
        super(0);
        this.$t = lazyStaggeredGridState;
        this.l0 = c0ev9;
        this.l1 = c0ev92;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(C370530EXw c370530EXw, C372180Ebl c372180Ebl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c370530EXw;
        this.l1 = c372180Ebl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(InterfaceC376930EjQ interfaceC376930EjQ, InterfaceC376930EjQ<V> interfaceC376930EjQ2, C377810Ekq c377810Ekq) {
        super(0);
        this.$t = c377810Ekq;
        this.l0 = interfaceC376930EjQ;
        this.l1 = interfaceC376930EjQ2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(InterfaceC376930EjQ interfaceC376930EjQ, InterfaceC376930EjQ<V> interfaceC376930EjQ2, List<? extends V> list) {
        super(0);
        this.$t = list;
        this.l0 = interfaceC376930EjQ;
        this.l1 = interfaceC376930EjQ2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(C379460EnV c379460EnV, UCTable uCTable, int i) {
        super(0);
        this.$t = i;
        this.l0 = c379460EnV;
        this.l1 = uCTable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(InterfaceC379550Ene interfaceC379550Ene, InterfaceC379550Ene<?, ?> interfaceC379550Ene2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = interfaceC379550Ene;
        this.l0 = interfaceC379550Ene2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(InterfaceC380930Eps interfaceC380930Eps, FollowContactReadParam followContactReadParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC380930Eps;
        this.l0 = followContactReadParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(InterfaceC380930Eps interfaceC380930Eps, InterfaceC380930Eps interfaceC380930Eps2, List<Integer> list) {
        super(0);
        this.$t = list;
        this.l0 = interfaceC380930Eps;
        this.l1 = interfaceC380930Eps2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(InterfaceC384830EwA interfaceC384830EwA, FeedItem feedItem, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC384830EwA;
        this.l1 = feedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(C385930Exw c385930Exw, Room room, int i) {
        super(0);
        this.$t = i;
        this.l0 = c385930Exw;
        this.l1 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(InterfaceC387150Ezu interfaceC387150Ezu, BackwardsCompatNode backwardsCompatNode, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC387150Ezu;
        this.l1 = backwardsCompatNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(C0F8K c0f8k, C0F8O c0f8o, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0f8k;
        this.l0 = c0f8o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(C0FMM c0fmm, AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0fmm;
        this.l1 = androidComposeViewAccessibilityDelegateCompat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(C1775630wCM c1775630wCM, C1775630wCM c1775630wCM2, List<AlbumInfoSet$MediaInfo> list) {
        super(0);
        this.$t = list;
        this.l1 = c1775630wCM;
        this.l0 = c1775630wCM2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(Context context, IMError iMError, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = iMError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(Context context, StoryFlowEmptyView storyFlowEmptyView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = storyFlowEmptyView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(Context context, SpecificMsgListView specificMsgListView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = specificMsgListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(View view, SpecificMsgViewHolder specificMsgViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = specificMsgViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(IdentityArraySet identityArraySet, IdentityArraySet<Object> identityArraySet2, C0FQQ c0fqq) {
        super(0);
        this.$t = c0fqq;
        this.l1 = identityArraySet;
        this.l0 = identityArraySet2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(LayoutNode layoutNode, LayoutNode layoutNode2, Ref.ObjectRef<C0FLM> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = layoutNode;
        this.l0 = layoutNode2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate, LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = layoutNodeLayoutDelegate;
        this.l1 = measurePassDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(NodeCoordinator nodeCoordinator, InterfaceC372460EcD interfaceC372460EcD, int i) {
        super(0);
        this.$t = i;
        this.l1 = nodeCoordinator;
        this.l0 = interfaceC372460EcD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(Fragment fragment, LifecycleOwner lifecycleOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(Fragment fragment, DanmakuSurfaceViewCompat danmakuSurfaceViewCompat, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = danmakuSurfaceViewCompat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(LifecycleOwner lifecycleOwner, RecommendCoverTaskObserver recommendCoverTaskObserver, int i) {
        super(0);
        this.$t = i;
        this.l0 = lifecycleOwner;
        this.l1 = recommendCoverTaskObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(NoteContainerDialogFragment noteContainerDialogFragment, NoteEditKeyboardPresenter noteEditKeyboardPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = noteContainerDialogFragment;
        this.l1 = noteEditKeyboardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(FlexListDataCenter flexListDataCenter, FlexListDataCenter<P, R> flexListDataCenter2, List<? extends R> list) {
        super(0);
        this.$t = list;
        this.l1 = flexListDataCenter;
        this.l0 = flexListDataCenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(SkyLightHistoryViewModel skyLightHistoryViewModel, SkyLightHistoryViewModel skyLightHistoryViewModel2, C0EV9<C384530Evg> c0ev9) {
        super(0);
        this.$t = c0ev9;
        this.l1 = skyLightHistoryViewModel;
        this.l0 = skyLightHistoryViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(ICommonOperationViewModel iCommonOperationViewModel, C384960EwN c384960EwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = iCommonOperationViewModel;
        this.l0 = c384960EwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(SkyLightPasterViewModel skyLightPasterViewModel, LiveTabPasterData liveTabPasterData, int i) {
        super(0);
        this.$t = i;
        this.l1 = skyLightPasterViewModel;
        this.l0 = liveTabPasterData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, ChatStickTopBarServiceLogic chatStickTopBarServiceLogic2, List<GeneralFloatingBar> list) {
        super(0);
        this.$t = list;
        this.l1 = chatStickTopBarServiceLogic;
        this.l0 = chatStickTopBarServiceLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(GroupSettingsRadioButtonGroup groupSettingsRadioButtonGroup, CommonItemView commonItemView, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupSettingsRadioButtonGroup;
        this.l0 = commonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel, SpeakPermissionMode speakPermissionMode, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupSpeakPermissionManageViewModel;
        this.l0 = speakPermissionMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel, GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel2, Set<Long> set) {
        super(0);
        this.$t = set;
        this.l1 = groupSpeakPermissionManageViewModel;
        this.l0 = groupSpeakPermissionManageViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2, CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV22, ArrayList<String> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = callingInviteFiendBottomSheetFragmentV2;
        this.l0 = callingInviteFiendBottomSheetFragmentV22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(GroupMemberListViewModel groupMemberListViewModel, GroupMemberListViewModel groupMemberListViewModel2, List<? extends IMMember> list) {
        super(0);
        this.$t = list;
        this.l1 = groupMemberListViewModel;
        this.l0 = groupMemberListViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(MateApplyNoticeViewHolder mateApplyNoticeViewHolder, C378970Emi c378970Emi, int i) {
        super(0);
        this.$t = i;
        this.l1 = mateApplyNoticeViewHolder;
        this.l0 = c378970Emi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(StoryFriendsPermissionDialog storyFriendsPermissionDialog, Editable editable, int i) {
        super(0);
        this.$t = i;
        this.l1 = storyFriendsPermissionDialog;
        this.l0 = editable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(IBaseDao iBaseDao, IBaseDao<E> iBaseDao2, List<String> list) {
        super(0);
        this.$t = list;
        this.l0 = iBaseDao;
        this.l1 = iBaseDao2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(MemoryAndDbWriteOperate memoryAndDbWriteOperate, MemoryAndDbWriteOperate<M, E> memoryAndDbWriteOperate2, Function1<? super List<? extends E>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = memoryAndDbWriteOperate;
        this.l0 = memoryAndDbWriteOperate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(ArrayList arrayList, ArrayList<String> arrayList2, CallingInviteFiendLandScapeFragmentV2 callingInviteFiendLandScapeFragmentV2) {
        super(0);
        this.$t = callingInviteFiendLandScapeFragmentV2;
        this.l0 = arrayList;
        this.l1 = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(List list, List<? extends IMContact> list2, ContactPickerSearchBoxBlock contactPickerSearchBoxBlock) {
        super(0);
        this.$t = contactPickerSearchBoxBlock;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(List list, List<? extends IMMember> list2, GroupMemberListViewModel groupMemberListViewModel) {
        super(0);
        this.$t = groupMemberListViewModel;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(List list, List<? extends AbstractC380560EpH> list2, SingleTableQueryRemoteTask singleTableQueryRemoteTask) {
        super(0);
        this.$t = singleTableQueryRemoteTask;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(List list, List<? extends AbstractC380560EpH> list2, SingleTableQueryTask singleTableQueryTask) {
        super(0);
        this.$t = singleTableQueryTask;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(Set set, Set<Long> set2, GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel) {
        super(0);
        this.$t = groupSpeakPermissionManageViewModel;
        this.l0 = set;
        this.l1 = set2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(Function1 function1, Function1<? super List<? extends IMMember>, Unit> function12, C375840Ehf c375840Ehf) {
        super(0);
        this.$t = c375840Ehf;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(Function2 function2, Function2<? super ImageResizeState, ? super Bitmap, Unit> function22, Ref.ObjectRef<Bitmap> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(Ref.ObjectRef objectRef, Ref.ObjectRef<InterfaceC372130Ebg> objectRef2, C372120Ebf c372120Ebf) {
        super(0);
        this.$t = c372120Ebf;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(Ref.ObjectRef objectRef, Ref.ObjectRef<InterfaceC371500Eaf> objectRef2, FocusTargetNode focusTargetNode) {
        super(0);
        this.$t = focusTargetNode;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(Ref.ObjectRef objectRef, Ref.ObjectRef<EditText> objectRef2, ImportMediaListView importMediaListView) {
        super(0);
        this.$t = importMediaListView;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(Ref.ObjectRef objectRef, Ref.ObjectRef<Bitmap> objectRef2, Function2<? super ImageResizeState, ? super Bitmap, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(CoroutineScope coroutineScope, LazyListState lazyListState, int i) {
        super(0);
        this.$t = i;
        this.l0 = coroutineScope;
        this.l1 = lazyListState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(Channel channel, Channel<T> channel2, T t2) {
        super(0);
        this.$t = t2;
        this.l0 = channel;
        this.l1 = channel2;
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
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((Channel) aLambdaS533S0200000_8.l0).mo3514trySendJP2dKIU(aLambdaS533S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((NodeCoordinator) aLambdaS533S0200000_8.l1).LJLIL((InterfaceC372460EcD) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((FlexListDataCenter) aLambdaS533S0200000_8.l1).LJ((List) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((ICommonOperationViewModel) aLambdaS533S0200000_8.l1).x2((C384960EwN) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((SkyLightPasterViewModel) aLambdaS533S0200000_8.l1).LJII((LiveTabPasterData) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((C1775630wCM) aLambdaS533S0200000_8.l1).f.setValue((List) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((GroupSettingsRadioButtonGroup) aLambdaS533S0200000_8.l1).setSelectedView((CommonItemView) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((Function1) aLambdaS533S0200000_8.l0).invoke(((C375840Ehf) aLambdaS533S0200000_8.l1).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        return ((InterfaceC380930Eps) aLambdaS533S0200000_8.l0).LJ((List) aLambdaS533S0200000_8.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        return ((InterfaceC376930EjQ) aLambdaS533S0200000_8.l0).LIZLLL((C377810Ekq) aLambdaS533S0200000_8.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        return ((InterfaceC376930EjQ) aLambdaS533S0200000_8.l0).LIZ((C377810Ekq) aLambdaS533S0200000_8.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        return ((InterfaceC376930EjQ) aLambdaS533S0200000_8.l0).LIZIZ((List) aLambdaS533S0200000_8.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((Function2) aLambdaS533S0200000_8.l1).invoke(ImageResizeState.ERROR, (List) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((C0F8K) aLambdaS533S0200000_8.l1).p.invoke((C0F8O) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((IBaseDao) aLambdaS533S0200000_8.l0).LIZ((List) aLambdaS533S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((IBaseDao) aLambdaS533S0200000_8.l0).LJIIJJI((List) aLambdaS533S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((IBaseDao) aLambdaS533S0200000_8.l0).LJIIL((List) aLambdaS533S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((IBaseDao) aLambdaS533S0200000_8.l0).LJIIJJI((List) aLambdaS533S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        return ((IBaseDao) aLambdaS533S0200000_8.l0).LJI((List) aLambdaS533S0200000_8.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((IBaseDao) aLambdaS533S0200000_8.l0).LIZ((List) aLambdaS533S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((IBaseDao) aLambdaS533S0200000_8.l0).LJIIL((List) aLambdaS533S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((IBaseDao) aLambdaS533S0200000_8.l0).LJIIJJI((List) aLambdaS533S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((InterfaceC392520FKl) ((InterfaceC387150Ezu) aLambdaS533S0200000_8.l0)).LIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((Ref.ObjectRef) aLambdaS533S0200000_8.l0).element = C390100FBd.LIZ((C372120Ebf) aLambdaS533S0200000_8.l1, PinnableContainerKt.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        List listLIZJ = ((FlexListDataCenter) aLambdaS533S0200000_8.l1).LIZJ();
        listLIZJ.addAll((List) aLambdaS533S0200000_8.l0);
        ((FlexListDataCenter) aLambdaS533S0200000_8.l1).LJ(listLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((SkyLightHistoryViewModel) aLambdaS533S0200000_8.l1).LJII(((C384530Evg) ((C0EV9) aLambdaS533S0200000_8.l0).getValue()).LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS533S0200000_8.l0, null, null, new SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1$2$2$1((LazyListState) aLambdaS533S0200000_8.l1, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        C385930Exw c385930Exw = (C385930Exw) aLambdaS533S0200000_8.l0;
        Function3<Room, Integer, Map<String, ? extends Object>, Unit> function3 = c385930Exw.LJ;
        if (function3 != null) {
            function3.invoke((Room) aLambdaS533S0200000_8.l1, Integer.valueOf(c385930Exw.LIZ), MapsKt__MapsKt.emptyMap());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        C384410EvU c384410EvU = (C384410EvU) aLambdaS533S0200000_8.l1;
        String str = ((C384420EvV) aLambdaS533S0200000_8.l0).LIZJ;
        c384410EvU.getClass();
        if (str != null) {
            LiveKMPWrapperKt.LIZ(new ALambdaS184S1100000_8(str, c384410EvU, 2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1((ChooseMusicFragment) aLambdaS533S0200000_8.l1, (C532600Knv) aLambdaS533S0200000_8.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((ObservableEmitter) aLambdaS533S0200000_8.l1).onNext(new Triple((C1371380lgL) aLambdaS533S0200000_8.l0, null, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((LiveData) ((CommonSubscribeManageActivity) aLambdaS533S0200000_8.l1).X3().g.getValue()).setValue((CommonSubscribeServiceAccountAdapter) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ((TickleServiceLogic) aLambdaS533S0200000_8.l1), null, null, new TickleServiceLogic$tickleByManual$1$1((TickleServiceLogic) aLambdaS533S0200000_8.l1, (Message) aLambdaS533S0200000_8.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ((TickleServiceLogic) aLambdaS533S0200000_8.l1), null, null, new TickleServiceLogic$ticklePetAIMsgByManual$1$1((TickleServiceLogic) aLambdaS533S0200000_8.l1, (Message) aLambdaS533S0200000_8.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((ChatStickTopBarServiceLogic) aLambdaS533S0200000_8.l1).j.setValue(CollectionsKt___CollectionsKt.filterNotNull((List) aLambdaS533S0200000_8.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel = (GroupSpeakPermissionManageViewModel) aLambdaS533S0200000_8.l1;
        MutableSharedFlow<AbstractC399250FeK> mutableSharedFlow = groupSpeakPermissionManageViewModel.c;
        final SpeakPermissionMode speakPermissionMode = (SpeakPermissionMode) aLambdaS533S0200000_8.l0;
        groupSpeakPermissionManageViewModel.Zk1(mutableSharedFlow, new AbstractC399250FeK(speakPermissionMode) { // from class: X.0FeM
            {
                Intrinsics.checkNotNullParameter(speakPermissionMode, "mode");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((CallingInviteFiendBottomSheetFragmentV2) aLambdaS533S0200000_8.l1).uW((ArrayList) aLambdaS533S0200000_8.l0);
        CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2 = (CallingInviteFiendBottomSheetFragmentV2) aLambdaS533S0200000_8.l1;
        callingInviteFiendBottomSheetFragmentV2.vW(new ALambdaS839S0100000_8(callingInviteFiendBottomSheetFragmentV2, 252));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        IMContactAdaptDataLayer iMContactAdaptDataLayer = IMContactAdaptDataLayer.LIZ;
        C380880Epn<List<InterfaceC375520Eh9>> c380880EpnLIZJ = ((InterfaceC380930Eps) aLambdaS533S0200000_8.l1).LIZJ((FollowContactReadParam) aLambdaS533S0200000_8.l0);
        iMContactAdaptDataLayer.getClass();
        return c380880EpnLIZJ.LIZJ(AFLambdaS360S0000000_8.get$arr$(222));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        IdentityArraySet identityArraySet = (IdentityArraySet) aLambdaS533S0200000_8.l1;
        C0FQQ c0fqq = (C0FQQ) aLambdaS533S0200000_8.l0;
        Object[] objArr = identityArraySet.b;
        int i = identityArraySet.a;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            c0fqq.LJIIIZ(obj);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((InterfaceC376930EjQ) aLambdaS533S0200000_8.l0).LIZ(C377590EkU.LIZ());
        return ((InterfaceC376930EjQ) aLambdaS533S0200000_8.l0).LIZIZ((List) aLambdaS533S0200000_8.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((WCDBTableDao) aLambdaS533S0200000_8.l1).LJIIJ().insertOrReplaceObjects((List) aLambdaS533S0200000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        return CollectionsKt___CollectionsKt.toList(((IBaseDao) aLambdaS533S0200000_8.l0).LJI((List) aLambdaS533S0200000_8.l1).values());
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        return CollectionsKt___CollectionsKt.toList(((IBaseDao) aLambdaS533S0200000_8.l0).LJI((List) aLambdaS533S0200000_8.l1).values());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, androidx.compose.ui.focus.FocusPropertiesImpl] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((Ref.ObjectRef) aLambdaS533S0200000_8.l0).element = ((FocusTargetNode) aLambdaS533S0200000_8.l1).LLFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        return Boolean.valueOf(((MemoryAndDbWriteOperate) aLambdaS533S0200000_8.l1).LIZLLL.LJIIIIZZ((Function1) aLambdaS533S0200000_8.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        T t2 = ((Ref.ObjectRef) aLambdaS533S0200000_8.l0).element;
        if (t2 != 0) {
            ((Function2) aLambdaS533S0200000_8.l1).invoke(ImageResizeState.COMPLETE, t2);
        } else {
            ((Function2) aLambdaS533S0200000_8.l1).invoke(ImageResizeState.ERROR, t2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        ((Function2) aLambdaS533S0200000_8.l1).invoke(ImageResizeState.ERROR, ((Ref.ObjectRef) aLambdaS533S0200000_8.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) ((C0EV9) aLambdaS533S0200000_8.l0).getValue();
        return new LazyGridItemProviderImpl((LazyGridState) aLambdaS533S0200000_8.l1, lazyGridIntervalContent, new NearestRangeKeyIndexMap((IntRange) ((LazyGridState) aLambdaS533S0200000_8.l1).LIZ.LJ.getValue(), lazyGridIntervalContent));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter = new DanmakuSurfaceViewRenderAdapter();
        Fragment lifecycleOwner = (Fragment) aLambdaS533S0200000_8.l0;
        final DanmakuSurfaceViewCompat danmakuSurfaceViewCompat = (DanmakuSurfaceViewCompat) aLambdaS533S0200000_8.l1;
        danmakuSurfaceViewRenderAdapter.i = new C0FOI() { // from class: X.0FTZ
            @Override // X.C0FOI
            public final void LIZ(Rect outRect) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                C0XAI c0xaiInvoke = danmakuSurfaceViewCompat.LIZ.invoke();
                if (c0xaiInvoke == null) {
                    return;
                }
                if (((Boolean) DanmakuSurfaceViewOverlapAB.LIZ.getValue()).booleanValue()) {
                    c0xaiInvoke.jc1(outRect);
                } else {
                    c0xaiInvoke.Z10(outRect);
                }
            }
        };
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        lifecycleOwner.getLifecycle().addObserver(new DanmakuSurfaceViewRenderAdapter$subscribeLifecycle$1(danmakuSurfaceViewRenderAdapter));
        return danmakuSurfaceViewRenderAdapter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        C387640F1r c387640F1r = (C387640F1r) ((C0EV9) aLambdaS533S0200000_8.l0).getValue();
        return new LazyStaggeredGridItemProviderImpl((LazyStaggeredGridState) aLambdaS533S0200000_8.l1, c387640F1r, new NearestRangeKeyIndexMap((IntRange) ((LazyStaggeredGridState) aLambdaS533S0200000_8.l1).LIZ.LJII.getValue(), c387640F1r));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ((Context) aLambdaS533S0200000_8.l0);
        if (contextLJIIIIZZ == null) {
            contextLJIIIIZZ = (Context) aLambdaS533S0200000_8.l0;
        }
        Intrinsics.checkNotNull(contextLJIIIIZZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) contextLJIIIIZZ;
        C395790FXa c395790FXa = ((SpecificMsgListView) aLambdaS533S0200000_8.l1).d;
        if (c395790FXa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c395790FXa = null;
        }
        SpecificMsgListViewModel specificMsgListViewModelLIZ = C398100FcT.LIZ(c395790FXa.LIZ, fragmentActivity);
        String str = ((SpecificMsgListView) aLambdaS533S0200000_8.l1).b;
        specificMsgListViewModelLIZ.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        specificMsgListViewModelLIZ.a = str;
        return specificMsgListViewModelLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(((View) aLambdaS533S0200000_8.l0).getContext());
        if (contextLJIIIIZZ == null) {
            contextLJIIIIZZ = ((View) aLambdaS533S0200000_8.l0).getContext();
        }
        Intrinsics.checkNotNull(contextLJIIIIZZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return C398100FcT.LIZ(((SpecificMsgViewHolder) aLambdaS533S0200000_8.l1).a.LIZ, (FragmentActivity) contextLJIIIIZZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel = (GroupSpeakPermissionManageViewModel) aLambdaS533S0200000_8.l1;
        ALambdaS481S0200000_8 aLambdaS481S0200000_8 = new ALambdaS481S0200000_8((Set) aLambdaS533S0200000_8.l0, (Set<Long>) groupSpeakPermissionManageViewModel, (GroupSpeakPermissionManageViewModel) 85);
        groupSpeakPermissionManageViewModel.getClass();
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String str = groupSpeakPermissionManageViewModel.a;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str = null;
        }
        GroupMemberManager.LJIIL(str, new ALambdaS892S0100000_8(aLambdaS481S0200000_8, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 234));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        C370530EXw c370530EXw = (C370530EXw) aLambdaS533S0200000_8.l0;
        if (c370530EXw == null) {
            InterfaceC372210Ebo interfaceC372210EboLLFF = ((C372180Ebl) aLambdaS533S0200000_8.l1).LLFF();
            if (interfaceC372210EboLLFF != null) {
                return C372190Ebm.LIZ(C0EYM.LIZIZ, C386400Eyh.LIZIZ(interfaceC372210EboLLFF.LIZ()));
            }
            return null;
        }
        return c370530EXw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        Fragment fragment = (Fragment) aLambdaS533S0200000_8.l0;
        if (!(fragment instanceof GroupManagerAddFragment) && !(fragment instanceof C397000Fah) && !(fragment instanceof GroupMemberDetailFragment) && !(fragment instanceof C397100Far) && !(fragment instanceof GroupSilentSelectFragment) && !(fragment instanceof GroupDangerMemberFragment) && !(fragment instanceof GroupTransferOwnerFragment) && !(fragment instanceof GroupSpeakableMemberSelectFragment)) {
            return (LifecycleOwner) aLambdaS533S0200000_8.l1;
        }
        return fragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        boolean z;
        GroupMemberListViewModel groupMemberListViewModel = (GroupMemberListViewModel) aLambdaS533S0200000_8.l1;
        if (groupMemberListViewModel.f == 15) {
            z = true;
        } else {
            z = false;
        }
        List listCl1 = GroupMemberListViewModel.Cl1(groupMemberListViewModel, (List) aLambdaS533S0200000_8.l0, z);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listCl1);
        GroupMemberListViewModel groupMemberListViewModel2 = (GroupMemberListViewModel) aLambdaS533S0200000_8.l1;
        if (groupMemberListViewModel2.f == 15) {
            groupMemberListViewModel2.g.postValue(GroupMemberListViewModel.Bl1(arrayList));
        } else {
            groupMemberListViewModel2.g.postValue(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        TestMainActivity testMainActivity = (TestMainActivity) aLambdaS533S0200000_8.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已随机删除历史消息");
        sb.append(((List) aLambdaS533S0200000_8.l0).size());
        sb.append((char) 26465);
        C1745020vOz.LJIIIIZZ(testMainActivity, StringBuilderCache.release(sb), 0, 12);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        View view = (View) ((Ref.ObjectRef) aLambdaS533S0200000_8.l0).element;
        if (view != null) {
            ImportMediaListView importMediaListView = (ImportMediaListView) aLambdaS533S0200000_8.l1;
            view.requestFocus();
            Object systemService = importMediaListView.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(view, 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        String string;
        Function1<SearchPerformanceStep, Unit> function1;
        PermissionDialogConfig permissionDialogConfig = ((StoryFriendsPermissionDialog) aLambdaS533S0200000_8.l1).permissionDialogConfig;
        if (permissionDialogConfig != null && (function1 = permissionDialogConfig.LJIILLIIL) != null) {
            function1.invoke(SearchPerformanceStep.LOAD_SEARCH_START);
        }
        C375060EgP c375060EgP = ((StoryFriendsPermissionDialog) aLambdaS533S0200000_8.l1).userSelectCombineViewModel;
        if (c375060EgP != null) {
            Editable editable = (Editable) aLambdaS533S0200000_8.l0;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            c375060EgP.Yk1(string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) aLambdaS533S0200000_8.l0), Dispatchers.getMain(), null, new RecommendCoverTaskObserver$onStateChanged$1$1$1((RecommendCoverTaskObserver) aLambdaS533S0200000_8.l1, (LifecycleOwner) aLambdaS533S0200000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        List list = (List) aLambdaS533S0200000_8.l0;
        if ((list instanceof List) && list != null) {
            ((InterfaceC379550Ene) ((SingleTableQueryRemoteTask) aLambdaS533S0200000_8.l1).LIZJ.getValue()).LIZLLL("query_fill").LIZ(list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        List list = (List) aLambdaS533S0200000_8.l0;
        if ((list instanceof List) && list != null) {
            ((InterfaceC379550Ene) ((SingleTableQueryTask) aLambdaS533S0200000_8.l1).LIZLLL.getValue()).LIZLLL("query_fill").LIZ(list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        IBaseDao iBaseDao = (IBaseDao) aLambdaS533S0200000_8.l0;
        List list = (List) aLambdaS533S0200000_8.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC380560EpH) it.next()).LIZ());
        }
        return iBaseDao.LJI(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        IBaseDao iBaseDao = (IBaseDao) aLambdaS533S0200000_8.l0;
        List list = (List) aLambdaS533S0200000_8.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC380560EpH) it.next()).LIZ());
        }
        return iBaseDao.LJI(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        return Boolean.valueOf(((InterfaceC379550Ene) aLambdaS533S0200000_8.l1).LIZLLL("").LJIIIZ((List) aLambdaS533S0200000_8.l0, new C378650EmC(SyncSampleEntry.TYPE, LocalizeDataNetScene.IncreaseSync, null), null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        C0F45 placementScope;
        NodeCoordinator nodeCoordinator = ((LayoutNodeLayoutDelegate) aLambdaS533S0200000_8.l0).LIZ().k;
        if (nodeCoordinator == null || (placementScope = nodeCoordinator.h) == null) {
            placementScope = C0FBS.LIZ(((LayoutNodeLayoutDelegate) aLambdaS533S0200000_8.l0).LIZ).getPlacementScope();
        }
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = (LayoutNodeLayoutDelegate.MeasurePassDelegate) aLambdaS533S0200000_8.l1;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = (LayoutNodeLayoutDelegate) aLambdaS533S0200000_8.l0;
        Function1<? super InterfaceC389360F8h, Unit> function1 = measurePassDelegate.z;
        if (function1 == null) {
            NodeCoordinator nodeCoordinatorLIZ = layoutNodeLayoutDelegate.LIZ();
            long j = measurePassDelegate.A;
            float f = measurePassDelegate.B;
            placementScope.getClass();
            C0F45.LJ(nodeCoordinatorLIZ, j, f);
        } else {
            NodeCoordinator nodeCoordinatorLIZ2 = layoutNodeLayoutDelegate.LIZ();
            long j2 = measurePassDelegate.A;
            float f2 = measurePassDelegate.B;
            placementScope.getClass();
            long j3 = nodeCoordinatorLIZ2.e;
            nodeCoordinatorLIZ2.LJJJJLL(C371070EZy.LIZ(((int) (j2 >> 32)) + ((int) (j3 >> 32)), C387380F0r.LIZJ(j2) + C387380F0r.LIZJ(j3)), f2, function1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        Fragment fragment;
        EditText editText;
        if (!((NoteContainerDialogFragment) aLambdaS533S0200000_8.l0).isExit() && (fragment = QPresenterKt.getFragment((NoteEditKeyboardPresenter) aLambdaS533S0200000_8.l1)) != null && fragment.isAdded() && (editText = ((NoteEditKeyboardPresenter) aLambdaS533S0200000_8.l1).u) != null && editText.requestFocus()) {
            EditText editText2 = ((NoteEditKeyboardPresenter) aLambdaS533S0200000_8.l1).u;
            int i = C398400Fcx.LIZ;
            InputMethodManager inputMethodManager = (InputMethodManager) editText2.getContext().getApplicationContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText2, 2);
            }
            ((NoteEditKeyboardPresenter) aLambdaS533S0200000_8.l1).x0().ll1(true);
            ((NoteEditKeyboardPresenter) aLambdaS533S0200000_8.l1).B.setEnabled(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS533S0200000_8 r10) {
        /*
            java.lang.Object r0 = r10.l0
            X.0EwA r0 = (X.InterfaceC384830EwA) r0
            if (r0 == 0) goto L1d
            kotlin.jvm.functions.Function3 r3 = r0.LIZJ()
            if (r3 == 0) goto L1d
            java.lang.Object r2 = r10.l1
            com.bytedance.kmp.live.bean.feed.FeedItem r2 = (com.bytedance.kmp.live.bean.feed.FeedItem) r2
            int r0 = r2.LIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r3.invoke(r2, r1, r0)
        L1d:
            java.lang.Object r2 = r10.l0
            X.0EwA r2 = (X.InterfaceC384830EwA) r2
            if (r2 == 0) goto L5f
            X.0EwH r3 = new X.0EwH
            java.lang.Object r0 = r10.l1
            com.bytedance.kmp.live.bean.feed.FeedItem r0 = (com.bytedance.kmp.live.bean.feed.FeedItem) r0
            com.bytedance.kmp.live.bean.Room r0 = r0.LIZJ
            if (r0 == 0) goto L62
            long r4 = r0.LIZ
            com.bytedance.kmp.live.bean.User r0 = r0.LJII
            if (r0 == 0) goto L64
            long r0 = r0.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L39:
            java.lang.String r6 = java.lang.String.valueOf(r0)
            java.lang.Object r1 = r10.l1
            com.bytedance.kmp.live.bean.feed.FeedItem r1 = (com.bytedance.kmp.live.bean.feed.FeedItem) r1
            java.lang.String r7 = r1.LIZIZ
            com.bytedance.kmp.live.bean.Room r0 = r1.LIZJ
            if (r0 == 0) goto L53
            com.bytedance.kmp.live.bean.LabelInfo r0 = r0.LJIIIZ
            if (r0 == 0) goto L53
            com.bytedance.kmp.live.bean.SpliceLabel r0 = r0.LIZIZ
            if (r0 == 0) goto L53
            java.lang.String r8 = r0.LIZ
            if (r8 != 0) goto L55
        L53:
            java.lang.String r8 = ""
        L55:
            java.lang.String r9 = "dual"
            java.lang.String r10 = r1.LJ
            r3.<init>(r4, r6, r7, r8, r9, r10)
            r2.LJFF(r3)
        L5f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L62:
            r4 = 0
        L64:
            r0 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS533S0200000_8.invoke$16(kotlin.jvm.internal.ALambdaS533S0200000_8):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        RecyclerView recyclerView = new RecyclerView((Context) aLambdaS533S0200000_8.l0);
        StoryFlowEmptyView storyFlowEmptyView = (StoryFlowEmptyView) aLambdaS533S0200000_8.l1;
        Context context = (Context) aLambdaS533S0200000_8.l0;
        recyclerView.setAdapter(storyFlowEmptyView.getConcatAdapter());
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(context, storyFlowEmptyView.getGridLayoutInfoGroup().getSpanCount());
        wrapGridLayoutManager.setSpanSizeLookup(storyFlowEmptyView.getGridLayoutInfoGroup().LJJJLZIJ());
        recyclerView.setLayoutManager(wrapGridLayoutManager);
        recyclerView.addItemDecoration(storyFlowEmptyView.getGridLayoutInfoGroup().LLJILLL());
        recyclerView.setItemAnimator(null);
        return recyclerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        String checkMsg;
        Integer statusCode;
        String statusMsg;
        Context contextLIZJ = (Context) aLambdaS533S0200000_8.l1;
        IMError iMError = (IMError) aLambdaS533S0200000_8.l0;
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(contextLIZJ, 183);
        if (contextLIZJ == null) {
            contextLIZJ = C1740710vI2.LIZJ();
        }
        if (iMError != null && (checkMsg = iMError.getCheckMsg()) != null && checkMsg.length() != 0) {
            CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, iMError.getCheckMsg());
            if (checkMsgInfo != null && (statusMsg = checkMsgInfo.getStatusMsg()) != null && statusMsg.length() != 0) {
                C1745020vOz.LIZJ(contextLIZJ, checkMsgInfo.getStatusMsg(), 12);
            } else {
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                if (checkMsgInfo != null) {
                    statusCode = checkMsgInfo.getStatusCode();
                } else {
                    statusCode = null;
                }
                if (!iChatRoomServiceLIZIZ.LLILLIZIL(statusCode)) {
                    aLambdaS892S0100000_8.invoke(contextLIZJ);
                } else {
                    IMLog.i("im", "not toast for RealName");
                }
            }
        } else {
            aLambdaS892S0100000_8.invoke(contextLIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        RecyclerView recyclerView = null;
        if (((List) aLambdaS533S0200000_8.l0).isEmpty()) {
            View view = ((ContactPickerSearchBoxBlock) aLambdaS533S0200000_8.l1).v;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchIcon");
                view = null;
            }
            ViewExtensionsKt.LJIIIIZZ(view);
        } else {
            View view2 = ((ContactPickerSearchBoxBlock) aLambdaS533S0200000_8.l1).v;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchIcon");
                view2 = null;
            }
            ViewExtensionsKt.makeGone(view2);
        }
        RecyclerView recyclerView2 = ((ContactPickerSearchBoxBlock) aLambdaS533S0200000_8.l1).u;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHeadList");
        } else {
            recyclerView = recyclerView2;
        }
        final ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = (ContactPickerSearchBoxBlock) aLambdaS533S0200000_8.l1;
        final List list = (List) aLambdaS533S0200000_8.l0;
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0FDJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView3 = contactPickerSearchBoxBlock.u;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvHeadList");
                    recyclerView3 = null;
                }
                recyclerView3.scrollToPosition(RangesKt___RangesKt.coerceAtLeast(list.size(), 1) - 1);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0FeS] */
    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        if (((Set) aLambdaS533S0200000_8.l0).isEmpty()) {
            GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel = (GroupSpeakPermissionManageViewModel) aLambdaS533S0200000_8.l1;
            groupSpeakPermissionManageViewModel.Zk1(groupSpeakPermissionManageViewModel.d, new C399220FeH(CollectionsKt__CollectionsKt.emptyList()));
        } else {
            GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel2 = (GroupSpeakPermissionManageViewModel) aLambdaS533S0200000_8.l1;
            List list = CollectionsKt___CollectionsKt.toList((Set) aLambdaS533S0200000_8.l0);
            final ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8((GroupSpeakPermissionManageViewModel) aLambdaS533S0200000_8.l1, 237);
            final ALambdaS892S0100000_8 aLambdaS892S0100000_82 = new ALambdaS892S0100000_8((GroupSpeakPermissionManageViewModel) aLambdaS533S0200000_8.l1, 238);
            AbstractC1754990vf4 abstractC1754990vf4Al1 = groupSpeakPermissionManageViewModel2.al1();
            final String strLIZJ = groupSpeakPermissionManageViewModel2.al1().LIZJ();
            abstractC1754990vf4Al1.LJIIIZ(list, new AbstractC1834280xix<List<? extends Long>>(strLIZJ) { // from class: X.0FeS
                @Override // X.AbstractC1834280xix
                public final C1834290xiy LIZ() {
                    return new C1834290xiy("v1/conversation/block_member", System.currentTimeMillis(), "set_member_block_status", "GroupSpeakPermissionManageViewModel", MapsKt__MapsKt.mapOf(TuplesKt.to("to_status", "SPEAKABLE"), TuplesKt.to("silent_time", String.valueOf(System.currentTimeMillis()))));
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    super.onFailure(iMError);
                    IMModuleTag iMModuleTag = IMModuleTag.SPEAK_PERMISSION;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupSpeakPermissionManageViewModel.setMemberSpeakable failed, error: ");
                    sb.append(iMError);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    Function1<IMError, Unit> function1 = aLambdaS892S0100000_82;
                    if (function1 != null) {
                        function1.invoke(iMError);
                    }
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    super.onSuccess(obj);
                    IMModuleTag iMModuleTag = IMModuleTag.SPEAK_PERMISSION;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupSpeakPermissionManageViewModel.setMemberSpeakable success: ");
                    sb.append(obj);
                    sb.append(']');
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    Function1<List<Long>, Unit> function1 = aLambdaS892S0100000_8;
                    if (function1 != null) {
                        function1.invoke(obj);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        Context context;
        int i;
        if ((!((ArrayList) aLambdaS533S0200000_8.l0).isEmpty()) && (context = ((CallingInviteFiendLandScapeFragmentV2) aLambdaS533S0200000_8.l1).getContext()) != null) {
            ArrayList arrayList = (ArrayList) aLambdaS533S0200000_8.l0;
            if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                i = R.string.__res_0x7f11454f;
                DuxToast.showText(context, i);
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII((String) it.next());
                    if (conversationLJII != null && conversationLJII.isMember()) {
                        i = R.string.__res_0x7f113b37;
                        break;
                    }
                }
                i = R.string.__res_0x7f11454f;
                DuxToast.showText(context, i);
            }
        }
        ((CallingInviteFiendLandScapeFragmentV2) aLambdaS533S0200000_8.l1).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        if (!((C379460EnV) aLambdaS533S0200000_8.l0).LJ) {
            UCTable table = (UCTable) aLambdaS533S0200000_8.l1;
            Intrinsics.checkNotNullParameter(table, "table");
            if (C378730EmK.LIZJ(table.getIdlTableName()) && ((C379460EnV) aLambdaS533S0200000_8.l0).LIZJ.isEmpty()) {
                return C379620Enl.LIZ((C379460EnV) aLambdaS533S0200000_8.l0, (UCTable) aLambdaS533S0200000_8.l1);
            }
        }
        return UCDataGetter.LIZ((UCTable) aLambdaS533S0200000_8.l1, (C379460EnV) aLambdaS533S0200000_8.l0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS533S0200000_8 r7) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS533S0200000_8.invoke$12(kotlin.jvm.internal.ALambdaS533S0200000_8):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        Integer numValueOf;
        Collection collectionEmptyList;
        List list = (List) aLambdaS533S0200000_8.l0;
        if (list == null) {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                Member member = ((IMMember) obj).getMember();
                if (member != null) {
                    numValueOf = Integer.valueOf(member.getRole());
                } else {
                    numValueOf = null;
                }
                Object arrayList = linkedHashMap.get(numValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            List list2 = (List) linkedHashMap.get(Integer.valueOf(GroupRole.OWNER.getValue()));
            if (list2 != null) {
                arrayList2.addAll(MemberListUtil.LIZJ(list2));
            }
            List list3 = (List) linkedHashMap.get(Integer.valueOf(GroupRole.MANAGER.getValue()));
            if (list3 != null) {
                arrayList2.addAll(MemberListUtil.LIZJ(list3));
            }
            List list4 = (List) linkedHashMap.get(Integer.valueOf(GroupRole.ORDINARY.getValue()));
            collectionEmptyList = arrayList2;
            if (list4 != null) {
                arrayList2.addAll(MemberListUtil.LIZJ(list4));
                collectionEmptyList = arrayList2;
            }
        }
        ((GroupMemberListViewModel) aLambdaS533S0200000_8.l1).g.postValue(CollectionsKt___CollectionsKt.toMutableList(collectionEmptyList));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        MateApplyFragment mateApplyFragment;
        MateApplyNoticeViewHolder mateApplyNoticeViewHolder = (MateApplyNoticeViewHolder) aLambdaS533S0200000_8.l1;
        C378970Emi mateApplyInfo = (C378970Emi) aLambdaS533S0200000_8.l0;
        LifecycleOwner parent = mateApplyNoticeViewHolder.getParent();
        String uid = null;
        if (parent instanceof MateApplyFragment) {
            mateApplyFragment = (MateApplyFragment) parent;
        } else {
            mateApplyFragment = null;
        }
        if (mateApplyFragment != null) {
            Intrinsics.checkNotNullParameter(mateApplyInfo, "mateApplyInfo");
            MateApplyViewModel mateApplyViewModelXV = mateApplyFragment.xV();
            mateApplyViewModelXV.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remoteMateApplyNotice, mateApplyInfo: ");
            sb.append(mateApplyInfo);
            RelationLog.i("Social_Friends_MateApplyViewModel", StringBuilderCache.release(sb));
            mateApplyViewModelXV.getData().remove(mateApplyInfo);
            mateApplyViewModelXV.cl1();
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MateApplyViewModel$remoteMateApplyNotice$1(mateApplyInfo, null), 2, null);
        }
        C378970Emi mateApplyInfo2 = (C378970Emi) aLambdaS533S0200000_8.l0;
        Intrinsics.checkNotNullParameter(mateApplyInfo2, "mateApplyInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User userLJIIIIZZ = mateApplyInfo2.LJIIIIZZ();
        if (userLJIIIIZZ != null) {
            uid = userLJIIIIZZ.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("relation_tag", C382300Es5.LIZ(mateApplyInfo2.LJIIIIZZ()));
        eventMapBuilderNewBuilder.appendParam("to_status", C382300Es5.LIZIZ(mateApplyInfo2.LJII()));
        eventMapBuilderNewBuilder.appendParam("is_comment", C1748690vUu.LIZIZ(mateApplyInfo2.LJI()) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_request_cell", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "deleteMateApplyCell", "(Lcom/ss/android/ugc/aweme/mate/apply/MateApplyInfo;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        Object obj = "";
        Object objFirstOrNull = null;
        if (!((C379460EnV) aLambdaS533S0200000_8.l0).LJ) {
            UCTable table = (UCTable) aLambdaS533S0200000_8.l1;
            Intrinsics.checkNotNullParameter(table, "table");
            if (C378730EmK.LIZJ(table.getIdlTableName())) {
                UCTable table2 = (UCTable) aLambdaS533S0200000_8.l1;
                Object objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C379460EnV) aLambdaS533S0200000_8.l0).LIZIZ);
                if (objFirstOrNull2 != null) {
                    obj = objFirstOrNull2;
                }
                Intrinsics.checkNotNullParameter(table2, "table");
                UserCenterResponse userCenterResponseLIZ = C379620Enl.LIZ(C379470EnW.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(obj)), table2);
                if (userCenterResponseLIZ.isSuccess()) {
                    C379670Enq c379670Enq = UserCenterResponse.Companion;
                    List list = (List) userCenterResponseLIZ.getResult();
                    if (list != null) {
                        objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
                    }
                    c379670Enq.getClass();
                    return C379670Enq.LIZIZ(objFirstOrNull);
                }
                C379670Enq c379670Enq2 = UserCenterResponse.Companion;
                Throwable throwable = userCenterResponseLIZ.getThrowable();
                if (throwable == null) {
                    throwable = new RuntimeException("failed");
                }
                c379670Enq2.getClass();
                return C379670Enq.LIZ(throwable);
            }
        }
        UserCenterResponse userCenterResponseLIZ2 = UCDataGetter.LIZ((UCTable) aLambdaS533S0200000_8.l1, (C379460EnV) aLambdaS533S0200000_8.l0, null);
        Intrinsics.checkNotNullParameter(userCenterResponseLIZ2, "<this>");
        List list2 = (List) userCenterResponseLIZ2.getResult();
        if (list2 != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2);
        }
        if (userCenterResponseLIZ2.isSuccess()) {
            UserCenterResponse.Companion.getClass();
            return C379670Enq.LIZIZ(objFirstOrNull);
        }
        C379670Enq c379670Enq3 = UserCenterResponse.Companion;
        Throwable throwable2 = userCenterResponseLIZ2.getThrowable();
        if (throwable2 == null) {
            throwable2 = new RuntimeException("");
        }
        c379670Enq3.getClass();
        return C379670Enq.LIZ(throwable2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, X.0FLM] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [X.0FK7] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS533S0200000_8 aLambdaS533S0200000_8) {
        C0FK5 c0fk5 = ((LayoutNode) aLambdaS533S0200000_8.l1).x;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS533S0200000_8.l0;
        if ((c0fk5.LJ.d & 8) != 0) {
            for (C0FK7 c0fk7 = c0fk5.LIZLLL; c0fk7 != null; c0fk7 = c0fk7.e) {
                if ((c0fk7.c & 8) != 0) {
                    C0FKA c0fkaLIZJ = c0fk7;
                    ?? c392820FLp = 0;
                    do {
                        if (c0fkaLIZJ instanceof C0FKV) {
                            C0FKV c0fkv = (C0FKV) c0fkaLIZJ;
                            if (c0fkv.LJIILLIIL()) {
                                ?? c0flm = new C0FLM();
                                objectRef.element = c0flm;
                                c0flm.c = true;
                            }
                            if (c0fkv.LJLJLLL()) {
                                ((C0FLM) objectRef.element).b = true;
                            }
                            c0fkv.LJJZZIII((C0FLM) objectRef.element);
                        } else if ((c0fkaLIZJ.c & 8) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                            C0FK7 c0fk72 = c0fkaLIZJ.o;
                            int i = 0;
                            c392820FLp = c392820FLp;
                            c0fkaLIZJ = c0fkaLIZJ;
                            while (c0fk72 != null) {
                                if ((c0fk72.c & 8) != 0) {
                                    i++;
                                    c392820FLp = c392820FLp;
                                    if (i == 1) {
                                        c0fkaLIZJ = c0fk72;
                                    } else {
                                        if (c392820FLp == 0) {
                                            c392820FLp = new C392820FLp(new C0FK7[16]);
                                        }
                                        if (c0fkaLIZJ != 0) {
                                            c392820FLp.LIZIZ(c0fkaLIZJ);
                                            c0fkaLIZJ = 0;
                                        }
                                        c392820FLp.LIZIZ(c0fk72);
                                    }
                                }
                                c0fk72 = c0fk72.f;
                                c392820FLp = c392820FLp;
                                c0fkaLIZJ = c0fkaLIZJ;
                            }
                            if (i == 1) {
                            }
                        }
                        c0fkaLIZJ = C0FK2.LIZJ(c392820FLp);
                    } while (c0fkaLIZJ != 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(WCDBTableDao wCDBTableDao, WCDBTableDao<E> wCDBTableDao2, List<? extends E> list) {
        super(0);
        this.$t = list;
        this.l1 = wCDBTableDao;
        this.l0 = wCDBTableDao2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(Function2 function2, Function2<? super ImageResizeState, ? super List<? extends VEFrame>, Unit> function22, List<VEFrame> list) {
        super(0);
        this.$t = list;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(TestMainActivity testMainActivity, TestMainActivity testMainActivity2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = testMainActivity;
        this.l0 = testMainActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS533S0200000_8(ObservableEmitter observableEmitter, ObservableEmitter<Triple<C1371380lgL, Typeface, String>> observableEmitter2, C1371380lgL c1371380lgL) {
        super(0);
        this.$t = c1371380lgL;
        this.l1 = observableEmitter;
        this.l0 = observableEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(TickleServiceLogic tickleServiceLogic, Message message, int i) {
        super(0);
        this.$t = i;
        this.l1 = tickleServiceLogic;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(ChooseMusicFragment chooseMusicFragment, C532600Knv c532600Knv, int i) {
        super(0);
        this.$t = i;
        this.l1 = chooseMusicFragment;
        this.l0 = c532600Knv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(C384410EvU c384410EvU, C384420EvV c384420EvV, int i) {
        super(0);
        this.$t = i;
        this.l1 = c384410EvU;
        this.l0 = c384420EvV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS533S0200000_8(CommonSubscribeManageActivity commonSubscribeManageActivity, CommonSubscribeServiceAccountAdapter commonSubscribeServiceAccountAdapter, int i) {
        super(0);
        this.$t = i;
        this.l1 = commonSubscribeManageActivity;
        this.l0 = commonSubscribeServiceAccountAdapter;
    }
}
