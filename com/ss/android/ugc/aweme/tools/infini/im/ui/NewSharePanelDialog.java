package com.ss.android.ugc.aweme.tools.infini.im.ui;

import X.AbstractC1844090xym;
import X.C1082370eAC;
import X.C1082380eAD;
import X.C1082390eAE;
import X.C1082400eAF;
import X.C1082440eAJ;
import X.C1089850eMG;
import X.C1089860eMH;
import X.C1846420y2X;
import X.C1846430y2Y;
import X.C2282808qF;
import X.C756070TeU;
import X.C760410TlU;
import X.InterfaceC1034380cun;
import X.InterfaceC1082490eAO;
import X.InterfaceC1090110eMg;
import X.InterfaceC1840010xsC;
import X.InterfaceC762920TpX;
import Y.ACListenerS42S0100000_4;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorQuickSave;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.im.ui.NewSharePanelDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS75S1000000_24;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class NewSharePanelDialog extends BottomSheetDialogFragment {
    public static final C760410TlU Companion = new Object() { // from class: X.0TlU
    };
    public ViewGroup actionsContainer;
    public InterfaceC1082490eAO contactListComponent;
    public ViewGroup contactListContainer;
    public CreationData creationData;
    public Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> onEventCallback;
    public ViewGroup postScriptContainer;
    public InterfaceC1090110eMg postscriptComponent;
    public InterfaceC762920TpX quickSaveApi;
    public final C1089860eMH sharePanelConfig;

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f1204c9;
    }

    public final CreationData getCreationData() {
        return this.creationData;
    }

    public final Function2<LongPressPanelClickEvent, Bundle, Unit> getOnEventCallback() {
        return this.onEventCallback;
    }

    public final InterfaceC762920TpX getQuickSaveApi() {
        return this.quickSaveApi;
    }

    private final void mobPanelShow() {
        CreativeMonitorExperiment.LJII("enter_post_modal_page", new ALambdaS902S0100000_18(this, 671));
    }

    public NewSharePanelDialog() {
        C1089850eMG c1089850eMG = new C1089850eMG();
        c1089850eMG.LIZIZ(SharePanelScene.EDIT_PAGE_SHARE.getScene());
        this.sharePanelConfig = c1089850eMG.LIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC1090110eMg interfaceC1090110eMg = this.postscriptComponent;
        if (interfaceC1090110eMg != null) {
            interfaceC1090110eMg.onDestroy();
        }
        InterfaceC1082490eAO interfaceC1082490eAO = this.contactListComponent;
        if (interfaceC1082490eAO != null) {
            interfaceC1082490eAO.onDestroy();
        }
    }

    private final boolean isAISearch() {
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        CreationData creationData = this.creationData;
        if (creationData != null && (editorData = creationData.getEditorData()) != null && (packData = editorData.getPackData()) != null && (!(packData instanceof Collection) || !packData.isEmpty())) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJIFFI((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final RotateAnimation createSaveLoadingAnimation() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(666L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setRepeatMode(1);
        return rotateAnimation;
    }

    private final C1082370eAC initContactListConfig() {
        C1082440eAJ c1082440eAJ = new C1082440eAJ();
        c1082440eAJ.LIZ = this.contactListContainer;
        C1089860eMH c1089860eMH = this.sharePanelConfig;
        c1082440eAJ.LIZLLL = c1089860eMH.LIZIZ;
        c1082440eAJ.LIZIZ = this;
        c1082440eAJ.LJFF = true;
        c1082440eAJ.LIZJ = c1089860eMH.LIZJ;
        c1082440eAJ.LJIILL = false;
        c1082440eAJ.LJI = true;
        c1082440eAJ.LJIJ = true;
        c1082440eAJ.LJIILJJIL = new C1082380eAD(10, 16, 6, 10);
        C1082400eAF c1082400eAF = new C1082400eAF();
        c1082400eAF.LIZIZ = false;
        c1082400eAF.LIZJ = true;
        c1082400eAF.LJ = new C1082380eAD(20, 8, 14, 8);
        c1082400eAF.LIZLLL = 17.0f;
        C1082390eAE params = c1082400eAF.LIZ();
        Intrinsics.checkNotNullParameter(params, "params");
        c1082440eAJ.LJII = params;
        C1089860eMH c1089860eMH2 = this.sharePanelConfig;
        c1082440eAJ.LJIIL = c1089860eMH2.LIZ;
        c1082440eAJ.LJIIIZ = c1089860eMH2.LJ;
        c1082440eAJ.LJIIIIZZ = new InterfaceC1034380cun() { // from class: X.0eMx
            @Override // X.InterfaceC1034380cun
            public final void LIZ(List<IMContact> list) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZIZ(IMContact iMContact, boolean z) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZJ(IMShareContactType itemType, IMContact iMContact) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZLLL(boolean z) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LJFF(IMContact iMContact, String str) {
            }

            @Override // X.InterfaceC1034380cun
            public final void onScrollStateChanged(int i) {
            }

            @Override // X.InterfaceC1034380cun
            public final void onCancelClick() {
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC1034380cun
            public final void LJ(IMShareContactType itemType, IMContact iMContact) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                if (C1081650e92.LIZ(itemType)) {
                    this.LIZ.dismiss();
                }
            }
        };
        c1082440eAJ.LJIIJJI = true;
        c1082440eAJ.LJIL = new InterfaceC1840010xsC() { // from class: X.0eMv
            @Override // X.InterfaceC1840010xsC
            public final void onDialogDismiss() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void onDialogShow() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void LIZJ(Bundle data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.dismiss();
                this.LIZ.mobPanelItemClick("friend");
                Function2<LongPressPanelClickEvent, Bundle, Unit> onEventCallback = this.LIZ.getOnEventCallback();
                if (onEventCallback != null) {
                    onEventCallback.invoke(LongPressPanelClickEvent.CLICK_IM_SHARE, data);
                }
            }
        };
        return c1082440eAJ.LIZ();
    }

    private final C1846430y2Y initPostScriptConfig() {
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        C1846420y2X c1846420y2X = new C1846420y2X();
        c1846420y2X.LIZ = this.postScriptContainer;
        C1089860eMH c1089860eMH = this.sharePanelConfig;
        c1846420y2X.LIZJ = c1089860eMH.LIZIZ;
        c1846420y2X.LIZIZ = this;
        c1846420y2X.LJI = c1089860eMH.LJJ;
        c1846420y2X.LJIILLIIL = c1089860eMH.LJIL;
        c1846420y2X.LJIJ = true;
        c1846420y2X.LJIIJ = c1089860eMH.LJ;
        c1846420y2X.LJIJI = c1089860eMH.LJIIIZ;
        c1846420y2X.LJIJJ = c1089860eMH.LIZ;
        c1846420y2X.LJIJJLI = Boolean.TRUE;
        c1846420y2X.LJIIIZ = new AbstractC1844090xym() { // from class: X.0eMs
            @Override // X.AbstractC1844090xym
            public final boolean LIZ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                return true;
            }

            @Override // X.AbstractC1844090xym
            public final boolean LIZIZ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                return true;
            }

            @Override // X.AbstractC1844090xym
            public final void LIZLLL() {
                this.LIZ.dismiss();
            }

            @Override // X.AbstractC1844090xym
            public final void LIZJ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                this.LIZ.dismiss();
            }

            @Override // X.AbstractC1844090xym
            public final void LJ(boolean z) {
                NewSharePanelDialog newSharePanelDialog = this.LIZ;
                newSharePanelDialog.sharePanelConfig.LJIIJJI = z;
                if (z) {
                    ViewGroup viewGroup = newSharePanelDialog.postScriptContainer;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    final NewSharePanelDialog newSharePanelDialog2 = this.LIZ;
                    ViewGroup viewGroup2 = newSharePanelDialog2.postScriptContainer;
                    if (viewGroup2 != null) {
                        final Ref.IntRef intRef3 = intRef2;
                        final Ref.IntRef intRef4 = intRef;
                        TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0eMy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int height;
                                Ref.IntRef intRef5 = intRef3;
                                ViewGroup viewGroup3 = newSharePanelDialog2.postScriptContainer;
                                int height2 = 0;
                                if (viewGroup3 != null) {
                                    height = viewGroup3.getHeight();
                                } else {
                                    height = 0;
                                }
                                intRef5.element = height;
                                Ref.IntRef intRef6 = intRef4;
                                ViewGroup viewGroup4 = newSharePanelDialog2.contactListContainer;
                                if (viewGroup4 != null) {
                                    height2 = viewGroup4.getHeight();
                                }
                                intRef6.element = height2;
                            }
                        });
                    }
                    ViewGroup viewGroup3 = this.LIZ.actionsContainer;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(4);
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup4 = newSharePanelDialog.postScriptContainer;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(8);
                }
                ViewGroup viewGroup5 = this.LIZ.actionsContainer;
                if (viewGroup5 == null) {
                    return;
                }
                viewGroup5.setVisibility(0);
            }

            @Override // X.AbstractC1844090xym
            public final void LJFF(int i, boolean z, boolean z2) {
                int i2 = intRef2.element + intRef.element + i;
                if (z) {
                    this.LIZ.setPeekHeight(i2);
                    InterfaceC1090110eMg interfaceC1090110eMg = this.LIZ.postscriptComponent;
                    if (interfaceC1090110eMg != null) {
                        Lazy lazy = UtilsKt.LIZ;
                        interfaceC1090110eMg.LIZLLL(UnitUtils.dp2px(8));
                        return;
                    }
                    return;
                }
                InterfaceC1090110eMg interfaceC1090110eMg2 = this.LIZ.postscriptComponent;
                if (interfaceC1090110eMg2 != null) {
                    Lazy lazy2 = UtilsKt.LIZ;
                    interfaceC1090110eMg2.LIZLLL(UnitUtils.dp2px(16));
                }
                if (!z2) {
                    return;
                }
                this.LIZ.setPeekHeight(i2);
            }
        };
        c1846420y2X.LJIIJJI = true;
        c1846420y2X.LJIILJJIL = new InterfaceC1840010xsC() { // from class: X.0eMw
            @Override // X.InterfaceC1840010xsC
            public final void onDialogDismiss() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void onDialogShow() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void LIZJ(Bundle data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.dismiss();
                this.LIZ.mobPanelItemClick("chat_merge");
                Function2<LongPressPanelClickEvent, Bundle, Unit> onEventCallback = this.LIZ.getOnEventCallback();
                if (onEventCallback != null) {
                    onEventCallback.invoke(LongPressPanelClickEvent.CLICK_IM_SHARE, data);
                }
            }
        };
        return c1846420y2X.LIZ();
    }

    private final void inflateActionsArea() throws Throwable {
        InterfaceC762920TpX interfaceC762920TpX;
        MutableLiveData mutableLiveDataUG0;
        MutableLiveData mutableLiveDataXf;
        Creation creation;
        FeatureConfig featureConfig;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorQuickSave quickSave;
        TextView textView;
        InterfaceC762920TpX interfaceC762920TpX2;
        MutableLiveData mutableLiveDataUG02;
        MutableLiveData mutableLiveDataXf2;
        InterfaceC762920TpX interfaceC762920TpX3;
        MutableLiveData mutableLiveDataUG03;
        MutableLiveData mutableLiveDataXf3;
        ViewGroup viewGroup = this.actionsContainer;
        if (viewGroup == null) {
            return;
        }
        int intValue = ABManager.getInstance().getIntValue(true, "studio_save_local_opt_share_panel_style", 31744, 0);
        if (intValue == 3 && isAISearch()) {
            intValue = 1;
        }
        if (intValue != 1) {
            if (intValue != 2) {
                if (intValue != 3) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d4495, viewGroup, true);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wte);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wtg);
                InterfaceC762920TpX interfaceC762920TpX4 = this.quickSaveApi;
                if (interfaceC762920TpX4 != null && (mutableLiveDataXf3 = interfaceC762920TpX4.Xf()) != null) {
                    mutableLiveDataXf3.observe(this, new C2282808qF(new ALambdaS247S0300000_24(imageView, this, textView2, 62)));
                }
                if (C756070TeU.LIZ() && (interfaceC762920TpX3 = this.quickSaveApi) != null && (mutableLiveDataUG03 = interfaceC762920TpX3.UG0()) != null) {
                    mutableLiveDataUG03.observe(this, new C2282808qF(new ALambdaS477S0200000_4(this, textView2, BuildConfig.VERSION_CODE)));
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d4494, viewGroup, true);
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ky9);
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0mj_res_0x7f0aad5f);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zfe);
                InterfaceC762920TpX interfaceC762920TpX5 = this.quickSaveApi;
                if (interfaceC762920TpX5 != null && (mutableLiveDataXf2 = interfaceC762920TpX5.Xf()) != null) {
                    mutableLiveDataXf2.observe(this, new C2282808qF(new ALambdaS102S0400000_24(imageView2, this, textView3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 17)));
                }
                if (C756070TeU.LIZ() && (interfaceC762920TpX2 = this.quickSaveApi) != null && (mutableLiveDataUG02 = interfaceC762920TpX2.UG0()) != null) {
                    mutableLiveDataUG02.observe(this, new C2282808qF(new ALambdaS477S0200000_4(this, textView3, 120)));
                }
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d4493, viewGroup, true);
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wte);
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wtg);
            InterfaceC762920TpX interfaceC762920TpX6 = this.quickSaveApi;
            if (interfaceC762920TpX6 != null && (mutableLiveDataXf = interfaceC762920TpX6.Xf()) != null) {
                mutableLiveDataXf.observe(this, new C2282808qF(new ALambdaS247S0300000_24(imageView3, this, textView4, 61)));
            }
            if (C756070TeU.LIZ() && (interfaceC762920TpX = this.quickSaveApi) != null && (mutableLiveDataUG0 = interfaceC762920TpX.UG0()) != null) {
                mutableLiveDataUG0.observe(this, new C2282808qF(new ALambdaS477S0200000_4(this, textView4, 119)));
            }
        }
        CreationData creationData = this.creationData;
        if (creationData != null && (creation = creationData.getCreation()) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (quickSave = feature.getQuickSave()) != null && Intrinsics.areEqual(quickSave.isSocialCamera(), Boolean.TRUE) && C756070TeU.LIZ() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u5m)) != null) {
            textView.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f112a39));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wsw);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(this, 569));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wtf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS42S0100000_4(this, 570));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wta);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS42S0100000_4(this, 571));
        }
    }

    public final void setCreationData(CreationData creationData) {
        this.creationData = creationData;
    }

    public final void setOnEventCallback(Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2) {
        this.onEventCallback = function2;
    }

    public final void setQuickSaveApi(InterfaceC762920TpX interfaceC762920TpX) {
        this.quickSaveApi = interfaceC762920TpX;
    }

    public final void mobPanelItemClick(String str) {
        CreativeMonitorExperiment.LJII("more_button_function_click", new ALambdaS75S1000000_24(str, 8));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2 = this.onEventCallback;
        if (function2 != null) {
            function2.invoke(LongPressPanelClickEvent.DISMISS_DIALOG, null);
        }
    }

    public final void setPeekHeight(int i) {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        Dialog dialog = getDialog();
        View viewFindViewById = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.ehu);
        }
        if (!(viewFindViewById instanceof FrameLayout) || viewFindViewById == null || (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) == null) {
            return;
        }
        bottomSheetBehaviorFrom.setPeekHeight(i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.contactListContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ex__res_0x7f0a2438);
        this.postScriptContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.postscript_container);
        this.actionsContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u9);
        inflateActionsArea();
        this.contactListComponent = IMProxy.get().getShareService().LJFF(initContactListConfig());
        this.postscriptComponent = IMProxy.get().getShareService().LJII(initPostScriptConfig());
        mobPanelShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b99, viewGroup, false);
    }
}
