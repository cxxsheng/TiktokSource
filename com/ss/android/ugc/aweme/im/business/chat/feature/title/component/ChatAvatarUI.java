package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C1721360ump;
import X.C1721370umq;
import X.C1721380umr;
import X.C1759510vmM;
import X.C2287208qx;
import X.C294580BZt;
import X.InterfaceC1721510un4;
import X.InterfaceC1728110uxi;
import X.InterfaceC1851510yAk;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.abtest.ABTestTitleBarActiveLocationOpt;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.AFLambdaS447S0000000_34;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS349S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class ChatAvatarUI extends RipsUI<ChatAvatarLogical, C1721370umq> {
    public static final C1721380umr Companion = new Object() { // from class: X.0umr
    };
    public InterfaceC1721510un4 commonColorRingCompatible;
    public boolean isColorRingShowing;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d066b;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final void unbindColorRingView() {
        InterfaceC1721510un4 interfaceC1721510un4 = this.commonColorRingCompatible;
        if (interfaceC1721510un4 != null) {
            interfaceC1721510un4.unbind();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1721370umq initialState() {
        return new C1721370umq(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public boolean needDoFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        unbindColorRingView();
    }

    private final void bindColorRingView() {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        SessionInfo sessionInfo = this.sessionInfo;
        String uid = null;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            uid = fromUser.getUid();
        }
        C1721370umq value = getUiState().getValue();
        if (value != null && value.e) {
            InterfaceC1721510un4 interfaceC1721510un4 = this.commonColorRingCompatible;
            if (interfaceC1721510un4 != null) {
                interfaceC1721510un4.LIZ(uid, false, 73.0f, 302.0f, null);
                return;
            }
            return;
        }
        InterfaceC1721510un4 interfaceC1721510un42 = this.commonColorRingCompatible;
        if (interfaceC1721510un42 == null) {
            return;
        }
        interfaceC1721510un42.LIZ(uid, false, 0.0f, 360.0f, null);
    }

    private final void initColorRing() {
        if (this.sessionInfo instanceof SingleSessionInfo) {
            int i = C1721360ump.LIZ;
            DefaultFlavorService.LIZIZ().LJJIJIIJI();
            if ((C1721360ump.LIZ & 2) != 0) {
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.bck);
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._44u_res_0x7f0ac985);
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.r_a_res_0x7f0a7858);
                C1759510vmM c1759510vmMLIZIZ = PlatformAbility.LIZIZ.getMoment().LIZIZ(viewStub, false, ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 30), false);
                this.commonColorRingCompatible = c1759510vmMLIZIZ;
                if (c1759510vmMLIZIZ != null) {
                    c1759510vmMLIZIZ.LIZIZ(new ALambdaS349S0300000_34(this, imageView, imageView2, 0));
                }
            }
        }
    }

    private final void bindAvatar() {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.bck);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (ABTestTitleBarActiveLocationOpt.LIZ()) {
            i = R.id.r_a_res_0x7f0a7858;
        } else {
            i = R.id._4l4_res_0x7f0ac68f;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        MediatorLiveData distinctUntilChanged = RipsLiveDataDslKt.LJFF(getUiState(), AFLambdaS392S0000000_34.get$arr$(124));
        AFLambdaS447S0000000_34 compare = AFLambdaS447S0000000_34.get$arr$(3);
        Intrinsics.checkNotNullParameter(distinctUntilChanged, "$this$distinctUntilChanged");
        Intrinsics.checkNotNullParameter(compare, "compare");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(distinctUntilChanged, new C294580BZt(mediatorLiveData, compare));
        mediatorLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2287208qx(new ALambdaS257S0300000_34(avatarImageView, this, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 6)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMyView(), new ACListenerS42S0100000_4(this, 330));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initColorRing();
        bindColorRingView();
        bindAvatar();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatAvatarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.onCreateView(parent);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreatedOpt(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreatedOpt(myView);
        InterfaceC1851510yAk moment = PlatformAbility.LIZIZ.getMoment();
        String singleChatFromUserId = this.sessionInfo.getSingleChatFromUserId();
        if (singleChatFromUserId == null) {
            singleChatFromUserId = "";
        }
        if (moment.LIZ(singleChatFromUserId) != 0) {
            initColorRing();
            bindColorRingView();
        }
        bindAvatar();
    }
}
