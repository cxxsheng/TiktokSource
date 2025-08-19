package com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum;

import X.C1707880uR5;
import X.C1718080uhX;
import X.C1718150uhe;
import X.C1718170uhg;
import X.C1718790uig;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1727280uwN;
import X.C1848990y6g;
import X.C1881410ywy;
import X.C558270LoE;
import X.C568890MCu;
import X.C817760Vvn;
import X.C969760bEZ;
import X.InterfaceC1718340uhx;
import X.InterfaceC1728110uxi;
import X.ViewOnTouchListenerC1728920uz1;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImImageBarLongClickOnceSeeSetting;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollSwitchSetting;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollTimeSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.RefPanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.InputExchangeImageWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.InputExchangeWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OnlySeeOnceServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.exview.ImImageView;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class InputExchangeWidgetUI extends NestedRipsUI<InputExchangeImageWidgetLogic, C969760bEZ> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty albumQuickSendApi$delegate;
    public final int bgResource;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final Lazy enableAddPanelAddExchangePath$delegate;
    public DmtTextView exchangeImageSendBtn;
    public View exchangeImageSendLayout;
    public final InputPanelParams inputPanelParams;
    public ImImageView leftButtonIcon;
    public View multiPanelBG;
    public ImageView multiPanelIV;
    public DmtTextView normalImageSendBtn;
    public ImageView normalImageSendIV;
    public View normalImageSendLayout;
    public final ReadOnlyProperty onlySeeOnceApi$delegate;
    public final ReadOnlyProperty refPanelApi$delegate;
    public LinearLayout sendRawLayout;
    public final SessionInfo sessionInfo;
    public View uiView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ac8;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C969760bEZ initialState() {
        return new C969760bEZ(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        updateRawPicSelection();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C969760bEZ provideInitialState() {
        return new C969760bEZ(0);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final boolean getEnableAddPanelAddExchangePath() {
        return ((Boolean) this.enableAddPanelAddExchangePath$delegate.getValue()).booleanValue();
    }

    private final RefPanelApi getRefPanelApi() {
        return (RefPanelApi) this.refPanelApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final void updateRawPicSelection() {
        LinearLayout linearLayout = this.sendRawLayout;
        if (linearLayout != null) {
            linearLayout.setSelected(getAlbumQuickSendApi().isSendRaw());
        }
    }

    public final AlbumQuickSendApi getAlbumQuickSendApi() {
        return (AlbumQuickSendApi) this.albumQuickSendApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final OnlySeeOnceServiceLogic getOnlySeeOnceApi() {
        return (OnlySeeOnceServiceLogic) this.onlySeeOnceApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final View getUiView() {
        View view = this.uiView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiView");
        return null;
    }

    public final void showSendPanel() {
        C1718790uig.LIZ(this, new ALambdaS865S0100000_34(this, 325));
    }

    public final void hideSendPanel() {
        View uiView;
        if (getViewInstalled() && (uiView = getUiView()) != null) {
            uiView.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void adjustWallpaper() {
        /*
            r4 = this;
            android.view.View r3 = r4.multiPanelBG
            if (r3 == 0) goto L29
            X.0ufh r2 = com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI.Companion
            com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.RefPanelApi r0 = r4.getRefPanelApi()
            if (r0 == 0) goto L2a
            androidx.lifecycle.LiveData r0 = r0.getRefPanelShowLiveData()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue()
            X.0MCu r0 = (X.C568890MCu) r0
            if (r0 == 0) goto L2a
            boolean r1 = r0.LIZ
            r0 = 1
            if (r1 != r0) goto L2a
        L1f:
            r2.getClass()
            int r0 = X.C1716940ufh.LIZ(r0)
            r3.setBackgroundResource(r0)
        L29:
            return
        L2a:
            r0 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.InputExchangeWidgetUI.adjustWallpaper():void");
    }

    private final void setLeftIconResource() {
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            ImImageView imImageView = this.leftButtonIcon;
            if (imImageView != null) {
                imImageView.setImageResource(R.drawable.__res_0x7f082b0d);
                return;
            }
            return;
        }
        ImImageView imImageView2 = this.leftButtonIcon;
        if (imImageView2 == null) {
            return;
        }
        imImageView2.setImageResource(R.drawable.__res_0x7f082b0f);
    }

    public final void checkRootColor() {
        View view;
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            adjustWallpaper();
            return;
        }
        boolean z = C1718170uhg.LIZ;
        if (!C1718170uhg.LIZ || (view = this.multiPanelBG) == null) {
            return;
        }
        view.setBackgroundResource(R.drawable.im_multi_panel_bg_night_exp);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputExchangeWidgetUI.class, "onlySeeOnceApi", "getOnlySeeOnceApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/OnlySeeOnceServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputExchangeWidgetUI.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InputExchangeWidgetUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InputExchangeWidgetUI.class, "refPanelApi", "getRefPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/RefPanelApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    private final void changeNormalImageSendUI() {
        OnlySeeOnceServiceLogic onlySeeOnceApi = getOnlySeeOnceApi();
        if (onlySeeOnceApi != null && onlySeeOnceApi.LJIILLIIL()) {
            View view = this.normalImageSendLayout;
            if (view != null) {
                view.setBackgroundResource(R.drawable.im_bg_once_view_send_btn_bg3);
            }
            ImageView imageView = this.normalImageSendIV;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_once_view_icon_white);
            }
            DmtTextView dmtTextView = this.normalImageSendBtn;
            if (dmtTextView != null) {
                dmtTextView.setText(C817760Vvn.LJFF(R.string.__res_0x7f1145a9));
                return;
            }
            return;
        }
        View view2 = this.normalImageSendLayout;
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.im_selector_bg_album_send_btn5);
        }
        ImageView imageView2 = this.normalImageSendIV;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.im_ic_airplane);
        }
        DmtTextView dmtTextView2 = this.normalImageSendBtn;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setText(C817760Vvn.LJFF(R.string.__res_0x7f114952));
    }

    public final void adjustBG() {
        if (C1722330uoO.LIZJ(Boolean.valueOf(this.inputPanelParams.LIZ.getFromHalfScreen()), Boolean.valueOf(this.inputPanelParams.LIZ.getChatWallpaperSet()), this.inputPanelParams.LIZ.getConversationId())) {
            View view = this.multiPanelBG;
            if (view != null) {
                view.setBackgroundResource(R.drawable.im_multi_panel_bg_full);
                return;
            }
            return;
        }
        String str = C1720520ulT.LIZ;
        if (C1720520ulT.LIZIZ) {
            View view2 = this.multiPanelBG;
            if (view2 == null) {
                return;
            }
            view2.setBackgroundResource(R.drawable.im_multi_panel_bg_night_exp);
            return;
        }
        View view3 = this.multiPanelBG;
        if (view3 == null) {
            return;
        }
        view3.setBackgroundResource(R.drawable.im_multi_panel_bg);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        LiveData<C568890MCu> refPanelShowLiveData;
        LiveData<C558270LoE> chatBgChange;
        super.onAttach();
        if (!getEnableAddPanelAddExchangePath()) {
            return;
        }
        LiveData<List<MediaModel>> liveDataExposeState = getAlbumQuickSendApi().exposeState();
        if (liveDataExposeState != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881410ywy(new ALambdaS918S0100000_34(this, 407)));
        }
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881410ywy(new ALambdaS918S0100000_34(this, 408)));
        }
        RefPanelApi refPanelApi = getRefPanelApi();
        if (refPanelApi != null && (refPanelShowLiveData = refPanelApi.getRefPanelShowLiveData()) != null) {
            refPanelShowLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881410ywy(new ALambdaS918S0100000_34(this, 409)));
        }
    }

    public final void setUiView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.uiView = view;
    }

    private final ViewOnTouchListenerC1728920uz1 obtainLongTouchScrollReceiver(View view) {
        if (view != null && ImLongTouchScrollSwitchSetting.LIZ()) {
            return new ViewOnTouchListenerC1728920uz1(view);
        }
        return null;
    }

    public final void updateSendRawPicLayout(InputPanelParams inputPanelParams) {
        if (getViewInstalled()) {
            C1727280uwN c1727280uwN = C1727280uwN.LIZ;
            View rootView = getRootView();
            c1727280uwN.getClass();
            C1727280uwN.LIZLLL(rootView, inputPanelParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputExchangeWidgetUI(InterfaceC1728110uxi ripsContext) {
        int i;
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.onlySeeOnceApi$delegate = getInjectionAware().LJI(this, OnlySeeOnceServiceLogic.class, null);
        this.albumQuickSendApi$delegate = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        this.refPanelApi$delegate = getInjectionAware().LJI(this, RefPanelApi.class, null);
        if (C1720520ulT.LIZIZ) {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji_younger;
        } else {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji;
        }
        this.bgResource = i;
        this.enableAddPanelAddExchangePath$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 324));
    }

    private final void updateLayoutForZoom(View view) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (ZoomUtils.LJIIIZ((Context) getInjectionAware().get(Context.class, null))) {
            for (View view2 : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rol), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rom)})) {
                if (view2 != null) {
                    layoutParams = view2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.rightMargin++;
                    marginLayoutParams.bottomMargin++;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                }
            }
        }
    }

    public final void update(boolean z) {
        if (z) {
            View uiView = getUiView();
            if (uiView != null) {
                uiView.setVisibility(0);
            }
        } else {
            View uiView2 = getUiView();
            if (uiView2 != null) {
                uiView2.setVisibility(8);
            }
        }
        changeNormalImageSendUI();
        ImageView imageView = this.multiPanelIV;
        if (imageView != null) {
            C1707880uR5.LJFF(imageView);
        }
        ImageView imageView2 = this.multiPanelIV;
        if (imageView2 != null) {
            imageView2.setSelected(true);
        }
        ImageView imageView3 = this.multiPanelIV;
        if (imageView3 != null) {
            imageView3.setActivated(true);
        }
        ImageView imageView4 = this.multiPanelIV;
        if (imageView4 != null) {
            imageView4.setImageResource(C1718150uhe.LIZ(this.inputPanelParams));
        }
        updateRawPicSelection();
        updateSendRawPicLayout(this.inputPanelParams);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        setUiView(super.onCreateView(parent));
        this.exchangeImageSendLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getUiView(), R.id.h0a);
        this.exchangeImageSendBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getUiView(), R.id.cnw);
        this.normalImageSendLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getUiView(), R.id.r_v_res_0x7f0a78e9);
        this.normalImageSendIV = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getUiView(), R.id.r_x_res_0x7f0a78eb);
        this.normalImageSendBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getUiView(), R.id.bko);
        this.multiPanelIV = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getUiView(), R.id.rom);
        this.multiPanelBG = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getUiView(), R.id.rol);
        this.leftButtonIcon = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getUiView(), R.id.sip);
        checkRootColor();
        return getUiView();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        ViewGroup.LayoutParams layoutParams = myView.getLayoutParams();
        Context context = myView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = ZoomUtils.LJI(context, 44);
        C1727280uwN c1727280uwN = C1727280uwN.LIZ;
        View view = this.exchangeImageSendLayout;
        ImImageView imImageView = this.leftButtonIcon;
        DmtTextView dmtTextView = this.exchangeImageSendBtn;
        View view2 = this.normalImageSendLayout;
        DmtTextView dmtTextView2 = this.normalImageSendBtn;
        ImageView imageView = this.normalImageSendIV;
        c1727280uwN.getClass();
        this.sendRawLayout = C1727280uwN.LIZJ(myView, view, imImageView, dmtTextView, view2, dmtTextView2, imageView);
        View view3 = this.exchangeImageSendLayout;
        if (view3 != null) {
            view3.setBackgroundResource(0);
        }
        if (((Boolean) ImImageBarLongClickOnceSeeSetting.LIZ.getValue()).booleanValue()) {
            final ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1ObtainLongTouchScrollReceiver = obtainLongTouchScrollReceiver(this.normalImageSendLayout);
            View view4 = this.normalImageSendLayout;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view4, new View.OnLongClickListener() { // from class: X.0uhW
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view5) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view5);
                        }
                        OperateMonitor.onLongClick(view5, ViewOnLongClickListenerC1718070uhW.class.getName());
                        return LIZ(this, view5);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC1718070uhW viewOnLongClickListenerC1718070uhW, final View view5) {
                        OnlySeeOnceServiceLogic onlySeeOnceApi;
                        IMUser singleChatFromUser;
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC1718070uhW.toString());
                                sb.append(',');
                                if (view5 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view5.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.quickalbum.InputExchangeWidgetUI$onViewCreated$1", "com_ss_android_ugc_aweme_im_business_chat_feature_quickalbum_InputExchangeWidgetUI$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        viewOnLongClickListenerC1718070uhW.getClass();
                        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
                        if (ImTextOnceViewShowExperiment.LIZ(viewOnLongClickListenerC1718070uhW.a.inputPanelParams.LIZ.isGroupChat()) && !C0FQE.LIZIZ().isUserEnterprise() && !CommonExtKt.LJJIFFI(viewOnLongClickListenerC1718070uhW.a.inputPanelParams.LIZ) && ((viewOnLongClickListenerC1718070uhW.a.inputPanelParams.LIZ.isGroupChat() || ((singleChatFromUser = viewOnLongClickListenerC1718070uhW.a.inputPanelParams.LIZ.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2)) && (onlySeeOnceApi = viewOnLongClickListenerC1718070uhW.a.getOnlySeeOnceApi()) != null)) {
                            Context context2 = view5.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            Intrinsics.checkNotNull(view5);
                            ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1 = viewOnTouchListenerC1728920uz1ObtainLongTouchScrollReceiver;
                            final InputExchangeWidgetUI inputExchangeWidgetUI = viewOnLongClickListenerC1718070uhW.a;
                            onlySeeOnceApi.LJIIZILJ(context2, view5, viewOnTouchListenerC1728920uz1, new InterfaceC568770MCi() { // from class: X.0uhZ
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // X.InterfaceC568770MCi
                                public final void LIZ(View clickedView) {
                                    boolean z;
                                    Intrinsics.checkNotNullParameter(clickedView, "clickedView");
                                    InputExchangeImageWidgetLogic inputExchangeImageWidgetLogic = (InputExchangeImageWidgetLogic) inputExchangeWidgetUI.getLogic();
                                    Context context3 = view5.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    if (clickedView.getId() == R.id.k_r_res_0x7f0a4cc8) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    inputExchangeImageWidgetLogic.sendImage(context3, z);
                                }
                            });
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
        }
        View view5 = this.exchangeImageSendLayout;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS42S0100000_4(this, 321));
        }
        View view6 = this.multiPanelBG;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS42S0100000_4(this, 322));
        }
        View view7 = this.normalImageSendLayout;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS42S0100000_4(this, 323));
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.InputExchangeWidgetUI.onViewCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C969760bEZ) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881410ywy(new ALambdaS918S0100000_34(this, 410)));
        LinearLayout linearLayout = this.sendRawLayout;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 2379));
        }
        updateRawPicSelection();
        updateSendRawPicLayout(this.inputPanelParams);
        updateLayoutForZoom(myView);
    }

    private final void setLongTouchScroll(final C1848990y6g c1848990y6g, ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1) {
        if (ImLongTouchScrollSwitchSetting.LIZ() && viewOnTouchListenerC1728920uz1 != null) {
            viewOnTouchListenerC1728920uz1.k = new C1718080uhX(c1848990y6g.LIZJ(), new InterfaceC1718340uhx() { // from class: X.0uhV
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
}
