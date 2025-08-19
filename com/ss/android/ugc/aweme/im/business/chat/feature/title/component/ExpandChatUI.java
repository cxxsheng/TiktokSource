package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1721230umc;
import X.C1435805cv;
import X.C1720910um6;
import X.InterfaceC1728110uxi;
import X.ViewOnClickListenerC2154308Pi;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.HalfChatChangeHeightSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI;
import com.ss.android.ugc.aweme.im.business.chat.root.HalfChatRoomApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleExpendChatApi;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class ExpandChatUI extends BasicIconSlotUI implements TitleExpendChatApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final SessionInfo currentSessionInfo;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty halfChatRoomApi$delegate;
    public final ReadOnlyProperty inputApi$delegate;
    public final boolean isLeft;
    public boolean setFullScreen;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleExpendChatApi
    public void onHalfChatExpandFinish() {
        this.setFullScreen = true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean isLeft() {
        return this.isLeft;
    }

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final HalfChatRoomApi getHalfChatRoomApi() {
        return (HalfChatRoomApi) this.halfChatRoomApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final void expandNestedLayout() {
        if (!this.setFullScreen) {
            if (this.currentSessionInfo.getExpandToFullWhenInput()) {
                TimonTransmit.android_view_View_postDelayed(getRootView(), new Runnable() { // from class: X.095p
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getHalfChatRoomApi().expandNestedLayout("auto_expend_when_input_invoke", true, 1.0f);
                    }
                }, 100L);
            } else {
                if (this.currentSessionInfo.getAutoChangeBiasOnInput() <= 0.0f) {
                    return;
                }
                TimonTransmit.android_view_View_postDelayed(getRootView(), new Runnable() { // from class: X.0umB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getHalfChatRoomApi().expandNestedLayout("auto_expend_bias_when_input_invoke", true, this.a.currentSessionInfo.getAutoChangeBiasOnInput());
                    }
                }, 100L);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI, X.InterfaceC1720920um7
    public boolean needShow() {
        AbstractC1721230umc value;
        if (getViewInstalled()) {
            value = getTitleController().getTitleScene().getValue();
        } else {
            value = (AbstractC1721230umc) getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
        }
        return value.LIZ();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ExpandChatUI.class, "halfChatRoomApi", "getHalfChatRoomApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/HalfChatRoomApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ExpandChatUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ExpandChatUI.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ExpandChatUI.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (this.isLeft) {
            myView.setPadding(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 16), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 12), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 4), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 12));
        } else {
            myView.setPadding(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 4), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 10), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 18), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 10));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS42S0100000_4(this, 334));
        C1435805cv.LIZJ(myView, ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f113a9d));
        if (((Boolean) HalfChatChangeHeightSetting.LIZ.getValue()).booleanValue()) {
            if (ImInputDrawerExp.LIZ(Integer.valueOf(this.currentSessionInfo.getChatType()))) {
                getDrawerApi().setOnInputViewListener(new ViewOnClickListenerC2154308Pi() { // from class: X.08O4
                    @Override // X.ViewOnClickListenerC2154308Pi, android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C08O4.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C08O4 c08o4, View view) {
                        String simpleName;
                        c08o4.getClass();
                        ViewEventTracker.onViewClick(view);
                        c08o4.a.expandNestedLayout();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c08o4.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.com3.ExpandChatUI$onViewCreated$2", "com_ss_android_ugc_aweme_im_business_chat_feature_title_component_ExpandChatUI$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            } else {
                getInputApi().setOnInputViewListener(new ViewOnClickListenerC2154308Pi() { // from class: X.08O5
                    @Override // X.ViewOnClickListenerC2154308Pi, android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C08O5.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C08O5 c08o5, View view) {
                        String simpleName;
                        c08o5.getClass();
                        ViewEventTracker.onViewClick(view);
                        c08o5.a.expandNestedLayout();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c08o5.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.com3.ExpandChatUI$onViewCreated$3", "com_ss_android_ugc_aweme_im_business_chat_feature_title_component_ExpandChatUI$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExpandChatUI(InterfaceC1728110uxi ripsContext, boolean z) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (z) {
            i = R.drawable.im_half_chat_title_left;
        } else {
            i = R.drawable.im_half_chat_title_expand_right;
        }
        if (z) {
            i2 = 44;
        } else {
            i2 = 46;
        }
        super(ripsContext, i, new C1720910um6(i2, 44));
        this.isLeft = z;
        this.halfChatRoomApi$delegate = getInjectionAware().LJIIIZ(this, HalfChatRoomApi.class, null);
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.currentSessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
