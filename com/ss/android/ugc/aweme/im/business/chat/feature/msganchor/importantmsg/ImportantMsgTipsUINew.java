package com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg;

import X.C0K0P;
import X.C1720410ulI;
import X.C308080Bvf;
import X.InterfaceC1709380uTV;
import X.InterfaceC1715960ue7;
import X.InterfaceC1728110uxi;
import Y.ACListenerS71S0100000_34;
import Y.ASListenerS23S0100000_34;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.MessageAnchorUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarApi;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.DrawerStateEnum;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class ImportantMsgTipsUINew extends MessageAnchorUI<ImportantMsgTipsLogicNew, C1720410ulI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final InterfaceC1715960ue7 actionParam;
    public final ReadOnlyProperty businessTopBarApi$delegate;
    public String curTitle;
    public boolean hasShowed;
    public ImageView image;
    public boolean isToFirstImportantMsg;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final ReadOnlyProperty listUiApi$delegate;
    public final Lazy mImageRotateAnimation$delegate;
    public boolean marginWithTopBar;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty topBarApi$delegate;
    public ImageView unreadArrowIv;
    public AvatarImageView unreadAvatarIv;
    public DmtTextView unreadContentTv;
    public View unreadRootView;
    public final ReadOnlyProperty unreadTipsApi$delegate;
    public boolean usePriority;

    /* renamed from: getActionParam, reason: collision with other method in class */
    public InterfaceC1715960ue7 m872getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ce7;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.MessageAnchorUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean getUsePriority() {
        return this.usePriority;
    }

    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        m872getActionParam();
        return null;
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final ListApi getListUiApi() {
        return (ListApi) this.listUiApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final Animation getMImageRotateAnimation() {
        Object value = this.mImageRotateAnimation$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animation) value;
    }

    private final TopBarApi getTopBarApi() {
        return (TopBarApi) this.topBarApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final UnreadTipsApi getUnreadTipsApi() {
        return (UnreadTipsApi) this.unreadTipsApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final ChatStickTopBarApi getBusinessTopBarApi() {
        return (ChatStickTopBarApi) this.businessTopBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1720410ulI initialState() {
        return new C1720410ulI(62);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ImportantMsgTipsLogicNew provideLogic() {
        ImportantMsgTipsLogicNew importantMsgTipsLogicNew = new ImportantMsgTipsLogicNew(getInjectionAware());
        importantMsgTipsLogicNew.setUsePriority(this.usePriority);
        return importantMsgTipsLogicNew;
    }

    private final void observe() {
        getListUiApi().addOnScrollListener(new ASListenerS23S0100000_34(this, 7));
        if (!this.usePriority) {
            adapterTopBarHeight();
        }
    }

    private final void adapterTopBarHeight() {
        LiveData<Integer> expandStatus;
        LiveData<Boolean> showStatus;
        TopBarApi topBarApi = getTopBarApi();
        if (topBarApi != null && (showStatus = topBarApi.getShowStatus()) != null) {
            showStatus.observe(getLifecycleOwner(), new C0K0P(new ALambdaS918S0100000_34(this, 352)));
        }
        TopBarApi topBarApi2 = getTopBarApi();
        if (topBarApi2 != null && (expandStatus = topBarApi2.getExpandStatus()) != null) {
            expandStatus.observe(getLifecycleOwner(), new C0K0P(new ALambdaS918S0100000_34(this, 353)));
        }
    }

    public final void hide() {
        View view = this.unreadRootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unreadRootView");
            view = null;
        }
        TranslateAnimation translateAnimationLIZIZ = C308080Bvf.LIZIZ(0.0f, view.getWidth());
        View view3 = this.unreadRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unreadRootView");
            view3 = null;
        }
        view3.startAnimation(translateAnimationLIZIZ);
        View view4 = this.unreadRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unreadRootView");
        } else {
            view2 = view4;
        }
        UIUtils.setViewVisibility(view2, 8);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1720410ulI) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(328)).observe(getLifecycleOwner(), new C0K0P(new ALambdaS918S0100000_34(this, 354)));
    }

    public final void updateVisibility() {
        LiveData<Integer> expandStatus;
        if (this.usePriority) {
            return;
        }
        View myView = getMyView();
        TopBarApi topBarApi = getTopBarApi();
        int i = 0;
        if (topBarApi != null && (expandStatus = topBarApi.getExpandStatus()) != null) {
            Integer value = expandStatus.getValue();
            int state = DrawerStateEnum.DrawerOpen.getState();
            if (value != null && value.intValue() == state) {
                i = 8;
            }
        }
        myView.setVisibility(i);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImportantMsgTipsUINew.class, "businessTopBarApi", "getBusinessTopBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/chatsticktopbar/ChatStickTopBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ImportantMsgTipsUINew.class, "topBarApi", "getTopBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/topbar/TopBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ImportantMsgTipsUINew.class, "unreadTipsApi", "getUnreadTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/msganchor/unread/UnreadTipsApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ImportantMsgTipsUINew.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ImportantMsgTipsUINew.class, "listUiApi", "getListUiApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    private final void initViews() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._3ul_res_0x7f0ac19d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.unreadRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.a3__res_0x7f0a0b53);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.unreadArrowIv = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.bd__res_0x7f0a0d88);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.unreadAvatarIv = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._3ub_res_0x7f0ac193);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.unreadContentTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view = this.unreadRootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unreadRootView");
            view = null;
        }
        view.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS71S0100000_34(this, 20));
    }

    public final void updateTopMargin() {
        boolean zAreEqual;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Integer numValueOf;
        LiveData<Boolean> showStatus;
        if (this.usePriority) {
            return;
        }
        TopBarApi topBarApi = getTopBarApi();
        if (topBarApi != null && (showStatus = topBarApi.getShowStatus()) != null) {
            zAreEqual = Intrinsics.areEqual(showStatus.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        View view = null;
        if (zAreEqual) {
            View view2 = this.unreadRootView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unreadRootView");
                view2 = null;
            }
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                TopBarApi topBarApi2 = getTopBarApi();
                if (topBarApi2 != null) {
                    numValueOf = Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(topBarApi2.topBarHeight(), CameraPositionSearchWaitTime.DEFAULT));
                } else {
                    numValueOf = null;
                }
                int iCoerceAtMost = 300;
                if (numValueOf != null) {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(numValueOf.intValue(), 300);
                }
                marginLayoutParams2.topMargin = iCoerceAtMost;
                View view3 = this.unreadRootView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unreadRootView");
                } else {
                    view = view3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
            }
            this.marginWithTopBar = true;
            return;
        }
        View view4 = this.unreadRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unreadRootView");
            view4 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = UnitExtKt.getDp2px(32.0f);
            View view5 = this.unreadRootView;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unreadRootView");
            } else {
                view = view5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
        this.marginWithTopBar = false;
    }

    public final void setUsePriority(boolean z) {
        this.usePriority = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImportantMsgTipsUINew(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initViews();
        getUiState().observe(getLifecycleOwner(), new C0K0P(new ALambdaS918S0100000_34(this, 355)));
        observe();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show(X.C1720410ulI r9) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew.show(X.0ulI):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImportantMsgTipsUINew(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.businessTopBarApi$delegate = getInjectionAware().LJIIIZ(this, ChatStickTopBarApi.class, null);
        this.mImageRotateAnimation$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(351));
        this.topBarApi$delegate = getInjectionAware().LJI(this, TopBarApi.class, null);
        this.unreadTipsApi$delegate = getInjectionAware().LJI(this, UnreadTipsApi.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.listUiApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.curTitle = "";
    }
}
