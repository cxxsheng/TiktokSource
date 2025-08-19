package kotlin.jvm.internal;

import X.AbstractC1838200xpH;
import X.AnonymousClass0587;
import X.C052M;
import X.C05DI;
import X.C06O3;
import X.C06O6;
import X.C10GY;
import X.C1104404Dn;
import X.C1262904q8;
import X.C1340070krq;
import X.C1356305Ck;
import X.C1433305cW;
import X.C1447205el;
import X.C1447405en;
import X.C1455805g9;
import X.C1455905gA;
import X.C1456005gB;
import X.C1456505gG;
import X.C1476405jT;
import X.C1497605mt;
import X.C1498005mx;
import X.C1498105my;
import X.C1499105n8;
import X.C1623650sFE;
import X.C1866710yZG;
import X.C19816912Yq;
import X.C1AGM;
import X.C1AGN;
import X.C2283181EIf;
import X.C580650MjE;
import X.InterfaceC1376305Kc;
import X.InterfaceC1447305em;
import X.InterfaceC1455705g8;
import X.InterfaceC537170KvI;
import X.ViewOnClickListenerC820510W0o;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS45S0300000_2;
import Y.AConsumerS90S0100000_2;
import Y.AContinuationS181S0300000_2;
import Y.AContinuationS296S0200000_2;
import Y.ASListenerS0S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.props.CouponListDialog;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.draggablecomponent.LiveAnchorTeleprompterView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.draggablecomponent.DraggableComponentApi;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.drawable.SpinnerProgressDrawable;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.recycle.IMDiskCleanOrRestore;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.accountmanager.ThirdAccountInfoActivity;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.compliance.api.services.guide.TeenModeEnterOptService;
import com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogAdapter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.ui.CollectFolderListPermissionSettingFragment;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadedAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadedFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ImChatStorageCleanSetting;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberAddFragment;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionCardUIModel;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionMessageBoxFragment;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionMoreDialog;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.notification.foldsetting.FoldGuideAdapter;
import com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity;
import com.ss.android.ugc.aweme.profile.ui.ProfileProtectedNicknameEditFragment$submitChange$1;
import com.ss.android.ugc.aweme.setting.ui.AuthAppListFragment;
import com.ss.android.ugc.aweme.setting.ui.EditChatBlockWordsDialog;
import com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2;
import com.ss.android.ugc.aweme.setting.viewmodel.AuthListViewModel;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorRoleSelectPanelV2;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UserCenterDebugFragment;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UserCenterDebugFragment$deleteDB$1;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.aweme.utils.ProfileCollectOpenPopUtil;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterFinishedActivity;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity;
import com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment;
import com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragmentDelegateJX;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.dynamic.DynamicDialogFragment;
import com.ss.android.ugc.tools.net.AutoRetryManager;
import com.ss.android.ugc.tools.net.NetworkState;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS991S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ALambdaS939S0100000_2 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(C05DI c05di, int i) {
        super(2);
        this.$t = i;
        this.l0 = c05di;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(C1455905gA c1455905gA, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1455905gA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(C1456005gB c1456005gB, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1456005gB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC537170KvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(ViewOnClickListenerC820510W0o viewOnClickListenerC820510W0o, int i) {
        super(2);
        this.$t = i;
        this.l0 = viewOnClickListenerC820510W0o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(C19816912Yq c19816912Yq, int i) {
        super(2);
        this.$t = i;
        this.l0 = c19816912Yq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(C1AGM c1agm, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1agm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(C2283181EIf c2283181EIf, int i) {
        super(2);
        this.$t = i;
        this.l0 = c2283181EIf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(ViewGroup viewGroup, int i) {
        super(2);
        this.$t = i;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(TextView textView, int i) {
        super(2);
        this.$t = i;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(CommentDetail commentDetail, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentDetail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(LiveAnchorTeleprompterView liveAnchorTeleprompterView, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveAnchorTeleprompterView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(IMGuessFacialFragment iMGuessFacialFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = iMGuessFacialFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(SyncContactFriendNamesDialogAdapter syncContactFriendNamesDialogAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = syncContactFriendNamesDialogAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(CollectFolderListPermissionSettingFragment collectFolderListPermissionSettingFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = collectFolderListPermissionSettingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(BaseCommonJavaMethod.IReturn iReturn, int i) {
        super(2);
        this.$t = i;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(DownloadedFragment downloadedFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = downloadedFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(DanmakuPermissionPanel danmakuPermissionPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = danmakuPermissionPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(ChatCleanStorageActivity chatCleanStorageActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = chatCleanStorageActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(AIDoubleHalfDialog aIDoubleHalfDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = aIDoubleHalfDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(GroupCreateBottomSheetFragment groupCreateBottomSheetFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupCreateBottomSheetFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(GroupMemberAddFragment groupMemberAddFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupMemberAddFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(LifeServiceOCRScanActivity lifeServiceOCRScanActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = lifeServiceOCRScanActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(AuthAppListFragment authAppListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = authAppListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(IMDBRepairActivityV2 iMDBRepairActivityV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = iMDBRepairActivityV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(AuthListViewModel authListViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = authListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS939S0100000_2(AbstractSearchViewContainer abstractSearchViewContainer, AbstractSearchViewContainer<Object> abstractSearchViewContainer2) {
        super(2);
        this.$t = abstractSearchViewContainer2;
        this.l0 = abstractSearchViewContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(WatchLaterFinishedActivity watchLaterFinishedActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = watchLaterFinishedActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(WatchLaterListFragmentDelegateJX watchLaterListFragmentDelegateJX, int i) {
        super(2);
        this.$t = i;
        this.l0 = watchLaterListFragmentDelegateJX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(AutoRetryManager autoRetryManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = autoRetryManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS939S0100000_2(Map map, Map<String, Object> map2) {
        super(2);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS939S0100000_2(Function0 function0, Function0<Unit> function02) {
        super(2);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS939S0100000_2(Function1 function1, Function1<? super Boolean, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS939S0100000_2(Ref.ObjectRef objectRef, Ref.ObjectRef<DuxAlertDialog> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS939S0100000_2(MutableStateFlow mutableStateFlow, MutableStateFlow<List<Message>> mutableStateFlow2) {
        super(2);
        this.$t = mutableStateFlow2;
        this.l0 = mutableStateFlow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l0 = jSONObject;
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
            case 89:
                return invoke$89(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(SubscriptionMessageBoxFragment subscriptionMessageBoxFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = subscriptionMessageBoxFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(UserCenterDebugFragment userCenterDebugFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = userCenterDebugFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(FoldGuideAdapter foldGuideAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = foldGuideAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(WatchLaterListActivity watchLaterListActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = watchLaterListActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(C1455805g9 c1455805g9, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1455805g9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(CouponListDialog couponListDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = couponListDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS939S0100000_2(ThirdAccountInfoActivity thirdAccountInfoActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = thirdAccountInfoActivity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Bundle) aLambdaS939S0100000_2.l0).putString((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Bundle) aLambdaS939S0100000_2.l0).putString((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object value, Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) aLambdaS939S0100000_2.l0;
        if (map != null) {
            map.put(key, value);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        Function0 function0 = (Function0) aLambdaS939S0100000_2.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        boolean z;
        if (((JSONObject) aLambdaS939S0100000_2.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((Function0) aLambdaS939S0100000_2.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((Function0) aLambdaS939S0100000_2.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            ((TextView) aLambdaS939S0100000_2.l0).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            ((TextView) aLambdaS939S0100000_2.l0).setCompoundDrawablePadding(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((Function0) aLambdaS939S0100000_2.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((Function0) aLambdaS939S0100000_2.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        FragmentActivity activity = ((IMGuessFacialFragment) aLambdaS939S0100000_2.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FragmentActivity activity = ((IMGuessFacialFragment) aLambdaS939S0100000_2.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((ThirdAccountInfoActivity) aLambdaS939S0100000_2.l0).setResult(-1);
        ((ThirdAccountInfoActivity) aLambdaS939S0100000_2.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) throws JSONException {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((JSONObject) aLambdaS939S0100000_2.l0).put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) throws JSONException {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((JSONObject) aLambdaS939S0100000_2.l0).put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Function2<? super String, ? super Boolean, Unit> function2 = ((SyncContactFriendNamesDialogAdapter) aLambdaS939S0100000_2.l0).b;
        if (function2 != null) {
            function2.invoke(str, Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        InterfaceC1455705g8 interfaceC1455705g8 = ((C1455805g9) aLambdaS939S0100000_2.l0).LJII;
        if (interfaceC1455705g8 != null) {
            interfaceC1455705g8.cancel();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((C05DI) aLambdaS939S0100000_2.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((C05DI) aLambdaS939S0100000_2.l0).LIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        DuxAlertDialog duxAlertDialog = (DuxAlertDialog) ((Ref.ObjectRef) aLambdaS939S0100000_2.l0).element;
        if (duxAlertDialog != null) {
            duxAlertDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((Ref.BooleanRef) aLambdaS939S0100000_2.l0).element = false;
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((Ref.BooleanRef) aLambdaS939S0100000_2.l0).element = true;
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface d = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(d, "d");
        d.dismiss();
        Function0 function0 = (Function0) aLambdaS939S0100000_2.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        CreativeStyleToastFactory.LIZJ(((Activity) aLambdaS939S0100000_2.l0).getApplicationContext(), message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        CreativeStyleToastFactory.LIZJ(((Activity) aLambdaS939S0100000_2.l0).getApplicationContext(), message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        Function0 function0 = (Function0) aLambdaS939S0100000_2.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        Function0 function0 = (Function0) aLambdaS939S0100000_2.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        ((CouponListDialog) aLambdaS939S0100000_2.l0).selectPosition = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        Function0 function0 = (Function0) aLambdaS939S0100000_2.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((Function1) aLambdaS939S0100000_2.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((Function1) aLambdaS939S0100000_2.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        FragmentActivity activity = ((GroupCreateBottomSheetFragment) aLambdaS939S0100000_2.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        FragmentActivity activity = ((GroupMemberAddFragment) aLambdaS939S0100000_2.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        GroupMemberAddFragment groupMemberAddFragment = (GroupMemberAddFragment) aLambdaS939S0100000_2.l0;
        groupMemberAddFragment.pW(new ALambdaS939S0100000_2(groupMemberAddFragment, 47));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        List listEmptyList = (List) obj2;
        MutableStateFlow mutableStateFlow = (MutableStateFlow) aLambdaS939S0100000_2.l0;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableStateFlow.setValue(listEmptyList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        InterfaceC1455705g8 interfaceC1455705g8 = ((C1455905gA) aLambdaS939S0100000_2.l0).LIZIZ;
        if (interfaceC1455705g8 != null) {
            interfaceC1455705g8.cancel();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        InterfaceC1376305Kc interfaceC1376305Kc = ((C1456005gB) aLambdaS939S0100000_2.l0).LIZIZ;
        if (interfaceC1376305Kc != null) {
            interfaceC1376305Kc.cancel();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((Function0) aLambdaS939S0100000_2.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((Function0) aLambdaS939S0100000_2.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) throws JSONException {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((JSONObject) aLambdaS939S0100000_2.l0).put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) throws JSONException {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((JSONObject) aLambdaS939S0100000_2.l0).put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) throws JSONException {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((JSONObject) aLambdaS939S0100000_2.l0).put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        FactoryPermissionUtils.openSettingActivity((LifeServiceOCRScanActivity) aLambdaS939S0100000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        FactoryPermissionUtils.openSettingActivity((Activity) aLambdaS939S0100000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        FactoryPermissionUtils.openSettingActivity((Activity) aLambdaS939S0100000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((IMDBRepairActivityV2) aLambdaS939S0100000_2.l0).onClickRestartApp(9);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        List list = (List) obj;
        List refresh = (List) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        if (!refresh.isEmpty()) {
            ((AuthListViewModel) aLambdaS939S0100000_2.l0).getClass();
            return refresh;
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        ((LiveAnchorTeleprompterView) aLambdaS939S0100000_2.l0).LIZIZ("cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        CoCreatorRoleSelectPanelV2 panel = (CoCreatorRoleSelectPanelV2) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(panel, "panel");
        panel.dismiss();
        ((Function1) aLambdaS939S0100000_2.l0).invoke(Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        CreativeStyleToastFactory.LIZJ(((Activity) aLambdaS939S0100000_2.l0).getApplicationContext(), msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Runnable runnable = ((C19816912Yq) aLambdaS939S0100000_2.l0).LJIIIZ;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Runnable runnable = ((C19816912Yq) aLambdaS939S0100000_2.l0).LJIIJ;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        boolean z;
        if (((JSONObject) aLambdaS939S0100000_2.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        Function1 function1 = (Function1) aLambdaS939S0100000_2.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        boolean z;
        if (((JSONObject) aLambdaS939S0100000_2.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        C1AGN error = (C1AGN) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        Intrinsics.checkNotNullParameter(view, "view");
        Function1<View, Unit> function1 = ((C1AGM) aLambdaS939S0100000_2.l0).LJIIJJI;
        if (function1 != null) {
            function1.invoke(view);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, error, 227));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        Long lValueOf;
        Dialog dialog = (Dialog) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(view, "view");
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        EvaluationInfo evaluationInfo = ((CommentDetail) aLambdaS939S0100000_2.l0).h;
        if (evaluationInfo != null) {
            lValueOf = Long.valueOf(evaluationInfo.a);
        } else {
            lValueOf = null;
        }
        GamecpTracker.LJIJJLI(dialog, view, "comment_report", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("evaluation_id", String.valueOf(lValueOf))), MapsKt__MapsKt.emptyMap(), true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) throws JSONException {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        JSONObject jSONObject = new JSONObject();
        if (zBooleanValue) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        jSONObject.put("status", str);
        ((InterfaceC537170KvI) aLambdaS939S0100000_2.l0).onSuccess(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        Long lValueOf;
        EvaluationInfo evaluationInfo;
        Dialog dialog = (Dialog) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(view, "view");
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        CommentDetail commentDetail = (CommentDetail) aLambdaS939S0100000_2.l0;
        if (commentDetail != null && (evaluationInfo = commentDetail.h) != null) {
            lValueOf = Long.valueOf(evaluationInfo.a);
        } else {
            lValueOf = null;
        }
        GamecpTracker.LJIJJLI(dialog, view, "comment_report", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("evaluation_id", String.valueOf(lValueOf))), MapsKt__MapsKt.emptyMap(), true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) throws JSONException {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        JSONObject jSONObject = new JSONObject();
        if (zBooleanValue) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        jSONObject.put("status", str);
        BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS939S0100000_2.l0;
        if (iReturn != null) {
            iReturn.onSuccess(jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJJIII(false);
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context context = ((View) aLambdaS939S0100000_2.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, "已删除缓存视频", null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        final String cid = (String) obj;
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(cid, "cid");
        ChatCleanStorageActivity chatCleanStorageActivity = (ChatCleanStorageActivity) aLambdaS939S0100000_2.l0;
        if (chatCleanStorageActivity.o) {
            return Boolean.FALSE;
        }
        final C580650MjE c580650MjE = chatCleanStorageActivity.n;
        if (c580650MjE != null) {
            final AttachmentType attachmentType = chatCleanStorageActivity.i;
            final ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(chatCleanStorageActivity, 231);
            Intrinsics.checkNotNullParameter(attachmentType, "attachmentType");
            Task.callInBackground(new Callable() { // from class: X.05k4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    List<C1433305cW> list = c580650MjE.LIZ;
                    String str = cid;
                    boolean z = zBooleanValue;
                    AttachmentType attachmentType2 = attachmentType;
                    Iterator it = ((ArrayList) list).iterator();
                    long jLIZ = 0;
                    while (it.hasNext()) {
                        C1433305cW c1433305cW = (C1433305cW) it.next();
                        if (TextUtils.equals(c1433305cW.LIZ, str)) {
                            c1433305cW.LJFF = z;
                        }
                        if (c1433305cW.LJFF) {
                            jLIZ += c1433305cW.LIZ(attachmentType2, true);
                        }
                    }
                    return Long.valueOf(jLIZ);
                }
            }).continueWith(new Continuation() { // from class: X.02eC
                /* JADX WARN: Multi-variable type inference failed */
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    Function1<Long, Unit> function1 = aLambdaS886S0100000_2;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    function1.invoke(result);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        InterfaceC1447305em c1447205el;
        final List selectedListWithAttachment = (List) obj;
        final List selectedListNoAttachment = (List) obj2;
        Intrinsics.checkNotNullParameter(selectedListWithAttachment, "selectedListWithAttachment");
        Intrinsics.checkNotNullParameter(selectedListNoAttachment, "selectedListNoAttachment");
        final ChatCleanStorageActivity chatCleanStorageActivity = (ChatCleanStorageActivity) aLambdaS939S0100000_2.l0;
        final AttachmentType attachmentType = chatCleanStorageActivity.i;
        final boolean z = !selectedListWithAttachment.isEmpty();
        if (z) {
            c1447205el = new C1447405en(selectedListWithAttachment, attachmentType, chatCleanStorageActivity);
        } else {
            c1447205el = new C1447205el(selectedListNoAttachment, attachmentType, chatCleanStorageActivity);
        }
        c1447205el.LIZ(new Function2<Long, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity$showCleanDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Long l, String str) {
                final List<C1433305cW> list;
                final long jLongValue = l.longValue();
                final String sizeStr = str;
                Intrinsics.checkNotNullParameter(sizeStr, "sizeStr");
                if (z) {
                    list = selectedListWithAttachment;
                } else {
                    list = selectedListNoAttachment;
                }
                Handler handlerX3 = chatCleanStorageActivity.X3();
                final ChatCleanStorageActivity chatCleanStorageActivity2 = chatCleanStorageActivity;
                handlerX3.postDelayed(new Runnable() { // from class: X.05kC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView;
                        final ChatCleanStorageActivity chatCleanStorageActivity3 = chatCleanStorageActivity2;
                        ViewGroup viewGroup = chatCleanStorageActivity3.l;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(0);
                        }
                        ViewGroup viewGroup2 = chatCleanStorageActivity3.l;
                        ImageView imageView = null;
                        if (viewGroup2 != null) {
                            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.kif);
                        }
                        ViewGroup viewGroup3 = chatCleanStorageActivity3.l;
                        if (viewGroup3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.text)) != null) {
                            textView.setText(chatCleanStorageActivity3.getString(R.string.__res_0x7f113d07));
                        }
                        final SpinnerProgressDrawable spinnerProgressDrawable = new SpinnerProgressDrawable();
                        if (imageView != null) {
                            imageView.setImageDrawable(spinnerProgressDrawable);
                        }
                        final TextView textView2 = (TextView) chatCleanStorageActivity3.findViewById(R.id.xwy);
                        final Ref.IntRef intRef = new Ref.IntRef();
                        Runnable runnable = new Runnable() { // from class: X.05kD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z2;
                                Ref.IntRef intRef2 = intRef;
                                int i = intRef2.element;
                                if (i >= 0) {
                                    if (i < 90) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        intRef2.element = i + 10;
                                        chatCleanStorageActivity3.X3().postDelayed(this, 250L);
                                        spinnerProgressDrawable.setProgress(intRef.element);
                                        TextView textView3 = textView2;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(intRef.element);
                                        sb.append('%');
                                        textView3.setText(StringBuilderCache.release(sb));
                                        return;
                                    }
                                    if (90 > i || i >= 99) {
                                        return;
                                    }
                                    intRef2.element = i + 1;
                                    chatCleanStorageActivity3.X3().postDelayed(this, 250L);
                                    spinnerProgressDrawable.setProgress(intRef.element);
                                    TextView textView4 = textView2;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(intRef.element);
                                    sb2.append('%');
                                    textView4.setText(StringBuilderCache.release(sb2));
                                }
                            }
                        };
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(intRef.element);
                        sb.append('%');
                        textView2.setText(StringBuilderCache.release(sb));
                        chatCleanStorageActivity3.X3().postDelayed(runnable, 250L);
                        chatCleanStorageActivity3.X3().postDelayed(new Runnable() { // from class: X.05kE
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ChatCleanStorageActivity chatCleanStorageActivity4 = chatCleanStorageActivity3;
                                if (chatCleanStorageActivity4.o) {
                                    chatCleanStorageActivity4.o = false;
                                    chatCleanStorageActivity4.hideLoading();
                                }
                            }
                        }, ImChatStorageCleanSetting.LIZIZ().LIZLLL());
                    }
                }, 250L);
                chatCleanStorageActivity.o = true;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final ChatCleanStorageActivity chatCleanStorageActivity3 = chatCleanStorageActivity;
                final C580650MjE c580650MjE = chatCleanStorageActivity3.n;
                if (c580650MjE != null) {
                    final AttachmentType currentType = attachmentType;
                    final boolean z2 = z;
                    final Function1<List<? extends C1433305cW>, Unit> function1 = new Function1<List<? extends C1433305cW>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity$showCleanDialog$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends C1433305cW> list2) {
                            List<? extends C1433305cW> it = list2;
                            Intrinsics.checkNotNullParameter(it, "it");
                            chatCleanStorageActivity3.Y3(jCurrentTimeMillis, jLongValue, list, z2, true, null);
                            ChatCleanStorageActivity chatCleanStorageActivity4 = chatCleanStorageActivity3;
                            chatCleanStorageActivity4.o = false;
                            chatCleanStorageActivity4.hideLoading();
                            chatCleanStorageActivity3.c4("cleanData", it);
                            Handler handlerX32 = chatCleanStorageActivity3.X3();
                            final ChatCleanStorageActivity chatCleanStorageActivity5 = chatCleanStorageActivity3;
                            final String str2 = sizeStr;
                            handlerX32.postDelayed(new Runnable() { // from class: X.05ep
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String strReplace$default;
                                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                                    ChatCleanStorageActivity chatCleanStorageActivity6 = chatCleanStorageActivity5;
                                    String strLJIIL = ImChatStorageCleanSetting.LIZIZ().LJIIL();
                                    if (strLJIIL == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJIIL, "{size}", str2, false, 4, (Object) null)) == null) {
                                        strReplace$default = "";
                                    }
                                    DuxToastV2.makeShowSystemToast$default(duxToastV2, chatCleanStorageActivity6, strReplace$default, null, null, 0, false, null, false, 252, null);
                                }
                            }, 500L);
                            ChatCleanStorageActivity chatCleanStorageActivity6 = chatCleanStorageActivity3;
                            chatCleanStorageActivity6.p = true;
                            ((LiveData) chatCleanStorageActivity6.h.getValue()).setValue(Boolean.FALSE);
                            ((LiveData) chatCleanStorageActivity3.g.getValue()).setValue(0L);
                            return Unit.INSTANCE;
                        }
                    };
                    final ChatCleanStorageActivity chatCleanStorageActivity4 = chatCleanStorageActivity;
                    final boolean z3 = z;
                    final List<C1433305cW> list2 = list;
                    final Function1<Exception, Unit> function12 = new Function1<Exception, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity$showCleanDialog$1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                            Exception error = exc;
                            Intrinsics.checkNotNullParameter(error, "error");
                            ChatCleanStorageActivity chatCleanStorageActivity5 = chatCleanStorageActivity4;
                            chatCleanStorageActivity5.o = false;
                            chatCleanStorageActivity5.Y3(jCurrentTimeMillis, jLongValue, list2, z3, false, error);
                            IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("do clean storage fail ");
                            sb.append(error);
                            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                            chatCleanStorageActivity4.hideLoading();
                            ((LiveData) chatCleanStorageActivity4.h.getValue()).setValue(Boolean.FALSE);
                            Handler handlerX32 = chatCleanStorageActivity4.X3();
                            final ChatCleanStorageActivity chatCleanStorageActivity6 = chatCleanStorageActivity4;
                            handlerX32.postDelayed(new Runnable() { // from class: X.05kB
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, chatCleanStorageActivity6, "删除失败，请重试", null, null, 0, false, null, false, 252, null);
                                }
                            }, 500L);
                            return Unit.INSTANCE;
                        }
                    };
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(currentType, "currentType");
                    IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doCleanStorage containsAttachment ");
                    sb.append(z2);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (z2) {
                        Task.callInBackground(new ACallableS45S0300000_2(list, c580650MjE, currentType, 1)).continueWith(new AContinuationS181S0300000_2(list, function1, function12, 0), Task.UI_THREAD_EXECUTOR);
                    } else {
                        final List<C1433305cW> list3 = list;
                        Task.callInBackground(new Callable() { // from class: X.05kF
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                List<C1433305cW> list4 = list3;
                                C580650MjE c580650MjE2 = c580650MjE;
                                for (C1433305cW c1433305cW : list4) {
                                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1433305cW.LIZ);
                                    ALambdaS991S0100000_2 aLambdaS991S0100000_2 = new ALambdaS991S0100000_2(c1433305cW, 2);
                                    c580650MjE2.getClass();
                                    C580650MjE.LIZLLL(conversationLJII, aLambdaS991S0100000_2);
                                    c1433305cW.LJI = 0L;
                                }
                                List<C1433305cW> list5 = list3;
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                                Iterator<T> it = list5.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C1725910uuA) it.next()).LIZ);
                                }
                                InterfaceC1481305kG interfaceC1481305kGLJIIZILJ = C1723450uqC.LIZ().LJIIZILJ();
                                final List<C1433305cW> list6 = list3;
                                final C580650MjE c580650MjE3 = c580650MjE;
                                final AttachmentType attachmentType2 = currentType;
                                final Function1<List<C1433305cW>, Unit> function13 = function1;
                                final Function1<Exception, Unit> function14 = function12;
                                ((IMDiskCleanOrRestore) interfaceC1481305kGLJIIZILJ).g3(new IRequestListener<List<? extends String>>() { // from class: X.05kH
                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final void onFailure(IMError iMError) {
                                        Integer numValueOf;
                                        if (iMError != null) {
                                            numValueOf = Integer.valueOf(iMError.getCode());
                                        } else {
                                            numValueOf = null;
                                        }
                                        function14.invoke(new Exception(String.valueOf(numValueOf)));
                                    }

                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final void onSuccess(List<? extends String> list7) {
                                        List<C1433305cW> list8 = list6;
                                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
                                        Iterator<T> it2 = list8.iterator();
                                        while (it2.hasNext()) {
                                            arrayList2.add(((C1725910uuA) it2.next()).LIZ);
                                        }
                                        Task taskCallInBackground = Task.callInBackground(new ACallableS45S0300000_2(c580650MjE3, CollectionsKt___CollectionsKt.toHashSet(arrayList2), attachmentType2, 0));
                                        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
                                        Intrinsics.checkNotNullExpressionValue(taskCallInBackground.continueWith(new AContinuationS296S0200000_2(function13, c580650MjE3, 2), Task.UI_THREAD_EXECUTOR), "continueWith(...)");
                                    }
                                }, arrayList, false);
                                return Unit.INSTANCE;
                            }
                        }).continueWith(new Continuation() { // from class: X.02hd
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                if (task.isFaulted() && task.getError() != null) {
                                    Function1<Exception, Unit> function13 = function12;
                                    Exception error = task.getError();
                                    Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
                                    function13.invoke(error);
                                }
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((AIDoubleHalfDialog) aLambdaS939S0100000_2.l0).removeAiDoubleFromGroup();
        AIDoubleHalfDialog.mobGroupAiRoleManage$default((AIDoubleHalfDialog) aLambdaS939S0100000_2.l0, "remove_confirm", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        C06O3<C06O6> c06o3Nm;
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        C052M c052mLIZ = C1623650sFE.LIZ();
        if (c052mLIZ != null && (c06o3Nm = c052mLIZ.nm()) != null) {
            c06o3Nm.LJJIII((LiveAnchorTeleprompterView) aLambdaS939S0100000_2.l0, 0, AFLambdaS298S0000000_2.get$arr$(20));
        }
        ((LiveAnchorTeleprompterView) aLambdaS939S0100000_2.l0).LIZIZ("single");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iLIZ = ((FoldGuideAdapter) aLambdaS939S0100000_2.l0).a.get(((Number) obj2).intValue()).LIZ();
        FoldGuideAdapter foldGuideAdapter = (FoldGuideAdapter) aLambdaS939S0100000_2.l0;
        if (zBooleanValue) {
            foldGuideAdapter.b.add(Integer.valueOf(iLIZ));
        } else {
            foldGuideAdapter.b.remove(Integer.valueOf(iLIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C2283181EIf c2283181EIf = (C2283181EIf) aLambdaS939S0100000_2.l0;
        c2283181EIf.getClass();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(c2283181EIf), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ProfileProtectedNicknameEditFragment$submitChange$1(c2283181EIf, null), 2, null);
        C1356305Ck.LIZ("accept");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DmtStatusView) ((AuthAppListFragment) aLambdaS939S0100000_2.l0)._$_findCachedViewById(R.id.uje)).showError();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        TextView desc = (TextView) obj;
        TextView button = (TextView) obj2;
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(button, "button");
        desc.setText(R.string.__res_0x7f11b489);
        button.setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2((AbstractSearchViewContainer) aLambdaS939S0100000_2.l0, 4077));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        TeenModeEnterOptService.INSTANCE.setUmbrellaNeedShown(true);
        ((FragmentActivity) aLambdaS939S0100000_2.l0).finish();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_content_landing_page_skip", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.teen.profile.intro.TeenNewUserIntroAgeFragment", "com.ss.android.ugc.aweme.teen.profile.intro.TeenNewUserIntroAgeFragment$initView$4$1$1", "invoke", "(Landroid/content/DialogInterface;I)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        TextView desc = (TextView) obj2;
        Intrinsics.checkNotNullParameter((TextView) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(desc, "desc");
        desc.setText(((ViewGroup) aLambdaS939S0100000_2.l0).getContext().getText(R.string.__res_0x7f1135eb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        UserCenterDebugFragment userCenterDebugFragment = (UserCenterDebugFragment) aLambdaS939S0100000_2.l0;
        userCenterDebugFragment.getClass();
        userCenterDebugFragment.vV(AFLambdaS354S0000000_2.get$arr$(177));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        ((UserCenterDebugFragment) aLambdaS939S0100000_2.l0).vV(AFLambdaS354S0000000_2.get$arr$(178));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        ((UserCenterDebugFragment) aLambdaS939S0100000_2.l0).vV(AFLambdaS354S0000000_2.get$arr$(179));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        ((UserCenterDebugFragment) aLambdaS939S0100000_2.l0).getClass();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UserCenterDebugFragment$deleteDB$1(null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BaseListFragment.RV(((WatchLaterListActivity) aLambdaS939S0100000_2.l0).j4(), 2, false, AFLambdaS354S0000000_2.get$arr$(183), 2);
        EventBusWrapper.post(new C1456505gG(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        BaseAdapter baseAdapter;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Task.callInBackground(new Callable() { // from class: X.0iIw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.addAll(OfflineActiveDownloadManager.LIZLLL);
                linkedHashSet.addAll(OfflineActiveDownloadManager.LIZJ);
                linkedHashSet.addAll(OfflineActiveDownloadManager.LJ);
                OfflineReportEvent.LJIIL(linkedHashSet);
                OfflineActiveDownloadManager.LJJIII(true);
                Iterator it = ((ArrayList) OfflineActiveDownloadManager.LJIIZILJ()).iterator();
                while (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    if (OfflineActiveDownloadManager.LJ.contains(aweme)) {
                        OfflineActiveDownloadManager.LJJIIJ(OfflineActiveDownloadManager.LIZ, aweme, true, false, 4);
                    }
                }
                OfflineActiveDownloadManager.LJ.clear();
                return Unit.INSTANCE;
            }
        });
        RecyclerView recyclerViewUV = ((DownloadedFragment) aLambdaS939S0100000_2.l0).uV();
        RecyclerView.Adapter adapter = null;
        if (recyclerViewUV != null) {
            adapter = recyclerViewUV.getAdapter();
        }
        if ((adapter instanceof DownloadedAdapter) && (baseAdapter = (BaseAdapter) adapter) != null) {
            baseAdapter.clearData();
        }
        ((LinkedHashMap) ((DownloadedFragment) aLambdaS939S0100000_2.l0).l).clear();
        ((ArrayList) ((DownloadedFragment) aLambdaS939S0100000_2.l0).f9810m).clear();
        DownloadedFragment downloadedFragment = (DownloadedFragment) aLambdaS939S0100000_2.l0;
        downloadedFragment.n = false;
        TextView textViewWV = downloadedFragment.wV();
        if (textViewWV != null) {
            ViewExtensionsKt.makeGone(textViewWV);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        Context context;
        Context applicationContext;
        C1262904q8 c1262904q8 = (C1262904q8) obj;
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        Pair<Boolean, String> value = ((DanmakuPermissionPanel) aLambdaS939S0100000_2.l0).isForbiddenSetState.getValue();
        boolean zBooleanValue = value.getFirst().booleanValue();
        String second = value.getSecond();
        if (zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开启防暴工具，toast=");
            sb.append(second);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            if (second != null && (!StringsKt__StringsKt.isBlank(second)) && (context = ((DanmakuPermissionPanel) aLambdaS939S0100000_2.l0).getContext()) != null && (applicationContext = context.getApplicationContext()) != null) {
                DuxToast.showText(applicationContext, second);
            }
        } else if (c1262904q8 != null) {
            DanmakuPermissionPanel danmakuPermissionPanel = (DanmakuPermissionPanel) aLambdaS939S0100000_2.l0;
            danmakuPermissionPanel.requestPermissionChanged(c1262904q8.LIZ);
            danmakuPermissionPanel.mobPermissionSet(c1262904q8.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        Disposable disposableSubscribe;
        C06O3<C06O6> c06o3Nm;
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        C052M c052mLIZ = C1623650sFE.LIZ();
        if (c052mLIZ != null && (c06o3Nm = c052mLIZ.nm()) != null) {
            c06o3Nm.LJJIII((LiveAnchorTeleprompterView) aLambdaS939S0100000_2.l0, 0, AFLambdaS298S0000000_2.get$arr$(21));
        }
        LiveAnchorTeleprompterView liveAnchorTeleprompterView = (LiveAnchorTeleprompterView) aLambdaS939S0100000_2.l0;
        Observable observableLJ = RxUtilKt.LJ(((DraggableComponentApi) LiveClient.get().getService(DraggableComponentApi.class)).closeEcomAnchorTeleprompter(0));
        if (observableLJ != null) {
            disposableSubscribe = observableLJ.subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(17), 8), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(18), 8));
        } else {
            disposableSubscribe = null;
        }
        liveAnchorTeleprompterView.g = disposableSubscribe;
        ((LiveAnchorTeleprompterView) aLambdaS939S0100000_2.l0).LIZIZ("all");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List data = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!CollectionUtils.isEmpty(data)) {
            ((DmtStatusView) ((AuthAppListFragment) aLambdaS939S0100000_2.l0)._$_findCachedViewById(R.id.uje)).reset();
            ((AuthAppListFragment) aLambdaS939S0100000_2.l0)._$_findCachedViewById(R.id._1p__res_0x7f0ab452).setVisibility(0);
        }
        ListListener.withState((JediViewModel) ((AuthAppListFragment) aLambdaS939S0100000_2.l0).e.getValue(), new ALambdaS886S0100000_2((AuthAppListFragment) aLambdaS939S0100000_2.l0, 341));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        if (iIntValue != 0) {
            boolean z = true;
            if (iIntValue == 1) {
                AnonymousClass0587 anonymousClass0587 = ((ViewOnClickListenerC820510W0o) aLambdaS939S0100000_2.l0).e;
                Iterator<String> it = anonymousClass0587.a.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it.next(), str)) {
                        if (i >= 0) {
                            anonymousClass0587.a.remove(i);
                            anonymousClass0587.notifyItemRemoved(i);
                            anonymousClass0587.notifyDataSetChanged();
                        }
                    } else {
                        i++;
                    }
                }
                ViewOnClickListenerC820510W0o viewOnClickListenerC820510W0o = (ViewOnClickListenerC820510W0o) aLambdaS939S0100000_2.l0;
                int basicItemCount = viewOnClickListenerC820510W0o.e.getBasicItemCount();
                int i2 = AnonymousClass0587.c;
                if (basicItemCount >= AnonymousClass0587.c) {
                    z = false;
                }
                viewOnClickListenerC820510W0o.uV(z);
            }
        } else {
            Context contextRequireContext = ((ViewOnClickListenerC820510W0o) aLambdaS939S0100000_2.l0).requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            EditChatBlockWordsDialog editChatBlockWordsDialog = new EditChatBlockWordsDialog(contextRequireContext);
            ViewOnClickListenerC820510W0o viewOnClickListenerC820510W0o2 = (ViewOnClickListenerC820510W0o) aLambdaS939S0100000_2.l0;
            editChatBlockWordsDialog.setCurrentWords(CollectionsKt___CollectionsKt.toList(viewOnClickListenerC820510W0o2.e.a));
            editChatBlockWordsDialog.setOnWordSubmittedListener(new ALambdaS886S0100000_2(viewOnClickListenerC820510W0o2, 342));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(editChatBlockWordsDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        final FragmentActivity activity = ((UserCenterDebugFragment) aLambdaS939S0100000_2.l0).getActivity();
        if (activity != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
            duxAlertDialogBuilder.message("longMessage");
            duxAlertDialogBuilder.title("titleText");
            duxAlertDialogBuilder.body(new StyleController() { // from class: X.05NX
                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToDialog(DuxAlertDialog dialog2) {
                    Intrinsics.checkNotNullParameter(dialog2, "dialog");
                }

                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToParent(Context context, FrameLayout parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d0b7c, parent, true);
                    EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lxk);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3c2_res_0x7f0abed2), new ACListenerS40S0100000_2(editText, 4360));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3c1_res_0x7f0abed1), new ACListenerS40S0100000_2(editText, 4361));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1mt_res_0x7f0ab3c4), new ACListenerS40S0100000_2(editText, 4362));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1ms_res_0x7f0ab3c3), new ACListenerS40S0100000_2(editText, 4363));
                }
            });
            duxAlertDialogBuilder.negativeButton("取消", AFLambdaS415S0000000_2.get$arr$(44));
            duxAlertDialogBuilder.positiveButton("关闭", AFLambdaS415S0000000_2.get$arr$(45));
            duxAlertDialogBuilder.show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        Set<String> setKl1;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        WatchLaterDataFlow watchLaterDataFlow = ((BasePanelFragment) ((WatchLaterFinishedActivity) aLambdaS939S0100000_2.l0).c.getValue()).getWatchLaterDataFlow();
        if (watchLaterDataFlow != null && (setKl1 = watchLaterDataFlow.kl1()) != null) {
            setKl1.clear();
        }
        BaseListFragment.RV((BaseListFragment) ((WatchLaterFinishedActivity) aLambdaS939S0100000_2.l0).c.getValue(), 1, false, AFLambdaS354S0000000_2.get$arr$(180), 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((WatchLaterListActivity) aLambdaS939S0100000_2.l0).d4().startLoading();
        BaseListFragment.RV(((WatchLaterListActivity) aLambdaS939S0100000_2.l0).j4(), 1, false, new ALambdaS886S0100000_2((WatchLaterListActivity) aLambdaS939S0100000_2.l0, 419), 2);
        ((WatchLaterListActivity) aLambdaS939S0100000_2.l0).a4().c.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        BaseListFragment baseListFragment;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((C1499105n8) ((WatchLaterListFragmentDelegateJX) aLambdaS939S0100000_2.l0).d.getValue()).k.clear();
        Fragment fragmentVV = ((WatchLaterListFragmentDelegateJX) aLambdaS939S0100000_2.l0).vV();
        if (fragmentVV instanceof BaseListFragment) {
            baseListFragment = (BaseListFragment) fragmentVV;
        } else {
            baseListFragment = null;
        }
        if (baseListFragment != null) {
            BaseListFragment.RV(baseListFragment, 2, false, AFLambdaS354S0000000_2.get$arr$(184), 2);
        }
        WatchLaterDataFlow watchLaterDataFlow = ((WatchLaterListFragmentDelegateJX) aLambdaS939S0100000_2.l0).getShareVM().a;
        if (watchLaterDataFlow != null) {
            watchLaterDataFlow.gl1(new ArrayList(), false, false);
        }
        EventBusWrapper.post(new C1456505gG(2));
        WatchLaterListFragmentDelegateJX watchLaterListFragmentDelegateJX = (WatchLaterListFragmentDelegateJX) aLambdaS939S0100000_2.l0;
        watchLaterListFragmentDelegateJX.p = 0;
        watchLaterListFragmentDelegateJX.q.clear();
        ((WatchLaterListFragmentDelegateJX) aLambdaS939S0100000_2.l0).r.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        boolean z;
        Intrinsics.checkNotNullParameter((NetworkState) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((NetworkState) obj2, "<unused var>");
        AutoRetryManager autoRetryManager = (AutoRetryManager) aLambdaS939S0100000_2.l0;
        if (autoRetryManager.LIZJ) {
            C1476405jT.LIZIZ.getClass();
            NetworkState networkState = NetworkState.UNKNOWN;
            NetworkState networkState2 = NetworkState.AVAILABLE;
            if (networkState == networkState2 && autoRetryManager.LIZ.invoke().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                autoRetryManager.LIZJ = false;
                Function2<NetworkState, NetworkState, Unit> observer = autoRetryManager.LIZLLL;
                Intrinsics.checkNotNullParameter(observer, "observer");
                autoRetryManager.LIZIZ.invoke();
            } else if (networkState != networkState2 && !autoRetryManager.LIZJ) {
                autoRetryManager.LIZJ = true;
                Function2<NetworkState, NetworkState, Unit> observer2 = autoRetryManager.LIZLLL;
                Intrinsics.checkNotNullParameter(observer2, "observer");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogFragment subscriptionMoreDialog;
        SubscriptionCardUIModel subscriptionCardUIModelLLLLLZ;
        SubscriptionCardUIModel model = (SubscriptionCardUIModel) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(model, "model");
        long cardId = model.getRawServerData().getCardId();
        C1497605mt c1497605mt = ((SubscriptionMessageBoxFragment) aLambdaS939S0100000_2.l0).f;
        String secUid = null;
        if (c1497605mt != null && (subscriptionCardUIModelLLLLLZ = c1497605mt.LLLLLZ(cardId)) != null) {
            secUid = subscriptionCardUIModelLLLLLZ.getSecUid();
        }
        C1866710yZG.LJFF("card_action_sheet_show", C1498005mx.LIZIZ(model, iIntValue));
        C1498105my c1498105my = SubscriptionMoreDialog.Companion;
        FragmentActivity activity = ((SubscriptionMessageBoxFragment) aLambdaS939S0100000_2.l0).getActivity();
        c1498105my.getClass();
        if (activity != null) {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("more_item");
            if (!(fragmentFindFragmentByTag instanceof DialogFragment) || (subscriptionMoreDialog = (DialogFragment) fragmentFindFragmentByTag) == null) {
                subscriptionMoreDialog = new SubscriptionMoreDialog();
            }
            if (!subscriptionMoreDialog.isAdded()) {
                Bundle bundle = new Bundle();
                bundle.putLong("key_data_model", cardId);
                if (secUid == null) {
                    secUid = "";
                }
                bundle.putString("key_sec_uid", secUid);
                subscriptionMoreDialog.setArguments(bundle);
                subscriptionMoreDialog.show(activity.getSupportFragmentManager(), "more");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((WatchLaterListActivity) aLambdaS939S0100000_2.l0).n4().startLoading();
        if (!((WatchLaterListActivity) aLambdaS939S0100000_2.l0).c4().isChecked() && !Intrinsics.areEqual(((WatchLaterListActivity) aLambdaS939S0100000_2.l0).a4().d.getValue(), Boolean.TRUE)) {
            BaseListFragment.RV(((WatchLaterListActivity) aLambdaS939S0100000_2.l0).j4(), 0, false, new ALambdaS886S0100000_2((WatchLaterListActivity) aLambdaS939S0100000_2.l0, 418), 2);
            ((WatchLaterListActivity) aLambdaS939S0100000_2.l0).a4().c.setValue(Boolean.FALSE);
        } else {
            BaseListFragment.RV(((WatchLaterListActivity) aLambdaS939S0100000_2.l0).j4(), 2, false, new ALambdaS886S0100000_2((WatchLaterListActivity) aLambdaS939S0100000_2.l0, 417), 2);
            ((WatchLaterListActivity) aLambdaS939S0100000_2.l0).a4().c.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        ArrayList arrayList;
        Bitmap bitmapLIZ;
        Drawable colorDrawable = (Drawable) obj2;
        Object tag = ((View) aLambdaS939S0100000_2.l0).getTag(R.id.u8t);
        if (tag instanceof ArrayList) {
            arrayList = (ArrayList) tag;
        } else {
            arrayList = null;
        }
        int width = (((View) aLambdaS939S0100000_2.l0).getWidth() - ((View) aLambdaS939S0100000_2.l0).getPaddingLeft()) - ((View) aLambdaS939S0100000_2.l0).getPaddingRight();
        int height = (((View) aLambdaS939S0100000_2.l0).getHeight() - ((View) aLambdaS939S0100000_2.l0).getPaddingTop()) - ((View) aLambdaS939S0100000_2.l0).getPaddingBottom();
        if (width > 0 && height > 0) {
            if (colorDrawable == null) {
                colorDrawable = new ColorDrawable(0);
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                DynamicDialogFragment.Companion.getClass();
                bitmapLIZ = C1104404Dn.LIZ(colorDrawable, width, height, arrayList, DynamicDialogFragment.renderScale);
            } else {
                bitmapLIZ = C1104404Dn.LIZ(colorDrawable, width, height, new ArrayList(), 0.0f);
            }
            ((AppCompatImageView) ((View) aLambdaS939S0100000_2.l0)).setImageBitmap(bitmapLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS939S0100000_2 aLambdaS939S0100000_2, Object obj, Object obj2) {
        final DmtSettingSwitch dmtSettingSwitch;
        String curUserId;
        List<T> list;
        C10GY c10gy = (C10GY) obj;
        int iIntValue = ((Number) obj2).intValue();
        final CollectFolderListPermissionSettingFragment collectFolderListPermissionSettingFragment = (CollectFolderListPermissionSettingFragment) aLambdaS939S0100000_2.l0;
        C1340070krq c1340070krq = null;
        if (c10gy != null) {
            dmtSettingSwitch = c10gy.r;
        } else {
            dmtSettingSwitch = null;
        }
        collectFolderListPermissionSettingFragment.getClass();
        if (dmtSettingSwitch != null && iIntValue == 0) {
            C1340070krq c1340070krq2 = collectFolderListPermissionSettingFragment.L;
            if (c1340070krq2 instanceof C1340070krq) {
                c1340070krq = c1340070krq2;
            }
            if (c1340070krq == null || (list = c1340070krq.mItems) == 0 || list.size() >= 0) {
                Lazy lazy = ProfileCollectOpenPopUtil.LIZ;
                String curUserId2 = AccountProxyService.get().userService().getCurUserId();
                String str = "";
                if (curUserId2 == null) {
                    curUserId2 = "";
                }
                if (!TextUtils.isEmpty(curUserId2)) {
                    Keva keva = (Keva) ProfileCollectOpenPopUtil.LIZ.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("should_show_");
                    sb.append(curUserId2);
                    if (keva.getBoolean(StringBuilderCache.release(sb), true)) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) collectFolderListPermissionSettingFragment.f9755O.getValue(), R.id._2pn_res_0x7f0aba83)).setText("点击设置权限");
                        final PopupWindow popupWindow = new PopupWindow((View) collectFolderListPermissionSettingFragment.f9755O.getValue(), -2, -2);
                        collectFolderListPermissionSettingFragment.N = new WeakReference<>(popupWindow);
                        final int[] iArr = new int[2];
                        TimonTransmit.android_view_View_post(dmtSettingSwitch, new Runnable() { // from class: X.05p2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(dmtSettingSwitch, iArr);
                                int screenWidth = (UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) - iArr[0]) + UnitUtils.dp2px(3.0d);
                                int height = iArr[1] + ((dmtSettingSwitch.getHeight() - UnitUtils.dp2px(43.0d)) / 2);
                                popupWindow.setAnimationStyle(R.style.__res_0x7f12090f);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, dmtSettingSwitch, 53, screenWidth, height);
                            }
                        });
                        IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
                        if (iAccountUserServiceUserService != null && (curUserId = iAccountUserServiceUserService.getCurUserId()) != null) {
                            str = curUserId;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            Keva keva2 = (Keva) ProfileCollectOpenPopUtil.LIZ.getValue();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("should_show_");
                            sb2.append(str);
                            keva2.storeBoolean(StringBuilderCache.release(sb2), false);
                        }
                        View view = (View) collectFolderListPermissionSettingFragment.f9755O.getValue();
                        if (view != null) {
                            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.05ps
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    collectFolderListPermissionSettingFragment.WV();
                                }
                            }, PageSessionHandleDelay.DEFAULT);
                        }
                        View view2 = (View) collectFolderListPermissionSettingFragment.f9755O.getValue();
                        if (view2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(collectFolderListPermissionSettingFragment, 2020));
                        }
                        RecyclerView recyclerView = collectFolderListPermissionSettingFragment.l;
                        if (recyclerView != null) {
                            recyclerView.addOnScrollListener(new ASListenerS0S0100000_2(collectFolderListPermissionSettingFragment, 2));
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
