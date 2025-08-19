package com.bytedance.android.livesdk.revenue.service.hybrid;

import X.C07Y1;
import X.C1482050oYq;
import X.C1486580og9;
import X.C1486640ogF;
import X.C1486720ogN;
import X.C17ZQ;
import X.C21244617yD;
import X.InterfaceC1009450cGa;
import X.InterfaceC1481940oYf;
import X.InterfaceC1923607Yp;
import X.InterfaceC21093917Zu;
import Y.AFunctionS463S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.revenue.external.hybrid.LiveRevenueHybridServiceImpl;
import com.bytedance.android.livesdk.revenue.service.hybrid.compat.WebcastImage;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RevBrowserServiceImpl implements InterfaceC21093917Zu {
    public final Lazy a;
    public final C1486580og9 b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21093917Zu
    public final C1486580og9 qK() {
        return this.b;
    }

    @Override // X.InterfaceC21093917Zu
    public final void ck0(View view) {
        if (view instanceof AnnieXLynxView) {
            AnnieXApiKt.reportNavigationStart(AnnieX.INSTANCE, (LynxView) view);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0og9] */
    public RevBrowserServiceImpl(LiveRevenueHybridServiceImpl liveService) {
        Intrinsics.checkNotNullParameter(liveService, "liveService");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(210));
        this.b = new Object() { // from class: X.0og9
        };
    }

    @Override // X.InterfaceC21093917Zu
    public final String appendCommonParams(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).appendCommonParams(url);
    }

    @Override // X.InterfaceC21093917Zu
    public final Observable<C17ZQ> registerJsEventSubscriber(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Observable map = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).registerJsEventSubscriber(eventName).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(323), 51));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC21093917Zu
    public final String appendFeedCommonParams(String url, IRoom room) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(room, "room");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).appendFeedCommonParams(url, room);
    }

    @Override // X.InterfaceC21093917Zu
    public final C1482050oYq buildFullScreenWebPage(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return new C1482050oYq(((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildFullScreenWebPage(context, url));
    }

    @Override // X.InterfaceC21093917Zu
    public final void na(Context context, String uriString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(context, uriString);
    }

    @Override // X.InterfaceC21093917Zu
    public final void sendEventToAllJsBridges(String event, Object data) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).sendEventToAllJsBridges(event, data);
    }

    @Override // X.InterfaceC21093917Zu
    public final IHybridComponent w71(Context context, Uri uri) {
        InterfaceC1481940oYf interfaceC1481940oYf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBaseSchemaHandler<?> handler = ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).getHandler(uri);
        if (!(handler instanceof InterfaceC1481940oYf) || (interfaceC1481940oYf = (InterfaceC1481940oYf) handler) == null) {
            return null;
        }
        return interfaceC1481940oYf.createPopupFragment(uri, context);
    }

    @Override // X.InterfaceC21093917Zu
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final AnnieXLynxModel kq0(Uri uri, List<? extends Object> moduleWrappers, List<? extends Behavior> behaviors) {
        TemplateData templateDataFromMap;
        String strLIZ;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(moduleWrappers, "moduleWrappers");
        Intrinsics.checkNotNullParameter(behaviors, "behaviors");
        C07Y1 c07y1 = new C07Y1(uri);
        Map<String, String> mapLJJLIIIJLJLI = ((InterfaceC1923607Yp) Annie.LJIIIZ(InterfaceC1923607Yp.class, "host")).LJJLIIIJLJLI();
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Boolean) value).booleanValue()) {
            for (Map.Entry<String, String> entry : mapLJJLIIIJLJLI.entrySet()) {
                String strLIZ2 = c07y1LIZLLL.LIZ(entry.getKey());
                if (strLIZ2 == null || strLIZ2.length() == 0) {
                    c07y1LIZLLL.LIZIZ(entry.getKey(), entry.getValue());
                }
            }
        } else {
            for (Map.Entry<String, String> entry2 : mapLJJLIIIJLJLI.entrySet()) {
                c07y1LIZLLL.LIZIZ(entry2.getKey(), entry2.getValue());
            }
        }
        String strLIZ3 = c07y1LIZLLL.LIZ("business_type");
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZ3) && ((strLIZ = c07y1.LIZ("group")) == null || strLIZ.length() == 0)) {
            c07y1.LIZIZ("group", strLIZ3);
        }
        Uri uriLIZJ = c07y1.LIZJ();
        C1486720ogN c1486720ogN = C1486720ogN.LIZ;
        Uri uriLIZJ2 = c07y1LIZLLL.LIZJ();
        c1486720ogN.getClass();
        GsonMap gsonMapLIZ = C1486720ogN.LIZ(uriLIZJ, uriLIZJ2);
        if (gsonMapLIZ != null) {
            templateDataFromMap = TemplateData.fromMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("initialProps", gsonMapLIZ)));
        } else {
            templateDataFromMap = null;
        }
        return new AnnieXLynxModelBuilder("webcast", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("location", c07y1LIZLLL.toString())), LynxViewBuilderParams.copy$default(LynxViewBuilderParams.Companion.parseUri(uriLIZJ), false, null, null, null, 0, 0, 0.0f, false, false, null, false, 0, 0, CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0qZ9
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new WebcastImage(context);
            }
        }), (Iterable) behaviors), moduleWrappers, null, null, false, false, false, false, null, false, 0.0f, 16752639, null), false).build(uriLIZJ, true, templateDataFromMap, null, "annieXCard");
    }

    @Override // X.InterfaceC21093917Zu
    public final void addHybridDebugTool(Context context, ViewGroup viewGroup, String url, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(url, "url");
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).addHybridDebugTool(context, viewGroup, url, z);
    }

    @Override // X.InterfaceC21093917Zu
    public final HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(context, uri, commonLifecycle, (Bundle) null);
    }

    @Override // X.InterfaceC21093917Zu
    public final HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).showHybridDialog(context, uri, commonLifecycle, null, onDismissListener);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0og7] */
    @Override // X.InterfaceC21093917Zu
    public final C1486640ogF Sc1(Context context, final Uri uri, final C21244617yD c21244617yD, List moduleWrappers, Object obj, List behaviors) {
        AnnieXLynxModel annieXLynxModelKq0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(moduleWrappers, "moduleWrappers");
        Intrinsics.checkNotNullParameter(behaviors, "behaviors");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initAnnie();
        if (!(obj instanceof AnnieXLynxModel) || (annieXLynxModelKq0 = (AnnieXLynxModel) obj) == null) {
            annieXLynxModelKq0 = kq0(uri, moduleWrappers, behaviors);
        }
        final AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelKq0);
        annieXLynxViewCreateLynxView.addLynxViewClient(new LynxViewClient() { // from class: X.0og8
            @Override // com.lynx.tasm.LynxViewClient
            public final void onRuntimeReady() {
                super.onRuntimeReady();
                CommonLifecycle commonLifecycle = c21244617yD;
                if (commonLifecycle != null) {
                    commonLifecycle.onLoadSuccess(annieXLynxViewCreateLynxView);
                }
            }
        });
        annieXLynxViewCreateLynxView.markOpenTime(annieXLynxModelKq0, Long.valueOf(jCurrentTimeMillis));
        return new C1486640ogF(annieXLynxViewCreateLynxView, annieXLynxModelKq0, new InterfaceC1009450cGa() { // from class: X.0og7
            @Override // X.InterfaceC1009450cGa
            public final void onRuntimeReady() {
            }

            @Override // X.InterfaceC1009450cGa
            public final void onLoadFailed(View view, String str) {
                CommonLifecycle commonLifecycle = c21244617yD;
                if (commonLifecycle != null) {
                    commonLifecycle.onLoadFail(view, uri.toString(), str);
                }
            }

            @Override // X.InterfaceC1009450cGa
            public final void onLoadStart(Uri uri2, View view) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                CommonLifecycle commonLifecycle = c21244617yD;
                if (commonLifecycle != null) {
                    commonLifecycle.onLoadStart(view, true);
                }
            }
        });
    }
}
