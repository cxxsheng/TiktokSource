package com.ss.android.ugc.aweme.poi.anchor.task.publish;

import X.C028L;
import X.C0WDC;
import X.C1002310c54;
import X.C16XC;
import X.C16XD;
import X.C16YA;
import X.C16YB;
import X.C16YC;
import X.C16YH;
import X.C16YZ;
import Y.AObjectS136S0300000_42;
import Y.AObjectS179S0100000_42;
import Y.AObjectS93S0200000_42;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.AnchorPublishScene;
import com.ss.android.ugc.aweme.poi.anchor.ab.ToolPoiAnchorSingleCreation;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.PoiTaskPublishExtension;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PoiTaskPublishModel;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PublishExtensionController;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.poi.PoiTaskModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiTaskPublishExtension implements IAVPublishExtension<PoiTaskPublishModel>, IGroupPublishExtension.SubExtension, LifecycleOwner {
    public final C16YA a;
    public final C16XD b;
    public PublishExtensionController c;
    public AVPublishExtensionComponent d;
    public IAVPublishExtension.Callback e;
    public IGroupPublishExtension.SubExtensionCallback f;
    public String g;
    public String h;
    public boolean i;
    public final C16YC j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "poi_task_publish_extension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final int getType() {
        return 2;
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
    public final void onCreateFinish() {
        IAVPublishExtension.DefaultImpls.onCreateFinish(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        IAVPublishExtension.DefaultImpls.onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final PoiTaskPublishModel provideExtensionData() {
        return new PoiTaskPublishModel("");
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return (Lifecycle) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void hide() {
        IAVPublishExtension.DefaultImpls.hide(this);
        PublishExtensionController publishExtensionController = this.c;
        if (publishExtensionController != null) {
            publishExtensionController.LIZIZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void show() {
        IAVPublishExtension.DefaultImpls.show(this);
        this.a.dl1("life_task_binding_button_show");
        PublishExtensionController publishExtensionController = this.c;
        if (publishExtensionController != null) {
            publishExtensionController.LIZIZ(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void setCallback(IGroupPublishExtension.SubExtensionCallback subExtensionCallback) {
        this.f = subExtensionCallback;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void onClick(int i) {
        View view;
        PublishExtensionController publishExtensionController = this.c;
        if (publishExtensionController != null) {
            view = publishExtensionController.LIZ;
        } else {
            view = null;
        }
        LIZ(view);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void onShow(int i) {
        C16YA c16ya = this.a;
        c16ya.g = i;
        c16ya.dl1("life_task_binding_button_show");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void bindSubTitle(TextView view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        C16XC c16xc = this.a.b;
        if (c16xc != null && (str = c16xc.LIZLLL) != null) {
            view.setText(str);
        } else {
            view.setText(R.string.__res_0x7f1169b0);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void bindTitle(TextView view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        C16XC c16xc = this.a.b;
        if (c16xc != null && (str = c16xc.LIZJ) != null) {
            view.setText(str);
        } else {
            view.setText(R.string.__res_0x7f1169b1);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        PoiTaskModel poiTaskModel;
        Intrinsics.checkNotNullParameter(outState, "outState");
        C16YB value = this.a.d.getValue();
        if (value != null) {
            poiTaskModel = value.LIZ;
        } else {
            poiTaskModel = null;
        }
        outState.putParcelable("poi_task_extension", poiTaskModel);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void bindIcon(ImageView view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        C16XC c16xc = this.a.b;
        if (c16xc != null && (str = c16xc.LIZIZ) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.intoImageView(view);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        view.setImageResource(R.drawable.__res_0x7f084d71);
    }

    public final void LIZ(View view) {
        String strRelease;
        if (view == null) {
            return;
        }
        this.a.dl1("life_task_binding_button_click");
        if (this.b.LIZIZ(AnchorPublishScene.PoiTask)) {
            return;
        }
        C16YA c16ya = this.a;
        c16ya.getClass();
        try {
            Uri.Builder builderBuildUpon = Uri.parse("aweme://webview/").buildUpon();
            C16XC c16xc = c16ya.b;
            if (c16xc != null) {
                strRelease = c16xc.LJ;
            } else {
                strRelease = null;
            }
            if (strRelease != null) {
                if (!StringsKt__StringsJVMKt.startsWith$default(strRelease, "aweme://webview/", false, 2, null)) {
                    Uri uri = Uri.parse(strRelease);
                    if (uri.getQueryParameterNames().contains("hybrid_sdk_version")) {
                        String queryParameter = uri.getQueryParameter("hybrid_sdk_version");
                        if (queryParameter == null) {
                            queryParameter = "bullet";
                        }
                        builderBuildUpon.appendQueryParameter("hybrid_sdk_version", queryParameter);
                    }
                    if (uri.getQueryParameterNames().contains("use_bdx")) {
                        String queryParameter2 = uri.getQueryParameter("use_bdx");
                        if (queryParameter2 == null) {
                            queryParameter2 = ProfileManager.VERSION;
                        }
                        builderBuildUpon.appendQueryParameter("use_bdx", queryParameter2);
                    }
                    builderBuildUpon.appendQueryParameter("url", strRelease);
                    strRelease = builderBuildUpon.build().toString();
                }
            } else {
                builderBuildUpon.appendQueryParameter("url", "https://dypay.douyin.com/h5/alliance/bind-task/index");
                strRelease = builderBuildUpon.build().toString();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.poi15", "gtaentpag", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://webview/?url=");
            sb.append(Uri.encode("https://dypay.douyin.com/h5/alliance/bind-task/index"));
            strRelease = StringBuilderCache.release(sb);
        }
        Intrinsics.checkNotNull(strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("entrance_url:");
        sb2.append(strRelease);
        ALog.d("PoiTaskExtension", StringBuilderCache.release(sb2));
        if (this.i) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("task_id", this.h);
            strRelease = C028L.LIZ(strRelease, null, linkedHashMap, 10);
            if (strRelease == null) {
                strRelease = "";
            }
        }
        SmartRouter.buildRoute(view.getContext(), strRelease).open();
    }

    @Subscribe(priority = -100, threadMode = ThreadMode.MAIN)
    public final void onAnchorInfoSelected(C16YH c16yh) throws JSONException {
        AnchorTransData anchorTransData;
        boolean z;
        String taskId;
        Object objOpt;
        Integer taskType;
        IPoiService iPoiServiceLLJJJJLIIL;
        if (c16yh != null && (anchorTransData = c16yh.LIZ) != null) {
            int businessType = anchorTransData.getBusinessType();
            AnchorBusinessType anchorBusinessType = AnchorBusinessType.POI_TRADE_GOODS_ANCHOR;
            int iIntValue = 0;
            if (businessType != anchorBusinessType.getTYPE() && anchorTransData.getBusinessType() != AnchorBusinessType.POI_CITY.getTYPE()) {
                z = false;
            } else {
                z = true;
            }
            Integer source = anchorTransData.getSource();
            if (source != null && source.intValue() == 6 && (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) != null) {
                iPoiServiceLLJJJJLIIL.LJZL(anchorTransData.getAnchorContent());
            }
            Integer source2 = anchorTransData.getSource();
            if (source2 != null && source2.intValue() == 6 && z) {
                C16YA c16ya = this.a;
                c16ya.getClass();
                C16YB c16yb = new C16YB(anchorTransData);
                int businessType2 = anchorTransData.getBusinessType();
                if (businessType2 == AnchorBusinessType.POI_CITY.getTYPE()) {
                    c16ya.cl1(c16yb);
                } else if (businessType2 != anchorBusinessType.getTYPE()) {
                    return;
                } else {
                    c16ya.bl1(c16yb);
                }
                c16ya.d.postValue(c16yb);
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                PoiTaskModel poiTaskModel = c16yb.LIZ;
                if (poiTaskModel != null && (taskType = poiTaskModel.getTaskType()) != null) {
                    iIntValue = taskType.intValue();
                }
                eventMapBuilder.appendParam("life_task_type", String.valueOf(iIntValue));
                PoiTaskModel poiTaskModel2 = c16yb.LIZ;
                if (poiTaskModel2 == null || (taskId = poiTaskModel2.getTaskId()) == null) {
                    taskId = "";
                }
                eventMapBuilder.appendParam("life_task_id", taskId);
                JSONObject jSONObjectOptJSONObject = c16yb.LJIIIIZZ.optJSONObject("poi_info");
                if (jSONObjectOptJSONObject != null) {
                    eventMapBuilder.appendParam("poi_id", jSONObjectOptJSONObject.optString("poi_id"));
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("poi_backend_type");
                    if (jSONObjectOptJSONObject2 != null) {
                        objOpt = jSONObjectOptJSONObject2.opt("code");
                    } else {
                        objOpt = null;
                    }
                    eventMapBuilder.appendParam("poi_backend_type", objOpt);
                }
                if (c16yb.LIZ() != null) {
                    eventMapBuilder.appendParam("product_id", c16yb.LJI);
                }
                Intrinsics.checkNotNull(eventMapBuilder);
                C16YA.al1(eventMapBuilder, c16yb);
                Map<String, String> mapBuilder = eventMapBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("life_task_binding_finish", mapBuilder);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.16YC] */
    public PoiTaskPublishExtension(C16YA viewModel, C16XD notice) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(notice, "notice");
        this.a = viewModel;
        this.b = notice;
        this.j = new PublishExtensionController.ActionListener() { // from class: X.16YC
            @Override // com.ss.android.ugc.aweme.utils.PublishExtensionController.ActionListener
            public final void LIZ(View view, PublishExtensionController.ActionListener.ActionType action, boolean z) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(action, "action");
                if (!z) {
                    return;
                }
                if (C0WN2.LIZ[action.ordinal()] == 1) {
                    if (this.LIZ.a.d.getValue() != null) {
                        PoiTaskPublishExtension poiTaskPublishExtension = this.LIZ;
                        poiTaskPublishExtension.a.Yk1(poiTaskPublishExtension.d);
                        return;
                    }
                    return;
                }
                PoiTaskPublishExtension poiTaskPublishExtension2 = this.LIZ;
                IGroupPublishExtension.SubExtensionCallback subExtensionCallback = poiTaskPublishExtension2.f;
                if (subExtensionCallback != null) {
                    subExtensionCallback.onClick(poiTaskPublishExtension2);
                }
                this.LIZ.LIZ(view);
            }
        };
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 457));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension.SubExtension
    public final void updateViewState(ExtensionState state, boolean z) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (z) {
            this.a.g = 0;
        }
        if (state.isAvailable() && (state.isSelected() || z)) {
            show();
        } else {
            hide();
        }
        PublishExtensionController publishExtensionController = this.c;
        if (publishExtensionController != null) {
            boolean zIsEnable = state.isEnable();
            publishExtensionController.LJIIJ = zIsEnable;
            if (zIsEnable) {
                publishExtensionController.LIZ.setAlpha(1.0f);
            } else {
                publishExtensionController.LIZ.setAlpha(0.5f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent aVPublishExtensionComponent, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) throws JSONException {
        String strOptString;
        String strOptString2;
        boolean z;
        C16YZ publishExtensionDataContainer;
        PoiTaskModel poiPublishTask;
        CommerceModel commerceModel;
        AnchorChecker anchorChecker;
        AVPublishExtensionComponent component = aVPublishExtensionComponent;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        EventBusWrapper.register(this);
        this.e = callback;
        String activityExtraJson = extensionMisc.getActivityExtraJson();
        AhaUtil.Companion.getClass();
        Json json = Json.INSTANCE;
        JSONObject jSONObjectString2JSONObject = json.string2JSONObject(activityExtraJson);
        if (jSONObjectString2JSONObject != null) {
            strOptString = jSONObjectString2JSONObject.optString("shoot_way");
        } else {
            strOptString = null;
        }
        this.g = strOptString;
        JSONObject jSONObjectString2JSONObject2 = json.string2JSONObject(activityExtraJson);
        if (jSONObjectString2JSONObject2 != null) {
            strOptString2 = jSONObjectString2JSONObject2.optString("task_id");
        } else {
            strOptString2 = null;
        }
        this.h = strOptString2;
        if (TextUtils.equals(this.g, "life_service_recruitment_task") && !TextUtils.isEmpty(this.h)) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        if ((bundle == null || (poiPublishTask = (PoiTaskModel) bundle.getParcelable("poi_task_extension")) == null) && ((publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer()) == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null || (poiPublishTask = commerceModel.getPoiPublishTask()) == null)) {
            poiPublishTask = null;
        }
        C16YA c16ya = this.a;
        ExtensionDataRepo dateRepo = extensionMisc.getExtensionDataRepo();
        c16ya.getClass();
        Intrinsics.checkNotNullParameter(dateRepo, "dateRepo");
        c16ya.e = dateRepo;
        if (poiPublishTask != null) {
            C16YB c16yb = new C16YB(poiPublishTask);
            int i = c16yb.LJFF;
            if (i == AnchorBusinessType.POI_CITY.getTYPE()) {
                c16ya.cl1(c16yb);
            } else if (i == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
                c16ya.bl1(c16yb);
            }
            c16ya.d.postValue(c16yb);
            Boolean bool = Boolean.TRUE;
            C16YA.el1(c16ya, bool, bool, 1);
        }
        this.d = component;
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        if (extensionWidgetContainer == null) {
            return;
        }
        PublishExtensionController publishExtensionControllerLIZ = C0WDC.LIZ(extensionWidgetContainer);
        View view = publishExtensionControllerLIZ.LIZ;
        view.setId(R.id.t_p);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.poi.anchor.task.publish.PoiTaskPublishExtension.onCreate()");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        extensionWidgetContainer.addView(publishExtensionControllerLIZ.LIZ, layoutParams);
        this.c = publishExtensionControllerLIZ;
        publishExtensionControllerLIZ.LIZIZ(false);
        PublishExtensionController publishExtensionController = this.c;
        if (publishExtensionController != null) {
            C16YC listener = this.j;
            Intrinsics.checkNotNullParameter(listener, "listener");
            publishExtensionController.LJIIJJI = listener;
        }
        PublishExtensionController publishExtensionController2 = this.c;
        if (publishExtensionController2 != null) {
            publishExtensionController2.LIZ();
            publishExtensionController2.LIZJ.setText(R.string.__res_0x7f1169ae);
            publishExtensionController2.LIZJ.setVisibility(0);
            publishExtensionController2.LIZIZ.setImageResource(R.drawable.__res_0x7f082a3a);
            publishExtensionController2.LIZIZ.setVisibility(0);
        }
        if (extensionMisc.getExtensionDataRepo().getUpdateAnchor().getAnchorChecker() != null && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen() && (anchorChecker = extensionMisc.getExtensionDataRepo().getUpdateAnchor().getAnchorChecker()) != null) {
            anchorChecker.LIZIZ(component, new AObjectS179S0100000_42(this, 117));
        }
        this.a.d.observe(this, new AObjectS136S0300000_42(component, this, extensionMisc, 2));
        this.a.c.observe(this, new AObjectS93S0200000_42(this, callback, 9));
        C16XD c16xd = this.b;
        Context componentContext = component.getComponentContext();
        if (!((Boolean) ToolPoiAnchorSingleCreation.LIZ.getValue()).booleanValue()) {
            component = null;
        }
        c16xd.LIZ(componentContext, component, null, extensionMisc.getContentType());
        C16YA c16ya2 = this.a;
        String contentType2 = extensionMisc.getContentType();
        c16ya2.getClass();
        Intrinsics.checkNotNullParameter(contentType2, "contentType");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PoiTaskExtensionViewModel$fetchEntranceInfo$1(c16ya2, contentType2, null), 3, null);
    }
}
