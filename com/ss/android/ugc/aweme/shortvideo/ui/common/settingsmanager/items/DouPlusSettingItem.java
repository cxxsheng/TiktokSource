package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0TA2;
import X.C0TA9;
import X.C0TB8;
import X.C0TDI;
import X.C0TEY;
import X.C0TEZ;
import X.C2268221DjV;
import X.C426320Ggt;
import X.C746990TBu;
import X.C747000TBv;
import X.C747570TEa;
import X.C747600TEd;
import X.InterfaceC746880TBj;
import Y.AObjectS156S0100000_18;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishConflictAnchorSetting;
import com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishUrlConfig;
import com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishUrlConfigSetting;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftService;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.ugc.aweme.commerce.Anchor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DouPlusSettingItem extends BasePublishButtonSettingItem<Object> implements C0TA2 {
    public final C0TA9 LJIILJJIL;
    public final DouPlusSettingItem LJIILL;
    public DuxImageView LJIILLIIL;
    public String LJIIZILJ;
    public final DouPlusSettingItem$subscriber$1 LJIJ;
    public final C747600TEd LJIJI;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIJI;
    }

    public final String LJJIJIIJI() {
        if (!TextUtils.isEmpty(this.LJIIZILJ)) {
            return this.LJIIZILJ;
        }
        return this.LIZ.getCommerceModel().getDouplusDraftId();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final C0TEY LJJIIJZLJL() {
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a40);
        C0TEZ c0tez = null;
        C0TEZ c0tez2 = new C0TEZ(new C747570TEa(R.string.__res_0x7f1125a9), null, 6);
        if (LJJIJIIJIL()) {
            c0tez = new C0TEZ(new C747570TEa(R.string.__res_0x7f110f97), null, 6);
        }
        return new C0TEY(c746990TBu, c0tez2, c0tez, new C747570TEa(R.string.__res_0x7f1125ab), !LJJIJIIJIL());
    }

    public final boolean LJJIJIIJIL() {
        Anchor anchor = this.LIZ.getCommerceModel().getAnchor();
        if (anchor != null) {
            int type = anchor.getType();
            String strLJJIJIIJI = LJJIJIIJI();
            if ((strLJJIJIIJI == null || strLJJIJIIJI.length() == 0) && ArraysKt___ArraysKt.contains((int[]) DouPlusPublishConflictAnchorSetting.LIZIZ.getValue(), type)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final void LJJIIZ(DisplayPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.DouPlusSettingItem$subscriber$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0TEd] */
    public DouPlusSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIILJJIL = new C0TA9(PublishSettingName.DOU_PlUS, new C0TB8() { // from class: X.0TBU
            {
                SettingGroup settingGroup = SettingGroup.AREA_1;
            }
        });
        this.LJIILL = this;
        this.LJIIZILJ = "";
        this.LJIJ = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.DouPlusSettingItem$subscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XReadableMap params2;
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (TextUtils.equals("douplus_draft_order_event", jsEvent.getEventName()) && (params2 = jsEvent.getParams()) != null && params2.hasKey("douplus_draft_id")) {
                    DouPlusSettingItem douPlusSettingItem = this.a;
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 == null || (string = params3.getString("douplus_draft_id")) == null) {
                        string = "";
                    }
                    douPlusSettingItem.LJIIZILJ = string;
                    this.a.LIZ.getCommerceModel().setDouplusDraftId(this.a.LJIIZILJ);
                    if (this.a.LIZ.getFromData().isFromDraft() && (this.a.LIZ instanceof CreationDataPublishData)) {
                        InfiniDraftService infiniDraftServiceLJIJI = C2268221DjV.LIZ().LJIJI();
                        DraftSaveFrom draftSaveFrom = DraftSaveFrom.PUBLISH;
                        PublishData publishData = this.a.LIZ;
                        Intrinsics.checkNotNull(publishData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData");
                        infiniDraftServiceLJIJI.LIZ(null, new C426320Ggt<>(draftSaveFrom, null, ((CreationDataPublishData) publishData).getCreationData(), DraftVisibility.VISIBLE), true, null, AFLambdaS365S0000000_12.get$arr$(707), AFLambdaS425S0000000_12.get$arr$(27));
                    }
                }
            }
        };
        this.LJIJI = new SettingUseDataMonitor() { // from class: X.0TEd
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                this.LIZLLL.getClass();
                return !ComplianceServiceProvider.teenModeService().isTeenModeON();
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                this.LIZLLL.getClass();
                return TuplesKt.to(Boolean.valueOf(!ComplianceServiceProvider.teenModeService().isTeenModeON()), this.LIZLLL.LJJIJIIJI());
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        ?? next;
        InterfaceC746880TBj interfaceC746880TBj;
        C0TA2 c0ta2;
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        C747000TBv c747000TBv = this.LIZJ;
        synchronized (c747000TBv) {
            InterfaceC746880TBj interfaceC746880TBj2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj3 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746880TBj) {
                        interfaceC746880TBj2 = next;
                    }
                    interfaceC746880TBj = interfaceC746880TBj2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                    if (interfaceC746880TBj != null) {
                    }
                } else {
                    interfaceC746880TBj = interfaceC746880TBj3;
                }
                AnchorUpdater anchorUpdaterLJFF = interfaceC746880TBj.LJFF();
                if (anchorUpdaterLJFF != null) {
                    anchorUpdaterLJFF.LIZ(pageLifecycleOwner, new AObjectS156S0100000_18(this, 3));
                }
            }
        }
        pageLifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0TEe
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                EventCenter.unregisterJsEventSubscriber("douplus_draft_order_event", this.a.LJIJ);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final void LJJIIZI(DisplayPosition position, int i) {
        String url;
        String str;
        String str2;
        String str3;
        String key;
        Intrinsics.checkNotNullParameter(position, "position");
        FragmentActivity activity = this.LIZIZ.getActivity();
        DouPlusPublishUrlConfig douPlusPublishUrlConfig = DouPlusPublishUrlConfigSetting.LIZ;
        Uri.Builder builderBuildUpon = Uri.parse("aweme://webview_popup/").buildUpon();
        Lazy lazy = DouPlusPublishUrlConfigSetting.LIZIZ;
        DouPlusPublishUrlConfig douPlusPublishUrlConfig2 = (DouPlusPublishUrlConfig) lazy.getValue();
        if (douPlusPublishUrlConfig2 == null || (url = douPlusPublishUrlConfig2.getUrl()) == null) {
            url = "https://douplus-fe.amemv.com/falcon/douyin_falcon/dou_plus/camera_create";
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("url", url);
        JsonObject schema_query_params = ((DouPlusPublishUrlConfig) lazy.getValue()).getSchema_query_params();
        if (schema_query_params != null) {
            for (Map.Entry<String, JsonElement> entry : schema_query_params.entrySet()) {
                JsonElement value = null;
                if (entry != null) {
                    key = entry.getKey();
                    value = entry.getValue();
                } else {
                    key = null;
                }
                builderAppendQueryParameter.appendQueryParameter(key, String.valueOf(value));
            }
        }
        Uri uriBuild = builderAppendQueryParameter.build();
        Intrinsics.checkNotNull(uriBuild);
        Uri.Builder builderBuildUpon2 = uriBuild.buildUpon();
        Uri.Builder builderAppendQueryParameter2 = builderBuildUpon2.appendQueryParameter("dou_plus_source", "douyin").appendQueryParameter("dou_plus_sub_source", "origin_entrance");
        DisplayPosition displayPosition = DisplayPosition.PUBLISH_EXTEND_AREA;
        if (position == displayPosition) {
            str = "camera_post";
        } else {
            str = "camera_post_settings";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("dou_plus_medium", str);
        if (position == displayPosition) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("dou_plus_entrance_type", str2);
        if (position == displayPosition) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "2";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("dou_plus_entrance_level", str3).appendQueryParameter("dou_plus_entrance_seq", String.valueOf(i)).appendQueryParameter("dou_plus_referer", "camera_publish").appendQueryParameter("target_step", ProfileManager.VERSION).appendQueryParameter("click_icon_time", String.valueOf(System.currentTimeMillis())).appendQueryParameter("sec_uid", AccountProxyService.userService().getCurUser().getSecUid());
        String strLJJIJIIJI = LJJIJIIJI();
        if (strLJJIJIIJI != null) {
            builderAppendQueryParameter5.appendQueryParameter("douplus_draft_id", strLJJIJIIJI);
        }
        builderAppendQueryParameter5.build();
        String string = builderBuildUpon2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SmartRouter.buildRoute(activity, string).open();
        CreativeMonitorExperiment.LJII("click_dou_plus", new ALambdaS122S0101000_18(position, i, 5));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem, com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) throws Throwable {
        DuxImageView duxImageView;
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        CreativeMonitorExperiment.LJII("show_dou_plus", new ALambdaS122S0101000_18(position, i, 5));
        EventCenter.registerJsEventSubscriber("douplus_draft_order_event", this.LJIJ);
        View viewLJJI = super.LJJI(containerLifecycleOwner, position, i);
        this.LJIILLIIL = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJI, R.id.ljp);
        if (LJJIJIIJIL() && (duxImageView = this.LJIILLIIL) != null) {
            duxImageView.setVisibility(8);
        }
        return viewLJJI;
    }
}
