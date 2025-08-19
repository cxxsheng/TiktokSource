package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1721230umc;
import X.C1721220umb;
import X.C1721550un8;
import X.C1721560un9;
import X.C1721570unA;
import X.C1721580unB;
import X.C1721590unC;
import X.C1721620unF;
import X.C1726060uuP;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C286960B6l;
import X.InterfaceC1728110uxi;
import X.InterfaceC559030LpS;
import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultChatRoomFlavorService;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.exview.ExTextView;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class ChatVerifiedUI extends RipsUI<ChatVerifiedLogical, C1721570unA> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final SessionInfo sessionInfo;
    public final SingleSessionInfo singleSessionInfo;
    public final ReadOnlyProperty titleController$delegate;

    private final String getMobToRoleId(long j) {
        return j == 1002 ? "EAccountS" : j == 1003 ? "EAccountMPlus" : "EAccount";
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d0670;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1721570unA initialState() {
        return new C1721570unA(0);
    }

    private final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1721570unA provideInitialState() {
        C1721560un9 c1721560un9 = C1721570unA.b;
        SingleSessionInfo singleSessionInfo = this.singleSessionInfo;
        c1721560un9.getClass();
        return C1721560un9.LIZ(singleSessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatVerifiedLogical provideLogic() {
        return new ChatVerifiedLogical(getInjectionAware(), this.singleSessionInfo);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatVerifiedUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final C1721550un8 getBinding() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.wet);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.wev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.sho);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        return new C1721550un8((ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (ExTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatVerifiedUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.singleSessionInfo = (SingleSessionInfo) sessionInfo;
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
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatVerifiedUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1721570unA) obj).a;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C286960B6l(new ALambdaS507S0200000_34(myView, this, 52)));
    }

    public final void setOfficial(C1721590unC c1721590unC) {
        C1721550un8 binding = getBinding();
        binding.LIZ.setVisibility(8);
        binding.LIZ.setVisibility(8);
        binding.LIZJ.setVisibility(0);
        binding.LIZJ.setText(c1721590unC.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMyView(), new View.OnClickListener() { // from class: X.04jM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1220904jM.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1220904jM viewOnClickListenerC1220904jM, View view) {
                String simpleName;
                viewOnClickListenerC1220904jM.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1220904jM.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.com3.ChatVerifiedUI$setOfficial$1$1", "com_ss_android_ugc_aweme_im_business_chat_feature_title_component_ChatVerifiedUI$setOfficial$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    private final String getShowRoleTag(int i) {
        Context context = (Context) getInjectionAware().get(Context.class, null);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                        String string = context.getString(R.string.__res_0x7f1148b1);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                    String string2 = context.getString(R.string.__res_0x7f1148b2);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
            } else {
                String string3 = context.getString(R.string.__res_0x7f113edf);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
        }
        String string4 = context.getString(R.string.__res_0x7f113ede);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    private final void logIMChatTitleBarLabelShow(long j) {
        String uid;
        Pair[] pairArr = new Pair[4];
        IMUser fromUser = this.singleSessionInfo.getFromUser();
        if (fromUser == null || (uid = fromUser.getUid()) == null) {
            uid = "";
        }
        pairArr[0] = TuplesKt.to("to_user_id", uid);
        pairArr[1] = TuplesKt.to("to_role_id", getMobToRoleId(j));
        pairArr[2] = TuplesKt.to("label_style", getShowRoleTag(C1721620unF.LIZ(j)));
        pairArr[3] = TuplesKt.to("is_enterprise", ProfileManager.VERSION);
        C1866710yZG.LJFF("im_chat_titleBarLabel_show", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    private final void onRoleTagShow(long j) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getEnterprise().LJIL();
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        platformAbility.getEnterprise().LJJ();
        platformAbility.getEnterprise().LJIJ();
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("page_name", "im_chat_page");
        platformAbility.getEnterprise().LJIIIZ();
        platformAbility.getEnterprise().LJIJI();
        c1849320y7D.LJJIFFI("enter_source", "im_chat");
        platformAbility.getEnterprise().LJJIFFI();
        c1849320y7D.LJIL(C1721620unF.LIZ(j), "role_tag");
        C1866710yZG.LJFF("enterprise_log_show", c1849320y7D.builder());
    }

    public final void logImChatTitleBarLabelClick(long j) {
        String uid;
        Pair[] pairArr = new Pair[4];
        IMUser fromUser = this.singleSessionInfo.getFromUser();
        if (fromUser == null || (uid = fromUser.getUid()) == null) {
            uid = "";
        }
        pairArr[0] = TuplesKt.to("to_user_id", uid);
        pairArr[1] = TuplesKt.to("to_role_id", getMobToRoleId(j));
        pairArr[2] = TuplesKt.to("label_style", getShowRoleTag(C1721620unF.LIZ(j)));
        pairArr[3] = TuplesKt.to("is_enterprise", ProfileManager.VERSION);
        C1866710yZG.LJFF("im_chat_titleBarLabel_click", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public final void onRoleTagClick(long j) {
        String uid;
        StateFlow<AbstractC1721230umc> titleScene;
        DefaultChatRoomFlavorService.LIZLLL().LIZJ();
        IMUser fromUser = this.singleSessionInfo.getFromUser();
        AbstractC1721230umc value = null;
        if (fromUser == null || (uid = fromUser.getUid()) == null) {
            uid = "";
        }
        TitleController titleController = getTitleController();
        if (titleController != null && (titleScene = titleController.getTitleScene()) != null) {
            value = titleScene.getValue();
        }
        if ((value instanceof C1721220umb) && !((C1721220umb) value).LIZ) {
            C1726060uuP.LIZJ(Uri.parse("aweme://im/parse_schema").buildUpon().appendQueryParameter("type", "10").appendQueryParameter("rule", "0").appendQueryParameter("source", "2").appendQueryParameter("jump_target_type", "10").appendQueryParameter("role_id", String.valueOf(j)).appendQueryParameter("to_user_id", uid).appendQueryParameter("transfer_with_loading_page", ProfileManager.VERSION).build().toString(), "custom_schema_redirect", "smart_router");
        }
    }

    public final void setRoleType(C1721580unB c1721580unB) {
        logIMChatTitleBarLabelShow(c1721580unB.LIZ);
        C1721550un8 binding = getBinding();
        long j = c1721580unB.LIZ;
        if (j == 23) {
            binding.LIZJ.setVisibility(8);
            binding.LIZ.setVisibility(0);
            binding.LIZIZ.setVisibility(8);
            Integer num = c1721580unB.LIZIZ;
            if (num != null) {
                binding.LIZ.setImageResource(num.intValue());
            }
            onRoleTagShow(c1721580unB.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMyView(), new ACListenerS19S0200000_6(this, c1721580unB, 92));
            return;
        }
        if (j == 15) {
            binding.LIZJ.setVisibility(8);
            binding.LIZ.setVisibility(0);
            binding.LIZIZ.setVisibility(8);
            Integer num2 = c1721580unB.LIZIZ;
            if (num2 != null) {
                binding.LIZ.setImageResource(num2.intValue());
            }
            onRoleTagShow(c1721580unB.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMyView(), new ACListenerS19S0200000_6(this, c1721580unB, 93));
            return;
        }
        if (j == 1003) {
            binding.LIZJ.setVisibility(8);
            binding.LIZ.setVisibility(8);
            binding.LIZIZ.setVisibility(0);
            binding.LIZIZ.setText(R.string.__res_0x7f113edf);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMyView(), new ACListenerS19S0200000_6(this, c1721580unB, 94));
            return;
        }
        binding.LIZJ.setVisibility(8);
        binding.LIZ.setVisibility(8);
        binding.LIZIZ.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMyView(), new View.OnClickListener() { // from class: X.04jN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1221004jN.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1221004jN viewOnClickListenerC1221004jN, View view) {
                String simpleName;
                viewOnClickListenerC1221004jN.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1221004jN.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.com3.ChatVerifiedUI$setRoleType$1$4", "com_ss_android_ugc_aweme_im_business_chat_feature_title_component_ChatVerifiedUI$setRoleType$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
