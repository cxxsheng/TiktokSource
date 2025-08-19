package com.ss.android.ugc.aweme.privacy;

import X.AnonymousClass1164;
import X.C0SIU;
import X.C0TDA;
import X.C0TFA;
import X.C0WV9;
import X.C0XNL;
import X.C1068980dob;
import X.C1086670eH8;
import X.C118W;
import X.C1316330kFY;
import X.C1316340kFZ;
import X.C1340590ksg;
import X.C1354830lFe;
import X.C1778170wGS;
import X.C19362310iI;
import X.C19391710n2;
import X.C194921117s;
import X.C19512111Fk;
import X.C19920812qB;
import X.C19920912qC;
import X.C1DA0;
import X.C1DA1;
import X.C1DA9;
import X.C1DB3;
import X.C1DB4;
import X.C1DBB;
import X.C1DBC;
import X.C1DBH;
import X.C1DBT;
import X.C1DBY;
import X.C1DE0;
import X.C21629519e6;
import X.C21692119oC;
import X.C2255511D9u;
import X.C2255521D9v;
import X.C2255531D9w;
import X.C2255541D9x;
import X.C2255641DAh;
import X.C2255651DAi;
import X.C2255861DBd;
import X.C2256591DDy;
import X.C244700qI;
import X.C3301019s;
import X.C410370FwG;
import X.C518800KGd;
import X.C530450KkS;
import X.C747690TEm;
import X.InterfaceC1774060w9p;
import X.InterfaceC2255841DBb;
import X.InterfaceC2256521DDr;
import X.InterfaceC748680TIh;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS552S0100000_28;
import Y.ACListenerS567S0100000_48;
import Y.AConsumerS92S0100000_4;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS461S0100000_28;
import Y.AObjectS183S0100000_48;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FriendsDailyAfterPublishDontSharePanelSubtitle;
import com.ss.android.ugc.aweme.experiment.FriendsDailyPublishPageSupportPermissionDialogSubtitle;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.utils.AdAuthManageHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApi;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApiManager;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectDialog;
import com.ss.android.ugc.aweme.privacy.exp.PermissionPanelItemConfigExperiment;
import com.ss.android.ugc.aweme.privacy.exp.PrivacyUserSelectListOptDowngrade;
import com.ss.android.ugc.aweme.privacy.experminent.MatePermissionPanelSettings;
import com.ss.android.ugc.aweme.privacy.experminent.PermissionPanelPCEntranceExperiment;
import com.ss.android.ugc.aweme.privacy.experminent.SimpleSocialPermissionIcon;
import com.ss.android.ugc.aweme.privacy.experminent.XgPrivacyAwemeWhiteSettings;
import com.ss.android.ugc.aweme.privacy.experminent.XgPrivacyChangeWhenDyNonPublicSettings;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.privacy.model.DataSourceType;
import com.ss.android.ugc.aweme.privacy.model.LastSelectInfo;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.privacy.model.PrivacyConstants;
import com.ss.android.ugc.aweme.privacy.model.SortSource;
import com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack;
import com.ss.android.ugc.aweme.privacy.permissions.WhoCanSeeStoryComponent;
import com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import com.ss.android.ugc.aweme.privacy.story.data.MateDowngradeDataSource;
import com.ss.android.ugc.aweme.privacy.view.NewPermissionSettingItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishShootWayExp;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyMateBeforePublishDontSharePanelSubtitle;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyMatePermissionPanelDontSharePageTitle;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.CommentPermissionInfo;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS13S0002000_48;
import kotlin.jvm.internal.ALambdaS13S0120000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class PublishPermissionDialog extends BottomSheetDialogFragment implements InterfaceC748680TIh, View.OnClickListener, InterfaceC2256521DDr {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2255651DAi Companion;
    public static C2255641DAh allParam;
    public static Disposable shieldDisposable;
    public static long showTime;
    public Function0<Boolean> blockPermissionChangeAction;
    public CloseFriendsCountModel closeFriendsCountModel;
    public boolean closeFriendsPermissionChanged;
    public boolean dontSharePermissionChanged;
    public Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> initAdvancedSettingsAction;
    public boolean isAdAweme;
    public boolean isUseMateIsolatePanelMode;
    public Aweme mAweme;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public boolean mCallDismiss;
    public boolean mCanShowXGPermissionSettings;
    public View mContentView;
    public int mInitPermission;
    public int mSelectedPermission;
    public C1DB3 matePanel;
    public DialogInterface.OnDismissListener onDismissListener;
    public Function1<? super C747690TEm, Unit> onPermissionSetListener;
    public NewPermissionSettingItem permissionItemDontShare;
    public NewPermissionSettingItem permissionItemExclude;
    public NewPermissionSettingItem permissionItemFriend;
    public NewPermissionSettingItem permissionItemPartSee;
    public NewPermissionSettingItem permissionItemPublic;
    public ViewGroup permissionItemsContainer;
    public boolean showTopBarExperiment;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int mSelectedXGPermission = -1;
    public int mInitXGPermission = -1;
    public final Lazy mEnterFrom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 621));
    public final Lazy fromSocialCamera$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 563));
    public final Lazy mEnterFromString$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 567));
    public final Lazy mHidePrivateItem$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 568));
    public final Lazy mIsPaidToWatch$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 569));
    public final Lazy pitayaAwemeId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 571));
    public final Lazy shootWay$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 572));
    public final Lazy isFromNotes$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 565));
    public final Lazy showPanelPermissionTitle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 573));
    public final Lazy hasScheduledPublish$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 564));
    public final List<User> mInitUserList = new ArrayList();
    public final List<User> mSelectedUserList = new ArrayList();
    public final List<User> mInitPartSeeUserList = new ArrayList();
    public final List<User> mPartSeeSelectUserList = new ArrayList();
    public final List<String> mInitDontShareUidList = new ArrayList();
    public List<String> mDontShareSelectUidList = new ArrayList();
    public List<String> mRelationUidList = new ArrayList();
    public final Lazy mAwemeId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 566));
    public final Lazy mIsGlobalHideSearch$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 418));
    public final C1DBB permissionItemPrivate$delegate = oldItemCompatDelegate("private");
    public final C1DBB permissionItemCloseFriends$delegate = oldItemCompatDelegate("closeFriends");
    public final C1DBB permissionItemMate$delegate = oldItemCompatDelegate("mate");
    public final C1DBB permissionItemMateNotShare$delegate = oldItemCompatDelegate("matedontShare");
    public Map<String, View> permissionItemsMap = new LinkedHashMap();
    public final Lazy needRequestCloseFriendsData$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 419));
    public final List<List<String>> afterPublishPermissionItemConfig = CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"public", "friends", "closeFriends", "private", "dontShare"}));
    public final List<List<String>> afterScheduledPublishPermissionItemConfig = CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"public", "friends", "private"}));
    public final Lazy afterPublishNewStoryFriendPermissionItemConfig$delegate = LazyKt__LazyJVMKt.lazy((PublishPermissionDialog$afterPublishNewStoryFriendPermissionItemConfig$2) new Function0<List<? extends List<? extends String>>>() { // from class: com.ss.android.ugc.aweme.privacy.PublishPermissionDialog$afterPublishNewStoryFriendPermissionItemConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends List<? extends String>> invoke() {
            return CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"friends", "closeFriends", "private", "dontShare"}));
        }
    });
    public final Lazy afterPublishNewStoryMatePermissionItemConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(482));
    public final Lazy mViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 570));
    public int partSeeNum = -1;

    private final int getAllowRecommend() {
        return 0;
    }

    public static /* synthetic */ void getMInitPermission$annotations() {
    }

    public static /* synthetic */ void getMSelectedPermission$annotations() {
    }

    @JvmStatic
    public static final InterfaceC748680TIh show(FragmentManager fragmentManager, C2255641DAh c2255641DAh, Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3, Function1<? super C747690TEm, Unit> function1) {
        Companion.getClass();
        return C2255651DAi.LIZ(fragmentManager, c2255641DAh, function3, function1);
    }

    public final int getNearbyPermission(int i) {
        return (i == 1 || i == 2 || i == 163) ? 0 : 1;
    }

    public final boolean isNeedSetPrivacy(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_privacy_PublishPermissionDialog_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_privacy_PublishPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void initPermissionStateAtMatePanel() {
        resetSelectPermissionItems();
    }

    public final Function1<C747690TEm, Unit> getOnPermissionSetListener() {
        return this.onPermissionSetListener;
    }

    public final boolean isUseMateIsolatePanel() {
        return this.isUseMateIsolatePanelMode;
    }

    public final void startPartSeeActivity() {
        startPartSeeSelectPanel();
    }

    private final boolean isMatePermissionExperimentEnable() {
        return C19362310iI.LIZIZ.LJIIIIZZ();
    }

    private final boolean isMoment() {
        return C21629519e6.LJIJI(this.mAweme);
    }

    private final boolean isNewStory() {
        return C21629519e6.LJJJZ(this.mAweme);
    }

    private final boolean needRemember() {
        return isPublishScene();
    }

    private final boolean useMomentPermissionStatus() {
        return isMoment();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final int getDontShareNum() {
        return this.mDontShareSelectUidList.size();
    }

    public final int getLocalCloseFriendsNumber() {
        return CloseFriendsDataCompactService.INSTANCE.LIZ();
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        if (this.showTopBarExperiment) {
            return false;
        }
        return true;
    }

    private final void doSthAtBothPanel() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ss.android.ugc.aweme.privacy.PublishPermissionDialog.doSthAtBothPanel.1

                @DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog$doSthAtBothPanel$1$1", f = "PublishPermissionDialog.kt", i = {}, l = {1837}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.privacy.PublishPermissionDialog$doSthAtBothPanel$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes45.dex */
                public static final class C03421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ PublishPermissionDialog this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03421(PublishPermissionDialog publishPermissionDialog, Continuation<? super C03421> continuation) {
                        super(2, continuation);
                        this.this$0 = publishPermissionDialog;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C03421(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            this.label = 1;
                            if (DelayKt.delay(10L, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        this.this$0.handleSelection("back_pressed");
                        return Unit.INSTANCE;
                    }
                }

                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    String str;
                    C2255641DAh c2255641DAh = PublishPermissionDialog.allParam;
                    if (c2255641DAh != null) {
                        str = c2255641DAh.LJIIIZ;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, "video_edit_page")) {
                        if (i != 4 || keyEvent.getAction() != 1) {
                            return false;
                        }
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new C03421(PublishPermissionDialog.this, null), 2, null);
                        return true;
                    }
                    if (i == 4) {
                        PublishPermissionDialog.this.handleSelection("back_pressed");
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    private final List<List<String>> getAfterPublishNewStoryFriendPermissionItemConfig() {
        return (List) this.afterPublishNewStoryFriendPermissionItemConfig$delegate.getValue();
    }

    private final List<List<String>> getAfterPublishNewStoryMatePermissionItemConfig() {
        return (List) this.afterPublishNewStoryMatePermissionItemConfig$delegate.getValue();
    }

    private final boolean getBanDismissAfterClick() {
        C2255641DAh c2255641DAh = allParam;
        if (c2255641DAh == null || !c2255641DAh.LJJII) {
            return false;
        }
        return true;
    }

    private final boolean getCanShowAdvanceItem() {
        if (!isShowAdvanceSettingsForEdit() && !isShowAdvanceSettingsForConsumer()) {
            return false;
        }
        return true;
    }

    private final boolean getFromSocialCamera() {
        return ((Boolean) this.fromSocialCamera$delegate.getValue()).booleanValue();
    }

    private final boolean getHasScheduledPublish() {
        return ((Boolean) this.hasScheduledPublish$delegate.getValue()).booleanValue();
    }

    private final int getItemDontSharePermissionValue() {
        if (useMateDontSharePermission()) {
            return 164;
        }
        return 146;
    }

    private final double getLineLeftMargin() {
        if (SimpleSocialPermissionIcon.LIZ()) {
            return 16.0d;
        }
        return 48.0d;
    }

    private final String getMAwemeId() {
        return (String) this.mAwemeId$delegate.getValue();
    }

    private final int getMEnterFrom() {
        return ((Number) this.mEnterFrom$delegate.getValue()).intValue();
    }

    private final String getMEnterFromString() {
        return (String) this.mEnterFromString$delegate.getValue();
    }

    private final boolean getMHidePrivateItem() {
        return ((Boolean) this.mHidePrivateItem$delegate.getValue()).booleanValue();
    }

    private final boolean getMIsGlobalHideSearch() {
        return ((Boolean) this.mIsGlobalHideSearch$delegate.getValue()).booleanValue();
    }

    private final boolean getMIsPaidToWatch() {
        return ((Boolean) this.mIsPaidToWatch$delegate.getValue()).booleanValue();
    }

    private final C518800KGd getMViewModel() {
        return (C518800KGd) this.mViewModel$delegate.getValue();
    }

    private final boolean getNeedRequestCloseFriendsData() {
        return ((Boolean) this.needRequestCloseFriendsData$delegate.getValue()).booleanValue();
    }

    private final NewPermissionSettingItem getPermissionItemMate() {
        return this.permissionItemMate$delegate.LIZ(this, $$delegatedProperties[2]);
    }

    private final NewPermissionSettingItem getPermissionItemPrivate() {
        return this.permissionItemPrivate$delegate.LIZ(this, $$delegatedProperties[0]);
    }

    private final String getPitayaAwemeId() {
        return (String) this.pitayaAwemeId$delegate.getValue();
    }

    private final String getShootWay() {
        return (String) this.shootWay$delegate.getValue();
    }

    private final boolean getShowPanelPermissionTitle() {
        return ((Boolean) this.showPanelPermissionTitle$delegate.getValue()).booleanValue();
    }

    private final void handlePermissionItemPublicClick() {
        this.mSelectedPermission = 0;
        changePermissionItemStatus();
        handleSelection("click_confirm");
        dismissSafely();
    }

    private final boolean isFriendPermissionStatus() {
        int i = this.mInitPermission;
        if (i != 146 && i != 2) {
            return false;
        }
        return true;
    }

    private final boolean isFromMomentCamera() {
        C1778170wGS c1778170wGS;
        C2255641DAh c2255641DAh = allParam;
        if (c2255641DAh == null || (c1778170wGS = c2255641DAh.LJJIII) == null || !c1778170wGS.LIZ) {
            return false;
        }
        return true;
    }

    private final boolean isFromNotes() {
        return ((Boolean) this.isFromNotes$delegate.getValue()).booleanValue();
    }

    private final boolean isMatePermissionStatus() {
        int i = this.mInitPermission;
        if (i != 163 && i != 164) {
            return false;
        }
        return true;
    }

    private final boolean needRequestPartSee() {
        Aweme aweme = this.mAweme;
        if (aweme != null && PrivacyPermissionService.LIZIZ.LJII(aweme)) {
            return true;
        }
        return false;
    }

    public final int getCloseFriendsPermissionStatus() {
        if (useNewPermissionStatus()) {
            return C2255511D9u.LIZIZ.LIZIZ();
        }
        return 5;
    }

    public final User getCurrentUser() {
        return AccountProxyService.userService().getCurUser();
    }

    public final NewPermissionSettingItem getPermissionItemCloseFriends() {
        return this.permissionItemCloseFriends$delegate.LIZ(this, $$delegatedProperties[1]);
    }

    public final NewPermissionSettingItem getPermissionItemMateNotShare() {
        return this.permissionItemMateNotShare$delegate.LIZ(this, $$delegatedProperties[3]);
    }

    public final boolean isPublishScene() {
        if (getMEnterFrom() == 0 || getMEnterFrom() == 1) {
            return true;
        }
        return false;
    }

    private final boolean allowShowXgPermission() {
        if (!AccountProxyService.userService().getCurUser().canChangedXGPermission() || isVideoConsumerScene()) {
            return false;
        }
        return this.mCanShowXGPermissionSettings;
    }

    private final void applyLargeFont() {
        LargeFontModeService.LIZ().textSpecialDipSize((TextView) _$_findCachedViewById(R.id._2_2_res_0x7f0abde2), 15.0f);
    }

    private final void clearExcludeCacheIfNeed() {
        ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZLLL(null);
    }

    private final boolean hideSeeStorySettings() {
        if (isNewStory() && C3301019s.LIZ() && !isPublishScene() && C118W.LIZIZ.LJFF()) {
            return false;
        }
        return true;
    }

    private final void initCloseFriends() {
        if (hasCloseFriendsPermission()) {
            C194921117s.LIZIZ.LJI(this, new ALambdaS932S0100000_48(this, 321));
        }
    }

    private final void initObserver() {
        getMViewModel().a.observe(this, new AObjectS183S0100000_48(this, 61));
    }

    private final void initPartSee() {
        String partSeeNumStr = getPartSeeNumStr();
        NewPermissionSettingItem newPermissionSettingItem = this.permissionItemPartSee;
        if (newPermissionSettingItem != null) {
            int size = this.partSeeNum;
            if (size <= 0) {
                size = this.mInitPartSeeUserList.size();
            }
            NewPermissionSettingItem.L1(newPermissionSettingItem, 4, null, partSeeNumStr, null, Integer.valueOf(size), 8);
        }
    }

    private final boolean isDowngradeMateDontSharePanel() {
        if ((isNewStory() || getFromSocialCamera()) && !C19362310iI.LIZIZ.LJIIIIZZ() && this.mInitPermission == 164) {
            return true;
        }
        return false;
    }

    private final boolean isFunctionSpaceNotEmpty() {
        if (!getCanShowAdvanceItem() && !allowShowXgPermission() && hideSeeStorySettings()) {
            return false;
        }
        return true;
    }

    private final boolean isPublishUseNewPanel() {
        C2255641DAh c2255641DAh;
        if (!isPublishScene() || (c2255641DAh = allParam) == null || !c2255641DAh.LJJI) {
            return false;
        }
        return true;
    }

    private final boolean isShowAdvanceSettingsForEdit() {
        if ((getMEnterFrom() == 1 || getMEnterFrom() == 0) && this.initAdvancedSettingsAction != null) {
            return true;
        }
        return false;
    }

    public final void dismissSafely() {
        try {
            dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.pub14", "dissaf1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void handleAdvancedSettingsItemClick() {
        if (isShowAdvanceSettingsForConsumer()) {
            showConsumerAdvancePanel();
        } else {
            if (!isShowAdvanceSettingsForEdit()) {
                return;
            }
            showEditAdvancePanel();
        }
    }

    public final boolean isVideoConsumerScene() {
        if (getMEnterFrom() != 2 && getMEnterFrom() != 3 && getMEnterFrom() != 4) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Disposable disposable = shieldDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        shieldDisposable = null;
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void openCloseFriendsInviteDialog() {
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = new CloseFriendsInviteDialogConfig("scene_permission_panel", "video_privacy_close_friends_popup");
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        C194921117s.LIZIZ.LJIILLIIL(fragmentManager, "", closeFriendsInviteDialogConfig, new ALambdaS879S0100000_48(this, 421));
    }

    public final boolean useMateDontSharePermission() {
        if (useMatePermissionStatus()) {
            if (!PrivacyPermissionService.LIZIZ.LJJ() || this.mInitPermission == 164) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final Aweme getCurrentAweme() {
        Aweme awemeLIZ;
        C0SIU mainAwemeService;
        if (this.mAweme == null && getMAwemeId() != null) {
            IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
            if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null && (mainAwemeService = iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getMainAwemeService()) != null) {
                awemeLIZ = ((C1340590ksg) mainAwemeService).LIZ(getMAwemeId());
            } else {
                awemeLIZ = null;
            }
            this.mAweme = awemeLIZ;
        }
        return this.mAweme;
    }

    private final boolean hasCloseFriendsPermission() {
        boolean z;
        if (!isUseMateIsolatePanel() && CloseFriendsRelationService.LIZIZ.LIZJ() <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (!PrivacyPermissionService.LIZIZ.isCloseFriends(this.mInitPermission) && (!z || !C194921117s.LIZIZ.isExperimentOn())) {
            return false;
        }
        return true;
    }

    private final void hideItemLeftIcon() {
        if (SimpleSocialPermissionIcon.LIZ()) {
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.nie);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.nma);
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.nun);
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
    }

    private final void initAdvancedSettings() {
        View view_$_findCachedViewById;
        String string;
        if (getCanShowAdvanceItem() && (view_$_findCachedViewById = _$_findCachedViewById(R.id._80_res_0x7f0a05cb)) != null) {
            view_$_findCachedViewById.setVisibility(0);
            Context context = view_$_findCachedViewById.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f116bbf);
            } else {
                string = null;
            }
            view_$_findCachedViewById.setContentDescription(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
        }
    }

    private final void initDontShare() {
        String dontShareNumStr = getDontShareNumStr();
        if (useMateDontSharePermission()) {
            NewPermissionSettingItem permissionItemMateNotShare = getPermissionItemMateNotShare();
            if (permissionItemMateNotShare != null) {
                NewPermissionSettingItem.L1(permissionItemMateNotShare, 164, null, dontShareNumStr, null, Integer.valueOf(this.mDontShareSelectUidList.size()), 8);
                return;
            }
            return;
        }
        NewPermissionSettingItem newPermissionSettingItem = this.permissionItemDontShare;
        if (newPermissionSettingItem == null) {
            return;
        }
        NewPermissionSettingItem.L1(newPermissionSettingItem, 146, null, dontShareNumStr, null, Integer.valueOf(this.mDontShareSelectUidList.size()), 8);
    }

    private final void initExclude() {
        String first = C1068980dob.LIZ(this.mInitUserList.size(), this.mInitUserList).getFirst();
        String second = C1068980dob.LIZ(this.mInitUserList.size(), this.mInitUserList).getSecond();
        NewPermissionSettingItem newPermissionSettingItem = this.permissionItemExclude;
        if (newPermissionSettingItem != null) {
            NewPermissionSettingItem.L1(newPermissionSettingItem, 3, first, second, null, Integer.valueOf(this.mInitUserList.size()), 8);
        }
    }

    private final void initPanelTitle() {
        if (needPanelTitle()) {
            _$_findCachedViewById(R.id.s2c).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.s2b)).setText((String) FriendsDailyPublishPageSupportPermissionDialogSubtitle.LIZ.getValue());
        } else {
            _$_findCachedViewById(R.id.s2c).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.s2b)).setText((CharSequence) null);
        }
    }

    private final void initWhoCanSeeStorySettings() {
        TextView textView;
        if (hideSeeStorySettings()) {
            return;
        }
        View view = getView();
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3be_res_0x7f0abe92);
        } else {
            textView = null;
        }
        WhoCanSeeStoryComponent.LIZIZ(isPublishScene(), new C1354830lFe(textView, _$_findCachedViewById(R.id.y_l_res_0x7f0aa48e)), new ALambdaS879S0100000_48(this, 417));
    }

    private final boolean isMomentUserNewPanel() {
        if (C21629519e6.LJIJI(this.mAweme)) {
            if (!isMatePermissionStatus()) {
                if (C118W.LIZIZ.LJFF() && !isFriendPermissionStatus() && isMatePermissionExperimentEnable()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    private final boolean isNeedShowRetentionDialog() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    private final void mobGuideShow() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "post");
        eventMapBuilderNewBuilder.appendParam("enter_method", "permission_setting");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("manage_on_pc_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "mobGuideShow", "()V", "0");
    }

    private final void requestDontShareAndRelationData() {
        String aid;
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        CommonPanelApiManager.LIZ(aid).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS932S0100000_48(this, 323), 33), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(521), 33));
    }

    private final void setItemContainerMarginWhenHeaderGone() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.permissionItemsContainer;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = UnitUtils.dp2px(12.0d);
        }
        ViewGroup viewGroup2 = this.permissionItemsContainer;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
        }
    }

    private final boolean shouldShowCloseFriendsGuide() {
        if (hasCloseFriendsPermission()) {
            if ((getMEnterFrom() == 0 || getMEnterFrom() == 1) && !getFromSocialCamera() && !isFromMomentCamera()) {
                String str = C19920812qB.LIZIZ;
                return C19920912qC.LIZ().LIZ();
            }
            return false;
        }
        return false;
    }

    private final void showEditAdvancePanel() {
        int height;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.root_view)) != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getHeight();
        } else {
            height = 0;
        }
        Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3 = this.initAdvancedSettingsAction;
        if (function3 != null) {
            function3.invoke(Boolean.TRUE, Integer.valueOf(height), new PopupWindow.OnDismissListener() { // from class: X.0lYU
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    Dialog dialog2 = this.a.getDialog();
                    if (dialog2 != null && dialog2.isShowing()) {
                        this.a.dismissAllowingStateLoss();
                    }
                }
            });
        }
    }

    private final boolean useFriendPermissionStatus() {
        if (isNewStory() || getFromSocialCamera()) {
            if (C118W.LIZIZ.LJFF() && !isFriendPermissionStatus()) {
                if (!isMatePermissionStatus() && !C19362310iI.LIZIZ.LJIIIIZZ()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    private final boolean useNewPermissionStatus() {
        int i;
        Aweme aweme = this.mAweme;
        if ((aweme == null || ((aweme.isFriendPanel != 1 || !isNewStory()) && (i = this.mInitPermission) != 146 && i != 164 && !PrivacyPermissionService.LIZIZ.LJJLIIIJJI(Integer.valueOf(i)))) && !getFromSocialCamera()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewFindViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.mContentView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.klx)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ssz)) != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public final String getDontShareNumStr() {
        if (this.mDontShareSelectUidList.size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mDontShareSelectUidList.size());
            sb.append(" 人");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060123, false, new C1DE0(0.0f, 0.0f, 0.0f, 16.0f), new ALambdaS833S0100000_2(this, 359), false, false, false, false, false, false, 4082);
    }

    public final String getPartSeeNumStr() {
        if (this.partSeeNum > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.partSeeNum);
            sb.append(" 人");
            return StringBuilderCache.release(sb);
        }
        if (!this.mInitPartSeeUserList.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.mInitPartSeeUserList.size());
            sb2.append(" 人");
            return StringBuilderCache.release(sb2);
        }
        return "";
    }

    public final boolean isSpecifiAdType() {
        AwemeCommerceStruct commerceVideoAuthInfo;
        if (this.mAweme == null && getMAwemeId() != null) {
            this.mAweme = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZ(getMAwemeId());
        }
        Aweme aweme = this.mAweme;
        if (aweme == null || (commerceVideoAuthInfo = aweme.getCommerceVideoAuthInfo()) == null || commerceVideoAuthInfo.getAdType() != 1) {
            return false;
        }
        return true;
    }

    public final boolean isTipForPrivacy() {
        AwemeCommerceStruct commerceVideoAuthInfo;
        if (this.mAweme == null && getMAwemeId() != null) {
            this.mAweme = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZ(getMAwemeId());
        }
        Aweme aweme = this.mAweme;
        if (aweme == null || (commerceVideoAuthInfo = aweme.getCommerceVideoAuthInfo()) == null || (commerceVideoAuthInfo.getAdBanMask() & 2) != 2) {
            return false;
        }
        return true;
    }

    public final void mobGuideClick() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "post");
        eventMapBuilderNewBuilder.appendParam("enter_method", "permission_setting");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("manage_on_pc_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "mobGuideClick", "()V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        final int iLJJ;
        super.onStart();
        if (!PadCustomViewServiceImpl.LIZIZ().LJI()) {
            if (isUseMateIsolatePanel()) {
                iLJJ = C19391710n2.LIZIZ.LJJ();
            } else {
                iLJJ = R.style.bottom_dialog_anim;
            }
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0juk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window;
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            window.setWindowAnimations(iLJJ);
                        }
                    }
                }, 50L);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        if (!this.mCallDismiss) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.pub14", "osto", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
    }

    public final void requestPartSeeData() {
        String aid;
        if (needRequestPartSee()) {
            Aweme aweme = this.mAweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            C1316340kFZ.LIZ(aid).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS912S0100000_28(this, 328), 33), new AConsumerS92S0100000_4((Function1) AFLambdaS365S0000000_12.get$arr$(604), 33));
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PublishPermissionDialog.class, "permissionItemPrivate", "getPermissionItemPrivate()Lcom/ss/android/ugc/aweme/privacy/view/NewPermissionSettingItem;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(PublishPermissionDialog.class, "permissionItemCloseFriends", "getPermissionItemCloseFriends()Lcom/ss/android/ugc/aweme/privacy/view/NewPermissionSettingItem;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(PublishPermissionDialog.class, "permissionItemMate", "getPermissionItemMate()Lcom/ss/android/ugc/aweme/privacy/view/NewPermissionSettingItem;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(PublishPermissionDialog.class, "permissionItemMateNotShare", "getPermissionItemMateNotShare()Lcom/ss/android/ugc/aweme/privacy/view/NewPermissionSettingItem;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4};
        Companion = new C2255651DAi();
    }

    private final boolean allowHandleXgPermission() {
        int awemeType;
        XiGuaBaseInfo xiGuaBaseInfo;
        if (!AccountProxyService.userService().getCurUser().canChangedXGPermission()) {
            return false;
        }
        if (isVideoConsumerScene()) {
            Aweme aweme = this.mAweme;
            Integer numValueOf = null;
            if (aweme == null || aweme.xiguaBaseInfo == null) {
                return false;
            }
            int[] iArr = (int[]) XgPrivacyAwemeWhiteSettings.LIZIZ.getValue();
            Aweme aweme2 = this.mAweme;
            if (aweme2 != null) {
                awemeType = aweme2.getAwemeType();
            } else {
                awemeType = -1;
            }
            if (!ArraysKt___ArraysKt.contains(iArr, awemeType)) {
                return false;
            }
            Aweme aweme3 = this.mAweme;
            if (aweme3 != null && aweme3.isStory()) {
                return false;
            }
            Aweme aweme4 = this.mAweme;
            if (aweme4 != null && !aweme4.isVideoHorizontal()) {
                return false;
            }
            Map<Integer, Integer> sXgPermissionRequestReflectMap = PrivacyConstants.INSTANCE.getSXgPermissionRequestReflectMap();
            Aweme aweme5 = this.mAweme;
            if (aweme5 != null && (xiGuaBaseInfo = aweme5.xiguaBaseInfo) != null) {
                numValueOf = Integer.valueOf(xiGuaBaseInfo.status);
            }
            if (!sXgPermissionRequestReflectMap.containsKey(numValueOf)) {
                return false;
            }
        }
        if (!isVideoConsumerScene() && !this.mCanShowXGPermissionSettings) {
            return false;
        }
        return true;
    }

    private final Pair<Boolean, String> checkUseMateIsolatePanelCondition() {
        if (isPublishScene()) {
            return TuplesKt.to(Boolean.valueOf(isPublishUseNewPanel()), "publish");
        }
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "detail_mate_permission_panel_isolate_enable", 31744, false)) {
            return TuplesKt.to(Boolean.FALSE, "exp");
        }
        if (!useMatePermissionStatus() && !isMomentUserNewPanel()) {
            z = false;
        }
        return TuplesKt.to(Boolean.valueOf(z), "post_type");
    }

    private final ViewGroup generatePermissionSectionLayout() {
        RoundedLinearLayout roundedLinearLayout = new RoundedLinearLayout(getContext(), null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        roundedLinearLayout.setOrientation(1);
        layoutParams.leftMargin = UnitUtils.dp2px(16.0d);
        layoutParams.rightMargin = UnitUtils.dp2px(16.0d);
        layoutParams.bottomMargin = UnitUtils.dp2px(8.0d);
        roundedLinearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(roundedLinearLayout.getContext().getResources(), R.color.BGCard));
        roundedLinearLayout.setRadius(UnitUtils.dp2px(12.0d));
        ViewGroup viewGroup = this.permissionItemsContainer;
        if (viewGroup != null) {
            viewGroup.addView(roundedLinearLayout, layoutParams);
        }
        return roundedLinearLayout;
    }

    private final List<List<String>> getAfterPublishMomentPermissionItemConfig() {
        List listMutableListOf;
        if (C118W.LIZIZ.LJFF() && !isFriendPermissionStatus() && isMatePermissionExperimentEnable()) {
            if (PrivacyPermissionService.LIZIZ.LJJ()) {
                CollectionsKt__CollectionsKt.mutableListOf("friends");
            }
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("mate");
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("friends");
        }
        listMutableListOf.add("closeFriends");
        return CollectionsKt__CollectionsJVMKt.listOf(listMutableListOf);
    }

    private final void initAwemePermissionItemsMap() {
        this.permissionItemsMap.put("public", this.permissionItemPublic);
        this.permissionItemsMap.put("friends", this.permissionItemFriend);
        this.permissionItemsMap.put("partSee", this.permissionItemPartSee);
        this.permissionItemsMap.put("exclusion", this.permissionItemExclude);
        this.permissionItemsMap.put("private", getPermissionItemPrivate());
        if (hasCloseFriendsPermission()) {
            this.permissionItemsMap.put("closeFriends", getPermissionItemCloseFriends());
        }
        if (isMoment()) {
            this.permissionItemsMap.put("mate", getPermissionItemMate());
        }
    }

    private final void initItemHeight() {
        C1068980dob.LIZJ(this.permissionItemPublic);
        C1068980dob.LIZJ(this.permissionItemFriend);
        C1068980dob.LIZJ(getPermissionItemCloseFriends());
        C1068980dob.LIZJ(getPermissionItemPrivate());
        C1068980dob.LIZJ(this.permissionItemPartSee);
        C1068980dob.LIZJ(this.permissionItemExclude);
        C1068980dob.LIZJ(this.permissionItemDontShare);
        C1068980dob.LIZJ(getPermissionItemMate());
        C1068980dob.LIZJ(getPermissionItemMateNotShare());
        C1068980dob.LIZJ(_$_findCachedViewById(R.id._80_res_0x7f0a05cb));
        C1068980dob.LIZJ(_$_findCachedViewById(R.id._5a4_res_0x7f0acb26));
    }

    private final void initPermissionItems() {
        NewPermissionSettingItem newPermissionSettingItem = this.permissionItemPublic;
        if (newPermissionSettingItem != null) {
            NewPermissionSettingItem.L1(newPermissionSettingItem, 0, null, null, Boolean.valueOf(!getMIsGlobalHideSearch()), null, 22);
        }
        NewPermissionSettingItem newPermissionSettingItem2 = this.permissionItemFriend;
        if (newPermissionSettingItem2 != null) {
            NewPermissionSettingItem.L1(newPermissionSettingItem2, 2, null, null, null, null, 30);
        }
        NewPermissionSettingItem permissionItemMate = getPermissionItemMate();
        if (permissionItemMate != null) {
            NewPermissionSettingItem.L1(permissionItemMate, 163, null, null, null, null, 30);
        }
        NewPermissionSettingItem permissionItemPrivate = getPermissionItemPrivate();
        if (permissionItemPrivate != null) {
            NewPermissionSettingItem.L1(permissionItemPrivate, 1, null, null, null, null, 30);
        }
        NewPermissionSettingItem permissionItemPrivate2 = getPermissionItemPrivate();
        if (permissionItemPrivate2 != null) {
            ViewExtentionKt.LIZIZ(permissionItemPrivate2, !getMHidePrivateItem());
        }
        NewPermissionSettingItem permissionItemCloseFriends = getPermissionItemCloseFriends();
        if (permissionItemCloseFriends != null) {
            NewPermissionSettingItem.L1(permissionItemCloseFriends, getCloseFriendsPermissionStatus(), null, null, null, null, 30);
        }
        initExclude();
        initPartSee();
        initCloseFriends();
        initDontShare();
        resetSelectPermissionItems();
    }

    private final void initXGPermissionSettings() {
        int xGPermission;
        View view_$_findCachedViewById;
        if (!allowShowXgPermission()) {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._5a4_res_0x7f0acb26);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(8);
                return;
            }
            return;
        }
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishVideoToolsService().isPublishVideoExperOpenAll() && (view_$_findCachedViewById = _$_findCachedViewById(R.id._5a4_res_0x7f0acb26)) != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id._3lv_res_0x7f0ac03a);
        if (PrivacyConstants.INSTANCE.getSXgPermissionRequestReflectMap().containsKey(Integer.valueOf(this.mInitXGPermission))) {
            xGPermission = this.mInitXGPermission;
        } else {
            xGPermission = getXGPermission(this.mSelectedPermission);
        }
        textView.setText(getXGPermissionText(xGPermission));
    }

    private final void mobPublishPermissionDialogShow() {
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getMEnterFrom());
        eventMapBuilderNewBuilder.appendParam("is_new_story", Boolean.valueOf(isNewStory()));
        eventMapBuilderNewBuilder.appendParam("publish", Boolean.valueOf(isPublishScene()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("privacy_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "mobPublishPermissionDialogShow", "()V", "0");
    }

    private final void requestCloseFriendsData() {
        CloseFriendsCountApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(CloseFriendsCountApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((CloseFriendsCountApi) objCreate).getCloseFriendsCount(getMAwemeId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS932S0100000_48(this, 322), 33), new AConsumerS92S0100000_4((Function1) AFLambdaS383S0000000_25.get$arr$(487), 33));
    }

    private final void setModifyPermissionDialogTitle() {
        String stringValue;
        TextView textView;
        if (isNewStory()) {
            stringValue = AnonymousClass1164.LIZIZ.replaceBrand(SettingsManager.getInstance().getStringValue("permission_dialog_title_story_aweme", "修改{social_brand}权限"), null);
        } else if (isMoment()) {
            AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
            stringValue = anonymousClass1164.replaceBrand(SettingsManager.getInstance().getStringValue("permission_dialog_title_moment_aweme", "修改{social_brand}权限"), anonymousClass1164.getDefaultMapForMoment());
        } else {
            stringValue = SettingsManager.getInstance().getStringValue("permission_dialog_title_normal_aweme", "修改作品权限");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        }
        if (stringValue.length() == 0) {
            setItemContainerMarginWhenHeaderGone();
            return;
        }
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_p)) != null) {
            textView.setVisibility(0);
            textView.setText(stringValue);
        }
    }

    private final void showCloseFriendsGuide() {
        Context context = getContext();
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.message("发布作品后，不会因为你移除或新增密友而改变该作品的可见范围。");
            duxAlertDialogBuilder.title("该作品仅当前的密友可见");
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new DialogInterface.OnClickListener() { // from class: X.1DBU
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "知道了", new ACListenerS567S0100000_48(this, 3), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
            if (duxAlertDialogLIZ != null) {
                duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
            }
        }
        String str = C19920812qB.LIZIZ;
        C19920912qC.LIZ().LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0lYl] */
    private final void showConsumerAdvancePanel() {
        int height;
        String str;
        FragmentManager supportFragmentManager;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.root_view)) != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getHeight();
        } else {
            height = 381;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            C1DA0 c1da0 = DuetAndDownloadPermissionDialog.Companion;
            C1DA1 c1da1 = new C1DA1(getArguments(), allParam, height, new PopupWindow.OnDismissListener() { // from class: X.0lYl
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    Dialog dialog2 = this.a.getDialog();
                    if (dialog2 != null && dialog2.isShowing()) {
                        this.a.dismissAllowingStateLoss();
                    }
                }
            });
            c1da0.getClass();
            C1DA0.LIZ(supportFragmentManager, c1da1);
        }
        Aweme aweme = this.mAweme;
        String mEnterFromString = getMEnterFromString();
        String mAwemeId = getMAwemeId();
        C2255651DAi c2255651DAi = Companion;
        int mEnterFrom = getMEnterFrom();
        c2255651DAi.getClass();
        if (mEnterFrom != 2) {
            if (mEnterFrom != 3) {
                if (mEnterFrom != 4) {
                    str = "";
                } else {
                    str = "long_press";
                }
            } else {
                str = "outside_button";
            }
        } else {
            str = "inside_button";
        }
        clickAdvancedSettings(aweme, mEnterFromString, mAwemeId, str);
    }

    private final void showUpdateCloseFriendsTips() {
        DuxAlertDialog duxAlertDialogLIZ;
        Context context = getContext();
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.message("密友名单已更新，是否更新该作品为最新密友名单可见？");
            duxAlertDialogBuilder.title("更新为最新密友可见");
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS567S0100000_48(this, 4), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确认更新", new ACListenerS567S0100000_48(this, 5), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.1DBQ
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.mobUpdateDialog("rejct");
                }
            });
            duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        } else {
            duxAlertDialogLIZ = null;
        }
        mobUpdateDialog("show");
        if (duxAlertDialogLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
        }
    }

    private final boolean useMatePermissionStatus() {
        C2255641DAh c2255641DAh;
        if (isPublishScene() && !getFromSocialCamera()) {
            if (!isPublishScene() || (c2255641DAh = allParam) == null || !c2255641DAh.LJJI) {
                return false;
            }
            return true;
        }
        if (!isNewStory() && !getFromSocialCamera()) {
            return false;
        }
        if (!isMatePermissionStatus() && ((!C118W.LIZIZ.LJFF() || isFriendPermissionStatus() || !isMatePermissionExperimentEnable()) && (!PrivacyPermissionService.LIZIZ.LJJ() || !isMatePermissionExperimentEnable()))) {
            return false;
        }
        return true;
    }

    public final void clickCloseFriendsEditIcon() {
        String str;
        CloseFriendsCountModel closeFriendsCountModel;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2255641DAh c2255641DAh = allParam;
        if (c2255641DAh != null) {
            str = c2255641DAh.LJIIIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_privacy_close_friends_choose_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "clickCloseFriendsEditIcon", "()V", "0");
        if (shouldShowCloseFriendsGuide()) {
            showCloseFriendsGuide();
            return;
        }
        if (isVideoConsumerScene() && this.mSelectedPermission == getCloseFriendsPermissionStatus() && (closeFriendsCountModel = this.closeFriendsCountModel) != null && closeFriendsCountModel.LJJLIIIJLJLI()) {
            showUpdateCloseFriendsTips();
        } else {
            openCloseFriendsInviteDialog();
        }
    }

    public final void showNewPCGuide() {
        String str;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Uri.Builder builderBuildUpon = Uri.parse(C19512111Fk.LIZIZ.getPcGuideSchema()).buildUpon();
            if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
                Intrinsics.checkNotNull(builderBuildUpon);
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "gravity", "center");
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "height", "560");
                if (UIUtils.getScreenWidth(activity) >= 960) {
                    str = "500";
                } else {
                    str = "420";
                }
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "width", str);
            } else {
                Intrinsics.checkNotNull(builderBuildUpon);
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "gravity", "bottom");
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "height_percent", C244700qI.LIZ);
            }
            HunterUtilsKt.addQueryParameter(builderBuildUpon, Scene.SCENE_SERVICE, "post");
            SmartRouter.buildRoute(activity, builderBuildUpon.build().toString()).open();
        }
    }

    private final void handleXGPermissionItemClick() {
        boolean z;
        int xGPermission = this.mSelectedXGPermission;
        PrivacyConstants privacyConstants = PrivacyConstants.INSTANCE;
        if (!privacyConstants.getSXgPermissionRequestReflectMap().containsKey(Integer.valueOf(xGPermission))) {
            xGPermission = this.mInitXGPermission;
        }
        if (!privacyConstants.getSXgPermissionRequestReflectMap().containsKey(Integer.valueOf(xGPermission))) {
            xGPermission = getXGPermission(this.mSelectedPermission);
        }
        AsyncService.Companion companion = AsyncService.Companion;
        C0TDA privacySettingUtilProxy = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingUtilProxy();
        if (((Boolean) XgPrivacyChangeWhenDyNonPublicSettings.LIZ.getValue()).booleanValue() && !PrivacyPermissionService.LIZIZ.LJIJJLI(Integer.valueOf(this.mSelectedPermission)) && this.mSelectedPermission != -1) {
            z = true;
        } else {
            z = false;
        }
        List<C0TFA> listLIZ = privacySettingUtilProxy.LIZ(xGPermission, z);
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().showShareToDailyPermissionDialog(fragmentManager, getString(R.string.__res_0x7f116c81), listLIZ, new ALambdaS932S0100000_48(this, 319));
        }
    }

    private final void initActions() {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        if (!isUseMateIsolatePanel()) {
            initItemActionsNotMatePanel();
        }
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById3 = dialog.findViewById(R.id.ehu)) != null) {
            viewFindViewById3.setBackgroundColor(0);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById3);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                viewFindViewById3.setAccessibilityPaneTitle(" ");
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (viewFindViewById2 = dialog2.findViewById(R.id.ssz)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3447));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (viewFindViewById = dialog3.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom2 = BottomSheetBehavior.from(viewFindViewById);
            this.mBehavior = bottomSheetBehaviorFrom2;
            if (bottomSheetBehaviorFrom2 != null) {
                bottomSheetBehaviorFrom2.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.1DBI
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View p0, float f) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View p0, int i) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        if (i == 5) {
                            this.LIZ.handleSelection("slide_down");
                        }
                    }
                });
            }
        }
        int mEnterFrom = getMEnterFrom();
        int i = this.mInitPermission;
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 320);
        C2255541D9x c2255541D9x = new C2255541D9x(mEnterFrom, "可见性弹窗初始化", i);
        aLambdaS932S0100000_48.invoke(c2255541D9x);
        C2255521D9v.LJI(new C2255531D9w(c2255541D9x));
    }

    private final void initItemActionsNotMatePanel() {
        NewPermissionSettingItem newPermissionSettingItem = this.permissionItemPublic;
        if (newPermissionSettingItem != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(newPermissionSettingItem, this);
        }
        NewPermissionSettingItem newPermissionSettingItem2 = this.permissionItemFriend;
        if (newPermissionSettingItem2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(newPermissionSettingItem2, this);
        }
        NewPermissionSettingItem permissionItemPrivate = getPermissionItemPrivate();
        if (permissionItemPrivate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(permissionItemPrivate, this);
        }
        NewPermissionSettingItem permissionItemCloseFriends = getPermissionItemCloseFriends();
        if (permissionItemCloseFriends != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(permissionItemCloseFriends, this);
        }
        NewPermissionSettingItem newPermissionSettingItem3 = this.permissionItemPartSee;
        if (newPermissionSettingItem3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(newPermissionSettingItem3, this);
        }
        NewPermissionSettingItem newPermissionSettingItem4 = this.permissionItemExclude;
        if (newPermissionSettingItem4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(newPermissionSettingItem4, this);
        }
        NewPermissionSettingItem newPermissionSettingItem5 = this.permissionItemDontShare;
        if (newPermissionSettingItem5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(newPermissionSettingItem5, this);
        }
        NewPermissionSettingItem permissionItemMate = getPermissionItemMate();
        if (permissionItemMate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(permissionItemMate, this);
        }
        NewPermissionSettingItem permissionItemMateNotShare = getPermissionItemMateNotShare();
        if (permissionItemMateNotShare != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(permissionItemMateNotShare, this);
        }
        NewPermissionSettingItem permissionItemMate2 = getPermissionItemMate();
        if (permissionItemMate2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(permissionItemMate2, this);
        }
        NewPermissionSettingItem permissionItemMateNotShare2 = getPermissionItemMateNotShare();
        if (permissionItemMateNotShare2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(permissionItemMateNotShare2, this);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._80_res_0x7f0a05cb);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._5a4_res_0x7f0acb26);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, this);
        }
        NewPermissionSettingItem newPermissionSettingItem6 = this.permissionItemExclude;
        if (newPermissionSettingItem6 != null) {
            newPermissionSettingItem6.setOnEditIconClickListener(new ALambdaS879S0100000_48(this, 412));
        }
        NewPermissionSettingItem newPermissionSettingItem7 = this.permissionItemPartSee;
        if (newPermissionSettingItem7 != null) {
            newPermissionSettingItem7.setOnEditIconClickListener(new ALambdaS879S0100000_48(this, 413));
        }
        NewPermissionSettingItem permissionItemCloseFriends2 = getPermissionItemCloseFriends();
        if (permissionItemCloseFriends2 != null) {
            permissionItemCloseFriends2.setOnEditIconClickListener(new ALambdaS879S0100000_48(this, 414));
        }
        NewPermissionSettingItem newPermissionSettingItem8 = this.permissionItemDontShare;
        if (newPermissionSettingItem8 != null) {
            newPermissionSettingItem8.setOnEditIconClickListener(new ALambdaS879S0100000_48(this, 415));
        }
        NewPermissionSettingItem permissionItemMateNotShare3 = getPermissionItemMateNotShare();
        if (permissionItemMateNotShare3 != null) {
            permissionItemMateNotShare3.setOnEditIconClickListener(new ALambdaS879S0100000_48(this, 416));
        }
    }

    private final void initStoryPermissionItemsMap() {
        if (useMatePermissionStatus()) {
            if (PrivacyPermissionService.LIZIZ.LJJ()) {
                this.permissionItemsMap.put("friends", this.permissionItemFriend);
                this.permissionItemsMap.put("mate", getPermissionItemMate());
                if (this.mInitPermission == 164) {
                    this.permissionItemsMap.put("matedontShare", getPermissionItemMateNotShare());
                } else {
                    this.permissionItemsMap.put("dontShare", this.permissionItemDontShare);
                }
            } else {
                this.permissionItemsMap.put("mate", getPermissionItemMate());
                this.permissionItemsMap.put("matedontShare", getPermissionItemMateNotShare());
            }
        } else {
            this.permissionItemsMap.put("friends", this.permissionItemFriend);
            this.permissionItemsMap.put("dontShare", this.permissionItemDontShare);
        }
        this.permissionItemsMap.put("private", getPermissionItemPrivate());
        if (hasCloseFriendsPermission()) {
            this.permissionItemsMap.put("closeFriends", getPermissionItemCloseFriends());
        }
        if (getMIsPaidToWatch()) {
            for (Map.Entry<String, View> entry : this.permissionItemsMap.entrySet()) {
                entry.getKey();
                View value = entry.getValue();
                if (value != null) {
                    value.setAlpha(0.5f);
                }
            }
        }
    }

    private final boolean isShowAdvanceSettingsForConsumer() {
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        Aweme aweme;
        CommentPermissionInfo commentPermissionInfo;
        CommentPermissionInfo commentPermissionInfo2;
        C530450KkS.LIZIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImagesAdvanceSettings#DetailPage#isShowAdvanceSettings -> ");
        CommentService.LIZ.getClass();
        sb.append(CommentServiceImpl.LLLL().LJ(this.mAweme));
        sb.append(", ");
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null && (commentPermissionInfo2 = aweme2.commentPermissionInfo) != null) {
            boolValueOf = Boolean.valueOf(commentPermissionInfo2.itemDetailEntry);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (getMEnterFrom() != 2 && getMEnterFrom() != 3 && getMEnterFrom() != 4) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" mAweme != null ");
        if (this.mAweme != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        StringBuilderCache.release(sb2);
        Aweme aweme3 = this.mAweme;
        if (aweme3 == null || !z || aweme3.isMeteor() || isMoment() || !hideSeeStorySettings()) {
            return false;
        }
        if ((CommentServiceImpl.LLLL().LJ(this.mAweme) && (aweme = this.mAweme) != null && (commentPermissionInfo = aweme.commentPermissionInfo) != null && commentPermissionInfo.itemDetailEntry) || C1068980dob.LIZIZ(this.mAweme)) {
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" mAweme?.awemeType != CommonModelConstants.IAwemeType.LIVE_PLAYBACK");
        Aweme aweme4 = this.mAweme;
        if (aweme4 != null && aweme4.getAwemeType() == 59) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb3.append(!z3);
        StringBuilderCache.release(sb3);
        Aweme aweme5 = this.mAweme;
        if (aweme5 != null && aweme5.getAwemeType() == 59) {
            return false;
        }
        return true;
    }

    private final boolean needPanelTitle() {
        String str = (String) FriendsDailyPublishPageSupportPermissionDialogSubtitle.LIZ.getValue();
        if (str == null || StringsKt__StringsKt.isBlank(str) || !isPublishScene() || getFromSocialCamera()) {
            return false;
        }
        if (CreationEditQuickPublishShootWayExp.LIZ()) {
            return getShowPanelPermissionTitle();
        }
        if (isFromNotes()) {
            return false;
        }
        if (Intrinsics.areEqual(getShootWay(), "direct_shoot") || Intrinsics.areEqual(getShootWay(), "duet") || Intrinsics.areEqual(getShootWay(), "single_song") || Intrinsics.areEqual(getShootWay(), "draft_again") || Intrinsics.areEqual(getShootWay(), "mv_page") || Intrinsics.areEqual(getShootWay(), "ai_anchor") || Intrinsics.areEqual(getShootWay(), "prop_page")) {
            return true;
        }
        return false;
    }

    private final void startPartSeeSelectPanel() {
        boolean z;
        String mAwemeId;
        Observable<LastSelectInfo> element;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<User> list = this.mInitPartSeeUserList;
        boolean z2 = false;
        if (list != null && !list.isEmpty()) {
            element = Observable.just(new LastSelectInfo(CollectionsKt___CollectionsKt.toMutableList((Collection) this.mInitPartSeeUserList)));
            z2 = true;
        } else {
            if ((getMEnterFrom() == 2 || getMEnterFrom() == 3 || getMEnterFrom() == 4) && this.mInitPermission == 4) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                mAwemeId = getMAwemeId();
                z2 = true;
            } else {
                mAwemeId = "0";
            }
            element = CommonPanelApiManager.LIZJ(mAwemeId).map(new AFunctionS461S0100000_28(new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 327), 14)).doOnError(new AConsumerS92S0100000_4((Function1) new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 328), 33)).doOnNext(new AConsumerS92S0100000_4((Function1) new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 329), 33));
        }
        C1DA9 c1da9 = UserSelectDialog.Companion;
        FragmentManager fragmentManager = getFragmentManager();
        CommonPanelParams.Builder builder = new CommonPanelParams.Builder(new UserSelectCallBack() { // from class: X.1DBG
            @Override // com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack
            public final void onDismiss() {
                UserSelectCallBack.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack
            public final void onUserSelect(List<User> list2) {
                this.LIZ.onPartSeeUserSelect(list2);
            }
        });
        builder.setTitle("部分可见");
        builder.setAweme(this.mAweme);
        builder.setNeedFilterBlackList(true);
        builder.setNeedFilterNotSeeMe(true);
        Intrinsics.checkNotNullExpressionValue(element, "element");
        builder.setLastSelectData(element);
        builder.setAutoSelectLastUser(z2);
        builder.setEnterFrom(getMEnterFrom());
        CommonPanelParams commonPanelParamsBuild = builder.build();
        c1da9.getClass();
        C1DA9.LIZ(fragmentManager, commonPanelParamsBuild);
    }

    public final void changePermissionItemStatus() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8 = false;
        if (isUseMateIsolatePanel()) {
            C1DB3 c1db3 = this.matePanel;
            if (c1db3 != null) {
                c1db3.LIZLLL(this.mSelectedPermission, false);
                return;
            }
            return;
        }
        NewPermissionSettingItem newPermissionSettingItem = this.permissionItemPublic;
        if (newPermissionSettingItem != null) {
            if (this.mSelectedPermission == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            newPermissionSettingItem.setSelect(z7);
        }
        NewPermissionSettingItem newPermissionSettingItem2 = this.permissionItemFriend;
        if (newPermissionSettingItem2 != null) {
            if (this.mSelectedPermission == 2) {
                z6 = true;
            } else {
                z6 = false;
            }
            newPermissionSettingItem2.setSelect(z6);
        }
        NewPermissionSettingItem permissionItemPrivate = getPermissionItemPrivate();
        if (permissionItemPrivate != null) {
            if (this.mSelectedPermission == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            permissionItemPrivate.setSelect(z5);
        }
        NewPermissionSettingItem newPermissionSettingItem3 = this.permissionItemExclude;
        if (newPermissionSettingItem3 != null) {
            if (this.mSelectedPermission == 3) {
                z4 = true;
            } else {
                z4 = false;
            }
            newPermissionSettingItem3.setSelect(z4);
        }
        NewPermissionSettingItem newPermissionSettingItem4 = this.permissionItemPartSee;
        if (newPermissionSettingItem4 != null) {
            if (this.mSelectedPermission == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            newPermissionSettingItem4.setSelect(z3);
        }
        NewPermissionSettingItem newPermissionSettingItem5 = this.permissionItemDontShare;
        if (newPermissionSettingItem5 != null) {
            if (this.mSelectedPermission == 146) {
                z2 = true;
            } else {
                z2 = false;
            }
            newPermissionSettingItem5.setSelect(z2);
        }
        NewPermissionSettingItem permissionItemMate = getPermissionItemMate();
        if (permissionItemMate != null) {
            if (this.mSelectedPermission == 163) {
                z = true;
            } else {
                z = false;
            }
            permissionItemMate.setSelect(z);
        }
        NewPermissionSettingItem permissionItemMateNotShare = getPermissionItemMateNotShare();
        if (permissionItemMateNotShare != null) {
            if (this.mSelectedPermission == 164) {
                z8 = true;
            }
            permissionItemMateNotShare.setSelect(z8);
        }
    }

    public final void resetSelectPermissionItems() {
        NewPermissionSettingItem permissionItemCloseFriends;
        NewPermissionSettingItem permissionItemMateNotShare;
        if (isUseMateIsolatePanel()) {
            C1DB3 c1db3 = this.matePanel;
            if (c1db3 != null) {
                c1db3.LIZLLL(this.mSelectedPermission, true);
                return;
            }
            return;
        }
        NewPermissionSettingItem newPermissionSettingItem = this.permissionItemPublic;
        if (newPermissionSettingItem != null) {
            newPermissionSettingItem.setSelect(false);
        }
        NewPermissionSettingItem newPermissionSettingItem2 = this.permissionItemFriend;
        if (newPermissionSettingItem2 != null) {
            newPermissionSettingItem2.setSelect(false);
        }
        NewPermissionSettingItem newPermissionSettingItem3 = this.permissionItemPartSee;
        if (newPermissionSettingItem3 != null) {
            newPermissionSettingItem3.setSelect(false);
        }
        NewPermissionSettingItem permissionItemCloseFriends2 = getPermissionItemCloseFriends();
        if (permissionItemCloseFriends2 != null) {
            permissionItemCloseFriends2.setSelect(false);
        }
        NewPermissionSettingItem permissionItemPrivate = getPermissionItemPrivate();
        if (permissionItemPrivate != null) {
            permissionItemPrivate.setSelect(false);
        }
        NewPermissionSettingItem newPermissionSettingItem4 = this.permissionItemExclude;
        if (newPermissionSettingItem4 != null) {
            newPermissionSettingItem4.setSelect(false);
        }
        NewPermissionSettingItem newPermissionSettingItem5 = this.permissionItemDontShare;
        if (newPermissionSettingItem5 != null) {
            newPermissionSettingItem5.setSelect(false);
        }
        NewPermissionSettingItem permissionItemMate = getPermissionItemMate();
        if (permissionItemMate != null) {
            permissionItemMate.setSelect(false);
        }
        NewPermissionSettingItem permissionItemMateNotShare2 = getPermissionItemMateNotShare();
        if (permissionItemMateNotShare2 != null) {
            permissionItemMateNotShare2.setSelect(false);
        }
        int i = this.mSelectedPermission;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 146) {
                                if (i != 163) {
                                    if (i == 164 && (permissionItemMateNotShare = getPermissionItemMateNotShare()) != null) {
                                        permissionItemMateNotShare.setSelect(true);
                                    }
                                } else {
                                    NewPermissionSettingItem permissionItemMate2 = getPermissionItemMate();
                                    if (permissionItemMate2 != null) {
                                        permissionItemMate2.setSelect(true);
                                    }
                                }
                            } else {
                                NewPermissionSettingItem newPermissionSettingItem6 = this.permissionItemDontShare;
                                if (newPermissionSettingItem6 != null) {
                                    newPermissionSettingItem6.setSelect(true);
                                }
                            }
                        } else {
                            NewPermissionSettingItem newPermissionSettingItem7 = this.permissionItemPartSee;
                            if (newPermissionSettingItem7 != null) {
                                newPermissionSettingItem7.setSelect(true);
                            }
                        }
                    } else {
                        NewPermissionSettingItem newPermissionSettingItem8 = this.permissionItemExclude;
                        if (newPermissionSettingItem8 != null) {
                            newPermissionSettingItem8.setSelect(true);
                        }
                    }
                } else {
                    NewPermissionSettingItem newPermissionSettingItem9 = this.permissionItemFriend;
                    if (newPermissionSettingItem9 != null) {
                        newPermissionSettingItem9.setSelect(true);
                    }
                }
            } else {
                NewPermissionSettingItem permissionItemPrivate2 = getPermissionItemPrivate();
                if (permissionItemPrivate2 != null) {
                    permissionItemPrivate2.setSelect(true);
                }
            }
        } else {
            NewPermissionSettingItem newPermissionSettingItem10 = this.permissionItemPublic;
            if (newPermissionSettingItem10 != null) {
                newPermissionSettingItem10.setSelect(true);
            }
        }
        if (PrivacyPermissionService.LIZIZ.isCloseFriends(this.mSelectedPermission) && (permissionItemCloseFriends = getPermissionItemCloseFriends()) != null) {
            permissionItemCloseFriends.setSelect(true);
        }
    }

    public final void startExcludeActivity() {
        boolean z;
        String mAwemeId;
        Observable<LastSelectInfo> element;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<User> list = this.mSelectedUserList;
        boolean z2 = true;
        if (list != null && !list.isEmpty()) {
            element = Observable.just(new LastSelectInfo(this.mSelectedUserList));
        } else {
            if ((getMEnterFrom() == 2 || getMEnterFrom() == 3 || getMEnterFrom() == 4) && this.mInitPermission == 3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                mAwemeId = getMAwemeId();
            } else {
                mAwemeId = null;
                z2 = false;
            }
            element = CommonPanelApiManager.LIZIZ(mAwemeId).map(new AFunctionS461S0100000_28(new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 324), 14)).doOnError(new AConsumerS92S0100000_4((Function1) new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 325), 33)).doOnNext(new AConsumerS92S0100000_4((Function1) new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 326), 33));
        }
        C1DA9 c1da9 = UserSelectDialog.Companion;
        FragmentManager fragmentManager = getFragmentManager();
        CommonPanelParams.Builder builder = new CommonPanelParams.Builder(new UserSelectCallBack() { // from class: X.1DBF
            @Override // com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack
            public final void onDismiss() {
                UserSelectCallBack.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack
            public final void onUserSelect(List<User> list2) {
                if (list2 != null) {
                    this.LIZ.onUserSelected(list2);
                }
            }
        });
        builder.setTitle("不给谁看");
        builder.setAweme(this.mAweme);
        builder.setMaxSelectSize(100);
        builder.setNeedFilterNotSeeMe(false);
        builder.setNeedFilterBlackList(false);
        builder.setAutoSelectLastUser(z2);
        Intrinsics.checkNotNullExpressionValue(element, "element");
        builder.setLastSelectData(element);
        builder.setEnterFrom(getMEnterFrom());
        CommonPanelParams commonPanelParamsBuild = builder.build();
        c1da9.getClass();
        C1DA9.LIZ(fragmentManager, commonPanelParamsBuild);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initData() {
        List list;
        List list2;
        List list3;
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt("extra.PERMISSION");
            this.mInitPermission = i;
            this.mSelectedPermission = i;
            this.mInitXGPermission = arguments.getInt("extra_xg_permission");
            this.mCanShowXGPermissionSettings = arguments.getBoolean("can_show_xg_permission_settings");
            Serializable serializable = arguments.getSerializable("extra_exclude_user_list");
            if ((serializable instanceof List) && (list3 = (List) serializable) != null) {
                for (Object obj : list3) {
                    if (obj instanceof User) {
                        this.mInitUserList.add(obj);
                    }
                }
            }
            Serializable serializable2 = arguments.getSerializable("extra_part_see_user_list");
            if ((serializable2 instanceof List) && (list2 = (List) serializable2) != null) {
                for (Object obj2 : list2) {
                    if (obj2 instanceof User) {
                        this.mInitPartSeeUserList.add(obj2);
                    }
                }
            }
            Serializable serializable3 = arguments.getSerializable("extra_dont_share_uid_list");
            if ((serializable3 instanceof List) && (list = (List) serializable3) != null) {
                for (Object obj3 : list) {
                    if (obj3 instanceof String) {
                        this.mInitDontShareUidList.add(obj3);
                    }
                }
            }
            this.mPartSeeSelectUserList.addAll(this.mInitPartSeeUserList);
            this.mSelectedUserList.addAll(this.mInitUserList);
            this.mDontShareSelectUidList.addAll(this.mInitDontShareUidList);
        }
        if (getMViewModel().d != null) {
            this.initAdvancedSettingsAction = getMViewModel().d;
        }
        boolean z = false;
        if (C410370FwG.LIZ(this.mInitUserList) && ((getMEnterFrom() == 2 || getMEnterFrom() == 3 || getMEnterFrom() == 4) && this.mInitPermission == 3)) {
            C518800KGd mViewModel = getMViewModel();
            String mAwemeId = getMAwemeId();
            if (!CollectionUtils.isEmpty(mViewModel.b)) {
                mViewModel.a.setValue(mViewModel.b);
            } else {
                CommonPanelApi.LIZ.getClass();
                mViewModel.c.add(C1316330kFY.LIZ().getExcludeUserList(0, mAwemeId).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(mViewModel, 718), 84), new AConsumerS99S0100000_12((Function1) AFLambdaS356S0000000_4.get$arr$(522), 84)));
            }
        }
        if (this.mAweme == null && getMAwemeId() != null) {
            this.mAweme = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZ(getMAwemeId());
        }
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getBridgeService().getClass();
            if (aweme.getCommerceVideoAuthInfo() != null) {
                AwemeCommerceStruct commerceVideoAuthInfo = aweme.getCommerceVideoAuthInfo();
                Intrinsics.checkNotNull(commerceVideoAuthInfo);
                if (commerceVideoAuthInfo.getAuthStatus() == 2) {
                    AwemeCommerceStruct commerceVideoAuthInfo2 = aweme.getCommerceVideoAuthInfo();
                    Intrinsics.checkNotNull(commerceVideoAuthInfo2);
                    if (commerceVideoAuthInfo2.getAdAuthTargetType() == 1) {
                        z = true;
                    }
                }
            }
            this.isAdAweme = z;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData: initPermission:");
        sb.append(this.mInitPermission);
        sb.append(", dontShareUidSize:");
        sb.append(getDontShareNum());
        RelationLog.i("permission_panel", StringBuilderCache.release(sb));
        Pair<Boolean, String> pairCheckUseMateIsolatePanelCondition = checkUseMateIsolatePanelCondition();
        this.isUseMateIsolatePanelMode = pairCheckUseMateIsolatePanelCondition.getFirst().booleanValue();
        if (!pairCheckUseMateIsolatePanelCondition.getFirst().booleanValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkUseMatePanelCondition failed, ");
            sb2.append(pairCheckUseMateIsolatePanelCondition.getSecond());
            C1DBT.LIZ(StringBuilderCache.release(sb2));
        }
        if (useNewPermissionStatus()) {
            requestDontShareAndRelationData();
        }
        requestPartSeeData();
        if (getNeedRequestCloseFriendsData()) {
            requestCloseFriendsData();
        }
    }

    public final void startDontShareActivity() {
        String str;
        String str2;
        List listListOf;
        SortSource sortSource = new SortSource() { // from class: com.ss.android.ugc.aweme.privacy.PublishPermissionDialog$startDontShareActivity$dontShareSources$1
            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final SortSource.SelectType defaultSelectUser() {
                return SortSource.SelectType.SELECT;
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final SortSource.SortType getSortType() {
                return SortSource.SortType.TOP;
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final Object getSortUser(Continuation<? super List<String>> continuation) {
                PublishPermissionDialog publishPermissionDialog = this.LIZ;
                int i = publishPermissionDialog.mSelectedPermission;
                if ((i == 146 || i == 164) && C410370FwG.LIZ(publishPermissionDialog.mDontShareSelectUidList)) {
                    return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PublishPermissionDialog$startDontShareActivity$dontShareSources$1$getSortUser$2(this.LIZ, null), continuation);
                }
                return this.LIZ.mDontShareSelectUidList;
            }
        };
        SortSource sortSource2 = new SortSource() { // from class: X.098k
            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final SortSource.SelectType defaultSelectUser() {
                return SortSource.SelectType.UNSET;
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final SortSource.SortType getSortType() {
                return SortSource.SortType.TOP;
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final Object getSortUser(Continuation<? super List<String>> continuation) {
                return this.LIZ.mRelationUidList;
            }
        };
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enterFrom", getMEnterFrom());
            String pitayaAwemeId = getPitayaAwemeId();
            if (pitayaAwemeId == null) {
                pitayaAwemeId = "no_aid";
            }
            eventMapBuilderNewBuilder.appendParam("aid", pitayaAwemeId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("afd_select_user_list_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "startDontShareActivity", "()V", "0");
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        FragmentManager fragmentManager = getFragmentManager();
        if (!isNewStory() && !getFromSocialCamera()) {
            str = "不给谁看";
        } else if (useMateDontSharePermission()) {
            str = (String) FriendsDailyMatePermissionPanelDontSharePageTitle.LIZ.getValue();
        } else {
            str = "设置谁不可见";
        }
        Intrinsics.checkNotNull(str);
        if (!isNewStory() && !getFromSocialCamera()) {
            str2 = (String) FriendsDailyAfterPublishDontSharePanelSubtitle.LIZ.getValue();
        } else if (useMateDontSharePermission()) {
            str2 = (String) FriendsDailyMateBeforePublishDontSharePanelSubtitle.LIZ.getValue();
        } else {
            str2 = "选中的互相关注用户不可见";
        }
        if (isDowngradeMateDontSharePanel()) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new MateDowngradeDataSource(this.mDontShareSelectUidList));
        } else if (useMateDontSharePermission()) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(privacyPermissionService.LJJJJLL(DataSourceType.MateWithoutCanNotSeeDaily));
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(privacyPermissionService.LJJJJLL(DataSourceType.FriendsWithoutCanNotSeeMe));
        }
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new SortSource[]{sortSource2, sortSource});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isPublish", String.valueOf(isPublishScene()));
        linkedHashMap.put("isStory", String.valueOf(isNewStory()));
        linkedHashMap.put("enterFrom", String.valueOf(getMEnterFrom()));
        privacyPermissionService.LJJIL(fragmentManager, new PermissionDialogConfig(str, str2, new ALambdaS1030S0100000_48(this, 26), listListOf, listListOf2, linkedHashMap, getMEnterFrom()));
    }

    @Override // X.InterfaceC748680TIh
    public void setBlockPermissionChangeAction(Function0<Boolean> function0) {
        this.blockPermissionChangeAction = function0;
    }

    public final void setOnPermissionSetListener(Function1<? super C747690TEm, Unit> function1) {
        this.onPermissionSetListener = function1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initActions();
    }

    @Override // X.InterfaceC748680TIh
    public void setOnDismissListener(DialogInterface.OnDismissListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDismissListener = listener;
    }

    private final void doSthOnViewCreatedIfNotMatePanel(View view) {
        initStyle(view);
        initViewsState(view);
        applyLargeFont();
        initXGPermissionSettings();
        hideItemLeftIcon();
    }

    private final int getXGPermission(int i) {
        if (!allowHandleXgPermission()) {
            return -1;
        }
        if (i == 0) {
            return 102;
        }
        return 140;
    }

    private final void initStyle(View view) {
        addPermissionItemsForNewStyle(view);
        initFunctionLayout(view);
        initItemHeight();
    }

    private final C1DBB oldItemCompatDelegate(String str) {
        C1DBB c1dbb = new C1DBB(str);
        c1dbb.LIZ = new ALambdaS879S0100000_48(this, 420);
        return c1dbb;
    }

    private final void setPermissionItemCloseFriends(NewPermissionSettingItem newPermissionSettingItem) {
        this.permissionItemCloseFriends$delegate.LIZIZ(this, $$delegatedProperties[1], newPermissionSettingItem);
    }

    private final void setPermissionItemMate(NewPermissionSettingItem newPermissionSettingItem) {
        this.permissionItemMate$delegate.LIZIZ(this, $$delegatedProperties[2], newPermissionSettingItem);
    }

    private final void setPermissionItemMateNotShare(NewPermissionSettingItem newPermissionSettingItem) {
        this.permissionItemMateNotShare$delegate.LIZIZ(this, $$delegatedProperties[3], newPermissionSettingItem);
    }

    private final void setPermissionItemPrivate(NewPermissionSettingItem newPermissionSettingItem) {
        this.permissionItemPrivate$delegate.LIZIZ(this, $$delegatedProperties[0], newPermissionSettingItem);
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return UnitUtils.dp2px(2000.0d);
    }

    private final void initViewsState(View view) {
        initPermissionItems();
        initAdvancedSettings();
        initWhoCanSeeStorySettings();
        initPanelTitle();
        doSthAtBothPanel();
        initBottomTextView(view);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getMViewModel().d = this.initAdvancedSettingsAction;
    }

    private final void addLineView(ViewGroup viewGroup) {
        View view = new View(viewGroup.getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, UnitUtils.dp2px(0.5d));
        layoutParams.leftMargin = UnitUtils.dp2px(getLineLeftMargin());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f0600f2));
        viewGroup.addView(view, layoutParams);
    }

    private final NewPermissionSettingItem createSettingItem(View view) {
        boolean z;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NewPermissionSettingItem newPermissionSettingItem = new NewPermissionSettingItem(30, context, null);
        newPermissionSettingItem.set24Story(isNewStory());
        newPermissionSettingItem.setMoment(isMoment());
        if (!isNewStory() && !getFromSocialCamera()) {
            z = false;
        } else {
            z = true;
        }
        newPermissionSettingItem.setMIsStory(z);
        return newPermissionSettingItem;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void mobUpdateDialog(String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2255641DAh c2255641DAh = allParam;
        if (c2255641DAh != null) {
            str2 = c2255641DAh.LJIIIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("update_close_friends_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "mobUpdateDialog", "(Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String aid;
        super.onCreate(bundle);
        setStyle(0, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f1204e0, true));
        initObserver();
        initData();
        C21692119oC c21692119oC = C21692119oC.LIZIZ;
        SnapshotAction snapshotAction = SnapshotAction.PERMISSION_DIALOG;
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c21692119oC.LIZ(snapshotAction, aid);
        mobPublishPermissionDialogShow();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
            super.onDismiss(dialog);
            this.mCallDismiss = true;
            DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(dialog);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.pub14", "odis", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    private final String getXGPermissionText(int i) throws Resources.NotFoundException {
        if (i != 102) {
            if (i != 140) {
                if (i != 145) {
                    return "";
                }
                String string = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11b8e4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11b8e7);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11b8e6);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    private final int getXGPermissionWhenExit(String str) {
        XiGuaBaseInfo xiGuaBaseInfo;
        Aweme aweme;
        AwemeStarAtlas starAtlasInfo;
        if (!allowHandleXgPermission()) {
            return -1;
        }
        if (isVideoConsumerScene() && !AccountProxyService.userService().getCurUser().isDxVisibleSetPermission() && (aweme = this.mAweme) != null && (starAtlasInfo = aweme.getStarAtlasInfo()) != null && starAtlasInfo.isDyStar()) {
            return 140;
        }
        if (Intrinsics.areEqual("click_confirm", str)) {
            return getXGPermission(this.mSelectedPermission);
        }
        if (!isPublishScene() && getMEnterFrom() != 5) {
            Aweme aweme2 = this.mAweme;
            if (aweme2 == null || (xiGuaBaseInfo = aweme2.xiguaBaseInfo) == null) {
                return -1;
            }
            return xiGuaBaseInfo.status;
        }
        PrivacyConstants privacyConstants = PrivacyConstants.INSTANCE;
        if (privacyConstants.getSXgPermissionRequestReflectMap().containsKey(Integer.valueOf(this.mSelectedXGPermission))) {
            return this.mSelectedXGPermission;
        }
        if (!privacyConstants.getSXgPermissionRequestReflectMap().containsKey(Integer.valueOf(this.mInitXGPermission))) {
            return -1;
        }
        return this.mInitXGPermission;
    }

    private final void handleSelectionInCompilation(Function0<Unit> function0) {
        if (C1086670eH8.LIZ) {
            Context context = getContext();
            if (context != null) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                duxAlertDialogBuilder.autoDismiss(true);
                duxAlertDialogBuilder.title("视频将从合集中移除");
                duxAlertDialogBuilder.message("当前视频为公开内容，更改权限视频将自动移出合集");
                duxAlertDialogBuilder.forceHideCloseIcon(true);
                duxAlertDialogBuilder.horizontalButton();
                String string = context.getString(R.string.__res_0x7f116bdf);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                duxAlertDialogBuilder.positiveButton(string, new ALambdaS940S0100000_3(function0, (Function0<Unit>) 32));
                String string2 = context.getString(R.string.__res_0x7f116bd6);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string2, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder.show();
                return;
            }
            return;
        }
        function0.invoke();
    }

    private final void initBottomTextView(View view) {
        if (isVideoConsumerScene() && PermissionPanelPCEntranceExperiment.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_x_res_0x7f0a0c61);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_q_res_0x7f0a12b8);
            if (textView != null) {
                String stringValue = SettingsManager.getInstance().getStringValue("modify_privacy_pc_guide_text", "批量修改作品权限，去");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                textView.setText(stringValue);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_o_res_0x7f0a12b6);
            if (textView2 != null) {
                String stringValue2 = SettingsManager.getInstance().getStringValue("modify_privacy_pc_guide_link", "电脑端管理");
                Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
                textView2.setText(stringValue2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_o_res_0x7f0a12b6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3448));
            }
            mobGuideShow();
        }
    }

    private final void initFunctionLayout(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ((RoundedLinearLayout) _$_findCachedViewById(R.id.jig)).setRadius(UnitUtils.dp2px(12.0d));
        IMExtKt.setBottomMargin(_$_findCachedViewById(R.id.jig), UnitUtils.dp2px(8.0d));
        if (isFunctionSpaceNotEmpty()) {
            _$_findCachedViewById(R.id.jig).setVisibility(0);
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.jig).getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = UnitUtils.dp2px(16.0d);
                    marginLayoutParams.rightMargin = UnitUtils.dp2px(16.0d);
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.jig), marginLayoutParams);
            return;
        }
        _$_findCachedViewById(R.id.jig).setVisibility(8);
    }

    private final void initPermissionItemsFromConfig(View view) {
        this.permissionItemPublic = createSettingItem(view);
        this.permissionItemExclude = createSettingItem(view);
        this.permissionItemFriend = createSettingItem(view);
        this.permissionItemPartSee = createSettingItem(view);
        setPermissionItemPrivate(createSettingItem(view));
        setPermissionItemCloseFriends(createSettingItem(view));
        this.permissionItemDontShare = createSettingItem(view);
        setPermissionItemMate(createSettingItem(view));
        setPermissionItemMateNotShare(createSettingItem(view));
        if (!isNewStory() && !getFromSocialCamera()) {
            initAwemePermissionItemsMap();
        } else {
            initStoryPermissionItemsMap();
        }
    }

    public final void onPartSeeUserSelect(List<User> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (!PrivacyUserSelectListOptDowngrade.isDowngrade()) {
                this.mPartSeeSelectUserList.clear();
            }
            if (this.mSelectedPermission == 4) {
                this.mSelectedPermission = 1;
            } else if (PrivacyUserSelectListOptDowngrade.isDowngrade()) {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "取消设置部分可见").show();
                dismissSafely();
                return;
            }
        } else {
            this.mSelectedPermission = 4;
            this.mPartSeeSelectUserList.clear();
            this.mPartSeeSelectUserList.addAll(list);
        }
        handleSelection("click_confirm");
    }

    private final void addPermissionItemsForNewStyle(View view) {
        String str;
        LinearLayout.LayoutParams layoutParams;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_n);
        this.permissionItemsContainer = viewGroup;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        if (isPublishScene()) {
            if (getFromSocialCamera()) {
                str = "谁可以看";
            } else {
                str = "";
            }
            if (str.length() > 0) {
                DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_o);
                if (duxTextView != null) {
                    duxTextView.setVisibility(0);
                    duxTextView.setText(str);
                    if (getFromSocialCamera()) {
                        ViewGroup.LayoutParams layoutParams2 = duxTextView.getLayoutParams();
                        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.gravity = 1;
                            layoutParams.leftMargin = 0;
                            layoutParams.topMargin = (int) DuxUnitExtensionKt.LJ(8);
                        }
                        duxTextView.setTextSize(17.0f);
                        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
                    }
                }
            } else {
                setItemContainerMarginWhenHeaderGone();
            }
        } else {
            setModifyPermissionDialogTitle();
        }
        initPermissionItemsFromConfig(view);
        if (useMatePermissionStatus()) {
            addPermissionItemView(getAfterPublishNewStoryMatePermissionItemConfig(), !getFromSocialCamera());
            return;
        }
        if (useFriendPermissionStatus()) {
            addPermissionItemView(getAfterPublishNewStoryFriendPermissionItemConfig(), !getFromSocialCamera());
            return;
        }
        if (getHasScheduledPublish()) {
            addPermissionItemView(this.afterScheduledPublishPermissionItemConfig, true);
            return;
        }
        if (useMomentPermissionStatus()) {
            addPermissionItemView(getAfterPublishMomentPermissionItemConfig(), true);
            return;
        }
        if (useNewPermissionStatus()) {
            addPermissionItemView(this.afterPublishPermissionItemConfig, true);
            return;
        }
        List<List<String>> list = PermissionPanelItemConfigExperiment.LIZ;
        Object value = PermissionPanelItemConfigExperiment.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        addPermissionItemView((List) value, true);
    }

    public void com_ss_android_ugc_aweme_privacy_PublishPermissionDialog__onClick$___twin___(View v) {
        boolean zHandlePermissionItemDontShareClick;
        Intrinsics.checkNotNullParameter(v, "v");
        if (NoDoubleClickUtils.LIZ(v, 500L)) {
            return;
        }
        Function0<Boolean> function0 = this.blockPermissionChangeAction;
        if (function0 != null && function0.invoke().booleanValue()) {
            dismissSafely();
            return;
        }
        boolean zIsTipForPrivacy = isTipForPrivacy();
        boolean zIsSpecifiAdType = isSpecifiAdType();
        if (Intrinsics.areEqual(v, this.permissionItemPublic)) {
            handlePermissionItemPublicClick();
        } else if (Intrinsics.areEqual(v, this.permissionItemFriend)) {
            handlePermissionItemFriendClick(zIsSpecifiAdType, zIsTipForPrivacy);
        } else {
            if (Intrinsics.areEqual(v, getPermissionItemPrivate())) {
                zHandlePermissionItemDontShareClick = handlePermissionItemPrivateClick(zIsSpecifiAdType, zIsTipForPrivacy);
            } else if (Intrinsics.areEqual(v, this.permissionItemExclude)) {
                zHandlePermissionItemDontShareClick = handlePermissionItemExcludeClick(zIsSpecifiAdType, zIsTipForPrivacy);
            } else if (Intrinsics.areEqual(v, getPermissionItemCloseFriends())) {
                handlePermissionItemCloseFriendsClick(zIsSpecifiAdType, zIsTipForPrivacy);
            } else if (Intrinsics.areEqual(v, this.permissionItemPartSee)) {
                zHandlePermissionItemDontShareClick = handlePermissionItemPartSeeClick(zIsSpecifiAdType, zIsTipForPrivacy);
            } else if (Intrinsics.areEqual(v, this.permissionItemDontShare)) {
                zHandlePermissionItemDontShareClick = handlePermissionItemDontShareClick(zIsSpecifiAdType, zIsTipForPrivacy);
            } else if (Intrinsics.areEqual(v, getPermissionItemMate())) {
                handlePermissionItemMateClick(zIsSpecifiAdType, zIsTipForPrivacy);
            } else if (Intrinsics.areEqual(v, getPermissionItemMateNotShare())) {
                zHandlePermissionItemDontShareClick = handlePermissionItemDontShareClick(zIsSpecifiAdType, zIsTipForPrivacy);
            } else if (Intrinsics.areEqual(v, _$_findCachedViewById(R.id._80_res_0x7f0a05cb))) {
                handleAdvancedSettingsItemClick();
            } else if (Intrinsics.areEqual(v, _$_findCachedViewById(R.id._5a4_res_0x7f0acb26))) {
                handleXGPermissionItemClick();
            }
            if (!zHandlePermissionItemDontShareClick) {
                return;
            }
        }
        changePermissionItemStatus();
    }

    private final void doSthOnViewCreatedIfMatePanel(View view) {
        String str;
        C1778170wGS c1778170wGS;
        boolean z;
        Object next;
        C1DBH c1dbhCreate;
        InterfaceC1774060w9p interfaceC1774060w9p;
        ViewGroup parent = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        C1DB3 c1db3 = new C1DB3();
        this.matePanel = c1db3;
        final C1DB4 c1db4 = new C1DB4();
        c1db4.LIZ = hasCloseFriendsPermission();
        c1db4.LIZIZ = getMHidePrivateItem();
        c1db4.LIZJ = getDontShareNum();
        c1db4.LIZLLL = this.mAweme;
        c1db4.LJ = isPublishScene();
        C2255641DAh c2255641DAh = allParam;
        if (c2255641DAh != null) {
            str = c2255641DAh.LJIIIIZZ;
        } else {
            str = null;
        }
        c1db4.LJI = str;
        if (SettingsManager.getInstance().getBooleanValue("mate_permission_panel_advance_item_fix", true)) {
            c1db4.LJFF = getCanShowAdvanceItem();
        }
        c1db4.LJII = isMoment();
        C2255641DAh c2255641DAh2 = allParam;
        if (c2255641DAh2 != null) {
            c1778170wGS = c2255641DAh2.LJJIII;
        } else {
            c1778170wGS = null;
        }
        c1db4.LJIIIIZZ = c1778170wGS;
        if (isNewStory() || (isPublishScene() && (getFromSocialCamera() || isFromMomentCamera()))) {
            z = true;
        } else {
            z = false;
        }
        c1db4.LJIIIZ = z;
        c1db4.LJIIJ = new ALambdaS879S0100000_48(this, 403);
        c1db4.LJIIJJI = MapsKt__MapsKt.mapOf(TuplesKt.to("mate", 163), TuplesKt.to("close_friend", Integer.valueOf(getCloseFriendsPermissionStatus())), TuplesKt.to("private", 1), TuplesKt.to("mate_not_share", Integer.valueOf(getItemDontSharePermissionValue())));
        Intrinsics.checkNotNull(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panel init, ");
        sb.append(c1db4);
        C1DBT.LIZ(StringBuilderCache.release(sb));
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2255861DBd c2255861DBd = new C2255861DBd(context);
        c1db3.LIZ = c2255861DBd;
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new C1DBY[]{new C1DBY(c1db4) { // from class: X.1DB6
            public final C1DB4 LIZ;

            @Override // X.C1DBY
            public final boolean LIZ() {
                C1DB4 c1db42 = this.LIZ;
                if (!c1db42.LJ && C21629519e6.LJIJI(c1db42.LIZLLL)) {
                    return true;
                }
                return false;
            }

            @Override // X.C1DBY
            public final C1DBH create() {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("close_friend");
                arrayList2.add("mate");
                arrayList.add(new MatePublishPermissionItemGroup(arrayList2));
                C1DBH c1dbh = new C1DBH(arrayList, this.LIZ);
                String strLJII = MatePermissionPanelSettings.LIZ().LJII();
                if (strLJII == null) {
                    strLJII = "";
                }
                if (strLJII.length() == 0) {
                    strLJII = "谁可以看";
                }
                c1dbh.LIZJ = strLJII;
                return c1dbh;
            }

            {
                Intrinsics.checkNotNullParameter(c1db4, "panelContext");
                this.LIZ = c1db4;
            }
        }, new C1DBY(c1db4) { // from class: X.1DB5
            public final C1DB4 LIZ;

            @Override // X.C1DBY
            public final boolean LIZ() {
                C1DB4 c1db42 = this.LIZ;
                if (!c1db42.LJ && C21629519e6.LJJJZ(c1db42.LIZLLL)) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
            @Override // X.C1DBY
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1DBH create() {
                /*
                    r5 = this;
                    X.1DBX r4 = new X.1DBX
                    X.1DB4 r0 = r5.LIZ
                    r4.<init>(r0)
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.lang.String r0 = "mate"
                    r1.add(r0)
                    X.1DB4 r0 = r4.LIZ
                    boolean r0 = r0.LIZ
                    if (r0 == 0) goto L21
                    java.lang.String r0 = "close_friend"
                    r1.add(r0)
                L21:
                    X.1DB4 r0 = r4.LIZ
                    boolean r0 = r0.LIZIZ
                    if (r0 != 0) goto L2c
                    java.lang.String r0 = "private"
                    r1.add(r0)
                L2c:
                    java.lang.String r0 = "mate_not_share"
                    r1.add(r0)
                    com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup r0 = new com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup
                    r0.<init>(r1)
                    r2.add(r0)
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    boolean r0 = X.C3301019s.LIZ()
                    if (r0 == 0) goto L97
                    X.1DB4 r1 = r4.LIZ
                    boolean r0 = r1.LJ
                    if (r0 != 0) goto L5c
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZLLL
                    if (r0 == 0) goto L97
                    boolean r0 = X.C21629519e6.LJJJZ(r0)
                    if (r0 == 0) goto L97
                    X.118W r0 = X.C118W.LIZIZ
                    boolean r0 = r0.LJFF()
                    if (r0 == 0) goto L97
                L5c:
                    com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup r1 = new com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup
                    r1.<init>(r3)
                    java.util.List<java.lang.String> r0 = r1.LIZ
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L6e
                    r2.add(r1)
                L6e:
                    X.1DBH r3 = new X.1DBH
                    X.1DB4 r0 = r4.LIZ
                    r3.<init>(r2, r0)
                    com.ss.android.ugc.aweme.familiar.service.BrandService r2 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
                    X.1DBc r0 = com.ss.android.ugc.aweme.privacy.experminent.MatePermissionPanelSettings.LIZ()
                    java.lang.String r1 = r0.LJIIIIZZ()
                    if (r1 != 0) goto L83
                    java.lang.String r1 = ""
                L83:
                    int r0 = r1.length()
                    if (r0 != 0) goto L8b
                    java.lang.String r1 = "修改{social_brand}权限"
                L8b:
                    java.lang.String r1 = r2.getString(r1)
                    java.lang.String r0 = "<set-?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    r3.LIZJ = r1
                    return r3
                L97:
                    X.1DB4 r0 = r4.LIZ
                    boolean r0 = r0.LJFF
                    if (r0 == 0) goto L5c
                    java.lang.String r0 = "advance_setting"
                    r3.add(r0)
                    goto L5c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DB5.create():X.1DBH");
            }

            {
                Intrinsics.checkNotNullParameter(c1db4, "panelContext");
                this.LIZ = c1db4;
            }
        }, new C1DBY(c1db4) { // from class: X.1DB8
            public final C1DB4 LIZ;

            @Override // X.C1DBY
            public final boolean LIZ() {
                C1778170wGS c1778170wGS2;
                C1DB4 c1db42 = this.LIZ;
                if (c1db42.LJ || ((c1778170wGS2 = c1db42.LJIIIIZZ) != null && c1778170wGS2.LIZ)) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
            @Override // X.C1DBY
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1DBH create() {
                /*
                    r5 = this;
                    X.1DBW r3 = new X.1DBW
                    X.1DB4 r0 = r5.LIZ
                    r3.<init>(r0)
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    X.1DB4 r0 = r3.LIZ
                    X.0wGS r0 = r0.LJIIIIZZ
                    if (r0 == 0) goto L65
                    boolean r0 = r0.LIZ
                    r1 = 1
                    if (r0 != r1) goto L65
                L17:
                    java.lang.String r4 = "close_friend"
                    java.lang.String r0 = "mate"
                    if (r1 == 0) goto L3e
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r1.add(r0)
                    X.1DB4 r0 = r3.LIZ
                    boolean r0 = r0.LIZ
                    if (r0 == 0) goto L2e
                    r1.add(r4)
                L2e:
                    com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup r0 = new com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup
                    r0.<init>(r1)
                L33:
                    r2.add(r0)
                    X.1DBH r1 = new X.1DBH
                    X.1DB4 r0 = r3.LIZ
                    r1.<init>(r2, r0)
                    return r1
                L3e:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r1.add(r0)
                    X.1DB4 r0 = r3.LIZ
                    boolean r0 = r0.LIZ
                    if (r0 == 0) goto L4f
                    r1.add(r4)
                L4f:
                    X.1DB4 r0 = r3.LIZ
                    boolean r0 = r0.LIZIZ
                    if (r0 != 0) goto L5a
                    java.lang.String r0 = "private"
                    r1.add(r0)
                L5a:
                    java.lang.String r0 = "mate_not_share"
                    r1.add(r0)
                    com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup r0 = new com.ss.android.ugc.aweme.privacy.permissions.mate.data.MatePublishPermissionItemGroup
                    r0.<init>(r1)
                    goto L33
                L65:
                    r1 = 0
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DB8.create():X.1DBH");
            }

            {
                Intrinsics.checkNotNullParameter(c1db4, "panelContext");
                this.LIZ = c1db4;
            }
        }}).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1DBY) next).LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1DBY c1dby = (C1DBY) next;
        if (c1dby != null && (c1dbhCreate = c1dby.create()) != null) {
            c1db3.LIZJ = c1dbhCreate;
            c2255861DBd.LIZ(c1dbhCreate, this);
            parent.addView(c2255861DBd, new ViewGroup.LayoutParams(-1, -2));
            C1778170wGS c1778170wGS2 = c1dbhCreate.LIZIZ.LJIIIIZZ;
            if (c1778170wGS2 != null && c1778170wGS2.LIZ && (interfaceC1774060w9p = c1778170wGS2.LIZIZ) != null) {
                parent.addView(interfaceC1774060w9p.getView());
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("panel init failed, ");
            sb2.append(c1db4);
            sb2.append(", factory not found");
            C1DBT.LIZ(StringBuilderCache.release(sb2));
        }
        registerItemClickCompat(c1db3, "mate", new ALambdaS984S0100000_48(this, 61));
        registerItemClickCompat(c1db3, "close_friend", new ALambdaS984S0100000_48(this, 62));
        registerItemClickCompat(c1db3, "private", new ALambdaS984S0100000_48(this, 63));
        registerItemClickCompat(c1db3, "mate_not_share", new ALambdaS984S0100000_48(this, 64));
        c1db3.LIZIZ("advance_setting", new ALambdaS932S0100000_48(this, 316));
        c1db3.LIZIZ("story_setting", new ALambdaS932S0100000_48(this, 317));
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 318);
        InterfaceC2255841DBb interfaceC2255841DBbLIZ = c1db3.LIZ("mate_not_share");
        if (interfaceC2255841DBbLIZ != null) {
            interfaceC2255841DBbLIZ.setSubtitleClickListener(aLambdaS932S0100000_48);
        }
        initPermissionStateAtMatePanel();
        doSthAtBothPanel();
    }

    public final void handleSelection(String str) {
        boolean z;
        boolean z2;
        int i;
        int allowRecommend = getAllowRecommend();
        int i2 = this.mSelectedPermission;
        int nearbyPermission = getNearbyPermission(i2);
        if (needRemember()) {
            if (i2 != 3) {
                ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZJ(false);
                clearExcludeCacheIfNeed();
            }
            AsyncService.Companion companion = AsyncService.Companion;
            ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZ(i2);
            List<String> mutableList = null;
            if (i2 != 4) {
                ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LJFF(null);
                if (i2 == 146 || i2 == 164) {
                    C1DBC privacySettingsKevaProxy = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy();
                    List<String> list = this.mDontShareSelectUidList;
                    if (list != null) {
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                    }
                    privacySettingsKevaProxy.LIZIZ(mutableList);
                }
            } else {
                ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LJFF(CollectionsKt___CollectionsKt.toMutableList((Collection) this.mPartSeeSelectUserList));
            }
            ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZIZ(null);
        }
        int i3 = this.mSelectedPermission;
        if (i3 != 146 && i3 != 164 && i3 != 3) {
            this.mDontShareSelectUidList.clear();
        }
        int i4 = this.mSelectedPermission;
        List<User> list2 = this.mSelectedUserList;
        int i5 = this.mInitPermission;
        List<User> list3 = this.mPartSeeSelectUserList;
        if (this.closeFriendsPermissionChanged && i4 == getCloseFriendsPermissionStatus()) {
            z = true;
        } else {
            z = false;
        }
        int xGPermissionWhenExit = getXGPermissionWhenExit(str);
        boolean zIsNewStory = isNewStory();
        List<String> list4 = this.mDontShareSelectUidList;
        if (this.dontSharePermissionChanged && ((i = this.mSelectedPermission) == 146 || i == 164)) {
            z2 = true;
        } else {
            z2 = false;
        }
        C747690TEm c747690TEm = new C747690TEm(i4, list2, allowRecommend, str, i5, nearbyPermission, list3, true, z, xGPermissionWhenExit, zIsNewStory, list4, z2);
        Function1<? super C747690TEm, Unit> function1 = this.onPermissionSetListener;
        if (function1 != null) {
            function1.invoke(c747690TEm);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callback onDismiss:");
        sb.append(c747690TEm);
        RelationLog.i("permission_panel", StringBuilderCache.release(sb));
        int mEnterFrom = getMEnterFrom();
        ALambdaS13S0002000_48 aLambdaS13S0002000_48 = new ALambdaS13S0002000_48(allowRecommend, nearbyPermission, 1);
        C2255541D9x c2255541D9x = new C2255541D9x(mEnterFrom, "可见性弹窗消失", i2);
        aLambdaS13S0002000_48.invoke(c2255541D9x);
        C2255521D9v.LJI(new C2255531D9w(c2255541D9x));
        if (!getBanDismissAfterClick()) {
            dismissSafely();
        } else {
            changePermissionItemStatus();
        }
    }

    public final void onUserSelected(List<? extends User> list) {
        if (C410370FwG.LIZ(list)) {
            if (this.mSelectedPermission == 3) {
                this.mSelectedPermission = 0;
                this.mSelectedUserList.clear();
                if (needRemember()) {
                    ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZJ(false);
                    clearExcludeCacheIfNeed();
                }
                changePermissionItemStatus();
                handleSelection("click_confirm");
                return;
            }
            if (PrivacyUserSelectListOptDowngrade.isDowngrade()) {
                dismissAllowingStateLoss();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f116bd7)).show();
                return;
            } else {
                this.mSelectedUserList.clear();
                if (needRemember()) {
                    ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZJ(false);
                    clearExcludeCacheIfNeed();
                }
                changePermissionItemStatus();
                handleSelection("click_confirm");
                return;
            }
        }
        this.mSelectedUserList.clear();
        if (list != null) {
            for (User user : list) {
                if (user instanceof User) {
                    this.mSelectedUserList.add(user);
                    if (!TextUtils.isEmpty(user.getNickname())) {
                        user.getNickname();
                    }
                }
            }
        }
        this.mSelectedPermission = 3;
        if (needRemember()) {
            AsyncService.Companion companion = AsyncService.Companion;
            ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZJ(true);
            ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZLLL(this.mSelectedUserList);
        }
        String first = C1068980dob.LIZ(this.mSelectedUserList.size(), this.mSelectedUserList).getFirst();
        String second = C1068980dob.LIZ(this.mSelectedUserList.size(), this.mSelectedUserList).getSecond();
        NewPermissionSettingItem newPermissionSettingItem = this.permissionItemExclude;
        if (newPermissionSettingItem != null) {
            NewPermissionSettingItem.L1(newPermissionSettingItem, 3, first, second, null, Integer.valueOf(this.mSelectedUserList.size()), 8);
        }
        changePermissionItemStatus();
        handleSelection("click_confirm");
        dismissSafely();
    }

    public static void com_ss_android_ugc_aweme_privacy_PublishPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PublishPermissionDialog publishPermissionDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_privacy_PublishPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(publishPermissionDialog, view);
        } else {
            OperateMonitor.onClick(view, publishPermissionDialog.getClass().getName());
            com_ss_android_ugc_aweme_privacy_PublishPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(publishPermissionDialog, view);
        }
    }

    private final void tryShowRetentionDialog(boolean z, boolean z2) {
        IGoldBoosterDialog iGoldBoosterDialogLIZ;
        String aid;
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            if (C0WV9.LIZ(context) != null && (iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ()) != null) {
                Activity activity = (Activity) context;
                Aweme aweme = this.mAweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                iGoldBoosterDialogLIZ.tryShowRetentionDialog(activity, 2, aid, getMEnterFromString(), new ALambdaS13S0120000_48(this, z, z2, 2));
                return;
            }
            return;
        }
        handleClickPrivacyItem(z, z2);
        changePermissionItemStatus();
    }

    public final boolean handlePermissionItemPrivateClick(final boolean z, final boolean z2) {
        if (isNeedShowRetentionDialog()) {
            tryShowRetentionDialog(z2, z);
            return false;
        }
        AdAuthManageHelper adAuthManageHelper = AdAuthManageHelper.LIZ;
        Aweme aweme = this.mAweme;
        adAuthManageHelper.getClass();
        if (AdAuthManageHelper.LIZ(aweme)) {
            AdAuthManageHelper.LIZIZ(getContext(), AdAuthManageHelper.Scene.SET_PRIVATE, this.mAweme, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.privacy.PublishPermissionDialog.handlePermissionItemPrivateClick.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    PublishPermissionDialog.this.handleClickPrivacyItem(z2, z);
                    return Unit.INSTANCE;
                }
            });
            return false;
        }
        handleClickPrivacyItem(z2, z);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3be_res_0x7f0abe92);
        if (textView != null) {
            textView.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f1184c6));
        }
        if (!isUseMateIsolatePanel()) {
            doSthOnViewCreatedIfNotMatePanel(view);
        } else {
            doSthOnViewCreatedIfMatePanel(view);
        }
    }

    public final void showBanPrivacyConfirmDialog(Activity activity, Function0<Unit> executor) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executor, "executor");
        DmtDialog.Builder builder = new DmtDialog.Builder(activity);
        builder.setMessage(R.string.__res_0x7f116bd4);
        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS552S0100000_28(executor, 14));
        builder.create().showDefaultDialog();
    }

    public static void com_ss_android_ugc_aweme_privacy_PublishPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PublishPermissionDialog publishPermissionDialog, View view) {
        String simpleName;
        publishPermissionDialog.com_ss_android_ugc_aweme_privacy_PublishPermissionDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(publishPermissionDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.pub14", "com_ss_android_ugc_aweme_privacy_PublishPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void handlePermissionItemFriendClick(boolean z, boolean z2) {
        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 408);
        if (z2) {
            if (z) {
                DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116bd3).show();
            } else {
                Activity activityLIZ = C0WV9.LIZ(getContext());
                if (activityLIZ != null) {
                    showBanPrivacyConfirmDialog(activityLIZ, aLambdaS879S0100000_48);
                }
            }
            dismissSafely();
            return;
        }
        if (getMIsPaidToWatch()) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116c0e).show();
            dismissSafely();
            return;
        }
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.getMixInfo() != null) {
            handleSelectionInCompilation(new ALambdaS573S0200000_48((Function0) aLambdaS879S0100000_48, (Function0<Unit>) this, (PublishPermissionDialog) 70));
            return;
        }
        AdAuthManageHelper adAuthManageHelper = AdAuthManageHelper.LIZ;
        Aweme aweme2 = this.mAweme;
        adAuthManageHelper.getClass();
        if (AdAuthManageHelper.LIZ(aweme2)) {
            AdAuthManageHelper.LIZIZ(getContext(), AdAuthManageHelper.Scene.SET_PRIVATE, this.mAweme, new ALambdaS573S0200000_48((Function0) aLambdaS879S0100000_48, (Function0<Unit>) this, (PublishPermissionDialog) 71));
        } else {
            aLambdaS879S0100000_48.invoke();
            dismissSafely();
        }
    }

    private final boolean handlePermissionItemPartSeeClick(boolean z, boolean z2) {
        MixStruct mixInfo;
        if (z && z2) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116bd3).show();
            dismissSafely();
            return true;
        }
        if (getMIsPaidToWatch()) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116c0e).show();
            dismissSafely();
            return true;
        }
        if (!C410370FwG.LIZ(this.mPartSeeSelectUserList) && this.mSelectedPermission != 4) {
            this.mSelectedPermission = 4;
            handleSelection("click_confirm");
            return true;
        }
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        if (mixInfo != null) {
            handleSelectionInCompilation(new ALambdaS879S0100000_48(this, 410));
            return false;
        }
        AdAuthManageHelper adAuthManageHelper = AdAuthManageHelper.LIZ;
        Aweme aweme2 = this.mAweme;
        adAuthManageHelper.getClass();
        if (AdAuthManageHelper.LIZ(aweme2)) {
            AdAuthManageHelper.LIZIZ(getContext(), AdAuthManageHelper.Scene.SET_PRIVATE, this.mAweme, new ALambdaS879S0100000_48(this, 411));
            return true;
        }
        startPartSeeActivity();
        return false;
    }

    public final void handleClickPrivacyItem(boolean z, boolean z2) {
        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 404);
        if (z) {
            if (z2) {
                DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116bd3).show();
                dismissSafely();
                return;
            } else {
                Activity activityLIZ = C0WV9.LIZ(getContext());
                if (activityLIZ != null) {
                    showBanPrivacyConfirmDialog(activityLIZ, aLambdaS879S0100000_48);
                }
                dismissSafely();
                return;
            }
        }
        if (getMIsPaidToWatch()) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116c0e).show();
            dismissSafely();
            return;
        }
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.getMixInfo() != null) {
            handleSelectionInCompilation(new ALambdaS573S0200000_48((Function0) aLambdaS879S0100000_48, (Function0<Unit>) this, (PublishPermissionDialog) 67));
        } else {
            aLambdaS879S0100000_48.invoke();
            dismissSafely();
        }
    }

    public final boolean handlePermissionItemDontShareClick(boolean z, boolean z2) {
        MixStruct mixInfo;
        int i;
        if (z && z2) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116bd3).show();
            dismissSafely();
            return true;
        }
        if (getMIsPaidToWatch()) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116c0e).show();
            dismissSafely();
            return true;
        }
        if (!C410370FwG.LIZ(this.mDontShareSelectUidList) && (i = this.mSelectedPermission) != 146 && i != 164) {
            this.mSelectedPermission = getItemDontSharePermissionValue();
            handleSelection("click_confirm");
            return true;
        }
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        if (mixInfo != null) {
            handleSelectionInCompilation(new ALambdaS879S0100000_48(this, 406));
            return false;
        }
        startDontShareActivity();
        return false;
    }

    public final void handlePermissionItemMateClick(boolean z, boolean z2) {
        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 409);
        if (z2) {
            if (z) {
                DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116bd3).show();
            } else {
                Activity activityLIZ = C0WV9.LIZ(getContext());
                if (activityLIZ != null) {
                    showBanPrivacyConfirmDialog(activityLIZ, aLambdaS879S0100000_48);
                }
            }
            dismissSafely();
            return;
        }
        if (getMIsPaidToWatch()) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116c0e).show();
            dismissSafely();
            return;
        }
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.getMixInfo() != null) {
            handleSelectionInCompilation(new ALambdaS573S0200000_48((Function0) aLambdaS879S0100000_48, (Function0<Unit>) this, (PublishPermissionDialog) 72));
            return;
        }
        aLambdaS879S0100000_48.invoke();
        if (getBanDismissAfterClick()) {
            return;
        }
        dismissSafely();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void addPermissionItemView(java.util.List<? extends java.util.List<java.lang.String>> r14, boolean r15) {
        /*
            r13 = this;
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L7
            return
        L7:
            java.util.Iterator r12 = r14.iterator()
        Lb:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r12.next()
            java.util.List r0 = (java.util.List) r0
            android.view.ViewGroup r5 = r13.generatePermissionSectionLayout()
            int r4 = r0.size()
            r3 = 1
            int r4 = r4 - r3
            java.util.Iterator r11 = r0.iterator()
            r2 = 0
        L26:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lb
            java.lang.Object r1 = r11.next()
            int r10 = r2 + 1
            if (r2 >= 0) goto L37
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L37:
            java.lang.String r1 = (java.lang.String) r1
            if (r15 == 0) goto L98
            int r9 = r13.getMEnterFrom()
            int r8 = r13.mInitPermission
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r13.getCurrentAweme()
            java.lang.String r0 = "needCheckedPermissionKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r0 = 2
            if (r8 == r0) goto L98
            r0 = 5
            if (r8 == r0) goto L98
            r0 = 146(0x92, float:2.05E-43)
            if (r8 == r0) goto L98
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r7 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            boolean r0 = r7.LJJLIIIJJI(r0)
            if (r0 != 0) goto L98
            r0 = 163(0xa3, float:2.28E-43)
            if (r8 == r0) goto L98
            r0 = 164(0xa4, float:2.3E-43)
            if (r8 == r0) goto L98
            if (r9 == 0) goto Lad
            if (r9 == r3) goto Lad
            if (r6 == 0) goto L98
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.privacy.experminent.SimpleSocialPermissionDisable.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == r3) goto L98
            boolean r0 = r6.isStory()
            if (r0 != 0) goto L98
            int r0 = r6.is24Story
            if (r0 == r3) goto L98
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r6.getStatus()
            if (r0 == 0) goto L98
            boolean r0 = r0.needRemoveNormalAwemeSocialPermission()
            if (r0 != r3) goto L98
            boolean r0 = X.C2248481Csl.LIZ(r1)
        L96:
            if (r0 != 0) goto Laa
        L98:
            java.util.Map<java.lang.String, android.view.View> r0 = r13.permissionItemsMap
            java.lang.Object r0 = r0.get(r1)
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto Laa
            r5.addView(r0)
            if (r2 >= r4) goto Laa
            r13.addLineView(r5)
        Laa:
            r2 = r10
            goto L26
        Lad:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.privacy.experminent.RemoveSocialPermissionForNormalAweme.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r3) goto L98
            boolean r0 = X.C2248481Csl.LIZ(r1)
            goto L96
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.PublishPermissionDialog.addPermissionItemView(java.util.List, boolean):void");
    }

    private final boolean handlePermissionItemExcludeClick(boolean z, boolean z2) {
        if (z && z2) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116bd3).show();
            dismissSafely();
            return true;
        }
        if (getMIsPaidToWatch()) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116c0e).show();
            dismissSafely();
            return true;
        }
        if (!C410370FwG.LIZ(this.mSelectedUserList) && this.mSelectedPermission != 3) {
            this.mSelectedPermission = 3;
            if (needRemember()) {
                AsyncService.Companion companion = AsyncService.Companion;
                ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZJ(true);
                ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZLLL(this.mSelectedUserList);
            }
            changePermissionItemStatus();
            handleSelection("click_confirm");
            dismissSafely();
            return true;
        }
        AdAuthManageHelper adAuthManageHelper = AdAuthManageHelper.LIZ;
        Aweme aweme = this.mAweme;
        adAuthManageHelper.getClass();
        if (AdAuthManageHelper.LIZ(aweme)) {
            AdAuthManageHelper.LIZIZ(getContext(), AdAuthManageHelper.Scene.SET_PRIVATE, this.mAweme, new ALambdaS879S0100000_48(this, 407));
            return false;
        }
        startExcludeActivity();
        return false;
    }

    public final void handlePermissionItemCloseFriendsClick(boolean z, boolean z2) {
        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 405);
        if (z && z2) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116bd3).show();
            dismissSafely();
            return;
        }
        if (getMIsPaidToWatch()) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116c0e).show();
            dismissSafely();
            return;
        }
        if (shouldShowCloseFriendsGuide()) {
            showCloseFriendsGuide();
            return;
        }
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.getMixInfo() != null) {
            handleSelectionInCompilation(new ALambdaS573S0200000_48((Function0) aLambdaS879S0100000_48, (Function0<Unit>) this, (PublishPermissionDialog) 68));
            return;
        }
        AdAuthManageHelper adAuthManageHelper = AdAuthManageHelper.LIZ;
        Aweme aweme2 = this.mAweme;
        adAuthManageHelper.getClass();
        if (AdAuthManageHelper.LIZ(aweme2)) {
            AdAuthManageHelper.LIZIZ(getContext(), AdAuthManageHelper.Scene.SET_PRIVATE, this.mAweme, new ALambdaS573S0200000_48((Function0) aLambdaS879S0100000_48, (Function0<Unit>) this, (PublishPermissionDialog) 69));
            return;
        }
        aLambdaS879S0100000_48.invoke();
        if (getBanDismissAfterClick()) {
            return;
        }
        dismissSafely();
    }

    private final void registerItemClickCompat(C1DB3 c1db3, String str, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        c1db3.LIZIZ(str, new ALambdaS520S0200000_48(this, (PublishPermissionDialog) function2, (Function2<? super Boolean, ? super Boolean, Unit>) 91));
    }

    public void com_ss_android_ugc_aweme_privacy_PublishPermissionDialog_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PublishPermissionDialog: onActivityResult not ok ");
            sb.append(i2);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (isUseMateIsolatePanel()) {
            i = R.layout.__res_0x7f0d29f4;
        } else {
            i = R.layout.__res_0x7f0d103b;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
        this.mContentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void clickAdvancedSettings(Aweme aweme, String str, String str2, String str3) {
        int awemeType;
        String str4;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = 0;
        }
        User curUser = AccountProxyService.get().userService().getCurUser();
        if (curUser != null && curUser.isSecret()) {
            str4 = "private";
        } else {
            str4 = "public";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("enter_type", "direct_click");
        eventMapBuilderNewBuilder.appendParam("account_type", str4);
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        if (aweme != null && aweme.isMultiImage()) {
            eventMapBuilderNewBuilder.appendParam("content_type", "multi_photo");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_advanced_settings", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog", "clickAdvancedSettings", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
