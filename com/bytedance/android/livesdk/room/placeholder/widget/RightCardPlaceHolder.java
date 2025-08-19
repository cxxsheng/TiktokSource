package com.bytedance.android.livesdk.room.placeholder.widget;

import X.AbstractC1617620s5V;
import X.AbstractC1625090sHY;
import X.AbstractC2383861IDl;
import X.C04YE;
import X.C04YF;
import X.C04YG;
import X.C07YC;
import X.C07YD;
import X.C07YE;
import X.C07YI;
import X.C07YK;
import X.C07YL;
import X.C1124104Lc;
import X.C1460430nzy;
import X.C1460470o02;
import X.C1566805y3;
import X.C1606520rnb;
import X.C1621630sBy;
import X.C1624870sHC;
import X.C1625406Hx;
import X.C1625506Hy;
import X.C1I89;
import X.C1I8D;
import X.C1I8F;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1596740rXp;
import X.InterfaceC1631180sRN;
import X.InterfaceC1721506hu;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.panel.PanelCoverListener;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeClearStatusViewModel;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget;
import com.bytedance.android.livesdk.room.placeholder.widget.RightCardPlaceHolder;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IPreviewBridgeHost;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes34.dex */
public final class RightCardPlaceHolder extends C1624870sHC implements Observer<KVData>, C1I8D, IPreviewDynamicWidget, IPreviewBridgeHost {
    public final C1606520rnb<Unit> _vhSelectObservable;
    public final C1606520rnb<Unit> _vhUnSelectObservable;
    public boolean ecomSetting;
    public boolean hasDoWithRoomEnter;
    public boolean isClear;
    public final Observable<Unit> vhSelectObservable;
    public final Observable<Unit> vhUnSelectObservable;
    public final HashMap<InterfaceC1721506hu, C1460430nzy> cache = new HashMap<>();
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public final InterfaceC1596740rXp panelListener = new PanelCoverListener() { // from class: X.0rUI
        @Override // X.InterfaceC1596740rXp
        public final String getName() {
            return "RightCardPlaceHolder";
        }

        @Override // X.InterfaceC1596740rXp
        public final View LIZIZ() {
            return this.LIZJ.containerView;
        }

        @Override // X.InterfaceC1596740rXp
        public final boolean LIZJ(C1596670rXi panelInfo) {
            Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
            if (panelInfo.LIZ != PanelName.RightCard) {
                return true;
            }
            return false;
        }
    };
    public final Lazy bridge$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 368));

    @Override // com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public boolean isDefaultPreviewClientComponentOpen(MergeDataContext mergeDataContext, IRoom iRoom) {
        return false;
    }

    @Override // X.C1624870sHC, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IPreviewBridgeHost
    public CompositeDisposable getOnReleaseCd() {
        return this.compositeDisposable;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IPreviewBridgeHost
    public Observable<Unit> getVhSelectObservable() {
        return this.vhSelectObservable;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IPreviewBridgeHost
    public Observable<Unit> getVhUnSelectObservable() {
        return this.vhUnSelectObservable;
    }

    @Override // com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public String getPreviewClientComponentKey() {
        return IPreviewClientComponentKey.INSTANCE.getPREVIEW_INTERACT_CARD();
    }

    @Override // X.C1I8D
    public void startShowView() {
        translateY(this.containerView, 0);
    }

    public final ILivePreviewBusinessBridge getBridge() {
        return (ILivePreviewBusinessBridge) this.bridge$delegate.getValue();
    }

    @Override // X.C1624870sHC
    public boolean controlCardVisible() {
        C07YE value;
        Boolean boolLJ;
        if (!C07YC.LIZ() || (value = C07YD.LIZ.getValue()) == null || (boolLJ = value.LJ()) == null || !boolLJ.booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public void onMergeHolderSelect() {
        super.onMergeHolderSelect();
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            this._vhSelectObservable.LIZJ(Unit.INSTANCE);
            this._vhUnSelectObservable.LIZJ(null);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public void onMergeHolderUnSelect() {
        super.onMergeHolderUnSelect();
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            this._vhSelectObservable.LIZJ(null);
            this._vhUnSelectObservable.LIZJ(Unit.INSTANCE);
        }
    }

    @Override // X.C1I8D
    public void startHideView() {
        int iCoerceAtMost;
        if (PadConfigUtils.LIZJ()) {
            iCoerceAtMost = UtilityKotlinExtentionsKt.LJIIJ(375);
        } else {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(C1621630sBy.LJJI(), C1621630sBy.LJIL());
        }
        translateY(this.containerView, iCoerceAtMost);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public int supportClearScene() {
        boolean z;
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            z = true;
        } else {
            z = false;
        }
        if (C07YK.LIZ.getValue().booleanValue() && z) {
            return 0;
        }
        return 60;
    }

    public RightCardPlaceHolder() {
        C1606520rnb<Unit> c1606520rnb = new C1606520rnb<>((Object) null);
        this._vhSelectObservable = c1606520rnb;
        this.vhSelectObservable = c1606520rnb.LIZIZ();
        C1606520rnb<Unit> c1606520rnb2 = new C1606520rnb<>((Object) null);
        this._vhUnSelectObservable = c1606520rnb2;
        this.vhUnSelectObservable = c1606520rnb2.LIZIZ;
    }

    private final void notifyWhenRightCardReady() {
        Integer value = new SSettingKey<Integer>() { // from class: X.07YJ
        }.getValue();
        if (value != null && value.intValue() == 2) {
            C04YE<IRoom> c04ye = new C04YE() { // from class: X.069C
                @Override // X.C04YE, io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    Room room;
                    Long permissionStatus;
                    FlexModel flexModel = (FlexModel) obj;
                    if (flexModel != null) {
                        room = (Room) ModelXCastToKt.toModel(flexModel);
                    } else {
                        room = null;
                    }
                    boolean z = true;
                    if (C1124104Lc.LIZ.getValue().booleanValue() && room != null && room.isGameCPRoom()) {
                        RightCardPlaceHolder rightCardPlaceHolder = this.a;
                        if (!rightCardPlaceHolder.hasDoWithRoomEnter) {
                            rightCardPlaceHolder.hasDoWithRoomEnter = true;
                        } else {
                            return;
                        }
                    }
                    if (room != null) {
                        this.a.parseToolbarData(room);
                        boolean zIsHasCommerceGoods = room.isHasCommerceGoods();
                        RoomLifeGrouponInfo roomLifeGrouponInfo = room.lifeGrouponInfo;
                        if (roomLifeGrouponInfo == null || (permissionStatus = roomLifeGrouponInfo.getPermissionStatus()) == null || permissionStatus.longValue() != 1) {
                            z = false;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hasCommerceGoods=");
                        sb.append(zIsHasCommerceGoods);
                        sb.append(", localLifePermissionStatus=");
                        sb.append(z);
                        ALogger.i("LocalLifeCard", StringBuilderCache.release(sb));
                        this.a.dataCenter.lambda$put$1("cmd_specific_widget_loaded", "3");
                        return;
                    }
                    this.a.dataCenter.lambda$put$1("cmd_specific_widget_loaded", "3");
                }
            };
            MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
            if (C1124104Lc.LIZ.getValue().booleanValue()) {
                InterfaceC1631180sRN interfaceC1631180sRNAutoDispose = autoDispose();
                Intrinsics.checkNotNullExpressionValue(interfaceC1631180sRNAutoDispose, "autoDispose(...)");
                ToolbarLoadTimeStatsVM.Companion.LIZ(interfaceC1631180sRNAutoDispose, middlewareRoomContext, c04ye);
                runWithRoomEntered(c04ye);
            } else if (!DataCenterExtensionsKt.isAnchor(this.dataCenter, false) && ToolbarLoadTimeStatsVM.Companion.LIZJ() >= 2) {
                InterfaceC1631180sRN interfaceC1631180sRNAutoDispose2 = autoDispose();
                Intrinsics.checkNotNullExpressionValue(interfaceC1631180sRNAutoDispose2, "autoDispose(...)");
                ToolbarLoadTimeStatsVM.Companion.LIZ(interfaceC1631180sRNAutoDispose2, middlewareRoomContext, c04ye);
            } else {
                runWithRoomEntered(c04ye);
            }
        } else {
            this.dataCenter.lambda$put$1("cmd_specific_widget_loaded", "3");
        }
        this.dataCenter.lambda$put$1("data_right_card_loaded", "3");
        ALogger.i("2223FADA", "notifyWhenRightCardReady");
    }

    public final boolean interceptCardShow() {
        Integer value;
        boolean z;
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        InterfaceC1162204Zt<Integer> cleanMode;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (cleanMode = roomContextLIZLLL.getCleanMode()) != null) {
            value = cleanMode.getValue();
        } else {
            value = null;
        }
        int id = ClearScreenConst$InteractType.INTERACT_SHOW.getId();
        if (value != null && value.intValue() == id) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJIILL = VrUtils.LJIILL();
        C04YF c04yf = MiddlewareRoomContext.y8;
        DataCenter dataCenter = this.dataCenter;
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
        if (middlewareRoomContextLIZ != null && (interfaceC1162204ZtEn1 = middlewareRoomContextLIZ.En1()) != null) {
            zBooleanValue = interfaceC1162204ZtEn1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        if ((!C07YL.LIZ.getValue().booleanValue() || !zBooleanValue) && !zLJIILL && ((value == null || z || !new SSettingKey<Boolean>() { // from class: X.07YM
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) && ((!this.isClear || !this.ecomSetting) && !ClearScreenUtils.LJIILIIL))) {
            return false;
        }
        return true;
    }

    @Override // X.C1624870sHC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Map map;
        C1566805y3 c1566805y3 = VSDataContext.f6253m;
        DataCenter dataCenter = this.dataCenter;
        c1566805y3.getClass();
        VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
        if (vSDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) vSDataContextLIZIZ.h.LIZ(vSDataContextLIZIZ, VSDataContext.n[9])) != null && (map = (Map) interfaceC1162304Zu.getValue()) != null) {
            map.clear();
        }
        Collection<C1460430nzy> collectionValues = this.cache.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (AbstractC1617620s5V abstractC1617620s5V : collectionValues) {
            Intrinsics.checkNotNull(abstractC1617620s5V);
            super.detachWidget(abstractC1617620s5V);
        }
        this.cache.clear();
        Collection<AbstractC1625090sHY> collectionValues2 = getCards().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        for (AbstractC1625090sHY abstractC1625090sHY : collectionValues2) {
            if (abstractC1625090sHY != null) {
                abstractC1625090sHY.dismiss();
            }
        }
        getCards().clear();
        this.compositeDisposable.dispose();
        this.hasDoWithRoomEnter = false;
        C07YI c07yiLIZ = C1460470o02.LIZ(this.dataCenter, 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.P40(this.panelListener);
        }
        super.onUnload();
    }

    private final Function0<AbstractC1625090sHY> createCard(InterfaceC1721506hu interfaceC1721506hu) {
        return new ALambdaS528S0200000_3(interfaceC1721506hu, this, 33);
    }

    @Override // X.C1624870sHC, X.InterfaceC1939807c1
    public void detachWidget(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive()) {
            HashMap<InterfaceC1721506hu, C1460430nzy> map = this.cache;
            C1460430nzy c1460430nzy = map.get(widget);
            if (c1460430nzy == null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c1460430nzy = new C1460430nzy(widget, dataCenter);
                map.put(widget, c1460430nzy);
            }
            C1460430nzy c1460430nzy2 = c1460430nzy;
            super.detachWidget(c1460430nzy2);
            this.cache.remove(widget);
            getCards().remove(c1460430nzy2);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public void onEnterClear(int i) {
        if (i == 16) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewGroup);
                return;
            }
            return;
        }
        if ((i != 4 && i != 32) || !this.ecomSetting) {
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
        }
        this.isClear = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public void onExitClear(int i) {
        if (i == 16) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup);
                return;
            }
            return;
        }
        if ((i != 4 && i != 32) || !this.ecomSetting) {
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup2);
        }
        this.isClear = false;
    }

    public final boolean parseToolbarData(Room room) {
        LiveToolbarData liveToolbarData;
        List<IToolbarComponentData> toolbarDataList;
        if (room != null && (liveToolbarData = room.toolbarData) != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null && (!(toolbarDataList instanceof Collection) || !toolbarDataList.isEmpty())) {
            Iterator<T> it = toolbarDataList.iterator();
            while (it.hasNext()) {
                if (((IToolbarComponentData) it.next()).getId() == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C1624870sHC, X.InterfaceC1939807c1
    public void requestDismiss(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive()) {
            HashMap<InterfaceC1721506hu, C1460430nzy> map = this.cache;
            C1460430nzy c1460430nzy = map.get(widget);
            if (c1460430nzy == null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c1460430nzy = new C1460430nzy(widget, dataCenter);
                map.put(widget, c1460430nzy);
            }
            super.requestDismiss(c1460430nzy);
        }
    }

    @Override // X.C1624870sHC, X.InterfaceC1939807c1
    public void attachWidget(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive()) {
            HashMap<InterfaceC1721506hu, C1460430nzy> map = this.cache;
            C1460430nzy c1460430nzy = map.get(widget);
            if (c1460430nzy == null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c1460430nzy = new C1460430nzy(widget, dataCenter);
                map.put(widget, c1460430nzy);
            }
            C1460430nzy c1460430nzy2 = c1460430nzy;
            if (controlCardVisible()) {
                HashMap<InterfaceC1721506hu, AbstractC1625090sHY> cards = getCards();
                Function0<AbstractC1625090sHY> function0CreateCard = createCard(widget);
                if (cards.get(c1460430nzy2) == null) {
                    cards.put(c1460430nzy2, function0CreateCard.invoke());
                }
            }
            super.attachWidget(c1460430nzy2);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData == null) {
            return;
        }
        String key = kVData.getKey();
        int iHashCode = key.hashCode();
        Object obj = null;
        if (iHashCode != -1744256928) {
            if (iHashCode == -1518101862 && key.equals("data_live_interactive_component_show")) {
                if (controlCardVisible() && C07YC.LIZLLL()) {
                    return;
                }
                Object data = kVData.getData();
                if (data instanceof Boolean) {
                    obj = data;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    if (bool.booleanValue()) {
                        ViewGroup viewGroup = this.containerView;
                        if (viewGroup != null) {
                            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
                            return;
                        }
                        return;
                    }
                    ViewGroup viewGroup2 = this.containerView;
                    if (viewGroup2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(viewGroup2);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (key.equals("data_landscape_right_card_visible_from_lock")) {
            Object data2 = kVData.getData();
            if (data2 instanceof Boolean) {
                obj = data2;
            }
            Boolean bool2 = (Boolean) obj;
            if (bool2 != null) {
                if (bool2.booleanValue()) {
                    ViewGroup viewGroup3 = this.containerView;
                    if (viewGroup3 != null) {
                        UtilityKotlinExtentionsKt.LJIL(viewGroup3);
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup4 = this.containerView;
                if (viewGroup4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewGroup4);
                }
            }
        }
    }

    @Override // X.C1624870sHC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        C07YI c07yiLIZ;
        DataCenter dataCenter;
        if (isAlive()) {
            super.onLoad(objArr);
            notifyWhenRightCardReady();
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && roomContextLIZLLL.LLFZ() && (dataCenter = this.dataCenter) != null) {
                dataCenter.observe("data_live_interactive_component_show", this, false);
            }
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.observe("data_landscape_right_card_visible_from_lock", this, false);
            }
            Boolean value = new SSettingKey<Boolean>() { // from class: X.07YN
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            this.ecomSetting = value.booleanValue();
            if (isScreenPortrait() && (c07yiLIZ = C1460470o02.LIZ(this.dataCenter, 0L)) != null) {
                c07yiLIZ.Lx0(this.panelListener);
            }
        }
    }

    @Override // X.C1624870sHC, X.InterfaceC1939807c1
    public void requestShow(InterfaceC1721506hu widget) {
        Integer value;
        LandscapeClearStatusViewModel landscapeClearStatusViewModelLIZ;
        StateMachine<AbstractC2383861IDl, C1I8F, C1I89> stateMachine;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive()) {
            HashMap<InterfaceC1721506hu, C1460430nzy> map = this.cache;
            C1460430nzy c1460430nzy = map.get(widget);
            if (c1460430nzy == null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c1460430nzy = new C1460430nzy(widget, dataCenter);
                map.put(widget, c1460430nzy);
            }
            C1460430nzy c1460430nzy2 = c1460430nzy;
            if (controlCardVisible()) {
                HashMap<InterfaceC1721506hu, AbstractC1625090sHY> cards = getCards();
                Function0<AbstractC1625090sHY> function0CreateCard = createCard(widget);
                if (cards.get(c1460430nzy2) == null) {
                    cards.put(c1460430nzy2, function0CreateCard.invoke());
                }
            }
            super.requestShow(c1460430nzy2);
            if (C1625406Hx.LIZ(this.dataCenter) && (value = C1625506Hy.LIZ.getValue()) != null && value.intValue() == 1 && (landscapeClearStatusViewModelLIZ = LandscapeClearStatusViewModel.Companion.LIZ(this.dataCenter)) != null && (stateMachine = landscapeClearStatusViewModelLIZ.e) != null) {
                stateMachine.transition(new C1I8F() { // from class: X.1I8I
                }, null);
            }
        }
    }

    private final void translateY(View view, int i) {
        if (view == null) {
            return;
        }
        view.animate().setDuration(200L).translationY(i).start();
    }
}
