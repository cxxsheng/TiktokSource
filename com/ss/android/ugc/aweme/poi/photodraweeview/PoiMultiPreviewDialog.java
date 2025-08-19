package com.ss.android.ugc.aweme.poi.photodraweeview;

import X.C1254790ieI;
import X.C165W;
import X.C16G3;
import X.C16GF;
import X.C1865307Ce;
import X.C207595165e;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C790550Ut0;
import X.InterfaceC811340VlR;
import Y.ASListenerS30S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.lynx.element.rateimage.RatePicturePreviewDataHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiMultiPreviewDialog extends PoiPreviewDialog implements JsEventSubscriber {
    public static final C16GF Companion = new Object() { // from class: X.16GF
    };
    public final List<C16G3> commentNodeList;
    public Function0<String> getLynxIndicatorID;
    public boolean hasMore;
    public boolean hasPrevious;
    public String hostContainerID;
    public String loadMore;
    public boolean loadMoreInAir;
    public boolean loadPreviousInAir;
    public View loadingView;
    public Function0<Unit> onDismiss;
    public final C165W poiTransitionAdapter;
    public int preloadThreshold;

    @Override // com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog, com.bytedance.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final List<C16G3> getCommentNodeList() {
        return this.commentNodeList;
    }

    public final Function0<String> getGetLynxIndicatorID() {
        return this.getLynxIndicatorID;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getHasPrevious() {
        return this.hasPrevious;
    }

    public final String getHostContainerID() {
        return this.hostContainerID;
    }

    public final String getLoadMore() {
        return this.loadMore;
    }

    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final C165W getPoiTransitionAdapter() {
        return this.poiTransitionAdapter;
    }

    public final int getPreloadThreshold() {
        return this.preloadThreshold;
    }

    private final ASListenerS30S0100000_42 createRecyclerViewOnScrollListener() {
        return new ASListenerS30S0100000_42(this, 13);
    }

    @Override // com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog, com.bytedance.photodraweeview.PhotoViewerDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        EventCenter.unregisterJsEventSubscriber("send_comment_list_to_picture_preview", this);
        this.onDismiss.invoke();
        super.dismiss();
    }

    @Override // com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        EventCenter.registerJsEventSubscriber("send_comment_list_to_picture_preview", this);
    }

    private final void showLoading() {
        View view = this.loadingView;
        if (view != null) {
            view.setVisibility(0);
        }
        TimonTransmit.android_view_View_postDelayed(getRootContainer(), new Runnable() { // from class: X.16GD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view2 = this.a.loadingView;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    private final void initLoadingView() {
        DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, layoutParams);
        dmtLoadingLayout.setVisibility(8);
        this.loadingView = dmtLoadingLayout;
        getRootContainer().addView(dmtLoadingLayout);
    }

    public final void requestNextData() {
        String str = ((C16G3) CollectionsKt___CollectionsKt.last((List) this.commentNodeList)).LIZIZ.LJFF;
        if (this.hasMore && !this.loadMoreInAir) {
            this.loadMoreInAir = true;
            sendEventToFE("request_comment_list_for_picture_preview", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "next"), TuplesKt.to("order", str), TuplesKt.to("load_more", this.loadMore)));
            C165W c165w = this.poiTransitionAdapter;
            if (c165w.x == c165w.getItemCount() - 1) {
                showLoading();
            }
        }
    }

    public final void requestPreData() {
        String str = this.commentNodeList.get(0).LIZIZ.LJFF;
        if (this.hasPrevious && !this.loadPreviousInAir) {
            this.loadPreviousInAir = true;
            sendEventToFE("request_comment_list_for_picture_preview", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "pre"), TuplesKt.to("order", str), TuplesKt.to("load_more", this.loadMore)));
            if (this.poiTransitionAdapter.x == 0) {
                showLoading();
            }
        }
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setHasPrevious(boolean z) {
        this.hasPrevious = z;
    }

    public final void setPreloadThreshold(int i) {
        this.preloadThreshold = i;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(PoiPreviewDialog poiPreviewDialog) {
        super.show();
        DialogLancet.injectIfEnable(poiPreviewDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(PoiPreviewDialog poiPreviewDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(poiPreviewDialog);
        C1254790ieI.LIZ(poiPreviewDialog);
    }

    @Override // com.bytedance.photodraweeview.PhotoViewerDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initLoadingView();
    }

    public final void setGetLynxIndicatorID(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.getLynxIndicatorID = function0;
    }

    public final void setHostContainerID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hostContainerID = str;
    }

    public final void setLoadMore(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadMore = str;
    }

    public final void setOnDismiss(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onDismiss = function0;
    }

    public final void addRecyclerViewOnScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getPager().addOnScrollListener(listener);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(PoiPreviewDialog poiPreviewDialog) {
        Intrinsics.checkNotNull(poiPreviewDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(poiPreviewDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(poiPreviewDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(poiPreviewDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(PoiPreviewDialog poiPreviewDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(poiPreviewDialog);
        } else {
            ModalEventMonitor.record(3, poiPreviewDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(poiPreviewDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(PoiPreviewDialog poiPreviewDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(poiPreviewDialog);
        if (poiPreviewDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((poiPreviewDialog instanceof BottomSheetDialog) || (poiPreviewDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (poiPreviewDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(poiPreviewDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(poiPreviewDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(PoiPreviewDialog poiPreviewDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiMultiPreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(poiPreviewDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((poiPreviewDialog instanceof Dialog) && poiPreviewDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(poiPreviewDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (poiPreviewDialog instanceof Dialog) && poiPreviewDialog != null) {
                c2252541CzJ.LJIIIIZZ(poiPreviewDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (poiPreviewDialog instanceof Dialog) && poiPreviewDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(poiPreviewDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (poiPreviewDialog instanceof Dialog) && poiPreviewDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(poiPreviewDialog));
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String string;
        String string2;
        XReadableMap params;
        XReadableArray array;
        boolean z;
        C165W c165w;
        List<C207595165e> list;
        boolean z2;
        C165W c165w2;
        List<C207595165e> list2;
        String string3;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params2 = jsEvent.getParams();
        String string4 = null;
        if (params2 != null) {
            string = params2.getString("containerID");
        } else {
            string = null;
        }
        XReadableMap params3 = jsEvent.getParams();
        if (params3 != null) {
            string2 = params3.getString("lynx_container_id");
        } else {
            string2 = null;
        }
        if ((Intrinsics.areEqual(string, this.hostContainerID) || Intrinsics.areEqual(string2, this.getLynxIndicatorID.invoke())) && Intrinsics.areEqual(jsEvent.getEventName(), "send_comment_list_to_picture_preview") && (params = jsEvent.getParams()) != null && (array = params.getArray("comment_list")) != null) {
            XReadableMap params4 = jsEvent.getParams();
            if (params4 != null) {
                string4 = params4.getString("action");
            }
            XReadableMap params5 = jsEvent.getParams();
            if (params5 != null && (string3 = params5.getString("load_more")) != null) {
                this.loadMore = string3;
            }
            List<Object> list3 = array.toList();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
            List listLJ = RatePicturePreviewDataHelper.LJ(arrayList);
            List listLIZIZ = RatePicturePreviewDataHelper.LIZIZ(listLJ);
            if (Intrinsics.areEqual(string4, "next")) {
                this.loadMoreInAir = false;
                XReadableMap params6 = jsEvent.getParams();
                if (params6 != null) {
                    z2 = params6.getBoolean("has_more");
                } else {
                    z2 = this.hasMore;
                }
                this.hasMore = z2;
                List listLIZ = RatePicturePreviewDataHelper.LIZ(((C16G3) CollectionsKt___CollectionsKt.last((List) this.commentNodeList)).LIZ() + 1, listLJ);
                this.commentNodeList.addAll(listLIZ);
                TransitionPagerAdapter<?> transitionAdapter = getTransitionAdapter();
                if ((transitionAdapter instanceof C165W) && (c165w2 = (C165W) transitionAdapter) != null && (list2 = c165w2.k) != null) {
                    list2.addAll(listLIZIZ);
                }
                getTransitionAdapter().notifyItemRangeChanged(this.commentNodeList.size() - ((ArrayList) listLIZ).size(), this.commentNodeList.size() - 1);
                View view = this.loadingView;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(string4, "pre")) {
                this.loadPreviousInAir = false;
                XReadableMap params7 = jsEvent.getParams();
                if (params7 != null) {
                    z = params7.getBoolean("has_previous");
                } else {
                    z = this.hasPrevious;
                }
                this.hasPrevious = z;
                this.commentNodeList.addAll(0, RatePicturePreviewDataHelper.LIZ(0, listLJ));
                List<C16G3> commentNodeList = this.commentNodeList;
                Intrinsics.checkNotNullParameter(commentNodeList, "commentNodeList");
                int iLIZ = 0;
                for (C16G3 c16g3 : commentNodeList) {
                    c16g3.LIZ = iLIZ;
                    iLIZ = c16g3.LIZ() + 1;
                }
                TransitionPagerAdapter<?> transitionAdapter2 = getTransitionAdapter();
                if ((transitionAdapter2 instanceof C165W) && (c165w = (C165W) transitionAdapter2) != null && (list = c165w.k) != null) {
                    list.addAll(0, listLIZIZ);
                }
                ArrayList arrayList2 = (ArrayList) listLIZIZ;
                getTransitionAdapter().notifyItemRangeInserted(0, arrayList2.size());
                getTransitionAdapter().notifyItemRangeChanged(arrayList2.size(), Math.min(this.preloadThreshold + 3, getTransitionAdapter().getItemCount() - arrayList2.size()));
                View view2 = this.loadingView;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        }
    }

    private final void sendEventToFE(String str, Map<String, String> map) {
        map.put("containerID", this.hostContainerID);
        EventCenter.enqueueEvent(new Event(str, System.currentTimeMillis(), new ReadableMapImpl(new JSONObject(MapsKt__MapsKt.toMap(map)))));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMultiPreviewDialog(Context context, C165W poiTransitionAdapter, List<C16G3> commentNodeList, boolean z, int i, C790550Ut0 c790550Ut0, InterfaceC811340VlR interfaceC811340VlR) {
        super(context, poiTransitionAdapter, z, i, c790550Ut0, interfaceC811340VlR);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiTransitionAdapter, "poiTransitionAdapter");
        Intrinsics.checkNotNullParameter(commentNodeList, "commentNodeList");
        this.poiTransitionAdapter = poiTransitionAdapter;
        this.commentNodeList = commentNodeList;
        this.hostContainerID = "";
        this.getLynxIndicatorID = AFLambdaS340S0000000_42.get$arr$(254);
        this.loadMore = "";
        this.onDismiss = AFLambdaS340S0000000_42.get$arr$(255);
        addRecyclerViewOnScrollListener(createRecyclerViewOnScrollListener());
    }
}
