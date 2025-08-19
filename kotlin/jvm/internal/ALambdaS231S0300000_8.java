package kotlin.jvm.internal;

import X.AbstractC1834280xix;
import X.AbstractC381960ErX;
import X.AbstractC389020F6z;
import X.C0EV9;
import X.C0EX3;
import X.C0F2J;
import X.C0F45;
import X.C0F5S;
import X.C0F71;
import X.C0F73;
import X.C0F7D;
import X.C0FCX;
import X.C0FF8;
import X.C0FHJ;
import X.C0FK2;
import X.C0FLY;
import X.C0FQE;
import X.C0FRY;
import X.C0FT4;
import X.C0FXC;
import X.C0FXG;
import X.C1210860hVR;
import X.C1294670jgc;
import X.C1294680jgd;
import X.C1729590v06;
import X.C1729700v0H;
import X.C1748700vUv;
import X.C1832960xgp;
import X.C194804113f;
import X.C277520AnT;
import X.C370440EXn;
import X.C373660Ee9;
import X.C375850Ehg;
import X.C378970Emi;
import X.C379450EnU;
import X.C379600Enj;
import X.C382570EsW;
import X.C382600EsZ;
import X.C382740Esn;
import X.C382900Et3;
import X.C383100EtN;
import X.C385320Ewx;
import X.C385460ExB;
import X.C385640ExT;
import X.C385680ExX;
import X.C385870Exq;
import X.C385880Exr;
import X.C387380F0r;
import X.C388920F6p;
import X.C390150FBi;
import X.C390610FDc;
import X.C390850FEa;
import X.C394230FRa;
import X.C394240FRb;
import X.C394760FTb;
import X.C394840FTj;
import X.C394860FTl;
import X.C397450FbQ;
import X.C398470Fd4;
import X.C398590FdG;
import X.C522410KUa;
import X.C527740Kg5;
import X.C817760Vvn;
import X.InterfaceC371550Eak;
import X.InterfaceC372880Ect;
import X.InterfaceC384950EwM;
import X.InterfaceC385220Ewn;
import X.InterfaceC385310Eww;
import X.InterfaceC385710Exa;
import X.InterfaceC385890Exs;
import X.InterfaceC387420F0v;
import X.InterfaceC389360F8h;
import X.InterfaceC392490FKi;
import X.InterfaceC392670FLa;
import Y.ACallableS106S0200000_8;
import Y.AComparatorS62S0000000_8;
import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.EnterExitState;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.layout.OffsetPxNode;
import androidx.compose.foundation.layout.PaddingNode;
import androidx.compose.foundation.layout.PaddingValuesModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollToIndexAction$1$2;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode;
import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction$refreshContent$1$1;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SilentMemberInfo;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationCard;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterStatusEnum;
import com.bytedance.kmp.live.commonui.feed.FlexListFooterStatusInfo;
import com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeStatus;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework.CommonSubscribeSubcategoryAdapter;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic$featureInterceptor$2$1$1;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMsgConfirmDialog;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerLaunchHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AddedAIDoubleViewModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAssistantAIDetailDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGreetingDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGrowthDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIDetailViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberDetailFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.GroupSilentSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.group.intimate.IntimateManager;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.model.LiveRoomAdminResponse;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.mate.apply.MateApplyFragment;
import com.ss.android.ugc.aweme.mate.apply.MateApplyNoticeViewHolder;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent$fetchVideoInfo$1$2$1;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.socialrelation.read.query.LocalQueryImpl;
import com.ss.android.ugc.aweme.socialrelation.read.query.LocalizedDataSupportNetworkQueryImpl;
import com.ss.android.ugc.aweme.socialrelation.read.query.NetworkQueryImpl;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.widget.LinkTouchSpanTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS170S0400000_8;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS6S0600000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public class ALambdaS231S0300000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(C0EV9 c0ev9, C0EV9<Float> c0ev92, C0EV9<Float> c0ev93, C0EV9<C0F73> c0ev94) {
        super(1);
        this.$t = c0ev94;
        this.l0 = c0ev9;
        this.l1 = c0ev92;
        this.l2 = c0ev93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(C0EV9 c0ev9, C0EV9<C385640ExT<P, R>> c0ev92, C385460ExB<P, R> c385460ExB, C0EV9<C385680ExX> c0ev93) {
        super(1);
        this.$t = c0ev93;
        this.l2 = c0ev9;
        this.l0 = c0ev92;
        this.l1 = c385460ExB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(C385870Exq c385870Exq, C385870Exq c385870Exq2, C385680ExX c385680ExX, Map<Integer, InterfaceC385890Exs> map) {
        super(1);
        this.$t = map;
        this.l0 = c385870Exq;
        this.l1 = c385870Exq2;
        this.l2 = c385680ExX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(C388920F6p c388920F6p, C0F7D c0f7d, InterfaceC387420F0v interfaceC387420F0v, int i) {
        super(1);
        this.$t = i;
        this.l1 = c388920F6p;
        this.l0 = c0f7d;
        this.l2 = interfaceC387420F0v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(C0F73 c0f73, C0F71 c0f71, AbstractC389020F6z abstractC389020F6z, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0f73;
        this.l0 = c0f71;
        this.l1 = abstractC389020F6z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(C0FCX c0fcx, InterfaceC387420F0v interfaceC387420F0v, PaddingValuesModifier paddingValuesModifier, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0fcx;
        this.l1 = interfaceC387420F0v;
        this.l2 = paddingValuesModifier;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(C390610FDc c390610FDc, C390610FDc c390610FDc2, List<User> list, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = c390610FDc;
        this.l1 = c390610FDc2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(C1832960xgp c1832960xgp, C1832960xgp c1832960xgp2, ArrayList<SilentMemberInfo> arrayList, GroupSilentSelectFragment groupSilentSelectFragment) {
        super(1);
        this.$t = groupSilentSelectFragment;
        this.l0 = c1832960xgp;
        this.l1 = c1832960xgp2;
        this.l2 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(Context context, C394240FRb c394240FRb, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = c394240FRb;
        this.l1 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(Context context, GroupAssistantAIDetailDialog groupAssistantAIDetailDialog, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = groupAssistantAIDetailDialog;
        this.l1 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(Context context, Context context2, GroupMemberDetailFragment groupMemberDetailFragment, List<? extends IMContact> list) {
        super(1);
        this.$t = list;
        this.l1 = context;
        this.l2 = context2;
        this.l0 = groupMemberDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleOwner lifecycleOwner, C0FT4 c0ft4, int i) {
        super(1);
        this.$t = i;
        this.l0 = onBackPressedDispatcher;
        this.l2 = lifecycleOwner;
        this.l1 = c0ft4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(ContentInViewNode contentInViewNode, InterfaceC371550Eak interfaceC371550Eak, Job job, int i) {
        super(1);
        this.$t = i;
        this.l2 = contentInViewNode;
        this.l0 = interfaceC371550Eak;
        this.l1 = job;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(PaddingNode paddingNode, C0FCX c0fcx, InterfaceC387420F0v interfaceC387420F0v, int i) {
        super(1);
        this.$t = i;
        this.l2 = paddingNode;
        this.l0 = c0fcx;
        this.l1 = interfaceC387420F0v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(SaveableStateHolderImpl saveableStateHolderImpl, Object obj, SaveableStateHolderImpl.RegistryHolder registryHolder, int i) {
        super(1);
        this.$t = i;
        this.l2 = saveableStateHolderImpl;
        this.l0 = obj;
        this.l1 = registryHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(SnapshotStateList snapshotStateList, SnapshotStateList<S> snapshotStateList2, S s, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
        super(1);
        this.$t = animatedContentTransitionScopeImpl;
        this.l0 = snapshotStateList;
        this.l2 = snapshotStateList2;
        this.l1 = s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, C385460ExB<P, R> c385460ExB, FlexListViewModel<P, R> flexListViewModel) {
        super(1);
        this.$t = flexListViewModel;
        this.l1 = lifecycleOwner;
        this.l0 = lifecycleOwner2;
        this.l2 = c385460ExB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(BaseHangoutWidgetAction baseHangoutWidgetAction, BaseHangoutWidgetAction<T> baseHangoutWidgetAction2, Context context, int[] iArr) {
        super(1);
        this.$t = iArr;
        this.l2 = baseHangoutWidgetAction;
        this.l0 = baseHangoutWidgetAction2;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(Conversation conversation, C394240FRb c394240FRb, AIDetailViewHolder aIDetailViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = conversation;
        this.l1 = c394240FRb;
        this.l2 = aIDetailViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(Message message, TextView textView, TopMsgConfirmDialog topMsgConfirmDialog, int i) {
        super(1);
        this.$t = i;
        this.l1 = message;
        this.l0 = textView;
        this.l2 = topMsgConfirmDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(Message message, Message message2, Ref.BooleanRef booleanRef, Function1<? super IMMember, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = message;
        this.l1 = message2;
        this.l2 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(CommonSubscribeSubcategoryAdapter commonSubscribeSubcategoryAdapter, C394860FTl c394860FTl, Subcategory subcategory, int i) {
        super(1);
        this.$t = i;
        this.l2 = commonSubscribeSubcategoryAdapter;
        this.l0 = c394860FTl;
        this.l1 = subcategory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(GroupAtMemberListViewModel groupAtMemberListViewModel, GroupAtMemberListViewModel groupAtMemberListViewModel2, Conversation conversation, Continuation<? super List<? extends IMMember>> continuation) {
        super(1);
        this.$t = continuation;
        this.l2 = groupAtMemberListViewModel;
        this.l0 = groupAtMemberListViewModel2;
        this.l1 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(AddedAIDoubleViewModel addedAIDoubleViewModel, AddedAIDoubleViewModel addedAIDoubleViewModel2, Function1<? super List<AIDoubleShowModel>, Unit> function1, Conversation conversation) {
        super(1);
        this.$t = conversation;
        this.l2 = addedAIDoubleViewModel;
        this.l0 = addedAIDoubleViewModel2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(UCTable uCTable, UCTable uCTable2, C379600Enj c379600Enj, List<UCTable> list) {
        super(1);
        this.$t = list;
        this.l2 = uCTable;
        this.l0 = uCTable2;
        this.l1 = c379600Enj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(List list, List<? extends IMMember> list2, GroupMemberListViewModel groupMemberListViewModel, ArrayList<IMMember> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = groupMemberListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(List list, List<String> list2, CoroutineScope coroutineScope, Function2<? super List<C1294670jgc>, ? super List<C1294680jgd>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = coroutineScope;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(Function0 function0, Function0<? extends C0F2J> function02, CoroutineScope coroutineScope, InterfaceC372880Ect interfaceC372880Ect) {
        super(1);
        this.$t = interfaceC372880Ect;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = coroutineScope;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(Ref.BooleanRef booleanRef, C0FLY c0fly, DragAndDropNode dragAndDropNode, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = c0fly;
        this.l2 = dragAndDropNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(Ref.ObjectRef objectRef, Ref.ObjectRef<C194804113f> objectRef2, C383100EtN<AbstractC381960ErX, Object> c383100EtN, AbstractC381960ErX abstractC381960ErX) {
        super(1);
        this.$t = abstractC381960ErX;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = c383100EtN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(Ref.ObjectRef objectRef, DragAndDropNode dragAndDropNode, C0FLY c0fly, int i) {
        super(1);
        this.$t = i;
        this.l1 = objectRef;
        this.l2 = dragAndDropNode;
        this.l0 = c0fly;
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
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r2 != null) goto L11;
     */
    /* renamed from: invoke-LIALnN8$0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m3126invokeLIALnN8$0(androidx.compose.animation.EnterExitState r4) {
        /*
            r3 = this;
            int[] r1 = X.C0F77.LIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L63
            r0 = 2
            if (r1 == r0) goto L3b
            r0 = 3
            if (r1 != r0) goto L6a
            java.lang.Object r0 = r3.l1
            X.0F6z r0 = (X.AbstractC389020F6z) r0
            X.0F70 r0 = r0.LIZ()
            X.0F72 r0 = r0.LIZIZ
            if (r0 == 0) goto L27
            long r0 = r0.LIZIZ
            X.0F73 r2 = new X.0F73
            r2.<init>(r0)
        L24:
            long r0 = r2.LIZ
            return r0
        L27:
            java.lang.Object r0 = r3.l0
            X.0F71 r0 = (X.C0F71) r0
            X.0F70 r0 = r0.LIZ()
            X.0F72 r0 = r0.LIZIZ
            if (r0 == 0) goto L70
            long r0 = r0.LIZIZ
            X.0F73 r2 = new X.0F73
            r2.<init>(r0)
            goto L24
        L3b:
            java.lang.Object r0 = r3.l0
            X.0F71 r0 = (X.C0F71) r0
            X.0F70 r0 = r0.LIZ()
            X.0F72 r0 = r0.LIZIZ
            if (r0 == 0) goto L4f
            long r0 = r0.LIZIZ
            X.0F73 r2 = new X.0F73
            r2.<init>(r0)
            goto L24
        L4f:
            java.lang.Object r0 = r3.l1
            X.0F6z r0 = (X.AbstractC389020F6z) r0
            X.0F70 r0 = r0.LIZ()
            X.0F72 r0 = r0.LIZIZ
            if (r0 == 0) goto L70
            long r0 = r0.LIZIZ
            X.0F73 r2 = new X.0F73
            r2.<init>(r0)
            goto L24
        L63:
            java.lang.Object r2 = r3.l2
            X.0F73 r2 = (X.C0F73) r2
            if (r2 == 0) goto L70
            goto L24
        L6a:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L70:
            int r0 = X.C0F73.LIZJ
            long r0 = X.C0F73.LIZIZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS231S0300000_8.m3126invokeLIALnN8$0(androidx.compose.animation.EnterExitState):long");
    }

    public static /* synthetic */ Object invoke$2(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        return new C0F73(aLambdaS231S0300000_8.m3126invokeLIALnN8$0((EnterExitState) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        final SnapshotStateList snapshotStateList = (SnapshotStateList) aLambdaS231S0300000_8.l0;
        final Object obj2 = aLambdaS231S0300000_8.l2;
        final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) aLambdaS231S0300000_8.l1;
        return new InterfaceC385310Eww() { // from class: X.0F7A
            @Override // X.InterfaceC385310Eww
            public final void dispose() {
                snapshotStateList.remove(obj2);
                animatedContentTransitionScopeImpl.LIZLLL.remove(obj2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$refreshContent$1$1((BaseHangoutWidgetAction) aLambdaS231S0300000_8.l2, (Context) aLambdaS231S0300000_8.l0, obj, (int[]) aLambdaS231S0300000_8.l1, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        C385320Ewx DisposableEffect = (C385320Ewx) obj;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        ((OnBackPressedDispatcher) aLambdaS231S0300000_8.l0).addCallback((LifecycleOwner) aLambdaS231S0300000_8.l2, (C0FT4) aLambdaS231S0300000_8.l1);
        final C0FT4 c0ft4 = (C0FT4) aLambdaS231S0300000_8.l1;
        return new InterfaceC385310Eww() { // from class: X.0FAL
            @Override // X.InterfaceC385310Eww
            public final void dispose() {
                remove();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        ((C388920F6p) aLambdaS231S0300000_8.l1).LIZIZ((C0F45) obj, (C0F7D) aLambdaS231S0300000_8.l0, 0, ((InterfaceC387420F0v) aLambdaS231S0300000_8.l2).getLayoutDirection());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        DragAndDropNode dragAndDropNode = (DragAndDropNode) obj;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS231S0300000_8.l0;
        boolean z = booleanRef.element;
        boolean zLLFF = dragAndDropNode.LLFF((C0FLY) aLambdaS231S0300000_8.l1);
        DragAndDropNode dragAndDropNode2 = (DragAndDropNode) aLambdaS231S0300000_8.l2;
        if (zLLFF) {
            C0FK2.LJFF(dragAndDropNode2).getDragAndDropManager().LIZ(dragAndDropNode);
        }
        booleanRef.element = z | zLLFF;
        return Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0ExZ, androidx.lifecycle.LifecycleObserver] */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        C385320Ewx DisposableEffect = (C385320Ewx) obj;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final C385460ExB c385460ExB = (C385460ExB) aLambdaS231S0300000_8.l0;
        final FlexListViewModel flexListViewModel = (FlexListViewModel) aLambdaS231S0300000_8.l2;
        final ?? r2 = new LifecycleEventObserver() { // from class: X.0ExZ
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ALambdaS231S0300000_8.lambda$semisugar$invoke$lambda$2$0$1(c385460ExB, flexListViewModel, lifecycleOwner, event);
            }
        };
        ((LifecycleOwner) aLambdaS231S0300000_8.l1).getLifecycle().addObserver(r2);
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS231S0300000_8.l1;
        return new InterfaceC385310Eww() { // from class: X.0ExY
            @Override // X.InterfaceC385310Eww
            public final void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(r2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        IMMember iMMember = (IMMember) obj;
        if (iMMember != null && iMMember.getUid() == ((Message) aLambdaS231S0300000_8.l0).getSender()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MMK - call back uid: ");
            sb.append(((Message) aLambdaS231S0300000_8.l0).getSender());
            IMLog.i(StringBuilderCache.release(sb));
            ((Ref.BooleanRef) aLambdaS231S0300000_8.l1).element = true;
            ((Function1) aLambdaS231S0300000_8.l2).invoke(iMMember);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        String conversationId;
        FragmentActivity it = (FragmentActivity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0FRY c0fry = GroupAIAssistantGreetingDialog.Companion;
        FragmentManager supportFragmentManager = it.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Conversation conversation = (Conversation) aLambdaS231S0300000_8.l0;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        long jLJ = C522410KUa.LJ(conversationId);
        String uid = ((C394240FRb) aLambdaS231S0300000_8.l1).LIZ.getUid();
        if (uid == null) {
            uid = "";
        }
        Map<String, String> map = ((AIDetailViewHolder) aLambdaS231S0300000_8.l2).e;
        c0fry.getClass();
        C0FRY.LIZ(supportFragmentManager, jLJ, uid, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove member dialog checked ");
        sb.append(zBooleanValue);
        IMLog.LIZ(StringBuilderCache.release(sb));
        Context context = (Context) aLambdaS231S0300000_8.l1;
        final GroupMemberDetailFragment groupMemberDetailFragment = (GroupMemberDetailFragment) aLambdaS231S0300000_8.l2;
        String str = groupMemberDetailFragment.f10702t;
        final List list = (List) aLambdaS231S0300000_8.l0;
        C398470Fd4.LIZIZ(context, str, new Runnable() { // from class: X.0FEb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                HashMap map;
                String nickName;
                String uidS;
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupMemberDetailFragment.f10702t);
                if (conversationLJII != null) {
                    GroupMemberDetailFragment groupMemberDetailFragment2 = groupMemberDetailFragment;
                    List<IMContact> list2 = list;
                    boolean z = zBooleanValue;
                    groupMemberDetailFragment2.showRequestLoading();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        if (ConversationExtKt.LJIIIIZZ(conversationLJII, ((IMContact) obj2).getUidS())) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list2) {
                        if (!ConversationExtKt.LJIIIIZZ(conversationLJII, ((IMContact) obj3).getUidS())) {
                            arrayList2.add(obj3);
                        }
                    }
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                    Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ALambdaS6S0600000_8 aLambdaS6S0600000_8 = new ALambdaS6S0600000_8(booleanRef, booleanRef3, booleanRef2, booleanRef4, (Ref.BooleanRef) groupMemberDetailFragment2, (GroupMemberDetailFragment) objectRef, (Ref.ObjectRef<IMError>) 0);
                    if (arrayList2.isEmpty()) {
                        booleanRef3.element = true;
                        booleanRef4.element = true;
                        aLambdaS6S0600000_8.invoke();
                        i = 10;
                    } else {
                        final ALambdaS170S0400000_8 aLambdaS170S0400000_8 = new ALambdaS170S0400000_8(booleanRef3, booleanRef4, (Ref.BooleanRef) aLambdaS6S0600000_8, (Function0<Unit>) objectRef, (Ref.ObjectRef<IMError>) 0);
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            IMContact iMContact = (IMContact) it.next();
                            if (iMContact instanceof IMMember) {
                                sb2.append(((IMMember) iMContact).getUid());
                                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                        }
                        String string = sb2.toString();
                        if (string != null && string.length() != 0) {
                            String strSubstring = string.substring(0, string.length() - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            String strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJII);
                            String strLIZ = C0FQE.LIZ();
                            strLIZ.toString();
                            boolean zEquals = TextUtils.equals(strLJJJJZ, strLIZ);
                            String strLIZ2 = C0FQE.LIZ();
                            strLIZ2.toString();
                            new C1854550yFe();
                            objectRef = objectRef;
                            i = 10;
                            C1854550yFe.LJJJ(groupMemberDetailFragment2.f10702t, strSubstring, groupMemberDetailFragment2.B, zEquals, strLIZ2, z);
                        } else {
                            i = 10;
                        }
                        if (z) {
                            map = new HashMap();
                            map.put("block", ProfileManager.VERSION);
                        } else {
                            map = null;
                        }
                        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                        String str2 = groupMemberDetailFragment2.f10702t;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, i));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            IMContact iMContact2 = (IMContact) it2.next();
                            Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
                            arrayList3.add(Long.valueOf(((IMMember) iMContact2).getUid()));
                        }
                        GroupMemberManager.LJJIFFI(str2, arrayList3, map, new IRequestListener<List<? extends Member>>() { // from class: X.0Egc
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                aLambdaS170S0400000_8.invoke(Boolean.FALSE, iMError);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(List<? extends Member> list3) {
                                aLambdaS170S0400000_8.invoke(Boolean.TRUE, null);
                            }
                        });
                    }
                    if (arrayList.isEmpty()) {
                        booleanRef.element = true;
                        booleanRef2.element = true;
                        aLambdaS6S0600000_8.invoke();
                        return;
                    }
                    final ALambdaS170S0400000_8 aLambdaS170S0400000_82 = new ALambdaS170S0400000_8(booleanRef, booleanRef2, (Ref.BooleanRef) aLambdaS6S0600000_8, (Function0<Unit>) objectRef, (Ref.ObjectRef<IMError>) 1);
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        IMContact iMContact3 = (IMContact) it3.next();
                        String str3 = C1848800y6N.LIZ;
                        if (iMContact3 != null) {
                            nickName = iMContact3.getNickName();
                            uidS = iMContact3.getUidS();
                        } else {
                            nickName = null;
                            uidS = null;
                        }
                        String conversationId = conversationLJII.getConversationId();
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJJIFFI("ai_name", nickName);
                        c1849320y7D.LJJIFFI("ai_user_id", uidS);
                        c1849320y7D.LJJIFFI("conversation_id", conversationId);
                        C1866710yZG.LJFF("remove_group_ai", c1849320y7D.builder());
                    }
                    String conversationId2 = conversationLJII.getConversationId();
                    Long lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, i));
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        String uidS2 = ((IMContact) it4.next()).getUidS();
                        Intrinsics.checkNotNullExpressionValue(uidS2, "getUidS(...)");
                        arrayList4.add(Long.valueOf(Long.parseLong(uidS2)));
                    }
                    C398040FcN.LIZIZ(conversationId2, lValueOf, arrayList4, new IRequestListener2<List<? extends ChatBot>>() { // from class: X.0Egd
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final /* bridge */ /* synthetic */ void onSuccess(Object obj4) {
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            aLambdaS170S0400000_82.invoke(Boolean.FALSE, iMError);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener2
                        public final void onSuccessWithInfo(List<? extends ChatBot> list3, IMError iMError) {
                            aLambdaS170S0400000_82.invoke(Boolean.TRUE, null);
                        }
                    });
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        LiveRoomAdminResponse liveRoomAdminResponse = (LiveRoomAdminResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchSortLiveFansMemberList ");
        sb.append(liveRoomAdminResponse);
        IMLog.i("GroupMemberListVM", StringBuilderCache.release(sb));
        Task taskCallInBackground = ImTask.callInBackground("GroupMemberListViewModel_fetchSortLiveFansMemberList", new ACallableS106S0200000_8(liveRoomAdminResponse, (List) aLambdaS231S0300000_8.l0, 4));
        final List list = (List) aLambdaS231S0300000_8.l0;
        final GroupMemberListViewModel groupMemberListViewModel = (GroupMemberListViewModel) aLambdaS231S0300000_8.l2;
        final ArrayList arrayList = (ArrayList) aLambdaS231S0300000_8.l1;
        taskCallInBackground.continueWith(new bolts.Continuation() { // from class: X.0Ehb
            @Override // bolts.Continuation
            public final Object then(Task task) {
                List listSortedWith;
                IMUser imUser;
                if (task.isCompleted()) {
                    List list2 = (List) task.getResult();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchSortLiveFansMemberList ");
                    sb2.append(list2);
                    IMLog.i("GroupMemberListVM", StringBuilderCache.release(sb2));
                    List<IMMember> list3 = list;
                    Intrinsics.checkNotNull(list2);
                    List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) list3, (Iterable) list2);
                    if (listMinus != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listMinus, new AComparatorS62S0000000_8(26))) != null) {
                        GroupMemberListViewModel groupMemberListViewModel2 = groupMemberListViewModel;
                        ArrayList<IMMember> arrayList2 = arrayList;
                        if (list2.size() > 0 && (!listSortedWith.isEmpty()) && (imUser = ((IMMember) listSortedWith.get(0)).getImUser()) != null) {
                            imUser.setType(19);
                        }
                        groupMemberListViewModel2.getClass();
                        Intrinsics.checkNotNullParameter(arrayList2, "<set-?>");
                        groupMemberListViewModel2.w = arrayList2;
                        groupMemberListViewModel2.g.postValue(CollectionsKt___CollectionsKt.plus((Collection) list2, (Iterable) listSortedWith));
                        MutableLiveData<Pair<List<String>, List<Integer>>> mutableLiveData = groupMemberListViewModel2.j;
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSortedWith);
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        if (!list2.isEmpty()) {
                            arrayList3.add("live_admin");
                            arrayList4.add(Integer.valueOf(list2.size()));
                        }
                        Pair pairLIZJ = C398590FdG.LIZJ(mutableList);
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList3, (Iterable) pairLIZJ.getFirst());
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList4, (Iterable) pairLIZJ.getSecond());
                        mutableLiveData.postValue(new Pair<>(arrayList3, arrayList4));
                    }
                }
                if (task.isFaulted()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fetchSortLiveFansMemberList task error: ");
                    sb3.append(task.getError());
                    IMLog.e("GroupMemberListVM", StringBuilderCache.release(sb3));
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        List<IMContact> listSortedWith;
        List list = (List) aLambdaS231S0300000_8.l0;
        if (list != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS62S0000000_8(19))) != null) {
            GroupMemberListViewModel groupMemberListViewModel = (GroupMemberListViewModel) aLambdaS231S0300000_8.l2;
            ArrayList arrayList = (ArrayList) aLambdaS231S0300000_8.l1;
            groupMemberListViewModel.getClass();
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            groupMemberListViewModel.w = arrayList;
            groupMemberListViewModel.g.postValue(listSortedWith);
            groupMemberListViewModel.j.postValue(C398590FdG.LIZJ(listSortedWith));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) aLambdaS231S0300000_8.l1;
        EcMob.LJIIZILJ(C527740Kg5.LIZ(it), it.getMessage(), list);
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS231S0300000_8.l0, Dispatchers.getMain(), null, new EcVideoInfoFetchComponent$fetchVideoInfo$1$2$1((Function2) aLambdaS231S0300000_8.l2, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        C0FCX c0fcx = (C0FCX) aLambdaS231S0300000_8.l0;
        InterfaceC387420F0v interfaceC387420F0v = (InterfaceC387420F0v) aLambdaS231S0300000_8.l1;
        int iLJJIJIIJIL = interfaceC387420F0v.LJJIJIIJIL(((PaddingValuesModifier) aLambdaS231S0300000_8.l2).n.LIZ(interfaceC387420F0v.getLayoutDirection()));
        int iLJJIJIIJIL2 = ((InterfaceC387420F0v) aLambdaS231S0300000_8.l1).LJJIJIIJIL(((PaddingValuesModifier) aLambdaS231S0300000_8.l2).n.LIZLLL());
        ((C0F45) obj).getClass();
        C0F45.LIZJ(c0fcx, iLJJIJIIJIL, iLJJIJIIJIL2, 0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        float fFloatValue;
        float fFloatValue2;
        long j;
        InterfaceC389360F8h interfaceC389360F8h = (InterfaceC389360F8h) obj;
        C0EV9 c0ev9 = (C0EV9) aLambdaS231S0300000_8.l0;
        float fFloatValue3 = 1.0f;
        if (c0ev9 != null) {
            fFloatValue = ((Number) c0ev9.getValue()).floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        interfaceC389360F8h.setAlpha(fFloatValue);
        C0EV9 c0ev92 = (C0EV9) aLambdaS231S0300000_8.l1;
        if (c0ev92 != null) {
            fFloatValue2 = ((Number) c0ev92.getValue()).floatValue();
        } else {
            fFloatValue2 = 1.0f;
        }
        interfaceC389360F8h.setScaleX(fFloatValue2);
        C0EV9 c0ev93 = (C0EV9) aLambdaS231S0300000_8.l1;
        if (c0ev93 != null) {
            fFloatValue3 = ((Number) c0ev93.getValue()).floatValue();
        }
        interfaceC389360F8h.setScaleY(fFloatValue3);
        C0EV9 c0ev94 = (C0EV9) aLambdaS231S0300000_8.l2;
        if (c0ev94 != null) {
            j = ((C0F73) c0ev94.getValue()).LIZ;
        } else {
            int i = C0F73.LIZJ;
            j = C0F73.LIZIZ;
        }
        interfaceC389360F8h.LJIL(j);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, X.0FKi] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        ?? r5 = (InterfaceC392490FKi) obj;
        if (r5 instanceof InterfaceC392670FLa) {
            InterfaceC392670FLa interfaceC392670FLa = (InterfaceC392670FLa) r5;
            if (C0FK2.LJFF((DragAndDropNode) aLambdaS231S0300000_8.l2).getDragAndDropManager().LIZIZ(interfaceC392670FLa)) {
                C0FLY c0fly = (C0FLY) aLambdaS231S0300000_8.l0;
                if (C0FHJ.LIZ(interfaceC392670FLa, C0EX3.LIZ(c0fly.LIZ.getX(), c0fly.LIZ.getY()))) {
                    ((Ref.ObjectRef) aLambdaS231S0300000_8.l1).element = r5;
                    return TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal;
                }
            }
        }
        return TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        InterfaceC384950EwM LazyColumn = (InterfaceC384950EwM) obj;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<R> list = ((C385640ExT) ((C0EV9) aLambdaS231S0300000_8.l2).getValue()).LIZ;
        DuxListFooterStatusEnum duxListFooterStatusEnum = ((C385640ExT) ((C0EV9) aLambdaS231S0300000_8.l2).getValue()).LIZJ;
        C385460ExB c385460ExB = (C385460ExB) aLambdaS231S0300000_8.l0;
        final List<InterfaceC385710Exa<R>> list2 = c385460ExB.LIZIZ;
        FlexListFooterStatusInfo flexListFooterStatusInfo = c385460ExB.LIZLLL.LIZJ;
        final C385680ExX c385680ExX = (C385680ExX) ((C0EV9) aLambdaS231S0300000_8.l1).getValue();
        if (!list.isEmpty()) {
            final ALambdaS945S0100000_8 aLambdaS945S0100000_8 = new ALambdaS945S0100000_8(list2, (List<? extends InterfaceC385710Exa<Object>>) 31);
            LazyColumn.LIZIZ(list.size(), new Function1<Integer, Object>() { // from class: com.bytedance.kmp.live.commonui.feed.FlexListFeedKt$buildListItem$$inlined$itemsIndexed$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    int iIntValue = num.intValue();
                    return aLambdaS945S0100000_8.invoke(Integer.valueOf(iIntValue), list.get(iIntValue));
                }
            }, new ALambdaS481S0200000_8(list, list2, 44), new ComposableLambdaImpl(-1091073711, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.commonui.feed.FlexListFeedKt$buildListItem$$inlined$itemsIndexed$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385220Ewn interfaceC385220Ewn, Integer num, C0F5S c0f5s, Integer num2) {
                    int i;
                    int i2;
                    int i3;
                    InterfaceC385220Ewn interfaceC385220Ewn2 = interfaceC385220Ewn;
                    int iIntValue = num.intValue();
                    C0F5S c0f5s2 = c0f5s;
                    int iIntValue2 = num2.intValue();
                    if ((iIntValue2 & 14) == 0) {
                        if (c0f5s2.LJIIJJI(interfaceC385220Ewn2)) {
                            i3 = 4;
                        } else {
                            i3 = 2;
                        }
                        i = i3 | iIntValue2;
                    } else {
                        i = iIntValue2;
                    }
                    if ((iIntValue2 & 112) == 0) {
                        if (c0f5s2.LJJIIJ(iIntValue)) {
                            i2 = 32;
                        } else {
                            i2 = 16;
                        }
                        i |= i2;
                    }
                    if ((i & 731) == 146 && c0f5s2.LJIIZILJ()) {
                        c0f5s2.LJIJ();
                    } else {
                        Object obj2 = list.get(iIntValue);
                        int i4 = (i & 112) | (i & 14);
                        c0f5s2.LJIILJJIL(912913349);
                        FlexListFeedTypeConfigKt.LIZ(list2, obj2, iIntValue, c385680ExX, c0f5s2, ((i4 >> 3) & 112) | ((i4 << 3) & 896));
                        c0f5s2.LJJIJIIJI();
                    }
                    return Unit.INSTANCE;
                }
            }, true));
            LazyColumn.LIZ(null, null, new ComposableLambdaImpl(-1558616824, new ALambdaS630S0200000_8(duxListFooterStatusEnum, flexListFooterStatusInfo, 2), true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        InterfaceC384950EwM LazyRow = (InterfaceC384950EwM) obj;
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final C385870Exq c385870Exq = (C385870Exq) aLambdaS231S0300000_8.l0;
        int i = c385870Exq.LIZIZ.LIZIZ;
        if (i <= 1) {
            final C385680ExX c385680ExX = (C385680ExX) aLambdaS231S0300000_8.l1;
            LazyRow.LIZIZ(i, null, AFLambdaS360S0000000_8.get$arr$(41), new ComposableLambdaImpl(1698924086, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.GalleryBannerViewKt$GalleryBannerView$3$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385220Ewn interfaceC385220Ewn, Integer num, C0F5S c0f5s, Integer num2) {
                    int i2;
                    InterfaceC385220Ewn items = interfaceC385220Ewn;
                    int iIntValue = num.intValue();
                    C0F5S c0f5s2 = c0f5s;
                    int iIntValue2 = num2.intValue();
                    Intrinsics.checkNotNullParameter(items, "$this$items");
                    if ((iIntValue2 & 48) == 0) {
                        if (c0f5s2.LJJIIJ(iIntValue)) {
                            i2 = 32;
                        } else {
                            i2 = 16;
                        }
                        iIntValue2 |= i2;
                    }
                    if ((iIntValue2 & 145) == 144 && c0f5s2.LJIIZILJ()) {
                        c0f5s2.LJIJ();
                    } else {
                        BannerItemKt.LIZIZ(C385880Exr.LIZ(c385870Exq, iIntValue, 1.11f), c385680ExX, c0f5s2, OperationCard.LIZLLL);
                    }
                    return Unit.INSTANCE;
                }
            }, true));
        } else {
            final Map map = (Map) aLambdaS231S0300000_8.l2;
            final C385680ExX c385680ExX2 = (C385680ExX) aLambdaS231S0300000_8.l1;
            LazyRow.LIZIZ(UserPublishActiveness.INVALID_VALUE, null, AFLambdaS360S0000000_8.get$arr$(41), new ComposableLambdaImpl(1215350797, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.GalleryBannerViewKt$GalleryBannerView$3$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385220Ewn interfaceC385220Ewn, Integer num, C0F5S c0f5s, Integer num2) {
                    float fLIZIZ;
                    int i2;
                    InterfaceC385220Ewn items = interfaceC385220Ewn;
                    int iIntValue = num.intValue();
                    C0F5S c0f5s2 = c0f5s;
                    int iIntValue2 = num2.intValue();
                    Intrinsics.checkNotNullParameter(items, "$this$items");
                    if ((iIntValue2 & 48) == 0) {
                        if (c0f5s2.LJJIIJ(iIntValue)) {
                            i2 = 32;
                        } else {
                            i2 = 16;
                        }
                        iIntValue2 |= i2;
                    }
                    if ((iIntValue2 & 145) == 144 && c0f5s2.LJIIZILJ()) {
                        c0f5s2.LJIJ();
                    } else {
                        int i3 = iIntValue % c385870Exq.LIZIZ.LIZIZ;
                        InterfaceC385890Exs interfaceC385890Exs = map.get(Integer.valueOf(i3));
                        if (interfaceC385890Exs != null) {
                            fLIZIZ = interfaceC385890Exs.LIZIZ();
                        } else {
                            fLIZIZ = 1.0f;
                        }
                        BannerItemKt.LIZIZ(C385880Exr.LIZ(c385870Exq, i3, fLIZIZ), c385680ExX2, c0f5s2, OperationCard.LIZLLL);
                    }
                    return Unit.INSTANCE;
                }
            }, true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        String strLJIILL;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            strLJIILL = C1729700v0H.LJIILL(iMUser, true, "session.name.stick_on_top", ((Message) aLambdaS231S0300000_8.l1).getConversationId());
        } else {
            strLJIILL = null;
        }
        String strLIZ = C1729590v06.LIZ((Message) aLambdaS231S0300000_8.l1);
        if (strLJIILL != null && strLJIILL.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIILL);
            sb.append(": ");
            sb.append(strLIZ);
            strLIZ = StringBuilderCache.release(sb);
        }
        TextView textView = (TextView) aLambdaS231S0300000_8.l0;
        if (textView != null) {
            textView.setText(((TopMsgConfirmDialog) aLambdaS231S0300000_8.l2).getContext().getString(R.string.__res_0x7f114bf4, strLIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        C390850FEa it = (C390850FEa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TransferOwnerLaunchHelper transferOwnerLaunchHelper = (TransferOwnerLaunchHelper) aLambdaS231S0300000_8.l2;
        Context context = (Context) aLambdaS231S0300000_8.l1;
        IMContact iMContact = (IMContact) aLambdaS231S0300000_8.l0;
        transferOwnerLaunchHelper.getClass();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(it.LIZIZ);
        duxAlertDialogBuilder.LJI(it.LIZJ);
        String strLJFF = it.LIZLLL;
        if (strLJFF == null) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f110cca);
        }
        Intrinsics.checkNotNull(strLJFF);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, strLJFF, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        String strLJFF2 = it.LJ;
        if (strLJFF2 == null) {
            strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f113d7b);
        }
        Intrinsics.checkNotNull(strLJFF2);
        duxAlertDialogBuilder.positiveButton(strLJFF2, new ALambdaS584S0200000_8(transferOwnerLaunchHelper, iMContact, 23));
        duxAlertDialogBuilder.show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        C390850FEa it = (C390850FEa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TransferOwnerPickerLauncher transferOwnerPickerLauncher = (TransferOwnerPickerLauncher) aLambdaS231S0300000_8.l2;
        Context context = (Context) aLambdaS231S0300000_8.l1;
        IMContact iMContact = (IMContact) aLambdaS231S0300000_8.l0;
        transferOwnerPickerLauncher.getClass();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(it.LIZIZ);
        duxAlertDialogBuilder.LJI(it.LIZJ);
        String strLJFF = it.LIZLLL;
        if (strLJFF == null) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f110cca);
        }
        Intrinsics.checkNotNull(strLJFF);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, strLJFF, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        String strLJFF2 = it.LJ;
        if (strLJFF2 == null) {
            strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f113d7b);
        }
        Intrinsics.checkNotNull(strLJFF2);
        duxAlertDialogBuilder.positiveButton(strLJFF2, new ALambdaS584S0200000_8(transferOwnerPickerLauncher, iMContact, 24));
        duxAlertDialogBuilder.show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        String conversationId;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentActivity fragmentActivity = (FragmentActivity) C0FXG.LIZIZ((Context) aLambdaS231S0300000_8.l0, FragmentActivity.class);
        if (fragmentActivity != null) {
            GroupAssistantAIDetailDialog groupAssistantAIDetailDialog = (GroupAssistantAIDetailDialog) aLambdaS231S0300000_8.l2;
            Conversation conversation = (Conversation) aLambdaS231S0300000_8.l1;
            C394230FRa c394230FRa = GroupAIAssistantGrowthDialog.Companion;
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            IMUser iMUser = groupAssistantAIDetailDialog.aiAssistant;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            long jLJ = C522410KUa.LJ(conversationId);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", "chat");
            linkedHashMap.put("enter_method", "click_group_ai_popup_btn");
            c394230FRa.getClass();
            C394230FRa.LIZ(supportFragmentManager, iMUser, jLJ, linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        FragmentActivity fragmentActivity;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = (Context) aLambdaS231S0300000_8.l0;
        String conversationId = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C394240FRb c394240FRb = (C394240FRb) aLambdaS231S0300000_8.l2;
            Conversation conversation = (Conversation) aLambdaS231S0300000_8.l1;
            C394230FRa c394230FRa = GroupAIAssistantGrowthDialog.Companion;
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            IMUser iMUser = c394240FRb.LIZ;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            }
            long jLJ = C522410KUa.LJ(conversationId);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", "group_ai_manage");
            linkedHashMap.put("enter_method", "click_group_ai_manage_btn");
            c394230FRa.getClass();
            C394230FRa.LIZ(supportFragmentManager, iMUser, jLJ, linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0FeO] */
    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        final C397450FbQ c397450FbQ;
        String strLIZJ;
        int iIntValue = ((Number) obj).intValue();
        List<C397450FbQ> listLJIIIIZZ = ((C1832960xgp) aLambdaS231S0300000_8.l0).LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            c397450FbQ = listLJIIIIZZ.get(iIntValue);
        } else {
            c397450FbQ = null;
        }
        ArrayList arrayList = (ArrayList) aLambdaS231S0300000_8.l1;
        if (arrayList != null) {
            GroupSilentSelectFragment groupSilentSelectFragment = (GroupSilentSelectFragment) aLambdaS231S0300000_8.l2;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SilentMemberInfo silentMemberInfo = (SilentMemberInfo) it.next();
                if (c397450FbQ != null) {
                    strLIZJ = c397450FbQ.LIZJ();
                } else {
                    strLIZJ = null;
                }
                groupSilentSelectFragment.getClass();
                silentMemberInfo.setSilentTime(GroupSilentSelectFragment.hW(strLIZJ));
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final GroupSilentSelectFragment groupSilentSelectFragment2 = (GroupSilentSelectFragment) aLambdaS231S0300000_8.l2;
        ConversationModelImpl conversationModelImpl = groupSilentSelectFragment2.u;
        if (conversationModelImpl != null) {
            final ArrayList arrayList2 = (ArrayList) aLambdaS231S0300000_8.l1;
            final String str = groupSilentSelectFragment2.f10704t;
            conversationModelImpl.LJIJJ().LJLLL(arrayList2, new AbstractC1834280xix<List<? extends Long>>(str) { // from class: X.0FeO
                @Override // X.AbstractC1834280xix
                public final C1834290xiy LIZ() {
                    String strLIZJ2;
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("to_status", "on");
                    GroupSilentSelectFragment groupSilentSelectFragment3 = groupSilentSelectFragment2;
                    C397450FbQ c397450FbQ2 = c397450FbQ;
                    if (c397450FbQ2 != null) {
                        strLIZJ2 = c397450FbQ2.LIZJ();
                    } else {
                        strLIZJ2 = null;
                    }
                    groupSilentSelectFragment3.getClass();
                    pairArr[1] = TuplesKt.to("silent_time", String.valueOf(GroupSilentSelectFragment.hW(strLIZJ2)));
                    pairArr[2] = TuplesKt.to("silent_members", C01NS.LIZ(arrayList2));
                    return new C1834290xiy("v1/conversation/block_member", jCurrentTimeMillis, "block_the_members", "SetSilentTimeFragment", MapsKt__MapsKt.mapOf(pairArr));
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    FragmentManager supportFragmentManager;
                    super.onFailure(iMError);
                    Context activity = groupSilentSelectFragment2.getActivity();
                    if (activity == null) {
                        activity = C1740710vI2.LIZJ();
                    }
                    C1745020vOz.LJII(activity, R.string.__res_0x7f1145f0, 0, 12);
                    IMLog.LIZJ(String.valueOf(iMError));
                    FragmentActivity activity2 = groupSilentSelectFragment2.getActivity();
                    if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null) {
                        supportFragmentManager.popBackStack();
                    }
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj2) {
                    FragmentManager supportFragmentManager;
                    super.onSuccess(obj2);
                    ConversationModelImpl conversationModelImpl2 = groupSilentSelectFragment2.u;
                    Intrinsics.checkNotNull(conversationModelImpl2);
                    C1854550yFe.LJJZZI("mute_time_confirm_click", ConversationExtKt.LLIIJI(conversationModelImpl2.LIZIZ()));
                    Context activity = groupSilentSelectFragment2.getActivity();
                    if (activity == null) {
                        activity = C1740710vI2.LIZJ();
                    }
                    C1745020vOz.LJII(activity, R.string.__res_0x7f114ad7, 0, 12);
                    FragmentActivity activity2 = groupSilentSelectFragment2.getActivity();
                    if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null) {
                        supportFragmentManager.popBackStack();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        float f;
        float fFloatValue = ((Number) obj).floatValue();
        if (((ContentInViewNode) aLambdaS231S0300000_8.l2).p) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        float fLIZ = f * ((InterfaceC371550Eak) aLambdaS231S0300000_8.l0).LIZ(f * fFloatValue);
        if (Math.abs(fLIZ) < Math.abs(fFloatValue)) {
            Job job = (Job) aLambdaS231S0300000_8.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scroll animation cancelled because scroll was not consumed (");
            sb.append(fLIZ);
            sb.append(" < ");
            sb.append(fFloatValue);
            sb.append(')');
            JobKt__JobKt.cancel$default(job, StringBuilderCache.release(sb), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        CharSequence content = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(content, "content");
        final MateApplyNoticeViewHolder mateApplyNoticeViewHolder = (MateApplyNoticeViewHolder) aLambdaS231S0300000_8.l2;
        LinkTouchSpanTextView linkTouchSpanTextView = (LinkTouchSpanTextView) aLambdaS231S0300000_8.l1;
        final C378970Emi c378970Emi = (C378970Emi) aLambdaS231S0300000_8.l0;
        String string = content.toString();
        mateApplyNoticeViewHolder.getClass();
        if (string.length() != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            int length = spannableStringBuilder.length();
            int i = length - 3;
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0FP3
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    MateApplyFragment mateApplyFragment;
                    ViewTreeObserver viewTreeObserver;
                    DuxButton positiveButton;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    int iRoundToInt;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    boolean z;
                    boolean z2;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    LifecycleOwner parent = mateApplyNoticeViewHolder.getParent();
                    String uid = null;
                    if (parent instanceof MateApplyFragment) {
                        mateApplyFragment = (MateApplyFragment) parent;
                    } else {
                        mateApplyFragment = null;
                    }
                    if (mateApplyFragment != null) {
                        C378970Emi mateApplyInfo = c378970Emi;
                        Intrinsics.checkNotNullParameter(mateApplyInfo, "mateApplyInfo");
                        C393700FOz c393700FOz = (C393700FOz) mateApplyFragment.c.getValue();
                        c393700FOz.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryShow, mateApplyInfo: ");
                        sb.append(mateApplyInfo);
                        RelationLog.i("Social_Friends_MateApplyReplyDialog", StringBuilderCache.release(sb));
                        c393700FOz.LIZJ = mateApplyInfo;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initDatas, mateApplyInfo: ");
                        sb2.append(mateApplyInfo);
                        RelationLog.i("Social_Friends_MateApplyReplyDialog", StringBuilderCache.release(sb2));
                        final C0FP5 c0fp5 = c393700FOz.LIZIZ;
                        if (c0fp5 != null) {
                            List<C376280EiN> listLJI = mateApplyInfo.LJI();
                            if (listLJI == null) {
                                listLJI = CollectionsKt__CollectionsKt.emptyList();
                            }
                            User userLJIIIIZZ = mateApplyInfo.LJIIIIZZ();
                            if (userLJIIIIZZ != null) {
                                StringBuilder sb3 = new StringBuilder();
                                for (C376280EiN c376280EiN : listLJI) {
                                    if (sb3.length() > 0) {
                                        sb3.append("\n");
                                    }
                                    if (!Intrinsics.areEqual(String.valueOf(c376280EiN.LIZIZ()), AccountProxyService.userService().getCurUserId())) {
                                        sb3.append(UserNameUtils.LIZIZ(userLJIIIIZZ, ""));
                                        sb3.append("：");
                                    } else {
                                        sb3.append("我：");
                                    }
                                    sb3.append(c376280EiN.LIZ());
                                }
                                DuxTextView duxTextView = c0fp5.LJFF;
                                if (duxTextView != null) {
                                    duxTextView.setText(sb3);
                                }
                                EditText editText = c0fp5.LIZJ;
                                if (editText != null) {
                                    editText.setHint(c0fp5.LIZ.getString(R.string.__res_0x7f11569f, UserNameUtils.LIZIZ(userLJIIIIZZ, "")));
                                }
                                EditText editText2 = c0fp5.LIZJ;
                                if (editText2 != null) {
                                    if (listLJI.size() < 20) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    editText2.setEnabled(z2);
                                }
                                DuxTextView duxTextView2 = c0fp5.LJI;
                                if (duxTextView2 != null) {
                                    if (listLJI.size() >= 20) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    ViewExtentionKt.LIZIZ(duxTextView2, z);
                                }
                                MaxHeightScrollView maxHeightScrollView = c0fp5.LJ;
                                if (maxHeightScrollView != null) {
                                    TimonTransmit.android_view_View_post(maxHeightScrollView, new Runnable() { // from class: X.0FP4
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int height;
                                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                            C0FP5 c0fp52 = c0fp5;
                                            c0fp52.getClass();
                                            RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", "initEdgeAlpha");
                                            View view = c0fp52.LJII;
                                            if (view != null) {
                                                view.setAlpha(0.0f);
                                            }
                                            MaxHeightScrollView maxHeightScrollView2 = c0fp52.LJ;
                                            int height2 = 0;
                                            if (maxHeightScrollView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(maxHeightScrollView2, 0)) != null) {
                                                height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                                            } else {
                                                height = 0;
                                            }
                                            MaxHeightScrollView maxHeightScrollView3 = c0fp52.LJ;
                                            if (maxHeightScrollView3 != null) {
                                                height2 = maxHeightScrollView3.getHeight();
                                            }
                                            int i2 = height - height2;
                                            View view2 = c0fp52.LJIIIIZZ;
                                            if (view2 != null) {
                                                view2.setAlpha(C0FP5.LIZ(i2));
                                            }
                                        }
                                    });
                                }
                                boolean zIsEmpty = listLJI.isEmpty();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("switchEmptyHeight, isEmpty: ");
                                sb4.append(zIsEmpty);
                                RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", StringBuilderCache.release(sb4));
                                View view = c0fp5.LIZIZ;
                                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i1w)) != null) {
                                    ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, !zIsEmpty);
                                }
                                View view2 = c0fp5.LIZIZ;
                                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.plx)) != null) {
                                    if (zIsEmpty) {
                                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    } else {
                                        iRoundToInt = 0;
                                    }
                                    ViewExKt.LJFF(iRoundToInt, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                }
                                DuxAlertDialog duxAlertDialog = c393700FOz.LIZ;
                                if (duxAlertDialog != null && (positiveButton = duxAlertDialog.getPositiveButton()) != null) {
                                    positiveButton.setEnabled(false);
                                }
                            }
                        }
                        DuxAlertDialog duxAlertDialog2 = c393700FOz.LIZ;
                        if (duxAlertDialog2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialog2);
                        }
                        C0FP5 c0fp52 = c393700FOz.LIZIZ;
                        if (c0fp52 != null) {
                            RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", "initListeners");
                            MaxHeightScrollView maxHeightScrollView2 = c0fp52.LJ;
                            if (maxHeightScrollView2 != null && (viewTreeObserver = maxHeightScrollView2.getViewTreeObserver()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, c0fp52.LJIIJ);
                            }
                        }
                    }
                    C378970Emi mateApplyInfo2 = c378970Emi;
                    Intrinsics.checkNotNullParameter(mateApplyInfo2, "mateApplyInfo");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    User userLJIIIIZZ2 = mateApplyInfo2.LJIIIIZZ();
                    if (userLJIIIIZZ2 != null) {
                        uid = userLJIIIIZZ2.getUid();
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                    eventMapBuilderNewBuilder.appendParam("relation_tag", C382300Es5.LIZ(mateApplyInfo2.LJIIIIZZ()));
                    eventMapBuilderNewBuilder.appendParam("to_status", C382300Es5.LIZIZ(mateApplyInfo2.LJII()));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_request_reply", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "clickMateApplyReply", "(Lcom/ss/android/ugc/aweme/mate/apply/MateApplyInfo;)V", "0");
                }
            }, i, length, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mateApplyNoticeViewHolder.getContext(), R.color.__res_0x7f060280)), i, length, 33);
            if (linkTouchSpanTextView != null) {
                linkTouchSpanTextView.setMovementMethod(C1210860hVR.LIZIZ);
                linkTouchSpanTextView.setText(spannableStringBuilder);
            }
            int iLJ = (int) DuxUnitExtensionKt.LJ(6);
            if (linkTouchSpanTextView != null) {
                ViewExtensionsKt.LIZLLL(linkTouchSpanTextView, iLJ, iLJ, iLJ, iLJ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, X.113f] */
    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS231S0300000_8.l0;
        ?? c194804113f = new C194804113f(((C383100EtN) aLambdaS231S0300000_8.l2).LIZJ.getDataTag(), "read_both", ((AbstractC381960ErX) aLambdaS231S0300000_8.l1).LIZ);
        c194804113f.LIZLLL = SystemClock.elapsedRealtime();
        objectRef.element = c194804113f;
        String dataTag = ((C383100EtN) aLambdaS231S0300000_8.l2).LIZJ.getDataTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBoth start, params:");
        sb.append((AbstractC381960ErX) aLambdaS231S0300000_8.l1);
        C382740Esn.LIZIZ(dataTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        Observable observableJust;
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String dataTag = ((LocalizedDataSupportNetworkQueryImpl) aLambdaS231S0300000_8.l2).LJFF.getDataTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getByLocalPreferred, params:");
        sb.append((AbstractC381960ErX) aLambdaS231S0300000_8.l1);
        sb.append(", ensureTableLoaded result:");
        sb.append(it.booleanValue());
        C382740Esn.LIZIZ(dataTag, StringBuilderCache.release(sb));
        if (it.booleanValue()) {
            observableJust = ((LocalQueryImpl) ((LocalizedDataSupportNetworkQueryImpl) aLambdaS231S0300000_8.l2).LJI.getValue()).LIZ((AbstractC381960ErX) aLambdaS231S0300000_8.l1);
        } else {
            observableJust = Observable.just(C382570EsW.LIZIZ(new RuntimeException("table sync failed"), C382900Et3.LIZIZ));
        }
        return observableJust.doOnNext(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8((Ref.ObjectRef) aLambdaS231S0300000_8.l0, (Ref.ObjectRef<PointerHoverIconModifierNode>) 373), 33));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        C0F45 c0f45 = (C0F45) obj;
        long j = ((OffsetPxNode) aLambdaS231S0300000_8.l2).n.invoke((InterfaceC387420F0v) aLambdaS231S0300000_8.l1).LIZ;
        if (((OffsetPxNode) aLambdaS231S0300000_8.l2).o) {
            C0F45.LJII(c0f45, (C0FCX) aLambdaS231S0300000_8.l0, (int) (j >> 32), C387380F0r.LIZJ(j));
        } else {
            int iLIZJ = C387380F0r.LIZJ(j);
            Function1<InterfaceC389360F8h, Unit> function1 = PlaceableKt.LIZ;
            c0f45.getClass();
            C0F45.LJIIIZ((C0FCX) aLambdaS231S0300000_8.l0, (int) (j >> 32), iLIZJ, 0.0f, function1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        C0F45 c0f45 = (C0F45) obj;
        PaddingNode paddingNode = (PaddingNode) aLambdaS231S0300000_8.l2;
        if (paddingNode.r) {
            C0F45.LJI(c0f45, (C0FCX) aLambdaS231S0300000_8.l0, ((InterfaceC387420F0v) aLambdaS231S0300000_8.l1).LJJIJIIJIL(paddingNode.n), ((InterfaceC387420F0v) aLambdaS231S0300000_8.l1).LJJIJIIJIL(((PaddingNode) aLambdaS231S0300000_8.l2).o));
        } else {
            C0FCX c0fcx = (C0FCX) aLambdaS231S0300000_8.l0;
            int iLJJIJIIJIL = ((InterfaceC387420F0v) aLambdaS231S0300000_8.l1).LJJIJIIJIL(paddingNode.n);
            int iLJJIJIIJIL2 = ((InterfaceC387420F0v) aLambdaS231S0300000_8.l1).LJJIJIIJIL(((PaddingNode) aLambdaS231S0300000_8.l2).o);
            c0f45.getClass();
            C0F45.LIZJ(c0fcx, iLJJIJIIJIL, iLJJIJIIJIL2, 0.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C0F2J c0f2j = (C0F2J) ((Function0) aLambdaS231S0300000_8.l1).invoke();
        if (iIntValue < 0 || iIntValue >= c0f2j.getItemCount()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't scroll to index ");
            sb.append(iIntValue);
            sb.append(", it is out of bounds [0, ");
            sb.append(c0f2j.getItemCount());
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS231S0300000_8.l0, null, null, new LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollToIndexAction$1$2((InterfaceC372880Ect) aLambdaS231S0300000_8.l2, iIntValue, null), 3, null);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        boolean z = !((SaveableStateHolderImpl) aLambdaS231S0300000_8.l2).LIZIZ.containsKey(aLambdaS231S0300000_8.l0);
        Object obj2 = aLambdaS231S0300000_8.l0;
        if (z) {
            ((SaveableStateHolderImpl) aLambdaS231S0300000_8.l2).LIZ.remove(obj2);
            ((SaveableStateHolderImpl) aLambdaS231S0300000_8.l2).LIZIZ.put(aLambdaS231S0300000_8.l0, (SaveableStateHolderImpl.RegistryHolder) aLambdaS231S0300000_8.l1);
            final SaveableStateHolderImpl.RegistryHolder registryHolder = (SaveableStateHolderImpl.RegistryHolder) aLambdaS231S0300000_8.l1;
            final SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) aLambdaS231S0300000_8.l2;
            final Object obj3 = aLambdaS231S0300000_8.l0;
            return new InterfaceC385310Eww() { // from class: X.0FAM
                @Override // X.InterfaceC385310Eww
                public final void dispose() {
                    registryHolder.LIZ(saveableStateHolderImpl.LIZ);
                    saveableStateHolderImpl.LIZIZ.remove(obj3);
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key ");
        sb.append(obj2);
        sb.append(" was used multiple times ");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        SubscribeStatus subscribeStatus;
        SubscribeChannel subscribeChannel;
        int iIntValue = ((Number) obj).intValue();
        CommonSubscribeSubcategoryAdapter commonSubscribeSubcategoryAdapter = (CommonSubscribeSubcategoryAdapter) aLambdaS231S0300000_8.l2;
        C394860FTl c394860FTl = (C394860FTl) aLambdaS231S0300000_8.l0;
        Subcategory subcategory = (Subcategory) aLambdaS231S0300000_8.l1;
        commonSubscribeSubcategoryAdapter.getClass();
        List<SubscribeChannel> channelList = subcategory.getChannelList();
        if (channelList != null) {
            SubscribeChannel subscribeChannel2 = channelList.get(iIntValue);
            if (C394760FTb.LIZLLL(subscribeChannel2)) {
                subscribeStatus = SubscribeStatus.UN_SUB;
            } else {
                subscribeStatus = SubscribeStatus.SUB;
            }
            subscribeChannel2.setSubStatus(subscribeStatus.getValue());
            if (subcategory.isButtonLinkage() && iIntValue == 1 && C394760FTb.LJ(Integer.valueOf(subscribeStatus.getValue())) && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(channelList, 0)) != null) {
                subscribeChannel.setSubStatus(subscribeStatus.getValue());
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C390150FBi(subcategory.getId(), subcategory.getName(), subscribeChannel2.getId(), subscribeChannel2.getSubStatus()));
            commonSubscribeSubcategoryAdapter.LLLLIL(new C394840FTj(c394860FTl, subcategory, arrayList));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        LifecycleCoroutineScope lifecycleScope;
        List canShowMsgList = (List) obj;
        Intrinsics.checkNotNullParameter(canShowMsgList, "canShowMsgList");
        ((ArrayList) ((NewTopMsgServiceLogic) aLambdaS231S0300000_8.l2).e).clear();
        ((ArrayList) ((NewTopMsgServiceLogic) aLambdaS231S0300000_8.l2).e).addAll(canShowMsgList);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(canShowMsgList, 10));
        Iterator it = canShowMsgList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Message) it.next()).getMsgId()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner((Context) ((NewTopMsgServiceLogic) aLambdaS231S0300000_8.l2).getInjectionAware().get(Context.class, null));
        if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NewTopMsgServiceLogic$featureInterceptor$2$1$1((List) aLambdaS231S0300000_8.l1, (Continuation) aLambdaS231S0300000_8.l0, set, (NewTopMsgServiceLogic) aLambdaS231S0300000_8.l2, canShowMsgList, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        long jLongValue;
        Long longOrNull;
        Long longOrNull2;
        List<IMUser> list = (List) obj;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Conversation conversation = (Conversation) aLambdaS231S0300000_8.l1;
            for (IMUser iMUser : list) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roleId: ");
                sb.append(iMUser.getRoleIds());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (C1748700vUv.LJIILIIL(iMUser)) {
                    String uid = iMUser.getUid();
                    long jLongValue2 = 0;
                    if (uid != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                        jLongValue = longOrNull2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    String aiDoubleAscriptionSecUid = iMUser.getAiDoubleAscriptionSecUid();
                    String str = "";
                    if (aiDoubleAscriptionSecUid == null) {
                        aiDoubleAscriptionSecUid = "";
                    }
                    String signature = iMUser.getSignature();
                    if (signature != null) {
                        str = signature;
                    }
                    String uid2 = iMUser.getUid();
                    if (uid2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid2)) != null) {
                        jLongValue2 = longOrNull.longValue();
                    }
                    arrayList.add(new AIDoubleShowModel(jLongValue, aiDoubleAscriptionSecUid, null, str, ConversationExtKt.LLFII(jLongValue2, conversation), C0FXC.LIZIZ(iMUser)));
                }
            }
        }
        AddedAIDoubleViewModel addedAIDoubleViewModel = (AddedAIDoubleViewModel) aLambdaS231S0300000_8.l2;
        List<AIDoubleShowModel> value = addedAIDoubleViewModel.Yk1().getValue();
        if (value != null) {
            value.clear();
        }
        addedAIDoubleViewModel.Yk1().setValue(arrayList);
        return (Unit) ((Function1) aLambdaS231S0300000_8.l0).invoke(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        HashSet<String> hashSetRG0;
        Integer num = (Integer) obj;
        IUserActiveViewModel iUserActiveViewModel = ((C390610FDc) aLambdaS231S0300000_8.l2).LIZIZ;
        if (iUserActiveViewModel != null && (hashSetRG0 = iUserActiveViewModel.RG0((List) aLambdaS231S0300000_8.l1, UserActiveFetchScene.FRIEND_LIST)) != null) {
            C390610FDc c390610FDc = (C390610FDc) aLambdaS231S0300000_8.l2;
            Function0 function0 = (Function0) aLambdaS231S0300000_8.l0;
            c390610FDc.LIZJ = hashSetRG0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("list_repo: fetchUserActive finish, ret=");
            sb.append(num);
            sb.append(",hasCallback:");
            sb.append(c390610FDc.LIZLLL);
            sb.append(", count:");
            sb.append(c390610FDc.LIZJ.size());
            sb.append(",\n                        | activeSet:");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.take(hashSetRG0, 10), null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(267), 31, null));
            MateListUtils.LJI("mate_list_repo", StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb), null, 1, null));
            if ((!hashSetRG0.isEmpty()) && !c390610FDc.LIZLLL) {
                function0.invoke();
                c390610FDc.LIZLLL = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        C382600EsZ c382600EsZ = (C382600EsZ) obj;
        if (c382600EsZ.LIZJ()) {
            String dataTag = ((NetworkQueryImpl) aLambdaS231S0300000_8.l2).LIZ.getDataTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getByNetwork success, params:");
            sb.append((AbstractC381960ErX) aLambdaS231S0300000_8.l1);
            sb.append(", resp:");
            sb.append(((NetworkQueryImpl) aLambdaS231S0300000_8.l2).LIZ.LIZLLL(c382600EsZ.LIZIZ()));
            C382740Esn.LIZIZ(dataTag, StringBuilderCache.release(sb));
        } else {
            String dataTag2 = ((NetworkQueryImpl) aLambdaS231S0300000_8.l2).LIZ.getDataTag();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getByNetwork error, params:");
            sb2.append((AbstractC381960ErX) aLambdaS231S0300000_8.l1);
            sb2.append(", ");
            sb2.append(c382600EsZ.LIZ());
            C382740Esn.LIZIZ(dataTag2, StringBuilderCache.release(sb2));
        }
        if (((NetworkQueryImpl) aLambdaS231S0300000_8.l2).LIZIZ) {
            ((C194804113f) aLambdaS231S0300000_8.l0).LIZ(c382600EsZ.LIZJ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        Observable observableOnErrorReturn;
        Boolean lastRet = (Boolean) obj;
        Intrinsics.checkNotNullParameter(lastRet, "lastRet");
        if (lastRet.booleanValue()) {
            UCTable uCTable = (UCTable) aLambdaS231S0300000_8.l2;
            RequestSource requestSource = ((C379600Enj) aLambdaS231S0300000_8.l0).LIZ;
            if (!uCTable.getDelegate().LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ensureOneTableLoaded failed, ");
                sb.append(uCTable);
                sb.append(" not enable");
                C379450EnU.LIZIZ(StringBuilderCache.release(sb));
                observableOnErrorReturn = Observable.just(Boolean.FALSE);
                Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "just(...)");
            } else {
                observableOnErrorReturn = Observable.just(Boolean.valueOf(uCTable.hasSync())).flatMap(new AFunctionS442S0100000_8(new ALambdaS481S0200000_8(uCTable, requestSource, 110), 20)).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(uCTable, 405), 20)).doOnNext(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(uCTable, 406), 43)).onErrorReturn(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(uCTable, 407), 20));
                Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
            }
            return observableOnErrorReturn.doOnNext(new AConsumerS96S0100000_8(new ALambdaS481S0200000_8((List) aLambdaS231S0300000_8.l1, (List<UCTable>) aLambdaS231S0300000_8.l2, (UCTable) 108), 43));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append((UCTable) aLambdaS231S0300000_8.l2);
        sb2.append(" sync failed");
        return Observable.error(new RuntimeException(StringBuilderCache.release(sb2)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        long mentionTime;
        List list = (List) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Object obj2 = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                if (!Intrinsics.areEqual(((IMContact) obj3).getUidS(), C0FQE.LIZ())) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                IMMember iMMember = (IMMember) it.next();
                String secUid = iMMember.getSecUid();
                if (secUid != null) {
                    linkedHashMap.put(secUid, iMMember);
                }
                C375850Ehg c375850Ehg = new C375850Ehg();
                String secUid2 = iMMember.getSecUid();
                String str = "";
                if (secUid2 == null) {
                    secUid2 = "";
                }
                c375850Ehg.LIZ = secUid2;
                String sortWeight = iMMember.getSortWeight();
                if (sortWeight != null) {
                    str = sortWeight;
                }
                c375850Ehg.LIZIZ = str;
                Member member = iMMember.getMember();
                if (member != null) {
                    mentionTime = member.getMentionTime();
                } else {
                    mentionTime = 0;
                }
                c375850Ehg.LIZJ = mentionTime;
                c375850Ehg.LIZLLL = IntimateManager.LIZ(iMMember.getImUser());
                arrayList3.add(c375850Ehg);
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList3, ((GroupAtMemberListViewModel) aLambdaS231S0300000_8.l2).E);
            if (listSortedWith != null) {
                Iterator it2 = listSortedWith.iterator();
                while (it2.hasNext()) {
                    Object obj4 = linkedHashMap.get(((C375850Ehg) it2.next()).LIZ);
                    if (obj4 != null) {
                        arrayList.add(obj4);
                    }
                }
            }
        }
        Conversation conversation = (Conversation) aLambdaS231S0300000_8.l0;
        Continuation continuation = (Continuation) aLambdaS231S0300000_8.l1;
        if (ConversationExtKt.LJJJJIZL(conversation) >= 200) {
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                Member member2 = ((IMMember) next).getMember();
                if (member2 != null && member2.getRole() == GroupRole.OWNER.getValue()) {
                    obj2 = next;
                    break;
                }
            }
            IMMember iMMember2 = (IMMember) obj2;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new ALambdaS888S0100000_4(iMMember2, 270));
            if (iMMember2 != null) {
                mutableList.add(0, iMMember2);
            }
            Result.m1866constructorimpl(mutableList);
            continuation.resumeWith(mutableList);
        } else {
            Result.m1866constructorimpl(arrayList);
            continuation.resumeWith(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS231S0300000_8 aLambdaS231S0300000_8, Object obj) {
        ArrayList arrayList;
        List participants = (List) obj;
        Intrinsics.checkNotNullParameter(participants, "participants");
        ((CallingInviteFriendViewModelV2) aLambdaS231S0300000_8.l2).f10736J = participants.size() - 1;
        CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2 = (CallingInviteFriendViewModelV2) aLambdaS231S0300000_8.l2;
        if (callingInviteFriendViewModelV2.f10736J < 0) {
            callingInviteFriendViewModelV2.f10736J = 0;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(participants, 10));
        Iterator it = participants.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Pair) it.next()).getSecond());
        }
        if (((CallingInviteFriendViewModelV2) aLambdaS231S0300000_8.l2).x) {
            List list = (List) aLambdaS231S0300000_8.l1;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (arrayList2.contains(((IMContact) obj2).getSecUid())) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((IMContact) it2.next()).getSecUid());
            }
            List list2 = (List) aLambdaS231S0300000_8.l0;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list2) {
                IMContact iMContact = (IMContact) obj3;
                if (arrayList2.contains(iMContact.getSecUid()) && !arrayList4.contains(iMContact.getSecUid())) {
                    arrayList5.add(obj3);
                }
            }
            final ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(arrayList3);
            arrayList6.addAll(arrayList5);
            final ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                arrayList7.add(((IMContact) it3.next()).getSecUid());
            }
            for (String str : ((CallingInviteFriendViewModelV2) aLambdaS231S0300000_8.l2).B) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = str;
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "ImContactService-queryIMUser";
                IMUserRepository.LJIILJJIL(userRequestParam, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2$configMemberData$1$participantList$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(IMUser iMUser) {
                        IMUser iMUser2 = iMUser;
                        if (iMUser2 != null) {
                            List<String> list3 = arrayList7;
                            List<IMContact> list4 = arrayList6;
                            if (!list3.contains(iMUser2.getSecUid())) {
                                list4.add(iMUser2);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            CallingInviteFriendViewModelV2 callingInviteFriendViewModelV22 = (CallingInviteFriendViewModelV2) aLambdaS231S0300000_8.l2;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it4 = arrayList6.iterator();
            while (true) {
                String str2 = "inviting";
                if (!it4.hasNext()) {
                    break;
                }
                Object next = it4.next();
                if (callingInviteFriendViewModelV22.B.contains(((IMContact) next).getUidS())) {
                    str2 = "accepted";
                }
                Object arrayList8 = linkedHashMap.get(str2);
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                    linkedHashMap.put(str2, arrayList8);
                }
                ((List) arrayList8).add(next);
            }
            arrayList = new ArrayList();
            List listEmptyList = (List) linkedHashMap.get("accepted");
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(listEmptyList);
            List listEmptyList2 = (List) linkedHashMap.get("inviting");
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(listEmptyList2);
        } else {
            List list3 = (List) aLambdaS231S0300000_8.l1;
            arrayList = new ArrayList();
            for (Object obj4 : list3) {
                if (arrayList2.contains(((IMContact) obj4).getSecUid())) {
                    arrayList.add(obj4);
                }
            }
        }
        ((ArrayList) ((CallingInviteFriendViewModelV2) aLambdaS231S0300000_8.l2).A).clear();
        ((ArrayList) ((CallingInviteFriendViewModelV2) aLambdaS231S0300000_8.l2).A).addAll(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(TransferOwnerLaunchHelper transferOwnerLaunchHelper, Context context, IMContact iMContact, int i) {
        super(1);
        this.$t = i;
        this.l2 = transferOwnerLaunchHelper;
        this.l1 = context;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(LocalizedDataSupportNetworkQueryImpl localizedDataSupportNetworkQueryImpl, LocalizedDataSupportNetworkQueryImpl<AbstractC381960ErX, Object> localizedDataSupportNetworkQueryImpl2, AbstractC381960ErX abstractC381960ErX, Ref.ObjectRef<C194804113f> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = localizedDataSupportNetworkQueryImpl;
        this.l1 = localizedDataSupportNetworkQueryImpl2;
        this.l0 = abstractC381960ErX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(NetworkQueryImpl networkQueryImpl, NetworkQueryImpl<P, T> networkQueryImpl2, P p, C194804113f c194804113f) {
        super(1);
        this.$t = c194804113f;
        this.l2 = networkQueryImpl;
        this.l1 = networkQueryImpl2;
        this.l0 = p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(TransferOwnerPickerLauncher transferOwnerPickerLauncher, Context context, IMContact iMContact, int i) {
        super(1);
        this.$t = i;
        this.l2 = transferOwnerPickerLauncher;
        this.l1 = context;
        this.l0 = iMContact;
    }

    public static void lambda$semisugar$invoke$lambda$2$0$1(C385460ExB c385460ExB, FlexListViewModel flexListViewModel, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277520AnT.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C370440EXn.LIZ("FlexListFeed", "on flex stop");
                Iterator it = c385460ExB.LIZIZ.iterator();
                while (it.hasNext()) {
                    ((InterfaceC385710Exa) it.next()).LJI(false);
                }
                flexListViewModel.Zk1(false);
                return;
            }
            return;
        }
        C370440EXn.LIZ("FlexListFeed", "on flex resume");
        Iterator it2 = c385460ExB.LIZIZ.iterator();
        while (it2.hasNext()) {
            ((InterfaceC385710Exa) it2.next()).LJI(true);
        }
        flexListViewModel.Zk1(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(OffsetPxNode offsetPxNode, InterfaceC387420F0v interfaceC387420F0v, C0FCX c0fcx, int i) {
        super(1);
        this.$t = i;
        this.l2 = offsetPxNode;
        this.l1 = interfaceC387420F0v;
        this.l0 = c0fcx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(NewTopMsgServiceLogic newTopMsgServiceLogic, NewTopMsgServiceLogic newTopMsgServiceLogic2, List<GeneralFloatingBarExtModel> list, Continuation<? super List<C373660Ee9>> continuation) {
        super(1);
        this.$t = continuation;
        this.l2 = newTopMsgServiceLogic;
        this.l1 = newTopMsgServiceLogic2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS231S0300000_8(CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2, CallingInviteFriendViewModelV2 callingInviteFriendViewModelV22, List<? extends IMContact> list, List<? extends IMContact> list2) {
        super(1);
        this.$t = list2;
        this.l2 = callingInviteFriendViewModelV2;
        this.l1 = callingInviteFriendViewModelV22;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S0300000_8(MateApplyNoticeViewHolder mateApplyNoticeViewHolder, LinkTouchSpanTextView linkTouchSpanTextView, C378970Emi c378970Emi, int i) {
        super(1);
        this.$t = i;
        this.l2 = mateApplyNoticeViewHolder;
        this.l1 = linkTouchSpanTextView;
        this.l0 = c378970Emi;
    }
}
