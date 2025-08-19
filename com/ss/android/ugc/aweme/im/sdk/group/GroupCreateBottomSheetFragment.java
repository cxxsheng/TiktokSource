package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC397190Fb0;
import X.C0G0D;
import X.C0LKR;
import X.C0XDY;
import X.C1435805cv;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1754310vdy;
import X.C1835810xlQ;
import X.C1838770xqC;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C1DEC;
import X.C397780Fbx;
import X.InterfaceC1751310vZ8;
import Y.ACListenerS21S0200000_8;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import Y.ADListenerS698S0100000_4;
import Y.AObjectS148S0100000_8;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class GroupCreateBottomSheetFragment extends BaseSelectFragment<RelationMemberListViewModel> {

    /* renamed from: J, reason: collision with root package name */
    public static final int f10694J = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 4.0f);
    public static final int K = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 46.0f);
    public final String B;
    public final Lazy C;
    public boolean D;
    public BaseSelectListAdapter<IMContact> E;
    public List<? extends IMContact> F;
    public BottomSheetDialog G;
    public final TransmitHandler H;
    public View I;
    public ViewGroup u;
    public ViewGroup v;
    public SearchHeadListView w;
    public SearchHeadListView x;
    public TextView y;
    public View z;
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f10695t = "";
    public boolean A = true;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_create";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean VV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d1840;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupCreateBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupCreateBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        return "TODO";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onSearchViewClickGetFocus() {
        C1848800y6N.LJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.C.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final RecyclerView getMemberListView() {
        ViewGroup viewGroup = this.u;
        if (viewGroup != null) {
            return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
        }
        return null;
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(R.color.BGPrimary, null, false, 1022);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        if (UV().sl1()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final SearchHeadListView WV() {
        SearchHeadListView searchHeadListView = this.w;
        if (searchHeadListView == null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            SearchHeadListView searchHeadListView2 = new SearchHeadListView(context, null, 6);
            this.w = searchHeadListView2;
            return searchHeadListView2;
        }
        return searchHeadListView;
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final void executePadAdaptOperation() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final ViewGroup getDecorView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        BottomSheetDialog bottomSheetDialog = this.G;
        if (bottomSheetDialog != null && (window = bottomSheetDialog.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final DmtStatusView getStatusView() {
        ViewGroup viewGroup;
        if (this.D) {
            viewGroup = this.v;
            if (viewGroup == null) {
                return null;
            }
        } else {
            viewGroup = this.u;
            if (viewGroup == null) {
                return null;
            }
        }
        return (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        QmiHandler.removeCallbacksAndMessages2(this.H, null);
        if (UV().f == 0) {
            PreloadGroupListManager.LIZ("GroupCreateBottomSheetFragment", false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        TextView textView;
        kW(this.y);
        ViewGroup viewGroup = this.v;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fef);
        } else {
            textView = null;
        }
        kW(textView);
    }

    public GroupCreateBottomSheetFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.B = string;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 266));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GroupCreateBottomSheetFragment_<init>_uiHandler");
        this.H = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            this.p = enterRelationParams.d;
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            String str = enterRelationParams2.E;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            this.s = str;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            String str3 = enterRelationParams3.F;
            if (str3 != null) {
                str2 = str3;
            }
            this.f10695t = str2;
            EnterRelationParams enterRelationParams4 = this.k;
            Intrinsics.checkNotNull(enterRelationParams4);
            this.A = enterRelationParams4.V1;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        Object systemService;
        super.initViewModel();
        UV().vl1(3);
        if (UV().f == 0) {
            PreloadGroupListManager.LIZ("GroupCreateBottomSheetFragment", true);
        }
        Context context = getContext();
        if (context != null) {
            systemService = context.getSystemService("accessibility");
        } else {
            systemService = null;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            ((LiveData) UV().N.getValue()).observe(this, new AObjectS148S0100000_8(this, 9));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() {
        if (UV().sl1()) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.title(R.string.__res_0x7f114903);
            builder.desc(R.string.__res_0x7f1148fc);
            dmtDefaultView.setStatus(builder.build());
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                DmtStatusView.Builder builder2 = new DmtStatusView.Builder(getContext());
                builder2.setEmptyView(dmtDefaultView);
                statusView.setBuilder(builder2);
            }
        } else {
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getContext());
                builder3.setEmptyView(createEmptyView());
                statusView2.setBuilder(builder3);
            }
        }
        DmtStatusView statusView3 = getStatusView();
        if (statusView3 != null) {
            statusView3.reset();
        }
        DmtStatusView statusView4 = getStatusView();
        if (statusView4 != null) {
            statusView4.showEmpty();
        }
        DmtStatusView statusView5 = getStatusView();
        if (statusView5 != null) {
            statusView5.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        final boolean z;
        String str;
        Long longOrNull;
        IMUser iMUser;
        String uid;
        IMContact iMContact;
        gW();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            CrashlyticsWrapper.log(4, "GroupCreateFragment", "onTitlebarRightClick isFinishing now,just return!");
            return;
        }
        final List<IMContact> value = UV().f1555m.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        int size = value.size();
        if (size != 1) {
            if (size == 2) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : value) {
                    IMContact iMContact2 = (IMContact) obj;
                    if ((iMContact2 instanceof IMUser) && !PlatformAbility.LIZIZ.getAccount().LIZIZ(((IMUser) iMContact2).getUid())) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == 1) {
                    iMContact = (IMContact) CollectionsKt___CollectionsKt.first((List) arrayList);
                } else {
                    iMContact = null;
                }
                boolean z2 = iMContact instanceof IMUser;
            }
        } else if (CollectionsKt___CollectionsKt.first((List) value) instanceof IMUser) {
        }
        if (Intrinsics.areEqual(this.f10695t, "homepage_familiar") && Intrinsics.areEqual(this.s, "create_group_card")) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(this.f10695t, "homepage_familiar") && Intrinsics.areEqual(this.s, "create_group_card")) {
            str = "17";
        } else {
            str = null;
        }
        showRequestLoading();
        C1854550yFe.LJJJLZIJ(this.s, this.f10695t);
        CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
        final CreateGroupParams createGroupParams = new CreateGroupParams();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
        for (IMContact iMContact3 : value) {
            if ((iMContact3 instanceof IMUser) && (iMUser = (IMUser) iMContact3) != null && (uid = iMUser.getUid()) != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
            } else {
                longOrNull = null;
            }
            arrayList2.add(Long.valueOf(C0G0D.LJII(longOrNull)));
        }
        createGroupParams.addUserIdList(arrayList2);
        if (str != null) {
            createGroupParams.setCreateSource(str);
        }
        createGroupParams.setFrom(this.f10695t);
        createGroupParams.setMobTechnicalExt(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", this.f10695t), TuplesKt.to("enter_method", this.s), TuplesKt.to("call_from", "GroupCreateBottomSheetFragment")));
        createGroupParams.setShowGroupPasswordCard(true);
        createGroupParams.setCallbackForInner(new Function2<Conversation, C1835810xlQ, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment$onTitlebarRightClick$unit$1$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v5, types: [T, com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Conversation conversation, C1835810xlQ c1835810xlQ) {
                int iIntValue;
                String str2;
                String str3;
                Integer statusCode;
                final Conversation conversation2 = conversation;
                C1835810xlQ c1835810xlQ2 = c1835810xlQ;
                this.$this_run.hideRequestLoading();
                String str4 = null;
                if (conversation2 != null) {
                    final GroupCreateBottomSheetFragment groupCreateBottomSheetFragment = this.$this_run;
                    List<IMContact> list = value;
                    boolean z3 = z;
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (c1835810xlQ2 != null) {
                        str2 = c1835810xlQ2.LJ;
                    } else {
                        str2 = null;
                    }
                    ?? r2 = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, str2);
                    if (r2 != 0 && ((statusCode = r2.getStatusCode()) == null || statusCode.intValue() != 0)) {
                        objectRef.element = r2;
                    }
                    String conversationId = conversation2.getConversationId();
                    String str5 = groupCreateBottomSheetFragment.s;
                    String str6 = groupCreateBottomSheetFragment.f10695t;
                    Boolean bool = Boolean.FALSE;
                    if (list.isEmpty()) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = null;
                    }
                    C1848800y6N.LJJIJ(conversationId, "success", str5, str6, null, bool, null, str3, null, null, null, null, null, 130048);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTitlebarRightClick callback: success start->");
                    sb.append(conversation2.getConversationId());
                    CrashlyticsWrapper.log(4, "GroupCreateFragment", StringBuilderCache.release(sb));
                    final Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_chat_create_group_type", "100"));
                    if (z3) {
                        TextView textView = groupCreateBottomSheetFragment.y;
                        if (textView != null) {
                            TimonTransmit.android_view_View_postDelayed(textView, new Runnable() { // from class: X.0Fdz
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                                    Context context = groupCreateBottomSheetFragment.getContext();
                                    if (context == null) {
                                        context = C1740710vI2.LIZJ();
                                    }
                                    C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                                    c0lkr.LIZLLL = conversation2.getConversationId();
                                    c0lkr.LJI = "message";
                                    c0lkr.LJII = "create_group";
                                    EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                                    Ref.ObjectRef<CheckMsgInfo> objectRef2 = objectRef;
                                    businessExtra.setNeedHalfScreen(true);
                                    businessExtra.setEnterFromEnum(9);
                                    businessExtra.setGroupCheckMsg(objectRef2.element);
                                    c0lkr.LJIIIIZZ = businessExtra;
                                    c0lkr.LIZIZ(mapMapOf);
                                    iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                                }
                            }, 500L);
                        }
                    } else {
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        Context context = groupCreateBottomSheetFragment.getContext();
                        if (context == null) {
                            context = C1740710vI2.LIZJ();
                        }
                        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                        c0lkr.LIZLLL = conversation2.getConversationId();
                        c0lkr.LJI = "message";
                        c0lkr.LJII = "create_group";
                        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                        businessExtra.setEnterFromEnum(9);
                        businessExtra.setGroupCheckMsg((CheckMsgInfo) objectRef.element);
                        c0lkr.LJIIIIZZ = businessExtra;
                        c0lkr.LIZIZ(mapMapOf);
                        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                    }
                    if (TextUtils.equals(groupCreateBottomSheetFragment.s, "cell") || TextUtils.equals(groupCreateBottomSheetFragment.s, "cell_onsite")) {
                        C1754270vdu.LJI().forceRefresh();
                    }
                    FragmentActivity activity2 = groupCreateBottomSheetFragment.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                } else {
                    GroupCreateBottomSheetFragment groupCreateBottomSheetFragment2 = this.$this_run;
                    if (c1835810xlQ2 != null) {
                        str4 = c1835810xlQ2.LJ;
                    }
                    CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, str4);
                    if (checkMsgInfo != null) {
                        Context context2 = groupCreateBottomSheetFragment2.getContext();
                        String statusMsg = checkMsgInfo.getStatusMsg();
                        if (statusMsg == null) {
                            statusMsg = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cc);
                            Intrinsics.checkNotNullExpressionValue(statusMsg, "getString(...)");
                        }
                        C1745020vOz.LJ(context2, statusMsg);
                        if (c1835810xlQ2 != null) {
                            Integer statusCode2 = checkMsgInfo.getStatusCode();
                            if (statusCode2 != null) {
                                iIntValue = statusCode2.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            c1835810xlQ2.LJFF = iIntValue;
                            c1835810xlQ2.LJFF = -1;
                        }
                        C1848800y6N.LJJIJ(null, "failure", groupCreateBottomSheetFragment2.s, groupCreateBottomSheetFragment2.f10695t, null, null, null, null, null, null, null, null, null, 131040);
                    } else {
                        C1745020vOz.LJ(groupCreateBottomSheetFragment2.getContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cc));
                        if (c1835810xlQ2 != null) {
                            c1835810xlQ2.LJFF = -1;
                        }
                        C1848800y6N.LJJIJ(null, "failure", groupCreateBottomSheetFragment2.s, groupCreateBottomSheetFragment2.f10695t, null, null, null, null, null, null, null, null, null, 131040);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        createGroupHelper.getClass();
        CreateGroupHelper.LIZ(createGroupParams);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        boolean z;
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1914, null);
        this.w = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w98);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        jW(viewGroup);
        if (C1838770xqC.LIZ() && this.A) {
            z = true;
        } else {
            z = false;
        }
        if (z && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qg0)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fea);
        this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(viewGroup.getContext().getString(R.string.__res_0x7f111245));
        sb.append(',');
        sb.append(viewGroup.getContext().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, StringBuilderCache.release(sb));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j_e);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(viewGroup.getContext().getString(R.string.__res_0x7f114925));
        sb2.append(',');
        sb2.append(viewGroup.getContext().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, StringBuilderCache.release(sb2));
        View view = this.I;
        if (view != null) {
            view.setVisibility(0);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qg1);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.im_ic_manage_my_fans_group_new);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j_f);
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.im_ic_release_friends_new);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", "message");
        C1866710yZG.LJFF("group_face_to_face_show", c1849320y7D.builder());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j_e), new ACListenerS45S0100000_8(this, 55));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qg0), new ACListenerS45S0100000_8(this, 56));
        View view2 = this.I;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2780));
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJJIFFI("enter_method", "list");
        C1866710yZG.LJFF("create_group_cell_show", c1849320y7D2.builder());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j7k), new ACListenerS21S0200000_8(viewInflate, this, 31));
        addHeaderView(viewInflate);
        super.initViews();
        IMViewExtKt.LJIIIIZZ(WV().e, (int) ((4 * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f));
        C1854550yFe.LJJLIIIIJ(UV().f);
        ViewGroup viewGroup2 = this.u;
        if (viewGroup2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.fef);
        } else {
            textView = null;
        }
        this.y = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 2731));
        }
        ViewGroup viewGroup3 = this.u;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.ss__res_0x7f0a7bfb);
        }
        this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
            layoutParams.height = UIUtils.getScreenHeight(getContext());
        }
        View view3 = this.z;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 2732));
        }
        View view4 = this.z;
        if (view4 != null) {
            view4.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0M0z
                @Override // android.view.View.AccessibilityDelegate
                public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(event, "event");
                    super.onPopulateAccessibilityEvent(host, event);
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 24) {
                        host.setImportantForAccessibility(1);
                        if (i >= 28) {
                            host.setScreenReaderFocusable(true);
                        }
                    }
                    host.setContentDescription("关闭");
                    ViewCompat.setAccessibilityDelegate(host, new AccessibilityDelegateCompat() { // from class: X.1CW6
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host2, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host2, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host2, info);
                            info.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, "关闭面板"));
                        }
                    });
                }
            });
        }
        getMAdapter().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Fbu
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                final EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.WV(), R.id.w8m);
                if (editText == null) {
                    return;
                }
                final boolean zIsFocused = editText.isFocused();
                TimonTransmit.android_view_View_postDelayed(this.LIZ.WV(), new Runnable() { // from class: X.0Fbv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (zIsFocused) {
                            editText.requestFocus();
                        }
                    }
                }, 100L);
            }
        });
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onEvent(C397780Fbx event) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && !activity2.isFinishing() && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    public final String hW(int i) throws Resources.NotFoundException {
        if (i > 0) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            String string = context.getResources().getString(R.string.__res_0x7f113c6c, Integer.valueOf(i));
            Intrinsics.checkNotNull(string);
            return string;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        String string2 = context2.getResources().getString(R.string.__res_0x7f11123a);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment$executePadAdaptOperation$1", f = "GroupCreateBottomSheetFragment.kt", i = {}, l = {879}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment$executePadAdaptOperation$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupCreateBottomSheetFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ViewGroup.MarginLayoutParams layoutParams;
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
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ViewGroup viewGroup = GroupCreateBottomSheetFragment.this.u;
            if (viewGroup != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0w2_res_0x7f0aaf16);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                    layoutParams3.topMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams3);
                }
            }
            View view = GroupCreateBottomSheetFragment.this.g;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if (layoutParams4 instanceof RecyclerView.LayoutParams) {
                    layoutParams = (ViewGroup.MarginLayoutParams) layoutParams4;
                } else {
                    layoutParams = null;
                }
                if (layoutParams == null) {
                    layoutParams = new RecyclerView.LayoutParams(-1, -2);
                }
                layoutParams.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(214);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aFLambdaS360S0000000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aFLambdaS360S0000000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }

    public final ViewGroup jW(ViewGroup viewGroup) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SearchHeadListView searchHeadListView = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w98);
        searchHeadListView.setSoftInputMode(16);
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ka__res_0x7f0a4648).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int i = f10694J;
            marginLayoutParams.setMarginStart(i);
            marginLayoutParams.setMarginEnd(i);
            marginLayoutParams.leftMargin = i;
            marginLayoutParams.rightMargin = i;
        }
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c1r);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(searchHeadListView, 2730));
        C1435805cv.LIZJ(frameLayout, viewGroup.getContext().getResources().getString(R.string.__res_0x7f113bee));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w8m)).setHint(R.string.__res_0x7f113c6e);
        KeyboardUtils.LIZ(this, getView(), new C0XDY() { // from class: X.07qd
            public boolean LIZ;

            @Override // X.C0XDY
            public final void onHide() {
                if (!this.LIZ) {
                    return;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(frameLayout, 107));
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.start();
                this.LIZ = false;
            }

            @Override // X.C0XDY
            public final void onShow() {
                if (this.LIZ) {
                    return;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(frameLayout, 108));
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.start();
                this.LIZ = true;
            }
        });
        return viewGroup;
    }

    public final void kW(TextView textView) {
        boolean z;
        String strValueOf;
        if (textView == null) {
            return;
        }
        int iQl1 = UV().ql1();
        if (iQl1 >= 0) {
            z = true;
        } else {
            z = false;
        }
        textView.setEnabled(z);
        if (textView.isEnabled()) {
            textView.setBackgroundResource(R.drawable.__res_0x7f080181);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            textView.setText(hW(iQl1));
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) textView.getText());
            sb.append(", ");
            sb.append(getString(R.string.__res_0x7f113a90));
            strValueOf = StringBuilderCache.release(sb);
        } else {
            textView.setBackgroundResource(R.drawable.im_bg_radius_2_0fffffff_ripple);
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary));
            textView.setText(hW(iQl1));
            strValueOf = String.valueOf(textView.getText());
        }
        C1435805cv.LIZIZ(textView, strValueOf);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSearched(List<? extends IMContact> list) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (this.D) {
            BaseSelectListAdapter<IMContact> baseSelectListAdapter = this.E;
            if (baseSelectListAdapter != null) {
                baseSelectListAdapter.LLLLZLL(list);
            }
            if (list != null && !list.isEmpty()) {
                DmtStatusView statusView = getStatusView();
                if (statusView != null) {
                    statusView.setVisibility(8);
                    return;
                }
                return;
            }
            showEmptyView();
            return;
        }
        View view2 = this.g;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j_e)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
        }
        View view3 = this.g;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yuo)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        View view4 = this.I;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        if (C1838770xqC.LIZ() && (view = this.g) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qg0)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        View view5 = this.g;
        if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.j7k)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (list != null && !list.isEmpty()) {
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                statusView2.setVisibility(8);
            }
        } else {
            showEmptyView();
        }
        getMAdapter().LLLLZLL(list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSelected(List<? extends IMContact> list) {
        int size;
        int size2;
        SearchHeadListView searchHeadListViewWV;
        super.onMemberSelected(list);
        Integer value = UV().l.getValue();
        if (value != null && value.intValue() == 1) {
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            List<? extends IMContact> list2 = this.F;
            if (list2 != null) {
                size2 = list2.size();
            } else {
                size2 = 0;
            }
            IMContact iMContact = null;
            if (size > size2) {
                if (list != null) {
                    iMContact = (IMContact) CollectionsKt___CollectionsKt.lastOrNull((List) list);
                }
                if ((iMContact instanceof IMUser) && iMContact != null) {
                    if (((ArrayList) UV().M).contains(iMContact)) {
                        ((ArrayList) UV().M).remove(iMContact);
                    }
                    ((ArrayList) UV().M).add(0, iMContact);
                    if (this.D) {
                        searchHeadListViewWV = this.x;
                    } else {
                        searchHeadListViewWV = WV();
                    }
                    if (searchHeadListViewWV != null) {
                        searchHeadListViewWV.LIZ();
                        searchHeadListViewWV.LIZJ();
                    }
                }
            }
        }
        BaseSelectListAdapter<IMContact> baseSelectListAdapter = this.E;
        if (baseSelectListAdapter != null) {
            baseSelectListAdapter.notifyDataSetChanged();
        }
        this.F = list;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RecyclerView recyclerView;
        BaseSelectListAdapter<IMContact> baseSelectListAdapter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Bundle arguments;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        ImageView imageView;
        ImageView imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        super.onMemberLoaded(list);
        View view2 = this.g;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j_e)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(0);
        }
        View view3 = this.g;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yuo)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(0);
        }
        if (Intrinsics.areEqual(this.f10695t, "homepage_familiar")) {
            View view4 = this.g;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.qg0)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(8);
            }
            if (Intrinsics.areEqual(this.s, "create_group_card")) {
                View view5 = this.g;
                if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.j_e)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
                }
                View view6 = this.g;
                if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.yuo)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
                }
            }
        } else if (C1838770xqC.LIZ() && this.A && (view = this.g) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qg0)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View view7 = this.I;
        if (view7 != null) {
            view7.setVisibility(0);
        }
        View view8 = this.g;
        if (view8 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.qg1)) != null) {
            imageView2.setImageResource(R.drawable.im_ic_manage_my_fans_group_new);
        }
        View view9 = this.g;
        if (view9 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.j_f)) != null) {
            imageView.setImageResource(R.drawable.im_ic_release_friends_new);
        }
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || ((arguments = getArguments()) != null && !arguments.getBoolean("relation_select_need_create_group", false))) {
            View view10 = this.g;
            if (view10 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.j7k)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        } else {
            View view11 = this.g;
            if (view11 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.j7k)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
            }
        }
        View view12 = this.g;
        if (view12 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.j7t)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment.onMemberLoaded.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view13) {
                    ViewEventTracker.onViewClick(view13);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view13);
                    } else {
                        OperateMonitor.onClick(view13, ViewOnClickListenerC2431791.class.getName());
                        LIZ(this, view13);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0045  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment.ViewOnClickListenerC2431791 r13, android.view.View r14) {
                    /*
                        com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment.this
                        java.lang.String r1 = r0.f10695t
                        java.lang.String r0 = "homepage_familiar"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L45
                        com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment.this
                        java.lang.String r0 = r0.s
                        java.lang.String r6 = "create_group_card"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                        if (r0 == 0) goto L45
                    L18:
                        com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment r4 = com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment.this
                        r5 = r14
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                        com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment r3 = com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment.this
                        java.lang.String r7 = r3.s
                        r8 = 0
                        r0 = 1
                        kotlin.Pair[] r2 = new kotlin.Pair[r0]
                        java.lang.String r1 = "uuid"
                        java.lang.String r0 = r3.B
                        kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                        r0 = 0
                        r2[r0] = r1
                        java.util.HashMap r9 = kotlin.collections.MapsKt.hashMapOf(r2)
                        kotlin.jvm.internal.ALambdaS939S0100000_2 r11 = new kotlin.jvm.internal.ALambdaS939S0100000_2
                        com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment r1 = com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment.this
                        r0 = 46
                        r11.<init>(r1, r0)
                        r12 = 40
                        r10 = r8
                        com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment.eW(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                        goto L4a
                    L45:
                        com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment.this
                        java.lang.String r6 = r0.f10695t
                        goto L18
                    L4a:
                        X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L99
                        boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L99
                        if (r0 == 0) goto La5
                        X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L99
                        boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L99
                        if (r0 == 0) goto La5
                        java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L99
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99
                        r2.<init>()     // Catch: java.lang.Exception -> L99
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L99
                        r2.append(r0)     // Catch: java.lang.Exception -> L99
                        java.lang.String r0 = ",2,"
                        r2.append(r0)     // Catch: java.lang.Exception -> L99
                        java.lang.String r0 = r13.toString()     // Catch: java.lang.Exception -> L99
                        r2.append(r0)     // Catch: java.lang.Exception -> L99
                        r1 = 44
                        r2.append(r1)     // Catch: java.lang.Exception -> L99
                        if (r5 == 0) goto L7c
                        goto L7e
                    L7c:
                        r0 = 0
                        goto L86
                    L7e:
                        java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L99
                        java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L99
                    L86:
                        r2.append(r0)     // Catch: java.lang.Exception -> L99
                        r2.append(r1)     // Catch: java.lang.Exception -> L99
                        r2.append(r3)     // Catch: java.lang.Exception -> L99
                        java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L99
                        X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L99
                        r0.LIZ(r1)     // Catch: java.lang.Exception -> L99
                        return
                    L99:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.i.sd.gr.GroupCreateBottomSheetFragment$onMemberLoaded$1"
                        java.lang.String r2 = "com_ss_android_ugc_aweme_im_sdk_group_GroupCreateBottomSheetFragment$onMemberLoaded$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    La5:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment.ViewOnClickListenerC2431791.LIZ(com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment$onMemberLoaded$1, android.view.View):void");
                }
            });
        }
        View view13 = this.g;
        if (view13 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.j7t)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        }
        if (this.D && (baseSelectListAdapter = this.E) != null) {
            baseSelectListAdapter.LLLLZLL(list);
        }
        if (list != null && !list.isEmpty()) {
            RecyclerView memberListView = getMemberListView();
            if (memberListView != null) {
                memberListView.smoothScrollToPosition(0);
            }
            ViewGroup viewGroup = this.v;
            if (viewGroup != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe)) != null) {
                recyclerView.smoothScrollToPosition(0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int screenHeight;
        ViewParent parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1751310vZ8 pad = platformAbility.getPad();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        BottomSheetDialog bottomSheetDialogLJIILIIL = pad.LJIILIIL(this, context, R.style.__res_0x7f1208a2);
        this.G = bottomSheetDialogLJIILIIL;
        if (bottomSheetDialogLJIILIIL != null) {
            ViewGroup viewGroup = this.u;
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.View");
            bottomSheetDialogLJIILIIL.setContentView(viewGroup);
        }
        BottomSheetDialog bottomSheetDialog = this.G;
        if (bottomSheetDialog != null && (window = bottomSheetDialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f1208ea);
        }
        if (platformAbility.getPad().LJI()) {
            if (platformAbility.getPad().LJIILJJIL(this)) {
                screenHeight = -1;
            } else {
                screenHeight = (Math.min(UIUtils.getScreenHeight(getContext()), UIUtils.getScreenWidth(getContext())) * 3) / 4;
            }
        } else {
            screenHeight = (UIUtils.getScreenHeight(getContext()) * 3) / 4;
        }
        ViewGroup viewGroup2 = this.u;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pl3)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = screenHeight;
        }
        ViewGroup viewGroup3 = this.u;
        View view2 = null;
        if (viewGroup3 != null) {
            parent = viewGroup3.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        BottomSheetBehavior.from(view2).setPeekHeight(UIUtils.getScreenHeight(getContext()));
        BottomSheetDialog bottomSheetDialog2 = this.G;
        if (bottomSheetDialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog2);
        }
        BottomSheetDialog bottomSheetDialog3 = this.G;
        if (bottomSheetDialog3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog3, new ADListenerS698S0100000_4(this, 5));
        }
        super.onViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewOnCreateView;
        } else {
            viewGroup2 = null;
        }
        this.u = viewGroup2;
        if (getContext() == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new FrameLayout(context);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void latestSelectContactCallback(IMContact iMContact, int i, boolean z, boolean z2) {
        String str;
        if (z) {
            if (z2) {
                str = "select";
            } else {
                str = "cancel";
            }
            C1848800y6N.LJJIJL(i, str);
        }
    }
}
