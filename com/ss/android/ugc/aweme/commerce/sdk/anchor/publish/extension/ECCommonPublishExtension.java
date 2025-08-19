package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension;

import X.C1026300chl;
import X.C16YH;
import X.C16YZ;
import X.C20835016Yf;
import Y.ACListenerS54S0200000_42;
import Y.AObjectS179S0100000_42;
import Y.AObjectS93S0200000_42;
import Y.AObserverS271S0100000_42;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.util.UriUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.commercialize.anchor.PublishExtensionServiceImpl;
import com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class ECCommonPublishExtension extends AbsAVPublishAnchorMobCommonExtension<C1026300chl> {
    public C20835016Yf a;
    public AVPublishContentType b;
    public ExtensionDataRepo c;
    public CommerceModel d;
    public AnchorPublishStruct e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 137));

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "ECCommonPublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final Object provideExtensionData() {
        return new Object() { // from class: X.0chl
        };
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        boolean z;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        getExtensionMisc().getExtensionDataRepo().getEcAnchorState().setValue(Boolean.valueOf(zShouldShowAnchorExtension));
        C20835016Yf c20835016Yf = this.a;
        Integer numValueOf = null;
        if (c20835016Yf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20835016Yf = null;
        }
        if (zShouldShowAnchorExtension) {
            i = 0;
            if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                z = true;
            } else {
                z = false;
            }
            AnchorPublishStruct anchorPublishStruct = this.e;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, z, numValueOf, false, null, 12, null);
        } else {
            i = 8;
        }
        c20835016Yf.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        IAnchorListManager iAnchorListManagerLJIIIIZZ;
        List<AnchorPublishStruct> listLJ;
        AVPublishContentType aVPublishContentType = null;
        IABTestService iABTestServiceAbTestService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService();
        AVPublishContentType aVPublishContentType2 = this.b;
        if (aVPublishContentType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentType");
        } else {
            aVPublishContentType = aVPublishContentType2;
        }
        if (iABTestServiceAbTestService.isPublishAnchorsPolymerizeV1Open(aVPublishContentType)) {
            return false;
        }
        IPublishExtensionService iPublishExtensionServiceLJFF = PublishExtensionServiceImpl.LJFF();
        if ((iPublishExtensionServiceLJFF == null || !iPublishExtensionServiceLJFF.LIZJ(getExtensionMisc())) && (iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ()) != null && (listLJ = iAnchorListManagerLJIIIIZZ.LJ(getExtensionMisc())) != null && listLJ.size() == 1) {
            if ((listLJ instanceof Collection) && listLJ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                if (LIZIZ(((AnchorPublishStruct) it.next()).getType())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LIZJ(ExtensionMisc extensionMisc) {
        IPublishExtensionService iPublishExtensionServiceLJFF = PublishExtensionServiceImpl.LJFF();
        if (iPublishExtensionServiceLJFF != null) {
            iPublishExtensionServiceLJFF.LJ(extensionMisc);
        }
        C20835016Yf c20835016Yf = this.a;
        if (c20835016Yf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20835016Yf = null;
        }
        c20835016Yf.LJI();
        ExtensionDataRepo extensionDataRepo = this.c;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        MutableLiveData<Boolean> mutableLiveDataIsECAnchorAdd = extensionDataRepo.isECAnchorAdd();
        C20835016Yf c20835016Yf2 = this.a;
        if (c20835016Yf2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20835016Yf2 = null;
        }
        mutableLiveDataIsECAnchorAdd.setValue(Boolean.valueOf(c20835016Yf2.r));
        LJ(true);
        LIZLLL(null);
    }

    public static UrlModel LIZ(int i) {
        int i2;
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        if (i == AnchorBusinessType.EC_MALL_ANCHOR.getTYPE()) {
            i2 = R.drawable.__res_0x7f08109e;
        } else if (i == AnchorBusinessType.EC_STORE_ANCHOR.getTYPE()) {
            i2 = R.drawable.__res_0x7f0810a2;
        } else if (i == AnchorBusinessType.EC_BOOK_ANCHOR.getTYPE()) {
            i2 = R.drawable.__res_0x7f08109c;
        } else if (i != AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE() && i != AnchorBusinessType.EC_SEARCH_ANCHOR.getTYPE()) {
            if (i != AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE() && i != AnchorBusinessType.EC_FOOD_TAKEOUT_ANCHOR.getTYPE()) {
                if (i == AnchorBusinessType.EC_MARK_ANCHOR.getTYPE()) {
                    i2 = R.drawable.__res_0x7f08109f;
                } else {
                    i2 = 0;
                }
            } else {
                i2 = R.drawable.__res_0x7f08109d;
            }
        } else {
            i2 = R.drawable.__res_0x7f0810a1;
        }
        arrayList.add(UriUtil.getUriForResourceId(i2).toString());
        urlModel.setUrlList(arrayList);
        return urlModel;
    }

    public static boolean LIZIZ(int i) {
        if (i != AnchorBusinessType.EC_MALL_ANCHOR.getTYPE() && i != AnchorBusinessType.EC_STORE_ANCHOR.getTYPE() && i != AnchorBusinessType.EC_BOOK_ANCHOR.getTYPE() && i != AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE() && i != AnchorBusinessType.EC_SEARCH_ANCHOR.getTYPE() && i != AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE() && i != AnchorBusinessType.EC_FOOD_TAKEOUT_ANCHOR.getTYPE() && i != AnchorBusinessType.EC_MARK_ANCHOR.getTYPE()) {
            return false;
        }
        return true;
    }

    public final void LJ(boolean z) {
        C20835016Yf c20835016Yf = null;
        if (z) {
            C20835016Yf c20835016Yf2 = this.a;
            if (c20835016Yf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                c20835016Yf2 = null;
            }
            c20835016Yf2.setAlpha(1.0f);
            C20835016Yf c20835016Yf3 = this.a;
            if (c20835016Yf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                c20835016Yf3 = null;
            }
            c20835016Yf3.setEnable(true);
            C20835016Yf c20835016Yf4 = this.a;
            if (c20835016Yf4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            } else {
                c20835016Yf = c20835016Yf4;
            }
            c20835016Yf.getLeftDrawableView().setEnabled(true);
            return;
        }
        C20835016Yf c20835016Yf5 = this.a;
        if (c20835016Yf5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20835016Yf5 = null;
        }
        c20835016Yf5.setAlpha(0.5f);
        C20835016Yf c20835016Yf6 = this.a;
        if (c20835016Yf6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20835016Yf6 = null;
        }
        c20835016Yf6.setEnable(false);
        C20835016Yf c20835016Yf7 = this.a;
        if (c20835016Yf7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        } else {
            c20835016Yf = c20835016Yf7;
        }
        c20835016Yf.getLeftDrawableView().setEnabled(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAsyncAnchorInfoEvent(C16YH c16yh) {
        if (shouldShowAnchorExtension() && c16yh != null) {
            AnchorTransData anchorTransData = c16yh.LIZ;
            if (anchorTransData != null) {
                try {
                    C20835016Yf c20835016Yf = this.a;
                    C20835016Yf c20835016Yf2 = null;
                    if (c20835016Yf == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                        c20835016Yf = null;
                    }
                    c20835016Yf.setECAnchorInfo(anchorTransData);
                    C20835016Yf c20835016Yf3 = this.a;
                    if (c20835016Yf3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                    } else {
                        c20835016Yf2 = c20835016Yf3;
                    }
                    c20835016Yf2.LIZ(false);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ext1.ecc10", "hance", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                getExtensionMisc().getExtensionDataRepo().isECAnchorAdd().postValue(Boolean.TRUE);
                LIZLLL(anchorTransData);
                return;
            }
            LIZJ(getExtensionMisc());
        }
    }

    public final void LIZLLL(AnchorTransData anchorTransData) {
        CommerceModel commerceModel;
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        int iIntValue = 0;
        CommerceModel commerceModel2 = null;
        if (anchorTransData != null) {
            Anchor anchor = commerceModel.getAnchor();
            if (anchor == null) {
                anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            }
            commerceModel.setAnchor(anchor);
            Anchor anchor2 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor2);
            anchor2.setType(anchorTransData.getBusinessType());
            Anchor anchor3 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor3);
            anchor3.setContent(anchorTransData.getAnchorContent());
            Anchor anchor4 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor4);
            anchor4.setTitle(anchorTransData.getTitle());
            Anchor anchor5 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor5);
            anchor5.setTag(anchorTransData.getAnchorTag());
            Anchor anchor6 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor6);
            anchor6.setId(anchorTransData.getId());
            Anchor anchor7 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor7);
            anchor7.setIcon(anchorTransData.getAnchorIcon());
            Anchor anchor8 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor8);
            Integer source = anchorTransData.getSource();
            if (source != null) {
                iIntValue = source.intValue();
            }
            anchor8.setSource(iIntValue);
            Anchor anchor9 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor9);
            anchor9.setSilentAdd(anchorTransData.isSilentAdd());
            Anchor anchor10 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor10);
            anchor10.setFrom(anchorTransData.getFrom());
        } else {
            Anchor anchor11 = commerceModel.getAnchor();
            if (anchor11 == null) {
                anchor11 = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            }
            commerceModel.setAnchor(anchor11);
            Anchor anchor12 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor12);
            anchor12.setType(AnchorBusinessType.NO_TYPE.getTYPE());
            Anchor anchor13 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor13);
            anchor13.setId("");
            Anchor anchor14 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor14);
            anchor14.setIcon(null);
            Anchor anchor15 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor15);
            anchor15.setContent("");
            Anchor anchor16 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor16);
            anchor16.setSource(0);
            Anchor anchor17 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor17);
            anchor17.setTitle("");
            Anchor anchor18 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor18);
            anchor18.setTag("");
            Anchor anchor19 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor19);
            anchor19.setSilentAdd(null);
            Anchor anchor20 = commerceModel.getAnchor();
            Intrinsics.checkNotNull(anchor20);
            anchor20.setFrom(null);
            commerceModel.setSeedId("");
            commerceModel.setSeedName("");
        }
        this.d = commerceModel;
        C16YZ publishExtensionDataContainer2 = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer2 != null) {
            CommerceModel commerceModel3 = this.d;
            if (commerceModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            } else {
                commerceModel2 = commerceModel3;
            }
            publishExtensionDataContainer2.setCommerceModel(commerceModel2);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        AnchorPublishStruct anchorPublishStruct;
        List<AnchorPublishStruct> anchorList;
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreate(component, uiContainer, bundle, contentType, publishOutput, extensionMisc, callback);
        EventBusWrapper.register(this);
        setExtensionMisc(extensionMisc);
        this.b = contentType;
        IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
        C20835016Yf c20835016Yf = null;
        if (iAnchorListManagerLJIIIIZZ != null && (anchorList = iAnchorListManagerLJIIIIZZ.getAnchorList()) != null) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (LIZIZ(((AnchorPublishStruct) next).getType())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            anchorPublishStruct = (AnchorPublishStruct) next;
        } else {
            anchorPublishStruct = null;
        }
        this.e = anchorPublishStruct;
        this.c = extensionMisc.getExtensionDataRepo();
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        C20835016Yf c20835016Yf2 = new C20835016Yf(extensionWidgetContainer.getContext());
        extensionWidgetContainer.addView(c20835016Yf2, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        c20835016Yf2.setGravity(16);
        c20835016Yf2.setOrientation(0);
        c20835016Yf2.s = this.e;
        c20835016Yf2.LJI();
        c20835016Yf2.setVisibility(8);
        this.a = c20835016Yf2;
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().LIZ(component, new AObjectS93S0200000_42(this, extensionMisc, 3));
        refreshAnchorShow();
        C20835016Yf c20835016Yf3 = this.a;
        if (c20835016Yf3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        } else {
            c20835016Yf = c20835016Yf3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20835016Yf, new ACListenerS54S0200000_42(this, extensionMisc, 24));
        extensionMisc.getExtensionDataRepo().getEcAnchorState().observe(component, new AObjectS179S0100000_42(this, 71));
        extensionMisc.getExtensionDataRepo().setResetECCommonAnchorAction(new ALambdaS567S0200000_42(this, extensionMisc, 18));
        extensionMisc.getExtensionDataRepo().getAnchorListChange().observe(component, new AObserverS271S0100000_42(this, 40));
    }
}
