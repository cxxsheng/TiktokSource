package com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar;

import X.C1707880uR5;
import X.C1716940ufh;
import X.C1718010uhQ;
import X.C1718080uhX;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1727280uwN;
import X.C1729660v0D;
import X.C1848990y6g;
import X.InterfaceC13334053p;
import X.InterfaceC1718340uhx;
import X.InterfaceC568770MCi;
import X.ViewOnTouchListenerC1728920uz1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.ImImageBarLongClickOnceSeeSetting;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollSwitchSetting;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollTimeSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputExchangeImageBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.exview.ExViewStub;
import com.ss.android.ugc.exview.ImImageView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS153S0400000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InputExchangeImageBar extends ExViewStub {
    public final InputPanelParams a;
    public final InterfaceC13334053p b;
    public final View c;
    public View d;
    public View e;
    public DmtTextView f;
    public View g;
    public ImageView h;
    public DmtTextView i;
    public ImageView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public ImImageView f10465m;
    public LinearLayout n;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1ac7;
    }

    public final void LJ() {
        AlbumQuickSendApi albumQuickSendApi;
        boolean zIsSendRaw;
        Context context;
        View parentView = getParentView();
        if (parentView != null && (context = parentView.getContext()) != null) {
            albumQuickSendApi = (AlbumQuickSendApi) RipsDslKt.getRipsService(context, AlbumQuickSendApi.class, RipsScene.ChatRoom);
        } else {
            albumQuickSendApi = null;
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null) {
            if (albumQuickSendApi != null) {
                zIsSendRaw = albumQuickSendApi.isSendRaw();
            } else {
                zIsSendRaw = false;
            }
            linearLayout.setSelected(zIsSendRaw);
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        final ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.d = parentView;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.h0a);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.cnw);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.r_v_res_0x7f0a78e9);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.r_x_res_0x7f0a78eb);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.bko);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.rom);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.rol);
        this.f10465m = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.sip);
        ViewGroup.LayoutParams layoutParams = parentView.getLayoutParams();
        Context context = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = ZoomUtils.LJI(context, 44);
        C1727280uwN c1727280uwN = C1727280uwN.LIZ;
        View view = this.e;
        ImImageView imImageView = this.f10465m;
        DmtTextView dmtTextView = this.f;
        View view2 = this.g;
        DmtTextView dmtTextView2 = this.i;
        ImageView imageView = this.h;
        c1727280uwN.getClass();
        this.n = C1727280uwN.LIZJ(parentView, view, imImageView, dmtTextView, view2, dmtTextView2, imageView);
        View view3 = this.e;
        if (view3 != null) {
            view3.setBackgroundResource(0);
        }
        if (((Boolean) ImImageBarLongClickOnceSeeSetting.LIZ.getValue()).booleanValue() && this.b != null) {
            View view4 = this.g;
            if (view4 != null && ImLongTouchScrollSwitchSetting.LIZ()) {
                viewOnTouchListenerC1728920uz1 = new ViewOnTouchListenerC1728920uz1(view4);
            } else {
                viewOnTouchListenerC1728920uz1 = null;
            }
            View view5 = this.g;
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view5, new View.OnLongClickListener() { // from class: X.0uhN
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view6) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view6);
                        }
                        OperateMonitor.onLongClick(view6, ViewOnLongClickListenerC1717980uhN.class.getName());
                        return LIZ(this, view6);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC1717980uhN viewOnLongClickListenerC1717980uhN, View view6) {
                        IMUser singleChatFromUser;
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC1717980uhN.toString());
                                sb.append(',');
                                if (view6 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view6.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.old3.bar6.InputExchangeImageBar$init$1", "com_ss_android_ugc_aweme_im_business_chat_feature_input_old_bar_InputExchangeImageBar$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        viewOnLongClickListenerC1717980uhN.getClass();
                        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
                        if (ImTextOnceViewShowExperiment.LIZ(viewOnLongClickListenerC1717980uhN.a.a.LIZ.isGroupChat()) && !C0FQE.LIZIZ().isUserEnterprise() && !CommonExtKt.LJJIFFI(viewOnLongClickListenerC1717980uhN.a.a.LIZ) && (viewOnLongClickListenerC1717980uhN.a.a.LIZ.isGroupChat() || ((singleChatFromUser = viewOnLongClickListenerC1717980uhN.a.a.LIZ.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2))) {
                            InputExchangeImageBar inputExchangeImageBar = viewOnLongClickListenerC1717980uhN.a;
                            Intrinsics.checkNotNull(view6);
                            inputExchangeImageBar.LIZLLL(view6, viewOnTouchListenerC1728920uz1);
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
        }
        InputPanelParams inputPanelParams = this.a;
        View view6 = this.d;
        c1727280uwN.getClass();
        C1727280uwN.LIZLLL(view6, inputPanelParams);
    }

    public final void LIZLLL(final View view, ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1) {
        final ChatPadServiceLogic chatPadServiceLogic;
        Context context;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        final C1848990y6g c1848990y6g = new C1848990y6g(context2, C1729660v0D.LIZ(context3), 1);
        c1848990y6g.LJIIIZ = new InterfaceC568770MCi() { // from class: X.0uhj
            @Override // X.InterfaceC568770MCi
            public final void LIZ(View clickedView) {
                Intrinsics.checkNotNullParameter(clickedView, "clickedView");
                InterfaceC13334053p interfaceC13334053p = this.LIZ.b;
                if (interfaceC13334053p != null) {
                    interfaceC13334053p.onOnceSeeItemClick(view, clickedView);
                }
            }
        };
        if (this.a.LIZ.isInPadMode() && (view.getContext() instanceof LifecycleOwner)) {
            View view2 = this.d;
            if (view2 != null && (context = view2.getContext()) != null) {
                chatPadServiceLogic = (ChatPadServiceLogic) RipsDslKt.getRipsService(context, ChatPadServiceLogic.class, RipsScene.ChatRoom);
            } else {
                chatPadServiceLogic = null;
            }
            final ALambdaS153S0400000_34 aLambdaS153S0400000_34 = new ALambdaS153S0400000_34(c1848990y6g, view, this, viewOnTouchListenerC1728920uz1, 2);
            c1848990y6g.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0uhu
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    ChatPadServiceLogic chatPadServiceLogic2 = chatPadServiceLogic;
                    if (chatPadServiceLogic2 != null) {
                        chatPadServiceLogic2.LJIJJ(aLambdaS153S0400000_34);
                    }
                }
            });
            if (chatPadServiceLogic != null) {
                chatPadServiceLogic.LJIJI(aLambdaS153S0400000_34);
            }
        }
        C1848990y6g.LIZLLL(c1848990y6g, view, true, 2);
        if (ImLongTouchScrollSwitchSetting.LIZ() && viewOnTouchListenerC1728920uz1 != null) {
            viewOnTouchListenerC1728920uz1.k = new C1718080uhX(c1848990y6g.LIZJ(), new InterfaceC1718340uhx() { // from class: X.0uhT
                @Override // X.InterfaceC1718340uhx
                public final void LIZJ(View touchedItemView) {
                    Intrinsics.checkNotNullParameter(touchedItemView, "touchedItemView");
                    C1720800ulv.LIZ(touchedItemView, false);
                }

                @Override // X.InterfaceC1718340uhx
                public final void LIZ(View touchedItemView) {
                    Intrinsics.checkNotNullParameter(touchedItemView, "touchedItemView");
                    AhaUtil.Companion.getClass();
                    C559490LqC c559490LqCVibrate = Hardware.LIZ.vibrate();
                    long jLIZ = ImLongTouchScrollTimeSetting.LIZ();
                    c559490LqCVibrate.getClass();
                    C559490LqC.LIZIZ(jLIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1848990y6g);
                }

                @Override // X.InterfaceC1718340uhx
                public final void LIZIZ(View touchedItemView) {
                    Intrinsics.checkNotNullParameter(touchedItemView, "touchedItemView");
                    C1720800ulv.LIZ(touchedItemView, true);
                    AhaUtil.Companion.getClass();
                    C559490LqC c559490LqCVibrate = Hardware.LIZ.vibrate();
                    long jLIZ = ImLongTouchScrollTimeSetting.LIZ();
                    c559490LqCVibrate.getClass();
                    C559490LqC.LIZIZ(jLIZ);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputExchangeImageBar(ViewStub viewStub, InputPanelParams inputPanelParams, C1718010uhQ c1718010uhQ, View view) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
        this.a = inputPanelParams;
        this.b = c1718010uhQ;
        this.c = view;
    }

    public final void LIZJ(InputPanelParams params, View view, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!z) {
            if (view != null) {
                C1707880uR5.LJFF(view);
                return;
            }
            return;
        }
        this.l = view;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        if (C1722330uoO.LIZJ(Boolean.valueOf(params.LIZ.getFromHalfScreen()), Boolean.valueOf(params.LIZ.getChatWallpaperSet()), params.LIZ.getConversationId())) {
            if (z2) {
                View view2 = this.k;
                if (view2 != null) {
                    InputUI.Companion.getClass();
                    view2.setBackgroundResource(C1716940ufh.LIZ(z2));
                }
            } else {
                View view3 = this.k;
                if (view3 != null) {
                    view3.setBackgroundResource(R.drawable.im_multi_panel_bg_full);
                }
            }
        } else if (C1720520ulT.LIZIZ) {
            View view4 = this.k;
            if (view4 != null) {
                view4.setBackgroundResource(R.drawable.im_multi_panel_bg_night_exp);
            }
        } else {
            View view5 = this.k;
            if (view5 != null) {
                view5.setBackgroundResource(R.drawable.im_multi_panel_bg);
            }
        }
        C1727280uwN c1727280uwN = C1727280uwN.LIZ;
        View view6 = this.d;
        c1727280uwN.getClass();
        C1727280uwN.LIZLLL(view6, params);
    }
}
