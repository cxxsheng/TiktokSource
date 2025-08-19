package com.ss.android.ugc.aweme.enterprise.marketingtools.publish;

import X.AnonymousClass1153;
import X.C01Z8;
import X.C0AXQ;
import X.C16YZ;
import X.C16ZB;
import X.C16ZC;
import X.C16ZD;
import X.C16ZF;
import X.C16ZP;
import X.C16ZW;
import X.C20232513zM;
import X.C20836616Yv;
import X.C895903Vi;
import X.C931360aEd;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS318S0200000_38;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter;
import com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolsApi;
import com.ss.android.ugc.aweme.enterprise.store.Scene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.EnterpriseMarketingToolPublishModel;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IAnchorExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class EnterpriseMarketingToolPublishExtension implements IAVPublishExtension<EnterpriseMarketingToolPublishModel>, IAnchorExtension {
    public final C16ZW a;
    public LinearLayout b;
    public C20836616Yv c;
    public C16ZD d;
    public ExtensionMisc e;
    public AVPublishExtensionComponent f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "EnterpriseMarketingToolPublishExtension";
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
    public final void hide() {
        IAVPublishExtension.DefaultImpls.hide(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreateFinish() {
        IAVPublishExtension.DefaultImpls.onCreateFinish(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        IAVPublishExtension.DefaultImpls.onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void show() {
        IAVPublishExtension.DefaultImpls.show(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final EnterpriseMarketingToolPublishModel provideExtensionData() {
        return new EnterpriseMarketingToolPublishModel();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        LinearLayout linearLayout = this.b;
        C16ZD c16zd = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterpriseMarketingToolContainer");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        if (!shouldShowAnchorExtension()) {
            return;
        }
        ExtensionMisc extensionMisc = this.e;
        if (extensionMisc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc = null;
        }
        MutableLiveData<Boolean> starAtlasExtension = extensionMisc.getExtensionDataRepo().getStarAtlasExtension();
        AVPublishExtensionComponent aVPublishExtensionComponent = this.f;
        if (aVPublishExtensionComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("component");
            aVPublishExtensionComponent = null;
        }
        starAtlasExtension.observe(aVPublishExtensionComponent, new AObjectS179S0100000_42(this, 85));
        C16ZD c16zd2 = this.d;
        if (c16zd2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardView");
        } else {
            c16zd = c16zd2;
        }
        Function5<Boolean, String, Integer, String, HashMap<String, C0AXQ>, Unit> function5 = new Function5<Boolean, String, Integer, String, HashMap<String, C0AXQ>, Unit>() { // from class: com.ss.android.ugc.aweme.enterprise.marketingtools.publish.EnterpriseMarketingToolPublishExtension.refreshAnchorShow.2
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Integer num, String str2, HashMap<String, C0AXQ> map) {
                String eRoleKey;
                EnterpriseUserInfo enterpriseUserInfo;
                boolean zBooleanValue = bool.booleanValue();
                String description = str;
                Integer num2 = num;
                HashMap<String, C0AXQ> map2 = map;
                Intrinsics.checkNotNullParameter(description, "description");
                EnterpriseMarketingToolPublishExtension enterpriseMarketingToolPublishExtension = EnterpriseMarketingToolPublishExtension.this;
                enterpriseMarketingToolPublishExtension.h = zBooleanValue;
                C20836616Yv c20836616Yv = enterpriseMarketingToolPublishExtension.c;
                ExtensionMisc extensionMisc2 = null;
                if (c20836616Yv == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                    c20836616Yv = null;
                }
                c20836616Yv.setDefaultDescription(description);
                C20232513zM.LIZIZ(Scene.MARKETING_TOOLS_TOAST_ALL, map2);
                C20836616Yv c20836616Yv2 = EnterpriseMarketingToolPublishExtension.this.c;
                if (c20836616Yv2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                    c20836616Yv2 = null;
                }
                if (c20836616Yv2.s) {
                    C20836616Yv c20836616Yv3 = EnterpriseMarketingToolPublishExtension.this.c;
                    if (c20836616Yv3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                        c20836616Yv3 = null;
                    }
                    c20836616Yv3.LJI();
                }
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null && (enterpriseUserInfo = curUser.getEnterpriseUserInfo()) != null) {
                    eRoleKey = enterpriseUserInfo.getERoleKey();
                } else {
                    eRoleKey = null;
                }
                Integer numLJFF = C931360aEd.LJFF(Boolean.valueOf(zBooleanValue));
                ExtensionMisc extensionMisc3 = EnterpriseMarketingToolPublishExtension.this.e;
                if (extensionMisc3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                } else {
                    extensionMisc2 = extensionMisc3;
                }
                AnonymousClass1153.LIZLLL(1, numLJFF, num2, C931360aEd.LJFF(extensionMisc2.getExtensionDataRepo().getStarAtlasExtension().getValue()), eRoleKey);
                EnterpriseMarketingToolPublishExtension.this.LIZ("marketing_tools_data_load");
                return Unit.INSTANCE;
            }
        };
        c16zd.getClass();
        EnterpriseMarketingToolsApi.LIZ().continueWith(new AContinuationS318S0200000_38(c16zd, function5, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() throws JSONException {
        EnterpriseUserInfo enterpriseUserInfo;
        EventBusWrapper.unregister(this);
        C16ZD c16zd = this.d;
        String eRoleKey = null;
        if (c16zd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardView");
            c16zd = null;
        }
        EnterpriseMarketingToolPublishCardViewAdapter enterpriseMarketingToolPublishCardViewAdapter = c16zd.LIZJ;
        JSONObject jSONObject = new JSONObject(enterpriseMarketingToolPublishCardViewAdapter.a.LJI());
        Iterator it = ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.k).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (jSONObject.optBoolean(str, true)) {
                jSONObject.put(str, false);
            }
        }
        enterpriseMarketingToolPublishCardViewAdapter.a.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (enterpriseUserInfo = curUser.getEnterpriseUserInfo()) != null) {
            eRoleKey = enterpriseUserInfo.getERoleKey();
        }
        eventMapBuilder.appendParam("identity", eRoleKey);
        eventMapBuilder.appendParam("enter_from", "publish_video");
        eventMapBuilder.appendParam("is_star", !enterpriseMarketingToolPublishCardViewAdapter.c.invoke().booleanValue() ? 1 : 0);
        eventMapBuilder.appendParam("times", enterpriseMarketingToolPublishCardViewAdapter.i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_marketing_tools_switch_bubble_times", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter", "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter", "onExitPublishPage", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        CommerceModel commerceModel;
        if (this.a.isChildrenMode()) {
            return false;
        }
        C16ZW c16zw = this.a;
        ExtensionMisc extensionMisc = this.e;
        if (extensionMisc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc = null;
        }
        if (c16zw.LIZLLL(extensionMisc)) {
            return false;
        }
        C16ZW c16zw2 = this.a;
        ExtensionMisc extensionMisc2 = this.e;
        if (extensionMisc2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc2 = null;
        }
        if (c16zw2.LJ(extensionMisc2) || this.k) {
            return false;
        }
        ExtensionMisc extensionMisc3 = this.e;
        if (extensionMisc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc3 = null;
        }
        C16YZ publishExtensionDataContainer = extensionMisc3.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null || commerceModel.getMission() == null) {
            return false;
        }
        Mission mission = commerceModel.getMission();
        Intrinsics.checkNotNull(mission);
        String id = mission.getId();
        if (id != null && id.length() != 0) {
            return false;
        }
        Mission mission2 = commerceModel.getMission();
        Intrinsics.checkNotNull(mission2);
        String type = mission2.getType();
        if (type != null && type.length() != 0) {
            return false;
        }
        String taskId = commerceModel.getTaskId();
        if (taskId != null && taskId.length() != 0) {
            return false;
        }
        String outerStarAtlas = commerceModel.getOuterStarAtlas();
        if (outerStarAtlas != null && outerStarAtlas.length() != 0) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ() {
        boolean z;
        ExtensionMisc extensionMisc = this.e;
        C20836616Yv c20836616Yv = null;
        if (extensionMisc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc = null;
        }
        AnchorChecker anchorChecker = extensionMisc.getExtensionDataRepo().getUpdateAnchor().getAnchorChecker();
        if (anchorChecker != null && anchorChecker.isChecking()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C20836616Yv c20836616Yv2 = this.c;
            if (c20836616Yv2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                c20836616Yv2 = null;
            }
            Context context = c20836616Yv2.getContext();
            C20836616Yv c20836616Yv3 = this.c;
            if (c20836616Yv3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                c20836616Yv3 = null;
            }
            Context context2 = c20836616Yv3.getContext();
            Object[] objArr = new Object[1];
            C20836616Yv c20836616Yv4 = this.c;
            if (c20836616Yv4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            } else {
                c20836616Yv = c20836616Yv4;
            }
            objArr[0] = c20836616Yv.getContext().getString(R.string.__res_0x7f112164);
            DmtToast.makeNegativeToast(context, context2.getString(R.string.__res_0x7f110fbb, objArr)).show();
            return true;
        }
        C20836616Yv c20836616Yv5 = this.c;
        if (c20836616Yv5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20836616Yv5 = null;
        }
        if (c20836616Yv5.q) {
            ExtensionMisc extensionMisc2 = this.e;
            if (extensionMisc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                extensionMisc2 = null;
            }
            AnchorTransData value = extensionMisc2.getExtensionDataRepo().getUpdateAnchor().getValue();
            if (value != null) {
                Integer source = value.getSource();
                if (source != null && source.intValue() == 999) {
                    C20836616Yv c20836616Yv6 = this.c;
                    if (c20836616Yv6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                        c20836616Yv6 = null;
                    }
                    Context context3 = c20836616Yv6.getContext();
                    C20836616Yv c20836616Yv7 = this.c;
                    if (c20836616Yv7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                    } else {
                        c20836616Yv = c20836616Yv7;
                    }
                    DmtToast.makeNegativeToast(context3, c20836616Yv.getContext().getString(R.string.__res_0x7f1185b0)).show();
                    return true;
                }
                if (!this.a.LIZJ(value.getSource())) {
                    return true;
                }
            }
            return false;
        }
        ExtensionMisc extensionMisc3 = this.e;
        if (extensionMisc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc3 = null;
        }
        Boolean value2 = extensionMisc3.getExtensionDataRepo().getWithStarAtlasAnchor().getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value2, bool)) {
            ExtensionMisc extensionMisc4 = this.e;
            if (extensionMisc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                extensionMisc4 = null;
            }
            if (!Intrinsics.areEqual(extensionMisc4.getExtensionDataRepo().getWithStarAtlasOrderGoods().getValue(), bool)) {
                ExtensionMisc extensionMisc5 = this.e;
                if (extensionMisc5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                    extensionMisc5 = null;
                }
                if (!Intrinsics.areEqual(extensionMisc5.getExtensionDataRepo().getWithStarAtlasOrderLink().getValue(), bool)) {
                    ExtensionMisc extensionMisc6 = this.e;
                    if (extensionMisc6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                        extensionMisc6 = null;
                    }
                    if (!Intrinsics.areEqual(extensionMisc6.getExtensionDataRepo().getWithStarAtlasOrderPoi().getValue(), bool)) {
                        ExtensionMisc extensionMisc7 = this.e;
                        if (extensionMisc7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                            extensionMisc7 = null;
                        }
                        if (extensionMisc7.getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                            C20836616Yv c20836616Yv8 = this.c;
                            if (c20836616Yv8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                                c20836616Yv8 = null;
                            }
                            Context context4 = c20836616Yv8.getContext();
                            C20836616Yv c20836616Yv9 = this.c;
                            if (c20836616Yv9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                                c20836616Yv9 = null;
                            }
                            Context context5 = c20836616Yv9.getContext();
                            Object[] objArr2 = new Object[1];
                            C20836616Yv c20836616Yv10 = this.c;
                            if (c20836616Yv10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                            } else {
                                c20836616Yv = c20836616Yv10;
                            }
                            objArr2[0] = c20836616Yv.getContext().getString(R.string.__res_0x7f112164);
                            DmtToast.makeNegativeToast(context4, context5.getString(R.string.__res_0x7f110fbb, objArr2)).show();
                        }
                        return true;
                    }
                }
            }
        }
        C20836616Yv c20836616Yv11 = this.c;
        if (c20836616Yv11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20836616Yv11 = null;
        }
        Context context6 = c20836616Yv11.getContext();
        C20836616Yv c20836616Yv12 = this.c;
        if (c20836616Yv12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        } else {
            c20836616Yv = c20836616Yv12;
        }
        DmtToast.makeNegativeToast(context6, c20836616Yv.getContext().getString(R.string.__res_0x7f1185b0)).show();
        return true;
    }

    public EnterpriseMarketingToolPublishExtension(C16ZP marketingToolsInjection) {
        Intrinsics.checkNotNullParameter(marketingToolsInjection, "marketingToolsInjection");
        this.a = marketingToolsInjection;
    }

    public final void LIZLLL(String str) {
        boolean z;
        ExtensionMisc extensionMisc = this.e;
        ExtensionMisc extensionMisc2 = null;
        if (extensionMisc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc = null;
        }
        C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null) {
            CommerceModel commerceModel = publishExtensionDataContainer.getCommerceModel();
            if (commerceModel == null) {
                commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            }
            commerceModel.setEnterpriseMarketingToolsData(str);
            publishExtensionDataContainer.setCommerceModel(commerceModel);
            ExtensionMisc extensionMisc3 = this.e;
            if (extensionMisc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            } else {
                extensionMisc2 = extensionMisc3;
            }
            MutableLiveData<Boolean> enterpriseMarketingToolSelected = extensionMisc2.getExtensionDataRepo().getEnterpriseMarketingToolSelected();
            if (str != null) {
                z = true;
            } else {
                z = false;
            }
            enterpriseMarketingToolSelected.setValue(Boolean.valueOf(z));
        }
    }

    public final void LIZJ(String clickFrom) {
        String url;
        String str;
        String str2;
        C20836616Yv c20836616Yv = null;
        try {
            url = C01Z8.LIZIZ.LIZ.getAwemeFeElite().getRnInAppPublishAddComponent();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mar9.pu.ent25", "jutselent5mar1too", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            url = null;
        }
        if (url != null && url.length() != 0) {
            str = "settings";
        } else {
            url = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Finsights%2Frn%2Fpublish_add_component%3Fhide_nav_bar%3D1%26status_font_dark%3D0%26status_bar_color%3D161823%26loading_bgcolor%3D161823&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fmodule_name%3Dpage_publish_add_component%26channel%3Dmp_lynx_publish_add_componente%26bundle%3Dindex.js%26hide_nav_bar%3D1%26status_font_dark%3D0%26status_bar_color%3D161823%26loading_bgcolor%3D161823";
            str = "default";
        }
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(url, "url");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("click_from", clickFrom);
        eventMapBuilder.appendParam("schema", url);
        eventMapBuilder.appendParam("schema_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_marketing_tools_view_more_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "sendMarketingToolsViewMoreClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        C16ZC c16zc = new C16ZC(C16ZB.LIZ(url, new ALambdaS873S0100000_42(this, 158)));
        C20836616Yv c20836616Yv2 = this.c;
        if (c20836616Yv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        } else {
            c20836616Yv = c20836616Yv2;
        }
        Context context = c20836616Yv.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c16zc.LIZ = context;
        this.a.LJFF();
        c16zc.LJFF.putBoolean("need_bottom_out", true);
        String str3 = "161823";
        c16zc.LJFF.putString("container_bgcolor", "161823");
        c16zc.LJFF.putInt("status_font_dark", !zIsNightMode ? 1 : 0);
        if (zIsNightMode) {
            str2 = "161823";
        } else {
            str2 = "ffffff";
        }
        c16zc.LJFF.putString("status_bar_color", str2);
        if (!zIsNightMode) {
            str3 = "ffffff";
        }
        c16zc.LJFF.putString("loading_bgcolor", str3);
        c16zc.LIZLLL = true;
        c16zc.LIZJ = "publish";
        c16zc.LJI = Integer.valueOf(R.anim.bottom_in);
        c16zc.LJII = 0;
        c16zc.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.enterprise.marketingtools.publish.EnterpriseMarketingToolPublishExtension.LIZ(java.lang.String):void");
    }

    public final void LJ(List<C16ZF> list) {
        String strLJI;
        boolean z;
        C16ZF c16zf;
        ExtensionMisc extensionMisc = null;
        if (list != null && (c16zf = (C16ZF) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            strLJI = c16zf.LJI();
        } else {
            strLJI = null;
        }
        if (strLJI != null && strLJI.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C20836616Yv c20836616Yv = this.c;
            if (c20836616Yv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                c20836616Yv = null;
            }
            c20836616Yv.LJI();
            LIZLLL(null);
            if (this.l) {
                ExtensionMisc extensionMisc2 = this.e;
                if (extensionMisc2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                    extensionMisc2 = null;
                }
                MutableLiveData<Boolean> locationState = extensionMisc2.getExtensionDataRepo().getLocationState();
                Boolean bool = Boolean.TRUE;
                locationState.setValue(bool);
                ExtensionMisc extensionMisc3 = this.e;
                if (extensionMisc3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                    extensionMisc3 = null;
                }
                extensionMisc3.getExtensionDataRepo().getAnchorState().setValue(bool);
                ExtensionMisc extensionMisc4 = this.e;
                if (extensionMisc4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                } else {
                    extensionMisc = extensionMisc4;
                }
                extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject(strLJI);
        String strOptString = jSONObject.optString("menu_name");
        String strOptString2 = jSONObject.optString(MiPushMessage.KEY_TITLE);
        C20836616Yv c20836616Yv2 = this.c;
        if (c20836616Yv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20836616Yv2 = null;
        }
        StringBuilder sb = new StringBuilder(c20836616Yv2.getContext().getString(R.string.__res_0x7f1102b4));
        sb.append("：");
        if (C931360aEd.LIZLLL(strOptString)) {
            sb.append(strOptString);
        }
        if (C931360aEd.LIZLLL(strOptString2)) {
            if (C931360aEd.LIZLLL(strOptString)) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            sb.append(strOptString2);
        }
        C20836616Yv c20836616Yv3 = this.c;
        if (c20836616Yv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20836616Yv3 = null;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 159);
        c20836616Yv3.getClass();
        c20836616Yv3.s = false;
        c20836616Yv3.setTitle(string);
        c20836616Yv3.setSubtitle("");
        c20836616Yv3.setDrawableRight(R.drawable.__res_0x7f083244);
        c20836616Yv3.setRightIconListener(new ACListenerS17S0200000_3(c20836616Yv3, aLambdaS873S0100000_42, 69));
        LIZLLL(GsonUtil.toJson(list));
        this.l = true;
        ExtensionMisc extensionMisc5 = this.e;
        if (extensionMisc5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc5 = null;
        }
        extensionMisc5.getExtensionDataRepo().getResetPoiAction().invoke();
        ExtensionMisc extensionMisc6 = this.e;
        if (extensionMisc6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc6 = null;
        }
        MutableLiveData<Boolean> locationState2 = extensionMisc6.getExtensionDataRepo().getLocationState();
        Boolean bool2 = Boolean.FALSE;
        locationState2.setValue(bool2);
        ExtensionMisc extensionMisc7 = this.e;
        if (extensionMisc7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc7 = null;
        }
        extensionMisc7.getExtensionDataRepo().getAnchorState().setValue(bool2);
        ExtensionMisc extensionMisc8 = this.e;
        if (extensionMisc8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc8 = null;
        }
        extensionMisc8.getExtensionDataRepo().getLinkState().setValue(bool2);
        ExtensionMisc extensionMisc9 = this.e;
        if (extensionMisc9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
            extensionMisc9 = null;
        }
        extensionMisc9.getExtensionDataRepo().getUpdateAnchor().setValue(null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAsyncEnterpriseMarketingToolEvent(C895903Vi broadCastEvent) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String string;
        C16ZF c16zf;
        String strLJI;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        JSONObject jSONObject = broadCastEvent.LIZIZ;
        if (jSONObject != null && TextUtils.equals(jSONObject.optString("eventName"), "pick_enterprise_marketing_tool") && jSONObject.has("data")) {
            C16ZD c16zd = null;
            if (1 == 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
                return;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("link_type");
            try {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("selectedItems");
                if (jSONArrayOptJSONArray != null) {
                    string = jSONArrayOptJSONArray.toString();
                } else {
                    string = null;
                }
                List<C16ZF> list = GsonUtil.toList(string, C16ZF[].class);
                if (list != null) {
                    jSONObjectOptJSONObject.remove("selectedItems");
                    for (C16ZF c16zf2 : list) {
                        if (c16zf2.LJ() == null) {
                            c16zf2.LJIJ = Integer.valueOf(iOptInt);
                        }
                        if (c16zf2.LJI() == null) {
                            c16zf2.LJIIJJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                        } else {
                            String strLJI2 = c16zf2.LJI();
                            if (strLJI2 != null) {
                                JSONObject jSONObject2 = new JSONObject(strLJI2);
                                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    next.toString();
                                    jSONObject2.put(next, JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, next));
                                }
                                c16zf2.LJIIJJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            } else {
                                return;
                            }
                        }
                    }
                    if (!list.isEmpty() && (c16zf = list.get(0)) != null && (strLJI = c16zf.LJI()) != null) {
                        JSONObject jSONObject3 = new JSONObject(strLJI);
                        if (Intrinsics.areEqual(jSONObject3.optString("need_toast"), ProfileManager.VERSION) && C931360aEd.LIZLLL(jSONObject3.optString("menu_name"))) {
                            C20836616Yv c20836616Yv = this.c;
                            if (c20836616Yv == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                                c20836616Yv = null;
                            }
                            Context context = c20836616Yv.getContext();
                            C20836616Yv c20836616Yv2 = this.c;
                            if (c20836616Yv2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                                c20836616Yv2 = null;
                            }
                            DmtToast.makeNegativeToast(context, c20836616Yv2.getContext().getString(R.string.__res_0x7f117a92, jSONObject3.optString("menu_name"))).show();
                        }
                    }
                    C16ZD c16zd2 = this.d;
                    if (c16zd2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cardView");
                    } else {
                        c16zd = c16zd2;
                    }
                    c16zd.LIZ(list);
                    LJ(list);
                    C931360aEd.LJI(list);
                    AnonymousClass1153.LIZ(1);
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mar9.pu.ent25", "oasent5mar1tooe", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                AnonymousClass1153.LIZ(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        String strOptString;
        String strOptString2;
        boolean z;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        if (extensionWidgetContainer == null) {
            return;
        }
        EventBusWrapper.register(this);
        this.f = component;
        this.e = extensionMisc;
        String activityExtraJson = extensionMisc.getActivityExtraJson();
        AhaUtil.Companion.getClass();
        Json json = Json.INSTANCE;
        JSONObject jSONObjectString2JSONObject = json.string2JSONObject(activityExtraJson);
        C20836616Yv c20836616Yv = null;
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
        this.k = z;
        Context context = extensionWidgetContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C20836616Yv c20836616Yv2 = new C20836616Yv(context);
        c20836616Yv2.setGravity(16);
        c20836616Yv2.setOrientation(0);
        this.c = c20836616Yv2;
        C16ZW c16zw = this.a;
        Context context2 = extensionWidgetContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.d = new C16ZD(c16zw, context2, new ALambdaS873S0100000_42(this, 157), new EnterpriseMarketingToolPublishExtension$createEnterpriseMarketingToolCardView$2(this), new EnterpriseMarketingToolPublishExtension$createEnterpriseMarketingToolCardView$3(this), new EnterpriseMarketingToolPublishExtension$createEnterpriseMarketingToolCardView$4(this));
        LinearLayout linearLayout = new LinearLayout(extensionWidgetContainer.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        C20836616Yv c20836616Yv3 = this.c;
        if (c20836616Yv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
            c20836616Yv3 = null;
        }
        linearLayout.addView(c20836616Yv3, new LinearLayout.LayoutParams(-1, (int) C931360aEd.LIZ(52.0f)));
        C16ZD c16zd = this.d;
        if (c16zd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardView");
            c16zd = null;
        }
        linearLayout.addView(c16zd.LIZ, new LinearLayout.LayoutParams(-1, -2));
        this.b = linearLayout;
        extensionWidgetContainer.addView(linearLayout);
        refreshAnchorShow();
        extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().observe(component, new AObjectS179S0100000_42(this, 83));
        extensionMisc.getExtensionDataRepo().getPoiExtension().observe(component, new AObjectS179S0100000_42(this, 84));
        C20836616Yv c20836616Yv4 = this.c;
        if (c20836616Yv4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        } else {
            c20836616Yv = c20836616Yv4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20836616Yv, new ACListenerS40S0100000_2(this, 1973));
    }
}
