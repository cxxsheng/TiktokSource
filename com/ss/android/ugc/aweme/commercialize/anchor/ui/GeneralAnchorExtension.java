package com.ss.android.ugc.aweme.commercialize.anchor.ui;

import X.C1499200p0V;
import X.C16YZ;
import X.C16Z1;
import X.C16Z7;
import X.C16ZT;
import X.C207688168t;
import X.C20837016Yz;
import X.InterfaceC20837316Zc;
import Y.ACListenerS54S0200000_42;
import Y.AObjectS179S0100000_42;
import Y.AObjectS93S0200000_42;
import Y.AObserverS271S0100000_42;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commercialize.abtest.ToolGeneralAnchorSingleCreation;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorDotAck;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.settings.PublishModifyAnchorSettings;
import com.ss.android.ugc.aweme.poi.anchor.AnchorPublishScene;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.GeneralAnchorModel;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GeneralAnchorExtension extends C16ZT<GeneralAnchorModel> {
    public static final /* synthetic */ int n = 0;
    public C16Z7 a;
    public AVPublishExtensionComponent b;
    public AnchorPublishStruct c;
    public String d;
    public CommerceModel e;
    public boolean f;
    public AVPublishContentType g;
    public boolean h;
    public AVPublishContentType j;
    public boolean k;
    public boolean l;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(92));

    /* renamed from: m, reason: collision with root package name */
    public final Integer[] f9128m = {Integer.valueOf(AnchorBusinessType.POI.getTYPE()), Integer.valueOf(AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()), Integer.valueOf(AnchorBusinessType.POI_CITY.getTYPE())};

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "GeneralAnchorExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final Object provideExtensionData() {
        return new GeneralAnchorModel();
    }

    public final AnchorPublishStruct LIZJ() {
        List<AnchorPublishStruct> listLJ;
        IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
        if (iAnchorListManagerLJIIIIZZ != null && (listLJ = iAnchorListManagerLJIIIIZZ.LJ(getExtensionMisc())) != null && LIZLLL()) {
            return listLJ.get(0);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        boolean zLIZIZ = AnchorDotAck.LIZIZ();
        int type = AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE();
        String str = this.d;
        if (str == null) {
            str = "";
        }
        LIZIZ(type, str, zLIZIZ);
    }

    public final boolean LIZLLL() {
        IAnchorListManager iAnchorListManagerLJIIIIZZ;
        List<AnchorPublishStruct> listLJ;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isPublishAnchorsPolymerizeV1Open(this.j) && (iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ()) != null && (listLJ = iAnchorListManagerLJIIIIZZ.LJ(getExtensionMisc())) != null && listLJ.size() == 1) {
            int type = listLJ.get(0).getType();
            int type2 = AnchorBusinessType.GENERAL_MIN.getTYPE();
            if (type <= AnchorBusinessType.GENERAL_MAX.getTYPE() && type2 <= type && !CommerceService.createICommerceServicebyMonsterPlugin(false).isECAnchor(type) && type != AnchorBusinessType.LIVE_RESERVATION.getTYPE()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        AnchorPublishStruct anchorPublishStruct;
        if (C20837016Yz.LJ(getExtensionMisc()) || C20837016Yz.LIZLLL(getExtensionMisc()) || C20837016Yz.LIZJ(getExtensionMisc())) {
            return false;
        }
        boolean z = true;
        if (this.f && (anchorPublishStruct = this.c) != null && anchorPublishStruct.getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE() && LIZLLL()) {
            return false;
        }
        ExtensionMisc extensionMisc = getExtensionMisc();
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.FALSE;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (SettingsManager.getInstance().getBooleanValue("yuandan_anchor_shootway_close_switch", false) || (!Intrinsics.areEqual(extensionMisc.getMobParam().getShootWay(), "ar_last_page") && !Intrinsics.areEqual(extensionMisc.getMobParam().getShootWay(), "ar_mid_page") && !Intrinsics.areEqual(extensionMisc.getMobParam().getShootWay(), "yearbook") && !Intrinsics.areEqual(extensionMisc.getMobParam().getShootWay(), "2024yuandan"))) {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            return false;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        boolean z;
        Integer numValueOf;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        getExtensionMisc().getExtensionDataRepo().getGeneralExtension().setValue(Boolean.valueOf(zShouldShowAnchorExtension));
        C16Z7 c16z7 = this.a;
        Integer numValueOf2 = null;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        if (zShouldShowAnchorExtension) {
            i = 0;
        } else {
            i = 8;
        }
        c16z7.setVisibility(i);
        if (zShouldShowAnchorExtension) {
            String str = "video_post_page";
            if (AnchorDotAck.LIZIZ()) {
                C16Z7 c16z72 = this.a;
                if (c16z72 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z72 = null;
                }
                c16z72.LIZ(true);
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "video_post_page");
                eventMapBuilder.appendParam("position", "add_label");
                eventMapBuilder.appendParam("label_business_type", AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("life_publish_reddot_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.anchor.ui.GeneralAnchorExtension", "com.ss.android.ugc.aweme.commercialize.anchor.ui.GeneralAnchorExtension", "checkShouldShowTradeDot", "()V", "0");
            } else {
                C16Z7 c16z73 = this.a;
                if (c16z73 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z73 = null;
                }
                c16z73.LIZ(false);
            }
            if (!this.l) {
                this.l = true;
                AnchorPublishStruct anchorPublishStruct = this.c;
                if (anchorPublishStruct != null && anchorPublishStruct.getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
                    if (this.g == AVPublishContentType.EditAweme) {
                        str = "video_edit_page";
                    }
                    C207688168t c207688168t = new C207688168t("add_label_btn_show");
                    c207688168t.LJFF(C1499200p0V.LIZ(anchorPublishStruct, str));
                    c207688168t.LIZJ();
                }
                if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                    z = true;
                } else {
                    z = false;
                }
                AnchorPublishStruct anchorPublishStruct2 = this.c;
                if (anchorPublishStruct2 != null) {
                    numValueOf = Integer.valueOf(anchorPublishStruct2.getType());
                } else {
                    numValueOf = null;
                }
                AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, z, numValueOf, false, null, 12, null);
                String strLIZIZ = FunctoolsKt.LIZIZ(this);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("anchor show: ");
                AnchorPublishStruct anchorPublishStruct3 = this.c;
                if (anchorPublishStruct3 != null) {
                    numValueOf2 = Integer.valueOf(anchorPublishStruct3.getType());
                }
                sb.append(numValueOf2);
                AdALogHelper.LIZIZ(strLIZIZ, StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJFF(boolean z) {
        C16Z7 c16z7 = null;
        if (z) {
            C16Z7 c16z72 = this.a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z72 = null;
            }
            c16z72.setAlpha(1.0f);
            C16Z7 c16z73 = this.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            c16z73.setEnable(true);
            C16Z7 c16z74 = this.a;
            if (c16z74 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z74;
            }
            c16z7.getLeftDrawableView().setEnabled(true);
            return;
        }
        C16Z7 c16z75 = this.a;
        if (c16z75 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z75 = null;
        }
        c16z75.setAlpha(0.5f);
        C16Z7 c16z76 = this.a;
        if (c16z76 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z76 = null;
        }
        c16z76.setEnable(false);
        C16Z7 c16z77 = this.a;
        if (c16z77 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z7 = c16z77;
        }
        c16z7.getLeftDrawableView().setEnabled(false);
        boolean zLIZIZ = AnchorDotAck.LIZIZ();
        int type = AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE();
        String str = this.d;
        if (str == null) {
            str = "";
        }
        LIZIZ(type, str, zLIZIZ);
    }

    public final void LJ(AnchorTransData anchorTransData) {
        CommerceModel commerceModel;
        Anchor anchor;
        Boolean canModifyAnchor;
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        int iIntValue = 0;
        CommerceModel commerceModel2 = null;
        if (anchorTransData != null) {
            Anchor anchor2 = commerceModel.getAnchor();
            if (anchor2 == null) {
                anchor2 = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            }
            commerceModel.setAnchor(anchor2);
            Anchor anchor3 = commerceModel.getAnchor();
            if (anchor3 != null) {
                anchor3.setType(anchorTransData.getBusinessType());
            }
            Anchor anchor4 = commerceModel.getAnchor();
            if (anchor4 != null) {
                anchor4.setContent(anchorTransData.getAnchorContent());
            }
            Anchor anchor5 = commerceModel.getAnchor();
            if (anchor5 != null) {
                anchor5.setTitle(anchorTransData.getTitle());
            }
            Anchor anchor6 = commerceModel.getAnchor();
            if (anchor6 != null) {
                anchor6.setTag(anchorTransData.getAnchorTag());
            }
            Anchor anchor7 = commerceModel.getAnchor();
            if (anchor7 != null) {
                anchor7.setId(anchorTransData.getId());
            }
            Anchor anchor8 = commerceModel.getAnchor();
            if (anchor8 != null) {
                anchor8.setIcon(anchorTransData.getAnchorIcon());
            }
            Anchor anchor9 = commerceModel.getAnchor();
            if (anchor9 != null) {
                Integer source = anchorTransData.getSource();
                if (source != null) {
                    iIntValue = source.intValue();
                }
                anchor9.setSource(iIntValue);
            }
            Anchor anchor10 = commerceModel.getAnchor();
            if (anchor10 != null) {
                anchor10.setSilentAdd(anchorTransData.isSilentAdd());
            }
            Anchor anchor11 = commerceModel.getAnchor();
            if (anchor11 != null) {
                anchor11.setFrom(anchorTransData.getFrom());
            }
        } else {
            Anchor anchor12 = commerceModel.getAnchor();
            if (anchor12 == null) {
                anchor12 = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            }
            commerceModel.setAnchor(anchor12);
            Anchor anchor13 = commerceModel.getAnchor();
            if (anchor13 != null) {
                anchor13.setType(AnchorBusinessType.NO_TYPE.getTYPE());
            }
            Anchor anchor14 = commerceModel.getAnchor();
            if (anchor14 != null) {
                anchor14.setId("");
            }
            Anchor anchor15 = commerceModel.getAnchor();
            if (anchor15 != null) {
                anchor15.setIcon(null);
            }
            Anchor anchor16 = commerceModel.getAnchor();
            if (anchor16 != null) {
                anchor16.setContent("");
            }
            Anchor anchor17 = commerceModel.getAnchor();
            if (anchor17 != null) {
                anchor17.setSource(0);
            }
            Anchor anchor18 = commerceModel.getAnchor();
            if (anchor18 != null) {
                anchor18.setTitle("");
            }
            Anchor anchor19 = commerceModel.getAnchor();
            if (anchor19 != null) {
                anchor19.setTag("");
            }
            Anchor anchor20 = commerceModel.getAnchor();
            if (anchor20 != null) {
                anchor20.setSilentAdd(null);
            }
            Anchor anchor21 = commerceModel.getAnchor();
            if (anchor21 != null) {
                anchor21.setFrom(null);
            }
            commerceModel.setSeedId("");
            commerceModel.setSeedName("");
        }
        if (PublishModifyAnchorSettings.INSTANCE.enable() && (anchor = commerceModel.getAnchor()) != null) {
            if (anchorTransData != null) {
                canModifyAnchor = anchorTransData.getCanModifyAnchor();
            } else {
                canModifyAnchor = null;
            }
            anchor.setCanModifyAnchor(canModifyAnchor);
        }
        this.e = commerceModel;
        C16YZ publishExtensionDataContainer2 = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer2 != null) {
            CommerceModel commerceModel3 = this.e;
            if (commerceModel3 != null) {
                commerceModel2 = commerceModel3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            publishExtensionDataContainer2.setCommerceModel(commerceModel2);
        }
    }

    public final void LIZIZ(int i, String str, boolean z) {
        if (z && i == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
            C16Z7 c16z7 = this.a;
            if (c16z7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z7 = null;
            }
            c16z7.LIZ(false);
            AnchorDotAck.LIZ(i, str);
        }
    }

    public final boolean LIZ(int i, boolean z, Integer num) {
        InterfaceC20837316Zc interfaceC20837316Zc;
        if (!shouldShowAnchorExtension()) {
            return false;
        }
        if ((num != null && num.intValue() == 6) || !ArraysKt___ArraysKt.contains(this.f9128m, Integer.valueOf(i)) || (interfaceC20837316Zc = (InterfaceC20837316Zc) this.i.getValue()) == null) {
            return false;
        }
        AnchorPublishScene anchorPublishScene = AnchorPublishScene.GeneralAnchor;
        boolean zLIZIZ = interfaceC20837316Zc.LIZIZ(anchorPublishScene);
        if (!zLIZIZ && z) {
            interfaceC20837316Zc.LIZJ(anchorPublishScene);
        }
        return zLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        String strOptString;
        String strOptString2;
        boolean z;
        AVPublishExtensionComponent aVPublishExtensionComponent;
        String strLIZLLL;
        String str;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreate(component, uiContainer, bundle, contentType, publishOutput, extensionMisc, callback);
        this.b = component;
        setExtensionMisc(extensionMisc);
        this.j = contentType;
        this.g = contentType;
        AnchorPublishStruct anchorPublishStructLIZJ = LIZJ();
        this.c = anchorPublishStructLIZJ;
        if (!this.k) {
            this.k = true;
            if (anchorPublishStructLIZJ != null && anchorPublishStructLIZJ.getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
                if (this.g == AVPublishContentType.EditAweme) {
                    str = "video_edit_page";
                } else {
                    str = "video_post_page";
                }
                C207688168t c207688168t = new C207688168t("should_show_label_entrance");
                c207688168t.LJFF(C1499200p0V.LIZ(anchorPublishStructLIZJ, str));
                c207688168t.LIZJ();
            }
        }
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        C16Z7 c16z7 = new C16Z7(extensionWidgetContainer.getContext());
        extensionWidgetContainer.addView(c16z7, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        c16z7.setGravity(16);
        c16z7.setOrientation(0);
        c16z7.setVisibility(8);
        c16z7.LJII(this.c);
        this.a = c16z7;
        String activityExtraJson = extensionMisc.getActivityExtraJson();
        AhaUtil.Companion.getClass();
        Json json = Json.INSTANCE;
        JSONObject jSONObjectString2JSONObject = json.string2JSONObject(activityExtraJson);
        if (jSONObjectString2JSONObject != null) {
            strOptString = jSONObjectString2JSONObject.optString("shoot_way");
        } else {
            strOptString = null;
        }
        JSONObject jSONObjectString2JSONObject2 = json.string2JSONObject(activityExtraJson);
        if (jSONObjectString2JSONObject2 != null) {
            strOptString2 = jSONObjectString2JSONObject2.optString("task_id");
        } else {
            strOptString2 = null;
        }
        if (TextUtils.equals(strOptString, "life_service_recruitment_task") && !TextUtils.isEmpty(strOptString2)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        refreshAnchorShow();
        AnchorPublishStruct anchorPublishStruct = this.c;
        if (anchorPublishStruct != null && anchorPublishStruct.getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
            AnchorPublishStruct anchorPublishStruct2 = this.c;
            if (anchorPublishStruct2 != null) {
                strLIZLLL = anchorPublishStruct2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            this.d = strLIZLLL;
        }
        AnchorPublishStruct anchorPublishStruct3 = this.c;
        if (anchorPublishStruct3 != null && anchorPublishStruct3.getType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
            C16Z1.LIZ.LJII(extensionMisc, contentType, this.c, "unique");
            C16Z1.LJIIIIZZ(extensionMisc, contentType, "unique");
        }
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().LIZ(component, new AObjectS93S0200000_42(this, extensionMisc, 6));
        extensionMisc.getExtensionDataRepo().getAnchorState().observe(component, new AObjectS179S0100000_42(this, 75));
        AnchorPublishStruct anchorPublishStruct4 = this.c;
        if (anchorPublishStruct4 != null) {
            C16Z7 c16z72 = this.a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z72 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16z72, new ACListenerS54S0200000_42(anchorPublishStruct4, this, 29));
        }
        InterfaceC20837316Zc interfaceC20837316Zc = (InterfaceC20837316Zc) this.i.getValue();
        if (interfaceC20837316Zc != null) {
            C16Z7 c16z73 = this.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            Context context = c16z73.getContext();
            if (((Boolean) ToolGeneralAnchorSingleCreation.LIZ.getValue()).booleanValue()) {
                aVPublishExtensionComponent = component;
            } else {
                aVPublishExtensionComponent = null;
            }
            interfaceC20837316Zc.LIZ(context, aVPublishExtensionComponent, null, extensionMisc.getContentType());
        }
        extensionMisc.getExtensionDataRepo().getAnchorListChange().observe(component, new AObserverS271S0100000_42(this, 44));
    }
}
