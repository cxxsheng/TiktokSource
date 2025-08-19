package com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg;

import X.C1720390ulG;
import X.C1720400ulH;
import X.C1720520ulT;
import X.C2275008oz;
import X.C308080Bvf;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS23S0100000_34;
import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.MessageAnchorUI;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ThreadMsgAnchorUI extends MessageAnchorUI<ThreadMsgAnchorLogic, C1720390ulG> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1720400ulH Companion;
    public final Context context;
    public final Lazy imageRotateAnimation$delegate;
    public final ReadOnlyProperty listUiApi$delegate;
    public ImageView messageAnchorArrowIcon;
    public View messageAnchorRootView;
    public DuxTextView messageAnchorTextView;
    public DuxBadgeView messageUnreadCount;
    public final ReadOnlyProperty topBarApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ce9;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.MessageAnchorUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
    }

    private final ListApi getListUiApi() {
        return (ListApi) this.listUiApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final TopBarApi getTopBarApi() {
        return (TopBarApi) this.topBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final Animation getImageRotateAnimation() {
        Object value = this.imageRotateAnimation$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animation) value;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1720390ulG initialState() {
        return new C1720390ulG(14);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ulH] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThreadMsgAnchorUI.class, "topBarApi", "getTopBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/topbar/TopBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThreadMsgAnchorUI.class, "listUiApi", "getListUiApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0ulH
        };
    }

    public final void hideAnchor() {
        View view = this.messageAnchorRootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageAnchorRootView");
            view = null;
        }
        if (view.getVisibility() == 8) {
            return;
        }
        View view3 = this.messageAnchorRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageAnchorRootView");
            view3 = null;
        }
        TranslateAnimation translateAnimationLIZIZ = C308080Bvf.LIZIZ(0.0f, view3.getWidth());
        View view4 = this.messageAnchorRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageAnchorRootView");
            view4 = null;
        }
        view4.startAnimation(translateAnimationLIZIZ);
        View view5 = this.messageAnchorRootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageAnchorRootView");
        } else {
            view2 = view5;
        }
        UIUtils.setViewVisibility(view2, 8);
    }

    public final void showAnchor() {
        DuxTextView duxTextView = this.messageAnchorTextView;
        View view = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageAnchorTextView");
            duxTextView = null;
        }
        DuxTextView duxTextView2 = this.messageAnchorTextView;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageAnchorTextView");
            duxTextView2 = null;
        }
        String string = duxTextView2.getContext().getString(R.string.__res_0x7f11425f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{ImThreadConfigsSetting.LIZLLL()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        duxTextView.setText(str);
        View view2 = this.messageAnchorRootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageAnchorRootView");
            view2 = null;
        }
        if (view2.getVisibility() != 0) {
            View view3 = this.messageAnchorRootView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageAnchorRootView");
                view3 = null;
            }
            view3.setVisibility(0);
            TranslateAnimation translateAnimationLIZIZ = C308080Bvf.LIZIZ(UIUtils.dip2Px(this.context, 120.0f), 0.0f);
            View view4 = this.messageAnchorRootView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageAnchorRootView");
            } else {
                view = view4;
            }
            view.startAnimation(translateAnimationLIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadMsgAnchorUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.context = (Context) getInjectionAware().get(Context.class, null);
        this.topBarApi$delegate = getInjectionAware().LJI(this, TopBarApi.class, null);
        this.listUiApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.imageRotateAnimation$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(352));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.messageAnchorRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.messageAnchorArrowIcon = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.messageAnchorTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.messageUnreadCount = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.rl9);
        View view = this.messageAnchorRootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageAnchorRootView");
            view = null;
        }
        view.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 317));
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZLLL(0, view);
        getUiState().observe(getLifecycleOwner(), new C2275008oz(new ALambdaS918S0100000_34(this, 366)));
        getListUiApi().addOnScrollListener(new ASListenerS23S0100000_34(this, 8));
    }
}
