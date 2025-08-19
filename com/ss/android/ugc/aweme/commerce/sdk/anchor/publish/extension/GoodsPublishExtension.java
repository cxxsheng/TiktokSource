package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension;

import X.C029F;
import X.C029G;
import X.C1027220cjF;
import X.C1027670cjy;
import X.C1030040cnn;
import X.C16YH;
import X.C16YZ;
import X.C20836116Yq;
import X.C20836516Yu;
import X.C2249061Cth;
import X.C508720JqV;
import X.C818910Vxe;
import X.InterfaceC1026310chm;
import X.InterfaceC20836216Yr;
import Y.ACListenerS24S0400000_42;
import Y.AObjectS136S0300000_42;
import Y.AObjectS179S0100000_42;
import Y.AObjectS93S0200000_42;
import Y.AObserverS271S0100000_42;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.GoodsPublishExtension;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.commercialize.anchor.PublishExtensionServiceImpl;
import com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService;
import com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.model.BusinessGoodsPublishModel;
import com.ss.android.ugc.aweme.shortvideo.model.BusinessGoodsPublishSetting;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GoodsPublishExtension extends AbsAVPublishAnchorMobCommonExtension<InterfaceC1026310chm> {
    public C20836116Yq a;
    public BusinessGoodsPublishModel b;
    public ExtensionDataRepo c;
    public AVPublishContentType d;
    public CommerceModel e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy((GoodsPublishExtension$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.GoodsPublishExtension$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "GoodsPublishExtension$handler$2_invoke");
            return transmitHandler;
        }
    });

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "GoodsPublishExtension";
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
        return new InterfaceC1026310chm() { // from class: X.0cht
        };
    }

    public final C20836116Yq LIZ() {
        C20836116Yq c20836116Yq = this.a;
        if (c20836116Yq != null) {
            return c20836116Yq;
        }
        Intrinsics.throwUninitializedPropertyAccessException("delegate");
        return null;
    }

    public final void LIZIZ() {
        String str;
        String strLIZ;
        if (this.b == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilderNewBuilder.appendParam("product_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_add_product_bar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.GoodsPublishExtension", "com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.GoodsPublishExtension", "jumpToSelectGoods", "()V", "0");
        BusinessGoodsPublishModel businessGoodsPublishModel = this.b;
        if (businessGoodsPublishModel == null || (strLIZ = businessGoodsPublishModel.LIZ()) == null) {
            strLIZ = "";
        }
        String cache = SharePrefCache.inst().getReactAddShopUrl().getCache();
        Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
        C029F c029fLIZ = C029G.LIZ(cache);
        c029fLIZ.LIZ("enterFrom", "videoWindow");
        c029fLIZ.LIZ("draftId", strLIZ);
        String string = c029fLIZ.LIZIZ().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (C1027220cjF.LIZIZ().getCommerceBulletExperiment()) {
            string = BulletUriBuilder.LIZ(string, null);
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(string);
    }

    public final void LIZLLL() {
        String strLIZJ;
        BusinessGoodsPublishModel businessGoodsPublishModel = this.b;
        if (businessGoodsPublishModel != null) {
            strLIZJ = businessGoodsPublishModel.LIZJ();
        } else {
            strLIZJ = null;
        }
        C1027670cjy.LIZLLL(strLIZJ);
        LIZ().setBusinessGoodsInfo(new BusinessGoodsPublishModel("", ""));
        ExtensionDataRepo extensionDataRepo = this.c;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        extensionDataRepo.isGoodsAdd().setValue(Boolean.valueOf(LIZ().r));
        this.b = null;
        LJII(true);
        LJI(null);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        Anchor anchor;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        ExtensionDataRepo extensionDataRepo = this.c;
        String id = null;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        extensionDataRepo.getGoodsExtension().setValue(Boolean.valueOf(zShouldShowAnchorExtension));
        C20836116Yq c20836116YqLIZ = LIZ();
        if (zShouldShowAnchorExtension) {
            boolean zAreEqual = Intrinsics.areEqual(getExtensionMisc().getExtensionDataRepo().isGoodsAdd().getValue(), Boolean.TRUE);
            Integer numValueOf = Integer.valueOf(C20836516Yu.LIZ(this.e));
            CommerceModel commerceModel = this.e;
            if (commerceModel != null && (anchor = commerceModel.getAnchor()) != null) {
                id = anchor.getId();
            }
            AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, zAreEqual, numValueOf, false, id, 4, null);
            i = 0;
        } else {
            i = 8;
        }
        c20836116YqLIZ.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        IPublishExtensionService iPublishExtensionServiceLJFF;
        IAnchorListManager iAnchorListManagerLJIIIIZZ;
        List<AnchorPublishStruct> listLJ;
        AVPublishContentType aVPublishContentType = null;
        IABTestService iABTestServiceAbTestService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService();
        AVPublishContentType aVPublishContentType2 = this.d;
        if (aVPublishContentType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentType");
        } else {
            aVPublishContentType = aVPublishContentType2;
        }
        if (iABTestServiceAbTestService.isPublishAnchorsPolymerizeV1Open(aVPublishContentType)) {
            return false;
        }
        IPublishExtensionService iPublishExtensionServiceLJFF2 = PublishExtensionServiceImpl.LJFF();
        if ((iPublishExtensionServiceLJFF2 != null && iPublishExtensionServiceLJFF2.LIZJ(getExtensionMisc())) || ((iPublishExtensionServiceLJFF = PublishExtensionServiceImpl.LJFF()) != null && iPublishExtensionServiceLJFF.LIZIZ(getExtensionMisc()))) {
            return false;
        }
        IPublishExtensionService iPublishExtensionServiceLJFF3 = PublishExtensionServiceImpl.LJFF();
        if ((iPublishExtensionServiceLJFF3 == null || !iPublishExtensionServiceLJFF3.LIZLLL(getExtensionMisc())) && (iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ()) != null && (listLJ = iAnchorListManagerLJIIIIZZ.LJ(getExtensionMisc())) != null && listLJ.size() == 1) {
            if ((listLJ instanceof Collection) && listLJ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                if (((AnchorPublishStruct) it.next()).getType() == AnchorBusinessType.SHOP.getTYPE()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onStickyAnchor(final C1030040cnn c1030040cnn) {
        if (c1030040cnn == null) {
            return;
        }
        EventBus.getDefault().removeStickyEvent(c1030040cnn);
        ((Handler) this.f.getValue()).post(new Runnable() { // from class: X.0cnq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onAsyncGoodsInfoEvent(new C16YH(c1030040cnn.LIZ));
            }
        });
    }

    public final void LJII(boolean z) {
        if (z) {
            LIZ().setAlpha(1.0f);
            LIZ().setEnable(true);
        } else {
            LIZ().setAlpha(0.5f);
            LIZ().setEnable(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        ExtensionDataRepo extensionDataRepo = this.c;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        if (Intrinsics.areEqual(extensionDataRepo.getWithStarAtlasOrderGoods().getValue(), Boolean.FALSE)) {
            LJFF(publishOutput.getCreationId());
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        ExtensionDataRepo extensionDataRepo = this.c;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        if (Intrinsics.areEqual(extensionDataRepo.getWithStarAtlasOrderGoods().getValue(), Boolean.FALSE)) {
            LJFF(publishOutput.getCreationId());
        }
    }

    public final void LJFF(String str) {
        BusinessGoodsPublishModel businessGoodsPublishModel = this.b;
        if (businessGoodsPublishModel != null) {
            businessGoodsPublishModel.LIZLLL(str);
            BusinessGoodsPublishSetting businessGoodsPublishSettingLIZIZ = C1027670cjy.LIZIZ();
            if (businessGoodsPublishSettingLIZIZ == null) {
                businessGoodsPublishSettingLIZIZ = new BusinessGoodsPublishSetting();
                businessGoodsPublishSettingLIZIZ.setUserId(AccountProxyService.userService().getCurUserId());
            }
            List<BusinessGoodsPublishModel> goodsPublishModels = businessGoodsPublishSettingLIZIZ.getGoodsPublishModels();
            if (goodsPublishModels == null) {
                goodsPublishModels = new ArrayList<>();
            } else {
                goodsPublishModels.remove(businessGoodsPublishModel);
            }
            goodsPublishModels.add(businessGoodsPublishModel);
            businessGoodsPublishSettingLIZIZ.setGoodsPublishModels(goodsPublishModels);
            List<BusinessGoodsPublishSetting> listLIZJ = C1027670cjy.LIZJ();
            listLIZJ.remove(businessGoodsPublishSettingLIZIZ);
            listLIZJ.add(businessGoodsPublishSettingLIZIZ);
            C818910Vxe.LIZ.LIZJ().LIZLLL(GsonProtectorUtils.toJson(new Gson(), listLIZJ), false);
            C1027670cjy.LIZ = businessGoodsPublishSettingLIZIZ;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAsyncGoodsInfoEvent(C16YH c16yh) {
        Integer numValueOf;
        Anchor anchor;
        if (shouldShowAnchorExtension() && c16yh != null) {
            AnchorTransData anchorTransData = c16yh.LIZ;
            if (anchorTransData != null) {
                try {
                    this.b = new BusinessGoodsPublishModel(new JSONObject(anchorTransData.getAnchorContent()).optString("shop_draft_id"), anchorTransData.getTitle());
                    LIZ().setBusinessGoodsInfo(this.b);
                    LIZ().LIZ(false);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ext1.goo44", "hgooe", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                ExtensionDataRepo extensionDataRepo = this.c;
                String id = null;
                if (extensionDataRepo == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                    extensionDataRepo = null;
                }
                extensionDataRepo.isGoodsAdd().postValue(Boolean.TRUE);
                CommerceModel commerceModel = this.e;
                if (commerceModel != null) {
                    numValueOf = Integer.valueOf(C20836516Yu.LIZ(commerceModel));
                } else {
                    numValueOf = null;
                }
                CommerceModel commerceModel2 = this.e;
                if (commerceModel2 != null && (anchor = commerceModel2.getAnchor()) != null) {
                    id = anchor.getId();
                }
                mobUpdateData(true, numValueOf, id);
                LJI(anchorTransData);
                return;
            }
            LIZLLL();
        }
    }

    public final void LJ(BusinessGoodsPublishModel businessGoodsPublishModel) {
        IAnchorListManager iAnchorListManagerLJIIIIZZ;
        List<AnchorPublishStruct> anchorList;
        int i = 1;
        ExtensionDataRepo extensionDataRepo = null;
        if (!shouldShowAnchorExtension() && (iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ()) != null && (anchorList = iAnchorListManagerLJIIIIZZ.getAnchorList()) != null && anchorList.size() > 1 && (!(anchorList instanceof Collection) || !anchorList.isEmpty())) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) it.next();
                if (anchorPublishStruct != null && anchorPublishStruct.getType() == AnchorBusinessType.SHOP.getTYPE()) {
                    if (businessGoodsPublishModel != null) {
                        ExtensionDataRepo extensionDataRepo2 = this.c;
                        if (extensionDataRepo2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                        } else {
                            extensionDataRepo = extensionDataRepo2;
                        }
                        AnchorUpdater updateAnchor = extensionDataRepo.getUpdateAnchor();
                        int type = AnchorBusinessType.SHOP.getTYPE();
                        String json = GsonProtectorUtils.toJson(new Gson(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("shop_draft_id", businessGoodsPublishModel.LIZ())));
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        String strLIZIZ = businessGoodsPublishModel.LIZIZ();
                        if (Intrinsics.areEqual(extensionDataRepo.getWithStarAtlasOrderGoods().getValue(), Boolean.TRUE)) {
                            i = 999;
                        }
                        updateAnchor.setValue(new AnchorTransData("inner_auto_add", type, json, strLIZIZ, "", Integer.valueOf(i), "", null, null));
                        return;
                    }
                }
            }
        }
        this.b = businessGoodsPublishModel;
        LIZ().setBusinessGoodsInfo(businessGoodsPublishModel);
        LIZ().LIZ(false);
        if (businessGoodsPublishModel != null) {
            ExtensionDataRepo extensionDataRepo3 = this.c;
            if (extensionDataRepo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo3 = null;
            }
            extensionDataRepo3.getResetLinkAction().invoke();
            ExtensionDataRepo extensionDataRepo4 = this.c;
            if (extensionDataRepo4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo4 = null;
            }
            extensionDataRepo4.getResetPoiAction().invoke();
            ExtensionDataRepo extensionDataRepo5 = this.c;
            if (extensionDataRepo5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo5 = null;
            }
            MutableLiveData<Boolean> linkState = extensionDataRepo5.getLinkState();
            Boolean bool = Boolean.FALSE;
            linkState.setValue(bool);
            ExtensionDataRepo extensionDataRepo6 = this.c;
            if (extensionDataRepo6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo6 = null;
            }
            LIZJ(extensionDataRepo6, true);
            ExtensionDataRepo extensionDataRepo7 = this.c;
            if (extensionDataRepo7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo7 = null;
            }
            extensionDataRepo7.getLocationState().setValue(bool);
            ExtensionDataRepo extensionDataRepo8 = this.c;
            if (extensionDataRepo8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo8 = null;
            }
            extensionDataRepo8.getEnterpriseMarketingToolState().setValue(bool);
            ExtensionDataRepo extensionDataRepo9 = this.c;
            if (extensionDataRepo9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            } else {
                extensionDataRepo = extensionDataRepo9;
            }
            extensionDataRepo.isGoodsAdd().setValue(Boolean.valueOf(LIZ().r));
        }
    }

    public final void LJI(AnchorTransData anchorTransData) {
        CommerceModel commerceModel;
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        int iIntValue = 0;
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
        this.e = commerceModel;
        C16YZ publishExtensionDataContainer2 = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer2 != null) {
            publishExtensionDataContainer2.setCommerceModel(this.e);
        }
    }

    public final void LIZJ(ExtensionDataRepo extensionDataRepo, boolean z) {
        boolean z2;
        boolean z3;
        ICommercializeGlueService iCommercializeGlueServiceLJJIFFI;
        Boolean value = extensionDataRepo.getWithStarAtlasAnchor().getValue();
        Boolean bool = Boolean.TRUE;
        boolean z4 = false;
        if (Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(extensionDataRepo.getWithStarAtlasOrderGoods().getValue(), bool) || Intrinsics.areEqual(extensionDataRepo.getWithStarAtlasOrderLink().getValue(), bool) || Intrinsics.areEqual(extensionDataRepo.getWithStarAtlasOrderPoi().getValue(), bool) || ((iCommercializeGlueServiceLJJIFFI = CommercializeGlueService.LJJIFFI()) != null && iCommercializeGlueServiceLJJIFFI.LJIIIZ())) {
            z2 = true;
        } else {
            z2 = false;
        }
        ExtensionState value2 = extensionDataRepo.getPoiTaskState().getValue();
        if (value2 != null && value2.isSelected() && value2.isAvailable()) {
            z3 = true;
        } else {
            z3 = false;
        }
        MutableLiveData<Boolean> locationState = extensionDataRepo.getLocationState();
        if (!z && !z3 && !z2) {
            z4 = true;
        }
        locationState.setValue(Boolean.valueOf(z4));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreate(component, uiContainer, bundle, contentType, publishOutput, extensionMisc, callback);
        this.d = contentType;
        EventBusWrapper.register(this);
        this.c = extensionMisc.getExtensionDataRepo();
        setExtensionMisc(extensionMisc);
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        Context context = extensionWidgetContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C20836116Yq c20836116Yq = new C20836116Yq(context);
        extensionWidgetContainer.addView(c20836116Yq, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        c20836116Yq.setGravity(16);
        c20836116Yq.setOrientation(0);
        this.a = c20836116Yq;
        ExtensionDataRepo extensionDataRepo = this.c;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        extensionDataRepo.getRestoreGoodsPublishModel().observe(component, new C508720JqV(new ALambdaS908S0100000_24(this, 336)));
        BusinessGoodsPublishModel businessGoodsPublishModelLIZ = C1027670cjy.LIZ(publishOutput.getFilePath());
        if (businessGoodsPublishModelLIZ != null) {
            businessGoodsPublishModelLIZ.LIZLLL(publishOutput.getCreationId());
            LJ(businessGoodsPublishModelLIZ);
        } else {
            LJ(C1027670cjy.LIZ(publishOutput.getCreationId()));
        }
        LIZ().setStateChangeCB(new InterfaceC20836216Yr() { // from class: X.16Ys
            @Override // X.InterfaceC20836216Yr
            public final void LIZ(boolean z) {
                boolean z2 = !z;
                if (z2) {
                    this.LIZ.getClass();
                    ICommercializeGlueService iCommercializeGlueServiceLJJIFFI = CommercializeGlueService.LJJIFFI();
                    if (iCommercializeGlueServiceLJJIFFI != null && iCommercializeGlueServiceLJJIFFI.LJIIIZ()) {
                        z2 = false;
                    }
                }
                GoodsPublishExtension goodsPublishExtension = this.LIZ;
                ExtensionDataRepo extensionDataRepo2 = goodsPublishExtension.c;
                ExtensionDataRepo extensionDataRepo3 = null;
                if (extensionDataRepo2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                    extensionDataRepo2 = null;
                }
                goodsPublishExtension.LIZJ(extensionDataRepo2, z);
                ExtensionDataRepo extensionDataRepo4 = this.LIZ.c;
                if (extensionDataRepo4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                    extensionDataRepo4 = null;
                }
                extensionDataRepo4.getEnterpriseMarketingToolState().setValue(Boolean.valueOf(z2));
                ExtensionDataRepo extensionDataRepo5 = this.LIZ.c;
                if (extensionDataRepo5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                } else {
                    extensionDataRepo3 = extensionDataRepo5;
                }
                extensionDataRepo3.getLinkState().setValue(Boolean.valueOf(z2));
            }
        });
        refreshAnchorShow();
        SharePrefCacheItem<Boolean> showAddBusinessGoodsDot = SharePrefCache.inst().getShowAddBusinessGoodsDot();
        if (showAddBusinessGoodsDot != null && !showAddBusinessGoodsDot.getCache().booleanValue()) {
            LIZ().LIZ(false);
        } else {
            LIZ().LIZ(true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(), new ACListenerS24S0400000_42(this, extensionMisc, component, contentType, 1));
        extensionMisc.getExtensionDataRepo().getGoodsState().observe(component, new AObjectS93S0200000_42(extensionMisc, this, 4));
        extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolSelected().observe(component, new AObjectS179S0100000_42(this, 72));
        extensionMisc.getExtensionDataRepo().setResetGoodsAction(new ALambdaS873S0100000_42(this, 138));
        extensionMisc.getExtensionDataRepo().getAddedTagsInfo().observe(component, new AObjectS136S0300000_42(this, extensionMisc, component, 1));
        extensionMisc.getExtensionDataRepo().getBookAnchorShow().observe(component, new C508720JqV(new ALambdaS926S0100000_42(this, 164)));
        extensionMisc.getExtensionDataRepo().getAnchorListChange().observe(component, new AObserverS271S0100000_42(this, 41));
    }
}
