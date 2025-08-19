package com.bytedance.android.livesdk.livecommerce.room.widgets.floatwindow;

import X.C15ZS;
import X.C2346221Gm1;
import X.C2346411GmK;
import X.C624680OVj;
import X.C624760OVr;
import X.InterfaceC2344371Gj2;
import X.InterfaceC623690ORo;
import X.RunnableC624690OVk;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECTopRightRow4thWidget;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.utils.EComTargetImageLoadListener;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECFloatWindowColumnInfo;
import com.bytedance.android.ec.model.response.ECFloatWindowColumnLayout;
import com.bytedance.android.ec.model.response.ECFloatWindowDetailInfo;
import com.bytedance.android.ec.model.response.ECFloatWindowInfo;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FloatWindowView extends C15ZS implements IECWidgetType, IWidgetType, InterfaceC623690ORo {
    public final C2346411GmK a;
    public final InterfaceC2344371Gj2 b;
    public final InterfaceC623690ORo c;
    public final FloatWindowPanelViewManager d;
    public boolean e;
    public boolean f;
    public ECFloatWindowInfo g;
    public final Lazy h;

    @Override // X.InterfaceC623690ORo
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        return this.c.add(disposable);
    }

    @Override // X.InterfaceC623690ORo
    public final void clearDisposable() {
        this.c.clearDisposable();
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onLoad() {
        this.e = true;
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onUnload() {
        this.e = false;
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewWillDetach() {
    }

    @Override // X.InterfaceC623690ORo
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.c.remove(disposable);
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewDetached() {
        this.f = false;
        C2346221Gm1.LIZ(getView(), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r2 == r1.getValue()) goto L12;
     */
    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType.ECExternalWidgetType LIZJ() {
        /*
            r3 = this;
            X.1GmK r0 = r3.a
            X.04Zy r0 = r0.hl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.ec.model.promotion.ECUIPromotion r0 = (com.bytedance.android.ec.model.promotion.ECUIPromotion) r0
            if (r0 == 0) goto L2d
            com.bytedance.android.ec.model.response.ECFloatWindowInfo r0 = r0.floatWindowInfo
            if (r0 == 0) goto L2d
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L2d
            int r2 = r0.intValue()
            com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType$ECExternalWidgetType r1 = com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType.ECExternalWidgetType.ECOMMERCE_SIZE_COMPONENTS
            int r0 = r1.getValue()
            if (r2 == r0) goto L2c
            com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType$ECExternalWidgetType r1 = com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType.ECExternalWidgetType.ECOMMERCE_PROPERTY_COMPONENTS
            int r0 = r1.getValue()
            if (r2 != r0) goto L2d
        L2c:
            return r1
        L2d:
            com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType$ECExternalWidgetType r1 = com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType.ECExternalWidgetType.ECOMMERCE_SIZE_COMPONENTS
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.floatwindow.FloatWindowView.LIZJ():com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType$ECExternalWidgetType");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r2 == r1.getValue()) goto L12;
     */
    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType.ExternalWidgetType LIZLLL() {
        /*
            r3 = this;
            X.1GmK r0 = r3.a
            X.04Zy r0 = r0.hl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.ec.model.promotion.ECUIPromotion r0 = (com.bytedance.android.ec.model.promotion.ECUIPromotion) r0
            if (r0 == 0) goto L2d
            com.bytedance.android.ec.model.response.ECFloatWindowInfo r0 = r0.floatWindowInfo
            if (r0 == 0) goto L2d
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L2d
            int r2 = r0.intValue()
            com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType$ExternalWidgetType r1 = com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType.ExternalWidgetType.ECOMMERCE_SIZE_COMPONENTS
            int r0 = r1.getValue()
            if (r2 == r0) goto L2c
            com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType$ExternalWidgetType r1 = com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType.ExternalWidgetType.ECOMMERCE_PROPERTY_COMPONENTS
            int r0 = r1.getValue()
            if (r2 != r0) goto L2d
        L2c:
            return r1
        L2d:
            com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType$ExternalWidgetType r1 = com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType.ExternalWidgetType.ECOMMERCE_SIZE_COMPONENTS
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.floatwindow.FloatWindowView.LIZLLL():com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType$ExternalWidgetType");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final View getView() {
        ECFloatWindowColumnLayout layout;
        ECFloatWindowInfo eCFloatWindowInfo;
        ECFloatWindowDetailInfo detailInfo;
        FloatWindowPanelViewManager floatWindowPanelViewManager = this.d;
        C624760OVr c624760OVr = floatWindowPanelViewManager.LJII;
        if (c624760OVr != null && (eCFloatWindowInfo = c624760OVr.LIZ) != null && (detailInfo = eCFloatWindowInfo.getDetailInfo()) != null) {
            layout = detailInfo.getLayout();
        } else {
            layout = null;
        }
        floatWindowPanelViewManager.LIZJ(layout);
        View view = floatWindowPanelViewManager.LIZJ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view;
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewAttached(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.f = true;
        C2346221Gm1.LIZ(getView(), true);
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewWillAttach(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C624680OVj.LIZ(getView());
    }

    @Override // X.C15ZS, X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.f = true;
        C2346221Gm1.LIZ(getView(), true);
    }

    @Override // X.C15ZS, X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C624680OVj.LIZ(getView());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.ViewGroup] */
    public final void LJIIZILJ(final C624760OVr c624760OVr) {
        long jLongValue;
        Long keepTime;
        ECFloatWindowInfo eCFloatWindowInfo;
        ECFloatWindowInfo eCFloatWindowInfo2;
        ECFloatWindowDetailInfo detailInfo;
        String firstUrl;
        boolean z;
        String title;
        List<String> listEmptyList;
        List<String> listEmptyList2;
        ?? r5;
        ECFloatWindowColumnInfo eCFloatWindowColumnInfo;
        ECFloatWindowColumnInfo eCFloatWindowColumnInfo2;
        ECFloatWindowColumnInfo eCFloatWindowColumnInfo3;
        String title2;
        ECFloatWindowColumnInfo eCFloatWindowColumnInfo4;
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
        QmiHandler.removeCallbacks2(transmitHandler, (RunnableC624690OVk) this.h.getValue());
        Integer num = null;
        num = null;
        num = null;
        num = null;
        num = null;
        if (c624760OVr != null && (eCFloatWindowInfo = c624760OVr.LIZ) != null && eCFloatWindowInfo.getDetailInfo() != null) {
            FloatWindowPanelViewManager floatWindowPanelViewManager = this.d;
            floatWindowPanelViewManager.LJII = c624760OVr;
            if (c624760OVr != null && (eCFloatWindowInfo2 = c624760OVr.LIZ) != null && (detailInfo = eCFloatWindowInfo2.getDetailInfo()) != null) {
                floatWindowPanelViewManager.LIZJ(detailInfo.getLayout());
                ECNetImageView eCNetImageView = floatWindowPanelViewManager.LIZLLL;
                if (eCNetImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivProductCover");
                    eCNetImageView = null;
                }
                ECLiveImageUtils.ECNetImageInfo eCNetImageInfo = new ECLiveImageUtils.ECNetImageInfo();
                String image = detailInfo.getImage();
                String str = "";
                if (image == null) {
                    image = "";
                }
                eCNetImageInfo.url = image;
                eCNetImageInfo.height = -3;
                eCNetImageInfo.width = (int) UIUtils.dip2Px(floatWindowPanelViewManager.LIZ, 24.0f);
                eCNetImageInfo.autoScaleOneSide = true;
                eCNetImageInfo.disableFade = true;
                eCNetImageInfo.disablePlaceholder = true;
                eCNetImageInfo.roundDp = 2;
                ECLiveImageUtils.bindImageToTargetSize(eCNetImageView, eCNetImageInfo, (EComTargetImageLoadListener) null);
                ECNetImageView eCNetImageView2 = floatWindowPanelViewManager.LJ;
                if (eCNetImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivTitle");
                    eCNetImageView2 = null;
                }
                ECLiveImageUtils.ECNetImageInfo eCNetImageInfo2 = new ECLiveImageUtils.ECNetImageInfo();
                ECUrlModel titleImage = detailInfo.getTitleImage();
                if (titleImage == null || (firstUrl = titleImage.getFirstUrl()) == null) {
                    firstUrl = "";
                }
                eCNetImageInfo2.url = firstUrl;
                eCNetImageInfo2.height = -3;
                eCNetImageInfo2.width = (int) UIUtils.dip2Px(floatWindowPanelViewManager.LIZ, 52.0f);
                eCNetImageInfo2.autoScaleOneSide = true;
                eCNetImageInfo2.disableFade = true;
                eCNetImageInfo2.disablePlaceholder = true;
                ECLiveImageUtils.bindImageToTargetSize(eCNetImageView2, eCNetImageInfo2, (EComTargetImageLoadListener) null);
                ECFloatWindowDetailInfo detailInfo2 = eCFloatWindowInfo2.getDetailInfo();
                if (detailInfo2 != null) {
                    Integer type = eCFloatWindowInfo2.getType();
                    int i = 0;
                    if (type != null && type.intValue() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    LinearLayout linearLayout = floatWindowPanelViewManager.LJI;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutContent");
                        linearLayout = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(linearLayout);
                    List<ECFloatWindowColumnInfo> columnInfos = detailInfo2.getColumnInfos();
                    if (columnInfos == null || (eCFloatWindowColumnInfo4 = (ECFloatWindowColumnInfo) CollectionsKt___CollectionsKt.firstOrNull((List) columnInfos)) == null || (title = eCFloatWindowColumnInfo4.getTitle()) == null) {
                        title = "";
                    }
                    List<ECFloatWindowColumnInfo> columnInfos2 = detailInfo2.getColumnInfos();
                    if (columnInfos2 != null && (eCFloatWindowColumnInfo3 = (ECFloatWindowColumnInfo) CollectionsKt___CollectionsKt.lastOrNull((List) columnInfos2)) != null && (title2 = eCFloatWindowColumnInfo3.getTitle()) != null) {
                        str = title2;
                    }
                    LinearLayout linearLayout2 = floatWindowPanelViewManager.LJI;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutContent");
                        linearLayout2 = null;
                    }
                    linearLayout2.addView(floatWindowPanelViewManager.LIZIZ(detailInfo2.getLayout().getCenterMargin(), title, str, true, z));
                    List<ECFloatWindowColumnInfo> columnInfos3 = detailInfo2.getColumnInfos();
                    if (columnInfos3 == null || (eCFloatWindowColumnInfo2 = (ECFloatWindowColumnInfo) CollectionsKt___CollectionsKt.firstOrNull((List) columnInfos3)) == null || (listEmptyList = eCFloatWindowColumnInfo2.getElements()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<ECFloatWindowColumnInfo> columnInfos4 = detailInfo2.getColumnInfos();
                    if (columnInfos4 == null || (eCFloatWindowColumnInfo = (ECFloatWindowColumnInfo) CollectionsKt___CollectionsKt.lastOrNull((List) columnInfos4)) == null || (listEmptyList2 = eCFloatWindowColumnInfo.getElements()) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    int size = listEmptyList.size();
                    while (i < size) {
                        if (i < listEmptyList2.size()) {
                            LinearLayout linearLayout3 = floatWindowPanelViewManager.LJI;
                            if (linearLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("layoutContent");
                                r5 = num;
                            } else {
                                r5 = linearLayout3;
                            }
                            r5.addView(floatWindowPanelViewManager.LIZIZ(detailInfo2.getLayout().getCenterMargin(), listEmptyList.get(i), listEmptyList2.get(i), false, z));
                        }
                        i++;
                        num = null;
                    }
                }
            }
            ECFloatWindowInfo eCFloatWindowInfo3 = this.g;
            Integer type2 = num;
            if (eCFloatWindowInfo3 != null) {
                type2 = eCFloatWindowInfo3.getType();
            }
            if (!Intrinsics.areEqual(type2, eCFloatWindowInfo.getType()) && this.f) {
                this.b.LJII(this);
            }
            if (!this.e) {
                this.b.LJ(this, ECTopRightRow4thWidget.INSTANCE);
            }
            this.b.LIZ(this);
            if (c624760OVr != null) {
                AsyncTaskKt.asyncEvent("recordSizeInfoShowEvent", new Runnable() { // from class: X.0OVm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String infoType;
                        ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.0OVt
                        };
                        eCEventV3.LIZLLL("anchor_id", this.a.a.Zk1().getValue());
                        eCEventV3.LIZLLL("product_id", c624760OVr.LIZIZ);
                        eCEventV3.LIZLLL("commodity_id", c624760OVr.LIZJ);
                        eCEventV3.LIZLLL("commodity_type", c624760OVr.LIZLLL);
                        eCEventV3.LIZLLL("room_id", this.a.a.pl1().getValue());
                        ECFloatWindowInfo eCFloatWindowInfo4 = c624760OVr.LIZ;
                        if (eCFloatWindowInfo4 == null || (infoType = eCFloatWindowInfo4.getInfoType()) == null) {
                            infoType = "";
                        }
                        eCEventV3.LIZLLL("info_type", infoType);
                        eCEventV3.LJII();
                    }
                });
            }
            this.g = eCFloatWindowInfo;
            return;
        }
        if (this.f && c624760OVr == null) {
            ECFloatWindowInfo eCFloatWindowInfo4 = this.g;
            if (eCFloatWindowInfo4 != null && (keepTime = eCFloatWindowInfo4.getKeepTime()) != null) {
                jLongValue = keepTime.longValue();
            } else {
                jLongValue = 5;
            }
            transmitHandler.postDelayed((RunnableC624690OVk) this.h.getValue(), jLongValue * 1000);
            return;
        }
        this.b.LJII(this);
    }

    public FloatWindowView(Context context, C2346411GmK ecContext, InterfaceC2344371Gj2 iLiveRoomViewHandler, InterfaceC623690ORo disposableContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(iLiveRoomViewHandler, "iLiveRoomViewHandler");
        Intrinsics.checkNotNullParameter(disposableContext, "disposableContext");
        this.a = ecContext;
        this.b = iLiveRoomViewHandler;
        this.c = disposableContext;
        this.d = new FloatWindowPanelViewManager(context, ecContext);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 201));
    }
}
