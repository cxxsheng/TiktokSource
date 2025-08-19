package com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog;

import X.C1B2O;
import X.C547560LSt;
import X.C975750bOE;
import X.C984700bcf;
import X.C988060bi5;
import X.C989900bl3;
import X.C993790brK;
import X.C995490bu4;
import X.InterfaceC973680bKt;
import X.InterfaceC979920bUx;
import X.InterfaceC980900bWX;
import X.InterfaceC981130bWu;
import X.InterfaceC981650bXk;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ResourceType;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class ClickThroughDialogHandler extends RecyclerView.OnScrollListener implements InterfaceC979920bUx {
    public InterfaceC973680bKt a;
    public BulletContainerView b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 242));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 241));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 243));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(194));

    @Override // X.InterfaceC979920bUx
    public final void LIZ() {
    }

    @Override // X.InterfaceC979920bUx
    public final void LIZJ() {
    }

    @Override // X.InterfaceC979920bUx
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC979920bUx
    public final void handlePageResume() {
    }

    @Override // X.InterfaceC979920bUx
    public final void onRequestFail() {
    }

    @Override // X.InterfaceC979920bUx
    public final ResourceType[] getResourceType() {
        return new ResourceType[]{ResourceType.PENDANT};
    }

    @Override // X.InterfaceC979920bUx
    public final Map<String, String> LJIILIIL() {
        NearbyPageType pageType;
        Integer numValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt == null || (pageType = interfaceC973680bKt.getPageType()) == null) {
            pageType = NearbyPageType.TAB_GROUP_BUY;
        }
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(pageType);
        if (c993790brKLJIIL != null) {
            numValueOf = Integer.valueOf(c993790brKLJIIL.LJJIJ);
        } else {
            numValueOf = null;
        }
        if (C547560LSt.LIZIZ(0, numValueOf) == 47) {
            linkedHashMap.put("is_task_page_pendant", ProfileManager.VERSION);
            return linkedHashMap;
        }
        linkedHashMap.put("is_task_page_pendant", "0");
        return linkedHashMap;
    }

    @Override // X.InterfaceC979920bUx
    public final List<RefreshType> LJIJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new RefreshType[]{RefreshType.INIT, RefreshType.UNDERTAKE_AUTO_REFRESH, RefreshType.CLICK_BOTTOM_NAV, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.PULL_DOWN, RefreshType.TRIGGER_RESOURCE, RefreshType.JSB_TRIGGER_FEED_RESOURCE, RefreshType.JSB_TRIGGER_RESOURCE, RefreshType.JSB_TRIGGER_FEED_RESOURCE_SETTING, RefreshType.JSB_TRIGGER_RESOURCE_SETTING});
    }

    @Override // X.InterfaceC979920bUx
    public final void onDestroy() {
        InterfaceC980900bWX interfaceC980900bWXLIZ;
        C995490bu4.LJFF("close_life_full_screen_container", (JsEventSubscriber) this.c.getValue());
        C995490bu4.LJFF("life_list_scroll_to_position", (JsEventSubscriber) this.d.getValue());
        C995490bu4.LJFF("life_groupon_pendant_position_info", (JsEventSubscriber) this.e.getValue());
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt != null && (interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(interfaceC973680bKt)) != null) {
            interfaceC980900bWXLIZ.removeScrollListener(this);
        }
    }

    @Override // X.InterfaceC979920bUx
    public final void LJIIL(InterfaceC973680bKt context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        C995490bu4.LIZIZ("close_life_full_screen_container", (JsEventSubscriber) this.c.getValue());
        C995490bu4.LIZIZ("life_list_scroll_to_position", (JsEventSubscriber) this.d.getValue());
        C995490bu4.LIZIZ("life_groupon_pendant_position_info", (JsEventSubscriber) this.e.getValue());
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(context);
        if (interfaceC980900bWXLIZ != null) {
            interfaceC980900bWXLIZ.LJLZ(this);
        }
    }

    public final String LLJJIJIL(String str) {
        if (str != null && str.length() != 0) {
            if (!Intrinsics.areEqual(String.valueOf(((Number) this.f.getValue()).longValue()), str)) {
                return "open_id_mismatch";
            }
            return null;
        }
        return "empty_session_id";
    }

    @Override // X.InterfaceC979920bUx
    public final void LLILZ(CommonResourceDataStruct commonResourceDataStruct) {
        CommonDataStruct commonData;
        Integer loadType;
        CommonDataStruct commonData2;
        InterfaceC973680bKt interfaceC973680bKt;
        C1B2O fragment;
        Context contextRequireContext;
        NearbyPageType pageType;
        String rawExposeData;
        NearbyPageType pageType2;
        C988060bi5 c988060bi5LIZ;
        String sceneSchema;
        String str;
        String str2;
        InterfaceC973680bKt interfaceC973680bKt2;
        InterfaceC981650bXk interfaceC981650bXkLIZ;
        InterfaceC981130bWu interfaceC981130bWuLJ;
        ViewGroup viewGroupLIZLLL;
        InterfaceC973680bKt interfaceC973680bKt3;
        InterfaceC981650bXk interfaceC981650bXkLIZ2;
        InterfaceC981130bWu interfaceC981130bWuLJ2;
        ViewGroup viewGroupLIZLLL2;
        if (commonResourceDataStruct != null && commonResourceDataStruct.getThroughPopUpListData() != null && (!commonResourceDataStruct.getThroughPopUpListData().isEmpty())) {
            for (ClickThroughDialogDataStruct clickThroughDialogDataStruct : commonResourceDataStruct.getThroughPopUpListData()) {
                if (clickThroughDialogDataStruct != null && (commonData = clickThroughDialogDataStruct.getCommonData()) != null && (loadType = commonData.getLoadType()) != null && loadType.intValue() == LoadType.FE.getValue() && (commonData2 = clickThroughDialogDataStruct.getCommonData()) != null && commonData2.getSceneSchema() != null && (interfaceC973680bKt = this.a) != null && (fragment = interfaceC973680bKt.getFragment()) != null && (contextRequireContext = fragment.requireContext()) != null) {
                    CommonDataStruct commonData3 = clickThroughDialogDataStruct.getCommonData();
                    if (this.b == null) {
                        BulletContainerView bulletContainerView = new BulletContainerView(contextRequireContext, null, 0);
                        bulletContainerView.setId(R.id.csv);
                        SceneContextHookUtil.setViewInvokePoint(bulletContainerView, "com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogHandler.addBulletCardView()");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, new ViewGroup.LayoutParams(-1, -1));
                        this.b = bulletContainerView;
                    }
                    BulletContainerView bulletContainerView2 = this.b;
                    if (bulletContainerView2 == null || (interfaceC973680bKt3 = this.a) == null || (interfaceC981650bXkLIZ2 = interfaceC973680bKt3.LIZ()) == null || (interfaceC981130bWuLJ2 = interfaceC981650bXkLIZ2.LJ()) == null || (viewGroupLIZLLL2 = interfaceC981130bWuLJ2.LIZLLL()) == null || viewGroupLIZLLL2.indexOfChild(bulletContainerView2) == -1) {
                        BulletContainerView bulletContainerView3 = this.b;
                        if (bulletContainerView3 != null && (interfaceC973680bKt2 = this.a) != null && (interfaceC981650bXkLIZ = interfaceC973680bKt2.LIZ()) != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null && (viewGroupLIZLLL = interfaceC981130bWuLJ.LIZLLL()) != null) {
                            viewGroupLIZLLL.addView(bulletContainerView3);
                        }
                        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                        boolean z = NearbyEnterStatusHelper.LIZLLL;
                        InterfaceC973680bKt interfaceC973680bKt4 = this.a;
                        if (interfaceC973680bKt4 == null || (pageType = interfaceC973680bKt4.getPageType()) == null) {
                            pageType = NearbyPageType.TAB_GROUP_BUY;
                        }
                        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(pageType);
                        if (nearbyEnterStatusHelperLIZ != null) {
                            nearbyEnterStatusHelperLIZ.LIZ();
                        }
                        LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                        if (commonData3 == null || (rawExposeData = commonData3.getRawExposeData()) == null) {
                            rawExposeData = "{}";
                        }
                        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, companion.fromString(rawExposeData));
                        IBulletLifeCycle.Base base = new IBulletLifeCycle.Base() { // from class: X.0XU8
                            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                            public final void onLoadFail(Uri uri, Throwable e) {
                                Intrinsics.checkNotNullParameter(uri, "uri");
                                Intrinsics.checkNotNullParameter(e, "e");
                                super.onLoadFail(uri, e);
                            }

                            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                                Intrinsics.checkNotNullParameter(uri, "uri");
                                super.onLoadUriSuccess(uri, iKitViewService);
                            }
                        };
                        InterfaceC973680bKt interfaceC973680bKt5 = this.a;
                        if (interfaceC973680bKt5 == null || (pageType2 = interfaceC973680bKt5.getPageType()) == null) {
                            pageType2 = NearbyPageType.TAB_GROUP_BUY;
                        }
                        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(pageType2);
                        if (nearbyEnterStatusHelperLIZ2 != null) {
                            c988060bi5LIZ = nearbyEnterStatusHelperLIZ2.LIZ();
                        } else {
                            c988060bi5LIZ = null;
                        }
                        if (commonData3 == null || (sceneSchema = commonData3.getSceneSchema()) == null) {
                            sceneSchema = "";
                        }
                        Uri.Builder builderBuildUpon = Uri.parse(sceneSchema).buildUpon();
                        builderBuildUpon.appendQueryParameter("nearby_dialog_open_session_id", String.valueOf(((Number) this.f.getValue()).longValue()));
                        if (c988060bi5LIZ != null) {
                            str = c988060bi5LIZ.LIZ;
                        } else {
                            str = null;
                        }
                        builderBuildUpon.appendQueryParameter("groupontab_enter_from", str);
                        if (c988060bi5LIZ != null) {
                            str2 = c988060bi5LIZ.LIZIZ;
                        } else {
                            str2 = null;
                        }
                        builderBuildUpon.appendQueryParameter("groupontab_enter_method", str2);
                        BulletContainerView bulletContainerView4 = this.b;
                        if (bulletContainerView4 != null) {
                            Uri uriBuild = builderBuildUpon.build();
                            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                            bulletContainerView4.loadUri(uriBuild, null, contextProviderFactory, base);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, final int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        BulletContainerView bulletContainerView = this.b;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(new IEvent() { // from class: X.0Wbg
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "life_list_scroll_state_change";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("new_status", i);
                        return jSONObject;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.com16.commondialog.ClickThroughDialogHandler$onScrollStateChanged$1", "gp", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        BulletContainerView bulletContainerView = this.b;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(new IEvent() { // from class: X.0WjW
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "life_list_scroll_event";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        int i3 = i;
                        int i4 = i2;
                        jSONObject.put("dx", i3);
                        jSONObject.put("dy", i4);
                        return jSONObject;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.com16.commondialog.ClickThroughDialogHandler$onScrolled$1", "gp", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        }
    }
}
