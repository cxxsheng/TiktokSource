package com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar;

import X.AbstractC1718440ui7;
import X.C0FQE;
import X.C0XNL;
import X.C1707880uR5;
import X.C1718020uhR;
import X.C1718080uhX;
import X.C1718210uhk;
import X.C1726080uuR;
import X.C1729660v0D;
import X.C1848990y6g;
import X.C1866920yZb;
import X.C559490LqC;
import X.InterfaceC1718340uhx;
import X.InterfaceC1718370ui0;
import X.InterfaceC568770MCi;
import X.ViewOnTouchListenerC1728920uz1;
import Y.ACListenerS71S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.PopupWindow;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollSwitchSetting;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollTimeSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CommonActionBar {
    public static final List<Integer> LJIJJLI = CollectionsKt__CollectionsKt.mutableListOf(2, 5, 0, 35, 7);
    public final InputPanelParams LIZ;
    public final View LIZIZ;
    public List<MediaModel> LIZJ;
    public final List<InputChannelItemView> LIZLLL;
    public final List<InputChannelItemView> LJ;
    public AbstractC1718440ui7 LJFF;
    public InterfaceC1718370ui0 LJI;
    public InputSendBtnView LJII;
    public SearchableEditText LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public InputExchangeImageBar LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final Lazy LJIILL;
    public View LJIILLIIL;
    public View LJIIZILJ;
    public String LJIJ;
    public final C1718020uhR LJIJI;
    public final ACListenerS71S0100000_34 LJIJJ;

    public final boolean LJI() {
        return ((Boolean) this.LJIILL.getValue()).booleanValue();
    }

    public final void LJIIJ() {
        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
        if (ImTextOnceViewShowExperiment.LIZ(this.LIZ.LIZ.isGroupChat()) && !TextOnceViewHelper.LJ(this.LIZ.LIZ.getConversationId(), this.LIZ.LIZ.getSingleChatFromUser(), this.LIZ.LIZ.isGroupChat(), this.LJIIJ, this.LIZ.LIZ)) {
            InputSendBtnView inputSendBtnView = this.LJII;
            if ((inputSendBtnView instanceof AutoRTLImageView) && inputSendBtnView != null) {
                DefaultFlavorService.LIZIZ().LJIL();
                inputSendBtnView.setImageResource(R.drawable.im_ic_airplane);
            }
            LJIIIZ(true);
            return;
        }
        InputSendBtnView inputSendBtnView2 = this.LJII;
        if ((inputSendBtnView2 instanceof AutoRTLImageView) && inputSendBtnView2 != null) {
            DefaultFlavorService.LIZIZ().LJIL();
            inputSendBtnView2.setImageResource(R.drawable.im_ic_airplane);
        }
        LJIIIZ(false);
    }

    public static void LJFF(InputChannelItemView inputChannelItemView) {
        if (inputChannelItemView.getVisibility() != 0 && !inputChannelItemView.h) {
            inputChannelItemView.clearAnimation();
            inputChannelItemView.LJIIIZ();
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(150L);
            inputChannelItemView.startAnimation(alphaAnimation);
        }
    }

    public final void LJIIIIZZ(AbstractC1718440ui7 abstractC1718440ui7) {
        boolean z;
        int i = 0;
        for (InputChannelItemView inputChannelItemView : this.LIZLLL) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InputChannelItemView inputChannelItemView2 = inputChannelItemView;
            AbstractC1718440ui7 channel = inputChannelItemView2.getChannel();
            if (channel != null) {
                if (abstractC1718440ui7 != null && channel.LIZLLL() == abstractC1718440ui7.LIZLLL()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != channel.LIZIZ) {
                    channel.LIZIZ = z;
                    inputChannelItemView2.LIZ(channel, i);
                }
            }
            i = i2;
        }
    }

    public final void LJIIJJI(final InputSendBtnView inputSendBtnView) {
        final ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1;
        this.LJII = inputSendBtnView;
        if (inputSendBtnView != null) {
            if (ImLongTouchScrollSwitchSetting.LIZ()) {
                InputSendBtnView inputSendBtnView2 = this.LJII;
                Intrinsics.checkNotNull(inputSendBtnView2);
                viewOnTouchListenerC1728920uz1 = new ViewOnTouchListenerC1728920uz1(inputSendBtnView2);
            } else {
                viewOnTouchListenerC1728920uz1 = null;
                if (inputSendBtnView == null) {
                    return;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(inputSendBtnView, new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar$sendBtnLongClickChooseOnceView$1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, CommonActionBar$sendBtnLongClickChooseOnceView$1.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(CommonActionBar$sendBtnLongClickChooseOnceView$1 commonActionBar$sendBtnLongClickChooseOnceView$1, final View view) {
                    IMUser singleChatFromUser;
                    String simpleName;
                    final ChatPadServiceLogic chatPadServiceLogic = null;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(commonActionBar$sendBtnLongClickChooseOnceView$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.old3.bar6.CommonActionBar$sendBtnLongClickChooseOnceView$1", "com_ss_android_ugc_aweme_im_business_chat_feature_input_old_bar_CommonActionBar$sendBtnLongClickChooseOnceView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    CommonActionBar commonActionBar = commonActionBar$sendBtnLongClickChooseOnceView$1.a;
                    boolean z = false;
                    if (!commonActionBar.LJIILJJIL && !ConversationExtKt.LLJJJ(commonActionBar.LIZ.LIZ)) {
                        IMLog.i("OnceSeeMode SendBtn LongClick");
                        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
                        if (ImTextOnceViewShowExperiment.LIZ(commonActionBar$sendBtnLongClickChooseOnceView$1.a.LIZ.LIZ.isGroupChat()) && !C0FQE.LIZIZ().isUserEnterprise() && !CommonExtKt.LJJIFFI(commonActionBar$sendBtnLongClickChooseOnceView$1.a.LIZ.LIZ) && (commonActionBar$sendBtnLongClickChooseOnceView$1.a.LIZ.LIZ.isGroupChat() || ((singleChatFromUser = commonActionBar$sendBtnLongClickChooseOnceView$1.a.LIZ.LIZ.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2))) {
                            Context context = inputSendBtnView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            Context context2 = commonActionBar$sendBtnLongClickChooseOnceView$1.a.LIZIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            final C1848990y6g c1848990y6g = new C1848990y6g(context, C1729660v0D.LIZ(context2), 0);
                            final CommonActionBar commonActionBar2 = commonActionBar$sendBtnLongClickChooseOnceView$1.a;
                            c1848990y6g.LJIIIZ = new InterfaceC568770MCi() { // from class: X.0uhi
                                @Override // X.InterfaceC568770MCi
                                public final void LIZ(View clickedView) {
                                    Intrinsics.checkNotNullParameter(clickedView, "clickedView");
                                    CommonActionBar commonActionBar3 = commonActionBar2;
                                    View view2 = view;
                                    Intrinsics.checkNotNull(view2);
                                    commonActionBar3.LJIILIIL(view2, clickedView);
                                }
                            };
                            AhaUtil.Companion.getClass();
                            Hardware.LIZ.vibrate().getClass();
                            C559490LqC.LIZIZ(25L);
                            C1848990y6g.LIZLLL(c1848990y6g, inputSendBtnView, false, 6);
                            if (commonActionBar$sendBtnLongClickChooseOnceView$1.a.LIZ.LIZ.isInPadMode() && (inputSendBtnView.getContext() instanceof LifecycleOwner)) {
                                Context context3 = inputSendBtnView.getContext();
                                if (context3 != null) {
                                    chatPadServiceLogic = (ChatPadServiceLogic) RipsDslKt.getRipsService(context3, ChatPadServiceLogic.class, RipsScene.ChatRoom);
                                }
                                final ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(c1848990y6g, inputSendBtnView, 23);
                                c1848990y6g.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0uht
                                    @Override // android.widget.PopupWindow.OnDismissListener
                                    public final void onDismiss() {
                                        ChatPadServiceLogic chatPadServiceLogic2 = chatPadServiceLogic;
                                        if (chatPadServiceLogic2 != null) {
                                            chatPadServiceLogic2.LJIJJ(aLambdaS559S0200000_34);
                                        }
                                    }
                                });
                                if (chatPadServiceLogic != null) {
                                    chatPadServiceLogic.LJIJI(aLambdaS559S0200000_34);
                                }
                            }
                            CommonActionBar commonActionBar3 = commonActionBar$sendBtnLongClickChooseOnceView$1.a;
                            ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz12 = viewOnTouchListenerC1728920uz1;
                            commonActionBar3.getClass();
                            if (ImLongTouchScrollSwitchSetting.LIZ() && viewOnTouchListenerC1728920uz12 != null) {
                                viewOnTouchListenerC1728920uz12.k = new C1718080uhX(c1848990y6g.LIZJ(), new InterfaceC1718340uhx() { // from class: X.0uhS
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
                        z = true;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inputSendBtnView, this.LJIJJ);
        }
    }

    public final void LJIIIZ(boolean z) {
        if (z) {
            if (this.LIZ.LIZ.isConsultChat()) {
                InputSendBtnView inputSendBtnView = this.LJII;
                if ((inputSendBtnView instanceof AutoRTLImageView) && inputSendBtnView != null) {
                    inputSendBtnView.setBackgroundResource(R.drawable.im_bg_consult_send_once_view_message_button);
                    return;
                }
                return;
            }
            InputSendBtnView inputSendBtnView2 = this.LJII;
            if (!(inputSendBtnView2 instanceof AutoRTLImageView) || inputSendBtnView2 == null) {
                return;
            }
            inputSendBtnView2.setBackgroundResource(R.drawable.im_bg_send_once_view_message_button);
            return;
        }
        if (this.LIZ.LIZ.isConsultChat()) {
            InputSendBtnView inputSendBtnView3 = this.LJII;
            if (!(inputSendBtnView3 instanceof AutoRTLImageView) || inputSendBtnView3 == null) {
                return;
            }
            inputSendBtnView3.setBackgroundResource(R.drawable.im_bg_consult_send_message_button);
            return;
        }
        InputSendBtnView inputSendBtnView4 = this.LJII;
        if (!(inputSendBtnView4 instanceof AutoRTLImageView) || inputSendBtnView4 == null) {
            return;
        }
        inputSendBtnView4.setBackgroundResource(R.drawable.im_bg_send_message_button);
    }

    public final void LJIIL(int i) {
        boolean z;
        Editable text;
        AbstractC1718440ui7 channel;
        int i2;
        this.LJIIIZ = i;
        if (i == 5) {
            z = true;
        } else {
            z = false;
        }
        SearchableEditText searchableEditText = this.LJIIIIZZ;
        Editable text2 = null;
        if (searchableEditText != null) {
            text = searchableEditText.getText();
        } else {
            text = null;
        }
        TextUtils.isEmpty(text);
        if (z) {
            InputSendBtnView inputSendBtnView = this.LJII;
            if (inputSendBtnView != null) {
                C1707880uR5.LIZLLL(inputSendBtnView);
            }
        } else {
            SearchableEditText searchableEditText2 = this.LJIIIIZZ;
            if (searchableEditText2 != null) {
                text2 = searchableEditText2.getText();
            }
            if (!(!TextUtils.isEmpty(text2))) {
                InputSendBtnView inputSendBtnView2 = this.LJII;
                if (inputSendBtnView2 != null) {
                    C1707880uR5.LIZLLL(inputSendBtnView2);
                }
            } else {
                LJIIJ();
                InputSendBtnView inputSendBtnView3 = this.LJII;
                if (inputSendBtnView3 != null) {
                    C1707880uR5.LJFF(inputSendBtnView3);
                }
            }
        }
        boolean z2 = !z;
        SearchableEditText searchableEditText3 = this.LJIIIIZZ;
        if (searchableEditText3 != null) {
            if (z2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            searchableEditText3.setVisibility(i2);
        }
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InputChannelItemView inputChannelItemView = (InputChannelItemView) it.next();
            AbstractC1718440ui7 channel2 = inputChannelItemView.getChannel();
            if (channel2 != null) {
                channel2.LJIIIZ = i;
            }
            if (z && (channel = inputChannelItemView.getChannel()) != null && channel.LJII) {
                inputChannelItemView.LJIIIIZZ();
            } else {
                inputChannelItemView.LJIIIZ();
            }
        }
    }

    public final void LJIILIIL(View view, View view2) {
        Editable text;
        InterfaceC1718370ui0 interfaceC1718370ui0;
        view2.getContext();
        boolean zLIZIZ = C1729660v0D.LIZIZ(view2, this.LIZ.LIZ.getConversationId(), this.LJIIJ);
        SearchableEditText searchableEditText = this.LJIIIIZZ;
        if (searchableEditText != null) {
            text = searchableEditText.getText();
        } else {
            text = null;
        }
        TextUtils.isEmpty(text);
        LJIIJ();
        C1718210uhk c1718210uhk = new C1718210uhk(this.LIZ);
        if (!C1866920yZb.LIZ(view.getContext()) && (interfaceC1718370ui0 = this.LJI) != null) {
            interfaceC1718370ui0.LIZ(view, c1718210uhk, 0, zLIZIZ);
        }
    }

    public CommonActionBar(View rootView, InputPanelParams inputPanelParams) {
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = inputPanelParams;
        this.LIZIZ = rootView;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJIIIZ = 4;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 292));
        UIUtils.dip2Px(rootView.getContext(), 104.0f);
        this.LJIJI = new C1718020uhR(this);
        this.LJIJJ = new ACListenerS71S0100000_34(this, 19);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<com.ss.android.ugc.aweme.im.service.model.MediaModel> r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar.LIZ(java.util.List, boolean):void");
    }

    public final void LJII(String str, C1726080uuR c1726080uuR, Activity activity) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIJ = str;
        Iterator it = ((ArrayList) this.LJ).iterator();
        boolean z = false;
        while (it.hasNext()) {
            InputChannelItemView inputChannelItemView = (InputChannelItemView) it.next();
            AbstractC1718440ui7 channel = inputChannelItemView.getChannel();
            if (z) {
                inputChannelItemView.LJIIIIZZ();
            } else if (channel != null && channel.LJIIIIZZ(str, activity)) {
                inputChannelItemView.LJIIIZ();
                if (channel != null) {
                    channel.LJIILIIL();
                }
                z = true;
                if (channel != null && channel.LJIIL()) {
                    inputChannelItemView.LIZ(channel, 0);
                }
            } else {
                inputChannelItemView.LJIIIIZZ();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isIconShow ");
        sb.append(z);
        sb.append(" cost ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public final void LJ(boolean z, boolean z2, boolean z3, boolean z4) {
        Integer numValueOf;
        AbstractC1718440ui7 channel;
        AbstractC1718440ui7 channel2;
        AbstractC1718440ui7 channel3;
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InputChannelItemView inputChannelItemView = (InputChannelItemView) it.next();
            if ((z && (channel3 = inputChannelItemView.getChannel()) != null && channel3.LJFF) || ((this.LJIILJJIL && (channel2 = inputChannelItemView.getChannel()) != null && channel2.LJIIIIZZ) || (z2 && (channel = inputChannelItemView.getChannel()) != null && channel.LJI))) {
                inputChannelItemView.LJIIIIZZ();
            } else {
                if (z3) {
                    inputChannelItemView.getChannel();
                }
                AbstractC1718440ui7 channel4 = inputChannelItemView.getChannel();
                if (channel4 != null && (numValueOf = Integer.valueOf(channel4.LIZLLL())) != null) {
                    if (numValueOf.intValue() == 5) {
                        LJFF(inputChannelItemView);
                    } else if (numValueOf.intValue() == 7) {
                        if (z4) {
                            inputChannelItemView.LJIIIZ();
                        }
                    }
                }
                inputChannelItemView.LJIIIZ();
            }
        }
    }

    public final void LIZLLL(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Integer numValueOf;
        AbstractC1718440ui7 channel;
        AbstractC1718440ui7 channel2;
        AbstractC1718440ui7 channel3;
        if ((!z2 || !LJI()) && this.LJIIIZ != 5) {
            SearchableEditText searchableEditText = this.LJIIIIZZ;
            if (searchableEditText != null) {
                searchableEditText.setVisibility(0);
            }
        } else {
            SearchableEditText searchableEditText2 = this.LJIIIIZZ;
            if (searchableEditText2 != null) {
                searchableEditText2.setVisibility(8);
            }
        }
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InputChannelItemView inputChannelItemView = (InputChannelItemView) it.next();
            if ((z2 && (channel3 = inputChannelItemView.getChannel()) != null && channel3.LJI) || ((z && (channel2 = inputChannelItemView.getChannel()) != null && channel2.LJFF) || (this.LJIIIZ == 5 && (channel = inputChannelItemView.getChannel()) != null && channel.LJII))) {
                inputChannelItemView.LJIIIIZZ();
            } else {
                if (z5) {
                    inputChannelItemView.getChannel();
                }
                AbstractC1718440ui7 channel4 = inputChannelItemView.getChannel();
                if (channel4 != null && (numValueOf = Integer.valueOf(channel4.LIZLLL())) != null) {
                    if (numValueOf.intValue() == 5) {
                        if (z3) {
                            LJFF(inputChannelItemView);
                        } else {
                            inputChannelItemView.LJIIIZ();
                        }
                    } else if (numValueOf.intValue() == 7) {
                        if (z4) {
                            inputChannelItemView.LJIIIZ();
                        }
                    }
                }
                inputChannelItemView.LJIIIZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.text.Editable r13, int r14, boolean r15, boolean r16, boolean r17, android.app.Activity r18) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar.LIZIZ(android.text.Editable, int, boolean, boolean, boolean, android.app.Activity):void");
    }
}
