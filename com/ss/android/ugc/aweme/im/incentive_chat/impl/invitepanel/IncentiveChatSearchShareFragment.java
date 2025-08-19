package com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel;

import X.AbstractC1842950xww;
import X.C1672430tVu;
import X.C1754270vdu;
import X.C1843280xxT;
import X.C1844020xyf;
import X.C1847360y43;
import X.C1854690yFs;
import X.C1855070yGU;
import X.C398050FcO;
import X.C555440Ljf;
import X.InterfaceC1843410xxg;
import X.InterfaceC1843480xxn;
import X.InterfaceC1843730xyC;
import X.InterfaceC1847830y4o;
import X.InterfaceC2248001Crz;
import Y.AConsumerS123S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMIncentiveOutShareSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IMIncentiveSearchSharePanelFix;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveChatSearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.OutShareListEntrance;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.view.SearchShareHeadView;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareOutInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import io.reactivex.Observable;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class IncentiveChatSearchShareFragment extends SearchShareFragment implements ActivityStack.OnAppBackGroundListener {
    public volatile boolean addShareModule;
    public OutShareListEntrance entrance;
    public Boolean hasRecMember;
    public boolean isAddedRecUser;
    public boolean isRecReady;
    public View mEmptyView;
    public PitayaTaskInfo pendingTaskInfo;
    public InterfaceC1843410xxg recUserBizModule;
    public View searchHeadContent;
    public ViewGroup shareContainer;
    public View topGuideView;
    public final String TAG = "IncentiveChatSearch";
    public final AbstractC1842950xww<IMContact> mAdapter = new IncentiveChatSearchShareListAdapter(this);
    public final Lazy resUserConfig$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS867S0100000_36(this, 390));
    public final View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0xxd
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            IncentiveChatSearchShareFragment incentiveChatSearchShareFragment = this.a;
            View view2 = incentiveChatSearchShareFragment.mEmptyView;
            if (view2 != null) {
                IMViewExtKt.LJII(view2, incentiveChatSearchShareFragment.getMemberListBottomFromPanel(incentiveChatSearchShareFragment.getMHeaderView()));
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d1830;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/incentive_chat/impl/invitepanel/IncentiveChatSearchShareFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "IncentiveChatSearchShareFragment";
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public void onAppBackground() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public AbstractC1842950xww<IMContact> getMAdapter() {
        return this.mAdapter;
    }

    public final InterfaceC1843480xxn getResUserConfig() {
        return (InterfaceC1843480xxn) this.resUserConfig$delegate.getValue();
    }

    private final PitayaTaskInfo getTaskInfo() {
        Serializable serializable;
        Bundle bundle;
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if (mEnterRelationParams != null && (bundle = mEnterRelationParams.H0) != null) {
            serializable = bundle.getSerializable("im_incentive_task_info");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof PitayaTaskInfo)) {
            return null;
        }
        return (PitayaTaskInfo) serializable;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, com.aweme.im.platform.host.model.pad.IMPadComponent
    public void executePadAdaptOperation() {
        if (!((Boolean) IMIncentiveSearchPanelBgFix.LIZ.getValue()).booleanValue()) {
            super.executePadAdaptOperation();
        }
    }

    public final String getEnterFromFirst() {
        Bundle bundle;
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if (mEnterRelationParams != null && (bundle = mEnterRelationParams.H0) != null) {
            return bundle.getString("enter_from_first");
        }
        return null;
    }

    public final String getEnterFromSecond() {
        Bundle bundle;
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if (mEnterRelationParams != null && (bundle = mEnterRelationParams.H0) != null) {
            return bundle.getString("enter_from_second");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public void onAppForeground() {
        if (this.pendingTaskInfo != null) {
            C1855070yGU.LIZIZ.LJ().LIZJ(this.pendingTaskInfo);
            this.pendingTaskInfo = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ActivityStack.removeAppBackGroundListener(this);
        EventBusWrapper.unregister(this);
        OutShareListEntrance outShareListEntrance = this.entrance;
        if (outShareListEntrance != null) {
            outShareListEntrance.dismiss();
        }
    }

    public final void onLoadFailure() {
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.reset();
        }
        DmtStatusView statusView2 = getStatusView();
        if (statusView2 != null) {
            statusView2.setVisibility(8);
        }
        IMLog.i(this.TAG, "recUser onLoadFailure");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void onSearchViewClickGetFocus() {
        super.onSearchViewClickGetFocus();
        C1855070yGU.LIZIZ.LJFF().LJIIZILJ("search", null, null, true, getEnterFromFirst(), getEnterFromSecond(), null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMPadComponent.Type type() {
        if (((Boolean) IMIncentiveSearchPanelBgFix.LIZ.getValue()).booleanValue()) {
            return IMPadComponent.Type.IPadDialogAdapter;
        }
        return super.type();
    }

    private final void initPanelBg() {
        ViewGroup bottomSheetContentView;
        SimpleDraweeView simpleDraweeView;
        if (!TiktokSkinHelper.isNightMode() && (bottomSheetContentView = getBottomSheetContentView()) != null && (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView, R.id.v_u_res_0x7f0a9218)) != null) {
            simpleDraweeView.setImageURI(C1855070yGU.LIZIZ.LJFF().LJIILL());
            simpleDraweeView.setVisibility(0);
        }
    }

    private final void initUserBizModule() {
        int iLJJIII = C1855070yGU.LIZIZ.LJFF().LJJIII();
        int iLJJIII2 = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getContactService().LJJIII("IncentiveChatSearchShareFragment-initUserBizModule");
        if (iLJJIII >= 0 && iLJJIII2 <= iLJJIII) {
            InterfaceC1847830y4o relation = PlatformAbility.LIZIZ.getRelation();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.recUserBizModule = relation.LJJJJJ(contextRequireContext, new InterfaceC2248001Crz() { // from class: X.0xxb
                public final AbstractC1842950xww LIZ;
                public final InterfaceC1843480xxn LIZIZ;

                @Override // X.InterfaceC2247991Cry
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC2247991Cry
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC2247991Cry
                public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC2247991Cry
                public final InterfaceC1843480xxn LJIILIIL() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC2247991Cry
                public final List<Object> LIZJ() {
                    return this.LIZJ.getMAdapter().mItems;
                }

                @Override // X.InterfaceC2247991Cry
                public final void LJI() {
                    IMLog.i(this.LIZJ.TAG, "onBizError: ");
                    this.LIZJ.onLoadFailure();
                }

                @Override // X.InterfaceC2247991Cry
                public final void LJFF() {
                    IMLog.i(this.LIZJ.TAG, "onBizSuccess");
                    DmtStatusView statusView = this.LIZJ.getStatusView();
                    if (statusView != null) {
                        statusView.reset();
                    }
                    Runnable runnable = this.LIZJ.getMMemberListViewModel().u;
                    if (runnable != null) {
                        runnable.run();
                    }
                }

                @Override // X.InterfaceC2247991Cry
                public final void LJII(boolean z) {
                    LJIIIZ(z);
                }

                @Override // X.InterfaceC2247991Cry
                public final boolean LJIIIIZZ(Object item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return item instanceof IMContact;
                }

                {
                    this.LIZ = this.LIZJ.getMAdapter();
                    this.LIZIZ = this.LIZJ.getResUserConfig();
                }

                public final void LJIIIZ(boolean z) {
                    if (!IMIncentiveSearchSharePanelFix.LIZ()) {
                        return;
                    }
                    this.LIZJ.hasRecMember = Boolean.valueOf(z);
                    if (z) {
                        this.LIZJ.showHeadViewIf(0);
                    } else {
                        if (!this.LIZJ.getMAdapter().getCurrentList().isEmpty()) {
                            return;
                        }
                        this.LIZJ.showEmptyView();
                    }
                }

                @Override // X.InterfaceC2247991Cry
                public final void LIZIZ(boolean z) {
                    String str = this.LIZJ.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onBizEmpty: hasRecUser=");
                    sb.append(z);
                    IMLog.i(str, StringBuilderCache.release(sb));
                    if (z) {
                        DmtStatusView statusView = this.LIZJ.getStatusView();
                        if (statusView != null) {
                            statusView.reset();
                        }
                        DmtStatusView statusView2 = this.LIZJ.getStatusView();
                        if (statusView2 != null) {
                            statusView2.setVisibility(8);
                        }
                        this.LIZJ.showHeadViewIf(0);
                    } else {
                        this.LIZJ.isRecReady = true;
                    }
                    LJIIIZ(z);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void initViewModel() {
        super.initViewModel();
        getMMemberListViewModel().f10857t = this.recUserBizModule;
        C1855070yGU.LIZIZ.LJI().LJIIIZ().observe(this, new C398050FcO(new ALambdaS920S0100000_36(this, 213)));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void initViews() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RecyclerView memberListView;
        initUserBizModule();
        super.initViews();
        initTitleView();
        initPanelBg();
        InterfaceC1843410xxg interfaceC1843410xxg = this.recUserBizModule;
        if (interfaceC1843410xxg != null && (memberListView = getMemberListView()) != null) {
            memberListView.setAdapter(interfaceC1843410xxg.adapter());
        }
        ViewGroup bottomSheetContentView = getBottomSheetContentView();
        if (bottomSheetContentView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView, R.id.w97);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.searchHeadContent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1855070yGU.LIZIZ.LJFF().LJJII(getEnterFromFirst(), getEnterFromSecond());
        ActivityStack.addAppBackGroundListener(this);
    }

    private final void initTitleView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        TextView textView2;
        DraweeView draweeView;
        ViewGroup bottomSheetContentView = getBottomSheetContentView();
        String strLJIIL = null;
        if (bottomSheetContentView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView, R.id._0yi_res_0x7f0aaf54);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.topGuideView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z = false;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        ViewGroup bottomSheetContentView2 = getBottomSheetContentView();
        if (bottomSheetContentView2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView2, R.id.hor);
        } else {
            textView = null;
        }
        ViewGroup bottomSheetContentView3 = getBottomSheetContentView();
        if (bottomSheetContentView3 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView3, R.id.ke_);
        } else {
            textView2 = null;
        }
        ViewGroup bottomSheetContentView4 = getBottomSheetContentView();
        if (bottomSheetContentView4 != null) {
            draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView4, R.id.hm4);
        } else {
            draweeView = null;
        }
        Typeface douyinTextFont = getDouyinTextFont(getContext(), "DouyinSansBold.otf");
        if (textView != null) {
            textView.setTypeface(douyinTextFont);
            textView.setText(C1855070yGU.LIZIZ.LJFF().getPanelTitle());
        }
        if (textView2 != null) {
            textView2.setText(C1855070yGU.LIZIZ.LJFF().LJIIJJI());
        }
        C1854690yFs uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig();
        if (uIConfig == null || (strLJIIL = uIConfig.LJIIL()) == null || strLJIIL.length() == 0) {
            z = true;
        }
        if (z) {
            if (draweeView != null) {
                draweeView.setImageDrawable(ContextCompat.getDrawable(draweeView.getContext(), R.drawable.im_incentive_private_panel_icon));
            }
        } else {
            if (draweeView == null) {
                return;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(draweeView);
            c555440Ljf.LIZ("cause_IncentiveChatSearchShareFragment");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = strLJIIL;
            ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_CENTER;
            frescoLoadParams.LJJIJIIJIL = scaleType;
            frescoLoadParams.LJJIIJZLJL = scaleType;
            frescoLoadParams.LJJIIZI = scaleType;
            c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(draweeView.getContext(), R.drawable.im_incentive_private_panel_icon);
            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(draweeView.getContext(), R.drawable.im_incentive_private_panel_icon);
            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public View createEmptyView() {
        View viewCreateEmptyView;
        FrameLayout.LayoutParams layoutParams;
        DmtStatusView statusView = getStatusView();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (statusView != null) {
            layoutParams2 = statusView.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(statusView2, layoutParams);
            }
        }
        View view = this.mEmptyView;
        if (view != null) {
            return view;
        }
        if (((Boolean) IMIncentiveOutShareSetting.LIZ.getValue()).booleanValue() && !IMIncentiveSearchSharePanelFix.LIZ()) {
            Context context = getContext();
            if (context != null) {
                viewCreateEmptyView = new C1844020xyf(context, this.entrance, false, 22);
                this.mEmptyView = viewCreateEmptyView;
            } else {
                viewCreateEmptyView = super.createEmptyView();
            }
        } else {
            final Context context2 = getContext();
            if (context2 != null) {
                if (IMIncentiveSearchSharePanelFix.LIZ()) {
                    final int value = ShareScene.PRIVATE.getValue();
                    viewCreateEmptyView = new LinearLayout(context2, value) { // from class: X.0xyh
                        public DuxTextView a;
                        public DuxTextView b;
                        public FrameLayout c;
                        public DuxTextView d;

                        @Override // android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveShareNewEmptyView", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveShareNewEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            Observable<Unit> observableThrottleClick;
                            super(context2, null, 0);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d182e, this, true);
                            this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fw6);
                            this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ho1);
                            this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ip1);
                            this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ip2);
                            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                                DuxTextView duxTextView = this.a;
                                if (duxTextView != null) {
                                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                                }
                                DuxTextView duxTextView2 = this.b;
                                if (duxTextView2 != null) {
                                    duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                                }
                                DuxTextView duxTextView3 = this.d;
                                if (duxTextView3 != null) {
                                    duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                                }
                                FrameLayout frameLayout = this.c;
                                if (frameLayout != null) {
                                    frameLayout.setBackgroundResource(R.drawable.__res_0x7f080d2a);
                                }
                            } else {
                                DuxTextView duxTextView4 = this.a;
                                if (duxTextView4 != null) {
                                    duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                                }
                                DuxTextView duxTextView5 = this.b;
                                if (duxTextView5 != null) {
                                    duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
                                }
                                DuxTextView duxTextView6 = this.d;
                                if (duxTextView6 != null) {
                                    duxTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                                }
                                FrameLayout frameLayout2 = this.c;
                                if (frameLayout2 != null) {
                                    frameLayout2.setBackgroundResource(R.drawable.__res_0x7f080d2b);
                                }
                            }
                            boolean z = value == ShareScene.PRIVATE.getValue();
                            FrameLayout frameLayout3 = this.c;
                            if (frameLayout3 != null && (observableThrottleClick = ViewKt.throttleClick(frameLayout3, 1024L)) != null) {
                                observableThrottleClick.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS104S0110000_36(this, z, 5), 27), new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(410), 27));
                            }
                        }
                    };
                } else {
                    final int value2 = ShareScene.PRIVATE.getValue();
                    viewCreateEmptyView = new LinearLayout(context2, value2) { // from class: X.0xyg
                        public FrameLayout a;
                        public DuxTextView b;
                        public DuxTextView c;
                        public FrameLayout d;
                        public DuxTextView e;
                        public SearchShareHeadView f;

                        @Override // android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveShareEmptyView", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveShareEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            Observable<Unit> observableThrottleClick;
                            FrameLayout frameLayout;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            super(context2, null, 0);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d182d, this, true);
                            this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.how);
                            this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fw6);
                            this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ho1);
                            this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ip1);
                            this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ip2);
                            SearchShareHeadView searchShareHeadView = (SearchShareHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hov);
                            this.f = searchShareHeadView;
                            if (searchShareHeadView != null) {
                                searchShareHeadView.setEnabled(false);
                            }
                            SearchShareHeadView searchShareHeadView2 = this.f;
                            if (searchShareHeadView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchShareHeadView2, R.id.w8m)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(false);
                            }
                            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                                DuxTextView duxTextView = this.b;
                                if (duxTextView != null) {
                                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                                }
                                DuxTextView duxTextView2 = this.c;
                                if (duxTextView2 != null) {
                                    duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                                }
                                DuxTextView duxTextView3 = this.e;
                                if (duxTextView3 != null) {
                                    duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                                }
                                FrameLayout frameLayout2 = this.d;
                                if (frameLayout2 != null) {
                                    frameLayout2.setBackgroundResource(R.drawable.__res_0x7f080d2a);
                                }
                            } else {
                                DuxTextView duxTextView4 = this.b;
                                if (duxTextView4 != null) {
                                    duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                                }
                                DuxTextView duxTextView5 = this.c;
                                if (duxTextView5 != null) {
                                    duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
                                }
                                DuxTextView duxTextView6 = this.e;
                                if (duxTextView6 != null) {
                                    duxTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                                }
                                FrameLayout frameLayout3 = this.d;
                                if (frameLayout3 != null) {
                                    frameLayout3.setBackgroundResource(R.drawable.__res_0x7f080d2b);
                                }
                            }
                            View viewLJIIJ = C1855070yGU.LIZIZ.LJFF().LJIIJ(getContext(), value2, null, null, null);
                            if (viewLJIIJ != null && (frameLayout = this.a) != null) {
                                frameLayout.addView(viewLJIIJ);
                            }
                            boolean z = value2 == ShareScene.PRIVATE.getValue();
                            FrameLayout frameLayout4 = this.d;
                            if (frameLayout4 != null && (observableThrottleClick = ViewKt.throttleClick(frameLayout4, 1024L)) != null) {
                                observableThrottleClick.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS104S0110000_36(this, z, 4), 26), new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(409), 26));
                            }
                        }
                    };
                }
                this.mEmptyView = viewCreateEmptyView;
            } else {
                viewCreateEmptyView = super.createEmptyView();
            }
        }
        if (IMIncentiveSearchSharePanelFix.LIZ()) {
            View view2 = this.mEmptyView;
            if (view2 != null) {
                IMViewExtKt.LJII(view2, getMemberListBottomFromPanel(getMHeaderView()));
            }
            View mHeaderView = getMHeaderView();
            if (mHeaderView != null) {
                mHeaderView.addOnLayoutChangeListener(this.onLayoutChangeListener);
            }
        }
        return viewCreateEmptyView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public View createHeaderView() {
        ViewGroup viewGroup;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        String taskId;
        String taskGroupId;
        String taskToken;
        String taskToken2;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d191f, null);
        Integer num = 0;
        num.intValue();
        if (!((Boolean) IMIncentiveSearchPanelBgFix.LIZ.getValue()).booleanValue()) {
            num = null;
        }
        this.shareContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x4j);
        if (!this.addShareModule) {
            if (((Boolean) IMIncentiveOutShareSetting.LIZ.getValue()).booleanValue()) {
                MangoShareOutInfo mangoShareOutInfo = new MangoShareOutInfo();
                mangoShareOutInfo.setActivityType("MangoIncentiveChat");
                Pair[] pairArr = new Pair[4];
                PitayaTaskInfo taskInfo = getTaskInfo();
                String str = "";
                if (taskInfo == null || (taskId = taskInfo.getTaskId()) == null) {
                    taskId = "";
                }
                pairArr[0] = TuplesKt.to("mango_task_id", taskId);
                PitayaTaskInfo taskInfo2 = getTaskInfo();
                if (taskInfo2 == null || (taskGroupId = taskInfo2.getTaskGroupId()) == null) {
                    taskGroupId = "";
                }
                pairArr[1] = TuplesKt.to("mango_group", taskGroupId);
                PitayaTaskInfo taskInfo3 = getTaskInfo();
                if (taskInfo3 == null || (taskToken = taskInfo3.getTaskToken()) == null) {
                    taskToken = "";
                }
                pairArr[2] = TuplesKt.to("mango_token", taskToken);
                PitayaTaskInfo taskInfo4 = getTaskInfo();
                if (taskInfo4 != null) {
                    taskToken2 = taskInfo4.getTaskToken();
                } else {
                    taskToken2 = null;
                }
                if (!TextUtils.isEmpty(taskToken2)) {
                    str = "mango_reflow";
                }
                pairArr[3] = TuplesKt.to("token_enter_from", str);
                mangoShareOutInfo.setExt(MapsKt__MapsKt.hashMapOf(pairArr));
                OutShareListEntrance outShareListEntrance = new OutShareListEntrance(mangoShareOutInfo, new InterfaceC1843730xyC() { // from class: X.0xxc
                    @Override // X.InterfaceC1843730xyC
                    public final void LIZ(int i, Function2 function2) {
                        C1855070yGU.LIZIZ.LJFF().LJJIIJZLJL(i, this.LIZ.getEnterFromFirst(), this.LIZ.getEnterFromSecond());
                        function2.invoke(null, null);
                    }
                }, Boolean.TRUE, MapsKt__MapsKt.mapOf(TuplesKt.to("activity_name", "incentive_chat"), TuplesKt.to("enter_from", "incentive_chat_friends_panel"), TuplesKt.to("enter_method", "click_incentive_chat_friends_panel")), AFLambdaS334S0000000_36.get$arr$(393));
                this.entrance = outShareListEntrance;
                Context context = viewInflate.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View contentView = outShareListEntrance.getContentView(context, null);
                if (contentView != null) {
                    this.addShareModule = true;
                    ViewGroup viewGroup2 = this.shareContainer;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    ViewGroup viewGroup3 = this.shareContainer;
                    if (viewGroup3 != null) {
                        viewGroup3.addView(contentView);
                    }
                    OutShareListEntrance outShareListEntrance2 = this.entrance;
                    if (outShareListEntrance2 != null) {
                        outShareListEntrance2.show();
                    }
                }
            } else {
                C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                View viewLJIIJ = c1855070yGU.LJFF().LJIIJ(viewInflate.getContext(), ShareScene.PRIVATE.getValue(), getEnterFromFirst(), getEnterFromSecond(), num);
                if (viewLJIIJ != null) {
                    this.addShareModule = true;
                    ViewGroup viewGroup4 = this.shareContainer;
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(0);
                    }
                    ViewGroup viewGroup5 = this.shareContainer;
                    if (viewGroup5 != null) {
                        viewGroup5.addView(viewLJIIJ);
                    }
                    if (c1855070yGU.LJFF().LIZJ()) {
                        ViewGroup viewGroup6 = this.shareContainer;
                        if (viewGroup6 != null) {
                            ViewGroup.LayoutParams layoutParams = viewGroup6.getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                marginLayoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                marginLayoutParams3 = marginLayoutParams2;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup6, marginLayoutParams3);
                        }
                    } else {
                        c1855070yGU.LJFF().LJIIL();
                        if (c1855070yGU.LJFF().LJIJJLI() && (viewGroup = this.shareContainer) != null) {
                            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                float f = 12;
                                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                marginLayoutParams3 = marginLayoutParams;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams3);
                        }
                    }
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        return viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void showEmptyView() {
        if (this.recUserBizModule != null) {
            if (getMMemberListViewModel().ml1()) {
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
            if (IMIncentiveSearchSharePanelFix.LIZ()) {
                if (Intrinsics.areEqual(this.hasRecMember, Boolean.FALSE) && getMAdapter().getCurrentList().isEmpty() && !getMMemberListViewModel().ml1()) {
                    DmtStatusView statusView4 = getStatusView();
                    if (statusView4 != null) {
                        statusView4.setBackgroundResource(0);
                    }
                    DmtStatusView statusView5 = getStatusView();
                    if (statusView5 != null) {
                        LayoutParamsExtKt.LJ(0, statusView5);
                    }
                    DmtStatusView statusView6 = getStatusView();
                    if (statusView6 != null) {
                        statusView6.setVisibility(0);
                    }
                    DmtStatusView statusView7 = getStatusView();
                    if (statusView7 != null) {
                        statusView7.showEmpty();
                    }
                } else if (getMMemberListViewModel().ml1()) {
                    View mHeaderView = getMHeaderView();
                    if (mHeaderView != null) {
                        mHeaderView.removeOnLayoutChangeListener(this.onLayoutChangeListener);
                    }
                    DmtStatusView statusView8 = getStatusView();
                    if (statusView8 != null) {
                        statusView8.setBackgroundResource(R.color.BGPrimary);
                    }
                    DmtStatusView statusView9 = getStatusView();
                    if (statusView9 != null) {
                        LayoutParamsExtKt.LJ(getMemberListBottomFromPanel(this.searchHeadContent), statusView9);
                    }
                    DmtStatusView statusView10 = getStatusView();
                    if (statusView10 != null) {
                        statusView10.setVisibility(0);
                    }
                    DmtStatusView statusView11 = getStatusView();
                    if (statusView11 != null) {
                        statusView11.showEmpty();
                    }
                }
            } else {
                DmtStatusView statusView12 = getStatusView();
                if (statusView12 != null) {
                    statusView12.showEmpty();
                }
                if (this.isRecReady) {
                    DmtStatusView statusView13 = getStatusView();
                    if (statusView13 != null) {
                        statusView13.setVisibility(0);
                    }
                } else {
                    DmtStatusView statusView14 = getStatusView();
                    if (statusView14 != null) {
                        statusView14.setVisibility(8);
                    }
                }
            }
            IMLog.i(this.TAG, "onBizEmpty: showEmptyView");
            return;
        }
        super.showEmptyView();
        if (!IMIncentiveSearchSharePanelFix.LIZ() || !getMMemberListViewModel().ml1()) {
            return;
        }
        View mHeaderView2 = getMHeaderView();
        if (mHeaderView2 != null) {
            mHeaderView2.removeOnLayoutChangeListener(this.onLayoutChangeListener);
        }
        DmtStatusView statusView15 = getStatusView();
        if (statusView15 != null) {
            statusView15.setBackgroundResource(R.color.BGPrimary);
        }
        DmtStatusView statusView16 = getStatusView();
        if (statusView16 == null) {
            return;
        }
        LayoutParamsExtKt.LJ(getMemberListBottomFromPanel(this.searchHeadContent), statusView16);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return super.onCreateDialog(bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1208d7);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void addRecUserListIfLoadDone(List<? extends IMContact> list) {
        super.addRecUserListIfLoadDone(list);
        InterfaceC1843410xxg interfaceC1843410xxg = this.recUserBizModule;
        if (interfaceC1843410xxg == null || this.isAddedRecUser) {
            return;
        }
        this.isAddedRecUser = true;
        interfaceC1843410xxg.LJIIJJI();
        if (!IMIncentiveSearchSharePanelFix.LIZ()) {
            showHeadViewIf(0);
        }
    }

    @Subscribe(sticky = false)
    public final void onCreateCommandEvent(C1847360y43 event) {
        PitayaTaskInfo pitayaTaskInfo;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(event, "event");
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        Serializable serializable = null;
        if (mEnterRelationParams != null && (bundle = mEnterRelationParams.H0) != null) {
            serializable = bundle.getSerializable("im_incentive_task_info");
        }
        if ((serializable instanceof PitayaTaskInfo) && (pitayaTaskInfo = (PitayaTaskInfo) serializable) != null) {
            this.pendingTaskInfo = pitayaTaskInfo;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public C1843280xxT createViewModel(LifecycleOwner lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = UserPublishActiveness.INVALID_VALUE;
        C1672430tVu c1672430tVu = SearchShareFragment.Companion;
        c1672430tVu.getClass();
        int i = SearchShareFragment.DP_56;
        if (i > 0) {
            int searchHeight = getSearchHeight();
            c1672430tVu.getClass();
            int i2 = searchHeight / i;
            intRef.element = i2;
            if (i2 < 15) {
                i2 = 15;
            }
            intRef.element = i2;
        }
        ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(this, intRef, 36);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, getFactory()).get(C1843280xxT.class.getName(), (Class<ViewModel>) C1843280xxT.class);
            aLambdaS509S0200000_36.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of((FragmentActivity) lifecycleOwner, getFactory()).get(C1843280xxT.class.getName(), (Class<ViewModel>) C1843280xxT.class);
            aLambdaS509S0200000_36.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (C1843280xxT) viewModel;
    }

    public final int getMemberListBottomFromPanel(View view) {
        int top;
        Object parent;
        View view2;
        if (view != null) {
            top = view.getBottom();
        } else {
            top = 0;
        }
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        while (view2 != null) {
            top += view2.getTop() + ((int) view2.getTranslationY());
            Object parent2 = view2.getParent();
            if (parent2 instanceof ViewGroup) {
                view2 = (View) parent2;
                if (view2 != null && view2.getId() == R.id.i6l) {
                    IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getMemberListBottomFromPanel: ");
                    sb.append(top);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return top;
                }
            } else {
                view2 = null;
            }
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.INCENTIVE_CHAT;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getMemberListBottomFromPanel: ");
        sb2.append(top);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        return top;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void showHeadViewIf(int i) {
        EditText editText;
        EditText editText2;
        if (IMIncentiveSearchSharePanelFix.LIZ()) {
            if (i == 8) {
                if (Intrinsics.areEqual(this.hasRecMember, Boolean.TRUE)) {
                    return;
                }
            } else if (i == 0) {
                SearchShareHeadView searchHeadListView = getSearchHeadListView();
                if (searchHeadListView != null && (editText = searchHeadListView.getEditText()) != null) {
                    editText.setEnabled(true);
                    editText.setFocusable(true);
                    return;
                }
                return;
            }
            SearchShareHeadView searchHeadListView2 = getSearchHeadListView();
            if (searchHeadListView2 != null && (editText2 = searchHeadListView2.getEditText()) != null) {
                editText2.setEnabled(false);
                editText2.setFocusable(false);
                return;
            }
            return;
        }
        super.showHeadViewIf(i);
    }

    private final Typeface getDouyinTextFont(Context context, String str) {
        if (context == null) {
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            return DEFAULT;
        }
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, str, "dux_typeface");
        if (fontSync == null) {
            Typeface DEFAULT2 = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT2, "DEFAULT");
            return DEFAULT2;
        }
        return fontSync;
    }
}
